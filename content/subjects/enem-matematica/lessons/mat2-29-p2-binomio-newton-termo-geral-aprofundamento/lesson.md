# 29.2 - Binômio de Newton: Termo Geral (Aprofundamento)

## 1. Intuição e Cenário Real

No desenvolvimento de $(x + 1/x)^6$, qual é o termo que não contém $x$, o chamado **termo independente**? Desenvolver tudo é possível, mas o termo geral resolve com uma equação: escrevemos o termo genérico, juntamos as potências de $x$ num único expoente e exigimos que ele seja zero. O valor de $p$ que satisfaz a equação indica exatamente qual termo é o independente, se ele existir.

Esse método, transformar o pedido sobre o expoente numa equação em $p$, é o coração das questões de termo geral em vestibulares. Nesta parte, aprofundamos o termo independente, termos com expoentes fracionários e negativos, condições de existência e o cuidado com coeficientes e sinais.

![Diagrama do método para encontrar o termo independente igualando o expoente de x a zero](images/termo-geral-aprofundamento.svg)

## 2. Fundamentos Básicos

O roteiro é sempre o mesmo, em quatro passos. Primeiro, escreva o termo geral $T_{p+1} = \binom{n}{p}a^{n-p}b^p$ com os $a$ e $b$ do problema, incluindo coeficientes e sinais. Segundo, junte todas as potências da variável num único expoente, usando as regras de potenciação. Terceiro, iguale esse expoente ao valor pedido: zero para o termo independente, $k$ para o termo em $x^k$. Quarto, resolva para $p$ e confira se $p$ é inteiro entre $0$ e $n$; se não for, o termo não existe. Só então calcule o coeficiente.

No exemplo $(x + 1/x)^6$, o termo geral é $\binom{6}{p}x^{6-p}(1/x)^p = \binom{6}{p}x^{6-2p}$. Para o termo independente, $6-2p=0$, logo $p=3$, e o termo vale $\binom{6}{3} = 20$. Repare que $p=3$ é o termo central, o quarto de sete termos, o que faz sentido pela simetria entre $x$ e $1/x$.

Quando os dois termos contêm a variável com expoentes diferentes, o expoente resultante é uma função linear de $p$, e a equação continua simples. Em $(x^2 + 1/x)^9$, o termo geral tem expoente $2(9-p) - p = 18 - 3p$. O termo independente pede $18-3p=0$, ou seja, $p=6$, e vale $\binom{9}{6} = 84$. Já o termo em $x^3$ pede $18-3p=3$, $p=5$, e vale $\binom{9}{5}x^3 = 126x^3$.

## 3. Aprofundamento Técnico e Mecanismos

A condição de existência merece atenção especial. Em $(x + 1/x)^5$, o expoente geral é $5-2p$, que assume os valores $5, 3, 1, -1, -3, -5$: nunca zero. Portanto, não há termo independente; a equação $5-2p=0$ daria $p=2{,}5$, que não é índice válido. Questões bem construídas exploram exatamente isso, e a resposta correta é a inexistência, não um número forçado.

Com coeficientes internos, o método não muda, só a aritmética final. Em $(2x - 1/x)^6$, o termo geral é $\binom{6}{p}(2x)^{6-p}(-1/x)^p = \binom{6}{p}2^{6-p}(-1)^p x^{6-2p}$. O termo independente tem $p=3$ e vale $\binom{6}{3} \cdot 2^3 \cdot (-1)^3 = 20 \cdot 8 \cdot (-1) = -160$. Três fatores além do expoente: binomial, potência do coeficiente e sinal. Omitir qualquer um deles é erro garantido.

Radicais se tratam como expoentes fracionários. Em $(\sqrt{x} + 1)^8$, o termo geral é $\binom{8}{p}(\sqrt{x})^{8-p} = \binom{8}{p}x^{(8-p)/2}$. Os termos sem radical são aqueles com $8-p$ par. O termo em $x^3$ pede $(8-p)/2 = 3$, ou seja, $p=2$, e vale $\binom{8}{2}x^3 = 28x^3$. O termo independente pede $p=8$ e vale um, o último termo, como esperado.

Também é possível inverter o problema: dado um termo do desenvolvimento, descobrir $n$ ou um coeficiente desconhecido. Se o terceiro termo de $(x+a)^5$ é $40x^3$, então $\binom{5}{2}x^3a^2 = 10a^2x^3 = 40x^3$, logo $a^2=4$ e $a = 2$ ou $a = -2$, conforme o contexto. O termo geral vira equação para o parâmetro.

## 4. Como o ENEM Cobra e Pegadinhas

O termo independente é o pedido mais clássico deste nível, seguido do coeficiente de $x^k$ em binômios com frações e radicais. O ENEM tende a embutir o pedido em contextos ou a combiná-lo com probabilidade, mas o método dos quatro passos permanece.

