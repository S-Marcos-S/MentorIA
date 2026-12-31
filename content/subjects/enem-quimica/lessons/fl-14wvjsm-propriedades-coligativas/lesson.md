# 13 - Propriedades Coligativas

## 1. Intuição e Cenário Real

Em países de inverno rigoroso, equipes espalham sal sobre estradas cobertas de gelo para derretê-lo e reduzir acidentes. Em oficinas, um líquido anticongelante é misturado à água do radiador para que o motor não congele em noites frias nem ferva com facilidade em dias quentes. Na cozinha, uma salada temperada com sal murcha em poucos minutos, liberando água das folhas. Em hospitais, o soro fisiológico precisa ter concentração muito bem controlada para não danificar as células do paciente. E, em regiões áridas próximas ao mar, usinas transformam água salgada em água potável empurrando-a contra membranas especiais.

Situações tão diferentes têm uma explicação comum: as **propriedades coligativas**. São alterações que um **soluto não volátil** dissolvido provoca em certas propriedades físicas do **solvente**, como a pressão de vapor, a temperatura de ebulição, a temperatura de congelamento e a tendência de o solvente atravessar uma membrana. O ponto mais importante, e o que o ENEM mais cobra, é que a intensidade dessas alterações depende da **quantidade de partículas dissolvidas**, e não da identidade química dessas partículas. Um mol de moléculas de açúcar e um mol de moléculas de ureia, dissolvidos na mesma quantidade de água, produzem efeitos coligativos praticamente iguais, embora sejam substâncias bem diferentes.

Essa ideia parece estranha no início, porque em quase toda a Química a natureza da substância importa. Aqui, porém, o que conta é o número de partículas presentes no meio. É como uma multidão ocupando uma sala: para saber o quanto a circulação fica difícil, importa quantas pessoas há, e não quem elas são. Guarde essa imagem, porque ela explica os quatro efeitos que estudaremos: **tonoscopia**, **ebulioscopia**, **crioscopia** e **osmose**.

## 2. Fundamentos Básicos

Uma **solução** é uma mistura homogênea formada por **solvente**, a substância em maior quantidade, e **soluto**, a substância dissolvida. Para os efeitos coligativos clássicos, o soluto deve ser **não volátil**, isto é, não deve evaporar com facilidade, como o sal de cozinha, o açúcar e o etilenoglicol. Se o soluto evaporasse junto com o solvente, a análise ficaria mais complexa.

A **pressão máxima de vapor** de um líquido é a pressão exercida pelo seu vapor quando ele está em **equilíbrio com a fase líquida**, em recipiente fechado e temperatura constante. Nesse equilíbrio, moléculas escapam do líquido para o vapor na mesma velocidade em que moléculas do vapor retornam ao líquido. Quanto maior a temperatura, maior a pressão máxima de vapor, porque as moléculas têm mais energia para escapar.

Um líquido entra em **ebulição** quando a sua pressão máxima de vapor se iguala à **pressão externa**, geralmente a pressão atmosférica. É por isso que, em grandes altitudes, onde a pressão atmosférica é menor, a água ferve abaixo de $100\ ^\circ\mathrm{C}$: ela precisa de menos energia para igualar uma pressão externa menor. Ao contrário, em uma panela de pressão, a pressão externa maior eleva a temperatura de ebulição e o alimento cozinha mais rápido.

Com esses conceitos, os quatro efeitos ficam claros. A **tonoscopia** é o **abaixamento da pressão máxima de vapor** do solvente causado pelo soluto não volátil. A **ebulioscopia** é a **elevação da temperatura de ebulição** da solução em relação ao solvente puro. A **crioscopia** é o **abaixamento da temperatura de congelamento** (ou de fusão) da solução. E a **osmose** é a passagem do solvente, através de uma **membrana semipermeável**, do meio menos concentrado para o meio mais concentrado; a **pressão osmótica** é a pressão que seria necessário aplicar para impedir essa passagem.

Repare no padrão: quanto maior a concentração de partículas dissolvidas, **menor** a pressão de vapor, **maior** a temperatura de ebulição, **menor** a temperatura de congelamento e **maior** a pressão osmótica. Esse padrão resolve grande parte das questões qualitativas da prova.

[[interactive:int-1]]

## 3. Aprofundamento Técnico e Mecanismos

