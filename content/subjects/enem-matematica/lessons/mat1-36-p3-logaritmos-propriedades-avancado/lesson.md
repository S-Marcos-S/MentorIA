# 36.3 - Logaritmos e Propriedades: Avançado e Pegadinhas do ENEM

## 1. Intuição e Cenário Real

Quantas casas decimais são necessárias para escrever $2^{100}$ por extenso, sem calcular o número? Qual é maior, $2^{60}$ ou $3^{40}$? Nenhuma calculadora de bolso comum exibe esses números inteiros, e multiplicar à mão seria absurdo. O logaritmo decimal resolve as duas perguntas de uma vez, porque ele mede a **ordem de grandeza**: $\log N$ diz, aproximadamente, quantos zeros acompanham o número $N$, isto é, entre quais potências de dez ele vive.

Esta parte avançada usa as propriedades dos logaritmos como ferramenta de comparação e de contagem. A ideia central é trocar números gigantes por números pequenos: em vez de comparar $2^{60}$ com $3^{40}$, comparamos $60 \cdot \log 2$ com $40 \cdot \log 3$. Em vez de escrever $6^{50}$, calculamos $50 \cdot \log 6$ e lemos a resposta na parte inteira e na parte fracionária do resultado.

O ENEM cobra exatamente esse raciocínio em escalas logarítmicas, como pH, Richter e decibéis, em juros compostos e em questões que fornecem apenas $\log 2 \approx 0{,}30$ e $\log 3 \approx 0{,}48$. Quem domina a leitura da parte inteira e da mantissa resolve sem conta longa; quem confunde soma com produto dentro do logaritmo cai nas alternativas erradas, que foram desenhadas para esse erro.

## 2. Fundamentos Básicos

Recordando o essencial: $\log_a b = x$ significa $a^x = b$, com $a > 0$, $a \neq 1$ e $b > 0$. Sem base escrita, a base é dez: $\log b = \log_{10} b$. As propriedades operatórias transformam produto em soma, quociente em diferença e potência em multiplicação: $\log_a (b \cdot c) = \log_a b + \log_a c$, $\log_a (b/c) = \log_a b - \log_a c$ e $\log_a (b^k) = k \cdot \log_a b$. A mudança de base escreve qualquer logaritmo como quociente: $\log_a b = \log b / \log a$.

Um inteiro positivo $N$ tem $d$ dígitos exatamente quando $10^{d-1} \leq N < 10^d$: o menor número de três dígitos é $100 = 10^2$ e o maior é $999 < 10^3$. Aplicando $\log$ aos três membros, obtemos $d - 1 \leq \log N < d$. Portanto, a parte inteira de $\log N$ é $d - 1$, e o número de dígitos é a parte inteira de $\log N$ mais um. Para $N = 1000$, $\log N = 3$ e são quatro dígitos: o mais um não é opcional.

A parte fracionária de $\log N$, chamada **mantissa**, guarda os primeiros algarismos de $N$. Escrevendo $\log N = m + f$, com $m$ inteiro e $0 \leq f < 1$, temos $N = 10^f \cdot 10^m$, e o fator $10^f$, que fica entre $1$ e $10$, é o começo do número em notação científica. Se a mantissa é $0{,}301$, então $10^{0{,}301} \approx 2$ e o número começa com o algarismo $2$.

Comparar potências grandes segue o mesmo princípio: como $\log$ é crescente, $A > B$ equivale a $\log A > \log B$. Assim, comparar $a^p$ com $b^q$ é comparar $p \cdot \log a$ com $q \cdot \log b$, contas pequenas mesmo quando as potências são astronômicas.

## 3. Aprofundamento Técnico e Mecanismos

O primeiro mecanismo é **contar dígitos de uma potência**. Para $2^{100}$, $\log (2^{100}) = 100 \cdot \log 2 \approx 100 \cdot 0{,}301 = 30{,}1$. A parte inteira é $30$, logo são $31$ dígitos, e a mantissa $0{,}1$ indica começo próximo de $10^{0{,}1} \approx 1{,}26$: o número é aproximadamente $1{,}26 \cdot 10^{30}$. Parte inteira dá o tamanho; mantissa dá o começo.

