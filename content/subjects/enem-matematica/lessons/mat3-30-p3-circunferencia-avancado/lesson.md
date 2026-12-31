# 30.3 - Circunferência (Avançado)

## 1. Intuição e Cenário Real

Quantos dados são necessários para fixar uma circunferência? Centro e raio são três números, portanto três condições independentes devem bastar: três pontos da curva, ou um centro sobre uma reta conhecida passando por dois pontos, ou uma tangência combinada com pontos dados. Determinar a circunferência é transformar essas condições em equações e resolver o sistema resultante com método.

É o problema de quem encontra três marcos de uma praça circular demolida e precisa reconstruir a borda original, ou de quem projeta uma rotatória tangente a duas ruas passando por um ponto obrigatório. A geometria analítica resolve sem desenho em escala: cada condição vira uma equação nos parâmetros desconhecidos do centro e do raio.

![Diagrama de circunferência com os elementos principais da aula](images/circunferencia-avancado.svg)

Nesta parte reunimos a circunferência por três pontos, o uso das mediatrizes para achar o centro, condições de tangência com parâmetro, a forma paramétrica com seno e cosseno e as famílias de circunferências concêntricas. São as construções que fecham o estudo da curva antes das posições relativas com retas e com outras circunferências.

## 2. Fundamentos Básicos

Três pontos não colineares determinam uma única circunferência. Algebricamente, substituímos cada ponto na forma geral $x^2 + y^2 + Dx + Ey + F = 0$ e obtemos um sistema linear de três equações nas incógnitas $D$, $E$ e $F$. Resolvido o sistema, completamos quadrados ou aplicamos as fórmulas para recuperar centro e raio da curva que passa pelos três pontos.

Geometricamente, o centro é o ponto equidistante dos três pontos dados, logo está na mediatriz de cada par deles. A interseção de duas mediatrizes entrega o centro, e o raio é a distância dele a qualquer um dos pontos. Esse caminho costuma ser mais leve quando os pontos têm coordenadas simples, porque trabalha com retas em vez de um sistema de três equações.

Se os três pontos forem colineares, não há circunferência: as mediatrizes ficam paralelas e o sistema não tem solução, pois nenhuma curva de raio finito passa por três pontos de uma mesma reta. Reconhecer esse caso limite evita insistir num sistema impossível e explica por que a hipótese de não colinearidade aparece em todo enunciado desse tipo.

Condições mistas seguem o mesmo princípio de contagem: centro sobre uma reta dada é uma equação ligando $a$ e $b$; passar por um ponto é outra; tangenciar uma reta impõe que a distância do centro a ela seja o raio. Três condições independentes fecham o problema, e cada uma deve ser traduzida antes de começar a resolver, para não misturar incógnitas no meio do caminho.

[[interactive:int-1]]

## 3. Aprofundamento Técnico e Mecanismos

Exemplo com mediatrizes: para os pontos $(0, 0)$, $(4, 0)$ e $(0, 3)$, a mediatriz do primeiro par é $x = 2$ e a do par vertical é $y = \dfrac{3}{2}$. O centro é $\left(2, \dfrac{3}{2}\right)$ e o raio é a distância até a origem, $\sqrt{4 + \dfrac{9}{4}} = \dfrac{5}{2}$. A equação fica $(x - 2)^2 + \left(y - \dfrac{3}{2}\right)^2 = \dfrac{25}{4}$, e os três pontos conferem por substituição.

Quando o centro está sobre uma reta e a curva passa por dois pontos, o centro também está na mediatriz dos dois pontos, portanto é a interseção dessa mediatriz com a reta dada. Se as duas retas forem paralelas distintas, não há solução; se coincidirem, há infinitas circunferências. Ler essa geometria antes da álgebra antecipa se o problema tem resposta única, nenhuma ou muitas.

Tangência com parâmetro aparece em famílias como centro $(k, 0)$ e raio fixo tangente a uma reta dada: impõe-se a distância do centro à reta igual ao raio, o que gera uma equação com módulo e, em geral, duas soluções simétricas. Esquecer um dos lados do módulo é perder uma das circunferências, erro clássico quando a curva pode tangenciar por qualquer um dos lados da reta.

A forma paramétrica da circunferência é $x = a + r\cos t$ e $y = b + r\sen t$, com $t$ variando de $0$ a $2\pi$. Ela descreve um ponto girando em torno do centro com velocidade angular constante e é a linguagem natural de rodas, engrenagens e movimentos circulares. Verificar que ela satisfaz a reduzida é usar $\cos^2 t + \sen^2 t = 1$ depois de isolar os deslocamentos.

