# 7.3 - Polígonos (Avançado)

## 1. Intuição e Cenário Real

Nos problemas avançados de polígonos, a pergunta costuma vir invertida: em vez de dar o número de lados e pedir diagonais ou ângulos, ela dá as diagonais, a soma dos ângulos ou uma relação entre eles e pede o número de lados. Outras vezes, pergunta quantas vezes as diagonais se cruzam dentro da figura, quanto somam os ângulos das pontas de uma estrela, ou qual é o lado de um polígono regular inscrito num círculo de raio conhecido.

Todas essas perguntas se resolvem com as ferramentas das partes anteriores, acrescidas de um pouco de álgebra e de contagem. A equação das diagonais é quadrática e pede descartar a raiz negativa; a contagem de interseções usa combinações; a estrela usa ângulos externos e suplementares em cadeia; o lado do polígono inscrito usa trigonometria no triângulo formado por dois raios e um lado.

Fechamos o tema com a semelhança de polígonos em geral: dois polígonos semelhantes têm ângulos correspondentes iguais e lados proporcionais com razão $k$, perímetros na razão $k$ e áreas na razão $k^2$, generalizando o que vimos nos triângulos. É a ponte entre polígonos, escalas e áreas em figuras compostas.

![Polígono com diagonais se cruzando no interior e estrela formada ligando vértices alternados](images/poligonos-avancado.svg)

## 2. Fundamentos Básicos

Os **problemas inversos** montam a equação a partir da fórmula conhecida. Se um polígono tem $d$ diagonais, então $\\dfrac{n(n-3)}{2} = d$, ou seja, $n^2 - 3n - 2d = 0$, e a raiz positiva é o número de lados; a negativa é descartada por não ter sentido geométrico. Se a soma dos ângulos internos é $S_i$, então $n = \\dfrac{S_i}{180^\\circ} + 2$. Se cada ângulo interno do regular mede $a_i$, o externo mede $180^\\circ - a_i$ e $n = \\dfrac{360^\\circ}{180^\\circ - a_i}$.

Relações entre grandezas também viram equações: se o número de diagonais é o triplo do número de lados, $\\dfrac{n(n-3)}{2} = 3n$ leva a $n - 3 = 6$ e $n = 9$. Se as diagonais excedem os lados em certa quantidade, monta-se a diferença. Em todos os casos, o cuidado é o mesmo: resolver a equação, descartar raízes não inteiras ou menores que três e conferir o resultado substituindo de volta na fórmula original.

As **interseções internas das diagonais**, supondo que nenhuma três diagonais passem pelo mesmo ponto interior, são contadas por combinações: cada interseção é determinada por quatro vértices, pois são as diagonais do quadrilátero formado por eles que se cruzam. O número de pontos de cruzamento é, portanto, $\\binom{n}{4}$. Num hexágono, são $\\binom{6}{4} = 15$ interseções, embora no hexágono regular três diagonais principais passem pelo centro, reduzindo a contagem de pontos distintos.

Na **estrela de cinco pontas**, formada prolongando os lados de um pentágono regular ou ligando vértices alternados, a soma dos ângulos das cinco pontas é $180^\\circ$, e cada ponta mede $36^\\circ$. A justificativa usa que cada ângulo da ponta enxerga um arco da circunferência circunscrita, ou uma cadeia de ângulos externos do pentágono interno. É um resultado clássico, cobrado em questões de figura estrelada e de ângulos em mosaicos.

## 3. Aprofundamento Técnico e Mecanismos

Para um polígono regular de $n$ lados inscrito numa circunferência de raio $R$, o lado e o apótema saem do triângulo retângulo de hipotenusa $R$ e ângulo $\\dfrac{180^\\circ}{n}$ no centro: $l = 2R\\sen\\left(\\dfrac{180^\\circ}{n}\\right)$ e $a = R\\cos\\left(\\dfrac{180^\\circ}{n}\\right)$. Para o hexágono, $\\sen 30^\\circ = \\dfrac{1}{2}$ devolve $l = R$; para o quadrado, $l = R\\sqrt{2}$; para o triângulo equilátero, $l = R\\sqrt{3}$. As fórmulas gerais contêm os casos conhecidos.

Combinando com a área $A = \\dfrac{P \\cdot a}{2}$, obtemos a área do polígono regular inscrito só em função de $n$ e $R$: $A = \\dfrac{nR^2}{2}\\sen\\left(\\dfrac{360^\\circ}{n}\\right)$. Quando $n$ cresce, essa área se aproxima de $\\pi R^2$, a área do círculo, o que formaliza a intuição de que polígonos de muitos lados abraçam a circunferência. Para a prova, o uso prático é montar a decomposição e aplicar seno e cosseno nos ângulos notáveis que aparecem.

Dois polígonos são **semelhantes** quando os ângulos correspondentes são congruentes e os lados correspondentes são proporcionais, com razão $k$. Todos os polígonos regulares com o mesmo número de lados são semelhantes entre si. Perímetros guardam a razão $k$, áreas guardam $k^2$ e diagonais correspondentes também seguem $k$. É a generalização direta da semelhança de triângulos, e vale para qualquer figura ampliada ou reduzida por escala.

