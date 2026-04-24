package com.securityparking.api.controller;

import com.securityparking.api.model.Registro;
import com.securityparking.api.service.RegistroService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/registros")
@RequiredArgsConstructor
public class RegistroController {

    private final RegistroService service;

    @GetMapping
    public List<Registro> listarTodos(
            @RequestParam(required = false) String placa,
            @RequestParam(required = false) LocalDate data) {
        return service.listarTodos(placa, data);
    }

    @GetMapping("/ativos")
    public List<Registro> listarAtivos() {
        return service.listarAtivos();
    }
}
