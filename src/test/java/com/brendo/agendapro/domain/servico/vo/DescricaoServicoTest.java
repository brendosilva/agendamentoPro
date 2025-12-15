package com.brendo.agendapro.domain.servico.vo;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Random;
import java.util.stream.Collectors;
import java.util.stream.Collectors.*;

import static org.junit.jupiter.api.Assertions.*;

class DescricaoServicoTest {

    @Test
    @DisplayName("Deve gerar erro com valor nulo")
    void deveGerarErroComValorNulo(){
        String texto = null;
        assertThrows(RuntimeException.class, () -> DescricaoServico.descricao(texto));
    }

    @Test
    @DisplayName("Deve gerar erro com valor em branco")
    void deveGerarErroAoEnviarValorEmBranco(){
        String texto = " ";
        assertThrows(RuntimeException.class, () -> DescricaoServico.descricao(texto));
    }

    @Test
    @DisplayName("Deve gerar erro ao criar texto com menos de 5 caracteress")
    void deveGerarErroAoCriarTextoComMenosDeCincoCaractere(){
        String texto = "lua";

        assertThrows(RuntimeException.class, () -> DescricaoServico.descricao(texto));
    }

    @Test
    @DisplayName("Deve gerar erro ao criar texto com mais de 120 caractere")
    void deveGerarErroAoCriarTextoComMaisDe120Caractere() {
        int tamanho = 121;
        String caracteres= "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
        Random rand = new Random();
        String stringAleatoria = rand.ints(tamanho, 0, caracteres.length())
                .mapToObj(i -> String.valueOf(caracteres.charAt(i)))
                .collect(Collectors.joining());

        assertTrue(stringAleatoria.length() > 120);
        assertThrows(RuntimeException.class, () -> DescricaoServico.descricao(stringAleatoria));
    }

    @Test
    @DisplayName("Deve criar uma descricao valida")
    void deveCriarUmaDescricao() {
        String texto = "Trabalho com quimica";
        DescricaoServico descricao = new DescricaoServico(texto);

        assertEquals(texto, descricao.getValue() );
    }
}