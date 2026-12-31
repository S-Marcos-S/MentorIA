# 19.2 - Esferas (Aprofundamento)

## 1. Intuição e Cenário Real

Cortar uma laranja fora do meio produz um círculo menor que o círculo máximo, e a tampinha retirada é uma **calota esférica**. O mesmo corte aparece em tigelas, cúpulas de observatório, lentes e no nível de líquido dentro de um tanque esférico. Entender como o tamanho do círculo do corte depende da distância ao centro é a chave de todos esses objetos, e a relação é um triângulo retângulo escondido.

Nesta parte, a esfera é cortada, fatiada e encaixada. Planos fora do centro geram seções circulares menores e calotas; dois semiplanos pelo eixo geram fusos e cunhas, como fatias de laranja; e os encaixes com cubo, cilindro e cone ganham razões clássicas. O fio condutor é sempre a seção pelo centro, onde a esfera vira círculo e o problema espacial vira geometria plana com Pitágoras.

Também entram as razões de escala entre esferas: todas as esferas são semelhantes, então área escala com o quadrado e volume com o cubo da razão dos raios, sem exceção. Comparar planetas, bolas e gotas vira exercício de expoentes. Quem domina corte, calota e escala resolve a maioria das questões intermediárias de esfera sem decorar nada além de duas fórmulas novas, a da calota e a da seção.

![Diagrama de esfera cortada por plano gerando calota esférica](images/esferas-aprofundamento.svg)

## 2. Fundamentos Básicos

Um plano a uma distância $d$ do centro de uma esfera de raio $R$ corta a esfera num círculo de raio $r$ dado por Pitágoras: $r^{2}+d^{2}=R^{2}$. Quanto mais longe do centro, menor o círculo; no centro, $d=0$ e o círculo é máximo; na superfície, $d=R$ e o círculo degenera num ponto. O triângulo retângulo tem hipotenusa $R$, catetos $d$ e $r$, e aparece na seção pelo centro perpendicular ao plano de corte.

A **calota esférica** é a parte da esfera de um lado do plano de corte, com altura $h$ medida da base da calota até o topo da esfera. Sua área curva é $A=2\pi R h$, proporcional à altura e ao raio da esfera, resultado elegante de Arquimedes. Seu volume é $V=\dfrac{\pi h^{2}}{3}(3R-h)$. Quando $h=R$, a calota é um hemisfério e as fórmulas devolvem $2\pi R^{2}$ e $\dfrac{2}{3}\pi R^{3}$, conferência dos extremos.

O **fuso esférico** é a parte da superfície entre dois semiplanos que contêm um diâmetro, como a casca de uma fatia de laranja, com ângulo $\theta$ entre os semiplanos. Sua área é a fração $\dfrac{\theta}{360^{\circ}}$ da área total: $A=\dfrac{\theta}{90^{\circ}}\pi R^{2}$ com $\theta$ em graus. A **cunha esférica** é o sólido correspondente, a fatia completa, com volume na mesma fração do volume total da esfera.

Os encaixes clássicos se leem na meridiana. Esfera inscrita no cubo de aresta $a$: $R=\dfrac{a}{2}$. Esfera circunscrita ao cubo: $R=\dfrac{a\sqrt{3}}{2}$, metade da diagonal espacial. Esfera inscrita no cilindro equilátero: raios iguais e altura do cilindro igual ao diâmetro. Cone circunscrito à esfera: a esfera tangencia base e lateral, e a semelhança de triângulos na meridiana liga raio da esfera, raio da base e altura do cone.

## 3. Aprofundamento Técnico e Mecanismos

A altura da calota e a distância do plano ao centro se relacionam por $h=R-d$ para a calota menor, ou $h=R+d$ para a maior. Com isso, dado o raio do círculo de corte, acha-se $d$ por Pitágoras e depois $h$; dada a altura da calota, acha-se o raio do círculo por $r^{2}=h(2R-h)$. Essa última forma, produto da altura pelo restante do diâmetro, aparece em tigelas e cúpulas cujas medidas dadas são boca e profundidade.

O nível de líquido num tanque esférico é uma calota de cabeça para baixo: com o nível a uma altura $h$ do fundo, o volume guardado é o da calota de altura $h$. Na metade da altura, metade do volume, por simetria; fora dela, a fração não acompanha a altura, como no tanque cilíndrico deitado. Perto do fundo a esfera é estreita e o volume cresce devagar; perto do meio, cresce depressa com cada centímetro de nível.

Razões entre esferas são razões de escala puras: se os raios estão na razão $k$, as áreas estão na razão $k^{2}$ e os volumes na razão $k^{3}$. Uma bola com o dobro do raio de outra tem quatro vezes a superfície para pintar e oito vezes a capacidade. Fundir esferas conserva o volume total, mas não a área: a esfera única resultante tem menos superfície que as originais somadas, tema da próxima parte.

