# 29.3 - Binômio de Newton: Termo Geral (Avançado)

## 1. Intuição e Cenário Real

Os coeficientes binomiais crescem do início do desenvolvimento até o meio e depois decrescem, como uma montanha simétrica. Saber onde está o pico, qual é o termo central e qual termo é numericamente o maior quando substituímos valores são perguntas naturais, e o termo geral responde a todas com a razão entre termos consecutivos.

Neste nível final, tratamos do termo central para expoentes pares e ímpares, do maior coeficiente, da razão entre termos vizinhos, do maior termo numérico de um desenvolvimento com valores dados e de aplicações em probabilidade e estimativas. É o fechamento do binômio de Newton como ferramenta completa.

![Diagrama do termo central para expoente par e ímpar e da razão entre termos consecutivos](images/termo-geral-avancado.svg)

## 2. Fundamentos Básicos

O desenvolvimento de $(a+b)^n$ tem $n+1$ termos. Se $n$ é par, $n+1$ é ímpar e há um único **termo central**, na posição $(n+2)/2$, correspondente a $p=n/2$. Em $(x+y)^6$, são sete termos e o central é o quarto, com $p=3$: $\binom{6}{3}x^3y^3 = 20x^3y^3$. Se $n$ é ímpar, $n+1$ é par e há dois termos centrais, com $p=(n-1)/2$ e $p=(n+1)/2$. Em $(x+y)^7$, os centrais são o quarto e o quinto termos, $35x^4y^3$ e $35x^3y^4$, com coeficientes iguais pela simetria.

O maior coeficiente binomial da linha é o central, ou os dois centrais empatados. Isso decorre da razão entre binomiais consecutivos: $\binom{n}{p+1}/\binom{n}{p} = (n-p)/(p+1)$, que é maior que um enquanto $p < (n-1)/2$ e menor que um depois. Os coeficientes crescem até o meio e decrescem em seguida, sem oscilações.

Para os termos completos, a razão entre consecutivos é:

$$\frac{T_{p+2}}{T_{p+1}} = \frac{n-p}{p+1} \cdot \frac{b}{a}.$$

Essa razão é a chave para encontrar o maior termo numérico quando $a$ e $b$ são números positivos: os termos crescem enquanto a razão é maior que um e passam a decrescer quando ela fica menor que um. O maior termo é aquele em que a razão cruza o valor um.

## 3. Aprofundamento Técnico e Mecanismos

Exemplo: em $(1+2)^7$, qual é o maior termo do desenvolvimento? Aqui $a=1$, $b=2$, $n=7$, e a razão é $\frac{7-p}{p+1} \cdot 2$. Ela é maior que um quando $2(7-p) > p+1$, ou seja, $14-2p > p+1$, $13 > 3p$, $p < 13/3$. Os termos crescem até $p=5$ ser alcançado a partir de $p=4$, e o maior termo corresponde a $p=5$: $T_6 = \binom{7}{5}2^5 = 21 \cdot 32 = 672$. Conferindo os vizinhos: $p=4$ dá $\binom{7}{4}2^4 = 35 \cdot 16 = 560$ e $p=6$ dá $\binom{7}{6}2^6 = 7 \cdot 64 = 448$. O pico está deslocado do centro porque $b$ é maior que $a$.

Esse deslocamento tem leitura probabilística: numa distribuição binomial com probabilidade de sucesso $q$, o número mais provável de sucessos fica perto de $nq$. Em dez lançamentos de moeda honesta, o mais provável é cinco caras, o termo central. Se a probabilidade de sucesso é $0{,}8$ em dez tentativas, o mais provável fica perto de oito sucessos. O maior termo do desenvolvimento de $(0{,}2+0{,}8)^{10}$ indica esse valor.

Outra aplicação é a soma de termos em progressão: a razão entre termos consecutivos também permite comparar termos distantes e provar desigualdades, como mostrar que o termo central de $(1+1)^{2n}$ é o maior dos $2n+1$ termos e, portanto, $\binom{2n}{n} > 4^n/(2n+1)$, pois a soma de todos é $4^n$ e nenhum termo supera o central. Estimativas desse tipo aparecem em olimpíadas e em análise de algoritmos.

Também vale o problema inverso: dado que dois termos consecutivos são iguais, encontrar $n$ ou a razão $b/a$. Se em $(1+x)^n$ os coeficientes de $x^3$ e $x^4$ são iguais, então $\binom{n}{3} = \binom{n}{4}$, o que pela simetria ou pela razão dá $n=7$. Igualdade de binomiais de mesmo numerador significa índices iguais ou complementares, fato já estudado nos números binomiais.

## 4. Como o ENEM Cobra e Pegadinhas

Neste nível, os pedidos típicos são termo central, maior coeficiente e, em provas mais exigentes, maior termo numérico ou número mais provável de sucessos. O ENEM pode apresentar o maior coeficiente disfarçado em probabilidade máxima, mas a estrutura é a do pico da distribuição binomial.

As pegadinhas: primeira, confundir termo central com maior termo numérico quando $a \ne b$; o central é posição, o maior depende dos valores. Segunda, errar a contagem dos centrais com $n$ ímpar, esquecendo que são dois. Terceira, aplicar a razão entre termos com os índices trocados, invertendo a desigualdade e achando o menor termo em vez do maior. Quarta, esquecer que a razão inclui o fator $b/a$, não só a parte binomial.

