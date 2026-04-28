package com.securityparking.api.controller;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class PessoaControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    @DisplayName("Deve cadastrar uma nova pessoa com sucesso")
    void deveCadastrarPessoaComSucesso() throws Exception {
        String json = """
                {
                  "nome": "Luis Ricardo"
                }
                """;

        mockMvc.perform(post("/api/pessoas")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.nome").value("Luis Ricardo"));
    }

    @Test
    @DisplayName("Deve retornar 400 ao tentar cadastrar pessoa sem nome")
    void deveRetornar400QuandoNomeAusente() throws Exception {
        String json = "{}";

        mockMvc.perform(post("/api/pessoas")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andExpect(status().isBadRequest());
    }

    @Autowired
    private com.securityparking.api.repository.PessoaRepository pessoaRepository;

    @Autowired
    private com.securityparking.api.repository.VeiculoRepository veiculoRepository;

    @Test
    @DisplayName("Deve vincular um veículo a uma pessoa com sucesso")
    void deveVincularVeiculoComSucesso() throws Exception {
        // Prepare
        com.securityparking.api.model.Pessoa p = com.securityparking.api.model.Pessoa.builder().nome("João").build();
        p = pessoaRepository.save(p);

        com.securityparking.api.model.Veiculo v = com.securityparking.api.model.Veiculo.builder().placa("ABC1D23").modelo("Gol").build();
        veiculoRepository.save(v);

        // Act & Assert
        mockMvc.perform(post("/api/pessoas/" + p.getId() + "/veiculos/ABC1D23"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.message").value("Veículo ABC1D23 vinculado à pessoa João com sucesso"));
    }

    @Autowired
    private com.securityparking.api.repository.RoleRepository roleRepository;

    @Test
    @DisplayName("Deve vincular uma role a uma pessoa com sucesso")
    void deveVincularRoleComSucesso() throws Exception {
        // Prepare
        com.securityparking.api.model.Pessoa p = com.securityparking.api.model.Pessoa.builder().nome("Maria").build();
        p = pessoaRepository.save(p);

        com.securityparking.api.model.Role r = com.securityparking.api.model.Role.builder().funcao("Aluno").build();
        r = roleRepository.save(r);

        // Act & Assert
        mockMvc.perform(post("/api/pessoas/" + p.getId() + "/roles/" + r.getId()))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.message").value("Role Aluno vinculada à pessoa Maria com sucesso"));
    }

    @Test
    @DisplayName("Deve realizar exclusão lógica (soft delete) de uma pessoa")
    void deveRealizarSoftDelete() throws Exception {
        // Prepare
        com.securityparking.api.model.Pessoa p = com.securityparking.api.model.Pessoa.builder().nome("Excluir").build();
        p = pessoaRepository.save(p);

        // Act
        mockMvc.perform(delete("/api/pessoas/" + p.getId()))
                .andExpect(status().isNoContent());

        // Assert
        com.securityparking.api.model.Pessoa deletada = pessoaRepository.findById(p.getId()).get();
        org.junit.jupiter.api.Assertions.assertFalse(deletada.getAtivo());
    }

    @Test
    @DisplayName("Deve listar todas as pessoas")
    void deveListarPessoas() throws Exception {
        mockMvc.perform(get("/api/pessoas"))
                .andExpect(status().isOk());
    }

    @Test
    @DisplayName("Deve retornar 404 ao vincular veículo de pessoa inexistente")
    void deveRetornar404ParaPessoaInexistente() throws Exception {
        mockMvc.perform(post("/api/pessoas/99999/veiculos/ABC1D23"))
                .andExpect(status().isNotFound());
    }

    @Test
    @DisplayName("Deve retornar 404 ao vincular role de pessoa inexistente")
    void deveRetornar404ParaRoleEInexistente() throws Exception {
        mockMvc.perform(post("/api/pessoas/99999/roles/1"))
                .andExpect(status().isNotFound());
    }

    @Test
    @DisplayName("Deve retornar 409 ao tentar vincular veículo já vinculado")
    void deveRetornar409ParaVinculoDuplicado() throws Exception {
        com.securityparking.api.model.Pessoa p = com.securityparking.api.model.Pessoa.builder().nome("João").build();
        p = pessoaRepository.save(p);

        com.securityparking.api.model.Veiculo v = com.securityparking.api.model.Veiculo.builder().placa("CON1LICT").modelo("Gol").build();
        veiculoRepository.save(v);

        mockMvc.perform(post("/api/pessoas/" + p.getId() + "/veiculos/CON1LICT"))
                .andExpect(status().isCreated());

        mockMvc.perform(post("/api/pessoas/" + p.getId() + "/veiculos/CON1LICT"))
                .andExpect(status().isConflict());
    }

    @Test
    @DisplayName("Deve limitar número de resultados com parâmetro limit")
    void deveLimitarResultados() throws Exception {
        mockMvc.perform(get("/api/pessoas").param("limit", "1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1));
    }
}
