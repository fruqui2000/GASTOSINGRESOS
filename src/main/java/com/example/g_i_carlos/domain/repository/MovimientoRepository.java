package com.example.g_i_carlos.domain.repository;

import com.example.g_i_carlos.domain.model.Movimiento;
import java.util.List;

public interface MovimientoRepository {
    void save(Movimiento movimiento);
    void update(Movimiento movimiento);
    void delete(Long id);
    Movimiento findById(Long id);
    List<Movimiento> findAll();
    List<Movimiento> findByUsuarioId(Long usuarioId);
}