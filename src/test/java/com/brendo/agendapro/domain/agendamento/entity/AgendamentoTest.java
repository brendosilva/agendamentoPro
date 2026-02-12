package com.brendo.agendapro.domain.agendamento.entity;

import com.brendo.agendapro.domain.agendamento.builder.AgendamentoTestBuilder;
import com.brendo.agendapro.domain.agendamento.enums.StatusAgendamento;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AgendamentoTest {

    @Test
    @DisplayName("Deve criar agendamento com status agendado")
    void deveCriarAgendamentoComStatusAgendado () {
        Agendamento agendamento = AgendamentoTestBuilder.umAgendamento().builder();
        assertEquals(StatusAgendamento.AGENDADO, agendamento.status());
    }

    @Test
    @DisplayName("Id não deve ser nulo")
    void idNaoDeveSerNulo () {
        var agendamento = AgendamentoTestBuilder.umAgendamento().builder();
        assertNotNull(agendamento.id());
    }

    @Test
    @DisplayName("Não deve criar agendamento com servico nulo")
    void naoDeveCriarAgendamentoComServicoNulo () {
        assertThrows(RuntimeException.class, () -> AgendamentoTestBuilder.umAgendamento().comServico(null).builder());
    }

    @Test
    @DisplayName("Não deve permitir cancelar agendamento finalizado")
    void naoDevePermitirCancelarAgendamentoFinalizado(){
        var agendamento = AgendamentoTestBuilder.umAgendamento().comStatus(StatusAgendamento.FINALIZADO).builder();

        assertThrows(RuntimeException.class, () -> agendamento.cancelar());
    }

    @Test
    @DisplayName("Não deve permitir cancelar agendamento cancelado")
    void naoDevePermitirCancelarAgendamentoCancelado() {
        var agendamento = AgendamentoTestBuilder.umAgendamento().comStatus(StatusAgendamento.CANCELADO).builder();
        assertThrows(RuntimeException.class, () -> agendamento.cancelar());
    }

    @Test
    @DisplayName("Não deve peritir finalizar agendamento cancelado")
    void naoDevePermitirFinalizarAgendamentoCancelado() {
        var agendamento = AgendamentoTestBuilder.umAgendamento().comStatus(StatusAgendamento.CANCELADO).builder();
        assertThrows(RuntimeException.class, () -> agendamento.finaizar());
    }

    @Test
    @DisplayName("Não deve permitir finalizar agendamento finalizado")
    void naoDevePermitirFinalizarAgendamentoFinalizado() {
        var agendamento = AgendamentoTestBuilder.umAgendamento().comStatus(StatusAgendamento.FINALIZADO).builder();
        assertThrows(RuntimeException.class, () -> agendamento.finaizar());
    }

    @Test
    @DisplayName("Deve finalizar um agendamento")
    void deveFinalizarUmAgendamento() {
        var agendamento = AgendamentoTestBuilder.umAgendamento().builder();
        agendamento.finaizar();
        assertEquals(StatusAgendamento.FINALIZADO, agendamento.status());
    }

    @Test
    @DisplayName("Deve cancelar um agendamento")
    void deveCancelarUmAgendamento() {
        var agendamento = AgendamentoTestBuilder.umAgendamento().builder();
        agendamento.cancelar();
        assertEquals(StatusAgendamento.CANCELADO, agendamento.status());
    }

}