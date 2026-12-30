# 4.2 - Pontos Notáveis de um Triângulo (Aprofundamento)

## 1. Intuição e Cenário Real

Saber onde fica o ponto de equilíbrio de uma placa triangular não basta para o engenheiro: ele precisa da distância exata desse ponto a cada vértice, para fixar cabos e apoios. Do mesmo modo, o raio do maior círculo que cabe num terreno triangular e o raio do círculo que passa pelos três vértices são números, não apenas posições. Nesta parte, quantificamos os pontos notáveis.

As propriedades centrais são três. O baricentro divide cada mediana na razão $2:1$, contada a partir do vértice. O raio da circunferência inscrita é a área dividida pelo semiperímetro, $r = \dfrac{A}{p}$. O raio da circunscrita obedece à lei dos senos, $a = 2R \sen \hat{A}$, e também à fórmula $R = \dfrac{abc}{4A}$. Com coordenadas, o baricentro é simplesmente a média dos vértices.

Essas fórmulas transformam os pontos notáveis em ferramentas de cálculo para áreas, distâncias e coordenadas, exatamente o que as questões do ENEM pedem depois da tradução do enunciado.

![Diagrama de um triângulo com medianas e baricentro](images/propriedades.svg)

## 2. Fundamentos Básicos

O **baricentro divide cada mediana na razão $2:1$**: a distância do vértice ao baricentro é o dobro da distância do baricentro ao ponto médio do lado oposto. Se uma mediana mede $18$ cm, o baricentro está a $12$ cm do vértice e a $6$ cm do ponto médio. Equivalentemente, o baricentro está a dois terços da mediana a partir do vértice. A demonstração usa o segmento que liga os pontos médios de dois lados, paralelo ao terceiro e metade dele, e semelhança de triângulos.

Em coordenadas, se os vértices são $A(x_1, y_1)$, $B(x_2, y_2)$ e $C(x_3, y_3)$, o baricentro é $G\left(\dfrac{x_1+x_2+x_3}{3}, \dfrac{y_1+y_2+y_3}{3}\right)$, a média aritmética dos vértices, como um centro de massa de três pesos iguais. É a fórmula mais cobrada do tema em geometria analítica, e também permite achar um vértice desconhecido conhecendo o baricentro e os outros dois.

O **raio da circunferência inscrita** obedece a $r = \dfrac{A}{p}$, onde $A$ é a área e $p$ o semiperímetro. A demonstração decompõe o triângulo em três triângulos com vértice no incentro e bases nos lados; cada um tem altura $r$, e a soma das áreas é $\dfrac{r(a+b+c)}{2} = rp$. No triângulo retângulo de catetos $b$, $c$ e hipotenusa $a$, a fórmula se simplifica para $r = \dfrac{b + c - a}{2}$.

## 3. Aprofundamento Técnico e Mecanismos

O **raio da circunferência circunscrita** aparece na lei dos senos, $\dfrac{a}{\sen \hat{A}} = 2R$, e na fórmula $R = \dfrac{abc}{4A}$, que combina os três lados e a área. No equilátero de lado $\ell$, o centro comum divide a altura na razão $2:1$, de modo que $R = \dfrac{\ell\sqrt{3}}{3}$ e $r = \dfrac{\ell\sqrt{3}}{6}$, exatamente a metade: no equilátero, o raio circunscrito é o dobro do inscrito. No retângulo, $R$ é metade da hipotenusa, como já vimos.

As medianas também têm fórmula de comprimento, a **fórmula de Apolônio**: a mediana $m_a$ relativa ao lado $a$ satisfaz $b^2 + c^2 = 2m_a^2 + \dfrac{a^2}{2}$. Ela calcula a mediana só com os lados, sem coordenadas, e combinada com a razão $2:1$ entrega as distâncias do baricentro aos vértices e aos pontos médios. É uma ponte elegante entre geometria plana e álgebra.

Áreas se relacionam com os pontos notáveis de várias maneiras. As três medianas dividem o triângulo em seis triângulos de mesma área. O baricentro, ligado aos vértices, forma três triângulos de mesma área, um terço do total cada um. E a distância do incentro a cada lado é $r$, o que faz da decomposição em três triângulos a prova natural da fórmula $r = \dfrac{A}{p}$ e um método para achar áreas a partir do raio inscrito.

O ortocentro, por sua vez, tem propriedade de espelhamento: o reflexo do ortocentro em relação a qualquer lado cai sobre a circunferência circunscrita. E o segmento que liga um vértice ao ortocentro mede o dobro da distância do circuncentro ao lado oposto. São relações que preparam o terreno para a reta de Euler, tema da próxima parte.

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM, o aprofundamento aparece em coordenadas do baricentro, raio de círculos inscritos e circunscritos a terrenos e peças triangulares, e distâncias do baricentro aos vértices em estruturas suspensas. A tradução do enunciado continua sendo o primeiro passo; o segundo é escolher a fórmula quantitativa certa entre razão $2:1$, $r = \dfrac{A}{p}$ e $a = 2R \sen \hat{A}$.

