# 31.2 - Posições Relativas à Circunferência (Aprofundamento)

## 1. Intuição e Cenário Real

Saber que uma rua corta uma praça circular é só o começo: onde exatamente ela entra e sai da praça, e qual é o comprimento do trecho dentro dela? Da mesma forma, de um ponto fora de uma rotatória saem duas retas que apenas encostam nela, os caminhos de tangência de um cabo ou de uma linha de visada. Esta parte calcula esses pontos e comprimentos.

As ferramentas são as que já temos: o sistema das equações para os pontos de interseção, Pitágoras no triângulo do centro com a corda para o comprimento dela, e a perpendicularidade entre raio e tangente para construir as retas tangentes. Nada de fórmula nova decorada: cada resultado nasce de um triângulo retângulo bem identificado dentro da figura.

![Diagrama de posições relativas à circunferência com os elementos principais da aula](images/posicoes-relativas-circunferencia-aprofundamento.svg)

Aqui aprofundamos as posições relativas com contas completas: interseções de reta e circunferência pelo sistema, comprimento da corda em função do raio e da distância, equação da tangente num ponto da curva e as duas tangentes traçadas de um ponto exterior, com o comprimento dos segmentos tangentes dado por uma relação pitagórica simples.

## 2. Fundamentos Básicos

Os pontos de interseção de uma reta com uma circunferência são as soluções do sistema das duas equações. Isola-se uma variável na reta, em geral o $y$, substitui-se na equação da curva e resolve-se a quadrática resultante; cada raiz fornece uma abscissa, e a ordenada correspondente sai da equação da reta. Duas raízes, dois pontos; raiz dupla, tangência; nenhuma, reta externa.

O comprimento da corda determinada por uma secante a distância $d$ do centro, numa circunferência de raio $r$, é $2\sqrt{r^2 - d^2}$. A justificativa é Pitágoras no triângulo de hipotenusa $r$, cateto $d$ até o ponto médio da corda e outro cateto igual à metade da corda. Quando $d = 0$, a corda é o diâmetro, de comprimento $2r$, o máximo possível.

A tangente à circunferência num ponto $T$ dela é a reta por $T$ perpendicular ao raio $CT$. Seu coeficiente angular é o oposto do inverso do coeficiente de $CT$, quando este não é horizontal nem vertical, e a equação sai pela forma fundamental com o ponto $T$. Se $T$ é extremo horizontal, a tangente é vertical; se é extremo vertical, a tangente é horizontal.

De um ponto exterior $P$ saem exatamente duas retas tangentes à circunferência, simétricas em relação à reta que liga $P$ ao centro. Os segmentos tangentes, de $P$ até cada ponto de contato, têm o mesmo comprimento, dado por $\sqrt{PC^2 - r^2}$, por Pitágoras no triângulo retângulo de hipotenusa $PC$ e cateto $r$ até o ponto de tangência.

[[interactive:int-1]]

## 3. Aprofundamento Técnico e Mecanismos

Para achar as equações das tangentes de um ponto exterior, um caminho é impor que a reta pelo ponto, com coeficiente angular desconhecido $m$, diste do centro exatamente o raio. Isso gera uma equação em $m$ com módulo, cujas duas soluções são os coeficientes das duas tangentes. É preciso lembrar da possível tangente vertical pelo ponto, que o feixe por $m$ não enxerga e deve ser testada à parte.

Outro caminho usa o ponto de tangência desconhecido $T = (x, y)$ com duas condições: $T$ está sobre a circunferência e o raio $CT$ é perpendicular à reta $PT$. Resolver esse sistema costuma ser mais trabalhoso que o método da distância, mas entrega diretamente os pontos de contato, úteis quando a questão pede onde o cabo encosta na roda, e não só a equação da reta tangente.

A corda também pode ser estudada pelo seu ponto médio: conhecida a reta secante, a projeção do centro sobre ela é o ponto médio da corda. Isso permite achar as extremidades somando e subtraindo, a partir do ponto médio, o vetor ao longo da reta com comprimento igual à metade da corda. É uma alternativa elegante ao sistema quando a reta tem direção simples, horizontal ou vertical.

O ângulo entre as duas tangentes de um ponto exterior se relaciona com o triângulo retângulo de hipotenusa $PC$: o seno de metade desse ângulo é $\dfrac{r}{PC}$. Quanto mais longe o ponto, menor o ângulo de abertura e mais as tangentes se parecem com paralelas; encostando na curva, o ângulo tende a cento e oitenta graus e as duas tangentes se fundem numa só.

