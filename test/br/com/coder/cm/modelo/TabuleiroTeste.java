package br.com.coder.cm.modelo;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TabuleiroTeste {
	
	private Tabuleiro tabuleiro;
	
	@BeforeEach
	void iniciarTabuleiro() {
		tabuleiro = new Tabuleiro(7, 7, 7);
	}
	
	@Test
	void testeAlternarMarcacao() {
		String tabuleiroInicial = tabuleiro.toString();
		tabuleiro.alternarMarcacao(5, 5);
		String linhaMarcada = tabuleiro.toString().split("\\R")[6];
		assertEquals("5  ?  ?  ?  ?  ?  x  ? ", linhaMarcada);
		tabuleiro.alternarMarcacao(5, 5);
		assertEquals(tabuleiroInicial, tabuleiro.toString());
	}
}
