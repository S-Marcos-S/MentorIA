# 3.1 - Triângulos (Fundamentos)

## 1. Intuição e Cenário Real

A estrutura de uma ponte, o telhado de uma casa, a vela de um barco e o esquadro da caixa de ferramentas têm algo em comum: a forma triangular. Não é estética, é engenharia. O triângulo é a figura rígida por excelência: fixados os três lados, os ângulos ficam determinados, e a estrutura não deforma sem quebrar uma barra. Um quadrilátero articulado, ao contrário, balança e muda de forma com os mesmos lados, e é por isso que treliças e torres são feitas de triângulos.

O triângulo também é a peça elementar de toda a geometria plana: qualquer polígono pode ser decomposto em triângulos, e áreas, ângulos e distâncias costumam ser calculados reduzindo o problema a um ou mais triângulos. No ENEM, ele aparece em telhados, rampas, terrenos, sombras, navegação e estruturas, quase sempre pedindo um ângulo, um lado ou uma área que se obtém de suas propriedades básicas.

Nesta parte, definimos o triângulo e seus elementos, classificamos a figura quanto aos lados e quanto aos ângulos e demonstramos as duas propriedades angulares fundamentais: a soma dos ângulos internos vale $180^\circ$ e cada ângulo externo é a soma dos dois internos não adjacentes a ele.

![Diagrama de um triângulo com vértices A, B e C e a base destacada](images/triangulo.svg)

## 2. Fundamentos Básicos

Dados três pontos não colineares $A$, $B$ e $C$, o **triângulo** $ABC$ é a figura formada pelos segmentos $\overline{AB}$, $\overline{BC}$ e $\overline{CA}$, chamados de **lados**, e pela região que eles delimitam. Os pontos $A$, $B$ e $C$ são os **vértices**, e em cada vértice há um **ângulo interno**, formado pelos dois lados que ali se encontram. É comum indicar o lado oposto ao vértice $A$ pela letra minúscula $a$, e analogamente $b$ e $c$, convenção que simplifica as fórmulas.

Quanto aos lados, o triângulo é **equilátero** quando os três lados são congruentes, **isósceles** quando pelo menos dois lados são congruentes e **escaleno** quando os três lados têm medidas diferentes. No isósceles, os lados congruentes são chamados de lados iguais ou laterais, o terceiro é a **base**, e o ângulo entre os lados iguais é o **ângulo do vértice**. Note que todo equilátero é também isósceles pela definição de pelo menos dois, embora no uso escolar as classes costumem ser tratadas como separadas.

Quanto aos ângulos, o triângulo é **acutângulo** quando os três ângulos internos são agudos, menores que $90^\circ$; **retângulo** quando um ângulo é reto, igual a $90^\circ$; e **obtusângulo** quando um ângulo é obtuso, maior que $90^\circ$. No retângulo, o lado oposto ao ângulo reto é a **hipotenusa**, o maior dos três lados, e os outros dois são os **catetos**. Como veremos, um triângulo não pode ter dois ângulos retos nem dois obtusos.

O **perímetro** é a soma das medidas dos três lados, $P = a + b + c$, e mede o comprimento do contorno, como a cerca de um terreno triangular ou a fita ao redor de uma peça. O semiperímetro, metade do perímetro, é indicado por $p$ e aparecerá em fórmulas de área nas próximas partes.

## 3. Aprofundamento Técnico e Mecanismos

A propriedade angular central é a **soma dos ângulos internos**: em qualquer triângulo, $\hat{A} + \hat{B} + \hat{C} = 180^\circ$. A demonstração clássica traça, pelo vértice $C$, a reta paralela ao lado $AB$; os ângulos alternos internos transportam $\hat{A}$ e $\hat{B}$ para junto de $\hat{C}$, e os três passam a formar um ângulo raso sobre essa reta, que mede $180^\circ$. Repare que a prova usa o postulado das paralelas: é ele que garante a igualdade dos ângulos alternos.

Dela decorrem consequências imediatas. Conhecidos dois ângulos, o terceiro é $180^\circ$ menos a soma deles. Um triângulo tem no máximo um ângulo reto ou obtuso, pois dois já somariam $180^\circ$ ou mais, sem deixar lugar para o terceiro. No equilátero, os três ângulos são iguais e medem $60^\circ$ cada. No isósceles, os **ângulos da base são congruentes**, propriedade que permite achar os três ângulos conhecendo apenas um deles e sabendo qual é o ângulo do vértice.

Prolongando um lado além do vértice, forma-se o **ângulo externo** naquele vértice, suplementar do interno: externo mais interno somam $180^\circ$. O **teorema do ângulo externo** afirma que cada ângulo externo é igual à soma dos dois ângulos internos não adjacentes a ele. Por exemplo, se os internos são $50^\circ$, $60^\circ$ e $70^\circ$, o externo junto ao ângulo de $70^\circ$ mede $180^\circ - 70^\circ = 110^\circ$, que é exatamente $50^\circ + 60^\circ$. Somando os três ângulos externos, um em cada vértice, obtém-se sempre $360^\circ$, como numa volta completa ao redor da figura.

