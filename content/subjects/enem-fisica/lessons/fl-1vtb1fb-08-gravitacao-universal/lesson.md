# 05 - Gravitação Universal

## 1. Intuição e Cenário Real

Uma maçã cai em direção ao solo. A Lua, porém, não cai sobre a Terra, embora também seja atraída por ela. Os planetas giram em torno do Sol sem trilhos, cordas ou motores, e satélites de comunicação parecem parados sobre o equador. Todos esses movimentos obedecem à mesma física: a **gravitação universal**.

A ideia central é simples: qualquer corpo com massa atrai qualquer outro corpo com massa. A atração entre duas pessoas é imperceptível, mas entre a Terra e uma maçã ela aparece como o peso, entre a Terra e a Lua curva a trajetória lunar e, entre o Sol e os planetas, organiza o Sistema Solar.

Orbitar não significa escapar da gravidade. Um satélite está em **queda livre permanente**: a gravidade o puxa para o centro da Terra, mas sua velocidade tangencial é tão grande que, enquanto cai, ele avança e a superfície se curva para longe, fechando a trajetória. Astronautas flutuam porque eles e a estação caem juntos, sem força normal do piso. A gravidade lá em cima não é zero; é apenas um pouco menor que na superfície.

Historicamente, modelos antigos colocavam a Terra no centro do universo. Copérnico propôs o Sol próximo do centro. Kepler, com as observações de Tycho Brahe, descobriu que as órbitas são elipses e formulou três leis que descrevem **como** os planetas se movem. Newton explicou **por que**: uma única força de atração, proporcional às massas e inversamente proporcional ao quadrado da distância, produz as trajetórias de Kepler.

## 2. Fundamentos Básicos

A **primeira lei de Kepler**, ou lei das órbitas, afirma que cada planeta descreve uma **elipse** em torno do Sol, e o Sol ocupa um dos **focos** da elipse. Elipse é a curva em que a soma das distâncias a dois pontos fixos, os focos, é constante. O ponto da órbita mais próximo do Sol chama-se **periélio**; o mais afastado, **afélio**. A metade do eixo maior da elipse é o **semieixo maior**, representado por $a$, e funciona como a distância média do planeta ao Sol. Para a maioria dos planetas, a elipse é quase um círculo, mas cometas podem ter órbitas muito alongadas.

A **segunda lei de Kepler**, ou lei das áreas, afirma que o segmento que liga o planeta ao Sol varre **áreas iguais em intervalos de tempo iguais**. Logo, o planeta se move mais rápido perto do Sol e mais devagar longe dele: velocidade máxima no periélio, mínima no afélio. A área varrida por unidade de tempo, a **velocidade areolar**, é constante. Essa lei expressa a conservação do momento angular.

A **terceira lei de Kepler**, ou lei dos períodos, relaciona o **período** $T$ de revolução, isto é, o tempo de uma volta completa, com o semieixo maior $a$ da órbita. Para todos os corpos que orbitam o mesmo astro central, vale:

$$\frac{T^{2}}{a^{3}} = \text{constante}$$

Quanto maior a órbita, maior o período: se o semieixo maior quadruplica, o período fica oito vezes maior, pois $T$ cresce com $a^{3/2}$. Mercúrio completa uma volta em oitenta e oito dias, a Terra em um ano e Netuno em cerca de cento e sessenta e cinco anos.

A **lei da gravitação universal de Newton** quantifica a força entre dois corpos de massas $M$ e $m$, com centros separados pela distância $d$:

$$F = G \cdot \frac{M \cdot m}{d^{2}}$$

Nessa expressão, $G$ é a **constante da gravitação universal**, $G \approx 6{,}67 \cdot 10^{-11}\ \text{N} \cdot \text{m}^{2}/\text{kg}^{2}$. A força é sempre de atração, age ao longo da linha que une os centros e forma um par de ação e reação: a Terra atrai a Lua com a mesma intensidade com que a Lua atrai a Terra. A aceleração de cada corpo, porém, depende da sua massa.

