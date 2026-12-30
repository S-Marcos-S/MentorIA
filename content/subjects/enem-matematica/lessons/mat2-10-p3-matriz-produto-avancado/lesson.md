# 10.3 - Matriz: Produto (Avançado)

## 1. Intuição e Cenário Real

Uma rede de padarias tem três filiais e vende dois produtos principais. A tabela de quantidades vendidas num dia tem três linhas, uma por filial, e duas colunas, uma por produto. Ao lado, uma coluna guarda o preço de cada produto. A pergunta natural — quanto cada filial faturou? — não se responde somando a linha, porque os produtos têm preços diferentes: é preciso multiplicar cada quantidade pelo seu preço e somar os resultados. Essa conta, feita para todas as filiais de uma vez, é o **produto de matrizes**.

É assim que o produto aparece no ENEM: como tabela de quantidades combinada com preços, pesos, custos ou taxas. Quem reconhece a estrutura resolve em segundos; quem multiplica posição com posição, como se fosse soma, cai na pegadinha central do tema.

## 2. Fundamentos Básicos

O produto $AB$ só existe quando o número de **colunas de $A$** é igual ao número de **linhas de $B$**. Se $A$ é $m \times n$ e $B$ é $n \times p$, então $AB$ é $m \times p$: as dimensões internas, iguais, desaparecem, e sobrevivem as dimensões de fora. Antes de qualquer conta, escreva as ordens lado a lado e confira o encontro dos números do meio; se eles diferem, o produto não existe e nenhuma conta o salva.

Cada elemento do resultado combina uma linha inteira de $A$ com uma coluna inteira de $B$: o elemento $c_{ij}$ de $C=AB$ é a soma dos produtos da linha $i$ de $A$ pelos elementos correspondentes da coluna $j$ de $B$. Em símbolos, $c_{ij}=\sum_{t=1}^{n} a_{it} \cdot b_{tj}$. Repare que o índice $t$, que percorre a linha e a coluna, é justamente a dimensão interna que desaparece da ordem do resultado: ele representa a categoria comum às duas tabelas, como os produtos que ligam quantidades a preços.

Duas consequências imediatas organizam todo o tema. Primeira: o produto **não é comutativo**. Em geral $AB \neq BA$, e muitas vezes só um dos dois existe: se $A$ é $2 \times 3$ e $B$ é $3 \times 4$, então $AB$ é $2 \times 4$, mas $BA$ nem existe, porque $B$ tem quatro colunas e $A$ tem duas linhas. Mesmo entre matrizes quadradas da mesma ordem, trocar os fatores muda o resultado. Segunda: o produto **nunca é elemento a elemento**. Multiplicar posições correspondentes é outra operação, que não é o produto matricial e quase sempre aparece como alternativa errada.

A **matriz identidade** $I$, com uns na diagonal principal e zeros fora dela, é o elemento neutro: $AI=IA=A$, desde que a ordem da identidade seja a compatível com cada lado. A **matriz nula** anula qualquer produto em que participa. E multiplicar por um **escalar** $k$ atravessa o produto: $(kA)B=k(AB)=A(kB)$.

## 3. Aprofundamento Técnico e Mecanismos

O primeiro mecanismo é **prever a ordem e o significado antes de calcular**. Numa tabela de filiais por produtos, $3 \times 2$, vezes uma coluna de preços, $2 \times 1$, o resultado é $3 \times 1$: um faturamento por filial. As unidades confirmam a montagem — unidades vezes reais por unidade resultam em reais — e denunciam fatores em ordem errada. Se a pergunta pede um valor por produto, e não por filial, a montagem muda: talvez seja preciso transpor uma das tabelas antes de multiplicar. A ordem dos fatores é decidida pela pergunta e pelas unidades, não pelo hábito.

![Produto de matrizes: uma linha da primeira matriz combinada com uma coluna da segunda gera um elemento do resultado](images/matriz-produto-linha-coluna.webp)

