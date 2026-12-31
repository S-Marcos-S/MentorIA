# 16.1 - Pirâmides (Fundamentos)

## 1. Intuição e Cenário Real

As pirâmides do Egito, um telhado de quatro águas, uma tenda, o peso de papel sobre a mesa: a **pirâmide** é o sólido de uma base poligonal e um único vértice fora do plano dela, ligado a todos os vértices da base por faces triangulares. Onde o prisma tinha duas bases e paredes, a pirâmide tem uma base e um ápice, e essa diferença muda o volume por um fator famoso: um terço.

Encher uma pirâmide com areia e despejar num prisma de mesma base e mesma altura mostra o fato experimental: são necessárias exatamente três pirâmides para encher o prisma. Daí a fórmula $V = \dfrac{1}{3} A_b \cdot h$, válida para qualquer pirâmide, regular ou não, de base triangular, quadrada ou hexagonal. O um terço é a assinatura da pirâmide, assim como a ausência de fator é a do prisma.

![Diagrama de uma pirâmide quadrangular com altura tracejada até o centro da base](images/piramides-fundamentos.svg)

Nesta parte definimos a pirâmide e seus elementos, classificamos reta, oblíqua e regular, apresentamos os apótemas que organizam as contas de área, e deduzimos área lateral, área total e volume. O tetraedro, pirâmide de base triangular, aparece como caso especial que também é sólido de Platão quando regular.

## 2. Fundamentos Básicos

Uma **pirâmide** é o poliedro formado por uma base poligonal e um vértice $V$ fora do plano da base, com faces laterais triangulares ligando $V$ a cada lado da base. As arestas da base são as **arestas da base**; os segmentos de $V$ aos vértices da base são as **arestas laterais**. A **altura** $h$ é a distância de $V$ ao plano da base, medida na perpendicular.

Se a base tem $n$ lados, a pirâmide tem $F = n + 1$ faces, sendo $n$ triangulares e a base; $V_{\text{vértices}} = n + 1$ vértices; e $A = 2n$ arestas, $n$ da base e $n$ laterais. Confira Euler: $(n+1) - 2n + (n+1) = 2$. A pirâmide quadrangular, a do Egito, tem $5$ faces, $5$ vértices e $8$ arestas.

A pirâmide é **reta** quando a projeção do vértice sobre a base cai no centro dela, e **regular** quando, além disso, a base é um polígono regular. Na pirâmide regular, as arestas laterais são congruentes e as faces laterais são triângulos isósceles congruentes. A altura de cada face lateral é o **apótema da pirâmide**, e a distância do centro da base ao meio de um lado é o **apótema da base**.

A **área lateral** é a soma das áreas dos triângulos laterais; na pirâmide regular, são $n$ triângulos congruentes de base igual ao lado da base e altura igual ao apótema da pirâmide. A **área total** soma a lateral com a área da base. O **volume** é $V = \dfrac{1}{3} A_b \cdot h$, com $h$ a altura verdadeira, nunca a aresta lateral nem o apótema.

## 3. Aprofundamento Técnico e Mecanismos

Os três comprimentos que se confundem na pirâmide regular formam triângulos retângulos entre si. O apótema da pirâmide é a hipotenusa do triângulo de catetos altura $h$ e apótema da base. A aresta lateral é a hipotenusa do triângulo de catetos altura $h$ e metade da diagonal da base, no caso quadrangular, ou do raio da base, no caso geral. E a aresta lateral também é hipotenusa de apótema da pirâmide e metade do lado da base.

Essas relações de Pitágoras são o coração dos problemas: dado o lado da base e a aresta lateral, acha-se o apótema da pirâmide; dado o apótema da base e a altura, acha-se o apótema da pirâmide; e só então calculam-se área lateral e volume. Quem tenta aplicar fórmula direta sem montar o triângulo retângulo certo costuma trocar os papéis das medidas.

O **tetraedro** é a pirâmide de base triangular: $4$ faces triangulares, $4$ vértices e $6$ arestas. Qualquer face pode ser tomada como base, e o volume é um terço da área dessa face vezes a altura correspondente. No tetraedro regular, todas as arestas são congruentes e as fórmulas próprias aparecem na parte de aprofundamento.

