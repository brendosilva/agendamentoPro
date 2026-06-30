package com.brendo.agendapro.application.cliente.dto;

import java.util.UUID;

public record ClientResponse(
        UUID id,
        String nome,
        String email,
        String telefone,
        String status
) {
}