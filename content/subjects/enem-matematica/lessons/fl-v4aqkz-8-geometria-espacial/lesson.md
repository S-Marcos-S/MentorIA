# 12 - Geometria Espacial

## 1. Intuição e Cenário Real

Quase tudo ao nosso redor tem três dimensões: comprimento, largura e altura. Uma caixa de papelão, uma lata de refrigerante, uma bola de futebol, um telhado em forma de pirâmide e uma caixa d'água cilíndrica são **sólidos geométricos**, regiões do espaço limitadas por superfícies. A geometria espacial estuda esses objetos para responder a duas perguntas práticas: quanto material é preciso para construir ou revestir um objeto e quanto ele comporta por dentro.

Uma fábrica de latas de conserva calcula a **área da superfície** para saber quanto alumínio comprar e o **volume** para saber quanto alimento cabe em cada lata. São grandezas diferentes, em unidades diferentes, e confundi-las é um dos erros mais comuns nas provas. Na construção civil é igual: área das paredes para comprar tinta, volume de concreto para encher uma laje; área interna da piscina para os azulejos, volume para estimar a água.

No ENEM, o tema aparece disfarçado de situação real: reservatórios, embalagens, tanques, silos, piscinas, caixas e cones de sorvete. O enunciado raramente pede a fórmula diretamente; ele descreve o objeto e espera que você reconheça o sólido, identifique raio, altura, aresta ou geratriz e escolha entre área e volume. Por isso vale mais entender a lógica que organiza as fórmulas: sólidos com duas bases iguais e paredes retas acumulam volume de um jeito, sólidos que terminam em ponta de outro, e a esfera segue regra própria.

## 2. Fundamentos Básicos

Os sólidos se dividem em dois grupos. Os **poliedros** são limitados apenas por faces planas poligonais, como cubo, paralelepípedo, prisma e pirâmide. Os **corpos redondos** têm pelo menos uma superfície curva, como cilindro, cone e esfera. Nos poliedros, os elementos são as **faces** (cada polígono que limita o sólido), as **arestas** (segmentos onde duas faces se encontram) e os **vértices** (pontos onde as arestas se encontram). Para poliedros convexos vale a **relação de Euler**: **V − A + F = 2**, com V vértices, A arestas e F faces, o que permite descobrir um elemento conhecendo os outros dois.

Um **prisma** tem duas bases poligonais congruentes e paralelas ligadas por faces laterais. No **prisma reto**, as arestas laterais são perpendiculares às bases e as faces laterais são retângulos; no **prisma oblíquo**, são paralelogramos; no **prisma regular**, a base é um polígono regular e o prisma é reto. O **paralelepípedo** é o prisma de bases em paralelogramo; com todas as faces retangulares, é a clássica caixa. O **cubo** é o caso em que todas as arestas têm a mesma medida: 6 faces quadradas, 12 arestas e 8 vértices. A **pirâmide** tem uma base poligonal e faces laterais triangulares que se encontram no **vértice** ou ápice. Sua **altura** é a distância perpendicular do vértice ao plano da base; o **apótema da pirâmide** é a altura de cada face lateral, e o **apótema da base** é a distância do centro da base ao ponto médio de um lado dela.

Entre os corpos redondos, o **cilindro** tem duas bases circulares congruentes e paralelas ligadas por uma superfície lateral curva; no cilindro reto, a **geratriz**, segmento que gera essa superfície, é perpendicular às bases e mede o mesmo que a altura. O **cone** tem base circular e superfície lateral que termina em um vértice; sua **geratriz** liga o vértice a qualquer ponto da circunferência da base, e no cone reto vale **g² = r² + h²**. A **esfera** reúne os pontos cuja distância ao centro é menor ou igual ao **raio**. Em todos os sólidos, distinga **área lateral** (só as faces do lado), **área da base** e **área total** (lateral mais bases), pois muitos problemas pedem apenas parte da superfície, como revestir uma piscina que não tem tampa.

