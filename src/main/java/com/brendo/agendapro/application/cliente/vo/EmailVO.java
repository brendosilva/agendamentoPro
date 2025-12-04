package com.brendo.agendapro.application.cliente.vo;

import java.util.Objects;

public class EmailVO {

    private final String value;

    public EmailVO(String value) {
        if (value == null) {
            throw new IllegalArgumentException("Email não pode ser nulo");
        }

        value = value.trim();

        if(value.isBlank()) {
            throw new IllegalArgumentException("Nome não pode ser vazio");
        }

        if (!value.contains("@")){
            throw new IllegalArgumentException("Email invalido falta '@' ");
        }

        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof EmailVO emailVO)) return false;
        return Objects.equals(value, emailVO.value);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(value);
    }

    @Override
    public String toString() {
        return "EmailVO{" +
                "email='" + value + '\'' +
                '}';
    }
}
