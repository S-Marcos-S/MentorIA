# 28.3 - Sistema Cartesiano e Ponto (Avançado)

## 1. Intuição e Cenário Real

Três marcos num terreno: eles estão alinhados ou formam um triângulo? E se formam, qual é a área cercada por eles? Com coordenadas, as duas perguntas se respondem com um único determinante: se ele é zero, os pontos são colineares; se não é, metade do seu módulo é a área do triângulo. É a geometria virando álgebra de forma exemplar.

Neste fechamento do tema, o ponto passa a satisfazer condições: estar alinhado com outros dois, ser equidistante de dois pontos dados, pertencer a um lugar geométrico, minimizar um caminho com reflexão. Cada condição geométrica se traduz numa equação nas coordenadas, e resolver a equação é encontrar os pontos.

![Plano cartesiano com triângulo e sua área destacada](images/sistema-cartesiano-ponto-avancado.svg)

Essas ferramentas preparam o estudo da reta e da circunferência: a mediatriz já é uma reta, o alinhamento já é a equação da reta por dois pontos disfarçada, e a área por determinante reaparece em toda a geometria analítica.

## 2. Fundamentos Básicos

Três pontos $A = (x_1, y_1)$, $B = (x_2, y_2)$ e $C = (x_3, y_3)$ estão alinhados quando o determinante $\begin{vmatrix} x_1 & y_1 & 1 \\ x_2 & y_2 & 1 \\ x_3 & y_3 & 1 \end{vmatrix}$ é igual a zero. A razão é que esse determinante mede, a menos de sinal, o dobro da área do triângulo $ABC$: área zero significa pontos sobre a mesma reta. Para achar um parâmetro que alinhe três pontos, monta-se o determinante, iguala-se a zero e resolve-se a equação resultante.

A área do triângulo de vértices $A$, $B$ e $C$ é $S = \frac{|D|}{2}$, onde $D$ é o determinante acima. O módulo corrige o sinal, que depende da ordem dos vértices. Para $A = (0, 0)$, $B = (4, 0)$ e $C = (0, 3)$, o determinante vale $12$ e a área é $6$, conferindo com base vezes altura sobre dois. A fórmula dispensa conhecer base e altura, bastando as coordenadas.

A mediatriz de um segmento $AB$ é o conjunto dos pontos equidistantes de $A$ e de $B$. Igualando os quadrados das distâncias, os termos quadráticos se cancelam e sobra uma equação linear: é uma reta perpendicular a $AB$ passando pelo ponto médio. Para $A = (0, 0)$ e $B = (4, 0)$, a mediatriz é a reta vertical $x = 2$, como a intuição manda.

O circuncentro de um triângulo, centro da circunferência que passa pelos três vértices, é o encontro das mediatrizes: o ponto equidistante dos três vértices. Em coordenadas, ele se acha igualando distâncias ao quadrado a dois pares de vértices e resolvendo o sistema linear resultante. Para o triângulo retângulo, o circuncentro é o ponto médio da hipotenusa, fato que as coordenadas confirmam em uma linha.

## 3. Aprofundamento Técnico e Mecanismos

O problema do caminho mínimo com reflexão usa simetria: para ir de $A$ até um ponto da reta $r$ e depois a $B$, minimizando o total, reflete-se $B$ em relação a $r$ obtendo $B'$, e o ponto ótimo é a interseção de $AB'$ com $r$. É o princípio do espelho e da bola de bilhar: ângulo de incidência igual ao de reflexão. Em coordenadas, com $r$ sendo o eixo $x$, a reflexão troca o sinal da ordenada e o problema vira uma distância comum.

Lugares geométricos clássicos nascem de condições de distância: equidistância a dois pontos dá a mediatriz; distância fixa a um ponto dá a circunferência; razão constante de distâncias a dois pontos, diferente de um, dá outra circunferência, a de Apolônio. Reconhecer a condição por trás da equação, e vice-versa, é a leitura avançada que as questões de lugar geométrico cobram.

A área por determinante também se estende a polígonos: somando os determinantes dos triângulos formados com a origem, com sinal, obtém-se o dobro da área de qualquer polígono simples, método conhecido como fórmula do cadarço, ou shoelace. É o algoritmo usado por programas de desenho e de geoprocessamento para medir áreas de terrenos a partir das coordenadas dos vértices.