O ponto mais cobrado em prova é a dependência com a distância: a força é **inversamente proporcional ao quadrado da distância**. Dobrar a distância reduz a força a um quarto. Triplicar, a um nono. Reduzir a distância à metade multiplica a força por quatro. Já as massas entram de forma direta: dobrar uma das massas dobra a força; dobrar as duas, quadruplica.

[[interactive:int-1]]

## 3. Aprofundamento Técnico e Mecanismos

O **campo gravitacional** em um ponto é a força gravitacional por unidade de massa colocada naquele ponto. Para um astro de massa $M$, a uma distância $r$ do seu centro, o módulo do campo é:

$$g = G \cdot \frac{M}{r^{2}}$$

Perto da superfície da Terra, esse campo é a aceleração da gravidade, cerca de $9{,}8\ \text{m/s}^{2}$, e o peso de um corpo de massa $m$ é $P = m \cdot g$. O campo não depende da massa do corpo de prova: uma pedra e uma pena, no vácuo, caem com a mesma aceleração. Com a altitude, o campo diminui com o quadrado da distância ao centro: a uma altitude igual ao raio terrestre, isto é, a $2R$ do centro, vale um quarto do valor na superfície.

Se $R$ é o raio do planeta e $g_{0}$ o campo na superfície, então $g_{0} = G \cdot M/R^{2}$, ou seja, $G \cdot M = g_{0} \cdot R^{2}$. Essa igualdade permite comparar a gravidade de planetas diferentes sem conhecer $G$: basta comparar massa e raio. Um planeta com o dobro da massa e o dobro do raio da Terra tem campo superficial igual à metade do terrestre.

Em uma **órbita circular**, a força gravitacional faz o papel de **força centrípeta**, aquela que curva a trajetória em direção ao centro. Igualando as duas expressões para um satélite de massa $m$ em órbita de raio $r$ em torno de um astro de massa $M$:

$$G \cdot \frac{M \cdot m}{r^{2}} = m \cdot \frac{v^{2}}{r} \quad \Longrightarrow \quad v = \sqrt{G \cdot \frac{M}{r}}$$

A massa do satélite cancela: a **velocidade orbital** depende apenas da massa do astro central e do raio da órbita, nunca da massa de quem orbita. Satélites mais baixos são mais rápidos; um satélite rasante à superfície terrestre precisaria de cerca de $7{,}9\ \text{km/s}$, enquanto a Lua, distante, move-se a cerca de $1\ \text{km/s}$.

Do período $T = 2\pi r/v$, combinando com a velocidade orbital, surge a forma newtoniana da terceira lei de Kepler:

$$T^{2} = \frac{4\pi^{2}}{G \cdot M} \cdot r^{3}$$

Agora a constante de Kepler ganha significado físico: ela depende da massa do astro central. É assim que astrônomos pesam planetas e estrelas, medindo período e raio de uma órbita. Satélites em órbitas de mesmo raio têm o mesmo período, qualquer que seja sua massa.

Um caso especial é o **satélite geoestacionário**: órbita circular no plano do equador, no mesmo sentido da rotação da Terra e com período de um dia. Ele permanece sobre o mesmo ponto da superfície, servindo a comunicações e à meteorologia, a uma altitude aproximada de trinta e seis mil quilômetros. Não existe geoestacionário sobre os polos nem em altitude qualquer: o período fixa o raio.

Por fim, a **velocidade de escape** é a mínima para deixar definitivamente a atração de um astro, sem motores. Para a Terra, vale cerca de $11{,}2\ \text{km/s}$ a partir da superfície, igual a $\sqrt{2}$ vezes a velocidade orbital rasante. Abaixo dela, o corpo permanece ligado; acima, não retorna.

![Órbita elíptica com o Sol em um foco, periélio, afélio e áreas iguais varridas em tempos iguais](images/gravitacao-universal.svg)

[[interactive:int-2]]

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM cobra gravitação em contextos de satélites, estações espaciais, marés e comparações entre astros, raramente com contas longas envolvendo $G$: prefere **razões e proporções**. Se a distância dobra, a força cai a um quarto; se o raio da órbita quadruplica, o período multiplica por oito e a velocidade orbital cai à metade.

