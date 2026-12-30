# 6.3 - Progressão Geométrica: Definição e Termo Geral (Avançado)

## 1. Intuição e Cenário Real

Uma cultura de bactérias dobra a cada três horas, um capital rende juros sobre o saldo acumulado, um carro perde uma fração fixa do seu valor a cada ano e uma figura repetida dentro de outra encolhe sempre na mesma proporção. Em todos esses cenários, o que se repete não é um acréscimo fixo, e sim um **fator fixo**: cada valor nasce do anterior multiplicado pelo mesmo número. Essa é a alma da progressão geométrica, a PG.

A diferença para a progressão aritmética é decisiva. Na PA, os saltos entre termos consecutivos são iguais e o crescimento é linear; na PG, os saltos crescem ou encolhem junto com os próprios termos, e o crescimento é exponencial. Por isso uma PG de razão dois parece lenta no começo e explode depois: três, seis, doze, vinte e quatro, quarenta e oito. Quem lê a questão do ENEM procurando uma diferença constante onde existe uma taxa constante perde o problema inteiro. Nesta parte avançada, o foco são as armadilhas: o expoente que conta saltos e não termos, a razão que pode ter dois sinais, o instante inicial que não é o primeiro termo e a área que encolhe com o quadrado do fator do lado.

## 2. Fundamentos Básicos

Uma sequência é uma **progressão geométrica** quando cada termo, a partir do segundo, é o anterior multiplicado por uma constante $q$, chamada **razão** da PG:

$$a_{n+1}=q\cdot a_n\qquad\text{e, se }a_n\neq0,\qquad q=\frac{a_{n+1}}{a_n}$$

Para testar se uma sequência é PG, divida cada termo pelo anterior e confira se o quociente é sempre o mesmo; um único quociente diferente já destrói a PG. Como cada passo multiplica por $q$, chegar do primeiro termo ao termo de posição $n$ exige $n-1$ multiplicações, e daí nasce o **termo geral**:

$$a_n=a_1\cdot q^{\,n-1}$$

O expoente é $n-1$ porque ele conta os saltos entre o primeiro termo e o termo procurado, e não a posição dele. O décimo termo usa nove multiplicações; quem usa dez encontra, na verdade, o décimo primeiro termo.

A classificação depende da razão e do sinal do primeiro termo. Com $a_1$ positivo e $q>1$, a PG é crescente e acelera; com $a_1$ positivo e $0<q<1$, ela é decrescente e se aproxima de zero sem nunca chegar a zero. Com $q=1$, a PG é constante. Com $q<0$, os sinais alternam a cada termo e a PG é oscilante: termos de posição ímpar têm o sinal de $a_1$ e os de posição par têm o sinal contrário. E atenção ao caso que o ENEM adora: se $a_1$ é negativo e $0<q<1$, os termos sobem em direção a zero, como em menos trinta e dois, menos dezesseis, menos oito, e a PG é crescente, embora a razão seja menor que um. Razão menor que um só garante encolhimento do módulo, não queda dos valores.

## 3. Aprofundamento Técnico e Mecanismos

O primeiro mecanismo é relacionar **dois termos quaisquer**, sem voltar ao primeiro termo. Do termo de posição $k$ ao termo de posição $n$ há $n-k$ saltos, logo:

$$a_n=a_k\cdot q^{\,n-k}\qquad\text{e}\qquad q^{\,n-k}=\frac{a_n}{a_k}$$

Essa forma resolve questões em que o enunciado entrega, por exemplo, o quarto e o nono termos: a diferença de índices vira o expoente da razão. Ao extrair a raiz para achar $q$, surge a pegadinha do sinal: se o expoente $n-k$ é par, a razão pode ser positiva ou negativa, e as duas PGs são válidas até que outra condição elimine uma delas; se o expoente é ímpar, o sinal da razão fica determinado pelo sinal do quociente entre os termos.

O segundo mecanismo é a **média geométrica dos vizinhos**: cada termo interno é, em módulo, a raiz quadrada do produto dos vizinhos, ou seja, $a_k^2=a_{k-1}\cdot a_{k+1}$. Disso decorre que o produto de dois termos equidistantes de um mesmo centro é constante e igual ao quadrado do termo central. Para três termos consecutivos, a representação esperta é escrever $\frac{x}{q}$, $x$ e $xq$, pois o produto dos três vira $x^3$ e o termo central aparece direto. Inserir meios geométricos entre dois extremos é o mesmo raciocínio: inserir três meios entre o primeiro e o último cria uma PG de cinco termos, com quatro saltos entre os extremos.

![Barras de uma PG crescente de razão dois ao lado de barras de uma PG decrescente de razão um meio, sobre fundo escuro](images/progressao-geometrica.webp)

O terceiro mecanismo é traduzir **porcentagem para razão**. Aumentar vinte por cento a cada período significa multiplicar por $1{,}20$, e não por $0{,}20$; perder vinte por cento a cada período significa multiplicar por $0{,}80$. Em geral, taxa de crescimento $i$ por período dá $q=1+i$, e taxa de perda $i$ dá $q=1-i$. Juros compostos, depreciação, meia-vida e crescimento populacional são PGs disfarçadas com essa tradução.

