import br.com.coder.cm.modelo.Tabuleiro;
import br.com.coder.cm.visao.TabuleiroConsole;

public class Aplicacao {
	public static void main(String[] args) {
		Tabuleiro tabuleiro = new Tabuleiro(7, 7, 7);
		
		new TabuleiroConsole(tabuleiro);
		
		System.out.println(tabuleiro);
	}
}
