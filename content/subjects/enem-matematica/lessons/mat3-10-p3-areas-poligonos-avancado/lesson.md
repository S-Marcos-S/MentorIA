# 10.3 - Áreas de Polígonos (Avançado)

## 1. Intuição e Cenário Real

A maioria das figuras reais não é um polígono com nome e fórmula pronta: é uma planta em forma de L, um terreno de cinco lados, uma parede com janela, um jardim com caminho no meio. A área dessas figuras se obtém por **decomposição**: cortar a figura em peças conhecidas, somar as áreas, ou completar a figura até um retângulo e subtrair o que sobra. É a habilidade central desta parte, e a que o ENEM mais cobra em geometria plana.

Dois princípios governam o trabalho. O primeiro é a aditividade: se uma figura é reunião de peças sem sobreposição, sua área é a soma das áreas das peças, e áreas sombreadas se tratam somando o que está pintado ou subtraindo o que não está do todo. O segundo é o efeito quadrático da escala: multiplicar os comprimentos por um fator $k$ multiplica a área por $k^2$, fato que explica plantas, ampliações de foto e a razão entre áreas de figuras semelhantes.

![Polígono irregular decomposto em triângulos e retângulos para o cálculo da área total](images/areas-poligonos.svg)

Nesta parte, treinamos decomposição e complementação, áreas sombreadas, razão de semelhança ao quadrado, a fórmula de Herão para triângulos de lados conhecidos e problemas de custo por metro quadrado, em que a área vira dinheiro e o arredondamento de caixas e latas faz parte da resposta.

## 2. Fundamentos Básicos

Decompor é escolher cortes que gerem peças com fórmula conhecida e medidas disponíveis. Uma planta em L se corta em dois retângulos; um terreno pentagonal se divide, a partir de um vértice, em três triângulos; um polígono qualquer se triangula a partir de um vértice em $n - 2$ triângulos, se tiver $n$ lados. Complementar é o gesto inverso: envolver a figura num retângulo conhecido e subtrair os triângulos e retângulos que sobram nos cantos. Muitas vezes a complementação é mais curta, porque o retângulo envolvente tem medidas óbvias.

Nas áreas sombreadas, a pergunta é sempre a mesma: é mais fácil somar o pintado ou subtrair o não pintado do todo? Se a parte branca é um círculo, um triângulo ou um retângulo simples, subtrair costuma vencer. Se a parte pintada é formada por poucas peças conhecidas, somar vence. Decidir antes de calcular evita contas longas e o erro de contar regiões duas vezes.

Se duas figuras são semelhantes com razão de semelhança $k$ entre os comprimentos correspondentes, a razão entre as áreas é $k^2$. A razão é simples: base e altura são ambas multiplicadas por $k$, e o produto carrega $k$ duas vezes. Dobrar os lados quadruplica a área; triplicar, multiplica por nove; reduzir à metade, divide a área por quatro. Em plantas e mapas, o mesmo princípio vale: escala de $1$ para $100$ significa áreas na razão de $1$ para $10000$.

Quando só conhecemos os três lados de um triângulo, sem altura nem ângulo, a **fórmula de Herão** entrega a área: com semiperímetro $p = \dfrac{a + b + c}{2}$, vale $S = \sqrt{p(p-a)(p-b)(p-c)}$. Ela é especialmente limpa quando os lados formam ternos conhecidos, como $3$, $4$, $5$, de área $6$, ou $5$, $6$, $7$, de semiperímetro $9$ e área $\sqrt{9 \cdot 4 \cdot 3 \cdot 2} = 6\sqrt{6}$. Antes de aplicar, confira a desigualdade triangular: se um lado supera a soma dos outros dois, não há triângulo e a fórmula denuncia com radicando negativo.

## 3. Aprofundamento Técnico e Mecanismos

Um terreno irregular medido por uma diagonal interna ilustra a decomposição completa: a diagonal divide o quadrilátero em dois triângulos, e se conhecemos as distâncias perpendiculares dos outros dois vértices à diagonal, a área total é metade do produto da diagonal pela soma dessas distâncias. É o método clássico dos agrimensores, e aparece no ENEM com terrenos de quatro lados medidos por uma diagonal e duas alturas.

