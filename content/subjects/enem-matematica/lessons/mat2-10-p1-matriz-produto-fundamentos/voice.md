# Aula em Voz — 10.1 - Matriz: Produto (Fundamentos)

- Matéria: Matemática
- Tema: Matriz: Produto
- Formato: Aula em voz narrada (voz única)
- Duração estimada: 6 minutos

## Roteiro / transcrição

Dois clientes pedem três produtos. O primeiro pede duas, uma e três unidades. Se os preços são dez, cinco e oito reais, a conta dele é dois vezes dez, mais um vezes cinco, mais três vezes oito: quarenta e nove reais.

Esse cruzamento entre uma linha de quantidades e uma coluna de preços é exatamente a ideia do produto de matrizes. Cada elemento do resultado nasce de uma linha da primeira matriz com uma coluna da segunda.

E não é multiplicar elemento a elemento, como na soma. Na multiplicação, cada elemento do resultado resume vários produtos somados de uma só vez.

Primeiro, a condição de existência: o número de colunas da primeira matriz precisa ser igual ao número de linhas da segunda. Sem esse casamento, o produto simplesmente não existe.

Se a primeira é m por n e a segunda é n por p, o resultado é m por p. Os números do meio precisam ser iguais e desaparecem; os das pontas formam a ordem do produto.

Uma dois por três multiplicando uma três por dois gera uma dois por dois. Já uma dois por três com outra dois por três não multiplica, porque três colunas não casam com duas linhas.

Para calcular um elemento, fixe a linha da primeira e a coluna da segunda, multiplique os correspondentes na ordem e some tudo. Linha, coluna, multiplica e soma: esse é o gesto.

No exemplo da aula, a linha um, dois, três cruzada com a coluna dois, zero, cinco dá dois mais zero mais quinze, ou seja, dezessete, o primeiro elemento do produto.

E o elemento da linha dois e coluna um usa a segunda linha da primeira matriz com a primeira coluna da segunda: oito mais zero menos cinco, igual a três. Não precisa calcular a matriz inteira para achar um elemento só.

Agora, a grande diferença para os números comuns: o produto de matrizes não é comutativo em geral. A vezes B e B vezes A são problemas diferentes, e podem até ter ordens diferentes.

No nosso exemplo, A B é dois por dois e B A é três por três. Nem o tamanho coincide, quanto mais os valores. Trocar os fatores nunca é automático.

O que continua valendo é a associatividade, a distributividade sobre a soma e a saída do escalar, sempre mantendo a ordem dos fatores e conferindo se as ordens casam.

A matriz identidade faz o papel do número um, mas o tamanho dela se ajusta ao lado em que aparece. À direita de uma dois por três, entra a identidade de ordem três; à esquerda, a de ordem dois.

Um caso especial é multiplicar por uma matriz coluna: cada linha cruzada com aquela coluna gera uma equação. É assim que um sistema linear ganha forma matricial.

No ENEM, o produto vem disfarçado de quantidades e preços, produção e custos, notas com pesos. A questão costuma pedir um total ou uma comparação, não a matriz inteira.

No exemplo resolvido, os pedidos dos dois clientes multiplicam os preços dos dois fornecedores, e o resultado já traz as quatro contas rotuladas por cliente e fornecedor.

O primeiro cliente paga quarenta e nove contra cinquenta e cinco, então prefere o fornecedor um. O segundo paga quarenta e seis nos dois, tanto faz.

Resumindo: confira o casamento das ordens, preveja o tamanho do resultado, cruze linha com coluna multiplicando e somando, e nunca troque os fatores por hábito.
