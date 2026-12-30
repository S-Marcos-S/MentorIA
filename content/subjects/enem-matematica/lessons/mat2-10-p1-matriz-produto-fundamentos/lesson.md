# 10.1 - Matriz: Produto (Fundamentos)

## 1. Intuição e Cenário Real

Dois clientes pedem três produtos. O primeiro pede $2$, $1$ e $3$ unidades; o segundo, $1$, $4$ e $2$. Se os preços unitários forem $10$, $5$ e $8$ reais, a conta do primeiro cliente não é uma soma qualquer: cada quantidade precisa ser multiplicada pelo preço do produto correspondente e só depois somada, $2 \cdot 10 + 1 \cdot 5 + 3 \cdot 8 = 49$ reais. É exatamente esse cruzamento entre uma linha de quantidades e uma coluna de preços que o produto de matrizes organiza.

Na parte anterior, somar matrizes era somar posição com posição. Multiplicar duas matrizes é outra operação, com regra própria: cada elemento do resultado nasce do encontro de uma **linha** da primeira matriz com uma **coluna** da segunda. Ela permite compor tabelas: quantidades com preços geram custos e coeficientes com incógnitas geram equações.

Nesta parte, dominamos os fundamentos: quando o produto existe, qual é a ordem do resultado, como calcular cada elemento sem se perder nos índices e quais propriedades valem. Veremos também por que trocar a ordem dos fatores muda o problema.

![Produto das matrizes A dois por três e B três por dois resultando em C dois por dois, com destaque para a linha dois de A e a coluna um de B gerando o elemento c vinte e um igual a três, e a regra de compatibilidade das ordens](images/matriz-produto.webp)

## 2. Fundamentos Básicos

O produto de $A$ por $B$, indicado por $AB$ ou $A \cdot B$, só existe quando o **número de colunas de $A$ é igual ao número de linhas de $B$**. Se $A$ é $m \times n$ e $B$ é $n \times p$, então $AB$ existe e tem ordem $m \times p$: conserva as linhas da primeira e as colunas da segunda. O número comum $n$, chamado de dimensão interna, desaparece no resultado; os números externos, $m$ e $p$, formam a ordem do produto.

$$ (m \times n) \cdot (n \times p) = m \times p. $$

Por exemplo, uma matriz $2 \times 3$ pode multiplicar uma $3 \times 2$, e o produto é $2 \times 2$. Já uma $2 \times 3$ não pode multiplicar outra $2 \times 3$, porque $3$ colunas da primeira não casam com $2$ linhas da segunda. Confira esse casamento antes de qualquer conta.

Para calcular, fixe uma linha de $A$ e uma coluna de $B$. Multiplique os elementos correspondentes, na ordem, e some todos os produtos. O elemento da linha $i$ e coluna $j$ do produto, chamado $c_{ij}$, usa a linha $i$ de $A$ e a coluna $j$ de $B$:

$$c_{ij} = a_{i1}b_{1j} + a_{i2}b_{2j} + \cdots + a_{in}b_{nj} = \sum_{k=1}^{n} a_{ik}b_{kj}.$$

Não é preciso decorar a fórmula com somatório; basta guardar o gesto: **linha da primeira, coluna da segunda, multiplica correspondentes e soma**. O índice $k$ apenas percorre as posições que casam: a coluna $k$ de $A$ com a linha $k$ de $B$. Por isso a condição de existência é indispensável: sem o mesmo número de elementos na linha e na coluna, sobraria termo sem par.

Considere $A = \begin{bmatrix} 1 & 2 & 3 \\ 4 & 0 & -1 \end{bmatrix}$, de ordem $2 \times 3$, e $B = \begin{bmatrix} 2 & 1 \\ 0 & 3 \\ 5 & -2 \end{bmatrix}$, de ordem $3 \times 2$. O produto $AB$ é $2 \times 2$. O elemento $c_{11}$ cruza a linha um de $A$ com a coluna um de $B$: $1 \cdot 2 + 2 \cdot 0 + 3 \cdot 5 = 17$. O elemento $c_{12}$ cruza a mesma linha com a coluna dois: $1 \cdot 1 + 2 \cdot 3 + 3 \cdot (-2) = 1$.

