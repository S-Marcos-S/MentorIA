# 12.1 - Determinante: Teorema de Laplace (Fundamentos)

## 1. Intuição e Cenário Real

Até aqui, o determinante de uma matriz quadrada de ordem $2$ sai de uma conta curta, e o de ordem $3$ pode sair pela regra de Sarrus. Mas e uma matriz de ordem $4$, $5$ ou maior? Não existe uma regra de diagonais que funcione para essas ordens: tentar estender Sarrus para $4 \times 4$ é um dos erros mais comuns do tema. É preciso um método que reduza o problema grande a problemas menores, já conhecidos.

Esse método é o **teorema de Laplace**: ele quebra o determinante de uma matriz de ordem $n$ em determinantes de matrizes de ordem $n - 1$. Uma matriz $4 \times 4$ vira determinantes $3 \times 3$, que Sarrus resolve; uma $5 \times 5$ vira determinantes $4 \times 4$, e o processo se repete até chegar a ordens pequenas. A ideia é a mesma de desmontar um móvel grande em peças menores: cada peça continua sendo um determinante, só que mais simples.

Nesta parte, construímos as duas peças do método: o **menor complementar** e o **cofator** de um elemento. Depois enunciamos o teorema, aplicamos em ordens $3$ e $4$ e aprendemos a escolher a linha ou coluna que dá menos trabalho — em geral, a que tem mais zeros.

![Matriz de ordem três com a primeira linha destacada, os cofatores de cada elemento dessa linha e a soma dos produtos que fornece o determinante pelo teorema de Laplace](images/determinante-laplace.webp)

## 2. Fundamentos Básicos

O determinante só existe para matriz **quadrada**, e o teorema de Laplace vale para qualquer ordem $n \geq 2$. Fixe um elemento $a_{ij}$, na linha $i$ e na coluna $j$. Apagando a linha $i$ e a coluna $j$ inteiras, o que sobra é uma matriz quadrada de ordem $n - 1$. O determinante dessa matriz restante é chamado de **menor complementar** de $a_{ij}$ e costuma ser indicado por $D_{ij}$.

O **cofator** de $a_{ij}$, indicado por $C_{ij}$ (alguns livros usam $A_{ij}$), é o menor complementar com um sinal que depende da posição:

$$C_{ij} = (-1)^{i+j} \cdot D_{ij}.$$

Se $i + j$ é par, $(-1)^{i+j} = 1$ e o cofator é igual ao menor complementar. Se $i + j$ é ímpar, $(-1)^{i+j} = -1$ e o cofator é o oposto do menor complementar. Os sinais formam um tabuleiro que começa com $+$ no canto superior esquerdo e alterna a cada passo:

$$\begin{bmatrix} + & - & + & - \\ - & + & - & + \\ + & - & + & - \\ - & + & - & + \end{bmatrix}.$$

Guarde a distinção: o menor complementar é um determinante calculado a partir da submatriz; o cofator é esse mesmo número, possivelmente com o sinal trocado. Confundir os dois é perder o sinal de metade dos termos da conta.

Considere a matriz $A = \begin{bmatrix} 2 & 1 & 3 \\ 0 & 4 & 1 \\ 5 & 2 & 0 \end{bmatrix}$. Para o elemento $a_{12} = 1$, apagamos a linha $1$ e a coluna $2$, restando $\begin{bmatrix} 0 & 1 \\ 5 & 0 \end{bmatrix}$, cujo determinante é $0 \cdot 0 - 1 \cdot 5 = -5$. Esse é o menor complementar $D_{12} = -5$. Como $1 + 2 = 3$ é ímpar, o cofator troca o sinal: $C_{12} = (-1)^3 \cdot (-5) = 5$.

## 3. Aprofundamento Técnico e Mecanismos

O **teorema de Laplace** afirma: o determinante de uma matriz quadrada é igual à soma dos produtos dos elementos de uma linha qualquer — ou de uma coluna qualquer — pelos respectivos cofatores. Escolhendo a linha $i$, escrevemos $\det A = a_{i1}C_{i1} + a_{i2}C_{i2} + \cdots + a_{in}C_{in}$; escolhendo a coluna $j$, $\det A = a_{1j}C_{1j} + a_{2j}C_{2j} + \cdots + a_{nj}C_{nj}$. Qualquer linha ou coluna serve, e o resultado é sempre o mesmo: a liberdade de escolha é justamente a força do método.

Vamos aplicar à matriz $A$ acima, expandindo pela primeira linha. Os cofatores são $C_{11} = (+1)\begin{vmatrix} 4 & 1 \\ 2 & 0 \end{vmatrix} = 4 \cdot 0 - 1 \cdot 2 = -2$, $C_{12} = 5$, calculado antes, e $C_{13} = (+1)\begin{vmatrix} 0 & 4 \\ 5 & 2 \end{vmatrix} = 0 \cdot 2 - 4 \cdot 5 = -20$. Portanto:

$$\det A = 2 \cdot (-2) + 1 \cdot 5 + 3 \cdot (-20) = -4 + 5 - 60 = -59,$$

o mesmo valor que a regra de Sarrus forneceria. Laplace não substitui Sarrus na ordem $3$; ele generaliza a ideia para ordens em que Sarrus não existe.

A escolha da fila importa para o trabalho, não para o resultado. Se um elemento da fila escolhida é zero, o termo correspondente é zero e seu cofator nem precisa ser calculado. Por isso, a estratégia é escolher a linha ou coluna com **mais zeros**; em empate, prefira elementos $1$ ou $-1$, que simplificam a multiplicação final. Numa matriz de ordem $4$ com três zeros numa mesma coluna, o determinante inteiro se resume a um único produto: um elemento vezes um determinante de ordem $3$.

