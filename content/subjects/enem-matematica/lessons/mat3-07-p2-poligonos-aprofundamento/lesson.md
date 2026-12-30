# 7.2 - Polígonos (Aprofundamento)

## 1. Intuição e Cenário Real

Todo polígono regular pode ser fatiado, a partir do centro, em triângulos congruentes, um para cada lado. Essa decomposição é a chave de tudo nesta parte: a área do polígono vira a soma das áreas desses triângulos, o apótema aparece como altura de cada fatia, e o hexágono regular revela sua estrutura especial de seis triângulos equiláteros. É assim que se calcula a área de um piso hexagonal, de uma porca, de um favo ou de uma praça poligonal.

O **apótema** é o segmento que liga o centro do polígono regular ao ponto médio de um lado, perpendicular a ele. Ele é o raio da circunferência inscrita, tangente a todos os lados, enquanto a distância do centro a um vértice é o raio da circunferência circunscrita. Confundir apótema com raio, ou com o lado, é a fonte mais comum de erro nas questões de área de polígonos regulares.

Aqui aprofundamos a fórmula geral da área, as relações entre lado, apótema e raio nos polígonos mais cobrados, o hexágono regular em detalhe e os ladrilhamentos com polígonos regulares, que combinam ângulos internos para cobrir o plano sem buracos nem sobreposições, como acontece nos pisos e mosaicos que encontramos em calçadas, praças e revestimentos de paredes e fachadas.

![Hexágono regular dividido em seis triângulos equiláteros a partir do centro, com apótema indicado](images/poligonos-regulares.svg)

## 2. Fundamentos Básicos

Ligando o centro $O$ de um polígono regular de $n$ lados aos vértices, obtemos $n$ triângulos isósceles congruentes, cada um com base igual ao lado $l$ e altura igual ao apótema $a$. A área de cada triângulo é $\\dfrac{l \\cdot a}{2}$, e a área total é $A = \\dfrac{n \\cdot l \\cdot a}{2} = \\dfrac{P \\cdot a}{2}$, em que $P = n \\cdot l$ é o perímetro. É a fórmula universal: semiperímetro vezes apótema, válida para qualquer polígono regular.

O ângulo central de cada triângulo da decomposição mede $\\dfrac{360^\\circ}{n}$. No triângulo retângulo formado por apótema, metade do lado e raio, valem as relações trigonométricas $\\tan\\left(\\dfrac{180^\\circ}{n}\\right) = \\dfrac{l/2}{a}$ e $R^2 = a^2 + \\left(\\dfrac{l}{2}\\right)^2$, por Pitágoras. Conhecidos dois entre lado, apótema e raio, o terceiro sai dessas relações, e a área vem em seguida pela fórmula do semiperímetro.

O **hexágono regular** é o caso mais importante: seu ângulo central é $60^\\circ$, e os seis triângulos da decomposição são equiláteros. Consequências imediatas: o lado do hexágono é igual ao raio da circunferência circunscrita, o apótema é a altura do triângulo equilátero, $a = \\dfrac{l\\sqrt{3}}{2}$, e a área é seis vezes a área do triângulo equilátero de lado $l$: $A = 6 \\cdot \\dfrac{l^2\\sqrt{3}}{4} = \\dfrac{3l^2\\sqrt{3}}{2}$.

Outros casos frequentes: no quadrado de lado $l$, o apótema é $\\dfrac{l}{2}$ e o raio é $\\dfrac{l\\sqrt{2}}{2}$; no triângulo equilátero de lado $l$, o apótema é um terço da altura, $a = \\dfrac{l\\sqrt{3}}{6}$, e o raio é o dobro do apótema, $R = \\dfrac{l\\sqrt{3}}{3}$. Em todos os casos, o apótema é menor que o raio, pois é cateto do triângulo retângulo cuja hipotenusa é o raio.

## 3. Aprofundamento Técnico e Mecanismos

Comparar áreas de polígonos regulares inscritos na mesma circunferência mostra um fenômeno bonito: quanto mais lados, maior a área, aproximando-se da área do círculo. O hexágono inscrito já cobre boa parte do círculo, e é por isso que aproximações históricas de $\\pi$ usavam polígonos de muitos lados. Para a prova, o essencial é saber montar a decomposição em triângulos e identificar, em cada figura, quem é lado, apótema e raio.

Nos **ladrilhamentos**, polígonos regulares se encontram ao redor de um vértice somando $360^\\circ$. Com um único tipo de polígono, só triângulos, quadrados e hexágonos funcionam, pois seus ângulos internos, $60^\\circ$, $90^\\circ$ e $120^\\circ$, dividem $360^\\circ$. Combinando tipos diferentes, surgem mosaicos como dois octógonos e um quadrado, $135^\\circ + 135^\\circ + 90^\\circ = 360^\\circ$, clássico em pisos, ou hexágonos com triângulos alternados.

