package com.securityparking.api.controller;

import com.securityparking.api.dto.MessageResponseDTO;
import com.securityparking.api.model.Pessoa;
import com.securityparking.api.service.PessoaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pessoas")
@RequiredArgsConstructor
public class PessoaController {

    private final PessoaService service;

    @PostMapping
    public ResponseEntity<Pessoa> cadastrar(@RequestBody @Valid Pessoa pessoa) {
        Pessoa salva = service.salvar(pessoa);
        return ResponseEntity.status(HttpStatus.CREATED).body(salva);
    }

    @GetMapping
    public List<Pessoa> listar() {
        return service.listarTodas();
    }

    @PostMapping("/{id}/veiculos/{placa}")
    public ResponseEntity<MessageResponseDTO> vincularVeiculo(@PathVariable Long id, @PathVariable String placa) {
        Pessoa p = service.vincularVeiculo(id, placa);
        
        String message = String.format("Veículo %s vinculado à pessoa %s com sucesso", placa, p.getNome());
        return ResponseEntity.status(HttpStatus.CREATED).body(new MessageResponseDTO(message));
    }

    @PostMapping("/{id}/roles/{idRole}")
    public ResponseEntity<MessageResponseDTO> vincularRole(@PathVariable Long id, @PathVariable Long idRole) {
        Pessoa p = service.vincularRole(id, idRole);
        
        // Buscamos o nome da role vinculada (Poderíamos otimizar no service)
        String nomeRole = p.getRoles().stream()
                .filter(r -> r.getId().equals(idRole))
                .findFirst()
                .map(com.securityparking.api.model.Role::getFuncao)
                .orElse("Role");

        String message = String.format("Role %s vinculada à pessoa %s com sucesso", nomeRole, p.getNome());
        return ResponseEntity.status(HttpStatus.CREATED).body(new MessageResponseDTO(message));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void excluir(@PathVariable Long id) {
        service.excluir(id);
    }
}