Nos problemas de custo, a área é apenas a primeira etapa: multiplica-se pelo preço do metro quadrado, soma-se a mão de obra, desconta-se o que não será revestido e, quando o material vem em caixas ou latas, arredonda-se a quantidade para cima, pois não se compra fração de caixa. A perda por recorte, frequentemente de dez por cento, também entra quando o enunciado a menciona. Ler se o arredondamento é pedido e se a perda está incluída é parte da questão, não detalhe.

A razão de áreas também resolve comparações sem calcular área nenhuma: se um triângulo é cortado por uma reta paralela à base no ponto médio dos lados, o triângulo menor do topo é semelhante ao original com razão um meio, logo tem um quarto da área, e o trapézio de baixo fica com três quartos. Cortes em frações da altura geram razões quadráticas correspondentes, e questões de área sombreada entre paralelas vivem desse fato.

Por fim, a decomposição em coordenadas, conhecida como fórmula do cadarço, calcula a área de qualquer polígono cujos vértices são conhecidos no plano, somando produtos cruzados das coordenadas. Ela não é necessária para o ENEM, mas explica por que programas de desenho e de topografia calculam áreas de terrenos irregulares instantaneamente: no fundo, é a triangulação automatizada. Para a prova, o desenho com cortes bem escolhidos continua sendo o caminho.

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM cobra área composta em plantas de casas, terrenos, jardins com caminhos, paredes com aberturas e embalagens planificadas. A figura costuma vir desenhada com algumas medidas, e as que faltam precisam ser deduzidas por diferença de segmentos alinhados, antes de qualquer fórmula. Quem começa a multiplicar sem completar as medidas do desenho erra por falta de um lado, não por falta de fórmula.

As pegadinhas são: esquecer de subtrair portas, janelas e caminhos; contar duas vezes a região de sobreposição de peças; aplicar razão de semelhança simples onde a área pede o quadrado; arredondar caixas para baixo e deixar o piso faltando; e usar Herão com o perímetro no lugar do semiperímetro. Outra é tratar a área sombreada somando peças que se sobrepõem parcialmente, em vez de subtrair o branco do todo.

Também aparece a comparação de custo entre formatos, como pizza, piso ou terreno, em que o preço cresce com a área e não com o lado: dobrar o lado de um piso quadrado quadruplica a área e, em geral, mais que dobra o preço justo. Quem compara pelo lado conclui errado; quem compara pela área acerta a melhor compra, tema recorrente nas questões de consumo do ENEM.

## 5. Exemplo Resolvido Passo a Passo

Uma planta em forma de L é formada por um retângulo de $10$ m por $6$ m do qual foi retirado, de um canto, um retângulo de $4$ m por $2$ m. Qual é a área da planta? Se o piso custa $50$ reais por metro quadrado e vem em caixas que cobrem $4$ metros quadrados cada, quantas caixas são necessárias, sem considerar perdas?

Passo um: pela complementação, a área é a do retângulo completo menos a do canto retirado: $10 \cdot 6 - 4 \cdot 2 = 60 - 8 = 52$ metros quadrados. A mesma resposta sairia decompondo o L em dois retângulos e somando, mas a subtração é mais curta porque as medidas do retângulo envolvente já estão dadas.

Passo dois: o custo do piso, se fosse vendido por metro, seria $52 \cdot 50 = 2600$ reais. Como ele vem em caixas de $4$ metros quadrados, o número de caixas é $52$ dividido por $4$, exatamente $13$ caixas. Se a divisão não fosse exata, arredondaríamos para cima, pois caixa fracionada não se compra e piso faltando não se improvisa.

## Pontos-chave

- Decompor em peças conhecidas e somar, ou completar até um retângulo e subtrair: escolha o caminho mais curto.
- Área sombreada: some o pintado ou subtraia o não pintado do todo, o que gerar peças mais simples.
- Semelhança com razão $k$ nos comprimentos implica razão $k^2$ nas áreas; escala entra ao quadrado.
- Herão: $S = \sqrt{p(p-a)(p-b)(p-c)}$, com $p$ o semiperímetro, para triângulo de lados conhecidos.
- Custo por área: calcule a área, multiplique pelo preço e arredonde caixas e latas sempre para cima.

## Fontes

- DOLCE, Osvaldo; POMPEO, José Nicolau. Fundamentos de Matemática Elementar, volume 9: Geometria Plana. São Paulo: Atual.
- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- LIMA, Elon Lages; CARVALHO, Paulo Cezar Pinto; WAGNER, Eduardo; MORGADO, Augusto César. A Matemática do Ensino Médio, volume 2. Rio de Janeiro: SBM.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
