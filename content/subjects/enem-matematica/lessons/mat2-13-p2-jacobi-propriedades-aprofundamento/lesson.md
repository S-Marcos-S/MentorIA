# 13.2 - Teorema de Jacobi e Propriedades (Aprofundamento)

## 1. Intuição e Cenário Real

O determinante de uma matriz quadrada pode ser lido como um fator de escala: em ordem dois, o seu valor absoluto é a área do paralelogramo formado pelas colunas da matriz; em ordem três, é o volume do paralelepípedo correspondente. O sinal registra a orientação. Essa leitura explica, de uma só vez, quase todas as propriedades: se duas colunas são proporcionais, o paralelogramo desaba numa linha e a área é zero; se uma coluna é multiplicada por $k$, a área fica multiplicada por $k$; se duas colunas trocam de lugar, a orientação se inverte e o sinal muda.

Falta uma operação geométrica importante: o **cisalhamento**. Imagine um paralelogramo e deslize o lado de cima paralelamente à base, sem mudar a base nem a altura. A forma fica mais inclinada, mas a área não muda. Em linguagem de matrizes, esse deslizamento corresponde a somar a uma fila um múltiplo de outra fila paralela. É exatamente o **Teorema de Jacobi**: uma operação que muda bastante os elementos da matriz, mas não muda o determinante. Nesta parte, o objetivo é usar Jacobi e as demais propriedades como ferramentas de cálculo: criar zeros, triangularizar e reconhecer determinantes nulos sem aplicar Sarrus ou Laplace no escuro.

Ao longo da aula, **fila** significa uma linha ou uma coluna. Quase todas as propriedades valem dos dois lados, e escolher entre linhas e colunas é uma decisão estratégica: trabalha-se no lado em que os números forem mais simples.

## 2. Fundamentos Básicos

Recapitulando o painel de propriedades de uma matriz quadrada $A$ de ordem $n$. A transposta tem o mesmo determinante: $\det(A^t) = \det(A)$. Se uma fila é toda nula, $\det(A) = 0$. Se duas filas paralelas são iguais ou proporcionais, $\det(A) = 0$; mais geralmente, se uma fila é **combinação linear** das outras filas paralelas, isto é, soma de múltiplos delas, o determinante também é zero, porque aquela fila não traz direção nova. Trocar duas filas paralelas de posição inverte o sinal do determinante. Multiplicar todos os elementos de **uma única fila** por um número real $k$ multiplica o determinante por $k$; como consequência, multiplicar a matriz inteira por $k$ multiplica cada uma das $n$ filas, e por isso $\det(kA) = k^n \det(A)$. Se a matriz é triangular, superior ou inferior, o determinante é o produto dos elementos da diagonal principal, o que inclui a identidade, cujo determinante é um, e a diagonal, cujo determinante é o produto da diagonal.

Duas propriedades ligam matrizes diferentes. Pelo **Teorema de Binet**, $\det(AB) = \det(A) \cdot \det(B)$ para matrizes quadradas de mesma ordem. Se $A$ é invertível, o que equivale a $\det(A) \neq 0$, então $\det(A^{-1}) = \dfrac{1}{\det(A)}$. Repare no que **não** existe: não há fórmula simples para $\det(A + B)$ em termos de $\det(A)$ e $\det(B)$. Determinante não distribui sobre a soma de matrizes, e supor o contrário é um erro clássico.

## 3. Aprofundamento Técnico e Mecanismos

O Teorema de Jacobi afirma o seguinte: somar a uma fila um múltiplo de outra fila **paralela** não altera o determinante. Em notação de linhas, a operação é $L_i \leftarrow L_i + k L_j$, com $i \neq j$, e o mesmo vale para colunas, $C_i \leftarrow C_i + k C_j$. A fila de origem $L_j$ permanece intacta; só a fila de destino muda. Também é permitido somar uma combinação de várias outras filas de uma vez, como $L_3 \leftarrow L_3 + 2L_1 - L_2$, pois isso é apenas aplicar o teorema duas vezes seguidas.

