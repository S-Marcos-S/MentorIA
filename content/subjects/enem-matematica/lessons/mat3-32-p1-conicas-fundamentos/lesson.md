# 32.1 - Cônicas (Fundamentos)

## 1. Intuição e Cenário Real

Corte um cone duplo com um plano e a curva da borda do corte é uma cônica: perpendicular ao eixo, uma circunferência; inclinado cortando uma só folha, uma elipse; paralelo a uma geratriz, uma parábola; cortando as duas folhas, uma hipérbole. Essas curvas governam órbitas de planetas, antenas parabólicas, espelhos de telescópios e trajetórias de cometas, muito além do desenho no papel.

Na geometria analítica, cada cônica é definida por distâncias a pontos especiais chamados focos, ou a um foco e uma reta diretriz. Como fizemos com reta e circunferência, traduzimos a definição geométrica para coordenadas e obtemos equações de segundo grau cuja forma revela a curva, seus vértices, focos e eixos de simetria numa leitura direta.

![Diagrama de cônicas com os elementos principais da aula](images/conicas-fundamentos.svg)

Nesta parte de fundamentos, apresentamos as três definições focais, as equações reduzidas com centro ou vértice na origem, os elementos de cada curva, as relações entre os parâmetros $a$, $b$ e $c$ e a excentricidade, o número que classifica as cônicas e mede o quanto cada uma se afasta de ser uma circunferência.

## 2. Fundamentos Básicos

A elipse é o lugar dos pontos cuja soma das distâncias a dois focos $F_1$ e $F_2$ é constante e igual a $2a$, maior que a distância focal $2c$ entre os focos. Com centro na origem e focos sobre o eixo $x$, sua equação reduzida é $\dfrac{x^2}{a^2} + \dfrac{y^2}{b^2} = 1$, com $a > b$, vértices $(\pm a, 0)$ e $(0, \pm b)$, focos $(\pm c, 0)$ e a relação $a^2 = b^2 + c^2$.

A hipérbole é o lugar dos pontos cujo módulo da diferença das distâncias aos dois focos é constante e igual a $2a$, menor que a distância focal $2c$. Com centro na origem e focos sobre o eixo $x$, a equação é $\dfrac{x^2}{a^2} - \dfrac{y^2}{b^2} = 1$, com vértices $(\pm a, 0)$, focos $(\pm c, 0)$, relação $c^2 = a^2 + b^2$ e assíntotas $y = \pm\dfrac{b}{a}x$, retas das quais os ramos se aproximam sem tocar.

A parábola é o lugar dos pontos equidistantes de um foco $F$ e de uma reta diretriz que não passa por ele. Com vértice na origem e eixo de simetria horizontal, a equação é $y^2 = 4px$, com foco $(p, 0)$ e diretriz $x = -p$; com eixo vertical, $x^2 = 4py$, foco $(0, p)$ e diretriz $y = -p$. O sinal de $p$ decide o sentido de abertura da curva.

A excentricidade $e = \dfrac{c}{a}$ classifica as cônicas de dois focos: na elipse, $0 \le e < 1$, com $e = 0$ na circunferência, quando os focos coincidem no centro; na parábola, $e = 1$; na hipérbole, $e > 1$. Quanto maior a excentricidade da elipse, mais achatada ela é; órbitas quase circulares têm excentricidade próxima de zero, e cometas alongados, próxima de um.

[[interactive:int-1]]

## 3. Aprofundamento Técnico e Mecanismos

Reconhecer a cônica pela equação, sem termo em $xy$, é ler os sinais dos termos quadráticos: coeficientes de $x^2$ e $y^2$ iguais e de mesmo sinal indicam circunferência; mesmo sinal e valores diferentes, elipse; sinais opostos, hipérbole; apenas um termo quadrático, parábola. Essa leitura rápida classifica a curva antes de completar quadrados para achar centro, vértices e focos com precisão.

Na elipse, o maior denominador da forma reduzida indica a direção do eixo maior e onde estão os focos: se $a^2$ está sob $x^2$, os focos estão no eixo $x$; se está sob $y^2$, estão no eixo $y$, e a equação se escreve $\dfrac{x^2}{b^2} + \dfrac{y^2}{a^2} = 1$. O parâmetro $a$ é sempre o semieixo maior, e confundi-lo com o denominador do $x$ é o erro clássico de leitura.

Na hipérbole, quem manda é o sinal: o termo positivo da forma reduzida indica a direção dos ramos e dos focos. Se o termo em $y^2$ é o positivo, a equação é $\dfrac{y^2}{a^2} - \dfrac{x^2}{b^2} = 1$, com vértices e focos sobre o eixo $y$ e assíntotas $y = \pm\dfrac{a}{b}x$. O parâmetro $a$ fica sempre sob o termo positivo, nunca sob o negativo.

