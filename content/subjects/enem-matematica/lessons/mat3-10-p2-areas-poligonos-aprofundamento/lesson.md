# 10.2 - Áreas de Polígonos (Aprofundamento)

## 1. Intuição e Cenário Real

Um terreno em forma de trapézio, a pipa de uma criança, o favo de mel hexagonal, a praça em forma de hexágono regular: as figuras desta parte são as que o ENEM mais cobra depois do retângulo e do triângulo. A boa notícia é que nenhuma fórmula nova precisa ser decorada às cegas: trapézio, losango, triângulo equilátero e hexágono regular se decompõem nas peças da parte anterior, e cada fórmula é apenas a decomposição escrita de forma compacta.

O fio condutor é sempre o mesmo: traçar uma diagonal, uma altura ou os segmentos do centro aos vértices, e somar áreas de triângulos e retângulos conhecidos. Quem domina o gesto de decompor resolve também figuras que não têm fórmula pronta, como um pentágono irregular ou um terreno de cinco lados, assunto da terceira parte.

![Polígono regular decomposto em triângulos a partir do centro, com apótema indicado](images/areas-poligonos.svg)

Nesta parte, deduzimos as áreas do trapézio, do losango e da pipa, do triângulo equilátero e do hexágono regular, e fechamos com a fórmula geral do polígono regular, metade do produto do perímetro pelo apótema, que unifica todas as anteriores.

## 2. Fundamentos Básicos

O **trapézio** é o quadrilátero com um par de lados paralelos, as bases maior $B$ e menor $b$, separadas pela altura $h$. Traçando uma diagonal, ele se divide em dois triângulos de mesma altura $h$, um de base $B$ e outro de base $b$. Somando as áreas, obtemos:

$$S = \frac{(B + b) \cdot h}{2}.$$

Em palavras: a área do trapézio é a média das bases multiplicada pela altura. Repare que o retângulo e o paralelogramo são casos particulares, com bases iguais, e a fórmula devolve base vezes altura, como devia. Os lados não paralelos não entram na conta, assim como o lado inclinado não entrava no paralelogramo; só a distância perpendicular entre as bases importa.

O **losango** é o paralelogramo de lados iguais, cujas diagonais $D$ e $d$ são perpendiculares e se cortam no ponto médio. As diagonais o dividem em quatro triângulos retângulos congruentes, ou, agrupando de dois em dois, em dois triângulos de base $D$ e altura $\dfrac{d}{2}$. A área resulta $S = \dfrac{D \cdot d}{2}$, metade do produto das diagonais. A mesma fórmula vale para a **pipa**, o quadrilátero de diagonais perpendiculares em que apenas uma delas é cortada ao meio pela outra, pois a decomposição em dois triângulos de mesma base continua válida.

O **triângulo equilátero** de lado $\ell$ tem altura $\dfrac{\ell\sqrt{3}}{2}$, como deduzimos nas relações métricas. Aplicando base vezes altura sobre dois, a área é $S = \dfrac{\ell^2\sqrt{3}}{4}$. O fator $\sqrt{3}$ é a assinatura das figuras com ângulos de $60^\circ$, e ele reaparecerá no hexágono regular, que é feito de triângulos equiláteros.

## 3. Aprofundamento Técnico e Mecanismos

O **hexágono regular** de lado $\ell$ se decompõe, a partir do centro, em seis triângulos equiláteros de lado $\ell$, pois o ângulo central de cada um é $60^\circ$ e os raios igualam o lado. A área é seis vezes a do triângulo equilátero: $S = 6 \cdot \dfrac{\ell^2\sqrt{3}}{4} = \dfrac{3\ell^2\sqrt{3}}{2}$. É a fórmula dos favos de mel, dos pisos hexagonais e das mesas em formato de hexágono que o ENEM adora comparar com retângulos de mesma área ou mesmo perímetro.

A fórmula geral do **polígono regular** unifica o raciocínio: ligando o centro aos vértices, o polígono se divide em triângulos congruentes, cada um com base igual ao lado e altura igual ao **apótema**, a distância perpendicular do centro a cada lado. Somando os triângulos, a área é metade do produto do perímetro pelo apótema: $S = \dfrac{P \cdot a_p}{2}$, em que $P$ é o perímetro e $a_p$ é o apótema. No hexágono regular, o apótema é a altura do triângulo equilátero, $\dfrac{\ell\sqrt{3}}{2}$, e a fórmula geral devolve $\dfrac{6\ell \cdot \ell\sqrt{3}/2}{2} = \dfrac{3\ell^2\sqrt{3}}{2}$, conferindo com a decomposição direta.

