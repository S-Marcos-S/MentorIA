# 10 - Geometria

## 1. Intuição e Cenário Real

Geometria aparece ao revestir um piso sem vãos, cercar um terreno com tela limitada, estimar a sombra de um poste ou medir a distância entre dois pontos separados por um lago. O problema é sempre o mesmo: reconhecer a figura escondida na situação e escolher a relação que liga as medidas conhecidas à procurada. Quem enxerga a figura resolve com poucas contas.

Pense num viveiro retangular cercado com 100 metros lineares de tela nas quatro laterais. Chamando os lados de x e de y, o perímetro impõe 2x + 2y = 100, ou seja, x + y = 50. Essa igualdade simples já elimina alternativas absurdas, como x = 99 e y = 1, que exigiriam 200 metros de tela. É esse o espírito da geometria no ENEM: a figura manda, a álgebra apenas executa. Antes de calcular, desenhe, marque os dados na figura e pergunte o que cada segmento representa: é lado inteiro, metade, parte externa ou segmento completo de ponta a ponta?

Três famílias se conectam: os **polígonos** (ângulos, diagonais, apótema), os **triângulos** (semelhança, pontos notáveis, lei dos cossenos) e a **circunferência** (ângulos inscritos, secantes, setores), costurados pelas **áreas**.

## 2. Fundamentos Básicos

Um **polígono convexo** de n lados pode ser dividido, a partir de um vértice, em n − 2 triângulos. Por isso a soma dos **ângulos internos** vale (n − 2) × 180°. Num hexágono, são 4 triângulos e a soma é 720°; num octógono, 6 triângulos e 1 080°. Já a soma dos **ângulos externos**, tomados um por vértice sempre no mesmo sentido, é sempre 360°, qualquer que seja o número de lados: ao percorrer o contorno, você gira uma volta completa. Num polígono **regular**, todos os lados e ângulos são iguais, então cada ângulo externo mede 360° dividido por n, e cada ângulo interno é o suplemento dele, isto é, os dois somam 180°.

A **diagonal** liga vértices não vizinhos: de cada vértice saem n − 3, e o total é D = n × (n − 3) / 2. O **apótema** é a distância do centro de um polígono regular ao ponto médio de cada lado, sempre perpendicular a ele; no triângulo equilátero, coincide com o raio da circunferência inscrita. O hexágono regular se decompõe em seis triângulos equiláteros, com lado igual ao raio circunscrito. Triângulos equiláteros, quadrados e hexágonos regulares revestem o piso sem vãos, pois 60°, 90° e 120° dividem 360°; o pentágono regular, com 108°, deixa espaços.

Nos triângulos, três ideias sustentam tudo: a **semelhança** (ângulos correspondentes iguais e lados proporcionais, com uma mesma **razão de semelhança** k); o **ângulo externo**, igual à soma dos dois internos não adjacentes; e a ordem, pois o maior lado fica oposto ao maior ângulo. Os **pontos notáveis**: o **baricentro**, encontro das **medianas**, divide cada mediana em 2 para 1, com a parte maior junto ao vértice; o **circuncentro**, encontro das **mediatrizes**, é o centro da circunferência circunscrita e pode ficar dentro, sobre um lado ou fora do triângulo; o **incentro**, encontro das bissetrizes, é o centro da inscrita.

Na circunferência, o **ângulo central** tem vértice no centro e mede o mesmo que o arco correspondente. O **ângulo inscrito**, com vértice sobre a circunferência, mede metade do arco que ele enxerga. Ângulos inscritos que enxergam o mesmo arco são iguais, e um quadrilátero é **inscritível** quando seus ângulos opostos são suplementares, somando 180°.

## 3. Aprofundamento Técnico e Mecanismos

![Diagrama de polígono, triângulo e circunferência](images/geometria-poligono-triangulo-circunferencia.webp)

Áreas na ponta da língua: triângulo, base × altura / 2 (escreva a divisão por 2); equilátero de lado L, L² × √3 / 4; dois lados e o ângulo entre eles, metade do produto pelo seno do ângulo; trapézio, base média × altura; losango, diagonal maior × diagonal menor / 2; quadrado de lado L, área L² e diagonal L × √2; círculo de raio r, área πr² e comprimento 2πr. Com o **semiperímetro** p vale área = p × r apenas para r da circunferência **inscrita**. Num polígono regular, a área é semiperímetro × apótema.

Se os lados crescem na razão k, os perímetros crescem na razão k, mas as **áreas crescem na razão k²**: dobrar os lados quadruplica a área. Triângulos opostos pelo vértice com bases paralelas são semelhantes, respeitando a correspondência dos vértices, e sombras no mesmo horário também, pois os raios do Sol são paralelos.

No triângulo retângulo valem Pitágoras e as **relações métricas** (altura relativa à hipotenusa e projeções dos catetos); pedir essa altura costuma indicar esse caminho. Reconhecer **ternos pitagóricos** economiza tempo: 3-4-5, 6-8-10, 5-12-13, 8-15-17, 7-24-25 e 20-21-29. Mas lados 6 e 8 só fecham com 10 se o ângulo entre eles for reto.

A **lei dos cossenos**, a² = b² + c² − 2 × b × c × cos Â, generaliza Pitágoras: a é o lado procurado e Â, o ângulo oposto, formado por b e c. Use-a com dois lados e o ângulo entre eles, ou com os três lados. Para ângulo obtuso o cosseno é negativo e a subtração vira soma: lados 6 e 8 com 120° dão a² = 36 + 64 + 48 = 148, ou seja, a = 2√37, bem maior que 10.

