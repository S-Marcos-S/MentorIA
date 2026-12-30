# 6.1 - Progressão Geométrica: Definição e Termo Geral (Fundamentos)

## 1. Intuição e Cenário Real

Imagine uma mensagem que começa com $2$ compartilhamentos. Na hora seguinte, são $6$; depois, $18$; depois, $54$. Repare que não estamos somando sempre a mesma quantidade: estamos **multiplicando** sempre pelo mesmo número, o $3$. Cada valor é o triplo do anterior.

Essa é a ideia da **progressão geométrica**, abreviada por PG: uma sequência em que cada termo, a partir do segundo, é obtido multiplicando o termo anterior por uma constante fixa. Essa constante é a **razão** da progressão, representada pela letra $q$. Na sequência $2$, $6$, $18$, $54$, $\ldots$, a razão é $q = 3$. Na sequência $80$, $40$, $20$, $10$, $\ldots$, cada termo é metade do anterior, logo $q = \dfrac{1}{2}$. Na sequência $5$, $-10$, $20$, $-40$, $\ldots$, multiplicamos sempre por $-2$, portanto $q = -2$ e os sinais alternam.

Na progressão aritmética, soma-se sempre o mesmo valor e o crescimento é linear. Na PG, multiplica-se sempre pelo mesmo fator e a variação é proporcional ao tamanho atual: quanto maior o termo, maior o salto seguinte, quando $q$ é maior que $1$. É por isso que fenômenos multiplicativos crescem tão rápido.

Nesta primeira parte, o objetivo é reconhecer uma PG, calcular sua razão, classificar seu comportamento básico e usar a fórmula do **termo geral**, que permite encontrar qualquer termo sem escrever a sequência inteira. Soma dos termos e aplicações mais elaboradas ficam para as próximas partes.

![Gráfico de barras da progressão geométrica 3, 6, 12, 24 e 48, com razão 2, mostrando cada termo como o dobro do anterior e crescimento cada vez mais rápido](images/progressao-geometrica-termo-geral.webp)

## 2. Fundamentos Básicos

Formalmente, uma sequência $(a_1, a_2, a_3, a_4, \ldots)$ é uma progressão geométrica quando existe uma constante $q$ tal que cada termo é o anterior multiplicado por $q$:

$$a_2 = a_1 \cdot q, \qquad a_3 = a_2 \cdot q, \qquad a_4 = a_3 \cdot q, \qquad \ldots$$

De modo geral, $a_{n+1} = a_n \cdot q$. O índice indica a posição: $a_1$ é o primeiro termo, $a_2$ é o segundo, e $a_n$ é o termo de posição $n$. Para descobrir a razão de uma PG já escrita, dividimos um termo pelo anterior: $q = \dfrac{a_2}{a_1} = \dfrac{a_3}{a_2} = \dfrac{a_4}{a_3}$, desde que os denominadores sejam diferentes de zero. Por exemplo, em $3$, $12$, $48$, $192$, temos $\dfrac{12}{3} = 4$ e $\dfrac{48}{12} = 4$, logo $q = 4$.

O comportamento depende da razão e do sinal de $a_1$. Com $a_1$ positivo e $q$ maior que $1$, os termos crescem: $3$, $6$, $12$, $24$, $\ldots$ Com $a_1$ positivo e $q$ entre $0$ e $1$, diminuem em direção a zero: $64$, $32$, $16$, $8$, $\ldots$ Se $q = 1$, a PG é constante: $7$, $7$, $7$, $\ldots$ Se $q$ é negativo, os sinais alternam e a PG é oscilante: $4$, $-8$, $16$, $-32$, $\ldots$ E se $a_1$ é negativo e $q$ é maior que $1$, os termos ficam cada vez mais negativos, como em $-3$, $-6$, $-12$, $\ldots$ Classificar só pelo $q$ pode enganar; observe também o sinal de $a_1$.

Agora, como encontrar um termo distante, por exemplo o vigésimo, sem multiplicar dezenove vezes? É para isso que serve o termo geral. Observe o padrão de escrita de cada termo em função de $a_1$ e de $q$:

