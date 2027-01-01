# 08 - Gases

## 1. Intuição e Cenário Real

Um pneu calibrado em uma manhã fria parece mais murcho que na tarde quente, sem vazamento algum. Um balão dentro de um carro fechado sob o sol incha e pode estourar. Uma seringa com a ponta tampada resiste ao empurrarmos o êmbolo, pois o ar preso é comprimido. E a atmosfera inteira pesa sobre nós: ao nível do mar, sua pressão equivale à de uma coluna de mercúrio de 760 milímetros.

Nos gases, as partículas estão muito afastadas e se movem livremente em todas as direções. Por isso um gás não tem forma nem volume próprios: expande-se até ocupar todo o recipiente e pode ser comprimido com facilidade. A água na atmosfera, por exemplo, está no estado gasoso como vapor misturado ao ar, sem superfície definida.

Com apenas quatro grandezas — pressão, volume, temperatura e quantidade de matéria — descrevemos o estado de uma amostra gasosa e prevemos o que acontece quando ela é aquecida, comprimida ou misturada a outro gás. É esse conjunto de regras, cobrado no ENEM em contextos como pneus, balões, cilindros de oxigênio, mergulho e altitude, que esta aula organiza.

## 2. Fundamentos Básicos

O estado de uma amostra de gás é descrito pelas **variáveis de estado**: a **pressão** ($P$), o **volume** ($V$) e a **temperatura** ($T$), acompanhadas da **quantidade de matéria** ($n$), medida em mols. A pressão é a força exercida por unidade de área, e no caso de um gás ela nasce das colisões das partículas com as paredes do recipiente: são bilhões de impactos por segundo, cada um minúsculo, cuja soma produz uma força média praticamente constante. Portanto, a pressão é **consequência** das colisões, e não uma causa independente. Ela depende da frequência dos impactos, ligada ao volume e à temperatura, e da força média de cada impacto, ligada à temperatura.

A **teoria cinética dos gases** explica esse comportamento pelo movimento das partículas. No modelo do **gás ideal**, elas têm volume próprio desprezível, movem-se de forma desordenada, não exercem forças mútuas exceto nas colisões, que são perfeitamente elásticas. A **energia cinética média** depende exclusivamente da temperatura absoluta: quanto maior ela, mais rápidas as partículas e mais intensas as colisões.

Um ponto decisivo: nas leis dos gases, a temperatura deve estar sempre na **escala absoluta**, em **kelvin** (K), obtida somando 273 à temperatura em graus Celsius. Isso porque as proporcionalidades só valem a partir do zero absoluto, o limite teórico em que o movimento térmico cessa. Usar graus Celsius diretamente é um dos erros mais comuns em prova: aquecer um gás de 10 °C para 20 °C não dobra coisa alguma, pois em kelvin ele vai de 283 K para 293 K, um aumento de apenas cerca de 3,5%.

Quando uma das variáveis é mantida constante, obtemos as três **transformações gasosas** clássicas. Na **transformação isotérmica**, a temperatura é constante e vale a **lei de Boyle**: pressão e volume são inversamente proporcionais, ou seja, $P \cdot V = k$. Comprimir o gás à metade do volume dobra a pressão, pois as partículas passam a colidir com as paredes com o dobro da frequência, mantida a mesma energia cinética. Na **transformação isobárica**, a pressão é constante e vale a **lei de Gay-Lussac**: volume e temperatura absoluta são diretamente proporcionais, $V/T = k$. É o balão que incha ao sol: aquecido, o gás se expande para manter a pressão igual à externa. Na **transformação isocórica** (também chamada isovolumétrica ou isométrica), o volume é constante e vale a **lei de Charles**: pressão e temperatura absoluta são diretamente proporcionais, $P/T = k$. É o caso do cilindro rígido aquecido: sem poder se expandir, o gás exerce pressão cada vez maior sobre as paredes, razão pela qual recipientes fechados jamais devem ser expostos ao fogo.

[[interactive:int-1]]

## 3. Aprofundamento Técnico e Mecanismos

As três transformações são casos particulares de uma relação mais geral. Para uma quantidade fixa de gás, sem vazamento nem reação, vale a **equação geral dos gases**:

