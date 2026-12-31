# 17.3 - Cilindros (Avançado)

## 1. Intuição e Cenário Real

Um reservatório com tampa cônica, um cano atravessando um bloco, um rolo dentro de uma caixa, um tanque deitado pela metade: os problemas avançados de cilindro quase nunca mostram um cilindro sozinho. Eles combinam sólidos, furam sólidos com cilindros e encaixam cilindros dentro de esferas e cones. A estratégia continua simples, decompor em peças conhecidas e somar ou subtrair, mas exige decidir com calma o que entra, o que sai e qual medida liga as peças.

Também entra a pergunta de otimização: para guardar um volume fixo gastando o mínimo de material, qual é a proporção ideal da lata? A resposta clássica, altura igual ao diâmetro, pode ser testada comparando opções e entendida pelo equilíbrio entre tampa e lateral. E o tanque cilíndrico deitado, clássico de postos de combustível, mostra que volume parcial nem sempre é metade quando o nível não está na metade da altura.

O nível avançado cobra ainda leitura fina de seção meridiana. Quase todo encaixe entre cilindro, esfera e cone se resolve desenhando o corte pelo eixo: a esfera vira círculo, o cilindro vira retângulo, o cone vira triângulo, e o teorema de Pitágoras liga raio, meia altura e raio da esfera. Quem faz esse desenho transforma um problema espacial intimidador numa figura plana familiar.

![Diagrama de cilindro inscrito em uma esfera com seção meridiana](images/cilindros-avancado.svg)

## 2. Fundamentos Básicos

Em **sólidos compostos**, o volume total é a soma dos volumes das peças que não se sobrepõem, e a área exposta é a soma das superfícies visíveis, descontando as faces de contato entre peças. Um cilindro com uma semiesfera em cada ponta, como um tanque de gás, tem volume do cilindro mais o de uma esfera completa. Já a área de contato, o círculo onde as peças se colam, não aparece por fora e deve ser retirada das duas peças.

Um **furo cilíndrico** é um cilindro subtraído: um bloco com um túnel cilíndrico tem volume do bloco menos o volume do túnel, e sua superfície ganha a área lateral interna do furo. Um tubo oco é um cilindro maior menos um menor de mesma altura, com volume $\pi(R^{2}-r^{2})h$. A espessura da parede é $R-r$, e confundir raio interno com externo é o erro que mais aparece em canos, anéis e arruelas.

O cilindro inscrito numa esfera de raio $R$ tem as bordas das bases tocando a esfera. Na seção meridiana, o retângulo do cilindro está inscrito num círculo de raio $R$, e Pitágoras dá $r^{2}+\left(\dfrac{h}{2}\right)^{2}=R^{2}$, onde $r$ é o raio do cilindro e $h$ sua altura. Essa única relação liga as três medidas e permite achar qualquer uma a partir das outras duas, inclusive nos problemas de maior volume possível.

O cilindro inscrito num cone segue a semelhança de triângulos na seção meridiana: se o cone tem raio $R$ e altura $H$, e o cilindro tem raio $r$ e altura $h$ apoiado na base, então $\dfrac{h}{H}=\dfrac{R-r}{R}$. O cilindro circunscrito a uma esfera, tangenciando-a por todos os lados, é equilátero com $r=R$ e $h=2R$, o famoso cilindro de Arquimedes, cuja área total e volume guardam razões simples com os da esfera.

## 3. Aprofundamento Técnico e Mecanismos

A otimização da lata fechada equilibra tampas e lateral. Para volume fixo $V$, a área total $A_t=2\pi r^{2}+2\pi r h$ com $h=\dfrac{V}{\pi r^{2}}$ é mínima quando $h=2r$, isto é, quando o cilindro é equilátero. Sem cálculo diferencial, a prova pode pedir a comparação entre proporções concretas ou aceitar a condição de equilíbrio: na lata ótima, a área lateral é o dobro da soma das duas tampas. Latas reais de alimentos se aproximam dessa proporção.

O maior cilindro inscrito numa esfera também sai de um equilíbrio: aumentar o raio alarga a base, mas achata a altura pela relação de Pitágoras. O ótimo ocorre quando $h=\dfrac{2R}{\sqrt{3}}$ e $r=R\sqrt{\dfrac{2}{3}}$. Em prova sem derivadas, esse resultado costuma vir disfarçado em comparação de opções ou em pedido direto com a relação dada. O importante é montar $V=\pi r^{2}h$ substituindo $r^{2}=R^{2}-\dfrac{h^{2}}{4}$ e reconhecer a estrutura do problema.

O tanque cilíndrico horizontal, deitado, tem volume parcial dado pela área de um **segmento circular** multiplicada pelo comprimento do tanque. Com o nível exatamente na metade, o volume é metade do total, por simetria. Fora da metade, a fração não acompanha a fração da altura: perto do fundo, o tanque é estreito e o volume cresce devagar; perto do meio, é largo e cresce depressa. Réguas de medição de combustível são calibradas exatamente por essa geometria.