Quinta pegadinha: com termos negativos, falar em maior termo exige cuidado entre maior valor e maior módulo; em geral as questões pedem o maior em módulo ou restringem a valores positivos. Sexta: em probabilidade, o número mais provável de sucessos não é necessariamente a média $nq$ exata quando ela não é inteira; é o inteiro vizinho indicado pela razão entre termos.

## 5. Exemplo Resolvido Passo a Passo

Determine o termo central de $(2x+3y)^8$ e o maior termo numérico do desenvolvimento de $(1+3)^6$.

Passo um: em $(2x+3y)^8$, $n=8$ é par, há nove termos e o central é o quinto, com $p=4$. O termo é $\binom{8}{4}(2x)^4(3y)^4 = 70 \cdot 16x^4 \cdot 81y^4 = 90720x^4y^4$.

Passo dois: em $(1+3)^6$, $a=1$, $b=3$, $n=6$. A razão entre termos consecutivos é $\frac{6-p}{p+1} \cdot 3$, maior que um quando $3(6-p) > p+1$, isto é, $18-3p > p+1$, $17 > 4p$, $p < 17/4 = 4{,}25$. Os termos crescem até $p=5$, que é o maior: $T_6 = \binom{6}{5}3^5 = 6 \cdot 243 = 1458$.

Passo três: conferindo os vizinhos, $p=4$ dá $\binom{6}{4}3^4 = 15 \cdot 81 = 1215$ e $p=6$ dá $3^6 = 729$. O maior termo é de fato $1458$, bem deslocado do termo central, que seria $p=3$ com valor $\binom{6}{3}3^3 = 540$. A lição é clara: centro é posição; pico numérico depende dos valores de $a$ e $b$.

## 6. Conexões e Treino Guiado

A razão entre termos consecutivos é um caso particular de uma ideia maior: comparar termos vizinhos para entender o comportamento global de uma sequência. O mesmo gesto aparece em progressões geométricas, onde a razão é constante, e em séries infinitas, onde a razão decide convergência. No binômio, a razão diminui com $p$, o que garante um único pico e torna a busca pelo maior termo uma simples desigualdade linear.

Um exercício completo: em $(2+3)^8$, encontre o maior termo. A razão é $\frac{8-p}{p+1} \cdot \frac{3}{2}$, maior que um quando $3(8-p) > 2(p+1)$, ou seja, $24-3p > 2p+2$, $22 > 5p$, $p < 4{,}4$. O maior termo corresponde a $p=5$ e vale $\binom{8}{5}2^3 3^5 = 56 \cdot 8 \cdot 243 = 108864$. A soma total é $5^8 = 390625$, e o maior termo representa cerca de vinte e oito por cento dela, uma concentração típica das distribuições binomiais com $n$ moderado.

Essa concentração tem consequência prática em estimativas: somar apenas os termos próximos do pico já aproxima bem o total, e os termos das extremidades contribuem pouco. Em probabilidade, isso significa que resultados muito afastados da média são raros, fundamento intuitivo dos intervalos de confiança. A matemática do termo geral, nascida como álgebra escolar, sustenta assim uma das intuições mais usadas da estatística aplicada.

Para consolidar, refaça o caminho inteiro numa única questão: dado $(1+2x)^9$, determine o termo central, o maior coeficiente, o coeficiente de $x^4$ e, para $x=1$, o maior termo numérico. Cada pedido usa uma ferramenta desta sequência de aulas, e resolvê-los em conjunto mostra que posição, coeficiente, expoente e valor são quatro leituras diferentes do mesmo desenvolvimento.

Um fechamento numérico ajuda a fixar a intuição do pico: em $(1+1)^8$, o maior termo é o central, $\binom{8}{4} = 70$, diante de uma soma total de $256$. Em $(1+3)^8$, o pico desloca-se para $p=6$, com termo $\binom{8}{6}3^6 = 28 \cdot 729 = 20412$, diante de uma soma de $4^8 = 65536$. Nos dois casos, um único termo concentra mais de um quarto do total, e é essa concentração que torna a razão entre termos consecutivos uma ferramenta tão econômica para localizar o máximo sem expandir o desenvolvimento inteiro.

## Pontos-chave

- $n$ par: um termo central, $p=n/2$; $n$ ímpar: dois termos centrais com coeficientes iguais.
- Maior coeficiente binomial fica no meio da linha; coeficientes crescem até lá e decrescem depois.
- Razão entre termos consecutivos: $\frac{T_{p+2}}{T_{p+1}} = \frac{n-p}{p+1} \cdot \frac{b}{a}$.
- Maior termo numérico é onde a razão cruza um; desloca-se do centro se $a \ne b$.
- Em probabilidade binomial, o número mais provável de sucessos fica perto de $nq$.

## Fontes

- MORGADO, Augusto César; CARVALHO, João Bosco Pitombeira; CARVALHO, Paulo Cezar Pinto; FERNANDEZ, Pedro. Análise Combinatória e Probabilidade. Rio de Janeiro: SBM.
- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
