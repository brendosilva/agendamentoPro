package com.brendo.agendapro.domain.agendamento.entity;

import com.brendo.agendapro.domain.agendamento.enums.StatusAgendamento;
import com.brendo.agendapro.domain.agendamento.vo.AgendamentoId;
import com.brendo.agendapro.domain.agendamento.vo.Horario;
import com.brendo.agendapro.domain.cliente.entity.Cliente;
import com.brendo.agendapro.domain.cliente.vo.ClienteId;
import com.brendo.agendapro.domain.profissional.entity.Profissional;
import com.brendo.agendapro.domain.profissional.vo.ProfissionaId;
import com.brendo.agendapro.domain.servico.entity.Servico;
import com.brendo.agendapro.domain.servico.vo.Duracao;
import com.brendo.agendapro.domain.servico.vo.ServicoId;

import java.time.LocalDateTime;
import java.util.Objects;

public class Agendamento {

    private final AgendamentoId id;
    private final ClienteId clienteId;
    private final ProfissionaId profissionalId;
    private final ServicoId servicoId;
    private final Horario horario;


    private StatusAgendamento status;


    private final LocalDateTime createdAt;
    private LocalDateTime updateAt;
    private Agendamento( ClienteId clienteId, ProfissionaId profissionalId, ServicoId servicoId, Horario horario) {

        if (clienteId == null || profissionalId == null || servicoId == null) throw new RuntimeException("Dados obrigatório");

        this.id = AgendamentoId.generate();
        this.clienteId = clienteId;
        this.profissionalId = profissionalId;
        this.servicoId = servicoId;
        this.horario = horario;

        this.createdAt = LocalDateTime.now();
        this.updateAt = LocalDateTime.now();
        this.status = StatusAgendamento.AGENDADO;
    }

    public static Agendamento criarAgendamento(
            ClienteId clienteId,
            ProfissionaId profissionaId,
            ServicoId servicoId,
            Horario horario) {

        return new Agendamento(
                clienteId,
                profissionaId,
                servicoId,
                horario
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
                ", servicoId=" + servicoId +
                ", status=" + status +
                ", createdAt=" + createdAt +
                '}';
    }
}
