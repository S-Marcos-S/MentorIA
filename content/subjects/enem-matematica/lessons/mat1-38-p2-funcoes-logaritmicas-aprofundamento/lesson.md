# 38.2 - Funções Logarítmicas — Aprofundamento: Translações, Domínio Composto e Crescimento Lento

## 1. Intuição e Cenário Real

Considere a função $f(x) = \log_2 x$ e monte uma tabela rápida: $f(1) = 0$, $f(2) = 1$, $f(4) = 2$, $f(8) = 3$, $f(1024) = 10$. Repare no padrão: para a saída aumentar de uma unidade, a entrada precisa **dobrar**. Para sair de $10$ e chegar a $20$, não basta somar um pouco a $x$: é preciso multiplicar a entrada por $1024$, chegando a mais de um milhão. Essa é a marca registrada da função logarítmica: ela cresce, mas cresce cada vez mais devagar, comprimindo escalas enormes em intervalos pequenos. É exatamente por isso que ela aparece no pH, nos decibéis e na magnitude de terremotos, grandezas em que multiplicar a intensidade por dez soma apenas uma unidade à escala.

Nesta parte de aprofundamento, três ideias organizam o estudo. A primeira são as **translações**: o que acontece com o gráfico quando somamos constantes dentro ou fora do logaritmo, como em $f(x) = \log_2 (x - 2) + 1$. A segunda é o **domínio de um logaritmo de função**, como $\log_2 (x^2 - 5x + 6)$, em que a condição de existência vira uma inequação que precisa ser resolvida. A terceira é o **crescimento lento** em si: quantificar quanto a entrada precisa crescer para a saída andar um passo, e por que isso torna o logaritmo a função que "achata" qualquer potência no longo prazo.

## 2. Fundamentos Básicos

A função logarítmica de base $a$ é $f(x) = \log_a x$, com $a > 0$ e $a \neq 1$. Como só existe logaritmo de número positivo, o **domínio** é o conjunto dos reais positivos, $x > 0$. Já a **imagem** é todo o conjunto dos reais: o logaritmo pode resultar em qualquer valor, positivo, negativo ou zero, pois $\log_a x$ é o expoente ao qual elevamos $a$ para obter $x$, e expoentes reais assumem qualquer valor. Não é coincidência: ela é a **inversa** da exponencial $g(x) = a^x$, com gráficos simétricos em relação à reta $y = x$.

Dois pontos ancoram qualquer gráfico logarítmico: $(1, 0)$, pois $\log_a 1 = 0$ em qualquer base, e $(a, 1)$, pois $\log_a a = 1$. Quando $x$ se aproxima de zero pela direita, o gráfico mergulha para $-\infty$ se $a > 1$, aproximando-se da reta vertical $x = 0$ sem nunca tocá-la: essa reta é a **assíntota vertical**. Quanto à monotonicidade, se $a > 1$ a função é **crescente**; se $0 < a < 1$, é **decrescente**, como em $f(x) = \log_{\frac{1}{2}} x$, em que $f(2) = -1$, $f(4) = -2$ e $f(8) = -3$. Em ambos os casos o gráfico é uma curva suave, sem saltos, que cruza o eixo horizontal uma única vez, no ponto $(1, 0)$.

## 3. Aprofundamento Técnico e Mecanismos

A forma geral que reúne as transformações é $f(x) = k \cdot \log_a (x - h) + v$. Cada constante tem um papel geométrico preciso. A constante $h$, dentro do logaritmando, produz uma **translação horizontal**: o gráfico de $\log_a x$ desloca-se $h$ unidades para a direita se $h > 0$, e para a esquerda se $h < 0$. Com isso, o domínio passa a ser $x > h$ e a assíntota vertical migra para a reta $x = h$. Assim, $f(x) = \log_2 (x + 3)$ é o gráfico de $\log_2 x$ deslocado três unidades para a esquerda, com domínio $x > -3$ e assíntota $x = -3$; repare que o sinal dentro do parêntese engana, pois $x + 3 = x - (-3)$. Já a constante $v$, fora do logaritmo, produz uma **translação vertical**: o gráfico sobe $v$ unidades se $v > 0$ e desce se $v < 0$, sem alterar domínio nem assíntota, e a imagem continua sendo todo o conjunto dos reais. O coeficiente $k$ estica ou comprime o gráfico verticalmente, e se $k < 0$ ainda o reflete em torno do eixo horizontal, invertendo o sentido de crescimento: $f(x) = -\log_2 x$ é decrescente mesmo com base maior que um.

