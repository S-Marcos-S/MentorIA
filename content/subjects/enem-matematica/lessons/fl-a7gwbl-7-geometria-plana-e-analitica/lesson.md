# 11 - Geometria Plana e Analítica

## 1. Intuição e Cenário Real

Geometria é a matemática do espaço que ocupamos. Ela decide quantos metros de cerca cercam um terreno, quantos metros quadrados de piso cobrem uma sala, qual é o caminho mais curto entre dois pontos de um mapa e onde uma antena alcança sinal dentro de um raio determinado. No cotidiano, quase toda decisão de medida mistura duas perguntas diferentes: quanto mede o contorno de uma figura e quanto mede a superfície dentro dela. Confundir essas perguntas é o erro mais comum e também o mais cobrado em prova.

A geometria plana estuda figuras de duas dimensões, como triângulos, quadriláteros e círculos, usando ângulos, comprimentos e áreas. A geometria analítica faz o caminho complementar: coloca essas figuras sobre um plano cartesiano, com coordenadas, e traduz formas em equações.

## 2. Fundamentos Básicos

Um **ângulo** mede a abertura entre duas semirretas de mesma origem. Ele é **agudo** quando mede menos de 90°, **reto** quando mede exatamente 90°, **obtuso** quando está entre 90° e 180° e **raso** quando mede 180°. Ângulos **complementares** somam 90° e ângulos **suplementares** somam 180°. Dois ângulos **opostos pelo vértice**, formados pelo cruzamento de duas retas, têm a mesma medida. Quando duas retas **paralelas** são cortadas por uma **transversal**, surgem pares de ângulos correspondentes iguais, alternos internos iguais e colaterais internos suplementares. Em qualquer triângulo, a soma dos ângulos internos é sempre 180°, fato que permite encontrar um ângulo desconhecido a partir dos outros dois.

O **perímetro** é a soma dos comprimentos dos lados, medido em unidades de comprimento, como metros. A **área** mede a superfície, em unidades quadradas, como metros quadrados. As áreas fundamentais são: retângulo, base × altura; quadrado de lado L, L²; paralelogramo, base × altura, em que a altura é perpendicular à base e não o lado inclinado; triângulo, base × altura ÷ 2; trapézio, (base maior + base menor) × altura ÷ 2; losango, diagonal maior × diagonal menor ÷ 2; e círculo de raio r, πr².

O **teorema de Pitágoras** vale apenas para triângulos retângulos: o quadrado da hipotenusa é igual à soma dos quadrados dos catetos, ou seja, a² = b² + c². Reconhecer **ternas pitagóricas** economiza tempo: 3, 4 e 5; 5, 12 e 13; 6, 8 e 10; 8, 15 e 17; e 9, 12 e 15 aparecem o tempo todo, inclusive multiplicadas por uma constante. Dois triângulos são **semelhantes** quando têm ângulos iguais e lados proporcionais; a razão entre lados correspondentes é a **escala** k. Se os comprimentos multiplicam por k, os perímetros multiplicam por k, mas as áreas multiplicam por k². Dobrar os lados de um terreno quadruplica sua área, nunca apenas dobra.

Para um polígono convexo de n lados, a soma dos ângulos internos é (n − 2) × 180°. Um quadrilátero soma 360°, um pentágono 540° e um hexágono 720°. A fórmula de **Heron** calcula a área de um triângulo conhecendo apenas os três lados a, b e c: primeiro o semiperímetro s = (a + b + c) ÷ 2, depois a área é a raiz quadrada de s × (s − a) × (s − b) × (s − c).

É essencial separar **circunferência**, que é apenas a curva, o contorno, de **círculo**, que é a região interna junto com o contorno. O **raio** r liga o centro a qualquer ponto da circunferência; o **diâmetro** vale 2r e é a maior corda. O comprimento da circunferência é 2πr e a área do círculo é πr². Um **ângulo inscrito**, com vértice sobre a circunferência, mede metade do ângulo central correspondente. Uma reta **tangente** toca a circunferência em um único ponto e é perpendicular ao raio nesse ponto. O **setor circular** é a fatia delimitada por dois raios e um arco; sua área é proporcional ao ângulo central: para um ângulo θ em graus, a área vale (θ ÷ 360°) × πr².

## 3. Aprofundamento Técnico e Mecanismos

Na geometria analítica, cada **ponto** do plano é um par ordenado (x, y). A **distância** entre dois pontos A(x₁, y₁) e B(x₂, y₂) vem de Pitágoras aplicado às diferenças de coordenadas: d = √[(x₂ − x₁)² + (y₂ − y₁)²]. O **ponto médio** do segmento AB é a média das coordenadas: ((x₁ + x₂) ÷ 2, (y₁ + y₂) ÷ 2).

![Plano cartesiano com reta e circunferência](images/plano-cartesiano-reta-circunferencia.webp)

Uma **reta** pode ser escrita na forma reduzida y = mx + n, em que m é o **coeficiente angular**, que mede a inclinação, e n é o coeficiente linear, o ponto em que a reta cruza o eixo y. O coeficiente angular entre dois pontos é m = (y₂ − y₁) ÷ (x₂ − x₁). A forma geral é ax + by + c = 0, útil para distâncias e para retas verticais, que não têm coeficiente angular definido. Duas retas são **paralelas** quando têm o mesmo coeficiente angular e coeficientes lineares diferentes. São **perpendiculares** quando o produto dos coeficientes angulares é igual a −1, isto é, um é o inverso do outro com sinal trocado: se uma tem m = 2, a perpendicular tem m = −1/2.

