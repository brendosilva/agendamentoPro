package com.brendo.agendapro.application.cliente.usecase;

import com.brendo.agendapro.application.cliente.dto.ClientResponse;
import com.brendo.agendapro.application.cliente.dto.CreateClientRequest;
import com.brendo.agendapro.application.cliente.repository.ClientRepository;
import com.brendo.agendapro.domain.cliente.entity.Cliente;
import com.brendo.agendapro.domain.common.vo.CpfVO;
import com.brendo.agendapro.domain.common.vo.EmailVO;
import com.brendo.agendapro.domain.common.vo.NomeVO;
import com.brendo.agendapro.domain.common.vo.TelefoneVO;

public class CreateClientUseCase {

    private final ClientRepository clientRepository;

    public CreateClientUseCase(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }


    public ClientResponse execute (CreateClientRequest request) {
        EmailVO email = new EmailVO(request.email());
        if(clientRepository.existePorEmail(email)) {
            throw new IllegalArgumentException("Email já cadastrado");
        }

        NomeVO nome = new NomeVO(request.name());
        CpfVO cpf = new CpfVO(request.cpf());
        TelefoneVO telefone = new TelefoneVO(request.telefone());

        Cliente cliente = Cliente.criar(nome,email,cpf,telefone);
        cliente = clientRepository.save(cliente);

        return new ClientResponse(
              cliente.getId().getValue(),
              cliente.getNome().getValue(),
              cliente.getEmail().getValue(),
              cliente.getTelefone().getValue(),
                cliente.getStatus().name()

        );



    }
}
