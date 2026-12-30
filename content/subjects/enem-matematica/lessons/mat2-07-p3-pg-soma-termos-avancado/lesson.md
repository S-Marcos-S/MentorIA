# 7.3 - Progressão Geométrica: Soma dos Termos (Avançado)

## 1. Intuição e Cenário Real

Depositar o mesmo valor todo mês numa conta que rende juros, somar as áreas de quadrados cada vez menores desenhados dentro de um quadrado maior, totalizar a distância percorrida por uma bola que quica sempre até uma fração da altura anterior e contar quantas pessoas já foram alcançadas por uma corrente de compartilhamentos que triplica a cada rodada: em todos esses cenários, a pergunta não é quanto vale um termo isolado, e sim quanto vale o **acumulado**. É para isso que serve a soma dos termos de uma progressão geométrica.

A intuição central é que somar uma PG não exige somar parcela por parcela. Como cada termo é o anterior multiplicado pela razão $q$, a soma inteira tem uma estrutura que se comprime numa fórmula curta. E há um fenômeno ainda mais surpreendente: quando os termos encolhem rápido o bastante, somar infinitas parcelas produz um total finito. Uma bola que sobe metade da altura anterior a cada quique percorre uma distância total bem definida, mesmo quicando para sempre no modelo matemático. Nesta parte avançada, o foco são as armadilhas do ENEM: o expoente da soma que não é o mesmo do termo geral, o sinal trocado ao mudar a forma da fórmula, a soma de um trecho que não começa no primeiro termo, a primeira queda da bola que não deve ser dobrada e a soma infinita aplicada onde ela não converge.

## 2. Fundamentos Básicos

Chamamos de $S_n$ a soma dos $n$ primeiros termos de uma PG de primeiro termo $a_1$ e razão $q$. Multiplicando essa soma por $q$, cada parcela vira a parcela seguinte, e ao subtrair as duas somas quase tudo se cancela, restando apenas as pontas. Desse cancelamento nasce a **fórmula da soma finita**, válida para $q\neq1$:

$$S_n=a_1\cdot\frac{q^{\,n}-1}{q-1}=a_1\cdot\frac{1-q^{\,n}}{1-q}$$

As duas formas são equivalentes, pois numerador e denominador trocam de sinal ao mesmo tempo. A pegadinha é misturar as metades: usar $q^n-1$ sobre $1-q$, ou $1-q^n$ sobre $q-1$, inverte o sinal do resultado. Escolha uma forma e use o par completo. Quando $q>1$, a primeira forma evita números negativos; quando $0<q<1$, a segunda costuma ser mais confortável.

Repare no expoente: na soma, ele é $n$, e não $n-1$. No termo geral, o expoente conta os saltos até o termo procurado; na soma, o cancelamento deixa aparecer $a_1q^n$, um passo além do último termo somado. Trocar $q^n$ por $q^{n-1}$ é o erro mais frequente, e as alternativas da prova trazem exatamente o valor produzido por esse deslize. Confira sempre com um caso pequeno: somar três termos de razão dois a partir de três dá três mais seis mais doze, ou seja, vinte e um, e a fórmula entrega $3\cdot\frac{2^3-1}{2-1}=21$.

Se $q=1$, a PG é constante e a fórmula quebra por divisão por zero; nesse caso, a soma é simplesmente $S_n=n\cdot a_1$. Outro fato básico que resolve muitas questões é recuperar um termo a partir das somas: como $S_n$ é $S_{n-1}$ mais o termo $a_n$, vale $a_n=S_n-S_{n-1}$. Se uma questão entrega a soma em função de $n$, subtrair somas consecutivas revela os termos e, com eles, a razão.

## 3. Aprofundamento Técnico e Mecanismos

