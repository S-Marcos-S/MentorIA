# 4.2 - Progressão Aritmética: Definição e Termo Geral (Aprofundamento)

## 1. Intuição e Cenário Real

Uma pessoa começa um treino correndo 12 minutos no primeiro dia e aumenta exatamente 3 minutos a cada dia: 12, 15, 18, 21, 24 e assim por diante. No décimo dia, ela corre 39 minutos, e não 42. A diferença importa: entre o primeiro e o décimo dia há nove aumentos, não dez. Quem multiplica a razão pela posição do termo, em vez de multiplicar pelo número de saltos, erra por exatamente uma razão, e esse é o erro mais comum em progressão aritmética.

Uma **progressão aritmética**, ou PA, é uma sequência em que cada termo, a partir do segundo, é o anterior somado a uma constante chamada **razão**, indicada por $r$. O aprofundamento está em usar a fórmula do termo geral ao contrário e de lado: achar a razão a partir de dois termos quaisquer, encontrar a posição de um valor, decidir se um número pertence à sequência e inserir termos entre dois extremos. A pergunta central é sempre a mesma: quantos saltos de tamanho $r$ separam um termo do outro?

## 2. Fundamentos Básicos

Na PA $(a_1, a_2, a_3, \ldots)$, a razão é a diferença entre termos consecutivos: $r = a_2 - a_1 = a_3 - a_2 = \cdots$. Se $r$ é positivo, a PA é crescente; se $r$ é negativo, decrescente; se $r$ é zero, constante. Para chegar ao termo de posição $n$, partimos de $a_1$ e damos $n - 1$ saltos de tamanho $r$, o que dá a fórmula do **termo geral**:

$$a_n = a_1 + (n - 1) \cdot r$$

No treino, $a_1 = 12$ e $r = 3$, logo no vigésimo dia são $a_{20} = 12 + 19 \cdot 3 = 69$ minutos. Repare que o termo geral é uma função afim da posição: $a_n = r \cdot n + (a_1 - r)$. Por isso, ao marcar os pontos $(n, a_n)$ num gráfico, eles ficam alinhados sobre uma reta cuja inclinação é a razão. Crescimento aritmético é crescimento linear: aumentos iguais em tempos iguais. É o que acontece com um salário que sobe sempre o mesmo valor em reais, com a temperatura que cai cerca de 6,5 graus a cada quilômetro de altitude e com um reservatório que perde sempre o mesmo volume por hora. Se o aumento fosse sempre o mesmo percentual, a sequência seria geométrica, não aritmética.

A fórmula também se inverte. Conhecidos $a_1$, $r$ e um valor $a_n$, a posição é $n = \frac{a_n - a_1}{r} + 1$. No treino, correr 51 minutos acontece quando $\frac{51 - 12}{3} + 1 = 14$, ou seja, no décimo quarto dia. E um valor só pertence à PA se essa conta der um número inteiro positivo: 50 minutos nunca acontecem, porque $\frac{50 - 12}{3}$ não é inteiro. Testar pertinência e posição é uma única conta.

## 3. Aprofundamento Técnico e Mecanismos

Nem sempre conhecemos o primeiro termo. A forma generalizada do termo geral parte de qualquer termo conhecido $a_k$:

$$a_n = a_k + (n - k) \cdot r$$

Para ir da posição $k$ à posição $n$, damos $n - k$ saltos, para a frente ou para trás. Dela sai a maneira mais rápida de achar a razão: $r = \frac{a_n - a_k}{n - k}$, a variação total dividida pelo número de saltos. Se $a_5 = 17$ e $a_{12} = 45$, então $r = \frac{28}{7} = 4$, donde $a_1 = 1$ e $a_{20} = 77$. Dividimos por 7, os saltos entre as posições 5 e 12, e não por 12 nem por 5.

Duas propriedades economizam contas. A primeira: cada termo, exceto os extremos, é a **média aritmética dos vizinhos**, $a_n = \frac{a_{n-1} + a_{n+1}}{2}$. Se três números estão em PA e os extremos são 9 e 25, o do meio é 17, sem precisar da razão. A segunda: termos **equidistantes dos extremos** somam o mesmo valor. Numa PA de dez termos, $a_1 + a_{10} = a_2 + a_9 = a_3 + a_8$, porque o que um termo ganha em razão o outro perde. Em geral, $a_p + a_q$ só depende de $p + q$: se $p + q$ é igual, as somas são iguais.

Para representar poucos termos em PA, usa-se a simetria em torno do centro. Três termos viram $x - r$, $x$ e $x + r$; cinco termos viram $x - 2r$, $x - r$, $x$, $x + r$ e $x + 2r$. Com quatro termos, a escrita é $x - 3r$, $x - r$, $x + r$ e $x + 3r$, mas atenção: nessa escrita a razão da PA é $2r$, e não $r$. Essa representação resolve problemas em que aparecem soma e produto dos termos, porque os termos em $r$ se cancelam na soma.

A **interpolação aritmética** é inserir $k$ termos, chamados meios aritméticos, entre dois números dados, de modo que tudo forme uma PA. Se os extremos são $a$ e $b$, a sequência final tem $k + 2$ termos e $k + 1$ saltos, logo:

$$r = \frac{b - a}{k + 1}$$

Para inserir 7 meios entre 3 e 35, a razão é $\frac{35 - 3}{8} = 4$, e os meios são 7, 11, 15, 19, 23, 27 e 31. Para inserir 5 meios entre 50 e 2, a razão é $\frac{2 - 50}{6} = -8$, e os meios são 42, 34, 26, 18 e 10. O divisor é sempre o número de intervalos, um a mais que o número de meios: inserir termos é dividir o caminho em trechos iguais, como colocar postes igualmente espaçados entre dois marcos ou degraus de mesma altura entre dois patamares.