Na segunda linha, $c_{21} = 4 \cdot 2 + 0 \cdot 0 + (-1) \cdot 5 = 3$ e $c_{22} = 4 \cdot 1 + 0 \cdot 3 + (-1) \cdot (-2) = 6$. Portanto:

$$AB = \begin{bmatrix} 17 & 1 \\ 3 & 6 \end{bmatrix}.$$

Cada elemento de $AB$ resumiu três produtos.

## 3. Aprofundamento Técnico e Mecanismos

A primeira consequência é que o produto **não é comutativo em geral**: $AB$ e $BA$ são problemas diferentes. No exemplo anterior, $BA$ também existe, pois $B$ é $3 \times 2$ e $A$ é $2 \times 3$, mas o resultado é $3 \times 3$, nem sequer da mesma ordem de $AB$:

$$BA = \begin{bmatrix} 6 & 4 & 5 \\ 12 & 0 & -3 \\ -3 & 10 & 17 \end{bmatrix}.$$

Mesmo quando $AB$ e $BA$ têm a mesma ordem, como ocorre com duas matrizes quadradas do mesmo tamanho, os valores costumam diferir. Trocar os fatores só é permitido quando o problema garante essa igualdade; nunca por hábito da multiplicação de números.

Outras propriedades familiares continuam valendo, desde que as ordens permitam cada operação. O produto é **associativo**, $(AB)C = A(BC)$, ou seja, o agrupamento não muda o resultado, embora a ordem dos fatores deva ser mantida. Ele também é **distributivo** sobre a adição: $A(B + C) = AB + AC$ e $(A + B)C = AC + BC$. E um escalar pode sair do produto: $k(AB) = (kA)B = A(kB)$.

A **matriz identidade** faz o papel do número um. Se $A$ é $2 \times 3$, então $AI_3 = A$, porque $I_3$ tem três linhas e três colunas, e também $I_2A = A$, com a identidade de ordem dois à esquerda. Note que a identidade muda de tamanho conforme o lado: ela precisa casar com a dimensão que encontra. Já multiplicar por uma matriz nula de ordem compatível produz uma matriz nula, com a ordem dada pelas dimensões externas.

Um caso especial importante é o produto de uma matriz por uma **matriz coluna**. Se $A$ é $2 \times 3$ e $x$ é $3 \times 1$, então $Ax$ é $2 \times 1$: cada linha de $A$ cruzada com a única coluna de $x$ gera uma equação. É assim que um sistema linear ganha forma matricial, tema que será aprofundado depois. Do mesmo modo, uma matriz linha $1 \times n$ multiplicando uma coluna $n \times 1$ produz um único número, a soma dos produtos correspondentes, como na conta do cliente no início da aula.

Para não se perder no cálculo, trabalhe com método: escreva as ordens, confirme o casamento interno, preveja a ordem do resultado e calcule elemento a elemento, nomeando a linha e a coluna de cada um. Conferir um elemento isolado, como $c_{21}$, exige apenas a linha dois da primeira e a coluna um da segunda; não é necessário calcular a matriz inteira quando a questão pede um único valor.

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM, o produto aparece disfarçado de tabela de quantidades e preços, de produção e custos, de notas com pesos ou de conexões entre cidades. A questão raramente pede a matriz produto inteira; ela pede um total, uma comparação ou a interpretação de um elemento. O primeiro passo é traduzir: o que as linhas da primeira tabela representam, o que as colunas da segunda representam e qual cruzamento produz a resposta.

A pegadinha mais comum é multiplicar elemento a elemento, como se fosse a adição. Isso só faria sentido entre matrizes de mesma ordem e não é o produto matricial. A segunda é ignorar a condição de existência e tentar multiplicar ordens incompatíveis, ou prever a ordem do resultado usando os números internos em vez dos externos. Grave o desenho: os números do meio precisam ser iguais e somem; os das pontas ficam.

