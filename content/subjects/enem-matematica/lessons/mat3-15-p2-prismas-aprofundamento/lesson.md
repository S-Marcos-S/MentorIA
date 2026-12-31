# 15.2 - Prismas (Aprofundamento)

## 1. Intuição e Cenário Real

Por que o volume do prisma oblíquo, todo inclinado como uma pilha de cartas empurrada de lado, é o mesmo do prisma reto de mesma base e mesma altura? A resposta é o **princípio de Cavalieri**: dois sólidos com a mesma altura e seções de mesma área em todo nível têm o mesmo volume. A pilha de cartas inclinada tem as mesmas cartas, só deslocadas; o volume não percebe a inclinação.

Esse princípio é a ferramenta que justifica $V = A_b \cdot h$ para qualquer prisma e prepara o terreno para cilindros, pirâmides e cones. Ele também resolve comparações sem conta: se dois reservatórios têm a mesma altura e, em cada nível, a mesma área de seção horizontal, suas capacidades são iguais, mesmo com formatos laterais bem diferentes.

![Diagrama de um paralelepípedo inclinado representando um prisma oblíquo](images/prismas-aprofundamento.svg)

Nesta parte aprofundamos o prisma oblíquo, com a seção reta e a altura obtida por Pitágoras a partir da aresta lateral e do ângulo de inclinação, tratamos seções planas paralelas e oblíquas às bases, e enfrentamos problemas em que alguma medida precisa ser descoberta antes do volume: diagonal dada, área total dada, capacidade pedida em litros.

## 2. Fundamentos Básicos

A **seção reta** de um prisma é a interseção dele com um plano perpendicular às arestas laterais. No prisma oblíquo, a área lateral pode ser calculada pelo perímetro da seção reta vezes o comprimento da aresta lateral, porque cada face lateral é um paralelogramo cuja altura relativa à aresta lateral é um lado da seção reta. É a fórmula que substitui o perímetro da base quando o prisma inclina.

Quando a aresta lateral forma ângulo $\theta$ com o plano da base, a altura do prisma é $h = l \cdot \sen\theta$, onde $l$ é o comprimento da aresta lateral: a altura é o cateto oposto ao ângulo no triângulo retângulo formado pela aresta, sua projeção e a perpendicular às bases. Com inclinação de $60^\circ$, por exemplo, $h = l \cdot \dfrac{\sqrt{3}}{2}$, e usar $l$ no lugar de $h$ infla o volume em cerca de $15$ por cento.

Uma seção por plano paralelo às bases é um polígono congruente à base, qualquer que seja o nível do corte: é essa constância que Cavalieri explora. Já uma seção oblíqua produz polígonos variados, e cortar um paralelepípedo por um plano que passa por vértices opostos gera sólidos novos, como prismas triangulares que são metade do bloco: a diagonal de uma face divide o paralelepípedo em dois prismas triangulares de volumes iguais.

Problemas inversos pedem uma dimensão a partir do volume ou da área. Se um prisma reto de base quadrada tem volume $500$ cm$^3$ e altura igual ao dobro do lado da base, então $l^2 \cdot 2l = 500$, donde $l^3 = 250$ e $l = 5\sqrt[3]{2}$ cm. Montar a equação com a relação entre as medidas, em vez de chutar valores, é o gesto que organiza esse tipo de questão.

## 3. Aprofundamento Técnico e Mecanismos

A diagonal do paralelepípedo, $d = \sqrt{a^2 + b^2 + c^2}$, também serve ao caminho inverso: dada a diagonal e duas dimensões, a terceira sai por Pitágoras. E o maior segmento que cabe dentro de uma caixa, como um cano ou uma vareta guardada na diagonal, é exatamente essa diagonal do espaço, situação clássica de prova com embalagens e tubos.

Em problemas de revestimento e pintura, o cuidado é listar as faces que realmente serão cobertas: caixa aberta, piscina revestida por dentro, parede que encosta em outra. A área lateral do prisma reto, perímetro da base vezes altura, resolve a faixa lateral de uma vez; some o fundo, e a tampa só se ela existir e for revestida. Desenhar a planificação mental evita contar face duas vezes.

A troca de base continua poderosa: um prisma triangular deitado sobre uma face retangular pode ter volume calculado tomando o retângulo como base e a altura do triângulo como altura do prisma. Quando o enunciado fornece medidas que não combinam com a base óbvia, procure o par de faces paralelas cujas medidas foram dadas: provavelmente é ali que a conta mora.

