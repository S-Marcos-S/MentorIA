# 26.1 - Função Soma e Fatoração (Fundamentos)

## 1. Intuição e Cenário Real

Uma rampa inclinada de $30^\circ$ sobre um terreno já inclinado de $45^\circ$ forma, com a horizontal, um ângulo de $75^\circ$. Para calcular a altura alcançada, precisamos do seno de $75^\circ$, um ângulo que não está na tabela dos notáveis. A saída é decompor: $75^\circ = 45^\circ + 30^\circ$ e usar uma identidade que expresse o seno da soma a partir dos senos e cossenos das parcelas, que conhecemos exatamente.

O ponto de partida é um alerta: seno não é função linear, e $ \operatorname{sen}(a+b) \ne \operatorname{sen} a + \operatorname{sen} b$ em geral. Com $a = 30^\circ$ e $b = 60^\circ$, a soma dos senos vale $\frac{1}{2} + \frac{\sqrt{3}}{2} \approx 1{,}37$, maior que $1$, enquanto $\operatorname{sen} 90^\circ = 1$. Como o seno nunca passa de $1$, a distributividade imaginada é impossível, e é por isso que existem as fórmulas da soma e da diferença de arcos.

![Círculo trigonométrico com dois arcos e a corda entre suas extremidades](images/funcao-soma-fatoracao-fundamentos.svg)

Nesta parte apresentamos as seis fórmulas fundamentais: seno, cosseno e tangente da soma e da diferença. Elas são a ferramenta que gera quase tudo o que vem depois neste tema, do arco duplo à fatoração de somas em produtos. Dominar os sinais de cada fórmula, e saber reconstruí-las a partir de uma só, vale mais do que decorar seis linhas isoladas.

## 2. Fundamentos Básicos

As fórmulas do seno são $\operatorname{sen}(a+b) = \operatorname{sen} a \cos b + \operatorname{sen} b \cos a$ e $\operatorname{sen}(a-b) = \operatorname{sen} a \cos b - \operatorname{sen} b \cos a$. Repare na estrutura: cada parcela mistura um seno com um cosseno, e o sinal entre as parcelas acompanha o sinal dentro do parêntese. A frase clássica de memorização, minha terra tem palmeiras, onde canta o sabiá, codifica exatamente essa alternância seno-cosseno, seno-cosseno.

As fórmulas do cosseno são $\cos(a+b) = \cos a \cos b - \operatorname{sen} a \operatorname{sen} b$ e $\cos(a-b) = \cos a \cos b + \operatorname{sen} a \operatorname{sen} b$. Aqui as parcelas juntam funções iguais, cosseno com cosseno e seno com seno, e o sinal entre elas é o contrário do sinal do arco: soma dentro vira subtração fora. Essa troca de sinal é o detalhe mais cobrado e o erro mais comum em prova.

A tangente da soma é $\operatorname{tg}(a+b) = \frac{\operatorname{tg} a + \operatorname{tg} b}{1 - \operatorname{tg} a \operatorname{tg} b}$, e a da diferença, $\operatorname{tg}(a-b) = \frac{\operatorname{tg} a - \operatorname{tg} b}{1 + \operatorname{tg} a \operatorname{tg} b}$, sempre que as tangentes envolvidas existam e o denominador não se anule. Ela não é uma fórmula nova: sai dividindo o seno da soma pelo cosseno da soma e simplificando por $\cos a \cos b$, o que mostra a unidade do sistema.

Com essas fórmulas, qualquer ângulo que seja soma ou diferença de notáveis ganha valor exato. Para $75^\circ = 45^\circ + 30^\circ$: $\operatorname{sen} 75^\circ = \frac{\sqrt{2}}{2} \cdot \frac{\sqrt{3}}{2} + \frac{1}{2} \cdot \frac{\sqrt{2}}{2} = \frac{\sqrt{6} + \sqrt{2}}{4}$. Para $15^\circ = 45^\circ - 30^\circ$: $\operatorname{sen} 15^\circ = \frac{\sqrt{6} - \sqrt{2}}{4}$ e $\cos 15^\circ = \frac{\sqrt{6} + \sqrt{2}}{4}$. Note que $\cos 15^\circ = \operatorname{sen} 75^\circ$, como manda a complementaridade.

