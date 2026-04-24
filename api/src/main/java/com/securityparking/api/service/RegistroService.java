package com.securityparking.api.service;

import com.securityparking.api.model.Registro;
import com.securityparking.api.model.StatusRegistro;
import com.securityparking.api.repository.RegistroRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RegistroService {

    private final RegistroRepository repository;

    public List<Registro> listarTodos(String placa) {
        if (placa != null && !placa.isBlank()) {
            return repository.findAllByPlacaOrderByTimestampDesc(placa);
        }
        return repository.findAllByOrderByTimestampDesc();
    }

    public List<Registro> listarAtivos() {
        return repository.findAllByStatusOrderByTimestampDesc(StatusRegistro.EM_ANDAMENTO);
    }
}
