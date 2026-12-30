# 8.2 - Triângulo Retângulo (Aprofundamento)

## 1. Intuição e Cenário Real

Trace a altura de um triângulo retângulo a partir do vértice do ângulo reto, perpendicular à hipotenusa. A figura se parte em dois triângulos menores, e acontece algo elegante: os três triângulos, o original e os dois pedaços, são todos semelhantes entre si. Dessa semelhança nasce uma família de relações entre hipotenusa, catetos, altura e as projeções dos catetos sobre a hipotenusa, as chamadas **relações métricas no triângulo retângulo**.

Essas relações resolvem situações em que Pitágoras sozinho não basta: conhecida a altura e um pedaço da hipotenusa, achamos o resto; conhecida a hipotenusa e um cateto, achamos a altura sem passar pelo outro cateto. Elas também explicam por que a diagonal do quadrado mede lado vezes $\sqrt{2}$ e por que a altura do triângulo equilátero carrega um $\sqrt{3}$, dois fatos que o ENEM usa o tempo todo em geometria plana e espacial.

![Triângulo retângulo com altura relativa à hipotenusa dividindo-a em projeções m e n](images/triangulo-retangulo.svg)

Nesta parte, definimos altura e projeções, deduzimos as quatro relações métricas a partir da semelhança, aplicamos o pacote à diagonal do quadrado, à diagonal do retângulo e ao triângulo equilátero, e treinamos a escolha da relação certa conforme os dados do enunciado.

## 2. Fundamentos Básicos

Considere o triângulo retângulo de hipotenusa $a$, catetos $b$ e $c$, com ângulo reto no vértice $A$. A **altura relativa à hipotenusa**, denotada por $h$, é o segmento que sai de $A$ perpendicularmente até a hipotenusa, tocando-a no pé $H$. Esse pé divide a hipotenusa em dois segmentos, as **projeções** dos catetos: chamaremos de $m$ a projeção do cateto $c$ e de $n$ a projeção do cateto $b$, de modo que vale sempre $a = m + n$. Atenção à convenção: cada projeção fica encostada no cateto que ela projeta, como a sombra do cateto sobre a hipotenusa.

Os dois triângulos menores formados pela altura têm, cada um, um ângulo reto em $H$ e compartilham um ângulo agudo com o triângulo maior. Logo, os três são semelhantes. Escrevendo as proporções entre lados correspondentes, obtemos as quatro relações métricas fundamentais:

$$h^2 = m \cdot n, \qquad b^2 = a \cdot n, \qquad c^2 = a \cdot m, \qquad a \cdot h = b \cdot c.$$

Leia cada uma em palavras. A primeira diz que a altura é a média geométrica das projeções. A segunda e a terceira dizem que cada cateto é a média geométrica entre a hipotenusa inteira e a sua própria projeção. A quarta diz que o produto da hipotenusa pela altura iguala o produto dos catetos, o que também se enxerga pela área: a área do triângulo é $\dfrac{b \cdot c}{2}$ usando os catetos como base e altura, e também é $\dfrac{a \cdot h}{2}$ usando a hipotenusa como base. Igualando as duas expressões, sai $a \cdot h = b \cdot c$ sem nenhuma semelhança.

Somando $b^2 = a \cdot n$ com $c^2 = a \cdot m$, obtemos $b^2 + c^2 = a \cdot (m + n) = a^2$: o teorema de Pitágoras aparece como consequência das relações métricas. Isso mostra que o pacote é coerente e que Pitágoras é apenas a relação mais famosa de uma família maior, toda ela filha da semelhança entre os três triângulos.

## 3. Aprofundamento Técnico e Mecanismos

Um exemplo numérico fixa as ideias. No triângulo de lados $3$, $4$ e $5$, com hipotenusa $a = 5$, cateto $b = 4$ e cateto $c = 3$, a altura vale $h = \dfrac{b \cdot c}{a} = \dfrac{12}{5} = 2{,}4$. As projeções são $n = \dfrac{b^2}{a} = \dfrac{16}{5} = 3{,}2$ e $m = \dfrac{c^2}{a} = \dfrac{9}{5} = 1{,}8$. Confira: $m + n = 5$, a hipotenusa, e $m \cdot n = 5{,}76 = 2{,}4^2 = h^2$. Todas as relações se verificam ao mesmo tempo, como deve ser.

As relações métricas também geram as fórmulas de diagonal mais usadas. Num quadrado de lado $\ell$, a diagonal $d$ é hipotenusa de catetos $\ell$ e $\ell$, logo $d^2 = 2\ell^2$ e $d = \ell\sqrt{2}$. Num retângulo de lados $x$ e $y$, a diagonal mede $d = \sqrt{x^2 + y^2}$, aplicação direta de Pitágoras que aparece em telas, terrenos e caixas. E no triângulo equilátero de lado $\ell$, a altura cai no ponto médio da base, formando um triângulo retângulo de hipotenusa $\ell$ e cateto $\dfrac{\ell}{2}$; portanto $h^2 = \ell^2 - \dfrac{\ell^2}{4} = \dfrac{3\ell^2}{4}$ e $h = \dfrac{\ell\sqrt{3}}{2}$.

