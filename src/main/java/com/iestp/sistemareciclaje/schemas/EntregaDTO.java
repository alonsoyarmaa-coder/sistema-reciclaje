package com.iestp.sistemareciclaje.schemas;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.iestp.sistemareciclaje.modelo.Entrega;

public class EntregaDTO {

    private Integer id;
    private Integer clienteId;
    private String clienteNombre;
    private String tipo;
    private Double peso;
    private String fecha;

    public static EntregaDTO fromEntity(Entrega entrega) {
        EntregaDTO dto = new EntregaDTO();
        dto.id = entrega.getId();
        dto.clienteId = entrega.getCliente().getId();
        dto.clienteNombre = entrega.getCliente().getNombre();
        dto.tipo = entrega.getTipo();
        dto.peso = entrega.getPeso();
        dto.fecha = entrega.getFecha();
        return dto;
    }

    public Integer getId() { return id; }

    @JsonProperty("cliente_id")
    public Integer getClienteId() { return clienteId; }

    @JsonProperty("cliente_nombre")
    public String getClienteNombre() { return clienteNombre; }

    public String getTipo() { return tipo; }
    public Double getPeso() { return peso; }
    public String getFecha() { return fecha; }
}