Por fim, razões entre volumes: se dois prismas têm bases de áreas na razão $k$ e alturas na razão $m$, os volumes estão na razão $k \cdot m$. Em sólidos semelhantes, com todas as dimensões multiplicadas por $t$, as áreas multiplicam por $t^2$ e os volumes por $t^3$. Comparar capacidades de embalagens semelhantes sem calcular cada volume é aplicação direta dessa lei de escala.

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM, o aprofundamento aparece em piscinas com parte rasa e funda, reservatórios inclinados, caixas que precisam guardar objetos na diagonal e comparações de capacidade entre embalagens. A leitura do enunciado precisa identificar qual é a base, qual é a altura verdadeira e quais faces entram na área pedida, antes de qualquer fórmula.

Pegadinhas: usar a aresta lateral como altura no oblíquo; aplicar área lateral como perímetro da base vezes aresta lateral no oblíquo, quando o correto envolve a seção reta; esquecer de converter metros cúbicos para litros; e supor que sólidos de mesma altura têm mesmo volume sem conferir as seções, que é justamente a hipótese de Cavalieri.

Outra armadilha é a piscina ou caixa com medidas internas e externas diferentes por causa da espessura das paredes: o volume de água usa as medidas internas, e o material usa as externas. Quando o enunciado menciona espessura, subtraia-a dos dois lados antes de calcular a capacidade, e não apenas de um.

O princípio de Cavalieri também explica por que a fórmula do volume não depende da forma da base, apenas da sua área: dois prismas com bases de formas diferentes, mas mesma área e mesma altura, têm volumes iguais. Um prisma triangular e um quadrangular podem guardar a mesma quantidade de líquido se as áreas das bases coincidirem, fato contraintuitivo para quem associa capacidade ao formato. Em comparações de embalagens, portanto, o que decide é área da base vezes altura, e não o número de lados nem o desenho da base.

Outra aplicação prática é a medição de volumes irregulares por camadas: estimar o volume de um monte de areia, de um lago ou de uma peça fundida somando áreas de seções horizontais multiplicadas pela espessura de cada camada é Cavalieri em ação numérica. Quanto mais finas as camadas, melhor a aproximação, e é exatamente essa ideia que, levada ao limite, vira a integral do cálculo. Reconhecer o princípio por trás do procedimento ajuda a confiar no método e a escolher a espessura das camadas conforme a precisão pedida.

Em resumo operacional, diante de um prisma qualquer, faça três perguntas nesta ordem: qual é a base e qual é a sua área; qual é a altura verdadeira, perpendicular às bases; e quais faces entram na área pedida. Respondidas as três, o restante é aritmética. A maioria dos erros em prismas não nasce da fórmula, que é curta, e sim de responder uma dessas perguntas com a medida errada, especialmente a segunda, quando o sólido está inclinado ou deitado numa posição incomum.

## 5. Exemplo Resolvido Passo a Passo

Um prisma oblíquo tem base quadrada de lado $5$ cm, aresta lateral de $10$ cm formando ângulo de $60^\circ$ com o plano da base. Determine seu volume e compare com o prisma reto de mesma base e aresta lateral como altura.

Passo um: a altura verdadeira é $h = 10 \cdot \sen 60^\circ = 10 \cdot \dfrac{\sqrt{3}}{2} = 5\sqrt{3}$ cm. Passo dois: a área da base é $25$ cm$^2$, logo o volume é $V = 25 \cdot 5\sqrt{3} = 125\sqrt{3}$ cm$^3$, aproximadamente $216{,}5$ cm$^3$. Passo três: se usássemos a aresta lateral como altura, obteríamos $250$ cm$^3$, um exagero de cerca de $15$ por cento. A inclinação reduz a altura efetiva, e é ela, não a aresta, que entra na fórmula do volume.

## Pontos-chave

- Princípio de Cavalieri: mesma altura e seções de mesma área em todo nível implicam volumes iguais.
- No prisma oblíquo, $h = l \cdot \sen\theta$, com $l$ a aresta lateral e $\theta$ seu ângulo com a base.
- Área lateral do oblíquo: perímetro da seção reta vezes a aresta lateral.
- Seção paralela às bases é congruente à base; a diagonal de uma face divide o bloco em dois prismas iguais.
- Maior segmento dentro da caixa é a diagonal do espaço $\sqrt{a^2+b^2+c^2}$.
- Sólidos semelhantes com razão $t$: áreas na razão $t^2$, volumes na razão $t^3$.

## Fontes

- DOLCE, Osvaldo; POMPEO, José Nicolau. Fundamentos de Matemática Elementar, volume 10: Geometria Espacial. São Paulo: Atual.
- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
