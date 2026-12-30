# 28.2 - Binômio de Newton (Aprofundamento)

## 1. Intuição e Cenário Real

Desenvolver $(2x+3)^4$ por completo é possível, mas muitas questões não pedem o polinômio inteiro: pedem apenas a soma dos coeficientes, ou o valor de uma expressão que esconde essa soma. Existe um atalho elegante. Se $P(x) = (2x+3)^4 = c_4x^4 + c_3x^3 + c_2x^2 + c_1x + c_0$, então $P(1) = c_4 + c_3 + c_2 + c_1 + c_0$, porque todas as potências de um valem um. Logo, a soma dos coeficientes é $(2+3)^4 = 625$, sem desenvolver nada.

Esse gesto, substituir a variável por um valor estratégico, transforma identidades do binômio em ferramentas de cálculo. Nesta parte, aprofundamos os desenvolvimentos com coeficientes internos nos dois termos, a soma dos coeficientes, a soma alternada e as identidades que ligam linhas vizinhas do triângulo de Pascal.

![Diagrama da soma dos coeficientes por substituição de x igual a um e da soma alternada com x igual a menos um](images/binomio-newton-aprofundamento.svg)

## 2. Fundamentos Básicos

Quando os dois termos têm coeficientes, como em $(2x+3y)^4$, cada termo do desenvolvimento carrega três fatores: o coeficiente binomial, a potência do primeiro coeficiente e a potência do segundo. O termo geral é $\binom{4}{p}(2x)^{4-p}(3y)^p$. Calculando: $p=0$ dá $16x^4$; $p=1$ dá $4 \cdot 8x^3 \cdot 3y = 96x^3y$; $p=2$ dá $6 \cdot 4x^2 \cdot 9y^2 = 216x^2y^2$; $p=3$ dá $4 \cdot 2x \cdot 27y^3 = 216xy^3$; $p=4$ dá $81y^4$. Portanto, $(2x+3y)^4 = 16x^4 + 96x^3y + 216x^2y^2 + 216xy^3 + 81y^4$.

Repare que os coeficientes finais, $16, 96, 216, 216, 81$, não são simétricos, embora os binomiais $1, 4, 6, 4, 1$ sejam. A simetria se perde porque as potências de $2$ e de $3$ pesam diferente em cada posição. Quem espera simetria no resultado final comete um erro de leitura: a simetria é dos coeficientes binomiais, não necessariamente dos coeficientes do polinômio.

A **soma dos coeficientes** de um polinômio $P(x)$ é $P(1)$. Para $P(x) = (ax+b)^n$, ela vale $(a+b)^n$. Para $P(x) = (ax-b)^n$, vale $(a-b)^n$, que pode ser zero, um ou até negativo conforme os valores. Já a **soma alternada**, $c_0 - c_1 + c_2 - c_3 + \cdots$, corresponde a avaliar em $x=-1$ com o cuidado da ordem dos termos, e aparece naturalmente em $(1-1)^n = 0$.

## 3. Aprofundamento Técnico e Mecanismos

As identidades clássicas nascem de substituições na fórmula $(1+x)^n = \sum_{p=0}^{n} \binom{n}{p}x^p$. Com $x=1$, obtemos $\sum \binom{n}{p} = 2^n$: a soma de uma linha do triângulo de Pascal dobra a cada linha. Com $x=-1$ e $n \ge 1$, obtemos $\sum (-1)^p \binom{n}{p} = 0$: a soma alternada dos binomiais é zero, o que significa que a soma dos binomiais de índice par é igual à soma dos de índice ímpar, e cada uma vale $2^{n-1}$. Para $n=5$: pares $1+10+5=16$ e ímpares $5+10+1=16$.

Combinando as duas, resolvemos sistemas sobre somas parciais. Se uma questão informa a soma dos coeficientes e pede a soma dos coeficientes de expoente par, por exemplo, usamos $P(1)$ e $P(-1)$: somando as duas avaliações, os termos ímpares se cancelam e restam o dobro dos pares. Esse é um truque recorrente em vestibulares e vale também para qualquer polinômio, não só binômios.

Outra relação importante liga linhas vizinhas: a relação de Stifel, $\binom{n}{p} = \binom{n-1}{p-1} + \binom{n-1}{p}$, que constrói o triângulo. Dela decorre que somar uma coluna do triângulo até certa linha dá o elemento abaixo e à direita, a chamada soma de coluna ou identidade do taco de hóquei: $\sum_{k=m}^{n} \binom{k}{m} = \binom{n+1}{m+1}$. Por exemplo, $\binom{2}{2}+\binom{3}{2}+\binom{4}{2}+\binom{5}{2} = 1+3+6+10 = 20 = \binom{6}{3}$.

Também vale registrar o comportamento do maior coeficiente binomial de uma linha: ele está no meio. Se $n$ é par, há um único termo central com o maior binomial, $\binom{n}{n/2}$; se $n$ é ímpar, há dois termos centrais com binomiais iguais e máximos. Em $(a+b)^6$, o maior binomial é $\binom{6}{3}=20$; em $(a+b)^7$, os maiores são $\binom{7}{3}=\binom{7}{4}=35$.

## 4. Como o ENEM Cobra e Pegadinhas

O pedido mais frequente neste nível é a soma dos coeficientes, muitas vezes com expoente grande para impedir o desenvolvimento: soma dos coeficientes de $(3x-2)^{10}$, por exemplo, é $(3-2)^{10} = 1$. Quem tenta desenvolver perde a questão pelo tempo. O reconhecimento do atalho $P(1)$ é a habilidade testada.

