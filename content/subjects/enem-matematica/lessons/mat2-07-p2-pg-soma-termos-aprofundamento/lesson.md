# 7.2 - Progressão Geométrica: Soma dos Termos e da Convergente Infinita (Aprofundamento)

## 1. Intuição e Cenário Real

Uma bola é solta de $10$ metros e, a cada quique, sobe metade da altura anterior: $5$ metros, depois $2{,}5$, depois $1{,}25$, e assim por diante. Perguntar qual é a altura do quinto quique é uma questão de termo geral. Perguntar quantos metros a bola percorre no total, somando todas as subidas e descidas, é outra história: agora interessa a soma de muitos termos, e não um termo isolado.

O mesmo contraste aparece numa campanha que alcança $100$ pessoas no primeiro dia, $200$ no segundo e $400$ no terceiro: o alcance do terceiro dia é $400$, mas o alcance acumulado nos três dias é $100 + 200 + 400 = 700$. Confundir o termo com a soma acumulada é o primeiro erro a evitar nesta aula.

O aprofundamento tem duas frentes: somar os $n$ primeiros termos de uma PG qualquer e, mais surpreendente, somar infinitos termos quando a razão está entre $-1$ e $1$, obtendo um valor finito, a **soma da PG infinita convergente**. É ela que resolve o total da bola, a área de figuras que diminuem e a fração geratriz de uma dízima.

## 2. Fundamentos Básicos

Chamamos de $S_n$ a soma dos $n$ primeiros termos de uma PG de primeiro termo $a_1$ e razão $q$:

$$S_n = a_1 + a_2 + a_3 + \ldots + a_n.$$

Escrevendo cada termo pelo termo geral, $S_n = a_1 + a_1 q + \ldots + a_1 q^{n-1}$. Multiplicando a soma por $q$, a lista desloca uma posição: $q S_n = a_1 q + \ldots + a_1 q^{n}$. Subtraindo, os termos intermediários se cancelam e sobram as pontas: $S_n (1 - q) = a_1 (1 - q^{n})$. Portanto, para $q \neq 1$,

$$S_n = \frac{a_1 (1 - q^{n})}{1 - q} = \frac{a_1 (q^{n} - 1)}{q - 1}.$$

As duas escritas são equivalentes; a primeira é mais confortável quando $0 < q < 1$, porque numerador e denominador ficam positivos, e a segunda quando $q > 1$. Repare no expoente: na soma ele é $n$, e não $n - 1$ como no termo geral. Essa troca é a pegadinha mais comum do assunto. Um teste rápido protege: com $n = 1$, a fórmula devolve $\frac{a_1 (1 - q)}{1 - q} = a_1$, como deve ser.

Na PG $3$, $6$, $12$, $24$, $48$, $96$, a soma dos seis primeiros termos é $S_6 = \frac{3 (2^{6} - 1)}{2 - 1} = 3 \cdot 63 = 189$, o que confere com a adição direta. Se $q = 1$, a fórmula não se aplica, pois haveria divisão por zero, mas o caso é trivial: todos os termos valem $a_1$ e $S_n = n \cdot a_1$.

Duas leituras aparecem sempre: um termo se recupera de duas somas vizinhas, $a_n = S_n - S_{n-1}$, e a soma de um trecho, do quinto ao décimo termo, é $S_{10} - S_4$, sem montar uma PG nova.

## 3. Aprofundamento Técnico e Mecanismos

Considere agora a PG $8$, $4$, $2$, $1$, $\frac{1}{2}$, $\ldots$, de razão $q = \frac{1}{2}$. As somas parciais são $S_1 = 8$, $S_2 = 12$, $S_3 = 14$, $S_4 = 15$, $S_5 = 15{,}5$: elas crescem, mas cada acréscimo é metade do anterior, e o total se aproxima de $16$ sem nunca ultrapassá-lo. Na fórmula finita, $S_n = \frac{8 (1 - (1/2)^{n})}{1 - 1/2} = 16 (1 - (1/2)^{n})$, e como $(1/2)^{n}$ fica tão pequeno quanto se queira quando $n$ cresce, o limite das somas parciais é $16$.

Generalizando: se $-1 < q < 1$, isto é, $|q| < 1$, então $q^{n}$ tende a zero e a soma infinita existe, valendo

