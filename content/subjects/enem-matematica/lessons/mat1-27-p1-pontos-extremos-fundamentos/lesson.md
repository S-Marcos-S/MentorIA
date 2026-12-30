# 27.1 - Função Quadrática: Pontos Extremos (Fundamentos)

## 1. Intuição e Cenário Real

Uma bola lançada para cima sobe, desacelera, para por um instante no topo e depois desce. Nesse instante de virada, ela atinge a maior altura da trajetória. Algo parecido acontece com o lucro de uma loja: ao aumentar o preço, o lucro pode crescer até certo ponto e depois cair, porque as vendas diminuem. Nos três casos, a pergunta central é a mesma: onde está o ponto de virada e qual é o valor alcançado nele?

Quando a situação é modelada por uma função quadrática, o gráfico é uma parábola e o ponto de virada recebe o nome de **vértice**. Se a parábola abre para cima, o vértice é o ponto mais baixo do gráfico e fornece o **valor mínimo** da função. Se abre para baixo, o vértice é o ponto mais alto e fornece o **valor máximo**. Por isso, vértice, máximo e mínimo formam um único assunto: localizar o extremo da parábola e interpretar o que ele significa no contexto.

Nesta aula de fundamentos, o objetivo é dominar três perguntas que o ENEM faz de maneiras variadas. Primeira: o extremo é máximo ou mínimo? Segunda: para qual valor da variável ele acontece? Terceira: qual é o valor máximo ou mínimo alcançado? As respostas vêm, respectivamente, do sinal do coeficiente $a$, da coordenada $x_v = -\dfrac{b}{2a}$ e da coordenada $y_v = -\dfrac{\Delta}{4a}$, em que $\Delta = b^2 - 4ac$. Quem separa bem essas três perguntas evita o erro mais comum do tema: entregar a coordenada errada como resposta.

## 2. Fundamentos Básicos

Toda função quadrática tem a forma $f(x) = ax^2 + bx + c$, com $a$, $b$ e $c$ reais e $a \neq 0$. O coeficiente $a$ decide a concavidade da parábola. Se $a > 0$, a concavidade é voltada para cima, como uma tigela, e a função possui valor mínimo. Se $a < 0$, a concavidade é voltada para baixo, como um morro, e a função possui valor máximo. Uma função quadrática nunca tem os dois extremos ao mesmo tempo: ou tem mínimo, ou tem máximo.

O **vértice** é o ponto $V(x_v, y_v)$ em que a parábola muda de comportamento. Antes dele, a função segue um sentido; depois dele, segue o sentido contrário. Voltada para cima, a função decresce até o vértice e cresce depois; voltada para baixo, ocorre o contrário. O vértice também pertence ao **eixo de simetria** da parábola, a reta vertical $x = x_v$, que divide o gráfico em duas metades espelhadas: pontos à mesma distância do eixo, um de cada lado, têm a mesma altura.

As coordenadas do vértice são dadas por duas fórmulas que precisam ser memorizadas com precisão:

$$x_v = -\frac{b}{2a} \qquad \text{e} \qquad y_v = -\frac{\Delta}{4a}, \quad \text{com} \quad \Delta = b^2 - 4ac.$$

A coordenada $x_v$ indica **onde** o extremo acontece, isto é, o valor da variável de entrada: o instante da altura máxima, a quantidade que maximiza o lucro, o preço mais vantajoso. A coordenada $y_v$ indica **quanto** vale o extremo: a altura máxima, o lucro máximo, o custo mínimo. Essa distinção entre onde e quanto é o coração da aula. Além da fórmula, $y_v$ pode ser obtido substituindo $x_v$ na função, ou seja, $y_v = f(x_v)$, caminho muitas vezes mais rápido e que serve como conferência.

Um exemplo simples fixa as ideias. Para $f(x) = x^2 - 6x + 5$, temos $a = 1$, $b = -6$ e $c = 5$. Como $a > 0$, o vértice é ponto de mínimo. A coordenada $x_v = -\dfrac{-6}{2 \cdot 1} = 3$ mostra que o mínimo ocorre em $x = 3$. O discriminante é $\Delta = (-6)^2 - 4 \cdot 1 \cdot 5 = 36 - 20 = 16$, logo $y_v = -\dfrac{16}{4 \cdot 1} = -4$. Conferindo pela substituição, $f(3) = 9 - 18 + 5 = -4$. Portanto, o vértice é $V(3, -4)$ e o valor mínimo da função é $-4$.

