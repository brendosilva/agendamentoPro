package com.brendo.agendapro.domain.profissional.vo;

import com.brendo.agendapro.domain.cliente.vo.ClienteId;

import java.util.Objects;
import java.util.UUID;

public class ProfissionaId {
    private final UUID value;

    public ProfissionaId(UUID value) {

        if(value == null) {
            throw new IllegalArgumentException("id invalido");
        }

        if (value.equals(UUID.fromString("00000000-0000-0000-0000-000000000000"))){
            throw new IllegalArgumentException("id invalido");
        }
        this.value = value;
    }

    public static ProfissionaId generate () {
        UUID novoId = UUID.randomUUID();
        return new ProfissionaId(novoId);
    }

    public static ProfissionaId fromString(String id) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("ID não pode ser nulo ou vazio");
        }

        UUID uuid = UUID.fromString(id);
        return new ProfissionaId(uuid);
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof ProfissionaId profissionaId)) return false;
        return Objects.equals(value, profissionaId.value);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(value);
    }

    @Override
    public String toString() {
        return "ProfissioanalId{" +
                "value=" + value +
                '}';
    }
}
