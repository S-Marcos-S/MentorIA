# 39.3 - Inequação Logarítmica: Avançado e Pegadinhas do ENEM

## 1. Intuição e Cenário Real

Uma aplicação precisa render **pelo menos** o triplo do valor inicial. Um remédio só pode ser repetido quando sua concentração ficar **abaixo** de um limite seguro. Uma solução é considerada ácida o bastante quando o pH é **no máximo** três. Repare que nenhuma dessas perguntas pede um instante exato de igualdade: todas pedem um **limiar**, isto é, a partir de quando, ou até quando, uma condição passa a valer.

É esse o território da inequação logarítmica avançada: a resposta vira um intervalo de tempos, concentrações ou valores de $x$. Depois o enunciado aperta: quer o primeiro mês inteiro, o maior número inteiro de dias ou a quantidade de inteiros no intervalo. O logaritmo entrega a fronteira; a leitura decide o lado da resposta e se a fronteira entra.

Guarde a tradução das palavras para símbolos, porque ela comanda tudo. “Pelo menos” e “no mínimo” significam maior ou igual. “No máximo” e “não ultrapassar” significam menor ou igual. “Superar”, “exceder” e “ficar abaixo de” são desigualdades estritas, sem igualdade. Trocar um desses sinais muda o inteiro final exatamente quando a fronteira cai sobre um número inteiro, e é aí que as alternativas do ENEM esperam o candidato distraído.

## 2. Fundamentos Básicos

Uma inequação logarítmica é uma desigualdade em que a incógnita aparece no logaritmando, na base ou no expoente de um modelo que será resolvido com logaritmo. Antes de qualquer manipulação, valem as condições de existência: em $\log_b a$, é preciso $a>0$, $b>0$ e $b\neq1$. Esse domínio faz parte da solução e deve ser intersectado com o resultado algébrico.

O motor da resolução é a monotonicidade. Se a base é maior que um, a função logarítmica é crescente e preserva a ordem: $\log_b u<\log_b v$ equivale a $u<v$, desde que $u$ e $v$ sejam positivos. Se a base está entre zero e um, a função é decrescente e inverte a ordem: $\log_b u<\log_b v$ equivale a $u>v$. Quando um dos lados é uma constante, escreva essa constante como logaritmo na mesma base; por exemplo, $3=\log_2 8$ e $-2=\log_{1/2}4$.

Nas aplicações, o modelo típico é $Q(t)=Q_0\cdot b^t$, com fator $b$ por período. Para impor um limiar $M$, isolamos primeiro a potência, obtendo uma desigualdade do tipo $b^t\geq M/Q_0$ ou $b^t<M/Q_0$. Só então aplicamos logaritmo nos dois lados. Se $b>1$, o sentido se mantém ao dividir por $\log b$, que é positivo. Se $0<b<1$, como no decaimento, $\log b$ é negativo e a divisão inverte o sentido. Essa inversão não é uma regra decorada solta: ela é a mesma monotonicidade decrescente vista por outro caminho.

Se o modelo tiver constante somada, $Q(t)=a\cdot b^t+c$, isole a parte exponencial antes de logaritmar: logaritmo não separa soma. Confira também a viabilidade em relação à assíntota $y=c$: conforme o sentido, a condição pode valer sempre, nunca ou só a partir de certo ponto.

## 3. Aprofundamento Técnico e Mecanismos

O primeiro mecanismo é **resolver o limiar de crescimento**. Com $b>1$ e meta de atingir pelo menos $M$, temos $b^t\geq M/Q_0$ e, aplicando logaritmo, $t\geq\log(M/Q_0)/\log b$. A fronteira é o instante da igualdade; a inequação acrescenta os tempos posteriores. Se a pergunta pede o primeiro período inteiro em que a meta já foi atingida, arredondamos a fronteira para cima, o teto. Se a fronteira já for inteira e a condição admitir igualdade, esse inteiro serve; se a condição for estrita, como “superar a meta”, é preciso o inteiro seguinte.

O segundo mecanismo é o **limiar de decaimento**, onde mora o erro de sinal mais caro. Suponha que uma quantidade caia com fator $0{,}90$ por hora e deva ficar abaixo de um quarto do inicial: $0{,}90^t<1/4$. Aplicando logaritmo, $t\cdot\log0{,}90<\log(1/4)$. Como $\log0{,}90$ é negativo, dividir inverte: $t>\log(1/4)/\log0{,}90$. O quociente é positivo, pois numerador e denominador são negativos. Quem esquece a inversão obtém tempos menores que a fronteira, justamente quando a substância ainda está acima do limite. Um teste rápido com $t=0$ desmascara o erro: no início a condição é falsa, logo zero não pode pertencer à solução.

