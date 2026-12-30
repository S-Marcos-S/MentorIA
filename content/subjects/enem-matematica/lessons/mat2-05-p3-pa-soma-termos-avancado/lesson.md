# 5.3 - Progressão Aritmética: Soma dos Termos (Avançado)

## 1. Intuição e Cenário Real

Um teatro tem catorze poltronas na primeira fileira e três a mais em cada fileira seguinte. Perguntar quantas poltronas há na décima fileira é uma pergunta sobre um **termo** da progressão. Perguntar quantas poltronas o teatro comporta ao todo é uma pergunta sobre a **soma** dos termos. O ENEM mistura as duas o tempo todo: produção de cada ano e produção acumulada no período, depósito de cada mês e total guardado, questões resolvidas no dia e total resolvido no plano de estudos.

Neste nível avançado, a fórmula da soma é só o ponto de partida. As questões difíceis escondem a quantidade de termos, pedem a soma de um trecho do meio, dão a soma para descobrir a razão, exigem atingir uma meta sem fechar a conta exata ou fazem a progressão decrescer até os termos ficarem negativos. Quem apenas substitui números na fórmula acerta o caminho e erra a contagem, o sinal ou a interpretação do resultado.

## 2. Fundamentos Básicos

Numa progressão aritmética de primeiro termo $a_1$ e razão $r$, o termo de posição $n$ é $a_n=a_1+(n-1)r$. Repare no $n-1$: para sair do primeiro termo e chegar ao de posição $n$, damos $n-1$ saltos de tamanho $r$. Esse menos um é a pegadinha mais antiga do tema e reaparece em todas as contagens desta aula.

A soma dos $n$ primeiros termos é $S_n=\frac{n(a_1+a_n)}{2}$. A ideia é o pareamento de Gauss: o primeiro termo somado ao último dá o mesmo que o segundo somado ao penúltimo, e assim por diante. Cada par de termos **equidistantes** dos extremos soma $a_1+a_n$, e há $n/2$ pares. Equivalentemente, a soma é a quantidade de termos multiplicada pela **média** deles, e a média de uma PA é a média dos extremos: $\frac{a_1+a_n}{2}$.

Substituindo o termo geral na soma, obtemos a forma em função da razão: $S_n=\frac{n}{2}[2a_1+(n-1)r]$. Ela mostra que $S_n$, visto como função de $n$, é uma função quadrática sem termo constante. Isso explica por que descobrir $n$ a partir da soma costuma cair numa equação do segundo grau, com uma raiz que deve ser descartada por ser negativa ou não inteira.

Quando $n$ é ímpar, existe um termo central, e ele é exatamente a média da progressão. Assim, a soma de nove termos é nove vezes o quinto termo. Quando $n$ é par, não há termo central, mas qualquer par equidistante fornece a mesma média.

## 3. Aprofundamento Técnico e Mecanismos

O primeiro mecanismo é **contar os termos sem errar o extremo**. Se os termos vão de $a_1$ até $a_n$ com razão $r$, então $n=\frac{a_n-a_1}{r}+1$. O mais um final devolve o termo inicial à contagem. Ele decide questões de múltiplos num intervalo, de anos de um período e de fileiras entre a primeira e a última. De dois mil e doze a dois mil e vinte e um, inclusive, são dez anos, e não nove: a diferença entre os anos conta os intervalos, não os anos.

O segundo mecanismo é **somar um trecho do meio**. Para somar do termo de posição $k+1$ até o de posição $m$, use $S_m-S_k$, ou recomece a progressão no primeiro termo do trecho, contando $m-k$ termos. As duas vias devem concordar. O erro clássico é contar $m-(k+1)$ termos, esquecendo um dos extremos do trecho. Na direção inversa, um termo isolado se recupera das somas acumuladas: $a_n=S_n-S_{n-1}$. Se o enunciado dá $S_n$ como expressão quadrática, por exemplo $S_n=3n^2+5n$, então $a_1=S_1=8$ e cada termo seguinte sai da diferença entre somas consecutivas, revelando uma PA de razão seis.

