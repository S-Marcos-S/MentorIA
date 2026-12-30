# 6.3 - Quadriláteros (Avançado)

## 1. Intuição e Cenário Real

Quando um quadrilátero se encaixa numa circunferência, com os quatro vértices sobre ela, ou abraça uma circunferência, com os quatro lados tangentes a ela, surgem relações que nenhum quadrilátero comum possui. É o que acontece em rodas com raios, arcos, molduras circulares e peças encaixadas. Nesta parte final, estudamos esses quadriláteros inscritos e circunscritos e dois resultados elegantes: o teorema de Pitot e o quadrilátero de Varignon.

O fio condutor continua sendo o mesmo das partes anteriores: propriedades que a classificação entrega de graça. Saber que um quadrilátero é inscritível transforma ângulos opostos em suplementares; saber que é circunscritível iguala somas de lados opostos; ligar os pontos médios de qualquer quadrilátero produz um paralelogramo. Cada teorema é um atalho que substitui uma conta longa por uma igualdade imediata.

Também tratamos da área de quadriláteros com diagonais perpendiculares, que generaliza a fórmula do losango, e do uso da lei dos cossenos para relacionar lados e diagonais de um paralelogramo. São as ferramentas dos problemas compostos, em que quadrilátero, circunferência e trigonometria aparecem na mesma figura.

![Quadrilátero inscrito numa circunferência e quadrilátero formado pelos pontos médios dos lados](images/quadrilateros-avancado.svg)

## 2. Fundamentos Básicos

Um quadrilátero é **inscritível**, ou inscrito, quando seus quatro vértices pertencem a uma mesma circunferência. Nesse caso, os ângulos opostos são suplementares: $\\hat{A} + \\hat{C} = 180^\\circ$ e $\\hat{B} + \\hat{D} = 180^\\circ$, pois cada um enxerga um arco e os dois arcos somam a circunferência inteira. Vale também a recíproca: se um par de ângulos opostos é suplementar, o quadrilátero é inscritível. Retângulo e quadrado são inscritíveis, com centro no cruzamento das diagonais; o trapézio isósceles também é.

Um quadrilátero é **circunscritível**, ou circunscrito, quando seus quatro lados são tangentes a uma mesma circunferência. O **teorema de Pitot** afirma que, nesse caso, as somas dos lados opostos são iguais: $AB + CD = BC + DA$. A razão é que os dois segmentos tangentes traçados de um mesmo vértice à circunferência são congruentes, e somando as igualdades dos quatro vértices os termos se recombinam. Losango e quadrado são circunscritíveis; o retângulo não quadrado, não.

O **quadrilátero de Varignon** é formado ligando os pontos médios dos lados de qualquer quadrilátero, convexo ou côncavo. O resultado é sempre um paralelogramo, cujos lados são paralelos às diagonais do quadrilátero original e medem metade delas. Além disso, sua área é exatamente metade da área do quadrilátero original. É uma aplicação dupla da base média de triângulos: cada lado do Varignon é base média num dos triângulos formados por uma diagonal.

Se as diagonais de um quadrilátero são perpendiculares, sua área é metade do produto das diagonais, $A = \\dfrac{D \\cdot d}{2}$, a mesma fórmula do losango, que é apenas o caso mais conhecido. A justificativa divide o quadrilátero, por uma diagonal, em dois triângulos cuja altura comum é a outra diagonal repartida em duas partes. Vale para qualquer quadrilátero com diagonais perpendiculares, inclusive a pipa e o deltoide.

## 3. Aprofundamento Técnico e Mecanismos

Num paralelogramo de lados $a$ e $b$ e diagonais $D$ e $d$, vale a **lei do paralelogramo**: $D^2 + d^2 = 2(a^2 + b^2)$. Ela sai aplicando a lei dos cossenos nos dois triângulos formados por cada diagonal, lembrando que ângulos adjacentes são suplementares e seus cossenos são opostos, de modo que os termos cruzados se cancelam na soma. Conhecidos três dos quatro valores, o quarto sai por álgebra direta.

A área de um quadrilátero qualquer pode ser calculada somando as áreas dos dois triângulos formados por uma diagonal, cada uma por base e altura ou pela fórmula com seno: $A = \\dfrac{1}{2}xy\\sen\\theta$ para lados $x$ e $y$ com ângulo $\\theta$ entre eles. Quando as diagonais formam ângulo $\\varphi$ entre si, vale a fórmula geral $A = \\dfrac{D \\cdot d \\cdot \\sen\\varphi}{2}$, que contém o caso perpendicular, com $\\sen 90^\\circ = 1$, como caso particular.

O Varignon tem refinamentos que caem em prova: se as diagonais do quadrilátero original são perpendiculares, o Varignon é um retângulo; se as diagonais são congruentes, o Varignon é um losango; se são perpendiculares e congruentes, é um quadrado. Como os lados do Varignon são metades das diagonais e paralelos a elas, cada propriedade das diagonais se traduz numa propriedade dos lados e ângulos do paralelogramo formado.

