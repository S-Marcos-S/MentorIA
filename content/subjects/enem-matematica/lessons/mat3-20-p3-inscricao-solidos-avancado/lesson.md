# 20.3 - Inscrição de Sólidos (Avançado)

## 1. Intuição e Cenário Real

Qual é o maior tanque cilíndrico que cabe dentro de uma esfera de contenção? E o maior cone que se pode tornear a partir de uma bola maciça? Perguntas de **otimização** como essas são a camada avançada da inscrição: entre todos os sólidos inscritos numa esfera, um deles tem volume máximo, e encontrá-lo combina a relação de inscrição com o estudo de uma função de uma variável. É geometria espacial conversando com funções, exatamente o tipo de ponte que as provas mais exigentes adoram.

Outra camada é a das **condições de existência**. Nem todo poliedro admite esfera inscrita tangente a todas as faces, nem todo poliedro admite esfera circunscrita passando por todos os vértices. Cubo e tetraedro regular admitem as duas; o bloco retangular alongado admite só a circunscrita; uma pirâmide de base retangular genérica pode não admitir nenhuma das duas. Decidir se o encaixe existe, antes de calcular, é raciocínio de nível avançado.

Nesta parte resolvemos a otimização do cilindro e do cone inscritos na esfera, tratamos da esfera tangente às arestas do cubo, de encaixes compostos com espaço livre em várias camadas e de razões extremas entre sólidos encaixados. O fio condutor continua sendo a seção plana, agora acompanhada de análise de extremos: derivada quando convém, desigualdade entre médias quando a questão pede elegância sem cálculo.

![Diagrama de um cubo com uma esfera inscrita tangente às faces](images/inscricao-solidos-avancado.svg)

## 2. Fundamentos Básicos

**Maior cilindro inscrito na esfera** de raio $R$. Com altura $h$ e raio da base $r$, vale $r^{2}=R^{2}-\dfrac{h^{2}}{4}$ e o volume é $V=\pi r^{2}h=\pi\left(R^{2}h-\dfrac{h^{3}}{4}\right)$. Derivando em $h$ e igualando a zero, $R^{2}-\dfrac{3h^{2}}{4}=0$, donde $h=\dfrac{2R}{\sqrt{3}}$ e $r=R\sqrt{\dfrac{2}{3}}$. O volume máximo é $\dfrac{4\pi R^{3}}{3\sqrt{3}}$, que corresponde à fração $\dfrac{1}{\sqrt{3}}\approx 58\%$ do volume da esfera. Sem derivada, a desigualdade das médias sobre os fatores de $V^{2}$ leva ao mesmo ponto.

**Maior cone inscrito na esfera** de raio $R$. Com altura $h$, o raio da base satisfaz $r^{2}=h(2R-h)$ e o volume é $V=\dfrac{1}{3}\pi h^{2}(2R-h)$. A derivada se anula em $h=\dfrac{4R}{3}$, dois terços do diâmetro, com $r^{2}=\dfrac{8R^{2}}{9}$. O volume máximo é $\dfrac{32\pi R^{3}}{81}$, ou seja, $\dfrac{8}{27}\approx 30\%$ do volume da esfera. Repare no padrão: no ótimo, a altura do cone é o dobro da distância do centro da esfera ao plano da base, contada do lado certo.

A **esfera tangente às arestas do cubo** de aresta $a$ tem centro no centro do cubo e toca cada aresta em seu ponto médio. A distância do centro ao ponto médio de uma aresta é metade da diagonal da face, logo o raio é $\dfrac{a\sqrt{2}}{2}$. Ela é a esfera intermediária entre a inscrita, de raio $\dfrac{a}{2}$, e a circunscrita, de raio $\dfrac{a\sqrt{3}}{2}$: os três raios estão na proporção $1:\sqrt{2}:\sqrt{3}$. Questões que falam em tocar as arestas estão pedindo exatamente esse valor do meio.

Sobre **existência**: um poliedro admite esfera circunscrita se, e somente se, existe um ponto equidistante de todos os vértices; admite esfera inscrita se, e somente se, existe um ponto equidistante de todos os planos das faces, com os pontos de tangência dentro das faces. Poliedros regulares admitem as duas, com centro comum. Prismas retos admitem esfera circunscrita quando a base é inscritível numa circunferência; pirâmides regulares sempre admitem as duas esferas, pelo eixo de simetria.

## 3. Aprofundamento Técnico e Mecanismos

Encaixes **compostos** empilham relações: uma esfera dentro de um cilindro dentro de um cubo, um cone dentro de uma esfera dentro de um cilindro, esferas menores ocupando os cantos de uma caixa. O método é encadear as igualdades de contato de dentro para fora ou de fora para dentro, sem pular elos. Se a esfera de raio $r$ está inscrita no cilindro equilátero e este está inscrito no cubo com eixo vertical, então o cilindro tem raio $r$ e altura $2r$, e a aresta do cubo é $2r$: os três sólidos compartilham a mesma medida-chave.

Razões extremas também aparecem sem otimização formal. Com $a=\dfrac{2R}{\sqrt{3}}$, o volume do cubo é $\dfrac{8R^{3}}{3\sqrt{3}}$ e o da esfera $\dfrac{4\pi R^{3}}{3}$, razão $\dfrac{2}{\sqrt{3}\pi}\approx 37\%$. Já o tetraedro regular inscrito na esfera ocupa cerca de $12\%$ do volume esférico. Comparar ocupações de sólidos inscritos na mesma esfera é um exercício de razão que dispensa conhecer $R$, pois ele se cancela.

