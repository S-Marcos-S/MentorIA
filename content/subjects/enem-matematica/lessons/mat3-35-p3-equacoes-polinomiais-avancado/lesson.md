# 35.3 - Equações Polinomiais (Avançado)

## 1. Intuição e Cenário Real

Os problemas avançados raramente pedem apenas as raízes: pedem o parâmetro para que uma raiz seja dupla, a equação cujas raízes são os inversos das originais, a soma dos cubos das raízes ou os intervalos em que um lucro polinomial é positivo. Todas essas perguntas se respondem com a estrutura das raízes, sem necessariamente calculá-las.

![Estudo de sinal de função polinomial entre raízes](images/equacoes-polinomiais-avancado.svg)

As ferramentas são as que construímos: decomposição, Girard, multiplicidade, redução de grau e estudo de sinal. O salto de nível está em combiná-las: impor uma condição sobre as raízes traduz-se numa equação sobre os coeficientes, e transformar raízes traduz-se em transformar coeficientes de forma controlada.

Fechamos o módulo com esses problemas de estrutura, que são os que vestibulares exigentes e questões finais de prova costumam cobrar, sempre com distratores nascidos de sinais e multiplicidades.


## 2. Fundamentos Básicos

Parâmetro com raiz dada se resolve substituindo: se $2$ é raiz de $x^3+kx^2-5x+6=0$, então $8+4k-10+6=0$ e $k=-1$. Parâmetro com raiz dupla exige duas condições: $P(r)=0$ e $r$ também raiz do quociente após a primeira divisão, ou, equivalentemente, o discriminante nulo no caso quadrático. Contar condições e incógnitas evita montar sistema insuficiente.

Transformar raízes usa Girard nos dois sentidos. Se $r_1$ e $r_2$ são raízes de $x^2-5x+6=0$, a equação de raízes $r_1+1$ e $r_2+1$ tem soma $7$ e produto $(r_1+1)(r_2+1)=r_1r_2+(r_1+r_2)+1=12$, logo é $x^2-7x+12=0$. Para os inversos das raízes, soma e produto se invertem de forma simples: a equação dos inversos de $ax^2+bx+c=0$ é $cx^2+bx+a=0$, coeficientes espelhados.

A soma de potências das raízes se obtém por recorrência: cada raiz satisfaz a própria equação, e somando as igualdades para todas as raízes aparecem as somas de potências em cadeia. Para $x^2-5x+6=0$, $r_1^2+r_2^2=13$ por Girard, e multiplicando a equação por $r$ e somando, $r_1^3+r_2^3=5\cdot13-6\cdot5=35$, conferindo com $8+27$.

O estudo de sinal de uma função polinomial fatorada segue a regra da multiplicidade: o sinal é constante entre raízes reais consecutivas e só troca nas de multiplicidade ímpar. Para resolver $P(x)>0$, marcam-se as raízes reais no eixo, determina-se o sinal num intervalo, por exemplo pelo coeficiente dominante à direita, e alterna-se conforme as multiplicidades.

Um aprofundamento final é a condição para raízes em progressão geométrica: se as raízes de uma cúbica estão em PG, a raiz do meio ao cubo é o produto das três, dado por Girard, o que a determina diretamente. Substituindo esse valor na equação, obtém-se a condição sobre os parâmetros, no mesmo espírito do problema da PA, com a média geométrica no lugar da aritmética.


[[interactive:int-1]]

## 3. Aprofundamento Técnico e Mecanismos

A existência de raiz real num intervalo se garante por troca de sinal: se $P$ é contínua, e polinômios são, e $P(a)$ e $P(b)$ têm sinais opostos, há raiz entre $a$ e $b$. Isso localiza raízes irracionais sem calculá-las e prova, por exemplo, que $x^3+x-1=0$ tem raiz entre $0$ e $1$, pois $P(0)=-1$ e $P(1)=1$. Refinar o intervalo por bisseção aproxima a raiz quanto se queira.

Equações com raízes em progressão aritmética ou geométrica combinam Girard com a estrutura da progressão. Se as raízes de uma cúbica estão em PA, a raiz do meio é a média das três, ou seja, um terço da soma dada por Girard; substituindo esse valor na equação, obtém-se a condição sobre os coeficientes ou o parâmetro. É um problema clássico de vestibular com solução curta para quem enxerga a média.

Também aparecem condições sobre sinais e tamanhos das raízes traduzidas por Girard e discriminante: raízes reais e positivas numa quadrática exigem discriminante não negativo, soma positiva e produto positivo. Cada condição geométrica vira uma desigualdade algébrica, e o conjunto das três delimita o parâmetro. Esquecer o discriminante é o erro mais frequente nesse tipo de problema.

Por fim, a derivada formal, quando conhecida, detecta multiplicidade: raiz múltipla de $P$ também é raiz de $P'$. Mesmo sem cálculo, a ideia algébrica é a das divisões sucessivas: multiplicidade é repetição de fator. As duas linguagens descrevem o mesmo fato e se reforçam na leitura do gráfico, onde raiz dupla é ponto de tangência com o eixo.

