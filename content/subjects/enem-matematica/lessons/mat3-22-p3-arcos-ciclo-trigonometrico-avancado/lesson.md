# 22.3 - Arcos e Ciclo Trigonométrico (Avançado)

## 1. Intuição e Cenário Real

Um motor gira milhares de voltas por minuto, um satélite completa órbitas sem parar, uma roda de bicicleta acumula ângulo a cada pedalada. Nesses cenários, o ângulo total girado é enorme, mas a posição em cada instante depende apenas do resto da divisão por uma volta: é a **redução módulo $2\pi$** trabalhando como relógio. Saber reduzir arcos grandes, negativos e em radianos com frações de $\pi$ é a habilidade que separa quem usa o ciclo de quem apenas o reconhece no desenho.

A camada avançada também pergunta o caminho inverso: dado o valor do seno, quais arcos o produzem? A resposta não é um ângulo, é uma **família** de arcos descrita com o parâmetro inteiro $k$, e dentro de uma volta há em geral dois pontos com o mesmo seno, espelhados em relação ao eixo vertical. Essa leitura inversa é a semente das equações trigonométricas e aparece no ENEM disfarçada de horários em que a maré atinge certa altura ou instantes em que a cabine passa por certa posição.

Nesta parte tratamos da redução de arcos quaisquer, das famílias de arcos com mesmo seno, cosseno ou tangente, das inequações de sinal no ciclo, da velocidade angular e da modelagem da posição num movimento circular uniforme. O objetivo é fechar o ciclo trigonométrico como ferramenta completa: dado o ângulo, achar a posição; dada a posição ou o valor, achar os ângulos; dado o movimento, achar ângulo, comprimento e tempo.

![Diagrama do ciclo trigonométrico unitário com o ponto P de coordenadas cosseno e seno de θ](images/arcos-ciclo-trigonometrico-avancado.svg)

## 2. Fundamentos Básicos

Reduzir um arco em radianos é retirar múltiplos inteiros de $2\pi$ até cair no intervalo $[0,2\pi)$. Para frações de $\pi$, o truque é escrever o arco com denominador comum e contar voltas: $\dfrac{37\pi}{6}=6\pi+\dfrac{\pi}{6}$, três voltas e mais $\dfrac{\pi}{6}$. Para arcos negativos, somam-se voltas: $-\dfrac{7\pi}{4}+2\pi=\dfrac{\pi}{4}$. Para arcos que não são múltiplos racionais de $\pi$, como $10$ rad, usa-se $2\pi\approx 6{,}28$: $10-6{,}28=3{,}72$ rad, entre $\pi$ e $\dfrac{3\pi}{2}$, terceiro quadrante. A aproximação de $\pi$ precisa ser suficiente para decidir o quadrante.

A **primeira determinação negativa**, representante no intervalo $(-2\pi,0]$, também é usada quando o problema gira no sentido horário: ela é a primeira determinação positiva menos $2\pi$, salvo quando esta é zero. Escolher entre as duas é convenção do enunciado, não matemática nova: as duas são côngruas e apontam para o mesmo ponto. O que não se pode é misturar as convenções no meio da resolução, somando voltas numa etapa e subtraindo na seguinte sem registrar o $k$ correspondente.

Arcos com o **mesmo seno** dentro de uma volta são espelhados em relação ao eixo vertical: se $\sen\theta=a$ com $\theta$ no primeiro quadrante, o outro arco é $\pi-\theta$, no segundo. As famílias completas são $\theta+2k\pi$ e $\pi-\theta+2k\pi$. Arcos com o **mesmo cosseno** são espelhados em relação ao eixo horizontal: $\theta$ e $-\theta$, famílias $\theta+2k\pi$ e $-\theta+2k\pi$. Arcos com a **mesma tangente** diferem por meia-volta: uma única família $\theta+k\pi$. Essa é a estrutura completa das equações trigonométricas fundamentais.

