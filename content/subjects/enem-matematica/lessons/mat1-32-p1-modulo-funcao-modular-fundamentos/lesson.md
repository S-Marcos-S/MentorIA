# 32.1 - Módulo e Função Modular (Fundamentos)

## 1. Intuição e Cenário Real

Imagine um termômetro marcando $21$ graus em uma sala cuja temperatura ideal é $25$ graus. Para dizer o quanto a sala está afastada do ideal, ninguém responde que o afastamento é de $-4$ graus: o afastamento é de $4$ graus. Se a sala estivesse a $29$ graus, o afastamento também seria de $4$ graus. O sinal indica o lado, para baixo ou para cima do ideal, mas a distância até o ideal é sempre um número não negativo. É exatamente essa ideia que o módulo captura.

O mesmo vale para um motorista $3$ quilômetros antes do destino e outro $3$ quilômetros depois dele: ambos estão a $3$ quilômetros do destino. Interessa o tamanho da diferença, e não a direção dela.

Nesta aula de fundamentos, vamos construir o assunto em três camadas. Primeiro, a definição de módulo de um número real, com a leitura de distância na reta numérica. Segundo, as propriedades básicas que permitem calcular módulos sem medo do sinal. Terceiro, a função modular $f(x) = |x|$, cujo gráfico tem a forma de um V e resume visualmente tudo o que o módulo significa. Equações e inequações modulares virão nas partes seguintes; aqui, o objetivo é dominar o conceito.

![Gráfico em V da função modular e módulo como distância na reta](images/modulo-funcao-modular.webp)

## 2. Fundamentos Básicos

O **módulo** de um número real $x$, também chamado de **valor absoluto** de $x$ e indicado por $|x|$, é a distância desse número até o zero na reta numérica. Como distância nunca é negativa, o módulo de qualquer número real é sempre maior ou igual a zero. Assim, $|5| = 5$, porque o $5$ está a $5$ unidades do zero, e $|-5| = 5$, porque o $-5$ também está a $5$ unidades do zero, só que do outro lado. E $|0| = 0$, pois o zero está sobre si mesmo.

Essa ideia geométrica se traduz em uma definição por partes, que é a ferramenta de cálculo mais importante do tema:

$$|x| = \begin{cases} x, & \text{se } x \geq 0 \\ -x, & \text{se } x < 0 \end{cases}$$

Se o número dentro das barras é positivo ou zero, o módulo é ele mesmo. Se é negativo, o módulo é o seu oposto, com o sinal trocado: $|-7| = -(-7) = 7$ e $|3{,}5| = 3{,}5$. A definição não manda apagar o sinal de qualquer jeito: ele só é trocado quando o conteúdo das barras é negativo, precisão essencial em expressões como $|x - 3|$, cujo sinal depende de $x$.

A leitura de distância se generaliza. A expressão $|x - a|$ representa a distância entre os pontos $x$ e $a$ na reta numérica. Por isso, $|7 - 2| = 5$ e $|2 - 7| = |-5| = 5$: a distância entre $2$ e $7$ é $5$, não importa a ordem da subtração. Da mesma forma, $|x - 25|$ mede o afastamento de uma temperatura $x$ em relação ao ideal de $25$ graus, como no exemplo da sala. Guardar essa tradução é valioso, porque muitos enunciados de prova descrevem distância, afastamento, desvio ou erro, e a tradução matemática dessas palavras é justamente um módulo de uma diferença.

## 3. Aprofundamento Técnico e Mecanismos

Da definição decorrem propriedades que devem virar reflexo. A primeira é que $|x| \geq 0$ para todo $x$ real, e $|x| = 0$ somente quando $x = 0$. A segunda é que números opostos têm o mesmo módulo: $|-x| = |x|$. A terceira é que o módulo de um produto é o produto dos módulos, $|x \cdot y| = |x| \cdot |y|$, e o mesmo vale para o quociente, desde que o denominador não seja zero. A quarta é uma identidade que aparece o tempo todo: $\sqrt{x^2} = |x|$. Ela explica por que a raiz quadrada de $25$ é $5$, e não $-5$: a raiz quadrada devolve sempre o valor não negativo, ou seja, o módulo.

Cuidado com o que o módulo não faz. Ele não se distribui sobre a soma: em geral, $|x + y|$ é diferente de $|x| + |y|$. Veja o contraexemplo $|{-3} + 2| = |-1| = 1$, enquanto $|-3| + |2| = 3 + 2 = 5$. Somar primeiro e tirar o módulo depois pode cancelar parte dos valores, porque parcelas de sinais opostos se compensam. Quem distribui o módulo na soma obtém um resultado maior e errado.

Com o conceito pronto, definimos a **função modular** mais simples: $f(x) = |x|$, definida para todo número real. O domínio é o conjunto dos reais, pois qualquer número pode entrar nas barras. A imagem é o intervalo $[0, +\infty)$, pois a saída é um módulo, sempre não negativa, e qualquer valor não negativo é atingido: por exemplo, a saída $4$ vem das entradas $4$ e $-4$. A função é **par**, porque $f(-x) = |-x| = |x| = f(x)$, o que significa simetria em relação ao eixo vertical.

O gráfico se constrói a partir da definição por partes. Para $x \geq 0$, vale $f(x) = x$, que é a reta diagonal crescente no lado direito do plano. Para $x < 0$, vale $f(x) = -x$, que é a reta diagonal decrescente no lado esquerdo: quando $x$ vale $-1$, $-2$ e $-3$, a função vale $1$, $2$ e $3$. Juntando os dois ramos, obtemos o famoso gráfico em forma de **V**, com o **vértice** na origem, o ponto $(0, 0)$, que é o ponto mais baixo do gráfico. À esquerda do vértice, a função decresce; à direita, cresce. O valor mínimo da função é $0$, atingido em $x = 0$, e não há valor máximo, porque os ramos sobem indefinidamente.

