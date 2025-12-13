package com.brendo.agendapro.domain.profissional.entity;

import com.brendo.agendapro.domain.common.vo.CpfVO;
import com.brendo.agendapro.domain.common.vo.EmailVO;
import com.brendo.agendapro.domain.common.vo.NomeVO;
import com.brendo.agendapro.domain.common.vo.TelefoneVO;
import com.brendo.agendapro.domain.profissional.enums.Especialidade;
import com.brendo.agendapro.domain.profissional.vo.ProfissionaId;

import java.time.LocalDateTime;
import java.util.Objects;

public class Profissional {
    private final ProfissionaId profissionaId;
    private final NomeVO nome;
    private final EmailVO email;
    private final CpfVO cpf;
    private  TelefoneVO telefone;
    private  Especialidade especialidade;

    private final LocalDateTime createdAt;
    private LocalDateTime updateAt;

    public Profissional(ProfissionaId profissionaId, NomeVO nome, EmailVO email, CpfVO cpf, TelefoneVO telefone, Especialidade especialidade) {
        this.profissionaId = profissionaId;
        this.nome = nome;
        this.email = email;
        this.cpf = cpf;
        this.telefone = telefone;
        this.especialidade = especialidade;

        this.createdAt = LocalDateTime.now();
        this.updateAt = LocalDateTime.now();
    }

    public TelefoneVO getTelefone() {
        return telefone;
    }

    public Especialidade getEspecialidade() {
        return especialidade;
    }

    public LocalDateTime getUpdateAt() {
        return updateAt;
    }

    public void alterarTelefone(TelefoneVO telefoneNovo) {
        if (telefoneNovo == null ){
            throw new IllegalArgumentException("Telefone não pode ser nulo");
        }
        if (telefoneNovo.equals(telefone)){
            throw new IllegalArgumentException("Telefone não pode ser igual o antigo");
        }
        this.telefone = telefoneNovo;
        this.updateAt = LocalDateTime.now();
    }

    public void alterarEspecialidade(Especialidade especialidadeNovo) {
        if (especialidadeNovo == null) throw new IllegalArgumentException("Valor não deve ser nulo");
        this.especialidade = especialidadeNovo;
        this.updateAt = LocalDateTime.now();
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Profissional that)) return false;
        return Objects.equals(profissionaId, that.profissionaId);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(profissionaId);
    }

    @Override
    public String toString() {
        return "Profissional{" +
                "profissionaId=" + profissionaId +
                ", nome=" + nome +
                ", email=" + email +
                ", especialidade=" + especialidade +
                '}';
    }
}
