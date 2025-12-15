package com.brendo.agendapro.domain.servico.entity;

import com.brendo.agendapro.domain.servico.enums.StatusServico;
import com.brendo.agendapro.domain.servico.vo.DescricaoServico;
import com.brendo.agendapro.domain.servico.vo.Duracao;
import com.brendo.agendapro.domain.servico.vo.Preco;
import com.brendo.agendapro.domain.servico.vo.ServicoId;

import java.time.LocalDateTime;
import java.util.Objects;

public class Servico {
    private final ServicoId id;
    private final DescricaoServico descricao;
    private final Duracao duracao;
    private  Preco preco;
    private final LocalDateTime createdAt;
    private LocalDateTime updateAt;
    private StatusServico status;


    public Servico(ServicoId id, DescricaoServico descricao, Duracao duracao, Preco preco, StatusServico status) {
        this.id = id;
        this.descricao = descricao;
        this.duracao = duracao;
        this.preco = preco;
        this.updateAt = LocalDateTime.now();
        this.createdAt = LocalDateTime.now();
        this.status =  status;
    }

    public void AlterarPreco (Preco preco) {
        if (preco == null) {
            throw new RuntimeException("o valor não pode ser nulo ");
        }

        this.preco = preco;
        this.updateAt = LocalDateTime.now();
    }

    public void desativar() {
        if (this.status.equals(StatusServico.ATIVO)) {
            this.status = StatusServico.DESATIVADO;
            this.updateAt = LocalDateTime.now();
            return;
        }

        throw new RuntimeException("Usuário já desativado");
    }

    public void ativar () {
        if (!this.status.equals(StatusServico.ATIVO)) {
            this.status = StatusServico.ATIVO;
            this.updateAt = LocalDateTime.now();
            return;
        }
        throw new RuntimeException("Cliente já ativo");

    }

    public StatusServico getStatus() {
        return status;
    }

    public LocalDateTime getUpdateAt(){
        return this.updateAt;
    }

    public Preco getPreco () {
        return this.preco;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Servico servico)) return false;
        return Objects.equals(id, servico.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    @Override
    public String toString() {
        return "Servico{" +
                "id=" + id +
                ", descricao=" + descricao +
                ", duracao=" + duracao +
                ", preco=" + preco +
                ", createdAt=" + createdAt +
                ", updateAt=" + updateAt +
                ", status=" + status +
                '}';
    }
}
