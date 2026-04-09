package com.example.g_i_carlos.infrastructure.persistence.repository;

import com.example.g_i_carlos.infrastructure.persistence.entity.MovimientoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface JpaMovimientoRepository extends JpaRepository<MovimientoEntity, Long> {
    List<MovimientoEntity> findByUsuarioId(Long usuarioId);
}