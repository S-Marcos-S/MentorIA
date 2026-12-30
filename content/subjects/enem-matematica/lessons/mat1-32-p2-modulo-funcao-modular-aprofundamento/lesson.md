# 32.2 - Módulo e Função Modular — Aprofundamento: Equações Modulares e Casos

## 1. Intuição e Cenário Real

Um termostato mantém a sala perto de vinte e dois graus e aceita um desvio de, no máximo, dois graus: o módulo mede **distância**, sem importar o lado. Isso significa que a temperatura $T$ pode variar de vinte a vinte e quatro graus, e a condição se escreve $|T - 22| \leq 2$.

É essa simetria que torna as equações modulares diferentes das equações comuns. Quando escrevemos $|x - 3| = 5$, estamos perguntando quais pontos da reta estão a uma distância de cinco unidades do ponto três. Há dois: o oito, cinco à direita, e o menos dois, cinco à esquerda. Quem resolve apenas $x - 3 = 5$ encontra metade da resposta e perde a outra metade, que costuma estar escondida entre as alternativas da prova.

Nesta parte de aprofundamento, o foco é dominar os casos. Você vai aprender a isolar o módulo antes de abrir os casos, a impor a condição de que o outro lado da igualdade não pode ser negativo, a resolver equações com módulo dos dois lados, com quadrática dentro do módulo e com dois módulos somados, usando os pontos críticos para dividir a reta em intervalos. Também vai conectar a equação ao gráfico em forma de V da função modular e às inequações modulares, que descrevem faixas de tolerância como a do termostato.

## 2. Fundamentos Básicos

O módulo de um número real é definido por partes: $|x| = x$ se $x \geq 0$, e $|x| = -x$ se $x < 0$. Da definição saem três consequências imediatas. Primeira: o módulo nunca é negativo, ou seja, $|x| \geq 0$ para todo $x$ real. Segunda: $|x| = 0$ somente quando $x = 0$. Terceira: números opostos têm o mesmo módulo, $|{-x}| = |x|$, porque estão à mesma distância da origem. Guarde também que $\sqrt{x^2} = |x|$, e não simplesmente $x$: a raiz quadrada devolve sempre um valor não negativo, de modo que $\sqrt{(-5)^2} = 5$.

As propriedades operatórias mais usadas são o módulo do produto, $|a \cdot b| = |a| \cdot |b|$, o módulo do quociente, $\left|\frac{a}{b}\right| = \frac{|a|}{|b|}$ para $b \neq 0$, e a desigualdade triangular, $|a + b| \leq |a| + |b|$, que diz que o desvio da soma nunca supera a soma dos desvios.

A função modular mais simples, $f(x) = |x|$, tem gráfico em forma de V com vértice na origem, domínio igual a todos os reais e imagem formada pelos valores maiores ou iguais a zero. Deslocamentos movem o V sem deformá-lo: em $f(x) = |x - 2| + 1$, o vértice vai para o ponto $(2, 1)$, o valor mínimo da função é um e a imagem passa a ser $y \geq 1$. Em geral, em $f(x) = |x - a| + b$, o vértice é $(a, b)$: o número dentro do módulo desloca na horizontal, com sinal trocado na leitura, e o número fora desloca na vertical.

A equação modular básica é $|A| = k$. Se $k > 0$, ela equivale a dois casos: $A = k$ ou $A = -k$. Se $k = 0$, há um único caso, $A = 0$. Se $k < 0$, não há solução, porque nenhum módulo vale um número negativo. Antes de abrir os casos, isole o módulo: em $|2x + 1| - 4 = 3$, some quatro aos dois lados e obtenha $|2x + 1| = 7$; só então abra $2x + 1 = 7$, que dá $x = 3$, e $2x + 1 = -7$, que dá $x = -4$.

## 3. Aprofundamento Técnico e Mecanismos

O primeiro mecanismo é a **condição de existência** quando o outro lado contém a incógnita. Em $|4x - 8| = x + 1$, o lado esquerdo é um módulo, logo é maior ou igual a zero; portanto é obrigatório que $x + 1 \geq 0$, isto é, $x \geq -1$. Abrindo os casos, $4x - 8 = x + 1$ dá $x = 3$, e $4x - 8 = -(x + 1)$ dá $5x = 7$, ou seja, $x = \frac{7}{5}$. Os dois valores satisfazem a condição e são soluções. Sem conferir a condição, você aceitaria candidatos falsos: em $|2x - 3| = x - 4$, os casos produzem $x = -1$ e $x = \frac{7}{3}$, mas a condição exige $x \geq 4$, de modo que nenhum dos dois serve e a equação não tem solução. Substituir os candidatos na equação original é a conferência que nunca falha.

O segundo mecanismo trata de **módulo dos dois lados**. Em $|x + 1| = |x - 3|$, a leitura por distância resolve de imediato: procuramos o ponto equidistante de menos um e de três, que é o ponto médio $x = 1$. Algebricamente, $|A| = |B|$ equivale a $A = B$ ou $A = -B$; aqui, $x + 1 = x - 3$ é impossível e $x + 1 = -(x - 3)$ dá $x = 1$.

