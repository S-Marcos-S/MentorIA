# 5.2 - Progressão Aritmética: Soma dos Termos (Aprofundamento)

## 1. Intuição e Cenário Real

Um anfiteatro tem vinte fileiras de assentos. A primeira comporta vinte e quatro pessoas, e cada fileira seguinte comporta três a mais que a anterior, porque o salão se abre em leque. Quantos assentos há no total? Somar fileira por fileira funciona, mas são vinte parcelas e um deslize arruína o resultado. A **progressão aritmética**, ou PA, oferece um atalho elegante: como o crescimento é constante, o que falta na primeira fileira sobra na última, e os pares de fileiras equidistantes dos extremos somam sempre o mesmo valor.

Essa é a ideia central desta parte. Na parte anterior, o termo geral localizava um termo isolado da sequência. Agora o objeto é o **acumulado**: quanto se juntou ao longo de vários termos. É a pergunta por trás de produção total num período, distância em dias de treino e assentos de um teatro. Quem domina o pareamento resolve essas questões com uma multiplicação, e ainda ganha ferramentas para os problemas inversos: descobrir quantos termos foram somados, recuperar um termo de somas parciais e somar um trecho do meio da sequência.

## 2. Fundamentos Básicos

Numa PA de primeiro termo $a_1$, razão $r$ e $n$ termos, a **soma dos $n$ primeiros termos** é $S_n = a_1 + a_2 + \cdots + a_n$. A fórmula clássica, associada ao jovem Gauss somando os números de um a cem, é:

$$S_n = \frac{n \cdot (a_1 + a_n)}{2}$$

A leitura é simples: $a_1 + a_n$ é a soma dos extremos, e a divisão por dois transforma essa soma na **média dos termos**, pois numa PA a média de todos os termos coincide com a média dos extremos. Somar vira, então, multiplicar a média pela quantidade de termos. Na PA $(5, 9, 13, 17, 21, 25)$, os pares equidistantes somam $5 + 25 = 30$, $9 + 21 = 30$ e $13 + 17 = 30$; são três pares de trinta, total noventa. Pela fórmula, $S_6 = \frac{6 \cdot (5 + 25)}{2} = 90$.

Quando o último termo não é dado, ele vem do termo geral, $a_n = a_1 + (n - 1) \cdot r$, e a substituição produz a segunda forma da soma, só com $a_1$, $r$ e $n$:

$$S_n = \frac{n}{2} \cdot \left[2a_1 + (n - 1) \cdot r\right]$$

As duas formas são a mesma conta; escolha pela informação disponível. Com extremos e quantidade, use a primeira. Com primeiro termo, razão e quantidade, use a segunda ou calcule $a_n$ antes. E quando a sequência é dada pelos extremos e pela razão, a quantidade de termos sai de $n = \frac{a_n - a_1}{r} + 1$. Na PA $(5, 9, 13, \ldots, 77)$, de razão quatro, são $n = \frac{77 - 5}{4} + 1 = 19$ termos, e a soma é $S_{19} = \frac{19 \cdot (5 + 77)}{2} = 779$. O mais um no cálculo de $n$ é o detalhe mais esquecido da matéria: entre o primeiro e o último termo há $n - 1$ saltos de tamanho $r$, não $n$ saltos.

Dois casos particulares valem decorar pelo uso frequente. A soma dos $n$ primeiros naturais é $1 + 2 + \cdots + n = \frac{n(n + 1)}{2}$. A soma dos $n$ primeiros ímpares é $1 + 3 + 5 + \cdots + (2n - 1) = n^2$: os vinte primeiros ímpares, de um a trinta e nove, somam quatrocentos. Ambas são apenas a fórmula geral aplicada a $a_1 = 1$ com razão um ou dois.

## 3. Aprofundamento Técnico e Mecanismos