O quarto mecanismo é o **instante inicial**. Se um valor inicial é dado no tempo zero e a pergunta é o valor após $t$ períodos, o expoente é $t$, pois já houve $t$ multiplicações: o valor é o inicial vezes $q^t$. A fórmula com $n-1$ vale quando o dado inicial ocupa a posição um da sequência. Confundir os dois enquadramentos desloca a resposta por um fator $q$ inteiro, e as alternativas do ENEM trazem exatamente esse valor deslocado.

O quinto mecanismo é a **escala geométrica**: se o lado de uma figura é multiplicado por um fator $k$ a cada etapa, a área é multiplicada por $k^2$ e o volume por $k^3$. Lado reduzido à metade gera áreas em PG de razão um quarto, como nas figuras repetidas em tamanhos decrescentes. Por fim, encontrar a posição $n$ de um termo conhecido transforma o termo geral numa equação exponencial: isola-se a potência de $q$ e igualam-se os expoentes, lembrando de somar um ao expoente encontrado para obter a posição.

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM cobra PG em crescimento de bactérias e de população, juros compostos, depreciação de bens, dosagem de medicamento que cai pela metade, áreas de figuras encaixadas e sequências numéricas puras. A leitura correta começa por duas perguntas: o que se repete é uma soma ou um fator, e o valor inicial é o primeiro termo ou o valor no tempo zero?

A pegadinha mais frequente é o **expoente deslocado**. Dobrar a cada três horas durante doze horas são quatro duplicações, e não doze; o expoente conta períodos completos, não o número que aparece no relógio. Na mesma família, um capital aplicado hoje e resgatado daqui a três anos rendeu três vezes, com expoente três, embora a sequência dos saldos anuais tenha o saldo inicial como posição um e o resgate como posição quatro.

Outra pegadinha é trocar a **média geométrica pela aritmética**: entre quatro e trinta e seis, o termo central de uma PG positiva é doze, e não vinte. Há ainda o **sinal esquecido da razão**: de $q^4=81$ saem $q=3$ e $q=-3$, e descartar o negativo sem justificativa pode eliminar metade da resposta. Some a isso a classificação apressada, que chama de decrescente toda PG com razão entre zero e um mesmo com primeiro termo negativo, e a tradução errada de porcentagem, que usa $0{,}20$ onde deveria usar $1{,}20$. Por fim, desconfie de sequências que parecem PG nos três primeiros termos: a razão precisa se manter em todos os saltos, inclusive no último.

## 5. Exemplo Resolvido Passo a Passo

Numa PG real, o segundo termo vale seis e o sexto termo vale quatrocentos e oitenta e seis. Determine as possíveis razões, o quarto termo e os possíveis valores do sétimo termo.

Passo um: relacione os dois termos conhecidos. Do segundo ao sexto termo há quatro saltos, então $a_6=a_2\cdot q^4$, isto é, $486=6\cdot q^4$, donde $q^4=81$.

Passo dois: extraia a raiz com cuidado. Como o expoente é par, há duas razões reais possíveis: $q=3$ ou $q=-3$. Nenhuma condição do enunciado elimina uma delas, portanto as duas PGs existem: uma crescente de termos positivos e outra oscilante.

Passo três: calcule o quarto termo a partir do segundo, com dois saltos: $a_4=a_2\cdot q^2=6\cdot9=54$. Repare que o quadrado apaga o sinal da razão, então o quarto termo é o mesmo nas duas PGs. É o produto dos equidistantes em ação: o quarto termo é o centro entre o segundo e o sexto.

Passo quatro: calcule o sétimo termo, um salto depois do sexto: $a_7=a_6\cdot q=486\cdot3=1458$ na PG de razão positiva, ou $a_7=486\cdot(-3)=-1458$ na PG oscilante. Aqui o sinal sobrevive, e a resposta completa traz os dois valores.

Síntese para revisão ativa: o expoente conta saltos, a razão entre termos distantes pede raiz com atenção ao sinal, porcentagem vira fator somando ou subtraindo de um, e o tempo zero muda o expoente. Explique cada frase com um exemplo próprio antes de passar aos exercícios.

## Pontos-chave

- PG é a sequência em que cada termo é o anterior multiplicado pela razão constante $q$; na PA soma-se, na PG multiplica-se.
- Termo geral: $a_n=a_1\cdot q^{\,n-1}$, com expoente igual ao número de saltos desde o primeiro termo.
- Dois termos quaisquer se relacionam por $a_n=a_k\cdot q^{\,n-k}$; a diferença de índices é o expoente.
- Ao achar a razão por raiz de expoente par, considere os dois sinais; expoente ímpar fixa o sinal.
- Cada termo interno satisfaz $a_k^2=a_{k-1}\cdot a_{k+1}$; três termos consecutivos se escrevem $\frac{x}{q}$, $x$, $xq$.
- Crescimento de taxa $i$ por período dá $q=1+i$; perda de taxa $i$ dá $q=1-i$.
- Valor no tempo zero após $t$ períodos usa expoente $t$; primeiro termo na posição $n$ usa expoente $n-1$.
- Lado multiplicado por $k$ implica área multiplicada por $k^2$ e volume por $k^3$ a cada etapa.
- Com $a_1$ negativo e $0<q<1$, a PG é crescente em direção a zero; com $q<0$, ela é oscilante.

## Fontes

- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson et al. Fundamentos de Matemática Elementar. São Paulo: Atual.
- LIMA, Elon Lages et al. A Matemática do Ensino Médio. Rio de Janeiro: Sociedade Brasileira de Matemática.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
