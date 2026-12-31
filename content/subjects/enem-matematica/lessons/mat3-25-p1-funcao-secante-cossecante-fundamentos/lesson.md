# 25.1 - Função Secante e Cossecante (Fundamentos)

## 1. Intuição e Cenário Real

Se seno e cosseno vivem presos entre $-1$ e $1$, suas recíprocas vivem exatamente do lado de fora dessa faixa. A **secante** é o inverso multiplicativo do cosseno, $\sec x = \dfrac{1}{\cos x}$, e a **cossecante** é o inverso do seno, $\operatorname{cossec} x = \dfrac{1}{\operatorname{sen} x}$. Quando o cosseno se aproxima de zero, a secante dispara para o infinito; quando o cosseno vale $1$ ou $-1$, a secante vale o mesmo $1$ ou $-1$, tocando a onda original nos extremos.

O resultado são gráficos em forma de U, para cima e para baixo, separados por assíntotas verticais, ocupando apenas a região $|y| \geq 1$. É o comportamento espelhado do seno e do cosseno: onde a função original cruza o zero, a recíproca explode; onde a original atinge o extremo, a recíproca a encontra. Entender esse espelho é desenhar secante e cossecante sem decorar desenho nenhum.

Nesta parte definimos as duas funções, determinamos domínio, imagem e período, construímos os gráficos a partir do esqueleto de cosseno e seno, e organizamos sinais, paridade e valores notáveis, fechando o sexteto das funções trigonométricas.

![Gráficos da secante e da cossecante em curvas em U fora da faixa entre -1 e 1](images/funcao-secante-cossecante-fundamentos.svg)

## 2. Fundamentos Básicos

A **função secante** é definida por $\sec x = \dfrac{1}{\cos x}$ para todo $x$ com $\cos x \neq 0$, ou seja, $x \neq \dfrac{\pi}{2} + k\pi$, com $k$ inteiro: exatamente o domínio da tangente. A **função cossecante** é definida por $\operatorname{cossec} x = \dfrac{1}{\operatorname{sen} x}$ para todo $x$ com $\operatorname{sen} x \neq 0$, ou seja, $x \neq k\pi$: exatamente o domínio da cotangente. Nos pontos excluídos, os gráficos têm assíntotas verticais.

A imagem das duas é $(-\infty, -1] \cup [1, \infty)$: nenhum valor entre $-1$ e $1$, exclusive, é atingido. A razão é direta: como $0 < |\cos x| \leq 1$ no domínio, o inverso satisfaz $|\sec x| \geq 1$, e o mesmo vale para a cossecante. Em particular, secante e cossecante **não têm zeros**: uma fração com numerador $1$ nunca se anula. Quem procura zero de secante está procurando algo que não existe.

O período das duas é $2\pi$, o mesmo de cosseno e seno, pois a recíproca de uma função periódica herda o período: $\sec(x + 2\pi) = \sec x$ e $\operatorname{cossec}(x + 2\pi) = \operatorname{cossec} x$. Note o contraste com tangente e cotangente, de período $\pi$: lá, o sinal trocava nos dois termos do quociente e se cancelava; aqui, há um único termo no denominador, e a troca de sinal da meia volta muda o sinal da recíproca, como em $\sec(x + \pi) = -\sec x$.

O gráfico da secante constrói-se sobre o esqueleto do cosseno: desenhe $y = \cos x$ tracejado, marque assíntotas onde o cosseno zera, e desenhe curvas em U que tocam o cosseno nos máximos e mínimos. Onde o cosseno vale $1$, a secante vale $1$ e tem mínimo local do ramo de cima; onde o cosseno vale $-1$, a secante vale $-1$ e tem máximo local do ramo de baixo, um U virado. Os ramos nunca entram na faixa entre $-1$ e $1$.

O gráfico da cossecante segue o mesmo roteiro sobre o esqueleto do seno: assíntotas onde o seno zera, em $x = k\pi$, ramos em U tocando o seno nos extremos. Em $x = \dfrac{\pi}{2}$, a cossecante vale $1$, mínimo do ramo superior; em $x = \dfrac{3\pi}{2}$, vale $-1$, máximo do ramo inferior. A cossecante é, na verdade, a secante deslocada de um quarto de período, pois $\operatorname{cossec} x = \sec\left(\dfrac{\pi}{2} - x\right)$, consequência de $\operatorname{sen} x = \cos\left(\dfrac{\pi}{2} - x\right)$.

## 3. Aprofundamento Técnico e Mecanismos

Os sinais acompanham as funções originais, pois inverter não troca sinal: a secante é positiva nos quadrantes I e IV, onde o cosseno é positivo, e negativa nos quadrantes II e III; a cossecante é positiva nos quadrantes I e II, onde o seno é positivo, e negativa nos quadrantes III e IV. Quanto à paridade, a secante é **função par**, $\sec(-x) = \sec x$, herdando a paridade do cosseno, e a cossecante é **função ímpar**, $\operatorname{cossec}(-x) = -\operatorname{cossec} x$, herdando a do seno. Das seis funções, apenas cosseno e secante são pares.

