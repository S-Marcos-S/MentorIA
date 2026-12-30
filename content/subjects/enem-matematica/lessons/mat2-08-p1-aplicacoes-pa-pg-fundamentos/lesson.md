# 8.1 - Aplicações de PA e PG (Fundamentos)

## 1. Intuição e Cenário Real

Dois planos podem começar iguais e terminar muito diferentes. Imagine um capital de $1\,000$ reais rendendo $10\%$ ao mês. Nos juros simples, o rendimento incide sempre sobre o capital inicial, e entram $100$ reais por mês: saldos de $1\,000$, $1\,100$, $1\,200$, $1\,300$ e $1\,400$ reais. Nos juros compostos, o rendimento incide sobre o saldo acumulado: $1\,000$, $1\,100$, $1\,210$, $1\,331$ e $1\,464{,}10$ reais. No primeiro mês os planos coincidem; depois, o segundo se afasta cada vez mais rápido.

A diferença entre os dois comportamentos é exatamente a diferença entre as duas progressões estudadas até aqui. Quando uma grandeza varia somando sempre a mesma quantidade, ela forma uma **progressão aritmética**, a PA, e seu gráfico é uma reta. Quando ela varia multiplicando sempre pelo mesmo fator, forma uma **progressão geométrica**, a PG, e seu gráfico é uma curva que acelera, no crescimento, ou que achata, no decaimento. Aplicar PA e PG é, antes de tudo, decidir qual desses dois modelos descreve a situação.

Essa decisão aparece em fileiras de assentos, treinos, produção, juros, depreciação de veículos, populações, bactérias e propagação de mensagens. Nesta parte, o objetivo é reconhecer o modelo a partir do enunciado, traduzir os dados para primeiro termo e razão, escolher entre termo geral e soma, e interpretar o resultado sem confundir o valor em um período com o total acumulado.

![Gráfico comparando dois crescimentos a partir de mil reais: a progressão aritmética dos juros simples sobe em linha reta de cem em cem, enquanto a progressão geométrica dos juros compostos sobe em curva cada vez mais inclinada](images/aplicacoes-pa-pg.webp)

## 2. Fundamentos Básicos

O sinal de uma PA é a variação em quantidade fixa. Expressões como aumenta $30$ unidades por mês, perde $50$ litros por dia, cada fileira tem $2$ cadeiras a mais que a anterior e o preço cai $200$ reais a cada ano indicam soma ou subtração constante. Nesse caso, a razão $r$ é essa quantidade com sinal: positiva no crescimento, negativa na redução. O termo de posição $n$ e a soma dos $n$ primeiros termos são dados por:

$$a_n = a_1 + (n-1) \cdot r \qquad \text{e} \qquad S_n = \dfrac{n \cdot (a_1 + a_n)}{2}.$$

O sinal de uma PG é a variação em fator fixo. Expressões como dobra a cada hora, cresce $10\%$ ao ano, perde $20\%$ do valor por ano e cai à metade a cada seis horas indicam multiplicação constante. A razão $q$ é o fator de cada passo, e o percentual precisa ser convertido: aumentar $10\%$ é multiplicar por $1{,}10$; aumentar $25\%$, por $1{,}25$; reduzir $20\%$, por $0{,}80$; cair à metade, por $0{,}5$. Para a PG, valem:

$$a_n = a_1 \cdot q^{\,n-1} \qquad \text{e} \qquad S_n = a_1 \cdot \dfrac{q^{\,n} - 1}{q - 1}, \quad q \neq 1.$$

A pergunta que separa os modelos é simples: o que se repete a cada passo, uma quantidade ou um percentual? Se a produção passa de $200$ para $230$ e depois para $260$ unidades, repete-se a soma de $30$: é uma PA de razão $r = 30$. Se uma população passa de $10\,000$ para $11\,000$ e depois para $12\,100$ habitantes, repete-se o fator $1{,}10$: é uma PG de razão $q = 1{,}10$, embora os aumentos absolutos sejam diferentes. Crescer sempre o mesmo tanto e crescer sempre o mesmo percentual são frases parecidas com matemáticas opostas.

