# 29.1 - Estudo Analítico da Reta (Fundamentos)

## 1. Intuição e Cenário Real

Uma rampa, a trajetória de um móvel em velocidade constante e o custo total de uma corrida com bandeirada e preço por quilômetro têm algo em comum: quando uma grandeza varia, a outra varia sempre na mesma proporção. No plano cartesiano, essa regularidade aparece como uma reta, e estudar a reta analiticamente é traduzir direção e posição para números que podem ser calculados.

A direção de uma reta é medida pela sua inclinação em relação ao eixo $x$. Se a reta sobe da esquerda para a direita, ela é crescente; se desce, decrescente; se não sobe nem desce, é horizontal. O coeficiente angular resume essa inclinação em um único número: quanto $y$ varia quando $x$ avança uma unidade.

![Diagrama de estudo analítico da reta com os elementos principais da aula](images/estudo-analitico-reta-fundamentos.svg)

Nesta parte construímos as três escritas principais da reta: a fundamental, que parte de um ponto e da inclinação; a reduzida, que isola o $y$; e a geral, que trata $x$ e $y$ em pé de igualdade. Com elas, testar se um ponto pertence à reta, achar onde ela cruza os eixos e montar a equação a partir dos dados viram procedimentos diretos.

## 2. Fundamentos Básicos

O coeficiente angular de uma reta não vertical é $m = \dfrac{\Delta y}{\Delta x} = \dfrac{y_2 - y_1}{x_2 - x_1}$, calculado entre dois pontos quaisquer dela. Ele também é a tangente do ângulo que a reta forma com o sentido positivo do eixo $x$: $m = \tan\theta$. Sinal positivo indica reta crescente, sinal negativo, decrescente, e $m = 0$ corresponde à reta horizontal.

Conhecidos um ponto $P_0 = (x_0, y_0)$ da reta e o coeficiente angular $m$, qualquer outro ponto $P = (x, y)$ dela satisfaz $\dfrac{y - y_0}{x - x_0} = m$, ou seja, $y - y_0 = m(x - x_0)$. Essa é a equação fundamental da reta, a ferramenta mais rápida para montar a equação quando o enunciado entrega um ponto e uma direção.

Isolando o $y$, obtemos a equação reduzida $y = mx + n$, em que $n$ é o coeficiente linear: o valor de $y$ quando $x = 0$, isto é, a ordenada do ponto em que a reta cruza o eixo $y$. Ler $m$ e $n$ nessa forma é imediato, e é por isso que ela é a preferida para esboçar gráficos e interpretar taxas de variação.

Passando tudo para um lado, chegamos à equação geral $ax + by + c = 0$, com $a$ e $b$ não simultaneamente nulos. Ela descreve também a reta vertical, que a forma reduzida não alcança. Dela recuperamos $m = -\dfrac{a}{b}$ e $n = -\dfrac{c}{b}$ quando $b \ne 0$, e o vetor $(a, b)$ é perpendicular à reta, fato que será decisivo no cálculo de distâncias.

[[interactive:int-1]]

## 3. Aprofundamento Técnico e Mecanismos

As retas horizontais têm equação $y = k$ e coeficiente angular zero: todos os pontos têm a mesma ordenada. As verticais têm equação $x = k$, todos os pontos com a mesma abscissa, e não possuem coeficiente angular definido, pois $\Delta x = 0$ tornaria a divisão impossível. Confundir os dois casos é erro frequente: $x = 3$ é vertical, $y = 3$ é horizontal.

Os interceptos são os encontros com os eixos. Fazendo $y = 0$ na equação, achamos onde a reta cruza o eixo $x$, a raiz da função associada; fazendo $x = 0$, achamos o cruzamento com o eixo $y$, que na forma reduzida é o próprio $n$. Dois interceptos bastam para esboçar a reta, desde que ela não passe pela origem, caso em que os dois coincidem.

Um ponto pertence à reta quando suas coordenadas satisfazem a equação. Esse teste simples resolve uma família inteira de questões: verificar alinhamento, descobrir um parâmetro desconhecido impondo a pertinência e conferir se um ponto dado está sobre um caminho, uma fronteira ou uma trajetória descrita no enunciado. Substituir e conferir a igualdade é o gesto básico da geometria analítica.

Multiplicar a equação geral por um número não nulo não muda a reta: $2x + 4y - 6 = 0$ e $x + 2y - 3 = 0$ descrevem o mesmo conjunto de pontos. Por isso, ao comparar retas pela forma geral, é preciso olhar proporções entre coeficientes, e não os valores isolados. Simplificar dividindo pelo maior divisor comum deixa a leitura mais limpa e evita conclusões apressadas.

