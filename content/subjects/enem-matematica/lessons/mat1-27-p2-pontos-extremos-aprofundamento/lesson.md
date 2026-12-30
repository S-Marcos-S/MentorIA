# 27.2 - Função Quadrática: Pontos Extremos — Aprofundamento e Otimização

## 1. Intuição e Cenário Real

Um agricultor tem sessenta metros de cerca e um muro reto no fundo do terreno. Ele quer fechar um retângulo encostado no muro, gastando cerca em apenas três lados, e pergunta qual formato entrega a maior área de plantio. Se fizer um retângulo muito comprido e estreito, a área encolhe. Se fizer um retângulo muito largo e raso, a área também encolhe. Entre esses dois extremos existe um formato ideal, e encontrá-lo não exige testar todas as medidas: a área, escrita em função de um dos lados, é uma função quadrática, e o formato ideal corresponde ao vértice da parábola.

O mesmo padrão aparece em quase toda decisão de otimização. Uma loja que aumenta o preço de um produto ganha mais por unidade, mas vende menos unidades; o lucro sobe, atinge um pico e depois cai. Uma bola lançada para cima ganha altura, para por um instante no topo e desce; a altura máxima ocorre no meio do voo. Uma fábrica que produz demais paga horas extras e desperdício; que produz de menos, dilui mal os custos fixos; o custo por unidade tem um ponto de mínimo. Em todos esses cenários, duas forças opostas se equilibram, e o equilíbrio matemático é o **ponto extremo** da parábola.

Nesta parte de aprofundamento, o objetivo é transformar essa intuição em método. Você vai aprender a **modelar** a situação, isto é, traduzir o enunciado para uma função quadrática de uma variável; a localizar o vértice com as fórmulas $x_v = -\frac{b}{2a}$ e $y_v = f(x_v)$; a interpretar separadamente o que cada coordenada responde; e a conferir se o vértice pertence ao domínio viável do problema, pois preço negativo, tempo negativo ou lado maior que a cerca disponível não fazem sentido, mesmo que a álgebra os produza.

## 2. Fundamentos Básicos

Toda função quadrática tem a forma $f(x) = ax^2 + bx + c$, com $a \neq 0$. O sinal de $a$ decide a concavidade: se $a > 0$, a parábola abre para cima e o vértice é ponto de **mínimo**; se $a < 0$, abre para baixo e o vértice é ponto de **máximo**. Antes de qualquer conta, esse sinal já diz se o problema tem máximo ou mínimo, e serve como conferência final: se o enunciado pede lucro máximo e a sua função ficou com $a > 0$, algo foi montado ao contrário.

As coordenadas do vértice são $x_v = -\frac{b}{2a}$ e $y_v = -\frac{\Delta}{4a}$, em que $\Delta = b^2 - 4ac$. Na prática, quase sempre é mais rápido calcular $x_v$ e depois substituir na função para obter $y_v = f(x_v)$, porque a substituição usa a função original e evita decorar a segunda fórmula. Guarde a leitura de cada coordenada: $x_v$ responde **onde** o extremo acontece, na unidade da variável de decisão, como metros, reais de preço, unidades produzidas ou segundos; $y_v$ responde **quanto** vale o extremo, na unidade do objetivo, como metros quadrados de área, reais de lucro ou metros de altura. Confundir as duas é a pegadinha mais comum do tema, pois as alternativas costumam oferecer $x_v$ quando a pergunta pede $y_v$, e vice-versa.

A simetria explica por que a fórmula funciona. Quando a função tem raízes $x_1$ e $x_2$, o eixo de simetria passa exatamente no meio delas, de modo que $x_v = \frac{x_1 + x_2}{2}$. Num lançamento, por exemplo, as raízes são o instante da saída e o instante da chegada ao solo; o topo ocorre no instante médio. Num problema de lucro, as raízes são os pontos de equilíbrio, em que o lucro é zero; a quantidade mais lucrativa fica no meio do intervalo lucrativo.

Por fim, o domínio importa: lados são positivos, quantidades são inteiras e não negativas, tempos vão do lançamento à queda. Se o vértice cair fora do intervalo permitido, o extremo válido estará numa das bordas, e não no vértice.

## 3. Aprofundamento Técnico e Mecanismos

O mecanismo central é a **modelagem em uma variável**. Quase todo enunciado de otimização traz duas grandezas ligadas por uma restrição: perímetro fixo liga comprimento e largura; preço e quantidade vendida se ligam por uma relação de demanda; receita é preço vezes quantidade e lucro é receita menos custo. O passo decisivo é usar a restrição para eliminar uma das grandezas e escrever o objetivo como função de uma só variável. Só então a função quadrática aparece e o vértice pode ser calculado.

No problema da cerca encostada no muro, chamando de $x$ cada lado perpendicular ao muro, sobram $60 - 2x$ metros para o lado paralelo. A área fica $A(x) = x(60 - 2x) = -2x^2 + 60x$. Como $a = -2 < 0$, há máximo em $x_v = -\frac{60}{2 \cdot (-2)} = 15$ metros, com lado paralelo de $30$ metros e área máxima $A(15) = 450$ metros quadrados. Repare que o retângulo ótimo não é um quadrado: com muro ajudando, o lado paralelo fica com o dobro do perpendicular. Já sem muro, com perímetro fixo fechando os quatro lados, o ótimo é o quadrado, porque a restrição muda e a função muda junto.

