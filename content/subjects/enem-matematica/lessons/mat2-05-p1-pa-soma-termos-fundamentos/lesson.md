# 5.1 - Progressão Aritmética: Soma dos Termos (Fundamentos)

## 1. Intuição e Cenário Real

Imagine guardar dinheiro com um plano simples: no primeiro mês, você deposita R$ $50$; no segundo, R$ $70$; no terceiro, R$ $90$, aumentando sempre R$ $20$ por mês. Depois de seis meses, os depósitos são $50$, $70$, $90$, $110$, $130$ e $150$ reais. A pergunta natural não é quanto foi depositado no último mês, e sim quanto foi guardado no total. Somar um por um funciona com seis valores, mas com sessenta depósitos viraria fonte quase certa de erro.

Essa sequência é uma **progressão aritmética**, ou PA: cada termo nasce do anterior somando uma constante fixa, a **razão**. Somar todos os termos aparece em treinos que aumentam a cada dia, fileiras de cadeiras que crescem regularmente, parcelas que sobem um valor fixo e produção acumulada. Conhecemos o primeiro valor, o ritmo e a quantidade de etapas, e queremos o acumulado.

O atalho é parear os extremos, truque popularizado pela história do jovem Gauss somando de $1$ a $100$: $1 + 100 = 101$, $2 + 99 = 101$, e assim por diante. São $50$ pares de $101$, total $50 \cdot 101 = 5\,050$. Nesta parte, o objetivo é entender o pareamento, dominar a fórmula e saber o que fazer quando falta o último termo ou a quantidade de termos.

![Pareamento dos extremos da progressão aritmética três, sete, onze, quinze, dezenove e vinte e três: cada par soma vinte e seis, são três pares, e a soma total é setenta e oito](images/pa-soma-termos.webp)

## 2. Fundamentos Básicos

Uma **progressão aritmética** é uma sequência em que a diferença entre cada termo e o anterior é sempre a mesma constante $r$, a razão. Na sequência $3, 7, 11, 15, 19, 23$, temos $7 - 3 = 4$, $11 - 7 = 4$ e assim por diante, logo $r = 4$. Os elementos que importam para a soma são quatro: o **primeiro termo** $a_1$, o **último termo** considerado $a_n$, a **quantidade de termos** $n$ e a **soma** $S_n = a_1 + a_2 + \cdots + a_n$. Repare que $S_n$ é um acumulado: ele não é um termo da sequência, e sim o total de todos eles juntos.

O pareamento dos extremos explica a fórmula. Na PA acima, $a_1 + a_6 = 3 + 23 = 26$, $a_2 + a_5 = 7 + 19 = 26$ e $a_3 + a_4 = 11 + 15 = 26$. Ao avançar do início, o termo aumenta $r$; ao recuar do fim, diminui $r$, e os efeitos se cancelam. Termos equidistantes dos extremos somam sempre $a_1 + a_n$. Como são $6$ termos, formamos $3$ pares, ou seja, $\dfrac{n}{2}$ pares, e a soma é $3 \cdot 26 = 78$.

Generalizando, a **soma dos $n$ primeiros termos de uma PA** é:

$$S_n = \dfrac{(a_1 + a_n) \cdot n}{2}.$$

A fórmula também é média vezes quantidade: $\dfrac{a_1 + a_n}{2}$ é a média dos extremos, e multiplicá-la por $n$ reconstrói o total. No exemplo, a média é $\dfrac{3 + 23}{2} = 13$, e $13 \cdot 6 = 78$. Isso ajuda a conferir: a soma fica perto de $n$ vezes um termo típico, nunca perto de um único termo.

Quando $n$ é ímpar, sobra um termo central sem par, mas a fórmula continua valendo, porque o termo do meio é exatamente a média dos extremos. Na PA $3, 7, 11, 15, 19$, os pares $3 + 19$ e $7 + 15$ somam $22$, o termo central é $11$, metade de $22$, e o total é $22 + 22 + 11 = 55$. Pela fórmula, $S_5 = \dfrac{(3 + 19) \cdot 5}{2} = 55$, o mesmo resultado, sem nenhum ajuste especial.

## 3. Aprofundamento Técnico e Mecanismos

Na prática, a questão raramente entrega $a_1$, $a_n$ e $n$ prontos. O caso mais comum é conhecer o primeiro termo, a razão e a quantidade de termos, mas não o último. Aí entra o **termo geral da PA**, $a_n = a_1 + (n - 1) \cdot r$, que conta os $n - 1$ saltos de tamanho $r$ necessários para sair de $a_1$ e chegar a $a_n$. Para somar os $10$ primeiros termos da PA $2, 5, 8, \ldots$, primeiro calculamos $a_{10} = 2 + 9 \cdot 3 = 29$ e depois $S_{10} = \dfrac{(2 + 29) \cdot 10}{2} = 155$. Substituindo o termo geral na soma, surge a forma alternativa $S_n = \dfrac{n}{2} \cdot \left[2a_1 + (n - 1) \cdot r\right]$.

O segundo caso é conhecer o primeiro e o último termo, mas não quantos termos existem. A quantidade sai do termo geral isolando $n$: $n = \dfrac{a_n - a_1}{r} + 1$. O $+1$ final é essencial, porque a divisão conta os saltos entre os termos, e a quantidade de termos é sempre um a mais que a quantidade de saltos. Para somar a PA $4, 9, 14, \ldots, 64$, temos $n = \dfrac{64 - 4}{5} + 1 = 13$ termos e $S_{13} = \dfrac{(4 + 64) \cdot 13}{2} = 442$. Esquecer o $+1$ é, de longe, o erro mais frequente nesse tipo de questão.

