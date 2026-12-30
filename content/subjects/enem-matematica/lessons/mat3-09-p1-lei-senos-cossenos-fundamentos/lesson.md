# 9.1 - Lei dos Senos e Cossenos (Fundamentos)

## 1. Intuição e Cenário Real

Nem todo triângulo tem ângulo reto. O terreno triangular entre três ruas, a distância entre dois barcos vista de um farol, a estrutura de uma ponte: nesses casos, seno, cosseno e Pitágoras, do jeito que aprendemos no triângulo retângulo, não se aplicam diretamente. Precisamos de leis que funcionem em **triângulos quaisquer**, e elas são duas: a **lei dos senos** e a **lei dos cossenos**. Juntas, elas resolvem qualquer triângulo a partir de três dados adequados.

A lei dos senos trata da proporção entre lados e ângulos opostos: quanto maior o ângulo, maior o lado que fica de frente para ele, e essa relação é exatamente proporcional aos senos. A lei dos cossenos, que veremos na próxima parte, generaliza Pitágoras para ângulos diferentes de $90^\circ$. Nesta parte, concentramos na lei dos senos: enunciado, significado geométrico com a circunferência circunscrita, critério de uso e os cuidados com ângulos suplementares.

![Triângulo qualquer inscrito numa circunferência, com lados a, b e c opostos aos vértices](images/lei-senos-cossenos.svg)

A convenção de notação é essencial. Num triângulo de vértices $A$, $B$ e $C$, chamamos de $a$ o lado oposto ao vértice $A$, de $b$ o lado oposto a $B$ e de $c$ o lado oposto a $C$. Lado e ângulo de mesma letra formam um par oposto, e é sempre o par que a lei dos senos compara. Trocar as letras sem trocar os pares é a origem da maioria dos erros.

## 2. Fundamentos Básicos

A **lei dos senos** afirma que, em qualquer triângulo, a razão entre cada lado e o seno do ângulo oposto é a mesma para os três lados:

$$\frac{a}{\operatorname{sen}\hat{A}} = \frac{b}{\operatorname{sen}\hat{B}} = \frac{c}{\operatorname{sen}\hat{C}} = 2R,$$

em que $R$ é o raio da circunferência circunscrita ao triângulo, aquela que passa pelos três vértices. A constante comum vale o diâmetro $2R$. No caso particular do triângulo retângulo, a hipotenusa é o diâmetro e o seno do ângulo reto vale $1$, de modo que a lei devolve exatamente o que já sabíamos: lado sobre seno do ângulo oposto igual à hipotenusa.

A ideia da demonstração é curta. Trace a altura a partir de $C$ até o lado $c$; ela forma dois triângulos retângulos, nos quais a mesma altura se escreve como $b \cdot \operatorname{sen}\hat{A}$ e como $a \cdot \operatorname{sen}\hat{B}$. Igualando as duas expressões e dividindo por $\operatorname{sen}\hat{A} \cdot \operatorname{sen}\hat{B}$, obtemos $\dfrac{a}{\operatorname{sen}\hat{A}} = \dfrac{b}{\operatorname{sen}\hat{B}}$. Repetindo com outra altura, entra o terceiro par. Ou seja, a lei dos senos é a trigonometria do triângulo retângulo aplicada duas vezes, uma para cada lado da altura.

O critério de uso é direto: a lei dos senos entra quando conhecemos um **par completo** lado-ângulo oposto e mais um elemento, seja outro ângulo, para achar o lado correspondente, seja outro lado, para achar o ângulo correspondente. Se nenhum par está completo, como quando conhecemos dois lados e o ângulo entre eles, a lei dos senos não tem por onde começar, e o caminho é a lei dos cossenos, tema da parte seguinte.

## 3. Aprofundamento Técnico e Mecanismos

Um exemplo com ângulos notáveis mostra a mecânica. Num triângulo com $\hat{A} = 30^\circ$, $\hat{B} = 45^\circ$ e lado $a = 10$, oposto ao ângulo de $30^\circ$, queremos o lado $b$. A proporção é $\dfrac{10}{\operatorname{sen}30^\circ} = \dfrac{b}{\operatorname{sen}45^\circ}$, isto é, $\dfrac{10}{1/2} = \dfrac{b}{\sqrt{2}/2}$, donde $20 = \dfrac{2b}{\sqrt{2}}$ e $b = 10\sqrt{2}$. Repare que o lado maior, $b$, ficou oposto ao ângulo maior, $45^\circ$, como a intuição pede: a conferência de ordem entre lados e ângulos é um teste de sanidade gratuito.

Quando o desconhecido é um ângulo, aparece um cuidado especial: ângulos suplementares têm o mesmo seno, pois $\operatorname{sen}(180^\circ - \theta) = \operatorname{sen}\theta$. Se a conta fornece $\operatorname{sen}\hat{B} = \dfrac{1}{2}$, o ângulo pode ser $30^\circ$ ou $150^\circ$, e é preciso decidir pela figura e pela soma dos ângulos internos. Esse é o chamado caso ambíguo, que aprofundaremos na terceira parte; por ora, guarde que seno sozinho não determina o ângulo, pois há sempre o suplementar à espreita.