O terceiro mecanismo é a **quadrática dentro do módulo**. Em $|x^2 - 5x + 6| = 2$, os casos são $x^2 - 5x + 6 = 2$, ou seja, $x^2 - 5x + 4 = 0$, com raízes um e quatro, e $x^2 - 5x + 6 = -2$, ou seja, $x^2 - 5x + 8 = 0$, cujo discriminante é negativo e não produz raízes reais. A equação tem, portanto, duas soluções, e não quatro: contar soluções exige resolver cada caso até o fim, sem presumir que cada caso entrega duas raízes.

O quarto mecanismo, o mais poderoso, é a **divisão em intervalos pelos pontos críticos**. Com dois módulos, como em $|x - 1| + |x + 2| = 5$, cada expressão interna muda de sinal num ponto: $x - 1$ zera em um e $x + 2$ zera em menos dois. Esses pontos dividem a reta em três intervalos. Para $x < -2$, os dois módulos abrem com sinal trocado e a equação vira $-(x - 1) - (x + 2) = 5$, que dá $x = -3$, válido no intervalo. Para $-2 \leq x < 1$, ela vira $-(x - 1) + (x + 2) = 3$, diferente de cinco, sem solução nesse trecho. Para $x \geq 1$, vira $(x - 1) + (x + 2) = 5$, que dá $x = 2$, também válido. As soluções são menos três e dois, e cada candidato só vale dentro do seu intervalo.

![Gráfico em V da função modular e reta numérica com os pontos a distância cinco do três](images/modulo-equacoes-casos.webp)

Por fim, as **inequações modulares** seguem a mesma lógica de distância. A desigualdade $|x - 3| < 2$ descreve os pontos a menos de duas unidades do três, o intervalo aberto de um a cinco, e equivale à dupla desigualdade $-2 < x - 3 < 2$. Já $|x - 3| \geq 2$ descreve os pontos a pelo menos duas unidades do três, ou seja, $x \leq 1$ ou $x \geq 5$: duas semirretas, nunca um intervalo único. Menor que gera faixa interna; maior que gera união de faixas externas. Trocar esses dois desenhos é o erro clássico do tema.

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM costuma disfarçar o módulo de tolerância, desvio, erro máximo ou distância, e pedir o intervalo de valores aceitáveis ou os valores extremos permitidos. A tradução é sempre a mesma: desvio em relação a um alvo vira módulo da diferença, e a tolerância vira o número do outro lado. Quem traduz primeiro e calcula depois evita montar a inequação ao contrário.

As pegadinhas se repetem. A primeira é esquecer o segundo caso e entregar só a solução positiva. A segunda é aceitar solução para $|A|$ igual a número negativo. A terceira é não impor a condição de o outro lado ser não negativo quando ele contém a incógnita, aceitando candidatos que a substituição reprovaria. A quarta é, com dois módulos, abrir os sinais sem respeitar os intervalos dos pontos críticos. A quinta é ler o vértice de $|x - 2| + 1$ como $(-2, 1)$, trocando o sinal do deslocamento horizontal. A sexta é tratar $|x - 3| > 2$ como um intervalo entre um e cinco, quando o correto são as regiões externas. E a sétima, silenciosa, é escrever $\sqrt{(x - 5)^2} = x - 5$, quando o correto é $|x - 5|$, o que muda as soluções quando $x$ é menor que cinco.

O antídoto: substitua cada solução na equação original e teste um valor de dentro e um de fora nas inequações.

## 5. Exemplo Resolvido Passo a Passo

Resolva a equação $|3x - 6| = x + 4$ e interprete o resultado como distância.

Passo um, condição de existência. O lado esquerdo é um módulo, logo o lado direito precisa ser maior ou igual a zero: $x + 4 \geq 0$, ou seja, $x \geq -4$. Qualquer candidato menor que menos quatro será descartado.

Passo dois, abrir os dois casos. No primeiro, $3x - 6 = x + 4$, que dá $2x = 10$ e $x = 5$. No segundo, $3x - 6 = -(x + 4)$, que dá $4x = 2$ e $x = \frac{1}{2}$. Os dois candidatos satisfazem a condição $x \geq -4$.

Passo três, conferir por substituição. Para $x = 5$: $|15 - 6| = 9$ e $x + 4 = 9$, correto. Para $x = \frac{1}{2}$: $\left|\frac{3}{2} - 6\right| = \left|-\frac{9}{2}\right| = \frac{9}{2}$ e $x + 4 = \frac{9}{2}$, também correto. O conjunto solução é formado por um meio e cinco.

A interpretação fecha o problema: escrevendo $|3x - 6| = 3|x - 2|$, a equação diz que o triplo da distância de $x$ até dois é igual a $x + 4$. Nos dois pontos encontrados, essa igualdade de distâncias se cumpre, um de cada lado do ponto dois, como manda a simetria do módulo.

## Pontos-chave

- Módulo é distância: $|x - 3| = 5$ tem dois pontos, um de cada lado do três.
- Isole o módulo e só então abra os casos $A = k$ e $A = -k$; se $k < 0$, não há solução.
- Se o outro lado tem incógnita, imponha que ele seja maior ou igual a zero e confira os candidatos.
- Módulo dos dois lados: $A = B$ ou $A = -B$; por distância, é o ponto equidistante.
- Dois módulos pedem pontos críticos e intervalos; candidato fora do intervalo é descartado.
- Em $|x - a| + b$, o vértice do V é $(a, b)$ e o valor mínimo é $b$.
- Menor que gera faixa interna; maior que gera união de faixas externas.

## Fontes

- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson et al. Fundamentos de Matemática Elementar: Conjuntos e Funções. São Paulo: Atual.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
