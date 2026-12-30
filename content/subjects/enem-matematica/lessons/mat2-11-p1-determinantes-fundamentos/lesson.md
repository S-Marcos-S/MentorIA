# 11.1 - Determinantes: Definição e Cálculo (Fundamentos)

## 1. Intuição e Cenário Real

Uma matriz guarda vários números de uma só vez. Às vezes, porém, queremos resumir essa tabela inteira em **um único número** que revele algo sobre ela: se as linhas carregam informação nova ou apenas repetem o que outra linha já dizia, se um sistema associado a ela tem solução única ou se uma transformação estica, achata ou inverte o plano. Esse número é o **determinante**.

Pense em dois vetores no plano, $u = (3, 1)$ e $v = (1, 4)$. Eles formam um paralelogramo, e a área dele pode ser obtida de uma só conta com os quatro números: $3 \cdot 4 - 1 \cdot 1 = 11$. Se os dois vetores apontassem na mesma direção, o paralelogramo desabaria numa linha, a área seria zero e essa mesma conta daria zero. O determinante captura exatamente isso: quanto a matriz "abre" o espaço, com sinal indicando a orientação.

Nesta parte, dominamos a definição e o cálculo nas ordens $1$, $2$ e $3$: a fórmula das diagonais para matrizes $2 \times 2$ e a **regra de Sarrus** para matrizes $3 \times 3$. Propriedades, cofatores e ordens maiores ficam para as partes seguintes.

![Determinante de matriz dois por dois calculado como produto da diagonal principal menos produto da diagonal secundária, e determinante três por três pela regra de Sarrus repetindo as duas primeiras colunas, com diagonais descendentes positivas e ascendentes negativas](images/determinantes-fundamentos.webp)

## 2. Fundamentos Básicos

O **determinante** é um número real associado a uma **matriz quadrada**, isto é, com o mesmo número de linhas e colunas. Matriz retangular, como $2 \times 3$, não tem determinante. Indicamos o determinante de $A$ por $\det A$ ou por $|A|$, e escrevemos os elementos entre **barras verticais**, no lugar dos colchetes da matriz:

$$\det A = \begin{vmatrix} 3 & 2 \\ 1 & 4 \end{vmatrix}.$$

Atenção: as barras não significam valor absoluto. O determinante pode ser negativo, e o sinal faz parte da resposta. A matriz é a tabela; o determinante é o número que calculamos a partir dela. Confundir os dois é o primeiro erro do tema.

Na **ordem $1$**, a matriz tem um único elemento e o determinante é ele mesmo: $\det \begin{bmatrix} -7 \end{bmatrix} = -7$, com o sinal preservado.

Na **ordem $2$**, para $A = \begin{bmatrix} a & b \\ c & d \end{bmatrix}$, o determinante é o produto da **diagonal principal** menos o produto da **diagonal secundária**:

$$\det A = \begin{vmatrix} a & b \\ c & d \end{vmatrix} = ad - bc.$$

Com os números acima, $\det A = 3 \cdot 4 - 2 \cdot 1 = 12 - 2 = 10$. A ordem da subtração é fixa: principal primeiro, secundária depois. Trocar os produtos troca o sinal do resultado.

O cuidado maior é com sinais negativos dentro da matriz. Para $B = \begin{bmatrix} 5 & -2 \\ 3 & 4 \end{bmatrix}$, temos $\det B = 5 \cdot 4 - (-2) \cdot 3 = 20 - (-6) = 20 + 6 = 26$. Quem esquece o sinal do $-2$ encontra $14$, a alternativa errada clássica. Escreva o produto da secundária entre parênteses antes de subtrair.

Dois casos rápidos ajudam a conferir contas. Na identidade, $\det I_2 = 1 \cdot 1 - 0 \cdot 0 = 1$. E quando uma linha é múltipla da outra, como em $\begin{bmatrix} 2 & 4 \\ 1 & 2 \end{bmatrix}$, o determinante é $2 \cdot 2 - 4 \cdot 1 = 0$: a segunda linha não traz informação nova, apenas metade da primeira. Determinante zero ou diferente de zero será decisivo mais adiante, ao estudar sistemas e matriz inversa.

## 3. Aprofundamento Técnico e Mecanismos

Na **ordem $3$**, o cálculo usa a **regra de Sarrus**, um dispositivo prático em três passos. Primeiro, repita as **duas primeiras colunas** à direita da matriz. Depois, some os produtos das três diagonais **descendentes**, que descem da esquerda para a direita. Por fim, subtraia a soma dos produtos das três diagonais **ascendentes**, que sobem da esquerda para a direita. São seis produtos de três fatores cada: três com sinal positivo e três com sinal negativo.

Considere $M = \begin{bmatrix} 1 & 2 & 3 \\ 0 & 1 & 4 \\ 5 & 6 & 0 \end{bmatrix}$. Repetindo as duas primeiras colunas, as linhas ficam $1, 2, 3, 1, 2$; $0, 1, 4, 0, 1$; e $5, 6, 0, 5, 6$. As diagonais descendentes dão $1 \cdot 1 \cdot 0 = 0$, $2 \cdot 4 \cdot 5 = 40$ e $3 \cdot 0 \cdot 6 = 0$, somando $40$. As ascendentes dão $3 \cdot 1 \cdot 5 = 15$, $1 \cdot 4 \cdot 6 = 24$ e $2 \cdot 0 \cdot 0 = 0$, somando $39$. Logo, $\det M = 40 - 39 = 1$.

Repare no papel dos zeros: qualquer produto que contém um zero se anula, e a conta encolhe. Antes de multiplicar tudo, vale escanear a matriz procurando zeros e prever quais diagonais sobrevivem. Isso economiza tempo e reduz erro de sinal.

