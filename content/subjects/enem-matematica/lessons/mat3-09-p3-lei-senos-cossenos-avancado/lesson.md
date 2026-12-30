# 9.3 - Lei dos Senos e Cossenos (Avançado)

## 1. Intuição e Cenário Real

Resolver um triângulo significa determinar todos os seus lados e ângulos a partir de alguns dados. Com as leis dos senos e dos cossenos, três dados adequados bastam, mas nem toda combinação de três dados funciona do mesmo jeito: algumas determinam um único triângulo, outras admitem dois triângulos diferentes, e outras ainda não determinam triângulo nenhum. Entender esse mapa é o que transforma fórmulas soltas em método.

O caso delicado é o de dois lados e um ângulo oposto a um deles, conhecido como **caso ambíguo**: os mesmos dados podem gerar dois triângulos válidos, um com ângulo agudo e outro com o suplementar obtuso. É a tradução geométrica do fato de ângulos suplementares terem o mesmo seno. Questões bem construídas exploram exatamente essa bifurcação, e quem ignora o segundo triângulo perde a questão mesmo com a conta certa.

![Triângulo qualquer com dois lados e o ângulo entre eles destacados para o cálculo da área](images/lei-senos-cossenos.svg)

Nesta parte, montamos o quadro de decisão entre as leis conforme os dados, tratamos o caso ambíguo com critério geométrico, deduzimos a área do triângulo por dois lados e o ângulo entre eles, $S = \dfrac{1}{2}bc\operatorname{sen}\hat{A}$, e aplicamos tudo a distâncias e navegação, o terreno clássico dessas leis no ENEM.

## 2. Fundamentos Básicos

O quadro de decisão resume as configurações possíveis. Com dois ângulos e um lado, o terceiro ângulo sai da soma e a lei dos senos resolve o resto. Com dois lados e o ângulo entre eles, a lei dos cossenos acha o terceiro lado e depois os ângulos, preferindo o cosseno para não cair no suplementar. Com os três lados, a lei dos cossenos entrega os ângulos um a um, começando pelo maior. Com dois lados e um ângulo oposto a um deles, estamos no caso ambíguo, que pede análise própria antes de qualquer conclusão.

No caso ambíguo, conhecidos o ângulo $\hat{A}$, o lado oposto $a$ e outro lado $b$, a lei dos senos fornece $\operatorname{sen}\hat{B} = \dfrac{b \operatorname{sen}\hat{A}}{a}$. Se esse valor passa de $1$, não existe triângulo com os dados dados. Se vale exatamente $1$, o ângulo $\hat{B}$ é reto e o triângulo é único. Se é menor que $1$, há dois candidatos para $\hat{B}$, um agudo e o seu suplementar obtuso, e cada um precisa ser testado contra a soma dos ângulos: só sobrevivem os que, somados a $\hat{A}$, ficam abaixo de $180^\circ$.

Geometricamente, a ambiguidade se enxerga assim: fixados o ângulo $\hat{A}$ e o lado $b$ sobre um dos lados do ângulo, o lado $a$ funciona como um compasso de abertura fixa centrado na extremidade de $b$, e esse arco pode cortar a outra semirreta em dois pontos, em um só, tangenciando, ou em nenhum. A altura $b\operatorname{sen}\hat{A}$ é a menor distância possível: se $a$ é menor que ela, o arco não alcança; se $a$ iguala a altura, há tangência e um único triângulo retângulo; se $a$ está entre a altura e $b$, há dois cortes e dois triângulos; se $a$ é maior ou igual a $b$, só um corte cai na semirreta certa e o triângulo é único.

A fórmula da área fecha o pacote. Tomando $c$ como base, a altura relativa a ela é $b\operatorname{sen}\hat{A}$, pois no triângulo retângulo formado pela altura, o lado $b$ é a hipotenusa e o ângulo em $A$ tem seno igual a altura sobre $b$. Logo, a área é metade do produto da base pela altura:

$$S = \frac{1}{2} \cdot b \cdot c \cdot \operatorname{sen}\hat{A}.$$

Em palavras: a área é metade do produto de dois lados pelo seno do ângulo entre eles. Ela dispensa conhecer a altura e funciona para qualquer triângulo, inclusive obtusângulo, pois o seno do ângulo obtuso é o seno do suplementar. Combinada com a lei dos senos, ela também gera a forma $S = \dfrac{abc}{4R}$, ligando área, lados e raio circunscrito, útil quando os três lados e o raio aparecem juntos.

## 3. Aprofundamento Técnico e Mecanismos

Um exemplo de caso ambíguo fixa o procedimento. Dados $\hat{A} = 30^\circ$, $a = 5$ e $b = 8$, a lei dos senos dá $\operatorname{sen}\hat{B} = \dfrac{8 \cdot 1/2}{5} = \dfrac{4}{5} = 0{,}8$. O ângulo agudo com esse seno é aproximadamente $53^\circ$, e o suplementar é aproximadamente $127^\circ$. Ambos, somados aos $30^\circ$ de $\hat{A}$, ficam abaixo de $180^\circ$, logo existem dois triângulos válidos com os mesmos dados, um com $\hat{B}$ agudo e outro com $\hat{B}$ obtuso, e lados $c$ bem diferentes. Se a questão não trouxer informação adicional, a resposta honesta reconhece as duas possibilidades.

