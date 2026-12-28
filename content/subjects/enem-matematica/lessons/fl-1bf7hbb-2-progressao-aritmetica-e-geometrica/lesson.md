# 05 - Progressão Aritmética e Geométrica

## 1. Intuição e Cenário Real

Imagine duas formas de guardar dinheiro. Na primeira, você deposita 100 reais a mais todo mês: 100, 200, 300, 400, e o saldo cresce em linha reta. Na segunda, um investimento rende 10 por cento ao mês sobre o que já existe: 100, 110, 121, 133,10, e a curva acelera. Essa é a diferença central: uma progressão soma sempre a mesma parcela, a outra multiplica sempre pelo mesmo fator.

O mesmo contraste aparece em fileiras de cadeiras com acréscimo fixo, de um lado, e em bactérias que dobram a cada hora ou substâncias que perdem metade da massa a cada período, do outro. O ENEM adora esse tema porque ele traduz situações reais, como produção, eleições, juros e decaimento, para uma linguagem simples, desde que você identifique o padrão certo.

A pergunta que organiza tudo é direta: de um termo para o seguinte, o que se repete? Se a diferença se repete, é progressão aritmética; se o quociente se repete, é progressão geométrica. Confundir os dois é o erro mais caro da prova, porque todas as fórmulas seguintes dependem dessa identificação.

## 2. Fundamentos Básicos

Uma **sequência** é uma lista ordenada de **termos**: a1 é o primeiro, a2 o segundo e an o de posição n. O **índice** n conta posições, não valores: entre a1 e a10 há nove saltos, e não dez, porque o primeiro termo ainda não sofreu nenhuma transformação.

A **progressão aritmética**, ou **PA**, é a sequência em que cada termo, a partir do segundo, é o anterior somado a uma constante chamada **razão**, indicada por **r**. Assim, r é obtido subtraindo um termo pelo seu antecessor: r igual a a2 menos a1, igual a a3 menos a2, e assim por diante. A sequência 2, 5, 8, 11 é uma PA de razão 3. Se r é positivo, a PA é **crescente**; se r é negativo, é **decrescente**, como 20, 17, 14, 11, de razão menos 3; se r é zero, é **constante**, como 7, 7, 7, 7. Os anos das eleições para o Executivo a partir de 1994, ou seja, 1994, 1998, 2002, 2006, formam uma PA de razão 4, porque o intervalo entre eleições é sempre de quatro anos.

A **progressão geométrica**, ou **PG**, é a sequência em que cada termo é o anterior multiplicado pela **razão** **q**, obtida dividindo um termo pelo antecessor. A sequência 3, 6, 12, 24 e um prêmio que dobra a cada pergunta, 200, 400, 800, são PGs de razão 2. Com q maior que 1 e termos positivos, o crescimento acelera; com q entre 0 e 1, como 8, 4, 2, 1, os termos encolhem rumo a zero; com q negativo, os sinais alternam e a PG é **alternante**, como 2, menos 6, 18, menos 54; com q igual a 1, é constante.

Repare que a palavra razão aparece nos dois casos, mas com operações opostas: na PA, a razão r é **somada**; na PG, a razão q é **multiplicada**. Antes de qualquer fórmula, faça o teste duplo com os três primeiros termos: calcule as diferenças e os quocientes. O que se repetir define a progressão.

## 3. Aprofundamento Técnico e Mecanismos

![Comparação entre crescimento linear da PA, somando a razão r, e crescimento exponencial da PG, multiplicando pela razão q](images/pa-linear-x-pg-exponencial.webp)

O **termo geral da PA** salta direto para qualquer posição: como há n menos 1 passos do primeiro ao n-ésimo termo, $a_n = a_1 + (n-1) \cdot r$. Na PA de a1 igual a 2 e r igual a 5, o sexto termo é 2 mais 5 vezes 5, ou seja, 27. Partindo de qualquer termo ap, vale $a_n = a_p + (n-p) \cdot r$, versão útil quando o enunciado dá, por exemplo, o quinto e o décimo sétimo termos sem revelar o primeiro.

A **soma dos n primeiros termos da PA** usa a ideia de Gauss: emparelhar primeiro com último, segundo com penúltimo, e notar que todos os pares somam igual. O resultado é $S_n = \frac{(a_1 + a_n) \cdot n}{2}$, a média dos extremos vezes a quantidade de termos. Dela saem casos famosos: a soma dos n primeiros ímpares positivos é n ao quadrado. Inserir termos entre dois extremos é a **interpolação aritmética**: os **meios aritméticos** têm razão igual à diferença dos extremos dividida pelo número de intervalos; inserir 10 meios entre 3 e 25 cria 12 termos, com razão 22 dividido por 11, ou seja, 2. E cada termo interno de uma PA é a **média aritmética** dos vizinhos: em x, y, z, vale y igual a (x mais z) dividido por 2.

O **termo geral da PG** segue a lógica espelhada: cada passo multiplica por q, e há n menos 1 passos, logo $a_n = a_1 \cdot q^{n-1}$. Na PG de primeiro termo 3 e razão 4, o quarto termo é 3 vezes 4 elevado a 3, ou seja, 3 vezes 64, igual a 192. A **soma finita da PG**, para q diferente de 1, é $S_n = a_1 \cdot \frac{q^n - 1}{q - 1}$, que também pode ser escrita, usando o último termo, como $S_n = \frac{a_n \cdot q - a_1}{q - 1}$. Atenção aos parênteses: o numerador inteiro é dividido por (q menos 1), e o expoente de q é n, não n menos 1. Se q é igual a 1, todos os termos são iguais a a1 e a soma é simplesmente n vezes a1.

