# 02 - Cinemática

## 1. Intuição e Cenário Real

Um aplicativo de trânsito anuncia que o trajeto até a escola leva vinte minutos a uma velocidade média de $30\ \mathrm{km/h}$. Isso não significa que o carro ande sempre a $30\ \mathrm{km/h}$: ele para no semáforo, acelera numa avenida e reduz numa curva. Pense também numa bola lançada para o alto, num barco atravessando um rio com correnteza e na roda de uma bicicleta girando. Em todos esses casos, antes de perguntar por que o corpo se move, é preciso descrever como ele se move: onde está, para onde vai, com que rapidez e como essa rapidez muda.

Essa descrição é a **Cinemática**, a parte da Mecânica que estuda o movimento sem se preocupar com as suas causas. Ela é a base de quase toda a Física do ENEM: frenagem, ultrapassagem, lançamento de projéteis, queda de objetos, rodas, satélites e até gráficos de posição e velocidade em contextos de trânsito, esporte e tecnologia.

A intuição central é que movimento depende de **referencial**. Um passageiro sentado está em repouso em relação ao ônibus, mas em movimento em relação à calçada. Sem dizer em relação a quê, afirmações sobre repouso e movimento ficam incompletas. A segunda intuição é separar grandezas que o senso comum mistura: deslocamento não é distância percorrida, velocidade não é aceleração, e rapidez constante num círculo ainda envolve aceleração, porque a direção da velocidade muda.

## 2. Fundamentos Básicos

A **posição** de um corpo é indicada em relação a uma origem, num eixo orientado. Ela é uma grandeza **vetorial**: além do valor, importa a **direção** (por exemplo, horizontal ou vertical) e o **sentido** (para a direita ou para a esquerda, para cima ou para baixo). O **deslocamento** $\Delta \vec{s}$ é a variação da posição, $\Delta s = s - s_0$ numa trajetória retilínea orientada, e não depende do caminho feito. Já a **distância percorrida** é o comprimento total da trajetória: numa volta completa numa pista circular, a distância percorrida é o perímetro, mas o deslocamento é nulo, pois o corpo volta ao ponto de partida.

A **velocidade escalar média** relaciona distância percorrida e intervalo de tempo, $v_m = \dfrac{d}{\Delta t}$. A **velocidade vetorial média** relaciona deslocamento e tempo, $\vec{v}_m = \dfrac{\Delta \vec{s}}{\Delta t}$. Por isso, ir e voltar ao mesmo ponto pode dar velocidade vetorial média nula, mesmo com distância percorrida grande. A **aceleração** mede a variação da velocidade no tempo, $a = \dfrac{\Delta v}{\Delta t}$. Se velocidade e aceleração têm o mesmo sentido, o movimento é **acelerado** e o módulo da velocidade cresce; se têm sentidos opostos, é **retardado** e o módulo diminui. Aceleração negativa, sozinha, não significa frear: depende do sentido adotado para a velocidade.

No **movimento retilíneo uniforme (MRU)**, a velocidade é constante e a aceleração é nula. A função horária da posição é:

$$s = s_0 + v \cdot t$$

No **movimento retilíneo uniformemente variado (MRUV)**, a aceleração é constante e diferente de zero. Valem a função horária da velocidade, $v = v_0 + a \cdot t$, a função horária da posição, $s = s_0 + v_0 \cdot t + \dfrac{a \cdot t^2}{2}$, e a equação de Torricelli, $v^2 = v_0^2 + 2 \cdot a \cdot \Delta s$, útil quando o tempo não aparece. Só no MRUV a velocidade média pode ser calculada pela média aritmética das velocidades inicial e final, $v_m = \dfrac{v_0 + v}{2}$.

[[interactive:int-1]]

## 3. Aprofundamento Técnico e Mecanismos

![Lançamento oblíquo: trajetória parabólica decomposta em movimento horizontal uniforme e movimento vertical uniformemente variado, com alcance máximo a quarenta e cinco graus](images/cinematica-lancamento.svg)

