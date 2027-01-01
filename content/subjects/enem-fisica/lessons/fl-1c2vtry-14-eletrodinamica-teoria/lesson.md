# 19 - Eletrodinâmica

## 1. Intuição e Cenário Real

Ao ligar um chuveiro, acender uma lâmpada ou carregar um celular, você coloca **cargas elétricas em movimento ordenado** dentro de um caminho fechado. Esse movimento é a **corrente elétrica**, e o ramo da Física que a estuda nos circuitos é a **eletrodinâmica**, um dos temas mais presentes no ENEM: por que o disjuntor desarma, por que o fio esquenta, por que uma lâmpada brilha menos em série ou quanto custa manter um aparelho ligado.

A intuição inicial é pensar no circuito como um sistema de **energia por unidade de carga** e de **fluxo de carga por unidade de tempo**. A fonte mantém uma **diferença de potencial**, ou **ddp**, entre dois pontos, que empurra as cargas. Os componentes oferecem maior ou menor **resistência** a esse fluxo e transformam energia elétrica em calor, luz, movimento ou energia química. Entender quem empurra, quem resiste e como a energia se distribui resolve a maior parte das questões.

Nos metais, quem se move são os **elétrons livres**, do polo negativo para o polo positivo: esse é o **sentido real** da corrente eletrônica. Os esquemas, porém, usam o **sentido convencional**, como se cargas positivas se movessem do polo positivo para o negativo, fora da fonte. Adote o sentido convencional, salvo quando a questão perguntar pelo movimento dos elétrons. Em soluções eletrolíticas, a corrente pode ser **iônica**, com íons positivos e negativos em sentidos opostos.

## 2. Fundamentos Básicos

A **intensidade da corrente elétrica** mede quanta carga atravessa uma seção do condutor em certo intervalo de tempo: $i = \dfrac{\Delta Q}{\Delta t}$. A unidade é o **ampère**, símbolo $\mathrm{A}$, um coulomb por segundo. Corrente constante é **contínua**, como a de pilhas e baterias. Na rede residencial, a corrente é **alternada**, com intensidade e sentido variando periodicamente; nos cálculos do ENEM, usam-se os valores eficazes informados.

A corrente produz o **efeito Joule**, conversão de energia elétrica em **energia térmica**, base do chuveiro e do fusível, além dos efeitos **luminoso**, **magnético**, **químico** e **fisiológico**, ligado aos choques e à segurança.

A **resistência elétrica** expressa a oposição de um componente à passagem da corrente. Para um resistor a temperatura constante, a **primeira lei de Ohm** afirma que a ddp nos terminais é diretamente proporcional à corrente: $U = R \cdot i$, com $U$ em volts, $i$ em ampères e $R$ em **ohms** ($\Omega$). Quem obedece a essa proporcionalidade é **ôhmico**; seu gráfico de $U$ em função de $i$ é uma reta pela origem, de inclinação igual à resistência. Lâmpadas incandescentes e diodos podem ser **não ôhmicos**.

A **segunda lei de Ohm** explica a resistência de um fio homogêneo: $R = \rho \cdot \dfrac{L}{A}$, em que $\rho$ é a **resistividade** do material, $L$ o comprimento e $A$ a área da seção transversal. Fio mais longo resiste mais; fio mais grosso, menos. Dobrar o diâmetro quadruplica a área e divide a resistência por quatro. **Reostatos** são resistores variáveis.

A **potência elétrica** mede a rapidez da transformação de energia. Para qualquer componente, $P = U \cdot i$; para um resistor, valem também $P = R \cdot i^2$ e $P = \dfrac{U^2}{R}$. A escolha depende do que permanece constante: em série, a corrente é a mesma e dissipa mais a maior resistência; em paralelo, a ddp é a mesma e dissipa mais a menor resistência. A energia consumida é $E = P \cdot \Delta t$; na conta de luz, usa-se o **quilowatt-hora**.

[[interactive:int-1]]

## 3. Aprofundamento Técnico e Mecanismos

![Diagrama de circuito com fonte, resistores em série e em paralelo, e as relações de corrente, tensão e potência](images/eletrodinamica-circuitos.svg)

