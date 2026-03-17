package br.com.coder.cm.modelo;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import br.com.coder.cm.excecao.ExplosaoException;


public class TabuleiroTeste {
	
	private Tabuleiro tabuleiro;
	
	@BeforeEach
	void Tabuleiro () {
		new Tabuleiro(7,7,7);
	}
	
	@Test
	void testeAlternarMarcacao() {
		tabuleiro.alternarMarcacao(5, 5);
	}
}
