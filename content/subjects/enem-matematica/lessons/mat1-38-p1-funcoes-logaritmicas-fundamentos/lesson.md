# 38.1 - Funções Logarítmicas (Fundamentos)

## 1. Intuição e Cenário Real

Imagine uma substância radioativa que perde metade da massa a cada período, ou um capital que cresce a juros compostos. Na função exponencial, nós conhecemos o tempo e calculamos a quantidade resultante. Mas muitas perguntas reais são inversas: dado o valor que queremos atingir, quanto tempo é necessário? Quantas vezes precisamos multiplicar por $2$ para sair de $1$ e chegar a $1024$? A resposta é $10$, porque $2^{10} = 1024$, e é exatamente esse expoente procurado que a **função logarítmica** devolve.

O logaritmo aparece sempre que uma escala precisa comprimir valores muito grandes ou muito pequenos. A escala Richter mede a energia de terremotos, o pH mede a acidez de uma solução e o decibel mede a intensidade de um som. Nesses contextos, somar $1$ na escala não significa somar uma unidade na grandeza real, e sim multiplicá-la por um fator fixo. Entender a função logarítmica é entender essa troca entre multiplicação e adição.

Nesta primeira parte, o objetivo é dominar os fundamentos: a definição da função, o formato do seu gráfico, o domínio e a imagem, e a relação de inversa com a função exponencial. Transformações do gráfico, inequações e aplicações mais elaboradas ficam para as próximas partes.

![Gráfico das funções logarítmicas de bases 2 e um meio, com a exponencial de base 2 tracejada e a reta y igual a x, mostrando a simetria entre inversa e original](images/funcoes-logaritmicas.webp)

## 2. Fundamentos Básicos

Chamamos de **função logarítmica** de base $a$ a função $f$ definida por

$$f(x) = \log_a x, \qquad a > 0, \ a \neq 1, \ x > 0.$$

A base $a$ é um número fixo, positivo e diferente de $1$, e a variável $x$ é o logaritmando. Como vimos nas aulas anteriores, $\log_a x$ é o expoente ao qual devemos elevar $a$ para obter $x$. Assim, se $f(x) = \log_2 x$, então $f(8) = 3$, porque $2^3 = 8$; $f(1) = 0$, porque $2^0 = 1$; e $f\left(\dfrac{1}{4}\right) = -2$, porque $2^{-2} = \dfrac{1}{4}$. Quando a base é omitida, como em $f(x) = \log x$, subentende-se a base $10$; já $\ln x$ indica o logaritmo natural, de base $e \approx 2{,}718$.

O **domínio** da função logarítmica é o conjunto dos reais positivos, $D = \{x \in \mathbb{R} \mid x > 0\}$, pois não existe logaritmo de zero nem de número negativo nos reais: nenhuma potência de base válida resulta em zero ou em valor negativo. A **imagem**, por outro lado, é o conjunto de todos os reais, $Im = \mathbb{R}$, porque o expoente procurado pode ser positivo, negativo, fracionário ou zero. Repare na troca em relação à exponencial $g(x) = a^x$, cujo domínio é $\mathbb{R}$ e cuja imagem é o conjunto dos reais positivos. Não é coincidência: é a assinatura das funções inversas.

Quando o logaritmando não é apenas $x$, o domínio precisa ser calculado impondo que ele seja positivo. Para $f(x) = \log_2(x-3)$, exigimos $x-3 > 0$, ou seja, $x > 3$. Para $f(x) = \log_5(2x+4)$, exigimos $2x+4 > 0$, ou seja, $x > -2$. Esse é, de longe, o cálculo de domínio mais cobrado em provas, e ele sempre começa da mesma maneira: logaritmando maior que zero.

Dois valores merecem destaque porque aparecem em qualquer base: $f(1) = \log_a 1 = 0$ e $f(a) = \log_a a = 1$. O primeiro diz que o gráfico sempre cruza o eixo $x$ no ponto $(1, 0)$; o segundo ajuda a identificar a base a partir de um ponto do gráfico, como veremos adiante.

## 3. Aprofundamento Técnico e Mecanismos

