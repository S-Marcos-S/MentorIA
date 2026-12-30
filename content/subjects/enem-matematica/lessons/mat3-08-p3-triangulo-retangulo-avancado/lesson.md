# 8.3 - Triângulo Retângulo (Avançado)

## 1. Intuição e Cenário Real

Um observador mede o ângulo sob o qual enxerga o topo de um prédio, uma rampa precisa vencer um desnível respeitando a inclinação máxima de acessibilidade, um avião sobe mantendo um ângulo constante com a horizontal. Nessas situações, o triângulo retângulo aparece com um ângulo conhecido e um lado conhecido, e a pergunta é pelo lado que falta. É o uso mais aplicado da trigonometria elementar, e o ENEM o explora com dados reais de rampas, escadas, telhados e trajetórias.

Dois ângulos merecem nome próprio. O **ângulo de elevação** é o ângulo entre a linha horizontal do observador e a linha de visada para um ponto acima dela. O **ângulo de depressão** é o ângulo entre a horizontal e a visada para um ponto abaixo. Como as horizontais do observador e do objeto são paralelas, o ângulo de depressão de quem está no topo iguala o ângulo de elevação de quem está embaixo, pelos ângulos alternos internos. Essa igualdade simples destrava muitos enunciados.

![Triângulo retângulo com ângulo de elevação, altura e distância horizontal](images/triangulo-retangulo.svg)

Nesta parte, tratamos de elevação e depressão, inclinação de rampas, as identidades $\operatorname{sen}^2\theta + \cos^2\theta = 1$ e $\operatorname{tg}\theta = \dfrac{\operatorname{sen}\theta}{\cos\theta}$, e dos problemas compostos em que dois triângulos retângulos compartilham uma altura ou uma distância. O objetivo é montar a equação certa antes de qualquer conta.

## 2. Fundamentos Básicos

No triângulo de elevação, a distância horizontal do observador ao objeto é o cateto adjacente ao ângulo, e a altura do objeto acima do nível dos olhos é o cateto oposto. Portanto, $\operatorname{tg}\theta = \dfrac{\text{altura}}{\text{distância}}$, ou seja, altura igual a distância vezes tangente do ângulo. Se o enunciado pede a distância inclinada, a linha de visada, ela é a hipotenusa e entra o seno ou o cosseno: $\operatorname{sen}\theta = \dfrac{\text{altura}}{\text{visada}}$ e $\cos\theta = \dfrac{\text{distância}}{\text{visada}}$.

A escolha da razão segue um roteiro de três perguntas. Qual é o ângulo de referência? Quais lados aparecem, o conhecido e o procurado? Qual razão liga exatamente esses dois lados? Quem responde às três perguntas no desenho raramente erra; quem escolhe a razão pela memória da última questão erra com frequência. Some-se a isso o cuidado com a altura dos olhos do observador, que quase sempre precisa ser somada ao resultado, pois o triângulo mede apenas a altura acima do nível da visada horizontal.

A **inclinação** de uma rampa é a razão entre a subida vertical e o avanço horizontal, exatamente a tangente do ângulo com a horizontal, frequentemente expressa em porcentagem. Uma rampa de inclinação de $8{,}33\%$ sobe $1$ metro a cada $12$ metros de avanço, proporção clássica das normas de acessibilidade. Repare que o denominador é o avanço horizontal, não o comprimento inclinado da rampa; trocar um pelo outro é a pegadinha favorita das questões de acessibilidade, e a diferença, embora pequena em rampas suaves, muda a alternativa.

As duas identidades fundamentais amarram as razões entre si. Dividindo Pitágoras, $b^2 + c^2 = a^2$, por $a^2$, obtemos $\left(\dfrac{b}{a}\right)^2 + \left(\dfrac{c}{a}\right)^2 = 1$, isto é:

$$\operatorname{sen}^2\theta + \cos^2\theta = 1.$$

E dividindo seno por cosseno, os denominadores se cancelam e sobra a tangente: $\operatorname{tg}\theta = \dfrac{\operatorname{sen}\theta}{\cos\theta}$. Com as duas, conhecido o seno de um ângulo agudo, achamos o cosseno pela raiz de um menos o quadrado do seno, e depois a tangente pela divisão, sem desenhar triângulo nenhum. São as ferramentas que preparam o terreno para o círculo trigonométrico.

## 3. Aprofundamento Técnico e Mecanismos

O problema composto mais comum envolve dois observadores, ou um mesmo observador em duas posições, enxergando o topo de um objeto sob ângulos diferentes. A altura desconhecida $h$ aparece nos dois triângulos: de cada posição, a distância até a base é $h$ dividido pela tangente do ângulo correspondente. Se as posições estão do mesmo lado, a diferença das distâncias é o deslocamento conhecido; se estão em lados opostos, a soma das distâncias é a separação total. Igualando ou somando as expressões, monta-se uma equação de primeiro grau em $h$, e o problema inteiro vira álgebra elementar.

