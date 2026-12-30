# 6.2 - Progressão Geométrica: Definição e Termo Geral (Aprofundamento)

## 1. Intuição e Cenário Real

Uma cultura tem $100$ bactérias e dobra a cada hora: $100$, $200$, $400$, $800$, $1\,600$. Outra quantidade cresce somando $100$ por hora: $100$, $200$, $300$, $400$, $500$. Na primeira hora os dois crescimentos parecem iguais, mas logo se separam, porque dobrar significa somar uma parcela cada vez maior. Esse é o coração da **progressão geométrica**, ou PG: o crescimento é multiplicativo, proporcional ao valor atual. Juros compostos, população, decaimento radioativo, desvalorização percentual e compartilhamentos em cadeia seguem essa lógica.

Nesta parte, o aprofundamento está em dominar a definição com precisão: reconhecer uma PG mesmo com razão fracionária ou negativa, classificar o comportamento dos termos, usar o termo geral em qualquer direção, isto é, achar um termo, a razão, o primeiro termo ou a posição, e explorar propriedades como a média geométrica dos vizinhos e os termos equidistantes.

## 2. Fundamentos Básicos

Uma **progressão geométrica** é uma sequência em que cada termo, a partir do segundo, é o anterior multiplicado por uma constante $q$, chamada de **razão**. Em símbolos, $a_{n+1} = a_n \cdot q$ para todo $n \geq 1$. Se nenhum termo é zero, a razão também se obtém dividindo um termo pelo anterior: $q = \frac{a_{n+1}}{a_n}$, e esse quociente precisa ser o mesmo em todos os pares consecutivos. Na PG $5$, $15$, $45$, $135$, temos $\frac{15}{5} = \frac{45}{15} = \frac{135}{45} = 3$, logo $q = 3$. Já $2$, $6$, $18$, $30$ não é PG, pois os quocientes são $3$, $3$ e $\frac{5}{3}$: basta um par discordar para a sequência deixar de ser PG.

A diferença para a progressão aritmética é o teste inicial de qualquer questão: na PA, as **diferenças** entre termos consecutivos são constantes; na PG, os **quocientes** são constantes. Uma sequência pode não ser nenhuma das duas, como $1$, $2$, $4$, $7$, $11$, cujas diferenças crescem e cujos quocientes mudam.

O **termo geral** nasce de contar quantas multiplicações por $q$ separam $a_1$ de $a_n$. Temos $a_2 = a_1 \cdot q$, $a_3 = a_1 \cdot q^2$, $a_4 = a_1 \cdot q^3$ e, em geral,

$$a_n = a_1 \cdot q^{n-1}.$$

O expoente é $n - 1$, e não $n$, porque entre o primeiro e o enésimo termo há $n - 1$ saltos. Conferir com $n = 1$ protege do erro clássico: $a_1 \cdot q^{0} = a_1$, como deve ser. Na PG de $a_1 = 3$ e $q = 2$, o décimo termo é $a_{10} = 3 \cdot 2^{9} = 3 \cdot 512 = 1\,536$, sem precisar escrever os nove termos anteriores.

A classificação depende do sinal de $a_1$ e do valor de $q$ juntos. Com $a_1 > 0$ e $q > 1$, a PG é crescente, como $2$, $6$, $18$, $54$. Com $a_1 > 0$ e $0 < q < 1$, é decrescente e se aproxima de zero sem atingi-lo, como $80$, $40$, $20$, $10$. Com $q = 1$, é constante. Com $q < 0$, é **alternante** ou oscilante, pois os sinais trocam a cada termo, como $3$, $-6$, $12$, $-24$. Atenção ao caso com $a_1$ negativo: $-100$, $-50$, $-25$ é crescente, porque cada termo é maior que o anterior, embora os módulos diminuam; e $-2$, $-6$, $-18$ é decrescente. Classificar só olhando $q$, sem o sinal de $a_1$, é uma pegadinha frequente.

## 3. Aprofundamento Técnico e Mecanismos

