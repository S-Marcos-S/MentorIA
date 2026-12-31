# 16.3 - Pirâmides (Avançado)

## 1. Intuição e Cenário Real

Cortar uma pirâmide por um plano paralelo à base produz duas peças: uma pirâmide menor, semelhante à original, e um **tronco de pirâmide**, o sólido de duas bases paralelas e diferentes, como um balde, um copo ou a parte de baixo de uma pirâmide de degraus. Toda a teoria desta parte nasce de uma palavra: semelhança.

Se a seção está a uma fração $k$ da altura, contada do vértice, a pirâmide menor é semelhante à maior com razão linear $k$: suas arestas medem $k$ vezes as originais, suas áreas $k^2$ vezes e seu volume $k^3$ vezes. Cortar na metade da altura não divide o volume ao meio: a pirâmide do topo guarda só um oitavo do volume, e o tronco fica com sete oitavos.

![Diagrama de um tronco de pirâmide com duas bases paralelas de tamanhos diferentes](images/piramides-avancado.svg)

Nesta parte deduzimos as razões de semelhança, a fórmula do volume do tronco em função das áreas das duas bases e da altura, e resolvemos sólidos compostos em que pirâmides se encaixam em cubos, prismas e esferas de forma elementar. É o fechamento do estudo dos poliedros clássicos.

## 2. Fundamentos Básicos

Se um plano paralelo à base corta a pirâmide a uma distância do vértice igual a $k$ vezes a altura total, a seção é um polígono semelhante à base com razão $k$, e a pirâmide menor, do vértice à seção, é semelhante à pirâmide inteira com a mesma razão. Consequências: áreas na razão $k^2$ e volumes na razão $k^3$. Para $k = \dfrac{1}{2}$, a seção tem um quarto da área da base e a pirâmide menor, um oitavo do volume.

O **tronco de pirâmide** de bases paralelas tem duas bases semelhantes, a maior de área $B$ e a menor de área $b$, altura $h$ igual à distância entre elas, e faces laterais trapezoidais. Seu volume pode ser calculado como diferença entre a pirâmide inteira e a pirâmide menor retirada, caminho que sempre funciona quando conhecemos a altura total ou a razão de semelhança.

A fórmula fechada do volume do tronco é $V = \dfrac{h}{3} \left( B + b + \sqrt{Bb} \right)$. Ela resume a diferença das duas pirâmides e vale para qualquer tronco de bases paralelas, quadrangular, triangular ou hexagonal. O termo $\sqrt{Bb}$, média geométrica das áreas, é a assinatura da fórmula e o termo que mais se esquece ao tentar reconstruí-la de memória.

Na pirâmide regular truncada, as faces laterais são trapézios isósceles congruentes, cuja altura é o apótema do tronco. A área lateral é a soma das áreas dos trapézios, cada um com bases iguais aos lados das duas bases do tronco e altura igual a esse apótema, que se relaciona com a altura do tronco e a diferença dos apótemas das bases por Pitágoras.

## 3. Aprofundamento Técnico e Mecanismos

A razão de semelhança também se lê ao contrário: se a área da seção é um quarto da área da base, então $k^2 = \dfrac{1}{4}$ e $k = \dfrac{1}{2}$, ou seja, o corte está na metade da altura. Se o volume da pirâmide menor é um vinte e sete avos do total, $k^3 = \dfrac{1}{27}$ e $k = \dfrac{1}{3}$. Extrair raiz quadrada para áreas e cúbica para volumes é o gesto que converte razão de medidas em posição do corte.

Sólidos compostos com pirâmides seguem soma e diferença: um cubo com uma pirâmide escavada, um prisma com telhado piramidal, duas pirâmides coladas pela base formando um octaedro. Em cada peça, identifique base e altura próprias; o erro típico é usar a altura do sólido inteiro na pirâmide que ocupa só parte dele.

A pirâmide inscrita num cubo, com base coincidindo com uma face e vértice no centro da face oposta ou no centro do cubo, tem volume fácil pela razão um terço: base igual à face e altura igual à aresta, ou metade dela. Comparar esse volume com o do cubo dispensa medidas, e a fração resultante é a resposta que a questão espera.

Por fim, encher e esvaziar: um recipiente em forma de tronco ou de pirâmide invertida, enchido até certa altura, forma um sólido semelhante ao recipiente inteiro. A fração do volume ocupada é o cubo da fração da altura, fato que surpreende: encher até a metade da altura de uma taça cônica ou piramidal é só um oitavo da capacidade.

## 4. Como o ENEM Cobra e Pegadinhas

