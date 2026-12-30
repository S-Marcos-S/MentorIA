# 29.2 - Inequações Produto e Quociente — Aprofundamento e Estudo do Sinal

## 1. Intuição e Cenário Real

Imagine uma razão entre grandezas que mudam, como a diferença entre receita e custo dividida pela quantidade produzida. Perguntas naturais sobre ela são de sinal: quando é positiva, negativa ou nula? Com numerador e denominador em $x$, responder é resolver uma **inequação quociente**: $\frac{f(x)}{g(x)}$ comparada a zero com $>$, $\geq$, $<$ ou $\leq$.

Na parte anterior, o sinal do produto se decidia fator a fator, com as raízes dividindo a reta em intervalos de sinal constante. O quociente usa a mesma lógica, pois a divisão segue a regra de sinais da multiplicação. A novidade é uma única condição: **o denominador nunca pode ser zero**. Quem o anula está fora do domínio e da solução, mesmo quando a desigualdade admite igualdade.

No desenho, isso é a **bolinha aberta** sobre a raiz do denominador. Já a raiz do numerador entra com bolinha fechada se a desigualdade é $\geq$ ou $\leq$, e fica aberta se é $>$ ou $<$, por outro motivo. Distinguir os dois motivos é o centro desta parte, junto com reduzir a zero, montar o quadro com vários fatores e tratar fatores repetidos.

## 2. Fundamentos Básicos

Toda inequação quociente deve primeiro ser escrita comparando a fração com zero. Se ela aparece como $\frac{x+2}{x-1} \geq 3$, por exemplo, não se deve multiplicar os dois lados por $x-1$, porque não sabemos o sinal desse denominador: multiplicar uma desigualdade por número negativo inverte o sinal dela, e aqui o sinal muda conforme o valor de $x$. O caminho seguro é passar tudo para um lado e reduzir a uma única fração: $\frac{x+2}{x-1} - 3 \geq 0$, ou seja, $\frac{x+2-3(x-1)}{x-1} = \frac{-2x+5}{x-1} \geq 0$. Só então o estudo do sinal começa, com numerador e denominador bem identificados.

Com a fração comparada a zero, são quatro passos: ache as raízes do numerador e do denominador, marcando as últimas como proibidas; ordene-as na reta, dividindo-a em intervalos; determine o sinal em cada intervalo, pelo quadro ou testando um valor; selecione os intervalos válidos e decida as extremidades.

Considere $\frac{x-2}{x+3} \geq 0$. O numerador se anula em $x = 2$ e o denominador se anula em $x = -3$, valor proibido. As raízes $-3$ e $2$ dividem a reta em três intervalos. Testando $x = -4$, a fração vale $\frac{-6}{-1} = 6$, positiva. Testando $x = 0$, vale $\frac{-2}{3}$, negativa. Testando $x = 3$, vale $\frac{1}{6}$, positiva. Como a desigualdade pede valores maiores ou iguais a zero, a solução é $x < -3$ ou $x \geq 2$, em notação de intervalos $(-\infty, -3) \cup [2, +\infty)$. Repare nos colchetes: junto ao $-3$ o intervalo é aberto, porque ali a fração nem existe; junto ao $2$ é fechado, porque ali a fração vale zero e o $\geq$ aceita o zero. No desenho, $-3$ recebe bolinha aberta e $2$ recebe bolinha fechada.

O quadro de sinais organiza esse teste: cada fator ganha uma linha, e a última combina os sinais. Atenção ao coeficiente negativo: $x - 2$ é negativo antes da raiz e positivo depois, mas $2 - x$ faz o contrário. Em $\frac{x+1}{2-x} > 0$, as raízes são $-1$ e $2$ e a fração é positiva só entre elas: solução $(-1, 2)$, com $-1$ aberto pela desigualdade estrita e $2$ aberto por anular o denominador.

## 3. Aprofundamento Técnico e Mecanismos

Com mais fatores, só cresce o quadro. Em $\frac{(x-1)(x+4)}{x-3} \leq 0$, as raízes são $-4$ e $1$ no numerador e $3$ proibida no denominador. Testando $x = -5, 0, 2, 4$, os sinais são negativo, positivo, negativo e positivo. A solução é $(-\infty, -4] \cup [1, 3)$: $-4$ e $1$ fechados pela igualdade, $3$ aberto. O sinal alterna a cada raiz simples, mas o teste por intervalo é a conferência segura, sobretudo com fatores repetidos.

Fatores quadráticos entram pelo sinal da parábola. Em $\frac{x^2-5x+6}{x+1} < 0$, o numerador fatora como $(x-2)(x-3)$ e o denominador proíbe $-1$. Os sinais nos intervalos de $-1$, $2$ e $3$ são negativo, positivo, negativo e positivo; a solução é $(-\infty, -1) \cup (2, 3)$, tudo aberto. Fatorar devolve o problema aos fatores do primeiro grau.

![Quadro de sinais de uma inequação quociente com bolinha aberta no denominador](images/inequacoes-quociente.webp)

O aprofundamento mais cobrado envolve **multiplicidade**. Um fator elevado ao quadrado, como $(x-2)^2$, é sempre maior ou igual a zero: ele se anula na raiz, mas não troca de sinal ao atravessá-la. Em $\frac{(x-2)^2}{x+1} \leq 0$, o numerador é positivo para todo $x$ diferente de $2$ e zero em $x = 2$; o denominador é negativo para $x < -1$ e positivo para $x > -1$. A fração é negativa quando $x < -1$, positiva quando $x > -1$ e $x \neq 2$, e vale zero em $x = 2$. A solução é $(-\infty, -1) \cup \{2\}$: um intervalo aberto junto ao $-1$, que anula o denominador, mais o ponto isolado $2$, que anula o numerador. Quem apenas alterna sinais a cada raiz erra esse caso, porque a raiz dupla não inverte o sinal. O mesmo vale para fatores como $x^2+1$, sempre positivos, que podem ser ignorados no estudo do sinal, e para constantes negativas no numerador ou no denominador, que invertem todos os sinais de uma vez.

