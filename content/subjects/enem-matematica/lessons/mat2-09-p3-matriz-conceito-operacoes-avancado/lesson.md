# 9.3 - Matriz: Conceito e Operações Básicas (Avançado)

## 1. Intuição e Cenário Real

Uma rede de lojas registra as vendas de camisetas e calças em três unidades. A tabela tem duas linhas, uma para cada produto, e três colunas, uma para cada loja. Essa tabela de números é uma **matriz**, e cada posição carrega um significado duplo: o elemento da primeira linha e segunda coluna é a quantidade de camisetas vendida na segunda loja, e não um número solto.

É assim que o ENEM usa matrizes: quase nunca pede uma conta abstrata, e sim a leitura certa de uma tabela de vendas, notas, distâncias ou preços. Somar uma **linha** responde quanto um produto vendeu em todas as lojas; somar uma **coluna**, quanto uma loja vendeu de todos os produtos. Trocar linha por coluna troca a pergunta, e as alternativas esperam essa troca.

## 2. Fundamentos Básicos

Uma matriz de **ordem** $m \times n$ tem $m$ linhas e $n$ colunas, nessa ordem: primeiro linhas, depois colunas. O elemento $a_{ij}$ fica na linha $i$ e na coluna $j$. O primeiro índice é sempre a linha. Assim, $a_{23}$ e $a_{32}$ ocupam posições diferentes, e confundir os dois é a pegadinha mais elementar do tema. Uma matriz $2 \times 3$ tem seis elementos; uma $3 \times 2$ também tem seis, mas organiza os dados de outro jeito.

Duas matrizes são **iguais** quando têm a mesma ordem e elementos correspondentes iguais; cada posição de uma igualdade matricial gera uma equação. A **transposta** $A^{T}$ troca linhas por colunas: se $A$ é $m \times n$, então $A^{T}$ é $n \times m$, e $a_{ij}$ vai para a posição $ji$. Transpor a tabela não muda os dados, mas muda o que cada linha representa.

A **adição** e a **subtração** só existem entre matrizes da mesma ordem, e são feitas elemento a elemento: somam-se apenas posições correspondentes. Multiplicar por um **escalar** $k$ multiplica todos os elementos por $k$, sem exceção. Já o **produto** $AB$ é outra operação: ele só existe quando o número de colunas de $A$ é igual ao número de linhas de $B$, e cada elemento do resultado é a soma dos produtos de uma linha de $A$ por uma coluna de $B$. Se $A$ é $m \times n$ e $B$ é $n \times p$, então $AB$ é $m \times p$: as dimensões de fora sobrevivem, as de dentro precisam coincidir e desaparecem.

Matrizes especiais frequentes: a **quadrada**, com igual número de linhas e colunas; a **nula**, só com zeros; a **identidade** $I$, com uns na diagonal principal e zeros fora dela, o número um da multiplicação; e a **linha** e a **coluna**, usadas para guardar preços e pesos.

## 3. Aprofundamento Técnico e Mecanismos

O primeiro mecanismo é **construir a matriz pela lei de formação**. Quando o enunciado define $a_{ij}=2i-j$ para uma matriz $2 \times 3$, cada elemento nasce substituindo sua linha e sua coluna: $a_{11}=1$, $a_{12}=0$, $a_{13}=-1$, $a_{21}=3$, $a_{22}=2$ e $a_{23}=1$. Leis com condições pedem atenção redobrada: regras do tipo um valor se $i=j$, outro se $i>j$ e outro se $i<j$ descrevem diagonais e triângulos da matriz. Numa matriz quadrada de ordem $n$, a **diagonal principal** reúne os elementos com $i=j$, e a **diagonal secundária**, os com $i+j=n+1$. Somar a diagonal errada é erro clássico quando a lei de formação faz as duas somas parecerem próximas.

O segundo mecanismo é **somar linhas e colunas com significado**. Numa tabela de notas com alunos nas linhas e disciplinas nas colunas, a soma da linha é o total do aluno, e a da coluna, o total da turma numa disciplina. A média da linha divide pelo número de colunas; a da coluna, pelo número de linhas. Com a mesma quantidade de parcelas para todos, comparar somas basta; com quantidades diferentes, comparar sem dividir é a armadilha.

