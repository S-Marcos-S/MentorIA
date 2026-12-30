# 13.1 - Geometria de Posição (Fundamentos)

## 1. Intuição e Cenário Real

Olhe para o canto de uma sala: duas paredes e o chão se encontram, as arestas são retas, as superfícies são pedaços de planos e o canto é um ponto. Um avião em rota, um cabo de ponte, a sombra de um poste: o mundo real é tridimensional, e a geometria plana, sozinha, não dá conta dele. A **geometria de posição** é o capítulo que organiza esse espaço, decidindo como pontos, retas e planos podem se posicionar uns em relação aos outros, antes de qualquer cálculo de volume ou área.

A surpresa central do tema é que o espaço permite posições impossíveis no plano. Duas retas no plano ou se cruzam ou são paralelas; no espaço, elas podem não se cruzar, não ser paralelas e ainda assim nunca se encontrar, porque estão em planos diferentes: são as **retas reversas**, como uma rodovia que passa sobre outra por um viaduto, sem cruzamento. Reconhecer essa terceira possibilidade é o divisor de águas entre pensar no plano e pensar no espaço.

Nesta parte apresentamos os entes primitivos e os postulados que os governam, como retas e planos são determinados, e o catálogo completo das posições relativas: ponto e reta, ponto e plano, reta e reta, reta e plano, plano e plano. O critério unificador é a interseção: quantos pontos os objetos têm em comum decide a posição, e é esse critério que organiza todas as classificações.

![Diagrama de um cubo com retas e planos em diferentes posições relativas no espaço](images/geometria-posicao-fundamentos.svg)

## 2. Fundamentos Básicos

Ponto, reta e plano são **entes primitivos**: não se definem, apenas se descrevem por intuição e se relacionam por **postulados**, afirmações aceitas sem demonstração. Os postulados de existência dizem que existem infinitos pontos, que numa reta e fora dela há infinitos pontos, e que num plano e fora dele há infinitos pontos. Pontos são denotados por letras maiúsculas, retas por letras minúsculas e planos por letras gregas minúsculas, como $\alpha$ e $\beta$.

Os postulados de determinação dizem como os objetos nascem de pontos: dois pontos distintos determinam uma única reta; três pontos não colineares determinam um único plano. Daí decorrem outras determinações: uma reta e um ponto fora dela determinam um plano; duas retas concorrentes determinam um plano; duas retas paralelas distintas determinam um plano. É por isso que um tripé, com três pés não alinhados, fica firme em qualquer terreno, enquanto uma mesa de quatro pés pode balançar: três pontos sempre definem um plano, quatro em geral não são coplanares.

O postulado da inclusão afirma que, se dois pontos distintos de uma reta pertencem a um plano, então a reta inteira está contida no plano. É ele que permite concluir que uma régua apoiada em dois pontos sobre uma mesa está toda sobre a mesa. Também vale o postulado de Euclides no espaço: por um ponto fora de uma reta passa uma única reta paralela a ela, e essa paralela está no plano determinado pelo ponto e pela reta dada.

As posições relativas se leem pela interseção. Ponto e reta: o ponto pertence ou não pertence à reta. Ponto e plano: pertence ou não pertence. Reta e reta: **coincidentes**, todos os pontos comuns; **concorrentes**, um único ponto comum; **paralelas distintas**, nenhum ponto comum e coplanares; **reversas**, nenhum ponto comum e não coplanares. Reta e plano: reta contida no plano, reta secante com um ponto comum, ou reta paralela ao plano, sem ponto comum. Plano e plano: coincidentes, secantes com uma reta comum, ou paralelos distintos, sem ponto comum.

## 3. Aprofundamento Técnico e Mecanismos

O cubo é o laboratório perfeito das posições relativas. Num cubo $ABCDEFGH$, com $ABCD$ a base e $EFGH$ o topo, as arestas $AB$ e $CD$ são paralelas, $AB$ e $BC$ são concorrentes em $B$, e $AB$ e $CG$ são reversas: não se encontram e nenhum plano contém as duas. A reta $AE$ é secante ao plano da base, a reta $EF$ é paralela ao plano da base, e a reta $AB$ está contida nele. Os planos das faces opostas são paralelos, e os das faces adjacentes são secantes segundo uma aresta.