Por que funciona? O determinante é linear em cada fila separadamente. Ao trocar $L_i$ por $L_i + kL_j$, o determinante se separa em duas parcelas: o determinante original mais $k$ vezes o determinante de uma matriz em que a fila $L_i$ foi substituída por $L_j$. Nessa segunda matriz há duas filas iguais, logo o seu determinante é zero, e sobra apenas o original. Esse argumento também mostra onde o teorema **não** se aplica: o coeficiente da própria fila de destino precisa continuar sendo um. Se a operação for $L_i \leftarrow 2L_i + L_j$, a parcela principal dobra, e o novo determinante é o dobro do original. E somar um múltiplo da fila a ela mesma, $L_i \leftarrow L_i + kL_i = (1 + k)L_i$, é simplesmente multiplicar uma fila por $1 + k$, o que multiplica o determinante por $1 + k$.

![Matriz três por três à esquerda, seta indicando subtrair quatro vezes a primeira linha da segunda e sete vezes a primeira linha da terceira, e matriz resultante à direita com zeros na primeira coluna abaixo da diagonal](images/jacobi-criando-zeros.webp)

A utilidade prática de Jacobi é **criar zeros** em posições escolhidas. Para zerar um elemento, usa-se como fila de origem uma fila que tenha um elemento conveniente na mesma coluna, de preferência $1$ ou $-1$, e escolhe-se o múltiplo que cancela o alvo. Criando zeros abaixo da diagonal principal, coluna a coluna, a matriz vira triangular superior, e o determinante passa a ser o produto da diagonal. É o mesmo escalonamento usado em sistemas lineares, com uma vantagem decisiva: como Jacobi não altera o determinante, não é preciso corrigir nada no final, desde que as outras operações sejam registradas. Trocar filas inverte o sinal, e multiplicar uma fila por $k$ multiplica o determinante por $k$; por isso, durante a triangularização, anote cada troca e cada multiplicação de fila como um **livro-caixa** do sinal e dos fatores. Ao terminar, $\det(A)$ é o produto da diagonal dividido pelos fatores registrados e com o sinal corrigido pelo número de trocas.

Jacobi também explica o determinante nulo por combinação linear. Se, por exemplo, $L_3 = 2L_1 - L_2$, a operação $L_3 \leftarrow L_3 - 2L_1 + L_2$ transforma a terceira linha numa linha de zeros sem alterar o determinante, e uma fila nula força determinante zero. Na prática, antes de calcular, vale procurar relações desse tipo entre filas: somas, diferenças e múltiplos evidentes denunciam o zero de imediato. Outra combinação útil é fatorar antes de operar: se todos os elementos de uma fila têm um fator comum, ele pode sair multiplicando o determinante, deixando números menores para as operações seguintes.

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM e nos vestibulares, as propriedades aparecem de três maneiras. A primeira é direta: dado $\det(A)$, pede-se o determinante de uma matriz obtida por trocas, multiplicações de filas e operações de Jacobi, e a resposta sai do livro-caixa, sem conhecer os elementos. A segunda é o reconhecimento: uma matriz com filas proporcionais, ou com uma fila igual à soma de outras, tem determinante zero, mesmo que os números pareçam trabalhosos. A terceira é o cálculo esperto: criar zeros com Jacobi para triangularizar, ou fatorar filas para reduzir os números antes de Sarrus.

As armadilhas são bem específicas. Confundir multiplicar **uma fila** por $k$ com multiplicar a **matriz** por $k$: no primeiro caso o determinante ganha um fator $k$; no segundo, ganha $k^n$, com $n$ igual à ordem. Esquecer que cada troca de filas inverte o sinal, principalmente quando a troca é feita só para trazer um $1$ para a posição de pivô. Aplicar Jacobi com coeficiente diferente de um na fila de destino, como em $L_2 \leftarrow 2L_2 - L_1$, achando que o determinante se conserva, quando na verdade ele dobra. Alterar a fila de origem no meio da operação, o que invalida o teorema. Somar uma linha a uma coluna, misturando filas que não são paralelas. E afirmar que $\det(A + B) = \det(A) + \det(B)$, fórmula que não existe. Antes de marcar, confira: quantas trocas houve, quais filas foram multiplicadas e por quanto, e se cada operação de Jacobi manteve o coeficiente um na fila de destino.

