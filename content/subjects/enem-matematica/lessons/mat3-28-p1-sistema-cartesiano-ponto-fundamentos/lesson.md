# 28.1 - Sistema Cartesiano e Ponto (Fundamentos)

## 1. Intuição e Cenário Real

Para dizer onde fica um assento no cinema, bastam dois números: a fileira e a cadeira. Para localizar um ponto no plano, a ideia é a mesma, e o sistema cartesiano é o acordo que transforma posição em par de números e, reciprocamente, cada par de números em posição. É essa ponte entre geometria e álgebra que funda a geometria analítica.

O sistema é formado por dois eixos perpendiculares que se cruzam na origem: o eixo horizontal das abscissas, chamado eixo $x$, e o eixo vertical das ordenadas, chamado eixo $y$. Cada ponto $P$ do plano recebe um par ordenado $(x, y)$, em que o primeiro número mede o deslocamento horizontal a partir da origem e o segundo, o vertical, ambos com sinal.

![Plano cartesiano com eixos, origem e um ponto marcado no primeiro quadrante](images/sistema-cartesiano-ponto-fundamentos.svg)

Nesta parte apresentamos os elementos do sistema, os quatro quadrantes e seus sinais, os pontos sobre os eixos e as simetrias fundamentais. Parece pouco, mas é a gramática de tudo o que vem depois: distância, ponto médio, reta, circunferência e gráficos de funções falam essa língua.

## 2. Fundamentos Básicos

A origem é o ponto $O = (0, 0)$, interseção dos eixos. O eixo $x$ é o conjunto dos pontos de ordenada zero, da forma $(x, 0)$; o eixo $y$ é o conjunto dos pontos de abscissa zero, da forma $(0, y)$. Um ponto sobre um eixo não pertence a quadrante algum, detalhe que as questões cobram: quadrante é região aberta entre eixos, e quem está sobre a fronteira não está em nenhuma das quatro regiões.

Os quadrantes são numerados no sentido anti-horário a partir da região superior direita. No primeiro quadrante, $x > 0$ e $y > 0$; no segundo, $x < 0$ e $y > 0$; no terceiro, $x < 0$ e $y < 0$; no quarto, $x > 0$ e $y < 0$. Ler os sinais das coordenadas é ler o endereço do ponto: sinal do $x$ diz esquerda ou direita da origem, sinal do $y$ diz abaixo ou acima.

A ordem do par importa: $(2, 3)$ e $(3, 2)$ são pontos diferentes, simétricos em relação à bissetriz dos quadrantes ímpares, a reta $y = x$. Trocar as coordenadas reflete o ponto nessa bissetriz. É por isso que o par se chama ordenado: primeiro a abscissa, depois a ordenada, sempre, como no endereço em que rua e número não podem trocar de lugar.

As distâncias de um ponto aos eixos são os módulos das coordenadas: $P = (x, y)$ dista $|y|$ do eixo $x$ e $|x|$ do eixo $y$, e sua distância à origem é $\sqrt{x^2 + y^2}$, por Pitágoras. Assim, $P = (-3, 4)$ está a $4$ unidades do eixo horizontal, a $3$ do vertical e a $5$ da origem, o triângulo $3$-$4$-$5$ aparecendo já na leitura das coordenadas.

## 3. Aprofundamento Técnico e Mecanismos

As simetrias básicas se leem nas coordenadas. O simétrico de $P = (x, y)$ em relação ao eixo $x$ é $(x, -y)$: mesma abscissa, ordenada oposta. Em relação ao eixo $y$, é $(-x, y)$. Em relação à origem, é $(-x, -y)$, o ponto diametralmente oposto. Em relação à bissetriz $y = x$, é $(y, x)$, a troca das coordenadas. Cada reflexão troca sinais ou posições de forma previsível, sem precisar desenhar.

Transladar um ponto é somar o mesmo vetor às coordenadas: levar $P = (x, y)$ por um deslocamento $(a, b)$ produz $(x + a, y + b)$. É assim que gráficos de funções se deslocam, que mapas são recentrados e que sistemas de coordenadas mudam de origem: se a nova origem é $O' = (a, b)$ nas coordenadas antigas, as novas coordenadas de $P$ são $(x - a, y - b)$. Mudar a origem não muda o ponto, só o seu endereço.

Condições sobre coordenadas descrevem regiões: $x > 0$ é o semiplano à direita do eixo $y$; $y \ge 2$ é o semiplano acima da reta horizontal $y = 2$; $x^2 + y^2 \le 9$ é o disco de raio $3$ centrado na origem. Traduzir desigualdades em regiões do plano é a base dos sistemas de inequações e da programação linear, e começa com essas leituras simples de sinal e de distância.

