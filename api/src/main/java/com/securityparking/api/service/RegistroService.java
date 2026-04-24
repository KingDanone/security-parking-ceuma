package com.securityparking.api.service;

import com.securityparking.api.model.Registro;
import com.securityparking.api.model.StatusRegistro;
import com.securityparking.api.repository.RegistroRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.List;

@Service
@RequiredArgsConstructor
public class RegistroService {

    private final RegistroRepository repository;

    public List<Registro> listarTodos(String placa, LocalDate data) {
        if (placa != null && !placa.isBlank()) {
            return repository.findAllByPlacaOrderByTimestampDesc(placa);
        }
        if (data != null) {
            OffsetDateTime startDate = data.atStartOfDay(ZoneOffset.UTC).toOffsetDateTime();
            OffsetDateTime endDate = data.plusDays(1).atStartOfDay(ZoneOffset.UTC).toOffsetDateTime();
            return repository.findAllByTimestampBetweenOrderByTimestampDesc(startDate, endDate);
        }
        return repository.findAllByOrderByTimestampDesc();
    }

    public List<Registro> listarAtivos() {
        return repository.findAllByStatusOrderByTimestampDesc(StatusRegistro.EM_ANDAMENTO);
    }
}