## 3. Aprofundamento Técnico e Mecanismos

De onde vem a fórmula do cosseno da diferença? No ciclo trigonométrico, tome os pontos $P = (\cos a, \operatorname{sen} a)$ e $Q = (\cos b, \operatorname{sen} b)$. A distância ao quadrado entre eles, pela fórmula da distância, simplifica para $2 - 2(\cos a \cos b + \operatorname{sen} a \operatorname{sen} b)$. Girando a figura de $-b$, o ponto $Q$ vai para $(1, 0)$ e $P$ vai para o arco $a - b$; a mesma corda mede então $2 - 2\cos(a-b)$. Igualando as duas expressões, nasce $\cos(a-b) = \cos a \cos b + \operatorname{sen} a \operatorname{sen} b$, válida para arcos quaisquer, não só agudos.

As outras fórmulas são filhas dessa. Trocando $b$ por $-b$ e usando que o cosseno é par e o seno é ímpar, obtemos $\cos(a+b)$. Usando a complementaridade, $\operatorname{sen}(a+b) = \cos(90^\circ - a - b)$, chega-se ao seno da soma. Ou seja: quem sabe demonstrar uma e conhece paridade e complementaridade reconstrói todas, sem depender da memória em dia de prova.

As fórmulas também funcionam ao contrário, reconhecendo padrões. A expressão $\operatorname{sen} 20^\circ \cos 40^\circ + \operatorname{sen} 40^\circ \cos 20^\circ$ é $\operatorname{sen} 60^\circ = \frac{\sqrt{3}}{2}$, sem calculadora. Do mesmo modo, $\cos 50^\circ \cos 20^\circ + \operatorname{sen} 50^\circ \operatorname{sen} 20^\circ = \cos 30^\circ$. Em questões de simplificação, o trabalho é enxergar a fórmula escondida, não expandir nada.

Outra leitura importante é algébrica: fixado $b$, a função $f(a) = \operatorname{sen}(a+b)$ é uma combinação de $\operatorname{sen} a$ e $\cos a$ com coeficientes constantes. Isso antecipa a forma $A \operatorname{sen} x + B \cos x$, que reaparecerá no aprofundamento como uma única senoide deslocada. A soma de arcos é, no fundo, a tradução de uma rotação: girar um ponto do ciclo mistura suas coordenadas exatamente com esses coeficientes.

Vale registrar também os arcos complementares e suplementares como casos particulares das fórmulas: $\operatorname{sen}(90^\circ - a) = \cos a$, $\cos(90^\circ - a) = \operatorname{sen} a$, $\operatorname{sen}(180^\circ - a) = \operatorname{sen} a$ e $\cos(180^\circ - a) = -\cos a$. Quem enxerga essas reduções como soma e diferença de arcos deixa de decorar tabelas separadas de redução ao primeiro quadrante: tudo é a mesma identidade aplicada a $90^\circ$ ou $180^\circ$, cujos seno e cosseno são conhecidos.

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM, a soma de arcos costuma aparecer disfarçada: uma rampa sobre outra inclinação, um vetor decomposto em eixos girados, uma onda resultante de duas componentes, ou simplesmente o pedido do valor exato de um ângulo como $75^\circ$, $15^\circ$ ou $105^\circ$. A questão raramente entrega a fórmula; ela espera que o estudante reconheça a decomposição em ângulos notáveis ou o padrão seno-cosseno escondido na expressão.

