# 36.1 - Logaritmos: Propriedades (Fundamentos)

## 1. Intuição e Cenário Real

Imagine que uma questão informe apenas dois valores aproximados: $\log 2 \approx 0{,}30$ e $\log 3 \approx 0{,}48$, em que $\log$ sem base escrita significa logaritmo na base $10$. Mesmo sem calculadora, é possível estimar $\log 6$, $\log 12$, $\log 1{,}5$ e até $\log 72$. O segredo não é decorar uma tabela enorme, e sim perceber que esses números se decompõem em produtos, quocientes e potências de $2$ e de $3$. Como $6 = 2 \cdot 3$, o logaritmo de $6$ se obtém somando os logaritmos conhecidos: $\log 6 = \log 2 + \log 3 \approx 0{,}78$.

Essa é a grande ideia das **propriedades operatórias dos logaritmos**: transformar operações mais difíceis em operações mais simples. Multiplicação dentro do logaritmando vira soma fora dele. Divisão vira subtração. Potência vira multiplicação pelo expoente. Historicamente, foi exatamente para simplificar cálculos longos de multiplicação e divisão que os logaritmos foram criados, no início do século XVII, antes de existirem calculadoras.

No ENEM, essas propriedades aparecem em escalas como pH, magnitude de terremotos e intensidade sonora, e também em problemas de juros compostos e crescimento populacional, quando é preciso isolar o tempo. Nesta primeira parte, o foco é dominar as três propriedades fundamentais, produto, quociente e potência, nos dois sentidos: expandir um único logaritmo em vários e condensar vários logaritmos em um só.

## 2. Fundamentos Básicos

Antes das propriedades, vale fixar a definição. Para base $a$ com $a > 0$ e $a \neq 1$, e logaritmando $b > 0$, temos $\log_a b = x$ se, e somente se, $a^x = b$. Ou seja, o logaritmo é um **expoente**: ele responde à pergunta "a qual expoente devo elevar a base $a$ para obter $b$?". Por exemplo, $\log_2 8 = 3$ porque $2^3 = 8$, e $\log_{10} 1000 = 3$ porque $10^3 = 1000$.

As condições de existência são três e valem para tudo nesta aula: a base deve ser positiva e diferente de $1$, e o logaritmando deve ser positivo. Não existe logaritmo real de zero nem de número negativo, pois uma potência de base positiva nunca resulta em zero ou em valor negativo. Também decorrem da definição dois valores imediatos: $\log_a 1 = 0$, porque $a^0 = 1$, e $\log_a a = 1$, porque $a^1 = a$.

Com isso, enunciamos as três propriedades. Para $x > 0$, $y > 0$ e base válida $a$, vale o **logaritmo do produto**:

$$\log_a (x \cdot y) = \log_a x + \log_a y.$$

Vale também o **logaritmo do quociente**:

$$\log_a \left(\dfrac{x}{y}\right) = \log_a x - \log_a y.$$

E, para qualquer expoente real $k$, vale o **logaritmo da potência**:

$$\log_a (x^k) = k \cdot \log_a x.$$

Repare que as três igualdades podem ser lidas da esquerda para a direita, expandindo, ou da direita para a esquerda, condensando. Somar logaritmos de mesma base equivale a multiplicar os logaritmandos; subtrair equivale a dividir; multiplicar um logaritmo por um número equivale a elevar o logaritmando a esse número. A base precisa ser a mesma em todos os termos para que a condensação seja válida.

## 3. Aprofundamento Técnico e Mecanismos

As propriedades não são regras soltas para decorar: elas nascem das propriedades da potenciação, justamente porque logaritmo é expoente. Se $\log_a x = m$ e $\log_a y = n$, então $x = a^m$ e $y = a^n$. Multiplicando, $x \cdot y = a^m \cdot a^n = a^{m+n}$, logo o expoente que produz o produto é $m + n$, isto é, $\log_a (x \cdot y) = \log_a x + \log_a y$. Do mesmo modo, $\dfrac{x}{y} = \dfrac{a^m}{a^n} = a^{m-n}$, o que explica o quociente virar diferença. E $x^k = (a^m)^k = a^{mk}$, o que explica o expoente $k$ "descer" multiplicando o logaritmo.