Nas provas avançadas, o tronco aparece como balde, copo, caixa de papelão sem tampa alargada, ou pirâmide cortada por plano paralelo com razão dada. A primeira decisão é identificar $B$, $b$ e $h$ do tronco, ou a razão $k$ do corte, antes de escolher entre a fórmula fechada e a diferença de pirâmides.

Pegadinhas: tratar o corte na metade da altura como metade do volume; esquecer o termo $\sqrt{Bb}$ na fórmula do tronco; usar a altura da pirâmide inteira como altura do tronco; e confundir razão de áreas com razão linear ao localizar o corte. Cada uma dessas trocas produz uma alternativa errada preparada no enunciado.

Outra armadilha é a semelhança lida do lado errado: $k$ é medido do vértice para a base. Se o corte está a dois terços da altura contados da base, a pirâmide menor tem altura de um terço do total e $k = \dfrac{1}{3}$, não dois terços. Desenhar a pirâmide e marcar o corte evita a inversão.

A fórmula do tronco também se aplica, com a mesma estrutura, ao tronco de cone, trocando as áreas das bases circulares: é a mesma média geométrica aparecendo, porque a dedução só usa semelhança e a fórmula do volume da pirâmide ou do cone. Reconhecer a família de fórmulas, em vez de decorar cada uma isolada, reduz a memória necessária e aumenta a chance de reconstruir a fórmula certa sob pressão de prova. Se o termo do meio sumir da lembrança, a diferença entre os dois sólidos semelhantes o recupera em poucas linhas.

Em problemas de enchimento, a variável tempo entra pela vazão: se um recipiente piramidal recebe líquido a taxa constante, a altura sobe cada vez mais devagar, porque as seções horizontais aumentam. Gráficos de altura em função do tempo, com crescimento rápido no início e lento depois, são a tradução visual do cubo da razão de semelhança, e questões que misturam geometria com leitura de gráfico cobram exatamente essa interpretação.

Como fechamento, vale comparar tronco de pirâmide e prisma truncado, os dois sólidos cortados destes capítulos: no prisma truncado, as bases são congruentes e o volume usa a média das arestas laterais; no tronco de pirâmide, as bases são semelhantes e diferentes, e o volume usa a média geométrica das áreas. Confundir os dois troncos é o erro final a evitar, e o critério é simples: bases iguais indicam prisma, bases de tamanhos diferentes indicam pirâmide. Com esse mapa, os poliedros clássicos estão completos e prontos para os corpos redondos.

## 5. Exemplo Resolvido Passo a Passo

Um tronco de pirâmide quadrangular regular tem bases de lados $10$ cm e $4$ cm e altura $6$ cm. Determine seu volume pela fórmula do tronco e confira pela diferença de pirâmides.

Passo um: as áreas das bases são $B = 100$ cm$^2$ e $b = 16$ cm$^2$, e $\sqrt{Bb} = \sqrt{1600} = 40$ cm$^2$. Passo dois: pela fórmula, $V = \dfrac{6}{3} (100 + 16 + 40) = 2 \cdot 156 = 312$ cm$^3$. Passo três, conferindo: a razão linear é $\dfrac{4}{10} = \dfrac{2}{5}$, logo a altura da pirâmide menor é $\dfrac{2}{5}$ da total; como o tronco tem $6$ cm, a altura total é $10$ cm e a menor, $4$ cm. Os volumes são $\dfrac{1}{3} \cdot 100 \cdot 10 = \dfrac{1000}{3}$ e $\dfrac{1}{3} \cdot 16 \cdot 4 = \dfrac{64}{3}$, cuja diferença é $\dfrac{936}{3} = 312$ cm$^3$, confirmando a fórmula.

## Pontos-chave

- Seção paralela à base gera pirâmide menor semelhante, com razão linear $k$ medida do vértice.
- Áreas na razão $k^2$ e volumes na razão $k^3$; metade da altura guarda um oitavo do volume.
- Tronco de pirâmide: duas bases paralelas semelhantes, faces laterais trapezoidais.
- Volume do tronco: $V = \dfrac{h}{3} \left( B + b + \sqrt{Bb} \right)$, sem esquecer a média geométrica.
- Ler ao contrário: razão de áreas pede raiz quadrada, razão de volumes pede raiz cúbica para achar $k$.
- Recipiente piramidal enchido até fração $k$ da altura guarda fração $k^3$ da capacidade.

## Fontes

- DOLCE, Osvaldo; POMPEO, José Nicolau. Fundamentos de Matemática Elementar, volume 10: Geometria Espacial. São Paulo: Atual.
- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
