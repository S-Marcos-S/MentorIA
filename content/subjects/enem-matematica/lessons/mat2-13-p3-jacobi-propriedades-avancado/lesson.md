# 13.3 - Teorema de Jacobi e Propriedades (Avançado)

## 1. Intuição e Cenário Real

Um determinante de ordem três pode ser calculado pela regra de Sarrus, mas uma matriz de ordem quatro já exige Laplace, Chió ou uma simplificação inteligente. É aí que entram as **propriedades dos determinantes**: elas permitem trocar a matriz por outra mais simples, criar zeros, reconhecer um determinante nulo sem conta e relacionar determinantes de matrizes diferentes sem conhecer seus elementos.

O **teorema de Jacobi** é a ferramenta central dessa simplificação. Ele afirma que somar a uma fila um múltiplo de outra fila paralela não altera o determinante. Na prática, isso autoriza fabricar zeros estrategicamente: se uma linha tem um elemento conveniente, usamos essa linha para zerar elementos de outra, até que uma expansão por cofatores fique curta ou a matriz se torne triangular.

Geometricamente, o determinante mede, com sinal, a área ou o volume gerado pelas filas da matriz. Somar a uma fila um múltiplo de outra corresponde a deslizar um lado do paralelogramo paralelamente à base: a forma muda, mas a área não. Essa imagem explica por que Jacobi preserva o valor, enquanto esticar uma fila multiplica a área e trocar duas filas inverte a orientação.

## 2. Fundamentos Básicos

Chamamos de **fila** qualquer linha ou qualquer coluna de uma matriz quadrada. Quase toda propriedade vale igualmente para linhas e colunas, porque o determinante da transposta é igual ao determinante original: $\det(A^{T})=\det(A)$. Portanto, se uma regra foi enunciada para linhas, ela também vale para colunas.

O teorema de Jacobi diz o seguinte: se $B$ é obtida de $A$ somando a uma fila um múltiplo de outra fila paralela, então $\det(B)=\det(A)$. Em símbolos, a operação $L_i \leftarrow L_i + kL_j$, com $i \neq j$, preserva o determinante, qualquer que seja o número real $k$. O mesmo vale para colunas: $C_i \leftarrow C_i + kC_j$. Repare no detalhe decisivo: a fila que serve de base, $L_j$, **não muda**; quem muda é apenas a fila que recebe a soma.

As demais propriedades formam um pequeno sistema. Trocar duas filas paralelas de posição inverte o sinal do determinante. Multiplicar uma única fila por $k$ multiplica o determinante por $k$. Se uma fila é nula, se duas filas paralelas são iguais ou proporcionais, ou se uma fila é combinação linear de outras filas paralelas, o determinante é zero. Numa matriz triangular, o determinante é o produto dos elementos da diagonal principal.

Por fim, o **teorema de Binet** relaciona produto e determinante: para matrizes quadradas $A$ e $B$ da mesma ordem, $\det(AB)=\det(A)\det(B)$. Dele decorrem $\det(A^{2})=(\det A)^{2}$ e, quando $A$ é invertível, $\det(A^{-1})=\dfrac{1}{\det A}$.

## 3. Aprofundamento Técnico e Mecanismos

O primeiro mecanismo é **usar Jacobi para criar zeros**. Considere a matriz de linhas $(2,1,3)$, $(1,0,2)$ e $(4,1,1)$. Como o primeiro elemento da terceira linha é o dobro do primeiro elemento da primeira, a operação $L_3 \leftarrow L_3-2L_1$ transforma a terceira linha em $(0,-1,-5)$, sem alterar o determinante. Agora a primeira coluna tem um zero, e a expansão de Laplace por essa coluna envolve apenas dois cofatores, em vez de três. Repetindo operações desse tipo, é possível triangularizar a matriz e terminar com o produto da diagonal principal.

