# 22.1 - Permutações (Fundamentos)

## 1. Intuição e Cenário Real

Quatro amigos vão tirar uma foto em fila. Quantas fotos diferentes eles conseguem fazer apenas trocando de lugar entre si? Se tentarmos listar na mão, logo percebemos que a lista cresce rápido: são vinte e quatro fotos. Com cinco amigos, cento e vinte. Com dez pessoas numa fila, mais de três milhões e meio de ordens possíveis. A **permutação** é a ferramenta da análise combinatória que conta exatamente isso: de quantas maneiras podemos **ordenar todos os elementos** de um conjunto, usando cada um deles uma única vez.

A ideia aparece em situações muito concretas. A ordem dos livros numa prateleira, a sequência das músicas de uma apresentação, o pódio completo de uma final com todos os atletas, os anagramas de uma palavra, a ordem de atendimento de uma fila. Em todos esses casos, os elementos são os mesmos; o que muda é a posição de cada um. E posição, aqui, importa: a foto com Ana na esquerda e Bruno na direita é diferente da foto com Bruno na esquerda e Ana na direita.

Nesta primeira parte, construímos a base: o **princípio fundamental da contagem**, o **fatorial** e a fórmula da **permutação simples**, $P_n = n!$, com os primeiros cuidados para não errar em prova.

![Quatro pessoas em fila com as escolhas de cada posição, quatro, três, duas e uma possibilidades, totalizando vinte e quatro permutações](images/permutacoes-fundamentos.svg)

## 2. Fundamentos Básicos

Tudo começa no **princípio fundamental da contagem**, também chamado de princípio multiplicativo: se uma decisão é tomada em etapas, e a primeira etapa tem $a$ possibilidades, a segunda tem $b$ possibilidades para cada escolha da primeira, e assim por diante, o total de maneiras de completar a decisão é o produto $a \cdot b \cdot \ldots$ das possibilidades de cada etapa. É esse princípio que sustenta quase toda a análise combinatória.

Para contar as fotos dos quatro amigos, pensamos posição por posição. Para a primeira posição da fila, há $4$ escolhas. Escolhida a primeira pessoa, restam $3$ para a segunda posição. Depois, $2$ para a terceira e $1$ para a última. Pelo princípio multiplicativo, o total é $4 \cdot 3 \cdot 2 \cdot 1 = 24$.

Esse produto decrescente tem nome e símbolo próprios: o **fatorial** de um número natural $n$, escrito $n!$ e lido "n fatorial", é o produto de todos os inteiros de $n$ até $1$:

$$n! = n \cdot (n-1) \cdot (n-2) \cdots 2 \cdot 1.$$

Assim, $1! = 1$, $2! = 2$, $3! = 6$, $4! = 24$, $5! = 120$, $6! = 720$ e $7! = 5040$. Por convenção, $0! = 1$, uma definição que parece estranha no início, mas que mantém as fórmulas da combinatória funcionando nos casos extremos. Repare também na relação de recorrência: $n! = n \cdot (n-1)!$. Ela permite simplificar frações de fatoriais sem calcular os números gigantes: por exemplo, $\dfrac{8!}{6!} = 8 \cdot 7 = 56$, porque o $6!$ cancela com a parte final do $8!$.

Uma **permutação simples** de $n$ elementos distintos é qualquer ordenação de todos esses elementos. Como a contagem posição por posição produz exatamente o produto $n \cdot (n-1) \cdots 1$, o número de permutações simples é

$$P_n = n!$$

Três condições definem o uso dessa fórmula: todos os elementos são **distintos**, todos eles são **usados** e a **ordem importa**. Se alguma condição falhar, o modelo de contagem muda, como veremos nas próximas partes com elementos repetidos e com a escolha de apenas parte dos elementos.

## 3. Aprofundamento Técnico e Mecanismos

O exemplo clássico de permutação com letras é o **anagrama**: qualquer sequência formada com todas as letras de uma palavra, tenha ela significado ou não. A palavra LIVRO tem cinco letras distintas, logo admite $5! = 120$ anagramas. A palavra ESCOLA tem seis letras distintas, portanto $6! = 720$ anagramas. Já em palavras com letras repetidas, como BANANA, a fórmula simples contaria sequências iguais mais de uma vez, e é por isso que a permutação com repetição, tema da próxima parte, divide o fatorial pelas repetições.

Restrições simples de posição se resolvem fixando o que está determinado e permutando o restante. Quantos anagramas de LIVRO começam com a letra L? Fixada a primeira letra, restam quatro letras distintas para ordenar: $4! = 24$. Quantos começam com vogal? Há duas vogais, I e O, para a primeira posição; para cada uma, as outras quatro letras se ordenam de $4! = 24$ maneiras. Total: $2 \cdot 24 = 48$ anagramas. O raciocínio é sempre o mesmo: trate as etapas com restrição primeiro e multiplique pelas possibilidades das demais.

