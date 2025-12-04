package com.brendo.agendapro.application.cliente.vo;

import java.util.Objects;

public class NomeVO {

    private final String value;

    public NomeVO(String value) {

        if (value == null) {
           throw new IllegalArgumentException("Nome não pode ser nulo");
        }

        value = value.trim();

        if(value.isBlank()) {
            throw new IllegalArgumentException("Nome não pode ser vazio");
        }

        if (value.length() <= 2) {
            throw new IllegalArgumentException("Nome muito curto");
        }
        if (value.length() > 50 ){
            throw new IllegalArgumentException("Nome muito longo");
        }

        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof NomeVO nomeVO)) return false;
        return Objects.equals(value, nomeVO.value);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(value);
    }

    @Override
    public String toString() {
        return "NomeVO{" +
                "value='" + value + '\'' +
                '}';
    }
}
