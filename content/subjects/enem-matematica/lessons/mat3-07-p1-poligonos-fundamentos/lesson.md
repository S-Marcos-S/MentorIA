# 7.1 - Polígonos (Fundamentos)

## 1. Intuição e Cenário Real

Placas de trânsito em forma de octógono, favos de mel hexagonais, bolas de futebol costuradas com pentágonos e hexágonos, pisos e mosaicos: os polígonos organizam o mundo ao nosso redor. Um **polígono** é uma figura plana fechada formada por segmentos de reta ligados em sequência, sem cruzamentos. Cada segmento é um lado, cada encontro de dois lados é um vértice, e um polígono de $n$ lados tem também $n$ vértices e $n$ ângulos internos.

A beleza do tema é que quase tudo depende só do número $n$ de lados. Quantas diagonais tem a figura, quanto somam seus ângulos internos, quanto vale cada ângulo se ela for regular: três fórmulas curtas respondem a tudo, e cada uma tem uma justificativa visual simples, contando diagonais a partir de um vértice ou dividindo a figura em triângulos. Quem entende a justificativa não confunde as fórmulas entre si.

Nesta parte, fixamos a definição, a diferença entre convexo e côncavo, a nomenclatura conforme o número de lados, a contagem de diagonais, as somas dos ângulos internos e externos e os ângulos do polígono regular. É a base para áreas de polígonos regulares e para os problemas inversos das próximas partes.

![Pentágono convexo com as diagonais traçadas a partir de um vértice, formando três triângulos](images/poligonos.svg)

## 2. Fundamentos Básicos

Um polígono é **convexo** quando todos os ângulos internos são menores que $180^\\circ$, ou, equivalentemente, quando o segmento ligando dois pontos quaisquer da figura fica dentro dela, e todas as diagonais são internas. É **côncavo**, ou não convexo, quando algum ângulo interno passa de $180^\\circ$, formando uma reentrância. As fórmulas de diagonais e de soma de ângulos valem para os convexos, que são o foco das provas; nos côncavos, parte das diagonais sai da figura.

A nomenclatura segue o número de lados: $3$ triângulo, $4$ quadrilátero, $5$ pentágono, $6$ hexágono, $7$ heptágono, $8$ octógono, $9$ eneágono, $10$ decágono, $11$ undecágono, $12$ dodecágono, $15$ pentadecágono e $20$ icoságono. Acima disso, costuma-se dizer apenas polígono de $n$ lados. Cuidado com os nomes que mais caem: eneágono tem nove lados, e não onze; undecágono tem onze; dodecágono tem doze.

Uma **diagonal** é o segmento que liga dois vértices não consecutivos. De um vértice partem $n - 3$ diagonais: não se liga o vértice a ele mesmo nem aos dois vizinhos. Como são $n$ vértices e cada diagonal foi contada duas vezes, uma em cada extremidade, o total é $d = \\dfrac{n(n-3)}{2}$. Para o pentágono, $d = \\dfrac{5 \\cdot 2}{2} = 5$; para o hexágono, $d = 9$; para o octógono, $d = 20$.

A soma dos ângulos internos de um polígono convexo de $n$ lados é $S_i = (n-2) \\cdot 180^\\circ$. A justificativa é a triangulação: de um vértice traçam-se as $n-3$ diagonais, dividindo o polígono em $n-2$ triângulos, cada um contribuindo com $180^\\circ$. Já a soma dos ângulos externos, um em cada vértice, é sempre $360^\\circ$, qualquer que seja $n$: é a volta completa que damos ao caminhar ao redor da figura.

## 3. Aprofundamento Técnico e Mecanismos

Um polígono é **regular** quando todos os lados são congruentes e todos os ângulos internos são congruentes. Nesse caso, cada ângulo interno mede $a_i = \\dfrac{(n-2) \\cdot 180^\\circ}{n}$, cada ângulo externo mede $a_e = \\dfrac{360^\\circ}{n}$, e vale $a_i + a_e = 180^\\circ$, pois são suplementares no mesmo vértice. O ângulo central, formado por dois raios da circunferência circunscrita a vértices vizinhos, também mede $\\dfrac{360^\\circ}{n}$, igual ao externo.

Os valores mais usados merecem estar na ponta da língua: triângulo equilátero, $60^\\circ$; quadrado, $90^\\circ$; pentágono regular, $108^\\circ$; hexágono regular, $120^\\circ$; octógono regular, $135^\\circ$; decágono regular, $144^\\circ$; dodecágono regular, $150^\\circ$. Repare que o ângulo interno cresce com $n$ e se aproxima de $180^\\circ$: polígonos regulares com muitos lados se parecem cada vez mais com um círculo, e seus lados quase não fazem curva em cada vértice.

Nem todo polígono com lados iguais é regular, nem todo polígono com ângulos iguais é regular. O losango tem lados congruentes, mas ângulos diferentes entre si; o retângulo tem ângulos congruentes, mas lados diferentes. A regularidade exige as duas condições ao mesmo tempo, e só o triângulo escapa dessa separação: nele, lados iguais e ângulos iguais se implicam mutuamente. Essa distinção é pegadinha frequente em questões de classificação.