Outra relação de ordem liga lados e ângulos: o maior lado está oposto ao maior ângulo, e o menor lado, ao menor ângulo. Num triângulo de ângulos $40^\circ$, $60^\circ$ e $80^\circ$, o lado oposto ao ângulo de $80^\circ$ é o mais comprido, mesmo sem conhecermos medida alguma. Essa correspondência permite comparar lados e ângulos apenas pela posição na figura.

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM, o triângulo básico aparece em estruturas, telhados, rampas e terrenos, pedindo ângulos que faltam, classificação da figura ou perímetro para cercar, contornar ou revestir. A soma dos ângulos internos é a ferramenta mais usada: quase sempre há dois ângulos dados, direta ou indiretamente, e o terceiro é o que a questão quer, às vezes disfarçado de ângulo externo ou de ângulo de uma estrutura maior.

As pegadinhas são previsíveis. A primeira é somar ângulo interno com externo como se fossem o mesmo, esquecendo que são suplementares. A segunda é supor que todo isósceles tem a base como menor lado ou que os ângulos iguais são sempre os dados: é preciso identificar qual é o ângulo do vértice. A terceira é classificar o triângulo pelo desenho, chamando de retângulo um triângulo sem marca de ângulo reto. A quarta é confundir perímetro com área, somando lados quando a questão pede superfície, ou o contrário.

Também aparece a leitura de figuras compostas: um quadrilátero dividido por uma diagonal vira dois triângulos, e a soma dos ângulos internos do quadrilátero, $360^\circ$, é duas vezes a do triângulo. Quem enxerga a decomposição resolve sem decorar fórmula nova. E atenção às unidades e à escala: perímetro em metros, com lados dados em centímetros, exige conversão antes da resposta.

Um olhar complementar é o da região interna e externa do triângulo. Os três lados formam uma curva fechada que separa o plano em interior, exterior e a própria fronteira. Um ponto pode estar dentro, fora ou sobre um lado do triângulo, e muitas questões de localização, como a de um poste dentro de um terreno triangular ou de um ponto de encontro equidistante, começam por essa distinção. Os ângulos internos medem a abertura do interior em cada vértice, e é por isso que sua soma é uma propriedade da região, não apenas dos segmentos.

Também vale registrar a notação de congruência e de medida. Escrevemos $\overline{AB} \equiv \overline{CD}$ para segmentos congruentes e $AB = CD$ para a igualdade de suas medidas, distinção sutil que os livros de geometria plana mantêm. Do mesmo modo, $\hat{A}$ indica o ângulo de vértice $A$ quando não há ambiguidade, e a notação completa $B\hat{A}C$ nomeia o ângulo de vértice $A$ formado pelos lados $AB$ e $AC$, com a letra do vértice sempre no meio. Ler a notação corretamente evita trocar o ângulo pretendido pelo vizinho.

## 5. Exemplo Resolvido Passo a Passo

Num triângulo isósceles, o ângulo do vértice mede $40^\circ$. Determine os ângulos da base e o ângulo externo junto a um dos vértices da base. Depois, se os lados iguais medem $10$ cm e a base mede $12$ cm, calcule o perímetro.

Passo um: os ângulos da base são congruentes; chamando cada um de $x$, a soma dos internos dá $40^\circ + 2x = 180^\circ$, logo $2x = 140^\circ$ e $x = 70^\circ$. Passo dois: o ângulo externo junto a um vértice da base é suplementar do interno de $70^\circ$, portanto mede $110^\circ$; conferindo pelo teorema do ângulo externo, ele é a soma dos não adjacentes, $40^\circ + 70^\circ = 110^\circ$. Passo três: o perímetro é $10 + 10 + 12 = 32$ cm.

O exemplo reúne as três ferramentas da parte: ângulos da base congruentes, soma dos internos e ângulo externo, com o perímetro fechando a conta. Quase toda questão elementar de triângulo é uma combinação dessas peças, e o passo decisivo é identificar qual ângulo é o do vértice e qual lado é a base.

Nesta parte, o foco foi a base: elementos, classificação e propriedades angulares do triângulo.

## Pontos-chave

- Triângulo: três pontos não colineares, três lados, três vértices e três ângulos internos.
- Classificação: equilátero, isósceles e escaleno pelos lados; acutângulo, retângulo e obtusângulo pelos ângulos.
- Soma dos ângulos internos: $\hat{A} + \hat{B} + \hat{C} = 180^\circ$, usando o postulado das paralelas.
- Ângulo externo é suplementar do interno e igual à soma dos dois internos não adjacentes.
- Ângulos da base do isósceles são congruentes; no equilátero, cada ângulo mede $60^\circ$; perímetro é a soma dos lados.

## Fontes

- DOLCE, Osvaldo; POMPEU, José Nicolau. Fundamentos de Matemática Elementar, volume 9: Geometria Plana. São Paulo: Atual.
- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