O sinal de cada produto segue a regra dos sinais da multiplicação, e a subtração final atinge a soma ascendente inteira, como um bloco. Para $N = \begin{bmatrix} 2 & -1 & 3 \\ 0 & 4 & 1 \\ 5 & 2 & 0 \end{bmatrix}$, as descendentes dão $2 \cdot 4 \cdot 0 = 0$, $(-1) \cdot 1 \cdot 5 = -5$ e $3 \cdot 0 \cdot 2 = 0$, somando $-5$. As ascendentes dão $3 \cdot 4 \cdot 5 = 60$, $2 \cdot 1 \cdot 2 = 4$ e $(-1) \cdot 0 \cdot 0 = 0$, somando $64$. Portanto, $\det N = -5 - 64 = -69$. Resultado negativo é perfeitamente normal.

Também é comum a incógnita morar dentro da matriz. Se $\begin{vmatrix} x & 2 \\ 3 & 4 \end{vmatrix} = 10$, então $4x - 6 = 10$, ou seja, $4x = 16$ e $x = 4$. O determinante vira uma equação comum depois de aplicada a fórmula. Em matrizes triangulares, em que os elementos abaixo da diagonal principal são zero, só sobrevive o produto da diagonal: $\begin{vmatrix} 2 & 7 & 9 \\ 0 & -3 & 5 \\ 0 & 0 & 4 \end{vmatrix} = 2 \cdot (-3) \cdot 4 = -24$, pois todas as outras diagonais de Sarrus contêm um zero.

Limite importante: a regra de Sarrus vale **somente para a ordem $3$**. Ela não se estende a matrizes $4 \times 4$, por mais tentador que seja repetir colunas. Ordens maiores pedem outros métodos, das próximas partes.

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM, o determinante costuma aparecer dentro de um contexto: área de um triângulo ou paralelogramo a partir de coordenadas, condição para três pontos estarem alinhados ou para um sistema ter solução única. A tradução é sempre a mesma: montar a matriz quadrada certa e calcular o determinante com calma. Quem erra, em geral, não erra a ideia; erra um sinal no meio da conta.

As pegadinhas são previsíveis. Primeira: tentar calcular determinante de matriz não quadrada, que simplesmente não existe. Segunda: tratar as barras como valor absoluto e entregar o resultado sempre positivo. Terceira: na ordem $2$, subtrair na ordem contrária, fazendo $bc - ad$. Quarta: esquecer o sinal de um elemento negativo, como no exemplo em que $26$ vira $14$. Quinta: em Sarrus, repetir as colunas erradas, esquecer uma das seis diagonais ou subtrair só parte da soma ascendente. Sexta: aplicar Sarrus a uma matriz $4 \times 4$.

Roteiro seguro: confira se a matriz é quadrada, identifique a ordem, escreva os produtos com parênteses, some separadamente os positivos e os negativos e só então subtraia. Separar as duas somas, como fizemos com $40$ e $39$, deixa a conta auditável: se o resultado parecer estranho, dá para localizar em qual bloco o erro nasceu.

## 5. Exemplo Resolvido Passo a Passo

Determine o valor de $x$ para que $\begin{vmatrix} x & 1 & 0 \\ 2 & 3 & 1 \\ 0 & 1 & 2 \end{vmatrix} = 11$.

Passo um: a matriz é quadrada de ordem $3$, então vale a regra de Sarrus. Repetindo as duas primeiras colunas, as linhas ficam $x, 1, 0, x, 1$; $2, 3, 1, 2, 3$; e $0, 1, 2, 0, 1$.

Passo dois: somar as diagonais descendentes. Temos $x \cdot 3 \cdot 2 = 6x$, $1 \cdot 1 \cdot 0 = 0$ e $0 \cdot 2 \cdot 1 = 0$, total $6x$. Os zeros eliminaram dois produtos, como previsto.

Passo três: somar as diagonais ascendentes. Temos $0 \cdot 3 \cdot 0 = 0$, $x \cdot 1 \cdot 1 = x$ e $1 \cdot 2 \cdot 2 = 4$, total $x + 4$.

Passo quatro: subtrair os blocos e igualar ao valor pedido: $\det = 6x - (x + 4) = 5x - 4 = 11$. Logo, $5x = 15$ e $x = 3$. Conferindo: com $x = 3$, as descendentes somam $18$, as ascendentes somam $7$ e $18 - 7 = 11$, como devia ser.

## Pontos-chave

- O determinante é um número real associado a uma matriz quadrada; matriz retangular não tem determinante, e as barras verticais não indicam valor absoluto, pois o resultado pode ser negativo.
- Na ordem $1$, o determinante é o próprio elemento, com o sinal preservado, como $\det \begin{bmatrix} -7 \end{bmatrix} = -7$.
- Na ordem $2$, $\det \begin{bmatrix} a & b \\ c & d \end{bmatrix} = ad - bc$: produto da diagonal principal menos produto da diagonal secundária, nessa ordem e com atenção aos sinais.
- Na ordem $3$, a regra de Sarrus repete as duas primeiras colunas, soma os três produtos descendentes e subtrai os três produtos ascendentes; ela vale somente para a ordem $3$.
- Zeros anulam os produtos que os contêm; em matriz triangular, só resta o produto da diagonal principal, e linha múltipla de outra produz determinante zero.
- Com incógnita na matriz, o determinante vira uma equação; some os blocos positivo e negativo separadamente antes de subtrair para auditar a conta.

## Fontes

- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson; HAZZAN, Samuel. Fundamentos de Matemática Elementar: Sequências, Matrizes, Determinantes e Sistemas. São Paulo: Atual.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