Problemas compostos costumam encadear: o teorema de Pitot fornece um lado, o perímetro fornece outro, e a área fecha; ou a suplementaridade dos ângulos opostos fornece um ângulo que alimenta uma lei dos senos ou dos cossenos num triângulo da figura. A estratégia é tratar cada teorema como uma equação pronta e listar as equações antes de começar a álgebra, em vez de procurar a fórmula final de uma vez.

Há ainda uma ponte entre os dois teoremas desta parte: um quadrilátero que seja ao mesmo tempo inscritível e circunscritível é chamado bicêntrico, e o quadrado é o exemplo mais simples. Para um quadrilátero bicêntrico, valem simultaneamente a suplementaridade dos ângulos opostos e a igualdade das somas de lados opostos, o que restringe bastante a figura. Em problemas de olimpíada e de vestibulares mais exigentes, reconhecer as duas condições ao mesmo tempo fornece duas equações de uma só vez, uma de ângulos e outra de lados, destravando sistemas que de outro modo exigiriam construções auxiliares.

## 4. Como o ENEM Cobra e Pegadinhas

Em nível avançado, quadriláteros aparecem combinados com circunferência, em rodas, arcos e peças circulares, e com pontos médios, em divisões de terrenos e molduras. O ENEM tende a cobrar as consequências práticas: ângulo oposto suplementar, soma de lados opostos igual, área metade ao ligar pontos médios. Quem reconhece a configuração aplica a igualdade direto; quem não reconhece, tenta coordenadas ou contas longas.

As pegadinhas são aplicar Pitot a um quadrilátero qualquer, sem tangência; supor que todo quadrilátero é inscritível, quando na verdade a suplementaridade dos opostos é uma condição especial; e afirmar que o Varignon é sempre retângulo ou losango, quando em geral é apenas paralelogramo. Outra é usar $A = \\dfrac{D \\cdot d}{2}$ sem verificar se as diagonais são perpendiculares, esquecendo o fator $\\sen\\varphi$ do caso geral.

Também é comum confundir inscrito com circunscrito: no inscrito, os vértices estão sobre a circunferência e a relação é entre ângulos; no circunscrito, os lados são tangentes e a relação é entre lados. Trocar os dois teoremas é o erro clássico do tema, e a maneira de evitá-lo é olhar para onde a circunferência está: dentro da figura, tocando os lados, ou fora, passando pelos vértices.

## 5. Exemplo Resolvido Passo a Passo

Um quadrilátero inscrito numa circunferência tem ângulos opostos medindo $3x$ e $x + 40^\\circ$. Determine esses ângulos. Como o quadrilátero é inscritível, os ângulos opostos são suplementares: $3x + x + 40^\\circ = 180^\\circ$, donde $4x = 140^\\circ$ e $x = 35^\\circ$. Os ângulos medem, portanto, $105^\\circ$ e $75^\\circ$, cuja soma é $180^\\circ$, conferindo a suplementaridade exigida pelo teorema.

Segundo exemplo, com Pitot: um quadrilátero circunscrito a uma circunferência tem lados, em ordem, de $7$ cm, $9$ cm, $11$ cm e $x$. Pelo teorema de Pitot, as somas dos lados opostos são iguais: $7 + 11 = 9 + x$, donde $x = 9$ cm. O perímetro é $7 + 9 + 11 + 9 = 36$ cm, que também é o dobro da soma de um par de opostos, $2 \\cdot 18 = 36$ cm.

Terceiro exemplo, com Varignon: um quadrilátero tem diagonais de $10$ cm e $14$ cm, perpendiculares entre si. Sua área é $\\dfrac{10 \\cdot 14}{2} = 70$ cm$^2$. O quadrilátero dos pontos médios é um paralelogramo de lados $5$ cm e $7$ cm, metades das diagonais, e, como as diagonais são perpendiculares, esse paralelogramo é um retângulo. Sua área é metade da original, $35$ cm$^2$, o que confere com o produto dos lados do retângulo, $5 \\cdot 7 = 35$ cm$^2$. Dois teoremas diferentes, diagonais perpendiculares e Varignon, entregando o mesmo número por caminhos independentes.

## Pontos-chave

- Inscrito: vértices sobre a circunferência e ângulos opostos suplementares; a recíproca também vale.
- Circunscrito e Pitot: lados tangentes à circunferência e somas de lados opostos iguais, $AB+CD = BC+DA$.
- Varignon: pontos médios formam sempre um paralelogramo, com lados iguais às metades das diagonais e metade da área.
- Diagonais perpendiculares: $A = \\dfrac{D \\cdot d}{2}$; no caso geral, $A = \\dfrac{D \\cdot d \\cdot \\sen\\varphi}{2}$.
- Lei do paralelogramo: $D^2 + d^2 = 2(a^2+b^2)$, ligando lados e diagonais.

## Fontes

- DOLCE, Osvaldo; POMPEO, José Nicolau. Fundamentos de Matemática Elementar, volume 9: Geometria Plana. São Paulo: Atual.
- BARBOSA, João Lucas Marques. Geometria Euclidiana Plana. Rio de Janeiro: SBM.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
