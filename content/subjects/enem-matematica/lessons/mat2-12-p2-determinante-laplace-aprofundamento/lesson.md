# 12.2 - Determinante: Teorema de Laplace (Aprofundamento)

## 1. Intuição e Cenário Real

A regra de Sarrus resolve bem o determinante de ordem três, mas para por aí. Se a matriz tem ordem quatro, cinco ou mais, não existe um desenho de diagonais que funcione: estender o esquema de Sarrus para a ordem quatro produz um número, mas esse número não é o determinante. É preciso um método que reduza o problema grande a problemas menores já conhecidos. Esse método é o **teorema de Laplace**, também chamado de desenvolvimento ou expansão por cofatores.

A ideia é recursiva: o determinante de ordem quatro vira soma de produtos com determinantes de ordem três, calculáveis por Sarrus ou por nova expansão, até restarem ordens dois ou um. O aprofundamento está nas peças dessa desmontagem: **menor complementar**, **cofator**, tabuleiro de sinais e a estratégia de escolher a fila com mais zeros.

## 2. Fundamentos Básicos

Recapitulando: na ordem um, $\det(a_{11}) = a_{11}$; na ordem dois, $\det \begin{pmatrix} a & b \\ c & d \end{pmatrix} = ad - bc$; na ordem três, vale Sarrus. Laplace generaliza essas fórmulas para qualquer ordem.

Dado um elemento $a_{ij}$ de uma matriz quadrada $A$ de ordem $n$, o **menor complementar** $M_{ij}$ é o determinante da matriz de ordem $n - 1$ obtida ao apagar a linha $i$ e a coluna $j$ de $A$, isto é, a linha e a coluna que se cruzam naquele elemento. O que sobra mantém a ordem relativa dos demais elementos, sem embaralhar posições. Já o **cofator** (ou complemento algébrico) $C_{ij}$ é o menor complementar com um sinal que depende da posição: $C_{ij} = (-1)^{i+j} M_{ij}$. Se $i + j$ é par, o cofator é igual ao menor; se é ímpar, é o seu oposto.

Os sinais formam um tabuleiro que começa com mais no canto superior esquerdo e alterna a cada passo, como casas de um tabuleiro de xadrez: na ordem três, as linhas de sinais são $+ - +$, $- + -$ e $+ - +$. Memorizar o tabuleiro evita calcular potências de $-1$ a cada termo, mas a regra que o gera continua sendo a paridade de $i + j$.

Veja com números. Para $B = \begin{pmatrix} 3 & 2 & 1 \\ 1 & 0 & 4 \\ 2 & 5 & 3 \end{pmatrix}$, o menor complementar de $a_{12} = 2$ apaga a primeira linha e a segunda coluna, restando $\begin{pmatrix} 1 & 4 \\ 2 & 3 \end{pmatrix}$, cujo determinante é $1 \cdot 3 - 4 \cdot 2 = -5$. Logo $M_{12} = -5$ e, como $1 + 2 = 3$ é ímpar, $C_{12} = -(-5) = 5$. Já o menor de $a_{23} = 4$ apaga a segunda linha e a terceira coluna, restando $\begin{pmatrix} 3 & 2 \\ 2 & 5 \end{pmatrix}$, com determinante $15 - 4 = 11$; como $2 + 3 = 5$ é ímpar, $C_{23} = -11$. Menor e cofator só coincidem nas posições de soma par.

## 3. Aprofundamento Técnico e Mecanismos

O **teorema de Laplace** afirma: o determinante de uma matriz quadrada é a soma dos produtos dos elementos de uma fila qualquer, linha ou coluna, pelos respectivos cofatores. Expandindo pela linha $i$, $\det A = a_{i1} C_{i1} + a_{i2} C_{i2} + \cdots + a_{in} C_{in}$. Expandindo pela coluna $j$, $\det A = a_{1j} C_{1j} + a_{2j} C_{2j} + \cdots + a_{nj} C_{nj}$. Qualquer fila serve e todas dão o mesmo resultado; a liberdade de escolha é justamente a ferramenta estratégica do método.

