package com.securityparking.api.controller;

import com.securityparking.api.dto.VeiculoRequestDTO;
import com.securityparking.api.dto.VeiculoSimplesDTO;
import com.securityparking.api.service.VeiculoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/veiculos")
@RequiredArgsConstructor
@Tag(name = "Veículos", description = "API para gerenciamento de veículos")
public class VeiculoController {

    private final VeiculoService service;

    @PostMapping
    @Operation(summary = "Cadastrar veículo", description = "Cadastra um novo veículo no sistema")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Veículo cadastrado com sucesso",
            content = @Content(schema = @Schema(implementation = VeiculoSimplesDTO.class))),
        @ApiResponse(responseCode = "400", description = "Dados inválidos ou placa já cadastrada",
            content = @Content)
    })
    public ResponseEntity<VeiculoSimplesDTO> cadastrar(@RequestBody @Valid VeiculoRequestDTO request) {
        try {
            var salvo = service.salvar(request);
            return ResponseEntity.status(HttpStatus.CREATED).body(salvo);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping
    @Operation(summary = "Listar veículos", description = "Lista todos os veículos cadastrados")
    @ApiResponse(responseCode = "200", description = "Lista de veículos")
    public List<VeiculoSimplesDTO> listar(
            @Parameter(description = "Limitar número de resultados")
            @RequestParam(required = false, defaultValue = "0") int limit) {
        return service.listarTodos(limit);
    }
}
