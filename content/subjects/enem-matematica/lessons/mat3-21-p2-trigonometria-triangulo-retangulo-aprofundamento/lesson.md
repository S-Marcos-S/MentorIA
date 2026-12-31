# 21.2 - Trigonometria no Triângulo Retângulo (Aprofundamento)

## 1. Intuição e Cenário Real

Medir a largura de um rio sem atravessá-lo, a altura de uma montanha a partir de dois pontos de observação, a inclinação de uma estrada em porcentagem: os problemas reais raramente entregam um único triângulo retângulo pronto. Eles entregam dois ângulos, duas distâncias, uma razão conhecida e outra procurada. A camada intermediária da trigonometria é justamente a das **relações entre as razões**: saber que seno, cosseno e tangente não são três números independentes, mas três faces do mesmo ângulo.

Se $\sen\theta=\dfrac{3}{5}$, quanto valem $\cos\theta$ e $\operatorname{tg}\theta$ sem conhecer o triângulo? A resposta usa a relação fundamental $\sen^{2}\theta+\cos^{2}\theta=1$, que é o teorema de Pitágoras dividido pela hipotenusa ao quadrado. Com ela, um único valor conhecido reconstrói os outros dois, e o problema deixa de depender do desenho. É a passagem da trigonometria de lados para a trigonometria de identidades, que depois sustenta todo o estudo do ciclo trigonométrico.

Nesta parte tratamos dos ângulos complementares, da relação fundamental, da tangente como quociente entre seno e cosseno, das razões inversas secante, cossecante e cotangente, e dos problemas com dois triângulos que compartilham uma altura ou uma distância. O objetivo é montar sistemas simples com duas equações trigonométricas e resolvê-los com álgebra limpa, sem calculadora e sem medo.

![Diagrama de um triângulo retângulo com hipotenusa, cateto oposto e cateto adjacente ao ângulo θ](images/trigonometria-triangulo-retangulo-aprofundamento.svg)

## 2. Fundamentos Básicos

Os ângulos agudos de um triângulo retângulo são **complementares**: se um é $\theta$, o outro é $90^{\circ}-\theta$. O cateto oposto a $\theta$ é o adjacente a $90^{\circ}-\theta$, e vice-versa. Daí as identidades $\sen(90^{\circ}-\theta)=\cos\theta$, $\cos(90^{\circ}-\theta)=\sen\theta$ e $\operatorname{tg}(90^{\circ}-\theta)=\dfrac{1}{\operatorname{tg}\theta}$. É por isso que $\sen 30^{\circ}=\cos 60^{\circ}$ e $\sen 60^{\circ}=\cos 30^{\circ}$: não é coincidência da tabela, é a estrutura do triângulo falando.

A **relação fundamental da trigonometria**, $\sen^{2}\theta+\cos^{2}\theta=1$, sai de Pitágoras: se os catetos são $b$ e $c$ e a hipotenusa é $a$, então $\sen^{2}\theta+\cos^{2}\theta=\dfrac{b^{2}+c^{2}}{a^{2}}=1$. Ela vale para qualquer ângulo, e depois, no ciclo trigonométrico, continuará valendo para ângulos maiores que $90^{\circ}$ e negativos. Dado o seno de um ângulo agudo, o cosseno é a raiz positiva de $1-\sen^{2}\theta$; o sinal positivo vem de o ângulo ser agudo, e essa escolha de sinal é parte da resposta.

A tangente também se escreve como quociente: $\operatorname{tg}\theta=\dfrac{\sen\theta}{\cos\theta}$, pois $\dfrac{\text{oposto}/\text{hipotenusa}}{\text{adjacente}/\text{hipotenusa}}=\dfrac{\text{oposto}}{\text{adjacente}}$. As **razões inversas** completam o quadro: cossecante $\operatorname{cossec}\theta=\dfrac{1}{\sen\theta}$, secante $\sec\theta=\dfrac{1}{\cos\theta}$ e cotangente $\operatorname{cotg}\theta=\dfrac{1}{\operatorname{tg}\theta}=\dfrac{\cos\theta}{\sen\theta}$. Dividindo a relação fundamental por $\cos^{2}\theta$ ou por $\sen^{2}\theta$ surgem as identidades irmãs $1+\operatorname{tg}^{2}\theta=\sec^{2}\theta$ e $1+\operatorname{cotg}^{2}\theta=\operatorname{cossec}^{2}\theta$.

