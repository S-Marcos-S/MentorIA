# 04 - Trabalho, Potência e Energia

## 1. Intuição e Cenário Real

Dois guindastes levantam a mesma caixa até a mesma altura. Um termina em dez segundos; o outro, em um minuto. A energia entregue à caixa é a mesma nos dois casos, porque massa e altura final não mudaram, mas ninguém diria que as máquinas são equivalentes. A primeira realiza a tarefa com maior **potência**. Essa cena separa as três ideias centrais desta aula: **energia** é a grandeza que se transforma e se transfere; **trabalho** é a transferência de energia realizada por uma força ao longo de um deslocamento; **potência** mede a rapidez dessa transferência.

Pense também em um carrinho de montanha-russa. No ponto mais alto, ele se move devagar, mas está bem acima do solo. Na descida, ganha velocidade e, no ponto mais baixo, passa depressa. Nada foi criado do nada: a energia associada à posição diminuiu enquanto a energia associada ao movimento aumentou. Quando há atrito, parte da energia mecânica se transforma em energia térmica, sonora e deformação, e o carrinho não recupera a altura inicial. O ENEM explora exatamente esse balanço, em contextos como freadas, bombas de água, motores, usinas, molas, escorregadores e aparelhos elétricos.

A pergunta que organiza quase todas as questões é simples: para onde a energia foi, quanto foi transferido e em quanto tempo? Joule mede energia ou trabalho; watt mede potência, isto é, joule por segundo.

## 2. Fundamentos Básicos

O **trabalho de uma força constante** é dado por $\tau = F \cdot d \cdot \cos\theta$, em que $F$ é o módulo da força, $d$ é o módulo do deslocamento e $\theta$ é o ângulo entre a força e o deslocamento. A unidade no Sistema Internacional é o **joule**, símbolo $\mathrm{J}$, equivalente a newton vezes metro. Só a componente da força na direção do deslocamento transfere energia. Se força e deslocamento têm o mesmo sentido, o trabalho é positivo (**trabalho motor**); em sentidos opostos, é negativo (**trabalho resistente**), como o do atrito. Se são perpendiculares, o cosseno é nulo e o trabalho é zero: é o caso do peso e da normal em deslocamento horizontal, e da força centrípeta, que muda a direção da velocidade sem alterar seu módulo.

A **energia cinética** é a energia associada ao movimento: $E_c = \dfrac{m \cdot v^2}{2}$, com massa em quilogramas e velocidade em metros por segundo. O quadrado da velocidade é decisivo. Dobrar a massa dobra a energia cinética, mas dobrar a velocidade a quadruplica. Por isso, em uma freada, um pequeno aumento de velocidade exige muito mais trabalho das forças de frenagem e aumenta bastante a distância necessária para parar.

A **energia potencial gravitacional**, perto da superfície da Terra, é $E_{pg} = m \cdot g \cdot h$, em que $h$ é a altura em relação a um nível de referência escolhido. O valor absoluto depende dessa referência, mas a variação entre dois pontos não: $\Delta E_{pg} = m \cdot g \cdot \Delta h$. Já a **energia potencial elástica** de uma mola deformada de $x$ em relação ao comprimento natural é $E_{pe} = \dfrac{k \cdot x^2}{2}$, em que $k$ é a constante elástica, medida em newton por metro. Também aqui há um quadrado: dobrar a deformação quadruplica a energia armazenada.

A soma das energias cinética e potenciais é a **energia mecânica**: $E_m = E_c + E_p$. A **potência média** é $P = \dfrac{\tau}{\Delta t} = \dfrac{\Delta E}{\Delta t}$, medida em **watt**, símbolo $\mathrm{W}$, ou seja, joule por segundo. Para uma força constante na direção da velocidade, vale ainda $P = F \cdot v$. O **rendimento** compara o que se aproveita com o que foi fornecido: $\eta = \dfrac{P_{\text{útil}}}{P_{\text{total}}} = \dfrac{E_{\text{útil}}}{E_{\text{total}}}$, número sem unidade, frequentemente expresso em porcentagem e sempre menor ou igual a um em uma máquina real.

[[interactive:int-1]]

## 3. Aprofundamento Técnico e Mecanismos

