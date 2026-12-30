# 9.1 - Matriz: Conceito e Operações Básicas (Fundamentos)

## 1. Intuição e Cenário Real

Imagine o estoque de duas lojas que vendem três produtos: a primeira tem $12$, $8$ e $5$ unidades; a segunda, $7$, $10$ e $6$. Soltos, esses números perdem o essencial: a qual loja e produto cada um pertence. Numa tabela, cada posição ganha significado fixo, e somar ou atualizar o estoque vira uma operação sobre a tabela inteira.

É isso que uma **matriz** faz: organiza números em linhas e colunas para que a posição carregue informação. Notas por aluno e disciplina, distâncias entre cidades, preços por loja e produto e coeficientes de um sistema são dados que vivem em forma de matriz. No ENEM, ela costuma vir disfarçada de tabela, e a primeira tarefa é traduzir: o que cada linha e cada coluna representam e qual posição é pedida.

Nesta parte, dominamos a linguagem: ordem, localização de um elemento, tipos comuns e as operações de igualdade, transposição, adição, subtração e multiplicação por um número. O produto entre duas matrizes, de regra própria, fica para a parte seguinte.

![Matriz A de ordem dois por três somada elemento a elemento com a matriz B de mesma ordem, com destaque para o elemento da linha dois e coluna três, e resumo de transposta, multiplicação por escalar e igualdade](images/matriz-conceito-operacoes.webp)

## 2. Fundamentos Básicos

Uma **matriz** é uma tabela retangular de números dispostos em **linhas**, as filas horizontais, e **colunas**, as filas verticais. Se uma matriz tem $m$ linhas e $n$ colunas, dizemos que ela é de **ordem** $m \times n$, lido como m por n, sempre nessa ordem: primeiro as linhas, depois as colunas. Considere a matriz:

$$A = \begin{bmatrix} 3 & -2 & 0 \\ 5 & 1 & 4 \end{bmatrix}.$$

Ela tem duas linhas e três colunas, logo é uma matriz $2 \times 3$, com seis elementos no total. Cada elemento é indicado por $a_{ij}$, em que o primeiro índice $i$ indica a **linha** e o segundo índice $j$ indica a **coluna**. Assim, $a_{11} = 3$ é o elemento da primeira linha e primeira coluna, $a_{12} = -2$ está na primeira linha e segunda coluna, e $a_{23} = 4$ está na segunda linha e terceira coluna. Trocar os índices troca o elemento: $a_{12} = -2$, mas $a_{21} = 5$. A abreviação $A = (a_{ij})_{m \times n}$ resume tudo isso: A é a matriz de ordem $m \times n$ cujos elementos são os $a_{ij}$.

Alguns tipos merecem nome. A **matriz linha** tem uma só linha, ordem $1 \times n$; a **matriz coluna**, uma só coluna, ordem $m \times 1$. A **matriz quadrada** tem linhas e colunas em igual número; nela, a **diagonal principal** reúne os elementos com $i = j$ e a **diagonal secundária**, os com $i + j = n + 1$. A **matriz nula** só tem zeros. A **matriz identidade** $I$ é quadrada, com $1$ na diagonal principal e $0$ no resto, como $I_2 = \begin{bmatrix} 1 & 0 \\ 0 & 1 \end{bmatrix}$.

Duas matrizes são **iguais** quando têm a mesma ordem e elementos correspondentes iguais; cada posição gera uma igualdade de números. Se $\begin{bmatrix} x + 1 & 2 \\ 3 & y \end{bmatrix} = \begin{bmatrix} 5 & 2 \\ 3 & -4 \end{bmatrix}$, então $x + 1 = 5$, logo $x = 4$, e $y = -4$. Ordens diferentes nunca são iguais, mesmo com os mesmos números.

Uma matriz também pode nascer de uma **lei de formação**, regra que calcula cada elemento pela posição. Com $C = (c_{ij})_{2 \times 2}$ e $c_{ij} = 2i + j$, temos $c_{11} = 3$, $c_{12} = 4$, $c_{21} = 5$ e $c_{22} = 6$, ou seja, $C = \begin{bmatrix} 3 & 4 \\ 5 & 6 \end{bmatrix}$, substituindo linha e coluna sem trocar os índices.

## 3. Aprofundamento Técnico e Mecanismos

A **matriz transposta** de $A$, indicada por $A^t$, é obtida trocando linhas por colunas: a primeira linha de $A$ vira a primeira coluna de $A^t$, a segunda linha vira a segunda coluna, e assim por diante. Se $A$ é $m \times n$, então $A^t$ é $n \times m$. Para a matriz $A$ do início, de ordem $2 \times 3$, a transposta é de ordem $3 \times 2$:

$$A^t = \begin{bmatrix} 3 & 5 \\ -2 & 1 \\ 0 & 4 \end{bmatrix}.$$

Nenhum número muda, só as posições: quem estava em $(i, j)$ passa para $(j, i)$, e transpor duas vezes devolve a original, $(A^t)^t = A$. Quadrada igual à própria transposta é **simétrica**, como $\begin{bmatrix} 1 & 7 \\ 7 & 2 \end{bmatrix}$. Já a **matriz oposta** $-A$ mantém a ordem e troca todos os sinais: $-A = \begin{bmatrix} -3 & 2 & 0 \\ -5 & -1 & -4 \end{bmatrix}$. Uma muda posições; a outra, sinais.

