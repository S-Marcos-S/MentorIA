# 39.2 - Inequação Logarítmica — Aprofundamento: Substituição, Sistemas e Interseção com o Domínio

## 1. Intuição e Cenário Real

Resolva $\log_2 x + \log_2 (x - 2) > 3$. Juntando os logaritmos, obtemos $\log_2 [x(x - 2)] > 3$, ou seja, $x(x - 2) > 8$. Essa inequação do segundo grau tem solução $x < -2$ ou $x > 4$: dois intervalos, um de cada lado. Mas substitua $x = -3$ na inequação original: aparece $\log_2 (-3)$, que não existe nos números reais. O ramo $x < -2$ inteiro é um impostor produzido pela álgebra, e só a interseção com o domínio, $x > 2$, o elimina, restando $x > 4$.

Esse é o espírito desta parte. Três técnicas aparecem o tempo todo: a **substituição**, que troca $\log x$ por $y$ quando a inequação é um polinômio em $\log x$; os **sistemas**, em que duas condições precisam valer ao mesmo tempo; e a **interseção com o domínio**, que aqui corta intervalos inteiros de uma vez, e não candidatos isolados como numa equação.

## 2. Fundamentos Básicos

Tudo começa na definição: $\log_a b = c$ significa $a^c = b$, com as **condições de existência** $b > 0$, $a > 0$ e $a \neq 1$. Numa inequação, cada logaritmando gera uma desigualdade, e a interseção de todas elas é o domínio onde as soluções podem morar. Anotar esse domínio antes de manipular evita quase todos os erros do tema, pois a solução final é sempre subconjunto dele.

O passo central é retirar o logaritmo comparando os logaritmandos, e o sentido da desigualdade depende da base. Se $a > 1$, a função logarítmica é crescente e a ordem se mantém: $\log_a u < \log_a v$ equivale a $u < v$, sempre dentro do domínio. Se $0 < a < 1$, a função é decrescente e a ordem se inverte: $\log_a u < \log_a v$ equivale a $u > v$. Quando um dos lados é um número, escreva-o como logaritmo na mesma base: $3 = \log_2 8$, pois $2^3 = 8$, e $-2 = \log_{\frac{1}{2}} 4$, pois $\left(\frac{1}{2}\right)^{-2} = 4$. Assim, toda inequação vira uma comparação entre logaritmandos ou entre o logaritmando e uma potência da base.

As propriedades operatórias, válidas para logaritmandos positivos, são as ferramentas de simplificação: $\log_a (u \cdot v) = \log_a u + \log_a v$, $\log_a \left(\frac{u}{v}\right) = \log_a u - \log_a v$ e $\log_a (u^k) = k \cdot \log_a u$. A mudança de base, $\log_a b = \frac{\log_c b}{\log_c a}$, reúne bases diferentes numa só. Mas atenção aos domínios: a expressão $\log_2 x + \log_2 (x - 2)$ exige $x > 2$, enquanto $\log_2 [x(x - 2)]$ aceita também $x < 0$, pois o produto de dois negativos é positivo. Juntar logaritmos **amplia** o domínio, e é dessa ampliação que nasce o ramo impostor do exemplo de abertura. No sentido contrário, separar pode **perder** soluções, como veremos adiante.

## 3. Aprofundamento Técnico e Mecanismos

Na **substituição**, o padrão é reconhecer um polinômio cujo "átomo" é um logaritmo. Em $(\log x)^2 - 3 \log x + 2 < 0$, fazendo $y = \log x$, obtemos $y^2 - 3y + 2 < 0$, cuja solução é o intervalo $1 < y < 2$. Só então voltamos: $1 < \log x < 2$ significa $10 < x < 100$, pois a base dez é maior que um e a ordem se mantém nas duas pontas. Os extremos ficam de fora porque a inequação é estrita: em $x = 10$ e $x = 100$ a expressão vale zero. Com $\leq 0$, eles entrariam: $[10, 100]$. Controlar cada ponta, aberta ou fechada, é metade da resposta.

A volta da substituição também produz dois ramos quando a inequação em $y$ é do tipo "fora das raízes". Em $(\log_2 x)^2 - \log_2 x - 2 \geq 0$, com $y = \log_2 x$, temos $y^2 - y - 2 \geq 0$, ou seja, $y \leq -1$ ou $y \geq 2$. Voltando, $\log_2 x \leq -1$ dá $0 < x \leq \frac{1}{2}$, e $\log_2 x \geq 2$ dá $x \geq 4$. Note que $y$ negativo é perfeitamente válido, pois logaritmo de número entre zero e um é negativo; quem precisa ser positivo é o $x$, e a condição $x > 0$ já aparece embutida no primeiro ramo. Descartar o ramo $y \leq -1$ por achar que logaritmo não pode ser negativo é um erro clássico. A substituição ainda resolve bases diferentes depois da mudança de base: em $\log_2 x - \log_4 x \leq 1$, como $\log_4 x = \frac{1}{2} \log_2 x$, com $y = \log_2 x$ a inequação vira $\frac{y}{2} \leq 1$, logo $y \leq 2$ e $0 < x \leq 4$.

Nos **sistemas**, a ideia unificadora é a interseção. Num sistema de inequações numa incógnita, cada linha produz um conjunto solução e a resposta é o que sobra de comum entre eles, sempre dentro do domínio. Considere $\log_2 (x - 1) \leq 2$ junto com $\log_{\frac{1}{2}} x > -2$. A primeira exige $x > 1$ e dá $x - 1 \leq 4$, ou seja, $1 < x \leq 5$. A segunda exige $x > 0$ e, como a base está entre zero e um, inverte o sentido: $x < \left(\frac{1}{2}\right)^{-2} = 4$, ou seja, $0 < x < 4$. A interseção dos dois conjuntos é $1 < x < 4$: repare que o extremo $4$ fica de fora por causa da segunda inequação, mesmo a primeira aceitando valores até $5$. Desenhar os intervalos um sobre o outro na reta torna a interseção visual e evita entregar a união no lugar dela.