$$\frac{P_1 \cdot V_1}{T_1} = \frac{P_2 \cdot V_2}{T_2}$$

Ela compara dois estados da mesma amostra e se reduz às leis de Boyle, Gay-Lussac ou Charles conforme a variável constante: basta identificá-la e cancelá-la dos dois lados.

Falta, porém, relacionar o estado do gás à quantidade de matéria. A **hipótese de Avogadro** afirma que volumes iguais de gases diferentes, nas mesmas pressão e temperatura, contêm o mesmo número de partículas, isto é, o mesmo número de mols, independentemente da identidade do gás. Um litro de hidrogênio e um litro de oxigênio, nas mesmas condições, têm quantidades de matéria iguais, embora massas muito diferentes. Combinando as leis de Boyle, de Gay-Lussac, de Charles e a hipótese de Avogadro, chega-se à **equação de Clapeyron**, também chamada equação de estado do gás ideal:

$$P \cdot V = n \cdot R \cdot T$$

Nela, $R$ é a **constante universal dos gases**, cujo valor depende das unidades adotadas: $R = 0{,}082\ \mathrm{atm \cdot L/(mol \cdot K)}$ quando a pressão está em atmosferas e o volume em litros, ou $R = 8{,}31\ \mathrm{J/(mol \cdot K)}$ no Sistema Internacional, com pressão em pascais e volume em metros cúbicos. Como $n = m/M$, sendo $m$ a massa e $M$ a massa molar, a equação também permite calcular massas, densidades e massas molares de gases.

![Diagrama das relações entre pressão, volume e temperatura nas transformações gasosas](images/transformacoes-gasosas.svg)

Nas **condições normais de temperatura e pressão** (**CNTP**), 0 °C (273 K) e 1 atm, um mol de qualquer gás ideal ocupa cerca de 22,4 litros, o **volume molar** — consequência da equação de Clapeyron: $V = nRT/P = 1 \cdot 0{,}082 \cdot 273/1 \approx 22{,}4\ \mathrm{L}$. Fora das CNTP, o volume molar muda e a equação deve ser usada.

[[interactive:int-2]]

Raramente lidamos com um gás puro: o ar é uma **mistura gasosa** de nitrogênio, oxigênio, argônio, gás carbônico e vapor de água. Numa mistura, cada gás ocupa todo o volume e exerce uma **pressão parcial**, a que exerceria sozinho naquele volume. A **lei de Dalton** afirma que a pressão total é a soma das pressões parciais, e cada parcial é proporcional à **fração molar** do gás, a razão entre seus mols e o total: $p_i = x_i \cdot P_{\text{total}}$. No ar seco ao nível do mar, o oxigênio é cerca de 21% dos mols, logo sua pressão parcial é de aproximadamente 0,21 atm — é ela, e não a total, que governa a entrada de oxigênio no sangue, explicando o mal-estar em grandes altitudes.

A **difusão** é o espalhamento espontâneo de um gás por outro, como o cheiro de perfume pelo ambiente; a **efusão** é a passagem por um pequeno orifício, como o vazamento lento de um balão. A **lei de Graham** estabelece que a velocidade de difusão ou efusão é inversamente proporcional à raiz quadrada da massa molar: gases leves se movem mais rápido. O hélio (4 g/mol) efunde cerca de $\sqrt{32/4} \approx 2{,}8$ vezes mais rápido que o oxigênio (32 g/mol) — por isso balões de hélio murcham antes dos de ar comum.

Nenhum gás real é perfeitamente ideal: o modelo supõe partículas sem volume e sem atração mútua, o que falha em **pressões altas**, quando o volume próprio das partículas importa, e em **temperaturas baixas**, próximas da liquefação, quando as atrações intermoleculares pesam. Nessas condições, os **gases reais** desviam da equação de Clapeyron; nas condições usuais de prova, o modelo ideal é uma excelente aproximação.

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM apresenta os gases em situações concretas: pneus em dias frios e quentes, balões meteorológicos, cilindros de oxigênio, mergulhadores, latas de aerossol ao calor e ar rarefeito das montanhas. A primeira tarefa é traduzir o enunciado para as variáveis de estado em cada etapa do processo.