Um caso particular importante da potência é a raiz. Como $\sqrt{x} = x^{1/2}$, temos $\log_a \sqrt{x} = \dfrac{1}{2} \log_a x$. De modo geral, $\log_a \sqrt[n]{x} = \dfrac{1}{n} \log_a x$. Outro caso útil é o inverso: $\log_a \left(\dfrac{1}{x}\right) = \log_a (x^{-1}) = -\log_a x$. Assim, por exemplo, $\log_2 \left(\dfrac{1}{8}\right) = -3$, o que combina com $2^{-3} = \dfrac{1}{8}$.

Combinando as propriedades, conseguimos decompor números em fatores primos e calcular logaritmos a partir de poucos valores conhecidos. Com $\log 2 \approx 0{,}30$ e $\log 3 \approx 0{,}48$, obtemos $\log 12 = \log (2^2 \cdot 3) = 2 \log 2 + \log 3 \approx 2 \cdot 0{,}30 + 0{,}48 = 1{,}08$. Também obtemos $\log 5$ sem que ele seja dado: como $5 = \dfrac{10}{2}$, segue que $\log 5 = \log 10 - \log 2 = 1 - 0{,}30 = 0{,}70$. Esse truque é clássico em provas.

A tabela a seguir resume o dicionário de tradução entre operações dentro e fora do logaritmo.

| Dentro do logaritmando | Fora do logaritmo | Exemplo |
| --- | --- | --- |
| Produto $x \cdot y$ | Soma $\log_a x + \log_a y$ | $\log 6 = \log 2 + \log 3$ |
| Quociente $\dfrac{x}{y}$ | Diferença $\log_a x - \log_a y$ | $\log 1{,}5 = \log 3 - \log 2$ |
| Potência $x^k$ | Produto $k \cdot \log_a x$ | $\log 8 = 3 \cdot \log 2$ |
| Raiz $\sqrt[n]{x}$ | Quociente $\dfrac{1}{n} \log_a x$ | $\log \sqrt{3} = \dfrac{1}{2} \log 3$ |

É essencial notar o que as propriedades **não** dizem. Não existe regra para logaritmo de soma: em geral, $\log_a (x + y) \neq \log_a x + \log_a y$. Um contraexemplo rápido: $\log_2 (4 + 4) = \log_2 8 = 3$, enquanto $\log_2 4 + \log_2 4 = 2 + 2 = 4$. Da mesma forma, $\log_a (x - y)$ não se separa em diferença de logaritmos. As propriedades tratam de multiplicação, divisão e potenciação dentro do logaritmando, nunca de adição ou subtração.

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM, o uso mais frequente é o cálculo indireto: a questão fornece $\log 2$ e $\log 3$ aproximados e pede o logaritmo de outro número, ou pede para estimar um tempo, uma concentração ou uma magnitude usando uma fórmula com logaritmo. A estratégia é sempre a mesma: fatore o número em primos, aplique produto, quociente e potência até restarem apenas os logaritmos conhecidos, e só então substitua os valores aproximados, mantendo a precisão pedida.

Outra cobrança comum é a leitura de escalas. Se uma grandeza é definida por $\log$ de uma razão, multiplicar a grandeza original por $10$ aumenta o logaritmo decimal em exatamente $1$, pois $\log (10x) = \log 10 + \log x = 1 + \log x$. É por isso que, em escalas como a de magnitude de terremotos, uma diferença de $2$ unidades corresponde a uma razão de amplitudes de $10^2 = 100$, e não a uma diferença de amplitudes. Pensar em razões, e não em diferenças, é a chave dessas questões.

As pegadinhas mais comuns são quatro. Primeira: separar logaritmo de soma ou de diferença, o que é falso. Segunda: aplicar as propriedades com bases diferentes, como tentar juntar $\log_2 x + \log_3 y$ em um único logaritmo; sem mesma base, não há condensação direta. Terceira: esquecer as condições de existência e aceitar logaritmando negativo ou nulo ao simplificar expressões. Quarta: confundir $\log_a (x^k)$ com $(\log_a x)^k$; na primeira expressão o expoente está no logaritmando e desce multiplicando, na segunda o logaritmo inteiro está elevado a $k$, o que é outra coisa.

