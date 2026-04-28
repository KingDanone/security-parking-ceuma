package com.securityparking.api.controller;

import com.securityparking.api.dto.RegistroResponseDTO;
import com.securityparking.api.service.RegistroService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/registros")
@RequiredArgsConstructor
@Tag(name = "Registros", description = "API para consulta de registros de eventos e monitoramento")
public class RegistroController {

    private final RegistroService service;

    @GetMapping
    @Operation(summary = "Listar registros", description = "Lista todos os registros com filtros opcionais")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Lista de registros")
    })
    public List<RegistroResponseDTO> listarTodos(
            @Parameter(description = "Filtrar por placa do veículo")
            @RequestParam(required = false) String placa,

            @Parameter(description = "Filtrar por data (formato: yyyy-MM-dd)")
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate data,

            @Parameter(description = "Limitar número de resultados")
            @RequestParam(required = false, defaultValue = "0") int limit) {
        return service.listarTodos(placa, data, limit);
    }

    @GetMapping("/ativos")
    @Operation(summary = "Listar registros ativos", description = "Lista veículos atualmente no estacionamento")
    @ApiResponse(responseCode = "200", description = "Lista de registros ativos")
    public List<RegistroResponseDTO> listarAtivos(
            @Parameter(description = "Limitar número de resultados")
            @RequestParam(required = false, defaultValue = "0") int limit) {
        return service.listarAtivos(limit);
    }
}
