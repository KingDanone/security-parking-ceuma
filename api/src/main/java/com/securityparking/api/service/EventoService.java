package com.securityparking.api.service;

import com.securityparking.api.dto.EventoRequestDTO;
import com.securityparking.api.dto.EventoResponseDTO;
import com.securityparking.api.model.Registro;
import com.securityparking.api.model.StatusRegistro;
import com.securityparking.api.model.TipoEvento;
import com.securityparking.api.repository.RegistroRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Duration;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class EventoService {

    private final RegistroRepository repository;

    @Transactional
    public EventoResponseDTO processar(EventoRequestDTO request) {
        if (repository.existsByIdEvento(request.idEvento())) {
            return new EventoResponseDTO("Evento já processado anteriormente", request.idEvento(), null);
        }

        if (request.tipo() == TipoEvento.ENTRADA) {
            return processarEntrada(request);
        } else {
            return processarSaida(request);
        }
    }

    private EventoResponseDTO processarEntrada(EventoRequestDTO request) {
        Optional<Registro> sessaoAtiva = repository.findFirstByPlacaAndStatusOrderByTimestampDesc(
                request.placa(), StatusRegistro.EM_ANDAMENTO);
        
        if (sessaoAtiva.isPresent()) {
            return new EventoResponseDTO("Veículo já está dentro do estacionamento", request.idEvento(), "DUPLICADO");
        }
        
        Registro registro = Registro.builder()
                .idEvento(request.idEvento())
                .tipo(TipoEvento.ENTRADA)
                .placa(request.placa())
                .timestamp(request.timestamp())
                .idCamera(request.idCamera())
                .urlImagem(request.urlImagem())
                .status(StatusRegistro.EM_ANDAMENTO)
                .build();

        repository.save(registro);

        return new EventoResponseDTO("Evento processado com sucesso", request.idEvento(), "EM_ANDAMENTO");
    }

    private EventoResponseDTO processarSaida(EventoRequestDTO request) {
        Optional<Registro> sessaoAtiva = repository.findFirstByPlacaAndStatusOrderByTimestampDesc(
                request.placa(), StatusRegistro.EM_ANDAMENTO);

        if (sessaoAtiva.isPresent()) {
            Registro registro = sessaoAtiva.get();
            registro.setStatus(StatusRegistro.FINALIZADO);
            registro.setTimestampSaida(request.timestamp());
            
            long minutos = Duration.between(registro.getTimestamp(), request.timestamp()).toMinutes();
            registro.setDuracaoMinutos(minutos);
            
            repository.save(registro);
            return new EventoResponseDTO("Evento processado com sucesso", request.idEvento(), "FINALIZADO");
        } else {
            Registro inconsistente = Registro.builder()
                    .idEvento(request.idEvento())
                    .tipo(TipoEvento.SAIDA)
                    .placa(request.placa())
                    .timestamp(request.timestamp())
                    .idCamera(request.idCamera())
                    .urlImagem(request.urlImagem())
                    .status(StatusRegistro.INCONSISTENTE)
                    .build();
            
            repository.save(inconsistente);
            return new EventoResponseDTO("Evento processado com sucesso", request.idEvento(), "INCONSISTENTE");
        }
    }
}
