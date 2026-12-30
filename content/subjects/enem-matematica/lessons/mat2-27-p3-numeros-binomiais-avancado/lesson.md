# 27.3 - Números Binomiais (Avançado)

## 1. Intuição e Cenário Real

Expandir $(x + y)^5$ multiplicando o binômio por ele mesmo cinco vezes é trabalhoso, mas o resultado tem uma estrutura transparente: $x^5 + 5x^4y + 10x^3y^2 + 10x^2y^3 + 5xy^4 + y^5$. Os coeficientes $1, 5, 10, 10, 5, 1$ são a linha cinco do triângulo de Pascal, e os expoentes de $x$ descem enquanto os de $y$ sobem, somando sempre cinco. Essa é a essência do **binômio de Newton**: os números binomiais são os coeficientes das potências de um binômio.

A razão é combinatória: ao expandir o produto de $n$ fatores $(x + y)$, cada termo escolhe, de cada fator, ou o $x$ ou o $y$. Um termo com $y$ escolhido $k$ vezes e $x$ escolhido $n-k$ vezes aparece tantas vezes quantas são as maneiras de escolher quais fatores fornecem o $y$, ou seja, $\binom{n}{k}$ vezes. Nesta parte avançada, formalizamos o desenvolvimento, o termo geral, a soma dos coeficientes, o termo independente e a ligação com a probabilidade de exatamente $k$ sucessos.

![Diagrama do desenvolvimento do binômio de Newton com o termo geral e a soma dos coeficientes](images/binomio-newton.svg)

## 2. Fundamentos Básicos

O **teorema binomial**, ou binômio de Newton, afirma que, para $n$ natural:

$$(a + b)^n = \sum_{k=0}^{n} \binom{n}{k} a^{n-k} b^k.$$

O desenvolvimento tem $n+1$ termos. Em cada termo, os expoentes de $a$ e $b$ somam $n$: o expoente de $a$ desce de $n$ até zero, e o de $b$ sobe de zero até $n$. Os coeficientes binomiais são a linha $n$ do triângulo de Pascal, simétricos, com bordas iguais a um.

O **termo geral** do desenvolvimento, o termo de ordem $k+1$, é $T_{k+1} = \binom{n}{k} a^{n-k} b^k$. Ele permite obter um termo específico sem expandir tudo: basta identificar $a$, $b$ e $n$, escrever o expoente pedido em função de $k$, resolver para $k$ e calcular o coeficiente. Em $(x + 2)^6$, o termo em $x^4$ corresponde a $6 - k = 4$, ou seja, $k = 2$: $T_3 = \binom{6}{2} x^4 \cdot 2^2 = 15 \cdot 4 \, x^4 = 60x^4$. Note que o coeficiente do termo não é só o binomial: as constantes dentro de $a$ e $b$ também entram, elevadas aos respectivos expoentes.

A **soma dos coeficientes** de um desenvolvimento se obtém substituindo as variáveis por um: em $(a + b)^n$ com $a = b = 1$, a soma é $2^n$, reencontrando a soma da linha do triângulo. Para polinômios em $x$, como $(2x - 3)^5$, a soma dos coeficientes é o valor em $x = 1$: $(2 - 3)^5 = -1$. Esse truque dispensa expandir o polinômio inteiro e é um clássico de prova.

## 3. Aprofundamento Técnico e Mecanismos

O **termo independente de $x$** é o termo em que o expoente de $x$ se anula, e encontrá-lo é resolver uma equação no índice $k$. Em $\left(x + \dfrac{1}{x}\right)^6$, o termo geral é $\binom{6}{k} x^{6-k} x^{-k} = \binom{6}{k} x^{6-2k}$; o expoente zera quando $k = 3$, e o termo independente é $\binom{6}{3} = 20$. Se a equação não tiver solução inteira entre zero e $n$, o desenvolvimento simplesmente não tem termo independente, conclusão que também pode ser a resposta da questão.

Sinais exigem atenção redobrada: em $(a - b)^n$, o segundo termo é $-b$, e os sinais dos termos alternam conforme a paridade de $k$. O coeficiente de um termo específico carrega o sinal de $(-b)^k$, e esquecê-lo é o erro mais comum nesse tema. Da mesma forma, em $(2x + 3)^4$, o termo em $x^2$ é $\binom{4}{2} (2x)^2 \cdot 3^2 = 6 \cdot 4 \cdot 9 \, x^2 = 216x^2$: binomial, constante do primeiro termo ao quadrado e constante do segundo ao quadrado, tudo multiplicado.

A ligação com a probabilidade fecha o ciclo do tópico: em $n$ tentativas independentes com sucesso de probabilidade $p$, a probabilidade de exatamente $k$ sucessos é $\binom{n}{k} p^k (1-p)^{n-k}$, que é exatamente o termo de ordem $k+1$ do desenvolvimento de $(p + (1-p))^n = 1$. Somando todos os termos, obtemos um, como deve ser: algum número de sucessos certamente acontece. O binômio de Newton é, assim, a contabilidade completa dos resultados de tentativas repetidas.