![Tabela de vendas como matriz, com uma linha e uma coluna destacadas e o produto de uma linha por uma coluna de preços](images/matriz-tabela-operacoes.webp)

O terceiro mecanismo é o **produto como combinação ponderada**. Uma linha de quantidades vezes uma coluna de preços soma quantidade vezes preço de cada produto: um faturamento. Uma linha de notas vezes uma coluna de pesos, dividida pela soma dos pesos, dá a média ponderada. As unidades confirmam a montagem: unidades vezes reais por unidade resultam em reais; unidades incompatíveis denunciam fatores em ordem errada.

O quarto mecanismo é **controlar ordens antes de calcular**. Antes de qualquer conta, anote a ordem de cada matriz e preveja a ordem do resultado. Soma e subtração exigem ordens idênticas; escalar preserva a ordem; transposta inverte a ordem; produto exige o encontro das dimensões internas. Se $A$ é $2 \times 3$ e $B$ é $3 \times 4$, então $AB$ é $2 \times 4$ e $BA$ nem existe, porque $B$ tem quatro colunas e $A$ tem duas linhas. Quando os dois produtos existem, como entre matrizes $2 \times 3$ e $3 \times 2$, os resultados têm ordens diferentes, $2 \times 2$ e $3 \times 3$. E mesmo entre quadradas da mesma ordem, em geral $AB \neq BA$: o produto de matrizes **não é comutativo**. Trocar a ordem dos fatores muda o problema, não só o resultado.

O quinto mecanismo reúne **propriedades que economizam conta**. A transposta da soma é a soma das transpostas, $(A+B)^{T}=A^{T}+B^{T}$, e a transposta do produto inverte a ordem dos fatores, $(AB)^{T}=B^{T}A^{T}$. O escalar distribui sobre a soma, $k(A+B)=kA+kB$, e atravessa o produto, $(kA)B=k(AB)$. A identidade é neutra, $AI=IA=A$, e a matriz nula anula somas e produtos. Mas cuidado com o que não vale: de $AB=AC$ não se pode concluir $B=C$, e um produto pode ser nulo mesmo com fatores não nulos. Cancelar matriz como se fosse número é uma pegadinha de nível avançado.

As relações centrais desta aula são:

$$A=(a_{ij})_{m \times n} \qquad (A^{T})_{ij}=a_{ji} \qquad (A+B)_{ij}=a_{ij}+b_{ij} \qquad (kA)_{ij}=k \cdot a_{ij}$$

$$(AB)_{ij}=\sum_{t=1}^{n} a_{it} \cdot b_{tj} \qquad A_{m \times n} \cdot B_{n \times p} = (AB)_{m \times p}$$

$$\text{diagonal principal: } i=j \qquad \text{diagonal secundária: } i+j=n+1 \qquad (AB)^{T}=B^{T}A^{T}$$

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM cobra matrizes em tabelas de vendas, notas, distâncias e preços. O enunciado define linhas e colunas, muitas vezes com $a_{ij}$ sendo a nota do aparelho $i$ no item $j$. A primeira tarefa é traduzir: quem é a linha, quem é a coluna e o que a pergunta pede.

A pegadinha mais frequente é **somar a direção errada**: a questão pede o total por produto e o candidato soma por loja. A segunda é a **média com divisor trocado**, dividindo a soma da linha pelo número de linhas. A terceira é o **produto elemento a elemento**, multiplicando posições correspondentes como se fosse soma; o produto de verdade cruza linha com coluna e soma os produtos parciais. A quarta é **alinhar tabelas pelas posições e não pelas categorias**: se uma tabela lista os produtos numa ordem e a outra lista em ordem diferente, somar posição a posição mistura produtos; é preciso reordenar ou transpor antes. A quinta é o **escalar parcial**, aplicando um reajuste percentual a uma única linha quando ele vale para a tabela inteira, ou esquecendo que um aumento de dez por cento multiplica por $1{,}1$, e não por $0{,}1$.