## 5. Exemplo Resolvido Passo a Passo

Calcule o determinante de $A = \begin{pmatrix} 2 & 1 & 3 \\ 4 & 5 & 6 \\ 1 & 0 & 2 \end{pmatrix}$ usando propriedades, sem Sarrus.

Passo um, escolher o pivô. A terceira linha começa com $1$, ideal para criar zeros. Trocar $L_1$ e $L_3$ inverte o sinal: a nova matriz é $\begin{pmatrix} 1 & 0 & 2 \\ 4 & 5 & 6 \\ 2 & 1 & 3 \end{pmatrix}$, com determinante igual a $-\det(A)$. Registro no livro-caixa: uma troca.

Passo dois, criar zeros na primeira coluna com Jacobi. A operação $L_2 \leftarrow L_2 - 4L_1$ transforma a segunda linha em $(0, 5, -2)$, e $L_3 \leftarrow L_3 - 2L_1$ transforma a terceira em $(0, 1, -1)$. Nenhuma das duas altera o determinante, e a matriz fica $\begin{pmatrix} 1 & 0 & 2 \\ 0 & 5 & -2 \\ 0 & 1 & -1 \end{pmatrix}$.

Passo três, zerar abaixo do segundo pivô. A terceira linha tem $1$ na segunda coluna, então trocamos $L_2$ e $L_3$, o que inverte o sinal outra vez: $\begin{pmatrix} 1 & 0 & 2 \\ 0 & 1 & -1 \\ 0 & 5 & -2 \end{pmatrix}$. Em seguida, $L_3 \leftarrow L_3 - 5L_2$ produz a terceira linha $(0, 0, 3)$, e a matriz fica triangular superior: $\begin{pmatrix} 1 & 0 & 2 \\ 0 & 1 & -1 \\ 0 & 0 & 3 \end{pmatrix}$.

Passo quatro, fechar a conta. O determinante da triangular é o produto da diagonal, $1 \cdot 1 \cdot 3 = 3$. Houve duas trocas de filas, e duas inversões de sinal se cancelam; nenhuma fila foi multiplicada. Logo, $\det(A) = 3$. O roteiro geral é esse: pivô conveniente, zeros por Jacobi, livro-caixa de trocas e fatores, e produto da diagonal no final.

## Pontos-chave

- Fila é linha ou coluna; as propriedades valem para os dois lados, sempre entre filas paralelas.
- $\det(A^t) = \det(A)$; fila nula, filas iguais, proporcionais ou em combinação linear dão determinante zero.
- Trocar duas filas paralelas inverte o sinal do determinante.
- Multiplicar uma fila por $k$ multiplica o determinante por $k$; multiplicar a matriz de ordem $n$ por $k$ dá $\det(kA) = k^n \det(A)$.
- Matriz triangular: determinante igual ao produto da diagonal principal.
- Binet: $\det(AB) = \det(A) \cdot \det(B)$. Inversa: $\det(A^{-1}) = \dfrac{1}{\det(A)}$, se $A$ for invertível.
- Não existe fórmula para $\det(A + B)$ a partir de $\det(A)$ e $\det(B)$.
- Jacobi: $L_i \leftarrow L_i + kL_j$, com $i \neq j$, não altera o determinante; a fila de origem fica intacta.
- O coeficiente da fila de destino precisa ser um: $L_i \leftarrow 2L_i + L_j$ dobra o determinante.
- Estratégia: criar zeros e triangularizar, registrando trocas e fatores num livro-caixa.

## Fontes

- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson; HAZZAN, Samuel. Fundamentos de Matemática Elementar: Sequências, Matrizes, Determinantes e Sistemas. São Paulo: Atual.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