Também aparecem problemas de raízes com soma de quadrados ou de cubos prescrita, resolvidos escrevendo essas somas em função de soma e produto elementares. A técnica é sempre a mesma: expressar a quantidade pedida pelas somas elementares de Girard, sem nunca calcular as raízes, e resolver a equação resultante no parâmetro.

Nas inequações, o cuidado final é com os extremos dos intervalos: raiz de multiplicidade qualquer anula $P$, portanto entra na solução de $P(x)\ge0$ e $P(x)\le0$, mas não na de desigualdades estritas. Representar a resposta em intervalos com colchetes corretos é parte da questão, não detalhe de notação.

Um problema avançado típico pede o intervalo de um parâmetro para que todas as raízes sejam reais e de mesmo sinal, combinando discriminante, soma e produto. Cada condição vira uma desigualdade, e a interseção dos intervalos é a resposta. Organizar as condições numa lista antes de resolver evita esquecer justamente a que delimita o intervalo final.


[[interactive:int-2]]

## 4. Como o ENEM Cobra e Pegadinhas

Nas questões avançadas, o enunciado costuma esconder a estrutura: lucro positivo vira inequação polinomial, raiz dupla vira tangência ou discriminante zero, raízes transformadas viram soma e produto novos. A tradução para a linguagem das raízes é o passo decisivo, antes de qualquer conta.

As pegadinhas: trocar o sinal ao montar a equação das raízes transformadas, lembrando que soma $S$ e produto $P$ geram $x^2-Sx+P=0$; esquecer a condição do discriminante ao exigir raízes reais; tratar raiz de multiplicidade par como troca de sinal na inequação; e impor uma só condição para raiz dupla quando o problema tem parâmetro e raiz desconhecidos.

Outra armadilha é concluir unicidade de raiz a partir de uma troca de sinal: o teorema garante existência, não unicidade, e pode haver três raízes no intervalo. Contar raízes exige análise adicional, como multiplicidades, grau e comportamento do gráfico.

Como síntese do bloco, polinômios e equações formam um sistema: coeficientes guardam somas elementares das raízes, fatoração expõe raízes e multiplicidades, divisão reduz graus, e o gráfico traduz tudo em sinal e cruzamentos. Dominar as traduções entre essas quatro linguagens é o objetivo real do estudo, muito além de resolver uma equação isolada.

Também aparecem questões de soma de inversos das raízes, que se escreve como produto dois a dois dividido pelo produto total, tudo por Girard, sem calcular raiz alguma. Reconhecer essas frações simétricas e reescrevê-las pelas somas elementares é a técnica geral por trás de quase todos os problemas avançados de raízes.


## 5. Exemplo Resolvido Passo a Passo

Determine $k$ para que $P(x)=x^3-7x^2+16x+k$ tenha raiz dupla $2$ e fatore $P$ nesse caso. Passo um: raiz dupla $2$ significa $P(2)=0$ e resto zero também ao dividir o quociente por $x-2$. De $P(2)=8-28+32+k=12+k=0$, obtemos $k=-12$. Passo dois: com $k=-12$, Briot-Ruffini com $a=2$ sobre $1,-7,16,-12$ gera quociente $x^2-5x+6$; dividindo de novo por $x-2$, o resto é $4-10+6=0$, confirmando a multiplicidade dois.

Passo três: o segundo quociente é $x-3$, logo $P(x)=(x-2)^2(x-3)$ e as raízes são $2$, dupla, e $3$. Conferindo por Girard: a soma é $2+2+3=7=-b/a$ e o produto é $12=-k$, como devia ser. O gráfico toca o eixo em $x=2$ e cruza em $x=3$, e o sinal de $P$ só troca em $x=3$.

Como síntese final do módulo, o estudo de polinômios termina onde a análise começa: sinal, intervalos, existência de raízes e comportamento nas extremidades são as perguntas que o cálculo responderá com derivadas. A base algébrica construída aqui, fatoração, multiplicidade e relações entre raízes e coeficientes, é exatamente o que tornará essas respostas naturais quando as ferramentas analíticas chegarem ao repertório do estudante.

Encerrar o módulo com essa visão de conjunto transforma técnicas isoladas em repertório: diante de um problema novo, o estudante reconhece qual linguagem, coeficientes, fatores ou gráfico, resolve mais rápido.


[[interactive:int-3]]

## Pontos-chave

- Raiz dada determina parâmetro por substituição; raiz dupla impõe duas condições.
- Transformar raízes é transformar soma e produto por Girard e remontar $x^2-Sx+P=0$.
- Soma de potências das raízes sai por recorrência, sem calcular as raízes.
- Sinal da função polinomial só troca nas raízes reais de multiplicidade ímpar.
- Troca de sinal de $P$ num intervalo garante raiz real dentro dele, sem garantir unicidade.

## Fontes

- IEZZI, Gelson et al. Fundamentos de Matemática Elementar. São Paulo: Atual.
- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
