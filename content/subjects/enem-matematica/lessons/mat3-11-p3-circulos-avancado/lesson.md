# 11.3 - Círculos (Avançado)

## 1. Intuição e Cenário Real

Um feixe de laser que apenas encosta numa esfera, duas engrenagens que se tocam, uma correia ligando polias, o alcance de dois roteadores que se sobrepõem: o mundo dos círculos avançado é o das relações entre círculos e retas, e entre círculos e círculos. Não basta mais medir um círculo isolado; é preciso decidir como dois objetos se encontram, quantos pontos têm em comum e que comprimentos essa posição determina.

A boa notícia é que todas essas decisões se resumem a comparar distâncias. A posição de uma reta em relação a uma circunferência depende de comparar a distância do centro à reta com o raio. A posição de duas circunferências depende de comparar a distância entre os centros com a soma e a diferença dos raios. E a **potência de ponto** amarra cordas, secantes e tangentes que partem de um mesmo ponto num único produto constante.

Nesta parte organizamos essas comparações, as propriedades da tangente, a relação entre corda e sua distância ao centro, e os três casos da potência de ponto. É o fecho natural do tema círculos e a ponte para os ângulos na circunferência, onde as mesmas figuras serão lidas pelo lado angular.

![Diagrama de reta tangente, secante e potência de ponto em relação a uma circunferência](images/circulos-avancado.svg)

## 2. Fundamentos Básicos

Seja $d$ a distância do centro $O$ a uma reta, isto é, o comprimento do segmento perpendicular baixado de $O$ até a reta, e $r$ o raio. Se $d > r$, a reta é **exterior**: nenhum ponto em comum com a circunferência. Se $d = r$, a reta é **tangente**: um único ponto em comum, o ponto de tangência, e o raio até esse ponto é perpendicular à reta. Se $d < r$, a reta é **secante**: dois pontos em comum, e o segmento entre eles é uma corda. A perpendicularidade entre raio e tangente é a propriedade mais usada do tema: ela cria ângulos retos e triângulos retângulos escondidos na figura.

De um ponto externo $P$ partem exatamente duas tangentes a uma circunferência, e os segmentos de tangência têm o mesmo comprimento. A reta $OP$ é eixo de simetria da figura, bissetriz do ângulo entre as tangentes e do ângulo central correspondente. Se $OP = d$ e o raio é $r$, cada segmento tangente mede $\sqrt{d^2 - r^2}$, pelo triângulo retângulo de hipotenusa $d$ e cateto $r$. Para $d = 13$ cm e $r = 5$ cm, o segmento tangente mede $12$ cm, o clássico triângulo $5$-$12$-$13$.

Para duas circunferências de raios $R$ e $r$, com $R \ge r$, e distância $d$ entre os centros, os casos são: **externas**, sem ponto comum, se $d > R + r$; **tangentes externas**, um ponto comum, se $d = R + r$; **secantes**, dois pontos comuns, se $R - r < d < R + r$; **tangentes internas**, um ponto comum com uma dentro da outra, se $d = R - r$; e uma **interna** à outra, sem ponto comum, se $d < R - r$. Se $d = 0$, são concêntricas. O ponto de tangência de duas circunferências fica sempre sobre a reta dos centros.

Uma corda a distância $h$ do centro tem comprimento determinado por Pitágoras: metade da corda, a distância $h$ e o raio formam triângulo retângulo, logo a corda mede $2\sqrt{r^2 - h^2}$. Cordas equidistantes do centro são congruentes, e a maior corda é o diâmetro, quando $h = 0$. A perpendicular baixada do centro a uma corda bissecta a corda e também o arco correspondente. Uma corda de comprimento $16$ cm num círculo de raio $10$ cm está a $\sqrt{100 - 64} = 6$ cm do centro.

## 3. Aprofundamento Técnico e Mecanismos

A potência de um ponto $P$ em relação a uma circunferência é o produto constante que aparece em três configurações. **Duas cordas** que se cruzam em $P$ dentro do círculo: se uma é dividida em segmentos $a$ e $b$ e a outra em $c$ e $d$, então $ab = cd$. **Duas secantes** de um ponto externo $P$: o produto da secante inteira pelo seu trecho externo é o mesmo nas duas, $PA \cdot PB = PC \cdot PD$, onde $A$ e $C$ são os pontos de entrada. **Uma tangente e uma secante**: o quadrado do segmento tangente iguala esse produto, $PT^2 = PA \cdot PB$.

Nos três casos, o valor comum é a potência de $P$, que também se escreve $OP^2 - r^2$, com sinal positivo fora do círculo, negativo dentro e zero sobre a circunferência. A fórmula vem da secante que passa pelo centro: os trechos são $OP - r$ e $OP + r$, cujo produto é $OP^2 - r^2$. Isso explica por que o segmento tangente mede $\sqrt{OP^2 - r^2}$ e dá um teste algébrico de posição: potência positiva, ponto externo; negativa, interno.

