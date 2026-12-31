# 20.2 - Inscrição de Sólidos (Aprofundamento)

## 1. Intuição e Cenário Real

Um tanque esférico com um cilindro interno, uma bola encaixada na casquinha de sorvete, o globo terrestre apoiado num suporte cônico: quando a esfera é o sólido de fora, o contato deixa de ser uma igualdade simples de segmentos e passa a envolver triângulos retângulos. O cilindro inscrito na esfera toca a superfície com as circunferências das bases; o cone inscrito toca com o vértice e com a circunferência da base. As medidas se amarram por Pitágoras, não por coincidência direta.

A boa notícia é que o método não muda: a **seção meridiana**, o corte por um plano que contém o eixo de simetria, transforma cilindro e esfera em retângulo inscrito num círculo, e cone e esfera em triângulo isósceles inscrito num círculo. Tudo o que sabemos de geometria plana sobre retângulos e triângulos inscritos passa a valer. A habilidade nova é escolher a seção certa e montar o triângulo retângulo certo dentro dela.

Nesta parte tratamos dos encaixes com a esfera por fora e por dentro de sólidos de revolução: cilindro na esfera, cone na esfera, esfera no cone e na pirâmide regular, além do tetraedro regular e do bloco retangular. Fechamos com a relação de Arquimedes entre cone, esfera e cilindro, que organiza várias razões de volume numa única proporção memorável e muito cobrada.

![Diagrama de um cubo com uma esfera inscrita tangente às faces](images/inscricao-solidos-aprofundamento.svg)

## 2. Fundamentos Básicos

**Cilindro inscrito na esfera** de raio $R$, com raio da base $r$ e altura $h$. Na seção meridiana, o retângulo de lados $2r$ e $h$ está inscrito no círculo de raio $R$, e a diagonal do retângulo é o diâmetro: $(2r)^{2}+h^{2}=(2R)^{2}$, ou seja, $r^{2}+\left(\dfrac{h}{2}\right)^{2}=R^{2}$. O triângulo retângulo útil tem hipotenusa $R$ e catetos $r$ e metade da altura, porque o centro da esfera é o ponto médio do eixo do cilindro. Usar a altura inteira como cateto é o erro clássico aqui.

**Cone inscrito na esfera** de raio $R$, com altura $h$ e raio da base $r$. Na seção, o triângulo isósceles de base $2r$ e altura $h$ está inscrito no círculo. O centro da esfera está sobre o eixo, a uma distância $|h-R|$ do plano da base, e o triângulo retângulo de hipotenusa $R$ dá $r^{2}+(h-R)^{2}=R^{2}$, que se simplifica para $r^{2}=h(2R-h)$. Note a simetria: alturas $h$ e $2R-h$ produzem o mesmo raio de base, um cone alto e fino e outro baixo e largo com a mesma base.

**Esfera inscrita no cone** de raio da base $r_{c}$, altura $h$ e geratriz $g=\sqrt{r_{c}^{2}+h^{2}}$. Na seção meridiana, o círculo está inscrito no triângulo isósceles de base $2r_{c}$ e lados $g$. O raio inscrito de um triângulo é a área dividida pelo semiperímetro, o que dá $r=\dfrac{r_{c}h}{r_{c}+g}$. O mesmo resultado sai por semelhança de triângulos entre o triângulo pequeno junto ao vértice e o triângulo da seção. Para a pirâmide regular, a seção pelo apótema da base produz o mesmo triângulo, trocando $r_{c}$ pelo apótema.

**Esfera circunscrita ao cone**: o vértice e a circunferência da base estão na esfera. Da relação $r_{c}^{2}=h(2R-h)$ e de $g^{2}=r_{c}^{2}+h^{2}$ segue $g^{2}=2Rh$, ou seja, $R=\dfrac{g^{2}}{2h}$. É uma fórmula curta e poderosa: dados geratriz e altura do cone, o raio da esfera que o envolve sai direto. Ela também se lê na seção como a relação métrica do triângulo retângulo inscrito numa semicircunferência.

## 3. Aprofundamento Técnico e Mecanismos

O **bloco retangular** de arestas $a$, $b$ e $c$ sempre admite esfera circunscrita, porque suas diagonais são iguais e se cruzam no ponto médio comum, equidistante dos oito vértices. O raio é metade da diagonal espacial: $R=\dfrac{1}{2}\sqrt{a^{2}+b^{2}+c^{2}}$. Já esfera inscrita, tangente a todas as faces, só existe se $a=b=c$, o cubo: num bloco alongado, nenhuma esfera toca as seis faces ao mesmo tempo. Existência também é conteúdo: nem todo encaixe descrito no enunciado é possível, e perceber isso pode ser a questão.

O **tetraedro regular** de aresta $a$ admite as duas esferas, com o mesmo centro. O raio circunscrito vale $R=\dfrac{a\sqrt{6}}{4}$ e o inscrito, $r=\dfrac{a\sqrt{6}}{12}$, exatamente um terço do circunscrito. A razão $R=3r$ é assinatura do tetraedro e permite passar de uma esfera à outra sem recalcular. Uma maneira de enxergar: o tetraedro cabe num cubo com vértices alternados, e a esfera circunscrita ao tetraedro é a mesma circunscrita a esse cubo, de aresta $\dfrac{a}{\sqrt{2}}$.