## 3. Aprofundamento Técnico e Mecanismos

As fórmulas do vértice não são um truque decorado: elas nascem da simetria da parábola. Quando a função tem duas raízes reais $x_1$ e $x_2$, o eixo de simetria passa exatamente pelo ponto médio entre elas. Como a soma das raízes vale $x_1 + x_2 = -\dfrac{b}{a}$, a média das raízes é $\dfrac{x_1 + x_2}{2} = -\dfrac{b}{2a}$, que é justamente $x_v$. Isso explica um atalho útil: se o enunciado fornecer as raízes, ou se elas forem fáceis de achar, o $x_v$ é a média delas, sem precisar identificar $b$. Por exemplo, se as raízes são $2$ e $10$, então $x_v = \dfrac{2 + 10}{2} = 6$.

O mesmo raciocínio vale mesmo quando não há raízes reais. A parábola continua simétrica e continua tendo vértice; apenas não cruza o eixo horizontal. Por isso, nunca conclua que uma função não tem máximo ou mínimo só porque o discriminante é negativo. O discriminante informa a posição da parábola em relação ao eixo horizontal, mas quem decide a existência e o tipo do extremo é o sinal de $a$. Uma função como $f(x) = x^2 + 2x + 5$ tem $\Delta = 4 - 20 = -16$, nenhuma raiz real, e mesmo assim tem mínimo em $x_v = -1$, com $y_v = f(-1) = 4$.

Outra leitura importante é o **conjunto imagem**. Se $a > 0$, todos os valores da função são maiores ou iguais ao mínimo, ou seja, a imagem é o intervalo $[y_v, +\infty)$. Se $a < 0$, todos os valores são menores ou iguais ao máximo, e a imagem é $(-\infty, y_v]$. Questões sobre quais valores a função pode assumir se resolvem por essa leitura do $y_v$.

Também é essencial distinguir **ponto de máximo** de **valor máximo**. O ponto de máximo é a entrada $x_v$, um número do domínio; o valor máximo é a saída $y_v$, um número da imagem. O vértice $V(x_v, y_v)$ reúne os dois em um par ordenado do gráfico. Quando o enunciado pergunta "em que instante", "para qual quantidade" ou "qual preço", ele pede $x_v$. Quando pergunta "qual a altura máxima", "qual o lucro máximo" ou "qual o menor custo", ele pede $y_v$.

Por fim, observe o papel dos sinais nas fórmulas. Em $x_v = -\dfrac{b}{2a}$, há um sinal negativo na frente da fração: se $b$ já for negativo, o resultado troca de sinal, como no exemplo em que $b = -6$ produziu $x_v = 3$ positivo. Em $y_v = -\dfrac{\Delta}{4a}$, o sinal de $a$ no denominador também importa: com $a$ negativo, um discriminante positivo gera $y_v$ positivo, coerente com um máximo acima do eixo. Anotar os coeficientes com sinais, entre parênteses, protege contra esses deslizes.

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM, o ponto extremo quase nunca aparece como uma fórmula solta. Ele vem disfarçado em contextos de otimização: altura de um projétil ou de um sinalizador, quantidade de infectados em um modelo de epidemia, lucro de uma empresa, área máxima de um cercado, custo mínimo de produção, receita máxima de vendas. O primeiro passo é identificar $a$, $b$ e $c$ com atenção aos sinais e decidir, pelo sinal de $a$, se o vértice é máximo ou mínimo.

A pegadinha mais frequente é trocar $x_v$ por $y_v$. As alternativas costumam incluir os dois números, e quem calcula o vértice inteiro sem ler o comando pode marcar a coordenada errada. A segunda pegadinha é o sinal de $b$: em $f(x) = -x^2 + 8x - 7$, o coeficiente $b$ vale $8$, e $x_v = -\dfrac{8}{2 \cdot (-1)} = 4$; esquecer o negativo da fórmula ou o negativo de $a$ leva a $-4$, que aparece entre as alternativas. A terceira é confundir o vértice com as raízes: raiz é onde a função vale zero, vértice é onde ela atinge o extremo; são pontos diferentes, embora o $x_v$ seja a média das raízes.

