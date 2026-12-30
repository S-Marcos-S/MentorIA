# 35.1 - Logaritmos: Definição e Existência (Fundamentos)

## 1. Intuição e Cenário Real

Imagine uma cultura de bactérias que começa com $1$ indivíduo e dobra a cada hora. Depois de $1$ hora, são $2$; depois de $2$ horas, $4$; depois de $3$ horas, $8$. Agora inverta a pergunta: quanto tempo leva para a cultura chegar a $1024$ bactérias? Como $2^{10} = 1024$, a resposta é $10$ horas. Repare no que foi procurado: não era o resultado da potência, e sim o **expoente** que produz um resultado conhecido.

É exatamente essa pergunta invertida que o logaritmo responde. Na potenciação $2^{10} = 1024$, conhecemos a base e o expoente e calculamos o resultado. No logaritmo, conhecemos a base e o resultado e procuramos o expoente. Dizemos que o logaritmo de $1024$ na base $2$ é $10$, e escrevemos $\log_2 1024 = 10$.

Essa ideia aparece sempre que precisamos descobrir "em quanto tempo" algo exponencial atinge certo valor, e nas escalas que comprimem valores enormes ou minúsculos: pH, decibéis, magnitude de terremotos, decaimento do carbono-14.

Nesta aula: definição, condições de existência e os logaritmos decimal e neperiano. Propriedades e equações ficam para as próximas partes.

## 2. Fundamentos Básicos

Dados números reais $a$ e $b$, com $a > 0$, $a \neq 1$ e $b > 0$, o **logaritmo de $b$ na base $a$** é o número real $x$ tal que $a$ elevado a $x$ resulta em $b$. Em símbolos:

$$\log_a b = x \iff a^x = b, \qquad \text{com } a > 0, \ a \neq 1 \text{ e } b > 0.$$

Cada elemento tem nome próprio. O número $a$ é a **base**, o número $b$ é o **logaritmando** e o resultado $x$ é o **logaritmo**. Na leitura, $\log_2 8 = 3$ se lê "o logaritmo de $8$ na base $2$ é igual a $3$", porque $2^3 = 8$. O ponto essencial é guardar que **o logaritmo é um expoente**: ele não é uma operação misteriosa nova, é apenas o expoente procurado, escrito de outro jeito.

Para calcular um logaritmo, transformamos a igualdade logarítmica em igualdade de potências e procuramos o expoente. Por exemplo, $\log_3 81 = 4$, porque $3^4 = 81$. Da mesma forma, $\log_5 \dfrac{1}{25} = -2$, porque $5^{-2} = \dfrac{1}{25}$: o resultado pode ser negativo. E $\log_4 8 = \dfrac{3}{2}$, porque $4^{3/2} = 2^3 = 8$: o expoente também pode ser fracionário.

![Diagrama da equivalência entre logaritmo e potência, com condições de existência](images/logaritmos-definicao.webp)

Duas consequências imediatas da definição valem para qualquer base válida. Como $a^0 = 1$, temos $\log_a 1 = 0$: o logaritmo de $1$ é sempre zero. Como $a^1 = a$, temos $\log_a a = 1$: o logaritmo da própria base é sempre um. Assim, $\log_7 1 = 0$, $\log_7 7 = 1$ e $\log_{10} 10 = 1$, sem nenhuma conta.

## 3. Aprofundamento Técnico e Mecanismos

As restrições $a > 0$, $a \neq 1$ e $b > 0$ são as **condições de existência** do logaritmo, e cada uma tem motivo ligado à função exponencial estudada na aula anterior. Como $a^x > 0$ para toda base válida e todo $x$ real, o resultado da potência nunca é zero nem negativo; portanto, não existe expoente que produza $b \leq 0$, e o logaritmando precisa ser positivo: $b > 0$. Não existem, nos reais, $\log_2 0$ nem $\log_2 (-8)$.

