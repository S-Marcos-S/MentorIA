# 21.1 - Trigonometria no Triângulo Retângulo (Fundamentos)

## 1. Intuição e Cenário Real

Como medir a altura de um prédio sem subir nele? Basta medir a sombra, ou afastar-se uma distância conhecida e medir o ângulo sob o qual se enxerga o topo. A **trigonometria no triângulo retângulo** é a ferramenta que transforma ângulo e distância em altura, largura e inclinação. Escada encostada na parede, rampa de acesso, cabo de sustentação, trajetória de um avião decolando: todos esses cenários escondem um triângulo retângulo esperando para ser desenhado.

A ideia central é a **razão entre lados**. Triângulos retângulos com o mesmo ângulo agudo são semelhantes, portanto as razões entre lados correspondentes são iguais, qualquer que seja o tamanho do triângulo. É por isso que o seno de $30^{\circ}$ é sempre $\dfrac{1}{2}$, num triângulo de centímetros ou de quilômetros: a razão depende só do ângulo, nunca da escala. Essa invariância é o que torna a trigonometria uma tabela de ângulos, e não de triângulos.

Nesta parte definimos seno, cosseno e tangente de um ângulo agudo, aprendemos a nomear os catetos em relação ao ângulo escolhido, derivamos os valores dos ângulos notáveis de $30^{\circ}$, $45^{\circ}$ e $60^{\circ}$ a partir de dois desenhos simples e resolvemos os primeiros problemas de altura, sombra e rampa. O hábito que queremos criar é um só: desenhar o triângulo, marcar o ângulo de referência e só então escolher a razão.

![Diagrama de um triângulo retângulo com hipotenusa, cateto oposto e cateto adjacente ao ângulo θ](images/trigonometria-triangulo-retangulo-fundamentos.svg)

## 2. Fundamentos Básicos

Num triângulo retângulo, a **hipotenusa** é o lado oposto ao ângulo reto, sempre o maior lado. Os outros dois são os **catetos**, e os nomes deles dependem do ângulo agudo de referência $\theta$: o **cateto oposto** fica em frente a $\theta$, sem tocar seu vértice; o **cateto adjacente** forma o ângulo $\theta$ junto com a hipotenusa. Trocando o ângulo de referência para o outro ângulo agudo, oposto e adjacente trocam de papel, mas a hipotenusa continua a mesma. Nomear os lados sem antes escolher o ângulo é a origem de metade dos erros.

As três razões fundamentais são: $\sen\theta=\dfrac{\text{cateto oposto}}{\text{hipotenusa}}$, $\cos\theta=\dfrac{\text{cateto adjacente}}{\text{hipotenusa}}$ e $\operatorname{tg}\theta=\dfrac{\text{cateto oposto}}{\text{cateto adjacente}}$. A mnemônica em português ajuda: **sen**o é **o**posto sobre **h**ipotenusa, **cos**seno é **a**djacente sobre **h**ipotenusa, **t**an**g**ente é **o**posto sobre **a**djacente. Repare que seno e cosseno de ângulo agudo estão sempre entre $0$ e $1$, pois o cateto é menor que a hipotenusa; a tangente, ao contrário, pode ser qualquer número positivo.

Os **ângulos notáveis** têm valores exatos que saem de dois desenhos. O de $45^{\circ}$ vem do triângulo retângulo isósceles de catetos $1$ e hipotenusa $\sqrt{2}$: $\sen 45^{\circ}=\cos 45^{\circ}=\dfrac{\sqrt{2}}{2}$ e $\operatorname{tg}45^{\circ}=1$. Os de $30^{\circ}$ e $60^{\circ}$ vêm do triângulo equilátero de lado $2$ cortado ao meio pela altura: hipotenusa $2$, cateto menor $1$, cateto maior $\sqrt{3}$. Daí $\sen 30^{\circ}=\dfrac{1}{2}$, $\cos 30^{\circ}=\dfrac{\sqrt{3}}{2}$, $\operatorname{tg}30^{\circ}=\dfrac{\sqrt{3}}{3}$, e os valores de $60^{\circ}$ com seno e cosseno trocados e $\operatorname{tg}60^{\circ}=\sqrt{3}$.

Resolver um triângulo retângulo é encontrar lados e ângulos desconhecidos a partir dos conhecidos. Com um ângulo agudo e um lado, as razões fornecem os outros lados: o oposto é a hipotenusa vezes o seno, o adjacente é a hipotenusa vezes o cosseno, e entre catetos manda a tangente. Com dois lados, o teorema de Pitágoras fornece o terceiro e as razões fornecem os ângulos. Os dois ângulos agudos são complementares, somam $90^{\circ}$, de modo que conhecer um é conhecer o outro.

## 3. Aprofundamento Técnico e Mecanismos

A escolha da razão segue um critério simples: use a razão que envolve o lado conhecido, o lado procurado e o ângulo conhecido. Oposto e hipotenusa pedem seno; adjacente e hipotenusa, cosseno; oposto e adjacente, tangente. Em problemas de altura com distância horizontal conhecida, quase sempre é a tangente, porque a altura é o cateto oposto e a distância é o adjacente. Em problemas de escada e cabo, em que o comprimento inclinado é conhecido, entram seno e cosseno com a hipotenusa.

