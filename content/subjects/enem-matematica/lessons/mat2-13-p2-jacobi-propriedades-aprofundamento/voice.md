# Aula em Voz — 13.2 - Teorema de Jacobi e Propriedades (Aprofundamento)

- Matéria: Matemática
- Tema: Teorema de Jacobi e Propriedades
- Formato: Aula em voz narrada (voz única)
- Duração estimada: 6 minutos

## Roteiro / transcrição

Pense no determinante como uma área com sinal: em ordem dois, ele mede a área do paralelogramo formado pelas colunas da matriz, e o sinal mostra a orientação.

E aí vem o cisalhamento: deslize o lado de cima do paralelogramo paralelamente à base. A forma inclina, mas a base e a altura não mudam, então a área continua a mesma.

Esse deslizamento é o Teorema de Jacobi: somar a uma fila um múltiplo de outra fila paralela não altera o determinante. Fila, aqui, é linha ou coluna.

A fila de origem fica intacta, só a de destino muda. E dá para somar uma combinação de várias outras filas de uma vez, porque é só aplicar o teorema em sequência.

Por que funciona? Porque o determinante se separa em duas parcelas: o original, mais um múltiplo de um determinante com duas filas iguais, que vale zero.

Mas atenção ao coeficiente da fila de destino: ele precisa continuar sendo um. Se a operação dobra a própria fila e ainda soma outra, o determinante dobra junto.

Antes de Jacobi, o painel básico: transposta tem o mesmo determinante, fila nula zera tudo, e filas iguais ou proporcionais também dão determinante zero.

Se uma fila é combinação linear das outras, o determinante é zero também. Jacobi explica: subtraia a combinação dela e sobra uma fila de zeros.

Trocar duas filas paralelas de posição inverte o sinal. Multiplicar uma única fila por um número multiplica o determinante por esse número.

E multiplicar a matriz inteira é outra história: cada fila ganha o fator, então numa matriz de ordem três o determinante ganha o fator elevado ao cubo.

Matriz triangular é o destino feliz: o determinante vira simplesmente o produto dos elementos da diagonal principal.

Tem ainda o Teorema de Binet: o determinante do produto é o produto dos determinantes. E o da inversa é o inverso do determinante original.

O que não existe é fórmula para o determinante da soma de duas matrizes. Determinante não distribui sobre a soma, e essa é uma pegadinha clássica.

Na prática, Jacobi serve para criar zeros: escolha um pivô conveniente, de preferência um ou menos um, e cancele os elementos abaixo da diagonal.

Enquanto triangulariza, mantenha um livro-caixa: cada troca de filas inverte o sinal, e cada fila multiplicada entra como fator na conta final.

No exemplo da aula, duas trocas se cancelaram, os zeros vieram por Jacobi, e o produto da diagonal entregou o determinante igual a três.

Resumo das pegadinhas: confundir uma fila com a matriz inteira, esquecer o sinal das trocas e aplicar Jacobi com coeficiente diferente de um no destino.

Confira o livro-caixa antes de marcar a alternativa, e o determinante sai sem Sarrus. Até a próxima aula!
