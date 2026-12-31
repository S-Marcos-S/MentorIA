# 24.1 - Função Tangente e Cotangente (Fundamentos)

## 1. Intuição e Cenário Real

A sombra de um poste ao entardecer cresce sem limite aparente: quando o Sol se aproxima do horizonte, poucos graus de descida esticam a sombra por metros e metros. Essa explosão de crescimento é a assinatura da **função tangente**, que, ao contrário do seno e do cosseno, não oscila entre teto e piso: ela dispara para o infinito perto de certos arcos e recomeça do outro lado.

A tangente nasce como quociente, $\operatorname{tg} x = \dfrac{\operatorname{sen} x}{\cos x}$, e a **cotangente** como o quociente inverso, $\operatorname{cotg} x = \dfrac{\cos x}{\operatorname{sen} x}$. Por serem quocientes, elas herdam uma restrição que seno e cosseno não têm: o denominador não pode ser zero. É essa restrição que fura o domínio, cria as **assíntotas verticais** do gráfico e muda completamente o comportamento das duas funções.

Nesta parte definimos as duas funções, determinamos domínio, imagem e período, desenhamos os gráficos ramo a ramo, organizamos sinais, paridade e valores notáveis, e entendemos por que o período delas é metade do período do seno e do cosseno.

![Gráficos da tangente crescente e da cotangente decrescente, com assíntotas verticais](images/funcao-tangente-cotangente-fundamentos.svg)

## 2. Fundamentos Básicos

A **função tangente** é definida por $\operatorname{tg} x = \dfrac{\operatorname{sen} x}{\cos x}$ para todo $x$ com $\cos x \neq 0$. Seu domínio é, portanto, $\mathbb{R}$ menos os arcos $\dfrac{\pi}{2} + k\pi$, com $k$ inteiro, onde o cosseno se anula. No ciclo, a tangente é a ordenada do ponto em que a reta do arco encontra a reta vertical $x = 1$, o chamado eixo das tangentes: quando o arco se aproxima de $\dfrac{\pi}{2}$, essa interseção foge para cima sem limite, e é por isso que a tangente cresce além de qualquer valor.

A **função cotangente** é definida por $\operatorname{cotg} x = \dfrac{\cos x}{\operatorname{sen} x}$ para todo $x$ com $\operatorname{sen} x \neq 0$. Seu domínio exclui os múltiplos de $\pi$, $x = k\pi$, onde o seno se anula. No ciclo, a cotangente é a abscissa do ponto em que a reta do arco encontra a reta horizontal $y = 1$, o eixo das cotangentes. Onde a tangente tem zeros, a cotangente tem assíntotas, e onde a tangente tem assíntotas, a cotangente tem zeros: as duas se complementam.

A imagem das duas funções é todo o conjunto dos reais, $\mathbb{R}$: perto de uma assíntota, os valores crescem sem limite em módulo, e no meio do ramo eles passam por todos os valores intermediários. Não há máximo, não há mínimo e, consequentemente, **não há amplitude** para tangente e cotangente. Falar em amplitude dessas funções é um erro conceitual que a prova adora punir.

O período das duas é $\pi$, metade do período do seno e do cosseno. A razão é que, após meia volta, seno e cosseno trocam ambos de sinal, e o quociente fica igual: $\operatorname{tg}(x + \pi) = \dfrac{-\operatorname{sen} x}{-\cos x} = \operatorname{tg} x$, e o mesmo vale para a cotangente. Geometricamente, arcos opostos determinam a mesma reta pelo centro do ciclo, logo a mesma interseção com o eixo das tangentes.

O gráfico da tangente é formado por ramos crescentes entre assíntotas vizinhas: no intervalo $\left(-\dfrac{\pi}{2}, \dfrac{\pi}{2}\right)$, ela vem de $-\infty$, passa pela origem, onde vale zero, e dispara para $+\infty$, com crescimento lento perto do zero e cada vez mais rápido perto das bordas. O gráfico da cotangente é formado por ramos **decrescentes**: no intervalo $(0, \pi)$, ela vem de $+\infty$, cruza o zero em $\dfrac{\pi}{2}$ e desce para $-\infty$. Tangente sobe, cotangente desce: essa é a diferença visual essencial entre as duas.

## 3. Aprofundamento Técnico e Mecanismos

Os sinais seguem os quocientes: tangente e cotangente são positivas nos quadrantes I e III, onde seno e cosseno têm o mesmo sinal, e negativas nos quadrantes II e IV, onde os sinais diferem. Quanto à paridade, as duas são **funções ímpares**: $\operatorname{tg}(-x) = -\operatorname{tg} x$ e $\operatorname{cotg}(-x) = -\operatorname{cotg} x$, pois o seno troca de sinal com o arco e o cosseno não. Os gráficos são simétricos em relação à origem.

Os valores notáveis saem dos de seno e cosseno. A tangente vale $0$ em $0$, $\dfrac{\sqrt{3}}{3}$ em $\dfrac{\pi}{6}$, $1$ em $\dfrac{\pi}{4}$ e $\sqrt{3}$ em $\dfrac{\pi}{3}$, crescendo até não existir em $\dfrac{\pi}{2}$. A cotangente faz o caminho inverso: não existe em $0$, vale $\sqrt{3}$ em $\dfrac{\pi}{6}$, $1$ em $\dfrac{\pi}{4}$, $\dfrac{\sqrt{3}}{3}$ em $\dfrac{\pi}{3}$ e $0$ em $\dfrac{\pi}{2}$. Em $\dfrac{\pi}{4}$, as duas valem $1$, pois seno e cosseno se igualam.