Quando o primeiro termo não é dado, usa-se a relação entre dois termos quaisquer: $a_m = a_k \cdot q^{m-k}$. Ela diz que, para ir da posição $k$ à posição $m$, multiplica-se por $q$ um total de $m - k$ vezes. Se $a_3 = 12$ e $a_6 = 96$, então $96 = 12 \cdot q^{3}$, ou seja, $q^{3} = 8$ e $q = 2$; daí $a_1 = \frac{12}{2^{2}} = 3$. Dividir os dois termos dados é o gesto central: o quociente elimina $a_1$ e entrega uma potência pura de $q$.

O sinal de $q$ exige cuidado quando o expoente é par. Se $a_2 = 6$ e $a_4 = 54$, então $q^{2} = \frac{54}{6} = 9$ e $q = 3$ ou $q = -3$, gerando PGs diferentes: $2$, $6$, $18$, $54$ ou $-2$, $6$, $-18$, $54$. Se o enunciado não impõe termos positivos, as duas respostas valem. Já com expoente ímpar, como $q^{3} = -8$, a raiz real é única: $q = -2$.

A fórmula também anda para trás: dado um valor, descobre-se a posição. Na PG $8$, $24$, $72$, $\ldots$, em que posição está $1\,944$? De $1\,944 = 8 \cdot 3^{n-1}$ vem $3^{n-1} = 243 = 3^{5}$, logo $n - 1 = 5$ e $n = 6$. Reconhecer potências de $2$, $3$ e $5$ de memória acelera muito esse tipo de questão; quando a potência não é exata, a pergunta costuma ser de desigualdade, como o primeiro termo que ultrapassa certo valor, resolvida testando expoentes vizinhos.

![Gráfico em fundo escuro comparando uma progressão geométrica que dobra a cada passo com uma progressão aritmética de acréscimos constantes, mostrando a curva da PG se afastando rapidamente](images/progressao-geometrica.webp)

Duas propriedades encurtam contas. Primeira: cada termo é a **média geométrica** dos vizinhos, pois $a_k^{2} = a_{k-1} \cdot a_{k+1}$. Entre $4$ e $36$, o termo do meio $x$ satisfaz $x^{2} = 144$, logo $x = 12$ ou $x = -12$. Segunda: numa PG finita, o produto de termos **equidistantes** dos extremos é constante e igual ao produto dos extremos; numa PG de nove termos, $a_2 \cdot a_8 = a_3 \cdot a_7 = a_5^{2}$. Por isso, três termos consecutivos em PG costumam ser escritos como $\frac{x}{q}$, $x$ e $xq$: o produto dos três vira $x^{3}$, e problemas com produto dado se resolvem de imediato.

Inserir meios geométricos entre dois valores é construir uma PG com extremos conhecidos. Inserir três meios positivos entre $2$ e $162$ cria uma PG de cinco termos com $162 = 2 \cdot q^{4}$, donde $q^{4} = 81$ e, sendo os meios positivos, $q = 3$: a PG é $2$, $6$, $18$, $54$, $162$. Repare que três meios inseridos significam quatro saltos, não três.

Nos contextos de porcentagem, a razão traduz a taxa: crescer $20\%$ por período significa multiplicar por $1{,}20$; perder $15\%$ significa multiplicar por $0{,}85$; cair à metade é $q = 0{,}5$. Um capital de R\$ $5\,000$ a $20\%$ ao ano vale, após três anos, $5\,000 \cdot 1{,}2^{3} = 5\,000 \cdot 1{,}728 = 8\,640$ reais. O ponto delicado é contar os saltos: o valor inicial é o termo antes de qualquer período, e após $t$ períodos o expoente é $t$, mesmo que, numerando a partir de $a_1$, esse valor seja o termo $a_{t+1}$.

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM raramente pede a fórmula isolada; ele esconde a PG num fenômeno: dobradura de papel, área que se reduz a cada etapa, população que cresce a uma taxa, medicamento que perde metade do efeito, vírus que se espalha. O trabalho é traduzir o texto para $a_1$ e $q$, decidir quantos saltos a pergunta envolve e só então calcular. Muitas questões nem exigem o termo geral completo: basta perceber o padrão multiplicativo e contar etapas.