Veja a matriz $B = \begin{bmatrix} 1 & 0 & 2 & 0 \\ 3 & 1 & 0 & 2 \\ 0 & 2 & 1 & 0 \\ 2 & 0 & 1 & 3 \end{bmatrix}$. A primeira linha tem dois zeros, então só precisamos de $C_{11}$ e $C_{13}$. Apagando linha $1$ e coluna $1$, resta $\begin{bmatrix} 1 & 0 & 2 \\ 2 & 1 & 0 \\ 0 & 1 & 3 \end{bmatrix}$, de determinante $7$ por Sarrus, e $C_{11} = 7$. Apagando linha $1$ e coluna $3$, resta $\begin{bmatrix} 3 & 1 & 2 \\ 0 & 2 & 0 \\ 2 & 0 & 3 \end{bmatrix}$, de determinante $10$, e como $1 + 3$ é par, $C_{13} = 10$. Logo $\det B = 1 \cdot 7 + 0 + 2 \cdot 10 + 0 = 27$. Sem os zeros, seriam quatro determinantes de ordem $3$; com eles, apenas dois.

O procedimento geral fica assim: escolha a fila com mais zeros, para cada elemento não nulo apague sua linha e coluna, calcule o menor complementar, aplique o sinal do tabuleiro para obter o cofator, multiplique pelo elemento e some tudo. Se a submatriz ainda for grande, repita Laplace dentro dela.

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM e nos vestibulares, Laplace aparece de três maneiras: calcular o determinante de uma matriz de ordem $4$ com muitos zeros, determinar um cofator específico, ou montar uma equação em que um elemento desconhecido aparece numa fila conveniente. Em todos os casos, a primeira decisão é estratégica: qual linha ou coluna minimiza as contas. Quem expande pela primeira linha por hábito, ignorando uma coluna com três zeros, gasta tempo e multiplica as chances de erro de sinal.

As pegadinhas são previsíveis. Primeira: esquecer o sinal $(-1)^{i+j}$, usando o menor complementar no lugar do cofator; o tabuleiro de sinais resolve isso se for desenhado antes da conta. Segunda: apagar a linha e a coluna erradas, por trocar os índices do elemento — lembre que $i$ é a linha e $j$ é a coluna. Terceira: aplicar Sarrus numa matriz $4 \times 4$, o que simplesmente não vale. Quarta: somar os cofatores sem multiplicar cada um pelo seu elemento; o teorema soma produtos, não cofatores soltos.

Também vale notar o que o teorema não faz: ele não exige que a fila escolhida seja a primeira, nem que os elementos sejam diferentes de zero. E se uma linha inteira for nula, todos os termos se anulam e o determinante é zero, sem conta alguma — um caso que as propriedades dos determinantes, vistas nas próximas partes, vão explorar.

## 5. Exemplo Resolvido Passo a Passo

Calcule, pelo teorema de Laplace, o determinante de $M = \begin{bmatrix} 2 & 0 & 1 & 3 \\ 1 & 0 & 2 & 1 \\ 3 & 0 & 1 & 2 \\ 1 & 5 & 2 & 0 \end{bmatrix}$.

Passo um: procurar a fila com mais zeros. A segunda coluna é $0, 0, 0, 5$: três zeros. Expandindo por ela, só sobrevive o termo do elemento $a_{42} = 5$, e $\det M = 5 \cdot C_{42}$.

Passo dois: calcular o cofator. Apagando a linha $4$ e a coluna $2$, resta $\begin{bmatrix} 2 & 1 & 3 \\ 1 & 2 & 1 \\ 3 & 1 & 2 \end{bmatrix}$. Por Sarrus, seu determinante é $(2 \cdot 2 \cdot 2 + 1 \cdot 1 \cdot 3 + 3 \cdot 1 \cdot 1) - (3 \cdot 2 \cdot 3 + 2 \cdot 1 \cdot 1 + 1 \cdot 1 \cdot 2) = (8 + 3 + 3) - (18 + 2 + 2) = 14 - 22 = -8$. Como $4 + 2 = 6$ é par, o sinal é positivo e $C_{42} = -8$.

Passo três: concluir. $\det M = 5 \cdot (-8) = -40$. Uma matriz de ordem $4$ foi resolvida com um único determinante de ordem $3$, porque a escolha da coluna eliminou três termos de uma vez. Essa é a essência prática do teorema: a conta certa começa antes de qualquer multiplicação, na leitura da matriz.

## Pontos-chave

- O menor complementar $D_{ij}$ é o determinante da submatriz obtida apagando a linha $i$ e a coluna $j$ do elemento $a_{ij}$; ela tem ordem $n - 1$.
- O cofator é o menor complementar com sinal: $C_{ij} = (-1)^{i+j} D_{ij}$, positivo quando $i + j$ é par e negativo quando é ímpar, no tabuleiro que começa com $+$ em $(1, 1)$.
- Teorema de Laplace: o determinante é a soma dos produtos dos elementos de qualquer linha ou coluna pelos respectivos cofatores; a fila escolhida não altera o resultado.
- Elemento zero anula seu termo, então escolha a linha ou coluna com mais zeros — e, em empate, com elementos $1$ ou $-1$ — para calcular menos cofatores.
- Laplace vale para qualquer ordem $n \geq 2$ e reduz ordem $n$ a ordem $n - 1$; Sarrus só vale na ordem $3$ e nunca deve ser estendido para $4 \times 4$.
- Erros clássicos: esquecer o sinal do cofator, apagar linha e coluna trocadas e somar cofatores sem multiplicar pelos elementos.

## Fontes

- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson; HAZZAN, Samuel. Fundamentos de Matemática Elementar: Sequências, Matrizes, Determinantes e Sistemas. São Paulo: Atual.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
