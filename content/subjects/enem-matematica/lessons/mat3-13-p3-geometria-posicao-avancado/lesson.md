# 13.3 - Geometria de Posição (Avançado)

## 1. Intuição e Cenário Real

Um engenheiro que calcula o vão livre entre duas tubulações que se cruzam em alturas diferentes, um arquiteto que inclina uma cobertura, um topógrafo que mede a distância de um ponto a uma estrada inclinada: no nível avançado, a geometria de posição vira instrumento de medida fina. As perguntas já não são apenas onde os objetos estão, mas qual é a menor distância entre eles, que ângulo formam e como uma figura se projeta sobre outra.

Três ferramentas fecham o tema. O **teorema das três perpendiculares** relaciona perpendicularidades no espaço e no plano, permitindo transferir ângulos retos da projeção para a figura original e vice-versa. A **perpendicular comum** mede a distância entre retas reversas. E a análise sistemática de afirmações, com contraexemplos no cubo, decide o verdadeiro ou falso espacial, formato clássico dos vestibulares mais exigentes.

Nesta parte aplicamos essas ferramentas a sólidos, ângulos diedros de pirâmides, distâncias em cubos e prismas, e ao julgamento fino de proposições sobre paralelismo e perpendicularismo. O método continua o mesmo das partes anteriores, projetar e baixar perpendiculares, mas agora encadeado em vários passos dentro da mesma figura.

![Diagrama de cubo com diagonal espacial, projeções e perpendicular comum entre retas reversas](images/geometria-posicao-avancado.svg)

## 2. Fundamentos Básicos

O **teorema das três perpendiculares** afirma o seguinte: seja $P$ um ponto fora de um plano $\alpha$, $P'$ sua projeção ortogonal sobre $\alpha$, e $r$ uma reta de $\alpha$. Se uma reta $s$ de $\alpha$, passando por $P'$, é perpendicular a $r$, então a reta $PQ$, onde $Q$ é o pé sobre $r$, também é perpendicular a $r$. Em linguagem de sombra: se a projeção de um segmento inclinado é perpendicular a uma reta do plano, o próprio segmento também é. A recíproca também vale. É esse teorema que garante, por exemplo, que a altura inclinada de uma pirâmide regular é perpendicular ao lado da base quando o apótema da base o é.

A distância entre retas reversas é o comprimento da **perpendicular comum**, o único segmento perpendicular às duas retas ao mesmo tempo. Um modo de calculá-la é projetar a figura sobre um plano perpendicular a uma das retas: essa reta vira um ponto, a outra vira uma reta, e a distância procurada é a distância do ponto à reta projetada. Num cubo de aresta $a$, a distância entre uma aresta da base e a aresta vertical oposta, reversas, é $a$: a perpendicular comum é a aresta da base perpendicular a ambas, ou seu transporte.

O **ângulo diedro** entre duas faces de um sólido mede-se pelo ângulo entre duas retas perpendiculares à aresta comum, uma em cada face, partindo do mesmo ponto da aresta. Numa pirâmide regular de base quadrada, o ângulo entre uma face lateral e a base mede-se no ponto médio do lado da base, entre o apótema da pirâmide, inclinado na face, e o apótema da base, no plano horizontal. Se a altura é $h$ e o apótema da base é $m$, então $\operatorname{tg} \theta = \dfrac{h}{m}$. Confundir esse ângulo com o ângulo da aresta lateral com a base, medido na diagonal, é erro frequente.

A projeção ortogonal composta também aparece: projetar sobre um plano inclinado e depois sobre o horizontal multiplica cossenos. E a área projetada obedece a $A' = A \cos \theta$, de modo que, conhecida a área da sombra e a inclinação, recupera-se a área real da superfície, como numa cobertura fotografada de cima ou num painel cuja sombra é medida no chão.

## 3. Aprofundamento Técnico e Mecanismos

Em sólidos, o roteiro avançado encadeia projeções. Para o ângulo entre uma aresta lateral de pirâmide e o plano da base, projeta-se o vértice no centro da base e monta-se o triângulo retângulo com a altura e metade da diagonal. Para a distância de um vértice a uma face inclinada, baixa-se a perpendicular à face, frequentemente usando o teorema das três perpendiculares para localizar o pé. Para o ângulo entre duas faces laterais, usa-se a aresta comum e as perpendiculares a ela em cada face, que em pirâmides regulares se relacionam com os apótemas.

O cubo concentra os exemplos de distância entre reversas. Entre duas arestas reversas que são lados opostos de faces opostas, a distância é a aresta $a$. Entre uma diagonal da base e a aresta vertical que não a toca, a distância também se calcula por projeção: projetando sobre a base, a aresta vertical vira um vértice e a distância é a distância desse vértice à diagonal, $\dfrac{a\sqrt{2}}{2}$. Entre as duas diagonais espaciais que se cruzam no centro, elas são concorrentes, e a distância é zero, lembrando que nem todo par de retas do cubo é reverso.

