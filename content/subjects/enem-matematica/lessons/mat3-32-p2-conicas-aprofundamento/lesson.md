# 32.2 - Cônicas (Aprofundamento)

## 1. Intuição e Cenário Real

Uma órbita planetária não está centrada na origem do nosso papel: o Sol ocupa um foco, e o centro da elipse fica deslocado em relação a ele. Do mesmo modo, uma antena parabólica pode ter o vértice em qualquer ponto do plano. Nesta parte, as cônicas saem da origem: aprendemos a ler centro, vértice, focos e eixos quando a curva está transladada, e a recuperar essa leitura a partir de uma equação expandida, completando quadrados.

![Elipse, hipérbole e parábola com focos e centro deslocado](images/conicas-aprofundamento.svg)

A ideia central é a translação. Substituir $x$ por $x-h$ e $y$ por $y-k$ desloca a curva inteira de modo que o ponto que era a origem passa a ser $(h,k)$. Nada muda na forma: semieixos, distância focal, excentricidade e abertura permanecem os mesmos; mudam apenas as coordenadas de todos os elementos. Quem enxerga a translação resolve a questão em duas linhas, sem expandir nada.

Também entram dois conceitos que organizam a família: a excentricidade $e=c/a$, que mede o quanto a cônica se afasta de uma circunferência, e as assíntotas da hipérbole, retas que os ramos acompanham sem tocar. Com eles, classificar e esboçar qualquer cônica vira leitura de parâmetros, e não desenho no escuro.


## 2. Fundamentos Básicos

A elipse de centro $(h,k)$ e eixo maior horizontal tem equação $\frac{(x-h)^2}{a^2}+\frac{(y-k)^2}{b^2}=1$, com $a>b>0$ e $a^2=b^2+c^2$. Os vértices são $(h\pm a,k)$, os extremos do eixo menor são $(h,k\pm b)$ e os focos são $(h\pm c,k)$. Se o denominador maior acompanha $(y-k)^2$, o eixo maior é vertical e focos e vértices trocam de direção. O denominador maior manda: é ele que indica onde estão os focos.

A hipérbole de centro $(h,k)$ e eixo real horizontal tem equação $\frac{(x-h)^2}{a^2}-\frac{(y-k)^2}{b^2}=1$, com $c^2=a^2+b^2$. Os vértices são $(h\pm a,k)$, os focos $(h\pm c,k)$ e as assíntotas são as retas $y-k=\pm\frac{b}{a}(x-h)$, que passam pelo centro com inclinações opostas. Se o termo positivo é o de $y$, os ramos se abrem para cima e para baixo, e as assíntotas têm inclinações $\pm\frac{a}{b}$.

A parábola de vértice $(h,k)$ e eixo vertical tem equação $(x-h)^2=4p(y-k)$: se $p>0$, abre para cima, com foco $(h,k+p)$ e diretriz $y=k-p$; se $p<0$, abre para baixo. Com eixo horizontal, $(y-k)^2=4p(x-h)$, o foco é $(h+p,k)$ e a diretriz é $x=h-p$. O parâmetro $p$ é a distância do vértice ao foco, e o sinal de $p$ decide o sentido da abertura.

Completar quadrados é a ferramenta que transforma a equação expandida na forma reduzida. Em $x^2-6x$, somamos e subtraímos $9$ para obter $(x-3)^2-9$; o centro aparece no parêntese. O procedimento é sempre o mesmo: agrupar os termos em $x$ e em $y$, completar cada quadrado, passar as constantes para o outro lado e dividir para que o segundo membro vire $1$, no caso de elipse e hipérbole.

Um cuidado adicional é distinguir semieixo de comprimento total: o eixo maior mede $2a$, o menor mede $2b$ e a distância focal mede $2c$. Questões que pedem o comprimento de uma pista oval, a largura máxima de um túnel elíptico ou a distância entre focos esperam o dobro do parâmetro lido na equação. Metade dos erros numéricos nesse tema nasce de entregar $a$ quando a pergunta pede $2a$, ou o contrário, ao montar a equação a partir das medidas do enunciado.


[[interactive:int-1]]

## 3. Aprofundamento Técnico e Mecanismos

A excentricidade $e=\frac{c}{a}$ resume a forma. Na elipse, $0\le e<1$: $e=0$ é a circunferência, e quanto mais perto de $1$, mais achatada e alongada é a elipse. Na hipérbole, $e>1$, e valores maiores indicam ramos mais abertos. Na parábola, $e=1$ por definição, pois todo ponto equidista do foco e da diretriz. Essa escala única explica por que órbitas quase circulares têm excentricidade pequena e trajetórias de cometas hiperbólicos têm excentricidade maior que um.

As assíntotas merecem atenção porque organizam o esboço e aparecem em problemas de aproximação. Para $\frac{x^2}{9}-\frac{y^2}{16}=1$, as assíntotas são $y=\pm\frac{4}{3}x$: longe do centro, cada ramo se aproxima de uma dessas retas sem jamais tocá-la. O retângulo de lados $2a$ e $2b$ centrado na origem tem diagonais sobre as assíntotas, o que dá um método rápido de desenho: traça-se o retângulo, suas diagonais e os ramos tangentes aos lados verticais nos vértices.

A propriedade focal continua valendo após a translação, porque ela é geométrica, não coordenada. Num ponto qualquer da elipse, a soma das distâncias aos focos é $2a$; na hipérbole, o módulo da diferença é $2a$; na parábola, a distância ao foco iguala a distância à diretriz. Problemas que dão um ponto da curva e pedem uma distância focal se resolvem por essa propriedade, sem substituir coordenadas, desde que se conheça $a$ e uma das distâncias.