A **distância de um ponto a uma reta** mede o menor caminho entre eles, sempre na direção perpendicular. Para o ponto P(x₀, y₀) e a reta ax + by + c = 0, a distância é |a·x₀ + b·y₀ + c| ÷ √(a² + b²).

A **equação reduzida da circunferência** de centro C(a, b) e raio r é (x − a)² + (y − b)² = r². Ela nasce diretamente da definição: todo ponto (x, y) da circunferência dista exatamente r do centro. Repare nos sinais: centro (2, −3) gera (x − 2)² + (y + 3)², porque y − (−3) = y + 3. Expandindo os quadrados, chega-se à **equação geral** x² + y² − 2ax − 2by + (a² + b² − r²) = 0. Para fazer o caminho inverso, **completar quadrados**: agrupam-se os termos em x e em y e soma-se o quadrado da metade do coeficiente de cada variável. Por exemplo, x² + y² − 6x + 4y − 12 = 0 vira (x − 3)² + (y + 2)² = 25, revelando centro (3, −2) e raio 5.

Essas ferramentas se combinam. Para saber se uma reta é tangente, secante ou externa a uma circunferência, compara-se a distância do centro à reta com o raio: igual ao raio, tangente; menor, secante, cortando em dois pontos; maior, externa, sem tocar. Para achar o centro de uma circunferência que tem um segmento como diâmetro, usa-se o ponto médio, e o raio é metade da distância entre as extremidades.

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM raramente pede a fórmula isolada; ele a esconde em contextos de terrenos, plantas de casas, mapas, embalagens, pistas de corrida, rodas, antenas e telas. A primeira leitura deve identificar o que está sendo pedido: contorno, superfície, distância ou ângulo. Cercar, contornar e dar uma volta indicam perímetro ou comprimento de circunferência; cobrir, pintar, plantar e revestir indicam área. Trocar raio por diâmetro dobra ou reduz o resultado pela metade e é o distrator mais fiel da prova, assim como esquecer a divisão por dois em triângulos, trapézios e losangos.

Outras armadilhas recorrentes: usar o lado inclinado do paralelogramo como altura; aplicar Pitágoras em triângulo que não é retângulo; somar áreas de figuras sobrepostas sem subtrair a interseção; em semelhança, multiplicar a área pela escala k em vez de k²; ler o centro da circunferência com o sinal trocado; e esquecer de extrair a raiz quadrada do raio, confundindo r² com r. Em questões com π, verifique se o enunciado manda adotar π = 3 ou 3,14 e só substitua no fim, para não acumular erro de arredondamento.

## 5. Exemplo Resolvido Passo a Passo

Um terreno retangular mede 30 metros de frente por 40 metros de fundo. O proprietário quer cercar todo o contorno com tela, reservar um círculo de raio 5 metros para um jardim e traçar uma diagonal de acesso do canto inferior esquerdo ao canto superior direito. Adote π = 3,14.

Primeiro, o perímetro do terreno é 2 × (30 + 40) = 2 × 70 = 140 metros de tela. Segundo, a área total é 30 × 40 = 1.200 metros quadrados. Terceiro, a diagonal é a hipotenusa do triângulo retângulo de catetos 30 e 40: d² = 30² + 40² = 900 + 1.600 = 2.500, logo d = 50 metros, o que confirma a terna 3, 4 e 5 multiplicada por dez. Quarto, a área do jardim circular é πr² = 3,14 × 25 = 78,5 metros quadrados, e seu contorno mede 2πr = 2 × 3,14 × 5 = 31,4 metros.

Agora a leitura analítica: colocando o canto inferior esquerdo na origem, os cantos são (0, 0), (30, 0), (30, 40) e (0, 40). O centro do terreno, ponto médio da diagonal, é ((0 + 30) ÷ 2, (0 + 40) ÷ 2) = (15, 20). A reta da diagonal passa pela origem com coeficiente angular m = 40 ÷ 30 = 4/3, ou seja, y = (4/3)x. Uma reta perpendicular a ela teria coeficiente −3/4, pois (4/3) × (−3/4) = −1. Se o jardim estiver centrado no centro do terreno, sua circunferência é (x − 15)² + (y − 20)² = 25.

## Pontos-chave

- Perímetro mede contorno, área mede superfície; raio e diâmetro diferem pelo fator dois, e áreas de figuras semelhantes escalam com k².
- Ângulos: triângulo soma 180°, opostos pelo vértice são iguais, paralelas cortadas por transversal geram pares iguais ou suplementares e ângulo inscrito é metade do central.
- Pitágoras só vale no triângulo retângulo; ternas como 3, 4 e 5 e 5, 12 e 13 aceleram a resolução.
- Reta y = mx + n: paralelas têm o mesmo m e perpendiculares têm produto dos coeficientes igual a −1.
- Circunferência (x − a)² + (y − b)² = r² tem centro (a, b) com sinal trocado na leitura; completar quadrados converte a forma geral na reduzida.

## Fontes

- Brasil. Ministério da Educação. Base Nacional Comum Curricular (BNCC), área de Matemática e suas Tecnologias.
- Instituto Nacional de Estudos e Pesquisas Educacionais Anísio Teixeira (INEP). Matriz de Referência do ENEM, Matemática e suas Tecnologias.
- Dante, Luiz Roberto. Matemática: Contexto e Aplicações. Editora Ática.
- Iezzi, Gelson; Dolce, Osvaldo; Degenszajn, David; Périgo, Roberto; Almeida, Nilze de. Fundamentos de Matemática Elementar. Editora Atual.