Há uma equivalência elegante escondida nas propriedades operatórias: multiplicar o logaritmando por uma constante equivale a transladar o gráfico verticalmente, pois $\log_a (c \cdot x) = \log_a x + \log_a c$. Por exemplo, $\log_2 (8x) = \log_2 x + 3$: o gráfico de $\log_2 (8x)$ é o de $\log_2 x$ três unidades acima, com o mesmo domínio $x > 0$. Já a reflexão horizontal, $\log_a (-x)$, tem domínio $x < 0$ e assíntota $x = 0$, com o gráfico espelhado para o lado esquerdo do eixo vertical.

Quando o logaritmando é uma função, o domínio exige resolver uma inequação: $\log_a (g(x))$ só existe onde $g(x) > 0$. Para $f(x) = \log_2 (x^2 - 5x + 6)$, precisamos de $x^2 - 5x + 6 > 0$; fatorando, $(x - 2)(x - 3) > 0$, o que ocorre fora das raízes, ou seja, $x < 2$ ou $x > 3$. O domínio deixa de ser um intervalo único e vira a união de dois intervalos, com duas assíntotas verticais, $x = 2$ e $x = 3$. O mesmo raciocínio vale para quocientes: $\log \left(\frac{x - 1}{x + 2}\right)$ exige $\frac{x - 1}{x + 2} > 0$, ou seja, numerador e denominador com o mesmo sinal, o que dá $x < -2$ ou $x > 1$. E no logaritmo de logaritmo, as condições se empilham: $\log_2 (\log_3 x)$ exige $x > 0$ e também $\log_3 x > 0$, o que equivale a $x > 1$. Um caso clássico é $f(x) = \log (x^2)$, cujo domínio é $x \neq 0$, bem maior que o de $2 \log x$, que só aceita $x > 0$; as duas expressões coincidem onde ambas existem, mas não são a mesma função.

![Gráfico de log de x na base dois e de sua translação log de x menos dois mais um, com assíntota vertical em x igual a dois](images/funcoes-logaritmicas.webp)

Por fim, o **crescimento lento** pode ser medido com precisão. Na base dois, dobrar a entrada soma exatamente uma unidade à saída: $\log_2 (2x) = \log_2 x + 1$. Na base dez, multiplicar a entrada por dez soma uma unidade: $\log (10x) = \log x + 1$. Em compensação, somar uma constante à entrada produz efeito cada vez menor: passar de $x = 10$ para $x = 11$ aumenta $\log x$ de cerca de $0{,}04$, mas passar de $x = 1000$ para $x = 1001$ aumenta apenas cerca de $0{,}0004$. Os incrementos encolhem porque o gráfico é côncavo, sempre "deitando" mais. No longo prazo, o logaritmo perde para qualquer potência: mesmo $\sqrt{x}$ acaba ultrapassando $\log x$. A curva sobe sem limite, mas em ritmo cada vez mais preguiçoso.

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM costuma apresentar a função logarítmica dentro de um modelo, como nível sonoro, pH ou crescimento de uma grandeza, e pedir o valor da entrada para uma saída dada, ou a interpretação de um deslocamento no gráfico. As pegadinhas, porém, são as clássicas do tema. A primeira é o sinal da translação horizontal: $\log_2 (x + 3)$ desloca para a **esquerda**, e não para a direita, porque o zero do logaritmando, que antes ficava em $x = 1$, passa a ocorrer em $x = -2$. A segunda é incluir a fronteira no domínio: a condição é estrita, $g(x) > 0$, e o valor que zera o logaritmando marca a assíntota, onde a função não existe; escrever $x \geq 3$ em vez de $x > 3$ é erro garantido. A terceira é achar que a translação vertical muda o domínio ou limita a imagem: somar constante fora do logaritmo não mexe em nenhum dos dois, e a imagem segue sendo todos os reais.

