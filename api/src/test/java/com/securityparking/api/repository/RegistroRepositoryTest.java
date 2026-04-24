package com.securityparking.api.repository;

import com.securityparking.api.model.Registro;
import com.securityparking.api.model.StatusRegistro;
import com.securityparking.api.model.TipoEvento;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.test.context.ActiveProfiles;

import java.time.OffsetDateTime;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@ActiveProfiles("test")
class RegistroRepositoryTest {

    @Autowired
    private RegistroRepository repository;

    @Test
    @DisplayName("Deve salvar e encontrar um registro por placa e status")
    void deveSalvarEEncontrarPorPlacaEStatus() {
        Registro registro = Registro.builder()
                .idEvento("test-001")
                .tipo(TipoEvento.ENTRADA)
                .placa("ABC1D23")
                .timestamp(OffsetDateTime.now())
                .idCamera("CAM-1")
                .status(StatusRegistro.EM_ANDAMENTO)
                .build();

        repository.save(registro);

        Optional<Registro> found = repository.findFirstByPlacaAndStatusOrderByTimestampDesc("ABC1D23", StatusRegistro.EM_ANDAMENTO);

        assertThat(found).isPresent();
        assertThat(found.get().getIdEvento()).isEqualTo("test-001");
    }

    @Test
    @DisplayName("Deve verificar se existe registro por idEvento")
    void deveVerificarSeExistePorIdEvento() {
        Registro registro = Registro.builder()
                .idEvento("unique-id")
                .tipo(TipoEvento.ENTRADA)
                .placa("ABC1D23")
                .timestamp(OffsetDateTime.now())
                .idCamera("CAM-1")
                .status(StatusRegistro.EM_ANDAMENTO)
                .build();

        repository.save(registro);

        assertThat(repository.existsByIdEvento("unique-id")).isTrue();
        assertThat(repository.existsByIdEvento("non-existent")).isFalse();
    }
}