A **adição** de matrizes só existe entre matrizes de **mesma ordem** e é feita elemento a elemento, somando os correspondentes. Com $B = \begin{bmatrix} 1 & 4 & -3 \\ 2 & -5 & 6 \end{bmatrix}$, também $2 \times 3$, temos:

$$A + B = \begin{bmatrix} 3 + 1 & -2 + 4 & 0 + (-3) \\ 5 + 2 & 1 + (-5) & 4 + 6 \end{bmatrix} = \begin{bmatrix} 4 & 2 & -3 \\ 7 & -4 & 10 \end{bmatrix}.$$

A **subtração** subtrai os correspondentes, ou soma a oposta: $A - B = A + (-B) = \begin{bmatrix} 2 & -6 & 3 \\ 3 & 6 & -2 \end{bmatrix}$. O resultado conserva a ordem. Somar $2 \times 3$ com $3 \times 2$ não é permitido: sem correspondência posição a posição, a operação não está definida.

A **multiplicação por um número real**, ou por **escalar**, multiplica todos os elementos pelo mesmo número, sem mudar a ordem: $2A = \begin{bmatrix} 6 & -4 & 0 \\ 10 & 2 & 8 \end{bmatrix}$. Combinando operações, primeiro o escalar: $2A - B = \begin{bmatrix} 5 & -8 & 3 \\ 8 & 7 & 2 \end{bmatrix}$. Valem as propriedades dos números: adição comutativa e associativa, $A + (-A)$ é a matriz nula e $k(A + B) = kA + kB$, o que permite isolar a incógnita em equações matriciais simples de mesma ordem.

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM, matriz vem como tabela de vendas, distâncias, notas ou conexões, e a questão pede ler uma posição, somar tabelas ou multiplicar valores por um fator. Traduza antes: o que cada linha e coluna representam e qual elemento é pedido. Quem pula essa leitura soma a linha errada ou responde o elemento transposto.

A pegadinha mais clássica é trocar linha e coluna. Na ordem $m \times n$, o primeiro número conta as linhas; em $a_{ij}$, o primeiro índice é a linha. Uma matriz $2 \times 3$ tem duas linhas e três colunas, e seu elemento $a_{23}$ existe, mas $a_{32}$ não, porque não há terceira linha. A segunda pegadinha é tentar somar ou subtrair matrizes de ordens diferentes, ou supor que a transposta de uma matriz $2 \times 3$ continua $2 \times 3$, quando ela passa a ser $3 \times 2$. A terceira é multiplicar por um escalar apenas alguns elementos, esquecendo um zero ou um número negativo: o escalar atinge todos os elementos, inclusive os negativos, que trocam de sinal quando o escalar é negativo.

Não confunda o vocabulário: oposta troca sinais, transposta troca posições, identidade tem uns na diagonal principal. E atenção: multiplicar duas matrizes não é multiplicar elemento a elemento, como veremos na próxima parte. Roteiro seguro: ordem, índices, existência da operação e, só então, o cálculo posição a posição.

## 5. Exemplo Resolvido Passo a Passo

As vendas da manhã de duas lojas e três produtos são $M = \begin{bmatrix} 12 & 8 & 5 \\ 7 & 10 & 6 \end{bmatrix}$, linha igual a loja, coluna igual a produto. À tarde, $T = \begin{bmatrix} 9 & 6 & 4 \\ 11 & 5 & 8 \end{bmatrix}$. Determine o total do dia e quantas unidades do produto dois a segunda loja vendeu.

Passo um: $M$ e $T$ têm a mesma ordem, $2 \times 3$, e as posições correspondem. O total é $M + T$, elemento a elemento, somando manhã e tarde da mesma loja e produto.

Passo dois: efetuar a soma posição a posição:

$$M + T = \begin{bmatrix} 12 + 9 & 8 + 6 & 5 + 4 \\ 7 + 11 & 10 + 5 & 6 + 8 \end{bmatrix} = \begin{bmatrix} 21 & 14 & 9 \\ 18 & 15 & 14 \end{bmatrix}.$$

Passo três: o produto dois da segunda loja é a posição $(2, 2)$ do total: $15$ unidades, conferindo com $10$ de manhã mais $5$ à tarde. A matriz organiza a conta, mas quem decide a resposta é a leitura da posição.

## Pontos-chave

- Uma matriz $m \times n$ tem $m$ linhas e $n$ colunas; o elemento $a_{ij}$ fica na linha $i$ e na coluna $j$, nessa ordem, e trocar os índices muda o elemento.
- Tipos básicos: linha ($1 \times n$), coluna ($m \times 1$), quadrada ($n \times n$, com diagonais principal e secundária), nula (só zeros) e identidade (uns na diagonal principal, zeros no resto).
- Matrizes iguais têm a mesma ordem e elementos correspondentes iguais; cada posição gera uma equação, e uma lei de formação calcula cada elemento a partir de sua linha e coluna.
- A transposta $A^t$ troca linhas por colunas e inverte a ordem, de $m \times n$ para $n \times m$; a oposta $-A$ mantém a ordem e troca todos os sinais.
- Adição e subtração só existem entre matrizes de mesma ordem e são feitas elemento a elemento, conservando a ordem do resultado.
- Multiplicar por um escalar multiplica todos os elementos, inclusive negativos e zeros, sem mudar a ordem; no ENEM, traduza linhas e colunas antes de calcular.

## Fontes

- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson; HAZZAN, Samuel. Fundamentos de Matemática Elementar: Sequências, Matrizes, Determinantes e Sistemas. São Paulo: Atual.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