No lucro, o mecanismo é o produto de duas tendências opostas. Se uma empresa vende $x$ unidades com lucro modelado por $L(x) = -2x^2 + 120x - 1000$, em reais, o termo quadrático negativo representa o custo crescente de produzir e vender cada vez mais, o termo linear representa a margem inicial e o termo constante é o custo fixo. O vértice fica em $x_v = -\frac{120}{2 \cdot (-2)} = 30$ unidades, e o lucro máximo é $L(30) = -1800 + 3600 - 1000 = 800$ reais. As raízes, $x = 10$ e $x = 50$, são os pontos de equilíbrio: abaixo de dez unidades o custo fixo domina e há prejuízo; acima de cinquenta, o custo marginal domina e o prejuízo volta.

![Diagrama de otimização com parábola, vértice e retângulo de área máxima](images/pontos-extremos.webp)

No lançamento, a altura segue $h(t) = -5t^2 + v_0 t + h_0$, em que o coeficiente $-5$ aproxima metade da aceleração da gravidade, $v_0$ é a velocidade inicial e $h_0$ é a altura de partida. O topo ocorre em $t_v = \frac{v_0}{10}$ e a altura máxima é $h(t_v)$. Se a altura inicial não é zero, como num salto de um trampolim ou num projétil lançado de um prédio, o termo constante desloca a parábola para cima sem mudar o instante do topo, porque $x_v$ depende só de $a$ e de $b$.

Quando o objetivo é minimizar, a estrutura é a mesma com concavidade para cima. Um custo $C(x) = x^2 - 40x + 900$ tem mínimo em $x_v = 20$, com custo mínimo $C(20) = 500$. Economicamente, produzir pouco desperdiça a estrutura fixa e produzir muito encarece a operação; o vértice é o ponto de maior eficiência.

Três refinamentos completam o método: **unidades e escala** (volte à unidade pedida), **inteiros** (se $x_v$ for fracionário contando produtos, compare os vizinhos inteiros) e **bordas do domínio** (vértice fora da faixa permitida, avalie as bordas).

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM raramente entrega a função pronta. Ele descreve a cerca, a loja, o lançamento ou a produção e espera que você monte a quadrática. Por isso, a leitura deve caçar três informações: qual é a variável de decisão, qual é a restrição que liga as grandezas e qual extremo a pergunta pede, o onde ou o quanto. Sublinhar essas três coisas antes de calcular evita a maioria dos erros.

A primeira pegadinha é responder $x_v$ quando se pede o valor máximo, ou $y_v$ quando se pede a medida, o preço ou o instante ótimo. A segunda é montar a área ou o lucro sem usar a restrição, tratando as duas grandezas como independentes. A terceira é esquecer que a cerca encostada no muro cobre três lados, e não quatro, o que muda a função e o resultado. A quarta é ignorar o domínio: aceitar lado negativo, quantidade fracionária de produtos ou vértice fora da faixa permitida. A quinta é trocar o sinal na fórmula, calculando $\frac{b}{2a}$ em vez de $-\frac{b}{2a}$, erro que costuma gerar um valor simétrico e plausível, presente nas alternativas. Por fim, desconfie de alternativas com o dobro ou a metade da sua resposta: elas costumam nascer de esquecer o fator dois da fórmula ou de confundir lado com perímetro.

## 5. Exemplo Resolvido Passo a Passo

Um feirante vende um produto a dez reais e vende cem unidades por dia. Para cada real de aumento no preço, ele vende cinco unidades a menos. Qual preço maximiza a receita diária, e qual é essa receita máxima?

Passo um, modelar. Chamando de $p$ o preço em reais, a quantidade vendida é $q = 100 - 5(p - 10) = 150 - 5p$, válida enquanto $q$ for positiva, ou seja, para $p$ menor que trinta reais. A receita é preço vezes quantidade: $R(p) = p(150 - 5p) = -5p^2 + 150p$.

Passo dois, localizar o vértice. Como $a = -5 < 0$, a receita tem máximo em $p_v = -\frac{150}{2 \cdot (-5)} = 15$ reais, que está dentro do domínio viável.

Passo três, calcular o valor extremo e interpretar. A receita máxima é $R(15) = -5 \cdot 225 + 150 \cdot 15 = -1125 + 2250 = 1125$ reais por dia, vendendo $q = 150 - 75 = 75$ unidades. Conferindo com o preço atual: a dez reais, a receita é de mil reais; a quinze, sobe para mil cento e vinte e cinco; a vinte, vendendo cinquenta unidades, volta a mil. O pico está mesmo no meio do caminho, como manda a simetria da parábola. Se a pergunta pedisse apenas o preço ótimo, a resposta seria quinze reais; se pedisse a receita máxima, mil cento e vinte e cinco reais. Separar o onde do quanto é o que fecha a questão.

## Pontos-chave

- O sinal de $a$ decide: positivo, mínimo; negativo, máximo.
- $x_v = -\frac{b}{2a}$ diz onde o extremo ocorre; $y_v = f(x_v)$ diz quanto ele vale.
- Modelar é usar a restrição para escrever o objetivo em uma só variável.
- Área, lucro, receita e altura máxima são vértices de parábolas montadas do contexto.
- Confira o domínio viável, os inteiros vizinhos e as bordas do intervalo.
- Teste um valor vizinho do vértice para validar a conta.

## Fontes

- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson et al. Fundamentos de Matemática Elementar: Conjuntos e Funções. São Paulo: Atual.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