A planificação da pirâmide regular mostra a base cercada pelos triângulos laterais, como uma flor. Problemas de embalagem e de cobertura de telhado usam essa planificação: a área de material é a área total, ou só a lateral quando a base fica aberta ou apoiada no chão, como no telhado, em que a base não recebe telhas.

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM, pirâmides aparecem como monumentos, telhados, tendas, embalagens e sólidos dentro de cubos. A questão típica fornece lado da base e altura, ou lado da base e aresta lateral, e pede volume ou área de cobertura. Identificar qual medida foi dada, altura, apótema ou aresta lateral, é a decisão que antecede qualquer fórmula.

Pegadinhas principais: esquecer o um terço do volume; usar o apótema da pirâmide como altura no volume, ou a altura como altura do triângulo lateral na área; contar a base na área de um telhado; e confundir pirâmide quadrangular com tetraedro. Também é comum darem a diagonal da base em vez do lado, exigindo converter antes de calcular a área da base.

Outra armadilha é a pirâmide dentro do cubo ou do prisma: uma pirâmide com a mesma base e a mesma altura de um prisma tem um terço do volume dele, e o espaço restante é dois terços. Comparações de volume entre sólidos encaixados exploram essa razão sem precisar das medidas individuais.

A história também ajuda a fixar a fórmula: os egípcios já calculavam volumes de troncos de pirâmide com precisão notável, e o papiro de Moscou registra um cálculo correto desse tipo há quase quatro mil anos. O fator um terço, porém, só foi demonstrado com rigor na geometria grega, com Eudoxo e Euclides usando o método da exaustão, ancestral do cálculo integral. Saber que a fórmula foi conquistada, e não apenas observada com areia, reforça que ela vale para qualquer pirâmide, mesmo as tortas e irregulares que nenhum experimento com areia testaria.

Um treino útil é alternar o papel das medidas em exercícios curtos: dado o volume e a base, achar a altura; dada a área lateral e o lado, achar o apótema; dado o apótema e a altura, achar o apótema da base. Percorrer o mapa das medidas nos dois sentidos transforma as fórmulas isoladas numa rede, e é essa rede que a prova cobra quando entrega os dados fora da ordem habitual.

Para fechar os fundamentos, monte mentalmente o quadro comparativo com o prisma: duas bases contra uma, faces laterais paralelogramos contra triângulos, volume inteiro contra um terço. Essa oposição organiza os dois capítulos e evita importar fórmulas de um sólido para o outro, troca que aparece quando a questão mistura caixa e telhado piramidal no mesmo enunciado e espera que cada peça seja tratada com a sua própria regra.

## 5. Exemplo Resolvido Passo a Passo

Uma pirâmide regular de base quadrada tem lado da base $6$ cm e altura $4$ cm. Determine seu volume e sua área total.

Passo um: a área da base é $36$ cm$^2$ e o volume é $V = \dfrac{1}{3} \cdot 36 \cdot 4 = 48$ cm$^3$. Passo dois: o apótema da base é metade do lado, $3$ cm; o apótema da pirâmide é a hipotenusa de catetos $4$ e $3$, ou seja, $5$ cm. Passo três: cada face lateral tem área $\dfrac{6 \cdot 5}{2} = 15$ cm$^2$, e as quatro somam $60$ cm$^2$. Passo quatro: a área total é $60 + 36 = 96$ cm$^2$. Repare que altura, apótema da base e apótema da pirâmide formaram o triângulo $3$-$4$-$5$ clássico.

## Pontos-chave

- Pirâmide: uma base poligonal e um vértice fora do plano dela; faces laterais triangulares.
- Base de $n$ lados: $F = n + 1$, vértices $n + 1$, arestas $2n$.
- Regular: base regular e vértice projetado no centro; faces laterais são triângulos isósceles congruentes.
- Volume: $V = \dfrac{1}{3} A_b \cdot h$, um terço do prisma de mesma base e altura.
- Apótema da pirâmide é a altura da face lateral; apótema da base vai do centro ao meio do lado.
- Área total: área lateral mais área da base; telhado usa só a lateral.

## Fontes

- DOLCE, Osvaldo; POMPEO, José Nicolau. Fundamentos de Matemática Elementar, volume 10: Geometria Espacial. São Paulo: Atual.
- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