O primeiro mecanismo é a **soma de um trecho** que não começa no primeiro termo, como somar do quarto ao sétimo termo. Há dois caminhos equivalentes: subtrair somas desde o início, fazendo $S_7-S_3$, ou tratar o trecho como uma PG nova cujo primeiro termo é $a_4$, mantendo a mesma razão e contando quantos termos o trecho tem. O erro clássico é subtrair $S_4$ em vez de $S_3$, apagando um termo que deveria entrar, ou contar os termos do trecho como a diferença dos índices sem somar um: do quarto ao sétimo são quatro termos, não três.

![Somas parciais de uma PG de razão um meio se aproximando de um limite, ao lado das somas parciais crescentes de uma PG de razão dois, sobre fundo escuro](images/soma-pg.webp)

O segundo mecanismo é a **soma infinita**. Se a razão satisfaz $-1<q<1$, as potências $q^n$ tendem a zero quando $n$ cresce, e a soma de todos os termos converge para:

$$S_\infty=\frac{a_1}{1-q}\qquad\text{para }-1<q<1$$

A condição faz parte da fórmula. Com $q=1$, a soma cresce sem parar; com $q=-1$, ela oscila entre dois valores e nunca se fixa; com $|q|>1$, os termos explodem em módulo. Aplicar $a_1/(1-q)$ fora do intervalo produz um número qualquer, sem significado, e o ENEM coloca esse número entre as alternativas. Atenção também ao sinal: com razão negativa dentro do intervalo, o denominador $1-q$ fica maior que um, como em oito, menos quatro, dois, cuja soma infinita é $8/(1+0{,}5)=16/3$, menor que o primeiro termo.

O terceiro mecanismo é a **cauda da soma infinita**: o que falta somar depois dos $n$ primeiros termos é, ele próprio, uma PG infinita que começa em $a_{n+1}$, logo vale $a_{n+1}/(1-q)$. Isso responde perguntas do tipo quanto ainda falta para atingir o limite, sem calcular soma por soma. A dízima periódica é uma aplicação direta: $0{,}2727\ldots$ é a soma de $0{,}27$ com $0{,}0027$ e assim por diante, uma PG de razão $0{,}01$, e o total é $0{,}27/(1-0{,}01)=27/99=3/11$.

O quarto mecanismo envolve **depósitos periódicos e metas**. Depositar um valor fixo ao fim de cada mês, com rendimento mensal, gera saldos que formam uma PG, e o montante é a soma dessa PG; a pegadinha é decidir se o primeiro depósito já rendeu ou acabou de entrar, pois isso desloca todos os expoentes. Quando a pergunta é em quantos períodos a soma ultrapassa uma meta, monta-se a inequação com $S_n$, isola-se a potência $q^n$ e testa-se o menor inteiro que satisfaz a desigualdade, porque $n$ precisa ser inteiro e a igualdade exata quase nunca acontece. Com razão negativa e soma finita, a paridade de $n$ muda o sinal de $q^n$, então somas com número par e ímpar de termos se comportam de maneiras bem diferentes: confira a paridade antes de concluir qualquer coisa sobre o sinal do total.

Por fim, em figuras encaixadas, quem forma a PG é a grandeza pedida, não necessariamente o lado. Se o lado cai à metade a cada etapa, as áreas têm razão um quarto e os volumes, razão um oitavo. Somar áreas usando a razão do lado é a armadilha geométrica clássica dessa família de questões.

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM cobra a soma da PG em aplicações financeiras com depósitos mensais, áreas e perímetros de figuras repetidas em escala, distância total de objetos que quicam ou decaem, crescimento acumulado de populações e de compartilhamentos, e sequências numéricas puras em que a soma é dada e pede-se a razão ou um termo. A leitura correta começa por três perguntas: a soma é finita ou infinita, ela começa no primeiro termo ou num trecho, e a razão está no intervalo de convergência?

A pegadinha mais frequente é o **expoente trocado**: usar $q^{n-1}$ na fórmula da soma, por contaminação do termo geral. Logo atrás vem o **sinal misturado**, ao combinar o numerador de uma forma da fórmula com o denominador da outra. Há ainda a **contagem do trecho**, que esquece de somar um ao contar os termos entre dois índices, e a subtração de somas que apaga o primeiro termo do trecho.