A triangulação rende mais do que a soma dos ângulos: ela é a estratégia geral para áreas e para contagens dentro do polígono. Dividir em $n-2$ triângulos a partir de um vértice transforma qualquer problema de polígono convexo em problemas de triângulo, figura que já dominamos. É também assim que se prova que a soma dos externos é $360^\\circ$: somando internos e externos vértice a vértice, obtemos $n \\cdot 180^\\circ$, e subtraindo $S_i = (n-2) \\cdot 180^\\circ$ restam $360^\\circ$.

Um uso imediato dessas fórmulas é a leitura de figuras do cotidiano: a placa de pare é um octógono regular, com ângulos internos de $135^\\circ$; o favo de mel usa hexágonos de $120^\\circ$, que se encaixam três a três ao redor de um ponto somando $360^\\circ$, sem deixar buracos. Esse encaixe perfeito, chamado ladrilhamento, depende exatamente de o ângulo interno dividir $360^\\circ$, e explica por que triângulos, quadrados e hexágonos pavimentam o plano sozinhos.

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM, polígonos aparecem em placas, pisos, mosaicos, bolas, favos e estruturas, pedindo número de diagonais, soma ou medida de ângulos e, com frequência, o caminho inverso: dada a soma dos ângulos ou o número de diagonais, descobrir quantos lados tem a figura. As fórmulas são curtas, então a questão costuma testar a montagem da equação e a interpretação do resultado, descartando soluções que não fazem sentido geométrico.

As pegadinhas clássicas são esquecer de dividir por dois na contagem de diagonais, contando cada uma duas vezes; usar $n \\cdot 180^\\circ$ no lugar de $(n-2) \\cdot 180^\\circ$ na soma interna; confundir ângulo interno com externo do polígono regular; e trocar os nomes eneágono, undecágono e dodecágono. Outra é supor que lados iguais garantem regularidade, esquecendo o losango, ou que ângulos iguais garantem, esquecendo o retângulo.

Também aparece a soma dos ângulos externos com pegadinha de sinal ou de quantidade: ela é $360^\\circ$ para qualquer polígono convexo, do triângulo ao icoságono, e não cresce com o número de lados. Quem responde proporcional a $n$ confunde com a soma interna. E há as questões de ladrilhamento, em que se pergunta quantos polígonos regulares se encontram num vértice: basta dividir $360^\\circ$ pelo ângulo interno e verificar se o resultado é inteiro.

## 5. Exemplo Resolvido Passo a Passo

Um polígono convexo tem $12$ lados. Quantas diagonais ele tem, quanto somam seus ângulos internos e, se for regular, quanto mede cada ângulo interno e cada ângulo externo? As diagonais são $d = \\dfrac{12 \\cdot 9}{2} = 54$. De cada vértice partem $9$ diagonais, e a divisão por dois corrige a contagem duplicada de cada diagonal nas suas duas extremidades.

A soma dos ângulos internos é $S_i = (12 - 2) \\cdot 180^\\circ = 1800^\\circ$. Sendo regular, cada ângulo interno mede $\\dfrac{1800^\\circ}{12} = 150^\\circ$, e cada ângulo externo mede $\\dfrac{360^\\circ}{12} = 30^\\circ$. A conferência é imediata: $150^\\circ + 30^\\circ = 180^\\circ$, como devem somar interno e externo no mesmo vértice de qualquer polígono convexo.

Segundo exemplo, no sentido inverso: a soma dos ângulos internos de um polígono convexo é $1260^\\circ$. Quantos lados ele tem? De $(n-2) \\cdot 180^\\circ = 1260^\\circ$, vem $n - 2 = 7$ e $n = 9$: é um eneágono. Suas diagonais são $\\dfrac{9 \\cdot 6}{2} = 27$. O roteiro inverso é sempre o mesmo: isolar $n$ na fórmula e conferir se o resultado é um inteiro maior ou igual a três.

## Pontos-chave

- Diagonais de um polígono convexo de $n$ lados: $d = \\dfrac{n(n-3)}{2}$; de cada vértice partem $n-3$.
- Soma dos ângulos internos: $S_i = (n-2) \\cdot 180^\\circ$, pela triangulação em $n-2$ triângulos.
- Soma dos ângulos externos: sempre $360^\\circ$, para qualquer polígono convexo.
- Regular: $a_i = \\dfrac{(n-2) \\cdot 180^\\circ}{n}$, $a_e = \\dfrac{360^\\circ}{n}$ e $a_i + a_e = 180^\\circ$.
- Regular exige lados e ângulos congruentes ao mesmo tempo; losango e retângulo mostram que uma condição só não basta.

## Fontes

- DOLCE, Osvaldo; POMPEO, José Nicolau. Fundamentos de Matemática Elementar, volume 9: Geometria Plana. São Paulo: Atual.
- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