Os gráficos guardam informação preciosa. No gráfico posição por tempo, a inclinação da reta ou da tangente indica a velocidade; no MRUV, a curva é uma parábola: concavidade para cima, a parábola que sorri, indica aceleração positiva, e concavidade para baixo, a parábola triste, indica aceleração negativa. No gráfico velocidade por tempo, a inclinação indica a aceleração e a **área** sob a curva indica o deslocamento (e, quando não há inversão de sentido, a distância percorrida). Para problemas de encontro, o método é um só: escrever a função horária da posição de cada corpo e **igualar as posições**, resolvendo para o tempo.

Nos lançamentos, vale o **princípio da independência de Galileu**: movimentos perpendiculares entre si são independentes e podem ser analisados separadamente. No lançamento horizontal e no oblíquo, o movimento horizontal é MRU, sem aceleração, e o vertical é MRUV sob a gravidade, com $g = 10\ \mathrm{m/s^2}$ nos exercícios do ENEM. A correnteza de um rio, perpendicular à travessia do barco, não altera o tempo de travessia, porque atua em direção perpendicular. No lançamento oblíquo, a velocidade inicial se decompõe em $v_{0x} = v_0 \cdot \cos\theta$ e $v_{0y} = v_0 \cdot \sin\theta$. Na subida, adotando o sentido para cima como positivo, a aceleração da gravidade entra com sinal negativo, pois se opõe à velocidade vertical. O tempo de subida é metade do tempo total quando o lançamento e a chegada estão na mesma altura; calculado só metade, multiplique por dois. O **alcance máximo**, nessa condição, ocorre com $\theta = 45^{\circ}$, e ângulos complementares, como $30^{\circ}$ e $60^{\circ}$, produzem o mesmo alcance. Ao tocar o solo, a velocidade é a **resultante vetorial** das componentes horizontal e vertical, obtida por Pitágoras, e não a soma escalar delas. Em queda livre ou lançamento vertical, desprezada a resistência do ar, o corpo que sobe retorna ao ponto de partida com velocidade de mesmo módulo e sentido oposto.

No **movimento circular**, o **período** $T$ é o tempo de uma volta completa e a **frequência** $f$ é o número de voltas por unidade de tempo, com $T = \dfrac{1}{f}$. A **velocidade angular** é $\omega = \dfrac{\Delta\theta}{\Delta t}$, e a velocidade linear de um ponto a uma distância $R$ do centro é $v = \omega \cdot R = 2 \cdot \pi \cdot R \cdot f$. Mesmo com módulo constante, a velocidade muda de direção, o que exige **aceleração centrípeta**, perpendicular à velocidade e apontada para o centro, $a_{cp} = \dfrac{v^2}{R} = \omega^2 \cdot R$. A **aceleração tangencial**, paralela à velocidade, só existe quando o módulo da velocidade muda; no movimento circular uniforme, ela é nula e resta apenas a centrípeta.

Nos acoplamentos, é preciso identificar o que é igual. Em rodas fixas num mesmo **eixo solidário**, período, frequência e velocidade angular são iguais, enquanto velocidade linear e aceleração centrípeta são proporcionais ao raio. Em rodas acopladas por **contato** ou por **correia**, a velocidade linear na borda é a mesma; por contato, os sentidos de rotação são opostos, e por correia, o mesmo sentido. Na bicicleta, coroa e catraca, ligadas pela corrente, têm a mesma velocidade linear na borda. Numa roda rolando sem deslizar, combinam-se rotação e translação: no centro, vale só a velocidade de translação. E, num balanço, a resultante centrípeta no ponto mais baixo é a diferença entre tensão e peso, nunca a tensão sozinha.

[[interactive:int-2]]

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM cobra Cinemática em situações reais: tempo de viagem, frenagem para evitar um obstáculo, lançamento de uma bola, travessia de rio, rodas e engrenagens, e leitura de gráficos. Muitas questões pedem interpretação, não conta longa: o que a área do gráfico significa, o que acontece se a velocidade inicial dobra, qual grandeza permanece igual num acoplamento.

A primeira pegadinha é confundir velocidade média com média das velocidades. Se um carro percorre metade do caminho a $40\ \mathrm{km/h}$ e a outra metade a $60\ \mathrm{km/h}$, a velocidade média não é $50\ \mathrm{km/h}$, porque ele passa mais tempo no trecho lento; o correto é dividir a distância total pelo tempo total. A segunda é tratar deslocamento como distância percorrida em trajetórias com ida e volta ou curvas. A terceira é somar escalares componentes perpendiculares: a velocidade ao tocar o solo num lançamento, ou a velocidade de um barco num rio, é resultante vetorial.