Também vale registrar as bissetrizes: os pontos com $y = x$ formam a bissetriz dos quadrantes ímpares, e os com $y = -x$, a dos quadrantes pares. Um ponto sobre uma bissetriz tem coordenadas iguais em módulo, e sua distância a cada eixo é a mesma. Reconhecer essas retas especiais acelera questões de simetria e de lugar geométrico.

O sistema cartesiano também admite eixos com escalas diferentes, como nos gráficos de função em que cada unidade horizontal vale um mês e cada unidade vertical vale mil reais. As coordenadas continuam sendo lidas da mesma forma, mas distâncias e ângulos no desenho deixam de corresponder às distâncias reais. É por isso que, em gráficos estatísticos, a inclinação visual de uma reta não deve ser confundida com sua taxa de variação sem considerar as escalas dos dois eixos.

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM, o sistema cartesiano aparece em mapas, malhas, gráficos de funções e localizações em tabuleiros e telas. A questão pode pedir o quadrante de um ponto dado por uma condição, como $ab < 0$ para o ponto $(a, b)$, que indica quadrantes pares, ou a coordenada que falta para um ponto estar sobre um eixo ou sobre uma bissetriz.

As pegadinhas: trocar a ordem do par ordenado; atribuir quadrante a ponto sobre o eixo; confundir distância ao eixo $x$ com a abscissa, quando é o módulo da ordenada; e errar o sinal do simétrico, trocando a coordenada errada. Outra armadilha é a escala: em mapas e gráficos, cada unidade do desenho pode valer vários quilômetros, e ler a coordenada sem a escala erra a distância real.

Também aparecem condições compostas: um ponto no segundo quadrante com coordenadas de mesmo módulo está sobre a bissetriz $y = -x$; um ponto equidistante dos eixos satisfaz $|x| = |y|$. Traduzir a frase geométrica para equação ou desigualdade nas coordenadas é exatamente a habilidade que a geometria analítica treina.

Questões de malha quadriculada exploram coordenadas inteiras e deslocamentos: um robô que anda três casas para a direita e duas para cima a partir de $(1, 1)$ chega a $(4, 3)$, somando o vetor deslocamento às coordenadas iniciais. Sequências de movimentos se compõem somando deslocamentos parciais, e o ponto final independe da ordem dos movimentos, embora o caminho percorrido dependa. Essa leitura vetorial dos deslocamentos prepara todo o trabalho com pontos que vem a seguir.

Um último registro: coordenadas podem ser quaisquer números reais, não apenas inteiros, e é isso que permite ao sistema representar pontos de curvas contínuas, como os de uma circunferência ou do gráfico de uma função. A malha quadriculada é só o caso discreto de uma estrutura contínua, e a passagem do discreto para o contínuo é o que transforma o plano cartesiano em palco de toda a análise de funções.

## 5. Exemplo Resolvido Passo a Passo

Seja $P = (-2, 5)$. Diga o quadrante de $P$, suas distâncias aos eixos e à origem, e os simétricos de $P$ em relação aos eixos e à origem.

Passo um: a abscissa é negativa e a ordenada é positiva, logo $P$ está no segundo quadrante, à esquerda da origem e acima do eixo horizontal. A distância ao eixo $x$ é $|5| = 5$; ao eixo $y$, $|-2| = 2$; e à origem, $\sqrt{(-2)^2 + 5^2} = \sqrt{29} \approx 5{,}39$, por Pitágoras sobre os deslocamentos horizontal e vertical.

Passo dois: o simétrico em relação ao eixo $x$ troca o sinal da ordenada: $(-2, -5)$, no terceiro quadrante. Em relação ao eixo $y$, troca o sinal da abscissa: $(2, 5)$, no primeiro quadrante. Em relação à origem, troca os dois sinais: $(2, -5)$, no quarto quadrante. Cada reflexão muda de quadrante de forma previsível, e conferir os sinais confirma o desenho sem precisar fazê-lo.

## Pontos-chave

- Par ordenado $(x, y)$: primeiro a abscissa, depois a ordenada; trocar a ordem muda o ponto.
- Quadrantes pelos sinais: primeiro $(+, +)$, segundo $(-, +)$, terceiro $(-, -)$, quarto $(+, -)$.
- Ponto sobre um eixo tem uma coordenada zero e não pertence a quadrante algum.
- Distâncias: ao eixo $x$, $|y|$; ao eixo $y$, $|x|$; à origem, $\sqrt{x^2 + y^2}$.
- Simétricos: eixo $x$ troca o sinal de $y$; eixo $y$ troca o de $x$; origem troca os dois.

## Fontes

- IEZZI, Gelson. Fundamentos de Matemática Elementar, volume 3: Trigonometria. São Paulo: Atual.
- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
