# 10 - Calorimetria e Gases

## 1. Intuição e Cenário Real

Coloque uma panela com água no fogo e acompanhe o termômetro. No começo, a temperatura sobe de forma quase regular: a energia entregue pela chama aumenta a agitação das moléculas e a água fica mais quente. Quando a fervura começa, algo curioso acontece: mesmo com a chama ligada, o termômetro para nos $100\ ^\circ\mathrm{C}$ (ao nível do mar) e não avança enquanto houver líquido fervendo. A energia continua entrando, mas agora ela é gasta para separar as moléculas e transformá-las em vapor, e não para elevar a temperatura.

Essa observação resume a calorimetria: o calor trocado por um corpo pode ter dois destinos bem diferentes. Ele pode mudar a **temperatura**, caso em que é chamado de **calor sensível**, ou pode mudar o **estado físico**, caso em que é chamado de **calor latente**. Saber distinguir os dois é metade da resolução de qualquer questão do tema.

O mesmo raciocínio de energia e agitação molecular aparece no estudo dos gases. Um pneu de bicicleta esquecido ao sol fica mais duro, porque o ar interno, aquecido, pressiona mais as paredes. Um balão levado a uma altitude maior incha, porque a pressão externa diminui. Para descrever um gás, usamos três grandezas ligadas entre si: **pressão**, **volume** e **temperatura**. A calorimetria mede quanto calor entra ou sai; o estudo dos gases descreve como o gás responde quando essas grandezas mudam. Juntos, os dois temas formam a base da termodinâmica cobrada no ENEM, quase sempre em situações do cotidiano: cozinhar, resfriar bebidas com gelo, inflar pneus, usar panela de pressão ou entender por que a areia da praia esquenta muito mais que a água do mar.

## 2. Fundamentos Básicos

**Calor** é energia térmica em trânsito, que flui espontaneamente do corpo mais quente para o mais frio. Não se diz que um corpo "tem calor": ele tem energia interna, e o calor é a energia que atravessa a fronteira entre corpos com temperaturas diferentes. No Sistema Internacional, a quantidade de calor $Q$ é medida em **joule** ($\mathrm{J}$), mas a **caloria** ($\mathrm{cal}$) continua muito usada em Física e em nutrição, com a conversão $1\ \mathrm{cal} = 4{,}18\ \mathrm{J}$. Por definição clássica, uma caloria é o calor necessário para elevar $1\ \mathrm{g}$ de água de $14{,}5\ ^\circ\mathrm{C}$ a $15{,}5\ ^\circ\mathrm{C}$.

O **calor sensível** é o calor que provoca apenas variação de temperatura, sem mudança de estado. Sua equação fundamental é:

$$Q = m \cdot c \cdot \Delta T$$

em que $m$ é a massa, $\Delta T$ é a variação de temperatura (temperatura final menos a inicial) e $c$ é o **calor específico** da substância: a quantidade de calor necessária para elevar de $1\ ^\circ\mathrm{C}$ a temperatura de $1\ \mathrm{g}$ (ou de $1\ \mathrm{kg}$, conforme a unidade) daquela substância. Para a água líquida, $c = 1\ \mathrm{cal/(g \cdot {}^\circ C)}$, um valor alto: é por isso que mares e oceanos funcionam como reguladores térmicos do planeta, aquecendo e esfriando devagar, enquanto a areia, de calor específico bem menor, esquenta e esfria rapidamente. Pela mesma razão, a água demora mais para ferver que o leite, cujo calor específico é menor. O produto $m \cdot c$ recebe o nome de **capacidade térmica** do corpo, $C = m \cdot c$, medida no SI em $\mathrm{J/K}$; com ela, a equação vira $Q = C \cdot \Delta T$.

O **calor latente** é o calor trocado durante uma mudança de estado físico, com a **temperatura constante** durante todo o processo (para substância pura, a pressão constante). Sua equação é:

$$Q = m \cdot L$$

em que $L$ é o **calor latente** daquela mudança específica, como o de fusão ou o de vaporização. Para o gelo, $L_{\text{fusão}} = 80\ \mathrm{cal/g}$; para a água, $L_{\text{vaporização}} = 540\ \mathrm{cal/g}$. O sinal importa: processos que absorvem calor são **endotérmicos** (fusão e vaporização, $L$ positivo), e processos que liberam calor são **exotérmicos** (solidificação e liquefação, $L$ negativo). As mudanças de estado são: **fusão** (sólido para líquido), **solidificação** (líquido para sólido), **vaporização** (líquido para gás, por evaporação, ebulição ou calefação), **liquefação** ou condensação (gás para líquido), **sublimação** (sólido para gás) e **ressublimação** (gás para sólido).