O elo entre trabalho e movimento é o **teorema da energia cinética**: o trabalho da força resultante é igual à variação da energia cinética, $\tau_{\text{resultante}} = \Delta E_c = E_{c,\text{final}} - E_{c,\text{inicial}}$. Se o trabalho resultante é positivo, o corpo acelera; se é negativo, ele freia; se é nulo, o módulo da velocidade não muda, ainda que a direção possa mudar. Esse teorema dispensa o tempo e a aceleração: conhecidas as forças e os deslocamentos, obtêm-se as velocidades, e vice-versa.

Nem toda força se comporta da mesma maneira. Uma **força conservativa** é aquela cujo trabalho entre dois pontos não depende da trajetória, apenas das posições inicial e final. São conservativas a força peso, a força elástica e a força elétrica. É justamente por isso que a elas se associa uma energia potencial, e vale a relação $\tau_{\text{conservativa}} = -\Delta E_p$: quando o peso realiza trabalho positivo na descida, a energia potencial gravitacional diminui na mesma quantidade; quando um corpo sobe, o peso realiza trabalho negativo e a energia potencial aumenta. Já as **forças não conservativas ou dissipativas**, como atrito e resistência do ar, têm trabalho que depende do caminho: quanto maior o percurso com atrito, maior a energia mecânica transformada em energia térmica e outras formas.

Daí decorre a **conservação da energia mecânica**. Quando o trabalho das forças não conservativas é nulo, isto é, quando só forças conservativas realizam trabalho, a energia mecânica permanece constante:

$$E_{m,\text{inicial}} = E_{m,\text{final}}$$

$$\dfrac{m \cdot v_i^2}{2} + m \cdot g \cdot h_i = \dfrac{m \cdot v_f^2}{2} + m \cdot g \cdot h_f$$

Se um corpo parte do repouso e desce $\Delta h$ sem atrito, a massa se cancela e $v = \sqrt{2 \cdot g \cdot \Delta h}$, qualquer que seja a forma da rampa. Bolinhas de massas diferentes, soltas da mesma altura em rampas lisas, chegam ao solo com a mesma velocidade, embora em tempos diferentes. Com dissipação, $E_{m,\text{final}} = E_{m,\text{inicial}} + \tau_{\text{não conservativo}}$, e a energia mecânica final é menor. A energia total nunca some; ela muda de forma.

![Diagrama das transformações entre trabalho, energia cinética, energia potencial e potência](images/trabalho-potencia-energia.svg)

Um quilowatt é mil watts, e o **quilowatt-hora** é unidade de energia, não de potência: $1\ \mathrm{kWh} = 3{,}6 \cdot 10^6\ \mathrm{J}$, a energia cobrada na conta de luz. Um chuveiro de $5\ \mathrm{kW}$ ligado por meia hora consome $2{,}5\ \mathrm{kWh}$. Em máquinas, $P_{\text{útil}} = P_{\text{total}} - P_{\text{dissipada}}$, e o rendimento vale para potências ou energias no mesmo intervalo.

[[interactive:int-2]]

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM costuma apresentar uma situação cotidiana e pedir uma comparação, não apenas a substituição em uma fórmula. Entre dois carros de mesma massa que aceleram de zero a cem quilômetros por hora, a variação de energia cinética é a mesma; o que completa a aceleração em menos tempo tem maior potência média, ainda que sua velocidade máxima seja um pouco menor. A velocidade máxima é um dado distrator clássico, porque potência nessa comparação depende da energia transferida e do tempo gasto, e não do limite final do velocímetro.

Outra pegadinha frequente é esquecer o cosseno ou usá-lo com o ângulo errado. A componente que realiza trabalho é a paralela ao deslocamento. Força perpendicular não realiza trabalho, por maior que seja. Também é comum confundir trabalho de uma força específica com trabalho da força resultante: o teorema da energia cinética usa o resultante, que é a soma dos trabalhos de todas as forças, incluindo atrito, peso e normal quando eles realizam trabalho.