Há também sistemas com duas incógnitas. Se $\log x + \log y = 2$ e $\log x - \log y > 0$, com $u = \log x$ e $v = \log y$, temos $u + v = 2$ e $u > v$, donde $u > 1$ e $v < 1$: $x > 10$, $0 < y < 10$, com o vínculo $xy = 100$. Traduzir cada linha para a relação que ela esconde destrava o sistema.

![Reta numérica com a interseção entre o domínio x maior que dois e os ramos da álgebra, restando x maior que quatro](images/inequacao-logaritmica.webp)

Por fim, a **interseção com o domínio** merece um olhar próprio, porque ela também protege contra perdas. Em $\log_2 (x^2) \leq 4$, o domínio é $x \neq 0$ e a inequação dá $x^2 \leq 16$, ou seja, $-4 \leq x \leq 4$ com $x \neq 0$: a resposta é $[-4, 0) \cup (0, 4]$, com um buraco no zero. Reescrever $\log_2 (x^2)$ como $2 \log_2 x$ apagaria todo o ramo negativo, pois o correto seria $2 \log_2 |x|$. O mesmo cuidado vale para quocientes: em $\log_2 \left(\frac{x - 1}{x + 2}\right) \geq 0$, o domínio pede $\frac{x - 1}{x + 2} > 0$, isto é, $x < -2$ ou $x > 1$, e a inequação pede $\frac{x - 1}{x + 2} \geq 1$, o que só ocorre para $x < -2$. Separar o logaritmo do quociente em diferença de logaritmos restringiria o domínio a $x > 1$ e perderia a solução inteira. A regra prática é: manipule, mas nunca esqueça o domínio da expressão original, e intersecte no fim.

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM raramente pede a resolução completa de uma inequação logarítmica difícil; prefere embutir a desigualdade num contexto de escala, como pH ou decibéis, perguntando a partir de que valor uma grandeza passa de um limite. As pegadinhas são as dos vestibulares, e as alternativas diferem pelos extremos ou por um ramo a mais.

As armadilhas mais comuns são estas. Esquecer a condição de existência e entregar o ramo impostor, como $x < -2$ ou $x > 4$ no exemplo de abertura. Não inverter o sentido quando a base está entre zero e um. Parar na variável substituída, respondendo $1 < y < 2$ quando a pergunta pede o intervalo de $x$. Descartar o ramo em que o logaritmo é negativo, perdendo valores entre zero e um. Trocar extremo aberto por fechado, ou o contrário: extremo que zera o logaritmando nunca entra, e extremo que zera a expressão só entra se a inequação tiver o sinal de igual. Perder o ramo negativo ao transformar $\log (x^2)$ em $2 \log x$ ou ao separar logaritmo de quociente. E, nos sistemas, entregar a união dos intervalos em vez da interseção. Diante das alternativas, testar um valor de cada ramo e conferir os extremos elimina quase todas antes de qualquer conta longa.

## 5. Exemplo Resolvido Passo a Passo

Resolva $\log_2 (x - 1) + \log_2 (x + 1) \leq 3$ e determine o conjunto solução.

Passo um, condição de existência. Precisamos de $x - 1 > 0$ e de $x + 1 > 0$, ou seja, $x > 1$. Qualquer valor fora dele está descartado desde já.

Passo dois, juntar os logaritmos e retirar o logaritmo. Como os dois têm base dois, a soma vira logaritmo do produto: $\log_2 [(x - 1)(x + 1)] \leq 3$, isto é, $\log_2 (x^2 - 1) \leq \log_2 8$. A base dois é maior que um, a função é crescente e o sentido se mantém: $x^2 - 1 \leq 8$, ou seja, $x^2 \leq 9$, cuja solução algébrica é $-3 \leq x \leq 3$.

Passo três, intersectar com o domínio e conferir os extremos. A interseção de $-3 \leq x \leq 3$ com $x > 1$ é $1 < x \leq 3$. O extremo $x = 1$ fica de fora porque anula o logaritmando $x - 1$, mesmo a álgebra o aceitando. Já $x = 3$ entra, pois a inequação tem o sinal de igual e a verificação confirma: $\log_2 2 + \log_2 4 = 1 + 2 = 3$. O conjunto solução é o intervalo $(1, 3]$. Repare na ordem do método: domínio primeiro, álgebra depois, interseção e extremos por último. Quem pula a interseção entrega $[-3, 3]$ e erra a questão mesmo tendo feito todas as contas certas.

## Pontos-chave

- Condição de existência primeiro: logaritmando positivo, base positiva e diferente de um; a solução é subconjunto do domínio.
- Base maior que um mantém o sentido ao comparar logaritmandos; base entre zero e um inverte.
- Polinômio em $\log x$ pede substituição $y = \log x$; resolva o intervalo em $y$ e volte para $x$.
- Na substituição, $y$ pode ser negativo; o ramo com logaritmo negativo corresponde a $x$ entre zero e um.
- Sistema de inequações é interseção de conjuntos solução, nunca união; desenhe os intervalos na reta.
- Juntar logaritmos amplia o domínio e cria ramos impostores; separar pode perder ramos verdadeiros.
- Extremo que anula logaritmando nunca entra; extremo que zera a expressão só entra com sinal de igual.
- Feche com a interseção entre a solução algébrica e o domínio, conferindo cada extremo.

## Fontes

- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson et al. Fundamentos de Matemática Elementar: Logaritmos. São Paulo: Atual.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