O pareamento se apoia numa propriedade estrutural: **termos equidistantes dos extremos têm soma constante**, $a_1 + a_n = a_2 + a_{n-1} = a_3 + a_{n-2} = \cdots$. Isso acontece porque, ao avançar um passo a partir do início, ganha-se $r$, e ao recuar um passo a partir do fim, perde-se $r$; os dois efeitos se cancelam. Com quantidade ímpar de termos, sobra o **termo central**, que é exatamente a média dos extremos. Nesse caso, a soma é o número de termos vezes o termo central: uma PA de nove termos com termo central trinta soma $9 \cdot 30 = 270$, sem que se conheça nenhum outro termo.

A mesma ideia soma um **trecho qualquer** da PA, do termo de posição $k$ ao de posição $t$: basta tratar $a_k$ como primeiro termo do trecho, $a_t$ como último e contar $t - k + 1$ termos. Na PA de $a_1 = 4$ e razão três, a soma do sexto ao décimo quinto termo usa $a_6 = 19$, $a_{15} = 46$ e dez termos: $\frac{10 \cdot (19 + 46)}{2} = 325$. Equivalentemente, soma-se até o fim do trecho e subtrai-se o que veio antes: $S_{15} - S_5$. Essa segunda leitura é a mais geral, porque transforma qualquer soma parcial em diferença de duas somas desde o início.

Dela nasce também o caminho inverso mais cobrado: **recuperar um termo a partir das somas**, pois $a_n = S_n - S_{n-1}$. Se a soma dos $n$ primeiros termos de uma PA é dada pela expressão $S_n = 2n^2 + 3n$, então $a_n = (2n^2 + 3n) - \left[2(n-1)^2 + 3(n-1)\right] = 4n + 1$, donde $a_1 = 5$ e a razão é quatro. Repare no padrão: como $a_n$ é uma função do primeiro grau em $n$, a soma $S_n$ é sempre uma **função do segundo grau** em $n$, sem termo independente, da forma $S_n = \frac{r}{2} n^2 + \left(a_1 - \frac{r}{2}\right) n$. Reconhecer esse formato permite ler a razão no coeficiente de $n^2$, que vale metade dela.

![Barras dos termos cinco, nove, treze, dezessete, vinte e um e vinte e cinco de uma PA, com arcos ligando pares equidistantes que somam trinta cada um](images/pa-soma-pareamento.webp)

O problema inverso de **descobrir quantos termos** foram somados vira equação do segundo grau. Com $a_1 = 6$, razão quatro e soma total $336$, tem-se $\frac{n}{2} \cdot \left[12 + 4(n - 1)\right] = 336$, ou seja, $n^2 + 2n - 168 = 0$, cujas raízes são $12$ e $-14$. A raiz negativa é descartada, porque quantidade de termos é positiva: foram somados doze termos. Em contextos de fileiras, meses ou parcelas, só a raiz positiva inteira faz sentido, e conferir a soma com ela fecha a verificação.

Em PA **decrescente**, a soma cresce enquanto os termos são positivos, atinge o máximo quando os termos cruzam o zero e depois passa a diminuir. Com $a_1 = 50$ e razão $-4$, os termos positivos vão até $a_{13} = 2$, e a maior soma parcial é $S_{13} = \frac{13 \cdot (50 + 2)}{2} = 338$; somar o termo seguinte, $-2$, já reduz o total. Perguntas sobre soma máxima ou sobre a partir de quando o acumulado volta a cair se resolvem localizando onde o termo muda de sinal. Por fim, vale registrar o limite do método: a fórmula exige PA finita, com quantidade definida de termos. PA infinita de razão não nula não tem soma total, porque os termos não se aproximam de zero.

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM, a soma de PA aparece disfarçada de contexto: produção anual com crescimento constante, treino com aumento diário fixo, fileiras de um auditório, depósitos mensais crescentes. O enunciado raramente diz PA; ele diz que o aumento é o mesmo a cada etapa, e cabe ao candidato reconhecer a estrutura, extrair $a_1$, $r$ e $n$ e decidir se a pergunta pede um termo ou o acumulado. A questão clássica da produção de arroz, com crescimento anual constante e pedido do total de dez anos, é exatamente esse roteiro.

