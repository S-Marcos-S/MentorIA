# 31.1 - Inequações: Fundamentos

## 1. Intuição e Cenário Real

Uma inequação aparece sempre que a pergunta não pede um valor único, mas uma faixa de valores aceitáveis: quanto posso gastar sem passar do orçamento, a partir de que consumo um plano fica mais vantajoso, em que intervalo de tempo um objeto permanece acima de certa altura. Nos tópicos anteriores, o primeiro grau e o segundo grau foram estudados em sequência, cada um com sua ferramenta própria. Esta aula faz a **revisão integrada** dos dois: o objetivo não é repetir definições, e sim montar uma **estratégia de resolução** única, capaz de olhar para qualquer inequação e decidir, em poucos segundos, qual caminho seguir.

A ideia que costura tudo é simples: resolver uma inequação é encontrar todos os valores da incógnita que tornam a desigualdade verdadeira, e essa resposta quase sempre é um **intervalo** da reta real, ou uma união de intervalos. O que muda entre o primeiro e o segundo grau é apenas o formato dessa resposta. No primeiro grau, há uma única fronteira e a solução é uma semirreta: tudo de um lado dela. No segundo grau, pode haver duas fronteiras, e a solução pode ser o trecho entre elas ou os dois trechos fora delas. Quem enxerga essa diferença de formato antes de calcular já eliminou metade das alternativas erradas.

Guarde o roteiro que esta aula vai treinar: primeiro, normalize a inequação, deixando um lado igual a zero; depois, identifique o grau e encontre as fronteiras; em seguida, decida qual região da reta interessa; por fim, cuide dos extremos e escreva a resposta como intervalo, conferindo com um valor de teste. Esse roteiro vale para os dois graus e transforma exercícios aparentemente diferentes no mesmo procedimento.

## 2. Fundamentos Básicos

No **primeiro grau**, a forma normal é $ax+b>0$, $ax+b<0$, $ax+b\geq 0$ ou $ax+b\leq 0$, com $a\neq 0$. A estratégia é isolar a incógnita como numa equação, lembrando a única regra especial: multiplicar ou dividir os dois membros por número negativo inverte o sentido da desigualdade. Assim, $-4x+8\geq 0$ leva a $-4x\geq -8$ e, dividindo por $-4$ com inversão, a $x\leq 2$. Equivalentemente, pelo **estudo do sinal** da função afim, a raiz $x=2$ separa a reta em duas regiões: como o coeficiente é negativo, a função é positiva antes da raiz e negativa depois. As duas leituras, algébrica e gráfica, devem concordar; se discordarem, houve erro de sinal.

No **segundo grau**, a forma normal é $ax^2+bx+c>0$ e suas variantes, com $a\neq 0$, e isolar a incógnita não funciona. A estratégia muda: tratamos a expressão como a função quadrática $f(x)=ax^2+bx+c$, encontramos suas raízes e lemos o sinal da parábola. Com duas raízes distintas $r_1<r_2$, a regra é direta: se $a>0$, a parábola abre para cima, a expressão é negativa entre as raízes e positiva fora delas; se $a<0$, abre para baixo, e os sinais se trocam, positiva entre as raízes e negativa fora. Por exemplo, $x^2-5x+6<0$ tem raízes $2$ e $3$ e coeficiente positivo, logo é negativa entre elas: a solução é $2<x<3$. Já $-x^2+5x-6<0$, com as mesmas raízes e coeficiente negativo, é negativa fora delas: $x<2$ ou $x>3$.

O discriminante $\Delta=b^2-4ac$ decide quantas fronteiras existem. Se $\Delta>0$, há duas raízes distintas e vale a leitura entre e fora. Se $\Delta=0$, há raiz dupla: a parábola toca o eixo em um único ponto e mantém o sinal de $a$ dos dois lados, de modo que a solução pode ser todos os reais, todos exceto a raiz, apenas a raiz ou o conjunto vazio, conforme o sinal pedido. Se $\Delta<0$, não há raiz real e a expressão nunca muda de sinal: ela tem em toda a reta o sinal de $a$, e a solução é todos os reais ou o vazio. Reconhecer esses casos evita procurar raízes que não existem.