Problemas inversos avançados combinam duas condições: área total e volume dados ao mesmo tempo determinam raio e altura por um sistema. De $A_t=2\pi r(r+h)$ e $V=\pi r^{2}h$, dividir uma equação pela outra elimina $\pi$ e simplifica o sistema. Quando os números são escolhidos com carinho pela banca, o sistema se resolve por fatoração ou por testar divisores, sem cair numa equação cúbica hostil. Reconhecer números amigáveis também é técnica de prova.

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM e nos vestibulares, o nível avançado aparece em tanques com extremidades esféricas, peças furadas, embalagens otimizadas e cilindros dentro de outros sólidos. O enunciado descreve o objeto com palavras, e a primeira tarefa é traduzi-lo em peças: o que soma, o que subtrai e onde as peças se tocam. Desenhar a seção meridiana e marcar as medidas de ligação, raios e alturas compartilhadas, organiza a tradução antes de qualquer fórmula.

As pegadinhas são: contar a face de contato na área exposta de um sólido composto; esquecer a superfície interna de um furo; usar o raio externo no volume útil de um tubo; aplicar $h=2r$ de otimização a lata aberta, cuja condição ótima é outra, $h=r$; e supor que o tanque deitado com nível a um quarto da altura guarda um quarto do volume. Cada armadilha troca uma condição do problema por uma parecida, e só a leitura fina separa as duas.

Outra armadilha é a esfera dentro do cilindro comparada sem atenção às medidas: só quando o cilindro é circunscrito, com $r=R$ e $h=2R$, valem as razões clássicas de Arquimedes, volume da esfera igual a dois terços do cilindro e área da esfera igual à área lateral dele. Se o cilindro for mais alto ou mais largo, as razões mudam, e aplicar o dois terços decorado produz resposta errada com aparência de certa.

Vale ainda um hábito de conferência específico dos compostos: some os volumes das peças e compare com o volume do sólido envolvente mais simples, como o cilindro ou a caixa que contém o objeto inteiro. O composto nunca pode passar desse teto. Do mesmo modo, a área exposta de um objeto furado é maior que a do objeto maciço correspondente, porque o furo cria parede interna nova. Se o seu resultado violou alguma dessas desigualdades óbvias, o erro está na decomposição, não na fórmula.

## 5. Exemplo Resolvido Passo a Passo

Um cilindro de altura $6\ \text{cm}$ está inscrito numa esfera de raio $5\ \text{cm}$, com as bordas das bases tocando a esfera. Calcule o raio e o volume do cilindro. Primeiro passo: desenhe a seção meridiana. O cilindro vira um retângulo de largura $2r$ e altura $6$, inscrito num círculo de raio $5$. A metade da altura, $3\ \text{cm}$, o raio do cilindro e o raio da esfera formam um triângulo retângulo.

Segundo passo: Pitágoras dá $r^{2}+3^{2}=5^{2}$, ou seja, $r^{2}=25-9=16$ e $r=4\ \text{cm}$. É o triângulo de lados três, quatro e cinco disfarçado dentro da esfera. Terceiro passo: o volume é $V=\pi r^{2}h=\pi\cdot 16\cdot 6=96\pi\ \text{cm}^{3}$. Com $\pi=3$, são $288\ \text{cm}^{3}$, e a conferência de ordem de grandeza usa o volume da esfera, bem maior, como teto plausível.

O roteiro se repete em todo encaixe: corte pelo eixo, identifique o triângulo retângulo ou os triângulos semelhantes, ache a medida que falta e só então aplique a fórmula do volume ou da área. A geometria espacial avançada é, quase sempre, geometria plana bem escolhida dentro do sólido. Quem desenha a meridiana enxerga o triângulo; quem não desenha, tenta decorar cada encaixe separadamente.

## Pontos-chave

- Composto: somar peças, subtrair furos e retirar faces de contato da área exposta.
- Tubo oco: $V=\pi(R^{2}-r^{2})h$, com espessura $R-r$ entre raios externo e interno.
- Cilindro na esfera: $r^{2}+\left(\dfrac{h}{2}\right)^{2}=R^{2}$ na seção meridiana.
- Cilindro no cone: $\dfrac{h}{H}=\dfrac{R-r}{R}$ por semelhança de triângulos.
- Lata fechada ótima: $h=2r$; lata aberta ótima: $h=r$; tanque deitado usa segmento circular.

## Fontes

- DOLCE, Osvaldo; POMPEO, José Nicolau. Fundamentos de Matemática Elementar, volume 10: Geometria Espacial. São Paulo: Atual.
- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson et al. Fundamentos de Matemática Elementar, volume 10: Geometria Espacial. São Paulo: Atual.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