A terceira pegadinha é supor comutatividade. Se a tabela de quantidades multiplica a de preços, inverter a ordem pode nem existir ou gerar totais sem significado. A quarta é errar o pareamento dentro da linha e da coluna, multiplicando o primeiro elemento da linha pelo segundo da coluna, ou esquecer uma parcela da soma. Escrever as parcelas em ordem, uma para cada posição interna, evita esse deslize, principalmente com números negativos.

Também preste atenção às unidades: quantidade vezes preço gera valor em reais; peso vezes nota gera ponto ponderado. Se a unidade do elemento calculado não fizer sentido no contexto, provavelmente a linha ou a coluna escolhida está errada. Roteiro seguro: ordens, existência, ordem do resultado, linha e coluna do elemento pedido e, só então, a soma dos produtos.

## 5. Exemplo Resolvido Passo a Passo

Dois clientes pedem três produtos nas quantidades $Q = \begin{bmatrix} 2 & 1 & 3 \\ 1 & 4 & 2 \end{bmatrix}$, com linhas sendo clientes e colunas sendo produtos. Dois fornecedores cobram, por unidade, os preços $P = \begin{bmatrix} 10 & 12 \\ 5 & 4 \\ 8 & 9 \end{bmatrix}$, com linhas sendo produtos e colunas sendo fornecedores. Quanto cada cliente pagaria em cada fornecedor, e qual é mais barato para cada um?

Passo um: conferir as ordens. $Q$ é $2 \times 3$ e $P$ é $3 \times 2$; as dimensões internas casam, $3$ com $3$, logo $QP$ existe e é $2 \times 2$. Cada linha do resultado será um cliente e cada coluna, um fornecedor.

Passo dois: calcular os quatro elementos, cruzando cada linha de pedidos com cada coluna de preços. Para o primeiro cliente: $2 \cdot 10 + 1 \cdot 5 + 3 \cdot 8 = 49$ no fornecedor um e $2 \cdot 12 + 1 \cdot 4 + 3 \cdot 9 = 55$ no fornecedor dois. Para o segundo cliente: $1 \cdot 10 + 4 \cdot 5 + 2 \cdot 8 = 46$ e $1 \cdot 12 + 4 \cdot 4 + 2 \cdot 9 = 46$.

$$QP = \begin{bmatrix} 49 & 55 \\ 46 & 46 \end{bmatrix}.$$

Passo três: interpretar. O primeiro cliente paga menos no fornecedor um, $49$ contra $55$ reais. O segundo cliente paga o mesmo nos dois, $46$ reais. O produto fez as quatro contas de uma só vez, cada posição rotulada por cliente e fornecedor.

## Pontos-chave

- O produto $AB$ só existe quando o número de colunas de $A$ iguala o número de linhas de $B$; se $A$ é $m \times n$ e $B$ é $n \times p$, o resultado é $m \times p$.
- Cada elemento $c_{ij}$ cruza a linha $i$ de $A$ com a coluna $j$ de $B$: multiplica os correspondentes, na ordem, e soma todos os produtos.
- Produto de matrizes não é multiplicação elemento a elemento e não é comutativo em geral: $AB$ e $BA$ podem ter ordens diferentes ou valores diferentes.
- Valem associatividade, distributividade sobre a adição e saída do escalar, sempre mantendo a ordem dos fatores e conferindo a compatibilidade das ordens.
- A identidade faz o papel do um, com tamanho ajustado ao lado em que aparece; a matriz nula compatível produz matriz nula.
- No ENEM, traduza linhas e colunas antes de calcular: quantidades vezes preços geram custos, e cada posição do resultado tem significado próprio.

## Fontes

- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson; HAZZAN, Samuel. Fundamentos de Matemática Elementar: Sequências, Matrizes, Determinantes e Sistemas. São Paulo: Atual.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