Também dá para somar só um trecho, tratando o primeiro termo dele como novo $a_1$. Na PA $3, 7, 11, 15, \ldots$, do quinto ao décimo segundo termo são $a_5 = 19$, $a_{12} = 47$ e $12 - 5 + 1 = 8$ termos, com soma $\dfrac{(19 + 47) \cdot 8}{2} = 264$.

A fórmula vale igual para PA decrescente ou constante. Na PA $50, 45, \ldots, 5$, são $n = \dfrac{5 - 50}{-5} + 1 = 10$ termos e soma $\dfrac{(50 + 5) \cdot 10}{2} = 275$. E termos equidistantes resolvem casos sem extremos: se numa PA de $14$ termos $a_3 + a_{12} = 50$, então $a_1 + a_{14} = 50$ e a soma é $\dfrac{50 \cdot 14}{2} = 350$.

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM, a soma de PA vem disfarçada: treino que aumenta minutos por dia, fileiras de teatro, economia crescente, postes numa estrada. O primeiro passo é traduzir: valor inicial, aumento constante, quantidade de etapas e o que se pede, uma etapa ou o total acumulado. Confundir as duas perguntas é a pegadinha número um, e as alternativas trazem o último termo como distrator.

A segunda pegadinha é a contagem de termos. Expressões como do dia $1$ ao dia $12$, inclusive, indicam $12$ termos, e trechos como do quinto ao décimo segundo termo têm $8$ termos, não $7$. Sempre que a quantidade vier de uma diferença de posições, some $1$ no final. A terceira é esquecer a divisão por $2$ da fórmula, o que dobra o resultado; uma conferência rápida pela média dos extremos detecta o erro, porque a soma correta é $n$ vezes essa média, nem o dobro nem a metade.

Há ainda deslizes de identificação: usar a razão como último termo ou aplicar a fórmula da PA a um crescimento por porcentagem, que é PG. A pista é a linguagem: tantos a mais a cada etapa indica PA; tantos por cento, dobra, triplica, indica PG. Confira também as unidades do acumulado.

Roteiro seguro: identificar $a_1$ e $r$, completar o que falta entre $a_n$ e $n$ pelo termo geral, somar pela fórmula e conferir pela média dos extremos.

## 5. Exemplo Resolvido Passo a Passo

Uma pessoa decide economizar aumentando o depósito um valor fixo a cada mês. No primeiro mês, deposita R$ $200$; a cada mês seguinte, deposita R$ $50$ a mais que no mês anterior. Quanto ela terá guardado ao final de $10$ meses, somando todos os depósitos?

Passo um: traduzir a situação para a PA. O primeiro depósito é $a_1 = 200$, o aumento constante é a razão $r = 50$ e a quantidade de depósitos é $n = 10$. O que se pede é o total acumulado, ou seja, $S_{10}$, e não o depósito do décimo mês. Como o último termo não foi dado, ele precisa ser calculado antes.

Passo dois: encontrar o décimo termo com o termo geral. São $9$ saltos de R$ $50$ a partir do primeiro depósito: $a_{10} = 200 + 9 \cdot 50 = 200 + 450 = 650$. Ou seja, no décimo mês o depósito será de R$ $650$. Esse valor é uma etapa intermediária, ainda não é a resposta.

Passo três: aplicar a fórmula da soma com $a_1 = 200$, $a_{10} = 650$ e $n = 10$:

$$S_{10} = \dfrac{(200 + 650) \cdot 10}{2} = 850 \cdot 5 = 4\,250.$$

Ao final dos $10$ meses, o total guardado será de R$ $4\,250$.

Conferindo pela média: $\dfrac{200 + 650}{2} = 425$ reais por mês, e $425 \cdot 10 = 4\,250$. Responder R$ $650$ seria entregar o último termo no lugar do acumulado.

## Pontos-chave

- A soma dos $n$ primeiros termos de uma PA é $S_n = \dfrac{(a_1 + a_n) \cdot n}{2}$, a média dos extremos multiplicada pela quantidade de termos.
- O pareamento explica a fórmula: termos equidistantes dos extremos somam sempre $a_1 + a_n$, inclusive com $n$ ímpar, pois o termo central é a média dos extremos.
- Se o último termo não é dado, calcule antes pelo termo geral $a_n = a_1 + (n - 1) \cdot r$; a forma alternativa da soma é $S_n = \dfrac{n}{2} \cdot \left[2a_1 + (n - 1) \cdot r\right]$.
- Se a quantidade de termos não é dada, use $n = \dfrac{a_n - a_1}{r} + 1$, sem esquecer o $+1$ que transforma saltos em termos.
- Para somar um trecho da PA, trate o primeiro termo do trecho como novo $a_1$ e conte os termos do trecho de forma inclusiva.
- No ENEM, distinga o valor de uma etapa, $a_n$, do total acumulado, $S_n$, e confira o resultado pela média dos extremos.

## Fontes

- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson; HAZZAN, Samuel. Fundamentos de Matemática Elementar: Sequências, Matrizes, Determinantes e Sistemas. São Paulo: Atual.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
