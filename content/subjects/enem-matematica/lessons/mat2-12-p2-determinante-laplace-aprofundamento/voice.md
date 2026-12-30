# Podcast da Aula — 12.2 - Determinante: Teorema de Laplace (Aprofundamento)

- Matéria: Matemática
- Tema: Determinante: Teorema de Laplace
- Formato: Podcast 2 Apresentadores (Clara & Lucas)
- Duração estimada: 6 minutos

## Roteiro / transcrição

**Clara:** A regra de Sarrus resolve o determinante de ordem três, mas para por aí. Na ordem quatro, não existe desenho de diagonais que funcione.

**Lucas:** Quem resolve é o teorema de Laplace: ele desmonta o determinante grande em determinantes menores, um tamanho por vez, até chegar na ordem dois ou um.

**Clara:** A primeira peça é o menor complementar: apague a linha e a coluna do elemento e calcule o determinante do que sobrou.

**Lucas:** A segunda peça é o cofator, que é esse menor com um sinal. Se a soma dos índices é par, o sinal é positivo; se é ímpar, troca.

**Clara:** Os sinais formam um tabuleiro que começa com mais no canto superior esquerdo e alterna a cada passo, igual a um tabuleiro de xadrez.

**Lucas:** O teorema diz o seguinte: escolha qualquer linha ou coluna, multiplique cada elemento pelo seu cofator e some tudo. Isso é o determinante.

**Clara:** Qualquer fila serve, e é aí que mora a estratégia: escolha a fila com mais zeros, porque cada zero apaga um termo inteiro da soma.

**Lucas:** Se a fila tem três zeros numa matriz de ordem quatro, sobra um termo só, e o problema vira um determinante de ordem três.

**Clara:** E se não houver zero nenhum, dá para fabricar: somar a uma fila um múltiplo de outra fila paralela não muda o determinante. É o teorema de Jacobi.

**Lucas:** Só cuidado para não trocar duas filas de lugar nesse processo, porque a troca inverte o sinal do resultado final.

**Clara:** Casos extremos confirmam a força do método: numa matriz triangular, o determinante é só o produto dos elementos da diagonal principal.

**Lucas:** E se uma fila inteira é nula, a expansão por ela dá zero de imediato, sem conta nenhuma.

**Clara:** Tem ainda um detalhe fino: elementos de uma fila multiplicados pelos cofatores de outra fila paralela somam sempre zero.

**Lucas:** Na mesma fila, a soma é o determinante; em filas diferentes, é zero. Confundir as duas é uma pegadinha clássica.

**Clara:** Os cofatores também se organizam numa matriz, e a transposta dela é a adjunta, que é a base da fórmula da matriz inversa.

**Lucas:** Nas pegadinhas, a campeã é aplicar Sarrus na ordem quatro. A segunda é esquecer o sinal do cofator nas posições de soma ímpar.

**Clara:** E a terceira é escolher a primeira linha por hábito, quando outra fila cheia de zeros resolveria em um termo só.

**Lucas:** Resumo: fila mais vazia, sinais do tabuleiro e cada termo sendo elemento vezes cofator da mesma posição. Até a próxima aula!