As pegadinhas principais são três. Primeira: distribuir a função sobre a soma, escrevendo $\operatorname{sen}(a+b) = \operatorname{sen} a + \operatorname{sen} b$, erro que um teste rápido com $30^\circ + 60^\circ$ desmascara. Segunda: errar o sinal do cosseno da soma, que é subtração entre os produtos. Terceira: aplicar a tangente da soma sem conferir se o denominador $1 - \operatorname{tg} a \operatorname{tg} b$ é diferente de zero, caso em que $a + b$ é múltiplo ímpar de $90^\circ$ e a tangente não existe.

Um cuidado de leitura: $\operatorname{sen}^2 x$ é o quadrado do seno, $(\operatorname{sen} x)^2$, enquanto $\operatorname{sen} 2x$ é o seno do arco dobrado; são objetos diferentes e a prova explora essa confusão visual. Também confira a unidade: se os arcos estão em radianos, a decomposição usa $\frac{\pi}{4} + \frac{\pi}{6}$ para o equivalente a $75^\circ$, e misturar graus com radianos na mesma conta invalida tudo.

Um formato frequente de questão é dar $\operatorname{sen} a$ e $\cos b$, com os quadrantes de $a$ e $b$, e pedir $\operatorname{sen}(a+b)$ ou $\cos(a-b)$. O caminho é completar os valores que faltam pela relação fundamental, decidindo os sinais pelos quadrantes, e só então aplicar a fórmula. Pular a discussão de sinal é o erro que as alternativas capturam: o módulo da resposta costuma estar certo, o sinal é que vem trocado.

## 5. Exemplo Resolvido Passo a Passo

Calcule o valor exato de $\cos 75^\circ$ e de $\operatorname{tg} 15^\circ$, sem calculadora.

Passo um: decomponha $75^\circ = 45^\circ + 30^\circ$ e aplique o cosseno da soma, lembrando a troca de sinal: $\cos 75^\circ = \cos 45^\circ \cos 30^\circ - \operatorname{sen} 45^\circ \operatorname{sen} 30^\circ = \frac{\sqrt{2}}{2} \cdot \frac{\sqrt{3}}{2} - \frac{\sqrt{2}}{2} \cdot \frac{1}{2} = \frac{\sqrt{6} - \sqrt{2}}{4} \approx 0{,}259$. O valor positivo e pequeno faz sentido: $75^\circ$ está perto de $90^\circ$, onde o cosseno se aproxima de zero.

Passo dois: para a tangente de $15^\circ = 45^\circ - 30^\circ$, use $\operatorname{tg}(a-b) = \frac{\operatorname{tg} a - \operatorname{tg} b}{1 + \operatorname{tg} a \operatorname{tg} b} = \frac{1 - \frac{\sqrt{3}}{3}}{1 + \frac{\sqrt{3}}{3}}$. Multiplicando numerador e denominador por $3$ e racionalizando, obtemos $\operatorname{tg} 15^\circ = 2 - \sqrt{3} \approx 0{,}268$. Confira a coerência: $\operatorname{tg} 15^\circ = \frac{\operatorname{sen} 15^\circ}{\cos 15^\circ}$, e a razão entre os valores exatos já calculados também simplifica para $2 - \sqrt{3}$.

## Pontos-chave

- $\operatorname{sen}(a \pm b) = \operatorname{sen} a \cos b \pm \operatorname{sen} b \cos a$: mistura seno com cosseno e mantém o sinal.
- $\cos(a \pm b) = \cos a \cos b \mp \operatorname{sen} a \operatorname{sen} b$: junta funções iguais e troca o sinal.
- $\operatorname{tg}(a \pm b) = \frac{\operatorname{tg} a \pm \operatorname{tg} b}{1 \mp \operatorname{tg} a \operatorname{tg} b}$, com denominador diferente de zero.
- Função trigonométrica não distribui sobre soma: $\operatorname{sen}(a+b) \ne \operatorname{sen} a + \operatorname{sen} b$.
- Ângulos como $15^\circ$, $75^\circ$ e $105^\circ$ ganham valor exato decompondo em notáveis.

## Fontes

- IEZZI, Gelson. Fundamentos de Matemática Elementar, volume 3: Trigonometria. São Paulo: Atual.
- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