Outro clássico é o objeto que se aproxima ou se afasta mantendo altura, como um avião em voo horizontal ou uma nuvem: dois ângulos de elevação em instantes diferentes fornecem duas distâncias horizontais, e a diferença entre elas, dividida pelo tempo, dá a velocidade. A estrutura é a mesma dos dois observadores, apenas com o relógio entrando no enunciado. Reconhecer a estrutura por trás da história é o que separa a resolução rápida da tentativa e erro.

Também é preciso dominar os ângulos notáveis dentro dessas histórias. Com ângulo de $45^\circ$, altura e distância se igualam, pois a tangente vale $1$. Com $30^\circ$, a altura é a distância vezes $\dfrac{\sqrt{3}}{3}$; com $60^\circ$, a altura é a distância vezes $\sqrt{3}$. Quando o enunciado fornece aproximações como $\sqrt{3} \approx 1{,}7$, use o valor dado e só arredonde no fim, para não acumular erro nas etapas intermediárias. E quando ele fornece seno e cosseno aproximados de um ângulo não notável, monte a proporção e confie nos dados, sem tentar recuperar o ângulo.

Por fim, a sombra projetada pelo Sol é um triângulo retângulo disfarçado: o objeto vertical é um cateto, a sombra no chão é o outro, e o raio de Sol é a hipotenusa. Objetos diferentes, no mesmo instante, formam triângulos semelhantes, e a razão entre altura e sombra é a mesma para todos, a tangente da altura do Sol. É assim que se mede a altura de um prédio com a sombra de uma vareta, problema que o ENEM já cobrou em várias roupagens.

## 4. Como o ENEM Cobra e Pegadinhas

As questões avançadas de triângulo retângulo no ENEM misturam trigonometria com interpretação: norma de acessibilidade, inclinação de telhado, ângulo de subida de avião, sombra ao meio-dia. O desenho raramente vem pronto, e os dados chegam em unidades mistas, com alturas de olhos, desníveis e distâncias que precisam ser combinados antes da conta. Ler o enunciado desenhando é metade da solução.

As pegadinhas recorrentes são: esquecer de somar a altura dos olhos do observador; usar o comprimento inclinado da rampa como denominador da inclinação; trocar ângulo de elevação com o ângulo em relação à vertical; e aplicar tangente quando o lado conhecido é a hipotenusa, caso em que mandam seno e cosseno. Outra é tratar porcentagem de inclinação como ângulo em graus: inclinação de $100\%$ corresponde a $45^\circ$, não a $90^\circ$, porque a tangente de $45^\circ$ vale $1$.

Também é comum a alternativa errada ser o resultado de usar o ângulo complementar, trocando seno com cosseno. O teste de sanidade ajuda: ângulo de elevação pequeno implica altura bem menor que a distância; ângulo perto de $45^\circ$ implica valores próximos; ângulo grande implica altura maior que a distância. Se o resultado contraria essa intuição, a razão escolhida provavelmente foi a inversa.

## 5. Exemplo Resolvido Passo a Passo

De um ponto no solo, a $30$ metros da base de um prédio, um observador enxerga o topo sob ângulo de elevação de $30^\circ$. Desprezando a altura dos olhos e usando $\sqrt{3} \approx 1{,}7$, qual é a altura aproximada do prédio? E se o observador caminhar até enxergar o topo sob $45^\circ$, a que distância da base ele estará?

Passo um: no triângulo, a distância de $30$ metros é o cateto adjacente ao ângulo de $30^\circ$ e a altura $h$ é o cateto oposto. Logo, $\operatorname{tg}30^\circ = \dfrac{h}{30}$, ou seja, $h = 30 \cdot \dfrac{\sqrt{3}}{3} = 10\sqrt{3} \approx 17$ metros.

Passo dois: com ângulo de $45^\circ$, a tangente vale $1$, então altura e distância se igualam. Como a altura continua sendo aproximadamente $17$ metros, o observador estará a cerca de $17$ metros da base, tendo caminhado aproximadamente $13$ metros em direção ao prédio. Repare como o segundo triângulo dispensa nova conta de tangente: basta reconhecer que, a $45^\circ$, os catetos são iguais.

## Pontos-chave

- Ângulo de elevação e de depressão são medidos a partir da horizontal; depressão de um lado iguala elevação do outro.
- Altura igual a distância horizontal vezes tangente do ângulo de elevação; some a altura dos olhos quando ela for dada.
- Inclinação da rampa é subida sobre avanço horizontal, a tangente do ângulo, muitas vezes em porcentagem.
- Identidades: $\operatorname{sen}^2\theta + \cos^2\theta = 1$ e $\operatorname{tg}\theta = \dfrac{\operatorname{sen}\theta}{\cos\theta}$.
- Dois triângulos com altura comum: escreva cada distância em função de $h$ e use a soma ou a diferença conhecida.

## Fontes

- DOLCE, Osvaldo; POMPEO, José Nicolau. Fundamentos de Matemática Elementar, volume 9: Geometria Plana. São Paulo: Atual.
- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- LIMA, Elon Lages; CARVALHO, Paulo Cezar Pinto; WAGNER, Eduardo; MORGADO, Augusto César. A Matemática do Ensino Médio, volume 2. Rio de Janeiro: SBM.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