Há ainda a **transposta disfarçada**, com linhas e colunas trocadas nas alternativas, e a **ordem impossível**, eliminável sem conta. Anotar ordens e unidades antes de calcular elimina metade das alternativas em segundos.

## 5. Exemplo Resolvido Passo a Passo

Uma rede vende camisetas e calças em três lojas. As quantidades vendidas num mês formam a matriz $A$, com linhas para os produtos e colunas para as lojas: a primeira linha é $120$, $90$ e $150$ camisetas, e a segunda é $40$, $60$ e $50$ calças. Os preços são cinquenta reais por camiseta e cento e vinte reais por calça. Determine o faturamento de cada loja, o faturamento total e a loja de maior faturamento.

Passo um: traduza e anote as ordens. $A$ é $2 \times 3$, produtos por lojas. A coluna de preços $P$ é $2 \times 1$, um preço por produto. Para obter um faturamento por loja, precisamos de uma matriz $3 \times 1$, uma linha por loja. O produto $AP$ não existe, porque $A$ tem três colunas e $P$ tem duas linhas. Transpondo, $A^{T}$ é $3 \times 2$, lojas por produtos, e $A^{T}P$ é $3 \times 1$: exatamente o formato pedido. A ordem dos fatores foi decidida pelas unidades e pelas dimensões, antes de qualquer conta.

Passo dois: calcule linha por coluna. A primeira linha de $A^{T}$ é $120$ camisetas e $40$ calças da primeira loja, logo o faturamento dela é $120 \cdot 50 + 40 \cdot 120 = 6000 + 4800 = 10800$ reais. A segunda loja fatura $90 \cdot 50 + 60 \cdot 120 = 4500 + 7200 = 11700$ reais. A terceira fatura $150 \cdot 50 + 50 \cdot 120 = 7500 + 6000 = 13500$ reais.

Passo três: some e interprete. O faturamento total é $10800 + 11700 + 13500 = 36000$ reais, e a maior loja é a terceira, com treze mil e quinhentos reais. Confira pela outra direção: foram vendidas $120+90+150=360$ camisetas e $40+60+50=150$ calças, que a cinquenta e cento e vinte reais dão $18000 + 18000 = 36000$ reais. Somar por linhas de produto ou por colunas de loja chega ao mesmo total, mas responde perguntas diferentes no caminho.

Passo quatro: leia as pegadinhas. Somar as colunas de $A$ daria $160$, $150$ e $200$ peças por loja, quantidade, não faturamento. Multiplicar elemento a elemento não alinharia uma matriz $2 \times 3$ com uma coluna $2 \times 1$. E a média de peças por loja dividiria cada coluna por dois produtos, não por três lojas.

Síntese para revisão ativa: nomeie linhas e colunas antes de somar, anote ordens, trate o produto como linha por coluna com unidades coerentes e desconfie de contas que misturem categorias.

## Pontos-chave

- Ordem $m \times n$ é linhas por colunas, e $a_{ij}$ é linha $i$, coluna $j$: o primeiro índice é a linha.
- Somar linha e somar coluna respondem perguntas diferentes; a média divide pelo número de parcelas da soma.
- Soma e subtração exigem a mesma ordem e são elemento a elemento; escalar multiplica todos os elementos.
- A transposta troca linhas por colunas e inverte a ordem, sem mudar os dados da tabela.
- O produto $AB$ exige colunas de $A$ iguais às linhas de $B$ e resulta na ordem das dimensões de fora.
- Cada elemento do produto é uma linha de $A$ combinada com uma coluna de $B$, nunca posição com posição.
- Produto de matrizes não é comutativo: em geral $AB \neq BA$, e às vezes só um dos dois existe.
- Lei de formação constrói elemento a elemento; diagonal principal é $i=j$ e secundária é $i+j=n+1$.
- Quantidades vezes preços e notas vezes pesos são produtos matriciais disfarçados de contexto.
- Antes de calcular, anote ordens e unidades: alternativas com ordem impossível caem sem conta.

## Fontes

- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson et al. Fundamentos de Matemática Elementar. São Paulo: Atual.
- LIMA, Elon Lages et al. A Matemática do Ensino Médio. Rio de Janeiro: Sociedade Brasileira de Matemática.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
