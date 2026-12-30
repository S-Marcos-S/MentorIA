# 10.2 - Matriz: Produto (Aprofundamento)

## 1. Intuição e Cenário Real

Uma cantina vende três itens e registra as quantidades numa matriz linha: foram vendidos quatro sanduíches, três sucos e dois bolos. Os preços unitários ficam numa matriz coluna, com dez, cinco e sete reais, na mesma ordem dos itens. O faturamento não sai multiplicando posição por posição e guardando três resultados separados: ele é a soma dos produtos correspondentes, $4 \cdot 10 + 3 \cdot 5 + 2 \cdot 7 = 69$ reais. Esse gesto, multiplicar pares correspondentes e somar tudo, é o coração do **produto de matrizes**.

O aprofundamento está em perceber que o produto combina duas tabelas inteiras. Se houver várias cantinas, cada linha guarda as quantidades de uma delas; se houver vários cenários de preço, cada coluna guarda um cenário. O produto cruza cada linha da primeira matriz com cada coluna da segunda e cada elemento responde quanto esta linha rende neste cenário. É por isso que ele aparece em custos, estoques, notas ponderadas e sistemas lineares, sempre respeitando a ordem dos fatores.

## 2. Fundamentos Básicos

Recapitulando a regra: o produto $AB$ existe somente quando o número de **colunas de $A$** é igual ao número de **linhas de $B$**. Se $A$ tem ordem $m \times n$ e $B$ tem ordem $n \times p$, então $AB$ tem ordem $m \times p$: os números internos, os dois iguais a $n$, se encontram e desaparecem; os externos, $m$ e $p$, formam a ordem do resultado. O elemento $c_{ij}$ de $C = AB$ é a soma dos produtos da linha $i$ de $A$ pelos elementos correspondentes da coluna $j$ de $B$, isto é, $c_{ij} = a_{i1}b_{1j} + a_{i2}b_{2j} + \cdots + a_{in}b_{nj}$.

Veja com $A = \begin{pmatrix} 2 & 1 & 3 \\ 0 & 4 & 1 \end{pmatrix}$, de ordem $2 \times 3$, e $B = \begin{pmatrix} 1 & 2 \\ 3 & 0 \\ 2 & 5 \end{pmatrix}$, de ordem $3 \times 2$. O produto $AB$ existe e tem ordem $2 \times 2$. A primeira linha de $A$ cruzada com a primeira coluna de $B$ dá $c_{11} = 2 \cdot 1 + 1 \cdot 3 + 3 \cdot 2 = 11$; com a segunda coluna, $c_{12} = 2 \cdot 2 + 1 \cdot 0 + 3 \cdot 5 = 19$. A segunda linha de $A$ gera $c_{21} = 0 \cdot 1 + 4 \cdot 3 + 1 \cdot 2 = 14$ e $c_{22} = 0 \cdot 2 + 4 \cdot 0 + 1 \cdot 5 = 5$. Logo, $AB = \begin{pmatrix} 11 & 19 \\ 14 & 5 \end{pmatrix}$. Antes de qualquer conta, confira a compatibilidade e escreva a ordem do resultado: esse hábito elimina metade dos erros.

![Esquema do produto de matrizes: primeira linha da matriz A destacada, segunda coluna da matriz B destacada e elemento correspondente destacado na matriz produto C](images/produto-matrizes.webp)

Dois casos extremos merecem nome. Uma matriz linha $1 \times n$ vezes uma matriz coluna $n \times 1$ produz um único número, a soma dos produtos correspondentes. Já uma coluna $m \times 1$ vezes uma linha $1 \times p$ produz uma matriz $m \times p$ cheia. A mesma regra gera um escalar num sentido e uma tabela inteira no outro: a ordem dos fatores importa.

## 3. Aprofundamento Técnico e Mecanismos