## 3. Aprofundamento Técnico e Mecanismos

A ideia que organiza quase todas as fórmulas de volume é simples: se o sólido mantém a mesma seção transversal ao longo da altura, o volume é a área da base multiplicada pela altura, como em prismas e cilindros. Se termina em ponta, como pirâmide e cone, o volume é um terço desse produto. A figura resume as famílias de sólidos e suas fórmulas principais.

![Diagrama dos sólidos geométricos e suas fórmulas](images/solidos-geometricos.webp)

Para um **prisma** qualquer, **V = Ab · h**, em que Ab é a área da base e h, a distância entre as bases. A área lateral é a soma das faces laterais; no prisma reto, equivale ao perímetro da base multiplicado pela altura. A área total é **At = Al + 2 · Ab**. No **paralelepípedo reto-retângulo** de dimensões a, b e c, **V = a · b · c**, **At = 2 · (a·b + a·c + b·c)** e a **diagonal** interna, que atravessa o sólido ligando vértices opostos, mede **d = √(a² + b² + c²)**. No **cubo** de aresta a, **V = a³**, **At = 6a²** e **d = a√3**, enquanto a diagonal de cada face mede **a√2**: a primeira usa Pitágoras em três dimensões, a segunda em duas.

Para a **pirâmide**, **V = Ab · h / 3**. A área lateral soma as faces triangulares; na pirâmide regular, cada face tem base igual ao lado da base e altura igual ao apótema da pirâmide, de modo que a área lateral também é metade do perímetro da base multiplicado pelo apótema. A área total soma lateral e base. Atenção: o apótema entra nas áreas, mas quem entra no volume é a altura vertical.

Para o **cilindro reto** de raio r e altura h, **Ab = πr²**, **Al = 2πrh** (a lateral desenrolada é um retângulo de lados 2πr e h), **At = 2πr(h + r)** e **V = πr²h**, a área da base vezes a altura, como num prisma de base circular. Para o **cone reto**, **Ab = πr²**, **Al = πrg**, **At = πr(g + r)** e **V = πr²h / 3**. A distinção é decisiva: a área lateral usa a geratriz, medida inclinada sobre a superfície, e o volume usa a altura vertical. Se o enunciado der só raio e altura, calcule a geratriz por Pitágoras antes da área lateral, e vice-versa.

Para a **esfera** de raio r, a área da superfície é **A = 4πr²**, equivalente a quatro círculos máximos de mesmo raio, e o volume é **V = 4πr³ / 3**. Como não há bases nem faces, não existe área lateral ou total separada: só a área da superfície.

Duas ideias completam o repertório. Na **escala**, multiplicar todas as medidas lineares por um fator k multiplica comprimentos por k, áreas por **k²** e volumes por **k³**: dobrar a aresta de um cubo multiplica a área total por 4 e o volume por 8, razão pela qual embalagens maiores são proporcionalmente mais econômicas em material. Nas **unidades**, comprimentos em metros geram áreas em metros quadrados e volumes em metros cúbicos, com **1 m³ = 1000 L** e **1 L = 1000 cm³**. Converta tudo para a mesma unidade antes de calcular; misturar centímetros com metros é erro garantido.

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM cobra o tema em embalagens, reservatórios, construção e objetos do cotidiano, exigindo interpretação antes do cálculo. A primeira pegadinha é trocar **raio por diâmetro**: o enunciado costuma dar o diâmetro da lata ou do tanque, e usar esse valor como raio quadruplica área da base e volume, pois o raio aparece ao quadrado. A segunda é esquecer o **fator um terço** em pirâmides e cones, ou aplicá-lo em prismas e cilindros. A terceira é confundir **área com volume**, inclusive em objetos abertos, nos quais uma base não entra na conta do material.

