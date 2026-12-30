# 7.1 - Progressão Geométrica: Soma dos Termos (Fundamentos)

## 1. Intuição e Cenário Real

Na aula anterior, aprendemos a encontrar um termo qualquer de uma progressão geométrica. Agora surge outra pergunta, igualmente comum: quanto vale a **soma** de vários termos? Imagine um desafio de economia em que você guarda $1$ real no primeiro dia, $2$ reais no segundo, $4$ no terceiro, $8$ no quarto, dobrando o valor a cada dia. Depois de dez dias, quanto terá guardado no total? Não basta saber o valor do décimo dia, que é $512$ reais; é preciso somar $1 + 2 + 4 + 8 + \ldots + 512$.

A boa notícia é que existe uma fórmula fechada para essa soma, válida para qualquer quantidade de termos. E há ainda um resultado surpreendente: em certas condições, é possível somar **infinitos** termos de uma PG e obter um número finito. Pense em percorrer metade de um caminho, depois metade do resto, e assim por diante: os pedaços $\dfrac{1}{2}$, $\dfrac{1}{4}$, $\dfrac{1}{8}$, $\ldots$ somam, no limite, o caminho inteiro.

Nesta primeira parte do tópico, vamos construir as duas ferramentas fundamentais: a fórmula da **soma dos $n$ primeiros termos** de uma PG finita e a fórmula da **soma da PG infinita convergente**, entendendo de onde elas vêm e quando podem ser usadas. Aplicações mais elaboradas ficam para as próximas partes.

![Gráfico de barras da soma dos termos da progressão geométrica 1, 2, 4, 8 e 16, mostrando as somas parciais 1, 3, 7, 15 e 31 crescendo e o último termo dominando o total](images/pg-soma-termos.webp)

## 2. Fundamentos Básicos

Denotamos por $S_n$ a soma dos $n$ primeiros termos de uma PG de primeiro termo $a_1$ e razão $q$:

$$S_n = a_1 + a_2 + a_3 + \ldots + a_n.$$

Escrevendo cada termo em função de $a_1$ e de $q$, temos $S_n = a_1 + a_1 q + a_1 q^2 + \ldots + a_1 q^{n-1}$. Para transformar essa soma longa em uma fórmula curta, usamos um truque clássico: multiplicar a soma inteira por $q$ e subtrair o resultado da soma original. Ao multiplicar por $q$, cada termo vira o termo seguinte:

$$q S_n = a_2 + a_3 + a_4 + \ldots + a_n + a_{n+1}.$$

Agora subtraímos: em $S_n - q S_n$, quase todos os termos se cancelam, porque aparecem nas duas linhas. Sobram apenas o primeiro termo da primeira linha e o último da segunda: $S_n - q S_n = a_1 - a_{n+1}$. Como $a_{n+1} = a_1 q^n$, obtemos $S_n (1 - q) = a_1 (1 - q^n)$. Dividindo os dois lados por $1 - q$, desde que $q$ seja diferente de $1$, chegamos à fórmula da soma dos $n$ primeiros termos:

$$S_n = a_1 \cdot \dfrac{1 - q^n}{1 - q} = a_1 \cdot \dfrac{q^n - 1}{q - 1}.$$

As duas escritas são equivalentes. Com $q$ maior que $1$, a segunda forma evita números negativos; com $q$ entre $0$ e $1$, a primeira é mais confortável. Detalhe decisivo: na soma, o expoente de $q$ é $n$, e não $n - 1$ como no termo geral. Confundir os dois é o erro mais frequente do assunto.

Vamos testar com o desafio da economia: $a_1 = 1$, $q = 2$ e $n = 10$. Então $S_{10} = 1 \cdot \dfrac{2^{10} - 1}{2 - 1} = 1024 - 1 = 1023$ reais guardados em dez dias.

E se $q = 1$? Nesse caso a PG é constante, todos os termos valem $a_1$, e a soma é simplesmente $S_n = n \cdot a_1$. A fórmula geral não se aplica porque o denominador $q - 1$ seria zero.

