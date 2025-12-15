package com.brendo.agendapro.domain.servico.vo;

import java.time.Duration;

public class Duracao {
    private final Duration value;

    public Duracao(Duration value) {
        if (value == null) throw new RuntimeException("Não pode ser nulo");
        if (value.isZero()) throw new RuntimeException("não pode ser 0 ");
        if (value.isNegative()) throw new RuntimeException("Não pode ser negativo");
        this.value = value;
    }

    public static Duracao emMinutos(long minutos) {
        Duration duration = Duration.ofMinutes(minutos);
        return new Duracao(duration);
    }

    public static Duracao emHoras(long horas) {
        Duration duration = Duration.ofHours(horas);
        return new Duracao(duration);
    }

    public Duration getValue() {
        return value;
    }
}
