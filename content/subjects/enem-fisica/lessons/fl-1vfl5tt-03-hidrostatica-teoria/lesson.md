# 06 - Hidrostática

## 1. Intuição e Cenário Real

Imagine mergulhar numa piscina e descer, aos poucos, até o fundo. Perto da superfície, quase nada muda. Alguns metros abaixo, porém, os ouvidos começam a incomodar, como se algo apertasse o tímpano de fora para dentro. Esse aperto é a assinatura da **pressão hidrostática**: quanto mais fundo você está, maior é a coluna de água acima do seu corpo e maior é a força com que ela empurra cada centímetro da sua pele. O que manda é a **profundidade**, não a largura da piscina.

Agora imagine o movimento contrário: segurar uma bola de praia debaixo da água e soltá-la. Ela dispara para cima, como se a água a expulsasse. Esse empurrão é o **empuxo**, que explica por que navios de aço flutuam e balões sobem. E o mecânico que levanta um carro com uma alavanca usa a **transmissão integral da pressão**, que multiplica forças numa prensa hidráulica.

A **hidrostática** é o ramo da Física que estuda os **fluidos em equilíbrio**, isto é, líquidos e gases em repouso, e as forças que eles exercem e sofrem. Três nomes organizam quase tudo o que o ENEM cobra sobre o tema: **Stevin**, que liga pressão e profundidade; **Pascal**, que trata da transmissão da pressão; e **Arquimedes**, que descreve o empuxo. Com as grandezas de base **pressão** e **densidade**, esses três princípios resumem a aula.

## 2. Fundamentos Básicos

A primeira grandeza é a **pressão**. Pressão mede como uma força se distribui sobre uma superfície: é a razão entre a força perpendicular aplicada e a área sobre a qual ela atua. Em símbolos:

$$p = \frac{F}{A}$$

A unidade no Sistema Internacional é o **pascal**, símbolo $\text{Pa}$, que equivale a um newton por metro quadrado. A pressão é uma grandeza **escalar**: ela não tem direção nem sentido próprios, embora a força que o fluido exerce sobre uma parede seja sempre **perpendicular** a essa parede. A consequência prática da fórmula é imediata: para a mesma força, **quanto menor a área, maior a pressão**. É por isso que a ponta da faca corta, enquanto o mesmo peso numa prancha larga quase não afunda na neve.

A segunda grandeza é a **densidade**, que mede quanta massa cabe em cada unidade de volume:

$$d = \frac{m}{V}$$

A unidade no Sistema Internacional é o quilograma por metro cúbico, e vale lembrar a conversão mais usada nas provas: a água tem densidade de $1{,}0\ \text{g/cm}^3$, o que corresponde a $1000\ \text{kg/m}^3$. Quando a substância é homogênea, a mesma razão recebe o nome de **massa específica**, frequentemente indicada pela letra grega $\mu$. O cuidado é não confundir a densidade do **corpo** com a do **fluido**: é a comparação entre elas que decide se algo flutua ou afunda.

Falta um ingrediente: a **pressão atmosférica**, a pressão que a coluna de ar sobre nós exerce na superfície da Terra. Ao nível do mar, ela vale aproximadamente $1{,}0 \times 10^5\ \text{Pa}$, ou **1 atm**, e diminui com a altitude, porque há menos ar acima. Na clássica **experiência de Torricelli**, essa pressão sustenta uma coluna de mercúrio de $760\ \text{mm}$; como a água é cerca de treze vezes menos densa que o mercúrio, a mesma pressão sustentaria uma coluna de água de aproximadamente $10\ \text{m}$. Cada dez metros de profundidade na água acrescentam cerca de uma atmosfera à pressão.

[[interactive:int-1]]

## 3. Aprofundamento Técnico e Mecanismos

![Diagrama de hidrostática: pressão cresce com a profundidade segundo Stevin, a prensa de Pascal multiplica a força e o empuxo de Arquimedes empurra o corpo imerso para cima](images/hidrostatica.svg)

O **teorema de Stevin**, também chamado de lei fundamental da hidrostática, afirma que a diferença de pressão entre dois pontos de um líquido em equilíbrio depende apenas da diferença de altura entre eles:

