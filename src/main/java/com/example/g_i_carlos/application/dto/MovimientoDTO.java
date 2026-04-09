package com.example.g_i_carlos.application.dto;

import java.time.LocalDate;

public class MovimientoDTO {
    private Long id;
    private String descripcion;
    private Double importe;
    private String categoria; // Lo recibimos/enviamos como texto ("INGRESO" o "GASTO")
    private LocalDate fecha;
    private Long usuarioId;

    public MovimientoDTO() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public Double getImporte() { return importe; }
    public void setImporte(Double importe) { this.importe = importe; }
    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }
    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }
    public Long getUsuarioId() { return usuarioId; }
    public void setUsuarioId(Long usuarioId) { this.usuarioId = usuarioId; }
}