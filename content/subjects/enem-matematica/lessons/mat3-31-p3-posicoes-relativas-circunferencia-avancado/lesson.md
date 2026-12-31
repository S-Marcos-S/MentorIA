# 31.3 - Posições Relativas à Circunferência (Avançado)

## 1. Intuição e Cenário Real

Duas praças circulares podem estar separadas, encostar uma na outra por fora, cruzar-se como um diagrama de Venn, uma dentro da outra encostando por dentro, ou uma inteiramente contida na outra sem tocar. Essas cinco posições esgotam a relação entre duas circunferências, e todas são decididas comparando a distância entre os centros com a soma e com a diferença dos raios.

É a mesma lógica de comparação de distâncias que usamos para ponto e reta, agora com dois raios em jogo. Alcances de duas antenas que se sobrepõem, engrenagens que se tocam, rodas e polias ligadas por correias tangentes comuns: tudo isso é posição relativa entre circunferências traduzida para uma desigualdade entre três números, a distância entre centros e os dois raios.

![Diagrama de posições relativas à circunferência com os elementos principais da aula](images/posicoes-relativas-circunferencia-avancado.svg)

Nesta parte final do tema, classificamos as duas circunferências, encontramos seus pontos comuns pelo eixo radical obtido subtraindo as equações, tratamos das tangentes comuns e fechamos com a potência de ponto na forma analítica, que unifica posição, cordas, secantes e tangentes numa única expressão algébrica com sinal.

## 2. Fundamentos Básicos

Sejam $d$ a distância entre os centros e $R$ e $r$ os raios, com $R \ge r$. Se $d > R + r$, as circunferências são externas, separadas e sem ponto comum. Se $d = R + r$, são tangentes externamente, tocando-se num único ponto sobre a reta dos centros. Se $|R - r| < d < R + r$, são secantes, cruzando-se em dois pontos simétricos em relação à reta dos centros.

Se $d = |R - r|$ e os raios são diferentes, são tangentes internamente: a menor está dentro da maior, tocando-a por dentro num único ponto. Se $d < |R - r|$, a menor está inteiramente contida na maior, sem tocar, posição chamada interna. O caso particular $d = 0$ é o das concêntricas, mesmo centro e raios diferentes, já estudado como anéis um dentro do outro.

O número de pontos comuns resume a classificação: zero nas externas e nas internas, um nas tangências externa e interna, dois nas secantes. Como no caso da reta, não há três pontos comuns entre duas circunferências distintas, pois subtrair as equações elimina os termos quadráticos e deixa uma reta, que encontra cada curva em no máximo dois pontos.

Essa reta obtida pela subtração das equações gerais é o eixo radical das duas circunferências: o lugar dos pontos com igual potência em relação a ambas. Quando as curvas são secantes, o eixo radical é a reta que passa pelos dois pontos de interseção, a corda comum. Quando são tangentes, é a tangente comum no ponto de contato das duas curvas.

[[interactive:int-1]]

## 3. Aprofundamento Técnico e Mecanismos

Para achar os pontos de interseção de duas circunferências secantes, subtraímos as equações gerais para obter o eixo radical e resolvemos o sistema dessa reta com uma das curvas, recaindo no problema reta-circunferência já estudado. Tentar resolver o sistema das duas quadráticas diretamente é o caminho longo; a subtração é o atalho que lineariza o problema numa única operação algébrica.

A potência de um ponto $P$ em relação a uma circunferência de centro $C$ e raio $r$ é $PC^2 - r^2$, que na forma geral é exatamente o valor da substituição de $P$ na equação. Potência negativa indica ponto interior, zero indica ponto sobre a curva e positiva indica exterior. Para ponto exterior, a potência é o quadrado do comprimento do segmento tangente traçado de $P$.

A potência unifica as relações métricas: por um ponto interior, o produto dos segmentos de qualquer corda por ele é constante em módulo; por um ponto exterior, o produto dos segmentos de uma secante iguala o quadrado da tangente. Na forma analítica, tudo isso é a mesma expressão $PC^2 - r^2$ lida com sinal, sem precisar decorar cada relação geométrica separadamente para aplicar.

As tangentes comuns a duas circunferências externas são quatro: duas externas, que não cruzam o segmento dos centros, e duas internas, que cruzam entre elas. Conforme as curvas se aproximam e se cruzam, o número de tangentes comuns cai: três na tangência externa, duas nas secantes, uma na tangência interna e nenhuma quando uma está dentro da outra sem tocar.

Engrenagens e polias ilustram as tangências: duas rodas que se tocam por fora são tangentes externamente e giram em sentidos opostos; uma correia aberta usa tangentes externas comuns e mantém o sentido de giro, enquanto a correia cruzada usa as internas e inverte o sentido. A classificação algébrica pela distância entre centros decide qual montagem é geometricamente possível.