A base também é restrita. Se $a = 1$, então $1^x = 1$ para todo $x$: a equação $1^x = b$ ou não tem solução, quando $b \neq 1$, ou tem infinitas, quando $b = 1$, e o logaritmo deixaria de ser um número bem definido. Se $a = 0$, $0^x$ não está definida para $x \leq 0$. Se $a$ fosse negativo, potências como $(-2)^{1/2}$ não existiriam nos reais. Exigir $a > 0$ e $a \neq 1$ garante que, para cada $b > 0$, existe exatamente um expoente $x$ com $a^x = b$, pois a exponencial é injetora e sua imagem é $(0, +\infty)$.

Quando a base ou o logaritmando contêm uma incógnita, as condições de existência viram inequações que precisam ser resolvidas antes de qualquer cálculo. Por exemplo, $\log_3 (x - 4)$ só existe se $x - 4 > 0$, ou seja, $x > 4$. Já $\log_{x-1} 8$ exige $x - 1 > 0$ e $x - 1 \neq 1$, isto é, $x > 1$ e $x \neq 2$. Se os dois elementos tiverem incógnita, como em $\log_{x-1} (x + 3)$, impomos as três condições ao mesmo tempo: $x - 1 > 0$, $x - 1 \neq 1$ e $x + 3 > 0$, o que resulta em $x > 1$ e $x \neq 2$. Guardar esse domínio é indispensável nas equações logarítmicas, porque uma raiz encontrada na conta só é aceita se respeitar as condições de existência.

Dois logaritmos recebem notação própria por aparecerem o tempo todo. O **logaritmo decimal** tem base $10$ e se escreve simplesmente $\log b$, sem indicar a base: $\log 1000 = 3$, porque $10^3 = 1000$, e $\log 0{,}01 = -2$, porque $10^{-2} = 0{,}01$. Ele é a base das escalas de pH, decibéis e magnitude de terremotos. O **logaritmo neperiano**, também chamado de natural, tem base $e \approx 2{,}718$ e se escreve $\ln b$: assim, $\ln e = 1$, $\ln 1 = 0$ e $\ln e^5 = 5$. A constante $e$ surge naturalmente em crescimento contínuo, juros compostos com capitalização instantânea e decaimento radioativo, por isso o logaritmo neperiano domina as aplicações em ciências e economia. Atenção à notação: em alguns contextos, principalmente em computação, $\log$ pode indicar base $2$; no ENEM e nos vestibulares brasileiros, $\log$ sem base indicada é base $10$.

Perceba ainda o sinal do resultado: base maior que $1$ com logaritmando maior que $1$ dá logaritmo positivo, como $\log_2 8 = 3$; com logaritmando entre $0$ e $1$, dá logaritmo negativo, como $\log_2 \dfrac{1}{8} = -3$, sem problema de existência.

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM, o logaritmo aparece quase sempre dentro de um contexto de escala ou de crescimento: pH de uma solução, intensidade sonora, magnitude de terremoto, tempo para uma população ou um capital atingir certo valor, decaimento de uma substância. A questão costuma fornecer a fórmula com o logaritmo já montado e pedir a interpretação: dado o valor da escala, encontrar a grandeza, ou dada a grandeza, encontrar o valor da escala. Quem domina a equivalência $\log_a b = x \iff a^x = b$ traduz a fórmula para potência e resolve.

A pegadinha mais comum é esquecer as condições de existência. Alternativas com logaritmando zero ou negativo, ou com base $1$, zero ou negativa, descrevem expressões que simplesmente não existem nos reais. Outra pegadinha é confundir os papéis: em $\log_2 8 = 3$, o $3$ é o expoente, não o resultado de uma divisão de $8$ por $2$ nem de uma raiz. Quem tenta "cancelar" o logaritmo como se fosse um fator comum erra a questão.

Há também as pegadinhas de notação. Ver $\log 100$ e pensar em outra base que não $10$ leva a resultado errado: $\log 100 = 2$. Ver $\ln e^3$ e não reconhecer que vale $3$ desperdiça uma questão fácil. E é frequente a confusão entre $\log_a 1 = 0$ e $\log_a a = 1$: o logaritmo de $1$ é zero em qualquer base, e o logaritmo da base é um.

