# 28.1 - Binômio de Newton (Fundamentos)

## 1. Intuição e Cenário Real

Multiplicar $(x+2)(x+2)(x+2)$ pela distributiva funciona, mas é lento e cheio de oportunidades para errar sinais e coeficientes. Para $(x+2)^{10}$, a multiplicação direta seria praticamente inviável numa prova. O **binômio de Newton** é a fórmula que organiza esse desenvolvimento de uma vez: ele diz quais termos aparecem, com quais expoentes e com quais coeficientes, para qualquer expoente natural $n$.

A ideia central é de contagem. Ao expandir $(a+b)^n$, multiplicamos $n$ fatores iguais a $(a+b)$. De cada fator, escolhemos ou o $a$ ou o $b$. Um termo como $a^{n-p}b^p$ nasce quando escolhemos o $b$ em exatamente $p$ fatores e o $a$ nos outros $n-p$. O número de maneiras de fazer essa escolha é o coeficiente binomial $\binom{n}{p}$, e é por isso que ele multiplica o termo. Combinatória e álgebra se encontram aqui: o coeficiente conta escolhas.

Nesta parte, fixamos a fórmula do desenvolvimento, o papel do triângulo de Pascal, o número de termos, o padrão dos expoentes e os primeiros desenvolvimentos completos, incluindo o caso com sinal de menos.

![Diagrama do desenvolvimento do binômio de Newton com a fórmula geral, o número de termos e um exemplo calculado](images/binomio-newton.svg)

## 2. Fundamentos Básicos

Para $n$ natural, o desenvolvimento do binômio de Newton é:

$$(a+b)^n = \sum_{p=0}^{n} \binom{n}{p} a^{n-p} b^p = \binom{n}{0}a^n + \binom{n}{1}a^{n-1}b + \binom{n}{2}a^{n-2}b^2 + \cdots + \binom{n}{n}b^n.$$

Cada parcela $\binom{n}{p}a^{n-p}b^p$ é um **termo** do desenvolvimento. Repare no padrão dos expoentes: o expoente de $a$ começa em $n$ e diminui de um em um até zero, enquanto o expoente de $b$ começa em zero e aumenta de um em um até $n$. Em todos os termos, a soma dos expoentes é exatamente $n$, pois $(n-p)+p=n$. Como $p$ assume os valores $0, 1, 2, \ldots, n$, o desenvolvimento tem sempre $n+1$ termos. Esse é um teste rápido de conferência: $(a+b)^7$ tem oito termos, nem sete, nem nove.

Os coeficientes $\binom{n}{0}, \binom{n}{1}, \ldots, \binom{n}{n}$ formam a linha $n$ do **triângulo de Pascal**. As primeiras linhas são $1$; $1, 1$; $1, 2, 1$; $1, 3, 3, 1$; $1, 4, 6, 4, 1$; $1, 5, 10, 10, 5, 1$. Cada número interior é a soma dos dois que estão acima dele, pela relação de Stifel, e as bordas valem um. Para expoentes pequenos, ler a linha do triângulo é mais rápido que calcular cada binomial pela fórmula com fatoriais.

Os casos clássicos são produtos notáveis conhecidos: $(a+b)^2 = a^2 + 2ab + b^2$ e $(a+b)^3 = a^3 + 3a^2b + 3ab^2 + b^3$. O binômio de Newton é a generalização deles para qualquer expoente.

## 3. Aprofundamento Técnico e Mecanismos

Vamos desenvolver $(x+2)^3$ pelo método completo. Aqui $a=x$, $b=2$ e $n=3$, com coeficientes $1, 3, 3, 1$. Os termos são $\binom{3}{0}x^3 = x^3$, $\binom{3}{1}x^2 \cdot 2 = 6x^2$, $\binom{3}{2}x \cdot 2^2 = 12x$ e $\binom{3}{3}2^3 = 8$. Logo, $(x+2)^3 = x^3 + 6x^2 + 12x + 8$. Observe que o coeficiente final de cada termo não é só o binomial: ele inclui a potência do número que acompanha a variável. Esquecer de elevar o $2$ é o erro mais comum nesse tipo de conta.

Quando o segundo termo é negativo, escrevemos $(a-b)^n$ como $(a+(-b))^n$ e aplicamos a mesma fórmula com $b$ substituído por $-b$. Os sinais dos termos alternam: $(x-1)^4 = x^4 - 4x^3 + 6x^2 - 4x + 1$, com coeficientes $1, 4, 6, 4, 1$ e sinais $+, -, +, -, +$. A alternância vem das potências de $-1$: termos com $p$ ímpar ficam negativos. Se $n$ é ímpar, o último termo também é negativo; se $n$ é par, o último termo é positivo.

Outra leitura útil é a simetria dos coeficientes: $\binom{n}{p} = \binom{n}{n-p}$, de modo que a linha do triângulo se lê igual da esquerda para a direita e da direita para a esquerda. Em $(a+b)^5$, os coeficientes são $1, 5, 10, 10, 5, 1$. Essa simetria permite conferir o desenvolvimento e calcular só metade dos coeficientes quando $n$ é grande.

Por fim, a soma de todos os coeficientes binomiais de uma linha é $2^n$: fazendo $a=b=1$ na fórmula, obtemos $(1+1)^n = \sum \binom{n}{p}$. Para $n=5$, $1+5+10+10+5+1 = 32 = 2^5$. Essa identidade volta nas próximas partes com papel central.

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM e em vestibulares, o binômio de Newton aparece raramente como desenvolvimento completo e longo. O mais comum é pedir um coeficiente, um termo específico, a soma dos coeficientes ou o número de termos, às vezes disfarçado em probabilidade de exatamente $k$ sucessos. Mesmo assim, dominar o desenvolvimento completo de expoentes pequenos é a base que sustenta todos esses pedidos.

