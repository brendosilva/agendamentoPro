package com.brendo.agendapro.domain.servico.vo;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;

class DuracaoTest {

    @Test
    @DisplayName("Deve retorna erro se o valor for negativo")
    void deveRetornaErroSeOValorForNegativo() {
        assertThrows(RuntimeException.class, () -> Duracao.emMinutos(-3));
    }

    @Test
    @DisplayName("Deve retorna erro se o valor for zero")
    void deveRetornaErroSeOValorForZero() {
        assertThrows(RuntimeException.class, () -> Duracao.emMinutos(0));
    }


}