A propriedade óptica das cônicas explica suas aplicações: raios paralelos ao eixo de uma parábola refletem-se todos para o foco, princípio das antenas e dos faróis; na elipse, um raio saído de um foco reflete-se para o outro foco, princípio das salas de sussurro e de certos espelhos. A definição por distâncias e o comportamento da luz são duas faces da mesma geometria focal.

Transladar uma cônica é trocar $x$ por $x - x_0$ e $y$ por $y - y_0$ na equação reduzida, deslocando centro ou vértice para $(x_0, y_0)$ sem deformar a curva. Completar quadrados na forma geral recupera essa escrita transladada, exatamente como fizemos com a circunferência, que é o caso particular de elipse com semieixos iguais e excentricidade zero.

[[interactive:int-2]]

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM, as cônicas aparecem em órbitas elípticas de planetas e satélites, antenas parabólicas com foco onde fica o receptor, e equações para reconhecer a curva e seus elementos. A questão costuma dar a equação reduzida e pedir focos, vértices ou excentricidade, ou dar os focos e um eixo e pedir a equação. Ler $a$, $b$ e $c$ com as relações certas resolve esses itens.

As pegadinhas: trocar as relações $a^2 = b^2 + c^2$ da elipse e $c^2 = a^2 + b^2$ da hipérbole, que diferem por qual parâmetro é o maior; ler $a$ como raiz do denominador errado quando o eixo maior é vertical; e esquecer que os denominadores são quadrados, entregando $a$ igual ao denominador em vez de sua raiz quadrada. Cada troca tem alternativa pronta esperando.

Outra armadilha é a parábola da função quadrática confundida com a definição focal: o gráfico de $y = ax^2 + bx + c$ é uma parábola de eixo vertical, e seu foco não é o vértice, mas um ponto deslocado dele ao longo do eixo. Questões de antena pedem a posição do receptor no foco, calculada a partir da equação da curva, e não o ponto mais baixo dela.

Em órbitas, o Sol ocupa um dos focos da elipse, não o centro, e a excentricidade mede o achatamento da trajetória. Questões de astronomia no ENEM exploram exatamente isso: distância máxima e mínima do planeta ao Sol são $a + c$ e $a - c$, lidas dos parâmetros da elipse ao longo do eixo maior, sem nenhuma conta adicional de física.

Um cuidado de leitura é que $a$, $b$ e $c$ não têm o mesmo papel nas duas cônicas de dois focos: na elipse, $a$ é o maior dos três; na hipérbole, $c$ é o maior. Antes de aplicar qualquer relação, vale perguntar qual parâmetro deve ser o maior na curva em questão, pois essa pergunta simples decide se a conta é uma soma ou uma diferença de quadrados e evita o erro mais comum do tema.

## 5. Exemplo Resolvido Passo a Passo

Determine os elementos da elipse $\dfrac{x^2}{25} + \dfrac{y^2}{9} = 1$: semieixos, focos, vértices e excentricidade. Passo um: os denominadores são $a^2 = 25$ e $b^2 = 9$, logo $a = 5$ e $b = 3$, extraindo as raízes quadradas. Como o maior denominador está sob $x^2$, o eixo maior é horizontal e os focos estão sobre o eixo $x$, simétricos em relação à origem.

Passo dois: a relação da elipse é $a^2 = b^2 + c^2$, portanto $25 = 9 + c^2$ e $c^2 = 16$, donde $c = 4$. Os focos são $(4, 0)$ e $(-4, 0)$, a distância focal é $2c = 8$ e os vértices são $(5, 0)$, $(-5, 0)$, $(0, 3)$ e $(0, -3)$, extremos dos eixos maior e menor da curva desenhada no plano.

Passo três: a excentricidade é $e = \dfrac{c}{a} = \dfrac{4}{5} = 0{,}8$, menor que um como manda a elipse, e relativamente alta, indicando uma elipse bem achatada. Conferindo a definição num vértice: as distâncias de $(5, 0)$ aos focos são $1$ e $9$, cuja soma é $10 = 2a$, exatamente a constante que define a curva.

[[interactive:int-3]]

## Pontos-chave

- Elipse: soma das distâncias aos focos igual a $2a$; $\dfrac{x^2}{a^2} + \dfrac{y^2}{b^2} = 1$, $a^2 = b^2 + c^2$.
- Hipérbole: módulo da diferença igual a $2a$; $\dfrac{x^2}{a^2} - \dfrac{y^2}{b^2} = 1$, $c^2 = a^2 + b^2$.
- Parábola: equidistância a foco e diretriz; $y^2 = 4px$ ou $x^2 = 4py$ conforme o eixo.
- Excentricidade $e = \dfrac{c}{a}$: menor que um elipse, igual a um parábola, maior hipérbole.
- Sinais dos termos quadráticos classificam a cônica antes de completar quadrados.

## Fontes

- IEZZI, Gelson. Fundamentos de Matemática Elementar, volume 7: Geometria Analítica. São Paulo: Atual.
- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- LIMA, Elon Lages. Coordenadas no Plano. Rio de Janeiro: Sociedade Brasileira de Matemática.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