$$S_{\infty} = \frac{a_1}{1 - q}.$$

A condição é sobre o módulo da razão, e não apenas sobre ela ser menor que $1$. Com $q = -2$, por exemplo, os termos crescem em módulo e alternam de sinal, e as somas parciais oscilam cada vez mais longe, sem limite. Com $q = 1$, a soma cresce sem parar; com $q = -1$, ela alterna entre $a_1$ e $0$. Nesses casos a PG é **divergente** e aplicar $\frac{a_1}{1 - q}$ produz um número sem significado, uma armadilha clássica de prova.

Razão negativa dentro do intervalo, porém, converge normalmente. Na PG $8$, $-4$, $2$, $-1$, $\ldots$, de razão $q = -\frac{1}{2}$, as somas parciais são $8$, $4$, $6$, $5$, $5{,}5$, oscilando em torno do limite $S_{\infty} = \frac{8}{1 - (-1/2)} = \frac{8}{3/2} = \frac{16}{3} \approx 5{,}33$. O sinal de menos no denominador merece atenção: $1 - q$ com $q$ negativo vira uma soma.

![Gráfico em fundo escuro com as somas parciais da PG oito, quatro, dois, um, aproximando-se da linha horizontal do limite dezesseis, enquanto os termos diminuem pela metade](images/pg-soma-convergente.webp)

A fórmula infinita também anda para trás: se $S_{\infty} = 20$ e $q = \frac{1}{4}$, então $a_1 = 15$; se $a_1 = 12$ e $S_{\infty} = 18$, então $q = \frac{1}{3}$, dentro do intervalo de convergência, conferência que faz parte da resposta.

Três contextos cobram a soma infinita com roupagens diferentes. Na bola que quica, a queda inicial entra uma única vez e cada altura seguinte é percorrida duas vezes, na subida e na descida: soltando de $10$ metros com razão $\frac{1}{2}$, o total é $10 + 2 \cdot (5 + 2{,}5 + 1{,}25 + \ldots) = 10 + 2 \cdot \frac{5}{1 - 1/2} = 10 + 20 = 30$ metros. Nas figuras que encolhem, se as áreas formam PG de razão $\frac{1}{4}$ começando em $64$, a área total de todas elas é $\frac{64}{1 - 1/4} = \frac{256}{3} \approx 85{,}33$; atenção porque, se o lado cai à metade, a área cai a um quarto, e a razão da PG das áreas é o quadrado da razão dos lados. Na dízima periódica, $0{,}777\ldots = 0{,}7 + 0{,}07 + 0{,}007 + \ldots$ é uma PG de $a_1 = 0{,}7$ e $q = 0{,}1$, cuja soma é $\frac{0{,}7}{0{,}9} = \frac{7}{9}$, a fração geratriz.

Na soma finita, o aprofundamento é descobrir $n$. Se na PG $2$, $6$, $18$, $\ldots$ a soma dos primeiros termos é $242$, então $242 = \frac{2 (3^{n} - 1)}{3 - 1} = 3^{n} - 1$, donde $3^{n} = 243 = 3^{5}$ e $n = 5$. Isolar a potência de $q$ é sempre o gesto central; reconhecer potências de $2$, $3$ e $5$ de memória acelera a questão.

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM esconde a soma em situações de acúmulo: produção que dobra a cada mês, área pintada etapa após etapa, medicamento que perde metade do efeito a cada dose, vírus que se espalha em rodadas, fractal construído retirando pedaços. O primeiro passo é decidir o que a pergunta pede: um termo isolado, a soma de uma quantidade conhecida de termos ou o total de um processo que se repete indefinidamente. Palavras como total, acumulado, ao todo e somando todas as etapas apontam para $S_n$ ou $S_{\infty}$; expressões como no décimo dia ou na quinta etapa apontam para $a_n$.

As pegadinhas mais frequentes são estas. Usar expoente $n - 1$ na fórmula da soma, copiando o termo geral. Aplicar a soma infinita sem verificar se $|q| < 1$. Esquecer que, no quique da bola, as alturas após a primeira contam duas vezes e a queda inicial, uma só. Confundir a razão dos lados com a razão das áreas ou dos volumes, que são o quadrado e o cubo dela. Contar o valor inicial como se já fosse um período decorrido, somando um termo a mais ou a menos. Trocar o sinal em $1 - q$ quando $q$ é negativo. E, na dízima, tomar $a_1$ como o período inteiro sem ajustar as casas decimais: em $0{,}121212\ldots$, o primeiro termo é $0{,}12$ e a razão é $0{,}01$, não $0{,}1$.

