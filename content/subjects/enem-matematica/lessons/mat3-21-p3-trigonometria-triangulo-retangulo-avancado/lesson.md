# 21.3 - Trigonometria no Triângulo Retângulo (Avançado)

## 1. Intuição e Cenário Real

Topografia, navegação, arquitetura e engenharia vivem de problemas em que nenhum triângulo vem pronto: há um rio no meio, um patamar na rampa, dois topos para ligar com um cabo, um ângulo que muda enquanto a escada desliza. A camada avançada da trigonometria no triângulo retângulo é a da **modelagem**: traduzir a cena em triângulos, incógnitas e equações, decidir o que se soma e o que se subtrai, e só então calcular. A conta final costuma ser curta; o desenho certo é o trabalho.

Também é a camada das comparações sem calculadora. Saber que, para ângulos agudos, o seno cresce e o cosseno decresce quando o ângulo aumenta permite ordenar valores, estimar alturas e decidir qual alternativa é plausível antes de qualquer conta exata. E identidades como $(\sen\theta+\cos\theta)^{2}=1+2\sen\theta\cos\theta$ transformam um dado aparentemente insuficiente, a soma ou o produto de seno e cosseno, na informação que faltava para fechar o problema.

Nesta parte resolvemos a largura de um rio por dois ângulos, a rampa com patamar e inclinação máxima, a distância entre topos de prédios, a escada que desliza mantendo o comprimento e problemas de identidade com soma e produto. O fio condutor é sempre o mesmo: desenhar a cena em escala de raciocínio, nomear incógnitas, escrever as equações que os triângulos impõem e conferir o resultado contra a intuição geométrica.

![Diagrama de um triângulo retângulo com hipotenusa, cateto oposto e cateto adjacente ao ângulo θ](images/trigonometria-triangulo-retangulo-avancado.svg)

## 2. Fundamentos Básicos

Para ângulos agudos, as razões têm **monotonicidade** conhecida: quando $\theta$ cresce de $0^{\circ}$ a $90^{\circ}$, $\sen\theta$ cresce de $0$ a $1$, $\cos\theta$ decresce de $1$ a $0$ e $\operatorname{tg}\theta$ cresce de $0$ sem limite. Geometricamente, com a hipotenusa fixa, o cateto oposto aumenta e o adjacente diminui à medida que o ângulo abre. Daí comparações imediatas: $\sen 50^{\circ}>\sen 40^{\circ}$, $\cos 50^{\circ}<\cos 40^{\circ}$ e, como $45^{\circ}$ é o ponto de igualdade, $\sen\theta>\cos\theta$ exatamente quando $\theta>45^{\circ}$.

As identidades com **soma e produto** nascem de expandir quadrados e usar a relação fundamental: $(\sen\theta+\cos\theta)^{2}=1+2\sen\theta\cos\theta$ e $(\sen\theta-\cos\theta)^{2}=1-2\sen\theta\cos\theta$. Se um problema fornece $\sen\theta+\cos\theta=\dfrac{7}{5}$, por exemplo, elevando ao quadrado obtemos $1+2\sen\theta\cos\theta=\dfrac{49}{25}$, logo $\sen\theta\cos\theta=\dfrac{12}{25}$, que é o produto do terno $3$-$4$-$5$ disfarçado. Soma e produto determinam seno e cosseno como raízes de uma equação do segundo grau.

Conhecida a tangente, seno e cosseno também se recuperam algebricamente: de $\operatorname{tg}\theta=t$ e da relação fundamental, $\cos^{2}\theta=\dfrac{1}{1+t^{2}}$ e $\sen^{2}\theta=\dfrac{t^{2}}{1+t^{2}}$, com sinais positivos para ângulo agudo. É a versão algébrica de montar o triângulo de catetos $t$ e $1$. Essa passagem é útil quando a tangente vem de uma inclinação em porcentagem e o problema pede uma componente que envolve seno ou cosseno, como o comprimento real da rampa.

Por fim, a **distância entre dois pontos elevados** se resolve decompondo: entre os topos de dois prédios de alturas $H$ e $h$, separados horizontalmente por $d$, a distância é $\sqrt{d^{2}+(H-h)^{2}}$, hipotenusa do triângulo de catetos $d$ e diferença de alturas. O ângulo que o cabo entre os topos forma com a horizontal tem tangente $\dfrac{|H-h|}{d}$. Quase todo problema de cabo, tirolesa e ponte entre torres é esse triângulo com nomes trocados.

## 3. Aprofundamento Técnico e Mecanismos

A **largura de um rio** se mede de uma só margem com dois ângulos: fixa-se um ponto $P$ na outra margem, mede-se o ângulo de visada de dois pontos da margem próxima separados por uma distância conhecida, e monta-se o sistema das projeções. Se os ângulos são $\alpha$ e $\beta$, com $\alpha>\beta$, e a separação é $d$, a largura $L$ satisfaz $d=L\left(\dfrac{1}{\operatorname{tg}\beta}-\dfrac{1}{\operatorname{tg}\alpha}\right)$. A fórmula é menos importante que o desenho: projeções do mesmo lado se subtraem, e é a diferença que iguala a distância conhecida.

Rampas reais têm **patamares** de descanso e inclinação máxima regulamentada. Modelar uma rampa que vence um desnível $H$ com inclinação máxima de $8\%$ e patamares de comprimento dado exige separar o avanço inclinado, que é $\dfrac{H}{0{,}08}$, do comprimento total ocupado, que soma os patamares horizontais. Confundir avanço horizontal com comprimento da superfície inclinada, que é a hipotenusa, subestima o material e o espaço. A trigonometria aqui é contabilidade cuidadosa de segmentos horizontais, verticais e inclinados.