O segundo mecanismo é **calcular só o elemento pedido**. Questões avançadas raramente pedem a matriz inteira: pedem $c_{21}$, o faturamento da segunda filial, a média de um aluno. Para $c_{ij}$, basta a linha $i$ de $A$ e a coluna $j$ de $B$; calcular o produto completo é desperdício de tempo e fonte de erro. O mesmo vale para somas de uma linha ou de uma coluna do resultado, que às vezes se obtêm combinando somas dos fatores sem montar a matriz toda.

O terceiro mecanismo reúne as **propriedades que valem**: o produto é associativo, $(AB)C=A(BC)$, o que permite escolher a ordem de cálculo mais barata numa cadeia de três tabelas; é distributivo sobre a soma, $A(B+C)=AB+AC$ e $(A+B)C=AC+BC$; e a transposta do produto inverte os fatores, $(AB)^{T}=B^{T}A^{T}$. Essa última é ferramenta prática: transpor o resultado equivale a multiplicar as transpostas na ordem trocada, o que pode transformar um produto impossível num possível.

O quarto mecanismo é reconhecer **o que não vale**, porque é aí que mora o nível avançado. De $AB=AC$ não se pode concluir $B=C$: o cancelamento, válido para números, falha para matrizes. Um produto pode ser nulo mesmo com fatores não nulos. E a potência $A^{2}=AA$ não eleva cada elemento ao quadrado: ela cruza linhas com colunas da própria matriz, como qualquer produto. Potências repetidas de matrizes especiais geram padrões — por exemplo, a matriz de linhas $(1,1)$ e $(0,1)$ elevada a $n$ tem linhas $(1,n)$ e $(0,1)$ — e reconhecer o padrão dispensa multiplicações sucessivas.

O quinto mecanismo é o **produto como composição de etapas**. Se $A$ registra ligações diretas entre cidades, o elemento $(i,j)$ de $A^{2}$ conta os caminhos de duas etapas da cidade $i$ até a $j$, somando sobre as intermediárias. Cada multiplicação consome a categoria comum e produz uma tabela nova, com significado próprio.

As relações centrais desta aula são:

$$A_{m \times n} \cdot B_{n \times p} = (AB)_{m \times p} \qquad c_{ij}=\sum_{t=1}^{n} a_{it} \cdot b_{tj}$$

$$(AB)C=A(BC) \qquad A(B+C)=AB+AC \qquad (AB)^{T}=B^{T}A^{T} \qquad AI=IA=A$$

$$AB \neq BA \text{ em geral} \qquad A^{2}=AA \qquad (kA)B=k(AB)$$

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM cobra o produto em tabelas de vendas e preços, notas e pesos, produção e custos, distâncias e ligações entre cidades. O enunciado define linhas e colunas e pede um total, uma média ponderada ou a melhor opção; a primeira tarefa é traduzir a pergunta para uma ordem de matriz resultado.

A pegadinha mais frequente é o **produto elemento a elemento**, multiplicando posições correspondentes como na soma. A segunda é a **ordem dos fatores trocada**: montar preços vezes quantidades quando o encontro das dimensões internas e as unidades pedem o contrário, ou concluir que $AB$ e $BA$ dão o mesmo porque os números são os mesmos. A terceira é a **ordem impossível** nas alternativas, eliminável sem conta apenas conferindo dimensões de fora. A quarta é **esquecer a divisão na média ponderada**: o produto notas vezes pesos dá a soma ponderada, e a média só aparece depois de dividir pela soma dos pesos. A quinta é **somar quantidades e responder faturamento**, ignorando que cada produto tem seu preço. Há ainda o **cancelamento indevido** e a **potência elemento a elemento**, armadilhas de quem trata matriz como número. Anotar ordens, unidades e o elemento pedido antes de calcular elimina metade das alternativas.

## 5. Exemplo Resolvido Passo a Passo

Uma rede de padarias tem três filiais e vende dois produtos: pacotes de pão e bolos. As quantidades vendidas num dia formam a matriz $Q$, com linhas para as filiais e colunas para os produtos: a primeira filial vendeu $80$ pacotes e $30$ bolos; a segunda, $60$ pacotes e $45$ bolos; a terceira, $100$ pacotes e $25$ bolos. Os preços são doze reais por pacote e vinte e oito reais por bolo. Os custos unitários são sete reais por pacote e dezoito reais por bolo. Determine o faturamento e o lucro de cada filial e os totais da rede.