$$a_2 = a_1 \cdot q, \qquad a_3 = a_1 \cdot q^2, \qquad a_4 = a_1 \cdot q^3, \qquad a_5 = a_1 \cdot q^4.$$

O expoente é sempre um a menos que a posição, porque do primeiro termo até o termo de posição $n$ fazemos $n - 1$ multiplicações por $q$. Assim, a fórmula do termo geral da PG é:

$$a_n = a_1 \cdot q^{n-1}.$$

Nela, $a_n$ é o termo procurado, $a_1$ é o primeiro termo, $q$ é a razão e $n$ é a posição. Por exemplo, na PG $3$, $6$, $12$, $24$, $\ldots$, temos $a_1 = 3$ e $q = 2$. O décimo termo é $a_{10} = 3 \cdot 2^{9} = 3 \cdot 512 = 1536$.

## 3. Aprofundamento Técnico e Mecanismos

A fórmula do termo geral também funciona a partir de qualquer termo conhecido, não só do primeiro. Para ir do termo de posição $k$ até o termo de posição $n$, multiplicamos por $q$ um total de $n - k$ vezes, o que dá:

$$a_n = a_k \cdot q^{n-k}.$$

Por exemplo, se $a_4 = 24$ e $q = 2$, então $a_7 = 24 \cdot 2^{7-4} = 192$. Retroceder é dividir por $q$: se $a_5 = 96$ e $q = 2$, então $a_1 = 6$.

Com a fórmula, também descobrimos a razão quando conhecemos dois termos não consecutivos. Suponha que $a_2 = 6$ e $a_5 = 48$. Do segundo para o quinto termo são três multiplicações por $q$, logo $a_5 = a_2 \cdot q^3$, isto é, $48 = 6 \cdot q^3$. Daí $q^3 = 8$ e $q = 2$. Em seguida, $a_1 = \dfrac{a_2}{q} = \dfrac{6}{2} = 3$. O raciocínio é sempre contar quantos saltos separam as posições: o expoente é a diferença entre os índices.

Outra pergunta comum é descobrir a posição de um valor dado. Na PG $5$, $15$, $45$, $135$, $\ldots$, com $a_1 = 5$ e $q = 3$, em que posição aparece o número $3645$? Montamos a equação $5 \cdot 3^{n-1} = 3645$, dividimos por $5$ e obtemos $3^{n-1} = 729$. Como $729 = 3^6$, temos $n - 1 = 6$ e, portanto, $n = 7$. O valor $3645$ é o sétimo termo.

Uma propriedade simples ajuda a conferir contas com três termos consecutivos: o termo do meio, elevado ao quadrado, é igual ao produto dos vizinhos. Em $3$, $6$, $12$, temos $6^2 = 36$ e $3 \cdot 12 = 36$.

Casos especiais: se $q = 0$, a sequência vira $a_1$, $0$, $0$, $\ldots$; nas questões escolares, em geral $q$ é diferente de zero. O essencial é: PG é multiplicação repetida pelo mesmo fator, e o termo geral conta quantas vezes ele foi aplicado.

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM, a PG raramente aparece com esse nome. Ela surge em situações de multiplicação repetida: população que dobra a cada período, juros compostos, folha dobrada várias vezes, figura com metade da área a cada etapa. O primeiro passo é traduzir: valor inicial, fator de multiplicação e o que cada posição representa.

A pegadinha mais comum é o expoente. Como $a_n = a_1 \cdot q^{n-1}$, o expoente é $n - 1$, e não $n$. Isso se conecta com outra armadilha frequente: o instante inicial. Se uma cultura tem $200$ bactérias no instante zero e dobra a cada hora, o valor inicial pode ser tratado como $a_1 = 200$, correspondente à hora zero; depois de uma hora, são $400$; depois de duas, $800$. Após $t$ horas, a quantidade é $200 \cdot 2^t$. Contar as posições com calma, montando uma tabelinha com os primeiros valores, evita errar por um período a mais ou a menos.

