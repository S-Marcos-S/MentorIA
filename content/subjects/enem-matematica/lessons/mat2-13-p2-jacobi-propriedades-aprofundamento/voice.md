# Podcast da Aula — 13.2 - Teorema de Jacobi e Propriedades (Aprofundamento)

- Matéria: Matemática
- Tema: Teorema de Jacobi e Propriedades
- Formato: Podcast 2 Apresentadores (Clara & Lucas)
- Duração estimada: 6 minutos

## Roteiro / transcrição

**Clara:** Pense no determinante como uma área com sinal: em ordem dois, ele mede a área do paralelogramo formado pelas colunas da matriz, e o sinal mostra a orientação.

**Lucas:** E aí vem o cisalhamento: deslize o lado de cima do paralelogramo paralelamente à base. A forma inclina, mas a base e a altura não mudam, então a área continua a mesma.

**Clara:** Esse deslizamento é o Teorema de Jacobi: somar a uma fila um múltiplo de outra fila paralela não altera o determinante. Fila, aqui, é linha ou coluna.

**Lucas:** A fila de origem fica intacta, só a de destino muda. E dá para somar uma combinação de várias outras filas de uma vez, porque é só aplicar o teorema em sequência.

**Clara:** Por que funciona? Porque o determinante se separa em duas parcelas: o original, mais um múltiplo de um determinante com duas filas iguais, que vale zero.

**Lucas:** Mas atenção ao coeficiente da fila de destino: ele precisa continuar sendo um. Se a operação dobra a própria fila e ainda soma outra, o determinante dobra junto.

**Clara:** Antes de Jacobi, o painel básico: transposta tem o mesmo determinante, fila nula zera tudo, e filas iguais ou proporcionais também dão determinante zero.

**Lucas:** Se uma fila é combinação linear das outras, o determinante é zero também. Jacobi explica: subtraia a combinação dela e sobra uma fila de zeros.

**Clara:** Trocar duas filas paralelas de posição inverte o sinal. Multiplicar uma única fila por um número multiplica o determinante por esse número.

**Lucas:** E multiplicar a matriz inteira é outra história: cada fila ganha o fator, então numa matriz de ordem três o determinante ganha o fator elevado ao cubo.

**Clara:** Matriz triangular é o destino feliz: o determinante vira simplesmente o produto dos elementos da diagonal principal.

**Lucas:** Tem ainda o Teorema de Binet: o determinante do produto é o produto dos determinantes. E o da inversa é o inverso do determinante original.

**Clara:** O que não existe é fórmula para o determinante da soma de duas matrizes. Determinante não distribui sobre a soma, e essa é uma pegadinha clássica.

**Lucas:** Na prática, Jacobi serve para criar zeros: escolha um pivô conveniente, de preferência um ou menos um, e cancele os elementos abaixo da diagonal.

**Clara:** Enquanto triangulariza, mantenha um livro-caixa: cada troca de filas inverte o sinal, e cada fila multiplicada entra como fator na conta final.

**Lucas:** No exemplo da aula, duas trocas se cancelaram, os zeros vieram por Jacobi, e o produto da diagonal entregou o determinante igual a três.

**Clara:** Resumo das pegadinhas: confundir uma fila com a matriz inteira, esquecer o sinal das trocas e aplicar Jacobi com coeficiente diferente de um no destino.

**Lucas:** Confira o livro-caixa antes de marcar a alternativa, e o determinante sai sem Sarrus. Até a próxima aula!
