package com.brendo.agendapro.domain.agendamento.entity;

import com.brendo.agendapro.domain.agendamento.enums.StatusAgendamento;
import com.brendo.agendapro.domain.agendamento.vo.AgendamentoId;
import com.brendo.agendapro.domain.agendamento.vo.Horario;

import com.brendo.agendapro.domain.cliente.vo.ClienteId;

import com.brendo.agendapro.domain.profissional.vo.ProfissionaId;

import com.brendo.agendapro.domain.servico.entity.Servico;
import com.brendo.agendapro.domain.servico.vo.ServicoId;

import java.time.LocalDateTime;
import java.util.Objects;

public class Agendamento {

    private final AgendamentoId id;
    private final ClienteId clienteId;
    private final ProfissionaId profissionalId;
    private final Servico servico;
    private final Horario horario;


    private StatusAgendamento status;


    private final LocalDateTime createdAt;
    private LocalDateTime updateAt;
    private Agendamento( ClienteId clienteId, ProfissionaId profissionalId, Servico servico, Horario horario, StatusAgendamento status) {

        if (clienteId == null || profissionalId == null || servico == null) throw new RuntimeException("Dados obrigatório");

        this.id = AgendamentoId.generate();
        this.clienteId = clienteId;
        this.profissionalId = profissionalId;
        this.servico = servico;
        this.horario = horario;

        this.createdAt = LocalDateTime.now();
        this.updateAt = LocalDateTime.now();
        this.status = status != null ? status : StatusAgendamento.AGENDADO;
    }

    public static Agendamento criarAgendamento(
            ClienteId clienteId,
            ProfissionaId profissionaId,
            Servico servico,
            Horario horario,
            StatusAgendamento status) {

        return new Agendamento(
                clienteId,
                profissionaId,
                servico,
                horario,
                status
        );

    }

    public void cancelar() {
        if (this.status == StatusAgendamento.AGENDADO) {
            this.status = StatusAgendamento.CANCELADO;
            this.updateAt = LocalDateTime.now();
            return;
        }

        throw new RuntimeException("Agendamento não pode ser cancelado no status " + status);
    }

    public void finaizar() {
        if (this.status != StatusAgendamento.AGENDADO) {
            throw new RuntimeException("Agendamento não pode ser cancelado no status " + status);
        }

        this.status = StatusAgendamento.FINALIZADO;
        this.updateAt = LocalDateTime.now();
    }

    public StatusAgendamento status () {
        return this.status;
    }

    public AgendamentoId id (){
        return this.id;
    }



    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Agendamento that)) return false;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    @Override
    public String toString() {
        return "Agendamento{" +
                "id=" + id +
                ", clienteId=" + clienteId +
                ", profissionalId=" + profissionalId +
                ", servico=" + servico +
                ", status=" + status +
                ", createdAt=" + createdAt +
                '}';
    }
}