A primeira pegadinha é esquecer que o desenvolvimento tem $n+1$ termos. A segunda é usar o coeficiente binomial como se fosse o coeficiente final do termo, ignorando os números que acompanham as variáveis: em $(2x+3)^4$, cada termo carrega potências de $2$ e de $3$ que precisam ser calculadas. A terceira é errar os sinais quando há subtração, principalmente no último termo quando $n$ é ímpar. A quarta é trocar a ordem dos expoentes, fazendo o expoente de $a$ crescer em vez de diminuir; a soma dos expoentes ser $n$ em cada termo ajuda a detectar esse erro.

Também é frequente a confusão entre $(a+b)^n$ e $a^n + b^n$. A igualdade só vale para $n=1$ (ou casos particulares); para $n=2$, falta o termo $2ab$. Quem distribui o expoente sobre a soma perde todos os termos intermediários, que são justamente os que a fórmula organiza.

## 5. Exemplo Resolvido Passo a Passo

Desenvolva $(2x-1)^4$ e indique o número de termos e a soma dos coeficientes binomiais usados.

Passo um: identificamos $a=2x$, $b=-1$ e $n=4$. Os coeficientes binomiais são a linha quatro do triângulo de Pascal: $1, 4, 6, 4, 1$. O número de termos é $n+1 = 5$.

Passo dois: montamos cada termo com $\binom{4}{p}(2x)^{4-p}(-1)^p$. Para $p=0$: $(2x)^4 = 16x^4$. Para $p=1$: $4 \cdot (2x)^3 \cdot (-1) = -32x^3$. Para $p=2$: $6 \cdot (2x)^2 \cdot 1 = 24x^2$. Para $p=3$: $4 \cdot (2x) \cdot (-1) = -8x$. Para $p=4$: $(-1)^4 = 1$.

Portanto, $(2x-1)^4 = 16x^4 - 32x^3 + 24x^2 - 8x + 1$. A soma dos coeficientes binomiais é $1+4+6+4+1 = 16 = 2^4$, como previsto. Repare que os coeficientes finais do polinômio, $16, -32, 24, -8, 1$, são diferentes dos binomiais, porque incorporam as potências de $2$ e os sinais. Distinguir coeficiente binomial de coeficiente do termo é metade do cuidado neste assunto.

## 6. Conexões e Treino Guiado

Vale fechar esta parte ligando o desenvolvimento a situações concretas. Se uma quantia cresce a uma taxa constante, o montante após $n$ períodos é proporcional a $(1+i)^n$, e o desenvolvimento mostra quanto vem do capital inicial, quanto vem dos juros simples acumulados e quanto vem dos juros sobre juros. Para $i$ pequeno e $n$ moderado, os primeiros termos já dão uma leitura financeira honesta do crescimento. O mesmo acontece em crescimento populacional e em decaimento radioativo, onde a base é menor que um e os termos alternam em importância conforme o expoente avança.

Outro treino útil é desenvolver o mesmo binômio de duas maneiras e comparar. Tome $(x+1)^4$ pela linha do triângulo de Pascal, $1, 4, 6, 4, 1$, obtendo $x^4+4x^3+6x^2+4x+1$, e depois multiplique $(x^2+2x+1)(x^2+2x+1)$ pela distributiva, conferindo termo a termo. A concordância dos dois caminhos fixa a confiança na fórmula e mostra que ela não é um truque, mas a distributiva organizada pela contagem.

Também é instrutivo observar o que acontece quando $a$ e $b$ têm tamanhos muito diferentes. Em $(10+1)^3 = 1331$, o desenvolvimento dá $1000+300+30+1$, e cada termo corresponde a uma casa decimal do resultado, porque a base dez separa as ordens de grandeza. Em $(10-1)^3 = 729$, os termos $1000-300+30-1$ mostram os empréstimos da subtração. Essa leitura decimal do binômio explica por que $(a+b)^n$ com $a$ potência de dez produz padrões tão regulares.

Para treinar com eficiência, siga um roteiro curto em cada exercício: identifique $a$, $b$ e $n$; escreva a linha de coeficientes binomiais; monte os termos com expoentes somando $n$; calcule as potências dos números; confira sinais e número de termos. Quem executa esse roteiro sempre na mesma ordem transforma um assunto de memória em procedimento, e procedimento é o que resiste à pressão do relógio numa prova longa como a do ENEM.

## Pontos-chave

- Fórmula: $(a+b)^n = \sum_{p=0}^{n} \binom{n}{p} a^{n-p} b^p$, com $n+1$ termos.
- Expoente de $a$ desce de $n$ a zero; expoente de $b$ sobe de zero a $n$; a soma é sempre $n$.
- Os coeficientes binomiais são a linha $n$ do triângulo de Pascal e são simétricos.
- Com subtração, os sinais alternam; o coeficiente final inclui as potências dos números dos termos.
- Soma dos coeficientes binomiais: $\sum \binom{n}{p} = 2^n$; $(a+b)^n$ não é $a^n+b^n$.

## Fontes

- MORGADO, Augusto César; CARVALHO, João Bosco Pitombeira; CARVALHO, Paulo Cezar Pinto; FERNANDEZ, Pedro. Análise Combinatória e Probabilidade. Rio de Janeiro: SBM.
- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