A constante $2R$ também resolve problemas de circunferência: conhecido um lado e o ângulo oposto, o raio circunscrito sai de $R = \dfrac{a}{2\operatorname{sen}\hat{A}}$. Se o ângulo oposto é reto, o raio é metade do lado, recuperando o fato de que a hipotenusa é diâmetro. Se o ângulo oposto é de $30^\circ$, o lado iguala o raio, pois $a = 2R \cdot \dfrac{1}{2} = R$. Essas leituras rápidas aparecem em questões de geometria com circunferência e cordas, em que o triângulo inscrito é apenas o veículo da conta.

Por fim, a lei dos senos organiza a comparação de lados sem calcular nenhum deles: lados são proporcionais aos senos dos ângulos opostos, logo a ordem dos lados acompanha a ordem dos ângulos. Num triângulo de ângulos $50^\circ$, $60^\circ$ e $70^\circ$, o maior lado é o oposto a $70^\circ$ e o menor, o oposto a $50^\circ$. Questões que pedem apenas o maior ou o menor lado se resolvem com essa observação, sem fórmula nenhuma.

Vale ainda registrar a leitura proporcional da lei: lados e senos dos ângulos opostos crescem na mesma razão, de modo que dobrar um lado, mantido o ângulo oposto, dobra a constante $2R$ e reorganiza todo o triângulo. Em problemas de escala e de desenho técnico, essa proporcionalidade permite transferir medidas entre a figura do papel e a figura real usando um único par conhecido como referência, sem medir os demais lados no terreno.

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM, a lei dos senos aparece em distâncias inacessíveis: dois pontos separados por um rio, um barco observado de dois lugares, um terreno triangular com dois ângulos medidos. O enunciado fornece dois ângulos e um lado, ou um par lado-ângulo e outro lado, e pede a distância que não pode ser medida diretamente. Desenhar o triângulo e rotular os pares opostos é o primeiro passo, antes de qualquer substituição.

A pegadinha central é montar a proporção com pares trocados, dividindo um lado pelo seno de um ângulo que não é o oposto a ele. A segunda é esquecer que o terceiro ângulo sai da soma $180^\circ$, e tentar usar a lei com apenas dois ângulos sem completar o triângulo. A terceira é ignorar o suplementar quando o desconhecido é um ângulo: a alternativa errada costuma ser justamente o ângulo suplementar do correto, ou o correto quando a figura pedia o suplementar.

Também há o uso indevido da lei dos senos quando não existe par completo, por exemplo com dois lados e o ângulo entre eles. Nesse caso, a proporção nem sequer pode ser escrita com um único desconhecido, sinal de que a ferramenta certa é a lei dos cossenos. Reconhecer qual lei cabe em cada configuração de dados é, em si, uma habilidade cobrada, e voltaremos a ela com um quadro de decisão na terceira parte.

## 5. Exemplo Resolvido Passo a Passo

Um triângulo tem ângulos $\hat{A} = 45^\circ$ e $\hat{B} = 60^\circ$, e o lado oposto a $\hat{A}$ mede $a = 10$ cm. Determine o lado $b$, oposto a $\hat{B}$, e o raio da circunferência circunscrita.

Passo um: o par completo é o lado $a$ com o ângulo $\hat{A}$. A lei dos senos dá $\dfrac{10}{\operatorname{sen}45^\circ} = \dfrac{b}{\operatorname{sen}60^\circ}$, isto é, $\dfrac{10}{\sqrt{2}/2} = \dfrac{b}{\sqrt{3}/2}$. Simplificando, $10\sqrt{2} = \dfrac{2b}{\sqrt{3}}$, logo $b = \dfrac{10\sqrt{6}}{2} = 5\sqrt{6}$ cm, aproximadamente $12{,}2$ cm, maior que $a$, como convém ao ângulo maior.

Passo dois: a constante da lei é o diâmetro circunscrito: $2R = \dfrac{a}{\operatorname{sen}\hat{A}} = \dfrac{10}{\sqrt{2}/2} = 10\sqrt{2}$, portanto $R = 5\sqrt{2}$ cm, aproximadamente $7{,}1$ cm. Repare que não precisamos do terceiro ângulo para nenhuma das duas respostas, porque o par completo já ancorava a proporção inteira.

## Pontos-chave

- Lei dos senos: $\dfrac{a}{\operatorname{sen}\hat{A}} = \dfrac{b}{\operatorname{sen}\hat{B}} = \dfrac{c}{\operatorname{sen}\hat{C}} = 2R$.
- Lado e ângulo de mesma letra formam o par oposto; a proporção só compara pares corretos.
- A lei entra quando há um par completo lado-ângulo oposto e mais um elemento conhecido.
- Ângulos suplementares têm o mesmo seno: ao achar um ângulo, considere também $180^\circ$ menos ele.
- A ordem dos lados acompanha a ordem dos ângulos opostos; o raio circunscrito é $R = \dfrac{a}{2\operatorname{sen}\hat{A}}$.

## Fontes

- DOLCE, Osvaldo; POMPEO, José Nicolau. Fundamentos de Matemática Elementar, volume 9: Geometria Plana. São Paulo: Atual.
- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- LIMA, Elon Lages; CARVALHO, Paulo Cezar Pinto; WAGNER, Eduardo; MORGADO, Augusto César. A Matemática do Ensino Médio, volume 2. Rio de Janeiro: SBM.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