Se o ponto for interior à circunferência, não existe reta tangente passando por ele: toda reta por um ponto interior corta a curva em dois pontos, sendo secante. Se o ponto estiver sobre a curva, há uma única tangente, a perpendicular ao raio naquele ponto. O número de tangentes, zero, uma ou duas, resume a posição do ponto em relação à circunferência.

[[interactive:int-2]]

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM, interseções e cordas aparecem em trechos de estrada dentro de áreas circulares, cabos tangentes a polias e linhas de visada que encostam numa região de exclusão. A questão pode pedir os pontos de entrada e saída, o comprimento do trecho interno ou a distância do ponto externo até o contato. Identificar o triângulo retângulo certo resolve a maioria desses itens.

As pegadinhas: entregar só as abscissas das interseções esquecendo de calcular as ordenadas; confundir metade da corda com a corda inteira, esquecendo de dobrar a raiz; e, nas tangentes de ponto exterior, esquecer a possível tangente vertical ou uma das soluções do módulo. Cada omissão corresponde a uma alternativa incompleta ou pela metade na prova.

Outra armadilha é aplicar a fórmula do comprimento da tangente com o diâmetro no lugar do raio, ou com a distância do ponto à curva no lugar da distância ao centro. A hipotenusa do triângulo é sempre o segmento do ponto ao centro, e o cateto conhecido é o raio; trocar qualquer um dos dois produz um comprimento plausível, mas errado.

Em contextos de visada e de sombra, o ponto de tangência é onde a linha apenas encosta na região circular, e a perpendicularidade com o raio é a condição que o caracteriza. Questões que pedem esse ponto esperam o sistema com as duas condições, estar sobre a curva e raio perpendicular, e não apenas a equação da reta tangente correspondente.

Um teste de sanidade para comprimentos é comparar com o diâmetro: nenhuma corda pode superá-lo, e nenhum segmento tangente pode superar a distância do ponto ao centro, pois ele é cateto de um triângulo cuja hipotenusa é essa distância. Se uma conta entregar corda maior que o diâmetro ou tangente maior que a hipotenusa, o erro está na identificação dos lados do triângulo, e não na aritmética final do problema.

Quando a secante é horizontal ou vertical, as interseções e a corda saem por simetria sem sistema completo: a corda é vertical ou horizontal, seu ponto médio tem a coordenada da reta e as extremidades distam meia corda dele ao longo da direção da reta. Reconhecer esses casos alinhados aos eixos economiza a quadrática e ainda fornece uma conferência geométrica imediata para o resultado obtido pela fórmula do comprimento da corda.

## 5. Exemplo Resolvido Passo a Passo

Determine os pontos de interseção da reta $y = x$ com a circunferência $x^2 + y^2 = 18$ e o comprimento da corda correspondente. Passo um: substituindo $y = x$ na equação da curva, obtemos $x^2 + x^2 = 18$, ou seja, $2x^2 = 18$ e $x^2 = 9$, donde $x = 3$ ou $x = -3$, as abscissas dos dois pontos de encontro entre a reta e a circunferência.

Passo dois: as ordenadas saem da reta, $y = x$, logo os pontos são $(3, 3)$ e $(-3, -3)$, extremidades de um diâmetro, como esperado de uma reta que passa pelo centro, a origem. Conferindo na curva: $9 + 9 = 18$ nos dois pontos, igualdade verificada, e os sinais acompanham a bissetriz dos quadrantes ímpares, que é a reta dada.

Passo três: a corda é o diâmetro, de comprimento $2r = 2\sqrt{18} = 6\sqrt{2}$, também dado pela distância entre os pontos, $\sqrt{(6)^2 + (6)^2} = \sqrt{72} = 6\sqrt{2}$. Pela fórmula da corda, com $d = 0$ por a reta passar pelo centro, $2\sqrt{r^2 - 0} = 2r$, o mesmo resultado por três caminhos que se confirmam mutuamente.

[[interactive:int-3]]

## Pontos-chave

- Interseções são as soluções do sistema; cada raiz dá um ponto completo, com as duas coordenadas.
- Comprimento da corda: $2\sqrt{r^2 - d^2}$, com $d$ a distância do centro à secante.
- Tangente num ponto da curva: perpendicular ao raio naquele ponto.
- De ponto exterior saem duas tangentes, de comprimento $\sqrt{PC^2 - r^2}$ cada uma.
- Ponto interior não tem tangente; sobre a curva, uma; exterior, duas.

## Fontes

- IEZZI, Gelson. Fundamentos de Matemática Elementar, volume 7: Geometria Analítica. São Paulo: Atual.
- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- LIMA, Elon Lages. Coordenadas no Plano. Rio de Janeiro: Sociedade Brasileira de Matemática.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