Conhecer as relações entre lado, raio e apótema dos polígonos regulares mais comuns economiza contas: no quadrado, o apótema é metade do lado; no hexágono regular, o raio iguala o lado e o apótema é $\dfrac{\ell\sqrt{3}}{2}$; no triângulo equilátero, o apótema é um terço da altura. Quando o enunciado fornece o apótema ou o raio em vez do lado, a fórmula do perímetro pelo apótema costuma ser o caminho mais curto, sem passar pelo lado.

Também é preciso saber recuperar medidas a partir da área: dado o trapézio e sua área, isola-se a altura ou uma das bases; dado o losango e uma diagonal, isola-se a outra; dado o hexágono e sua área, isola-se o lado extraindo a raiz no fim. A inversão algébrica é simples, mas exige cuidado com o fator um meio, que ao inverter vira multiplicação por dois, o ponto onde mais se erra sob pressão de tempo.

Um cuidado final é a leitura das medidas fornecidas em figuras com diagonais desenhadas: a diagonal do trapézio, por exemplo, não é altura nem base, e só entra na conta se o problema pedir a decomposição em triângulos com ângulos conhecidos. Da mesma forma, o lado do losango só é necessário quando as diagonais não foram dadas, caso em que ele se relaciona com elas por Pitágoras, pois metade de cada diagonal e o lado formam um triângulo retângulo. Identificar quais medidas são dados de trabalho e quais são apenas desenho evita substituir números na fórmula errada.

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM, trapézio aparece em terrenos, telhados e canais; losango, em pipas, placas e desenhos de piso; hexágono regular, em mesas, favos e comparações de área com retângulos. A questão típica fornece as medidas certas para uma das fórmulas, mas mistura uma medida inútil, como o lado inclinado do trapézio ou o lado do losango quando as diagonais já foram dadas, para testar se o aluno sabe o que entra na conta.

As pegadinhas são: esquecer o um meio no trapézio e no losango; usar a soma das bases sem dividir; confundir diagonal do losango com lado; aplicar a fórmula do hexágono com o raio no lugar do lado sem perceber que, no hexágono regular, eles são iguais, o que às vezes salva e às vezes confunde; e trocar apótema por raio na fórmula geral do polígono regular, superestimando a área.

Outra armadilha é a figura composta disfarçada de figura simples: um terreno que parece trapézio, mas tem um canto cortado, ou um hexágono formado por um retângulo e dois triângulos. Antes de aplicar qualquer fórmula, confira se a figura é exatamente aquela da fórmula; se não for, decomponha, que é o tema da próxima parte.

## 5. Exemplo Resolvido Passo a Passo

Um terreno em forma de trapézio tem bases de $30$ m e $20$ m, separadas por uma distância de $12$ m. Qual é a área do terreno? E qual é a área de uma pipa cujas diagonais medem $10$ cm e $6$ cm?

Passo um: a área do trapézio é a média das bases vezes a altura: $S = \dfrac{(30 + 20) \cdot 12}{2} = \dfrac{50 \cdot 12}{2} = 300$ metros quadrados. Repare que não precisamos dos lados inclinados do terreno; só as bases paralelas e a distância perpendicular entre elas entram na conta.

Passo dois: a pipa tem diagonais perpendiculares, então a área é metade do produto delas: $S = \dfrac{10 \cdot 6}{2} = 30$ centímetros quadrados. É a mesma fórmula do losango, porque a decomposição em dois triângulos de mesma base funciona nos dois casos. Esquecer o um meio entregaria $60$, o dobro, alternativa que certamente estaria entre as opções.

## Pontos-chave

- Trapézio: $S = \dfrac{(B + b) \cdot h}{2}$, a média das bases vezes a altura perpendicular entre elas.
- Losango e pipa, de diagonais perpendiculares: $S = \dfrac{D \cdot d}{2}$, metade do produto das diagonais.
- Triângulo equilátero de lado $\ell$: $S = \dfrac{\ell^2\sqrt{3}}{4}$; hexágono regular: $S = \dfrac{3\ell^2\sqrt{3}}{2}$.
- Polígono regular: $S = \dfrac{P \cdot a_p}{2}$, metade do perímetro vezes o apótema, sem trocar apótema por raio.
- No hexágono regular, raio iguala o lado e o apótema é $\dfrac{\ell\sqrt{3}}{2}$, altura do triângulo equilátero.

## Fontes

- DOLCE, Osvaldo; POMPEO, José Nicolau. Fundamentos de Matemática Elementar, volume 9: Geometria Plana. São Paulo: Atual.
- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- LIMA, Elon Lages; CARVALHO, Paulo Cezar Pinto; WAGNER, Eduardo; MORGADO, Augusto César. A Matemática do Ensino Médio, volume 2. Rio de Janeiro: SBM.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