Por fim, cuidado com o sinal e com a ordem de grandeza. Um logaritmo decimal de um número entre $0$ e $1$ é negativo, como $\log 0{,}001 = -3$, e isso é perfeitamente normal em escalas como a do pH. Já um logaritmo decimal de um número enorme é um número modesto: $\log 10^6 = 6$. Essa compressão é justamente a utilidade da escala logarítmica, e a prova gosta de cobrar essa leitura: aumentar $1$ unidade na escala significa multiplicar a grandeza pela base.

Estratégia de prova: identifique base, logaritmando e o procurado; verifique as condições de existência; traduza para $a^x = b$ e iguale as bases quando possível; confira o sinal esperado do resultado.

## 5. Exemplo Resolvido Passo a Passo

Uma cultura de bactérias começa com $1$ indivíduo e dobra a cada hora, de modo que após $t$ horas há $N(t) = 2^t$ bactérias. Determine em quanto tempo a cultura atinge $512$ bactérias e expresse essa resposta usando logaritmo. Depois, determine os valores de $x$ para os quais $\log_{x-2} 9$ existe.

Passo um: montar a equação. Queremos $2^t = 512$. Como $512 = 2^9$, temos $2^t = 2^9$ e, pela injetividade da exponencial, $t = 9$ horas. Na linguagem dos logaritmos, o expoente procurado é exatamente $\log_2 512 = 9$. Repare que as duas escritas dizem a mesma coisa: a forma de potência, $2^9 = 512$, e a forma logarítmica, $\log_2 512 = 9$.

Passo dois: conferir as condições de existência desse logaritmo. A base $2$ satisfaz $2 > 0$ e $2 \neq 1$, e o logaritmando $512$ é positivo, logo o logaritmo existe e vale $9$. O sinal positivo combina com a leitura de sanidade: base maior que $1$ e logaritmando maior que $1$ produzem logaritmo positivo.

Passo três: analisar $\log_{x-2} 9$. O logaritmando $9$ já é positivo, sem restrição. A base precisa satisfazer duas condições ao mesmo tempo: $x - 2 > 0$, ou seja, $x > 2$, e $x - 2 \neq 1$, ou seja, $x \neq 3$. Portanto, a expressão existe para todo $x > 2$ com $x \neq 3$. Por exemplo, para $x = 5$, temos $\log_3 9 = 2$, pois $3^2 = 9$; para $x = 3$, a base seria $1$ e o logaritmo não existiria; para $x = 2$, a base seria $0$, também proibida.

Passo quatro: interpretar e validar. No contexto das bactérias, o tempo $t = 9$ horas é coerente com a sequência de duplicações: $1$, $2$, $4$, $8$, $16$, $32$, $64$, $128$, $256$, $512$, nove duplicações até atingir o valor pedido. Se a pergunta fosse o tempo para chegar a $1000$ bactérias, o expoente não seria inteiro, e a resposta exata seria $t = \log_2 1000$, um número entre $9$ e $10$, pois $2^9 = 512$ e $2^{10} = 1024$. É para dar nome e valor a expoentes assim que o logaritmo existe.

## Pontos-chave

- O logaritmo é um expoente: $\log_a b = x \iff a^x = b$, com $a$ sendo a base, $b$ o logaritmando e $x$ o logaritmo.
- Condições de existência: base positiva e diferente de $1$, $a > 0$ e $a \neq 1$, e logaritmando positivo, $b > 0$.
- Não existem, nos reais, logaritmo de zero, de número negativo, nem com base $1$, zero ou negativa.
- Consequências imediatas: $\log_a 1 = 0$ e $\log_a a = 1$ para qualquer base válida.
- Logaritmo decimal é base $10$ e se escreve $\log b$; logaritmo neperiano é base $e \approx 2{,}718$ e se escreve $\ln b$.
- Com incógnita na base ou no logaritmando, resolva as condições de existência antes de calcular e só aceite raízes dentro desse domínio.
- No ENEM, traduza a fórmula da escala para a forma de potência e confira o sinal esperado do resultado.

## Fontes

- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson; MURAKAMI, Carlos. Fundamentos de Matemática Elementar: Logaritmos. São Paulo: Atual.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
