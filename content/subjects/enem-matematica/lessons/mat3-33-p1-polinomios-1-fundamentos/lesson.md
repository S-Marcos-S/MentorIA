# 33.1 - Polinômios 1 (Fundamentos)

## 1. Intuição e Cenário Real

O custo de produzir $x$ peças pode ser $C(x)=2x^3-5x^2+40x+1000$: um termo cúbico de escala, um quadrático de ajuste, um linear por peça e um fixo. Expressões assim, somas de potências naturais da variável multiplicadas por coeficientes, são polinômios, a linguagem algébrica mais versátil do ensino médio. Funções afins e quadráticas são apenas os graus um e dois dessa família infinita.

![Gráfico de função polinomial cruzando o eixo horizontal nas raízes](images/polinomios-1-fundamentos.svg)

Um polinômio na variável $x$ é uma expressão da forma $P(x)=a_nx^n+a_{n-1}x^{n-1}+\cdots+a_1x+a_0$, com coeficientes reais e expoentes naturais. Cada parcela $a_kx^k$ é um termo; $a_0$ é o termo independente. Não entram raízes da variável, expoentes negativos ou fracionários nem a variável no denominador: $x^{-1}$, $\sqrt{x}$ e $\frac{1}{x+1}$ não são polinômios.

Nesta primeira parte, fixamos o vocabulário: grau, coeficiente dominante, valor numérico, raiz, polinômio identicamente nulo e igualdade entre polinômios. É a gramática sobre a qual operações, divisões e equações serão construídas nas partes seguintes.


## 2. Fundamentos Básicos

O grau de um polinômio não nulo é o maior expoente com coeficiente diferente de zero, e esse coeficiente é o coeficiente dominante. Em $P(x)=3x^4-2x+7$, o grau é $4$, o coeficiente dominante é $3$ e o termo independente é $7$. Um polinômio constante não nulo tem grau zero; o polinômio identicamente nulo, com todos os coeficientes zero, não tem grau definido. Termos que faltam têm coeficiente zero, e escrever o polinômio completo, com todos os graus, evita erros nas operações.

O valor numérico $P(a)$ é o resultado de substituir $x$ por $a$ e calcular. Para $P(x)=x^2-5x+6$, $P(4)=16-20+6=2$ e $P(0)=6$, que é sempre o termo independente. Substituir com parênteses é essencial quando $a$ é negativo: $P(-2)$ em $x^2-3x$ é $4+6=10$, e não $4-6$. O valor numérico é a ponte entre o polinômio como expressão e a função polinomial como regra de cálculo.

Uma raiz de $P$ é um número $r$ com $P(r)=0$. Graficamente, as raízes reais são as abscissas onde o gráfico da função polinomial cruza ou toca o eixo $x$. Um polinômio de grau $n$ tem no máximo $n$ raízes reais distintas, fato que organiza a busca por soluções: achadas $n$ raízes, não há outras. Raiz também se chama zero do polinômio ou da função associada.

Dois polinômios são iguais, ou idênticos, quando têm os mesmos coeficientes nos mesmos graus, o que equivale a assumirem os mesmos valores para todo $x$. Assim, $ax^2+bx+c$ idêntico a $2x^2-3x+5$ força $a=2$, $b=-3$ e $c=5$. Essa identidade de coeficientes é a ferramenta para determinar parâmetros desconhecidos a partir de uma igualdade válida para todo $x$.

Um aprofundamento útil é a relação entre raízes e fatoração já neste nível: se $r$ é raiz de $P$, então $P(x)=(x-r)Q(x)$ para algum polinômio $Q$ de grau uma unidade menor. Essa afirmação, que provaremos com a divisão, explica por que o número de raízes reais distintas não passa do grau: cada raiz consome um fator linear e um grau do polinômio.


[[interactive:int-1]]

## 3. Aprofundamento Técnico e Mecanismos

O polinômio identicamente nulo é o que vale zero para todo $x$, e isso acontece se, e somente se, todos os coeficientes são zero. Daí o método clássico: se $(a-2)x^2+(b+1)x+(c-5)$ é identicamente nulo, então $a=2$, $b=-1$ e $c=5$. Atenção à diferença entre ser identicamente nulo e ter raízes: $x^2-5x+6$ se anula em $2$ e $3$, mas não é o polinômio nulo.

A soma dos coeficientes de $P$ é $P(1)$, pois substituir $x=1$ anula os expoentes. A soma alternada, com sinais trocados nos graus ímpares, é $P(-1)$. Esses dois valores aparecem em questões de coeficientes de expansões como $(x+1)^n$ ou $(2x-1)^5$, em que expandir tudo seria trabalhoso: basta avaliar em $1$ ou $-1$. É um dos truques mais econômicos da álgebra escolar.