Também são frequentes os sólidos compostos, como um silo de cilindro mais cone ou uma peça com furo cilíndrico, que exigem somar ou subtrair volumes por partes; a comparação de embalagens, cobrando que área e volume não variam na mesma proporção, na lógica de k, k² e k³; a planificação, pedindo reconhecer que figura plana dobrada forma o sólido; e a relação de Euler, contando faces, vértices e arestas. O caminho seguro é imaginar o sólido, anotar cada medida com sua unidade, decidir se a pergunta é de área ou de volume e só então escolher a fórmula. Se o enunciado indicar π igual a 3 ou 3,14, use esse valor até o fim, sem arredondar no meio.

## 5. Exemplo Resolvido Passo a Passo

Um condomínio instalará um reservatório cilíndrico fechado, com raio da base de 2 m e altura de 3 m. Usando π = 3,14, determine a capacidade em litros e o material, em metros quadrados, para construir a superfície completa, desprezando espessuras e emendas.

Identifique o sólido e os dados: cilindro reto fechado, com **r = 2 m** e **h = 3 m**. A capacidade é o volume, **V = πr²h** = 3,14 · 2² · 3 = 3,14 · 12 = **37,68 m³**. Como **1 m³ = 1000 L**, a capacidade é 37,68 · 1000 = **37.680 litros**. Se alguém usasse o diâmetro, 4 m, como raio, obteria volume quatro vezes maior: erro típico de prova.

O material corresponde à área total, incluindo as duas bases. A área lateral é **Al = 2πrh** = 2 · 3,14 · 2 · 3 = **37,68 m²**. Cada base tem **Ab = πr²** = 3,14 · 4 = **12,56 m²**, e as duas somam 25,12 m². Logo, **At = 37,68 + 25,12 = 62,80 m²**. Note a coincidência entre volume, 37,68 m³, e área lateral, 37,68 m²: números iguais, grandezas e unidades completamente diferentes, coincidência que o ENEM explora para testar se você sabe o que está calculando. Se o reservatório fosse aberto em cima, o material seria só lateral mais uma base: 37,68 + 12,56 = 50,24 m².

## Pontos-chave

- **Duas famílias de volume:** prismas e cilindros têm **V = Ab · h**; pirâmides e cones, **V = Ab · h / 3**; a esfera, **V = 4πr³ / 3** e **A = 4πr²**.
- **Cubo e paralelepípedo:** **V = a³**, **At = 6a²**, diagonal **a√3**; dimensões a, b e c dão **V = a · b · c**, **At = 2(ab + ac + bc)**, diagonal **√(a² + b² + c²)**; poliedros convexos obedecem a **V − A + F = 2**.
- **Cilindro e cone:** **Al = 2πrh**, **At = 2πr(h + r)**, **V = πr²h**; cone com **Al = πrg**, **At = πr(g + r)**, **V = πr²h / 3** e **g² = r² + h²**, geratriz nas áreas e altura no volume.
- **Escala e unidades:** medidas lineares vezes k geram áreas vezes **k²** e volumes vezes **k³**; **1 m³ = 1000 L**, **1 L = 1000 cm³**, tudo na mesma unidade antes de calcular.
- **Pegadinhas:** diâmetro como raio, esquecer o um terço, trocar área por volume, contar base inexistente em objeto aberto e sólidos compostos por soma ou subtração de partes.

## Fontes

- BRASIL. Ministério da Educação. **Base Nacional Comum Curricular (BNCC)**. Brasília: MEC, 2018.
- BRASIL. Instituto Nacional de Estudos e Pesquisas Educacionais Anísio Teixeira (INEP). **Matriz de Referência do ENEM**. Brasília: INEP.
- DANTE, Luiz Roberto. **Matemática: Contexto e Aplicações**. São Paulo: Ática.
- IEZZI, Gelson et al. **Fundamentos de Matemática Elementar: Geometria Espacial**. São Paulo: Atual.