O gráfico de $f(x) = \log_a x$ vive apenas nos quadrantes I e IV, pois só existem pontos com $x > 0$. Ele nunca toca o eixo $y$: quando $x$ se aproxima de $0$ pela direita, os valores da função fogem para $-\infty$ se $a > 1$, ou para $+\infty$ se $0 < a < 1$. Dizemos que a reta $x = 0$, o próprio eixo $y$, é uma **assíntota vertical** do gráfico. A curva se aproxima dela sem nunca alcançá-la, porque $x = 0$ não pertence ao domínio.

O comportamento da curva depende da base. Se $a > 1$, a função é **crescente**: quanto maior o $x$, maior o $\log_a x$. É o caso de $f(x) = \log_2 x$, que passa por $\left(\dfrac{1}{4}, -2\right)$, $\left(\dfrac{1}{2}, -1\right)$, $(1, 0)$, $(2, 1)$, $(4, 2)$ e $(8, 3)$. Repare no ritmo: para o valor da função aumentar de $1$ em $1$, o $x$ precisa dobrar a cada passo. É por isso que a curva sobe rápido perto da assíntota e vai ficando cada vez mais "deitada" para a direita, crescendo sem parar, mas cada vez mais devagar.

Se $0 < a < 1$, a função é **decrescente**: quanto maior o $x$, menor o $\log_a x$. Para $f(x) = \log_{\frac{1}{2}} x$, temos $f\left(\dfrac{1}{4}\right) = 2$, $f\left(\dfrac{1}{2}\right) = 1$, $f(1) = 0$, $f(2) = -1$ e $f(4) = -2$. O gráfico é o espelho do caso crescente em relação ao eixo $x$, o que faz sentido: $\log_{\frac{1}{2}} x = -\log_2 x$. Nos dois casos, o ponto $(1, 0)$ permanece fixo, e a função é injetora, isto é, nunca repete valores, fato que usamos ao resolver equações logarítmicas igualando os logaritmandos.

A relação mais importante desta aula é a de **inversa da exponencial**. Se $g(x) = a^x$, então sua inversa é $f(x) = \log_a x$, e valem as identidades $a^{\log_a x} = x$, para $x > 0$, e $\log_a(a^x) = x$, para todo $x$ real. Uma função desfaz exatamente o que a outra faz: a exponencial transforma o expoente $3$ em $8$, e o logaritmo de base $2$ transforma o $8$ de volta em $3$. Graficamente, os dois gráficos são simétricos em relação à reta $y = x$: cada ponto $(p, q)$ da exponencial corresponde ao ponto $(q, p)$ da logarítmica. É dessa simetria que nascem a troca entre domínio e imagem e a assíntota vertical da logarítmica, espelho da assíntota horizontal da exponencial.

Essa leitura inversa também resolve problemas de valor inicial e de tempo. Se um modelo é dado por $f(t) = \log_2(t+1)$, perguntar quando $f(t) = 4$ é perguntar qual expoente de $2$ resulta em $t+1$: $t+1 = 2^4 = 16$, logo $t = 15$. Toda pergunta sobre a função logarítmica pode ser traduzida, pela definição, para uma pergunta sobre potência.

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM, a função logarítmica costuma aparecer disfarçada em contexto: pH de uma solução, nível sonoro em decibéis, magnitude de um terremoto, tempo de crescimento de uma população ou de um capital. A lei é dada no enunciado, por exemplo $pH = -\log[H^+]$, e as perguntas pedem para calcular um valor, comparar duas situações ou interpretar o gráfico. Quem reconhece a estrutura $\log_a x$ e sabe que o logaritmo é um expoente resolve a questão com poucas contas.

A pegadinha mais comum é o domínio. Alternativas incluem valores que zeram ou negativam o logaritmando, e gráficos desenhados com pontos à esquerda do eixo $y$ devem ser descartados de imediato: função logarítmica não existe para $x \leq 0$. Outra pegadinha é confundir crescimento lento com função limitada: a curva fica cada vez mais deitada, mas a imagem continua sendo todos os reais; ela não tem valor máximo quando $a > 1$, apenas cresce devagar.