A **escada que desliza** contra a parede mantém o comprimento $L$ constante: se o pé está a uma distância $x$ da parede e o topo a uma altura $y$, vale $x^{2}+y^{2}=L^{2}$, e o ângulo com o solo satisfaz $\cos\theta=\dfrac{x}{L}$ e $\sen\theta=\dfrac{y}{L}$. Quando o pé se afasta, o topo desce, e as variações não são proporcionais: perto da vertical, pequenos afastamentos derrubam muito o topo; perto do solo, o contrário. Problemas de variação comparam duas posições da mesma escada, e a constante é sempre a hipotenusa.

Problemas de **sombra variável** combinam dois triângulos com o mesmo ângulo do sol ou com ângulos diferentes ao longo do dia. Um poste e um prédio projetam sombras que se sobrepõem; uma árvore tem a sombra parcialmente sobre um muro, e a parte no muro mede a altura que falta. O modelo é sempre decompor a sombra total em trechos horizontais e verticais, cada um com seu triângulo. Desenhar o raio de sol como uma reta que atravessa a cena inteira organiza todos os trechos de uma só vez.

## 4. Como o ENEM Cobra e Pegadinhas

No nível avançado, as questões combinam trigonometria com porcentagem, razão, sistemas, geometria plana e leitura de normas, como a inclinação máxima de rampas de acessibilidade. O enunciado pode fornecer uma tabela de senos e cossenos de ângulos não notáveis e pedir uma decisão: a rampa cabe no espaço disponível? O cabo alcança? A altura passa do limite? Modelar a desigualdade corretamente vale tanto quanto resolver a equação, e a resposta costuma ser uma comparação, não um número isolado.

Pegadinhas: somar projeções que deveriam se subtrair na largura do rio; esquecer o patamar no comprimento total da rampa; usar a diferença de alturas como se fosse a altura maior no cabo entre topos; supor que seno e cosseno crescem juntos com o ângulo; e elevar ao quadrado uma soma de seno e cosseno esquecendo o termo $2\sen\theta\cos\theta$. Outra é aceitar raiz negativa para seno ou cosseno de ângulo agudo ao resolver a equação do segundo grau vinda de soma e produto.

Também é comum a questão pedir apenas uma comparação ou uma estimativa, e o candidato gastar o tempo calculando o valor exato. Monotonicidade e o ponto de igualdade em $45^{\circ}$ resolvem comparações em segundos. Antes de calcular, pergunte o que a questão realmente quer: um valor, uma decisão ou uma ordem de grandeza. A resposta a essa pergunta escolhe a ferramenta, e ferramenta certa é metade da nota em prova cronometrada.

## 5. Exemplo Resolvido Passo a Passo

Para medir a largura de um rio, um topógrafo marca na margem próxima dois pontos separados por $40$ m, alinhados com um ponto $P$ da outra margem no sentido perpendicular à correnteza. Do ponto mais próximo de $P$, o ângulo entre a margem e a visada a $P$ é $60^{\circ}$; do ponto afastado, é $30^{\circ}$. Qual é a largura do rio? Passo um: modelar. Seja $L$ a largura e $x$ a projeção horizontal do ponto próximo até a perpendicular por $P$. Então $\operatorname{tg}60^{\circ}=\dfrac{L}{x}$ e $\operatorname{tg}30^{\circ}=\dfrac{L}{x+40}$.

Passo dois: eliminar $x$. Da primeira equação, $x=\dfrac{L}{\sqrt{3}}$. Substituindo na segunda, $\dfrac{\sqrt{3}}{3}=\dfrac{L}{L/\sqrt{3}+40}$. Multiplicando e isolando, $L+40\sqrt{3}=3L$ depois de simplificar, donde $2L=40\sqrt{3}$ e $L=20\sqrt{3}$ m, aproximadamente $34{,}6$ m. O mesmo resultado sai da fórmula das projeções: $40=L\left(\dfrac{1}{\operatorname{tg}30^{\circ}}-\dfrac{1}{\operatorname{tg}60^{\circ}}\right)=L\left(\sqrt{3}-\dfrac{1}{\sqrt{3}}\right)$.

Passo três: conferir com a intuição. Com largura de $34{,}6$ m e ângulo de $60^{\circ}$, a projeção do ponto próximo é $\dfrac{34{,}6}{\sqrt{3}}=20$ m; a do ponto afastado é $60$ m, e $\dfrac{34{,}6}{60}\approx 0{,}577=\operatorname{tg}30^{\circ}$. A diferença das projeções é $40$ m, exatamente a separação marcada. O desenho fecha, e a largura está medida sem molhar os pés: dois ângulos, uma distância conhecida e um sistema bem montado.

## Pontos-chave

- Ângulo agudo maior: seno e tangente maiores, cosseno menor; em $45^{\circ}$, seno e cosseno se igualam.
- $(\sen\theta+\cos\theta)^{2}=1+2\sen\theta\cos\theta$: soma e produto se determinam mutuamente.
- Distância entre topos: $\sqrt{d^{2}+(H-h)^{2}}$, com a diferença de alturas como cateto vertical.
- Largura de rio por dois ângulos: a diferença das projeções iguala a distância conhecida entre os pontos.
- Rampa com patamar: separar avanço horizontal, comprimento inclinado e patamares na contabilidade dos segmentos.
- Escada que desliza mantém a hipotenusa: $x^{2}+y^{2}=L^{2}$ em qualquer posição.

## Fontes

- IEZZI, Gelson. Fundamentos de Matemática Elementar, volume 3: Trigonometria. São Paulo: Atual.
- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
