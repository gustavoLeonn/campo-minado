package br.com.coder.cm.modelo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import br.com.coder.cm.excecao.ExplosaoException;

public class CampoTeste {
	
	private Campo campo;
	
	@BeforeEach
	void iniciarCampo() {
		campo = new Campo(3, 3);
	}
	
	@Test
	void testeVizinhoDistanciaEsquerda() {
		Campo vizinho = new Campo(3, 2);
		
		boolean resultado = campo.adicionarVizinho(vizinho);
		
		assertTrue(resultado);
		
	}
	
	@Test
	void testeVizinhoDistanciaDireita() {
		Campo vizinho = new Campo(3, 4);
		
		boolean resultado = campo.adicionarVizinho(vizinho);
		
		assertTrue(resultado);
		
	}
	
	@Test
	void testeVizinhoDistanciaEmbaixo() {
		Campo vizinho = new Campo(4, 3);
		
		boolean resultado = campo.adicionarVizinho(vizinho);
		
		assertTrue(resultado);
		
	}
	
	@Test
	void testeVizinhoRealDistanciaEmCima() {
		Campo vizinho = new Campo(2, 3);
		
		boolean resultado = campo.adicionarVizinho(vizinho);
		
		assertTrue(resultado);
		
	}
	
	@Test
	void testeVizinhoDistanciaDiagonal() {
		Campo vizinho = new Campo(2, 2);
		
		boolean resultado = campo.adicionarVizinho(vizinho);
		
		assertTrue(resultado);
		
	}
	
	@Test
	void testeNaoVizinho() {
		Campo vizinho = new Campo(1, 1);
		
		boolean resultado = campo.adicionarVizinho(vizinho);
		
		assertFalse(resultado);
		
	}
	
	@Test
	void testeValorPadraoAtributoMarcado() {
		assertFalse(campo.isMarcado());
	}
	
	@Test
	void testeAlternarMarcacao() {
		campo.alternarMarcacao();
		assertTrue(campo.isMarcado());
	}
	
	@Test
	void testeAlternarMarcacaoDuasChamadas() {
		campo.alternarMarcacao();
		campo.alternarMarcacao();
		assertFalse(campo.isMarcado());
	}
	
	@Test
	void testeAbrirNaoMinadoNaoMarcado() {
		assertTrue(campo.abrir());
	}
	
	@Test
	void testeAbrirNaoMinadoMarcado() {
		campo.alternarMarcacao();
		assertFalse(campo.abrir());
		assertTrue(campo.isFechado());
	}
	
	@Test
	void testeAbrirMinadoMarcado() {
		campo.alternarMarcacao();
		campo.minar();
		assertFalse(campo.abrir());
		assertTrue(campo.isFechado());
	}
	
	@Test
	void testeAbrirMinadoNaoMarcado() {
		campo.minar();
		
		assertThrows(ExplosaoException.class, () -> {
			campo.abrir();
		});
	}
	
	@Test
	void testeAbrirComVizinhos1() {
		
		Campo campo22 = new Campo(2, 2);
		Campo campo11 = new Campo(1, 1);
		
		campo22.adicionarVizinho(campo11);
		
		campo.adicionarVizinho(campo22);
		campo.abrir();
		
		assertTrue(campo22.isAberto() && campo11.isAberto());
		
	}
	
	@Test
	void testeAbrirComVizinhos2() {
		
		Campo campo22 = new Campo(2, 2);
		Campo campo12 = new Campo(1, 2);
		campo12.minar();
		
		Campo campo11 = new Campo(1, 1);
		campo22.adicionarVizinho(campo11);
		campo22.adicionarVizinho(campo12);
		
		campo.adicionarVizinho(campo22);
		campo.abrir();
		
		assertTrue(campo22.isAberto() && campo11.isFechado());
		
	}
	
	@Test
	void testeStringMarcado() {
		Campo campo = new Campo(1,1);
		campo.alternarMarcacao();
		assertEquals("x", campo.toString());
	}
	
	@Test
	void testeStringAbertoMinado() {
		Campo campo = new Campo(1, 1);
		campo.minar();
		assertThrows(ExplosaoException.class, campo::abrir);
		assertEquals("*", campo.toString());
	}
	
	@Test
	void testeStringAbertoMinasNaVizinhanca() {
		Campo campo = new Campo(1, 1);
		Campo vizinho = new Campo(1, 2);
		vizinho.minar();
		campo.adicionarVizinho(vizinho);
		campo.abrir();
		assertEquals("1", campo.toString());
	}
	
	@Test
	void testeStringAberto() {
		Campo campo = new Campo(1, 1);
		campo.abrir();
		assertEquals(" ", campo.toString());
	}
	
	@Test
	void testeStringFechado() {
		Campo campo = new Campo(1, 1);
		campo.isFechado();
		assertEquals("?", campo.toString());
	}
	
	@Test
	void testeObjetivoAlcancado1() {
		Campo campo = new Campo(1, 1);
		campo.abrir();
		campo.naoMinado();
		assertTrue(campo.objetivoAlcancado());
	}
	
	@Test
	void testeObjetivoAlcancado2() {
		Campo campo = new Campo(1, 1);
		campo.minar();
		campo.alternarMarcacao();
		assertTrue(campo.objetivoAlcancado());
	}
	
	@Test
	void testeReinicio() {
		Campo campo = new Campo(1, 1);
		campo.minar();
		assertThrows(ExplosaoException.class, campo::abrir);
		Campo marcado = new Campo(1, 2);
		marcado.alternarMarcacao();
		
		campo.reiniciar();
		marcado.reiniciar();
		
		assertFalse(campo.isAberto());
		assertFalse(campo.isMinado());
		assertFalse(marcado.isMarcado());
	}
	
}
