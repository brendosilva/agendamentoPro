package com.brendo.agendapro.domain.servico.vo;


import java.util.Objects;
import java.util.UUID;

public class ServicoId {
    private final UUID value;

    public ServicoId(UUID value) {

        if(value == null) {
            throw new IllegalArgumentException("id invalido");
        }

        if (value.equals(UUID.fromString("00000000-0000-0000-0000-000000000000"))){
            throw new IllegalArgumentException("id invalido");
        }
        this.value = value;
    }

    public static ServicoId generate () {
        UUID novoId = UUID.randomUUID();
        return new ServicoId(novoId);
    }

    public static ServicoId fromString(String id) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("ID não pode ser nulo ou vazio");
        }

        UUID uuid = UUID.fromString(id);
        return new ServicoId(uuid);
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof ServicoId servicoId)) return false;
        return Objects.equals(value, servicoId.value);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(value);
    }

    @Override
    public String toString() {
        return "ServicoId{" +
                "value=" + value +
                '}';
    }
}
