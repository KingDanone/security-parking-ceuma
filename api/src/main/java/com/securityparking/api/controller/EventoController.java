package com.securityparking.api.controller;

import com.securityparking.api.dto.EventoRequestDTO;
import com.securityparking.api.dto.EventoResponseDTO;
import com.securityparking.api.service.EventoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/eventos")
@RequiredArgsConstructor
@Tag(name = "Eventos", description = "API para processar eventos de entrada/saída de veículos")
public class EventoController {

    private final EventoService service;

    @PostMapping
    @Operation(summary = "Processar evento", description = "Processa um evento de ENTRADA ou SAIDA de veículo no estacionamento")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Evento processado com sucesso (entrada ou saída)",
            content = @Content(schema = @Schema(implementation = EventoResponseDTO.class))),
        @ApiResponse(responseCode = "200", description = "Evento duplicado ou já processado",
            content = @Content(schema = @Schema(implementation = EventoResponseDTO.class))),
        @ApiResponse(responseCode = "400", description = "Dados inválidos",
            content = @Content)
    })
    public ResponseEntity<EventoResponseDTO> processarEvento(@RequestBody @Valid EventoRequestDTO request) {
        EventoResponseDTO response = service.processar(request);

        if (response.message().contains("já processado") || response.message().contains("DUPLICADO")) {
            return ResponseEntity.ok(response);
        }

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
