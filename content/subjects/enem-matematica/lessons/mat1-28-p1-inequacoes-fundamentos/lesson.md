# 28.1 - Inequações do Primeiro e Segundo Grau: Fundamentos

## 1. Intuição e Cenário Real

Nem toda pergunta da matemática pede um valor exato. Muitas vezes queremos saber a partir de que ponto algo passa a valer a pena, até onde um orçamento alcança ou em que faixa uma medida continua segura. Um plano de celular é mais barato que outro a partir de certa quantidade de dados. Um elevador suporta no máximo determinada massa. Uma receita precisa de pelo menos certa temperatura para funcionar. Nessas situações, a resposta não é um número isolado, e sim um conjunto de valores possíveis: todos os números maiores que um limite, menores que outro, ou compreendidos entre dois extremos. É exatamente esse tipo de pergunta que a **inequação** responde.

Nesta primeira parte do tópico, o foco é a **inequação do primeiro grau**, o estudo do sinal de uma expressão afim e a linguagem dos **intervalos** na **reta real**. Esses três assuntos formam a base de tudo o que virá depois: na parte seguinte, o mesmo raciocínio será aplicado às inequações do segundo grau, em que a parábola decide onde a expressão é positiva ou negativa; mais adiante, produtos, quocientes e sistemas de inequações vão combinar vários intervalos ao mesmo tempo. Quem domina a base desta aula reconhece o mecanismo em qualquer contexto, porque o cenário muda, mas a estrutura continua a mesma: encontrar a fronteira, decidir o sentido da desigualdade e escrever a resposta como intervalo.

Guarde desde já a frase central da aula: resolver uma inequação é encontrar todos os valores da incógnita que tornam a desigualdade verdadeira. Diferente da equação do primeiro grau, que em geral tem uma única solução, a inequação do primeiro grau tem infinitas soluções, organizadas em um intervalo da reta real. Por isso, a resposta final quase nunca é um número solto: ela vem acompanhada de um sinal de maior, menor, maior ou igual, menor ou igual, ou da notação de intervalo correspondente.

## 2. Fundamentos Básicos

Uma **inequação do primeiro grau** é uma desigualdade em que a incógnita aparece com expoente um. Suas formas mais simples são $ax+b>0$, $ax+b<0$, $ax+b\geq 0$ e $ax+b\leq 0$, com $a$ e $b$ reais e $a\neq 0$. Os símbolos têm leitura precisa: $>$ significa maior que, $<$ significa menor que, $\geq$ significa maior ou igual a, e $\leq$ significa menor ou igual a. A presença ou ausência do sinal de igual decide se a fronteira pertence ou não ao conjunto solução, detalhe pequeno na escrita e enorme no significado. Dizer $x>5$ exclui o próprio cinco; dizer $x\geq 5$ inclui o cinco e todos os valores acima dele.

O procedimento de resolução lembra o da equação: somamos ou subtraímos o mesmo valor nos dois membros, reunimos os termos com incógnita de um lado e os números do outro, e por fim dividimos pelo coeficiente da incógnita. Somar, subtrair, multiplicar ou dividir por número positivo não altera o sentido da desigualdade. A única operação que exige cuidado especial é multiplicar ou dividir os dois membros por um **número negativo**: nesse caso, o sentido da desigualdade se inverte. Assim, de $-2x<8$, dividindo os dois membros por $-2$, obtemos $x>-4$, e não $x<-4$. A intuição é simples com números conhecidos: sabemos que $2<4$; multiplicando por $-1$, obtemos $-2$ e $-4$, e na reta real o $-2$ está à direita do $-4$, ou seja, $-2>-4$. A ordem se espelhou, e o símbolo precisa acompanhar esse espelhamento.