O segundo mecanismo é **controlar o efeito de cada operação**. Nem toda manipulação preserva o determinante: Jacobi preserva; trocar duas filas multiplica por $-1$; multiplicar uma fila por $k$ multiplica o determinante por $k$. Quando várias operações são encadeadas, os efeitos se multiplicam. Por isso, ao escalonar, anote cada troca e cada fator retirado. Um erro frequente é multiplicar uma linha para facilitar a conta e esquecer de compensar o fator no resultado.

O terceiro mecanismo é a **diferença entre uma fila e a matriz inteira**. Multiplicar uma fila por $k$ multiplica o determinante por $k$, uma única vez. Mas multiplicar a matriz inteira por $k$ significa multiplicar todas as suas $n$ filas, logo $\det(kA)=k^{n}\det(A)$, em que $n$ é a ordem. Numa matriz de ordem três, $\det(2A)=8\det(A)$, e não $2\det(A)$. Essa é provavelmente a pegadinha mais cobrada do tema.

![Operação de Jacobi criando um zero na matriz sem alterar o determinante](images/jacobi-criando-zero.webp)

O quarto mecanismo é **reconhecer determinante nulo por dependência entre filas**. Se uma fila é combinação linear de outras filas paralelas, Jacobi permite subtrair essa combinação e produzir uma fila nula, o que força determinante zero. Por exemplo, se a terceira linha é a soma das duas primeiras, então $L_3 \leftarrow L_3-L_1-L_2$ gera a linha $(0,0,0)$ e o determinante é zero, sem nenhuma expansão. Filas iguais e filas proporcionais são casos particulares dessa dependência.

O quinto mecanismo é **combinar propriedades sem conhecer a matriz**. Sabendo apenas que $\det(A)=5$ para uma matriz de ordem três, já sabemos que $\det(A^{T})=5$, $\det(2A)=40$, $\det(A^{2})=25$ e $\det(A^{-1})=\dfrac{1}{5}$. Se $B$ nasce de $A$ trocando duas linhas, multiplicando uma linha por três e aplicando uma operação de Jacobi, então $\det(B)=-3\cdot 5=-15$: a troca inverte o sinal, o fator três multiplica e Jacobi não muda nada. Questões desse tipo não pedem cálculo de determinante; pedem contabilidade correta dos efeitos.

As relações centrais desta aula são:

$$L_i \leftarrow L_i + kL_j \ (i \neq j) \implies \det \text{ não muda} \qquad \det(A^{T})=\det(A)$$

$$\text{trocar duas filas} \implies \det \mapsto -\det \qquad \text{multiplicar uma fila por } k \implies \det \mapsto k\det$$

$$\det(kA)=k^{n}\det(A) \qquad \det(AB)=\det(A)\det(B) \qquad \det(A^{-1})=\frac{1}{\det A}$$

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM e os vestibulares cobram propriedades de determinantes de três maneiras: simplificar um determinante antes de calcular, decidir se ele é zero apenas olhando as filas e relacionar determinantes de matrizes obtidas por transformações. Em todos os casos, quem expande direto pela regra de Sarrus perde tempo e fica exposto a erro de sinal.

A pegadinha mais frequente é **confundir uma fila com a matriz inteira**, respondendo $\det(kA)=k\det(A)$ em vez de $k^{n}\det(A)$. A segunda é **esquecer a troca de sinal** ao permutar duas filas, ou contar duas trocas como se fossem uma. A terceira é **aplicar Jacobi alterando a fila de base**: somar múltiplos nas duas direções ao mesmo tempo, ou multiplicar a própria fila que recebe a soma, já não é a operação do teorema e muda o determinante.

A quarta pegadinha é **supor que o determinante da soma é a soma dos determinantes**. Em geral, $\det(A+B) \neq \det(A)+\det(B)$: Binet vale para produto, não para soma. A quinta é **não enxergar a dependência escondida**, como uma linha que é o dobro de outra somada a uma terceira, e partir para a expansão completa. Antes de calcular, compare as filas: proporcionalidade e combinação linear anulam o determinante de imediato.

Há ainda o **fator comum esquecido**: se todos os elementos de uma fila têm um fator comum, ele pode sair do determinante uma única vez por fila. Retirar o fator de duas filas significa retirá-lo duas vezes. Organizar os efeitos numa lista, operação por operação, elimina quase todas essas armadilhas.

