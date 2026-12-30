# 11.3 - Determinantes: Definição e Cálculo (Avançado)

## 1. Intuição e Cenário Real

Um terreno triangular tem vértices dados por coordenadas num mapa. Para calcular sua área sem medir base nem altura, basta montar uma matriz $3 \times 3$ com as coordenadas e uma coluna de uns, calcular o determinante e tomar metade do seu módulo. O determinante condensa a matriz inteira num único número, e esse número carrega informação geométrica: ele mede, com sinal, quanto a matriz "abre" o espaço. Se o determinante é zero, o triângulo degenerou: os três pontos estão alinhados e a área some.

É esse o papel do determinante no ENEM e além dele. Ele decide se uma matriz quadrada tem inversa, se um sistema linear tem solução única e se pontos estão alinhados. Nesta parte avançada, o foco é calcular com estratégia: escolher o método pela ordem e pela estrutura da matriz, usar as propriedades para evitar contas longas e reconhecer, antes de qualquer multiplicação, quando o determinante é zero ou quando ele se transforma de forma previsível.

## 2. Fundamentos Básicos

O determinante só existe para **matriz quadrada** e é um número, não uma matriz. Para a ordem $1$, $\det[a]=a$. Para a ordem $2$, com linhas $(a,b)$ e $(c,d)$, vale $\det A = ad-bc$: produto da diagonal principal menos produto da diagonal secundária. Para a ordem $3$, a **regra de Sarrus** repete as duas primeiras colunas à direita, soma os três produtos das diagonais paralelas à principal e subtrai os três produtos das diagonais paralelas à secundária. Sarrus vale **somente** para a ordem $3$; aplicá-la a uma matriz $4 \times 4$ produz um número sem relação com o determinante.

Para qualquer ordem, o **teorema de Laplace** desenvolve o determinante por uma fila, linha ou coluna: somam-se os produtos de cada elemento da fila pelo seu **cofator**. O cofator de $a_{ij}$ é $(-1)^{i+j}$ vezes o determinante da matriz que sobra ao eliminar a linha $i$ e a coluna $j$, chamado menor complementar. O sinal $(-1)^{i+j}$ forma um tabuleiro alternado que começa com $+$ no canto superior esquerdo. Como a fila é livre, escolhe-se a que tem mais zeros, pois cada zero elimina um cofator inteiro da conta.

Duas leituras do resultado importam tanto quanto o cálculo. Se $\det A \neq 0$, a matriz tem inversa e o sistema associado tem solução única. Se $\det A = 0$, não há inversa: as linhas são dependentes, uma é combinação das outras, e geometricamente a figura associada achatou, com área ou volume nulo.

## 3. Aprofundamento Técnico e Mecanismos

O primeiro mecanismo é **escolher o método pela estrutura**. Ordem $2$ pede $ad-bc$ direto. Ordem $3$ pede Sarrus, salvo quando uma fila tem zeros, caso em que Laplace pode ser mais curto. Ordem $4$ ou maior pede Laplace numa fila com zeros; se não há zeros, criam-se zeros antes, somando a uma linha um múltiplo de outra, operação que não altera o determinante. A **regra de Chió** é um atalho aparentado: com um elemento igual a $1$, ela reduz a ordem da matriz subtraindo múltiplos da fila do pivô das demais filas. Em todos os casos, a pergunta inicial não é "como multiplico tudo?", e sim "qual fila ou propriedade encurta esta conta?".

Veja o mecanismo numa matriz $4 \times 4$ de linhas $(2,0,1,3)$, $(0,3,0,1)$, $(1,0,2,0)$ e $(0,0,1,4)$. A segunda coluna tem um único elemento não nulo, o $3$ na posição $(2,2)$, de sinal positivo no tabuleiro. Por Laplace nessa coluna, o determinante é $3$ vezes o determinante da matriz que sobra ao eliminar a segunda linha e a segunda coluna, de linhas $(2,1,3)$, $(1,2,0)$ e $(0,1,4)$. Por Sarrus, essa matriz $3 \times 3$ tem determinante $16-4+3=15$, logo o determinante original é $3 \cdot 15 = 45$. Um único cofator resolveu uma matriz que, por expansão cega, pediria quatro.

