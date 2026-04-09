package com.example.g_i_carlos.infrastructure.persistence;

import com.example.g_i_carlos.domain.model.Movimiento;
import com.example.g_i_carlos.domain.repository.MovimientoRepository;
import com.example.g_i_carlos.infrastructure.persistence.entity.MovimientoEntity;
import com.example.g_i_carlos.infrastructure.persistence.repository.JpaMovimientoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.stream.Collectors;

@Repository
public class MovimientoRepositoryImpl implements MovimientoRepository {

    private final JpaMovimientoRepository jpaRepository;

    public MovimientoRepositoryImpl(JpaMovimientoRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public void save(Movimiento movimiento) {
        jpaRepository.save(MovimientoEntity.fromDomain(movimiento));
    }

    @Override
    public void update(Movimiento movimiento) {
        jpaRepository.save(MovimientoEntity.fromDomain(movimiento));
    }

    @Override
    public void delete(Long id) {
        jpaRepository.deleteById(id);
    }

    @Override
    public Movimiento findById(Long id) {
        return jpaRepository.findById(id)
                .map(MovimientoEntity::toDomain)
                .orElse(null);
    }

    @Override
    public List<Movimiento> findAll() {
        return jpaRepository.findAll().stream()
                .map(MovimientoEntity::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<Movimiento> findByUsuarioId(Long usuarioId) {
        return jpaRepository.findByUsuarioId(usuarioId).stream()
                .map(MovimientoEntity::toDomain)
                .collect(Collectors.toList());
    }
}