Outra pegadinha é confundir variação percentual com razão. Se algo aumenta $20\%$ ao mês, a razão não é $0{,}20$, e sim $q = 1{,}20$, porque o novo valor é o anterior mais $20\%$ dele, ou seja, $120\%$ do anterior. Se algo diminui $20\%$, a razão é $q = 0{,}80$. Em juros compostos de $10\%$ ao período, multiplica-se por $1{,}10$ a cada período, e é exatamente essa multiplicação repetida que forma a PG.

Também é comum dar dois termos afastados e pedir outro, ou dar o valor final e pedir o número de períodos: escreva a relação entre os termos conhecidos e isole a potência de $q$. Em contextos como população, área e dinheiro, $q$ negativo indica erro de interpretação, pois essas grandezas não alternam de sinal.

Por último, não confunda PG com PA: $100$, $150$, $200$, $250$ é PA, com aumentos iguais; $100$, $150$, $225$, $337{,}5$ é PG, com cada termo multiplicado por $1{,}5$. Testar os quocientes decide em segundos.

## 5. Exemplo Resolvido Passo a Passo

Uma rede de compartilhamentos registra, na primeira hora, $2$ compartilhamentos de um vídeo. A cada hora, o número de compartilhamentos triplica em relação à hora anterior. Quantos compartilhamentos haverá na oitava hora, contando a primeira hora como posição $1$? E em que hora o número de compartilhamentos será $1458$?

Passo um: identificar os dados da PG. O primeiro termo é $a_1 = 2$. Como o número triplica a cada hora, a razão é $q = 3$. A sequência começa assim: $2$, $6$, $18$, $54$, $162$, $\ldots$ Confira os quocientes: $\dfrac{6}{2} = 3$ e $\dfrac{18}{6} = 3$, como esperado.

Passo dois: aplicar o termo geral para a oitava hora. Usamos $a_n = a_1 \cdot q^{n-1}$ com $n = 8$:

$$a_8 = 2 \cdot 3^{8-1} = 2 \cdot 3^7 = 2 \cdot 2187 = 4374.$$

Na oitava hora, haverá $4374$ compartilhamentos. Repare que o expoente foi $7$, e não $8$, porque da primeira até a oitava hora ocorrem sete multiplicações por $3$.

Passo três: encontrar a posição do valor $1458$. Montamos a equação $2 \cdot 3^{n-1} = 1458$ e dividimos os dois lados por $2$, obtendo $3^{n-1} = 729$. Como $729 = 3^6$, segue que $n - 1 = 6$ e, portanto, $n = 7$. O número de compartilhamentos será $1458$ na sétima hora.

Conferindo: $2$, $6$, $18$, $54$, $162$, $486$, $1458$, $4374$. O sétimo termo é $1458$ e o oitavo é $4374$, confirmando os resultados. O roteiro é sempre: identificar $a_1$ e $q$, contar os saltos e aplicar o termo geral com expoente igual ao número de saltos.

## Pontos-chave

- Progressão geométrica é a sequência em que cada termo, a partir do segundo, é o anterior multiplicado por uma constante $q$, chamada razão.
- A razão é o quociente entre termos consecutivos: $q = \dfrac{a_{n+1}}{a_n}$; todos esses quocientes precisam ser iguais para a sequência ser uma PG.
- Termo geral: $a_n = a_1 \cdot q^{n-1}$; o expoente $n - 1$ conta as multiplicações do primeiro termo até a posição $n$.
- A partir de qualquer termo conhecido: $a_n = a_k \cdot q^{n-k}$; o expoente é a diferença entre as posições.
- Com $a_1$ positivo: $q$ maior que $1$ faz crescer, $q$ entre $0$ e $1$ faz diminuir em direção a zero, $q = 1$ é constante e $q$ negativo alterna os sinais.
- Aumento de $20\%$ corresponde a $q = 1{,}20$; redução de $20\%$ corresponde a $q = 0{,}80$.
- Em três termos consecutivos, o quadrado do termo do meio é o produto dos vizinhos.
- Cuidado com o instante inicial: monte os primeiros valores para não errar a contagem das posições por um período.

## Fontes

- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson; HAZZAN, Samuel. Fundamentos de Matemática Elementar: Sequências, Matrizes, Determinantes e Sistemas. São Paulo: Atual.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