Com essas relações, o repertório de resolução cresce. Dado $\operatorname{tg}\theta=\dfrac{3}{4}$, por exemplo, montamos um triângulo de catetos $3$ e $4$, hipotenusa $5$, e lemos $\sen\theta=\dfrac{3}{5}$ e $\cos\theta=\dfrac{4}{5}$. Dado $\sen\theta$, a relação fundamental entrega o cosseno e o quociente entrega a tangente. Em todos os casos, a estratégia é a mesma: reconstruir o triângulo, real ou algébrico, e ler as três razões dele. Ângulo agudo é a hipótese que fixa os sinais positivos.

## 3. Aprofundamento Técnico e Mecanismos

Problemas com **dois triângulos** aparecem quando a distância até a base não pode ser medida, como na largura de um rio ou na altura de um morro. Observa-se o topo de dois pontos alinhados com a base, separados por uma distância conhecida $d$, com ângulos de elevação $\alpha$ e $\beta$. Se $x$ é a distância do ponto mais próximo à base e $h$ é a altura, então $\operatorname{tg}\alpha=\dfrac{h}{x}$ e $\operatorname{tg}\beta=\dfrac{h}{x+d}$, um sistema de duas equações nas incógnitas $h$ e $x$. Eliminando $x$, obtém-se $h$ só com $d$ e os ângulos.

Quando os pontos de observação estão em lados opostos da base, a distância total é a soma das projeções: $d=\dfrac{h}{\operatorname{tg}\alpha}+\dfrac{h}{\operatorname{tg}\beta}$. É o modelo da largura de um vale, da distância entre dois barcos vista de um farol e do ângulo sob o qual um prédio é visto de duas ruas. Reconhecer se as projeções se somam ou se subtraem, conforme os pontos estejam em lados opostos ou do mesmo lado, é a decisão geométrica central desses problemas.

A **inclinação em porcentagem** é a tangente multiplicada por $100$: uma estrada com placa de $10\%$ sobe $10$ m a cada $100$ m horizontais, e seu ângulo é $\operatorname{arctg}0{,}10\approx 5{,}7^{\circ}$. Não confunda porcentagem de inclinação com graus: $100\%$ de inclinação é $\operatorname{tg}\theta=1$, ou seja, $45^{\circ}$, e não uma parede vertical. Rampas de acessibilidade, telhados e pistas de skate são descritos nessa linguagem, e a conversão para ângulo passa sempre pela tangente.

Também entram as **componentes** de um deslocamento ou de uma força inclinada: um vetor de módulo $F$ formando ângulo $\theta$ com a horizontal se decompõe em $F\cos\theta$ na horizontal e $F\sen\theta$ na vertical. É o mesmo triângulo retângulo com hipotenusa $F$. Subir uma rampa, puxar um trenó com corda inclinada e decompor o peso num plano inclinado são aplicações diretas, e a escolha entre seno e cosseno depende de qual componente é adjacente ao ângulo marcado.

Um último mecanismo intermediário é a **leitura inversa das razões**: conhecida a tangente de um ângulo agudo, o ângulo fica determinado, e o mesmo vale para seno e cosseno, porque cada razão varia de forma monótona entre $0^{\circ}$ e $90^{\circ}$. Nas provas, isso aparece quando a questão fornece $\operatorname{tg}\theta=\dfrac{3}{4}$ e espera o reconhecimento do triângulo $3$-$4$-$5$, ou quando fornece uma inclinação em porcentagem e pede o ângulo aproximado a partir de uma tabela. Reconhecer o terno pitagórico escondido numa razão é um atalho legítimo: razões como $\dfrac{3}{5}$, $\dfrac{5}{13}$ e $\dfrac{8}{17}$ denunciam os ternos $3$-$4$-$5$, $5$-$12$-$13$ e $8$-$15$-$17$, e com eles seno, cosseno e tangente saem de imediato, sem raiz quadrada e sem sistema. Treinar esse reconhecimento transforma vários problemas de identidade em leitura direta do triângulo.

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM, esta camada aparece em questões com dois ângulos de observação, inclinação em porcentagem, decomposição de deslocamentos e valores de seno e cosseno fornecidos em tabela para ângulos não notáveis. A questão pode dar $\sen 20^{\circ}\approx 0{,}34$ e pedir uma altura: o trabalho é montar a razão certa e multiplicar, sem tentar calcular o seno. Quem reconhece qual razão foi fornecida e qual lado ela relaciona resolve em duas linhas.

