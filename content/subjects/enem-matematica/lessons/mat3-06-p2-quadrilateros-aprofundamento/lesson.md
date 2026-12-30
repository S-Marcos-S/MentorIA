# 6.2 - Quadriláteros (Aprofundamento)

## 1. Intuição e Cenário Real

Calcular a área de um terreno em forma de trapézio, a quantidade de piso de uma sala retangular, o tecido de uma pipa em forma de losango ou a grama de um canteiro em paralelogramo: é aqui que os quadriláteros pagam o aluguel. Todas as fórmulas de área dessas figuras nascem de uma única ideia, recortar e remontar até virar um retângulo, ou decompor em triângulos cuja área já sabemos calcular.

O paralelogramo vira retângulo ao cortar um triângulo de uma ponta e colá-lo na outra, sem mudar base nem altura. O trapézio é a média entre dois retângulos, um de base maior e outro de base menor, com a mesma altura. O losango se parte, pelas diagonais perpendiculares, em quatro triângulos retângulos iguais. Entender a origem das fórmulas protege contra a troca de altura por lado inclinado, o erro número um do tema.

Nesta parte, aprofundamos os critérios que permitem reconhecer cada figura a partir de condições mínimas, as fórmulas de área com suas justificativas, o cálculo de diagonais por Pitágoras e os problemas que combinam perímetro, ângulos e área numa figura só.

![Paralelogramo e trapézio com bases e alturas indicadas para o cálculo das áreas](images/quadrilateros-areas.svg)

## 2. Fundamentos Básicos

A área do **paralelogramo** é base vezes altura, $A = b \\cdot h$, em que a altura é a distância perpendicular entre as bases, e não o comprimento do lado inclinado. A área do **retângulo** é o caso particular $A = b \\cdot h$ com lados adjacentes, e a do **quadrado** de lado $l$ é $A = l^2$, com diagonal $l\\sqrt{2}$ por Pitágoras. Usar o lado inclinado como altura superestima a área e é a isca padrão das alternativas.

A área do **losango** pode ser calculada de dois jeitos: base vezes altura, como todo paralelogramo, ou metade do produto das diagonais, $A = \\dfrac{D \\cdot d}{2}$, pois as diagonais perpendiculares o dividem em quatro triângulos retângulos de catetos $\\dfrac{D}{2}$ e $\\dfrac{d}{2}$. Conhecidas as diagonais, o lado sai por Pitágoras num desses triângulos: $l^2 = \\left(\\dfrac{D}{2}\\right)^2 + \\left(\\dfrac{d}{2}\\right)^2$.

A área do **trapézio** é $A = \\dfrac{(B + b) \\cdot h}{2}$: média das bases vezes altura. Repare que a média das bases é exatamente a base média do trapézio, de modo que a área também é base média vezes altura. Quando a altura não é dada, ela costuma sair de Pitágoras num triângulo retângulo formado ao baixar perpendiculares da base menor sobre a maior, especialmente no trapézio isósceles, em que os dois pedaços laterais são iguais.

Os **critérios de reconhecimento** invertem as propriedades: um quadrilátero é paralelogramo se os lados opostos são congruentes, ou se um par de lados opostos é paralelo e congruente, ou se as diagonais se cortam ao meio, ou se os ângulos opostos são congruentes. Um paralelogramo é retângulo se tem um ângulo reto ou diagonais congruentes; é losango se tem dois lados adjacentes congruentes ou diagonais perpendiculares; é quadrado se reúne as duas coisas.

## 3. Aprofundamento Técnico e Mecanismos

As diagonais do retângulo e do quadrado são hipotenusas de triângulos retângulos formados pelos lados: num retângulo de lados $a$ e $b$, a diagonal mede $\\sqrt{a^2 + b^2}$. Conhecidos a diagonal e um lado, o outro sai por Pitágoras, e a área vem em seguida. É o roteiro de problemas de tela de televisão, moldura e terreno retangular em que se dá a diagonal como medida de referência.

No trapézio isósceles, baixar as duas alturas a partir da base menor recorta um retângulo no meio e dois triângulos retângulos congruentes nas pontas. Cada pedaço da base maior fora do retângulo mede $\\dfrac{B - b}{2}$, e a perna é a hipotenusa do triângulo de catetos altura e esse pedaço. Com essa decomposição, qualquer medida que falte, altura, perna ou base, sai de uma única aplicação de Pitágoras.

Problemas de perímetro com ângulos combinam as propriedades: num paralelogramo, lados opostos iguais reduzem o perímetro a duas vezes a soma de dois lados adjacentes; num losango, o perímetro é quatro vezes o lado, e o lado pode vir das diagonais; num trapézio isósceles, as pernas iguais simplificam a soma. Quando os lados vêm em função de $x$, a igualdade dos opostos monta a equação que determina $x$.

