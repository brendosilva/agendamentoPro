package com.brendo.agendapro.domain.agendamento.vo;

import com.brendo.agendapro.domain.servico.vo.Duracao;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class HorarioTest {

    @Test
    @DisplayName("Deve criar horario valido")
    void deveCriarHorarioValido () {
        LocalDateTime inicio = LocalDateTime.now().plusHours(1);
        Duracao duracao = Duracao.emMinutos(30);

        Horario horario = Horario.de(inicio, duracao);

        assertEquals(inicio, horario.inicio());
    }

    @Test
    @DisplayName("Nao deve permitir inicio nulo")
    void naoDevePermitiInicioNulo() {
        Duracao duracao = Duracao.emMinutos(25);

        assertThrows(RuntimeException.class, () -> Horario.de(null, duracao));
    }

    @Test
    @DisplayName("Não deve permitir Duracao nulo")
    void naoDevePermitirDuracaoNulo() {
        LocalDateTime inicio = LocalDateTime.now().plusHours(1);
        assertThrows(RuntimeException.class, () -> Horario.de(inicio, null));
    }

    @Test
    @DisplayName("Deve calcular horario de fim")
    void deveCalcularHorarioDeFim () {
        LocalDateTime inicio = LocalDateTime.of(2026, 12,24, 19, 0, 0);
        Duracao duracao = Duracao.emMinutos(60);
        Horario horario = Horario.de(inicio, duracao);
        assertEquals(
                LocalDateTime.of(2026,12, 24, 20, 0, 0),
                horario.fim()
                );
    }

    @Test
    @DisplayName("Deve detectar conflito de horarios")
    void deveDetectarConflitoDeHorario( ) {
        Horario h1 = Horario.de(
                LocalDateTime.of(2026, 12, 24, 19, 30, 0),
                Duracao.emMinutos(30)
        );

        Horario h2 = Horario.de(
                LocalDateTime.of(2026, 12, 24, 19, 30, 0),
                Duracao.emMinutos(30)
        );

        assertTrue(h1.conflitaCom(h2));

    }

    @Test
    @DisplayName("Não deve detectar conflito quando não sobrepoe")
    void naoDeveDetectarConflitoQuandoNaoSobrepoe() {


        Horario h1 = Horario.de(
                LocalDateTime.of(2026, 12, 24, 19, 30, 0),
                Duracao.emMinutos(30)
        );

        Horario h2 = Horario.de(
                LocalDateTime.of(2026, 12, 24, 18, 30, 0),
                Duracao.emMinutos(30)
        );

        assertFalse(h1.conflitaCom(h2));
    }

}