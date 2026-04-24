package com.securityparking.api.controller;

import com.securityparking.api.model.Role;
import com.securityparking.api.service.RoleService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/roles")
@RequiredArgsConstructor
public class RoleController {

    private final RoleService service;

    @PostMapping
    public ResponseEntity<Role> cadastrar(@RequestBody @Valid Role role) {
        Role salva = service.salvar(role);
        return ResponseEntity.status(HttpStatus.CREATED).body(salva);
    }

    @GetMapping
    public List<Role> listar() {
        return service.listarTodas();
    }
}
