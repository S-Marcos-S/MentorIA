# 27.1 - Números Binomiais (Fundamentos)

## 1. Intuição e Cenário Real

De uma turma de dez alunos, quantas comissões de três podem ser formadas? Se a ordem dos escolhidos importasse, seriam $10 \cdot 9 \cdot 8 = 720$ sequências, mas uma comissão com Ana, Bruno e Carla é a mesma, qualquer que seja a ordem em que os nomes foram sorteados. Cada comissão aparece $3! = 6$ vezes entre as sequências, uma para cada ordenação dos três membros. O número de comissões é, portanto, $\dfrac{720}{6} = 120$. Esse quociente, que conta escolhas sem ordem, é um **número binomial**, também chamado de coeficiente binomial.

Os números binomiais aparecem em toda a combinatória e na probabilidade: comissões, subconjuntos, mãos de cartas, sequências de sucessos e fracassos, e ainda como coeficientes no desenvolvimento de potências de binômios, como $(x + y)^5$. Dominar a sua definição, o cálculo eficiente e as primeiras propriedades é abrir a porta para o triângulo de Pascal e para o binômio de Newton, temas das próximas partes.

Nesta parte, fixamos a notação, a fórmula com fatoriais, o significado de contagem de subconjuntos, os casos extremos e a simetria que permite trocar uma escolha grande por uma pequena equivalente.

![Diagrama do número binomial com numerador e denominador, a fórmula com fatoriais e um exemplo calculado](images/numeros-binomiais.svg)

## 2. Fundamentos Básicos

Dados inteiros $n$ e $k$ com $0 \le k \le n$, o **número binomial** $n$ sobre $k$, indicado por $\binom{n}{k}$ e também escrito $C(n, k)$, é definido por:

$$\binom{n}{k} = \frac{n!}{k! \, (n-k)!}.$$

O número de cima, $n$, é o **numerador** do binomial, e o de baixo, $k$, é o **denominador** ou classe. O fatorial é o produto dos inteiros de um até o número: $5! = 5 \cdot 4 \cdot 3 \cdot 2 \cdot 1 = 120$, com a convenção $0! = 1$, que faz a fórmula funcionar também nos extremos.

O significado combinatório é o coração do conceito: $\binom{n}{k}$ conta os **subconjuntos de $k$ elementos** que podem ser formados a partir de um conjunto de $n$ elementos, sem considerar ordem. É exatamente o número de combinações simples de $n$ elementos tomados $k$ a $k$. Assim, $\binom{10}{3} = \dfrac{10!}{3! \, 7!} = \dfrac{10 \cdot 9 \cdot 8}{3 \cdot 2 \cdot 1} = 120$ comissões, como no exemplo inicial. Repare no cancelamento: em vez de calcular fatoriais enormes, escrevemos o numerador como produto de $k$ fatores decrescentes a partir de $n$ e dividimos por $k!$.

Os casos extremos têm leitura imediata. Escolher nenhum elemento só tem um jeito, o conjunto vazio: $\binom{n}{0} = 1$. Escolher todos também só tem um jeito: $\binom{n}{n} = 1$. Escolher um elemento tem $n$ jeitos: $\binom{n}{1} = n$. E escolher $n-1$ elementos equivale a deixar um de fora, também $n$ jeitos: $\binom{n}{n-1} = n$. Esses valores aparecem nas bordas do triângulo de Pascal e servem de conferência rápida em qualquer conta.

## 3. Aprofundamento Técnico e Mecanismos

A propriedade mais útil do cálculo é a **simetria dos complementares**: escolher $k$ elementos para ficar equivale a escolher os $n-k$ que ficam de fora, logo:

$$\binom{n}{k} = \binom{n}{n-k}.$$

Assim, $\binom{10}{8} = \binom{10}{2} = \dfrac{10 \cdot 9}{2} = 45$, bem mais fácil que o produto de oito fatores. A regra prática é sempre reduzir o denominador ao menor entre $k$ e $n-k$ antes de calcular. Pela fórmula, a simetria é visível: trocar $k$ por $n-k$ apenas permuta os dois fatoriais do denominador.

O cálculo eficiente segue um roteiro: primeiro aplicar a simetria se $k$ for maior que a metade de $n$; depois escrever o produto de $k$ fatores decrescentes a partir de $n$; por fim dividir por $k!$, simplificando frações pelo caminho para manter os números pequenos. Por exemplo, $\binom{12}{4} = \dfrac{12 \cdot 11 \cdot 10 \cdot 9}{4 \cdot 3 \cdot 2 \cdot 1} = \dfrac{11880}{24} = 495$, e simplificando antes, $12$ com $4$ e $3$, e $10$ com $2$, obtemos $11 \cdot 9 \cdot 5 = 495$ sem números grandes.

Também é importante reconhecer quando o binomial não se aplica: se a ordem importa, como em pódios, senhas ou cargos distintos dentro da comissão, a contagem é de arranjos, $n \cdot (n-1) \cdots (n-k+1)$, sem a divisão por $k!$. A pergunta decisiva é sempre a mesma: trocar a ordem dos escolhidos gera um caso novo ou o mesmo caso? Se gera o mesmo, é binomial; se gera um novo, é arranjo.