Outra consequência útil é o raio da circunferência circunscrita: a hipotenusa é diâmetro da circunferência que passa pelos três vértices, pois o ângulo reto enxerga um semicírculo. Assim, o ponto médio da hipotenusa dista $\dfrac{a}{2}$ dos três vértices, fato que resolve problemas de mediana e de circunferência sem nenhuma conta adicional. É também a ponte para a lei dos senos, em que a razão entre lado e seno do ângulo oposto vale o diâmetro $2R$.

Na prática, a escolha da relação segue os dados: se aparecem altura e projeções, comece por $h^2 = m \cdot n$; se aparecem cateto, hipotenusa e projeção, use $b^2 = a \cdot n$ ou $c^2 = a \cdot m$; se aparecem os três lados e pede-se a altura, use $a \cdot h = b \cdot c$. Montar um sisteminha com $a = m + n$ resolve os casos em que só conhecemos a hipotenusa e a altura, gerando uma equação do segundo grau cujas raízes são as projeções.

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM cobra as relações métricas de forma disfarçada: uma escada apoiada com um apoio intermediário, a altura de uma torre vista sob dois ângulos, a diagonal de uma caixa ou de uma tela, a altura de um triângulo equilátero que é face de uma pirâmide. Raramente o enunciado diz projeção ou altura relativa; cabe ao aluno desenhar a perpendicular e nomear os pedaços.

A pegadinha mais comum é trocar as projeções de lugar, escrevendo $b^2 = a \cdot m$ quando o correto é $b^2 = a \cdot n$, com a projeção do próprio cateto $b$. O antídoto é desenhar e rotular a figura antes de substituir números, lembrando que cada projeção encosta no seu cateto. Outra armadilha é usar $h^2 = m \cdot n$ com $m$ e $n$ sendo os catetos, confundindo projeções com lados. E há o erro de tratar a altura como mediana: ela só cai no ponto médio da hipotenusa quando o triângulo é isósceles, com catetos iguais.

Também aparece a confusão entre diagonal do quadrado e lado: se a diagonal mede $10$, o lado mede $\dfrac{10}{\sqrt{2}} = 5\sqrt{2}$, e não $5$. Racionalizar o denominador e manter a raiz na resposta, quando as alternativas estão em forma exata, faz parte do jogo. Por fim, lembre que altura, projeções e catetos são todos menores que a hipotenusa; um resultado maior que ela denuncia troca de fórmula.

## 5. Exemplo Resolvido Passo a Passo

Num triângulo retângulo, a altura relativa à hipotenusa mede $6$ cm e uma das projeções mede $4$ cm. Determine a outra projeção, a hipotenusa e os catetos.

Passo um: a relação entre altura e projeções é $h^2 = m \cdot n$. Com $h = 6$ e $m = 4$, temos $36 = 4n$, logo $n = 9$ cm. A hipotenusa é a soma das projeções: $a = m + n = 4 + 9 = 13$ cm.

Passo dois: cada cateto é média geométrica entre a hipotenusa e sua projeção. O cateto cuja projeção é $4$ satisfaz $c^2 = a \cdot m = 13 \cdot 4 = 52$, logo $c = 2\sqrt{13}$ cm. O outro satisfaz $b^2 = a \cdot n = 13 \cdot 9 = 117$, logo $b = 3\sqrt{13}$ cm. Conferindo por Pitágoras: $52 + 117 = 169 = 13^2$. E pela área: $a \cdot h = 78$ e $b \cdot c = 6 \cdot 13 = 78$. Tudo fecha, como o pacote de relações promete.

## Pontos-chave

- A altura $h$ relativa à hipotenusa divide-a nas projeções $m$ e $n$, com $a = m + n$; os três triângulos formados são semelhantes.
- Relações métricas: $h^2 = m \cdot n$, $b^2 = a \cdot n$, $c^2 = a \cdot m$ e $a \cdot h = b \cdot c$.
- Cada cateto é média geométrica entre a hipotenusa e a sua própria projeção; trocar as projeções é o erro clássico.
- Diagonal do quadrado de lado $\ell$: $d = \ell\sqrt{2}$; altura do equilátero de lado $\ell$: $h = \dfrac{\ell\sqrt{3}}{2}$.
- A hipotenusa é diâmetro da circunferência circunscrita; seu ponto médio dista $\dfrac{a}{2}$ dos três vértices.

## Fontes

- DOLCE, Osvaldo; POMPEO, José Nicolau. Fundamentos de Matemática Elementar, volume 9: Geometria Plana. São Paulo: Atual.
- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- LIMA, Elon Lages; CARVALHO, Paulo Cezar Pinto; WAGNER, Eduardo; MORGADO, Augusto César. A Matemática do Ensino Médio, volume 2. Rio de Janeiro: SBM.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
