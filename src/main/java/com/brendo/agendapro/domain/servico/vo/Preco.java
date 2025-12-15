package com.brendo.agendapro.domain.servico.vo;

import java.math.BigDecimal;


public final class Preco {
    private final BigDecimal value;

    public Preco(BigDecimal value) {
        if (value == null) throw new RuntimeException("Valor não pode ser nulo");
        if (value.signum() <= 0 ) throw new RuntimeException("Valor deve ser maior que zero");
        this.value = value;
    }

    public BigDecimal getValue() {
        return value;
    }

    public static Preco de (BigDecimal valor) {
        return new Preco(valor);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Preco)) return false;

        Preco preco = (Preco) o;
        return this.value.compareTo(preco.value) == 0;
    }

    @Override
    public int hashCode() {
        return value.stripTrailingZeros().hashCode();
    }

    @Override
    public String toString() {
        return "Preco{" +
                "value=" + value +
                '}';
    }
}
