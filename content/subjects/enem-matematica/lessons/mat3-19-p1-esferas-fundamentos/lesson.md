# 19.1 - Esferas (Fundamentos)

## 1. Intuição e Cenário Real

Bola de futebol, laranja, globo terrestre, gota de água e bolha de sabão têm a mesma forma idealizada: a **esfera**. Ela é o sólido mais simétrico que existe, igual em todas as direções, e é por isso que a natureza a escolhe para guardar volume com o mínimo de superfície. Girando um semicírculo em torno do seu diâmetro, geramos a esfera, e cada corte pelo centro devolve um círculo perfeito.

A ideia central desta parte é que uma única medida, o raio, determina tudo. Área da superfície e volume saem de duas fórmulas curtas, ligadas pela relação de Arquimedes com o cilindro que abraça a esfera. A segunda ideia é distinguir a esfera maciça da sua superfície: volume mede o miolo, área mede a casca, e confundir os dois é o erro que a prova mais explora neste tema.

Também vamos nomear os elementos: centro, raio, diâmetro, círculo máximo e hemisfério. Quase toda questão começa convertendo diâmetro em raio ou reconhecendo que o corte pelo centro é um círculo de mesmo raio. Quem faz esse desenho simples, a esfera vista de frente como um círculo, transforma o problema espacial numa figura plana familiar antes de aplicar qualquer fórmula.

![Diagrama de uma esfera com centro, raio e círculo máximo destacados](images/esferas-fundamentos.svg)

## 2. Fundamentos Básicos

A **esfera** de centro $O$ e raio $r$ é o conjunto dos pontos do espaço cuja distância até $O$ é menor ou igual a $r$: é o sólido maciço, o miolo. A **superfície esférica** é só a casca, os pontos cuja distância até $O$ é exatamente $r$. O **diâmetro** é o segmento que passa pelo centro ligando dois pontos da superfície, medindo $2r$. Em linguagem de prova, área da esfera significa área da superfície esférica.

Um plano que passa pelo centro corta a esfera num **círculo máximo**, de mesmo raio $r$ e área $\pi r^{2}$, o maior círculo que cabe na esfera. Esse círculo divide a esfera em dois **hemisférios** iguais, como o equador divide a Terra. Planos que não passam pelo centro cortam círculos menores, tema da próxima parte. A vista de frente da esfera é sempre um círculo máximo, e é nele que os encaixes se desenham.

A área da superfície esférica é $A=4\pi r^{2}$: exatamente quatro vezes a área do círculo máximo, ou a área lateral do cilindro circunscrito à esfera. A superfície da esfera não se planifica sem distorção, como mostram os mapas-múndi, e por isso a fórmula não vem de um desenrolar, mas da comparação de Arquimedes com o cilindro. Dobrar o raio quadruplica a área, pois o raio entra ao quadrado.

O volume da esfera é $V=\dfrac{4}{3}\pi r^{3}$. Arquimedes mostrou que a esfera ocupa dois terços do cilindro circunscrito a ela, de raio $r$ e altura $2r$, cujo volume é $2\pi r^{3}$; dois terços disso são $\dfrac{4}{3}\pi r^{3}$. Dobrar o raio multiplica o volume por oito, pois o raio entra ao cubo. Área e volume se ligam por $V=\dfrac{r}{3}A$, relação útil para ir de uma grandeza à outra.

## 3. Aprofundamento Técnico e Mecanismos

O hemisfério pede cuidado com as superfícies. Sua área curva é metade da esfera, $2\pi r^{2}$; sua área total soma o círculo da base, $2\pi r^{2}+\pi r^{2}=3\pi r^{2}$. Seu volume é metade do volume da esfera, $\dfrac{2}{3}\pi r^{3}$. Uma tigela hemisférica aberta usa a área curva por dentro e por fora se a espessura importar, e sua capacidade é o volume do hemisfério, sem somar base alguma.

As fórmulas se invertem com raízes. Dada a área, $r=\sqrt{\dfrac{A}{4\pi}}$; dado o volume, $r=\sqrt[3]{\dfrac{3V}{4\pi}}$. Os números da banca são escolhidos para dar raios inteiros: área $36\pi$ entrega raio três, volume $36\pi$ também entrega raio três, coincidência simpática desse valor. Reconhecer quadrados e cubos perfeitos escondidos nas respostas acelera o caminho de volta sem calculadora.

A relação $V=\dfrac{r}{3}A$ permite pular etapas: se a questão dá a área e pede o volume, basta achar o raio e multiplicar. Do mesmo modo, $A=\dfrac{3V}{r}$ vai do volume à área. Essas pontes entre as duas fórmulas aparecem em problemas de pintura de bolas, de material de cascas esféricas e de comparação entre esferas de tamanhos diferentes com o mesmo material ou a mesma capacidade.

