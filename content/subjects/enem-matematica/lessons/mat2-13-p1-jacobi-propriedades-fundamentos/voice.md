# Podcast da Aula — 13.1 - Teorema de Jacobi e Propriedades (Fundamentos)

- Matéria: Matemática
- Tema: Teorema de Jacobi e Propriedades
- Formato: Podcast 2 Apresentadores (Clara & Lucas)
- Duração estimada: 6 minutos

## Roteiro / transcrição

**Clara:** Antes de sair calculando determinante por Sarrus, vale olhar a estrutura da matriz. Às vezes uma linha é proporcional a outra, ou dá para criar zeros e simplificar tudo. As propriedades dos determinantes são esses atalhos.

**Lucas:** E a estrela da aula é o Teorema de Jacobi: somar a uma fila um múltiplo de outra fila paralela não altera o determinante. Fila é linha ou coluna, e paralelas são duas linhas ou duas colunas.

**Clara:** Geometricamente, é um cisalhamento: desliza um lado do paralelogramo paralelamente à base, a forma muda, mas a área, que é o determinante, continua a mesma.

**Lucas:** Num exemplo dois por dois, com três, um na primeira linha e cinco, dois na segunda, o determinante vale um. Subtraindo três vezes a segunda coluna da primeira, aparece um zero e o determinante continua um.

**Clara:** Repare nos detalhes: a fila de referência fica intacta e a fila alterada entra com coeficiente um. Ela é somada, não multiplicada.

**Lucas:** Três situações anulam o determinante na hora: fila só de zeros, duas filas paralelas iguais ou proporcionais, e uma fila que é combinação linear das outras.

**Clara:** Trocar duas filas de posição é diferente: não anula, mas inverte o sinal. Se o determinante era cinco, depois da troca vira menos cinco. E trocar duas vezes devolve o sinal original.

**Lucas:** Multiplicar uma única fila por um número multiplica o determinante por esse número. Mas cuidado: multiplicar a matriz inteira de ordem três por dois multiplica o determinante por dois ao cubo, ou seja, por oito.

**Clara:** A transposta mantém o determinante, e é por isso que tudo o que vale para linhas vale também para colunas.

**Lucas:** Numa matriz triangular, com zeros abaixo ou acima da diagonal, o determinante é só o produto da diagonal principal. Os outros elementos nem entram na conta.

**Clara:** E o Teorema de Binet cuida do produto: o determinante de A vezes B é o determinante de A vezes o determinante de B. Para a soma, não existe regra parecida.

**Lucas:** A pegadinha mais comum é achar que dois L dois menos L um é Jacobi. Não é: a linha alvo entrou multiplicada por dois, então o determinante dobra.

**Clara:** Outra pegadinha é somar linha com coluna. Jacobi exige filas paralelas: linha com linha, coluna com coluna.

**Lucas:** No exemplo da aula, a matriz um, dois, três; dois, cinco, quatro; três, quatro, sete foi simplificada subtraindo múltiplos da primeira linha das outras duas, criando zeros na primeira coluna.

**Clara:** Depois, somando duas vezes a segunda linha à terceira, a matriz ficou triangular, com diagonal um, um e menos seis.

**Lucas:** O produto da diagonal dá menos seis, que é o determinante, sem nenhuma correção de sinal, porque só usamos Jacobi.

**Clara:** Resumindo: Jacobi e transposta mantêm, troca de filas inverte o sinal, fila multiplicada multiplica o determinante e fila proporcional zera tudo.

**Lucas:** Antes de calcular, faça a varredura: há fila nula ou proporcional? Dá para criar zeros e triangularizar? Essa leitura prévia resolve a questão em segundos.
