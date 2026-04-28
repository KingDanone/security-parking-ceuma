package com.securityparking.api.controller;

import com.securityparking.api.model.*;
import com.securityparking.api.repository.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import java.time.OffsetDateTime;
import java.util.List;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class RegistroControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private RegistroRepository repository;
    
    @Autowired
    private PessoaRepository pessoaRepository;
    
    @Autowired
    private VeiculoRepository veiculoRepository;
    
    @Autowired
    private RoleRepository roleRepository;

    @BeforeEach
    void setup() {
        repository.deleteAll();
        pessoaRepository.deleteAll();
        veiculoRepository.deleteAll();
        roleRepository.deleteAll();
        
        Role role = roleRepository.save(Role.builder().funcao("Aluno").build());
        
        Pessoa pessoa = pessoaRepository.save(Pessoa.builder().nome("João").build());
        pessoa.getRoles().add(role);
        pessoa = pessoaRepository.save(pessoa);
        
        Veiculo veiculo = veiculoRepository.save(Veiculo.builder().placa("ABC1D23").modelo("Gol").build());
        
        Registro reg1 = Registro.builder()
            .idEvento("EV-1")
            .tipo(TipoEvento.ENTRADA)
            .placa("ABC1D23")
            .timestamp(OffsetDateTime.now().minusHours(2))
            .idCamera("CAM-1")
            .status(StatusRegistro.EM_ANDAMENTO)
            .veiculo(veiculo)
            .pessoa(pessoa)
            .build();
        
        Registro reg2 = Registro.builder()
            .idEvento("EV-2")
            .tipo(TipoEvento.ENTRADA)
            .placa("XYZ9K88")
            .timestamp(OffsetDateTime.now().minusHours(1))
            .idCamera("CAM-1")
            .status(StatusRegistro.FINALIZADO)
            .timestampSaida(OffsetDateTime.now())
            .duracaoMinutos(60L)
            .build();
        
        repository.saveAll(List.of(reg1, reg2));
    }

    @Test
    @DisplayName("Deve listar todos os registros")
    void deveListarTodosOsRegistros() throws Exception {
        mockMvc.perform(get("/api/registros"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2));
    }

    @Test
    @DisplayName("Deve listar apenas registros ativos")
    void deveListarRegistrosAtivos() throws Exception {
        mockMvc.perform(get("/api/registros/ativos"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].placa").value("ABC1D23"));
    }

    @Test
    @DisplayName("Deve filtrar registros por placa")
    void deveFiltrarPorPlaca() throws Exception {
        mockMvc.perform(get("/api/registros").param("placa", "XYZ9K88"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].idEvento").value("EV-2"));
    }

    @Test
    @DisplayName("Deve filtrar registros por data")
    void deveFiltrarPorData() throws Exception {
        String data = OffsetDateTime.now().toLocalDate().toString();
        
        mockMvc.perform(get("/api/registros").param("data", data))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2));
    }

    @Test
    @DisplayName("Deve retornar registros ordenados por timestamp decrescente")
    void deveRetornarOrdenadoDecrescente() throws Exception {
        mockMvc.perform(get("/api/registros"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].placa").value("XYZ9K88"))
                .andExpect(jsonPath("$[1].placa").value("ABC1D23"));
    }
    
    @Test
    @DisplayName("Deve retornar dados completos com pessoa e roles nos registros ativos")
    void deveRetornarDadosCompletosComPessoaERoles() throws Exception {
        mockMvc.perform(get("/api/registros/ativos"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].veiculo.placa").value("ABC1D23"))
                .andExpect(jsonPath("$[0].pessoa.nome").value("João"))
                .andExpect(jsonPath("$[0].pessoa.roles[0].funcao").value("Aluno"));
    }

    @Test
    @DisplayName("Deve limitar número de resultados com parâmetro limit")
    void deveLimitarResultados() throws Exception {
        mockMvc.perform(get("/api/registros").param("limit", "1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1));
    }

    @Test
    @DisplayName("Deve limitar resultados em registros ativos")
    void deveLimitarRegistrosAtivos() throws Exception {
        mockMvc.perform(get("/api/registros/ativos").param("limit", "1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1));
    }
}