A propriedade mais cobrada é justamente a que **não** vale: em geral, $AB \neq BA$. No exemplo anterior, $BA$ também existe, mas tem ordem $3 \times 3$, diferente da ordem de $AB$, logo os dois produtos nem sequer podem ser iguais. Mesmo entre quadradas de mesma ordem a igualdade falha: com $A = \begin{pmatrix} 1 & 2 \\ 3 & 4 \end{pmatrix}$ e $B = \begin{pmatrix} 0 & 1 \\ 1 & 0 \end{pmatrix}$, tem-se $AB = \begin{pmatrix} 2 & 1 \\ 4 & 3 \end{pmatrix}$ e $BA = \begin{pmatrix} 3 & 4 \\ 1 & 2 \end{pmatrix}$. Há ainda situações em que $AB$ existe e $BA$ não existe: basta que as colunas de $A$ combinem com as linhas de $B$, mas as colunas de $B$ não combinem com as linhas de $A$. Quando $AB = BA$, dizemos que as matrizes **comutam**, o que é exceção e precisa ser verificado, nunca presumido.

As propriedades que valem são a **associativa**, $(AB)C = A(BC)$, que permite agrupar como for mais econômico; as **distributivas**, $A(B + C) = AB + AC$ e $(A + B)C = AC + BC$, sempre que as ordens forem compatíveis; e a compatibilidade com o escalar, $k(AB) = (kA)B = A(kB)$. A **matriz identidade** é o elemento neutro, mas atenção às ordens: para $A$ de ordem $m \times n$, vale $I_m A = A$ e $A I_n = A$, com identidades de tamanhos possivelmente diferentes dos dois lados. A **transposta do produto** inverte a ordem dos fatores: $(AB)^t = B^t A^t$, e conferir as ordens dos dois lados confirma a fórmula.

Para matriz quadrada, multiplicar por ela mesma define a **potência**: $A^2 = AA$, $A^3 = A^2 A$ e, por convenção, $A^0 = I$. Um exemplo elegante é $A = \begin{pmatrix} 1 & 1 \\ 0 & 1 \end{pmatrix}$, para a qual $A^2 = \begin{pmatrix} 1 & 2 \\ 0 & 1 \end{pmatrix}$ e, em geral, $A^n = \begin{pmatrix} 1 & n \\ 0 & 1 \end{pmatrix}$. Como a comutatividade falha, produtos notáveis mudam: $(A + B)^2 = A^2 + AB + BA + B^2$, e só vira $A^2 + 2AB + B^2$ se $A$ e $B$ comutarem. Da mesma forma, $(AB)^2$ não é, em geral, $A^2 B^2$.

Duas consequências surpreendem quem vem dos números reais. Primeiro, $AB$ pode ser a matriz nula sem que $A$ ou $B$ sejam nulas: com $A = \begin{pmatrix} 1 & 1 \\ 1 & 1 \end{pmatrix}$ e $B = \begin{pmatrix} 1 & -1 \\ -1 & 1 \end{pmatrix}$, cada cruzamento de linha com coluna soma zero e $AB$ é nula. Segundo, por isso mesmo, **não se pode cancelar** um fator comum: de $AB = AC$ não segue $B = C$. Por fim, multiplicar por uma matriz diagonal escala linhas ou colunas: se $D$ é diagonal com entradas dois e três e $A = \begin{pmatrix} 1 & 4 \\ 5 & 6 \end{pmatrix}$, então $DA = \begin{pmatrix} 2 & 8 \\ 15 & 18 \end{pmatrix}$ multiplica cada linha pelo elemento correspondente da diagonal, enquanto $AD = \begin{pmatrix} 2 & 12 \\ 10 & 18 \end{pmatrix}$ multiplica cada coluna. Produto de triangulares superiores continua triangular superior, e produto de diagonais multiplica as diagonais elemento a elemento.

O produto também escreve sistemas lineares de forma compacta: as equações $2x + y = 5$ e $x + 3y = 10$ viram $\begin{pmatrix} 2 & 1 \\ 1 & 3 \end{pmatrix} \begin{pmatrix} x \\ y \end{pmatrix} = \begin{pmatrix} 5 \\ 10 \end{pmatrix}$, pois cada linha de coeficientes cruza com a coluna das incógnitas e reproduz uma equação.

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM, o produto vem disfarçado de contexto: quantidades cruzadas com preços, notas cruzadas com pesos, produções cruzadas com custos. O enunciado raramente manda multiplicar matrizes; cabe montar as tabelas na ordem certa, para cada linha cruzar com a coluna correspondente. Se as ordens não combinarem, provavelmente uma tabela precisa ser transposta antes.