Quando a PG é infinita e **módulo de q é menor que 1**, os termos tendem a zero e a soma converge: $S = \frac{a_1}{1 - q}$. Na PG 8, 4, 2, 1, a soma infinita é 8 dividido por (1 menos um meio), igual a 16. Fora dessa condição não há soma finita: com q igual a 2 os termos explodem; com q igual a menos 1, oscilam sem limite. Na **interpolação geométrica**, os **meios geométricos** formam uma PG com os extremos e q sai por raiz: inserir 3 meios entre 2 e 162 exige q elevado a 4 igual a 81, logo q igual a 3. O **produto dos termos** repete o produto dos extremos nos pares equidistantes, e o termo central de três termos é a **média geométrica** dos vizinhos, em módulo.

Graficamente, os pontos (n, an) da PA ficam sobre uma reta, crescimento **linear**, e os da PG sobre uma curva **exponencial**: mesmo começando atrás, uma PG de razão maior que 1 ultrapassa qualquer PA, porque multiplicar repetidamente vence somar repetidamente. Por isso **juros simples** geram montantes em PA, enquanto **juros compostos** geram montantes em PG, com razão igual a 1 mais a taxa. Populações a taxa percentual fixa e quantidades em **meia-vida** também são PGs disfarçadas.

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM apresenta um contexto, como poltronas, produção, bactérias ou radioatividade, e pergunta por um termo distante, um total acumulado ou o momento em que certo valor é atingido. O primeiro passo é traduzir: valor inicial é a1, acréscimo fixo é r, fator percentual vira q. Aumento de 20 por cento ao mês é q igual a 1,20; redução de 20 por cento é q igual a 0,80. Usar q igual a 0,20 num aumento erra a questão antes de começar.

A pegadinha mais frequente é o **índice**: o termo geral usa n menos 1, porque o primeiro termo não recebe a razão. Se um fenômeno começa no ano inicial como primeiro termo, o décimo ano é a10, com nove aplicações da razão. Outra armadilha é contar intervalos na interpolação: inserir k meios cria k mais 1 intervalos e k mais 2 termos no total. Também é comum o enunciado dar dois termos não consecutivos e esperar que você monte a relação entre eles, em vez de tentar adivinhar a1.

Na PG, cuidado com **q negativo ou fracionário**: razão negativa alterna sinais, e a paridade do expoente decide o sinal do termo; razão entre 0 e 1 encolhe os termos sem zerá-los, condição da soma infinita, que só converge com módulo de q menor que 1. Aplicar essa fórmula com q igual a 2, ou confundir a soma de cinco termos com a de todos, são distratores clássicos. E não confunda **r com q**: diferença constante pede soma, quociente constante pede multiplicação. Se nem diferenças nem quocientes forem constantes, pode ser outra sequência, como uma PA de segunda ordem, e as fórmulas simples não se aplicam.

## 5. Exemplo Resolvido Passo a Passo

Considere um auditório em que a primeira fileira tem 12 poltronas e cada fileira seguinte tem 3 poltronas a mais que a anterior, totalizando 15 fileiras. Quantas poltronas há na última fileira e quantas poltronas o auditório tem ao todo?

Primeiro, identifique o padrão: acréscimo fixo de 3, logo PA com a1 igual a 12 e r igual a 3. Depois, o último termo: a15 é igual a 12 mais 14 vezes 3, portanto 54 poltronas. Repare no 14, os saltos entre a primeira e a décima quinta fileira; usar 15 daria 57, o distrator típico. Por fim, a soma: S15 é igual a (12 mais 54) vezes 15 dividido por 2, ou seja, 495 poltronas no total.

Compare com uma PG: 500 bactérias dobrando a cada hora, a1 igual a 500 e q igual a 2. Após 6 horas, contando o início como primeiro termo, a7 é igual a 500 vezes 2 elevado a 6, ou seja, 32.000. Somar 3 por vez levou de 12 a 54 em catorze passos; dobrar levou de 500 a 32.000 em seis. Reconhecer qual motor está ligado é a habilidade que a prova mede.

## Pontos-chave

- PA soma a razão r e PG multiplica a razão q: teste diferenças e quocientes nos três primeiros termos antes de escolher a fórmula.
- Termos gerais: na PA, $a_n = a_1 + (n-1) \cdot r$; na PG, $a_n = a_1 \cdot q^{n-1}$; o n menos 1 conta os saltos a partir do primeiro termo.
- Somas finitas: na PA, $S_n = \frac{(a_1 + a_n) \cdot n}{2}$; na PG com q diferente de 1, $S_n = a_1 \cdot \frac{q^n - 1}{q - 1}$.
- Soma infinita da PG só converge com módulo de q menor que 1, valendo $S = \frac{a_1}{1 - q}$; interpolação exige contar intervalos, e o termo central é média aritmética na PA e média geométrica, em módulo, na PG.
- Crescimento linear é PA e exponencial é PG: juros simples e acréscimos fixos são PA; juros compostos, taxas percentuais, populações e meia-vida são PG.

## Fontes

- Brasil. Ministério da Educação. Base Nacional Comum Curricular: Matemática e suas Tecnologias no Ensino Médio. Brasília: MEC, 2018.
- Instituto Nacional de Estudos e Pesquisas Educacionais Anísio Teixeira (INEP). Matriz de Referência do ENEM: Matemática e suas Tecnologias.
- Dante, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- Iezzi, Gelson; Hazzan, Samuel. Fundamentos de Matemática Elementar, volume 4: Sequências, Matrizes, Determinantes e Sistemas. São Paulo: Atual.
- Lima, Elon Lages; Carvalho, Paulo Cezar Pinto; Wagner, Eduardo; Morgado, Augusto César. A Matemática do Ensino Médio, volume 2. Rio de Janeiro: SBM.