As pegadinhas são de razão e de troca. A primeira é inverter a razão do baricentro, colocando a parte maior junto ao ponto médio, quando ela fica junto ao vértice. A segunda é usar o perímetro no lugar do semiperímetro em $r = \dfrac{A}{p}$, obtendo metade do raio correto. A terceira é confundir $r$ com $R$, inscrito com circunscrito, que no equilátero diferem pelo fator dois. A quarta é tirar a média dos vértices dividindo por dois, como se fosse ponto médio de segmento, quando o baricentro divide por três.

Também cai a leitura de figuras com medianas desenhadas e medidas parciais: dado o trecho do baricentro ao ponto médio, o trecho ao vértice é o dobro, e a mediana inteira é o triplo. Quem enxerga a razão $2:1$ resolve sem montar equação.

A razão $2:1$ do baricentro também se lê em termos de áreas e de equilíbrio. Colocando pesos iguais nos três vértices, o centro de massa fica sobre cada mediana dividindo-a na razão inversa dos pesos que ela equilibra: o vértice de um lado, com peso um, e os outros dois vértices, com peso total dois, do outro. É a lei da alavanca aplicada ao triângulo, e explica por que a parte maior da mediana fica junto ao vértice mais leve no esquema de pesos.

O raio inscrito tem ainda uma leitura por tangência: os pontos em que a circunferência inscrita toca os lados dividem cada lado em dois segmentos, e os dois segmentos tangentes traçados de um mesmo vértice têm o mesmo comprimento. Chamando esses comprimentos de $x$, $y$ e $z$, obtém-se $x + y + z = p$, o semiperímetro, e cada lado é soma de dois deles. Essa decomposição resolve problemas de tangência e prepara o cálculo de distâncias do vértice ao ponto de tangência.

Combinando as fórmulas, é possível obter a área a partir de qualquer par de dados suficientes: lados e ângulo compreendido, três lados por Heron, semiperímetro e raio inscrito, ou produto dos lados e raio circunscrito. Essa redundância é uma aliada na prova, porque permite conferir um resultado por um segundo caminho e escolher o caminho mais curto conforme os dados do enunciado.

## 5. Exemplo Resolvido Passo a Passo

Um triângulo tem vértices $A(0,0)$, $B(12,0)$ e $C(0,9)$. Determine as coordenadas do baricentro, a área, o raio da circunferência inscrita e o raio da circunscrita.

Passo um: o baricentro é a média dos vértices, $G\left(\dfrac{0+12+0}{3}, \dfrac{0+0+9}{3}\right) = G(4, 3)$. Passo dois: o triângulo é retângulo em $A$, com catetos $12$ e $9$ e hipotenusa $\sqrt{144+81} = 15$; a área é $\dfrac{12 \cdot 9}{2} = 54$. Passo três: o semiperímetro é $p = \dfrac{12+9+15}{2} = 18$, e o raio inscrito é $r = \dfrac{A}{p} = \dfrac{54}{18} = 3$. Passo quatro: o raio circunscrito é metade da hipotenusa, $R = \dfrac{15}{2} = 7{,}5$, o que confere com $R = \dfrac{abc}{4A} = \dfrac{12 \cdot 9 \cdot 15}{216} = 7{,}5$.

O exemplo encadeia as fórmulas da parte e ainda confere o raio circunscrito por dois caminhos. Em prova, essa conferência rápida, quando sobra tempo, captura trocas entre $r$ e $R$ e erros de semiperímetro antes da resposta final.

Como fechamento, vale montar um quadro de revisão com as quatro linhas, os quatro pontos, suas propriedades de equidistância, posições conforme o tipo do triângulo e fórmulas quantitativas principais. Em prova, a sequência vencedora é traduzir a situação para o ponto certo, lembrar sua propriedade característica e só então calcular. Quem domina esse quadro resolve a maioria das questões do tema sem desenhar a figura inteira, apenas com a correspondência certa entre linha, ponto e propriedade.

Nesta parte, o foco foi quantificar: razão do baricentro, coordenadas e raios inscrito e circunscrito.

## Pontos-chave

- Baricentro divide a mediana na razão $2:1$, parte maior junto ao vértice.
- Coordenadas do baricentro: média dos três vértices, dividindo por três.
- Raio inscrito: $r = \dfrac{A}{p}$; no retângulo, $r = \dfrac{b+c-a}{2}$.
- Raio circunscrito: $a = 2R \sen \hat{A}$ e $R = \dfrac{abc}{4A}$; no equilátero, $R = 2r$.
- Medianas formam seis triângulos de mesma área; Apolônio calcula a mediana pelos lados.

## Fontes

- DOLCE, Osvaldo; POMPEU, José Nicolau. Fundamentos de Matemática Elementar, volume 9: Geometria Plana. São Paulo: Atual.
- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
