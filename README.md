# Campo Minado no terminal

Implementação em Java com a interface de console separada das regras do jogo. O jogador escolhe uma célula para abrir ou marcar e pode iniciar outra partida depois do resultado.

## Como jogar

1. Importe o repositório no Eclipse em **File → Import → General → Existing Projects into Workspace**. O projeto usa JDK 21 e JUnit 5.
2. Abra [`src/Aplicacao.java`](src/Aplicacao.java) e selecione **Run As → Java Application**.
3. Informe a linha e a coluna separadas por vírgula, como `0,0`. Digite `1` para abrir a célula ou `2` para marcar ou desmarcar. Digite `sair` para encerrar.

## Testes unitários

Execute a pasta `test` no Eclipse em **Run As → JUnit Test**.

| Classe | Regras cobertas |
| --- | --- |
| [`CampoTeste`](test/br/com/coder/cm/modelo/CampoTeste.java) | Vizinhança, marcação, abertura de campos, explosão de mina, abertura em cascata, representação no console, objetivo da célula e reinício. |
| [`TabuleiroTeste`](test/br/com/coder/cm/modelo/TabuleiroTeste.java) | Alternância da marcação de uma célula por meio do tabuleiro. |