![Pontos de uma progressão aritmética alinhados sobre uma reta crescente e, abaixo, meios aritméticos interpolados entre dois extremos com intervalos iguais](images/progressao-aritmetica-termo-geral.webp)

Na imagem, os pontos da PA sobem em degraus iguais e ficam sobre uma reta, enquanto a interpolação reparte o intervalo entre os extremos em saltos do mesmo tamanho. As duas ideias são a mesma: variação constante por passo.

Uma aplicação clássica é contar múltiplos. Os múltiplos de 7 entre 100 e 500 formam uma PA de razão 7, de 105 a 497, em quantidade $\frac{497 - 105}{7} + 1 = 57$: 56 intervalos separam 57 termos. O mesmo vale para assentos: se a primeira fileira tem 18 lugares e cada seguinte tem 4 a mais, a décima quinta tem $18 + 14 \cdot 4 = 74$ lugares, e a fileira com 122 lugares é a de número 27.

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM raramente pede a fórmula isolada: ele descreve uma situação de variação constante e pergunta por um termo distante, pela posição em que algo acontece ou pelo valor inicial. As pegadinhas se repetem. A primeira é multiplicar a razão por $n$ em vez de $n - 1$, contando um salto a mais. A segunda é confundir posição com valor: se o primeiro termo já corresponde ao dia um, ao ano inicial ou à fileira um, ele não recebe nenhum acréscimo. A terceira é, na interpolação, dividir por $k$ em vez de $k + 1$, esquecendo que os meios criam um intervalo a mais. A quarta é errar o sinal da razão em situações de queda, como dose de remédio que diminui ou tanque que esvazia: termo maior vindo depois de termo menor pede razão negativa.

Outra armadilha é o termo que não existe: ao inverter a fórmula, se a posição calculada não for inteira, o valor não pertence à sequência, e a pergunta pode pedir justamente o primeiro termo que passa de um limite. Nesse caso, resolve-se a inequação $a_1 + (n - 1) \cdot r > \text{limite}$ e toma-se o menor inteiro que a satisfaz, conferindo o termo anterior para não passar um a mais. Também é preciso distinguir crescimento por valor fixo, que é PA, de crescimento por percentual fixo, que é progressão geométrica: reajuste de 200 reais por ano é PA; reajuste de 5 por cento ao ano, não.


## 5. Exemplo Resolvido Passo a Passo

Numa PA, o terceiro termo é 11 e o décimo termo é 39. Determine a razão, o primeiro termo e o vigésimo quinto termo; verifique se 75 pertence à sequência e, em caso afirmativo, em que posição; por fim, interpole 4 meios aritméticos entre o primeiro e o sexto termo.

Passo um, achar a razão pelos dois termos conhecidos. Entre as posições 3 e 10 há 7 saltos, e a variação total é $39 - 11 = 28$, logo $r = \frac{28}{7} = 4$.

Passo dois, voltar ao primeiro termo. De $a_3$ até $a_1$ são dois saltos para trás: $a_1 = 11 - 2 \cdot 4 = 3$. A PA é 3, 7, 11, 15, 19, 23 e assim por diante, o que confere com $a_{10} = 3 + 9 \cdot 4 = 39$.

Passo três, calcular o vigésimo quinto termo pelo termo geral: $a_{25} = 3 + 24 \cdot 4 = 99$. São 24 saltos a partir do primeiro termo, e não 25.

Passo quatro, testar a pertinência de 75. A posição seria $n = \frac{75 - 3}{4} + 1 = 18 + 1 = 19$, um inteiro positivo, portanto 75 pertence à PA e é o décimo nono termo. Se a divisão não fosse exata, o valor estaria fora da sequência.

Passo cinco, interpolar 4 meios entre $a_1 = 3$ e $a_6 = 23$. São 5 intervalos, e a razão da interpolação é $\frac{23 - 3}{5} = 4$, a mesma da PA original, como devia ser: os meios são 7, 11, 15 e 19, que são exatamente $a_2$, $a_3$, $a_4$ e $a_5$. A interpolação recuperou os termos que já existiam, o que serve de conferência do método.

## Pontos-chave

- PA é variação constante: cada termo é o anterior mais a razão $r$, positiva, negativa ou zero.
- Termo geral: $a_n = a_1 + (n - 1) \cdot r$; são $n - 1$ saltos a partir do primeiro termo, nunca $n$.
- De qualquer termo: $a_n = a_k + (n - k) \cdot r$, e a razão entre dois termos é $r = \frac{a_n - a_k}{n - k}$.
- Posição de um valor: $n = \frac{a_n - a_1}{r} + 1$; se não der inteiro positivo, o valor não pertence à PA.
- Cada termo é a média dos vizinhos, e termos equidistantes dos extremos somam o mesmo valor.
- Três termos em PA se escrevem $x - r$, $x$, $x + r$; com quatro termos, $x - 3r$, $x - r$, $x + r$, $x + 3r$ tem razão $2r$.
- Interpolação de $k$ meios entre $a$ e $b$: $r = \frac{b - a}{k + 1}$, pois são $k + 1$ intervalos.
- Contar termos entre dois valores, como múltiplos num intervalo, é contar intervalos e somar um.
- Valor fixo por passo é PA; percentual fixo por passo é progressão geométrica.
- O termo geral é função afim da posição, e os pontos $(n, a_n)$ ficam sobre uma reta de inclinação $r$.

## Fontes

- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson et al. Fundamentos de Matemática Elementar: Sequências, Matrizes, Determinantes e Sistemas. São Paulo: Atual.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