[[interactive:int-1]]

## 3. Aprofundamento Técnico e Mecanismos

Quando dois corpos trocam calor dentro de um recipiente termicamente isolado, como um **calorímetro** ideal, vale a conservação da energia: a soma algébrica de todos os calores trocados é nula, ou seja, o calor recebido por um corpo é igual, em módulo, ao calor cedido pelo outro. É essa igualdade que permite calcular a **temperatura de equilíbrio térmico** de uma mistura, como água quente com água fria, ou determinar o calor específico de um metal mergulhado em água. Se o processo envolver mudança de estado, é preciso primeiro verificar se há calor suficiente para completá-la: nem sempre todo o gelo derrete, e nesse caso a mistura final fica a $0\ ^\circ\mathrm{C}$ com gelo e água coexistindo.

![Curva de aquecimento: rampas de calor sensível e patamares de calor latente](images/calorimetria-e-gases.svg)

Na curva de aquecimento de uma substância pura, os trechos inclinados correspondem ao calor sensível e os patamares horizontais, ao calor latente. A inclinação de cada rampa depende do calor específico da fase: quanto menor o $c$, mais inclinada a reta. Outro conceito frequente é a **potência térmica**, a rapidez com que o calor é fornecido ou retirado: $P = \dfrac{Q}{\Delta t}$, medida em watt ($\mathrm{W} = \mathrm{J/s}$). É ela que liga o tempo de aquecimento de um chuveiro ou de uma chaleira elétrica à quantidade de calor entregue.

Passando aos gases, o modelo de referência é o **gás ideal** (ou perfeito): moléculas com volume desprezível, em movimento desordenado, sem forças de atração ou repulsão entre si, com colisões perfeitamente elásticas entre elas e com as paredes do recipiente. Gases reais se aproximam desse comportamento em baixas pressões e temperaturas elevadas. O estado de uma amostra de gás é descrito por pressão $P$, volume $V$, temperatura $T$ e quantidade de matéria $n$, em mol, sendo que $1\ \mathrm{mol}$ contém $6{,}02 \cdot 10^{23}$ partículas, a **constante de Avogadro**.

Três transformações particulares organizam o estudo. Na **isotérmica**, a temperatura é constante e vale a **lei de Boyle-Mariotte**: pressão e volume são inversamente proporcionais, $P \cdot V = \text{constante}$. Na **isobárica**, a pressão é constante e vale a **lei de Gay-Lussac**: volume e temperatura absoluta são diretamente proporcionais, $\dfrac{V}{T} = \text{constante}$. Na **isocórica** (isovolumétrica ou isométrica), o volume é constante e vale a **lei de Charles**: pressão e temperatura absoluta são diretamente proporcionais, $\dfrac{P}{T} = \text{constante}$. Há ainda a **adiabática**, em que não há troca de calor com o meio externo, como nas compressões e expansões muito rápidas.

Unindo as três leis, chega-se à **equação geral dos gases** para uma massa fixa, $\dfrac{P_1 \cdot V_1}{T_1} = \dfrac{P_2 \cdot V_2}{T_2}$, e à **equação de Clapeyron**, que descreve um único estado e inclui a quantidade de gás:

$$P \cdot V = n \cdot R \cdot T$$

A **constante universal dos gases** vale $R = 0{,}082\ \mathrm{atm \cdot L/(mol \cdot K)}$ quando a pressão está em atmosferas e o volume em litros, ou $R = 8{,}31\ \mathrm{J/(mol \cdot K)}$ no SI. Nas **condições normais de temperatura e pressão** (CNTP), $T = 273\ \mathrm{K}$ ($0\ ^\circ\mathrm{C}$) e $P = 1\ \mathrm{atm}$ ($760\ \mathrm{mmHg}$), um mol de qualquer gás ideal ocupa $22{,}4\ \mathrm{L}$, o volume molar. Em todas as equações de gases, a temperatura deve estar em **kelvin**: $T(\mathrm{K}) = T(^\circ\mathrm{C}) + 273$.

[[interactive:int-2]]

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM costuma apresentar a calorimetria em contextos de cozinha, clima, corpo humano e economia de energia, e os gases em pneus, balões, seringas, panelas de pressão e mergulho. A primeira pegadinha é confundir os dois calores: se a temperatura muda, use $Q = m \cdot c \cdot \Delta T$; se o estado muda, use $Q = m \cdot L$; se as duas coisas acontecem em etapas, some as parcelas, uma para cada trecho da curva de aquecimento. A segunda é o sinal: calor recebido é positivo e calor cedido é negativo, e nas misturas a soma de todos os $Q$ é zero. A terceira é a unidade: misturar caloria com joule sem converter por $1\ \mathrm{cal} = 4{,}18\ \mathrm{J}$, ou grama com quilograma no calor específico, derruba o resultado por fatores de mil.