Circunferências concêntricas têm o mesmo centro e raios diferentes, formando anéis como os de um alvo. Na forma geral, elas diferem só no termo independente, e a região entre duas delas é uma coroa circular de área $\pi(R^2 - r^2)$. Famílias assim aparecem em faixas de alcance, zonas de restrição em torno de um ponto e camadas de cobertura de sinal.

[[interactive:int-2]]

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM, determinar a circunferência aparece em reconstrução de praças, rotatórias tangentes a ruas e alcance mínimo que cubra certos pontos. A menor circunferência que contém dois pontos tem esse par como diâmetro; a que contém um triângulo retângulo tem a hipotenusa como diâmetro, com centro no ponto médio dela. Reconhecer o diâmetro escondido encurta drasticamente a resolução.

As pegadinhas: montar o sistema dos três pontos na forma reduzida, gerando equações quadráticas desnecessárias, quando a forma geral entrega sistema linear; esquecer a solução do outro lado do módulo nas tangências; e aceitar três pontos colineares como se determinassem uma curva. Cada escolha de forma e cada caso limite esquecido têm uma alternativa esperando na prova.

Outra armadilha é confundir centro sobre uma reta com curva tangente a essa reta: no primeiro caso o centro pertence à reta, no segundo a distância do centro a ela é o raio. São condições completamente diferentes que o enunciado distingue por uma palavra, e traduzi-las trocadas produz uma circunferência que não atende ao problema pedido.

Em problemas de cobertura mínima, a tentação é centrar a curva num dos pontos dados, mas o centro ótimo costuma ser o ponto médio do par mais distante ou o circuncentro do triângulo. Pensar em diâmetro e em mediatrizes antes de montar contas é o que separa a solução elegante da tentativa e erro com sistemas grandes e frágeis.

Um teste de sanidade útil é verificar se o raio encontrado é pelo menos metade da maior distância entre os pontos dados, pois nenhum par de pontos da curva pode distar mais que o diâmetro. Se o raio sair menor que isso, há erro de conta ou de tradução de condição. Essa desigualdade simples, consequência direta de o diâmetro ser a maior corda, funciona como alarme antes da conferência completa por substituição.

Também é comum pedir a circunferência de menor raio tangente a uma reta e passando por um ponto, ou a de centro numa reta dada tangente a outra reta: em todos esses casos, o roteiro é o mesmo, traduzir cada condição para uma equação nos parâmetros do centro e do raio, contar se são três condições independentes e só então resolver. A tradução cuidadosa das palavras tangente, passa por e centro sobre é o que decide o problema antes da álgebra começar.

## 5. Exemplo Resolvido Passo a Passo

Determine a circunferência que passa por $A = (1, 1)$, $B = (5, 1)$ e $C = (1, 5)$. Passo um: o centro equidista de $A$ e $B$, logo está na mediatriz do segmento horizontal $AB$, que é a vertical $x = 3$, pois o ponto médio de $AB$ é $(3, 1)$ e o segmento é horizontal, portanto a mediatriz é vertical.

Passo dois: o centro também equidista de $A$ e $C$, estando na mediatriz do segmento vertical $AC$, que é a horizontal $y = 3$. A interseção das duas mediatrizes é o centro $O = (3, 3)$, obtido sem sistema grande, apenas cruzando as duas retas de equidistância que os pares de pontos impõem ao centro procurado.

Passo três: o raio é a distância de $O$ até $A$, $\sqrt{(3 - 1)^2 + (3 - 1)^2} = \sqrt{8} = 2\sqrt{2}$. A equação é $(x - 3)^2 + (y - 3)^2 = 8$. Conferindo $B$: $(5 - 3)^2 + (1 - 3)^2 = 4 + 4 = 8$, e $C$ confere da mesma forma, confirmando que os três pontos estão sobre a curva encontrada.

[[interactive:int-3]]

## Pontos-chave

- Três pontos não colineares fixam a circunferência; o centro é a interseção das mediatrizes.
- Na forma geral, três pontos geram sistema linear em $D$, $E$ e $F$.
- Tangência a uma reta: distância do centro a ela igual ao raio, com módulo e dois lados.
- Paramétrica: $x = a + r\cos t$, $y = b + r\sen t$, ponto girando em torno do centro.
- Menor curva por dois pontos ou por triângulo retângulo: o par ou a hipotenusa é o diâmetro.

## Fontes

- IEZZI, Gelson. Fundamentos de Matemática Elementar, volume 7: Geometria Analítica. São Paulo: Atual.
- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- LIMA, Elon Lages. Coordenadas no Plano. Rio de Janeiro: Sociedade Brasileira de Matemática.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
