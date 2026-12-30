# 37.1 - Equações Logarítmicas (Fundamentos)

## 1. Intuição e Cenário Real

Uma cultura de bactérias começa com $500$ indivíduos e dobra de quantidade a cada hora. Já sabemos calcular quantas bactérias haverá depois de $3$ horas: basta multiplicar $500$ por $2^3$. Mas a pergunta inversa é mais interessante: depois de quantas horas a cultura terá $8000$ bactérias? Para responder, precisamos descobrir a qual expoente devemos elevar o $2$ para obter determinado valor. É exatamente essa pergunta que o logaritmo responde, e é ela que transforma um problema de crescimento em uma **equação logarítmica**.

O mesmo tipo de pergunta aparece em juros compostos (em quanto tempo o capital dobra?), na escala Richter de terremotos, no pH de uma solução e na intensidade de um som em decibéis. Em todos esses contextos, a incógnita está "escondida" no expoente ou dentro de um logaritmo, e o caminho para encontrá-la passa pela definição de logaritmo e pelas suas condições de existência.

Nesta primeira parte, o objetivo é dominar os fundamentos: o que é uma equação logarítmica, quais condições garantem que os logaritmos da equação existam e como resolver os dois tipos mais básicos, aqueles que se resolvem pela definição e aqueles em que os dois lados têm logaritmos de **mesma base**. As propriedades operatórias mais elaboradas e os casos avançados ficam para as próximas partes.

![Gráfico da função logarítmica de base 2, com os pontos (1, 0), (2, 1), (4, 2) e (8, 3), mostrando que o logaritmo é o expoente](images/equacoes-logaritmicas.webp)

## 2. Fundamentos Básicos

Uma equação logarítmica é uma igualdade em que a incógnita aparece dentro de um logaritmo, seja no **logaritmando**, seja na **base**. São exemplos: $\log_2(x+1) = 3$, $\log_3(2x-1) = \log_3(x+4)$ e $\log_x 9 = 2$. Resolver a equação significa encontrar todos os valores reais da incógnita que tornam a igualdade verdadeira, sem esquecer que os logaritmos envolvidos precisam existir.

Tudo começa na definição de logaritmo. Para $a > 0$, $a \neq 1$ e $b > 0$, vale a equivalência

$$\log_a b = c \quad \Longleftrightarrow \quad a^c = b.$$

Ou seja, o logaritmo de $b$ na base $a$ é o expoente ao qual elevamos $a$ para obter $b$. Assim, $\log_2 8 = 3$ porque $2^3 = 8$; $\log_5 25 = 2$ porque $5^2 = 25$; $\log_{10} 1000 = 3$ porque $10^3 = 1000$; e $\log_2 \dfrac{1}{4} = -2$ porque $2^{-2} = \dfrac{1}{4}$. Repare que o resultado de um logaritmo pode ser negativo, fracionário ou zero: o que não pode ser negativo nem zero é o logaritmando. Quando a base é omitida, como em $\log x$, subentende-se a base $10$.

As **condições de existência** de $\log_a b$ são três, e precisam ser impostas antes de qualquer conta: o logaritmando deve ser positivo, $b > 0$; a base deve ser positiva, $a > 0$; e a base deve ser diferente de $1$, $a \neq 1$. Essas condições não são burocracia: como $a^c > 0$ para toda base válida e todo expoente real, nenhum logaritmo pode ter logaritmando nulo ou negativo. E a base $1$ é proibida porque $1^c = 1$ sempre, de modo que $\log_1 b$ não teria um único valor bem definido.

Duas consequências imediatas da definição aparecem o tempo todo: $\log_a 1 = 0$, pois $a^0 = 1$, e $\log_a a = 1$, pois $a^1 = a$. Guarde também que $\log_a a^k = k$, leitura direta da definição, útil para "desfazer" um logaritmo cuja base coincide com a base da potência.

## 3. Aprofundamento Técnico e Mecanismos