Outras armadilhas frequentes: confundir $\log (x^2)$ com $2 \log x$ e perder todo o lado negativo do domínio; esquecer que base entre zero e um inverte o sentido, de modo que $\log_{\frac{1}{2}} x > 2$ equivale a $0 < x < \frac{1}{4}$, e não a $x > \frac{1}{4}$; e interpretar o crescimento lento ao contrário, supondo que somar um valor fixo à entrada soma sempre o mesmo à saída, quando na verdade é multiplicar a entrada por um fator fixo que soma um valor fixo à saída. Um teste rápido com um valor de cada região elimina metade das alternativas.

## 5. Exemplo Resolvido Passo a Passo

Analise $f(x) = \log_2 (x - 2) + 1$: determine domínio, assíntota, zero da função e o valor de $f(1026)$, descrevendo como o gráfico se relaciona com o de $\log_2 x$.

Passo um, domínio e assíntota. O logaritmando precisa ser positivo: $x - 2 > 0$, ou seja, $x > 2$. A assíntota vertical é a reta $x = 2$, fronteira onde a função não existe e perto da qual os valores mergulham para $-\infty$.

Passo dois, leitura das translações. O termo $x - 2$ desloca o gráfico de $\log_2 x$ duas unidades para a direita, e o $+1$ fora do logaritmo o eleva uma unidade. O ponto $(1, 0)$ do gráfico original vai parar em $(3, 1)$, e de fato $f(3) = \log_2 1 + 1 = 1$. A imagem continua sendo todos os reais e a função segue crescente, pois a base é maior que um e não há reflexão.

Passo três, zero da função. Resolvemos $\log_2 (x - 2) + 1 = 0$, ou seja, $\log_2 (x - 2) = -1$. Pela definição, $x - 2 = 2^{-1} = \frac{1}{2}$, logo $x = \frac{5}{2}$. O zero ficou entre a assíntota e o ponto $(3, 1)$, exatamente como o esboço prevê, e satisfaz o domínio $x > 2$.

Passo quatro, crescimento lento em ação. Em $x = 1026$, temos $x - 2 = 1024 = 2^{10}$, portanto $f(1026) = 10 + 1 = 11$. Compare: em $x = 6$, $f(6) = \log_2 4 + 1 = 3$. Para a saída subir de $3$ para $11$, oito unidades, a entrada precisou ir de $6$ a $1026$, multiplicando-se por mais de cento e setenta. É a assinatura do logaritmo: passos iguais na saída exigem multiplicações iguais na entrada, nunca somas iguais.

## Pontos-chave

- Domínio de $\log_a x$ é $x > 0$ e a imagem é todos os reais; a função é a inversa da exponencial de mesma base.
- O gráfico passa por $(1, 0)$ e $(a, 1)$, tem assíntota vertical $x = 0$, é crescente se $a > 1$ e decrescente se $0 < a < 1$.
- Em $f(x) = k \cdot \log_a (x - h) + v$, o $h$ translada na horizontal e move domínio e assíntota; o $v$ translada na vertical sem mexer neles.
- $\log_a (x + 3)$ desloca o gráfico para a esquerda: o sinal dentro do parêntese age ao contrário do intuitivo.
- Multiplicar o logaritmando por constante equivale a transladar na vertical: $\log_2 (8x) = \log_2 x + 3$.
- Domínio de $\log_a (g(x))$ exige resolver $g(x) > 0$; com quadrática, o domínio pode virar união de dois intervalos.
- $\log (x^2)$ tem domínio $x \neq 0$, maior que o de $2 \log x$; logaritmo de logaritmo empilha condições, como $x > 1$.
- Crescimento lento: multiplicar a entrada por um fator fixo soma um valor fixo à saída; somar à entrada rende cada vez menos.

## Fontes

- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson et al. Fundamentos de Matemática Elementar: Logaritmos. São Paulo: Atual.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
