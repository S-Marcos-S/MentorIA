# 30.2 - Função Composta e Inversa — Aprofundamento: Bijetora, Simetria e Troca de x e y

## 1. Intuição e Cenário Real

Uma loja calcula o preço final de um produto em duas etapas: primeiro aplica um desconto, depois acrescenta o frete. Conhecendo o preço final, o cliente pergunta quanto custava o produto antes de tudo. Essa pergunta é um pedido de **caminho de volta**: desfazer, na ordem contrária, cada operação que foi feita. A função inversa é exatamente a máquina matemática desse caminho de volta. Se uma função leva um valor de entrada a um valor de saída, a inversa recebe a saída e devolve a entrada original.

O mesmo raciocínio aparece na conversão de temperaturas. A fórmula que transforma graus Celsius em Fahrenheit é uma função; a fórmula que transforma Fahrenheit em Celsius é a sua inversa. Aparece também ao decodificar uma mensagem cifrada por uma regra matemática, ao recuperar a quantidade vendida a partir da receita, ou ao descobrir quanto tempo um objeto levou para atingir certa altura quando a relação entre tempo e altura pode ser invertida sem ambiguidade.

A palavra decisiva é **ambiguidade**. Se duas entradas diferentes produzem a mesma saída, o caminho de volta não sabe para qual delas retornar, e a inversa deixa de ser função. É por isso que nem toda função tem inversa: só tem inversa a função **bijetora**, aquela em que cada saída vem de exatamente uma entrada. Nesta parte de aprofundamento, você vai dominar três frentes que se completam: reconhecer quando a inversa existe, calculá-la trocando $x$ e $y$ e isolando a nova variável, e enxergá-la no gráfico como o reflexo da função original em relação à reta $y = x$. A função composta entra como a ferramenta de conferência: compor uma função com a sua inversa, em qualquer ordem, devolve o valor de partida.

## 2. Fundamentos Básicos

Uma função $f$ de um conjunto $A$ em um conjunto $B$ é **injetora** quando entradas diferentes geram saídas diferentes: se $f(a) = f(b)$, então necessariamente $a = b$. No gráfico, isso significa que nenhuma reta horizontal corta a curva mais de uma vez, o chamado teste da reta horizontal. A função é **sobrejetora** quando toda saída do contradomínio é atingida por alguma entrada, ou seja, quando a imagem coincide com o contradomínio. Ser **bijetora** é ser injetora e sobrejetora ao mesmo tempo: cada elemento de $B$ é imagem de exatamente um elemento de $A$.

Somente a função bijetora admite inversa. A inversa, denotada por $f^{-1}$, vai de $B$ em $A$ e é definida pela equivalência $f^{-1}(y) = x$ se, e somente se, $f(x) = y$. Daí decorrem duas trocas que precisam ficar automáticas: o domínio da inversa é a imagem da função original, e a imagem da inversa é o domínio da original. Quem esquece essa troca costuma errar questões de domínio mesmo acertando a fórmula.

A notação exige cuidado: $f^{-1}(x)$ **não** é o recíproco $\frac{1}{f(x)}$. O expoente $-1$ aqui é um símbolo de inversão de função, herdado da ideia de desfazer, e não uma potência. Se $f(x) = 2x$, a inversa é $f^{-1}(x) = \frac{x}{2}$, que desfaz a duplicação dividindo por dois; já $\frac{1}{f(x)} = \frac{1}{2x}$ é outra função, sem relação com o caminho de volta.

O critério de conferência vem da composição. Duas funções são inversas uma da outra quando $f(f^{-1}(x)) = x$ para todo $x$ do domínio da inversa e $f^{-1}(f(x)) = x$ para todo $x$ do domínio de $f$. Em linguagem de composta, $f \circ f^{-1}$ e $f^{-1} \circ f$ são a função identidade nos respectivos domínios. Se uma dessas composições não devolver exatamente $x$, a candidata a inversa está errada.

## 3. Aprofundamento Técnico e Mecanismos