Onde ambas estão definidas e nenhuma é zero, vale $\operatorname{tg} x \cdot \operatorname{cotg} x = 1$: uma é o inverso multiplicativo da outra. Mas atenção ao domínio dessa identidade: em $x = \dfrac{\pi}{2}$, a cotangente vale zero e a tangente não existe; em $x = 0$, a tangente vale zero e a cotangente não existe. Dizer que cotangente é simplesmente um sobre tangente, sem olhar o domínio, esconde exatamente os pontos em que uma existe e a outra não.

Também vale a relação com o arco complementar: $\operatorname{cotg} x = \operatorname{tg}\left(\dfrac{\pi}{2} - x\right)$, pois trocar o arco pelo complementar troca seno e cosseno de lugar. É daí que vem o nome cotangente: a tangente do complementar. Do mesmo modo, o gráfico da cotangente pode ser obtido do gráfico da tangente por reflexão e deslocamento, o que explica o ramo decrescente: é a tangente espelhada.

Um último cuidado de leitura: perto do zero, a tangente cresce quase como o próprio arco, de modo que, para arcos pequenos em radianos, $\operatorname{tg} x$ é aproximadamente $x$. É por isso que, em rampas suaves, a inclinação em porcentagem e o ângulo em radianos quase coincidem numericamente. Longe do zero, porém, a tangente acelera e se descola do arco, até disparar na assíntota. Essa mudança de ritmo dentro do ramo, lenta no meio e violenta nas bordas, é a marca visual que distingue o gráfico da tangente de uma simples reta inclinada.

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM, a tangente aparece em inclinações, rampas, sombras, ângulos de visão e na leitura de gráficos com assíntotas, além de questões diretas de domínio e período. A cotangente aparece menos, mas cai em identidades e em valores notáveis. O essencial é reconhecer o gráfico em ramos, saber onde estão as assíntotas e lembrar que o período é $\pi$, não $2\pi$.

As pegadinhas principais: afirmar que o domínio da tangente é $\mathbb{R}$, esquecendo os arcos em que o cosseno zera; atribuir amplitude à tangente; dizer que a tangente é crescente em todo o domínio, quando ela é crescente em cada ramo, mas salta de $+\infty$ para $-\infty$ ao cruzar uma assíntota; e confundir os zeros das duas funções, trocando múltiplos de $\pi$ com $\dfrac{\pi}{2} + k\pi$.

Outra armadilha é o sinal perto da assíntota: à esquerda de $\dfrac{\pi}{2}$, a tangente é grande e positiva; à direita, grande e negativa. Quem trata a assíntota como se fosse um zero, ou como se o gráfico a atravessasse, erra sinal, erra inequação e erra a leitura do gráfico. Assíntota vertical é uma parede que o gráfico acompanha sem tocar, e os dois lados têm comportamentos opostos.

## 5. Exemplo Resolvido Passo a Passo

Determine o domínio, os zeros e o sinal de $f(x) = \operatorname{tg} x$ no intervalo $[0, 2\pi)$, e calcule $\operatorname{cotg}\dfrac{\pi}{6}$ e $\operatorname{tg}\dfrac{5\pi}{4}$.

Passo um: a tangente não existe onde o cosseno zera, ou seja, em $x = \dfrac{\pi}{2}$ e $x = \dfrac{3\pi}{2}$ dentro do intervalo; o domínio é $[0, 2\pi)$ menos esses dois pontos. Os zeros ocorrem onde o seno zera com cosseno não nulo: $x = 0$ e $x = \pi$. O sinal é positivo nos quadrantes I e III, isto é, em $\left(0, \dfrac{\pi}{2}\right)$ e $\left(\pi, \dfrac{3\pi}{2}\right)$, e negativo nos quadrantes II e IV.

Passo dois: $\operatorname{cotg}\dfrac{\pi}{6} = \dfrac{\cos(\pi/6)}{\operatorname{sen}(\pi/6)} = \dfrac{\sqrt{3}/2}{1/2} = \sqrt{3}$. E $\operatorname{tg}\dfrac{5\pi}{4}$: o arco está no quadrante III, onde a tangente é positiva, e difere de $\dfrac{\pi}{4}$ por meia volta, logo, pelo período $\pi$, $\operatorname{tg}\dfrac{5\pi}{4} = \operatorname{tg}\dfrac{\pi}{4} = 1$. O roteiro foi denominador para o domínio, numerador para os zeros, quadrante para o sinal e período para reduzir o arco.

## Pontos-chave

- $\operatorname{tg} x = \dfrac{\operatorname{sen} x}{\cos x}$, definida para $x \neq \dfrac{\pi}{2} + k\pi$; $\operatorname{cotg} x = \dfrac{\cos x}{\operatorname{sen} x}$, definida para $x \neq k\pi$.
- Imagem das duas é $\mathbb{R}$; não há máximo, mínimo nem amplitude.
- Período das duas é $\pi$: meia volta troca o sinal de seno e cosseno e preserva o quociente.
- Tangente tem ramos crescentes e zeros em $k\pi$; cotangente tem ramos decrescentes e zeros em $\dfrac{\pi}{2} + k\pi$.
- Ambas são ímpares e positivas nos quadrantes I e III, negativas nos quadrantes II e IV.

## Fontes

- DOLCE, Osvaldo; POMPEO, José Nicolau. Fundamentos de Matemática Elementar, volume 3: Trigonometria. São Paulo: Atual.
- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson. Fundamentos de Matemática Elementar, volume 3: Trigonometria. São Paulo: Atual.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
