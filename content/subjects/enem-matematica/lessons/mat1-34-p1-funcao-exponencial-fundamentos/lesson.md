# 34.1 - Função Exponencial (Fundamentos)

## 1. Intuição e Cenário Real

Imagine uma cultura com $500$ bactérias que dobra de quantidade a cada hora. Depois de uma hora, são $1000$; depois de duas, $2000$; depois de três, $4000$. Repare que o aumento não é sempre o mesmo: primeiro a cultura ganha $500$ bactérias, depois ganha $1000$, depois ganha $2000$. O que se repete não é uma soma, e sim uma **multiplicação pelo mesmo fator**, no caso, multiplicar por $2$ a cada hora.

Esse comportamento aparece em crescimento de populações, juros compostos, decaimento de um medicamento e perda de valor de um bem. Em todos, a cada intervalo igual, a quantidade é multiplicada por um fator fixo: maior que $1$, ela cresce cada vez mais rápido; entre $0$ e $1$, diminui em direção a zero, sem nunca chegar lá.

O modelo matemático desses processos é a **função exponencial**. Nesta aula, o objetivo é entender a definição, reconhecer o gráfico e determinar domínio e imagem. Equações e inequações ficam para as próximas partes.

## 2. Fundamentos Básicos

Uma função exponencial de base $a$ é uma função da forma

$$f(x) = a^x, \qquad \text{com } a > 0 \text{ e } a \neq 1.$$

O ponto essencial é a posição da variável: em $f(x) = a^x$, a base $a$ é fixa e a variável $x$ está no **expoente**. Isso é o contrário do que acontece em $g(x) = x^2$, em que a variável está na base e o expoente é fixo. Confundir $2^x$ com $x^2$ é um erro clássico: para $x = 3$, temos $2^3 = 8$ e $3^2 = 9$, valores próximos por coincidência; para $x = 5$, temos $2^5 = 32$ e $5^2 = 25$; para $x = 10$, $2^{10} = 1024$, enquanto $10^2 = 100$. A exponencial acaba crescendo muito mais rápido.

As condições sobre a base têm motivo. Se $a = 1$, então $1^x = 1$ para todo $x$, e a função seria constante. Se $a = 0$, $0^x$ não está definida para $x \leq 0$. Se $a$ fosse negativo, valores como $(-2)^{1/2}$, a raiz quadrada de $-2$, não existiriam nos reais. Exigir $a > 0$ e $a \neq 1$ garante função definida para todo $x$ real, com gráfico contínuo.

Duas avaliações merecem destaque. Como $a^0 = 1$ para qualquer base válida, temos sempre $f(0) = 1$: o gráfico de toda função exponencial pura passa pelo ponto $(0, 1)$, cortando o eixo vertical nesse ponto. Além disso, $f(1) = a$, ou seja, o gráfico também passa por $(1, a)$, e $f(-1) = a^{-1} = \dfrac{1}{a}$. Atenção: expoente negativo não significa resultado negativo; ele indica o inverso da potência. Por exemplo, $2^{-3} = \dfrac{1}{2^3} = \dfrac{1}{8}$, um número positivo e pequeno.

Nos modelos aplicados, a função costuma aparecer multiplicada por um **valor inicial**: $f(x) = k \cdot a^x$, com $k > 0$. Nesse caso, $f(0) = k$, de modo que o gráfico corta o eixo vertical em $(0, k)$. É o que acontece na cultura de bactérias: $N(t) = 500 \cdot 2^t$, em que $500$ é a quantidade inicial e $2$ é o fator de multiplicação a cada hora. O valor inicial muda a altura do gráfico, mas quem decide se ele sobe ou desce continua sendo a base $a$.

## 3. Aprofundamento Técnico e Mecanismos

O comportamento do gráfico depende apenas da comparação da base com $1$. Se $a > 1$, a função é **crescente**: valores maiores de $x$ produzem valores maiores de $f(x)$. Se $0 < a < 1$, a função é **decrescente**: valores maiores de $x$ produzem valores menores de $f(x)$. A tabela abaixo, com $f(x) = 2^x$ e $g(x) = \left(\dfrac{1}{2}\right)^x$, mostra os dois casos lado a lado.

