# 9.2 - Matriz: Conceito e Operações Básicas (Aprofundamento)

## 1. Intuição e Cenário Real

Uma rede tem duas lojas e vende três produtos. As vendas de um mês podem ser registradas numa tabela em que cada linha é uma loja e cada coluna é um produto: a loja um vendeu duas, cinco e uma unidade, e a loja dois vendeu quatro, zero e três unidades. Essa tabela é uma **matriz** de ordem $2 \times 3$, pois tem duas linhas e três colunas. A posição de cada número carrega significado: trocar valores de lugar é trocar qual loja vendeu qual produto.

Nesta parte, o foco muda da leitura da tabela para a sua **estrutura**. Padrões de zeros e repetições têm nomes próprios, como identidade, triangular e simétrica, e reconhecê-los poupa contas. A **transposta** reorganiza a mesma informação trocando o papel de linhas e colunas: no exemplo das lojas, a tabela transposta passa a ter uma linha para cada produto e uma coluna para cada loja, o que facilita comparar produtos em vez de lojas. E a **igualdade** transforma a comparação de tabelas num sistema: se dois registros coincidem posição a posição, cada posição gera uma equação.

## 2. Fundamentos Básicos

Recapitulando a base: uma matriz $A = (a_{ij})_{m \times n}$ tem $m$ linhas e $n$ colunas, e o elemento $a_{ij}$ fica na linha $i$ e na coluna $j$, sempre nessa ordem. A partir da forma e dos valores, surgem os tipos especiais. A **matriz linha** tem uma única linha, ordem $1 \times n$, e a **matriz coluna** tem uma única coluna, ordem $m \times 1$; as duas são transpostas uma da outra. A **matriz nula** tem todos os elementos iguais a zero, em qualquer ordem, e funciona como elemento neutro da adição. A **matriz quadrada** tem o mesmo número de linhas e colunas, ordem $n \times n$, dita simplesmente ordem $n$.

É na matriz quadrada que moram as diagonais. A **diagonal principal** reúne os elementos com $i = j$, do canto superior esquerdo ao inferior direito. A **diagonal secundária** reúne os elementos com $i + j = n + 1$, do canto superior direito ao inferior esquerdo. Numa matriz de ordem três, a principal é formada por $a_{11}$, $a_{22}$ e $a_{33}$, e a secundária por $a_{13}$, $a_{22}$ e $a_{31}$; repare que o elemento central pertence às duas.

Com as diagonais definidas, três tipos se descrevem pelo lugar dos zeros. A **matriz diagonal** é quadrada e tem zeros em todas as posições fora da diagonal principal, isto é, $a_{ij} = 0$ sempre que $i \neq j$. A **matriz identidade** $I_n$ é o caso particular em que a diagonal principal é toda formada por uns: $I_2 = \begin{pmatrix} 1 & 0 \\ 0 & 1 \end{pmatrix}$ e $I_3$ segue o mesmo padrão. A **matriz triangular superior** tem zeros abaixo da diagonal principal, ou seja, $a_{ij} = 0$ quando $i > j$; a **triangular inferior** tem zeros acima dela, $a_{ij} = 0$ quando $i < j$. Um ponto importante: os tipos se sobrepõem. A identidade é ao mesmo tempo diagonal e triangular dos dois lados, e toda matriz diagonal é triangular superior e inferior. Classificar não é escolher um único rótulo, é listar todos os padrões presentes.

## 3. Aprofundamento Técnico e Mecanismos

A **transposta** de $A$, indicada por $A^t$, é a matriz obtida trocando linhas por colunas: a linha $i$ de $A$ vira a coluna $i$ de $A^t$. Se $A$ tem ordem $m \times n$, então $A^t$ tem ordem $n \times m$, e o elemento que estava na posição $(i, j)$ passa para a posição $(j, i)$. Para a tabela das lojas, $A = \begin{pmatrix} 2 & 5 & 1 \\ 4 & 0 & 3 \end{pmatrix}$ tem transposta $A^t = \begin{pmatrix} 2 & 4 \\ 5 & 0 \\ 1 & 3 \end{pmatrix}$: a primeira linha de $A$, que era a loja um, virou a primeira coluna de $A^t$. Transponha escrevendo as linhas de $A$, uma a uma, como colunas de $A^t$, conferindo se a ordem inverteu.