Na circunferência, a **potência de ponto** resolve as secantes: de um ponto externo P, PA × PB = PC × PD, sempre segmento completo, de ponta a ponta, vezes parte externa. O erro clássico é multiplicar só os trechos internos. Segmentos tangentes de um mesmo ponto externo são iguais, e o ângulo entre eles é suplementar ao central correspondente. Num pentágono regular inscrito, cada arco mede 72°, cujo suplemento é 108°.

O **setor circular** é a fatia do círculo: área igual à fração ângulo / 360° de πr², e arco igual à mesma fração de 2πr. Interseções de círculos se resolvem por decomposição: com raios 10 e centros a 10 de distância, surgem triângulos equiláteros de lado 10 e setores de 60°, e cada "bordinha" é setor menos triângulo. Ligar centros de círculos tangentes costuma formar triângulos equiláteros ou de 30°, 60° e 90°.

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM raramente pede a fórmula isolada; ele esconde a figura num contexto de piso, terreno, sombra, embalagem, roda ou planta baixa, e cobra a leitura da situação. As pegadinhas se repetem com roupagens diferentes. A primeira é trocar o todo pela parte: usar a parte externa da secante no lugar do segmento completo, usar o raio no lugar do diâmetro, ou esquecer que o baricentro fica a dois terços da mediana a partir do vértice. A segunda é aplicar a razão de semelhança às áreas sem elevar ao quadrado, erro que transforma uma ampliação de área nove vezes maior em apenas três. A terceira é supor ângulo reto onde ele não foi dado, chamando de hipotenusa o lado que a lei dos cossenos mostraria ser outro. A quarta é confundir ângulo interno com externo, ou inscrito com central, perdendo exatamente o fator dois ou o suplemento para 180°. A quinta é unidade e escala: converter metros para centímetros no comprimento, mas esquecer que a área converte ao quadrado. A sexta é a alternativa-armadilha que satisfaz uma conta parcial, mas viola a condição do problema, como o viveiro de 99 por 1 com tela insuficiente.

A defesa é um ritual curto: desenhe a figura, nomeie os segmentos, escreva a relação antes de substituir, confira se o resultado é plausível em tamanho e unidade, e só então compare com as alternativas. Em questões de área máxima com perímetro fixo, lembre que o quadrado é o retângulo de maior área para um dado perímetro, o que muitas vezes dispensa a conta completa.

## 5. Exemplo Resolvido Passo a Passo

Um terreno tem a forma de um triângulo com dois lados medindo 50 m e 80 m, formando entre si um ângulo de 60°. Queremos a medida do terceiro lado, que será cercado com tela, e a área do terreno.

Primeiro, identifique a figura: conhecemos dois lados e o ângulo entre eles, e procuramos o lado oposto a esse ângulo. Isso pede a lei dos cossenos, e não Pitágoras, porque o ângulo não é reto.

Segundo, aplique a lei dos cossenos com a sendo o lado procurado: a² = 50² + 80² − 2 × 50 × 80 × cos 60°. Como cos 60° = 1/2, temos a² = 2 500 + 6 400 − 8 000 × 1/2 = 8 900 − 4 000 = 4 900. Logo, a = 70 m. A cerca do terceiro lado terá 70 metros.

Terceiro, calcule a área com os dois lados e o seno do ângulo entre eles: área = (50 × 80 × sen 60°) / 2. Como sen 60° = √3 / 2, a área é 2 000 × √3 / 2 = 1 000√3 m², aproximadamente 1 732 m², usando √3 ≈ 1,732.

Quarto, confira: 70 m está entre a diferença (30 m) e a soma (130 m) dos outros lados, como manda a desigualdade triangular, e é menor que os cerca de 94 m que o ângulo reto daria, coerente com o ângulo de 60°. Resultado: terceiro lado de 70 m e área de 1 000√3 m².

## Pontos-chave

- Polígono convexo de n lados: ângulos internos somam (n − 2) × 180°, externos somam 360° e as diagonais são n × (n − 3) / 2; no regular, apótema é a distância do centro ao lado e a área é semiperímetro × apótema.
- Áreas essenciais: triângulo base × altura / 2 e equilátero L²√3 / 4; trapézio base média × altura; losango diagonais / 2; círculo πr²; setor é a fração ângulo / 360° do círculo.
- Semelhança: ângulos iguais, lados na razão k, perímetros na razão k e áreas na razão k²; baricentro divide a mediana em 2 para 1 e circuncentro é o centro da circunferência circunscrita.
- Lei dos cossenos a² = b² + c² − 2bc × cos Â generaliza Pitágoras; com ângulo obtuso o cosseno é negativo e o lado oposto cresce; ternos como 3-4-5 só valem com ângulo reto.
- Circunferência: ângulo inscrito é metade do arco, opostos de quadrilátero inscritível somam 180° e, nas secantes, complete o segmento de ponta a ponta em PA × PB = PC × PD.

## Fontes

- Brasil. Ministério da Educação. Base Nacional Comum Curricular (BNCC), área de Matemática e suas Tecnologias, Ensino Médio.
- Instituto Nacional de Estudos e Pesquisas Educacionais Anísio Teixeira (INEP). Matriz de Referência do ENEM, área de Matemática e suas Tecnologias, competência de área 2 (conhecimento geométrico).
- Dolce, Osvaldo; Pompeo, José Nicolau. Fundamentos de Matemática Elementar, volume 9: Geometria Plana. São Paulo: Atual Editora.
- Lima, Elon Lages; Carvalho, Paulo Cezar Pinto; Wagner, Eduardo; Morgado, Augusto César. A Matemática do Ensino Médio, volume 2. Rio de Janeiro: Sociedade Brasileira de Matemática (SBM).
