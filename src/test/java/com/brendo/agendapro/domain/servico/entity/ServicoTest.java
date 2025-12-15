package com.brendo.agendapro.domain.servico.entity;

import com.brendo.agendapro.domain.servico.builder.ServicoTestBuilder;
import com.brendo.agendapro.domain.servico.enums.StatusServico;
import com.brendo.agendapro.domain.servico.vo.Preco;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class ServicoTest {

    @Test
    @DisplayName("Deve criar serviço valido")
    void deveCriarServicoValido(){
        Servico servico = ServicoTestBuilder
                .umServico()
                .build();

        assertNotNull(servico);
        assertDoesNotThrow(() ->
                ServicoTestBuilder.umServico().build()
        );
    }

    @Test
    @DisplayName("Deve desativar servico ativo")
    void deveDesativarServicoAtivo(){
        Servico servico = ServicoTestBuilder
                .umServico().build();
        servico.desativar();

        assertEquals(StatusServico.DESATIVADO, servico.getStatus());

    }

    @Test
    @DisplayName("Deve alterar update ao desativar")
    void deveAlterarUpdateAoDesativar(){
        Servico servico = ServicoTestBuilder
                .umServico().build();
        var antes = servico.getUpdateAt();
        servico.desativar();

        assertTrue(servico.getUpdateAt().isAfter(antes));

    }

    @Test
    @DisplayName("Deve alterar update ao ativar")
    void deveAlterarUpdateAoAtivar(){
        Servico servico = ServicoTestBuilder
                .umServico().comStatus(StatusServico.DESATIVADO).build();
        var antes = servico.getUpdateAt();
        servico.ativar();

        assertTrue(servico.getUpdateAt().isAfter(antes));
    }

    @Test
    @DisplayName("Deve ativar servico desativo")
    void deveAtivarServicoDesativado() {
        Servico servico = ServicoTestBuilder
                .umServico().comStatus(StatusServico.DESATIVADO).build();

        servico.ativar();

        assertEquals(StatusServico.ATIVO, servico.getStatus());

    }

    @Test
    @DisplayName("Deve gerar erro ao ativar serviço desativado")
    void deveGerarErroAoAtivarServicoAtivado() {
        Servico servico = ServicoTestBuilder
                .umServico().build();
        assertThrows(RuntimeException.class, servico::ativar);
    }

    @Test
    @DisplayName("Deve gerar erro ao desativar serviço desativado")
    void deveGerarErroAoDesativarServicoDesativo (){
        Servico servico = ServicoTestBuilder
                .umServico().comStatus(StatusServico.DESATIVADO).build();
        assertThrows(RuntimeException.class, servico::desativar);
    }

    @Test
    @DisplayName("Deve alterar preço")
    void deveAlterarPreco(){
        Preco novoPreco = Preco.de(BigDecimal.valueOf(10.2));
        Servico servico = ServicoTestBuilder.umServico().build();
        servico.AlterarPreco(novoPreco);
        assertEquals(servico.getPreco(), novoPreco);
    }
    @Test
    @DisplayName("Deve gerar erro ao alterar preço para nulo")
    void deveGerarErroAoAlterarPrecoParaNulo() {
        Servico servico = ServicoTestBuilder
                .umServico().build();
        assertThrows(RuntimeException.class, () -> servico.AlterarPreco(null));
    }
    @Test
    @DisplayName("Deve alterar update ao alterar preço")
    void deveAlterarUpdateAoAlterarPreco(){
        Preco novoPreco = Preco.de(BigDecimal.valueOf(10.2));
        Servico servico = ServicoTestBuilder.umServico().build();
        var antesUpdate = servico.getUpdateAt();
        servico.AlterarPreco(novoPreco);
        assertTrue(servico.getUpdateAt().isAfter(antesUpdate));

    }

}