## 3. Aprofundamento Técnico e Mecanismos

A leitura dos **intervalos** é a linguagem final de qualquer resolução, e merece treino próprio. Colchete voltado para dentro, ou bolinha cheia, inclui o extremo, o que corresponde aos sinais $\geq$ e $\leq$; colchete voltado para fora, parêntese ou bolinha aberta exclui o extremo, correspondendo a $>$ e $<$. O infinito nunca é incluído. Assim, $x\leq 2$ se escreve $]-\infty,2]$, $2<x<3$ se escreve $]2,3[$, e a solução $x<2$ ou $x>3$ se escreve $]-\infty,2[\ \cup\ ]3,+\infty[$. Repare no papel das palavras: o **ou** indica união de regiões separadas, típica do segundo grau com solução fora das raízes; o **e** indica interseção, quando duas condições precisam valer ao mesmo tempo, como em inequações simultâneas ou em restrições do contexto, por exemplo tempo não negativo.

![Estratégia de resolução de inequações do primeiro e do segundo grau, com leitura de intervalos na reta real](images/inequacoes-estrategia.webp)

As relações centrais desta revisão, já com a convenção de sinais adotada no texto, são:

$$ax+b\gtrless 0 \implies \text{uma fronteira, solução em semirreta}$$

$$ax^2+bx+c\gtrless 0,\quad \Delta=b^2-4ac,\quad r_1<r_2 \implies \text{entre as raízes ou fora delas}$$

$$a>0:\ f<0 \text{ entre as raízes e } f>0 \text{ fora};\qquad a<0:\ f>0 \text{ entre e } f<0 \text{ fora}$$

$$]a,b[=\{x\in\mathbb{R}\mid a<x<b\},\quad [a,b]=\{x\in\mathbb{R}\mid a\leq x\leq b\},\quad x<r_1 \text{ ou } x>r_2 \iff ]-\infty,r_1[\ \cup\ ]r_2,+\infty[$$

O passo que mais protege contra erro é a **conferência por valor de teste**. Depois de obter o intervalo, escolha um número fácil dentro dele e substitua na inequação original: a desigualdade precisa ser verdadeira. Escolha outro fora: precisa ser falsa. No exemplo $x^2-5x+6<0$, o valor $2{,}5$ está dentro de $]2,3[$ e dá $6{,}25-12{,}5+6=-0{,}25<0$, correto; o valor $0$ está fora e dá $6<0$, falso, como esperado. Esse teste detecta de uma vez a inversão de sinal esquecida no primeiro grau e a troca entre dentro e fora no segundo. Some a ele a conferência dos extremos: substitua cada fronteira e veja se a igualdade é aceita pelo sinal original.

Também faz parte da estratégia decidir a ordem das operações. Antes de qualquer conta, passe todos os termos para um lado só, comparando com zero, porque o estudo do sinal lê o sinal da expressão inteira. Em $x^2>3x-2$, por exemplo, o correto é escrever $x^2-3x+2>0$, com raízes $1$ e $2$, e concluir $x<1$ ou $x>2$. Tentar tirar raiz quadrada dos dois lados, ou cancelar o $x$ dividindo sem saber seu sinal, são atalhos que destroem soluções. Dividir por uma expressão de sinal desconhecido é proibido sem separar casos; normalizar e estudar o sinal é sempre seguro.

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM, inequações raramente aparecem nuas: elas vestem contextos de custo, lucro, altura de um projétil, área mínima ou faixa de temperatura. A estratégia de leitura é traduzir as expressões do enunciado antes de montar a conta. No máximo, até e não ultrapassa indicam menor ou igual; no mínimo, pelo menos e a partir de indicam maior ou igual; mais que e acima de indicam maior, sem incluir a fronteira; entre, com dois limites, costuma gerar intervalo limitado ou inequação simultânea. Depois de resolver, volte ao contexto: a pergunta pode pedir o menor inteiro da solução, o tempo em que algo permanece acima de um nível, ou apenas os valores fisicamente possíveis, intersectando o intervalo matemático com restrições como $x\geq 0$.

Uma pegadinha frequente afirma que, numa inequação do segundo grau com coeficiente positivo, a solução de $f(x)>0$ fica entre as raízes. Isso está errado: com $a>0$ a parábola abre para cima e é positiva fora das raízes; entre elas ela é negativa. O sinal de $a$ e o sinal pedido decidem juntos, e decorar apenas um dos dois gera a troca clássica entre dentro e fora.

Outra pegadinha frequente afirma que, ao dividir os dois membros por um número negativo, ou ao multiplicar a inequação por $-1$ para trocar o sinal de $a$, o sentido da desigualdade permanece. Isso está errado: multiplicar por negativo inverte o sentido, de modo que $-x^2+5x-6<0$ equivale a $x^2-5x+6>0$, com solução fora das raízes, e não entre elas.

Uma terceira pegadinha trata os extremos como detalhe decorativo, trocando bolinha cheia por aberta ou incluindo o infinito no intervalo. Isso está errado: sinais estritos excluem as fronteiras, sinais com igual as incluem, e o infinito nunca pertence à solução. Em questões que pedem o maior ou o menor inteiro do conjunto, é exatamente esse detalhe que decide a alternativa.

## 5. Exemplo Resolvido Passo a Passo

Um objeto é lançado e sua altura, em metros, após $t$ segundos é dada por $h(t)=-t^2+6t$. Durante quanto tempo ele permanece acima de $5$ metros? Passo um: traduzimos a pergunta. Queremos $h(t)>5$, ou seja, $-t^2+6t>5$. Normalizando, passamos tudo para um lado: $-t^2+6t-5>0$. É uma inequação do segundo grau, portanto a estratégia é raízes mais leitura do sinal da parábola, e não isolamento da incógnita.

Passo dois: encontramos as fronteiras resolvendo $-t^2+6t-5=0$, equivalente a $t^2-6t+5=0$, cujas raízes são $t=1$ e $t=5$. Como o coeficiente de $t^2$ na forma original é negativo, a parábola abre para baixo: a expressão é positiva entre as raízes e negativa fora delas. Como o sinal pedido é maior que zero, interessa a região de dentro: $1<t<5$.

Passo três: cuidamos dos extremos e conferimos. O sinal é estrito, porque acima de $5$ metros exclui exatamente $5$ metros; nos instantes $t=1$ e $t=5$ a altura é $5$, e eles ficam fora, com bolinhas abertas. O valor de teste $t=3$, dentro do intervalo, dá $h(3)=-9+18=9>5$, correto; o valor $t=0$, fora, dá $h(0)=0$, que não supera $5$. Resposta: o objeto fica acima de $5$ metros entre $1$ e $5$ segundos, durante $4$ segundos, com solução $]1,5[$.

Síntese para revisão ativa: normalize comparando com zero, identifique o grau, ache as fronteiras e leia a região pelo sinal. Primeiro grau dá semirreta e exige inverter ao dividir por negativo; segundo grau dá entre ou fora das raízes conforme o sinal de $a$. Extremo entra só se o sinal tiver igual, e toda resposta termina com um valor de teste. Explique esse roteiro em voz alta com um exemplo de cada grau; onde a explicação travar, é ali que a próxima questão vai explorar a lacuna.

## Pontos-chave

- Estratégia única: normalizar com zero, identificar o grau, achar as fronteiras, ler a região do sinal, cuidar dos extremos e testar um valor.
- Primeiro grau: uma fronteira e solução em semirreta; dividir por número negativo inverte o sentido da desigualdade.
- Segundo grau: com $a>0$, negativo entre as raízes e positivo fora; com $a<0$, positivo entre e negativo fora.
- O discriminante decide as fronteiras: duas raízes, raiz dupla ou nenhuma, com soluções que podem ser todos os reais ou o conjunto vazio.
- Ou indica união de intervalos; e indica interseção; extremo só entra quando o sinal inclui o igual, e o infinito nunca entra.

## Fontes

- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson; MURAKAMI, Carlos. Fundamentos de Matemática Elementar, volume 1: Conjuntos e Funções. São Paulo: Atual.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