## 3. Aprofundamento Técnico e Mecanismos

A fórmula da soma também permite descobrir quantos termos foram somados, quando conhecemos o total. Suponha que, em uma PG com $a_1 = 3$ e $q = 2$, a soma dos primeiros termos seja $93$. Montamos a equação $3 \cdot \dfrac{2^n - 1}{2 - 1} = 93$, ou seja, $2^n - 1 = 31$, logo $2^n = 32$ e $n = 5$. Conferindo: $3 + 6 + 12 + 24 + 48 = 93$. O caminho é sempre o mesmo: substituir os dados conhecidos, isolar a potência $q^n$ e reconhecer o expoente.

Outra relação útil liga a soma ao último termo: $S_n = \dfrac{a_n q - a_1}{q - 1}$, que dispensa conhecer $n$. Na PG $2$, $6$, $18$, $\ldots$, $486$, com $q = 3$, a soma até $486$ é $\dfrac{486 \cdot 3 - 2}{3 - 1} = 728$.

Agora, o caso infinito. Considere a PG $8$, $4$, $2$, $1$, $\dfrac{1}{2}$, $\ldots$, com $a_1 = 8$ e $q = \dfrac{1}{2}$. As somas parciais são $S_1 = 8$, $S_2 = 12$, $S_3 = 14$, $S_4 = 15$, $S_5 = 15{,}5$, $S_6 = 15{,}75$: elas crescem, mas cada vez mais devagar, aproximando-se de $16$ sem ultrapassá-lo. Dizemos que a soma infinita **converge** para $16$.

Isso acontece sempre que a razão satisfaz $-1 < q < 1$, isto é, quando o módulo de $q$ é menor que $1$. Nesse caso, os termos ficam cada vez menores em módulo, a potência $q^n$ se aproxima de zero quando $n$ cresce, e a fórmula da soma finita se transforma em:

$$S_\infty = \dfrac{a_1}{1 - q}, \qquad \text{válida somente para } -1 < q < 1.$$

Confira com o exemplo: $S_\infty = \dfrac{8}{1 - \frac{1}{2}} = \dfrac{8}{\frac{1}{2}} = 16$, exatamente o valor para o qual as somas parciais caminhavam. Outro exemplo clássico é a dízima periódica: $0{,}333\ldots = \dfrac{3}{10} + \dfrac{3}{100} + \dfrac{3}{1000} + \ldots$ é uma PG com $a_1 = \dfrac{3}{10}$ e $q = \dfrac{1}{10}$, cuja soma é $\dfrac{3/10}{1 - 1/10} = \dfrac{3/10}{9/10} = \dfrac{1}{3}$.

Se o módulo de $q$ é maior ou igual a $1$, os termos não encolhem e **não existe** soma infinita finita. Aplicar a fórmula com $q = 2$ daria resultado negativo para soma de termos positivos: sinal de que a condição foi ignorada.

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM, a soma da PG aparece disfarçada em situações de acúmulo: total de grãos em casas de um tabuleiro, total produzido em vários meses com crescimento percentual, distância total percorrida em etapas que diminuem pela metade, área total de figuras que se repetem cada vez menores, como nos fractais. O primeiro passo é sempre traduzir o enunciado: qual é o primeiro termo, qual é a razão e quantos termos estão sendo somados, ou se a soma é infinita.

A pegadinha mais comum é o expoente: na soma finita usa-se $q^n$, com $n$ igual ao número de termos somados; no termo geral usa-se $q^{n-1}$. Antes de substituir, pergunte-se: estou calculando um termo ou uma soma? A resposta decide o expoente.

Outra armadilha é contar os termos errado: um processo que começa no instante inicial e se repete por $10$ períodos pode envolver $11$ valores. Monte uma tabelinha com os primeiros valores e decida, pelo enunciado, se o último termo entra na soma.