Unidades e aproximação seguem o padrão dos corpos redondos: área em unidade quadrada, volume em cúbica, capacidade em litros com $1\ \text{dm}^{3}=1\ \text{L}$, e $\pi$ aproximado só no passo final quando o enunciado mandar. O erro mais caro continua sendo o diâmetro no lugar do raio: na área ele multiplica por quatro, no volume multiplica por oito, porque os expoentes são dois e três respectivamente.

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM, a esfera aparece em bolas, globos, tanques esféricos, gotas, planetas e embalagens arredondadas. O enunciado costuma dar o diâmetro, pedir área de material ou capacidade, e às vezes comparar duas esferas ou uma esfera com o cilindro ou o cubo que a contém. A aproximação indicada para $\pi$, três ou três vírgula catorze, deve entrar só no fim, mantendo os cancelamentos visíveis durante a conta inteira.

As pegadinhas clássicas são quatro. Primeira: diâmetro como raio, erro multiplicado por quatro na área e por oito no volume. Segunda: trocar área com volume, respondendo material numa pergunta de capacidade. Terceira: área total do hemisfério esquecendo a base, ou somando a base numa tigela aberta. Quarta: achar que dobrar o raio dobra área e volume, quando a área quadruplica e o volume multiplica por oito, pelos expoentes das fórmulas.

Outra armadilha é a esfera inscrita ou circunscrita descrita sem desenho: esfera inscrita num cubo tem diâmetro igual à aresta; esfera circunscrita a um cubo tem diâmetro igual à diagonal espacial do cubo. Traduzir a frase do encaixe para a igualdade certa entre diâmetro, aresta ou diagonal é o passo que decide a questão, antes de qualquer fórmula de área ou de volume ser aplicada ao problema.

Vale o hábito de conferir pela ordem de grandeza com o cilindro de Arquimedes: o volume da esfera é dois terços do cilindro que a abraça, e sua área iguala a lateral desse cilindro. Se o seu volume passou do cilindro circunscrito, ou sua área ficou abaixo da do círculo máximo, algo trocou no caminho. Essas comparações rápidas funcionam como cercas de segurança em volta da resposta calculada.

Vale ainda comparar a esfera com os sólidos que a abraçam para criar intuição de tamanho: ela ocupa pouco mais da metade do cubo circunscrito e dois terços do cilindro de Arquimedes, e sua superfície é exatamente a lateral desse cilindro. Essas comparações, guardadas como imagens, permitem estimar área e volume de qualquer bola antes da conta exata e denunciam respostas absurdas em questões de múltipla escolha com alternativas muito espaçadas entre si no enunciado.

## 5. Exemplo Resolvido Passo a Passo

Uma esfera tem raio $3\ \text{cm}$. Calcule a área da superfície e o volume, em função de $\pi$. Primeiro passo: a área usa o raio ao quadrado, $A=4\pi r^{2}=4\pi\cdot 9=36\pi\ \text{cm}^{2}$. É quatro vezes a área do círculo máximo, que vale $9\pi\ \text{cm}^{2}$, conferência imediata da fórmula e do expoente usado na conta.

Segundo passo: o volume usa o raio ao cubo, $V=\dfrac{4}{3}\pi r^{3}=\dfrac{4}{3}\pi\cdot 27=36\pi\ \text{cm}^{3}$. Área e volume deram o mesmo número, trinta e seis pi, coincidência que só acontece com raio três, pois a relação $V=\dfrac{r}{3}A$ vira igualdade quando $r=3$. As unidades, porém, continuam diferentes: centímetros quadrados contra centímetros cúbicos, e é isso que a alternativa certa respeita.

Terceiro passo, a conferência de Arquimedes: o cilindro circunscrito tem raio três e altura seis, volume $54\pi\ \text{cm}^{3}$; dois terços dele são $36\pi$, exatamente o volume achado. O roteiro da esfera é curto: converter diâmetro em raio, escolher área ou volume pelo que a pergunta pede, aplicar o expoente certo e conferir com o cilindro que abraça a esfera. Simples, desde que cada medida entre no lugar certo.

## Pontos-chave

- Esfera: pontos a distância até $r$ do centro; superfície esférica é só a casca, a distância exatamente $r$.
- Círculo máximo: corte pelo centro, raio $r$ e área $\pi r^{2}$; divide a esfera em hemisférios.
- Área da superfície: $A=4\pi r^{2}$, quatro vezes o círculo máximo e igual à lateral do cilindro circunscrito.
- Volume: $V=\dfrac{4}{3}\pi r^{3}$, dois terços do cilindro de Arquimedes; $V=\dfrac{r}{3}A$.
- Hemisfério: área curva $2\pi r^{2}$, área total $3\pi r^{2}$ e volume $\dfrac{2}{3}\pi r^{3}$.

## Fontes

- DOLCE, Osvaldo; POMPEO, José Nicolau. Fundamentos de Matemática Elementar, volume 10: Geometria Espacial. São Paulo: Atual.
- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson et al. Fundamentos de Matemática Elementar, volume 10: Geometria Espacial. São Paulo: Atual.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