As pegadinhas são previsíveis. Primeira: confundir soma dos coeficientes binomiais, que é $2^n$, com soma dos coeficientes do polinômio desenvolvido, que é $(a+b)^n$ e só coincide com $2^n$ quando $a=b=1$. Segunda: esquecer o sinal dentro do parêntese ao substituir, calculando $(3+2)^{10}$ em vez de $(3-2)^{10}$. Terceira: aplicar $P(1)$ quando o pedido é soma dos módulos dos coeficientes; nesse caso, os sinais negativos precisam ser removidos antes, o que equivale a trocar $-b$ por $+b$ na avaliação. Quarta: em polinômios com duas variáveis, a soma dos coeficientes exige substituir as duas por um.

Há ainda questões de divisibilidade e resto disfarçadas: o resto da divisão de um polinômio por $x-1$ é $P(1)$, a mesma avaliação. Reconhecer que soma de coeficientes, resto e valor numérico são o mesmo gesto amplia muito o alcance da técnica.

## 5. Exemplo Resolvido Passo a Passo

Seja $P(x) = (2x-1)^6$. Determine a soma dos coeficientes, a soma alternada a partir do termo constante e a soma dos coeficientes dos termos de expoente par.

Passo um: a soma dos coeficientes é $P(1) = (2-1)^6 = 1$.

Passo dois: a soma alternada $c_0 - c_1 + c_2 - \cdots + c_6$ é obtida avaliando em $x=-1$ quando o grau é par, pois $(-1)^6 = 1$ mantém o sinal do termo de maior grau alinhado; de forma direta, $P(-1) = (-2-1)^6 = 729$, e essa é a soma $c_6 - c_5 + c_4 - c_3 + c_2 - c_1 + c_0$, que coincide com a alternada pedida porque há sete termos. Logo, a soma alternada vale $729$.

Passo três: somando $P(1)$ e $P(-1)$, os coeficientes de expoente ímpar se cancelam e obtemos o dobro da soma dos de expoente par: $1 + 729 = 730$, portanto a soma dos coeficientes pares é $365$. Conferindo pelo desenvolvimento, $(2x-1)^6 = 64x^6 - 192x^5 + 240x^4 - 160x^3 + 60x^2 - 12x + 1$, e os pares somam $64+240+60+1 = 365$. O atalho evitou desenvolver, e o desenvolvimento serviu de conferência.

## 6. Conexões e Treino Guiado

A técnica de avaliar polinômios em valores estratégicos vai além da soma de coeficientes. Avaliar em $x=2$ soma os coeficientes com pesos que são potências de dois; avaliar em $x=-1$ separa pares e ímpares; avaliar em $x=0$ isola o termo constante. Cada avaliação é uma equação linear sobre os coeficientes, e combinando avaliações suficientes é possível recuperar coeficientes individuais sem desenvolver. Esse é o princípio por trás de métodos de interpolação usados em computação, onde valores em pontos escolhidos substituem a forma expandida do polinômio.

Um exercício clássico pede a soma dos coeficientes dos termos de grau ímpar de $(3x-2)^7$. Com $P(1) = 1^7 = 1$ e $P(-1) = (-5)^7 = -78125$, a soma dos ímpares é $(P(1)-P(-1))/2 = (1+78125)/2 = 39063$. Repare que o expoente ímpar torna $P(-1)$ negativo e grande em módulo, e mesmo assim a conta é de duas linhas. Sem o atalho, desenvolver um binômio de grau sete com coeficientes internos seria longo e propenso a erro.

Também vale treinar a leitura inversa: se a soma dos coeficientes de $(ax+1)^5$ é $243$, então $(a+1)^5 = 243 = 3^5$, logo $a=2$. Questões que escondem o parâmetro dentro da soma são frequentes porque testam se o aluno conhece o atalho nos dois sentidos. O mesmo vale para descobrir o expoente: se a soma dos coeficientes de $(2x+1)^n$ é $729 = 3^6$, então $n=6$.

Por fim, conecte com o triângulo de Pascal: a soma de uma linha dobra a cada passo porque cada elemento gera dois na linha seguinte, pela relação de Stifel. Essa duplicação é a mesma de uma população que dobra, de subconjuntos que dobram ao acrescentar um elemento e de sequências binárias que dobram ao acrescentar um dígito. Reconhecer a mesma estrutura em contextos diferentes é o que transforma técnica em compreensão.

## Pontos-chave

- Com coeficientes internos, cada termo multiplica binomial e potências dos dois coeficientes; a simetria final pode se perder.
- Soma dos coeficientes de $P(x)$ é $P(1)$; para $(ax+b)^n$, vale $(a+b)^n$.
- Soma alternada vem de $P(-1)$; em $(1-1)^n=0$, pares e ímpares somam $2^{n-1}$ cada.
- $P(1)$ e $P(-1)$ juntos isolam somas de coeficientes pares e ímpares.
- Maior binomial da linha fica no meio: um termo central se $n$ é par, dois se $n$ é ímpar.

## Fontes

- MORGADO, Augusto César; CARVALHO, João Bosco Pitombeira; CARVALHO, Paulo Cezar Pinto; FERNANDEZ, Pedro. Análise Combinatória e Probabilidade. Rio de Janeiro: SBM.
- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