![Matriz dois por três com linhas destacadas em cores, seta de transposição e matriz transposta três por dois com as mesmas linhas virando colunas](images/matriz-transposta.webp)

As propriedades da transposta são curtas e muito cobradas. Transpor duas vezes devolve a matriz original: $(A^t)^t = A$. A transposta da soma é a soma das transpostas, $(A + B)^t = A^t + B^t$, e o número real sai da transposição, $(kA)^t = kA^t$. No produto, que será detalhado na próxima parte, a ordem dos fatores se inverte: $(AB)^t = B^t A^t$. Não confunda transposta com **oposta**: a oposta $-A$ troca o sinal de todos os elementos mantendo a ordem e as posições, enquanto a transposta troca as posições mantendo os valores. São operações bem diferentes.

Quando a transposta se compara com a própria matriz, surgem dois tipos. A matriz quadrada é **simétrica** quando $A^t = A$, o que equivale a $a_{ij} = a_{ji}$ para todo par de posições: a diagonal principal funciona como espelho, e o elemento acima dela repete o elemento correspondente abaixo. A matriz $\begin{pmatrix} 2 & 3 & 4 \\ 3 & 5 & 7 \\ 4 & 7 & 6 \end{pmatrix}$ é simétrica porque $a_{12} = a_{21} = 3$, $a_{13} = a_{31} = 4$ e $a_{23} = a_{32} = 7$. A matriz é **antissimétrica** quando $A^t = -A$, ou seja, $a_{ij} = -a_{ji}$: os elementos espelhados são opostos e, como consequência, toda a diagonal principal é nula, pois cada elemento dela deveria ser igual ao próprio oposto. Simetria e antissimetria só fazem sentido em matriz quadrada, porque só nela $A$ e $A^t$ têm a mesma ordem e podem ser comparadas. Se uma matriz é simétrica e antissimétrica ao mesmo tempo, cada elemento satisfaz $a_{ij} = a_{ji}$ e $a_{ij} = -a_{ji}$, logo é zero: é a matriz nula.

A **igualdade** de matrizes exige duas condições simultâneas: mesma ordem e elementos correspondentes iguais. Se $A$ e $B$ têm ordens diferentes, elas não são iguais, mesmo que contenham os mesmos números; em particular, uma matriz $2 \times 3$ nunca é igual à sua transposta $3 \times 2$. Cumprida a condição da ordem, cada posição igualada vira uma equação. Em $\begin{pmatrix} x + y & 2 \\ 3 & x - y \end{pmatrix} = \begin{pmatrix} 5 & 2 \\ 3 & 1 \end{pmatrix}$, as posições com incógnitas geram o sistema $x + y = 5$ e $x - y = 1$, cuja solução é $x = 3$ e $y = 2$. O roteiro: conferir a ordem, igualar posição a posição, resolver o sistema e usar equações restantes como conferência; se elas forem incompatíveis, as matrizes não podem ser iguais.

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM, matrizes aparecem sobretudo como tabelas de dados: notas por turma e disciplina, preços por loja e produto, distâncias entre cidades. A questão costuma pedir a leitura de um elemento, a soma de uma linha ou de uma coluna, ou a interpretação da tabela transposta quando o enunciado troca o papel das variáveis. O tipo também aparece disfarçado: uma tabela de distâncias entre cidades é simétrica, porque a ida é igual à volta e a diagonal é nula; perceber isso preenche metade da tabela sem conta.