Outro cuidado decisivo é o **cancelamento**. Em $\frac{(x-2)(x+3)}{x-2} \geq 0$, é tentador cancelar o fator $x-2$ e resolver $x+3 \geq 0$, obtendo $x \geq -3$. Mas a fração original não existe em $x = 2$, e esse valor precisa continuar excluído depois do cancelamento. A solução correta é $[-3, 2) \cup (2, +\infty)$: o cancelamento simplifica o sinal, mas nunca apaga a condição de existência. A regra prática é anotar os valores proibidos antes de qualquer simplificação e carregá-los até a resposta final.

Por fim, quociente e produto têm os mesmos intervalos de sinal: $\frac{f(x)}{g(x)} > 0$ e $f(x) \cdot g(x) > 0$ coincidem no sinal. A diferença está no domínio e nas extremidades: no quociente, a raiz do denominador jamais entra, e sua bolinha aberta precisa ser recolocada no final.

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM, o quociente aparece disfarçado: uma razão precisa ser positiva, uma média passar de um patamar, um custo por unidade cair abaixo de um valor. A tradução gera uma fração comparada a uma constante, e o primeiro passo é reduzir a zero. Multiplicar cruzado sem conhecer o sinal do denominador perde metade da solução.

As pegadinhas se concentram nas extremidades. A primeira é fechar a bolinha na raiz do denominador quando a desigualdade tem igualdade, esquecendo que ali a expressão não existe; alternativas com colchete fechado nesse ponto são armadilhas prontas. A segunda é abrir a bolinha na raiz do numerador mesmo com $\geq$ ou $\leq$, descartando um valor válido. A terceira é cancelar um fator comum e esquecer o valor proibido que ele carregava. A quarta é tratar fator com coeficiente negativo, como $3-x$, como se crescesse com $x$, invertendo o quadro inteiro. A quinta é supor alternância automática de sinais diante de fator ao quadrado ou de raiz repetida, quando o sinal na verdade se mantém. E a sexta é errar a redução a zero, esquecendo de aplicar o mínimo múltiplo comum ao termo que foi passado para o outro lado.

Um roteiro de conferência fecha a questão: anote os valores proibidos antes de simplificar; teste um número de cada intervalo na fração original; e, ao escrever a resposta, justifique cada extremidade com uma frase curta, do tipo entra porque anula o numerador e há igualdade, ou não entra porque anula o denominador. Se alguma extremidade não tiver justificativa, ela provavelmente está errada.

## 5. Exemplo Resolvido Passo a Passo

Resolva a inequação $\frac{1}{x} \leq \frac{1}{2}$, um modelo simples de comparação entre taxas, como inversos de tempos ou de resistências.

Passo um, condição de existência e redução a zero. O denominador exige $x \neq 0$. Passando o segundo membro para a esquerda e reduzindo ao mesmo denominador, obtemos $\frac{1}{x} - \frac{1}{2} \leq 0$, ou seja, $\frac{2-x}{2x} \leq 0$. Repare que não multiplicamos cruzado: se $x$ fosse negativo, a multiplicação inverteria a desigualdade, e é justamente essa parte da solução que o erro clássico apaga.

Passo dois, raízes e intervalos. O numerador $2-x$ se anula em $x = 2$; o denominador $2x$ se anula em $x = 0$, valor proibido. As raízes $0$ e $2$ dividem a reta em três intervalos: $x < 0$, $0 < x < 2$ e $x > 2$.

Passo três, sinal em cada intervalo. Testando $x = -1$ na fração reduzida, obtemos $\frac{3}{-2}$, valor negativo, que satisfaz o $\leq 0$. Testando $x = 1$, obtemos $\frac{1}{2}$, positivo, que não satisfaz. Testando $x = 3$, obtemos $\frac{-1}{6}$, negativo, que satisfaz. Logo, os intervalos válidos são $x < 0$ e $x > 2$.

Passo quatro, extremidades e resposta. O valor $x = 2$ anula o numerador e a desigualdade admite igualdade, portanto entra com bolinha fechada. O valor $x = 0$ anula o denominador, portanto fica fora com bolinha aberta, como já dizia a condição de existência. A solução é $(-\infty, 0) \cup [2, +\infty)$. Conferindo na inequação original: para $x = -1$, temos $-1 \leq \frac{1}{2}$, verdade; para $x = 1$, temos $1 \leq \frac{1}{2}$, falso; para $x = 4$, temos $\frac{1}{4} \leq \frac{1}{2}$, verdade. O teste nos três intervalos confirma o quadro, e as extremidades estão justificadas uma a uma.

## Pontos-chave

- Reduza a inequação a uma única fração comparada a zero; nunca multiplique pelo denominador sem conhecer o sinal dele.
- O denominador nunca pode ser zero: sua raiz é sempre bolinha aberta e nunca pertence à solução.
- A raiz do numerador entra somente quando a desigualdade é $\geq$ ou $\leq$; com $>$ ou $<$, fica aberta.
- O sinal do quociente segue a regra do produto: sinais iguais, positivo; sinais diferentes, negativo.
- Fator ao quadrado não troca de sinal na raiz e pode gerar ponto isolado na solução.
- Cancelar fator comum simplifica o sinal, mas o valor proibido continua excluído da resposta.
- Teste um valor de cada intervalo na expressão original para conferir o quadro de sinais.

## Fontes

- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson et al. Fundamentos de Matemática Elementar: Conjuntos e Funções. São Paulo: Atual.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