O terceiro mecanismo é **usar pares equidistantes sem conhecer os extremos**. Numa PA de catorze termos, $a_3+a_{12}=a_1+a_{14}$, porque as posições somam o mesmo total. Logo, se o enunciado informa a soma de um par equidistante qualquer, a soma total sai direto: metade da quantidade de termos vezes esse valor. Não é preciso descobrir $a_1$ nem $r$.

![Barras de uma progressão aritmética crescente com pares equidistantes de mesma soma e a fórmula da soma dos termos](images/pa-soma-termos.webp)

O quarto mecanismo é **resolver para $n$ e interpretar a raiz**. Como $S_n$ é quadrática em $n$, igualar a soma a uma meta gera duas raízes; só serve a positiva e inteira. Se a meta é atingir **pelo menos** certo total, quase nunca a conta fecha exata: resolve-se a inequação, arredonda-se para cima até o próximo inteiro e confere-se o total real com esse $n$ e com $n-1$. Arredondar para o inteiro mais próximo é erro quando ele fica abaixo da meta.

O quinto mecanismo trata de **progressões decrescentes e do ponto de virada**. Enquanto os termos são positivos, a soma acumulada cresce; quando os termos passam a ser negativos, ela começa a diminuir. A soma máxima é atingida somando apenas os termos positivos, e um termo exatamente nulo não altera o total. Perguntas sobre lucro acumulado, estoque ou distância percorrida com velocidade diminuindo exploram esse máximo, e a alternativa errada costuma somar até o termo nulo ou incluir o primeiro termo negativo.

O sexto mecanismo é **interpolar meios aritméticos**. Inserir $k$ meios entre dois extremos cria uma PA com $k+2$ termos, e a razão é a diferença entre os extremos dividida por $k+1$ intervalos. Esquecer os extremos na contagem de termos é a pegadinha gêmea da contagem de anos.

As relações centrais desta aula são:

$$a_n=a_1+(n-1)r\qquad S_n=\frac{n(a_1+a_n)}{2}=\frac{n}{2}[2a_1+(n-1)r]$$

$$n=\frac{a_n-a_1}{r}+1\qquad a_n=S_n-S_{n-1}\qquad \text{soma do trecho}=S_m-S_k$$

$$a_p+a_q=a_1+a_n\ \text{se}\ p+q=n+1\qquad \text{média}=\frac{a_1+a_n}{2}$$

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM cobra a soma da PA em produção agrícola e industrial, consumo de água e energia, treinos, depósitos, fileiras de auditório, pilhas de objetos e planos de leitura. O enunciado raramente diz progressão aritmética: ele diz que a quantidade aumenta sempre o mesmo valor, e cabe a você reconhecer a PA, separar o termo de cada etapa do total acumulado e contar as etapas.

A pegadinha mais frequente é **confundir termo com soma**. Se a produção cresce seis toneladas por ano a partir de oitenta, a produção do décimo ano e a produção total dos dez anos são números bem diferentes, e as alternativas trazem os dois. Sublinhe se a pergunta pede o valor da etapa ou o acumulado do período.

A segunda é a **contagem inclusiva**: anos de um período, múltiplos entre dois extremos incluídos, termos de um trecho do meio e meios interpolados. Em todos esses casos, desenhe os extremos e conte intervalos mais um. A terceira é o **primeiro termo deslocado**: se o plano começa no segundo mês, ou a soma pedida começa no sexto termo, o $a_1$ da fórmula é o primeiro termo somado, e não o primeiro termo da progressão original.

Há ainda a **meta que não fecha**: atingir pelo menos novecentas poltronas pode exigir uma fileira a mais do que a raiz da equação sugere, e o total real passa da meta. E a **raiz estranha**: a equação do segundo grau entrega uma raiz negativa ou fracionária que aparece disfarçada entre as alternativas. Por fim, desconfie de somas parciais dadas no enunciado: $S_{10}$ e $S_{20}$ juntos determinam $a_1$ e $r$ por um sistema, e $S_n$ como expressão em $n$ esconde a PA inteira nas diferenças.