As armadilhas mais comuns são estas. Inverter linha e coluna ao ler $a_{ij}$, trocando o significado do dado. Esquecer que a transposta inverte a ordem, escrevendo uma matriz $2 \times 3$ como resposta para a transposta de outra $2 \times 3$. Confundir transposta com oposta, trocando sinais em vez de posições. Declarar duas matrizes iguais só porque têm os mesmos números, ignorando a ordem ou a posição de cada um. Supor que matriz diagonal tem zeros também na diagonal principal, quando o que define o tipo são os zeros fora dela, podendo a diagonal ter qualquer valor, inclusive zero em alguma posição. Chamar de triangular superior a matriz com zeros acima da diagonal, invertendo o nome: o triângulo de valores possivelmente não nulos é que fica em cima. E tratar simetria sem exigir matriz quadrada. Antes de marcar, confira três coisas: a ordem da resposta, a posição de um elemento de teste e se o padrão de zeros combina com o nome pedido.

## 5. Exemplo Resolvido Passo a Passo

Determine $x$ e $y$ para que a matriz $A = \begin{pmatrix} 2 & x + 1 & 4 \\ 3 & 5 & y - 2 \\ 4 & 7 & 6 \end{pmatrix}$ seja simétrica, e escreva a sua transposta.

Passo um, traduzir a condição. Ser simétrica significa $A^t = A$, ou seja, cada elemento acima da diagonal principal repete o seu espelho abaixo dela. Basta igualar os pares espelhados, sem transpor a matriz inteira.

Passo dois, igualar os pares. O par das posições $(1, 2)$ e $(2, 1)$ dá $x + 1 = 3$, logo $x = 2$. O par das posições $(1, 3)$ e $(3, 1)$ dá $4 = 4$, uma identidade que não traz informação nova, apenas confirma a consistência. O par das posições $(2, 3)$ e $(3, 2)$ dá $y - 2 = 7$, logo $y = 9$.

Passo três, montar e conferir. Substituindo, $A = \begin{pmatrix} 2 & 3 & 4 \\ 3 & 5 & 7 \\ 4 & 7 & 6 \end{pmatrix}$. A transposta troca linhas por colunas: a primeira linha $(2, 3, 4)$ vira a primeira coluna, a segunda linha $(3, 5, 7)$ vira a segunda coluna e a terceira linha $(4, 7, 6)$ vira a terceira coluna, resultando em $A^t = \begin{pmatrix} 2 & 3 & 4 \\ 3 & 5 & 7 \\ 4 & 7 & 6 \end{pmatrix} = A$, como a simetria exigia. O roteiro geral é esse: traduzir o nome do tipo para igualdades entre posições, resolver as equações e conferir o padrão final elemento a elemento.

## Pontos-chave

- Matriz linha tem ordem $1 \times n$; matriz coluna, $m \times 1$; matriz nula tem todos os elementos zero.
- Na quadrada de ordem $n$, a diagonal principal tem $i = j$ e a secundária tem $i + j = n + 1$.
- Matriz diagonal: zeros fora da diagonal principal. Identidade $I_n$: diagonal de uns e zeros no resto.
- Triangular superior: zeros abaixo da diagonal, $a_{ij} = 0$ se $i > j$. Triangular inferior: zeros acima, $a_{ij} = 0$ se $i < j$.
- Os tipos se sobrepõem: a identidade é diagonal, triangular dos dois lados e simétrica.
- Transposta $A^t$: linhas viram colunas, a ordem $m \times n$ vira $n \times m$ e a posição $(i, j)$ vai para $(j, i)$.
- Propriedades: $(A^t)^t = A$, $(A + B)^t = A^t + B^t$, $(kA)^t = kA^t$ e $(AB)^t = B^t A^t$.
- Transposta troca posições; oposta $-A$ troca sinais. Não confunda as duas.
- Simétrica: $A^t = A$, com $a_{ij} = a_{ji}$. Antissimétrica: $A^t = -A$, com diagonal principal nula.
- Igualdade exige mesma ordem e elementos correspondentes iguais; cada posição gera uma equação.

## Fontes

- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson; HAZZAN, Samuel. Fundamentos de Matemática Elementar: Sequências, Matrizes, Determinantes e Sistemas. São Paulo: Atual.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