| $x$ | $-2$ | $-1$ | $0$ | $1$ | $2$ | $3$ |
| --- | --- | --- | --- | --- | --- | --- |
| $2^x$ | $\dfrac{1}{4}$ | $\dfrac{1}{2}$ | $1$ | $2$ | $4$ | $8$ |
| $\left(\dfrac{1}{2}\right)^x$ | $4$ | $2$ | $1$ | $\dfrac{1}{2}$ | $\dfrac{1}{4}$ | $\dfrac{1}{8}$ |

Observe que as duas funções passam por $(0, 1)$ e que os valores de uma são os valores da outra em ordem invertida. Isso acontece porque $\left(\dfrac{1}{2}\right)^x = 2^{-x}$: os gráficos são simétricos em relação ao eixo vertical. De modo geral, trocar a base $a$ pelo seu inverso $\dfrac{1}{a}$ espelha o gráfico e troca crescimento por decrescimento, ou o contrário.

O **domínio** da função exponencial é o conjunto de todos os números reais, $D = \mathbb{R}$: qualquer valor real pode ocupar o expoente, seja inteiro, fracionário ou irracional. Já a **imagem** é formada somente pelos números reais positivos: $\operatorname{Im}(f) = (0, +\infty)$. Isso significa que $a^x > 0$ para todo $x$ real. A função nunca vale zero e nunca assume valor negativo; portanto, ela não tem raiz real e o seu gráfico fica inteiramente acima do eixo horizontal, nos quadrantes I e II.

Dessa positividade nasce uma característica visual importante: o eixo horizontal, a reta $y = 0$, é uma **assíntota horizontal** do gráfico. Para $a > 1$, quando $x$ assume valores negativos cada vez maiores em módulo, $a^x$ fica cada vez mais próximo de zero, sem nunca tocá-lo, enquanto para $x$ grande a função cresce sem limite. Para $0 < a < 1$, acontece o espelho: a função é muito grande para $x$ negativo e se aproxima de zero quando $x$ cresce. Em nenhum dos casos a curva toca ou cruza o eixo horizontal.

Como a função é sempre crescente ou sempre decrescente, ela nunca repete valores: cada altura positiva é atingida uma única vez. Ela é **injetora**, propriedade que será a chave das equações exponenciais na próxima parte: de $a^{x_1} = a^{x_2}$, concluiremos $x_1 = x_2$.

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM, a função exponencial aparece quase sempre dentro de um contexto: crescimento de bactérias ou de uma população, juros compostos, desvalorização de um veículo, quantidade de uma substância que se reduz à metade em intervalos regulares, número de acessos a uma página. A primeira tarefa é traduzir o enunciado para a forma $f(x) = k \cdot a^x$, identificando o valor inicial $k$ e o fator $a$ de multiplicação por período. Quem monta esse modelo corretamente já resolve metade da questão.

A pegadinha mais comum é tratar crescimento exponencial como se fosse linear. Se uma quantidade dobra a cada hora, ela não aumenta sempre o mesmo tanto: os acréscimos também dobram. Outra pegadinha frequente envolve a base fracionária: se $0 < a < 1$, como em $f(x) = \left(\dfrac{3}{4}\right)^x$, a função é decrescente, mesmo a base sendo positiva. Muitos estudantes associam base positiva a crescimento, mas o critério correto é comparar a base com $1$, e não com $0$.

Há ainda as pegadinhas de sinal e de gráfico. Expoente negativo gera fração positiva, nunca número negativo: $3^{-2} = \dfrac{1}{9}$. O gráfico da função pura corta o eixo vertical em $(0, 1)$, e não na origem; com valor inicial $k$, o corte é em $(0, k)$. E a curva nunca toca o eixo horizontal: qualquer alternativa que mostre a exponencial cruzando esse eixo, ou assumindo valores negativos, está errada para a forma $k \cdot a^x$ com $k > 0$.