Também é frequente a confusão entre base maior que $1$ e base entre $0$ e $1$. Se o gráfico é decrescente, a base está entre $0$ e $1$; se é crescente, a base é maior que $1$. E atenção ao sinal: para $a > 1$, o logaritmo é negativo quando $0 < x < 1$, zero quando $x = 1$ e positivo quando $x > 1$. Muita gente descarta resultado negativo achando que "logaritmo não pode ser negativo", mas quem não pode ser negativo é o logaritmando, não o resultado.

Por fim, cuidado com a leitura de escalas. Se o pH cai de $7$ para $6$, a concentração de íons não aumentou um pouquinho: ela foi multiplicada por $10$. Da mesma forma, um terremoto de magnitude $6$ não é "um a mais" que um de magnitude $5$ na energia liberada; a escala logarítmica transforma multiplicações em somas, e é exatamente essa interpretação que as questões cobram.

## 5. Exemplo Resolvido Passo a Passo

Considere a função $f(x) = \log_3(x-2)$. Determine o domínio, o valor de $f(11)$, o valor de $x$ para o qual $f(x) = 0$ e esboce o comportamento do gráfico.

Passo um: domínio. O logaritmando deve ser positivo: $x-2 > 0$, ou seja, $x > 2$. O domínio é $D = \{x \in \mathbb{R} \mid x > 2\}$, e a reta $x = 2$ é a assíntota vertical do gráfico, deslocada em relação ao caso básico $f(x) = \log_3 x$.

Passo dois: calcular $f(11)$. Substituindo, $f(11) = \log_3(11-2) = \log_3 9$. Como $3^2 = 9$, o expoente procurado é $2$, portanto $f(11) = 2$. O ponto $(11, 2)$ pertence ao gráfico.

Passo três: resolver $f(x) = 0$. Logaritmo igual a zero exige logaritmando igual a $1$: $x-2 = 1$, logo $x = 3$. O gráfico cruza o eixo $x$ no ponto $(3, 0)$, que é o deslocamento do ponto $(1, 0)$ da função básica.

Passo quatro: comportamento. Como a base $3$ é maior que $1$, a função é crescente em todo o domínio. Perto de $x = 2$, os valores despencam para $-\infty$; em $x = 3$, vale $0$; em $x = 5$, vale $\log_3 3 = 1$; em $x = 11$, vale $2$; e em $x = 29$, vale $\log_3 27 = 3$. Para a função ganhar uma unidade, o logaritmando precisa triplicar, e é esse crescimento cada vez mais lento, sem teto, que caracteriza a curva logarítmica.

Esse exemplo reúne tudo o que importa nos fundamentos: domínio pela positividade do logaritmando, cálculo pela definição de logaritmo como expoente, zero da função no logaritmando igual a $1$ e leitura do gráfico pela base. Com isso, estamos prontos para as transformações e aplicações das próximas partes.

## Pontos-chave

- Função logarítmica de base $a$: $f(x) = \log_a x$, com $a > 0$, $a \neq 1$ e $x > 0$; base omitida significa base $10$ e $\ln x$ é a base $e$.
- Domínio: reais positivos, $x > 0$; com logaritmando composto, imponha que ele seja positivo. Imagem: todos os reais.
- O gráfico vive nos quadrantes I e IV, cruza o eixo $x$ em $(1, 0)$ e tem o eixo $y$ como assíntota vertical.
- Se $a > 1$, a função é crescente; se $0 < a < 1$, é decrescente. Para $a > 1$, o sinal é negativo em $0 < x < 1$ e positivo em $x > 1$.
- A logarítmica é a inversa da exponencial de mesma base: $a^{\log_a x} = x$ e $\log_a(a^x) = x$, com gráficos simétricos em relação à reta $y = x$.
- O crescimento é cada vez mais lento, mas sem limite: ganhar $1$ no valor exige multiplicar o logaritmando pela base.

## Fontes

- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson; MURAKAMI, Carlos. Fundamentos de Matemática Elementar: Logaritmos. São Paulo: Atual.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
