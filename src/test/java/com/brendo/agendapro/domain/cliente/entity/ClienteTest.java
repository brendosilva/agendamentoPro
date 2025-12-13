package com.brendo.agendapro.domain.cliente.entity;

import com.brendo.agendapro.domain.cliente.builder.ClienteTestBuilder;
import com.brendo.agendapro.domain.cliente.enums.StatusCliente;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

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


}