Na conservação da energia mecânica, a armadilha é aplicá-la mesmo com atrito relevante. Se o enunciado diz que há dissipação, ou fornece a energia perdida, o balanço precisa incluí-la. O contrário também aparece: quando o enunciado afirma que atrito e resistência do ar são desprezíveis, a trajetória não importa, e insistir em decompor forças ao longo da rampa só complica uma conta que a conservação resolve em duas linhas.

Há ainda as conversões: velocidade em quilômetros por hora deve virar metros por segundo, dividindo-se por $3{,}6$, antes de entrar na energia cinética; watt pede tempo em segundo. E rendimento nunca passa de cem por cento: se passar, o útil e o total foram trocados.

Por fim, cuidado com os quadrados. Dobrar a velocidade quadruplica a energia cinética; dobrar a deformação da mola quadruplica a energia elástica; para quadruplicar a velocidade de lançamento de um bloco por uma mola, mantida a massa, é preciso quadruplicar a deformação, porque a velocidade final é proporcional à deformação. Já quadruplicar a constante elástica apenas dobra essa velocidade, pois $k$ entra sob raiz quadrada na relação entre energia elástica e energia cinética.

[[interactive:int-3]]

## 5. Exemplo Resolvido Passo a Passo

Um motor deve elevar $3\,600\ \mathrm{kg}$ de água por hora até uma caixa situada $30\ \mathrm{m}$ acima do reservatório. Adote $g = 10\ \mathrm{m/s^2}$ e suponha que a água chegue praticamente em repouso, sem perdas. Qual é a potência mínima do motor? E se o rendimento do conjunto for de $75\%$, qual deve ser a potência total fornecida?

Primeiro, identifique a energia envolvida. A água ganha energia potencial gravitacional, e é essa variação que o motor precisa fornecer em uma hora: $\Delta E_{pg} = m \cdot g \cdot h = 3\,600 \cdot 10 \cdot 30 = 1\,080\,000\ \mathrm{J}$, ou seja, $1{,}08 \cdot 10^6\ \mathrm{J}$.

Depois, divida pelo tempo em segundos. Uma hora corresponde a $3\,600\ \mathrm{s}$, logo a potência útil mínima é $P_{\text{útil}} = \dfrac{1\,080\,000}{3\,600} = 300\ \mathrm{W}$. Repare na elegância dos números: elevar um quilograma por segundo a trinta metros, com $g = 10\ \mathrm{m/s^2}$, exige trezentos watts úteis.

Por último, aplique o rendimento: $P_{\text{total}} = \dfrac{P_{\text{útil}}}{\eta} = \dfrac{300}{0{,}75} = 400\ \mathrm{W}$, com cem watts dissipados. O método é sempre esse: energia útil, divisão pelo tempo e só então a correção pelo rendimento.

## Pontos-chave

- **Trabalho:** $\tau = F \cdot d \cdot \cos\theta$, em joules; positivo a favor do deslocamento, negativo contra e nulo se a força for perpendicular.
- **Energias:** $E_c = \dfrac{m \cdot v^2}{2}$, $E_{pg} = m \cdot g \cdot h$ e $E_{pe} = \dfrac{k \cdot x^2}{2}$; velocidade e deformação entram ao quadrado.
- **Teorema da energia cinética:** o trabalho da força resultante é igual à variação da energia cinética.
- **Conservação:** sem trabalho dissipativo, $E_m = E_c + E_p$ permanece constante e a trajetória não importa; com atrito, a energia mecânica diminui e vira outras formas de energia.
- **Potência e rendimento:** $P = \dfrac{\Delta E}{\Delta t}$, em watts, e $\eta = \dfrac{P_{\text{útil}}}{P_{\text{total}}}$, sempre menor ou igual a um.

## Fontes

- INEP. Matriz de Referência do ENEM: Ciências da Natureza e suas Tecnologias, competência de área 6.
- Brasil. Base Nacional Comum Curricular (BNCC), área de Ciências da Natureza e suas Tecnologias, Ensino Médio.
- Halliday, David; Resnick, Robert; Walker, Jearl. Fundamentos de Física, volume 1: Mecânica. LTC.
- Young, Hugh D.; Freedman, Roger A. Física I: Mecânica, coleção Sears e Zemansky. Pearson.
- Hewitt, Paul G. Física Conceitual. Bookman.
