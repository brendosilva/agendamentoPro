package com.brendo.agendapro.domain.agendamento.builder;

import com.brendo.agendapro.domain.agendamento.vo.AgendamentoId;
import com.brendo.agendapro.domain.cliente.entity.Cliente;
import com.brendo.agendapro.domain.profissional.entity.Profissional;
import com.brendo.agendapro.domain.servico.entity.Servico;

public class AgendamentoTestBuilder {
    private AgendamentoId id = AgendamentoId.generate();
    private Cliente cliente;
    private Profissional profissional;
    private Servico servico;


}
