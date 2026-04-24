package com.securityparking.api.repository;

import com.securityparking.api.model.Registro;
import com.securityparking.api.model.StatusRegistro;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.Optional;

public interface RegistroRepository extends JpaRepository<Registro, Long> {
    Optional<Registro> findFirstByPlacaAndStatusOrderByTimestampDesc(String placa, StatusRegistro status);
    boolean existsByIdEvento(String idEvento);
    
    List<Registro> findAllByOrderByTimestampDesc();
    List<Registro> findAllByPlacaOrderByTimestampDesc(String placa);
    List<Registro> findAllByStatusOrderByTimestampDesc(StatusRegistro status);
    List<Registro> findAllByTimestampBetweenOrderByTimestampDesc(OffsetDateTime startDate, OffsetDateTime endDate);
}
