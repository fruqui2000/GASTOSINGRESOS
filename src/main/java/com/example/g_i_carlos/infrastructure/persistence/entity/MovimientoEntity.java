package com.example.g_i_carlos.infrastructure.persistence.entity;

import com.example.g_i_carlos.domain.model.Categoria;
import com.example.g_i_carlos.domain.model.Movimiento;
import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "movimientos")
public class MovimientoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String descripcion;
    private Double importe;

    @Enumerated(EnumType.STRING)
    private Categoria categoria;
    private LocalDate fecha;
    private Long usuarioId;

    public MovimientoEntity() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public Double getImporte() { return importe; }
    public void setImporte(Double importe) { this.importe = importe; }
    public Categoria getCategoria() { return categoria; }
    public void setCategoria(Categoria categoria) { this.categoria = categoria; }
    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }
    public Long getUsuarioId() { return usuarioId; }
    public void setUsuarioId(Long usuarioId) { this.usuarioId = usuarioId; }

    public Movimiento toDomain() {
        return new Movimiento(id, descripcion, importe, categoria, fecha, usuarioId);
    }

    public static MovimientoEntity fromDomain(Movimiento mov) {
        MovimientoEntity entity = new MovimientoEntity();
        entity.setId(mov.getId());
        entity.setDescripcion(mov.getDescripcion());
        entity.setImporte(mov.getImporte());
        entity.setCategoria(mov.getCategoria());
        entity.setFecha(mov.getFecha());
        entity.setUsuarioId(mov.getUsuarioId());
        return entity;
    }
}