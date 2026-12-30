# 5.2 - Semelhança de Triângulos e Teorema de Tales (Aprofundamento)

## 1. Intuição e Cenário Real

Uma maquete em escala $1:50$ de um prédio tem todas as medidas lineares cinquenta vezes menores: altura, largura, portas e janelas. Mas a quantidade de tinta para pintar a fachada da maquete não é cinquenta vezes menor, e sim $50^2 = 2500$ vezes menor, porque área envolve duas dimensões. Essa diferença entre o que escala com $k$ e o que escala com $k^2$ é o coração desta parte e uma das ideias mais cobradas do ENEM em problemas de ampliação.

O mesmo fenômeno aparece ao ampliar uma foto: dobrar os lados quadruplica a área do papel e o custo de impressão. Ao reduzir um mapa, distâncias encolhem na razão da escala, mas áreas de regiões encolhem no quadrado dela. Quem aplica a razão linear onde deveria aplicar a quadrática erra por um fator inteiro de $k$, e as alternativas da prova costumam trazer exatamente esse valor errado como isca.

Aqui aprofundamos o que a razão de semelhança faz com perímetros, áreas e segmentos notáveis como medianas, alturas e bissetrizes; estudamos a base média do triângulo, o teorema da bissetriz interna, a homotetia como a transformação por trás da semelhança e o uso correto de escalas, sempre com atenção às unidades envolvidas em cada conversão realizada.

![Triângulo com base média paralela à base e indicação das razões de perímetro e de área](images/semelhanca-razoes.svg)

## 2. Fundamentos Básicos

Se dois triângulos são semelhantes com razão $k$, qualquer comprimento correspondente segue a mesma razão: lados, perímetros, medianas, alturas, bissetrizes e raios das circunferências inscrita e circunscrita. A razão dos perímetros é $k$, pois o perímetro é soma de lados, e cada parcela foi multiplicada por $k$. Em símbolos, se os lados são $a$, $b$, $c$ e $ka$, $kb$, $kc$, os perímetros guardam a razão $\\dfrac{ka+kb+kc}{a+b+c} = k$.

Já a razão das áreas é $k^2$. A prova é curta: tomando bases correspondentes $b$ e $kb$ e alturas correspondentes $h$ e $kh$, as áreas são $\\dfrac{bh}{2}$ e $\\dfrac{(kb)(kh)}{2} = k^2 \\cdot \\dfrac{bh}{2}$. Vale para qualquer figura semelhante, não só triângulos: círculos, polígonos e regiões irregulares ampliadas por semelhança têm área multiplicada por $k^2$. E a recíproca também ajuda: se a razão das áreas é $9$, a razão linear é $3$.

A **base média** do triângulo é o segmento que une os pontos médios de dois lados. Ela é paralela ao terceiro lado e mede metade dele. É um caso particular de Tales com razão $\\dfrac{1}{2}$: o triângulo menor, no topo, é semelhante ao original com $k = \\dfrac{1}{2}$, logo sua área é um quarto da área total. Ligando os três pontos médios, o triângulo se divide em quatro triângulos congruentes, cada um com um quarto da área.

O **teorema da bissetriz interna** afirma que a bissetriz de um ângulo do triângulo divide o lado oposto em segmentos proporcionais aos lados adjacentes. Se a bissetriz de $\\hat{A}$ encontra $BC$ em $D$, então $\\dfrac{DB}{DC} = \\dfrac{AB}{AC}$. A prova usa uma paralela e semelhança, e a fórmula resolve de imediato problemas em que a bissetriz parte um lado conhecido em duas partes desconhecidas cuja soma é conhecida.

## 3. Aprofundamento Técnico e Mecanismos

A transformação geométrica por trás de toda semelhança com centro é a **homotetia**: fixado um ponto $O$ e uma razão $k$, cada ponto $P$ vai para $P'$ sobre a semirreta $OP$ com $OP' = k \\cdot OP$. A imagem de um segmento é um segmento paralelo a ele, com comprimento multiplicado por $|k|$. É exatamente o que acontece no triângulo cortado por paralela: o vértice comum é o centro da homotetia que leva o triângulo menor no maior.

Com razão negativa, a homotetia inverte o sentido: a figura aparece do outro lado do centro, girada de meia volta, como na imagem formada por uma lente ou numa câmera escura. É o modelo dos triângulos opostos pelo vértice formados por duas retas que se cruzam com segmentos paralelos nas extremidades, situação comum em problemas de sombra invertida e de projeção. Os ângulos continuam iguais e a razão continua valendo em módulo.

