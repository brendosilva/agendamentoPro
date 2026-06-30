package com.brendo.agendapro.domain.cliente.vo;

import java.util.Objects;
import java.util.UUID;

public class ClienteId {
    public UUID getValue() {
        return value;
    }

    private final UUID value;

    public ClienteId(UUID value) {

        if(value == null) {
            throw new IllegalArgumentException("id invalido");
        }

        if (value.equals(UUID.fromString("00000000-0000-0000-0000-000000000000"))){
            throw new IllegalArgumentException("id invalido");
        }
        this.value = value;
    }

    public static ClienteId generate () {
        UUID novoId = UUID.randomUUID();
        return new ClienteId(novoId);
    }

    public static ClienteId fromString(String id) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("ID não pode ser nulo ou vazio");
        }

        UUID uuid = UUID.fromString(id);
        return new ClienteId(uuid);
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof ClienteId clienteId)) return false;
        return Objects.equals(value, clienteId.value);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(value);
    }

    @Override
    public String toString() {
        return "ClienteId{" +
                "value=" + value +
                '}';
    }
}