[[interactive:int-2]]

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM, duas circunferências aparecem em alcances de antenas que se sobrepõem, praças e rotatórias vizinhas, engrenagens e regiões de cobertura que se intersectam. A questão costuma dar centros e raios e pedir a posição relativa ou se há sobreposição. Calcular a distância entre centros e compará-la com a soma e com a diferença dos raios resolve a classificação.

As pegadinhas: comparar a distância só com a soma dos raios e esquecer a diferença, concluindo secantes quando uma curva está dentro da outra; usar o módulo errado na diferença, sem tomar o valor absoluto; e confundir tangência interna com externa, que têm distâncias bem diferentes, soma num caso e diferença no outro. Cada comparação esquecida gera uma classificação errada plausível.

Outra armadilha é resolver o sistema das duas circunferências sem subtrair as equações, enfrentando quadráticas simultâneas que quase nunca se resolvem à mão em tempo de prova. O eixo radical transforma o problema em reta e circunferência, e reconhecer esse atalho é exatamente o que a questão está testando quando pede os pontos de interseção das curvas.

Em problemas de cobertura, sobreposição de alcances significa circunferências secantes ou uma dentro da outra, e a região comum é a interseção dos discos. A classificação pela distância diz se há região comum e de que tipo, antes de qualquer conta de área. Ler a pergunta como posição relativa, e não como área imediata, organiza a resolução.

Vale notar que a classificação também decide a existência de região comum entre os discos: há sobreposição quando as curvas são secantes ou uma está dentro da outra, e a fronteira da região comum é formada por arcos das duas circunferências. Em problemas de cobertura conjunta, essa leitura qualitativa vem antes de qualquer cálculo de área, e muitas vezes a questão só pede se a sobreposição existe, dispensando a conta completa da região.

Quando uma circunferência está dentro da outra sem tocar, ainda assim o eixo radical existe como reta dos pontos de igual potência, embora não toque nenhuma das curvas. Ele continua útil para construir tangentes comuns em outros problemas e para decidir de que lado um ponto tem maior potência em relação a cada curva, mostrando que a ferramenta algébrica sobrevive mesmo quando a interseção geométrica desaparece por completo do desenho.

## 5. Exemplo Resolvido Passo a Passo

Classifique as circunferências de centros $C_1 = (0, 0)$ e $C_2 = (6, 0)$, com raios $R = 5$ e $r = 3$, e encontre seus pontos de interseção. Passo um: a distância entre centros é $d = 6$. A soma dos raios é $8$ e a diferença é $2$; como $2 < 6 < 8$, as circunferências são secantes, cruzando-se em dois pontos simétricos em relação ao eixo $x$, que é a reta dos centros.

Passo dois: as equações são $x^2 + y^2 = 25$ e $(x - 6)^2 + y^2 = 9$, ou seja, $x^2 + y^2 - 12x + 27 = 0$ na forma geral. Subtraindo a segunda da primeira, os termos quadráticos se cancelam e resta $12x - 27 = 25$, isto é, $x = \dfrac{52}{12} = \dfrac{13}{3}$, a reta vertical que é o eixo radical e contém a corda comum das duas curvas.

Passo três: substituindo $x = \dfrac{13}{3}$ na primeira equação, $\dfrac{169}{9} + y^2 = 25$, donde $y^2 = \dfrac{56}{9}$ e $y = \pm\dfrac{2\sqrt{14}}{3}$. Os pontos de interseção são $\left(\dfrac{13}{3}, \dfrac{2\sqrt{14}}{3}\right)$ e $\left(\dfrac{13}{3}, -\dfrac{2\sqrt{14}}{3}\right)$, simétricos em relação ao eixo dos centros, como a classificação de secantes já anunciava.

[[interactive:int-3]]

## Pontos-chave

- Externas: $d > R + r$; tangentes externas: $d = R + r$; secantes: $|R - r| < d < R + r$.
- Tangentes internas: $d = |R - r|$; uma dentro da outra: $d < |R - r|$; concêntricas: $d = 0$.
- Eixo radical é a reta obtida subtraindo as equações gerais das duas circunferências.
- Interseções: sistema do eixo radical com uma das curvas, problema de reta e circunferência.
- Potência de ponto: $PC^2 - r^2$; sinal negativo dentro, zero sobre, positivo fora.

## Fontes

- IEZZI, Gelson. Fundamentos de Matemática Elementar, volume 7: Geometria Analítica. São Paulo: Atual.
- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- LIMA, Elon Lages. Coordenadas no Plano. Rio de Janeiro: Sociedade Brasileira de Matemática.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
