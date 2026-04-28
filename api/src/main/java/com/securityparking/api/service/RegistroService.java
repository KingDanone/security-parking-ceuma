package com.securityparking.api.service;

import com.securityparking.api.dto.RegistroResponseDTO;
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

    public List<RegistroResponseDTO> listarTodos(String placa, LocalDate data, int limit) {
        List<Registro> registros;
        if (placa != null && !placa.isBlank()) {
            registros = repository.findAllByPlacaOrderByTimestampDesc(placa);
        } else if (data != null) {
            OffsetDateTime startDate = data.atStartOfDay(ZoneOffset.UTC).toOffsetDateTime();
            OffsetDateTime endDate = data.plusDays(1).atStartOfDay(ZoneOffset.UTC).toOffsetDateTime();
            registros = repository.findAllByTimestampBetweenOrderByTimestampDesc(startDate, endDate);
        } else {
            registros = repository.findAllByOrderByTimestampDesc();
        }
        if (limit > 0) {
            registros = registros.stream().limit(limit).toList();
        }
        return registros.stream().map(RegistroResponseDTO::fromEntity).toList();
    }

    public List<RegistroResponseDTO> listarAtivos(int limit) {
        List<Registro> registros = repository.findAllByStatusOrderByTimestampDesc(StatusRegistro.EM_ANDAMENTO);
        if (limit > 0) {
            registros = registros.stream().limit(limit).toList();
        }
        return registros.stream().map(RegistroResponseDTO::fromEntity).toList();
    }
}
