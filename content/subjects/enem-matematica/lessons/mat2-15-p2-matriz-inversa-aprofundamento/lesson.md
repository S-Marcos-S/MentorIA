# 15.2 - Matriz Inversa (Aprofundamento)

## 1. Intuição e Cenário Real

A fórmula de ordem dois resolve o caso pequeno, mas matrizes de ordem três pedem um método geral. O caminho clássico usa os **cofatores**: a inversa é a transposta da matriz dos cofatores dividida pelo determinante. Além do cálculo, o aprofundamento traz as propriedades que permitem manipular inversas sem calculá-las: inversa do produto, da transposta, de múltiplo escalar e o uso da inversa para resolver sistemas e equações matriciais.

É aqui que a inversa mostra sua utilidade prática: resolver $AX = B$ multiplicando pela inversa, do mesmo modo que isolamos a incógnita numa equação comum, com um cuidado novo, a ordem da multiplicação. Quem domina essas propriedades resolve questões inteiras sem montar matriz alguma.

![Diagrama escuro com a inversa pela adjunta dos cofatores, as propriedades do produto e da transposta e a resolução de sistema pela inversa](images/mat2-15-matriz-inversa.svg)

## 2. Fundamentos Básicos

O **cofator** de um elemento $a_{ij}$ é $C_{ij} = (-1)^{i+j} M_{ij}$, onde $M_{ij}$ é o determinante da matriz que sobra ao apagar a linha $i$ e a coluna $j$. A **matriz adjunta** de $A$, denotada por $\operatorname{adj}(A)$, é a transposta da matriz dos cofatores. A fórmula geral da inversa é

$$A^{-1} = \frac{1}{\det A} \operatorname{adj}(A),$$

válida para qualquer ordem, desde que $\det A \ne 0$. Em ordem dois, ela reproduz exatamente a receita de trocar a diagonal principal e os sinais da secundária: os cofatores são $d$, $-c$, $-b$ e $a$, e a transposição coloca cada um no seu lugar.

O ponto que mais gera erro é a **transposição**: a matriz dos cofatores, sem transpor, não é a adjunta. Esquecer esse passo produz uma inversa com os elementos fora da diagonal trocados, erro que só aparece em matrizes não simétricas e que a verificação pelo produto denuncia na hora.

Veja um caso de ordem três com estrutura simples: $A = \begin{bmatrix} 1 & 2 & 0 \\ 0 & 1 & 3 \\ 0 & 0 & 1 \end{bmatrix}$, triangular com diagonal de uns, logo $\det A = 1$. Sua inversa é $\begin{bmatrix} 1 & -2 & 6 \\ 0 & 1 & -3 \\ 0 & 0 & 1 \end{bmatrix}$, também triangular superior. Conferindo a primeira linha do produto: $1$, $-2 + 2 = 0$ e $6 - 6 = 0$, como pede a identidade. Matriz triangular invertível tem inversa triangular do mesmo tipo, com a diagonal formada pelos inversos dos elementos da diagonal original.

## 3. Aprofundamento Técnico e Mecanismos

As **propriedades** principais são quatro. A inversa da inversa devolve a matriz: $(A^{-1})^{-1} = A$. A inversa do produto inverte a ordem dos fatores: $(AB)^{-1} = B^{-1}A^{-1}$, como tirar os sapatos antes das meias, na ordem contrária de vestir. A inversa da transposta é a transposta da inversa: $(A^t)^{-1} = (A^{-1})^t$. E o múltiplo escalar sai invertido: $(kA)^{-1} = \frac{1}{k} A^{-1}$, para $k \ne 0$.

O determinante da inversa já apareceu com Binet: $\det(A^{-1}) = 1/\det A$. Combinando as propriedades, calculamos expressões como $\det((AB)^{-1}) = 1/(\det A \cdot \det B)$ sem conhecer matriz alguma, apenas os determinantes.

A aplicação central é resolver **sistemas** na forma matricial. Se $AX = B$ e $A$ é invertível, multiplicando os dois lados, à esquerda, por $A^{-1}$, obtemos $X = A^{-1}B$, solução única. Por exemplo, o sistema $2x + y = 5$, $x + 3y = 10$ tem matriz $A = \begin{bmatrix} 2 & 1 \\ 1 & 3 \end{bmatrix}$, de determinante $5$ e inversa $\frac{1}{5} \begin{bmatrix} 3 & -1 \\ -1 & 2 \end{bmatrix}$. Logo, $\begin{bmatrix} x \\ y \end{bmatrix} = \frac{1}{5} \begin{bmatrix} 3 & -1 \\ -1 & 2 \end{bmatrix} \begin{bmatrix} 5 \\ 10 \end{bmatrix} = \frac{1}{5} \begin{bmatrix} 5 \\ 15 \end{bmatrix} = \begin{bmatrix} 1 \\ 3 \end{bmatrix}$, ou seja, $x = 1$ e $y = 3$.

Em **equações matriciais**, a ordem da multiplicação decide o lado da inversa. De $AX = B$ sai $X = A^{-1}B$, multiplicando à esquerda; de $XA = B$ sai $X = BA^{-1}$, multiplicando à direita. Trocar o lado é o erro clássico, porque matrizes não comutam em geral. Da mesma forma, de $AXB = C$ obtemos $X = A^{-1}CB^{-1}$, desfazendo um fator de cada lado, na ordem inversa.

