package com.brendo.agendapro.application.cliente.dto;

public record CreateClientRequest(
        String name,
        String email,
        String cpf,
        String telefone
) {
}