O terceiro mecanismo é tratar **escalas logarítmicas como limiares**. No pH, definido por $\text{pH}=-\log[H^+]$, exigir $\text{pH}\leq3$ equivale a $-\log[H^+]\leq3$, ou seja, $\log[H^+]\geq-3$ e $[H^+]\geq10^{-3}$. O sinal negativo da definição inverte a leitura: pH menor significa concentração maior. No nível sonoro, $N=10\log(I/I_0)$; exigir $N\geq80$ leva a $\log(I/I_0)\geq8$ e $I/I_0\geq10^8$. Na escala Richter, cada unidade a mais multiplica a energia por cerca de $10^{1{,}5}$.

![Gráficos de logaritmos de bases maior e menor que um cruzando um limiar, com os intervalos solução destacados](images/inequacao-logaritmica.webp)

O quarto mecanismo é a **passagem para inteiros**, que tem três perguntas distintas. Primeira: qual é o menor inteiro que satisfaz a condição? É o teto da fronteira, com o cuidado da desigualdade estrita. Segunda: qual é o maior inteiro que ainda satisfaz a condição oposta, por exemplo ainda não ter ultrapassado o limite? É o piso da fronteira, de novo conferindo se a igualdade é permitida. Terceira: quantos inteiros existem no intervalo solução? Contam-se os inteiros entre os extremos, excluindo extremos abertos; em $2<x<16$, são os inteiros de três a quinze, total treze, e não quatorze. A fórmula segura é maior inteiro menos menor inteiro mais um, depois de identificar os dois extremos inteiros válidos.

O quinto mecanismo é **intersectar com o domínio e testar a fronteira**. Em $\log_3x+\log_3(x-2)<1$, o domínio exige $x>2$. Juntando os logaritmos, $x(x-2)<3$, o que dá $-1<x<3$. A interseção é $2<x<3$: sem o domínio, valores entre menos um e zero entrariam indevidamente, embora neles os logaritmandos sejam negativos. Ao final, teste um valor dentro do intervalo, um fora e, quando houver dúvida, o próprio extremo, substituindo na inequação original.

O sexto mecanismo reúne **substituição e base variável**. Em $(\log x)^2-3\log x+2\leq0$, faça $y=\log x$; a inequação quadrática dá $1\leq y\leq2$, e voltando, $10\leq x\leq100$. Já em $\log_x16>2$, a base variável obriga separar casos: se $x>1$, a ordem se mantém e $16>x^2$, logo $1<x<4$; se $0<x<1$, a ordem se inverte e seria preciso $16<x^2$, impossível nesse intervalo. A solução é $1<x<4$, e esquecer o segundo caso ou aceitar base negativa são os erros clássicos.

As relações centrais desta aula são:

$$b>1:\quad b^t\geq r\ \Longrightarrow\ t\geq\frac{\log r}{\log b}\qquad\text{e}\qquad 0<b<1:\quad b^t<r\ \Longrightarrow\ t>\frac{\log r}{\log b}$$

$$\log_b u<\log_b v\ \Longleftrightarrow\ u<v\ (b>1)\qquad\text{ou}\qquad u>v\ (0<b<1),\quad\text{com }u,v>0$$

$$\text{pH}\leq k\ \Longleftrightarrow\ [H^+]\geq10^{-k}\qquad\text{e}\qquad N=10\log(I/I_0)\geq N_0\ \Longleftrightarrow\ I/I_0\geq10^{N_0/10}$$

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM cobra o tema em juros com meta mínima, decaimento, resfriamento, pH, som, terremotos e população. A sequência é sempre a mesma: traduza as palavras para o sinal, monte o modelo, isole a potência, aplique o logaritmo respeitando a base, obtenha a fronteira e responda o que foi pedido: intervalo, inteiro ou contagem.

Uma pegadinha frequente é **arredondar para o inteiro mais próximo**. Se a fronteira é $14{,}3$ meses e a pergunta pede o primeiro mês inteiro em que a meta já foi atingida, a resposta é quinze, não quatorze. Se pede quantos meses inteiros completos transcorrem sem atingir a meta, a resposta é quatorze. As alternativas trazem os dois números vizinhos justamente para punir quem resolve a conta e ignora a pergunta.