A **relação de Arquimedes** amarra cone, esfera e cilindro de mesmo raio $r$, com altura $2r$ para cone e cilindro: os volumes são $\dfrac{2}{3}\pi r^{3}$, $\dfrac{4}{3}\pi r^{3}$ e $2\pi r^{3}$, na proporção $1:2:3$. Dela saem de imediato várias razões: a esfera é o dobro do cone, dois terços do cilindro, e o volume livre do cilindro com a esfera inscrita é igual ao volume do cone. Em prova, reconhecer a configuração dispensa montar três fórmulas separadas.

Também vale registrar o **cilindro circunscrito à esfera** e o **cone equilátero** como casos de referência. O cilindro equilátero circunscrito à esfera tem área lateral $4\pi R^{2}$, exatamente a área da superfície esférica: é a projeção cilíndrica que preserva áreas, base dos mapas-múndi. No cone equilátero, $g=2r_{c}$ e $h=r_{c}\sqrt{3}$, a esfera inscrita tem raio $\dfrac{r_{c}\sqrt{3}}{3}$ e a circunscrita, $\dfrac{2r_{c}\sqrt{3}}{3}$, o dobro. Casos especiais bem escolhidos funcionam como gabarito mental para conferir contas gerais.

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM e nos vestibulares, esta camada aparece em tanques, globos, casquinhas, luminárias e peças torneadas, pedindo raio, altura, volume livre ou razão entre volumes. A tradução continua sendo a seção meridiana: quem desenha o retângulo ou o triângulo inscrito no círculo enxerga o triângulo retângulo; quem tenta lembrar a fórmula isolada troca os catetos. Desenhe primeiro, formule depois.

Pegadinhas específicas: usar a altura inteira do cilindro como cateto em vez de metade; no cone na esfera, esquecer que a distância do centro ao plano da base é $|h-R|$ e montar $r^{2}+h^{2}=R^{2}$; confundir geratriz com altura nas fórmulas da esfera no cone; e supor esfera inscrita num bloco retangular não cúbico. Outra é tratar $r^{2}=h(2R-h)$ como se $h$ pudesse passar de $2R$: a altura do cone inscrito é no máximo o diâmetro.

Em razões de volume, a armadilha é comparar sólidos de raios diferentes como se fossem o mesmo $r$. A proporção $1:2:3$ exige mesmo raio e altura $2r$; fora disso, calcule cada volume. E quando a questão pedir o volume livre de um tanque esférico com um cilindro dentro, o caminho é volume da esfera menos volume do cilindro, com o raio do cilindro obtido antes por Pitágoras na seção: duas etapas, nesta ordem.

## 5. Exemplo Resolvido Passo a Passo

Um cilindro está inscrito numa esfera de raio $5$ cm e tem altura $6$ cm. Calcule o raio da base do cilindro e o volume livre da esfera. Passo um: a seção meridiana. O retângulo de largura $2r$ e altura $6$ está inscrito no círculo de raio $5$; o triângulo retângulo de hipotenusa $5$ tem catetos $r$ e metade da altura, $3$. Logo $r^{2}+3^{2}=5^{2}$, $r^{2}=16$ e $r=4$ cm: o clássico triângulo $3$-$4$-$5$ escondido no encaixe.

Passo dois: os volumes. O cilindro tem $V_{\text{cil}}=\pi r^{2}h=\pi\cdot 16\cdot 6=96\pi$ cm³. A esfera tem $V_{\text{esf}}=\dfrac{4}{3}\pi\cdot 125=\dfrac{500\pi}{3}$ cm³, aproximadamente $166{,}7\pi$ cm³. O volume livre é a diferença, $\dfrac{500\pi}{3}-96\pi=\dfrac{212\pi}{3}$ cm³, cerca de $222$ cm³. Repare que o cilindro ocupa mais da metade da esfera, o que é plausível para um cilindro alto e largo.

Passo três: conferir a coerência. Se a altura fosse $10$ cm, o diâmetro, o raio da base seria zero: o cilindro degenera num segmento. Se a altura fosse quase zero, o raio tenderia a $5$, um disco equatorial. Entre esses extremos, $r=4$ com $h=6$ está no meio do caminho, e o triângulo $3$-$4$-$5$ confirma a conta. Testar os casos extremos é uma maneira rápida de validar qualquer fórmula de inscrição antes de entregar a resposta.

## Pontos-chave

- Cilindro na esfera: $r^{2}+\left(\dfrac{h}{2}\right)^{2}=R^{2}$, com metade da altura como cateto.
- Cone na esfera: $r^{2}=h(2R-h)$; alturas $h$ e $2R-h$ dão o mesmo raio de base.
- Esfera inscrita no cone: $r=\dfrac{r_{c}h}{r_{c}+g}$, pela seção meridiana e pelo raio inscrito do triângulo.
- Esfera circunscrita ao cone: $R=\dfrac{g^{2}}{2h}$, com $g$ a geratriz e $h$ a altura.
- Bloco retangular: $R=\dfrac{1}{2}\sqrt{a^{2}+b^{2}+c^{2}}$; esfera inscrita só no cubo. Tetraedro regular: $R=3r$.
- Arquimedes: cone, esfera e cilindro de mesmo raio e altura $2r$ têm volumes na proporção $1:2:3$.

## Fontes

- DOLCE, Osvaldo; POMPEO, José Nicolau. Fundamentos de Matemática Elementar, volume 10: Geometria Espacial. São Paulo: Atual.
- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