## 5. Exemplo Resolvido Passo a Passo

Calcule o determinante da matriz $A$ de linhas $(2,1,3)$, $(1,0,2)$ e $(4,1,1)$, usando Jacobi para simplificar antes de expandir.

Passo um: escolha a operação que cria um zero útil. O primeiro elemento da terceira linha, $4$, é o dobro do primeiro elemento da primeira linha, $2$. Aplicamos $L_3 \leftarrow L_3-2L_1$: a terceira linha vira $(4-4,\ 1-2,\ 1-6)=(0,-1,-5)$. Pelo teorema de Jacobi, o determinante não muda, e a nova matriz tem linhas $(2,1,3)$, $(1,0,2)$ e $(0,-1,-5)$.

Passo dois: expanda pela primeira coluna, que agora tem um zero. Pela regra de Laplace, $\det(A)=2\cdot\det\begin{pmatrix}0&2\\-1&-5\end{pmatrix}-1\cdot\det\begin{pmatrix}1&3\\-1&-5\end{pmatrix}+0$. O primeiro menor vale $0\cdot(-5)-2\cdot(-1)=2$, e o segundo vale $1\cdot(-5)-3\cdot(-1)=-2$. Logo, $\det(A)=2\cdot 2-1\cdot(-2)=4+2=6$.

Passo três: confira por outro caminho. Pela regra de Sarrus na matriz original, os produtos das diagonais principais somam $2\cdot0\cdot1+1\cdot2\cdot4+3\cdot1\cdot1=0+8+3=11$, e os das diagonais secundárias somam $3\cdot0\cdot4+2\cdot2\cdot1+1\cdot1\cdot1=0+4+1=5$. A diferença é $11-5=6$, confirmando o resultado. Jacobi não mudou o valor; apenas encurtou a conta.

Passo quatro: explore as consequências sem recalcular. Como $A$ tem ordem três e $\det(A)=6$, temos $\det(A^{T})=6$, $\det(2A)=2^{3}\cdot6=48$, $\det(A^{2})=36$ e $\det(A^{-1})=\dfrac{1}{6}$. Se trocarmos duas linhas de $A$, o determinante passa a $-6$; se, além disso, multiplicarmos uma linha por cinco, ele passa a $-30$. Cada operação tem um efeito conhecido, e o resultado final é o produto de todos eles.

Síntese para revisão ativa: Jacobi cria zeros sem mudar o valor, troca de filas inverte o sinal, fator numa fila sai uma vez e fator na matriz inteira sai elevado à ordem. Antes de expandir, procure dependência entre filas e simplifique.

## Pontos-chave

- Teorema de Jacobi: somar a uma fila um múltiplo de outra fila paralela não altera o determinante.
- Na operação de Jacobi, a fila de base não muda; só muda a fila que recebe a soma.
- Jacobi serve para criar zeros e triangularizar, encurtando Laplace ou dispensando a expansão.
- Trocar duas filas paralelas inverte o sinal do determinante; duas trocas restauram o sinal.
- Multiplicar uma fila por $k$ multiplica o determinante por $k$, uma única vez.
- Multiplicar a matriz inteira por $k$ dá $\det(kA)=k^{n}\det(A)$, com $n$ igual à ordem.
- Fila nula, filas iguais, proporcionais ou em combinação linear implicam determinante zero.
- $\det(A^{T})=\det(A)$: toda regra de linhas vale também para colunas.
- Binet: $\det(AB)=\det(A)\det(B)$; daí $\det(A^{2})=(\det A)^{2}$ e $\det(A^{-1})=\dfrac{1}{\det A}$.
- Em geral $\det(A+B)\neq\det(A)+\det(B)$: não existe Binet para soma.

## Fontes

- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson et al. Fundamentos de Matemática Elementar. São Paulo: Atual.
- LIMA, Elon Lages et al. A Matemática do Ensino Médio. Rio de Janeiro: Sociedade Brasileira de Matemática.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
