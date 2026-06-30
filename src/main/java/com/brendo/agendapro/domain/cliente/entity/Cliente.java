package com.brendo.agendapro.domain.cliente.entity;

import com.brendo.agendapro.domain.cliente.enums.StatusCliente;
import com.brendo.agendapro.domain.cliente.vo.ClienteId;
import com.brendo.agendapro.domain.common.vo.CpfVO;
import com.brendo.agendapro.domain.common.vo.EmailVO;
import com.brendo.agendapro.domain.common.vo.NomeVO;
import com.brendo.agendapro.domain.common.vo.TelefoneVO;
import org.springframework.cglib.core.Local;

import java.time.LocalDateTime;
import java.util.Objects;


public class Cliente {


    private final ClienteId id;

    private final NomeVO nome;

    private final EmailVO email;

    private final CpfVO cpf;

    private TelefoneVO telefone;

    private StatusCliente status;

    private final LocalDateTime createdAt;

    private LocalDateTime updateAt;

    public Cliente(ClienteId id, NomeVO nome, EmailVO email, CpfVO cpf, TelefoneVO telefone, StatusCliente status) {
        this.id = id;
        this.nome = nome;
        this.email = email;
        this.cpf = cpf;
        this.telefone = telefone;
        this.status = status;
        this.createdAt = LocalDateTime.now();
        this.updateAt = LocalDateTime.now();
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

    public ClienteId getId(){
        return id;
    }
    public NomeVO getNome() {
        return nome;
    }
    public EmailVO getEmail(){
        return email;
    }

    public StatusCliente getStatus () {
        return status;
    }

    public TelefoneVO getTelefone(){
        return telefone;
    }

    public LocalDateTime getUpdateAt() {
        return updateAt;
    }

    public void ativar () {
        if (this.status != StatusCliente.ATIVO){
            this.status = StatusCliente.ATIVO;
            this.updateAt = LocalDateTime.now();
            return;
        }
        throw new IllegalArgumentException("Cliente já ativo");
    }
    public void desativar () {
        if (this.status.equals(StatusCliente.ATIVO)){
            this.status = StatusCliente.INATIVO;
            this.updateAt = LocalDateTime.now();
            return;
        }

        throw new IllegalArgumentException("Cliente não pode ser desativado no estado atual");


    }
    public void bloquear () {
        if(this.status.equals(StatusCliente.BLOQUEADO)){
            return;
        }

        if(this.status.equals(StatusCliente.INATIVO)) {
            throw new RuntimeException("não é possivel bloquear usuario inativo");
        }
        this.status = StatusCliente.BLOQUEADO;
        this.updateAt =LocalDateTime.now();
    }

    public static Cliente criar( NomeVO nome,
                                 EmailVO email,
                                 CpfVO cpf,
                                 TelefoneVO telefone) {
        return new Cliente(
                ClienteId.generate(),
                nome,
                email,
                cpf,
                telefone,
                StatusCliente.ATIVO
        );
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Cliente cliente)) return false;
        return Objects.equals(id, cliente.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    @Override
    public String toString() {
        return "Cliente{" +
                "id=" + id +
                ", nome=" + nome +
                ", email=" + email +
                ", status=" + status +
                '}';
    }
}
