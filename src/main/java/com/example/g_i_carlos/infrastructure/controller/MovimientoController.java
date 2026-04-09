package com.example.g_i_carlos.infrastructure.controller;

import com.example.g_i_carlos.application.dto.MovimientoDTO;
import com.example.g_i_carlos.application.service.MovimientoService;
import com.example.g_i_carlos.domain.model.Categoria;
import com.example.g_i_carlos.domain.model.Movimiento;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/movimientos")
@CrossOrigin(origins = "*")
public class MovimientoController {

    private final MovimientoService movimientoService;

    public MovimientoController(MovimientoService movimientoService) {
        this.movimientoService = movimientoService;
    }

    // Para el ADMIN: Obtiene todo
    @GetMapping
    public List<MovimientoDTO> obtenerTodos() {
        return movimientoService.obtenerTodos().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    // Para el usuario BÁSICO: Obtiene solo lo suyo
    @GetMapping("/usuario/{usuarioId}")
    public List<MovimientoDTO> obtenerPorUsuario(@PathVariable Long usuarioId) {
        return movimientoService.obtenerMovimientosPorUsuario(usuarioId).stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    // Obtener el saldo de un usuario concreto
    @GetMapping("/saldo/{usuarioId}")
    public ResponseEntity<Map<String, Double>> obtenerSaldoUsuario(@PathVariable Long usuarioId) {
        List<Movimiento> movimientos = movimientoService.obtenerMovimientosPorUsuario(usuarioId);
        Double saldo = movimientoService.calcularSaldo(movimientos);
        return ResponseEntity.ok(Map.of("saldo", saldo));
    }

    // Obtener el saldo total de la plataforma (Para el Admin)
    @GetMapping("/saldo")
    public ResponseEntity<Map<String, Double>> obtenerSaldoTotal() {
        List<Movimiento> movimientos = movimientoService.obtenerTodos();
        Double saldo = movimientoService.calcularSaldo(movimientos);
        return ResponseEntity.ok(Map.of("saldo", saldo));
    }

    // Crear movimiento (Básico)
    @PostMapping
    public ResponseEntity<Void> crear(@RequestBody MovimientoDTO dto) {
        Movimiento mov = toDomain(dto);
        movimientoService.crearMovimiento(mov);
        return ResponseEntity.ok().build();
    }

    // Modificar movimiento (Admin)
    @PutMapping("/{id}")
    public ResponseEntity<Void> modificar(@PathVariable Long id, @RequestBody MovimientoDTO dto) {
        Movimiento mov = toDomain(dto);
        movimientoService.modificarMovimiento(id, mov);
        return ResponseEntity.ok().build();
    }

    // Eliminar movimiento (Admin)
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        movimientoService.eliminarMovimiento(id);
        return ResponseEntity.ok().build();
    }

    // --- MÉTODOS AUXILIARES DE MAPEO ---

    private MovimientoDTO toDTO(Movimiento mov) {
        MovimientoDTO dto = new MovimientoDTO();
        dto.setId(mov.getId());
        dto.setDescripcion(mov.getDescripcion());
        dto.setImporte(mov.getImporte());
        dto.setCategoria(mov.getCategoria().name());
        dto.setFecha(mov.getFecha());
        dto.setUsuarioId(mov.getUsuarioId());
        return dto;
    }

    private Movimiento toDomain(MovimientoDTO dto) {
        Movimiento mov = new Movimiento();
        mov.setId(dto.getId());
        mov.setDescripcion(dto.getDescripcion());
        mov.setImporte(dto.getImporte());
        if (dto.getCategoria() != null) {
            mov.setCategoria(Categoria.valueOf(dto.getCategoria().toUpperCase()));
        }
        mov.setFecha(dto.getFecha());
        mov.setUsuarioId(dto.getUsuarioId());
        return mov;
    }
}