Por fim, cuidado com o domínio do contexto. Matematicamente, o domínio é $\mathbb{R}$, mas se $x$ representa tempo ou número de períodos, só fazem sentido valores com $x \geq 0$, muitas vezes apenas inteiros. Conferir unidades e o que foi perguntado evita responder um valor correto para a pergunta errada.

Uma estratégia segura de prova segue quatro passos. Primeiro, identifique o valor inicial e o fator por período e escreva o modelo. Segundo, decida se a função é crescente ou decrescente comparando a base com $1$. Terceiro, substitua o valor pedido, cuidando das propriedades de potência. Quarto, confira a sanidade do resultado: crescimento deve aumentar, decrescimento deve diminuir em direção a zero, e nenhum valor pode ficar negativo.

## 5. Exemplo Resolvido Passo a Passo

Uma cultura de bactérias começa com $500$ indivíduos e dobra de quantidade a cada hora. Descreva essa situação com uma função, determine a quantidade após $3$ horas e o instante em que a cultura atinge $2000$ bactérias.

Passo um: montar o modelo. O valor inicial é $k = 500$ e o fator de multiplicação por hora é $a = 2$, pois dobrar significa multiplicar por $2$. Com $t$ medido em horas, a quantidade é $N(t) = 500 \cdot 2^t$. Como a base $2$ é maior que $1$, a função é crescente, o que combina com uma cultura que se multiplica.

Passo dois: calcular a quantidade após $3$ horas. Substituindo $t = 3$, obtemos $N(3) = 500 \cdot 2^3 = 500 \cdot 8 = 4000$ bactérias. Observe a sequência: $500$, $1000$, $2000$, $4000$. Cada termo é o dobro do anterior, confirmando o crescimento exponencial, e não um aumento fixo de $500$ por hora, que daria apenas $2000$ após $3$ horas.

Passo três: encontrar quando a cultura atinge $2000$ bactérias. Precisamos de $500 \cdot 2^t = 2000$, ou seja, $2^t = 4$. Como $4 = 2^2$, temos $2^t = 2^2$ e, pela injetividade da exponencial, $t = 2$ horas. Repare que a resolução consistiu em escrever os dois lados como potências da mesma base, ideia que será aprofundada na próxima parte da aula.

Passo quatro: interpretar e validar. No contexto, o domínio faz sentido para $t \geq 0$, e o gráfico parte do ponto $(0, 500)$, subindo cada vez mais inclinado, sempre acima do eixo horizontal. Os resultados são coerentes: em $2$ horas a cultura quadruplica, chegando a $2000$, e em $3$ horas chega a $4000$. Se o modelo fosse de decaimento, como a quantidade de um medicamento que cai pela metade a cada hora, a base seria $\dfrac{1}{2}$ e o gráfico desceria em direção ao eixo horizontal, sem nunca tocá-lo.

## Pontos-chave

- A função exponencial tem a forma $f(x) = a^x$, com $a > 0$ e $a \neq 1$: a base é fixa e a variável está no expoente.
- Se $a > 1$, a função é crescente; se $0 < a < 1$, é decrescente. O critério é comparar a base com $1$.
- O domínio é $\mathbb{R}$ e a imagem é $(0, +\infty)$: a função é sempre positiva, nunca vale zero e não tem raiz real.
- O gráfico passa por $(0, 1)$ na forma pura e por $(0, k)$ na forma $f(x) = k \cdot a^x$, tendo o eixo horizontal como assíntota.
- Expoente negativo indica inverso, não resultado negativo: $a^{-x} = \dfrac{1}{a^x} > 0$.
- No ENEM, traduza o contexto para valor inicial e fator por período, e respeite o domínio que o contexto permite.

## Fontes

- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson; MURAKAMI, Carlos. Fundamentos de Matemática Elementar: Conjuntos e Funções. São Paulo: Atual.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