Um **circuito elétrico** é o conjunto de caminhos fechados por onde a corrente circula, com fonte, condutores, componentes e interruptores. A pergunta que organiza a análise é: o que os componentes têm em comum, a corrente ou a ddp? Um único caminho indica **série**, com a mesma corrente; ligação aos mesmos dois pontos indica **paralelo**, com a mesma ddp.

Na associação em série, a ddp total é a soma das ddps, $U = U_1 + U_2 + \cdots$, e a **resistência equivalente** é a soma das resistências, $R_{\mathrm{eq}} = R_1 + R_2 + \cdots$, maior que a maior delas; se um elemento falhar, todo o circuito para. Em paralelo, a corrente total é a soma das correntes dos ramos e $\dfrac{1}{R_{\mathrm{eq}}} = \dfrac{1}{R_1} + \dfrac{1}{R_2} + \cdots$, com equivalente menor que a menor resistência. Para dois resistores, $R_{\mathrm{eq}} = \dfrac{R_1 \cdot R_2}{R_1 + R_2}$; para $n$ iguais de valor $R$, a equivalente é $\dfrac{R}{n}$. As tomadas residenciais são em paralelo: cada aparelho recebe a tensão da rede e segue funcionando se outro for desligado. Nas associações **mistas**, resolve-se um trecho por vez.

O **gerador elétrico** transforma outra forma de energia em energia elétrica. Sua **força eletromotriz** $\varepsilon$ é a energia fornecida por unidade de carga. Um gerador real tem **resistência interna** $r$, onde parte da energia se dissipa, e lança nos terminais $U = \varepsilon - r \cdot i$. Se $r$ for nula, o gerador é **ideal** e lança $U = \varepsilon$. O rendimento é $\eta = \dfrac{U}{\varepsilon}$. Numa única malha, a lei de Pouillet resume o balanço: a corrente é a força eletromotriz líquida dividida pela resistência total. Geradores em série somam as forças eletromotrizes; em paralelo, quando iguais, mantêm a ddp e dividem a corrente.

As **leis de Kirchhoff** valem para circuitos com vários ramos. A **lei dos nós** expressa a conservação da carga: a soma das correntes que entram em um nó é igual à soma das que saem. A **lei das malhas** expressa a conservação da energia: num caminho fechado, a soma algébrica das ddps é nula, $\sum \Delta V = 0$. Atravessar um resistor no sentido da corrente diminui o potencial de $R \cdot i$; atravessar um gerador do polo negativo para o positivo aumenta o potencial de $\varepsilon$. Com as duas regras, monta-se um sistema para as correntes de cada ramo.

O **amperímetro** mede a corrente, é ligado em **série** e, no modelo ideal, tem resistência **nula**. O **voltímetro** mede a ddp, é ligado em **paralelo** e, no modelo ideal, tem resistência interna **infinita**; ligado em série, ele praticamente interrompe a corrente e indica aproximadamente a força eletromotriz da fonte. A **ponte de Wheatstone**, em forma de losango, determina uma resistência desconhecida quando equilibrada. O **capacitor** armazena carga e energia, com $Q = C \cdot U$: em série, os capacitores têm a mesma carga e a equivalente segue a regra dos resistores em paralelo; em paralelo, têm a mesma ddp e as capacitâncias se somam.

[[interactive:int-2]]

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM apresenta a eletrodinâmica em situações de uso: etiquetas de aparelhos, chuveiros, lâmpadas associadas, disjuntores e contas de energia. A habilidade central é **dimensionar circuitos e dispositivos de uso cotidiano**. Antes de calcular, identifique os dados nominais, a tensão da rede e o que permanece constante.

A primeira pegadinha é confundir série com paralelo pelo desenho, e não pelos nós. Só há paralelo se as duas extremidades estiverem ligadas aos mesmos dois pontos. Marcar pontos de mesmo potencial revela a associação e os **curtos-circuitos**: um fio ideal entre dois pontos anula a ddp entre eles e deixa sem corrente os resistores em paralelo com ele.

