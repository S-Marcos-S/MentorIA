# 3.3 - Triângulos (Avançado)

## 1. Intuição e Cenário Real

Um topógrafo precisa da distância entre dois pontos separados por um rio, sem poder atravessá-lo. Ele mede uma base acessível na margem e os ângulos de visada para o ponto do outro lado; com trigonometria, calcula a distância inacessível. É o princípio da triangulação, usado em mapas, navegação, astronomia e no GPS: resolver triângulos, isto é, determinar lados e ângulos desconhecidos a partir de dados parciais.

Pitágoras resolve o triângulo retângulo, mas a maioria dos triângulos do mundo real não tem ângulo reto. Nesta parte avançada, apresentamos as duas leis que resolvem qualquer triângulo: a **lei dos senos**, que relaciona lados e ângulos opostos, e a **lei dos cossenos**, que generaliza Pitágoras para ângulos quaisquer. Completamos com fórmulas de área que dispensam a altura e com os triângulos especiais de ângulos notáveis.

O critério de escolha é simples: conhecendo um lado e dois ângulos, ou dois lados e um ângulo oposto a um deles, a lei dos senos trabalha; conhecendo dois lados e o ângulo compreendido, ou os três lados, é a lei dos cossenos.

![Diagrama de um triângulo com vértices A, B e C](images/leis.svg)

## 2. Fundamentos Básicos

A **lei dos senos** afirma que, num triângulo de lados $a$, $b$, $c$ opostos aos ângulos $\hat{A}$, $\hat{B}$, $\hat{C}$, vale $\dfrac{a}{\sen \hat{A}} = \dfrac{b}{\sen \hat{B}} = \dfrac{c}{\sen \hat{C}} = 2R$, onde $R$ é o raio da circunferência circunscrita ao triângulo. Cada lado é proporcional ao seno do ângulo oposto, com a mesma constante de proporcionalidade. É a ferramenta para achar um lado conhecendo outro lado e os ângulos, ou um ângulo conhecendo lados e outro ângulo.

A **lei dos cossenos** afirma que $a^2 = b^2 + c^2 - 2bc \cos \hat{A}$, e analogamente para os outros lados. Ela generaliza Pitágoras: se $\hat{A} = 90^\circ$, o cosseno é zero e recuperamos $a^2 = b^2 + c^2$; se o ângulo é agudo, o termo subtrai e o lado oposto encurta; se é obtuso, o cosseno é negativo, o termo soma e o lado oposto alonga. É também a fórmula que classifica o triângulo: o sinal do cosseno do maior ângulo decide entre acutângulo, retângulo e obtusângulo.

Para a área sem altura conhecida, há duas fórmulas. Com dois lados e o ângulo compreendido, $A = \dfrac{b \cdot c \cdot \sen \hat{A}}{2}$, pois a altura relativa a um lado é o outro lado vezes o seno do ângulo. Com os três lados, a **fórmula de Heron** usa o semiperímetro $p = \dfrac{a+b+c}{2}$ e dá $A = \sqrt{p(p-a)(p-b)(p-c)}$. Heron resolve a área de um terreno triangular medindo só os lados, sem precisar traçar altura no campo.

## 3. Aprofundamento Técnico e Mecanismos

Os **triângulos especiais** merecem memorização. No retângulo isósceles, de ângulos $45^\circ$, $45^\circ$ e $90^\circ$, a hipotenusa é o cateto vezes $\sqrt{2}$. No de ângulos $30^\circ$, $60^\circ$ e $90^\circ$, metade de um equilátero, a hipotenusa é o dobro do menor cateto, oposto aos $30^\circ$, e o maior cateto é o menor vezes $\sqrt{3}$. Um equilátero de lado $\ell$ tem altura $\dfrac{\ell\sqrt{3}}{2}$ e área $\dfrac{\ell^2\sqrt{3}}{4}$, resultados que aparecem em hexágonos, malhas triangulares e estruturas.

A **semelhança** de triângulos amplia o alcance: dois triângulos com ângulos respectivamente iguais têm lados proporcionais, com razão de semelhança $k$; perímetros guardam a mesma razão $k$ e áreas, a razão $k^2$. É o princípio das sombras proporcionais, das maquetes e dos mapas: medir a sombra de uma pessoa e a de um prédio, no mesmo instante, determina a altura do prédio por proporção. O caso mais usado é o AA, dois ângulos iguais bastam, pois o terceiro fica determinado pela soma de $180^\circ$.

Resolver um triângulo exige atenção ao caso ambíguo da lei dos senos: dados dois lados e um ângulo oposto a um deles, podem existir dois triângulos diferentes satisfazendo os dados, um com o ângulo agudo e outro com o suplementar obtuso, pois $\sen x = \sen(180^\circ - x)$. Em questões bem postas, o contexto ou um dado extra decide qual dos dois é o pretendido; ignorar a ambiguidade é fonte clássica de resposta incompleta.

As leis também se combinam com a circunferência circunscrita: como $a = 2R \sen \hat{A}$, um lado que é diâmetro implica ângulo oposto reto, e o raio circunscrito se calcula de qualquer par lado e ângulo oposto. Essa ponte entre triângulo e circunferência será aprofundada nos pontos notáveis, com o circuncentro.

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM, as leis dos senos e dos cossenos aparecem em distâncias inacessíveis, forças resultantes, trajetórias e terrenos, geralmente com ângulos notáveis e valores de seno e cosseno fornecidos ou conhecidos. A primeira decisão é escolher a lei certa pelos dados: lado e ângulo oposto conhecidos pedem senos; ângulo compreendido entre dois lados conhecidos pede cossenos.

