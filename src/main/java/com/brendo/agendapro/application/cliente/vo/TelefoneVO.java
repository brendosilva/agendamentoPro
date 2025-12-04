package com.brendo.agendapro.application.cliente.vo;

import java.util.Objects;

public class TelefoneVO {

    private final String value;

    public TelefoneVO(String value) {
        if (value == null) {
            throw new IllegalArgumentException("Nome não pode ser nulo");
        }
        value = value.trim();
        value = value.replace("\\D", "");

        if(value.isBlank()) {
            throw new IllegalArgumentException("telefone não pode ser vazio");
        }

        if (value.length() != 11) {
            throw new IllegalArgumentException("Telefone invalido");
        }

        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof TelefoneVO that)) return false;
        return Objects.equals(value, that.value);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(value);
    }

    @Override
    public String toString() {
        return "TelefoneVO{" +
                "value='" + value + '\'' +
                '}';
    }
}
