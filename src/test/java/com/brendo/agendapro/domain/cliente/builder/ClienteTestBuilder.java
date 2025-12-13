package com.brendo.agendapro.domain.cliente.builder;

import com.brendo.agendapro.domain.cliente.entity.Cliente;
import com.brendo.agendapro.domain.cliente.enums.StatusCliente;
import com.brendo.agendapro.domain.cliente.vo.ClienteId;
import com.brendo.agendapro.domain.common.vo.CpfVO;
import com.brendo.agendapro.domain.common.vo.EmailVO;
import com.brendo.agendapro.domain.common.vo.NomeVO;
import com.brendo.agendapro.domain.common.vo.TelefoneVO;

import java.util.UUID;

public class ClienteTestBuilder {
    private ClienteId id = new ClienteId(UUID.randomUUID());
    private NomeVO nome = new NomeVO("Fulando");
    private EmailVO email = new EmailVO("fulando@fulando.com");
    private CpfVO cpf = new CpfVO("88899999967");
    private TelefoneVO telefone = new TelefoneVO("11988880000");
    private StatusCliente status = StatusCliente.ATIVO;

    public static ClienteTestBuilder umCliente(){
        return new ClienteTestBuilder();
    }

    public ClienteTestBuilder comStatus(StatusCliente status){
        this.status = status;
        return this;
    }
    

    public Cliente build() {
        return new Cliente(id, nome,email,cpf, telefone, status);
    }
}
