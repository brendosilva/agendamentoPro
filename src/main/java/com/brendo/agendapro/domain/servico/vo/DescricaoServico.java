package com.brendo.agendapro.domain.servico.vo;

import java.util.Objects;

public class DescricaoServico {
    private final String value;

    public DescricaoServico(String value) {
        if (value == null) throw new RuntimeException("Valor nulo");

        String texto = value.trim();

        if (texto.isBlank()) throw new RuntimeException("não pode ser branco");
        if(texto.length() < 5) throw new RuntimeException("Descricao pequena");
        if (texto.length() > 120) throw new RuntimeException("Descricao muito grande");
        this.value = texto;
    }

    public static DescricaoServico descricao(String value) {
        DescricaoServico descricaoServico = new DescricaoServico(value);
        return descricaoServico;
    }

    public String getValue() {
        return value;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof DescricaoServico that)) return false;
        return Objects.equals(value, that.value);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(value);
    }

    @Override
    public String toString() {
        return "DescricaoServico{" +
                "value='" + value + '\'' +
                '}';
    }
}