Escalas são razões de semelhança com nome próprio. Escala $1:25000$ num mapa significa que $1$ cm no papel corresponde a $25000$ cm, ou $250$ m, no terreno. Para áreas, a conversão usa o quadrado: $1$ cm$^2$ no mapa corresponde a $25000^2$ cm$^2$ no terreno. Converter a unidade antes de elevar ao quadrado, ou depois com cuidado, evita o erro clássico de misturar centímetro com metro no meio da conta.

Um resultado que organiza muitos problemas: triângulos com a mesma altura têm áreas proporcionais às bases, e triângulos com a mesma base têm áreas proporcionais às alturas. Combinado com semelhança, isso permite comparar áreas de pedaços de uma figura sem conhecer medida alguma, só com razões. Por exemplo, se uma ceviana divide a base na razão $2:3$, as duas áreas parciais também estão na razão $2:3$, qualquer que seja a altura comum.

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM cobra esta parte em ampliações de foto e de tela, maquetes, mapas com escala, terrenos divididos por cercas paralelas e triângulos cortados por segmentos paralelos à base pedindo área da parte menor ou do trapézio que sobra. A pergunta típica dá a razão linear e pede área, ou dá áreas e pede um comprimento, exigindo reconhecer quando elevar ao quadrado e quando extrair a raiz.

A pegadinha central é aplicar $k$ onde cabe $k^2$: se o lado dobrou, a área quadruplicou, não dobrou. A segunda é o caminho inverso: razão de áreas $4$ significa razão de lados $2$, e não $4$. A terceira é esquecer que o trapézio formado pelo corte paralelo tem área igual à diferença entre o triângulo grande e o pequeno: se o pequeno tem um quarto da área, o trapézio tem três quartos, e não metade.

Também aparece a confusão entre escala de comprimento e de área em mapas, e a leitura errada da base média, tomando-a como mediana. Mediana liga vértice a ponto médio; base média liga ponto médio a ponto médio. Por fim, no teorema da bissetriz, a razão é entre os segmentos do lado oposto e os lados adjacentes ao ângulo, nessa correspondência: o segmento vizinho de $B$ está para o lado $AB$, e não para $AC$.

## 5. Exemplo Resolvido Passo a Passo

Num triângulo de área $80$ cm$^2$, um segmento paralelo à base, traçado a um quarto da altura a partir do vértice, forma um triângulo menor no topo. Qual é a área desse triângulo menor e a do trapézio restante? A razão de semelhança do menor para o maior é $k = \\dfrac{1}{4}$, pois todas as medidas lineares, inclusive a altura, estão nessa proporção.

A razão das áreas é $k^2 = \\dfrac{1}{16}$, logo a área do triângulo menor é $\\dfrac{80}{16} = 5$ cm$^2$. O trapézio restante tem $80 - 5 = 75$ cm$^2$. Repare no contraste: um corte a um quarto da altura deixa um triângulo de apenas um dezesseis avos da área; quase toda a área do triângulo está perto da base, fato que surpreende e que a prova adora explorar.

Segundo exemplo, com bissetriz: num triângulo com $AB = 6$, $AC = 9$ e $BC = 10$, a bissetriz de $\\hat{A}$ encontra $BC$ em $D$. Quanto medem $DB$ e $DC$? Pelo teorema, $\\dfrac{DB}{DC} = \\dfrac{6}{9} = \\dfrac{2}{3}$ e $DB + DC = 10$. Dividindo $10$ na razão $2:3$, obtemos $DB = 4$ e $DC = 6$. O segmento menor ficou do lado do lado adjacente menor, como manda a correspondência.

## Pontos-chave

- Comprimentos correspondentes e perímetros seguem a razão $k$; áreas seguem a razão $k^2$.
- Base média: une pontos médios, é paralela ao terceiro lado e mede metade dele; o triângulo do topo tem um quarto da área.
- Bissetriz interna: $\\dfrac{DB}{DC} = \\dfrac{AB}{AC}$, segmentos do lado oposto proporcionais aos lados adjacentes.
- Homotetia de centro $O$ e razão $k$ leva cada ponto $P$ a $P'$ com $OP' = k \\cdot OP$; razão negativa inverte o sentido.
- Escala converte comprimentos por $k$ e áreas por $k^2$; mesma altura, áreas proporcionais às bases.

## Fontes

- DOLCE, Osvaldo; POMPEO, José Nicolau. Fundamentos de Matemática Elementar, volume 9: Geometria Plana. São Paulo: Atual.
- IEZZI, Gelson et al. Fundamentos de Matemática Elementar, volume 9: Geometria Plana. São Paulo: Atual.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
