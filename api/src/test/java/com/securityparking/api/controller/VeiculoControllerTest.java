package com.securityparking.api.controller;

import com.securityparking.api.model.Veiculo;
import com.securityparking.api.repository.VeiculoRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class VeiculoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private VeiculoRepository repository;

    @Test
    @DisplayName("Deve cadastrar um novo veículo com sucesso")
    void deveCadastrarVeiculoComSucesso() throws Exception {
        String json = """
                {
                  "placa": "BRA2E19",
                  "modelo": "Civic"
                }
                """;

        mockMvc.perform(post("/api/veiculos")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.placa").value("BRA2E19"))
                .andExpect(jsonPath("$.modelo").value("Civic"));
    }

    @Test
    @DisplayName("Deve retornar 400 ao tentar cadastrar veículo com placa duplicada")
    void deveRetornar400ParaPlacaDuplicada() throws Exception {
        Veiculo v = Veiculo.builder().placa("DUP1234").modelo("Fusca").build();
        repository.save(v);

        String json = """
                {
                  "placa": "DUP1234",
                  "modelo": "Outro"
                }
                """;

        mockMvc.perform(post("/api/veiculos")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andExpect(status().isBadRequest());
    }

    @Test
    @DisplayName("Deve listar todos os veículos")
    void deveListarVeiculos() throws Exception {
        mockMvc.perform(get("/api/veiculos"))
                .andExpect(status().isOk());
    }

    @Test
    @DisplayName("Deve limitar número de resultados com parâmetro limit")
    void deveLimitarResultados() throws Exception {
        mockMvc.perform(get("/api/veiculos").param("limit", "1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1));
    }
}
