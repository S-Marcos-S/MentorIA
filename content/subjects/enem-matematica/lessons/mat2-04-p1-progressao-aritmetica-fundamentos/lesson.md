# 4.1 - Progressão Aritmética: Definição e Termo Geral (Fundamentos)

## 1. Intuição e Cenário Real

Imagine que uma pessoa guarda dinheiro seguindo um plano simples: no primeiro mês, deposita $200$ reais; em cada mês seguinte, deposita $50$ reais a mais que no mês anterior. Os depósitos mensais formam a sequência $200$, $250$, $300$, $350$, $400$ e assim por diante. O padrão é fácil de enxergar: de um valor para o próximo, soma-se sempre a mesma quantidade. Sequências construídas assim, com um passo fixo que se repete, são chamadas de **progressões aritméticas**, abreviadas por **PA**.

Esse padrão aparece em salários com aumento fixo, fileiras de cadeiras, treinos progressivos e projeções de produção com crescimento constante. Conhecendo o primeiro valor e o tamanho do passo, é possível prever qualquer valor futuro sem escrever a sequência inteira.

É essa previsão que interessa ao ENEM, que costuma perguntar pelo valor em uma posição distante, pela posição em que certo valor é atingido ou pelo tamanho do passo. Nesta parte, o objetivo é reconhecer uma PA, identificar primeiro termo e razão, classificá-la e usar a fórmula do termo geral. A soma dos termos virá nas próximas partes.

![Gráfico de pontos da progressão aritmética três, sete, onze, quinze, dezenove e vinte e três, com pontos alinhados subindo de quatro em quatro e a fórmula do termo geral](images/progressao-aritmetica.webp)

## 2. Fundamentos Básicos

Uma **progressão aritmética** é uma sequência numérica em que cada termo, a partir do segundo, é obtido somando uma constante fixa ao termo anterior. Essa constante é chamada de **razão** da PA e é indicada pela letra $r$. O primeiro termo é indicado por $a_1$, o segundo por $a_2$, o terceiro por $a_3$, e o termo que ocupa a posição $n$ é indicado por $a_n$. Assim, a definição pode ser escrita como:

$$a_n = a_{n-1} + r, \quad \text{para } n > 1.$$

Equivalentemente, a diferença entre um termo qualquer e o seu antecessor é sempre a mesma: $r = a_2 - a_1 = a_3 - a_2 = a_4 - a_3$. É esse teste das diferenças que permite reconhecer uma PA: calculam-se as diferenças entre termos consecutivos e verifica-se se todas são iguais. Na sequência $3$, $7$, $11$, $15$, $19$, as diferenças são $7 - 3 = 4$, $11 - 7 = 4$, $15 - 11 = 4$ e $19 - 15 = 4$; logo, é uma PA de primeiro termo $a_1 = 3$ e razão $r = 4$. Já a sequência $2$, $4$, $8$, $16$ não é uma PA, porque as diferenças são $2$, $4$ e $8$, que não são iguais: ali o padrão é de multiplicação, não de soma constante.

O sinal da razão classifica a PA: se $r > 0$, ela é **crescente**, como $3$, $7$, $11$, $15$; se $r < 0$, **decrescente**, como $50$, $44$, $38$, $32$, de razão $r = -6$; se $r = 0$, **constante**, como $9$, $9$, $9$, $9$. Quem decide é o sinal da razão, não o dos termos: uma PA pode começar negativa e ainda ser crescente.

Uma propriedade simples e muito útil decorre da definição: em três termos consecutivos de uma PA, o termo do meio é a **média aritmética** dos outros dois. Por exemplo, em $8$, $x$, $20$, tem-se $x = \dfrac{8 + 20}{2} = 14$, e de fato $8$, $14$, $20$ é uma PA de razão $6$. Essa propriedade resolve rapidamente problemas em que falta o termo central de três termos consecutivos.

## 3. Aprofundamento Técnico e Mecanismos

