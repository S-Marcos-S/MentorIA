# 10.1 - Áreas de Polígonos (Fundamentos)

## 1. Intuição e Cenário Real

Quantos pisos cabem numa sala, quantos litros de tinta cobrem uma parede, qual é o tamanho de um terreno anunciado para venda: todas essas perguntas são perguntas de **área**, a medida da superfície ocupada por uma figura plana. Área se mede em unidades quadradas, como metros quadrados e centímetros quadrados, porque a unidade de comparação é um quadradinho de lado unitário, e contar quantos deles cabem na figura é a ideia original por trás de todas as fórmulas.

As fórmulas de área dos polígonos não são uma lista para decorar isoladamente: elas nascem umas das outras por recorte e rearranjo. O retângulo é a base de tudo; o paralelogramo vira retângulo ao cortar e colar um triângulo; o triângulo é metade de um paralelogramo; e trapézio, losango e polígonos regulares, que veremos na próxima parte, se decompõem nessas peças. Quem enxerga a genealogia das fórmulas reconstrói qualquer uma que tenha esquecido.

![Polígono decomposto em triângulos a partir de um vértice, com base e altura indicadas](images/areas-poligonos.svg)

Nesta parte, fixamos o conceito de área e as fórmulas do quadrado, do retângulo, do paralelogramo e do triângulo, com atenção total à noção de **altura**: a distância perpendicular entre a base escolhida e o lado ou vértice oposto. É a perpendicularidade da altura, e não o lado inclinado, que entra em todas as contas.

## 2. Fundamentos Básicos

O **quadrado** de lado $\ell$ tem área $S = \ell^2$, pois é preenchido por $\ell$ fileiras de $\ell$ quadradinhos unitários. O **retângulo** de base $b$ e altura $h$ tem área $S = b \cdot h$, pelo mesmo raciocínio de fileiras. Essas duas fórmulas são a definição prática de área para as demais figuras: qualquer polígono pode ser recortado em pedaços que se rearranjam em retângulos, e a área se conserva no recorte, desde que não haja sobreposição nem buraco.

O **paralelogramo** é o quadrilátero de lados opostos paralelos. Cortando um triângulo de uma ponta e colando na outra, ele se transforma num retângulo de mesma base e mesma altura, logo sua área também é $S = b \cdot h$, em que $h$ é a distância perpendicular entre as bases. Repare que o lado inclinado não entra na fórmula: um paralelogramo muito inclinado, com lados longos, pode ter área pequena se a altura for pequena, porque ele é um retângulo espremido.

O **triângulo** é metade de um paralelogramo de mesma base e mesma altura: duplicando o triângulo e girando a cópia, obtemos o paralelogramo. Portanto, $S = \dfrac{b \cdot h}{2}$, com $h$ a altura relativa à base escolhida, isto é, a distância perpendicular do vértice oposto à reta da base. Qualquer lado pode ser a base, desde que a altura seja a correspondente; bases diferentes com suas alturas dão sempre a mesma área, o que fornece equações úteis para achar alturas desconhecidas.

Num triângulo retângulo, os catetos são base e altura um do outro, pois são perpendiculares: a área é metade do produto dos catetos. Num triângulo obtusângulo, a altura relativa a um dos lados menores cai fora da figura, sobre o prolongamento da base, mas a fórmula continua valendo, porque a distância perpendicular é a mesma. Desenhar a altura fora do triângulo assusta no começo, mas é geometria legítima e aparece em questões de área sombreada.

## 3. Aprofundamento Técnico e Mecanismos

A escolha da base é uma decisão estratégica. Se o enunciado fornece um lado e a distância do vértice oposto à reta desse lado, a conta é imediata. Se fornece dois lados e o ângulo entre eles, a área sai por $S = \dfrac{1}{2}bc\operatorname{sen}\hat{A}$, como vimos na lei dos senos e cossenos. Se fornece os três lados, a fórmula de Herão, da terceira parte, dispensa altura e ângulo. Reconhecer qual pacote de dados foi dado é metade do problema de área.

Triângulos com a mesma base e a mesma altura têm a mesma área, mesmo com formas bem diferentes: basta o vértice oposto deslizar sobre uma reta paralela à base. Essa observação resolve questões de área sombreada em que o triângulo aparece torto dentro de um retângulo ou entre retas paralelas: a área dele é metade da área do retângulo de mesma base e altura, qualquer que seja a posição do vértice. É um dos truques mais rentáveis da geometria plana do ENEM.