$$\Delta p = d \cdot g \cdot \Delta h$$

Nessa expressão, $d$ é a densidade do líquido, $g$ é a aceleração da gravidade e $\Delta h$ é a diferença de profundidade. Somando a pressão na superfície, a pressão absoluta a uma profundidade $h$ é $p = p_0 + d \cdot g \cdot h$, em que $p_0$ costuma ser a pressão atmosférica. Três consequências caem direto na prova. Primeira: pontos no **mesmo nível horizontal** do mesmo líquido têm a **mesma pressão**; são os chamados **pontos isóbaros**. Segunda: a pressão **não depende da forma do recipiente** nem do volume total de líquido, só da altura da coluna; esse é o chamado paradoxo hidrostático. Terceira: em **vasos comunicantes** abertos com o mesmo líquido, as superfícies ficam no **mesmo nível**, mesmo que os vasos tenham larguras muito diferentes. Com líquidos imiscíveis diferentes, vale $d_1 \cdot h_1 = d_2 \cdot h_2$ a partir da superfície de separação.

O **princípio de Pascal** trata de outro fenômeno: um acréscimo de pressão aplicado a um ponto de um líquido em equilíbrio é transmitido **integralmente** a todos os pontos do líquido e às paredes do recipiente. Isso funciona porque os líquidos são praticamente **incompressíveis**: apertar um ponto não reduz o volume, apenas redistribui a pressão. A aplicação clássica é a **prensa hidráulica**, dois êmbolos de áreas diferentes ligados pelo mesmo líquido. Como a pressão é a mesma nos dois lados:

$$\frac{F_1}{A_1} = \frac{F_2}{A_2}$$

Se a área do êmbolo maior for dez vezes a do menor, a força obtida também será dez vezes maior. Não há energia gratuita: o êmbolo maior se desloca dez vezes menos, e o trabalho se conserva. Freios e macacos hidráulicos funcionam assim.

O **teorema de Arquimedes** fecha o trio. Todo corpo imerso, total ou parcialmente, num fluido recebe uma força vertical, de baixo para cima, chamada **empuxo**, cuja intensidade é igual ao **peso do fluido deslocado** pelo corpo:

$$E = d_f \cdot V_{sub} \cdot g$$

Aqui, $d_f$ é a densidade do fluido e $V_{sub}$ é o volume submerso do corpo, que coincide com o volume de fluido deslocado. Repare no que a fórmula **não** contém: a massa do corpo. O empuxo depende do fluido e do volume imerso, não do material do objeto. O empuxo nasce de Stevin: a pressão na face inferior, mais funda, supera a da face superior, gerando a resultante para cima. O peso do corpo, por sua vez, **não se altera** dentro do fluido; o que diminui é o **peso aparente**, dado por $P_{ap} = P - E$, a leitura que uma balança ou um dinamômetro mostraria com o corpo imerso.

Da comparação entre empuxo e peso saem as condições de flutuação. Se o corpo está totalmente imerso e a sua densidade é **menor** que a do fluido, o empuxo vence e ele sobe até flutuar parcialmente, com uma fração submersa igual à razão entre as densidades, $V_{sub}/V = d_{corpo}/d_f$. Se as densidades são **iguais**, o corpo fica em equilíbrio em qualquer profundidade. Se a densidade do corpo é **maior**, ele afunda. O navio de aço flutua porque o casco oco reduz a **densidade média** do conjunto; o prego maciço, da mesma substância, afunda.

[[interactive:int-2]]

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM raramente pede a fórmula isolada. Ele apresenta um cenário, como mergulhador, macaco hidráulico ou navio, e cobra a leitura física, muitas vezes com um cálculo curto. O primeiro reflexo deve ser identificar qual princípio está em jogo: profundidade remete a **Stevin**, multiplicação de força remete a **Pascal** e flutuação remete a **Arquimedes**.

A pegadinha mais comum é trocar a densidade do corpo pela do fluido na fórmula do empuxo, ou usar o volume total do corpo quando só parte dele está submersa. Outra é esquecer a pressão atmosférica: a fórmula $d \cdot g \cdot h$ fornece apenas o acréscimo devido à coluna de líquido; a pressão absoluta exige somar $p_0$, quando o enunciado pede a pressão total sobre o mergulhador. Também aparece a alternativa que atribui maior pressão ao recipiente mais largo, ignorando que só a altura importa.