As pegadinhas incluem aplicar Pitágoras em triângulo não retângulo, esquecer o termo $-2bc \cos \hat{A}$ ou errar seu sinal com ângulo obtuso, e usar a lei dos senos com ângulo que não é oposto ao lado da fração. Na área por Heron, o erro típico é usar o perímetro no lugar do semiperímetro. Na semelhança, é aplicar a razão $k$ às áreas, quando o correto é $k^2$: dobrar os lados quadruplica a área.

Também cai a leitura de ângulos de elevação e depressão, em que o triângulo se forma entre o observador, o objeto e sua projeção no solo. Desenhar a situação, marcar o ângulo reto com o solo e identificar hipotenusa e catetos antes de qualquer fórmula evita a maioria dos erros de modelagem.

Um refinamento importante é o das razões trigonométricas no triângulo retângulo como caso particular das leis gerais. Seno, cosseno e tangente de um ângulo agudo são razões entre lados, e a lei dos senos, aplicada ao triângulo retângulo, reproduz a definição de seno, pois a hipotenusa é o diâmetro da circunferência circunscrita. Ver as fórmulas como uma família única, e não como receitas isoladas, facilita escolher a ferramenta certa e conferir resultados por caminhos diferentes.

Também é útil estimar ordens de grandeza antes de calcular. Num triângulo, o maior lado está oposto ao maior ângulo, e lados proporcionais aos senos dos ângulos opostos permitem prever se um resultado é plausível. Se o cálculo entrega um lado menor que o oposto a um ângulo menor, algo está errado. Essa conferência qualitativa, rápida e sem conta, captura erros de sinal, de correspondência e de escolha de fórmula antes da resposta final.

## 5. Exemplo Resolvido Passo a Passo

Dois lados de um terreno triangular medem $8$ m e $5$ m e formam ângulo de $60^\circ$ entre si. Calcule o terceiro lado e a área do terreno. Depois, num segundo triângulo, um lado de $10$ m é oposto a um ângulo de $30^\circ$; qual é o raio da circunferência circunscrita?

Passo um: conhecemos dois lados e o ângulo compreendido, caso da lei dos cossenos: $a^2 = 8^2 + 5^2 - 2 \cdot 8 \cdot 5 \cdot \cos 60^\circ = 64 + 25 - 80 \cdot \dfrac{1}{2} = 89 - 40 = 49$, logo $a = 7$ m. Passo dois: a área pelos dois lados e o ângulo compreendido é $A = \dfrac{8 \cdot 5 \cdot \sen 60^\circ}{2} = 20 \cdot \dfrac{\sqrt{3}}{2} = 10\sqrt{3}$ m², aproximadamente $17{,}3$ m². Passo três: pela lei dos senos, $\dfrac{10}{\sen 30^\circ} = 2R$, ou seja, $\dfrac{10}{1/2} = 20 = 2R$ e $R = 10$ m.

O exemplo mostra o critério de escolha em ação: ângulo compreendido chamou a lei dos cossenos e a área com seno; lado e ângulo oposto chamaram a lei dos senos, que ainda entregou o raio circunscrito. Identificar o padrão dos dados é metade da resolução.

Como síntese, o triângulo avançado é um objeto completamente resolvível: dados três elementos adequados, entre lados e ângulos, todos os demais ficam determinados, e a área acompanha por Heron ou pelo seno do ângulo compreendido. Essa determinabilidade é o que torna a triangulação possível e explica por que medições de ângulos, fáceis de fazer à distância, substituem medições diretas de comprimento em topografia e astronomia.

Como fechamento, vale montar um quadro de revisão do triângulo com classificação, soma dos ângulos, desigualdade triangular, congruência, área, Pitágoras e as leis dos senos e dos cossenos, indicando ao lado de cada item o padrão de dados que o aciona. Em prova, reconhecer o padrão é a etapa que decide a questão; a conta, depois disso, costuma ser curta. Revisar por padrões de dados, e não só por fórmulas isoladas, é o que transforma conhecimento em velocidade.

Nesta parte, o foco foi o nível avançado: leis dos senos e dos cossenos, Heron, especiais e semelhança.

## Pontos-chave

- Lei dos senos: $\dfrac{a}{\sen \hat{A}} = \dfrac{b}{\sen \hat{B}} = \dfrac{c}{\sen \hat{C}} = 2R$.
- Lei dos cossenos: $a^2 = b^2 + c^2 - 2bc \cos \hat{A}$, generalização de Pitágoras.
- Área com ângulo compreendido: $A = \dfrac{b \cdot c \cdot \sen \hat{A}}{2}$; Heron usa o semiperímetro.
- Especiais: $45^\circ$-$45^\circ$-$90^\circ$ com $\sqrt{2}$; $30^\circ$-$60^\circ$-$90^\circ$ com dobro e $\sqrt{3}$.
- Semelhança: lados e perímetros na razão $k$, áreas na razão $k^2$; cuidado com o caso ambíguo dos senos.

## Fontes

- DOLCE, Osvaldo; POMPEU, José Nicolau. Fundamentos de Matemática Elementar, volume 9: Geometria Plana. São Paulo: Atual.
- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
