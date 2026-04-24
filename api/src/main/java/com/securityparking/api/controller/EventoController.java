package com.securityparking.api.controller;

import com.securityparking.api.dto.EventoRequestDTO;
import com.securityparking.api.dto.EventoResponseDTO;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController
@RequestMapping("/api/eventos")
@lombok.RequiredArgsConstructor
public class EventoController {

    private final com.securityparking.api.service.EventoService service;

    @PostMapping
    public ResponseEntity<EventoResponseDTO> processarEvento(@RequestBody @Valid EventoRequestDTO request) {
        EventoResponseDTO response = service.processar(request);

        if (response.message().contains("já processado") || response.message().contains("DUPLICADO")) {
            return ResponseEntity.ok(response);
        }

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