Confira na ordem três com $A = \begin{pmatrix} 2 & 1 & 3 \\ 0 & 4 & 5 \\ 1 & 0 & 2 \end{pmatrix}$. A segunda linha tem um zero, então expandimos por ela: $\det A = 0 \cdot C_{21} + 4 \cdot C_{22} + 5 \cdot C_{23}$. O cofator $C_{22}$ tem sinal positivo e menor $\det \begin{pmatrix} 2 & 3 \\ 1 & 2 \end{pmatrix} = 4 - 3 = 1$, logo $C_{22} = 1$. O cofator $C_{23}$ tem sinal negativo e menor $\det \begin{pmatrix} 2 & 1 \\ 1 & 0 \end{pmatrix} = -1$, logo $C_{23} = -(-1) = 1$. Portanto $\det A = 4 \cdot 1 + 5 \cdot 1 = 9$, o mesmo valor que Sarrus entrega. Repare no ganho: o zero eliminou um dos três menores, e os outros dois eram determinantes de ordem dois, imediatos.

Daí a estratégia central: **escolha a fila com mais zeros**. Cada zero apaga um termo inteiro, e o cofator correspondente nem é calculado. Depois, prefira elementos um ou menos um. Sem zeros à vista, fabrique-os: pelo teorema de Jacobi, somar a uma fila um múltiplo de outra fila paralela não altera o determinante. Cuidado apenas para não trocar filas de lugar, pois a troca inverte o sinal.

Numa matriz triangular, expandir pela fila com um único elemento não nulo mostra que o determinante é o produto da diagonal principal; vale também para a diagonal e a identidade. Fila inteira nula dá soma zero, e filas iguais ou proporcionais também anulam o determinante.

Há ainda uma identidade fina, útil em questões teóricas: multiplicar os elementos de uma fila pelos cofatores de **outra** fila paralela e somar dá sempre zero. É a expansão de um determinante com duas filas iguais, disfarçada. Em símbolos, para $i \neq k$, $a_{i1} C_{k1} + a_{i2} C_{k2} + \cdots + a_{in} C_{kn} = 0$. Não confunda com a expansão correta, em que elemento e cofator pertencem à mesma fila e à mesma posição.

Os cofatores formam a **matriz dos cofatores**; a transposta dela é a **matriz adjunta**, com $A \cdot \text{adj}(A) = (\det A) I$. Daí nascerá a fórmula da inversa: se $\det A \neq 0$, $A^{-1} = \frac{1}{\det A} \text{adj}(A)$.

![Matriz de ordem quatro com a segunda coluna destacada, mostrando dois zeros e os elementos quatro e um, ao lado da expansão de Laplace reduzida a dois termos](images/laplace-coluna-zeros.webp)

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM, determinantes aparecem nas ordens dois e três, muitas vezes com um parâmetro, pedindo seu valor para um determinante dado ou para a matriz não ter inversa, isto é, determinante nulo. Expandir pela fila do parâmetro ou dos zeros gera uma expressão simples, frequentemente linear. Em vestibulares, a ordem quatro com fila cheia de zeros é a cobrança clássica.

As armadilhas mais comuns são estas. Aplicar Sarrus em matriz de ordem quatro, repetindo colunas como se as diagonais bastassem: não bastam, e o resultado sai errado. Confundir menor complementar com cofator, esquecendo o sinal $(-1)^{i+j}$ nas posições de soma ímpar. Começar o tabuleiro de sinais com menos no canto superior esquerdo, invertendo todos os sinais da expansão. Apagar a linha e a coluna erradas ao montar o menor, por exemplo removendo a linha do elemento vizinho. Expandir por uma fila usando cofatores de outra, o que dá zero e não o determinante. Esquecer de multiplicar cada cofator pelo respectivo elemento, somando só os cofatores. Escolher a primeira linha por hábito quando outra fila tem zeros e resolveria em um termo só. E, ao criar zeros com Jacobi, trocar filas de lugar sem inverter o sinal final. Antes de marcar, confira três coisas: a fila escolhida é a mais vazia, os sinais seguem o tabuleiro e cada termo é elemento vezes cofator da mesma posição.