Também merece atenção a ordem das operações ao condensar. Em $2 \log x + \log y$, primeiro o coeficiente $2$ volta para o expoente, gerando $\log (x^2) + \log y$, e só depois a soma vira produto: $\log (x^2 y)$. Pular a primeira etapa e escrever $\log (2xy)$ é um erro frequente. Coeficiente multiplicando logaritmo sempre vira expoente do logaritmando, nunca fator multiplicando o logaritmando.

Uma estratégia segura de prova segue quatro passos. Primeiro, verifique base e condições de existência. Segundo, fatore os números em primos ou reescreva raízes e frações como potências. Terceiro, aplique as propriedades na direção conveniente, expandindo para usar valores conhecidos ou condensando para simplificar. Quarto, confira a ordem de grandeza: $\log 12$ deve ficar entre $\log 10 = 1$ e $\log 100 = 2$, e o valor $1{,}08$ obtido antes é coerente com isso.

## 5. Exemplo Resolvido Passo a Passo

Sabendo que $\log 2 \approx 0{,}30$ e $\log 3 \approx 0{,}48$, calcule $\log 72$ e $\log 0{,}5$.

Passo um: fatorar o logaritmando. Temos $72 = 8 \cdot 9 = 2^3 \cdot 3^2$. Essa decomposição usa apenas os primos $2$ e $3$, cujos logaritmos foram dados, o que indica que o caminho está certo.

Passo dois: aplicar a propriedade do produto para separar os fatores: $\log 72 = \log (2^3 \cdot 3^2) = \log (2^3) + \log (3^2)$.

Passo três: aplicar a propriedade da potência em cada parcela, fazendo os expoentes descerem como coeficientes: $\log (2^3) = 3 \log 2$ e $\log (3^2) = 2 \log 3$. Logo, $\log 72 = 3 \log 2 + 2 \log 3$.

Passo quatro: substituir as aproximações e concluir: $\log 72 \approx 3 \cdot 0{,}30 + 2 \cdot 0{,}48 = 0{,}90 + 0{,}96 = 1{,}86$. A conferência de sanidade funciona: como $10 < 72 < 100$, o logaritmo decimal de $72$ deve estar entre $1$ e $2$, e $1{,}86$ está nesse intervalo, mais perto de $2$ porque $72$ está mais perto de $100$ em escala multiplicativa.

Para $\log 0{,}5$, reescrevemos o decimal como fração: $0{,}5 = \dfrac{1}{2}$. Pela propriedade do quociente, $\log 0{,}5 = \log 1 - \log 2 = 0 - 0{,}30 = -0{,}30$. O resultado negativo é esperado: logaritmo decimal de número entre $0$ e $1$ é sempre negativo, pois é preciso um expoente negativo para que $10$ elevado a ele resulte em uma fração. Repare que o mesmo valor sairia pela potência: $\log (2^{-1}) = -1 \cdot \log 2 = -0{,}30$. As propriedades são coerentes entre si, e escolher o caminho mais curto faz parte da habilidade cobrada.

## Pontos-chave

- Logaritmo é expoente: $\log_a b = x$ equivale a $a^x = b$, com $a > 0$, $a \neq 1$ e $b > 0$.
- Produto vira soma: $\log_a (x \cdot y) = \log_a x + \log_a y$, para $x > 0$ e $y > 0$.
- Quociente vira diferença: $\log_a \left(\dfrac{x}{y}\right) = \log_a x - \log_a y$, sempre numerador menos denominador.
- Potência vira produto: $\log_a (x^k) = k \cdot \log_a x$; raiz é potência fracionária, $\log_a \sqrt[n]{x} = \dfrac{1}{n} \log_a x$.
- As propriedades valem nos dois sentidos, mas exigem mesma base para condensar, e nunca se aplicam a soma ou diferença dentro do logaritmando.
- No ENEM, fatore em primos, use os logaritmos dados, lembre que $\log 5 = 1 - \log 2$ e confira a ordem de grandeza do resultado.

## Fontes

- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson; DOLCE, Osvaldo; MURAKAMI, Carlos. Fundamentos de Matemática Elementar: Logaritmos. São Paulo: Atual.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
