package com.brendo.agendapro.application.cliente.repository;

import com.brendo.agendapro.domain.cliente.entity.Cliente;
import com.brendo.agendapro.domain.cliente.vo.ClienteId;
import com.brendo.agendapro.domain.common.vo.EmailVO;

import java.util.Optional;

public interface ClientRepository {
    Cliente save (Cliente cliente);
    Optional<Cliente> buscarPorId(ClienteId id);
    Optional<Cliente> buscarPorEmail(EmailVO email);
    Boolean existePorEmail(EmailVO email);
}