Nos gases, a pegadinha clássica é usar a temperatura em graus Celsius nas proporções e na equação de Clapeyron: a proporcionalidade só vale com a temperatura absoluta, em kelvin, porque o zero da escala Celsius é arbitrário. Outra é escolher o valor de $R$ incompatível com as unidades de pressão e volume do enunciado. Também é comum a questão esconder qual grandeza permanece constante: recipiente rígido e fechado indica volume constante; êmbolo livre indica pressão constante; compressão lenta em contato com o ambiente indica temperatura constante. Por fim, atenção ao gráfico pressão por volume: a isotérmica é uma hipérbole, a isobárica é uma reta horizontal e a isocórica, uma reta vertical.

[[interactive:int-3]]

## 5. Exemplo Resolvido Passo a Passo

Um bloco de gelo de $100\ \mathrm{g}$ está a $-20\ ^\circ\mathrm{C}$ e é aquecido até virar água a $40\ ^\circ\mathrm{C}$. Dados: $c_{\text{gelo}} = 0{,}5\ \mathrm{cal/(g \cdot {}^\circ C)}$, $c_{\text{água}} = 1\ \mathrm{cal/(g \cdot {}^\circ C)}$ e $L_{\text{fusão}} = 80\ \mathrm{cal/g}$. Qual é o calor total absorvido?

O processo tem três etapas, e cada uma pede uma equação. Na primeira, o gelo apenas esquenta de $-20\ ^\circ\mathrm{C}$ a $0\ ^\circ\mathrm{C}$, calor sensível: $Q_1 = m \cdot c_{\text{gelo}} \cdot \Delta T = 100 \cdot 0{,}5 \cdot 20 = 1\,000\ \mathrm{cal}$. Na segunda, o gelo derrete a $0\ ^\circ\mathrm{C}$, calor latente: $Q_2 = m \cdot L = 100 \cdot 80 = 8\,000\ \mathrm{cal}$. Na terceira, a água resultante esquenta de $0\ ^\circ\mathrm{C}$ a $40\ ^\circ\mathrm{C}$, calor sensível: $Q_3 = 100 \cdot 1 \cdot 40 = 4\,000\ \mathrm{cal}$. Somando as parcelas, $Q_{\text{total}} = 1\,000 + 8\,000 + 4\,000 = 13\,000\ \mathrm{cal}$, ou $13\ \mathrm{kcal}$. Repare que a fusão sozinha consome mais da metade do calor total: é por isso que o gelo é tão eficiente para resfriar bebidas, pois ele absorve muito calor sem esquentar. Se a pergunta pedisse o resultado em joules, bastaria multiplicar por $4{,}18$, obtendo aproximadamente $54\,340\ \mathrm{J}$.

## Pontos-chave

- Calor sensível muda a temperatura, $Q = m \cdot c \cdot \Delta T$; calor latente muda o estado com temperatura constante, $Q = m \cdot L$; processos em etapas somam as parcelas.
- Fusão e vaporização são endotérmicas; solidificação e liquefação são exotérmicas, com $L$ negativo; $1\ \mathrm{cal} = 4{,}18\ \mathrm{J}$.
- Em sistema termicamente isolado, a soma dos calores trocados é zero: o que um corpo cede, o outro recebe.
- Boyle-Mariotte (isotérmica): $P \cdot V$ constante; Gay-Lussac (isobárica): $V/T$ constante; Charles (isocórica): $P/T$ constante; adiabática não troca calor.
- Clapeyron: $P \cdot V = n \cdot R \cdot T$, com $R = 0{,}082\ \mathrm{atm \cdot L/(mol \cdot K)}$ e temperatura sempre em kelvin; nas CNTP, $1\ \mathrm{mol}$ ocupa $22{,}4\ \mathrm{L}$.

## Fontes

- BRASIL. Ministério da Educação. **Base Nacional Comum Curricular (BNCC)**. Brasília: MEC, 2018.
- HEWITT, Paul G. **Física Conceitual**. 12. ed. Porto Alegre: Bookman, 2015.
- RAMALHO JÚNIOR, Francisco; FERRARO, Nicolau Gilberto; SOARES, Paulo Antônio de Toledo. **Os Fundamentos da Física**. 11. ed. São Paulo: Moderna, 2015.
- YOUNG, Hugh D.; FREEDMAN, Roger A. **Física II: Termodinâmica e Ondas**. 14. ed. São Paulo: Pearson, 2016.
- INEP. **Matriz de Referência do ENEM: Ciências da Natureza e suas Tecnologias**. Brasília: INEP.