![Regra de Sarrus com diagonais positivas e negativas, tabuleiro de sinais dos cofatores e propriedades centrais do determinante](images/determinantes-sarrus-laplace.webp)

O segundo mecanismo é **usar as propriedades como cálculo**. A transposta tem o mesmo determinante, $\det(A^{T})=\det A$, o que permite trocar o papel de linhas e colunas quando isso ajuda. Trocar duas filas de posição **inverte o sinal**. Multiplicar uma única fila por $k$ multiplica o determinante por $k$; por isso, multiplicar a matriz inteira de ordem $n$ por $k$ multiplica o determinante por $k^{n}$, pois são $n$ filas multiplicadas: $\det(kA)=k^{n}\det A$. Somar a uma fila um múltiplo de outra **não altera** o determinante, e é essa a operação que fabrica zeros para Laplace. Se uma fila é nula, igual a outra ou múltipla de outra, o determinante é **zero**, sem conta alguma. Numa matriz triangular ou diagonal, o determinante é simplesmente o produto dos elementos da diagonal principal.

O terceiro mecanismo é **combinar determinantes**. Vale $\det(AB)=\det A \cdot \det B$ para matrizes quadradas da mesma ordem, e, quando a inversa existe, $\det(A^{-1})=\dfrac{1}{\det A}$. Mas não vale distribuir sobre a soma: em geral $\det(A+B) \neq \det A + \det B$. Também merece reconhecimento o determinante de **Vandermonde**, cujas linhas são potências crescentes de números $x_1, x_2, \ldots, x_n$: seu valor é o produto de todas as diferenças $(x_j-x_i)$ com $j>i$, de modo que ele só se anula quando dois desses números coincidem.

O quarto mecanismo é a **tradução geométrica**. Dados vetores $u$ e $v$ no plano, o módulo do determinante da matriz formada por eles é a área do paralelogramo que eles definem, e metade disso é a área do triângulo. Com pontos $P$, $Q$ e $R$ de coordenadas $(x_1,y_1)$, $(x_2,y_2)$ e $(x_3,y_3)$, a área do triângulo é $\dfrac{1}{2}\left|\det M\right|$, onde $M$ tem linhas $(x_1,y_1,1)$, $(x_2,y_2,1)$ e $(x_3,y_3,1)$. O sinal do determinante indica a orientação dos pontos; a área usa o módulo. E $\det M = 0$ é exatamente a condição de os três pontos estarem **alinhados**, o que transforma problemas de colinearidade numa equação.

As relações centrais desta aula são:

$$\det\begin{pmatrix} a & b \\ c & d \end{pmatrix} = ad-bc \qquad \det A = \sum_{j=1}^{n} a_{ij} \cdot (-1)^{i+j} \cdot M_{ij}$$

$$\det(A^{T})=\det A \qquad \det(kA)=k^{n}\det A \qquad \det(AB)=\det A \cdot \det B \qquad \det(A^{-1})=\frac{1}{\det A}$$

$$\text{Área do triângulo} = \frac{1}{2}\left|\det M\right| \qquad \text{pontos alinhados} \iff \det M = 0$$

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM cobra determinantes de três maneiras: cálculo direto com parâmetro, propriedades disfarçadas e geometria com coordenadas. No cálculo com parâmetro, monta-se a equação $\det A = 0$ ou $\det A$ igual a um valor dado e resolve-se para a incógnita; a conta costuma simplificar se, antes de expandir, o candidato percebe filas proporcionais ou cria zeros.

As pegadinhas são previsíveis. A primeira é **Sarrus fora da ordem $3$**, repetindo colunas numa matriz $4 \times 4$. A segunda é $\det(kA)=k\det A$, esquecendo o expoente $n$: numa matriz $3 \times 3$, dobrar todos os elementos multiplica o determinante por $8$, não por $2$. A terceira é o **sinal do cofator**, ignorando o tabuleiro $(-1)^{i+j}$ ao desenvolver por Laplace. A quarta é **trocar filas sem trocar o sinal**, ou achar que a transposta muda o determinante, quando ela o preserva. A quinta é distribuir o determinante sobre a soma de matrizes. Na geometria, as armadilhas são **esquecer o módulo**, entregando área negativa, e **esquecer o fator $\dfrac{1}{2}$**, entregando a área do paralelogramo no lugar da do triângulo. Por fim, diante de filas iguais ou proporcionais, quem multiplica tudo perde tempo: o determinante é zero por inspeção.