As pegadinhas mais comuns são estas. Usar expoente $n$ em vez de $n - 1$. Confundir o valor inicial com o primeiro termo após um período, errando a contagem de saltos em juros e populações. Tratar crescimento percentual como soma fixa, montando uma PA onde há PG. Esquecer a raiz negativa quando $q$ sai de uma potência par. Classificar a PG só pela razão, ignorando o sinal de $a_1$. Achar que razão fracionária entre $0$ e $1$ faz os termos chegarem a zero, quando eles apenas se aproximam dele. E confundir a razão entre comprimentos com a razão entre áreas: se o lado cai à metade, a área cai a um quarto, e a razão da PG das áreas é o quadrado da razão dos lados.

Diante de uma questão, o roteiro é curto: identifique o que se repete multiplicativamente, monte $q$ a partir da taxa ou de dois termos, conte os saltos com calma e confira o resultado no primeiro passo, substituindo $n = 1$ ou testando o segundo termo.

## 5. Exemplo Resolvido Passo a Passo

Uma PG tem $a_4 = 54$ e $a_7 = 1\,458$. Determine a razão, o primeiro termo e o décimo termo.

Passo um, a razão. Pela relação entre dois termos, $a_7 = a_4 \cdot q^{7-4}$, ou seja, $1\,458 = 54 \cdot q^{3}$. Dividindo, $q^{3} = \frac{1\,458}{54} = 27$, logo $q = 3$, raiz real única por ser expoente ímpar.

Passo dois, o primeiro termo. De $a_4 = a_1 \cdot q^{3}$ vem $54 = a_1 \cdot 27$, portanto $a_1 = 2$. A PG começa $2$, $6$, $18$, $54$, $162$, $486$, $1\,458$, e os dois dados conferem nas posições certas.

Passo três, o décimo termo. Pelo termo geral, $a_{10} = 2 \cdot 3^{9} = 2 \cdot 19\,683 = 39\,366$. Também daria para partir de $a_7$: $a_{10} = 1\,458 \cdot 3^{3} = 1\,458 \cdot 27 = 39\,366$, o mesmo valor, como a relação entre termos garante.

## Pontos-chave

- PG é a sequência em que cada termo é o anterior multiplicado pela razão constante $q$; na PA, o que é constante é a diferença.
- A razão se obtém dividindo um termo pelo anterior, e o quociente precisa ser igual em todos os pares consecutivos.
- O termo geral é $a_n = a_1 \cdot q^{n-1}$; o expoente conta os saltos entre o primeiro e o enésimo termo.
- Entre dois termos quaisquer vale $a_m = a_k \cdot q^{m-k}$; dividir os termos dados elimina $a_1$ e isola uma potência de $q$.
- Se $q$ sai de potência par, há duas raízes reais possíveis, positiva e negativa, salvo imposição contrária do enunciado.
- A classificação depende de $q$ e do sinal de $a_1$ juntos; $q < 0$ gera PG alternante, e $0 < q < 1$ com $a_1 > 0$ aproxima os termos de zero sem atingi-lo.
- Cada termo é a média geométrica dos vizinhos: $a_k^{2} = a_{k-1} \cdot a_{k+1}$.
- Numa PG finita, o produto de termos equidistantes dos extremos é constante; três termos consecutivos se escrevem $\frac{x}{q}$, $x$, $xq$.
- Crescer a uma taxa $i$ por período é PG de razão $1 + i$; perder a uma taxa $i$ é razão $1 - i$.
- Inserir $k$ meios geométricos entre dois valores cria $k + 1$ saltos; conte os saltos, não os meios.

## Fontes

- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson et al. Fundamentos de Matemática Elementar: Sequências, Matrizes, Determinantes e Sistemas. São Paulo: Atual.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
