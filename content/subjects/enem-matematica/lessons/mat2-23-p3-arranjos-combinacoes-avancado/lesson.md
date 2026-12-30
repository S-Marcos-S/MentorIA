# 23.3 - Arranjos e Combinações (Avançado)

## 1. Intuição e Cenário Real

Comprar três sorvetes numa loja com cinco sabores, podendo repetir sabor, é uma escolha em que a ordem não importa, mas a repetição é permitida. Quantos pedidos diferentes existem? Nem arranjo simples nem combinação simples respondem, porque ambos proíbem repetição. A resposta pede um modelo novo, a **combinação completa**, também chamada de combinação com repetição, resolvida pelo método das **estrelas e barras**.

Nesta parte avançada, completamos o mapa dos modelos de contagem: combinação com repetição, soluções inteiras de equações, o **triângulo de Pascal** com a **relação de Stifel** e a ligação com o **binômio de Newton**. São as ferramentas que resolvem os problemas mais difíceis de combinatória em vestibulares e que sustentam, mais adiante, o cálculo de probabilidades com contagem.

![Três sorvetes escolhidos entre cinco sabores com repetição, representados por estrelas e barras, e triângulo de Pascal com a relação de Stifel](images/arranjos-combinacoes-avancado.svg)

## 2. Fundamentos Básicos

Na **combinação completa** de $n$ tipos tomados $p$ a $p$, escolhemos $p$ itens com reposição, sem que a ordem importe. Para contar os pedidos de três sorvetes entre cinco sabores, representamos cada pedido por uma sequência de estrelas e barras: três estrelas para os sorvetes e quatro barras separando os cinco sabores. Um pedido com dois de chocolate e um de morango, por exemplo, vira uma sequência em que as estrelas aparecem nos compartimentos correspondentes. Cada pedido corresponde a uma única sequência de três estrelas e quatro barras, e cada sequência corresponde a um pedido. Contar as sequências é escolher as posições das estrelas entre as sete posições totais: $C_{7,3} = 35$ pedidos.

Generalizando, o número de combinações completas de $n$ tipos tomados $p$ a $p$ é

$$CR_{n,p} = C_{n+p-1,\,p} = \frac{(n+p-1)!}{p!\,(n-1)!}.$$

O método das estrelas e barras é a tradução visual dessa fórmula: $p$ estrelas e $n-1$ barras, totalizando $n+p-1$ símbolos, dos quais escolhemos as posições de um dos tipos.

A mesma contagem resolve equações em inteiros não negativos. O número de soluções de $x + y + z = 10$ com $x, y, z$ inteiros maiores ou iguais a zero é o número de maneiras de distribuir dez unidades idênticas em três variáveis: $C_{10+3-1,\,2} = C_{12,2} = 66$ soluções. Se cada variável deve ser pelo menos um, entregamos uma unidade a cada uma e distribuímos as sete restantes livremente: $C_{7+2,\,2} = C_{9,2} = 36$ soluções. Essa técnica de "entregar o mínimo primeiro" resolve restrições de cota inferior em distribuições de objetos idênticos, como repartir balas entre crianças garantindo que cada uma receba pelo menos uma.

## 3. Aprofundamento Técnico e Mecanismos

Os números $C_{n,p}$ se organizam no **triângulo de Pascal**, em que a linha $n$ traz os valores de $C_{n,0}, C_{n,1}, \ldots, C_{n,n}$. As primeiras linhas são $1$; $1, 1$; $1, 2, 1$; $1, 3, 3, 1$; $1, 4, 6, 4, 1$; $1, 5, 10, 10, 5, 1$. Cada número interno é a soma dos dois números acima dele, o que expressa a **relação de Stifel**:

$$C_{n,p} = C_{n-1,p-1} + C_{n-1,p}.$$

A interpretação combinatória é a que já usamos: fixado um elemento específico, os subconjuntos de $p$ elementos ou o contêm, e escolhemos os outros $p-1$ entre os $n-1$ restantes, ou não o contêm, e escolhemos os $p$ entre os $n-1$ restantes. A soma da linha $n$ do triângulo é $2^n$, pois cada um dos $n$ elementos pode estar dentro ou fora de um subconjunto: o total de subconjuntos de um conjunto com $n$ elementos é $2^n$, incluindo o conjunto vazio e o conjunto todo.

O triângulo de Pascal é também a tabela dos coeficientes do **binômio de Newton**: $(a+b)^n = \sum_{p=0}^{n} C_{n,p}\, a^{n-p} b^p$. Em $(x+2)^5$, o coeficiente de $x^3$ é $C_{5,2} \cdot 2^2 = 10 \cdot 4 = 40$, pois escolhemos em quais dois dos cinco fatores entra o termo $2$. Essa leitura por escolha explica por que os coeficientes são combinações: expandir o produto é decidir, fator a fator, qual parcela entra.

Problemas avançados frequentemente misturam os modelos em etapas: escolher um grupo por combinação, ordenar parte dele por arranjo, distribuir itens idênticos por estrelas e barras. A disciplina é decompor o problema em etapas independentes, identificar o modelo de cada etapa pelo teste da troca e pela permissão de repetição, e multiplicar os resultados. Quando as etapas não são independentes, divida em casos mutuamente exclusivos e some.