O procedimento algébrico para obter a inversa tem quatro passos. Primeiro, escreva a função na forma $y = f(x)$. Segundo, **troque $x$ e $y$ de lugar**, o que traduz no papel a troca de papéis entre entrada e saída. Terceiro, isole o novo $y$ com as operações inversas, desfazendo na ordem contrária o que a função fazia. Quarto, escreva o resultado como $f^{-1}(x)$ e declare o domínio, que é a imagem da função original.

Veja com $f(x) = 3x - 6$, definida nos reais. Escrevemos $y = 3x - 6$, trocamos as variáveis e obtemos $x = 3y - 6$. Isolando $y$, vem $3y = x + 6$ e $f^{-1}(x) = \frac{x + 6}{3}$. Repare na lógica das operações: a função original multiplica por três e depois subtrai seis; a inversa soma seis e depois divide por três, desfazendo a última operação primeiro. Essa inversão de ordem é a mesma de desmontar uma pilha: o que foi colocado por último sai primeiro, e ela reaparece na inversa de uma composta, em que $(g \circ f)^{-1} = f^{-1} \circ g^{-1}$.

No gráfico, a troca de $x$ e $y$ significa que cada ponto $(a, b)$ do gráfico de $f$ vira o ponto $(b, a)$ no gráfico da inversa. Geometricamente, trocar as coordenadas é refletir o ponto em relação à reta $y = x$, a bissetriz dos quadrantes ímpares. Por isso os gráficos de $f$ e de $f^{-1}$ são **simétricos em relação à reta $y = x$**: um é o espelho do outro nessa diagonal. Pontos sobre a própria reta, em que $a = b$, ficam parados na reflexão, e é por isso que, quando os gráficos de uma função crescente e da sua inversa se cruzam, o cruzamento ocorre sobre a reta $y = x$.

![Diagrama com os gráficos de uma função e de sua inversa simétricos em relação à reta y igual a x](images/funcao-inversa.webp)

A restrição de domínio é o mecanismo que salva funções não injetoras. A função $f(x) = x^2$ nos reais não tem inversa, porque $2$ e $-2$ produzem a mesma imagem $4$, e a reta horizontal $y = 4$ corta a parábola duas vezes. Mas, restringindo o domínio a $x \geq 0$ e o contradomínio a $y \geq 0$, ela se torna bijetora, e a inversa é $f^{-1}(x) = \sqrt{x}$. Se a restrição fosse ao ramo esquerdo, $x \leq 0$, a inversa seria $f^{-1}(x) = -\sqrt{x}$. O sinal da raiz não é detalhe: ele carrega a informação de qual ramo foi escolhido, e trocá-lo é um erro clássico.

Funções racionais mostram o procedimento em terreno menos óbvio. Para $f(x) = \frac{x + 2}{x - 1}$, com $x \neq 1$, trocamos as variáveis: $x = \frac{y + 2}{y - 1}$. Multiplicando, $x(y - 1) = y + 2$, ou seja, $xy - x = y + 2$. Agrupando os termos em $y$, obtemos $y(x - 1) = x + 2$ e, portanto, $f^{-1}(x) = \frac{x + 2}{x - 1}$. A função é a própria inversa, fenômeno que o gráfico confirma pela simetria em relação à reta $y = x$. Note ainda a troca de restrições: a original exclui $x = 1$ do domínio e nunca assume o valor $1$; a inversa exclui $x = 1$ do seu domínio exatamente porque $1$ não está na imagem da original.

Por fim, nem sempre é preciso achar a fórmula inteira. Se a questão pede apenas $f^{-1}(7)$ e informa que $f(2) = 7$, a resposta é $2$, direto da definição, sem álgebra alguma. Reconhecer esse atalho economiza minutos preciosos de prova.

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM costuma cobrar a inversa dentro de um contexto de ida e volta: converter uma grandeza e depois recuperar a original, codificar e decodificar, ou aplicar duas regras em sequência e desfazê-las. A leitura deve caçar qual é a função de ida, qual valor é dado na volta e se a pergunta pede a fórmula da inversa ou apenas um valor dela. Muitas questões se resolvem pela definição, trocando entrada e saída, sem montar a expressão completa.

