package com.brendo.agendapro.domain.servico.vo;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class PrecoTest {

    @Test
    @DisplayName("Deve criar preco valido")
    void deveCriarPrecoValido() {
        var valor = new BigDecimal("10.5");
        Preco preco = new Preco(valor);

        assertEquals(preco.getValue(), valor);
    }

    @Test
    @DisplayName("nao deve aceitar preco nulo")
    void naoDeveAceitarPrecoNulo() {
        assertThrows(RuntimeException.class, () -> Preco.de(null));
    }

    @Test
    @DisplayName("Nao deve aceita preco com valor 0")
    void naoDeveAceitarPrecoZero() {
        var valor = new BigDecimal("0.0");
        assertThrows(RuntimeException.class, () -> {
            Preco.de(valor);
        });
    }

    @Test
    @DisplayName("Nao deve aceitar preco com valor negativo")
    void naoDeveAceitarPrecoNegativo() {
        var valor = new BigDecimal("-10.0");
        assertThrows(RuntimeException.class, () -> {
            Preco.de(valor);
        });
    }

    @Test
    @DisplayName("Preco com mesmo valor devem ser iguais")
    void precosComMesmoValorDevemSerIguais() {
        Preco preco1 = Preco.de(new BigDecimal("10.0"));
        Preco preco2 = Preco.de(new BigDecimal("10.00"));

        assertEquals(preco1, preco2);
    }

}