Também é útil reconhecer a cônica pela equação antes de completá-la: termos quadráticos com o mesmo sinal indicam elipse ou circunferência; sinais opostos indicam hipérbole; apenas um termo quadrático indica parábola. Essa leitura rápida, combinada com completar quadrados, resolve a maioria das questões de identificação e evita o erro de tratar uma hipérbole como elipse só porque os denominadores parecem familiares.

Também vale treinar a leitura inversa: dados centro, um vértice e um foco, reconstruir a equação. Se o centro é $(1,2)$, um vértice é $(6,2)$ e um foco é $(5,2)$, então $a=5$, $c=4$ e $b=3$, e a elipse é $\frac{(x-1)^2}{25}+\frac{(y-2)^2}{9}=1$. Esse caminho inverso aparece em problemas de projeto, em que as medidas físicas são dadas e a equação é o produto pedido.

Nas hipérboles, a abertura dos ramos também se lê na razão $b/a$: quanto maior essa razão, mais inclinadas são as assíntotas e mais abertos os ramos em relação ao eixo real. Em problemas de trajetória ou de diferença de distâncias, essa abertura tem significado físico e pode ser comparada entre duas hipérboles sem desenhar nenhuma delas, apenas comparando as razões entre os semieixos.

Uma aplicação clássica da elipse deslocada é o desenho de arcos e cúpulas: a equação fornece a altura do arco para cada posição horizontal, bastando isolar $y$ e escolher o ramo superior. O mesmo vale para pistas ovais e mesas de bilhar elípticas, em que a propriedade focal garante trajetórias previsíveis da bola entre os focos. Modelar com a equação reduzida transforma o desenho em cálculo direto de medidas.


[[interactive:int-2]]

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM, as cônicas aparecem em órbitas, antenas, espelhos, trajetórias e no desenho de praças e pistas ovais. A questão típica apresenta a equação reduzida e pede centro, focos, vértices ou uma distância; ou apresenta o contexto e pede a equação. Em ambos os casos, o caminho é identificar $a$, $b$, $c$ e o centro, nessa ordem, antes de qualquer conta.

As pegadinhas são previsíveis: trocar $a^2=b^2+c^2$ da elipse por $c^2=a^2+b^2$ da hipérbole; ler o centro com o sinal errado, pois $(x+2)^2$ indica $h=-2$; confundir $a$ com $a^2$, tomando o denominador como semieixo; e colocar os focos sobre o eixo errado quando o denominador maior está sob o termo em $y$. Cada uma dessas trocas produz uma alternativa plausível na prova.

Outra armadilha é o parâmetro da parábola: em $y^2=8x$, temos $4p=8$, logo $p=2$ e o foco é $(2,0)$, não $(8,0)$. E em $x^2=-12y$, $p=-3$, a parábola abre para baixo e a diretriz é $y=3$. Conferir o sinal e dividir por quatro são os dois gestos que separam o acerto do distrator.

Por fim, um roteiro de conferência para qualquer cônica deslocada: identifique o tipo pelos sinais, leia o centro ou vértice com atenção aos sinais, extraia $a$ e $b$ como raízes dos denominadores, calcule $c$ pela relação correta do tipo e só então posicione focos e vértices no eixo certo. Seguir sempre essa ordem transforma questões longas em procedimentos curtos e auditáveis.

Nas parábolas deslocadas de problemas de trajetória, o vértice é o ponto extremo e o parâmetro $p$ se relaciona com a abertura da curva: $p$ pequeno significa parábola estreita e foco perto do vértice. Comparar aberturas por $p$, sem desenhar, ajuda a escolher entre alternativas que apresentam equações parecidas com coeficientes diferentes.


## 5. Exemplo Resolvido Passo a Passo

Identifique a cônica $4x^2+9y^2-8x+36y+4=0$ e seus elementos. Passo um: agrupamos e completamos quadrados: $4(x^2-2x)+9(y^2+4y)=-4$, ou seja, $4[(x-1)^2-1]+9[(y+2)^2-4]=-4$. Passo dois: $4(x-1)^2+9(y+2)^2=36$, e dividindo por $36$, $\frac{(x-1)^2}{9}+\frac{(y+2)^2}{4}=1$. É uma elipse de centro $(1,-2)$, com $a=3$, $b=2$ e eixo maior horizontal.

Passo três: $c^2=a^2-b^2=9-4=5$, logo $c=\sqrt{5}$ e os focos são $(1\pm\sqrt{5},-2)$. Os vértices do eixo maior são $(4,-2)$ e $(-2,-2)$; os do eixo menor, $(1,0)$ e $(1,-4)$. A excentricidade é $e=\frac{\sqrt{5}}{3}\approx0{,}75$, uma elipse moderadamente achatada. A soma das distâncias de qualquer ponto da curva aos focos vale $2a=6$, conferindo a propriedade focal.


[[interactive:int-3]]

## Pontos-chave

- Translação: $(x-h)$ e $(y-k)$ deslocam a cônica para o centro ou vértice $(h,k)$, sem mudar a forma.
- Elipse: $a^2=b^2+c^2$ e $e=c/a<1$; o denominador maior indica o eixo dos focos.
- Hipérbole: $c^2=a^2+b^2$, $e>1$ e assíntotas $y-k=\pm\frac{b}{a}(x-h)$ no caso horizontal.
- Parábola: $(x-h)^2=4p(y-k)$ ou $(y-k)^2=4p(x-h)$; foco a $|p|$ do vértice, diretriz do lado oposto.
- Completar quadrados transforma a equação expandida na reduzida e revela centro, semieixos e focos.

## Fontes

- IEZZI, Gelson et al. Fundamentos de Matemática Elementar. São Paulo: Atual.
- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