## 5. Exemplo Resolvido Passo a Passo

Calcule, pelo teorema de Laplace, o determinante de $A = \begin{pmatrix} 2 & 0 & 1 & 3 \\ 1 & 4 & 0 & 2 \\ 0 & 0 & 5 & 1 \\ 3 & 1 & 2 & 0 \end{pmatrix}$.

Passo um, escolher a fila. A segunda coluna, $(0, 4, 0, 1)$, tem dois zeros, mais que qualquer outra fila. Expandindo por ela, só sobrevivem os termos dos elementos $a_{22} = 4$ e $a_{42} = 1$: $\det A = 4 \cdot C_{22} + 1 \cdot C_{42}$. Os cofatores dos zeros não serão calculados.

Passo dois, calcular $C_{22}$. A soma dos índices é $2 + 2 = 4$, par, sinal positivo. Apagando a segunda linha e a segunda coluna, resta $\begin{pmatrix} 2 & 1 & 3 \\ 0 & 5 & 1 \\ 3 & 2 & 0 \end{pmatrix}$, cujo determinante, por Sarrus, é $2 \cdot 5 \cdot 0 + 1 \cdot 1 \cdot 3 + 3 \cdot 0 \cdot 2 - 3 \cdot 5 \cdot 3 - 2 \cdot 1 \cdot 2 - 1 \cdot 0 \cdot 0 = 3 - 45 - 4 = -46$. Logo $C_{22} = -46$ e o termo vale $4 \cdot (-46) = -184$.

Passo três, calcular $C_{42}$. A soma dos índices é $4 + 2 = 6$, par, sinal positivo outra vez. Apagando a quarta linha e a segunda coluna, resta $\begin{pmatrix} 2 & 1 & 3 \\ 1 & 0 & 2 \\ 0 & 5 & 1 \end{pmatrix}$, com determinante $2 \cdot 0 \cdot 1 + 1 \cdot 2 \cdot 0 + 3 \cdot 1 \cdot 5 - 3 \cdot 0 \cdot 0 - 2 \cdot 2 \cdot 5 - 1 \cdot 1 \cdot 1 = 15 - 20 - 1 = -6$. Logo $C_{42} = -6$ e o termo vale $1 \cdot (-6) = -6$.

Passo quatro, somar: $\det A = -184 - 6 = -190$. O roteiro geral é esse: procurar a fila mais vazia, escrever só os termos não nulos, calcular cada cofator com o seu sinal e somar os produtos. Se a fila escolhida tivesse três zeros, restaria um único termo e o problema inteiro viraria um determinante de ordem três.

## Pontos-chave

- Sarrus só vale na ordem três; Laplace calcula determinantes de qualquer ordem, reduzindo a ordem passo a passo.
- Menor complementar $M_{ij}$: determinante do que resta ao apagar a linha $i$ e a coluna $j$ do elemento.
- Cofator: $C_{ij} = (-1)^{i+j} M_{ij}$; soma de índices par mantém o menor, ímpar troca o sinal.
- Os sinais formam um tabuleiro que começa com mais no canto superior esquerdo e alterna a cada passo.
- Teorema de Laplace: $\det A$ é a soma dos elementos de uma fila qualquer vezes os respectivos cofatores.
- Estratégia: expandir pela fila com mais zeros; cada zero elimina um termo e um cofator inteiro.
- Sem zeros à vista, o teorema de Jacobi cria zeros sem alterar o determinante, somando múltiplos de filas paralelas.
- Matriz triangular ou diagonal: o determinante é o produto dos elementos da diagonal principal.
- Fila nula, filas iguais ou proporcionais implicam determinante zero.
- Elementos de uma fila vezes cofatores de outra fila paralela somam zero; na mesma fila, somam o determinante.
- A transposta da matriz dos cofatores é a adjunta, e $A \cdot \text{adj}(A) = (\det A) I$, base da fórmula da inversa.

## Fontes

- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson; HAZZAN, Samuel. Fundamentos de Matemática Elementar: Sequências, Matrizes, Determinantes e Sistemas. São Paulo: Atual.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