O **estudo do sinal** de uma função afim organiza essa mesma informação de outro modo. Para $f(x)=ax+b$, a raiz $x_0=-\dfrac{b}{a}$ é o ponto em que a função vale zero e o gráfico cruza o eixo horizontal. De um lado da raiz a função é positiva; do outro, negativa. Se $a>0$, a função é crescente: negativa antes da raiz e positiva depois dela. Se $a<0$, a função é decrescente: positiva antes da raiz e negativa depois. Por exemplo, em $f(x)=2x-6$, a raiz é $x=3$; para valores menores que três, o resultado é negativo, e para valores maiores que três, positivo. Resolver $2x-6>0$ é, portanto, perguntar onde a função é positiva, e a resposta é $x>3$. Álgebra, gráfico e sinal contam a mesma história em três linguagens.

## 3. Aprofundamento Técnico e Mecanismos

A resposta de uma inequação se escreve naturalmente como um **intervalo** de números reais. Um intervalo é um trecho contínuo da reta real, determinado por seus extremos e pela informação de se cada extremo pertence ou não ao conjunto. Na notação mais usada no Brasil, colchete voltado para dentro indica extremo incluído, e colchete voltado para fora, ou parêntese, indica extremo excluído. Assim, $[2,5]$ reúne os valores com $2\leq x\leq 5$; $]2,5[$, também escrito $(2,5)$, reúne os valores com $2<x<5$; e $[2,5[$, ou $[2,5)$, reúne os valores com $2\leq x<5$. Intervalos ilimitados usam o símbolo de infinito: $x>3$ corresponde a $]3,+\infty[$, e $x\leq -1$ corresponde a $]-\infty,-1]$. O infinito nunca é incluído, porque não é um número real: o colchete ao lado dele é sempre voltado para fora.

Na **reta real**, a representação gráfica usa duas convenções que precisam virar reflexo. A **bolinha cheia** indica extremo incluído, correspondente aos sinais $\geq$ e $\leq$. A **bolinha aberta**, ou vazia, indica extremo excluído, correspondente aos sinais $>$ e $<$. Depois de marcar a bolinha, pintamos o lado da reta que satisfaz a desigualdade: para a direita quando os valores são maiores que a fronteira, para a esquerda quando são menores. Essa figura não é enfeite: ela é a ferramenta que, nas próximas partes, permitirá intersectar soluções de várias inequações ao mesmo tempo, empilhando retas e observando onde as regiões pintadas se sobrepõem.

![Diagrama de inequações, intervalos e estudo do sinal na reta real](images/inequacoes-reta-real.webp)

As relações centrais desta aula, já com a convenção de sinais adotada no texto, são:

$$ax+b>0,\quad ax+b<0,\quad ax+b\geq 0,\quad ax+b\leq 0,\quad a\neq 0$$

$$-2x<8 \implies x>-4$$

$$f(x)=ax+b,\quad x_0=-\frac{b}{a},\quad f(x)>0 \text{ de um lado da raiz e } f(x)<0 \text{ do outro}$$

$$[a,b]=\{x\in\mathbb{R}\mid a\leq x\leq b\},\quad ]a,b[=\{x\in\mathbb{R}\mid a<x<b\}$$

Antes de encerrar qualquer resolução, faça duas conferências rápidas. Primeiro, teste um valor fácil dentro do intervalo encontrado e confirme que ele satisfaz a inequação original; depois, teste um valor fora do intervalo e confirme que ele não satisfaz. Esse teste de dez segundos detecta o erro mais comum do tema, que é esquecer de inverter o sinal ao dividir por número negativo. Segundo, verifique a fronteira: se o sinal original incluía o igual, o extremo pertence à solução e a bolinha é cheia; se não incluía, o extremo fica de fora e a bolinha é aberta.

Vale ainda distinguir inequação de equação com um exemplo mínimo. A equação $3x+5=8$ tem solução única $x=1$. Já a inequação $3x+5>8$ leva a $3x>3$, ou seja, $x>1$: qualquer valor maior que um, como $1{,}1$, $2$ ou $100$, torna a desigualdade verdadeira. A fronteira é a mesma da equação correspondente, mas a solução é toda a região de um lado dela. Essa é a ponte conceitual da aula: primeiro encontramos onde a igualdade aconteceria, depois decidimos qual lado da fronteira interessa.

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM costuma cobrar inequações dentro de contextos: comparar dois planos de cobrança e descobrir a partir de qual consumo um deles fica mais barato, determinar quantos itens cabem em um orçamento, ou encontrar a faixa de valores em que uma grandeza atende a uma exigência mínima ou máxima. A estratégia é traduzir o texto para uma desigualdade, prestando atenção às expressões que indicam o sentido: no máximo e até indicam menor ou igual; no mínimo e pelo menos indicam maior ou igual; mais que e acima de indicam maior, sem incluir a fronteira; menos que e abaixo de indicam menor, também sem incluir. Depois de resolver, interprete o intervalo de volta no contexto, porque a pergunta pode pedir, por exemplo, o menor número inteiro que satisfaz a condição, e não apenas o intervalo.

Uma pegadinha frequente afirma que, ao dividir os dois membros por um número negativo, o sinal da desigualdade permanece o mesmo. Isso está errado: multiplicar ou dividir por número negativo inverte o sentido, transformando maior em menor e maior ou igual em menor ou igual.

Outra pegadinha frequente afirma que a solução de uma inequação do primeiro grau é um único número, como acontece na equação. Isso está errado: a solução é um intervalo com infinitos valores, e o número que aparece na resposta é apenas a fronteira desse intervalo.

Uma terceira pegadinha troca bolinha cheia por bolinha aberta, incluindo na solução um extremo que o sinal estrito exclui. Isso está errado: sinais $>$ e $<$ excluem a fronteira, enquanto $\geq$ e $\leq$ a incluem, e essa diferença decide questões que pedem o maior ou o menor inteiro do conjunto solução.

## 5. Exemplo Resolvido Passo a Passo

Um serviço cobra uma taxa fixa de $30$ reais mais $4$ reais por hora de uso, e um cliente dispõe de no máximo $90$ reais. Quantas horas, no máximo, ele pode contratar? Passo um: chamando de $x$ o número de horas, o custo é $30+4x$, e a condição de não passar do orçamento se escreve $30+4x\leq 90$. O sinal é menor ou igual porque gastar exatamente $90$ reais é permitido.

Passo dois: subtraindo $30$ dos dois membros, obtemos $4x\leq 60$. Dividindo por $4$, número positivo, o sentido se mantém: $x\leq 15$. Como horas de uso não são negativas, a solução no contexto é o intervalo $[0,15]$.

Passo três: conferimos a fronteira e um valor vizinho. Com $x=15$, o custo é $30+60=90$ reais, dentro do orçamento, e por isso o extremo pertence à solução, com bolinha cheia. Com $x=16$, o custo seria $94$ reais, acima do limite, confirmando que valores maiores que quinze ficam fora. Resposta: no máximo $15$ horas.

Síntese para revisão ativa: inequação pede intervalo, não número isolado. Dividir por negativo inverte o sinal. A raiz da função afim separa onde ela é positiva de onde é negativa. Bolinha cheia inclui a fronteira; bolinha aberta exclui. Releia essa síntese tentando explicar cada frase em voz alta, com um exemplo próprio; onde a explicação travar, volte ao conceito correspondente, porque é ali que a questão vai explorar a lacuna.

## Pontos-chave

- Inequação do primeiro grau tem infinitas soluções, organizadas em um intervalo da reta real.
- Multiplicar ou dividir os dois membros por número negativo inverte o sentido da desigualdade.
- A raiz da função afim separa a região em que ela é positiva da região em que é negativa.
- Colchete para dentro e bolinha cheia incluem o extremo; colchete para fora, parêntese e bolinha aberta excluem.
- No máximo e pelo menos incluem a fronteira; mais que e menos que excluem.

## Fontes

- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson; MURAKAMI, Carlos. Fundamentos de Matemática Elementar, volume 1: Conjuntos e Funções. São Paulo: Atual.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