As pegadinhas principais: primeira, esquecer de juntar as potências da variável antes de igualar o expoente, tratando $x^{6-p}$ e $(1/x)^p$ como se não se combinassem. Segunda, aceitar $p$ fracionário ou fora do intervalo e calcular um binomial sem sentido, quando a resposta é a inexistência do termo. Terceira, perder o sinal do termo negativo elevado a $p$. Quarta, esquecer a potência do coeficiente interno. Quinta, confundir termo independente de $x$ com termo constante quando há outra variável: em $(x+y)^n$, nenhum termo é independente de ambas, exceto casos triviais.

Sexta pegadinha: em $(\sqrt{x} + 1/\sqrt{x})^n$, os expoentes são metades de inteiros, e o termo independente existe apenas para $n$ par. Sétima: quando o pedido é o coeficiente e não o termo, entregar a parcela com $x^k$ junto. A leitura do enunciado e a conferência final de $p$ evitam quase todas.

## 5. Exemplo Resolvido Passo a Passo

Determine o termo independente de $x$ no desenvolvimento de $(x^2 - 2/x)^6$, se existir, e o coeficiente de $x^3$.

Passo um: o termo geral é $T_{p+1} = \binom{6}{p}(x^2)^{6-p}(-2/x)^p = \binom{6}{p}(-2)^p x^{12-2p-p} = \binom{6}{p}(-2)^p x^{12-3p}$.

Passo dois: termo independente pede expoente zero: $12-3p=0$, logo $p=4$, que é inteiro válido. O termo vale $\binom{6}{4}(-2)^4 = 15 \cdot 16 = 240$.

Passo três: coeficiente de $x^3$ pede $12-3p=3$, logo $p=3$. O termo é $\binom{6}{3}(-2)^3x^3 = 20 \cdot (-8)x^3 = -160x^3$, e o coeficiente pedido é $-160$.

Observe como uma única expressão do expoente, $12-3p$, responde aos dois pedidos mudando apenas o valor igualado. Quem monta o termo geral com calma, juntando potências e guardando coeficiente e sinal, resolve a questão inteira com duas equações lineares simples.

## 6. Conexões e Treino Guiado

O método da equação do expoente se generaliza para binômios em que os dois termos têm a mesma variável com expoentes quaisquer, inclusive fracionários. Em $(x^{2/3} + x^{-1/3})^9$, o expoente geral é $\frac{2}{3}(9-p) - \frac{1}{3}p = 6 - p$, e o termo independente corresponde a $p=6$, valendo $\binom{9}{6} = 84$. A aritmética de frações pede cuidado, mas a estrutura é idêntica: expoente linear em $p$, equação linear para resolver.

Também é possível pedir o termo de maior grau ou de menor grau em desenvolvimentos com expoentes negativos. Em $(x + 1/x)^6$, os graus vão de seis até menos seis, em passos de dois, e o termo independente é o do meio. Saber o conjunto de expoentes possíveis antes de calcular evita procurar termos que não existem e permite responder perguntas sobre quantos termos têm grau positivo, por exemplo: são três, os de expoentes seis, quatro e dois.

Uma variação elegante pede a soma dos coeficientes dos termos com expoente inteiro num desenvolvimento com radicais. Em $(\sqrt{x}+1)^8$, os termos de expoente inteiro são os de $p$ par, e somar seus coeficientes pode ser feito avaliando o polinômio em $x=1$ e em $x$ tal que $\sqrt{x} = -1$ no sentido formal, isto é, combinando $(1+1)^8$ e $(1-1)^8$ com o cuidado devido. O resultado é metade de $256$, ou seja, $128$, o mesmo truque de pares e ímpares já visto na soma de coeficientes.

O treino recomendado é variar sistematicamente um mesmo binômio: dado $(2x^2 - 1/x)^6$, peça o termo independente, o coeficiente de $x^3$, o coeficiente de $x^6$, o termo de maior grau e um termo inexistente. Resolver a família inteira com uma única expressão de expoente fixa o método e mostra como cada pedido é apenas um valor diferente do lado direito da mesma equação.

Para encerrar, um caso em que a existência decide tudo: no desenvolvimento de $(x^3 + 1/x^2)^{10}$, o expoente geral é $3(10-p)-2p = 30-5p$. O termo independente pede $p=6$ e vale $\binom{10}{6} = 210$. Já um termo em $x^7$ pediria $30-5p=7$, ou seja, $p=4{,}6$, que não é índice válido, e portanto esse termo não existe. Comparar os dois pedidos lado a lado mostra que a mesma equação pode ter solução válida ou não, conforme o expoente solicitado pertença ou não à progressão dos expoentes possíveis.

## Pontos-chave

- Método: escrever o termo geral, juntar potências da variável, igualar o expoente ao pedido, resolver para $p$.
- Termo independente é o de expoente zero em $x$; nem sempre existe.
- $p$ precisa ser inteiro entre $0$ e $n$; fora disso, o termo não existe.
- Coeficiente interno e sinal entram com potências de $p$ ou de $n-p$, sem exceção.
- Radicais viram expoentes fracionários; o mesmo método se aplica.

## Fontes

- MORGADO, Augusto César; CARVALHO, João Bosco Pitombeira; CARVALHO, Paulo Cezar Pinto; FERNANDEZ, Pedro. Análise Combinatória e Probabilidade. Rio de Janeiro: SBM.
- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
