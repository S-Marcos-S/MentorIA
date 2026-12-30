# 6.1 - Quadriláteros (Fundamentos)

## 1. Intuição e Cenário Real

Portas, janelas, telas, quadras, terrenos, mesas e folhas de papel: o mundo construído é dominado por figuras de quatro lados. Não é por acaso. O retângulo aproveita bem o espaço, o quadrado distribui medidas iguais, o trapézio aparece em telhados, pontes e terrenos irregulares, e o losango surge em grades, pipas e sinalizações. Reconhecer qual quadrilátero está diante de nós, e o que essa classificação garante de graça, é economizar metade da solução de qualquer problema de geometria plana.

Um **quadrilátero** é um polígono de quatro lados, quatro vértices, quatro ângulos internos e duas diagonais. Ele pode ser convexo, quando todos os ângulos internos são menores que $180^\\circ$ e as diagonais ficam dentro da figura, ou côncavo, quando um ângulo passa de $180^\\circ$ e a figura tem uma reentrância. Nas provas, o foco é quase sempre nos convexos, e entre eles nos chamados quadriláteros notáveis: paralelogramo, retângulo, losango, quadrado e trapézio.

Nesta parte, fixamos a soma dos ângulos internos, a classificação pela quantidade de pares de lados paralelos, as propriedades de cada figura notável e a base média do trapézio. É o mapa da família: quem contém quem, o que cada um herda dos pais e o que cada um tem de exclusivo.

![Trapézio com as duas diagonais traçadas, representando a família dos quadriláteros notáveis](images/quadrilateros.svg)

## 2. Fundamentos Básicos

A soma dos ângulos internos de qualquer quadrilátero convexo é $360^\\circ$. A razão é simples: uma diagonal divide o quadrilátero em dois triângulos, cada um com soma $180^\\circ$, e os ângulos dos triângulos se recombinam nos ângulos do quadrilátero. Conhecidos três ângulos, o quarto sai por subtração. É a conta mais usada do tema, presente em quase toda questão que dá ângulos de um quadrilátero qualquer.

A classificação principal olha para os lados paralelos. O **paralelogramo** tem os dois pares de lados opostos paralelos. O **trapézio**, na definição adotada na maioria dos livros brasileiros, tem exatamente um par de lados paralelos, chamados de bases, maior e menor, e os outros dois lados são as pernas. Um quadrilátero sem nenhum par de lados paralelos é apenas um quadrilátero qualquer, sem propriedades especiais além da soma de $360^\\circ$.

No paralelogramo valem quatro propriedades que se repetem em todos os seus descendentes: lados opostos congruentes, ângulos opostos congruentes, ângulos adjacentes suplementares, isto é, somando $180^\\circ$, e diagonais que se cortam no ponto médio uma da outra. Conhecido um ângulo de um paralelogramo, os outros três estão determinados: o oposto é igual a ele e os adjacentes valem $180^\\circ$ menos ele.

Os paralelogramos especiais acrescentam condições. O **retângulo** tem os quatro ângulos retos e, como marca exclusiva, diagonais congruentes. O **losango** tem os quatro lados congruentes e diagonais perpendiculares entre si, que também são bissetrizes dos ângulos. O **quadrado** reúne tudo: lados congruentes, ângulos retos, diagonais congruentes, perpendiculares e bissetrizes. Todo quadrado é retângulo e losango ao mesmo tempo; a recíproca não vale.

## 3. Aprofundamento Técnico e Mecanismos

Os trapézios se classificam pelas pernas e pelos ângulos. No **trapézio isósceles**, as pernas são congruentes, os ângulos de cada base são congruentes e as diagonais são congruentes. No **trapézio retângulo**, uma perna é perpendicular às bases, formando dois ângulos retos, e essa perna é a própria altura. No **trapézio escaleno**, todos os lados têm medidas diferentes e nenhum ângulo é reto. Identificar o tipo certo libera propriedades que o trapézio genérico não tem.

A **base média do trapézio** é o segmento que une os pontos médios das pernas. Ela é paralela às bases e mede a média aritmética delas: $\\dfrac{B + b}{2}$, em que $B$ é a base maior e $b$ é a base menor. É consequência direta do teorema de Tales e aparece em problemas de cercas, vigas e divisões de terrenos, em que se conhece a largura no meio da figura e se quer uma das bases, ou o contrário.

As diagonais contam a história de cada figura. No paralelogramo, cortam-se ao meio. No retângulo, cortam-se ao meio e são iguais. No losango, cortam-se ao meio, são perpendiculares e bissetrizes. No quadrado, tudo ao mesmo tempo. No trapézio isósceles, são iguais, mas não se cortam ao meio. Decorar essa tabela de diagonais resolve, de relance, questões de verdadeiro ou falso e de reconhecimento de figuras.

