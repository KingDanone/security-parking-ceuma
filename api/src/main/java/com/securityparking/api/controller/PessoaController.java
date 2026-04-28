package com.securityparking.api.controller;

import com.securityparking.api.dto.MessageResponseDTO;
import com.securityparking.api.dto.PessoaRequestDTO;
import com.securityparking.api.dto.PessoaResponseDTO;
import com.securityparking.api.service.PessoaService;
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
@RequestMapping("/api/pessoas")
@RequiredArgsConstructor
@Tag(name = "Pessoas", description = "API para gerenciamento de pessoas (usuários/proprietários de veículos)")
public class PessoaController {

    private final PessoaService service;

    @PostMapping
    @Operation(summary = "Cadastrar pessoa", description = "Cadastra uma nova pessoa no sistema")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Pessoa cadastrada com sucesso",
            content = @Content(schema = @Schema(implementation = PessoaResponseDTO.class))),
        @ApiResponse(responseCode = "400", description = "Dados inválidos",
            content = @Content)
    })
    public ResponseEntity<PessoaResponseDTO> cadastrar(@RequestBody @Valid PessoaRequestDTO request) {
        PessoaResponseDTO salva = service.salvar(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(salva);
    }

    @GetMapping
    @Operation(summary = "Listar pessoas", description = "Lista todas as pessoas cadastradas")
    @ApiResponse(responseCode = "200", description = "Lista de pessoas")
    public List<PessoaResponseDTO> listar(
            @Parameter(description = "Limitar número de resultados")
            @RequestParam(required = false, defaultValue = "0") int limit) {
        return service.listarTodas(limit);
    }

    @PostMapping("/{id}/veiculos/{placa}")
    @Operation(summary = "Vincular veículo", description = "Vincula um veículo a uma pessoa")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Veículo vinculado com sucesso",
            content = @Content(schema = @Schema(implementation = MessageResponseDTO.class))),
        @ApiResponse(responseCode = "409", description = "Vínculo já existente",
            content = @Content),
        @ApiResponse(responseCode = "404", description = "Pessoa ou veículo não encontrado",
            content = @Content)
    })
    public ResponseEntity<MessageResponseDTO> vincularVeiculo(@PathVariable Long id, @PathVariable String placa) {
        String message = service.vincularVeiculo(id, placa);
        if (message.contains("já existente")) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(new MessageResponseDTO(message));
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(new MessageResponseDTO(message));
    }

    @PostMapping("/{id}/roles/{idRole}")
    @Operation(summary = "Vincular role", description = "Vincula uma role a uma pessoa")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Role vinculada com sucesso",
            content = @Content(schema = @Schema(implementation = MessageResponseDTO.class))),
        @ApiResponse(responseCode = "409", description = "Vínculo já existente",
            content = @Content),
        @ApiResponse(responseCode = "404", description = "Pessoa ou role não encontrada",
            content = @Content)
    })
    public ResponseEntity<MessageResponseDTO> vincularRole(@PathVariable Long id, @PathVariable Long idRole) {
        String message = service.vincularRole(id, idRole);
        if (message.contains("já existente")) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(new MessageResponseDTO(message));
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(new MessageResponseDTO(message));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Excluir pessoa", description = "Realiza soft delete de uma pessoa")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "204", description = "Pessoa excluída com sucesso",
            content = @Content),
        @ApiResponse(responseCode = "404", description = "Pessoa não encontrada",
            content = @Content)
    })
    public void excluir(@PathVariable Long id) {
        service.excluir(id);
    }
}