A potência resolve comprimentos sem ângulos. Se duas cordas se cruzam divididas em $4$ e $9$ de um lado e $6$ e $x$ do outro, então $4 \cdot 9 = 6x$ e $x = 6$. Se de um ponto externo a tangente mede $12$ e a secante tem trecho externo $8$, a secante inteira mede $\dfrac{144}{8} = 18$, e o trecho interno, a corda atravessada, mede $10$. O erro clássico é multiplicar os trechos errados: na secante externa, os fatores são o trecho externo e a secante inteira, nunca o trecho externo pelo interno.

Polígonos regulares fecham o quadro: todo polígono regular é inscritível e circunscritível, com centro comum, raio da circunferência circunscrita ligando o centro aos vértices e apótema, distância do centro a cada lado, igual ao raio da inscrita. Num hexágono regular de lado $\ell$, o raio circunscrito é o próprio $\ell$ e o apótema é $\dfrac{\ell\sqrt{3}}{2}$. Num quadrado de lado $\ell$, o raio circunscrito é $\dfrac{\ell\sqrt{2}}{2}$ e o apótema, $\dfrac{\ell}{2}$. Essas relações ligam círculos a áreas de polígonos e aparecem em mosaicos, tampas e peças.

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM e nos vestibulares, este conteúdo aparece em correias e polias, engrenagens tangentes, círculos que se interceptam em mapas de cobertura, cordas em arcos de pontes e tangentes em trajetórias. A leitura vencedora é traduzir a figura em distâncias: onde estão os centros, qual é a distância entre eles, quem é tangente a quem. Marcados os centros e ligados os pontos de tangência, os triângulos retângulos aparecem sozinhos.

As pegadinhas principais: tratar tangência interna como externa, somando raios quando a distância entre centros é a diferença; esquecer que o raio ao ponto de tangência é perpendicular à tangente, perdendo o ângulo reto que resolve a questão; na potência de ponto, multiplicar trecho externo por trecho interno em vez de externo por secante inteira; e confundir corda com sua metade ao usar Pitágoras com a distância ao centro.

Outra armadilha é concluir que duas circunferências sem ponto comum são necessariamente externas: uma pode estar dentro da outra sem tocar. Do mesmo modo, um ponto comum pode ser tangência externa ou interna, e só a comparação de $d$ com $R + r$ e $R - r$ decide. Em questões de verdadeiro ou falso sobre posições, teste cada afirmação com números extremos, círculos muito afastados, um dentro do outro, tangentes, antes de generalizar.

## 5. Exemplo Resolvido Passo a Passo

Duas polias de raios $9$ cm e $4$ cm têm centros a $13$ cm de distância e são ligadas por uma correia aberta, que tangencia externamente as duas. Mostre que as polias são tangentes entre si se forem encostadas, e calcule o comprimento do trecho reto da correia entre os pontos de tangência de um mesmo lado.

Passo um: a soma dos raios é $9 + 4 = 13$ cm, igual à distância entre os centros. Logo, se as polias forem aproximadas até essa distância, elas se tangenciam externamente, com um único ponto comum sobre a reta dos centros. Com a correia, os centros se mantêm a $13$ cm e a correia abraça as duas polias.

Passo dois: no trecho reto, os raios até os pontos de tangência são perpendiculares à correia, portanto paralelos entre si. Transladando o raio menor, forma-se um triângulo retângulo de hipotenusa $13$ cm, um cateto igual à diferença dos raios, $9 - 4 = 5$ cm, e o outro cateto igual ao trecho reto procurado. Por Pitágoras, ele mede $\sqrt{13^2 - 5^2} = \sqrt{144} = 12$ cm. O gesto de transladar um raio para criar o triângulo retângulo é o movimento padrão em problemas de correia e de tangentes comuns.

## Pontos-chave

- Reta e circunferência: $d > r$ exterior, $d = r$ tangente, $d < r$ secante, com $d$ a distância do centro à reta.
- Raio ao ponto de tangência é perpendicular à tangente; as duas tangentes de um ponto externo são congruentes.
- Duas circunferências: comparar $d$ com $R + r$ e $R - r$ decide externas, tangentes, secantes ou internas.
- Corda a distância $h$ do centro mede $2\sqrt{r^2 - h^2}$; cordas equidistantes do centro são congruentes.
- Potência de ponto: $ab = cd$ nas cordas, $PA \cdot PB = PC \cdot PD$ nas secantes e $PT^2 = PA \cdot PB$ com tangente.

## Fontes

- DOLCE, Osvaldo; POMPEO, José Nicolau. Fundamentos de Matemática Elementar, volume 9: Geometria Plana. São Paulo: Atual.
- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