A pegadinha mais frequente é a temperatura em graus Celsius: converta para kelvin antes de qualquer conta. A segunda é confundir o que permanece constante: em recipiente rígido e fechado, volume e quantidade de matéria não mudam; em balão flexível ao ar livre, a pressão interna acompanha a atmosférica; em seringa tampada comprimida devagar, a temperatura quase não muda. A terceira é esquecer que a quantidade de matéria pode variar: com vazamento ou reação produzindo ou consumindo gás, use $PV = nRT$ com $n$ variável. Em reações, volumes gasosos nas mesmas condições são proporcionais aos coeficientes estequiométricos, pela hipótese de Avogadro.

Outras armadilhas: aplicar o volume molar de 22,4 L fora das CNTP; usar $R$ incompatível com as unidades do enunciado; calcular fração molar com massas em vez de mols; supor que o gás mais pesado exerce maior pressão parcial — ela depende do número de partículas, não da massa. Nos gráficos, a isoterma é uma hipérbole no diagrama pressão por volume, e as transformações isobárica e isocórica são retas que passam pela origem com a temperatura em kelvin.

## 5. Exemplo Resolvido Passo a Passo

Um cilindro rígido de 24,6 litros contém oxigênio a 27 °C e pressão de 2,0 atm. Determine a quantidade de matéria e a massa de oxigênio no cilindro, e a nova pressão se ele for aquecido até 127 °C, sem vazamento. Dados: massa molar do oxigênio igual a 32 g/mol e $R = 0{,}082\ \mathrm{atm \cdot L/(mol \cdot K)}$.

Primeiro, convertemos a temperatura para kelvin: $T = 27 + 273 = 300\ \mathrm{K}$. Em seguida, aplicamos a equação de Clapeyron isolando $n$: $n = PV/(RT) = (2{,}0 \cdot 24{,}6)/(0{,}082 \cdot 300) = 49{,}2/24{,}6 = 2{,}0\ \mathrm{mol}$. A massa correspondente é $m = n \cdot M = 2{,}0 \cdot 32 = 64\ \mathrm{g}$.

Na segunda parte, o cilindro é rígido e fechado, logo volume e quantidade de matéria permanecem constantes: é uma transformação isocórica, regida por $P_1/T_1 = P_2/T_2$. A nova temperatura é $T_2 = 127 + 273 = 400\ \mathrm{K}$. Assim, $P_2 = P_1 \cdot T_2/T_1 = 2{,}0 \cdot 400/300 \approx 2{,}67\ \mathrm{atm}$. Note que a temperatura em Celsius subiu de 27 para 127, quase cinco vezes, mas a pressão aumentou apenas um terço, porque a proporcionalidade vale para a temperatura absoluta. Esse contraste resume a lição central da aula: em gases, quem manda é o kelvin.

[[interactive:int-3]]

## Pontos-chave

- A pressão de um gás é consequência das colisões das partículas com as paredes; a energia cinética média depende exclusivamente da temperatura absoluta.
- Temperatura sempre em kelvin: isotérmica (Boyle, $P \cdot V = k$), isobárica (Gay-Lussac, $V/T = k$) e isocórica (Charles, $P/T = k$) são casos da equação geral $P_1V_1/T_1 = P_2V_2/T_2$.
- A equação de Clapeyron, $PV = nRT$, liga o estado do gás à quantidade de matéria; nas CNTP (273 K e 1 atm), o volume molar de qualquer gás ideal é de aproximadamente 22,4 L.
- Em misturas, a pressão total é a soma das pressões parciais (lei de Dalton), e cada parcial é proporcional à fração molar do gás.
- Gases leves difundem e efundem mais rápido que gases pesados (lei de Graham); o modelo ideal falha em pressões altas e temperaturas baixas.

## Fontes

- ATKINS, Peter; JONES, Loretta. **Princípios de Química: Questionando a Vida Moderna e o Meio Ambiente**. Porto Alegre: Bookman.
- BROWN, Theodore L. et al. **Química: A Ciência Central**. São Paulo: Pearson Prentice Hall.
- FELTRE, Ricardo. **Química**. São Paulo: Moderna.
- USBERCO, João; SALVADOR, Edgard. **Química**. São Paulo: Saraiva.
- INEP. **Matriz de Referência de Ciências da Natureza e suas Tecnologias do ENEM**. Brasília: Ministério da Educação.