Escrever os termos um a um funciona para posições pequenas, mas é inviável para descobrir, por exemplo, o centésimo termo. A ferramenta para isso é a fórmula do **termo geral**. Para deduzi-la, basta observar quantas vezes a razão é somada ao primeiro termo: $a_2 = a_1 + r$, $a_3 = a_1 + 2r$, $a_4 = a_1 + 3r$, $a_5 = a_1 + 4r$. O coeficiente da razão é sempre uma unidade menor que a posição, porque o primeiro termo já está dado, sem nenhum passo. Portanto, o termo de posição $n$ é:

$$a_n = a_1 + (n-1) \cdot r.$$

O fator $(n-1)$ é o coração da fórmula e também a fonte do erro mais comum: multiplicar a razão por $n$ em vez de $(n-1)$. Pense em saltos: para ir do primeiro ao segundo termo, dá-se um salto; do primeiro ao décimo, dão-se nove saltos. Na PA $3$, $7$, $11$, $15$, com $a_1 = 3$ e $r = 4$, o vigésimo termo é $a_{20} = 3 + 19 \cdot 4 = 3 + 76 = 79$. Na PA decrescente $50$, $44$, $38$, com $r = -6$, o décimo termo é $a_{10} = 50 + 9 \cdot (-6) = 50 - 54 = -4$: uma PA decrescente pode atravessar o zero e seguir para valores negativos, o que em contextos reais pode significar, por exemplo, o esgotamento de um estoque.

A fórmula também funciona de trás para frente e a partir de qualquer termo conhecido, não apenas do primeiro. Se são conhecidos dois termos em posições diferentes, a razão é a diferença entre os valores dividida pela diferença entre as posições. Por exemplo, se em uma PA $a_5 = 18$ e $a_{12} = 39$, então, do quinto ao décimo segundo termo, há sete saltos, e $7r = 39 - 18 = 21$, logo $r = 3$. Com a razão em mãos, volta-se ao primeiro termo: $a_5 = a_1 + 4r$ implica $18 = a_1 + 12$, ou seja, $a_1 = 6$. De modo geral, vale $a_n = a_m + (n-m) \cdot r$ para quaisquer posições $m$ e $n$.

Outra pergunta frequente é a inversa: em que posição aparece determinado valor? Basta igualar o termo geral a esse valor e resolver a equação em $n$. Na PA $5$, $9$, $13$, $17$, o valor $101$ aparece quando $5 + (n-1) \cdot 4 = 101$, ou seja, $n = 25$. Se não houver solução inteira positiva, o valor não pertence à PA.

Por fim, o termo geral pode ser reescrito como $a_n = r \cdot n + (a_1 - r)$, uma expressão do primeiro grau em $n$. Por isso os pontos $(n, a_n)$ ficam alinhados sobre uma reta, como na figura, e $r$ é a taxa de variação constante dessa reta.

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM, a PA quase nunca aparece com esse nome no enunciado. Ela surge disfarçada em contextos: número de passagens vendidas que aumenta a mesma quantidade a cada mês, produção que cresce de forma constante, fileiras de um teatro, postes ao longo de uma estrada, tempo de estudo que aumenta ano a ano. O primeiro passo é traduzir o contexto: identificar qual é o primeiro termo, qual é o passo constante e a qual posição corresponde o que é pedido. Quem faz essa tradução com calma transforma a questão em uma aplicação direta da fórmula do termo geral.

A pegadinha mais clássica é a contagem das posições. Se janeiro é o primeiro mês, julho é o sétimo termo, e não o sexto: entre janeiro e julho há seis saltos, e é o $(n-1)$ da fórmula que cuida disso. Considere a situação em que uma empresa vende $33\,000$ passagens em janeiro, $34\,500$ em fevereiro e $36\,000$ em março, mantendo o mesmo aumento mensal. A razão é $r = 1\,500$ passagens por mês, julho corresponde a $n = 7$, e o total de julho é $a_7 = 33\,000 + 6 \cdot 1\,500 = 42\,000$ passagens. Errar a posição de julho desloca a resposta exatamente para uma das alternativas vizinhas, que a prova oferece de propósito.