O comportamento do gráfico nas extremidades é governado pelo termo dominante $a_nx^n$: para $|x|$ grande, ele vence todos os outros termos. Se $n$ é par, os dois lados vão para o mesmo infinito, cujo sinal é o de $a_n$; se $n$ é ímpar, os lados vão para infinitos opostos. Isso explica por que toda função polinomial de grau ímpar tem pelo menos uma raiz real: o gráfico vem de um infinito e vai para o outro, cruzando o eixo.

Também convém classificar pelo número de termos: monômio tem um termo, binômio tem dois, trinômio tem três. E registrar que coeficientes podem ser quaisquer reais, inclusive irracionais, sem que isso afete grau ou operações. O que define o polinômio é a estrutura das potências, não a natureza dos coeficientes.

Também convém distinguir polinômio de função polinomial e de equação polinomial. O polinômio é a expressão; a função é a regra que a cada $x$ associa $P(x)$, com gráfico no plano; a equação é a pergunta $P(x)=0$. As três linguagens falam do mesmo objeto, e transitar entre elas, do gráfico para a raiz e da raiz para o fator, é a habilidade que o bloco inteiro treina.

Na leitura de gráficos, o termo independente é o ponto onde a curva cruza o eixo $y$, as raízes reais são os cruzamentos com o eixo $x$ e o coeficiente dominante com o grau decide as extremidades. Com esses três dados já se esboça o comportamento qualitativo de qualquer função polinomial, antes de qualquer tabela de valores.

Um exercício de leitura que vale treinar é reconstruir informações do gráfico: cruzamentos com os eixos, extremidades e número máximo de raízes reais. Um polinômio de grau quatro com coeficiente dominante positivo e termo independente negativo, por exemplo, cruza o eixo $y$ abaixo da origem e sobe dos dois lados, o que já garante raízes reais de sinais opostos. Essa leitura qualitativa antecipa a estrutura da resposta.


[[interactive:int-2]]

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM, polinômios aparecem como modelos: custo, lucro, volume, trajetória, crescimento. A questão pede o valor numérico num ponto, o grau do modelo, uma raiz com significado no contexto ou um coeficiente determinado por uma condição. Traduzir o enunciado para $P(a)$ ou $P(r)=0$ costuma ser metade da resolução.

As pegadinhas: contar como grau um expoente cujo coeficiente é zero; esquecer que $P(0)$ é o termo independente; errar sinais ao substituir valores negativos; e confundir raiz do polinômio com coeficiente. Outra armadilha é a expressão que parece polinômio mas tem variável no denominador ou sob raiz, cobrada em questões de classificação.

Também aparece a soma dos coeficientes disfarçada: pedir a soma dos coeficientes de um polinômio expandido é pedir $P(1)$, e quem expande tudo perde tempo e erra contas. Reconhecer o atalho é parte da habilidade que a prova mede.

Por fim, um cuidado de linguagem: dizer que um polinômio tem grau $n$ exige coeficiente dominante não nulo, e parâmetros em problemas podem anular esse coeficiente e derrubar o grau. Questões que perguntam para quais valores de $k$ a expressão é do segundo grau cobram exatamente isso: o coeficiente de $x^2$ precisa ser diferente de zero.

Também é importante o valor numérico em expressões com parâmetro: se $P(2)=5$ para $P(x)=x^2+kx+1$, então $4+2k+1=5$ e $k=0$. Problemas assim, em que uma condição sobre um valor determina o coeficiente desconhecido, são a forma mais simples de equação sobre parâmetros e aparecem em todos os níveis da prova.


## 5. Exemplo Resolvido Passo a Passo

Seja $P(x)=2x^3-3x^2-11x+6$. Determine o grau, o coeficiente dominante, $P(0)$, $P(1)$ e verifique se $3$ é raiz. Passo um: o maior expoente com coeficiente não nulo é $3$, com coeficiente dominante $2$; o termo independente é $6$, logo $P(0)=6$. Passo dois: $P(1)=2-3-11+6=-6$, que também é a soma dos coeficientes.

Passo três: $P(3)=2\cdot27-3\cdot9-33+6=54-27-33+6=0$. Portanto $3$ é raiz de $P$, e o gráfico da função cruza o eixo $x$ em $(3,0)$. Como o grau é três, restam no máximo duas outras raízes reais, que as técnicas de fatoração das próximas partes vão encontrar sem tentativa cega.


[[interactive:int-3]]

## Pontos-chave

- Polinômio: soma de termos $a_kx^k$ com expoentes naturais; sem variável em denominador ou radical.
- Grau é o maior expoente com coeficiente não nulo; o coeficiente desse termo é o dominante.
- $P(0)$ é o termo independente, $P(1)$ é a soma dos coeficientes e $P(-1)$ é a soma alternada.
- Raiz $r$ satisfaz $P(r)=0$; grau $n$ admite no máximo $n$ raízes reais distintas.
- Identidade de polinômios equivale a coeficientes correspondentes iguais, grau a grau.

## Fontes

- IEZZI, Gelson et al. Fundamentos de Matemática Elementar. São Paulo: Atual.
- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