As armadilhas mais comuns são estas. Multiplicar elemento a elemento, como se fosse a soma: o produto é linha por coluna, com soma no fim. Conferir a compatibilidade ao contrário, comparando linhas de $A$ com colunas de $B$ em vez de colunas de $A$ com linhas de $B$. Errar a ordem do resultado, que é formada pelos números externos. Trocar a ordem dos fatores achando que nada muda, ou supor que, se $AB$ existe, $BA$ também existe. Usar a identidade do tamanho errado dos dois lados de uma matriz retangular. Esquecer de inverter os fatores na transposta do produto. Aplicar produtos notáveis dos números reais sem verificar a comutatividade. E concluir que um fator é nulo só porque o produto é nulo. Antes de marcar, faça três conferências: as ordens combinam, a ordem do resultado está certa e um elemento de teste, calculado linha por coluna, bate com a alternativa.

## 5. Exemplo Resolvido Passo a Passo

Determine $x$ para que o produto $AB$ seja uma matriz simétrica, sendo $A = \begin{pmatrix} x & 1 \\ 2 & 0 \end{pmatrix}$ e $B = \begin{pmatrix} 2 & 1 \\ 0 & 3 \end{pmatrix}$, e escreva esse produto.

Passo um, conferir ordens e montar o produto. As duas matrizes são $2 \times 2$, logo $AB$ existe e é $2 \times 2$. Calculando linha por coluna: $c_{11} = x \cdot 2 + 1 \cdot 0 = 2x$; $c_{12} = x \cdot 1 + 1 \cdot 3 = x + 3$; $c_{21} = 2 \cdot 2 + 0 \cdot 0 = 4$; $c_{22} = 2 \cdot 1 + 0 \cdot 3 = 2$. Portanto, $AB = \begin{pmatrix} 2x & x + 3 \\ 4 & 2 \end{pmatrix}$.

Passo dois, traduzir a condição. Ser simétrica significa que os elementos espelhados em relação à diagonal principal são iguais, ou seja, $c_{12} = c_{21}$. Isso gera a equação $x + 3 = 4$, cuja solução é $x = 1$. Repare que não foi preciso calcular $BA$: a condição fala apenas do produto $AB$, e trocar a ordem dos fatores mudaria o problema.

Passo três, substituir e conferir. Com $x = 1$, o produto fica $AB = \begin{pmatrix} 2 & 4 \\ 4 & 2 \end{pmatrix}$, simétrico, pois os elementos fora da diagonal valem ambos quatro. O roteiro geral: conferir a compatibilidade, calcular linha por coluna mantendo a incógnita, traduzir a condição para uma equação e conferir posição a posição.

## Pontos-chave

- O produto $AB$ existe somente se as colunas de $A$ forem tantas quantas as linhas de $B$: $(m \times n)(n \times p) = m \times p$.
- Cada elemento $c_{ij}$ é a soma dos produtos da linha $i$ de $A$ pela coluna $j$ de $B$; nunca é produto elemento a elemento.
- Em geral $AB \neq BA$: os produtos podem ter ordens diferentes, e um pode existir sem o outro.
- Valem associativa e distributivas; o escalar pode entrar em qualquer fator: $k(AB) = (kA)B = A(kB)$.
- Identidade é o neutro, com tamanho certo de cada lado: $I_m A = A$ e $A I_n = A$ para $A$ de ordem $m \times n$.
- Transposta do produto inverte os fatores: $(AB)^t = B^t A^t$.
- Potência é produto repetido da quadrada por si mesma, com $A^0 = I$; $(A + B)^2 = A^2 + AB + BA + B^2$.
- Produto nulo não implica fator nulo, e não se pode cancelar fator comum dos dois lados de uma igualdade.
- Multiplicar por diagonal à esquerda escala as linhas; à direita, escala as colunas.
- Sistemas lineares se escrevem como produto da matriz dos coeficientes pela coluna das incógnitas.

## Fontes

- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson; HAZZAN, Samuel. Fundamentos de Matemática Elementar: Sequências, Matrizes, Determinantes e Sistemas. São Paulo: Atual.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