O segundo mecanismo é **comparar potências sem calculá-las**. Entre $2^{60}$ e $3^{40}$, os logaritmos são $60 \cdot 0{,}301 \approx 18{,}06$ e $40 \cdot 0{,}477 \approx 19{,}08$. Como $19{,}08 > 18{,}06$, vence $3^{40}$, que ainda tem um dígito a mais: $20$ contra $19$. Um atalho elegante reduz os expoentes pelo maior divisor comum: comparar $2^{60}$ com $3^{40}$ equivale a comparar $2^3 = 8$ com $3^2 = 9$, elevando ambos a $20$. Como $8 < 9$, conclui-se o mesmo sem nenhum logaritmo.

![Diagrama do número de dígitos de potências pela parte inteira do logaritmo e da comparação entre duas potências grandes](images/logaritmos-propriedades.webp)

O terceiro mecanismo é **cuidado com a aproximação fornecida**. O ENEM costuma dar $\log 2 \approx 0{,}30$ e $\log 3 \approx 0{,}48$, valores arredondados. Multiplicados por expoentes grandes, o erro cresce junto: para $3^{50}$, o cálculo fino dá $50 \cdot 0{,}477 \approx 23{,}86$, ou seja, $24$ dígitos; com $0{,}48$, obtemos $24{,}0$ exatos, o que sugeriria $25$ dígitos, resposta errada. Quando o resultado cai colado num inteiro, desconfie: a aproximação pode ter empurrado o valor para o outro lado da fronteira. Nesses casos, refine com um valor mais preciso ou compare com a potência de dez vizinha por outro caminho, como $3^2 = 9 < 10$, que mostra $3^{50} = 9^{25} < 10^{25}$.

O quarto mecanismo trata de **números menores que um**. Para $(1/5)^{20}$, o logaritmo é $-20 \cdot \log 5 \approx -13{,}98$, entre $-14$ e $-13$. Isso significa $10^{-14} \leq (1/5)^{20} < 10^{-13}$, ou seja, o primeiro algarismo não nulo aparece na décima quarta casa decimal, depois de treze zeros. A regra espelha a dos dígitos: a posição do primeiro algarismo significativo é o simétrico da parte inteira do logaritmo, quando ele é negativo e não inteiro.

O quinto mecanismo é **ler escalas logarítmicas como multiplicações**. Na escala Richter, subir uma unidade multiplica a amplitude por dez e a energia por cerca de $10^{1{,}5} \approx 31{,}6$; subir duas unidades multiplica a energia por $1000$. No pH, definido por $\text{pH} = -\log [H^+]$, cair uma unidade significa multiplicar a concentração por dez, e o sinal negativo inverte o sentido: pH menor é solução mais ácida e mais concentrada. Somar na escala é multiplicar na grandeza real, nunca somar na grandeza real.

As relações centrais desta aula são:

$$\text{dígitos de } N = \lfloor \log N \rfloor + 1, \qquad \log (a^p) = p \cdot \log a$$

$$a^p > b^q \iff p \cdot \log a > q \cdot \log b, \qquad \log_a b = \frac{\log b}{\log a}$$

$$\log 5 = \log \frac{10}{2} = 1 - \log 2 \approx 0{,}699, \qquad \log 6 = \log 2 + \log 3 \approx 0{,}778$$

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM fornece aproximações e espera que você monte os demais valores: $\log 5 = 1 - \log 2$, $\log 6 = \log 2 + \log 3$, $\log 8 = 3 \cdot \log 2$, $\log 1{,}5 = \log 3 - \log 2$. A estratégia é fatorar o logaritmando em primos dois e três, ou escrevê-lo como quociente envolvendo dez, antes de substituir qualquer número.

Uma pegadinha clássica inventa propriedade para a soma: $\log (a + b)$ não é $\log a + \log b$, pois a propriedade vale para produto dentro do logaritmo. Com $\log 2 \approx 0{,}30$ e $\log 3 \approx 0{,}48$, o valor $0{,}78$ é $\log 6$, e não $\log 5$; quem soma os logaritmos para obter $\log (2 + 3)$ erra, porque $\log 5 \approx 0{,}70$. Na mesma família, $\log a / \log b$ não é $\log (a/b)$: o quociente de logaritmos é mudança de base, $\log_b a$, enquanto $\log (a/b) = \log a - \log b$ é diferença.

