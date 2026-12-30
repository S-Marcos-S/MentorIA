# 2.3 - Noções Primitivas de Geometria Plana (Avançado)

## 1. Intuição e Cenário Real

Sobre a superfície da Terra, a rota mais curta entre dois aeroportos distantes não é uma linha reta no mapa plano, e sim um arco sobre a esfera. Dois aviões que voam sempre para o norte, partindo de pontos diferentes do equador, acabam se encontrando no polo, embora suas rotas parecessem paralelas. A geometria do plano, com seu postulado das paralelas, não descreve a superfície curva do planeta: é um modelo, excelente para folhas e terrenos pequenos, mas um modelo.

Nesta parte avançada, olhamos para a estrutura lógica da geometria: o método axiomático criado por Euclides, o papel dos postulados, a polêmica histórica em torno do postulado das paralelas e o nascimento das geometrias não euclidianas. Também refinamos contagens com pontos colineares e a leitura crítica de figuras, habilidades que o ENEM cobra em questões de interpretação e modelagem.

Entender que a geometria é um sistema construído sobre escolhas iniciais muda a relação com a matéria: cada teorema é consequência dos axiomas, e trocar um axioma produz outra geometria, coerente e útil em outro contexto.

![Diagrama com plano e reta ilustrando o método axiomático da geometria](images/axiomas.svg)

## 2. Fundamentos Básicos

Nos **Elementos**, escritos por volta de 300 a.C., Euclides organizou a geometria a partir de definições, noções comuns e cinco postulados. Desses, os quatro primeiros são curtos e evidentes: traçar uma reta entre dois pontos, prolongar um segmento, traçar um círculo com centro e raio dados e a igualdade dos ângulos retos. O quinto, o **postulado das paralelas**, é longo e menos evidente: em linguagem moderna, por um ponto fora de uma reta passa uma única paralela a ela.

Um sistema axiomático bem construído busca três qualidades. **Consistência**: nenhum teorema contradiz outro. **Independência**: nenhum axioma decorre dos demais, ou ele seria desnecessário. **Simplicidade**: poucos axiomas, claros e intuitivos. Durante dois mil anos, matemáticos tentaram demonstrar o quinto postulado a partir dos outros quatro, suspeitando que ele fosse um teorema disfarçado. Todas as tentativas falharam, e hoje sabemos por quê: ele é independente.

No século XIX, Lobachevsky, Bolyai e Riemann mostraram que negar o quinto postulado gera geometrias novas e consistentes. Na **geometria hiperbólica**, por um ponto fora da reta passam infinitas paralelas; na **geometria esférica**, não passa nenhuma, pois os círculos máximos sempre se encontram, como os meridianos nos polos. Nessas geometrias, a soma dos ângulos de um triângulo deixa de ser $180^\circ$: é menor na hiperbólica e maior na esférica.

## 3. Aprofundamento Técnico e Mecanismos

A independência do postulado das paralelas tem consequência prática para o estudante: resultados como a soma dos ângulos internos do triângulo ser $180^\circ$, a existência de retângulos e a semelhança de figuras com tamanhos diferentes dependem dele. Numa esfera, não existem retângulos com quatro ângulos retos nem figuras semelhantes de tamanhos distintos com os mesmos ângulos. Saber de onde cada resultado vem ajuda a não aplicá-lo fora do contexto, como em mapas de grandes regiões.

Nas contagens com pontos, o método geral é contar pares e descontar repetições causadas por colinearidades. Com $n$ pontos sem três colineares, o número de retas determinadas é $\dfrac{n(n-1)}{2}$ e o de triângulos com vértices neles é $\dfrac{n(n-1)(n-2)}{6}$. Se $k$ pontos são colineares, os triângulos formados só por eles são degenerados e devem ser subtraídos, assim como as retas repetidas. Por exemplo, com $8$ pontos, $4$ deles colineares e sem outro alinhamento, os triângulos são $\dfrac{8 \cdot 7 \cdot 6}{6} - \dfrac{4 \cdot 3 \cdot 2}{6} = 56 - 4 = 52$.

Também é avançado ler uma figura com olhar crítico: o desenho é uma representação, não a prova. Comprimentos que parecem iguais podem não ser, ângulos que parecem retos precisam da marca ou do enunciado, e pontos que parecem colineares podem não estar. Em questões bem feitas, tudo o que importa está dito no texto ou marcado na figura; o resto é intuição que precisa ser confirmada.

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM cobra esse nível em questões de modelagem: rotas aéreas sobre a esfera, projeções cartográficas que deformam áreas e ângulos, e a ideia de que um mapa plano nunca representa fielmente toda a superfície terrestre. A alternativa correta costuma reconhecer o limite do modelo plano, enquanto as erradas tratam o mapa como cópia perfeita da realidade.

Outra cobrança é a contagem com alinhamentos: postes, árvores plantadas em fileiras, estrelas e vértices de malhas. A pegadinha é aplicar a fórmula dos pares sem descontar os pontos colineares, contando a mesma reta várias vezes ou aceitando triângulos degenerados, com os três vértices alinhados e área zero. Sempre pergunte: há pontos colineares? Há casos degenerados para excluir?

