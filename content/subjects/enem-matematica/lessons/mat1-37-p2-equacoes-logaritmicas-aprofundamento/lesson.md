# 37.2 - Equações Logarítmicas — Aprofundamento: Substituição, Sistemas e Raízes Estranhas

## 1. Intuição e Cenário Real

Resolva mentalmente $\log_2 x + \log_2 (x - 2) = 3$. Juntando os logaritmos, obtemos $\log_2 [x(x - 2)] = 3$, ou seja, $x(x - 2) = 8$, uma equação do segundo grau com raízes $x = 4$ e $x = -2$. Mas substitua $x = -2$ na equação original: aparece $\log_2 (-2)$, que não existe nos números reais. A álgebra produziu uma raiz que a equação original rejeita: é uma **raiz estranha**, e descartá-la não é preciosismo, é parte da resposta.

Esse é o espírito desta parte de aprofundamento. Nas equações logarítmicas mais elaboradas, três técnicas aparecem o tempo todo. A primeira é a **substituição**: quando a equação é um polinômio em $\log x$, trocar $\log x$ por $y$ transforma o problema numa equação comum, muitas vezes do segundo grau. A segunda são os **sistemas**, em que duas equações com logaritmos escondem relações simples entre as incógnitas, como um produto ou uma soma conhecidos. A terceira é o **controle das raízes estranhas**: cada manipulação pode ampliar o domínio da equação e fabricar candidatos inválidos, e só a condição de existência, ou a verificação final, separa solução de impostor.

## 2. Fundamentos Básicos

Tudo começa na definição: $\log_a b = c$ significa $a^c = b$, com as **condições de existência** $b > 0$, $a > 0$ e $a \neq 1$. O logaritmando precisa ser positivo porque uma potência de base positiva nunca resulta em zero nem em número negativo. Numa equação, cada logaritmando gera uma desigualdade, e a interseção de todas elas é o domínio onde as soluções podem morar. Anotar esse domínio antes de manipular é o hábito que evita quase todos os erros do tema.

As propriedades operatórias, válidas para logaritmandos positivos, são as ferramentas de simplificação: $\log_a (u \cdot v) = \log_a u + \log_a v$, $\log_a \left(\frac{u}{v}\right) = \log_a u - \log_a v$ e $\log_a (u^k) = k \cdot \log_a u$. A mudança de base, $\log_a b = \frac{\log_c b}{\log_c a}$, permite reunir logaritmos de bases diferentes numa base só. Com elas, quase toda equação é levada a uma de três formas canônicas: $\log_a f(x) = k$, que vira $f(x) = a^k$ pela definição; $\log_a f(x) = \log_a g(x)$, que vira $f(x) = g(x)$ porque a função logarítmica é injetora; ou um polinômio em $\log_a x$, que pede substituição.

Um aviso essencial: as propriedades valem nos dois sentidos, mas os domínios nem sempre coincidem. A expressão $\log_2 x + \log_2 (x - 2)$ exige $x > 2$, enquanto $\log_2 [x(x - 2)]$ aceita também $x < 0$, pois o produto de dois negativos é positivo. Juntar logaritmos **amplia** o domínio, e é exatamente dessa ampliação que nascem as raízes estranhas. No sentido contrário, separar pode **perder** soluções: $\log_2 (x^2) = 4$ tem soluções $x = 4$ e $x = -4$, mas reescrever como $2 \log_2 x = 4$ apaga a solução negativa, porque o correto seria $2 \log_2 |x| = 4$.

## 3. Aprofundamento Técnico e Mecanismos

Na **substituição**, o padrão é reconhecer um polinômio cujo "átomo" é um logaritmo. Em $(\log x)^2 - 3 \log x + 2 = 0$, fazendo $y = \log x$, obtemos $y^2 - 3y + 2 = 0$, com raízes $y = 1$ e $y = 2$. Só então voltamos: $\log x = 1$ dá $x = 10$, e $\log x = 2$ dá $x = 100$. Repare que $y$ pode ser qualquer número real, inclusive negativo, pois logaritmo de número entre zero e um é negativo; quem precisa ser positivo é o $x$, e $x = 10^y$ já nasce positivo. Parar em $y = 1$ e $y = 2$ é o erro clássico: a substituição é uma ponte, não o destino.

A substituição também resolve bases diferentes depois da mudança de base. Em $\log_2 x + \log_4 x = 3$, note que $\log_4 x = \frac{\log_2 x}{\log_2 4} = \frac{1}{2} \log_2 x$. Com $y = \log_2 x$, a equação vira $y + \frac{y}{2} = 3$, logo $y = 2$ e $x = 4$. Bases que são potências uma da outra, como $2$, $4$ e $8$, ou $3$ e $9$, sempre se reduzem a múltiplos de um mesmo logaritmo. O mesmo truque aparece com logaritmos no denominador ou com $\log_a x$ e $\log_x a$ relacionados por $\log_x a = \frac{1}{\log_a x}$.