Roteiro curto: identifique $a_1$ e $q$, decida entre termo, soma finita e soma infinita, verifique a convergência e confira somando os primeiros termos diretamente.

## 5. Exemplo Resolvido Passo a Passo

Uma sequência de quadrados tem áreas $64$, $16$, $4$, $1$, $\ldots$, em centímetros quadrados, cada uma igual a um quarto da anterior. Determine a soma das áreas dos quatro primeiros quadrados, a soma das áreas de todos os quadrados da sequência infinita e quanto ainda falta, depois dos quatro primeiros, para atingir esse total.

Passo um, identificar os dados. O primeiro termo é $a_1 = 64$ e a razão é $q = \frac{16}{64} = \frac{1}{4}$, confirmada por $\frac{4}{16} = \frac{1}{4}$.

Passo dois, a soma finita dos quatro primeiros. Pela fórmula, $S_4 = \frac{64 (1 - (1/4)^{4})}{1 - 1/4}$. Como $(1/4)^{4} = \frac{1}{256}$, o numerador é $64 \cdot \frac{255}{256} = \frac{255}{4}$ e, dividindo por $\frac{3}{4}$, obtemos $S_4 = 85$. A adição direta confirma: $64 + 16 + 4 + 1 = 85$.

Passo três, a soma infinita. Como $|q| = \frac{1}{4} < 1$, a PG é convergente e $S_{\infty} = \frac{64}{1 - 1/4} = \frac{64}{3/4} = \frac{256}{3} \approx 85{,}33$ centímetros quadrados.

Passo quatro, o que falta. A diferença é $\frac{256}{3} - 85 = \frac{256}{3} - \frac{255}{3} = \frac{1}{3}$ de centímetro quadrado. Faz sentido: os termos restantes são $\frac{1}{4}$, $\frac{1}{16}$, $\ldots$, uma PG de primeiro termo $\frac{1}{4}$ e mesma razão, cuja soma é $\frac{1/4}{3/4} = \frac{1}{3}$. Ou seja, quatro quadrados já entregam quase toda a área, e infinitos quadrados restantes somam apenas um terço.

## Pontos-chave

- $S_n$ é a soma dos $n$ primeiros termos; não confunda o termo isolado $a_n$ com o total acumulado.
- Para $q \neq 1$, vale $S_n = \frac{a_1 (1 - q^{n})}{1 - q} = \frac{a_1 (q^{n} - 1)}{q - 1}$, com expoente $n$, e não $n - 1$.
- Se $q = 1$, todos os termos valem $a_1$ e $S_n = n \cdot a_1$.
- Um termo se recupera de duas somas vizinhas: $a_n = S_n - S_{n-1}$; a soma de um trecho é a diferença de duas somas acumuladas.
- Para descobrir quantos termos foram somados, isole a potência $q^{n}$ na fórmula da soma finita.
- A soma infinita só existe se $-1 < q < 1$, isto é, $|q| < 1$; nesse caso, $S_{\infty} = \frac{a_1}{1 - q}$.
- Com $|q| \geq 1$ a PG é divergente e a fórmula infinita não se aplica, mesmo que a conta produza um número.
- Razão negativa com módulo menor que $1$ também converge, com as somas parciais oscilando em torno do limite; cuidado com o sinal em $1 - q$.
- No quique da bola, a queda inicial conta uma vez e cada altura seguinte conta duas, na subida e na descida.
- Se o lado de uma figura é multiplicado por $q$, a área é multiplicada por $q^{2}$ e o volume por $q^{3}$; a razão da PG das áreas é o quadrado da razão dos lados.
- Dízima periódica é soma infinita de PG: em $0{,}777\ldots$, $a_1 = 0{,}7$, $q = 0{,}1$ e a soma é $\frac{7}{9}$.

## Fontes

- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson et al. Fundamentos de Matemática Elementar: Sequências, Matrizes, Determinantes e Sistemas. São Paulo: Atual.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