Por fim, condições de alinhamento com parâmetro geram discussões: dados $A = (1, 2)$, $B = (3, 6)$ e $C = (k, 10)$, o determinante zero fornece $k = 5$, pois os pontos estão sobre a reta $y = 2x$. Se o parâmetro aparecer ao quadrado, pode haver dois valores alinhando os pontos, ou nenhum, conforme o discriminante. O determinante transforma a pergunta geométrica em equação algébrica completa, com discussão incluída.

A condição de quatro pontos formarem um paralelogramo também se lê nas coordenadas: as diagonais têm o mesmo ponto médio. Assim, dados três vértices $A$, $B$ e $C$ de um paralelogramo, o quarto vértice se obtém igualando os pontos médios das diagonais, o que gera uma equação vetorial simples, $D = A + C - B$ conforme a ordem dos vértices. É um uso elegante do ponto médio como condição geométrica, frequente em questões de completar figuras.

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM e em vestibulares, alinhamento e área por coordenadas aparecem em terrenos, malhas e mapas: verificar se três marcos estão em linha reta, calcular a área de um lote triangular dado pelos vértices, achar o ponto de instalação equidistante de duas referências. O determinante é a ferramenta padrão e a conta é mecânica depois de montada a matriz.

As pegadinhas: esquecer o módulo na área e entregar valor negativo; esquecer de dividir por dois; montar o determinante com as coordenadas trocadas de linha; e concluir alinhamento com determinante pequeno mas não nulo, por arredondamento. Outra armadilha é usar a fórmula da área para quadrilátero direto, sem dividi-lo em triângulos ou usar o cadarço com os vértices em ordem.

Também é comum o parâmetro escondido: um dos pontos tem coordenada desconhecida e a condição é alinhamento, área dada ou equidistância. Cada condição vira uma equação no parâmetro, e a área dada gera duas possibilidades, uma para cada lado da reta dos outros dois pontos, por causa do módulo.

Áreas com sinal também decidem orientação: o sinal do determinante indica se os vértices estão em ordem horária ou anti-horária, informação usada em computação gráfica para saber de que lado de uma reta um ponto se encontra. O teste do lado é o mesmo determinante do alinhamento: positivo de um lado, negativo do outro, zero sobre a reta. Quem domina esse sinal resolve, com uma conta, problemas de posição relativa que o desenho tornaria trabalhosos.

## 5. Exemplo Resolvido Passo a Passo

Verifique se $A = (1, 1)$, $B = (3, 4)$ e $C = (5, 7)$ estão alinhados; calcule a área do triângulo de vértices $A = (0, 0)$, $B = (6, 0)$ e $C = (2, 4)$; e ache a mediatriz de $A = (0, 0)$ e $B = (4, 2)$.

Passo um: o determinante de $A$, $B$ e $C$ do primeiro item, pela regra de Sarrus, tem somas principais $4 + 5 + 21 = 30$ e somas secundárias $20 + 7 + 3 = 30$; a diferença é zero, logo os três pontos estão alinhados. A conferência geométrica confirma: de $A$ para $B$ anda-se $2$ e sobe-se $3$, e de $B$ para $C$ repete-se exatamente o mesmo deslocamento, sinal de colinearidade.

Passo dois: para o triângulo de vértices $(0, 0)$, $(6, 0)$ e $(2, 4)$, o determinante vale $0 \cdot 0 \cdot 1 + 0 \cdot 2 \cdot 1 + 6 \cdot 4 \cdot 1 - (0 \cdot 2 \cdot 1 + 0 \cdot 6 \cdot 1 + 0 \cdot 4 \cdot 1) = 24$, e a área é $\frac{24}{2} = 12$, conferindo com base $6$ e altura $4$. Para a mediatriz de $(0, 0)$ e $(4, 2)$, igualar $x^2 + y^2 = (x - 4)^2 + (y - 2)^2$ e simplificar dá $8x + 4y = 20$, ou $2x + y = 5$, reta que passa pelo ponto médio $(2, 1)$, como deve ser.

## Pontos-chave

- Determinante zero entre três pontos significa alinhamento; metade do módulo é a área do triângulo.
- Área por coordenadas dispensa base e altura: $S = \frac{|D|}{2}$, com módulo e divisão por dois.
- Mediatriz é o lugar dos pontos equidistantes: igualar distâncias ao quadrado gera uma reta.
- Circuncentro é o encontro das mediatrizes, equidistante dos três vértices.
- Caminho mínimo com reflexão: reflita um extremo na reta e ligue em linha reta.

## Fontes

- IEZZI, Gelson. Fundamentos de Matemática Elementar, volume 3: Trigonometria. São Paulo: Atual.
- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