Por que as partículas dissolvidas causam esses efeitos? Na superfície do líquido puro, todas as posições são ocupadas por moléculas do solvente, que podem escapar para o vapor. Ao dissolver um soluto não volátil, parte da superfície passa a ser ocupada por partículas que não evaporam, e as moléculas do solvente ainda são atraídas por elas. Com menos moléculas escapando, o equilíbrio com o vapor é atingido a uma pressão menor: é a tonoscopia. A **lei de Raoult** quantifica esse efeito para soluções diluídas ideais:

$$P = X_{\text{solvente}} \cdot P^0$$

em que $P$ é a pressão de vapor da solução, $P^0$ é a pressão de vapor do solvente puro e $X_{\text{solvente}}$ é a **fração molar** do solvente, sempre menor que 1 quando há soluto. Logo, $P$ é menor que $P^0$, e o abaixamento relativo é proporcional à fração molar do soluto.

Como a pressão de vapor diminuiu, a solução precisa ser aquecida um pouco mais para que essa pressão volte a igualar a pressão externa. Daí a ebulioscopia. De modo análogo, no congelamento, as partículas dissolvidas dificultam a organização das moléculas do solvente no cristal sólido, de modo que é preciso resfriar mais para solidificar: é a crioscopia. Para soluções diluídas, as variações de temperatura são proporcionais à **molalidade**, concentração expressa em mol de soluto por quilograma de solvente:

$$\Delta T_e = K_e \cdot W \cdot i \qquad \Delta T_c = K_c \cdot W \cdot i$$

em que $\Delta T_e$ é a elevação da temperatura de ebulição, $\Delta T_c$ é o abaixamento da temperatura de congelamento, $K_e$ e $K_c$ são constantes próprias de cada solvente, $W$ é a molalidade e $i$ é o **fator de van't Hoff**, que corrige a contagem de partículas.

![Diagrama dos quatro efeitos coligativos: pressão de vapor menor, ebulição mais alta, congelamento mais baixo e osmose através de membrana](images/efeitos-coligativos.svg)

O fator de van't Hoff merece atenção especial. Solutos moleculares, como glicose e sacarose, dissolvem-se sem se fragmentar: cada molécula conta como uma partícula, e $i = 1$. Já compostos iônicos se dissociam: o cloreto de sódio, $\mathrm{NaCl}$, gera dois íons, $\mathrm{Na^+}$ e $\mathrm{Cl^-}$, de modo que, idealmente, $i = 2$; o cloreto de cálcio, $\mathrm{CaCl_2}$, gera três íons, e $i = 3$. Assim, soluções de mesma concentração molar podem ter efeitos bem diferentes: o que importa é a concentração de partículas efetivamente presentes, dada pelo produto da concentração pelo fator $i$.

Na osmose, uma **membrana semipermeável** permite a passagem do solvente, mas bloqueia as partículas do soluto. O solvente flui espontaneamente do meio menos concentrado para o mais concentrado, diluindo-o. A pressão osmótica $\pi$ de uma solução diluída é calculada por:

$$\pi = M \cdot R \cdot T \cdot i$$

em que $M$ é a concentração em mol por litro, $R$ é a constante universal dos gases, $T$ é a temperatura absoluta, em kelvin, e $i$ é o fator de van't Hoff. Se aplicarmos sobre a solução concentrada uma pressão maior que a pressão osmótica, o fluxo se inverte e o solvente sai da solução: é a **osmose reversa**, base da dessalinização da água do mar.

As aplicações decorrem diretamente dos mecanismos. O sal espalhado no gelo forma uma solução cuja temperatura de congelamento é menor que a do ambiente, e o gelo derrete: crioscopia. O anticongelante do radiador, geralmente etilenoglicol, abaixa o ponto de congelamento e eleva o de ebulição da água: crioscopia e ebulioscopia ao mesmo tempo. O soro fisiológico é uma solução de cloreto de sódio a $0{,}9\%$ em massa, **isotônica** em relação ao sangue, ou seja, com a mesma pressão osmótica, para que as células não ganhem nem percam água. Se o soro fosse muito concentrado, **hipertônico**, as células perderiam água e murchariam; se fosse muito diluído, **hipotônico**, absorveriam água e poderiam se romper.

[[interactive:int-2]]

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM costuma apresentar os efeitos coligativos em contextos do cotidiano: sal no gelo, anticongelante, conserva de alimentos por salga ou açúcar, murchar de saladas, soro hospitalar, dessalinização e até o comportamento de células em meios diferentes. A pergunta típica pede a explicação do fenômeno ou a comparação entre duas soluções. A estratégia é identificar qual efeito está em jogo e lembrar que tudo depende do número de partículas dissolvidas.