Outra técnica avançada é a **seção que não passa pelo centro**. Quando um plano corta a esfera a uma distância $d$ do centro, a seção é um círculo de raio $\sqrt{R^{2}-d^{2}}$. Isso governa calotas, segmentos esféricos e o contato de esferas com planos inclinados, como uma bola apoiada numa rampa dentro de uma caixa. A relação $r_{\text{seção}}^{2}+d^{2}=R^{2}$ é a mesma estrutura de Pitágoras da inscrição, apenas com o plano deslocado: reconhecer a estrutura vale mais que decorar cada caso.

Por fim, a leitura por **semelhança e escala**: se todos os sólidos de um encaixe são ampliados pelo mesmo fator $k$, áreas multiplicam por $k^{2}$, volumes por $k^{3}$ e razões entre volumes não mudam. Por isso as frações de ocupação calculadas para $R=1$ valem para qualquer tamanho, e questões de razão podem ser resolvidas com o valor mais conveniente, muitas vezes $R=3$ para evitar frações. Escolher a escala de trabalho é uma decisão estratégica legítima, não um truque.

## 4. Como o ENEM Cobra e Pegadinhas

No nível avançado, as questões misturam inscrição com funções, porcentagens, razão e proporção e leitura de gráficos, ou pedem o maior e o menor valor possível de alguma medida. O enunciado pode não dizer máximo, mas dizer maior tanque, maior peça, melhor aproveitamento: é otimização disfarçada. Monte a função de uma variável usando a relação de inscrição e só então procure o extremo, por derivada, vértice da parábola ou desigualdade das médias.

Pegadinhas: otimizar a área lateral quando pedem volume, pois os ótimos são diferentes; esquecer o domínio, aceitando altura maior que o diâmetro; usar a esfera tangente às arestas como se fosse a inscrita, trocando $\dfrac{a\sqrt{2}}{2}$ por $\dfrac{a}{2}$; e afirmar existência de esfera inscrita em qualquer poliedro. Em encaixes compostos, o erro típico é igualar medidas de sólidos que não se tocam diretamente, pulando o sólido do meio.

Também é comum a questão dar o volume máximo já calculado e pedir o raio da esfera, invertendo a cadeia: nesse caso, isole $R$ na fórmula do volume máximo em vez de refazer a otimização. E em razões de ocupação, confira a direção da fração e se ela é menor que um quando o numerador é o sólido de dentro: uma fração maior que um nesse contexto denuncia inversão ou erro de fórmula antes de qualquer conta fina.

## 5. Exemplo Resolvido Passo a Passo

Determine as dimensões e o volume do maior cilindro inscrito numa esfera de raio $3$ cm. Passo um: montar a função. Com altura $h$, a relação de inscrição dá $r^{2}=9-\dfrac{h^{2}}{4}$, e o volume é $V(h)=\pi\left(9h-\dfrac{h^{3}}{4}\right)$, para $h$ entre $0$ e $6$. Nos extremos o volume é zero: cilindro degenerado em disco ou em segmento. O máximo está no interior do intervalo, onde a derivada se anula.

Passo dois: otimizar. $V'(h)=\pi\left(9-\dfrac{3h^{2}}{4}\right)=0$ implica $h^{2}=12$, ou seja, $h=2\sqrt{3}$ cm, aproximadamente $3{,}46$ cm. O raio da base sai da relação: $r^{2}=9-3=6$, $r=\sqrt{6}$ cm. Note que $h=\dfrac{2R}{\sqrt{3}}$ e $r=R\sqrt{\dfrac{2}{3}}$ com $R=3$, exatamente as fórmulas gerais: conferir com o caso geral é parte da resolução, não um extra.

Passo três: o volume máximo é $V=\pi r^{2}h=\pi\cdot 6\cdot 2\sqrt{3}=12\sqrt{3}\pi$ cm³, cerca de $65$ cm³. A esfera tem volume $36\pi$ cm³, cerca de $113$ cm³, e a razão é $\dfrac{12\sqrt{3}\pi}{36\pi}=\dfrac{1}{\sqrt{3}}\approx 58\%$, como prevê a teoria. O maior cilindro aproveita pouco mais da metade da esfera: mesmo no ótimo, os polos esféricos cobram seu preço em espaço livre.

## Pontos-chave

- Maior cilindro na esfera: $h=\dfrac{2R}{\sqrt{3}}$, $r=R\sqrt{\dfrac{2}{3}}$, ocupando $\dfrac{1}{\sqrt{3}}$ do volume esférico.
- Maior cone na esfera: $h=\dfrac{4R}{3}$, ocupando $\dfrac{8}{27}$ do volume da esfera.
- Esfera tangente às arestas do cubo: raio $\dfrac{a\sqrt{2}}{2}$; os três raios do cubo estão na proporção $1:\sqrt{2}:\sqrt{3}$.
- Existência: circunscrita exige ponto equidistante dos vértices; inscrita, ponto equidistante das faces.
- Seção a distância $d$ do centro: raio $\sqrt{R^{2}-d^{2}}$, a mesma estrutura de Pitágoras deslocada.
- Razões de ocupação não dependem da escala: calcule com o $R$ mais conveniente e confira se a fração faz sentido.

## Fontes

- DOLCE, Osvaldo; POMPEO, José Nicolau. Fundamentos de Matemática Elementar, volume 10: Geometria Espacial. São Paulo: Atual.
- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