A inclusão de classes merece atenção porque gera pegadinhas de lógica: todo quadrado é retângulo, todo retângulo é paralelogramo, todo quadrado é losango, todo losango é paralelogramo. Mas nem todo retângulo é quadrado, nem todo paralelogramo é retângulo ou losango, e, na definição adotada aqui, nenhum paralelogramo é trapézio, pois o trapézio tem exatamente um par de lados paralelos. Propriedade do pai vale para o filho; propriedade do filho não sobe para o pai.

Vale registrar ainda como as diagonais se relacionam com os ângulos em cada figura. No losango e no quadrado, cada diagonal é bissetriz dos ângulos dos vértices que ela liga, dividindo-os ao meio. No retângulo, as diagonais formam triângulos isósceles com os lados, e os ângulos junto a um mesmo lado somam $90^\circ$. No trapézio isósceles, as diagonais congruentes formam ângulos iguais com as bases, por alternos internos. Essas leituras de ângulos a partir das diagonais aparecem em questões que dão apenas um ângulo entre diagonal e lado e pedem todos os demais, resolvidas em cadeia com suplementares e correspondentes.

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM, quadriláteros aparecem em terrenos, quadras, telas, molduras, pisos e telhados, quase sempre pedindo ângulo que falta, lado desconhecido, diagonal ou a classificação correta da figura descrita. Muitas questões são de leitura: o enunciado descreve propriedades, como diagonais iguais que se cortam ao meio, e pede o nome da figura ou uma conclusão que só vale para ela.

As pegadinhas clássicas são tratar todo quadrilátero como se fosse paralelogramo, aplicando ângulos opostos iguais onde não há paralelismo; supor que diagonais iguais implicam retângulo, esquecendo o trapézio isósceles; e afirmar que todo losango é quadrado ou que todo retângulo tem lados iguais. Outra é confundir base média do trapézio com a média das pernas, ou esquecer de dividir por dois na média das bases.

Também aparece o ângulo externo ou o ângulo formado por uma diagonal, exigindo usar suplementares e alternos internos em cadeia. E há as questões em que a figura é um quadrilátero qualquer com três ângulos dados em função de $x$: monta-se a equação com a soma $360^\\circ$ e resolve-se, sem nenhuma propriedade especial. Reconhecer quando não há propriedade especial é tão importante quanto conhecer as que existem.

## 5. Exemplo Resolvido Passo a Passo

Um paralelogramo tem um ângulo interno de $65^\\circ$. Determine os outros três ângulos. O ângulo oposto ao dado é congruente a ele, logo também mede $65^\\circ$. Cada ângulo adjacente é suplementar: $180^\\circ - 65^\\circ = 115^\\circ$. Os quatro ângulos são, portanto, $65^\\circ$, $115^\\circ$, $65^\\circ$ e $115^\\circ$, alternando ao redor da figura, e a soma confere: $65 + 115 + 65 + 115 = 360$.

Segundo exemplo: um trapézio tem bases de $18$ cm e $10$ cm. Quanto mede sua base média? Pela fórmula da média aritmética das bases, $\\dfrac{18 + 10}{2} = 14$ cm. Se, ao contrário, a base média medisse $14$ cm e a base menor $10$ cm, a base maior sairia da mesma igualdade: $\\dfrac{B + 10}{2} = 14$, donde $B = 18$ cm. A fórmula funciona nos dois sentidos.

Terceiro exemplo, de classificação: um quadrilátero tem diagonais congruentes que se cortam no ponto médio uma da outra, mas não são perpendiculares. O que ele é? Diagonais que se cortam ao meio indicam paralelogramo; sendo também congruentes, é um retângulo; não sendo perpendiculares, não é losango nem quadrado. A conclusão é retângulo não quadrado, obtida só pela tabela de diagonais, sem medir lado algum.

## Pontos-chave

- Soma dos ângulos internos de qualquer quadrilátero convexo: $360^\\circ$, pois uma diagonal o divide em dois triângulos.
- Paralelogramo: dois pares de lados paralelos; lados e ângulos opostos congruentes, adjacentes suplementares, diagonais cortando-se ao meio.
- Retângulo tem diagonais congruentes; losango tem lados congruentes e diagonais perpendiculares e bissetrizes; quadrado reúne tudo.
- Trapézio tem exatamente um par de lados paralelos; isósceles tem pernas, ângulos da base e diagonais congruentes.
- Base média do trapézio: paralela às bases e igual a $\\dfrac{B+b}{2}$.

## Fontes

- DOLCE, Osvaldo; POMPEO, José Nicolau. Fundamentos de Matemática Elementar, volume 9: Geometria Plana. São Paulo: Atual.
- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
