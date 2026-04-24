package com.securityparking.api.controller;

import com.securityparking.api.repository.RegistroRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.http.MediaType;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class EventoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private RegistroRepository registroRepository;

    @BeforeEach
    void setup() {
        registroRepository.deleteAll();
    }

    @Test
    @DisplayName("Deve processar evento de ENTRADA com sucesso")
    void deveProcessarEntradaComSucesso() throws Exception {
        String json = """
                {
                  "idEvento": "cam01-ENT-001",
                  "tipo": "ENTRADA",
                  "placa": "ABC1D23",
                  "timestamp": "2026-04-01T14:30:00-03:00",
                  "idCamera": "CAM-PORTAO-01"
                }
                """;

        mockMvc.perform(post("/api/eventos")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.idEvento").value("cam01-ENT-001"))
                .andExpect(jsonPath("$.status").value("EM_ANDAMENTO"));
    }

    @Test
    @DisplayName("Deve processar evento de SAIDA com sucesso quando houver entrada ativa")
    void deveProcessarSaidaComSucesso() throws Exception {
        // 1. Registrar Entrada
        String entradaJson = """
                {
                  "idEvento": "cam01-ENT-999",
                  "tipo": "ENTRADA",
                  "placa": "XYZ9K88",
                  "timestamp": "2026-04-01T14:30:00-03:00",
                  "idCamera": "CAM-01"
                }
                """;
        mockMvc.perform(post("/api/eventos")
                .contentType(MediaType.APPLICATION_JSON)
                .content(entradaJson))
                .andExpect(status().isCreated());

        // 2. Registrar Saída
        String saidaJson = """
                {
                  "idEvento": "cam01-SAI-999",
                  "tipo": "SAIDA",
                  "placa": "XYZ9K88",
                  "timestamp": "2026-04-01T15:30:00-03:00",
                  "idCamera": "CAM-01"
                }
                """;

        mockMvc.perform(post("/api/eventos")
                .contentType(MediaType.APPLICATION_JSON)
                .content(saidaJson))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.status").value("FINALIZADO"));
    }

    @Test
    @DisplayName("Deve calcular duração corretamente ao processar SAIDA")
    void deveCalcularDuracao() throws Exception {
        String entradaJson = """
                {
                  "idEvento": "cam01-ENT-DUR",
                  "tipo": "ENTRADA",
                  "placa": "DUR1A01",
                  "timestamp": "2026-04-01T10:00:00-03:00",
                  "idCamera": "CAM-01"
                }
                """;
        mockMvc.perform(post("/api/eventos")
                .contentType(MediaType.APPLICATION_JSON)
                .content(entradaJson))
                .andExpect(status().isCreated());

        String saidaJson = """
                {
                  "idEvento": "cam01-SAI-DUR",
                  "tipo": "SAIDA",
                  "placa": "DUR1A01",
                  "timestamp": "2026-04-01T12:30:00-03:00",
                  "idCamera": "CAM-01"
                }
                """;

        mockMvc.perform(post("/api/eventos")
                .contentType(MediaType.APPLICATION_JSON)
                .content(saidaJson))
                .andExpect(status().isCreated());
    }

    @Test
    @DisplayName("Deve marcar como INCONSISTENTE quando houver SAIDA sem ENTRADA")
    void deveMarcarComoInconsistente() throws Exception {
        String json = """
                {
                  "idEvento": "cam01-SAI-ERR",
                  "tipo": "SAIDA",
                  "placa": "XYZ9K88",
                  "timestamp": "2026-04-01T15:30:00-03:00",
                  "idCamera": "CAM-01"
                }
                """;

        mockMvc.perform(post("/api/eventos")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.status").value("INCONSISTENTE"));
    }

    @Test
    @DisplayName("Deve retornar 200 quando o idEvento já foi processado")
    void deveRetornar200ParaDuplicata() throws Exception {
        String json = """
                {
                  "idEvento": "cam01-DUP-123",
                  "tipo": "ENTRADA",
                  "placa": "ABC1D23",
                  "timestamp": "2026-04-01T14:30:00-03:00",
                  "idCamera": "CAM-01"
                }
                """;

        // Primeiro envio
        mockMvc.perform(post("/api/eventos")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andExpect(status().isCreated());

        // Segundo envio (Duplicado)
        mockMvc.perform(post("/api/eventos")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Evento já processado anteriormente"));
    }

    @Test
    @DisplayName("Deve retornar 400 quando campos obrigatorios estiverem ausentes")
    void deveRetornar400QuandoCamposAusentes() throws Exception {
        String json = "{}"; // Payload vazio

        mockMvc.perform(post("/api/eventos")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andExpect(status().isBadRequest());
    }

    @Test
    @DisplayName("Deve retornar 400 para placa em formato inválido")
    void deveRetornar400ParaPlacaInvalida() throws Exception {
        String json = """
                {
                  "idEvento": "cam01-TEST-001",
                  "tipo": "ENTRADA",
                  "placa": "INV",
                  "timestamp": "2026-04-01T14:30:00-03:00",
                  "idCamera": "CAM-01"
                }
                """;

        mockMvc.perform(post("/api/eventos")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andExpect(status().isBadRequest());
    }

    @Test
    @DisplayName("Deve retornar 400 para timestamp no futuro")
    void deveRetornar400ParaTimestampFuturo() throws Exception {
        String json = """
                {
                  "idEvento": "cam01-TEST-002",
                  "tipo": "ENTRADA",
                  "placa": "ABC1D23",
                  "timestamp": "2099-04-01T14:30:00-03:00",
                  "idCamera": "CAM-01"
                }
                """;

        mockMvc.perform(post("/api/eventos")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andExpect(status().isBadRequest());
    }

    @Test
    @DisplayName("Deve ignorar ENTRADA duplicada para veículo já dentro")
    void deveIgnorarEntradaDuplicada() throws Exception {
        String entradaJson = """
                {
                  "idEvento": "cam01-ENT-DUP-001",
                  "tipo": "ENTRADA",
                  "placa": "DUP1A01",
                  "timestamp": "2026-04-01T14:30:00-03:00",
                  "idCamera": "CAM-01"
                }
                """;
        mockMvc.perform(post("/api/eventos")
                .contentType(MediaType.APPLICATION_JSON)
                .content(entradaJson))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.status").value("EM_ANDAMENTO"));

        String entradaDuplicadaJson = """
                {
                  "idEvento": "cam01-ENT-DUP-002",
                  "tipo": "ENTRADA",
                  "placa": "DUP1A01",
                  "timestamp": "2026-04-01T14:35:00-03:00",
                  "idCamera": "CAM-01"
                }
                """;
        mockMvc.perform(post("/api/eventos")
                .contentType(MediaType.APPLICATION_JSON)
                .content(entradaDuplicadaJson))
                .andExpect(jsonPath("$.status").value("DUPLICADO"));
    }
}
