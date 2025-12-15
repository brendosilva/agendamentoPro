package com.brendo.agendapro.domain.servico.builder;

import com.brendo.agendapro.domain.servico.entity.Servico;
import com.brendo.agendapro.domain.servico.enums.StatusServico;
import com.brendo.agendapro.domain.servico.vo.DescricaoServico;
import com.brendo.agendapro.domain.servico.vo.Duracao;
import com.brendo.agendapro.domain.servico.vo.Preco;
import com.brendo.agendapro.domain.servico.vo.ServicoId;

import java.math.BigDecimal;

public class ServicoTestBuilder {
    private ServicoId id = ServicoId.generate();
    private DescricaoServico descricao = DescricaoServico.descricao("novo serviço");
    private Duracao duracao = Duracao.emMinutos(45);
    private Preco preco = Preco.de(BigDecimal.valueOf(10.2));
    private StatusServico status = StatusServico.ATIVO;

    public static ServicoTestBuilder umServico() {
        return new ServicoTestBuilder();
    }

    public ServicoTestBuilder comStatus(StatusServico status) {
        this.status = status;
        return this;
    }

    public Servico build () {
        return new Servico(id, descricao, duracao, preco, status);
    }



}
