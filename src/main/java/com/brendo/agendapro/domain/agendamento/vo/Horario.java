package com.brendo.agendapro.domain.agendamento.vo;

import com.brendo.agendapro.domain.servico.vo.Duracao;

import java.time.LocalDateTime;
import java.util.Objects;

public class Horario {
    private final LocalDateTime inicio;
    private final Duracao duracao;

    public Horario(LocalDateTime inicio, Duracao duracao) {
        if (inicio == null || inicio.isBefore(LocalDateTime.now())) throw new RuntimeException("Inicio invalido");
        if (duracao == null ) throw new RuntimeException("Duração invalida");

        this.inicio = inicio;
        this.duracao = duracao;
    }
    public static Horario de (LocalDateTime inicio, Duracao duracao) {
        return new Horario(inicio, duracao);
    }

    public LocalDateTime inicio () {
        return this.inicio;
    }

    public LocalDateTime fim () {
        return this.inicio.plus(duracao.getValue());
    }

    public boolean conflitaCom(Horario outro) {
        return this.inicio.isBefore(outro.fim()) && fim().isAfter(outro.inicio());
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Horario horario)) return false;
        return Objects.equals(inicio, horario.inicio) && Objects.equals(duracao, horario.duracao);
    }

    @Override
    public int hashCode() {
        return Objects.hash(inicio, duracao);
    }

    @Override
    public String toString() {
        return "Horario{" +
                "inicio=" + inicio +
                ", duracao=" + duracao +
                '}';
    }
}