O primeiro método de resolução é a **aplicação direta da definição**. Quando a equação tem um único logaritmo isolado de um lado e um número do outro, como em $\log_2(x+1) = 3$, impomos a condição de existência $x+1 > 0$, ou seja, $x > -1$, e convertemos para a forma exponencial: $x+1 = 2^3 = 8$, logo $x = 7$. Como $7 > -1$, a condição é satisfeita e o conjunto solução é $S = \{7\}$. A conversão é sempre a mesma: a base do logaritmo vira a base da potência, o outro lado vira o expoente e o logaritmando vira o resultado.

O segundo método é a **igualdade de logaritmos de mesma base**. Como a função logarítmica é injetora, isto é, nunca repete valores, vale a equivalência

$$\log_a A = \log_a B \quad \Longleftrightarrow \quad A = B,$$

desde que $A > 0$ e $B > 0$. Em palavras: se dois logaritmos de mesma base são iguais, seus logaritmandos são iguais. Por exemplo, em $\log_3(2x-1) = \log_3(x+4)$, as condições são $2x-1 > 0$ e $x+4 > 0$, ou seja, $x > \dfrac{1}{2}$. Igualando os logaritmandos, $2x-1 = x+4$, donde $x = 5$, que satisfaz a condição. Portanto, $S = \{5\}$.

Repare que os dois métodos são, no fundo, o mesmo raciocínio. No método da mesma base, poderíamos escrever o lado direito como logaritmo e igualar; no método da definição, escrevemos o número como logaritmo da mesma base: em $\log_2(x+1) = 3$, temos $3 = \log_2 8$, e a igualdade de mesma base dá $x+1 = 8$. Escrever um número como logaritmo de base conveniente, como $0 = \log_a 1$, $1 = \log_a a$ e $2 = \log_3 9$, é um truque que reaparecerá nas próximas partes.

Quando a incógnita está na base, as condições ganham peso extra. Em $\log_x 9 = 2$, exigimos $x > 0$ e $x \neq 1$; pela definição, $x^2 = 9$, logo $x = 3$ ou $x = -3$. O valor $-3$ resolve a equação algébrica, mas é proibido como base de logaritmo, então é descartado: $S = \{3\}$. É esse descarte que separa quem domina o assunto de quem apenas faz contas: a equação resultante pode produzir **candidatos** que não são soluções, porque violam as condições de existência.

O roteiro seguro, portanto, tem quatro passos: primeiro, escrever as condições de existência de todos os logaritmos da equação; segundo, aplicar a definição ou a igualdade de mesma base para eliminar os logaritmos; terceiro, resolver a equação algébrica resultante; quarto, conferir cada candidato nas condições e descartar os que não servem. Pular o primeiro ou o quarto passo é a fonte mais comum de erro nesse tema.

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM, equações logarítmicas raramente aparecem "secas", do tipo resolva $\log_2 x = 5$. Elas surgem dentro de contextos: tempo para um capital atingir certo valor a juros compostos, intensidade de um terremoto comparada a outro, pH de uma substância, crescimento populacional descrito por um modelo com logaritmo. A primeira tarefa é traduzir o enunciado para a equação, identificando qual é a incógnita e em que posição ela está, se no logaritmando ou na base.

A pegadinha mais cobrada é justamente a condição de existência. As alternativas costumam incluir o candidato que resolve a equação algébrica, mas torna um logaritmando nulo ou negativo, ou que coloca $1$ ou um número negativo na base. Quem resolve a conta e marca a primeira resposta encontrada cai na armadilha; quem impõe as condições antes, ou confere os candidatos no final, escapa dela.

Outra pegadinha frequente é a confusão entre logaritmo e divisão ou multiplicação. O logaritmo não se distribui sobre soma: $\log_a(A+B)$ não é igual a $\log_a A + \log_a B$. Também não vale "cortar" logaritmos de bases diferentes: a igualdade $\log_a A = \log_b B$, com $a \neq b$, não permite concluir que $A = B$. O cancelamento só é legítimo quando as bases são exatamente as mesmas, e é por isso que esta aula insiste tanto nesse caso.