A pegadinha mais comum é confundir **distância ao centro** com **altitude**. Nas fórmulas, $r$ é sempre a distância ao centro do astro. Um satélite a uma altitude igual ao raio terrestre está a $2R$ do centro, e não a $R$. Outra confusão frequente é achar que astronautas flutuam porque não há gravidade na estação espacial. Há gravidade, e bem intensa; a flutuação vem da queda livre conjunta. Também aparece a ideia de que um satélite mais pesado orbita mais rápido ou mais devagar: a massa do satélite não entra na velocidade orbital nem no período.

Nas leis de Kepler, cuidado com três trocas clássicas. O Sol ocupa um foco da elipse, e não o centro. A velocidade do planeta não é constante, embora a velocidade areolar seja. Na terceira lei, relaciona-se o quadrado do período com o cubo do semieixo maior; inverter os expoentes é o erro preferido dos distratores. E a constante só é a mesma para corpos que orbitam o mesmo astro central.

Nas questões de campo, o ENEM compara planetas de massas e raios diferentes e pergunta o peso de um astronauta em outro astro: a massa não muda, o campo local e o peso, sim. Também surgem as marés: a Lua atrai mais a água do lado voltado para ela do que o centro da Terra, e esse gradiente, somado à contribuição do Sol, produz as duas marés altas diárias.

[[interactive:int-3]]

## 5. Exemplo Resolvido Passo a Passo

Um planeta hipotético orbita o Sol com semieixo maior igual a quatro vezes o da Terra. Sabendo que o período terrestre é de um ano, determine o período desse planeta e compare sua velocidade orbital média com a da Terra, supondo órbitas circulares.

Primeiro passo: aplicar a terceira lei de Kepler, válida porque os dois planetas orbitam o mesmo astro central, o Sol. Escrevemos a razão entre os períodos:

$$\left(\frac{T_{p}}{T_{T}}\right)^{2} = \left(\frac{a_{p}}{a_{T}}\right)^{3} = 4^{3} = 64$$

Segundo passo: extrair a raiz quadrada. Como $8^{2} = 64$, obtemos $T_{p}/T_{T} = 8$. Logo, o período do planeta é de **oito anos**. Repare que não foi preciso conhecer massa alguma, nem o valor de $G$: a proporção resolve.

Terceiro passo: comparar as velocidades. Como $v = \sqrt{G \cdot M/r}$, a velocidade é inversamente proporcional à raiz quadrada do raio; raio quadruplicado, velocidade pela metade: $v_{p} = v_{T}/2$. Mais lento e com caminho quatro vezes mais longo, o planeta leva oito vezes mais tempo: proporções sem calculadora, o estilo do ENEM.

## Pontos-chave

- Kepler descreve o movimento: órbitas elípticas com o Sol em um foco, áreas iguais em tempos iguais e $T^{2}$ proporcional a $a^{3}$ para o mesmo astro central.
- Newton explica a causa: $F = G \cdot M \cdot m/d^{2}$, atração mútua, inversamente proporcional ao quadrado da distância entre os centros.
- O campo gravitacional é $g = G \cdot M/r^{2}$ e não depende da massa do corpo de prova; na superfície, $G \cdot M = g_{0} \cdot R^{2}$.
- Em órbita circular, $v = \sqrt{G \cdot M/r}$: a velocidade depende do astro central e do raio, nunca da massa do satélite, e diminui com a altitude.
- Orbitar é cair continuamente; astronautas flutuam por queda livre conjunta, e o geoestacionário exige período de um dia no plano do equador.

## Fontes

- HALLIDAY, David; RESNICK, Robert; WALKER, Jearl. **Fundamentos de Física**, volume 2: gravitação, ondas e termodinâmica. Rio de Janeiro: LTC.
- YOUNG, Hugh D.; FREEDMAN, Roger A. **Física II**: termodinâmica e ondas. São Paulo: Addison Wesley.
- BRASIL. Ministério da Educação. **Base Nacional Comum Curricular**. Brasília: MEC, 2018.
- INEP. **Matriz de Referência do ENEM**: Ciências da Natureza e suas Tecnologias. Brasília: INEP.