Também é preciso separar duas perguntas distintas. O termo geral responde quanto vale a grandeza em determinado período: o saldo no quarto mês, a produção no décimo mês. A soma responde quanto foi acumulado ao longo de vários períodos: o total produzido em dez meses, o total de quilômetros de um plano. Confundir as duas é um dos erros mais frequentes nas aplicações.

## 3. Aprofundamento Técnico e Mecanismos

A tradução segue sempre o mesmo roteiro: identificar a grandeza e o passo de tempo, decidir o modelo, extrair primeiro termo e razão, verificar se o pedido é um termo ou uma soma e, ao final, conferir se o resultado faz sentido no contexto, com a unidade correta.

O ponto mais delicado é a contagem do tempo. Muitos enunciados dão um valor inicial, no instante zero, e perguntam pelo valor após certo número de períodos. Se uma cultura começa com $200$ bactérias e dobra a cada hora, após quatro horas houve quatro duplicações: $200 \cdot 2^4 = 3\,200$. Como PG com $a_1 = 200$ no instante inicial, esse valor é o quinto termo, $a_5 = 200 \cdot 2^{5-1}$. O expoente conta quantas vezes o fator foi aplicado. Na PA vale o mesmo cuidado: um tanque com $900$ litros que perde $50$ por dia esvazia quando $900 - 50t = 0$, após $18$ dias.

Nas finanças, os dois modelos têm nomes próprios. Nos **juros simples**, o juro incide sobre o capital inicial $C$, e o montante após $t$ períodos é $M = C \cdot (1 + i \cdot t)$, uma PA de razão $C \cdot i$. Nos **juros compostos**, o juro incide sobre o montante anterior, e $M = C \cdot (1+i)^t$, uma PG de razão $1+i$. A taxa $i$, na forma decimal, precisa estar na mesma unidade de tempo de $t$. A mesma estrutura descreve a depreciação percentual: um carro de $50\,000$ reais que perde $20\%$ ao ano vale, após dois anos, $50\,000 \cdot 0{,}80^2 = 32\,000$ reais.

Quando o pedido é um total acumulado, entram as fórmulas de soma. Um corredor que corre $5$ quilômetros no primeiro dia e aumenta $2$ por dia corre, no décimo dia, $a_{10} = 5 + 9 \cdot 2 = 23$ quilômetros; o total dos dez dias é $S_{10} = \dfrac{10 \cdot (5 + 23)}{2} = 140$ quilômetros. Em uma corrente em que $3$ pessoas compartilham na primeira rodada e cada rodada triplica os compartilhamentos, a sexta rodada tem $3 \cdot 3^{5} = 729$, enquanto o total das seis é $S_6 = 3 \cdot \dfrac{3^6 - 1}{3 - 1} = 1\,092$. Com termos positivos, o total acumulado supera o último termo, um teste rápido de coerência.

Há ainda o caminho inverso: descobrir em quanto tempo um patamar é atingido. Na PA, resolve-se a equação do primeiro grau; na PG, a exponencial, muitas vezes reconhecendo potências: dobrando a cada hora a partir de $200$, atingir $6\,400$ exige $2^t = 32$, logo $t = 5$ horas. Se a solução não for inteira, vale o primeiro período inteiro que ultrapassa o patamar.

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM, as aplicações aparecem disfarçadas de situações do cotidiano, e raramente o enunciado usa as palavras progressão aritmética ou geométrica. O trabalho principal é a modelagem: reconhecer se a variação é aditiva ou multiplicativa, montar primeiro termo e razão, e só então calcular. Quem pula a modelagem perde a questão mesmo sabendo todas as fórmulas.

A primeira pegadinha é a troca entre quantidade fixa e percentual fixo: aumento de $100$ reais por mês é PA; de $10\%$ por mês é PG, ainda que no primeiro mês coincidam. A segunda é a conversão em fator: crescer $10\%$ é multiplicar por $1{,}10$, não por $0{,}10$; perder $20\%$ é multiplicar por $0{,}80$, não por $0{,}20$. A terceira é a contagem de períodos a partir do instante zero: após três anos de crescimento anual, o expoente é três.