Os **ângulos de elevação e depressão** são medidos em relação à horizontal: elevação, olhando para cima; depressão, olhando para baixo. A linha de visão é a hipotenusa do triângulo, a distância horizontal é um cateto e a diferença de altura é o outro. Um detalhe que as questões cobram sem avisar: a altura dos olhos do observador, ou do instrumento, soma-se ao cateto calculado. Esquecer esse metro e meio é perder a questão depois de acertar toda a trigonometria.

A sombra de um poste também forma triângulo retângulo: o poste é o cateto vertical, a sombra é o cateto horizontal e o raio de sol é a hipotenusa, com o ângulo de incidência no topo da sombra. Se dois objetos estão sob o mesmo sol, os triângulos são semelhantes e as alturas são proporcionais às sombras, sem precisar do ângulo. É o método clássico de Tales para medir a pirâmide, e continua sendo o caminho mais curto quando a questão fornece duas sombras.

Em rampas e inclinações, a tangente é a razão entre a subida vertical e o avanço horizontal. Uma rampa que sobe $1$ m a cada $12$ m horizontais tem tangente $\dfrac{1}{12}$, inclinação de aproximadamente $8{,}3\%$ e ângulo de cerca de $4{,}8^{\circ}$. Atenção à diferença entre o comprimento da rampa, que é a hipotenusa, e seu avanço horizontal, que é o cateto: em inclinações pequenas os dois são quase iguais, mas a questão pode cobrar exatamente essa diferença.

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM, trigonometria no triângulo retângulo aparece em altura de prédio e de árvore, largura de rio, inclinação de rampa e de telhado, escada, cabo, sombra e ângulo de visão. A questão costuma fornecer os valores aproximados de seno, cosseno ou tangente do ângulo envolvido, quando ele não é notável. O trabalho do candidato é modelar: desenhar o triângulo, identificar o ângulo e os lados, montar a razão e resolver a equação, conferindo as unidades no caminho.

As pegadinhas mais frequentes: trocar oposto e adjacente ao mudar o ângulo de referência; usar seno onde a razão certa é tangente, por não perceber que a hipotenusa não é conhecida nem pedida; esquecer a altura do observador; confundir o comprimento da rampa com o avanço horizontal; e tratar a tangente como se também estivesse limitada a $1$, como seno e cosseno. Outra é aproximar $\sqrt{3}$ por $1{,}7$ cedo demais e perder a alternativa por arredondamento: mantenha o símbolo até o fim.

Também é comum a questão esconder o triângulo: a diagonal de um retângulo, a altura de um triângulo isósceles, o apótema de um polígono regular e a seção de um sólido são triângulos retângulos disfarçados. Quem procura o ângulo reto escondido na figura ganha o problema; quem espera o triângulo desenhado e rotulado fica sem caminho. Desenhar a altura ou a diagonal auxiliar é, muitas vezes, a resolução inteira.

## 5. Exemplo Resolvido Passo a Passo

Um observador a $30$ m da base de um prédio enxerga o topo sob um ângulo de elevação de $30^{\circ}$. Seus olhos estão a $1{,}6$ m do solo. Qual é a altura do prédio? Passo um: desenhar o triângulo. A distância horizontal de $30$ m é o cateto adjacente ao ângulo de $30^{\circ}$; a altura do prédio acima dos olhos do observador é o cateto oposto, que chamaremos de $h$. A razão que liga oposto e adjacente é a tangente.

Passo dois: montar e resolver. $\operatorname{tg}30^{\circ}=\dfrac{h}{30}$, logo $h=30\cdot\dfrac{\sqrt{3}}{3}=10\sqrt{3}$ m, aproximadamente $17{,}3$ m. Passo três: somar a altura dos olhos, como o enunciado exige: a altura total do prédio é $10\sqrt{3}+1{,}6$ m, cerca de $18{,}9$ m. Quem para no passo dois entrega a altura acima dos olhos, não a do prédio, e cai na alternativa feita para esse esquecimento.

Conferência de sanidade: com ângulo de $45^{\circ}$, a altura acima dos olhos igualaria a distância, $30$ m; com $30^{\circ}$, ela deve ser bem menor, e $17{,}3$ m é plausível. Esse teste com o ângulo de $45^{\circ}$, em que oposto e adjacente se igualam, é um termômetro rápido para qualquer problema de altura e distância. O roteiro ficou: desenhar, nomear os lados em relação ao ângulo, escolher a razão pelos lados envolvidos e somar o que o cenário pede.

## Pontos-chave

- $\sen\theta=\dfrac{\text{oposto}}{\text{hipotenusa}}$, $\cos\theta=\dfrac{\text{adjacente}}{\text{hipotenusa}}$, $\operatorname{tg}\theta=\dfrac{\text{oposto}}{\text{adjacente}}$.
- Oposto e adjacente dependem do ângulo de referência; a hipotenusa é sempre o lado oposto ao ângulo reto.
- As razões dependem só do ângulo, por semelhança: seno de $30^{\circ}$ é $\dfrac{1}{2}$ em qualquer escala.
- Notáveis: $30^{\circ}$ e $60^{\circ}$ do equilátero cortado ao meio; $45^{\circ}$ do isósceles retângulo.
- Escolha a razão pelos lados conhecido e procurado; altura com distância horizontal quase sempre é tangente.
- Some a altura dos olhos do observador e distinga comprimento da rampa de avanço horizontal.

## Fontes

- IEZZI, Gelson. Fundamentos de Matemática Elementar, volume 3: Trigonometria. São Paulo: Atual.
- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
