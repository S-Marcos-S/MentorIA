# 12.1 - Ângulos na Circunferência (Fundamentos)

## 1. Intuição e Cenário Real

Imagine um jogador de futebol prestes a chutar ao gol: o ângulo sob o qual ele enxerga a trave depende de onde ele está no campo. Se vários jogadores estiverem sobre um mesmo arco de circunferência que passa pelas duas traves, todos enxergam o gol sob exatamente o mesmo ângulo, estejam onde estiverem nesse arco. Essa constância surpreendente é o coração dos ângulos na circunferência, e explica desde o posicionamento em esportes até a leitura de ângulos em relógios, rodas e engrenagens.

A ideia central é que ângulos ligados a uma circunferência são medidos pelos arcos que eles interceptam. O **ângulo central**, com vértice no centro, mede exatamente o arco correspondente. O **ângulo inscrito**, com vértice sobre a circunferência, mede metade do arco que ele enxerga. Todas as outras regras do tema, incluindo o ângulo reto no semicírculo e os ângulos opostos do quadrilátero cíclico, são consequências dessas duas.

Nesta parte fixamos a medida do arco, os ângulos central e inscrito, a igualdade dos ângulos que subtendem o mesmo arco, o teorema de Tales sobre o ângulo no semicírculo e a primeira propriedade do quadrilátero inscrito. O método de leitura é sempre o mesmo: localizar o vértice, identificar o arco interceptado e aplicar a relação correspondente.

![Diagrama de ângulo central e ângulo inscrito subtendendo o mesmo arco de uma circunferência](images/angulos-circunferencia-fundamentos.svg)

## 2. Fundamentos Básicos

A medida de um arco, em graus, é definida pela medida do ângulo central que o subtende. Se os raios $OA$ e $OB$ formam um ângulo de $70^\circ$, o arco menor $AB$ mede $70^\circ$ e o arco maior mede $360^\circ - 70^\circ = 290^\circ$. Não confunda a medida angular do arco, em graus, com seu comprimento, em centímetros: o comprimento depende também do raio, pela fórmula $\ell = r\theta$ com $\theta$ em radianos, enquanto a medida em graus só depende da abertura. Dois arcos de $60^\circ$ em círculos diferentes têm a mesma medida angular, mas comprimentos diferentes.

O **ângulo central** tem vértice no centro e lados passando por dois pontos da circunferência; sua medida é igual à do arco interceptado. O **ângulo inscrito** tem vértice sobre a circunferência e lados que são cordas; sua medida é metade da medida do arco interceptado, aquele que fica oposto ao vértice, entre os outros dois pontos. Assim, se o arco $AB$ mede $100^\circ$, qualquer ângulo inscrito que enxergue esse arco, com vértice no arco maior, mede $50^\circ$, e o ângulo central correspondente mede $100^\circ$. O inscrito é sempre metade do central que subtende o mesmo arco.

Daí segue que ângulos inscritos que subtendem o mesmo arco são iguais entre si, qualquer que seja a posição do vértice sobre o arco complementar. É o fenômeno do jogador e do gol: mover-se sobre o arco não muda o ângulo de visão. Também segue que, se dois ângulos inscritos são iguais e enxergam cordas de uma mesma circunferência, os arcos correspondentes são iguais, e as cordas também, pois cordas que subtendem arcos iguais são congruentes.

O caso mais famoso é o **ângulo inscrito no semicírculo**: se um lado do triângulo inscrito é um diâmetro, o arco interceptado é meia circunferência, $180^\circ$, e o ângulo oposto mede $90^\circ$. Todo triângulo inscrito com a hipotenusa como diâmetro é retângulo, resultado conhecido como teorema de Tales. A recíproca também vale: num triângulo retângulo, o ponto médio da hipotenusa é equidistante dos três vértices, sendo o centro da circunferência circunscrita, cujo raio é metade da hipotenusa.

## 3. Aprofundamento Técnico e Mecanismos

Um **quadrilátero cíclico**, ou inscrito, tem os quatro vértices sobre uma mesma circunferência. Cada ângulo interno é um ângulo inscrito, e ângulos opostos enxergam arcos que juntos completam a circunferência inteira. Por isso, ângulos opostos de um quadrilátero cíclico são suplementares: somam $180^\circ$. Se um ângulo mede $85^\circ$, o oposto mede $95^\circ$. A recíproca também é verdadeira e muito útil: se um quadrilátero tem um par de ângulos opostos suplementares, ele é cíclico, ou seja, seus vértices estão sobre uma mesma circunferência.