Outra pegadinha é confundir crescimento constante com crescimento percentual. Se um valor aumenta sempre a mesma quantidade, o modelo é uma PA; se aumenta sempre o mesmo percentual, o modelo é multiplicativo e não é uma PA. Ler se o aumento é em unidades ou em porcentagem é decisivo. Também é comum a prova pedir a razão a partir de dois termos não consecutivos: nesse caso, é preciso dividir a diferença dos valores pela diferença das posições, e não apenas subtrair os valores.

Há ainda questões sobre o momento em que certo patamar é atingido ou ultrapassado: resolve-se a equação do termo geral e, se a solução não for inteira, a resposta é a primeira posição inteira que supera o patamar. E desconfie de sequências cujas diferenças mudam depois dos primeiros termos: uma PA exige diferença constante em todos os passos.

## 5. Exemplo Resolvido Passo a Passo

Uma corredora monta um plano de treino em que, na primeira semana, corre um total de $12$ quilômetros e, a cada semana seguinte, aumenta $3$ quilômetros em relação à semana anterior, mantendo esse aumento constante. Quantos quilômetros ela corre na décima quinta semana? Em que semana ela atinge $60$ quilômetros semanais?

Passo um: traduzir o contexto. Os totais semanais formam uma PA, pois o aumento é constante. O primeiro termo é $a_1 = 12$ quilômetros, a razão é $r = 3$ quilômetros por semana, e a décima quinta semana corresponde à posição $n = 15$.

Passo dois: aplicar a fórmula do termo geral. Tem-se $a_{15} = a_1 + (15-1) \cdot r = 12 + 14 \cdot 3 = 12 + 42 = 54$. Portanto, na décima quinta semana, a corredora corre $54$ quilômetros. Repare nos quatorze saltos: da primeira à décima quinta semana, o aumento de $3$ quilômetros foi aplicado quatorze vezes, e não quinze.

Passo três: encontrar a semana em que o total é $60$ quilômetros. Igualando o termo geral a $60$, obtém-se $12 + (n-1) \cdot 3 = 60$, ou seja, $(n-1) \cdot 3 = 48$, $n - 1 = 16$ e $n = 17$. Logo, ela atinge $60$ quilômetros na décima sétima semana.

Passo quatro: conferir. Os primeiros termos são $12$, $15$, $18$, $21$, $24$, $27$, $30$, $33$, e $a_8 = 12 + 7 \cdot 3 = 33$ confirma a fórmula. Como a razão é positiva, a PA é crescente. O total acumulado exigiria somar os termos, assunto das próximas partes.

## Pontos-chave

- Progressão aritmética é uma sequência em que cada termo, a partir do segundo, é o anterior mais uma constante fixa, a razão $r$.
- A razão é a diferença entre um termo e o seu antecessor: $r = a_2 - a_1 = a_3 - a_2$; diferenças constantes são o teste para reconhecer uma PA.
- Se $r > 0$, a PA é crescente; se $r < 0$, decrescente; se $r = 0$, constante.
- O termo geral é $a_n = a_1 + (n-1) \cdot r$; o fator $(n-1)$ conta os saltos a partir do primeiro termo.
- Com dois termos conhecidos, a razão é a diferença dos valores dividida pela diferença das posições.
- Para achar a posição de um valor, iguala-se o termo geral a esse valor e resolve-se a equação em $n$.
- Em três termos consecutivos, o do meio é a média aritmética dos outros dois.
- No ENEM, a PA aparece em contextos de variação constante; o erro clássico é errar a contagem das posições ou confundir aumento fixo com aumento percentual.

## Fontes

- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson; HAZZAN, Samuel. Fundamentos de Matemática Elementar: Sequências, Matrizes, Determinantes e Sistemas. São Paulo: Atual.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
