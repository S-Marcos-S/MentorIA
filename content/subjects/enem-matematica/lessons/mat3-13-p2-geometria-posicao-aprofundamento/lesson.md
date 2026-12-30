# 13.2 - Geometria de Posição (Aprofundamento)

## 1. Intuição e Cenário Real

Um poste bem aprumado é perpendicular ao chão; a sombra dele ao meio-dia, com o Sol a pino, é um ponto. Uma escada encostada na parede forma um ângulo com o piso, e o comprimento da sombra projetada depende desse ângulo. Depois de classificar as posições, a geometria de posição passa a medir: quando uma reta é perpendicular a um plano, qual é a distância de um ponto a um plano, que ângulo uma reta faz com um plano.

Duas ideias comandam esta parte. A primeira é o **paralelismo** com seus teoremas de transporte: retas paralelas a uma mesma reta são paralelas entre si, e uma reta paralela a uma reta de um plano, sem estar contida nele, é paralela ao plano. A segunda é o **perpendicularismo**: uma reta perpendicular a um plano forma ângulo reto com todas as retas do plano que passam pelo seu pé, e basta ser perpendicular a duas retas concorrentes do plano para garantir isso.

Da perpendicularidade nascem a **projeção ortogonal**, a sombra com luz perpendicular ao plano, as distâncias, sempre medidas pelo caminho perpendicular, e os ângulos entre reta e plano e entre planos. É o vocabulário que depois sustenta alturas de sólidos, diagonais de cubos e ângulos de pirâmides: quase toda medida espacial começa projetando ou baixando uma perpendicular.

![Diagrama de reta perpendicular a um plano com projeção ortogonal e ângulo entre reta e plano](images/geometria-posicao-aprofundamento.svg)

## 2. Fundamentos Básicos

No paralelismo espacial, três teoremas fazem o trabalho. Duas retas paralelas a uma terceira são paralelas entre si, mesmo estando em planos diferentes. Se uma reta é paralela a uma reta de um plano e não está contida nele, então é paralela ao plano. E se dois planos são paralelos, qualquer reta de um é paralela ao outro, e um terceiro plano que corta um deles corta o outro segundo retas paralelas. É esse transporte de direções que permite comparar retas reversas: o ângulo entre elas é o ângulo entre paralelas a elas traçadas por um mesmo ponto.

Uma reta é **perpendicular a um plano** quando é secante a ele e forma ângulo reto com todas as retas do plano que passam pelo ponto de interseção, o pé da perpendicular. O critério prático dispensa verificar todas: se uma reta é perpendicular a duas retas concorrentes de um plano, então é perpendicular ao plano. Por um ponto dado passa uma única reta perpendicular a um plano dado, e um único plano perpendicular a uma reta dada. Retas reversas que formam ângulo de $90^\circ$ pelo transporte de paralelas são chamadas **ortogonais**, para distingui-las das perpendiculares, que se cruzam.

Dois planos secantes são **perpendiculares** quando um deles contém uma reta perpendicular ao outro. Equivalentemente, o ângulo entre eles, medido por duas retas, uma em cada plano, ambas perpendiculares à reta de interseção num mesmo ponto, é reto. As faces adjacentes de um cubo são planos perpendiculares; as faces opostas, paralelos. Se uma reta é perpendicular a um plano, todo plano que a contém é perpendicular a esse plano, fato que organiza as paredes verticais sobre um piso horizontal.

A **projeção ortogonal** de um ponto sobre um plano é o pé da perpendicular baixada do ponto ao plano; se o ponto já está no plano, ele é a própria projeção. A projeção de uma reta é um ponto, se ela for perpendicular ao plano, ou uma reta, nos demais casos. A projeção de um segmento tem comprimento menor ou igual ao original, com igualdade só quando o segmento é paralelo ao plano: projetar encurta, e o encurtamento é governado pelo cosseno do ângulo com o plano.

## 3. Aprofundamento Técnico e Mecanismos

Distâncias no espaço são sempre medidas perpendicularmente, porque a perpendicular é o caminho mais curto. A distância de um ponto a um plano é o comprimento do segmento perpendicular do ponto ao plano. A distância de um ponto a uma reta é o segmento perpendicular do ponto à reta, no plano que os contém. A distância entre dois planos paralelos é a distância de um ponto qualquer de um deles ao outro, e a distância entre reta e plano paralelos segue a mesma ideia. Entre retas reversas, a distância é o comprimento da perpendicular comum, o segmento perpendicular às duas ao mesmo tempo.