Nos **sistemas**, há dois modelos frequentes. No primeiro, as equações são lineares nos logaritmos: $\log x + \log y = 3$ e $\log x - \log y = 1$. Chamando $u = \log x$ e $v = \log y$, somamos e obtemos $u = 2$, donde $v = 1$, ou seja, $x = 100$ e $y = 10$. No segundo modelo, uma equação logarítmica se traduz numa relação algébrica e a outra já é algébrica: $\log_2 x + \log_2 y = 3$ significa $xy = 8$, e junto com $x + y = 6$ forma o sistema clássico de soma e produto, cujas soluções são os pares $(2, 4)$ e $(4, 2)$. Traduzir o logaritmo para a relação que ele esconde é o passo que destrava o sistema.

![Diagrama com substituição y igual a log x e raiz estranha rejeitada pela condição de existência](images/equacoes-logaritmicas.webp)

As **raízes estranhas** têm três origens principais. A primeira é juntar logaritmos, que amplia o domínio, como no exemplo da abertura. A segunda é a incógnita na base: em $\log_x (2x + 3) = 2$, a definição dá $x^2 = 2x + 3$, com raízes $x = 3$ e $x = -1$, mas base negativa não existe, e resta apenas $x = 3$; aqui a condição de existência inclui $x > 0$ e $x \neq 1$, além do logaritmando positivo. A terceira é elevar os dois lados ao quadrado ou multiplicar por expressões que podem zerar, manobras que também fabricam candidatos. A defesa é sempre a mesma, em duas camadas: registrar o domínio no início e, no fim, testar cada candidato na equação original. A verificação final é a mais segura, porque pega também erros de conta.

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM raramente pede a resolução completa de uma equação logarítmica difícil; ele prefere embutir a equação num contexto de escala, como pH, decibéis ou magnitude de terremoto, ou testar o reconhecimento da técnica. Mesmo assim, as pegadinhas são as mesmas dos vestibulares: alternativas que incluem a raiz estranha ao lado da solução verdadeira, como o par $\{4, -2\}$ no exemplo da abertura, são montadas para quem resolve sem conferir o domínio.

As armadilhas mais comuns são estas. Esquecer a condição de existência e aceitar logaritmando negativo ou nulo. Parar na variável substituída, respondendo $y = 1$ e $y = 2$ quando a pergunta pede $x$. Descartar $y$ negativo na substituição, achando que logaritmo não pode ser negativo, quando na verdade $\log \frac{1}{2}$ é negativo e perfeitamente válido. Perder a solução negativa ao transformar $\log (x^2)$ em $2 \log x$. Aceitar base igual a um ou negativa quando a incógnita está na base. E, nos sistemas, esquecer que os pares são ordenados: $(2, 4)$ e $(4, 2)$ são soluções distintas, a menos que o contexto as identifique. Diante das alternativas, um teste rápido de domínio elimina metade delas antes de qualquer conta longa.

## 5. Exemplo Resolvido Passo a Passo

Resolva $\log_2 x + \log_2 (x - 2) = 3$ e determine o conjunto solução.

Passo um, condição de existência. Precisamos de $x > 0$ e de $x - 2 > 0$, ou seja, $x > 2$. Qualquer candidato fora desse intervalo será descartado, por mais bonita que a conta pareça.

Passo dois, juntar os logaritmos. Como os dois têm base dois, a soma vira logaritmo do produto: $\log_2 [x(x - 2)] = 3$. Pela definição, $x(x - 2) = 2^3 = 8$, isto é, $x^2 - 2x - 8 = 0$. Fatorando, $(x - 4)(x + 2) = 0$, e os candidatos são $x = 4$ e $x = -2$.

Passo três, filtrar e verificar. O candidato $x = -2$ viola a condição $x > 2$: é uma raiz estranha, nascida porque $\log_2 [x(x - 2)]$ aceita valores que a equação original não aceita. Já $x = 4$ passa no domínio e na verificação: $\log_2 4 + \log_2 2 = 2 + 1 = 3$, exatamente o valor pedido. O conjunto solução é $\{4\}$. Repare na ordem do método: domínio primeiro, álgebra depois, verificação por último. Quem inverte essa ordem entrega o conjunto $\{4, -2\}$ e erra a questão mesmo tendo feito todas as contas certas.

## Pontos-chave

- Condição de existência primeiro: logaritmando positivo, base positiva e diferente de um.
- Juntar logaritmos amplia o domínio e pode criar raízes estranhas; separar pode perder soluções.
- Polinômio em $\log x$ pede substituição $y = \log x$; resolva em $y$ e volte para $x = 10^y$.
- Na substituição, $y$ pode ser negativo; quem precisa ser positivo é o $x$.
- Bases que são potências uma da outra se reduzem por mudança de base a múltiplos de um mesmo logaritmo.
- Sistema linear em $\log x$ e $\log y$ se resolve como sistema comum e depois se volta às incógnitas.
- $\log_2 x + \log_2 y = 3$ esconde a relação $xy = 8$; traduza antes de resolver o sistema.
- Incógnita na base exige também base positiva e diferente de um; teste cada candidato na equação original.

## Fontes

- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson et al. Fundamentos de Matemática Elementar: Logaritmos. São Paulo: Atual.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