Há ainda os deslizes de leitura: base omitida significa base $10$, e não base $2$ nem base $e$; resultado negativo do logaritmo é perfeitamente possível, como em $\log_2 \dfrac{1}{8} = -3$, e não deve ser descartado por "parecer errado"; e logaritmando igual a $1$ dá logaritmo zero, o que resolve de imediato equações do tipo $\log_5(x-2) = 0$, com $x - 2 = 1$, ou seja, $x = 3$.

Por fim, atenção às unidades e ao domínio do contexto. Se a incógnita representa tempo, quantidade de pessoas ou concentração, valores negativos podem até satisfazer a equação, mas não fazem sentido no problema. Conferir a sanidade da resposta, perguntando se o valor encontrado combina com a situação descrita, é o último filtro antes de marcar a alternativa.

## 5. Exemplo Resolvido Passo a Passo

Resolva, nos reais, a equação $\log_2(x^2 - 3x) = \log_2(2x - 6)$.

Passo um: condições de existência. Precisamos de $x^2 - 3x > 0$ e de $2x - 6 > 0$. A segunda condição dá $x > 3$. A primeira, fatorando, é $x(x-3) > 0$, que vale para $x < 0$ ou $x > 3$. Juntando as duas, resta apenas $x > 3$: esse é o domínio da equação, e qualquer candidato fora dele será descartado.

Passo dois: eliminar os logaritmos. Os dois lados têm logaritmos de mesma base, a base $2$, então igualamos os logaritmandos: $x^2 - 3x = 2x - 6$, ou seja, $x^2 - 5x + 6 = 0$.

Passo três: resolver a equação do segundo grau. Fatorando, $(x-2)(x-3) = 0$, logo os candidatos são $x = 2$ e $x = 3$.

Passo quatro: conferir os candidatos nas condições. O domínio exige $x > 3$, e nenhum dos dois candidatos satisfaz essa exigência: para $x = 3$, os logaritmandos valem $0$, e logaritmo de zero não existe; para $x = 2$, o logaritmando $2x - 6$ vale $-2$, também proibido. Conclusão: a equação não tem solução real, $S = \varnothing$.

Esse exemplo mostra por que as condições vêm primeiro. A parte algébrica foi fácil e produziu dois candidatos "bonitos", mas ambos eram inválidos. Em uma prova de múltipla escolha, $2$ e $3$ certamente apareceriam entre as alternativas, esperando quem esqueceu de verificar o domínio. O mesmo cuidado vale para o método da definição: depois de converter para a forma exponencial e resolver, confira sempre se o valor encontrado mantém todos os logaritmandos positivos e todas as bases válidas. Com esse roteiro de quatro passos, os fundamentos estão sólidos para avançar às propriedades operatórias na próxima parte.

## Pontos-chave

- Equação logarítmica é a igualdade com incógnita no logaritmando ou na base de um logaritmo; resolver é achar os valores reais que a satisfazem e mantêm os logaritmos definidos.
- Definição: $\log_a b = c$ equivale a $a^c = b$, com $a > 0$, $a \neq 1$ e $b > 0$; base omitida significa base $10$.
- Condições de existência de $\log_a b$: logaritmando positivo, base positiva e base diferente de $1$, impostas antes de resolver ou conferidas ao final.
- Um logaritmo isolado se resolve pela definição: $\log_2(x+1) = 3$ vira $x+1 = 2^3$.
- Logaritmos de mesma base iguais têm logaritmandos iguais: $\log_a A = \log_a B$ implica $A = B$, com $A > 0$ e $B > 0$.
- Candidatos que violam as condições são descartados, mesmo resolvendo a equação algébrica; $\log_a 1 = 0$ e $\log_a a = 1$ são atalhos constantes.

## Fontes

- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson; MURAKAMI, Carlos. Fundamentos de Matemática Elementar: Logaritmos. São Paulo: Atual.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