Outra pegadinha é a **fronteira inteira com desigualdade estrita**. Se uma substância de oitocentas unidades cai à metade a cada quatro horas, em doze horas restam exatamente cem unidades. Para ficar abaixo de cem, doze horas não bastam: em horas inteiras, são treze. Quem trata “abaixo de” como “no máximo” marca doze e erra por um, o erro mais bem escondido da prova.

Outra pegadinha é o **sinal no decaimento e no pH**. Dividir por logaritmo negativo inverte a desigualdade, e o sinal negativo da definição de pH faz o limiar de concentração apontar para o lado oposto ao do limiar de pH. Nos dois casos, o antídoto é testar um valor conhecido: o instante inicial, uma concentração óbvia como $10^{-2}$, e verificar se ele satisfaz a condição original e o intervalo encontrado.

Há ainda domínio e aproximação. Juntar logaritmos pode incluir valores proibidos; a interseção final é obrigatória. Se as aproximações dadas, como $\log2\approx0{,}30$, deixarem a fronteira perto de um inteiro, confira o candidato substituindo-o no modelo original. E respeite a unidade da taxa: fator mensal entrega tempo em meses.

## 5. Exemplo Resolvido Passo a Passo

A quantidade de um princípio ativo no organismo é $Q(t)=640\cdot(1/2)^{t/3}$, com $t$ em horas. Determine a partir de que instante a quantidade fica abaixo de trinta unidades, o primeiro horário inteiro em que isso já ocorreu e o maior horário inteiro em que ela ainda é de pelo menos trinta unidades.

Passo um: traduza o limiar. “Ficar abaixo de trinta” é desigualdade estrita: $640\cdot(1/2)^{t/3}<30$. Dividindo os dois lados por $640$, isolamos a potência: $(1/2)^{t/3}<30/640=3/64$. Repare que só entrou a razão entre o limiar e o valor inicial, como nas equações logarítmicas.

Passo dois: aplique logaritmo na base dois, que desfaz a potência de base um meio com elegância. Como $\log_2(1/2)=-1$, o lado esquerdo vira $-t/3$. O lado direito é $\log_2 3-\log_2 64=\log_2 3-6$. A inequação fica $-t/3<\log_2 3-6$. Multiplicando por menos três, o sentido inverte: $t>18-3\log_2 3$. Com $\log_2 3\approx1{,}585$, a fronteira é $t>18-4{,}755=13{,}245$ horas, aproximadamente.

Passo três: interprete os inteiros. O primeiro horário inteiro posterior à fronteira é catorze horas; o maior horário inteiro em que a quantidade ainda é de pelo menos trinta é treze horas. Uma única fronteira gera duas respostas vizinhas, conforme a pergunta: o desenho típico das alternativas do ENEM.

Passo quatro: confira substituindo. Em $t=13$, $Q(13)=640\cdot2^{-13/3}\approx31{,}7$, acima de trinta. Em $t=14$, $Q(14)=640\cdot2^{-14/3}\approx25{,}2$, abaixo de trinta. A conferência confirma os dois inteiros e também o sentido da desigualdade: tempos maiores correspondem a quantidades menores, como manda o decaimento.

Síntese para revisão ativa: traduza as palavras para o sinal, isole a potência, respeite a inversão quando a base ou o logaritmo for menor que um ou negativo, intersecte com o domínio e converta a fronteira em inteiro conforme a pergunta. Explique cada frase com um exemplo próprio.

## Pontos-chave

- Limiar é intervalo: “pelo menos” é maior ou igual, “no máximo” é menor ou igual, “superar” e “ficar abaixo” são estritos.
- Base maior que um mantém a ordem entre logaritmandos; base entre zero e um inverte a ordem.
- No decaimento, dividir por $\log b$ negativo inverte a desigualdade; teste o instante inicial para conferir o sentido.
- Isole a potência antes de logaritmar e confira a viabilidade em relação à assíntota do modelo.
- Primeiro inteiro que atinge o limiar pede teto da fronteira; maior inteiro que ainda não ultrapassa pede piso; fronteira inteira com sinal estrito empurra a resposta um inteiro além.
- Contar inteiros no intervalo exige identificar o menor e o maior inteiro válidos e usar maior menos menor mais um.
- Intersecte sempre com o domínio: logaritmando positivo, base positiva e diferente de um; em base variável, separe os casos maior que um e entre zero e um.
- No pH, limiar menor significa concentração maior: $\text{pH}\leq k$ equivale a $[H^+]\geq10^{-k}$.

## Fontes

- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson et al. Fundamentos de Matemática Elementar. São Paulo: Atual.
- LIMA, Elon Lages et al. A Matemática do Ensino Médio. Rio de Janeiro: Sociedade Brasileira de Matemática.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