Passo um: traduza e anote as ordens. $Q$ é $3 \times 2$, filiais por produtos. A coluna de preços $P$ é $2 \times 1$, um preço por produto. O produto $QP$ é $3 \times 1$: um faturamento por filial, exatamente o formato pedido. A coluna de margens, preço menos custo, é $M$ com entradas $12-7=5$ e $28-18=10$ reais por unidade, e $QM$ dará o lucro por filial. As unidades fecham: unidades vezes reais por unidade resultam em reais.

Passo dois: calcule linha por coluna. O faturamento da primeira filial é $80 \cdot 12 + 30 \cdot 28 = 960 + 840 = 1800$ reais. O da segunda é $60 \cdot 12 + 45 \cdot 28 = 720 + 1260 = 1980$ reais. O da terceira é $100 \cdot 12 + 25 \cdot 28 = 1200 + 700 = 1900$ reais. Somando, a rede faturou $1800+1980+1900=5680$ reais, com a segunda filial na frente, embora a terceira tenha vendido mais pacotes.

Passo três: repita com as margens. O lucro da primeira filial é $80 \cdot 5 + 30 \cdot 10 = 400+300=700$ reais. O da segunda é $60 \cdot 5 + 45 \cdot 10 = 300+450=750$ reais. O da terceira é $100 \cdot 5 + 25 \cdot 10 = 500+250=750$ reais. O lucro total é $700+750+750=2200$ reais, e segunda e terceira filiais empatam no lucro, apesar de faturamentos diferentes: quem vende mais do produto de maior margem compensa o faturamento menor.

Passo quatro: confira pela outra direção e leia as pegadinhas. Foram vendidos $80+60+100=240$ pacotes e $30+45+25=100$ bolos. A doze e vinte e oito reais, isso dá $2880+2800=5680$ reais de faturamento; às margens de cinco e dez, $1200+1000=2200$ reais de lucro. Os totais batem. Somar as linhas de $Q$ daria $110$, $105$ e $125$ unidades por filial, quantidade, não faturamento — e apontaria a terceira filial como a maior, o que é falso em reais. Multiplicar $PQ$ nem existe: $P$ tem uma coluna e $Q$ tem três linhas. E o produto elemento a elemento entre $Q$ e uma tabela de preços repetida daria parcelas soltas, não o total por filial.

Síntese para revisão ativa: confira o encontro das dimensões internas, preveja a ordem e o significado do resultado, calcule só a linha e a coluna pedidas e desconfie de qualquer conta que trate matriz como número.

## Pontos-chave

- O produto $AB$ existe se as colunas de $A$ igualam as linhas de $B$; o resultado fica com as dimensões de fora.
- Cada elemento $c_{ij}$ é a linha $i$ de $A$ combinada com a coluna $j$ de $B$, nunca posição com posição.
- O índice interno representa a categoria comum às duas tabelas e desaparece da ordem do resultado.
- Produto de matrizes não é comutativo: em geral $AB \neq BA$, e às vezes só um dos dois existe.
- Associatividade e distributividade valem; cancelamento e produto nulo com fatores não nulos são armadilhas.
- A transposta do produto inverte os fatores: $(AB)^{T}=B^{T}A^{T}$.
- Quantidades vezes preços dão faturamento; notas vezes pesos, divididas pela soma dos pesos, dão média ponderada.
- Calcule só o elemento pedido: uma linha e uma coluna bastam para $c_{ij}$.
- Potência é produto repetido, $A^{2}=AA$, nunca elemento a elemento; padrões dispensam contas longas.
- Antes de calcular, anote ordens e unidades: alternativas com ordem impossível caem sem conta.

## Fontes

- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson et al. Fundamentos de Matemática Elementar. São Paulo: Atual.
- LIMA, Elon Lages et al. A Matemática do Ensino Médio. Rio de Janeiro: Sociedade Brasileira de Matemática.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