Problemas de perímetro e área combinados usam a fórmula $A = \\dfrac{P \\cdot a}{2}$ nos dois sentidos: dados perímetro e área, o apótema sai por divisão; dados lado e número de lados, o perímetro é imediato e falta o apótema, que pode vir de uma relação trigonométrica ou de um dado da figura, como o raio. Organizar quais grandezas são conhecidas antes de escolher a fórmula evita montar equações desnecessárias.

Uma decomposição alternativa, útil quando o centro não aparece, é dividir o polígono regular em trapézios ou retângulos por linhas de simetria. O octógono regular, por exemplo, pode ser visto como um quadrado com os cantos cortados: sua área é a do quadrado maior menos quatro triângulos retângulos isósceles. Esse olhar de recorte resolve questões de placas e pisos octogonais sem nenhuma trigonometria, só com Pitágoras e subtração de áreas.

Também é comum a figura composta: hexágono regular cercado de triângulos, praça poligonal com canteiros, ou polígono regular com um círculo inscrito ou circunscrito pedindo a área da região entre eles. O roteiro é sempre decompor nas peças conhecidas, calcular cada área separadamente e somar ou subtrair conforme a região pedida, conferindo se o resultado é menor que a área da figura maior que contém a região.

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM cobra esta parte em pisos, favos, porcas, praças e mosaicos, pedindo área, perímetro, lado ou apótema de polígonos regulares, com destaque absoluto para o hexágono. A questão típica dá o lado ou o raio do hexágono e pede a área, esperando que o aluno saiba que o lado iguala o raio e que a figura se divide em seis triângulos equiláteros.

As pegadinhas são confundir apótema com raio ou com lado; usar a fórmula da área sem dividir por dois; aplicar a área do hexágono com o lado trocado pelo diâmetro; e supor que qualquer polígono regular ladrilha o plano sozinho. Outra é dar o perímetro e tratar como se fosse o lado, ou o contrário, em figuras em que o número de lados precisa ser descoberto antes, a partir de um ângulo.

Também aparece a região entre o polígono e o círculo inscrito ou circunscrito, exigindo subtrair áreas na ordem certa, e o mosaico com dois tipos de polígonos, em que a conta é somar ângulos internos até fechar $360^\\circ$ ao redor do vértice. Em todos os casos, desenhar a decomposição e rotular lado, apótema e raio na figura é o gesto que separa o acerto da isca.

## 5. Exemplo Resolvido Passo a Passo

Um piso hexagonal regular tem lado de $4$ cm em cada peça. Qual é a área de cada peça? O hexágono se divide em seis triângulos equiláteros de lado $4$ cm, cada um com área $\\dfrac{4^2\\sqrt{3}}{4} = 4\\sqrt{3}$ cm$^2$. A área da peça é, portanto, $6 \\cdot 4\\sqrt{3} = 24\\sqrt{3}$ cm$^2$, aproximadamente $41{,}6$ cm$^2$ usando $\\sqrt{3} \\approx 1{,}73$.

Conferindo pela fórmula geral: o perímetro é $P = 6 \\cdot 4 = 24$ cm e o apótema é $a = \\dfrac{4\\sqrt{3}}{2} = 2\\sqrt{3}$ cm. Então $A = \\dfrac{P \\cdot a}{2} = \\dfrac{24 \\cdot 2\\sqrt{3}}{2} = 24\\sqrt{3}$ cm$^2$, o mesmo resultado. Os dois caminhos, decomposição em triângulos e semiperímetro vezes apótema, são a mesma conta vista de dois ângulos.

Segundo exemplo: um polígono regular tem perímetro $60$ cm e área $150$ cm$^2$. Qual é o seu apótema? De $A = \\dfrac{P \\cdot a}{2}$, vem $150 = \\dfrac{60 \\cdot a}{2} = 30a$, donde $a = 5$ cm. Repare que não foi preciso saber o número de lados: a fórmula geral relaciona perímetro, apótema e área para qualquer polígono regular, e isolar a incógnita resolve direto.

## Pontos-chave

- Área do polígono regular: $A = \\dfrac{P \\cdot a}{2}$, semiperímetro vezes apótema, pela decomposição em triângulos a partir do centro.
- Apótema é a distância do centro ao lado, raio da circunferência inscrita; raio é a distância do centro ao vértice, e $R^2 = a^2 + \\left(\\dfrac{l}{2}\\right)^2$.
- Hexágono regular: lado igual ao raio, seis triângulos equiláteros, apótema $\\dfrac{l\\sqrt{3}}{2}$ e área $\\dfrac{3l^2\\sqrt{3}}{2}$.
- Só triângulos, quadrados e hexágonos regulares ladrilham o plano sozinhos; combinações somam $360^\\circ$ ao redor do vértice.
- Octógono regular pode ser calculado como quadrado com cantos cortados, por subtração de áreas.

## Fontes

- DOLCE, Osvaldo; POMPEO, José Nicolau. Fundamentos de Matemática Elementar, volume 9: Geometria Plana. São Paulo: Atual.
- IEZZI, Gelson et al. Fundamentos de Matemática Elementar, volume 9: Geometria Plana. São Paulo: Atual.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