Esse V é o molde de todas as funções modulares. Em $g(x) = |x - 2|$, o conteúdo das barras se anula quando $x = 2$, e o vértice do V se desloca para o ponto $(2, 0)$: é o gráfico de $|x|$ movido duas unidades para a direita, e ele mede a distância de $x$ até o $2$. Em $h(x) = |x| + 1$, o V inteiro sobe uma unidade e o vértice vai para $(0, 1)$, com imagem $[1, +\infty)$. Em $p(x) = -|x|$, o sinal de menos fora das barras vira o V de cabeça para baixo, formando um V invertido com valor máximo $0$ na origem. Identificar onde está o vértice e para onde o V abre resolve a maior parte das leituras gráficas do tema.

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM e nos vestibulares, o módulo costuma aparecer em três tipos de situação. A primeira é a tradução de distância, desvio ou tolerância: frases como afastamento em relação a um valor de referência, erro máximo permitido ou variação em torno de uma média pedem a escrita $|x - a|$ e a leitura de que essa quantidade é não negativa. A segunda é a leitura do gráfico em V: reconhecer vértice, imagem, intervalos de crescimento e decrescimento e o valor mínimo ou máximo. A terceira é o cálculo direto com sinais, em que a prova testa se o aluno respeita a ordem das operações dentro e fora das barras.

A pegadinha mais comum é esquecer que o módulo nunca entrega número negativo, mas o sinal fora das barras continua valendo. Assim, $-|-4| = -4$, e não $4$: primeiro calcula-se o módulo, que vale $4$, e depois aplica-se o menos de fora. Na mesma linha, $|3 - 8| = |-5| = 5$, porque a subtração dentro das barras é feita antes de tirar o módulo. Quem tira o módulo de cada parcela separadamente cai no erro da distribuição sobre a soma, já mostrado.

Outra pegadinha frequente envolve a raiz quadrada: $\sqrt{(-6)^2} = |-6| = 6$, e não $-6$. E há ainda a confusão entre módulo e o próprio número quando a expressão é algébrica: $|x - 3|$ não é sempre $x - 3$ nem sempre $3 - x$; depende de $x$ ser maior ou menor que $3$. Se $x = 1$, então $|1 - 3| = 2$, que é $3 - x$; se $x = 5$, então $|5 - 3| = 2$, que é $x - 3$. Diante de uma expressão dentro das barras, a pergunta certa é sempre: qual é o sinal desse conteúdo?

Estratégia segura: avalie o sinal do conteúdo das barras, aplique a definição e só então faça as operações de fora. Em questões gráficas, localize o vértice do V, onde o conteúdo se anula, e leia a imagem a partir dele.

## 5. Exemplo Resolvido Passo a Passo

Um sensor registra a temperatura $x$ de uma câmara e calcula o índice de desvio $f(x) = |x - 25| + 2$, em que $25$ graus é a temperatura ideal. Determine o vértice do gráfico, o valor mínimo do índice, a imagem da função e os valores de $f(21)$ e $f(29)$.

Passo um: interpretar o módulo como distância. A expressão $|x - 25|$ é a distância entre a temperatura registrada e a ideal. Essa distância é mínima, igual a zero, quando $x = 25$. Portanto, o vértice do V está sobre a vertical $x = 25$.

Passo dois: calcular o valor mínimo. Em $x = 25$, temos $f(25) = |25 - 25| + 2 = 0 + 2 = 2$. Logo, o vértice é o ponto $(25, 2)$ e o valor mínimo do índice é $2$. Como o V abre para cima, a imagem da função é o intervalo $[2, +\infty)$: o índice nunca fica abaixo de $2$.

Passo três: calcular os valores pedidos. Para $x = 21$, o conteúdo das barras é $21 - 25 = -4$, que é negativo, então o módulo troca o sinal: $f(21) = |-4| + 2 = 4 + 2 = 6$. Para $x = 29$, o conteúdo é $29 - 25 = 4$, positivo, e o módulo mantém: $f(29) = |4| + 2 = 4 + 2 = 6$.

Passo quatro: interpretar. Os dois registros produzem o mesmo índice $6$, porque o módulo mede afastamento, e não direção: é a simetria do V em torno de $x = 25$. Resposta: vértice $(25, 2)$, valor mínimo $2$, imagem $[2, +\infty)$ e $f(21) = f(29) = 6$.

## Pontos-chave

- O módulo $|x|$ é a distância de $x$ até o zero na reta numérica, e por isso $|x| \geq 0$ para todo $x$ real.
- Pela definição, $|x| = x$ se $x \geq 0$ e $|x| = -x$ se $x < 0$: o sinal só é trocado quando o conteúdo das barras é negativo.
- A expressão $|x - a|$ mede a distância entre $x$ e $a$, tradução matemática de afastamento, desvio e erro.
- O gráfico de $f(x) = |x|$ é um V com vértice na origem, domínio real, imagem $[0, +\infty)$, decrescente à esquerda e crescente à direita do vértice.
- O módulo não se distribui sobre a soma, $\sqrt{x^2} = |x|$, e o sinal fora das barras é aplicado depois do cálculo do módulo.

## Fontes

- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson; MURAKAMI, Carlos. Fundamentos de Matemática Elementar: Conjuntos e Funções. São Paulo: Atual.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