O julgamento de afirmações espaciais segue um protocolo: traduzir a afirmação em posições, testar no cubo procurando contraexemplo e, não havendo, tentar demonstrar com os teoremas. Afirmações falsas clássicas: duas retas perpendiculares a uma terceira são paralelas entre si, falso, podem ser reversas; dois planos perpendiculares a um terceiro são paralelos, falso, podem ser secantes; uma reta perpendicular a uma reta de um plano é perpendicular ao plano, falso, falta a segunda concorrente; retas reversas não podem ser ortogonais, falso, podem formar ângulo reto.

Afirmações verdadeiras que vale guardar: retas paralelas a uma mesma reta são paralelas entre si; uma reta perpendicular a um plano é ortogonal ou perpendicular a qualquer reta do plano; se dois planos são paralelos, toda reta perpendicular a um é perpendicular ao outro; a projeção ortogonal de um ângulo reto pode ser um ângulo qualquer, mas se um lado do ângulo é paralelo ao plano de projeção, o ângulo projetado continua reto, fato ligado ao teorema das três perpendiculares.

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM, o nível avançado aparece em sombras, inclinações de telhados e rampas, distâncias em estruturas e ângulos de pirâmides e cones embutidos em problemas de volume. Nos vestibulares, somam-se o verdadeiro ou falso espacial e distâncias entre reversas. Em todos os casos, o desenho em perspectiva é armadilha: comprimentos e ângulos aparentes não são os reais, e só a projeção correta revela o triângulo retângulo verdadeiro.

As pegadinhas: medir o ângulo entre face lateral e base usando a aresta lateral em vez do apótema da pirâmide; calcular distância entre reversas por um segmento oblíquo qualquer que ligue as retas, maior que a perpendicular comum; aplicar o teorema das três perpendiculares sem que a reta do plano passe pela projeção do ponto; e aceitar afirmações de paralelismo transportadas do plano sem testar no cubo.

Outra armadilha é a altura inclinada: em pirâmide, altura é o segmento perpendicular à base, apótema da pirâmide é o segmento inclinado na face, e aresta lateral é outra medida ainda. Trocar os três num cálculo de área lateral ou de ângulo diedro é o erro mais caro do tema. Antes de calcular, nomeie cada segmento na figura e confira a qual triângulo retângulo ele pertence.

## 5. Exemplo Resolvido Passo a Passo

Uma pirâmide regular de base quadrada tem lado da base $12$ cm e altura $8$ cm. Determine o apótema da pirâmide, o ângulo entre uma face lateral e o plano da base, e o ângulo entre uma aresta lateral e o plano da base.

Passo um: o apótema da base, distância do centro ao ponto médio de um lado, mede $6$ cm. O apótema da pirâmide é a hipotenusa do triângulo retângulo de catetos $8$, a altura, e $6$, o apótema da base: mede $\sqrt{64 + 36} = 10$ cm. Pelo teorema das três perpendiculares, esse apótema é perpendicular ao lado da base, como deve ser na face lateral.

Passo dois: o ângulo diedro $\theta$ entre a face lateral e a base mede-se entre o apótema da pirâmide e o apótema da base, com $\operatorname{tg} \theta = \dfrac{8}{6} = \dfrac{4}{3}$, donde $\theta \approx 53{,}1^\circ$. Já a aresta lateral projeta-se sobre metade da diagonal da base, que mede $6\sqrt{2}$ cm; seu ângulo $\varphi$ com a base satisfaz $\operatorname{tg} \varphi = \dfrac{8}{6\sqrt{2}} = \dfrac{2\sqrt{2}}{3}$, donde $\varphi \approx 43{,}3^\circ$. Os dois ângulos são diferentes porque medem inclinações de segmentos diferentes, apótema e aresta, e confundi-los é a pegadinha clássica que este exemplo desarma.

## Pontos-chave

- Três perpendiculares: se a projeção de um segmento inclinado é perpendicular a uma reta do plano, o segmento também é.
- Distância entre reversas é a perpendicular comum; projetar sobre plano perpendicular a uma reta simplifica o cálculo.
- Ângulo diedro mede-se por perpendiculares à aresta comum, uma em cada face, no mesmo ponto.
- Altura, apótema da pirâmide e aresta lateral são segmentos distintos, com ângulos distintos em relação à base.
- Afirmações espaciais se testam no cubo em busca de contraexemplo antes de qualquer demonstração.

## Fontes

- DOLCE, Osvaldo; POMPEO, José Nicolau. Fundamentos de Matemática Elementar, volume 10: Geometria Espacial. São Paulo: Atual.
- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