A primeira pegadinha é confundir os sentidos das variações. Concentração maior significa pressão de vapor menor, temperatura de ebulição maior e temperatura de congelamento menor. Alternativas que elevam também a temperatura de congelamento estão erradas, por mais simétricas que pareçam. A segunda pegadinha é ignorar o fator de van't Hoff: comparar soluções de mesma concentração molar sem considerar que sais se dissociam em dois, três ou mais íons. Quem conta partículas acerta; quem compara apenas a concentração escrita no rótulo erra.

A terceira pegadinha envolve a osmose: o solvente vai do meio menos concentrado para o mais concentrado, e não o contrário. Pense na salada: o sal fora das folhas cria um meio concentrado, e a água sai das células para esse meio. A quarta pegadinha é misturar efeito coligativo com pressão atmosférica: ferver em altitude menor é consequência da pressão externa menor, e não de soluto dissolvido. Os dois fatores podem aparecer juntos, mas têm causas distintas. Por fim, desconfie de alternativas que atribuam o efeito à natureza química específica do soluto, como se apenas o sal pudesse derreter gelo: qualquer soluto não volátil em quantidade suficiente de partículas produz efeito semelhante, embora custo e impacto ambiental variem.

## 5. Exemplo Resolvido Passo a Passo

Considere três soluções aquosas preparadas para um experimento de crioscopia, todas com concentração de $0{,}10\ \mathrm{mol/L}$: solução A, de glicose; solução B, de cloreto de sódio; solução C, de cloreto de cálcio. Qual delas apresenta a menor temperatura de congelamento?

Primeiro passo: identificar o efeito. Temperatura de congelamento menor significa maior abaixamento crioscópico, que cresce com a concentração de partículas. Segundo passo: contar as partículas de cada soluto. A glicose é molecular, não se dissocia, e seu fator de van't Hoff é $i = 1$; a concentração de partículas é $0{,}10 \cdot 1 = 0{,}10\ \mathrm{mol/L}$. O cloreto de sódio se dissocia em dois íons, $i = 2$, e a concentração de partículas é $0{,}10 \cdot 2 = 0{,}20\ \mathrm{mol/L}$. O cloreto de cálcio se dissocia em três íons, um $\mathrm{Ca^{2+}}$ e dois $\mathrm{Cl^-}$, com $i = 3$, e a concentração de partículas é $0{,}10 \cdot 3 = 0{,}30\ \mathrm{mol/L}$.

Terceiro passo: concluir. A solução C, com mais partículas por litro, apresenta o maior efeito crioscópico e, portanto, a menor temperatura de congelamento. Pelo mesmo raciocínio, ela também teria a menor pressão de vapor, a maior temperatura de ebulição e a maior pressão osmótica das três. Observe que as três soluções tinham a mesma concentração molar inicial: a diferença veio apenas da dissociação, exatamente o ponto que a prova gosta de testar.

[[interactive:int-3]]

## Pontos-chave

- As propriedades coligativas dependem da quantidade de partículas dissolvidas, e não da natureza do soluto não volátil.
- Tonoscopia: a pressão máxima de vapor diminui; ebulioscopia: a temperatura de ebulição aumenta; crioscopia: a temperatura de congelamento diminui.
- Na osmose, o solvente atravessa a membrana semipermeável do meio menos concentrado para o mais concentrado; a pressão osmótica cresce com a concentração de partículas.
- O fator de van't Hoff corrige a contagem: solutos moleculares têm $i = 1$; sais que geram dois ou três íons têm, idealmente, $i = 2$ ou $i = 3$.
- Sal no gelo, anticongelante, soro isotônico e dessalinização por osmose reversa são aplicações diretas desses efeitos.

## Fontes

- ATKINS, Peter; JONES, Loretta. Princípios de Química: questionando a vida moderna e o meio ambiente. Porto Alegre: Bookman.
- BROWN, Theodore L.; LEMAY, H. Eugene; BURSTEN, Bruce E.; BURDGE, Julia R. Química: a ciência central. São Paulo: Pearson Prentice Hall.
- FELTRE, Ricardo. Química: físico-química. São Paulo: Moderna.
- USBERCO, João; SALVADOR, Edgard. Química. São Paulo: Saraiva.
- INEP. Matriz de Referência do ENEM: Ciências da Natureza e suas Tecnologias. Brasília: Ministério da Educação.
