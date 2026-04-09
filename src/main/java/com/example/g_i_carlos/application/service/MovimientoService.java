package com.example.g_i_carlos.application.service;

import com.example.g_i_carlos.domain.model.Categoria;
import com.example.g_i_carlos.domain.model.Movimiento;
import com.example.g_i_carlos.domain.repository.MovimientoRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class MovimientoService {

    private final MovimientoRepository movimientoRepository;

    public MovimientoService(MovimientoRepository movimientoRepository) {
        this.movimientoRepository = movimientoRepository;
    }

    public void crearMovimiento(Movimiento movimiento) {
        // Regla: El sistema guarda la información JUNTO a la fecha actual

        // Nos aseguramos de que el importe sea siempre positivo
        movimiento.setImporte(Math.abs(movimiento.getImporte()));
        movimientoRepository.save(movimiento);
    }

    public void modificarMovimiento(Long id, Movimiento datosNuevos) {
        Movimiento existente = movimientoRepository.findById(id);
        if (existente != null) {
            // Regla: No podrá modificar la fecha, el resto sí
            existente.setDescripcion(datosNuevos.getDescripcion());
            existente.setImporte(Math.abs(datosNuevos.getImporte()));
            existente.setCategoria(datosNuevos.getCategoria());

            movimientoRepository.update(existente);
        }
    }

    public void eliminarMovimiento(Long id) {
        movimientoRepository.delete(id);
    }

    public List<Movimiento> obtenerMovimientosPorUsuario(Long usuarioId) {
        return movimientoRepository.findByUsuarioId(usuarioId);
    }

    public List<Movimiento> obtenerTodos() {
        return movimientoRepository.findAll();
    }

    // Lógica para calcular el saldo actual basado en la lista de movimientos
    public Double calcularSaldo(List<Movimiento> movimientos) {
        double saldo = 0.0;
        for (Movimiento mov : movimientos) {
            if (mov.getCategoria() == Categoria.INGRESO) {
                saldo += mov.getImporte();
            } else if (mov.getCategoria() == Categoria.GASTO) {
                saldo -= mov.getImporte();
            }
        }
        return saldo;
    }
}