As **inequações de sinal** se leem no desenho: $\sen\theta>0$ na metade superior do ciclo, arcos entre $0$ e $\pi$ na primeira volta; $\cos\theta>0$ na metade direita, entre $-\dfrac{\pi}{2}$ e $\dfrac{\pi}{2}$; $\operatorname{tg}\theta>0$ no primeiro e no terceiro quadrantes. Com um valor de referência, como $\sen\theta>\dfrac{1}{2}$, a região é o arco entre $\dfrac{\pi}{6}$ e $\dfrac{5\pi}{6}$ na primeira volta, e a família geral soma $2k\pi$ aos extremos. Desenhar a reta horizontal $y=\dfrac{1}{2}$ cortando o ciclo mostra a região de uma só vez.

## 3. Aprofundamento Técnico e Mecanismos

A **velocidade angular** $\omega$ mede o ângulo girado por unidade de tempo, $\omega=\dfrac{\Delta\theta}{\Delta t}$, em radianos por segundo quando $\theta$ está em radianos. Um ponto a uma distância $r$ do centro tem velocidade linear $v=\omega r$, que é a fórmula do comprimento de arco dividida pelo tempo: $\ell=r\theta$ implica $v=r\omega$. Uma roda que gira a $10$ rad/s com raio $0{,}35$ m tem a borda a $3{,}5$ m/s. Frequência e período se ligam por $\omega=2\pi f=\dfrac{2\pi}{T}$, com $f$ em voltas por segundo.

A **posição num movimento circular uniforme** de raio $r$ e ângulo $\theta(t)=\theta_{0}+\omega t$ é $(r\cos\theta(t),\,r\sen\theta(t))$, o ponto do ciclo ampliado pelo raio. A altura da cabine de uma roda-gigante, por exemplo, é $H+r\sen(\theta_{0}+\omega t)$, com $H$ a altura do centro: uma função senoidal do tempo, com amplitude $r$ e período $\dfrac{2\pi}{\omega}$. É assim que o ciclo trigonométrico gera as funções trigonométricas: desenrolar o giro no tempo produz a onda do seno e do cosseno.

Problemas de **encontro e coincidência** usam côngruos: os ponteiros do relógio se sobrepõem quando a diferença dos ângulos é múltiplo de $2\pi$; duas engrenagens voltam à posição inicial quando os ângulos girados são ambos múltiplos de volta, o que envolve o mínimo múltiplo comum das voltas. Uma roda com um ponto marcado e outra com três marcas simétricas realinham as marcas a cada terço de volta relativa. Modelar com expressões $\alpha+2k\pi$ transforma coincidência visual em equação diofantina simples.

Também vale o cuidado com **arcos muito grandes em graus**: reduzir $10000^{\circ}$ é dividir por $360^{\circ}$, obtendo $27$ voltas e resto $280^{\circ}$, quarto quadrante. Em radianos com coeficiente grande, como $\dfrac{100\pi}{3}$, escreve-se $\dfrac{100\pi}{3}=32\pi+\dfrac{4\pi}{3}$, dezesseis voltas e resto $\dfrac{4\pi}{3}$, terceiro quadrante. O procedimento é aritmética de divisão com resto, e o erro típico é contar voltas de $\pi$ em vez de voltas de $2\pi$: meia-volta não devolve o ponto ao mesmo lugar, devolve ao ponto oposto.

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM, esta camada aparece em rodas-gigantes, relógios, engrenagens, satélites, marés e movimentos periódicos descritos por funções senoidais, além de questões diretas de redução de arco e de famílias de soluções em intervalos dados. Quando a questão pergunta quantas vezes um valor é atingido num intervalo de tempo ou de ângulo, ela está contando representantes das famílias dentro do intervalo: listar os valores de $k$ que caem no intervalo é a resolução, e esquecer um deles é o erro padrão.

