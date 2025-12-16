package com.brendo.agendapro.domain.agendamento.vo;

import com.brendo.agendapro.domain.cliente.vo.ClienteId;

import java.util.Objects;
import java.util.UUID;

public class AgendamentoId {
    private final UUID value;

    public AgendamentoId(UUID value) {

        if(value == null) {
            throw new IllegalArgumentException("id invalido");
        }

        if (value.equals(UUID.fromString("00000000-0000-0000-0000-000000000000"))){
            throw new IllegalArgumentException("id invalido");
        }
        this.value = value;
    }

    public static AgendamentoId generate () {
        UUID novoId = UUID.randomUUID();
        return new AgendamentoId(novoId);
    }

    public static AgendamentoId fromString(String id) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("ID não pode ser nulo ou vazio");
        }

        UUID uuid = UUID.fromString(id);
        return new AgendamentoId(uuid);
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof AgendamentoId agendamentoId)) return false;
        return Objects.equals(value, agendamentoId.value);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(value);
    }

    @Override
    public String toString() {
        return "AgendamentoId{" +
                "value=" + value +
                '}';
    }
}