Problemas compostos misturam as frentes: descobrir $n$ por uma relação de diagonais e depois pedir o ângulo interno; dar o raio e pedir a área do polígono inscrito; ou dar a razão entre áreas de dois polígonos semelhantes e pedir a razão entre perímetros, extraindo a raiz quadrada. O roteiro é identificar qual grandeza foi dada, qual é pedida e qual fórmula faz a ponte, resolvendo em etapas anotadas na figura.

Um cuidado final de contagem: diagonais que passam pelo centro em polígonos regulares com número par de lados são também eixos de simetria, e o número de eixos de simetria de um polígono regular é igual ao número de lados, $n$. No hexágono regular, são seis eixos, três por vértices opostos e três por pontos médios de lados opostos. Simetria é outra propriedade que a regularidade entrega de graça e que aparece em questões de dobradura e de espelhos.

## 4. Como o ENEM Cobra e Pegadinhas

Em nível avançado, o ENEM e os vestibulares cobram o caminho inverso das fórmulas, relações entre diagonais e lados, ângulos de estrela e polígonos inscritos com raio dado. A questão costuma esconder o número de lados e exigir montar a equação certa, e as alternativas trazem as raízes erradas da equação quadrática, inclusive a negativa em módulo, como iscas para quem resolve sem interpretar.

As pegadinhas são aceitar raiz negativa ou fracionária para o número de lados; confundir diagonais totais com diagonais de um vértice na montagem da equação; aplicar a contagem de interseções $\\binom{n}{4}$ sem notar as concorrências no centro de polígonos regulares pares; e trocar seno por cosseno nas fórmulas do lado e do apótema em função do raio.

Também aparece a razão de áreas aplicada sem raiz quando se pede comprimento, e o ângulo da ponta da estrela confundido com o ângulo interno do pentágono, $108^\\circ$, quando na verdade cada ponta mede $36^\\circ$. Em todos os casos, conferir o resultado substituindo de volta, e estimar a ordem de grandeza esperada, desmonta a isca antes de marcar a alternativa.

## 5. Exemplo Resolvido Passo a Passo

Um polígono convexo tem o número de diagonais igual ao triplo do número de lados. Quantos lados ele tem e quanto mede cada ângulo interno, se for regular? Montando a equação: $\\dfrac{n(n-3)}{2} = 3n$. Dividindo os dois lados por $n$, que é positivo, obtemos $\\dfrac{n-3}{2} = 3$, donde $n - 3 = 6$ e $n = 9$. É um eneágono, com $27$ diagonais, de fato o triplo de $9$.

Sendo regular, cada ângulo interno mede $a_i = \\dfrac{(9-2) \\cdot 180^\\circ}{9} = \\dfrac{1260^\\circ}{9} = 140^\\circ$, e cada ângulo externo mede $40^\\circ$, conferindo a soma $180^\\circ$ no vértice. Repare no encadeamento típico: primeiro descobre-se $n$ por uma relação, depois usa-se $n$ numa segunda fórmula. Anotar o valor intermediário evita refazer a equação na etapa seguinte.

Segundo exemplo: um quadrado está inscrito numa circunferência de raio $6$ cm. Qual é a sua área? O lado é $l = 2R\\sen 45^\\circ = 12 \\cdot \\dfrac{\\sqrt{2}}{2} = 6\\sqrt{2}$ cm, que também é a diagonal do quadrado dividida por $\\sqrt{2}$, pois a diagonal é o diâmetro, $12$ cm. A área é $l^2 = 72$ cm$^2$, metade da área do quadrado de lado igual ao diâmetro, como manda a geometria da figura.

## Pontos-chave

- Inverso das diagonais: $\\dfrac{n(n-3)}{2} = d$ é equação quadrática; vale a raiz positiva e inteira.
- Inverso dos ângulos: $n = \\dfrac{S_i}{180^\\circ} + 2$ e, no regular, $n = \\dfrac{360^\\circ}{180^\\circ - a_i}$.
- Interseções internas das diagonais, sem três concorrentes: $\\binom{n}{4}$, uma para cada quatro vértices.
- Estrela de cinco pontas: cada ponta mede $36^\\circ$ e a soma das cinco é $180^\\circ$.
- Regular inscrito de raio $R$: $l = 2R\\sen\\left(\\dfrac{180^\\circ}{n}\\right)$, $a = R\\cos\\left(\\dfrac{180^\\circ}{n}\\right)$; semelhantes têm perímetros em $k$ e áreas em $k^2$.

## Fontes

- DOLCE, Osvaldo; POMPEO, José Nicolau. Fundamentos de Matemática Elementar, volume 9: Geometria Plana. São Paulo: Atual.
- BARBOSA, João Lucas Marques. Geometria Euclidiana Plana. Rio de Janeiro: SBM.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