Na soma infinita, as armadilhas são aplicar a fórmula com razão fora do intervalo entre menos um e um, esquecer que razão negativa aumenta o denominador e, no problema da bola, dobrar também a primeira queda: a bola cai uma vez da altura inicial e só depois sobe e desce em pares iguais. Em finanças, o deslize é tratar o depósito inicial como se já tivesse rendido um período, ou o contrário. E desconfie de metas com igualdade perfeita: em geral a soma salta por cima da meta entre um período e outro, e a resposta é o primeiro inteiro que ultrapassa o valor pedido, não o expoente exato de uma equação.

## 5. Exemplo Resolvido Passo a Passo

Uma bola é solta de uma altura de vinte metros. A cada quique, ela sobe até três quintos da altura de onde caiu. Determine a distância total percorrida pela bola até parar, no modelo ideal em que ela quica indefinidamente.

Passo um: separe a primeira queda das subidas e descidas seguintes. A bola desce vinte metros uma única vez. Depois do primeiro quique, ela sobe até $20\cdot\frac{3}{5}=12$ metros e desce os mesmos doze metros; no quique seguinte, sobe e desce $12\cdot\frac{3}{5}=7{,}2$ metros, e assim por diante.

Passo dois: reconheça a PG das alturas de subida: doze, sete vírgula dois, e cada termo é o anterior multiplicado por três quintos. Como a razão está entre zero e um, a soma infinita das subidas converge para $12/(1-\frac{3}{5})=12/\frac{2}{5}=30$ metros.

Passo três: monte o total com cuidado. A distância é a primeira queda, mais duas vezes a soma das subidas, pois cada subida tem uma descida correspondente de mesmo tamanho: $20+2\cdot30=80$ metros.

Passo quatro: confira as pegadinhas. Dobrar também a primeira queda daria cem metros, e esquecer as descidas daria cinquenta; os dois valores aparecem como alternativas em questões desse tipo. A resposta correta é oitenta metros.

Síntese para revisão ativa: na soma finita o expoente é $n$, numerador e denominador trocam de sinal juntos, trecho se soma subtraindo somas ou recomeçando a PG no termo inicial do trecho, e soma infinita só existe com razão entre menos um e um. Explique cada frase com um exemplo próprio antes de passar aos exercícios.

## Pontos-chave

- Soma finita, para $q\neq1$: $S_n=a_1\cdot\frac{q^{\,n}-1}{q-1}=a_1\cdot\frac{1-q^{\,n}}{1-q}$, com numerador e denominador do mesmo par.
- O expoente da soma é $n$, não $n-1$; o $n-1$ pertence ao termo geral.
- Se $q=1$, a PG é constante e $S_n=n\cdot a_1$.
- Um termo se recupera das somas por $a_n=S_n-S_{n-1}$.
- Soma de um trecho: subtraia as somas desde o início ou recomece a PG no primeiro termo do trecho, contando os termos com o mais um.
- Soma infinita só converge para $-1<q<1$, e vale $S_\infty=\frac{a_1}{1-q}$; fora do intervalo, a fórmula não se aplica.
- A cauda depois de $n$ termos vale $\frac{a_{n+1}}{1-q}$, e a dízima periódica é uma soma infinita de razão potência de um décimo.
- Na bola que quica, a primeira queda entra uma vez; subidas e descidas seguintes entram em dobro.
- Lado multiplicado por $k$ implica área em PG de razão $k^2$ e volume de razão $k^3$; some a grandeza pedida, não o lado.
- Em metas de soma, isole $q^n$ e tome o menor inteiro que ultrapassa o valor pedido.

## Fontes

- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson et al. Fundamentos de Matemática Elementar. São Paulo: Atual.
- LIMA, Elon Lages et al. A Matemática do Ensino Médio. Rio de Janeiro: Sociedade Brasileira de Matemática.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
