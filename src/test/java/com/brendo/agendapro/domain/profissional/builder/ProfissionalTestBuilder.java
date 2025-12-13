package com.brendo.agendapro.domain.profissional.builder;


import com.brendo.agendapro.domain.common.vo.CpfVO;
import com.brendo.agendapro.domain.common.vo.EmailVO;
import com.brendo.agendapro.domain.common.vo.NomeVO;
import com.brendo.agendapro.domain.common.vo.TelefoneVO;
import com.brendo.agendapro.domain.profissional.entity.Profissional;
import com.brendo.agendapro.domain.profissional.enums.Especialidade;
import com.brendo.agendapro.domain.profissional.vo.ProfissionaId;

import java.util.UUID;

public class ProfissionalTestBuilder {
    private ProfissionaId id = new ProfissionaId(UUID.randomUUID());
    private NomeVO nome = new NomeVO("Fulando");
    private EmailVO email = new EmailVO("fulando@fulando.com");
    private CpfVO cpf = new CpfVO("88899999967");
    private TelefoneVO telefone = new TelefoneVO("11988880000");
    private Especialidade especialidade = Especialidade.BARBEIRO;

    public static ProfissionalTestBuilder umProfissional() {
        return new ProfissionalTestBuilder();
    }

    public ProfissionalTestBuilder comEspecialidade(Especialidade especialidade) {
        this.especialidade = especialidade;
        return this;
    }

    public Profissional build() {
        return new Profissional(id, nome, email, cpf, telefone, especialidade);
    }


}