## 5. Exemplo Resolvido Passo a Passo

Um auditório será construído com catorze poltronas na primeira fileira e três poltronas a mais em cada fileira seguinte. O projeto exige capacidade de pelo menos novecentas poltronas. Determine o número mínimo de fileiras, a quantidade de poltronas da última fileira e a capacidade real do auditório.

Passo um: traduza o problema. As fileiras formam uma PA com $a_1=14$ e $r=3$. A última fileira, se houver $n$ fileiras, tem $a_n=14+(n-1)\cdot3=3n+11$ poltronas. A capacidade é a soma, não o último termo: $S_n=\frac{n(14+3n+11)}{2}=\frac{n(3n+25)}{2}$.

Passo dois: imponha a meta como inequação, porque o enunciado diz pelo menos. Queremos $\frac{n(3n+25)}{2}\geq900$, ou seja, $3n^2+25n-1800\geq0$. A raiz positiva da equação correspondente é aproximadamente vinte vírgula sete, pois o discriminante é $625+21600=22225$, cuja raiz quadrada é cerca de cento e quarenta e nove. Como $n$ conta fileiras, ele precisa ser inteiro e ficar acima da raiz: o mínimo candidato é vinte e uma fileiras. Arredondar para vinte, o inteiro mais próximo, deixaria o auditório abaixo da meta.

Passo três: confira os dois lados da fronteira. Com vinte fileiras, a última tem $3\cdot20+11=71$ poltronas e a capacidade é $\frac{20(14+71)}{2}=850$, abaixo das novecentas exigidas. Com vinte e uma fileiras, a última tem $3\cdot21+11=74$ poltronas e a capacidade é $\frac{21(14+74)}{2}=924$ poltronas. A meta é atingida com folga de vinte e quatro lugares, e essa folga é esperada: fileiras não se fracionam.

Passo quatro: faça a leitura final das três respostas. São vinte e uma fileiras, setenta e quatro poltronas na última e novecentas e vinte e quatro no total. Repare que cada número responde a uma pergunta diferente: quantidade de termos, último termo e soma. Misturar qualquer dois deles é exatamente a pegadinha que as alternativas exploram.

Síntese para revisão ativa: separe termo de soma, conte os extremos com o mais um, some trechos por diferença de acumuladas, use pares equidistantes quando os extremos faltarem e trate meta com inequação e conferência dos dois lados. Explique cada frase com um exemplo próprio.

## Pontos-chave

- A soma é quantidade de termos vezes a média dos extremos: $S_n=\frac{n(a_1+a_n)}{2}$, pelo pareamento de Gauss.
- Contar termos exige o mais um: $n=\frac{a_n-a_1}{r}+1$, valendo para anos, múltiplos e trechos inclusivos.
- Termo da etapa e total acumulado são respostas diferentes; sublinhe o que a pergunta pede.
- Soma de um trecho do meio é diferença de acumuladas, $S_m-S_k$, e um termo isolado é $a_n=S_n-S_{n-1}$.
- Pares equidistantes somam o mesmo: conhecido um par, a soma total sai sem descobrir $a_1$ nem $r$.
- Com quantidade ímpar de termos, a soma é $n$ vezes o termo central, que é a média da PA.
- Descobrir $n$ a partir da soma cai numa quadrática: descarte raiz negativa ou fracionária.
- Meta de pelo menos pede inequação, arredondamento para cima e conferência com $n$ e $n-1$.
- Em PA decrescente, a soma acumulada é máxima somando só os termos positivos; termo nulo não muda o total.
- Interpolar $k$ meios cria $k+2$ termos e $k+1$ intervalos entre os extremos.

## Fontes

- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson et al. Fundamentos de Matemática Elementar. São Paulo: Atual.
- LIMA, Elon Lages et al. A Matemática do Ensino Médio. Rio de Janeiro: Sociedade Brasileira de Matemática.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
