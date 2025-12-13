package com.brendo.agendapro.domain.profissional.entity;

import com.brendo.agendapro.domain.common.vo.TelefoneVO;
import com.brendo.agendapro.domain.profissional.builder.ProfissionalTestBuilder;
import com.brendo.agendapro.domain.profissional.enums.Especialidade;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ProfissionalTest {

    @Test
    @DisplayName("Deve ser possivel alterar telefone do profissional")
    void alterarTelefone() {
        TelefoneVO novoTelefone = new TelefoneVO("11999967633");
        Profissional profissional = ProfissionalTestBuilder.umProfissional().build();
        var telefoneAntigo = profissional.getTelefone();
        profissional.alterarTelefone(novoTelefone);
        assertNotEquals(telefoneAntigo, profissional.getTelefone());
    }

    @Test
    @DisplayName("Deve alterar update ao alterar telefone do profissional")
    void deveAlterarUpdateAoAlterarTelefone() {
        TelefoneVO novoTelefone = new TelefoneVO("11999967633");
        Profissional profissional = ProfissionalTestBuilder.umProfissional().build();
        var antesUpdate = profissional.getUpdateAt();
        profissional.alterarTelefone(novoTelefone);
        assertTrue(profissional.getUpdateAt().isAfter(antesUpdate));
    }



    @Test
    @DisplayName("Deve ser possivel alterar especialidade do profissional")
    void alterarEspecialidade() {
        Profissional profissional = ProfissionalTestBuilder
                .umProfissional()
                .build();
        var especialidadeAntiga = profissional.getEspecialidade();
        profissional.alterarEspecialidade(Especialidade.CABEILEIREIRO);
        assertNotEquals(especialidadeAntiga, profissional.getEspecialidade());
    }

    @Test
    @DisplayName("Deve alterar update ao alterar especialidade do profissional")
    void deveAlterarUpdateAoAlterarEspecialidade() {
        Profissional profissional = ProfissionalTestBuilder
                .umProfissional()
                .build();
        var antesUpdate = profissional.getUpdateAt();
        profissional.alterarEspecialidade(Especialidade.CABEILEIREIRO);
        assertTrue(profissional.getUpdateAt().isAfter(antesUpdate));
    }
}