Uma comparação útil: entre todos os paralelogramos de mesma base e mesma altura, a área é a mesma, por mais inclinados que estejam, pois $A = b \\cdot h$ não depende da inclinação. Já o perímetro cresce com a inclinação, porque o lado inclinado fica mais comprido que a altura. É por isso que, com perímetro fixo, o retângulo, e no limite o quadrado, aproveita melhor a área entre os paralelogramos.

Um cuidado adicional envolve unidades e escala nas questões de área. Terrenos costumam vir em metros, pisos em centímetros e azulejos em peças por metro quadrado, exigindo converter antes de multiplicar ou dividir. Como a área envolve duas dimensões, converter de centímetros para metros divide a área por $10000$, e não por $100$. Outro cuidado é o desperdício e a margem de compra, frequentes em questões de revestimento: calcula-se a área líquida, acrescenta-se o percentual indicado e só então se divide pela área de cada peça, arredondando sempre para cima no número de peças, pois não se compra fração de caixa.

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM cobra esta parte em terrenos trapezoidais, pisos, telhados, pipas, quadras e molduras, pedindo área, perímetro, diagonal ou quantidade de material. Frequentemente a altura não vem dada e precisa ser obtida por Pitágoras ou por uma razão trigonométrica simples, e o enunciado fornece o lado inclinado como distração para quem multiplica base por lado sem pensar.

As pegadinhas são usar o lado inclinado como altura no paralelogramo e no trapézio; esquecer de dividir por dois na área do trapézio e do losango; confundir as diagonais do losango com os lados; e aplicar a fórmula do trapézio com as pernas no lugar das bases. Outra é dar o perímetro e pedir a área sem perceber que falta informação, ou o contrário, quando na verdade uma propriedade da figura fornece o dado que falta.

Também aparecem questões de reconhecimento disfarçadas de descrição de terreno ou de peça: lados opostos iguais, diagonais que se cortam ao meio, um ângulo reto. Quem conhece os critérios conclui a classificação e usa as propriedades certas; quem só conhece as propriedades no sentido direto fica sem saber se pode aplicá-las. Os dois sentidos, propriedade e critério, precisam estar igualmente afiados.

## 5. Exemplo Resolvido Passo a Passo

Um terreno em forma de trapézio isósceles tem bases de $30$ m e $18$ m e pernas de $10$ m. Qual é a sua área? Baixando as alturas a partir da base menor, cada pedaço lateral da base maior mede $\\dfrac{30 - 18}{2} = 6$ m. A altura é o cateto do triângulo retângulo de hipotenusa $10$ e cateto $6$: $h^2 = 100 - 36 = 64$, logo $h = 8$ m, o clássico triângulo $6$-$8$-$10$.

A área é $A = \\dfrac{(30 + 18) \\cdot 8}{2} = 24 \\cdot 8 = 192$ m$^2$. Repare que a perna de $10$ m não entrou na fórmula da área: ela serviu apenas para obter a altura por Pitágoras. Quem multiplicasse a média das bases pela perna obteria $240$ m$^2$, o valor isca que a prova certamente oferece entre as alternativas.

Segundo exemplo: um losango tem diagonais de $12$ cm e $16$ cm. Sua área é $\\dfrac{12 \\cdot 16}{2} = 96$ cm$^2$. O lado é a hipotenusa do triângulo de catetos $6$ e $8$: $l = 10$ cm, e o perímetro é $40$ cm. Com área e base conhecidas, a altura relativa ao lado também sai: $96 = 10 \\cdot h$, donde $h = 9{,}6$ cm, menor que o lado, como deve ser.

## Pontos-chave

- Paralelogramo e retângulo: $A = b \\cdot h$, com altura perpendicular às bases, nunca o lado inclinado.
- Losango: $A = \\dfrac{D \\cdot d}{2}$ e lado por Pitágoras com as semidiagonais.
- Trapézio: $A = \\dfrac{(B+b) \\cdot h}{2}$, ou base média vezes altura; altura costuma sair por Pitágoras.
- Critérios: diagonais cortando-se ao meio indicam paralelogramo; iguais, retângulo; perpendiculares, losango.
- Diagonal do retângulo de lados $a$ e $b$: $\\sqrt{a^2+b^2}$; a do quadrado de lado $l$: $l\\sqrt{2}$.

## Fontes

- DOLCE, Osvaldo; POMPEO, José Nicolau. Fundamentos de Matemática Elementar, volume 9: Geometria Plana. São Paulo: Atual.
- IEZZI, Gelson et al. Fundamentos de Matemática Elementar, volume 9: Geometria Plana. São Paulo: Atual.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