Já com $\hat{A} = 30^\circ$, $a = 8$ e $b = 5$, temos $\operatorname{sen}\hat{B} = \dfrac{5 \cdot 1/2}{8} = \dfrac{5}{16}$, com candidatos aproximados de $18^\circ$ e $162^\circ$. O suplementar, somado a $30^\circ$, passaria de $180^\circ$ e é descartado: o triângulo é único, como o critério geométrico previa, pois o lado oposto ao ângulo dado é o maior dos dois lados conhecidos. A regra prática é: lado oposto maior ou igual ao outro lado conhecido garante unicidade.

Na navegação e na topografia, o procedimento completo costuma ser: medir uma base conhecida e dois ângulos de visada, completar o terceiro ângulo e aplicar a lei dos senos para obter as distâncias inacessíveis. Quando os dados são dois rumos e as distâncias percorridas, o ângulo interno entre os trajetos entra na lei dos cossenos para fechar a distância entre os pontos finais. Reconhecer qual dessas duas histórias o enunciado conta é decidir a lei antes de abrir a conta.

A área por dois lados e ângulo incluído resolve terrenos triangulares medidos por dois lados e o ângulo da esquina, sem precisar da altura nem do terceiro lado. Se o ângulo é reto, o seno vale $1$ e a fórmula devolve metade do produto dos catetos, como devia. Se o ângulo é de $30^\circ$, a área é um quarto do produto dos lados. E se só conhecemos os três lados, a fórmula de Herão, que veremos nas áreas de polígonos, assume o papel, pois não há ângulo conhecido para o seno.

## 4. Como o ENEM Cobra e Pegadinhas

As questões avançadas misturam as duas leis numa mesma história: acha-se um lado pela lei dos cossenos, depois um ângulo pela lei dos senos, ou calcula-se a área do terreno com o seno do ângulo entre os lados medidos. O enunciado raramente nomeia as leis; ele descreve medições e pede uma distância ou uma área. O mapa de dados, quantos lados, quantos ângulos e onde eles estão, é o que indica o caminho.

As pegadinhas específicas desta etapa são: aceitar um único triângulo no caso ambíguo sem testar o suplementar; usar a lei dos senos para achar ângulo quando a lei dos cossenos daria a resposta sem ambiguidade; aplicar a fórmula da área com um ângulo que não é o formado pelos dois lados do produto; e esquecer o fator um meio na área, entregando o dobro do valor correto, que costuma estar entre as alternativas.

Também aparece a confusão entre ângulo de rumo e ângulo interno: dois trajetos com rumos que diferem de $60^\circ$ podem formar ângulo interno de $120^\circ$ no triângulo das posições, conforme o desenho. E há o erro de somar ângulos de visada sem completar o terceiro ângulo do triângulo antes de montar a lei dos senos. Desenhar, rotular pares e só então substituir continua sendo o antídoto universal.

## 5. Exemplo Resolvido Passo a Passo

Um terreno triangular tem dois lados medindo $40$ m e $30$ m, formando um ângulo de $60^\circ$ entre eles. Determine o terceiro lado do terreno e a sua área, usando $\sqrt{3} \approx 1{,}7$.

Passo um: dois lados e o ângulo entre eles pedem a lei dos cossenos para o lado oposto. Assim, $a^2 = 40^2 + 30^2 - 2 \cdot 40 \cdot 30 \cdot \cos60^\circ = 1600 + 900 - 2400 \cdot \dfrac{1}{2} = 2500 - 1200 = 1300$, logo $a = 10\sqrt{13}$ m, aproximadamente $36$ m, entre a diferença e a soma dos lados, como a desigualdade triangular exige.

Passo dois: a área sai direto dos dois lados e do ângulo entre eles, sem usar o lado calculado: $S = \dfrac{1}{2} \cdot 40 \cdot 30 \cdot \operatorname{sen}60^\circ = 600 \cdot \dfrac{\sqrt{3}}{2} = 300\sqrt{3}$ metros quadrados, aproximadamente $510$ metros quadrados. Repare na economia: a mesma configuração de dados alimenta as duas fórmulas, uma com o cosseno para o lado e outra com o seno para a área.

## Pontos-chave

- Dois ângulos e um lado pedem lei dos senos; dois lados e ângulo entre eles, ou três lados, pedem lei dos cossenos.
- Caso ambíguo: dois lados e ângulo oposto a um deles podem gerar dois triângulos, um ou nenhum, conforme o seno calculado.
- Teste sempre o suplementar do ângulo achado pelo seno contra a soma de $180^\circ$ antes de concluir.
- Área por dois lados e ângulo incluído: $S = \dfrac{1}{2}bc\operatorname{sen}\hat{A}$, com o ângulo formado pelos lados do produto.
- Para achar ângulo a partir de lados, prefira o cosseno, que não tem ambiguidade de suplementar.

## Fontes

- DOLCE, Osvaldo; POMPEO, José Nicolau. Fundamentos de Matemática Elementar, volume 9: Geometria Plana. São Paulo: Atual.
- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- LIMA, Elon Lages; CARVALHO, Paulo Cezar Pinto; WAGNER, Eduardo; MORGADO, Augusto César. A Matemática do Ensino Médio, volume 2. Rio de Janeiro: SBM.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