Vale notar a leitura geométrica dos coeficientes da forma geral: o vetor $(a, b)$ aponta na direção perpendicular à reta, enquanto um vetor diretor dela é $(-b, a)$, obtido girando o normal de noventa graus. Assim, de $3x + 4y - 12 = 0$ lemos de imediato que a reta é perpendicular à direção $(3, 4)$ e avança na direção $(-4, 3)$, informação que organiza paralelismo, perpendicularidade e distância nas próximas partes sem nenhuma conta adicional.

[[interactive:int-2]]

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM, a reta aparece disfarçada de função afim: custo em função da distância, volume em função do tempo, posição em função das horas. O coeficiente angular é a taxa, com unidade própria, como reais por quilômetro, e o coeficiente linear é o valor inicial. Interpretar essas unidades costuma valer mais do que a conta em si.

As pegadinhas clássicas são inverter a fração do coeficiente angular, calculando $\Delta x$ sobre $\Delta y$; trocar o sinal ao passar termos na equação geral, lembrando que $m = -a/b$ leva o menos; e chamar de coeficiente linear o intercepto com o eixo $x$, quando ele é o intercepto com o eixo $y$. Cada uma dessas trocas gera uma alternativa pronta na prova.

Outra armadilha é a escala dos gráficos: uma reta visualmente pouco inclinada pode ter coeficiente angular grande se os eixos usam escalas diferentes. O coeficiente se calcula pelas coordenadas de dois pontos, nunca medindo o ângulo no desenho com régua. Ler os valores nos eixos, e não a aparência, é o que separa a resposta certa da distraída.

Questões com parâmetro pedem, por exemplo, o valor de $k$ para que um ponto pertença a uma reta cuja equação contém $k$. O caminho é sempre o mesmo: substituir as coordenadas, resolver a equação resultante e, se pedirem, reescrever a reta com o valor encontrado. Não há truque novo, apenas o teste de pertinência aplicado com calma e atenção aos sinais.

Também é comum a questão entregar o gráfico com dois pontos marcados e pedir a equação: o procedimento é ler as coordenadas com atenção à escala, calcular o coeficiente angular pela razão das variações e só então usar a equação fundamental com um dos pontos. Quem tenta adivinhar a equação pela aparência do desenho costuma errar o coeficiente linear, porque o cruzamento com o eixo $y$ raramente cai num valor inteiro evidente na figura.

## 5. Exemplo Resolvido Passo a Passo

Determine a equação da reta que passa por $A = (1, 2)$ e $B = (4, 8)$, seus interceptos e verifique se $P = (2, 5)$ pertence a ela. Passo um: o coeficiente angular é $m = \dfrac{8 - 2}{4 - 1} = \dfrac{6}{3} = 2$, logo a reta é crescente e $y$ avança duas unidades para cada unidade de $x$.

Passo dois: usando o ponto $A$ na equação fundamental, $y - 2 = 2(x - 1)$, que simplifica para a reduzida $y = 2x$. O coeficiente linear é zero, portanto a reta passa pela origem e os dois interceptos coincidem em $(0, 0)$. Na forma geral, escrevemos $2x - y = 0$, com coeficientes proporcionais a qualquer múltiplo dela.

Passo três: para $P = (2, 5)$, o lado direito da reduzida vale $2 \cdot 2 = 4$, diferente de $5$, logo $P$ não pertence à reta e está acima dela, pois sua ordenada é maior que a da reta na mesma abscissa. Conferir com o outro ponto dado também protege a conta: em $B$, $2 \cdot 4 = 8$, exatamente a ordenada de $B$.

[[interactive:int-3]]

## Pontos-chave

- Coeficiente angular: $m = \dfrac{\Delta y}{\Delta x} = \tan\theta$; positivo sobe, negativo desce, zero é horizontal.
- Equação fundamental: $y - y_0 = m(x - x_0)$, a partir de um ponto e da inclinação.
- Reduzida $y = mx + n$: $n$ é onde a reta cruza o eixo $y$. Geral $ax + by + c = 0$ inclui a vertical.
- Reta vertical $x = k$ não tem coeficiente angular; horizontal $y = k$ tem $m = 0$.
- Ponto pertence à reta quando suas coordenadas satisfazem a equação.

## Fontes

- IEZZI, Gelson. Fundamentos de Matemática Elementar, volume 7: Geometria Analítica. São Paulo: Atual.
- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- LIMA, Elon Lages. Coordenadas no Plano. Rio de Janeiro: Sociedade Brasileira de Matemática.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