## 5. Exemplo Resolvido Passo a Passo

Um terreno triangular tem vértices $P=(1,2)$, $Q=(4,6)$ e $R=(7,3)$, em quilômetros. Determine sua área. Depois, mantidos $P$ e $Q$, encontre a abscissa $x$ do ponto $R'=(x,3)$ para que os três pontos fiquem alinhados.

Passo um: monte a matriz das coordenadas com a coluna de uns, linhas $(1,2,1)$, $(4,6,1)$ e $(7,3,1)$, e calcule o determinante por Sarrus. Os produtos paralelos à diagonal principal são $1 \cdot 6 \cdot 1 = 6$, $2 \cdot 1 \cdot 7 = 14$ e $1 \cdot 4 \cdot 3 = 12$, somando $32$. Os produtos paralelos à secundária são $1 \cdot 6 \cdot 7 = 42$, $1 \cdot 1 \cdot 3 = 3$ e $2 \cdot 4 \cdot 1 = 8$, somando $53$. Logo $\det M = 32-53 = -21$.

Passo dois: interprete. O sinal negativo só indica a orientação dos vértices; a área é metade do módulo: $\dfrac{|-21|}{2} = \dfrac{21}{2} = 10{,}5$ quilômetros quadrados. Entregar $-21$ seria esquecer o módulo e o fator $\dfrac{1}{2}$ ao mesmo tempo, as duas pegadinhas clássicas.

Passo três: imponha o alinhamento. Com $R'=(x,3)$, a matriz tem linhas $(1,2,1)$, $(4,6,1)$ e $(x,3,1)$. Desenvolvendo por Laplace ou por Sarrus, o determinante resulta em $7-4x$. Pontos alinhados equivalem a determinante zero, portanto $7-4x=0$ e $x=\dfrac{7}{4}$. Confira pela geometria: a reta por $P$ e $Q$ sobe $4$ a cada $3$ de avanço horizontal; para a ordenada ir de $2$ a $3$, o avanço é $\dfrac{3}{4}$, e a abscissa vai de $1$ a $\dfrac{7}{4}$. As duas leituras concordam.

Síntese para revisão ativa: antes de multiplicar, olhe a ordem, os zeros e as filas proporcionais; escolha Sarrus, Laplace ou uma propriedade; e, na geometria, lembre que determinante zero é alinhamento e metade do módulo é área.

## Pontos-chave

- Determinante só existe para matriz quadrada e é um número: zero significa filas dependentes, sem inversa e com figura achatada.
- Ordem $2$: $ad-bc$. Ordem $3$: regra de Sarrus, que não se estende a ordens maiores.
- Laplace desenvolve por qualquer fila usando cofatores $(-1)^{i+j}$ vezes o menor; escolha a fila com mais zeros.
- Somar a uma fila um múltiplo de outra não muda o determinante e serve para fabricar zeros.
- Trocar duas filas inverte o sinal; a transposta preserva o determinante.
- Multiplicar uma fila por $k$ multiplica o determinante por $k$; multiplicar a matriz de ordem $n$ por $k$ multiplica por $k^{n}$.
- Fila nula, igual ou proporcional a outra implica determinante zero, sem cálculo.
- Em matriz triangular ou diagonal, o determinante é o produto da diagonal principal.
- $\det(AB)=\det A \cdot \det B$ e $\det(A^{-1})=\dfrac{1}{\det A}$, mas $\det(A+B)$ não se distribui.
- Área do triângulo de coordenadas é metade do módulo do determinante; determinante zero é condição de alinhamento.

## Fontes

- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson et al. Fundamentos de Matemática Elementar. São Paulo: Atual.
- LIMA, Elon Lages et al. A Matemática do Ensino Médio. Rio de Janeiro: Sociedade Brasileira de Matemática.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