A quarta pegadinha é confundir termo com soma. Se a pergunta é quanto foi produzido no décimo mês, usa-se o termo geral; se é quanto foi produzido nos dez meses, usa-se a soma. As alternativas costumam trazer os dois valores, um para cada leitura. Também é comum pedir apenas os juros, e não o montante: nesse caso, calcula-se o montante e subtrai-se o capital inicial. E atenção às unidades: taxa mensal com tempo dado em anos, ou o contrário, exige conversão antes de qualquer conta.

Por fim, desconfie de crescimentos que mudam de regime no meio do problema: resolve-se cada trecho com seu modelo, usando o valor final de um como inicial do seguinte.

## 5. Exemplo Resolvido Passo a Passo

Uma pessoa tem $1\,000$ reais para aplicar por quatro meses e recebe duas propostas com a mesma taxa de $10\%$ ao mês: na proposta A, juros simples; na proposta B, juros compostos. Qual é o montante de cada proposta ao final dos quatro meses, e qual é a diferença entre elas?

Passo um: modelar cada proposta. Na proposta A, o juro mensal é sempre $10\%$ de $1\,000$, ou seja, $100$ reais por mês. Os saldos formam uma PA de primeiro termo $1\,000$ e razão $r = 100$. Na proposta B, o saldo é multiplicado por $1{,}10$ a cada mês, formando uma PG de primeiro termo $1\,000$ e razão $q = 1{,}10$. Nos dois casos, o valor inicial corresponde ao instante zero, e quatro meses significam quatro aplicações do passo.

Passo dois: calcular a proposta A. Após quatro meses, o montante é $M = 1\,000 + 4 \cdot 100 = 1\,400$ reais, o que também sai da fórmula $M = C \cdot (1 + i \cdot t) = 1\,000 \cdot (1 + 0{,}10 \cdot 4) = 1\,000 \cdot 1{,}40 = 1\,400$ reais. Os juros recebidos são $400$ reais.

Passo três: calcular a proposta B. Após quatro meses, o montante é $M = 1\,000 \cdot 1{,}10^4$. Como $1{,}10^2 = 1{,}21$ e $1{,}21^2 = 1{,}4641$, tem-se $M = 1\,464{,}10$ reais, com juros de $464{,}10$ reais. Conferindo mês a mês: $1\,100$, $1\,210$, $1\,331$ e $1\,464{,}10$ reais, sempre multiplicando o saldo anterior por $1{,}10$.

Passo quatro: comparar e interpretar. A diferença é $1\,464{,}10 - 1\,400 = 64{,}10$ reais a favor dos juros compostos, porque neles os juros de cada mês também rendem nos seguintes. Em prazos curtos a diferença é pequena, mas cresce com o tempo, pois a PG acelera enquanto a PA mantém o passo fixo, como mostra a figura. Se a pergunta fosse apenas pelos juros, as respostas seriam $400$ e $464{,}10$ reais.

## Pontos-chave

- Variação em quantidade fixa forma uma PA; variação em fator ou percentual fixo forma uma PG.
- Aumentar $10\%$ é multiplicar por $1{,}10$; reduzir $20\%$ é multiplicar por $0{,}80$; dobrar é multiplicar por $2$; cair à metade é multiplicar por $0{,}5$.
- Termo geral responde o valor em um período; soma responde o total acumulado em vários períodos.
- Juros simples geram montante em PA, $M = C \cdot (1 + i \cdot t)$; juros compostos geram montante em PG, $M = C \cdot (1+i)^t$.
- Depreciação percentual, população e divisão celular são PG; fileiras, treinos e produção com aumento fixo são PA.
- O valor inicial costuma ser o instante zero: após $t$ períodos, o passo foi aplicado $t$ vezes.
- Taxa e tempo precisam estar na mesma unidade, e juros são o montante menos o capital inicial.
- No ENEM, a modelagem vem antes da fórmula: identificar o que se repete a cada passo decide a questão.

## Fontes

- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson; HAZZAN, Samuel. Fundamentos de Matemática Elementar: Sequências, Matrizes, Determinantes e Sistemas. São Paulo: Atual.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
