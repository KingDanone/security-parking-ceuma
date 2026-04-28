package com.securityparking.api.controller;

import com.securityparking.api.dto.RoleRequestDTO;
import com.securityparking.api.dto.RoleResponseDTO;
import com.securityparking.api.service.RoleService;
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
@RequestMapping("/api/roles")
@RequiredArgsConstructor
@Tag(name = "Roles", description = "API para gerenciamento de roles (funções de usuário)")
public class RoleController {

    private final RoleService service;

    @PostMapping
    @Operation(summary = "Cadastrar role", description = "Cadastra uma nova função de usuário no sistema")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Role cadastrada com sucesso",
            content = @Content(schema = @Schema(implementation = RoleResponseDTO.class))),
        @ApiResponse(responseCode = "400", description = "Dados inválidos ou role já existe",
            content = @Content)
    })
    public ResponseEntity<RoleResponseDTO> cadastrar(@RequestBody @Valid RoleRequestDTO request) {
        RoleResponseDTO salva = service.salvar(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(salva);
    }

    @GetMapping
    @Operation(summary = "Listar roles", description = "Lista todas as roles cadastradas")
    @ApiResponse(responseCode = "200", description = "Lista de roles")
    public List<RoleResponseDTO> listar(
            @Parameter(description = "Limitar número de resultados")
            @RequestParam(required = false, defaultValue = "0") int limit) {
        return service.listarTodas(limit);
    }
}