Outra pegadinha confunde $(\log a)^k$ com $\log (a^k)$. O expoente só desce multiplicando quando está dentro do logaritmo, sobre o logaritmando: $\log_2 (16^3) = 3 \cdot \log_2 16 = 12$, mas $(\log_2 16)^3 = 4^3 = 64$. Parênteses mudam tudo, e a banca coloca os dois valores entre as alternativas.

Outra pegadinha está na base com expoente: $\log_{\sqrt{3}} 27$ não é $3$. Como $\sqrt{3} = 3^{1/2}$, a mudança de base dá $\log 27 / \log \sqrt{3} = 3 \log 3 / (0{,}5 \log 3) = 6$. Expoente na base vira divisor do resultado: $\log_{a^k} b = (1/k) \cdot \log_a b$. E base entre zero e um inverte desigualdades: $\log_{1/2} 8 = -3$, e comparar logaritmos nessa base troca o sentido da comparação entre os logaritmandos.

Por fim, a pegadinha da condição de existência: em $\log_2 (x - 1) + \log_2 (x + 1) = 3$, juntar os logaritmos leva a $x^2 - 1 = 8$ e $x = 3$ ou $x = -3$, mas $x = -3$ torna os logaritmandos negativos e deve ser descartado. Toda equação logarítmica termina conferindo o domínio, e a alternativa com a raiz estranha está sempre lá esperando.

## 5. Exemplo Resolvido Passo a Passo

Determine quantos dígitos tem $6^{50}$, qual é o seu primeiro algarismo e se ele é maior ou menor que $2^{130}$. Use $\log 2 \approx 0{,}301$ e $\log 3 \approx 0{,}477$.

Passo um: monte $\log 6$ a partir dos dados. Como $6 = 2 \cdot 3$, vale $\log 6 = \log 2 + \log 3 \approx 0{,}301 + 0{,}477 = 0{,}778$.

Passo dois: aplique a propriedade da potência. $\log (6^{50}) = 50 \cdot \log 6 \approx 50 \cdot 0{,}778 = 38{,}90$. A parte inteira é $38$, portanto $6^{50}$ tem $38 + 1 = 39$ dígitos. Repare que o resultado ficou longe de um inteiro, então a aproximação não ameaça a contagem.

Passo três: leia a mantissa. A parte fracionária é aproximadamente $0{,}91$, e $10^{0{,}91} \approx 8{,}1$. Logo $6^{50} \approx 8{,}1 \cdot 10^{38}$ e o primeiro algarismo é $8$. Conferindo com valores mais finos, $\log (6^{50}) \approx 38{,}908$ e o começo é $8{,}08$, o que confirma o algarismo.

Passo quatro: compare com $2^{130}$ pelos logaritmos. $\log (2^{130}) = 130 \cdot 0{,}301 \approx 39{,}13$, maior que $38{,}91$. Portanto $2^{130}$ é maior, e tem $40$ dígitos, um a mais que $6^{50}$, embora a base seis pareça mais forte que a base dois: quem manda é o produto do expoente pelo logaritmo da base.

Síntese para revisão ativa: parte inteira do logaritmo mais um conta os dígitos, a mantissa revela o começo do número, comparar potências é comparar expoente vezes logaritmo da base, e aproximação grosseira perto de inteiro exige desconfiança. Explique cada frase com um exemplo próprio.

## Pontos-chave

- O número de dígitos de $N$ é a parte inteira de $\log N$ mais um; a mantissa, parte fracionária, determina os primeiros algarismos.
- Comparar $a^p$ com $b^q$ equivale a comparar $p \cdot \log a$ com $q \cdot \log b$, sem calcular as potências.
- Aproximações como $\log 3 \approx 0{,}48$ acumulam erro com expoentes grandes; resultado colado num inteiro pede verificação.
- Não existe propriedade para $\log (a + b)$; produto dentro vira soma fora, e quociente de logaritmos é mudança de base.
- $(\log a)^k$ e $\log (a^k)$ são coisas distintas: só o expoente do logaritmando desce multiplicando.
- Nas escalas logarítmicas, somar na escala é multiplicar na grandeza real; no pH, o sinal negativo inverte o sentido.
- Equações logarítmicas exigem conferir a condição de existência e descartar raízes estranhas.

## Fontes

- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson et al. Fundamentos de Matemática Elementar. São Paulo: Atual.
- LIMA, Elon Lages et al. A Matemática do Ensino Médio. Rio de Janeiro: Sociedade Brasileira de Matemática.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