A segunda pegadinha envolve a potência. Como $P = \dfrac{U^2}{R}$, ligar um aparelho resistivo em tensão menor reduz muito a potência, que depende do quadrado da tensão. A chave de inverno do chuveiro diminui a resistência para aumentar a potência na mesma tensão. E lembre: em série dissipa mais a maior resistência; em paralelo, a menor.

A terceira pegadinha é tratar a fonte como se ela impusesse a corrente. Quem fixa a tensão é a fonte; a corrente resulta da resistência total. Ao acrescentar aparelhos em paralelo, a equivalente diminui, a corrente total aumenta e a proteção pode desarmar. Também não confunda potência com energia: um aparelho potente por pouco tempo pode consumir menos que outro, fraco, ligado o dia inteiro. Confira as unidades: minutos viram horas no quilowatt-hora, e prefixos como mili e quilo mudam o resultado por fatores de mil.

[[interactive:int-3]]

## 5. Exemplo Resolvido Passo a Passo

Uma fonte ideal de $12\ \mathrm{V}$ alimenta um resistor de $4\ \Omega$ em série com um paralelo de $6\ \Omega$ e $3\ \Omega$. Queremos a corrente total, a ddp no paralelo e a potência no resistor de $3\ \Omega$.

Passo um: o paralelo equivale a $R_{\mathrm{p}} = \dfrac{6 \cdot 3}{6 + 3} = 2\ \Omega$, menor que o menor resistor do par. Passo dois: somando a série, $R_{\mathrm{eq}} = 4 + 2 = 6\ \Omega$. Passo três: a corrente total é $i = \dfrac{12}{6} = 2\ \mathrm{A}$, a mesma na fonte e no resistor de $4\ \Omega$.

Passo quatro: a ddp no paralelo é $U_{\mathrm{p}} = R_{\mathrm{p}} \cdot i = 2 \cdot 2 = 4\ \mathrm{V}$. Confira: o resistor de $4\ \Omega$ fica com $4 \cdot 2 = 8\ \mathrm{V}$, e $8 + 4 = 12\ \mathrm{V}$, a tensão da fonte, como manda a lei das malhas. Passo cinco: a potência no resistor de $3\ \Omega$ é $P = \dfrac{U_{\mathrm{p}}^2}{R} = \dfrac{4^2}{3} \approx 5{,}3\ \mathrm{W}$. Verificação: as correntes nos ramos são $\dfrac{4}{3}\ \mathrm{A}$ e $\dfrac{4}{6}\ \mathrm{A}$, que somam os $2\ \mathrm{A}$ do nó, como manda a lei dos nós. O método é sempre o mesmo: reduzir por trechos, achar a corrente principal e voltar desfazendo as associações.

## Pontos-chave

- **Corrente**: $i = \dfrac{\Delta Q}{\Delta t}$; o sentido convencional é oposto ao dos elétrons nos metais.
- **Leis de Ohm**: $U = R \cdot i$ e $R = \rho \cdot \dfrac{L}{A}$.
- **Potência**: $P = U \cdot i = R \cdot i^2 = \dfrac{U^2}{R}$; em série dissipa mais a maior resistência, em paralelo, a menor.
- **Série** soma resistências e tem a mesma corrente; **paralelo** tem a mesma ddp e equivalente menor que a menor resistência.
- **Kirchhoff**: nós conservam carga, malhas conservam energia; gerador real lança $U = \varepsilon - r \cdot i$.

## Fontes

- INEP. Matriz de Referência do ENEM: Ciências da Natureza e suas Tecnologias. Ministério da Educação.
- BRASIL. Base Nacional Comum Curricular. Ministério da Educação, 2018.
- HEWITT, Paul G. Física Conceitual. Porto Alegre: Bookman.
- RAMALHO JÚNIOR, Francisco; FERRARO, Nicolau Gilberto; SOARES, Paulo Antônio de Toledo. Os Fundamentos da Física. São Paulo: Moderna.
- HALLIDAY, David; RESNICK, Robert; WALKER, Jearl. Fundamentos de Física: Eletromagnetismo. Rio de Janeiro: LTC.