Por fim, o binomial é sempre um número inteiro, pois conta subconjuntos. Se a sua conta produzir fração, houve erro de cancelamento ou de fórmula. E ele cresce rápido com $n$: $\binom{20}{10} = 184756$, o que explica por que probabilidades de sequências específicas em muitas tentativas são tão pequenas, mesmo havendo muitas sequências possíveis.

Vale ainda um exemplo de leitura em probabilidade: numa mão de cinco cartas retirada de um baralho de cinquenta e duas, o total de mãos possíveis é $\binom{52}{5} = 2598960$, quase dois milhões e seiscentas mil. É esse denominador enorme, contado por um único binomial, que torna mãos específicas tão raras e que sustenta os cálculos de probabilidade em jogos de cartas. O mesmo raciocínio vale para loterias, em que escolher seis números entre sessenta gera $\binom{60}{6} = 50063860$ apostas possíveis, mais de cinquenta milhões, e uma única delas é a premiada.

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM, números binomiais aparecem em comissões, equipes, escolhas de questões, mãos de cartas e probabilidades com exatamente $k$ sucessos. O enunciado raramente pede o binomial pelo nome: ele descreve uma escolha sem ordem e espera que o aluno reconheça a combinação. Identificar se a ordem importa é, portanto, a habilidade central, mais que a fórmula em si.

A primeira pegadinha é usar arranjo onde é combinação, contando cada comissão várias vezes, uma por ordenação. A segunda é o inverso: dividir por $k!$ quando os cargos são distintos, como presidente, vice e secretário, situação em que a ordem cria casos diferentes. A terceira é calcular fatoriais gigantes sem cancelar, perdendo tempo e errando a aritmética; a simetria e o cancelamento prévio existem para evitar isso. A quarta é confundir numerador e denominador, escrevendo $\binom{k}{n}$ com $k$ menor que $n$, o que não faz sentido na definição elementar.

Outra armadilha é esquecer restrições do enunciado, como a comissão precisar de pelo menos uma mulher ou de um membro específico já escolhido. Nesses casos, fixa-se quem é obrigatório e escolhe-se o restante entre os demais, reduzindo $n$ e $k$ ao mesmo tempo. E há ainda os problemas de probabilidade em que o binomial aparece duas vezes, nos casos favoráveis e nos possíveis, exigindo cuidado para não simplificar o que não é comum.

Por fim, desconfie de resultados fracionários ou de binomiais com denominador maior que o numerador: são sinais de leitura errada. E lembre que $\binom{n}{0} = \binom{n}{n} = 1$, não zero: escolher nenhum ou todos é uma escolha válida e única.

## 5. Exemplo Resolvido Passo a Passo

Uma equipe de basquete tem doze jogadores. De quantas maneiras o técnico pode escolher os cinco que entram em quadra, sem considerar posições? E se um dos jogadores já estiver garantido entre os cinco?

Passo um: sem posições, a ordem dos cinco não importa, e a contagem é o binomial $\binom{12}{5}$. Calculando com cancelamento: $\binom{12}{5} = \dfrac{12 \cdot 11 \cdot 10 \cdot 9 \cdot 8}{5 \cdot 4 \cdot 3 \cdot 2 \cdot 1}$. Simplificando, $10$ com $5$ e $2$, $12$ com $4$ e $3$, resta $11 \cdot 9 \cdot 8 = 792$ maneiras.

Passo dois: com um jogador garantido, restam quatro vagas para escolher entre os outros onze jogadores: $\binom{11}{4} = \dfrac{11 \cdot 10 \cdot 9 \cdot 8}{4 \cdot 3 \cdot 2 \cdot 1} = 330$ maneiras.

Repare como a restrição reduziu os dois números do binomial: um elemento já escolhido sai do total e ocupa uma das vagas. Esse gesto, fixar o obrigatório e escolher o restante, resolve grande parte das questões de comissão com condição.

## Pontos-chave

- Definição: $\binom{n}{k} = \dfrac{n!}{k! \, (n-k)!}$, contando subconjuntos de $k$ elementos entre $n$, sem ordem.
- Cálculo eficiente: produto de $k$ fatores decrescentes a partir de $n$, dividido por $k!$, com cancelamentos antes de multiplicar.
- Simetria dos complementares: $\binom{n}{k} = \binom{n}{n-k}$; escolher quem fica é escolher quem sai.
- Extremos: $\binom{n}{0} = \binom{n}{n} = 1$ e $\binom{n}{1} = \binom{n}{n-1} = n$, com $0! = 1$.
- Ordem importa ou não decide entre arranjo e binomial; membro obrigatório reduz $n$ e $k$ ao mesmo tempo.

## Fontes

- MORGADO, Augusto César; CARVALHO, João Bosco Pitombeira; CARVALHO, Paulo Cezar Pinto; FERNANDEZ, Pedro. Análise Combinatória e Probabilidade. Rio de Janeiro: SBM.
- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