Também vale a leitura inversa das fórmulas: conhecida a área e a base, a altura é o dobro da área dividido pela base, no triângulo; conhecida a área do paralelogramo e a base, a altura é a área dividida pela base. Problemas de cerca, de faixa de terreno e de altura de parede usam essa inversão o tempo todo. E atenção às unidades: lados em centímetros geram área em centímetros quadrados; converter para metros quadrados divide por dez mil, porque $1$ metro quadrado contém $10000$ centímetros quadrados, e não apenas $100$.

Por fim, perímetro e área medem coisas diferentes e não se determinam mutuamente: retângulos de mesmo perímetro podem ter áreas muito distintas, e o de maior área, para perímetro fixo, é o quadrado. Um terreno de $20$ m por $5$ m e outro de $10$ m por $10$ m têm perímetros diferentes e áreas de $100$ metros quadrados os dois; já com perímetro de $40$ m, o quadrado de $10$ m por $10$ m tem $100$ metros quadrados, enquanto o retângulo de $19$ m por $1$ m tem apenas $19$. Confundir as duas medidas é pegadinha clássica de enunciado.

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM, área aparece em pisos, terrenos, paredes, plantações, telas e embalagens, quase sempre com uma etapa de interpretação: descontar portas e janelas da parede, somar cômodos da planta, converter unidades ou decidir quantas caixas de piso comprar arredondando para cima. A fórmula em si costuma ser a parte fácil; o desenho da situação e o que entra ou sai da conta é que decidem a questão.

As pegadinhas recorrentes são: usar o lado inclinado do paralelogramo ou do triângulo como se fosse altura; esquecer o fator um meio na área do triângulo; converter centímetros quadrados para metros quadrados dividindo por cem em vez de dez mil; e confundir área com perímetro quando o enunciado pede cerca, rodapé ou moldura, que são medidas de contorno. Outra é somar áreas de peças que se sobrepõem, contando a região comum duas vezes.

Também é comum a figura vir em escala, como uma planta em que cada centímetro representa um metro: a área real é a área do desenho multiplicada pelo quadrado do fator de escala, e não pelo fator simples. Quem multiplica uma vez só subestima o terreno de forma drástica. Esse efeito quadrático da escala voltará, com destaque, na terceira parte.

## 5. Exemplo Resolvido Passo a Passo

Um paralelogramo tem base de $12$ cm, lado inclinado de $9$ cm e altura relativa à base de $7$ cm. Qual é a sua área? E qual seria a área de um triângulo de mesma base e mesma altura?

Passo um: a área do paralelogramo é base vezes altura perpendicular, $S = 12 \cdot 7 = 84$ centímetros quadrados. O lado inclinado de $9$ cm não entra na conta; ele só serviria se a base escolhida fosse ele, com a altura correspondente a ele. Usar $12 \cdot 9 = 108$ seria tratar o paralelogramo como retângulo, o erro clássico desta etapa.

Passo dois: o triângulo de mesma base e mesma altura tem metade da área do paralelogramo, $S = \dfrac{12 \cdot 7}{2} = 42$ centímetros quadrados, qualquer que seja a posição do vértice oposto ao longo da reta paralela à base. É a mesma conta que resolve triângulos tortos dentro de retângulos: base e altura mandam, a forma obedece.

## Pontos-chave

- Área mede superfície em unidades quadradas; recortar e rearranjar sem sobrepor conserva a área.
- Quadrado: $S = \ell^2$; retângulo e paralelogramo: $S = b \cdot h$, com $h$ perpendicular à base.
- Triângulo: $S = \dfrac{b \cdot h}{2}$; qualquer lado pode ser base, com a altura correspondente.
- Mesma base e mesma altura implicam mesma área, mesmo com formas diferentes e vértice deslizando na paralela.
- Converter área divide pelo quadrado do fator: $1$ metro quadrado tem $10000$ centímetros quadrados.

## Fontes

- DOLCE, Osvaldo; POMPEO, José Nicolau. Fundamentos de Matemática Elementar, volume 9: Geometria Plana. São Paulo: Atual.
- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- LIMA, Elon Lages; CARVALHO, Paulo Cezar Pinto; WAGNER, Eduardo; MORGADO, Augusto César. A Matemática do Ensino Médio, volume 2. Rio de Janeiro: SBM.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