Distinguir paralelas de reversas é o teste clássico: ambas não têm ponto comum, mas as paralelas são coplanares e as reversas não. Para decidir, pergunte se existe um plano contendo as duas retas. Se as direções forem a mesma, são paralelas ou coincidentes; se as direções forem diferentes e não houver ponto comum, são reversas. No desenho em perspectiva, retas reversas frequentemente parecem se cruzar: o cruzamento aparente é só projeção, e conferir a profundidade dos pontos desfaz a ilusão.

A determinação de planos também se conta: dados pontos no espaço, quantos planos eles determinam? Quatro pontos não coplanares, três a três não colineares, determinam quatro planos, um para cada trio. Cinco pontos em posição geral determinam dez planos. Se alguns pontos forem colineares ou coplanares, a contagem diminui, e é aí que as questões de combinatória geométrica cobram atenção: primeiro descontar os trios degenerados, depois contar.

Por fim, a linguagem de conjuntos organiza tudo: pertinência para ponto em reta ou plano, inclusão para reta contida em plano, e interseção para o conjunto de pontos comuns. Dizer que dois planos secantes se interceptam segundo uma reta, ou que reta e plano paralelos têm interseção vazia, é traduzir a figura em afirmações precisas, verificáveis e combináveis com os postulados. Essa precisão é o que transforma intuição espacial em raciocínio demonstrável.

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM, geometria de posição aparece embutida em sólidos, cubos, prismas e pirâmides, e em situações de sombra, estrutura e construção. A questão raramente pergunta a definição pura; ela mostra um sólido e pergunta sobre arestas reversas, faces paralelas, retas contidas em planos. Quem domina o catálogo de posições lê o sólido com rapidez; quem só conhece o plano tropeça nas reversas.

As pegadinhas principais: afirmar que duas retas sem ponto comum são sempre paralelas, esquecendo as reversas; afirmar que dois planos ou são paralelos ou se cruzam num ponto, quando planos secantes se cruzam numa reta; supor que três pontos quaisquer determinam um plano, esquecendo o caso colinear, em que infinitos planos passam pela reta deles; e tratar arestas que parecem se cruzar no desenho como concorrentes, quando são reversas em profundidades diferentes.

Outra armadilha é confundir reta paralela ao plano com reta contida nele: ambas não têm o comportamento de secante, mas a contida tem todos os pontos no plano e a paralela, nenhum. Do mesmo modo, retas coincidentes são um caso à parte das paralelas em muitos enunciados: confira se a questão conta coincidentes como paralelas ou as separa. E em contagens de planos, verifique colinearidades e coplanaridades antes de aplicar a combinação.

## 5. Exemplo Resolvido Passo a Passo

Num cubo $ABCDEFGH$, com base $ABCD$ e topo $EFGH$, sendo $E$ sobre $A$, $F$ sobre $B$, $G$ sobre $C$ e $H$ sobre $D$, classifique as posições: a reta $AB$ em relação à reta $GH$; a reta $AB$ em relação à reta $CG$; a reta $EF$ em relação ao plano da base; e o plano da face $ABFE$ em relação ao plano da face $CDHG$.

Passo um: $AB$ e $GH$ têm a mesma direção e estão num mesmo plano, o plano que corta o cubo ligando as duas arestas opostas; não têm ponto comum, logo são paralelas distintas. Já $AB$ e $CG$ não têm ponto comum e nenhum plano contém as duas, pois $CG$ é vertical sobre $C$ e $AB$ está na base longe de $C$; são retas reversas, embora no desenho possam parecer próximas.

Passo dois: a reta $EF$, aresta do topo, não encontra o plano da base e é paralela à reta $AB$ contida nele; logo, $EF$ é paralela ao plano da base. Os planos das faces $ABFE$ e $CDHG$ são faces opostas do cubo, sem ponto comum: planos paralelos distintos. O roteiro foi sempre o mesmo: procurar pontos comuns e, não havendo, verificar coplanaridade para separar paralelas de reversas.

## Pontos-chave

- Ponto, reta e plano são entes primitivos, governados por postulados de existência, determinação e inclusão.
- Dois pontos distintos determinam uma reta; três pontos não colineares determinam um plano.
- Se dois pontos de uma reta estão num plano, a reta inteira está contida no plano.
- Retas: coincidentes, concorrentes, paralelas distintas coplanares ou reversas não coplanares.
- Reta e plano: contida, secante ou paralela. Planos: coincidentes, secantes numa reta ou paralelos.

## Fontes

- DOLCE, Osvaldo; POMPEO, José Nicolau. Fundamentos de Matemática Elementar, volume 10: Geometria Espacial. São Paulo: Atual.
- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