A primeira pegadinha é confundir $f^{-1}(x)$ com $\frac{1}{f(x)}$, tratando o $-1$ como expoente. A segunda é trocar $x$ e $y$ e parar no meio, apresentando a equação trocada sem isolar o novo $y$. A terceira é desfazer as operações na ordem errada: quem soma antes de dividir, quando devia dividir antes de somar, cai numa alternativa plausível e errada. A quarta é esquecer a troca de domínio e imagem, declarando para a inversa o mesmo domínio da original. A quinta é afirmar que uma função quadrática nos reais, ou uma função constante, tem inversa, ignorando que elas não são injetoras. A sexta é ler o gráfico da inversa como reflexo em relação ao eixo $x$ ou ao eixo $y$, quando o espelho correto é a reta $y = x$. Por fim, desconfie de alternativas que são a própria função original ou a sua recíproca: elas existem para capturar quem não executou a troca de variáveis.

## 5. Exemplo Resolvido Passo a Passo

Um termômetro registra a temperatura em graus Celsius, e um sistema americano precisa do valor em Fahrenheit. A conversão de ida é $F(C) = \frac{9}{5}C + 32$. Obtenha a função inversa, que converte Fahrenheit em Celsius, e use-a para converter $77$ graus Fahrenheit.

Passo um, verificar a bijetividade. A função é afim com coeficiente angular $\frac{9}{5} \neq 0$, logo é estritamente crescente, injetora e sobrejetora nos reais: a inversa existe.

Passo dois, trocar $x$ e $y$ e isolar. Escrevemos $y = \frac{9}{5}x + 32$, trocamos as variáveis e obtemos $x = \frac{9}{5}y + 32$. Subtraindo $32$ dos dois lados, $x - 32 = \frac{9}{5}y$; multiplicando por $\frac{5}{9}$, chegamos a $y = \frac{5}{9}(x - 32)$. Portanto, $F^{-1}(x) = \frac{5}{9}(x - 32)$. Observe a ordem invertida: a ida multiplica por $\frac{9}{5}$ e depois soma $32$; a volta subtrai $32$ e depois multiplica por $\frac{5}{9}$.

Passo três, aplicar e conferir. Para $77$ graus Fahrenheit, $F^{-1}(77) = \frac{5}{9}(77 - 32) = \frac{5}{9} \cdot 45 = 25$ graus Celsius. Conferindo pela ida: $F(25) = \frac{9}{5} \cdot 25 + 32 = 45 + 32 = 77$, exatamente o valor de partida. A composição devolveu o valor original, como deve acontecer entre uma função e a sua inversa. No gráfico, as duas retas seriam simétricas em relação à reta $y = x$, e o ponto $(25, 77)$ da ida corresponderia ao ponto $(77, 25)$ da volta.

## Pontos-chave

- Só função bijetora, injetora e sobrejetora ao mesmo tempo, admite inversa.
- $f^{-1}(y) = x$ se, e somente se, $f(x) = y$; o $-1$ não é expoente nem recíproco.
- Para calcular a inversa: troque $x$ e $y$ e isole o novo $y$, desfazendo as operações na ordem contrária.
- Domínio da inversa é a imagem da original; imagem da inversa é o domínio da original.
- Os gráficos de $f$ e $f^{-1}$ são simétricos em relação à reta $y = x$; o ponto $(a, b)$ vira $(b, a)$.
- Restringir o domínio pode tornar bijetora uma função que não era, como $x^2$ com $x \geq 0$, cuja inversa é $\sqrt{x}$.
- Confira compondo: $f(f^{-1}(x)) = x$ e $f^{-1}(f(x)) = x$.

## Fontes

- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson et al. Fundamentos de Matemática Elementar: Conjuntos e Funções. São Paulo: Atual.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