Na soma infinita, a pegadinha é esquecer de verificar a condição $-1 < q < 1$ e de identificar corretamente o primeiro termo. Em problemas de distância com idas e voltas, por exemplo, uma bola que cai de certa altura e quica até metade da altura anterior percorre a descida inicial uma única vez, mas cada quique seguinte conta duas vezes, na subida e na descida. Quem soma apenas uma PG simples, sem separar a primeira queda, erra o total. Nas próximas partes, esse tipo de modelagem será trabalhado com calma; por ora, guarde a ideia de desenhar as etapas antes de aplicar a fórmula.

Por fim, percentuais: crescimento de $10\%$ ao mês significa $q = 1{,}10$ na soma finita; perda de metade a cada etapa, sem fim, pede a soma infinita convergente.

## 5. Exemplo Resolvido Passo a Passo

Um aplicativo registra os compartilhamentos de um vídeo em dias consecutivos. No primeiro dia, foram $2$ compartilhamentos; a cada dia, o número de compartilhamentos triplica em relação ao dia anterior. Quantos compartilhamentos haverá, no total, ao fim de $6$ dias? E se, em outro cenário, um vídeo recebesse $90$ compartilhamentos no primeiro dia e, a cada dia, apenas um terço do dia anterior, indefinidamente, qual seria o total acumulado?

Passo um: identificar os dados do primeiro cenário. É uma PG com $a_1 = 2$, $q = 3$ e $n = 6$ termos somados. A sequência diária é $2$, $6$, $18$, $54$, $162$, $486$.

Passo dois: aplicar a fórmula da soma finita. Como $q$ é maior que $1$, usamos a forma $S_n = a_1 \cdot \dfrac{q^n - 1}{q - 1}$:

$$S_6 = 2 \cdot \dfrac{3^6 - 1}{3 - 1} = 2 \cdot \dfrac{729 - 1}{2} = 728.$$

Ao fim de $6$ dias, o total acumulado é de $728$ compartilhamentos. Conferindo pela soma direta: $2 + 6 + 18 + 54 + 162 + 486 = 728$. Repare que o expoente usado foi $6$, o número de termos, e não $5$.

Passo três: analisar o segundo cenário. Agora $a_1 = 90$ e $q = \dfrac{1}{3}$, com termos $90$, $30$, $10$, $\dfrac{10}{3}$, $\ldots$ Como $-1 < \dfrac{1}{3} < 1$, a PG infinita é convergente e podemos usar $S_\infty = \dfrac{a_1}{1 - q}$:

$$S_\infty = \dfrac{90}{1 - \frac{1}{3}} = \dfrac{90}{\frac{2}{3}} = 135.$$

O total se aproxima de $135$, sem ultrapassar esse valor: os três primeiros dias somam $130$ e todos os restantes acrescentam apenas $5$. Roteiro: identificar $a_1$, $q$ e se a soma é finita ou infinita, verificando a convergência no caso infinito.

## Pontos-chave

- $S_n$ é a soma dos $n$ primeiros termos da PG; a fórmula vem de multiplicar a soma por $q$ e subtrair, cancelando quase todos os termos.
- Soma finita, para $q$ diferente de $1$: $S_n = a_1 \cdot \dfrac{q^n - 1}{q - 1} = a_1 \cdot \dfrac{1 - q^n}{1 - q}$.
- Na soma, o expoente é $n$, o número de termos; no termo geral, o expoente é $n - 1$. Não confunda os dois.
- Se $q = 1$, a PG é constante e $S_n = n \cdot a_1$.
- Conhecendo o primeiro termo, o último termo somado e a razão: $S_n = \dfrac{a_n q - a_1}{q - 1}$.
- Soma infinita convergente: se $-1 < q < 1$, então $S_\infty = \dfrac{a_1}{1 - q}$; as somas parciais se aproximam desse valor.
- Se o módulo de $q$ é maior ou igual a $1$, não existe soma infinita finita: nunca aplique a fórmula sem verificar a condição.
- No ENEM, traduza o enunciado antes da fórmula: primeiro termo, razão, quantos termos entram na soma e se o processo tem fim.

## Fontes

- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson; HAZZAN, Samuel. Fundamentos de Matemática Elementar: Sequências, Matrizes, Determinantes e Sistemas. São Paulo: Atual.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