As armadilhas mais comuns são estas. Confundir termo com soma: quanto produziu no décimo ano é $a_{10}$; quanto produziu nos dez anos é $S_{10}$. Esquecer o mais um ao contar termos entre extremos, usando $\frac{a_n - a_1}{r}$ sem somar um. Usar $n$ saltos no termo geral, escrevendo $a_1 + n \cdot r$ em vez de $a_1 + (n - 1) \cdot r$, o que contamina a soma em seguida. Somar um trecho do meio como se começasse no primeiro termo, sem ajustar extremos nem quantidade. Aceitar a raiz negativa ou fracionária ao descobrir $n$, quando o contexto exige inteiro positivo. Tratar sequência de crescimento percentual como PA, quando acréscimo proporcional é progressão geométrica e pede outra soma. E aplicar a média dos extremos a uma sequência que não é PA, pois o pareamento constante é privilégio do crescimento linear. Antes de marcar, uma conferência rápida ajuda: a soma deve ficar entre $n$ vezes o menor termo e $n$ vezes o maior, e a média calculada deve estar entre os extremos.

## 5. Exemplo Resolvido Passo a Passo

Voltemos ao anfiteatro: vinte fileiras, vinte e quatro assentos na primeira e três assentos a mais a cada fileira. Determine o total de assentos e quantos assentos há da décima primeira à vigésima fileira.

Passo um, identificar os dados. É uma PA com $a_1 = 24$, razão $r = 3$ e $n = 20$ termos. O termo geral é $a_n = 24 + (n - 1) \cdot 3$.

Passo dois, achar o último termo e somar tudo. A vigésima fileira tem $a_{20} = 24 + 19 \cdot 3 = 81$ assentos. O total é $S_{20} = \frac{20 \cdot (24 + 81)}{2} = 10 \cdot 105 = 1050$ assentos. Repare que a média por fileira é $52{,}5$, entre vinte e quatro e oitenta e um, como deve ser.

Passo três, somar o trecho final por diferença de somas. A soma das dez primeiras fileiras usa $a_{10} = 24 + 9 \cdot 3 = 51$: $S_{10} = \frac{10 \cdot (24 + 51)}{2} = 375$. Logo, da décima primeira à vigésima fileira há $S_{20} - S_{10} = 1050 - 375 = 675$ assentos. A conferência pelo pareamento direto do trecho dá o mesmo: $a_{11} = 54$, dez termos, $\frac{10 \cdot (54 + 81)}{2} = 675$. O roteiro geral é esse: reconhecer o crescimento constante, separar termo de acumulado, contar os termos com o mais um e, para trechos, subtrair somas desde o início.

## Pontos-chave

- Soma da PA: $S_n = \frac{n \cdot (a_1 + a_n)}{2}$, a média dos extremos vezes a quantidade de termos.
- Sem o último termo, use $a_n = a_1 + (n - 1) \cdot r$ ou a forma $S_n = \frac{n}{2} \cdot \left[2a_1 + (n - 1) \cdot r\right]$.
- Termos equidistantes dos extremos têm soma constante; é o pareamento de Gauss.
- Quantidade de termos entre extremos: $n = \frac{a_n - a_1}{r} + 1$, sem esquecer o mais um.
- Com $n$ ímpar, a soma é $n$ vezes o termo central, que é a média dos extremos.
- Soma de trecho é diferença de somas: do termo $k$ ao $t$, vale $S_t - S_{k-1}$.
- Termo a partir das somas: $a_n = S_n - S_{n-1}$; $S_n$ é quadrática em $n$, com coeficiente $\frac{r}{2}$.
- Descobrir $n$ pela soma gera equação do segundo grau; descarte raiz negativa ou fracionária.
- Em PA decrescente, a soma é máxima até o último termo positivo.
- Naturais somam $\frac{n(n + 1)}{2}$ e os $n$ primeiros ímpares somam $n^2$.

## Fontes

- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson; HAZZAN, Samuel. Fundamentos de Matemática Elementar: Sequências, Matrizes, Determinantes e Sistemas. São Paulo: Atual.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