Também vale conhecer a soma alternada: substituindo $a = 1$ e $b = -1$, obtemos $\binom{n}{0} - \binom{n}{1} + \binom{n}{2} - \cdots = 0$ para $n \ge 1$, ou seja, a soma dos binomiais de denominador par iguala a dos de denominador ímpar, cada uma valendo $2^{n-1}$. É outra leitura do desenvolvimento avaliado num ponto conveniente, técnica que resolve várias somas com binomiais sem calcular termo a termo.

Por fim, o maior coeficiente da linha $n$ fica no centro: para $n$ par, é $\binom{n}{n/2}$; para $n$ ímpar, os dois centrais empatam. Em probabilidade, isso significa que o número de sucessos mais provável em tentativas equilibradas é o central, fato visível na forma de sino da distribuição binomial.

Um exemplo numérico amarra as ideias: em dez lançamentos de uma moeda honesta, a probabilidade de exatamente cinco caras é $\binom{10}{5} \left(\dfrac{1}{2}\right)^{10} = \dfrac{252}{1024} \approx 24{,}6\%$. É o resultado individual mais provável, e ainda assim acontece em menos de um quarto das séries de dez lançamentos, porque a probabilidade se espalha entre os onze valores possíveis de zero a dez caras. Essa dispersão é a assinatura da distribuição binomial e explica por que resultados próximos da metade são comuns, mas o valor exato da metade não é dominante.

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM e em vestibulares, o binômio de Newton aparece pedindo um coeficiente específico, o termo independente, a soma dos coeficientes ou a probabilidade de exatamente $k$ sucessos. O roteiro é sempre o termo geral: identificar $a$, $b$ e $n$ com sinais e constantes, escrever o expoente em função de $k$, resolver e só então calcular o coeficiente completo.

A primeira pegadinha é responder só o binomial como coeficiente do termo, esquecendo as constantes de $a$ e $b$ elevadas aos expoentes. A segunda é o sinal em $(a - b)^n$, que alterna e precisa acompanhar o termo. A terceira é confundir a ordem do termo com o valor de $k$: o termo de ordem $k+1$ usa o binomial de denominador $k$, deslocamento de um que decide questões. A quarta é procurar termo independente sem verificar se $k$ sai inteiro no intervalo válido.

Outra armadilha é a soma dos coeficientes calculada expandindo tudo, quando substituir $x = 1$ resolve em uma linha, inclusive com sinais negativos escondidos. E, em probabilidade binomial, esquecer o fator $\binom{n}{k}$ ou trocar $p$ com $1-p$ nos expoentes são os erros que mais custam pontos.

Por fim, desconfie de desenvolvimento com número de termos diferente de $n+1$ ou com expoentes que não somam $n$ em cada termo: são sinais de estrutura quebrada. Conferir esses dois invariantes pega a maioria dos deslizes antes de marcar a alternativa.

## 5. Exemplo Resolvido Passo a Passo

Determine o termo independente de $x$ no desenvolvimento de $\left(2x - \dfrac{1}{x}\right)^6$ e a soma dos coeficientes de $(3x - 2)^4$.

Passo um: escrever o termo geral do primeiro desenvolvimento. Com $a = 2x$, $b = -\dfrac{1}{x}$ e $n = 6$, o termo de ordem $k+1$ é $T_{k+1} = \binom{6}{k} (2x)^{6-k} \left(-\dfrac{1}{x}\right)^k = \binom{6}{k} 2^{6-k} (-1)^k x^{6-2k}$.

Passo dois: o termo independente exige expoente zero em $x$: $6 - 2k = 0$, logo $k = 3$, dentro do intervalo válido. Substituindo: $\binom{6}{3} \cdot 2^3 \cdot (-1)^3 = 20 \cdot 8 \cdot (-1) = -160$. O termo independente é $-160$, com sinal negativo vindo do $(-1)^3$.

Passo três: a soma dos coeficientes de $(3x - 2)^4$ é o valor do polinômio em $x = 1$: $(3 - 2)^4 = 1^4 = 1$. Nenhuma expansão foi necessária.

Repare nos três gestos que resolveram tudo: termo geral com constantes e sinal incluídos, equação do expoente para achar $k$ e substituição conveniente para somar coeficientes. É o repertório completo do binômio de Newton em ação.

## Pontos-chave

- Binômio de Newton: $(a+b)^n = \sum_{k=0}^{n} \binom{n}{k} a^{n-k} b^k$, com $n+1$ termos e expoentes somando $n$.
- Termo geral: $T_{k+1} = \binom{n}{k} a^{n-k} b^k$; o coeficiente inclui constantes e sinal de $a$ e $b$, não só o binomial.
- Soma dos coeficientes: substituir as variáveis por um; em polinômio de $x$, avaliar em $x = 1$.
- Termo independente: resolver o expoente de $x$ igual a zero para $k$, conferindo se é inteiro entre zero e $n$.
- Probabilidade binomial é um termo do desenvolvimento: exatamente $k$ sucessos vale $\binom{n}{k} p^k (1-p)^{n-k}$.

## Fontes

- MORGADO, Augusto César; CARVALHO, João Bosco Pitombeira; CARVALHO, Paulo Cezar Pinto; FERNANDEZ, Pedro. Análise Combinatória e Probabilidade. Rio de Janeiro: SBM.
- ROSS, Sheldon. Probabilidade: Um Curso Moderno com Aplicações. Porto Alegre: Bookman.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