Um exemplo completo em ordem três ajuda a fixar o método dos cofatores. Para $A = \begin{bmatrix} 1 & 0 & 2 \\ 2 & 1 & 0 \\ 0 & 1 & 1 \end{bmatrix}$, o determinante, expandindo pela primeira linha, é $1 \cdot 1 + 2 \cdot 2 = 5$. Os cofatores da primeira linha são $1$, $-2$ e $2$, e a primeira coluna da adjunta, que vem da transposição, é formada por esses valores. Logo, o elemento da primeira linha e primeira coluna da inversa é $1/5$, e o da segunda linha e primeira coluna é $-2/5$, sem calcular os demais cofatores. Esse uso parcial da fórmula, pedindo só os elementos necessários, é uma economia real em prova e reforça por que a transposição precisa estar clara: é ela que decide de qual cofator vem cada elemento da inversa.

## 4. Como o ENEM Cobra e Pegadinhas

As questões de aprofundamento pedem elementos da inversa em ordem três, propriedades sem cálculo e resolução de sistemas pela inversa. O roteiro é decidir primeiro se a questão quer a matriz inteira ou só uma informação dela: muitas vezes, um único cofator dividido pelo determinante responde ao elemento pedido, sem calcular os outros oito.

A pegadinha número um é esquecer a transposição na adjunta. A número dois é escrever $(AB)^{-1} = A^{-1}B^{-1}$, sem inverter a ordem, por analogia falsa com números. A número três é multiplicar a inversa pelo lado errado ao isolar $X$ numa equação matricial.

Também aparece a confusão entre adjunta e inversa: a adjunta é a transposta dos cofatores, e a inversa é a adjunta dividida pelo determinante. Quando o determinante vale um, as duas coincidem, o que esconde o erro em exemplos mal escolhidos; em prova, confira sempre se a divisão foi feita.

Por fim, cuidado com o escalar: $(kA)^{-1} = \frac{1}{k}A^{-1}$, e não $kA^{-1}$. E se $k = 0$, a matriz $kA$ é a nula, singular, sem inversa alguma.

## 5. Exemplo Resolvido Passo a Passo

Sejam $A$ e $B$ matrizes invertíveis de ordem três com $\det A = 2$ e $\det B = -5$. Calcule $\det((AB)^{-1})$ e, sabendo que $AX = B$, expresse $X$ em função de $A$ e $B$.

Passo um: usar a propriedade da inversa do produto, $(AB)^{-1} = B^{-1}A^{-1}$, e Binet para separar os determinantes: $\det((AB)^{-1}) = \det(B^{-1}) \cdot \det(A^{-1})$.

Passo dois: substituir os determinantes das inversas pelos recíprocos: $\det(B^{-1}) = 1/(-5)$ e $\det(A^{-1}) = 1/2$. Logo, $\det((AB)^{-1}) = -1/10$, sem conhecer nenhum elemento das matrizes.

Passo três: isolar $X$ em $AX = B$ multiplicando os dois lados à esquerda por $A^{-1}$: $A^{-1}AX = A^{-1}B$, ou seja, $X = A^{-1}B$. Multiplicar à direita daria $BA^{-1}$, que em geral é outra matriz e não resolve a equação dada.

## 6. Síntese e Estratégia de Prova

O aprofundamento se resume a três reflexos: adjunta é cofatores transpostos, e a inversa é a adjunta dividida pelo determinante; inversa do produto inverte a ordem dos fatores; e, ao isolar uma matriz numa equação, a inversa multiplica pelo lado em que o fator aparece. Com esses reflexos, a maioria das questões se resolve por propriedades, reservando o cálculo completo da inversa para quando a matriz inteira é realmente pedida.

## Pontos-chave

- A inversa geral é $A^{-1} = \frac{1}{\det A} \operatorname{adj}(A)$, onde a adjunta é a transposta da matriz dos cofatores.
- Esquecer a transposição dos cofatores é o erro mais comum no cálculo em ordem três; a verificação pelo produto o denuncia.
- Propriedades: $(A^{-1})^{-1} = A$, $(AB)^{-1} = B^{-1}A^{-1}$, $(A^t)^{-1} = (A^{-1})^t$ e $(kA)^{-1} = \frac{1}{k}A^{-1}$.
- O determinante da inversa é o recíproco: $\det(A^{-1}) = 1/\det A$.
- Sistema $AX = B$ com $A$ invertível tem solução única $X = A^{-1}B$; em $XA = B$, a solução é $X = BA^{-1}$, com a inversa do lado certo.
- Matriz triangular invertível tem inversa triangular do mesmo tipo, com a diagonal formada pelos inversos da diagonal original.

## Fontes

- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson; HAZZAN, Samuel. Fundamentos de Matemática Elementar: Sequências, Matrizes, Determinantes e Sistemas. São Paulo: Atual.
- BOLDRINI, José Luiz; COSTA, Sueli I. Rodrigues; FIGUEIREDO, Vera Lúcia; WETZLER, Henry G. Álgebra Linear. São Paulo: Harbra.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
