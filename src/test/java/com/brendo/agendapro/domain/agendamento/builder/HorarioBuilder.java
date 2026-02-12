package com.brendo.agendapro.domain.agendamento.builder;

import com.brendo.agendapro.domain.agendamento.vo.Horario;
import com.brendo.agendapro.domain.servico.vo.Duracao;

import java.time.LocalDateTime;

public class HorarioBuilder {
    private LocalDateTime inicio = LocalDateTime.of(2026, 12, 24, 15, 0, 0);
    private  Duracao duracao = Duracao.emMinutos(30);

    public static Horario umHorario(){
        return new HorarioBuilder().build();
    }

    public HorarioBuilder comInicio(LocalDateTime inicio) {
        this.inicio = inicio;
        return this;
    }

    public HorarioBuilder comDuracao(Duracao duracao) {
        this.duracao = duracao;
        return this;
    }

    public Horario build () {
        return Horario.de(inicio, duracao);
    }
}