Pegadinhas: reduzir módulo $\pi$ em vez de $2\pi$ para seno e cosseno, trocando o ponto pelo oposto; esquecer a segunda família do mesmo seno ou do mesmo cosseno; contar soluções nos extremos do intervalo sem verificar se ele é aberto ou fechado; usar frequência em voltas por minuto como se fosse velocidade angular em radianos por segundo, sem multiplicar por $2\pi$ e converter o tempo; e aproximar $\pi$ por $3$ numa redução em que o quadrante depende da casa decimal.

Outra armadilha é a fase inicial: a cabine que começa no ponto mais baixo tem altura $H-r\cos(\omega t)$, e não $H+r\sen(\omega t)$; o modelo precisa respeitar a posição em $t=0$ e o sentido do giro. Conferir o modelo em $t=0$ e num quarto de período, onde a posição é conhecida, valida a função antes de responder qualquer pergunta sobre máximos, mínimos ou instantes de passagem. Modelo conferido em dois instantes vale mais que fórmula decorada.

## 5. Exemplo Resolvido Passo a Passo

Uma roda-gigante de raio $10$ m tem o centro a $11$ m do solo e gira com velocidade angular constante de $\dfrac{\pi}{30}$ rad/s. Uma cabine parte do ponto mais baixo. Qual é a altura da cabine após $25$ s, e em que instantes da primeira volta ela está a $16$ m do solo? Passo um: modelar a altura. Partindo do ponto mais baixo e girando, a altura é $h(t)=11-10\cos\left(\dfrac{\pi t}{30}\right)$, pois em $t=0$ ela vale $11-10=1$ m, um metro acima do solo, e o período é $\dfrac{2\pi}{\pi/30}=60$ s por volta.

Passo dois: avaliar em $t=25$ s. O ângulo girado é $\dfrac{25\pi}{30}=\dfrac{5\pi}{6}$ rad, e $\cos\dfrac{5\pi}{6}=-\dfrac{\sqrt{3}}{2}$. Logo $h(25)=11-10\left(-\dfrac{\sqrt{3}}{2}\right)=11+5\sqrt{3}$ m, aproximadamente $19{,}7$ m, já acima do centro e a caminho do topo, que é atingido aos $30$ s com $21$ m. O sinal negativo do cosseno no segundo quadrante é exatamente o que empurra a altura para cima do centro.

Passo três: resolver $h(t)=16$, ou seja, $\cos\left(\dfrac{\pi t}{30}\right)=-\dfrac{1}{2}$. Na primeira volta, o cosseno vale $-\dfrac{1}{2}$ nos ângulos $\dfrac{2\pi}{3}$ e $\dfrac{4\pi}{3}$, as duas famílias do mesmo cosseno dentro de uma volta. Os instantes são $t=\dfrac{2\pi/3}{\pi/30}=20$ s, subindo, e $t=\dfrac{4\pi/3}{\pi/30}=40$ s, descendo. Dois instantes por volta, simétricos em relação ao topo: é a estrutura do mesmo cosseno aparecendo no relógio da roda-gigante.

## Pontos-chave

- Reduzir arco é retirar múltiplos de $2\pi$ até a primeira volta; meia-volta leva ao ponto oposto, não ao mesmo.
- Mesmo seno: famílias $\theta+2k\pi$ e $\pi-\theta+2k\pi$. Mesmo cosseno: $\theta+2k\pi$ e $-\theta+2k\pi$. Mesma tangente: $\theta+k\pi$.
- Inequações de sinal se leem nas metades do ciclo e nas regiões cortadas por retas horizontais ou verticais.
- Velocidade angular $\omega=\dfrac{\Delta\theta}{\Delta t}$ e velocidade linear $v=\omega r$, com $\omega=2\pi f$.
- Posição no movimento circular: $(r\cos\theta(t),\,r\sen\theta(t))$, com $\theta(t)=\theta_{0}+\omega t$.
- Confira o modelo senoidal em $t=0$ e num quarto de período antes de responder sobre máximos e instantes.

## Fontes

- IEZZI, Gelson. Fundamentos de Matemática Elementar, volume 3: Trigonometria. São Paulo: Atual.
- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