Outra situação frequente é a de elementos que devem ficar **juntos**. Se, numa fila de cinco pessoas, duas delas, Ana e Bruno, querem ficar lado a lado, amarramos os dois num **bloco** único. Passamos a ordenar quatro unidades: o bloco e as outras três pessoas, o que dá $4! = 24$ ordens. Mas dentro do bloco, Ana e Bruno podem trocar de lugar, gerando $2! = 2$ ordens internas. O total é $24 \cdot 2 = 48$ filas. Esquecer a permutação interna do bloco é um dos erros mais comuns nesse tipo de questão.

Vale ainda comparar o crescimento do fatorial com outras contagens. Ordenar dez elementos distintos já produz $10! = 3\,628\,800$ sequências, e $15!$ passa de um trilhão. É por isso que senhas e embaralhamentos são tão seguros na prática: um baralho de cinquenta e duas cartas pode ser ordenado de $52!$ maneiras, um número com sessenta e oito algarismos, maior do que qualquer estimativa do número de átomos de um planeta. A permutação cresce mais rápido do que qualquer potência de base fixa, e reconhecer esse crescimento ajuda a estimar ordens de grandeza em questões de interpretação.

Por fim, note a diferença entre permutar e apenas escolher. Se de cinco amigos apenas três vão aparecer na foto, já não usamos todos os elementos, e a contagem deixa de ser uma permutação simples: esse é o território dos arranjos e das combinações, que estudaremos no próximo tópico. A pergunta que decide o modelo é sempre: todos os elementos entram na ordenação?

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM, a permutação raramente aparece com esse nome. Ela vem disfarçada de ordem de apresentação de trabalhos, disposição de objetos numa vitrine, sequência de tarefas, formação de filas ou anagramas. O sinal de reconhecimento é a frase "de quantas maneiras diferentes podem ser organizados", com todos os elementos participando e a ordem gerando resultados distintos.

A primeira pegadinha é aplicar $n!$ quando nem todos os elementos são usados ou quando há elementos repetidos. Antes de usar a fórmula, confira as três condições: distintos, todos usados, ordem importa. A segunda pegadinha é esquecer a permutação interna de um bloco de elementos juntos, contando apenas a ordem dos blocos. A terceira é tratar $0!$ como zero: por definição, $0! = 1$. A quarta é expandir fatoriais enormes em vez de simplificar: em frações como $\dfrac{10!}{8!}$, cancele primeiro e calcule depois, obtendo $10 \cdot 9 = 90$.

Também é comum a questão pedir o contrário: dado o número de ordens, descobrir quantos elementos há. Se uma fila admite $720$ ordens, procuramos $n$ com $n! = 720$, ou seja, $n = 6$. Conhecer de cor os fatoriais até $7!$ resolve esse tipo de item em segundos. E atenção às restrições de extremidade: "começa com" e "termina com" pedem fixar posições antes de permutar o meio; quando as duas extremidades têm condições ao mesmo tempo, fixe as duas e permute apenas o que sobrou.

## 5. Exemplo Resolvido Passo a Passo

Uma escola vai organizar a ordem de apresentação de seis trabalhos de feira de ciências, identificados pelas letras A, B, C, D, E e F. De quantas maneiras a ordem pode ser montada, sabendo que o trabalho A deve ser o primeiro e os trabalhos B e C devem ficar um logo após o outro, em qualquer ordem entre si?

Passo um: fixar o que está determinado. O trabalho A ocupa a primeira posição, sem escolha. Restam cinco trabalhos para as cinco posições seguintes.

Passo dois: tratar B e C como um bloco. As unidades a ordenar são o bloco BC e os trabalhos D, E e F, totalizando quatro unidades distintas, que podem ser ordenadas de $4! = 24$ maneiras.

Passo três: contar a ordem interna do bloco. B e C podem aparecer como BC ou CB, ou seja, $2! = 2$ possibilidades.

Passo quatro: multiplicar as etapas pelo princípio fundamental da contagem: $1 \cdot 24 \cdot 2 = 48$. Portanto, há quarenta e oito ordens de apresentação possíveis. Sem nenhuma restrição, seriam $6! = 720$ ordens; as duas condições reduziram bastante o total, o que faz sentido como conferência de ordem de grandeza.

## Pontos-chave

- Permutação simples ordena todos os $n$ elementos distintos, com a ordem importando: $P_n = n!$.
- O fatorial é $n! = n \cdot (n-1) \cdots 1$, com $0! = 1$ e a recorrência $n! = n \cdot (n-1)!$, útil para simplificar frações.
- A contagem posição por posição usa o princípio fundamental da contagem: multiplique as possibilidades de cada etapa.
- Restrição de posição: fixe o elemento determinado e permute o restante; vogal ou consoante inicial multiplica pelas opções daquela posição.
- Elementos juntos formam um bloco: permute os blocos e multiplique pela permutação interna de cada bloco.
- Antes de usar $n!$, confira: elementos distintos, todos usados e ordem relevante.

## Fontes

- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson; HAZZAN, Samuel. Fundamentos de Matemática Elementar: Combinatória e Probabilidade. São Paulo: Atual.
- MORGADO, Augusto César de Oliveira; CARVALHO, João Bosco Pitombeira de; CARVALHO, Paulo Cezar Pinto; FERNANDEZ, Pedro. Análise Combinatória e Probabilidade. Rio de Janeiro: SBM.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