Há ainda pegadinhas de interpretação. Às vezes a variável representa meses, dias ou unidades produzidas, e a resposta precisa ser um número inteiro ou pertencer a um intervalo do contexto, como meses de $1$ a $12$. Se o $x_v$ cair fora do intervalo permitido, o extremo no contexto ocorre em uma das pontas do intervalo, e não no vértice. Em outros casos, pede-se o período do máximo, e é preciso verificar em qual intervalo o $x_v$ está contido, como na questão do ENEM sobre o pico de infectados de uma epidemia.

Uma estratégia segura de prova segue quatro passos. Primeiro, anote $a$, $b$ e $c$ com sinais. Segundo, declare se é máximo ou mínimo pelo sinal de $a$ e confira se isso combina com o que a questão pede; se ela pede máximo e $a > 0$, algo foi lido errado. Terceiro, calcule $x_v$ e, se necessário, $y_v$ por substituição ou pela fórmula do discriminante. Quarto, responda exatamente o que foi perguntado, com a unidade do contexto, e confira a sanidade do resultado.

## 5. Exemplo Resolvido Passo a Passo

Um pequeno empreendedor observa que o lucro mensal, em reais, obtido com a venda de certo produto é dado por $L(x) = -x^2 + 40x - 300$, em que $x$ é a quantidade de unidades vendidas no mês. Quantas unidades ele deve vender para obter o maior lucro possível, e qual é esse lucro máximo?

Passo um: identificar os coeficientes e o tipo de extremo. Temos $a = -1$, $b = 40$ e $c = -300$. Como $a < 0$, a parábola abre para baixo e o vértice é ponto de máximo, o que combina com a pergunta sobre maior lucro.

Passo dois: calcular onde o máximo acontece. Pela fórmula, $x_v = -\dfrac{b}{2a} = -\dfrac{40}{2 \cdot (-1)} = -\dfrac{40}{-2} = 20$. Logo, o lucro é máximo quando são vendidas $20$ unidades no mês. Essa é a resposta da primeira pergunta, porque ela pede uma quantidade, isto é, um valor de $x$.

Passo três: calcular quanto vale o lucro máximo. Substituindo $x = 20$ na função, obtemos $L(20) = -(20)^2 + 40 \cdot 20 - 300 = -400 + 800 - 300 = 100$. Portanto, o lucro máximo é de $100$ reais. A conferência pela fórmula do discriminante dá o mesmo resultado: $\Delta = 40^2 - 4 \cdot (-1) \cdot (-300) = 1600 - 1200 = 400$ e $y_v = -\dfrac{400}{4 \cdot (-1)} = 100$.

Passo quatro: interpretar e validar. O vértice é $V(20, 100)$: vender menos que $20$ unidades deixa lucro na mesa, e vender mais que $20$ também reduz o lucro, porque os custos e descontos passam a pesar. A resposta completa é: $20$ unidades por mês, com lucro máximo de $100$ reais.

## Pontos-chave

- O sinal de $a$ decide o extremo: $a > 0$ gera valor mínimo e $a < 0$ gera valor máximo.
- O vértice é $V(x_v, y_v)$, com $x_v = -\dfrac{b}{2a}$ indicando onde o extremo ocorre e $y_v = -\dfrac{\Delta}{4a}$ indicando quanto ele vale.
- O $x_v$ é a média das raízes quando elas existem, consequência da simetria da parábola em torno do eixo $x = x_v$.
- A imagem da função é $[y_v, +\infty)$ se $a > 0$ e $(-\infty, y_v]$ se $a < 0$.
- No ENEM, leia o comando antes de calcular: "quando" e "qual quantidade" pedem $x_v$; "qual o valor máximo ou mínimo" pede $y_v$.

## Fontes

- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson; MURAKAMI, Carlos. Fundamentos de Matemática Elementar: Conjuntos e Funções. São Paulo: Atual.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