A quarta pegadinha envolve sinais: aceleração negativa não é sinônimo de movimento retardado, e, na subida de um lançamento, o sinal da gravidade depende do referencial adotado, não de uma regra decorada. A quinta é dizer que, no movimento circular uniforme, não há aceleração porque a rapidez é constante: há aceleração centrípeta, pois a direção da velocidade muda. Por fim, em acoplamentos, trocar o que é igual: eixo solidário iguala velocidade angular; contato e correia igualam velocidade linear.

[[interactive:int-3]]

## 5. Exemplo Resolvido Passo a Passo

Um carro parte do repouso com aceleração constante de $2\ \mathrm{m/s^2}$ no mesmo instante em que um ônibus, a $10\ \mathrm{m/s}$ constantes e no mesmo sentido, passa por ele. Desconsiderando o instante inicial, após quanto tempo o carro reencontra o ônibus, e com que velocidade?

Passo um: escolha a origem no ponto de partida e o sentido do movimento como positivo. Passo dois: escreva as funções horárias. O ônibus está em MRU: $s_{ônibus} = 10 \cdot t$. O carro está em MRUV, partindo do repouso: $s_{carro} = \dfrac{2 \cdot t^2}{2} = t^2$. Passo três: no reencontro, as posições são iguais, logo $t^2 = 10 \cdot t$, ou seja, $t \cdot (t - 10) = 0$. As soluções são $t = 0$, o instante inicial descartado, e $t = 10\ \mathrm{s}$. Passo quatro: a velocidade do carro nesse instante é $v = v_0 + a \cdot t = 0 + 2 \cdot 10 = 20\ \mathrm{m/s}$, o dobro da velocidade do ônibus.

Confira: em $10\ \mathrm{s}$, o ônibus percorre $100\ \mathrm{m}$ e o carro também, pois $s_{carro} = 10^2 = 100\ \mathrm{m}$. A velocidade média do carro foi $100/10 = 10\ \mathrm{m/s}$, igual à do ônibus, o que combina com $v_m = \dfrac{v_0 + v}{2} = \dfrac{0 + 20}{2} = 10\ \mathrm{m/s}$. Estar no mesmo lugar não significa ter a mesma velocidade: o carro alcança o ônibus justamente porque, no fim, está mais rápido.

## Pontos-chave

- **Referencial:** repouso e movimento dependem do referencial adotado.
- **Deslocamento** é variação de posição e independe da trajetória; **distância percorrida** é o comprimento do caminho.
- **MRU:** $s = s_0 + v \cdot t$. **MRUV:** $v = v_0 + a \cdot t$, $s = s_0 + v_0 \cdot t + \dfrac{a \cdot t^2}{2}$ e $v^2 = v_0^2 + 2 \cdot a \cdot \Delta s$.
- **Gráficos:** em velocidade por tempo, a área é o deslocamento e a inclinação é a aceleração; em posição por tempo do MRUV, a concavidade da parábola indica o sinal da aceleração.
- **Lançamentos:** movimentos perpendiculares são independentes (Galileu); horizontal é MRU, vertical é MRUV; alcance máximo a $45^{\circ}$ na mesma altura.
- **Movimento circular:** $T = \dfrac{1}{f}$, $v = \omega \cdot R$ e $a_{cp} = \dfrac{v^2}{R} = \omega^2 \cdot R$; eixo solidário iguala $\omega$, contato e correia igualam $v$.

## Fontes

- BRASIL. Ministério da Educação. **Base Nacional Comum Curricular**. Brasília: MEC, 2018.
- BRASIL. Instituto Nacional de Estudos e Pesquisas Educacionais Anísio Teixeira. **Matriz de Referência do ENEM: Ciências da Natureza e suas Tecnologias**. Brasília: INEP.
- HALLIDAY, David; RESNICK, Robert; WALKER, Jearl. **Fundamentos de Física: Mecânica**. Rio de Janeiro: LTC.
- HEWITT, Paul G. **Física Conceitual**. Porto Alegre: Bookman.
- TIPLER, Paul A.; MOSCA, Gene. **Física para Cientistas e Engenheiros: Mecânica**. Rio de Janeiro: LTC.
