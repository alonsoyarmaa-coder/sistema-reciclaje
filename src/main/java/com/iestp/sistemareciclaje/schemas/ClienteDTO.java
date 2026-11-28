package com.iestp.sistemareciclaje.schemas;

import com.iestp.sistemareciclaje.modelo.Cliente;

public class ClienteDTO {

    private Integer id;
    private String nombre;
    private String telefono;
    private String email;

    public static ClienteDTO fromEntity(Cliente cliente) {
        ClienteDTO dto = new ClienteDTO();
        dto.id = cliente.getId();
        dto.nombre = cliente.getNombre();
        dto.telefono = cliente.getTelefono();
        dto.email = cliente.getEmail();
        return dto;
    }

    public Integer getId() { return id; }
    public String getNombre() { return nombre; }
    public String getTelefono() { return telefono; }
    public String getEmail() { return email; }
}