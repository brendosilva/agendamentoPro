package com.brendo.agendapro.domain.cliente.entity;

import com.brendo.agendapro.domain.cliente.builder.ClienteTestBuilder;
import com.brendo.agendapro.domain.cliente.enums.StatusCliente;
import com.brendo.agendapro.domain.common.vo.TelefoneVO;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class ClienteTest {

    @Test
    @DisplayName("Deve criar usuario ativo")
    void deveCriarUsuarioAtivo(){
        Cliente cliente = ClienteTestBuilder
                .umCliente()
                .comStatus(StatusCliente.ATIVO)
                .build();

        assertEquals(StatusCliente.ATIVO, cliente.getStatus());
    }
    @Test
    @DisplayName("Deve ativar usuario bloqueado")
    void deveAtivarUsuarioBloqueado() {
        Cliente cliente = ClienteTestBuilder
                .umCliente()
                .comStatus(StatusCliente.BLOQUEADO)
                .build();

        cliente.ativar();

        assertEquals(StatusCliente.ATIVO, cliente.getStatus());
    }

    @Test
    @DisplayName("Deve desativar um usuario ativo")
    void deveInativarUsuarioAtivo(){
        Cliente cliente = ClienteTestBuilder
                .umCliente()
                .comStatus(StatusCliente.ATIVO)
                .build();

        cliente.desativar();

        assertEquals(StatusCliente.INATIVO, cliente.getStatus());
    }
    @Test
    @DisplayName("Deve gerar erro ao desativar um usuário desativado")
    void deveGerarErroAoDesativarUsuarioJaDesativado() {
        Cliente cliente = ClienteTestBuilder
                .umCliente()
                .comStatus(StatusCliente.INATIVO)
                .build();


        assertThrows(IllegalArgumentException.class, cliente::desativar);
    }
    @Test
    @DisplayName("Deve bloquear usuario")
    void develoquearUmUsuario () {
        Cliente cliente = ClienteTestBuilder
                .umCliente()
                .comStatus(StatusCliente.ATIVO)
                .build();

        cliente.bloquear();

        assertEquals(StatusCliente.BLOQUEADO, cliente.getStatus());
    }

    @Test
    @DisplayName("Deve gerar erro ao bloquear usuario desativado")
    void deveGerarErroAoBloquearUsuarioDesativado() {
        Cliente cliente = ClienteTestBuilder
                .umCliente()
                .comStatus(StatusCliente.INATIVO)
                .build();

        assertThrows(RuntimeException.class, cliente::bloquear);
    }


    @Test
    @DisplayName("deve alterar uptade ao ativar usuario")
    void deveAlterarUpdateAtAoAtivarUsuario() {
        Cliente cliente = ClienteTestBuilder
                .umCliente()
                .comStatus(StatusCliente.INATIVO)
                .build();

        LocalDateTime antesUpdate = cliente.getUpdateAt();

        cliente.ativar();

        assertTrue(cliente.getUpdateAt().isAfter(antesUpdate));
    }

    @Test
    @DisplayName("deve alterar uptade ao desativar usuario")
    void deveAlterarUpdateDesativarUsuario() {
        Cliente cliente = ClienteTestBuilder
                .umCliente()
                .build();

        LocalDateTime antesUpdate = cliente.getUpdateAt();

        cliente.desativar();

        assertTrue(cliente.getUpdateAt().isAfter(antesUpdate));
    }

    @Test
    @DisplayName("deve alterar uptade ao bloquear usuario")
    void deveAlterarUpdateAtAoBloquearUsuario() {
        Cliente cliente = ClienteTestBuilder
                .umCliente()
                .comStatus(StatusCliente.ATIVO)
                .build();

        LocalDateTime antesUpdate = cliente.getUpdateAt();

        cliente.bloquear();

        assertTrue(cliente.getUpdateAt().isAfter(antesUpdate));
    }

    @Test
    @DisplayName("Deve ser possivel alterar telefone usuario")
    void deveSerPossivelAlterarTelefone() {
        TelefoneVO telefone = new TelefoneVO("11933336666");
        Cliente cliente = ClienteTestBuilder
                .umCliente()
                .build();
        cliente.alterarTelefone(telefone);
        assertEquals(telefone, cliente.getTelefone());
    }

    @Test
    @DisplayName("Deve gerar erro ao alterar telefone pelo antigo")
    void deveGerarErroAoAlterarTelefonePeloAntigo() {
        Cliente cliente = ClienteTestBuilder.umCliente().build();

        assertThrows(IllegalArgumentException.class, () -> cliente.alterarTelefone(cliente.getTelefone()));

    }

    @Test
    @DisplayName("Deve alterar update ao alterar o telefone usuario")
    void deveAlterarUpdateAoAlterarTelefone() {
        TelefoneVO telefone = new TelefoneVO("11933336666");
        Cliente cliente = ClienteTestBuilder
                .umCliente()
                .build();
        LocalDateTime antesUpdate = cliente.getUpdateAt();
        cliente.alterarTelefone(telefone);
        assertTrue(cliente.getUpdateAt().isAfter(antesUpdate));
    }


}