O ângulo entre duas retas concorrentes é o menor dos ângulos formados, entre $0^\circ$ e $90^\circ$. Entre reversas, transporta-se uma delas por paralelismo até cruzar a outra e mede-se o ângulo resultante; se for $90^\circ$, são ortogonais. O ângulo entre uma reta oblíqua e um plano é o ângulo entre a reta e sua projeção ortogonal sobre o plano. Se a reta é perpendicular ao plano, o ângulo é $90^\circ$; se é paralela ou está contida, o ângulo é $0^\circ$. Num cubo de aresta $a$, a diagonal espacial faz com a base um ângulo $\theta$ tal que $\operatorname{tg} \theta = \dfrac{a}{a\sqrt{2}} = \dfrac{1}{\sqrt{2}}$, cerca de $35{,}3^\circ$.

O ângulo entre dois planos secantes, o ângulo diedro, mede-se tomando um ponto da reta de interseção e traçando, em cada plano, a perpendicular a essa reta; o ângulo entre essas duas retas é o ângulo dos planos, também entre $0^\circ$ e $90^\circ$ para a versão aguda. É assim que se mede a inclinação de um telhado em relação ao plano horizontal ou a abertura entre duas faces de uma pirâmide. Planos perpendiculares são o caso de $90^\circ$ dessa medida.

A projeção também governa áreas: a área da projeção ortogonal de uma figura plana sobre outro plano é a área original multiplicada pelo cosseno do ângulo entre os planos, $A' = A \cos \theta$. Uma placa de área $50$ cm² inclinada de $60^\circ$ em relação ao plano de projeção projeta $50 \cdot \cos 60^\circ = 25$ cm². É a matemática por trás da energia captada por um painel solar conforme sua inclinação e da sombra de uma superfície sob luz perpendicular.

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM, perpendicularismo e projeção aparecem em alturas de sólidos, diagonais espaciais, sombras, rampas e inclinações. A questão típica pede a altura de uma pirâmide, o ângulo de uma diagonal com a base ou o comprimento de uma sombra, e a solução começa sempre igual: identificar a perpendicular, projetar o ponto ou a reta e montar o triângulo retângulo resultante. Quem pula a projeção tenta usar Pitágoras no triângulo errado.

As pegadinhas: chamar de perpendiculares duas retas reversas que formam ângulo reto, quando o nome correto é ortogonais, pois perpendiculares se cruzam; concluir que uma reta é perpendicular ao plano por ser perpendicular a uma única reta dele, quando o critério exige duas retas concorrentes; e medir distância por um caminho oblíquo, maior que o perpendicular. Também confunde o ângulo entre reta e plano com o ângulo entre a reta e uma reta qualquer do plano: o correto usa a projeção ortogonal da reta.

Outra armadilha é supor que dois planos perpendiculares a um terceiro são paralelos entre si: eles podem se cruzar, como duas paredes adjacentes, ambas perpendiculares ao chão e secantes entre si. O que vale é o dual: duas retas perpendiculares a um mesmo plano são paralelas entre si. Trocar reta por plano nessa frase é o erro clássico de verdadeiro ou falso.

## 5. Exemplo Resolvido Passo a Passo

Num cubo de aresta $6$ cm, considere a diagonal espacial que parte de um vértice da base até o vértice oposto do topo. Determine seu comprimento, o ângulo que ela forma com o plano da base e a distância do vértice do topo ao plano da base.

Passo um: a projeção ortogonal da diagonal espacial sobre a base é a diagonal da base, de comprimento $6\sqrt{2}$ cm. A diagonal espacial é a hipotenusa do triângulo retângulo de catetos $6\sqrt{2}$ e $6$, a aresta vertical. Logo, ela mede $\sqrt{72 + 36} = \sqrt{108} = 6\sqrt{3}$ cm, cerca de $10{,}39$ cm.

Passo dois: o ângulo $\theta$ entre a diagonal e o plano da base é o ângulo entre ela e sua projeção. Assim, $\operatorname{tg} \theta = \dfrac{6}{6\sqrt{2}} = \dfrac{1}{\sqrt{2}}$, donde $\theta \approx 35{,}3^\circ$. A distância do vértice do topo ao plano da base é o segmento perpendicular, a própria aresta vertical, $6$ cm. Repare no roteiro: projetar, montar o triângulo retângulo e só então aplicar Pitágoras e trigonometria. É o mesmo gesto em pirâmides, prismas e problemas de sombra.

## Pontos-chave

- Paralelas a uma mesma reta são paralelas entre si; reta paralela a uma reta do plano, sem estar nele, é paralela ao plano.
- Reta perpendicular a duas retas concorrentes de um plano é perpendicular ao plano inteiro.
- Retas reversas com ângulo de $90^\circ$ são ortogonais; perpendiculares são as que se cruzam em ângulo reto.
- Projeção ortogonal é o pé da perpendicular; projetar encurta segmentos e áreas pelo cosseno do ângulo.
- Distância é sempre pelo caminho perpendicular; ângulo reta-plano é o ângulo com a projeção ortogonal.

## Fontes

- DOLCE, Osvaldo; POMPEO, José Nicolau. Fundamentos de Matemática Elementar, volume 10: Geometria Espacial. São Paulo: Atual.
- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