Os valores notáveis são os inversos dos já conhecidos. A secante vale $1$ em $0$, $\dfrac{2\sqrt{3}}{3}$ em $\dfrac{\pi}{6}$, $\sqrt{2}$ em $\dfrac{\pi}{4}$, $2$ em $\dfrac{\pi}{3}$ e não existe em $\dfrac{\pi}{2}$. A cossecante não existe em $0$, vale $2$ em $\dfrac{\pi}{6}$, $\sqrt{2}$ em $\dfrac{\pi}{4}$, $\dfrac{2\sqrt{3}}{3}$ em $\dfrac{\pi}{3}$ e $1$ em $\dfrac{\pi}{2}$. Em $\dfrac{\pi}{4}$, as duas valem $\sqrt{2}$, pois seno e cosseno se igualam.

Um macete para não trocar as recíprocas: a letra inicial troca. **S**ecante é o inverso do **c**osseno, e **c**ossecante é o inverso do **s**eno. Quem associa secante ao seno pela letra inicial erra domínio, erra assíntota e erra sinal de uma vez. A troca de letras é justamente o antídoto contra essa associação apressada.

Geometricamente, no ciclo trigonométrico, a secante é a medida do segmento da reta do arco cortado pela reta tangente vertical em $(1,0)$, e a cossecante, o segmento cortado pela tangente horizontal em $(0,1)$. Daí os nomes: secante vem de cortar. Essa leitura mostra por que os módulos são sempre maiores ou iguais a $1$: o segmento cortado é hipotenusa de um triângulo retângulo com um cateto igual ao raio.

Vale comparar os três comportamentos lado a lado para fixar o mapa do sexteto: seno e cosseno oscilam limitados entre $-1$ e $1$; tangente e cotangente disparam para os dois infinitos com período $\pi$ e imagem real inteira; secante e cossecante disparam também, mas com período $2\pi$ e imagem com faixa proibida. Cada família tem um gesto de leitura próprio, e reconhecer a família pelo gráfico, onda limitada, ramo que cruza ou U que não cruza, é o primeiro passo para responder qualquer pergunta sobre domínio, imagem ou período sem hesitar.

## 4. Como o ENEM Cobra e Pegadinhas

Secante e cossecante aparecem menos no ENEM que seno, cosseno e tangente, mas são cobradas em identidades, em domínio e imagem, e como distratores em questões das outras funções. Nos vestibulares, gráficos em U e equações como $\sec x = 2$ são recorrentes. O essencial é o espelho com cosseno e seno: assíntota onde a original zera, toque onde a original atinge o extremo.

As pegadinhas principais: declarar imagem $[-1,1]$ para secante e cossecante, quando é exatamente o complementar; procurar zeros que não existem; trocar os domínios das duas, atribuindo à secante as exclusões da cossecante; e afirmar período $\pi$, confundindo com tangente e cotangente. Cada erro nasce de tratar a recíproca como se fosse a função original.

Outra armadilha é aceitar soluções impossíveis: a equação $\sec x = \dfrac{1}{2}$ não tem solução, pois a imagem não contém valores entre $-1$ e $1$; já $\sec x = 2$ tem soluções onde $\cos x = \dfrac{1}{2}$. Inverter a equação antes de resolver, passando para cosseno ou seno, é o gesto que organiza todas as questões desse tipo.

## 5. Exemplo Resolvido Passo a Passo

Determine o domínio e a imagem de $f(x) = \sec x$ e de $g(x) = \operatorname{cossec} x$, calcule $\sec\dfrac{\pi}{3}$ e $\operatorname{cossec}\dfrac{7\pi}{6}$ e diga se a equação $\operatorname{cossec} x = \dfrac{2}{3}$ tem solução.

Passo um: a secante exclui os arcos em que o cosseno zera, $x = \dfrac{\pi}{2} + k\pi$; a cossecante exclui os múltiplos de $\pi$, onde o seno zera. A imagem das duas é $(-\infty, -1] \cup [1, \infty)$, pois o inverso de um número de módulo no máximo $1$, e não nulo, tem módulo no mínimo $1$.

Passo dois: $\sec\dfrac{\pi}{3} = \dfrac{1}{\cos(\pi/3)} = \dfrac{1}{1/2} = 2$. Já $\operatorname{sen}\dfrac{7\pi}{6} = -\dfrac{1}{2}$, pois o arco está no quadrante III, simétrico ao de $\dfrac{\pi}{6}$; logo, $\operatorname{cossec}\dfrac{7\pi}{6} = -2$. Passo três: a equação $\operatorname{cossec} x = \dfrac{2}{3}$ não tem solução, porque dois terços está entre $-1$ e $1$, fora da imagem da cossecante.

## Pontos-chave

- $\sec x = \dfrac{1}{\cos x}$, definida para $x \neq \dfrac{\pi}{2} + k\pi$; $\operatorname{cossec} x = \dfrac{1}{\operatorname{sen} x}$, definida para $x \neq k\pi$.
- Imagem das duas é $(-\infty, -1] \cup [1, \infty)$; não há zeros nem valores entre $-1$ e $1$.
- Período das duas é $2\pi$; na meia volta, o sinal troca: $\sec(x + \pi) = -\sec x$.
- Gráfico em U sobre o esqueleto de cosseno ou seno: assíntota onde a original zera, toque onde ela atinge o extremo.
- Secante é par e positiva em I e IV; cossecante é ímpar e positiva em I e II.

## Fontes

- DOLCE, Osvaldo; POMPEO, José Nicolau. Fundamentos de Matemática Elementar, volume 3: Trigonometria. São Paulo: Atual.
- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson. Fundamentos de Matemática Elementar, volume 3: Trigonometria. São Paulo: Atual.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