Pegadinhas: aplicar $\sen(90^{\circ}-\theta)=\cos\theta$ ao contrário, trocando o complementar; esquecer a raiz quadrada ao usar a relação fundamental, entregando $\cos^{2}\theta$ como se fosse $\cos\theta$; somar projeções quando os pontos estão do mesmo lado, caso em que elas se subtraem; e ler inclinação de $10\%$ como ângulo de $10^{\circ}$. Outra é usar $\operatorname{tg}\theta=\dfrac{\cos\theta}{\sen\theta}$, invertendo o quociente: tangente é seno sobre cosseno, cotangente é o contrário.

Em sistemas de dois triângulos, o erro algébrico típico é isolar a incógnita errada e arrastar frações até o fim. O caminho limpo é expressar a altura nas duas equações e igualar, ou expressar as projeções em função da altura e usar a distância conhecida. Antes de calcular, vale estimar: o ângulo maior corresponde ao ponto mais próximo, e a altura deve ser compatível com as duas tangentes. Estimativa prévia denuncia sistema montado de cabeça para baixo.

## 5. Exemplo Resolvido Passo a Passo

De um ponto $A$, o topo de uma torre é visto sob ângulo de elevação de $45^{\circ}$. Afastando-se $20$ m em linha reta, no sentido oposto à torre, o ângulo passa a $30^{\circ}$. Desprezando a altura do observador, qual é a altura da torre? Passo um: modelar. Seja $h$ a altura e $x$ a distância de $A$ à base. Do ponto $A$, $\operatorname{tg}45^{\circ}=\dfrac{h}{x}=1$, logo $x=h$. Do ponto afastado, a distância à base é $x+20$ e $\operatorname{tg}30^{\circ}=\dfrac{h}{x+20}$.

Passo dois: resolver o sistema. Substituindo $x=h$ na segunda equação, $\dfrac{\sqrt{3}}{3}=\dfrac{h}{h+20}$. Multiplicando em cruz, $\sqrt{3}(h+20)=3h$, ou seja, $20\sqrt{3}=h(3-\sqrt{3})$ e $h=\dfrac{20\sqrt{3}}{3-\sqrt{3}}$. Racionalizando, $h=\dfrac{20\sqrt{3}(3+\sqrt{3})}{9-3}=\dfrac{20(3\sqrt{3}+3)}{6}=10(\sqrt{3}+1)$ m, aproximadamente $27{,}3$ m.

Passo três: conferir. Com $h\approx 27{,}3$ m, a distância de $A$ à base é $27{,}3$ m e a do ponto afastado é $47{,}3$ m; a razão $\dfrac{27{,}3}{47{,}3}\approx 0{,}577$ é exatamente $\operatorname{tg}30^{\circ}=\dfrac{\sqrt{3}}{3}\approx 0{,}577$. O sistema fecha. Repare que nenhum dos dois triângulos, sozinho, resolvia o problema: foi a distância conhecida entre os pontos de observação que amarrou as duas equações.

## Pontos-chave

- Complementares: $\sen(90^{\circ}-\theta)=\cos\theta$ e $\cos(90^{\circ}-\theta)=\sen\theta$.
- Relação fundamental: $\sen^{2}\theta+\cos^{2}\theta=1$, Pitágoras dividido pela hipotenusa ao quadrado.
- $\operatorname{tg}\theta=\dfrac{\sen\theta}{\cos\theta}$; inversas: cossecante, secante e cotangente.
- Dado um valor entre seno, cosseno e tangente de ângulo agudo, os outros dois se reconstroem.
- Dois pontos de observação geram sistema: projeções somam em lados opostos e subtraem do mesmo lado.
- Inclinação em porcentagem é $100\cdot\operatorname{tg}\theta$; $100\%$ corresponde a $45^{\circ}$, não a $90^{\circ}$.

## Fontes

- IEZZI, Gelson. Fundamentos de Matemática Elementar, volume 3: Trigonometria. São Paulo: Atual.
- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