Há ainda pegadinhas de linguagem lógica: confundir postulado com teorema, achar que axioma é algo provado, ou supor que a geometria euclidiana é a única possível. E atenção às afirmações absolutas com sempre e nunca: basta um contraexemplo, como um triângulo esférico com três ângulos retos, para derrubar a alternativa.

A história do quinto postulado também ensina algo sobre demonstrações por absurdo. Vários matemáticos tentaram prová-lo supondo sua negação e procurando uma contradição; em vez de contradição, encontraram teoremas estranhos, mas coerentes, que depois se revelaram os primeiros resultados da geometria hiperbólica. Saccheri, no século XVIII, chegou muito perto e recuou por achar os resultados repugnantes à natureza da linha reta. A lição é que estranheza não é contradição: só a lógica decide o que um sistema de axiomas permite ou proíbe.

Hoje, as geometrias não euclidianas têm aplicações concretas. A geometria esférica orienta navegação e astronomia; a hiperbólica aparece em modelos de redes e em certas descrições do espaço-tempo; e a geometria de Riemann é a linguagem da relatividade geral de Einstein, em que a gravidade é descrita como curvatura do espaço-tempo. O postulado que parecia um detalhe escolar acabou sendo uma pergunta sobre a forma do próprio universo, respondida por observação, não por intuição.

## 5. Exemplo Resolvido Passo a Passo

Um terreno tem $10$ marcos, dos quais $4$ estão alinhados sobre uma mesma cerca reta, sem nenhum outro alinhamento entre os marcos. Quantos triângulos distintos têm vértices nesses marcos? Quantas retas distintas eles determinam?

Passo um: sem o alinhamento, os triângulos seriam $\dfrac{10 \cdot 9 \cdot 8}{6} = 120$. Passo dois: os triângulos com os três vértices entre os $4$ alinhados são degenerados, em número de $\dfrac{4 \cdot 3 \cdot 2}{6} = 4$, e devem sair: restam $120 - 4 = 116$ triângulos. Passo três: as retas pelos pares de marcos seriam $\dfrac{10 \cdot 9}{2} = 45$, mas os $\dfrac{4 \cdot 3}{2} = 6$ pares dos alinhados definem uma só reta, um excesso de $5$: restam $45 - 5 = 40$ retas distintas.

O método é sempre o mesmo: contar como se não houvesse alinhamento e descontar o que o alinhamento degenera ou repete. É a combinatória trabalhando a serviço da geometria, com os postulados garantindo que cada par define uma única reta e cada trio não colinear, um único triângulo.

Há ainda uma distinção fina entre modelo e realidade que atravessa toda a matemática aplicada. A geometria euclidiana não é verdadeira ou falsa em si: ela é um sistema dedutivo cujas conclusões valem sempre que suas hipóteses são satisfeitas. A pergunta empírica é outra: qual geometria descreve melhor o espaço físico em cada escala? Para uma folha de papel e para um terreno, a euclidiana é mais que suficiente; para rotas intercontinentais, a esférica; para o espaço-tempo em presença de grandes massas, a de Riemann. Escolher o modelo certo para a escala do problema é parte da competência que o ENEM avalia ao contextualizar a matemática.

Essa visão também protege contra um erro comum de leitura: supor que um resultado demonstrado num contexto vale automaticamente em outro. A soma dos ângulos de um triângulo desenhado sobre um globo, sobre uma sela ou sobre uma folha são três respostas diferentes para a mesma pergunta, porque as superfícies têm curvaturas diferentes. Antes de aplicar um teorema, vale perguntar em que geometria, e sob quais hipóteses, ele foi demonstrado. É o mesmo cuidado de conferir as condições de validade de uma fórmula em álgebra ou em física.

Como síntese do tópico, as noções primitivas mostram que a matemática começa com escolhas explícitas e avança por deduções controladas. Ponto, reta e plano, os postulados de existência, determinação, inclusão e paralelas: com esse pequeno conjunto de acordos iniciais, constrói-se toda a geometria plana que será usada nos próximos tópicos, dos triângulos às circunferências e às áreas.

Nesta parte, o foco foi o olhar avançado: método axiomático, geometrias não euclidianas e contagens com colineares.

## Pontos-chave

- Método axiomático: axiomas aceitos sem prova geram teoremas por demonstração.
- O quinto postulado de Euclides é independente dos demais: não pode ser demonstrado.
- Geometrias não euclidianas: hiperbólica com infinitas paralelas, esférica com nenhuma.
- Soma dos ângulos do triângulo igual a $180^\circ$ depende do postulado das paralelas.
- Contagens com colineares: contar os pares ou trios e descontar repetições e degenerados.

## Fontes

- EUCLIDES. Os Elementos. Tradução de Irineu Bicudo. São Paulo: Editora Unesp.
- DOLCE, Osvaldo; POMPEU, José Nicolau. Fundamentos de Matemática Elementar, volume 9: Geometria Plana. São Paulo: Atual.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