A latitude geográfica é uma aplicação direta da seção plana: o paralelo a uma latitude $\phi$ é um círculo de raio $R\cos\phi$, menor que o equador, e sua circunferência encurta na mesma proporção. Voos polares são mais curtos porque os círculos máximos, e não os paralelos, dão os caminhos mínimos sobre a esfera. A geometria da seção explica ao mesmo tempo o mapa, a rota do avião e o fuso horário.

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM, este nível aparece em tigelas, cúpulas, tanques esféricos com nível de líquido, fatias de laranja e comparações entre bolas e planetas. O enunciado dá a boca e a profundidade da tigela, ou a distância do corte ao centro, e espera o triângulo retângulo da seção. Desenhar a meridiana com centro, distância, raio da seção e altura da calota marcados resolve a tradução antes de qualquer fórmula ser escolhida.

As pegadinhas específicas são: usar o raio da esfera no lugar do raio da seção no círculo de corte; confundir altura da calota com distância do plano ao centro, que somam o raio; aplicar a fração do ângulo do fuso ao volume da cunha com ângulo trocado; e escalar área e volume com o mesmo expoente entre esferas. Cada armadilha troca uma medida do desenho por outra vizinha, e só o desenho marcado separa as duas.

Outra armadilha é a calota maior contra a menor: o mesmo plano de corte define duas calotas, uma de altura $R-d$ e outra de altura $R+d$, e o enunciado precisa dizer qual delas é a tigela ou o líquido. Se a altura dada passa do raio, a calota é maior que um hemisfério e o volume passa da metade da esfera. Conferir se a resposta está do lado certo da metade é um teste rápido e poderoso.

Vale o hábito de conferir a calota pelos extremos: altura zero, área e volume zero; altura igual ao raio, hemisfério; altura igual ao diâmetro, esfera completa, com área $4\pi R^{2}$ e volume $\dfrac{4}{3}\pi R^{3}$ devolvidos pelas fórmulas da calota. Se a fórmula decorada não passa nesses três testes, ela foi lembrada errada, e a meridiana desenhada ajuda a reconstruí-la com calma antes de seguir.

## 5. Exemplo Resolvido Passo a Passo

Uma esfera de raio $5\ \text{cm}$ é cortada por um plano a $3\ \text{cm}$ do centro. Calcule o raio do círculo de corte e a área e o volume da calota menor. Primeiro passo: o triângulo da seção dá $r^{2}+3^{2}=5^{2}$, logo $r^{2}=16$ e $r=4\ \text{cm}$. É o triângulo três, quatro, cinco dentro da esfera, com a distância ao centro como um cateto e o raio da seção como o outro.

Segundo passo: a altura da calota menor é $h=R-d=5-3=2\ \text{cm}$. A área curva da calota é $A=2\pi R h=2\pi\cdot 5\cdot 2=20\pi\ \text{cm}^{2}$. Terceiro passo: o volume é $V=\dfrac{\pi h^{2}}{3}(3R-h)=\dfrac{\pi\cdot 4}{3}(15-2)=\dfrac{52\pi}{3}\ \text{cm}^{3}$. A calota é bem menor que o hemisfério, cujo volume seria $\dfrac{250\pi}{3}$, e essa comparação confirma a ordem de grandeza.

O roteiro do corte fica assim: desenhar a meridiana, montar o triângulo com hipotenusa igual ao raio da esfera, achar raio da seção ou distância que falta, converter distância em altura da calota e só então aplicar área e volume da calota. Tigela, cúpula, lente e nível de tanque são esse mesmo desenho com roupas diferentes, e o triângulo três, quatro, cinco aparece disfarçado em metade deles.

## Pontos-chave

- Seção plana a distância $d$ do centro: círculo de raio $r$ com $r^{2}+d^{2}=R^{2}$.
- Calota de altura $h$: área curva $A=2\pi R h$ e volume $V=\dfrac{\pi h^{2}}{3}(3R-h)$.
- Altura da calota e distância ao centro somam o raio: $h=R-d$ na calota menor; $r^{2}=h(2R-h)$.
- Fuso e cunha de ângulo $\theta$: área e volume na fração $\dfrac{\theta}{360^{\circ}}$ dos totais.
- Esferas são semelhantes: áreas na razão $k^{2}$ e volumes na razão $k^{3}$ dos raios.

## Fontes

- DOLCE, Osvaldo; POMPEO, José Nicolau. Fundamentos de Matemática Elementar, volume 10: Geometria Espacial. São Paulo: Atual.
- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson et al. Fundamentos de Matemática Elementar, volume 10: Geometria Espacial. São Paulo: Atual.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