Um exemplo de mistura: de quantas maneiras podemos distribuir cinco balas idênticas entre três crianças e depois escolher uma delas para receber um prêmio extra? As distribuições são $C_{5+2,\,2} = C_{7,2} = 21$ e a escolha da criança premiada tem três opções, totalizando $63$ resultados. Outro exemplo: formar uma senha com três letras distintas e dois dígitos distintos, em posições fixas de letras e dígitos, é $A_{26,3} \cdot A_{10,2} = 15600 \cdot 90 = 1\,404\,000$ senhas. Reconhecer a estrutura em etapas é metade da solução.

Por fim, a simetria $C_{n,p} = C_{n,n-p}$ e a relação de Stifel permitem calcular combinações grandes sem fatoriais gigantes, e também provar identidades. A soma alternada de uma linha do triângulo é zero, o que significa que um conjunto com $n$ elementos tem tantos subconjuntos com quantidade par de elementos quanto com quantidade ímpar, para $n$ maior ou igual a um. Resultados assim aparecem em questões teóricas de vestibulares tradicionais.

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM, a combinação completa aparece disfarçada de compra de itens com repetição, distribuição de objetos idênticos e escolha de sabores, cores ou modelos podendo repetir. O sinal é a frase "podendo repetir" combinada com ordem irrelevante. Se a ordem importar e a repetição for permitida, o modelo é o arranjo com repetição, $n^p$; confundir os dois é a pegadinha central deste nível.

O mapa completo de decisão tem duas perguntas. Primeira: a ordem importa? Segunda: pode repetir? Ordem importa sem repetição é arranjo simples; ordem importa com repetição é $n^p$; ordem não importa sem repetição é combinação simples; ordem não importa com repetição é combinação completa, $C_{n+p-1,p}$. E quando todos os elementos são usados e ordenados, estamos na permutação, com ou sem repetição conforme os elementos sejam distintos ou não.

Nas equações em inteiros, o erro clássico é esquecer de ajustar as cotas: se cada variável deve ser pelo menos um, subtraia o mínimo antes de aplicar estrelas e barras; se houver cota máxima, pode ser preciso inclusão-exclusão. No binômio, a pegadinha é esquecer de elevar o segundo termo à potência correspondente ao escolher o coeficiente, ou trocar o expoente do termo procurado. E no triângulo de Pascal, lembre que a linha começa em $n = 0$; a soma $2^n$ e os coeficientes dependem dessa indexação.

Uma conferência útil para distribuições: teste com números pequenos listáveis. Distribuir duas balas idênticas entre duas crianças tem três resultados, e a fórmula dá $C_{2+1,\,1} = 3$. Se a sua montagem não reproduz o caso pequeno, o modelo está errado, por mais bonita que a conta pareça.

## 5. Exemplo Resolvido Passo a Passo

De quantas maneiras é possível distribuir oito livros idênticos entre quatro alunos, de modo que cada aluno receba pelo menos um livro?

Passo um: garantir o mínimo. Entregamos um livro a cada aluno, consumindo quatro dos oito livros. Restam quatro livros idênticos para distribuir livremente entre os quatro alunos, podendo algum aluno não receber nenhum adicional.

Passo dois: aplicar estrelas e barras à distribuição livre. São quatro estrelas, os livros restantes, e três barras separando os quatro alunos, totalizando sete símbolos. Escolhemos as posições das três barras entre as sete: $C_{7,3} = 35$.

Passo três: concluir. Há trinta e cinco maneiras de distribuir os oito livros idênticos entre os quatro alunos com cada um recebendo pelo menos um.

Como conferência, a distribuição sem a exigência de mínimo seria $C_{8+3,\,3} = C_{11,3} = 165$ maneiras. As trinta e cinco com todos recebendo pelo menos um são uma parte razoável desse total, e o método de entregar o mínimo primeiro transformou um problema com restrição num problema livre, que é exatamente a estratégia geral para cotas inferiores.

## Pontos-chave

- Combinação completa, ordem irrelevante com repetição: $CR_{n,p} = C_{n+p-1,\,p}$, pelo método das estrelas e barras.
- Soluções inteiras não negativas de $x_1 + \cdots + x_n = p$ são $C_{n+p-1,\,p}$; cotas mínimas se resolvem entregando o mínimo primeiro.
- Relação de Stifel: $C_{n,p} = C_{n-1,p-1} + C_{n-1,p}$, a regra de construção do triângulo de Pascal.
- A soma da linha $n$ de Pascal é $2^n$, o total de subconjuntos de um conjunto com $n$ elementos.
- Binômio de Newton: os coeficientes de $(a+b)^n$ são as combinações $C_{n,p}$, por escolha dos fatores.
- Mapa de decisão: ordem importa ou não, repetição permitida ou não; essas duas respostas escolhem o modelo.

## Fontes

- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson; HAZZAN, Samuel. Fundamentos de Matemática Elementar: Combinatória e Probabilidade. São Paulo: Atual.
- MORGADO, Augusto César de Oliveira; CARVALHO, João Bosco Pitombeira de; CARVALHO, Paulo Cezar Pinto; FERNANDEZ, Pedro. Análise Combinatória e Probabilidade. Rio de Janeiro: SBM.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