Há ainda as confusões de conceito: dizer que o peso do corpo diminui dentro da água, quando o que diminui é o peso aparente; dizer que o empuxo aumenta com a profundidade para um corpo já totalmente imerso, quando ele permanece constante, pois nem a densidade do fluido nem o volume submerso mudam; e afirmar que a prensa hidráulica cria energia, quando ela apenas troca força por deslocamento. Por fim, misturar $\text{g/cm}^3$ com metros sem converter é o erro aritmético mais frequente.

[[interactive:int-3]]

## 5. Exemplo Resolvido Passo a Passo

Um mergulhador está a $20\ \text{m}$ de profundidade num lago de água doce, cuja densidade é $1000\ \text{kg/m}^3$. Considere $g = 10\ \text{m/s}^2$ e a pressão atmosférica igual a $1{,}0 \times 10^5\ \text{Pa}$. Qual é a pressão absoluta sobre o mergulhador, e o que aconteceria com essa pressão se ele descesse para um lago mais largo, mantendo os mesmos $20\ \text{m}$?

Passo um: identifique o princípio. Pressão em função da profundidade é território de **Stevin**: $p = p_0 + d \cdot g \cdot h$. Passo dois: calcule o acréscimo da coluna de água, $d \cdot g \cdot h = 1000 \cdot 10 \cdot 20 = 2{,}0 \times 10^5\ \text{Pa}$, ou seja, duas atmosferas. Passo três: some a pressão atmosférica da superfície, obtendo $p = 1{,}0 \times 10^5 + 2{,}0 \times 10^5 = 3{,}0 \times 10^5\ \text{Pa}$, o equivalente a **3 atm**: uma do ar e duas da água. Passo quatro: responda à segunda parte. Num lago mais largo, com a mesma profundidade, a pressão seria **exatamente a mesma**, porque ela depende da altura da coluna, não da largura nem do volume do lago. Responder que aumentaria por haver mais água é cair no paradoxo hidrostático.

O mesmo raciocínio resolve o empuxo. Se esse mergulhador segurasse uma esfera de volume $2{,}0 \times 10^{-3}\ \text{m}^3$ totalmente submersa, o empuxo sobre ela seria $E = 1000 \cdot 2{,}0 \times 10^{-3} \cdot 10 = 20\ \text{N}$, para cima, qualquer que fosse o material da esfera e a profundidade em que ela estivesse, desde que totalmente imersa. Trocar o material muda o peso, não o empuxo; mudar a profundidade, com imersão total, também não.

## Pontos-chave

- **Pressão** é força por área, $p = F/A$, grandeza escalar medida em pascal; menor área, maior pressão para a mesma força.
- **Densidade** é massa por volume, $d = m/V$; a água vale $1000\ \text{kg/m}^3$, e cada $10\ \text{m}$ de profundidade somam cerca de $1\ \text{atm}$.
- **Stevin:** $\Delta p = d \cdot g \cdot \Delta h$; mesmo nível, mesma pressão, independentemente da forma ou da largura do recipiente.
- **Pascal:** o acréscimo de pressão transmite-se integralmente no líquido incompressível, e na prensa vale $F_1/A_1 = F_2/A_2$, trocando força por deslocamento.
- **Arquimedes:** o empuxo $E = d_f \cdot V_{sub} \cdot g$ é o peso do fluido deslocado, vertical e para cima; flutua quem tem densidade média menor que a do fluido.

## Fontes

- HALLIDAY, David; RESNICK, Robert; WALKER, Jearl. Fundamentos de Física, volume 2: Gravitação, Ondas e Termodinâmica. Rio de Janeiro: LTC.
- GASPAR, Alberto. Física, volume único. São Paulo: Ática.
- BRASIL. Base Nacional Comum Curricular. Brasília: Ministério da Educação.
- INEP. Matriz de Referência do ENEM: Ciências da Natureza e suas Tecnologias. Ministério da Educação.