A demonstração da regra do ângulo inscrito usa triângulos isósceles formados por dois raios. Ligando o centro ao vértice do ângulo inscrito, surgem triângulos com dois lados iguais ao raio, cujos ângulos da base são iguais; o ângulo externo de cada um deles é o dobro do ângulo da base, e somando as partes obtém-se o ângulo central como o dobro do inscrito. Conhecer esse esqueleto ajuda a reconstruir a regra quando ela foge da memória e prepara o terreno para as demonstrações da parte avançada.

Na prática, resolver uma figura de ângulos na circunferência é caçar arcos. Marque os arcos conhecidos, some os que compõem arcos maiores, e converta cada ângulo pedido em metade do arco que ele enxerga. Se um quadrilátero cíclico tem arcos consecutivos de $80^\circ$, $100^\circ$, $90^\circ$ e $90^\circ$, cada ângulo interno enxerga a soma dos dois arcos opostos: o ângulo entre os arcos de $80^\circ$ e $100^\circ$ enxerga $90^\circ + 90^\circ = 180^\circ$ e mede $90^\circ$. Conferir que os quatro arcos somam $360^\circ$ é o teste de sanidade da figura.

Também vale relacionar arco, corda e ângulo central: cordas iguais subtendem arcos iguais e ângulos centrais iguais, e a corda cresce com o arco até o diâmetro. Um hexágono regular inscrito divide a circunferência em seis arcos de $60^\circ$, cada ângulo central mede $60^\circ$ e cada lado é igual ao raio. Um pentágono regular tem ângulo central de $72^\circ$ e ângulo interno de $108^\circ$, metade do arco de $216^\circ$ formado por três lados. Polígonos regulares são, assim, exercícios imediatos de ângulos inscritos.

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM, ângulos na circunferência aparecem em rodas, relógios, trajetórias, figuras com triângulos inscritos e quadriláteros cíclicos disfarçados de terrenos ou peças. Muitas vezes a circunferência nem é desenhada por inteiro: há apenas um arco, e o aluno precisa perceber que os vértices estão sobre ele. A primeira pergunta diante da figura deve ser: onde está o vértice de cada ângulo, no centro ou sobre a circunferência?

A pegadinha clássica é trocar o arco menor pelo maior: o ângulo inscrito enxerga o arco oposto ao vértice, que pode ser o maior, gerando ângulo obtuso. Um inscrito com vértice no arco menor enxerga o arco maior e mede mais de $90^\circ$. Outra é aplicar a metade ao ângulo central, ou esquecer a metade no inscrito. Outra ainda é supor que todo quadrilátero tem ângulos opostos suplementares: isso só vale para o cíclico, com os quatro vértices sobre a mesma circunferência.

Também confunde a medida do arco em graus com seu comprimento: arco de $90^\circ$ num círculo de raio $10$ cm tem comprimento $5\pi$ cm, e não $90$ de coisa alguma. E no triângulo inscrito, o ângulo reto só aparece se o lado oposto for diâmetro; uma corda qualquer não gera ângulo reto. Antes de concluir, confira se a corda passa pelo centro.

## 5. Exemplo Resolvido Passo a Passo

Numa circunferência, o arco menor $AB$ mede $140^\circ$. Um ponto $C$ está sobre o arco maior $AB$ e um ponto $D$ está sobre o arco menor $AB$. Determine os ângulos $ACB$ e $ADB$ e confira a soma deles.

Passo um: o ângulo $ACB$ é inscrito com vértice no arco maior, enxergando o arco menor $AB$, de $140^\circ$. Logo, $ACB = \dfrac{140^\circ}{2} = 70^\circ$.

Passo dois: o ângulo $ADB$ é inscrito com vértice no arco menor, enxergando o arco maior $AB$, que mede $360^\circ - 140^\circ = 220^\circ$. Logo, $ADB = \dfrac{220^\circ}{2} = 110^\circ$. A soma é $70^\circ + 110^\circ = 180^\circ$, como deve ser: $ACBD$ é um quadrilátero cíclico e $C$ e $D$ são vértices opostos. O mesmo arco gera ângulos suplementares conforme o lado em que o vértice se encontra, e é exatamente essa a origem da propriedade do quadrilátero inscrito.

## Pontos-chave

- Medida do arco em graus é a do ângulo central correspondente; comprimento do arco depende também do raio.
- Ângulo central mede o arco interceptado; ângulo inscrito mede metade do arco que enxerga.
- Ângulos inscritos que subtendem o mesmo arco são iguais, qualquer que seja o vértice no arco complementar.
- Ângulo inscrito no semicírculo é reto: triângulo com diâmetro como lado é retângulo, teorema de Tales.
- Quadrilátero cíclico tem ângulos opostos suplementares, somando $180^\circ$, e a recíproca também vale.

## Fontes

- DOLCE, Osvaldo; POMPEO, José Nicolau. Fundamentos de Matemática Elementar, volume 9: Geometria Plana. São Paulo: Atual.
- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
