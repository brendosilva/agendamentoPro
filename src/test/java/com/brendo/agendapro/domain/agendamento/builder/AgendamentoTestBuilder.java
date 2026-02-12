package com.brendo.agendapro.domain.agendamento.builder;

import com.brendo.agendapro.domain.agendamento.entity.Agendamento;
import com.brendo.agendapro.domain.agendamento.enums.StatusAgendamento;
import com.brendo.agendapro.domain.agendamento.vo.AgendamentoId;
import com.brendo.agendapro.domain.agendamento.vo.Horario;

import com.brendo.agendapro.domain.cliente.vo.ClienteId;

import com.brendo.agendapro.domain.profissional.vo.ProfissionaId;

import com.brendo.agendapro.domain.servico.builder.ServicoTestBuilder;
import com.brendo.agendapro.domain.servico.entity.Servico;


public class AgendamentoTestBuilder {
    private AgendamentoId id = AgendamentoId.generate();

    private StatusAgendamento status = StatusAgendamento.AGENDADO;

    private ClienteId clienteId = ClienteId.generate();
    private ProfissionaId profissionalId = ProfissionaId.generate();

    private Servico servico = ServicoTestBuilder.umServico().build();
    private Horario horario = HorarioBuilder.umHorario();



    public static AgendamentoTestBuilder umAgendamento() {
        return new AgendamentoTestBuilder();
    }

    public AgendamentoTestBuilder comServico(Servico servico) {
        this.servico = servico;
        return this;
    }

    public AgendamentoTestBuilder comStatus(StatusAgendamento status){
        this.status = status;
        return this;
    }

    public AgendamentoTestBuilder comHorario(Horario horario) {
        this.horario = horario;
        return this;
    }



    public Agendamento builder () {
        return Agendamento.criarAgendamento(
                clienteId,
                profissionalId,
                servico,
                horario,
                status
        );
    }




}
