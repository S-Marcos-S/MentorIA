# Podcast da Aula — 12.1 - Determinante: Teorema de Laplace (Fundamentos)

- Matéria: Matemática
- Tema: Determinante: Teorema de Laplace
- Formato: Podcast 2 Apresentadores (Clara & Lucas)
- Duração estimada: 6 minutos

## Roteiro / transcrição

**Clara:** A regra de Sarrus resolve determinante de ordem três, mas e uma matriz quatro por quatro? Não existe regra de diagonais para ela. Precisamos de um método que quebre o problema grande em problemas menores.

**Lucas:** Esse método é o teorema de Laplace. Ele transforma o determinante de ordem n em determinantes de ordem n menos um. Quatro por quatro vira três por três, que a gente já sabe resolver.

**Clara:** Para isso, duas peças. A primeira é o menor complementar de um elemento: apaga a linha e a coluna dele, e calcula o determinante do que sobrou.

**Lucas:** A segunda peça é o cofator: é o menor complementar com um sinal que depende da posição. Se a soma dos índices é par, o sinal é positivo; se é ímpar, o sinal troca.

**Clara:** Os sinais formam um tabuleiro, começando com mais no canto superior esquerdo e alternando a cada passo, como num tabuleiro de xadrez.

**Lucas:** No exemplo da aula, o elemento da linha um, coluna dois tinha menor complementar menos cinco. Como um mais dois é três, ímpar, o cofator virou mais cinco.

**Clara:** Aí vem o teorema: o determinante é a soma dos produtos dos elementos de uma linha qualquer pelos respectivos cofatores. Qualquer linha, qualquer coluna, o resultado é o mesmo.

**Lucas:** Expandindo a matriz do exemplo pela primeira linha: dois vezes menos dois, mais um vezes cinco, mais três vezes menos vinte. Total: menos cinquenta e nove, igual ao Sarrus.

**Clara:** E aqui está a estratégia que economiza tempo: se um elemento da fila escolhida é zero, o termo dele some, e o cofator nem precisa ser calculado.

**Lucas:** Por isso a gente escolhe a linha ou coluna com mais zeros. No exemplo quatro por quatro, a primeira linha tinha dois zeros, e só precisamos de dois cofatores em vez de quatro.

**Clara:** No exemplo resolvido, a segunda coluna tinha três zeros e um cinco. O determinante inteiro virou cinco vezes um único cofator: cinco vezes menos oito, menos quarenta.

**Lucas:** As pegadinhas são esquecer o sinal do cofator, apagar a linha e a coluna trocadas, e tentar usar Sarrus numa matriz quatro por quatro, o que não vale.

**Clara:** Também não pode somar os cofatores sozinhos: o teorema soma cada elemento multiplicado pelo seu cofator. Sem o elemento, a conta está errada.

**Lucas:** E se uma linha inteira for zero, todos os termos se anulam e o determinante é zero, sem fazer conta nenhuma.

**Clara:** Resumindo: menor complementar é o determinante do que sobra, cofator é esse valor com o sinal do tabuleiro, e Laplace soma elemento vezes cofator ao longo da fila mais conveniente.

**Lucas:** Na próxima parte, a gente aprofunda as propriedades dos determinantes e as estratégias para matrizes maiores. Até lá!
