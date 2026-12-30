# 23.2 - Arranjos e Combinações (Aprofundamento)

## 1. Intuição e Cenário Real

Escolher uma comissão é fácil. Escolher uma comissão em que um aluno específico precisa estar, outro não pode participar, e pelo menos duas meninas devem compor o grupo, já exige estratégia. Os problemas reais de contagem quase sempre trazem **restrições**, e é o tratamento correto dessas restrições que separa quem apenas decorou as fórmulas de quem realmente domina a análise combinatória.

Nesta parte, aprofundamos arranjos e combinações com quatro ferramentas: fixar quem entra e quem sai, somar casos para condições do tipo "pelo menos", usar a contagem complementar quando o proibido é mais fácil de contar, e aplicar os modelos à geometria, contando diagonais, triângulos e retas. Também tratamos do **arranjo com repetição**, em que os elementos podem ser reutilizados, como nas senhas e placas.

![Comissão de quatro alunos escolhida entre doze, com um aluno fixo dentro e outro fora, e polígono com diagonais contadas por combinação](images/arranjos-combinacoes-aprofundamento.svg)

## 2. Fundamentos Básicos

A restrição mais simples é a presença ou ausência obrigatória. Numa turma de doze alunos, quantas comissões de quatro incluem um aluno específico, digamos Ana? Fixamos Ana dentro da comissão e escolhemos os outros três entre os onze restantes: $C_{11,3} = 165$. E quantas comissões não incluem Ana? Escolhemos os quatro entre os outros onze: $C_{11,4} = 330$. Note que $165 + 330 = 495 = C_{12,4}$, o total sem restrição: toda comissão ou contém Ana ou não contém, e somar os dois casos confere a conta. Essa decomposição é um caso da **relação de Stifel**, $C_{n,p} = C_{n-1,p-1} + C_{n-1,p}$, que veremos com calma na parte avançada.

Com duas restrições simultâneas, fixamos as duas. Comissões de quatro que incluem Ana e excluem Bruno: fixada Ana dentro e Bruno fora, escolhemos três entre os dez restantes, $C_{10,3} = 120$. A regra geral é reduzir o universo: quem está garantido sai da escolha e diminui as vagas; quem está proibido sai do universo sem diminuir as vagas.

Condições sobre a composição do grupo pedem soma de casos. Numa turma com sete meninos e cinco meninas, quantas comissões de quatro têm exatamente duas meninas? Escolhemos duas meninas entre cinco, $C_{5,2} = 10$, e dois meninos entre sete, $C_{7,2} = 21$, multiplicando: $210$ comissões. Para "pelo menos duas meninas", somamos os casos com duas, três e quatro meninas: $210 + C_{5,3} \cdot C_{7,1} + C_{5,4} = 210 + 70 + 5 = 285$. Quando os casos permitidos são muitos, a contagem complementar pode ser mais curta: "pelo menos uma menina" é o total menos as comissões só de meninos, $C_{12,4} - C_{7,4} = 495 - 35 = 460$.

## 3. Aprofundamento Técnico e Mecanismos

A geometria é um campo fértil para combinações, porque escolher pontos sem ordem define objetos geométricos. Num conjunto de $n$ pontos, com três a três não colineares, cada trio define um triângulo: o número de triângulos é $C_{n,3}$. Com oito pontos nessas condições, são $C_{8,3} = 56$ triângulos. Cada par de pontos define uma reta: $C_{n,2}$ retas. Se alguns pontos forem colineares, os trios alinhados precisam ser subtraídos, pois não formam triângulo.

As diagonais de um polígono convexo de $n$ lados são segmentos ligando pares de vértices que não são lados. O total de pares de vértices é $C_{n,2}$; subtraindo os $n$ lados, obtemos o número de diagonais $d = C_{n,2} - n = \dfrac{n(n-3)}{2}$. Para um octógono, $d = \dfrac{8 \cdot 5}{2} = 20$ diagonais. A fórmula também pode ser lida vértice a vértice: de cada vértice saem $n-3$ diagonais, e cada diagonal é contada duas vezes, uma em cada extremidade.

O **arranjo com repetição** conta sequências de $p$ posições em que cada posição pode usar qualquer um dos $n$ elementos, inclusive repetindo: são $n^p$ sequências. Uma senha de quatro dígitos tem $10^4 = 10000$ possibilidades; uma placa no padrão antigo, com três letras e quatro algarismos, tem $26^3 \cdot 10^4$ possibilidades, mais de cento e setenta e cinco milhões. Comparando com o arranjo simples, a diferença é que aqui as escolhas não diminuem: cada posição tem sempre $n$ opções.

Restrições em arranjos seguem a mesma lógica de fixar posições. Quantos números de três algarismos distintos podem ser formados com os dígitos de um a nove, começando com algarismo par? A primeira posição tem quatro opções pares, a segunda tem oito opções restantes e a terceira, sete: $4 \cdot 8 \cdot 7 = 224$ números. Se o zero entrar no conjunto, ele não pode abrir o número, e a contagem pede cuidado extra com a primeira posição, um clássico de prova.

Por fim, problemas de apertos de mão e de jogos em turno único são combinações disfarçadas: se cada par de pessoas se cumprimenta uma vez, o total de cumprimentos entre $n$ pessoas é $C_{n,2}$. Num campeonato em que cada time enfrenta cada outro uma única vez, o número de jogos também é $C_{n,2}$; com turno e returno, dobra para $n(n-1)$, que é o arranjo $A_{n,2}$, pois mandante e visitante distinguem os jogos.

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM adora comissões com composição controlada, escolha de representantes com cotas, formações de equipes a partir de grupos diferentes e contagens geométricas simples. As palavras-gatilho são "exatamente", "pelo menos", "no máximo" e "todos de um mesmo tipo", que indicam soma de casos ou complementar.

A pegadinha mais frequente em "pelo menos um" é somar os casos um a um esquecendo algum, quando o complementar resolveria em uma linha: total menos nenhum. O erro oposto também existe: usar complementar quando os casos proibidos são mais numerosos que os permitidos. Antes de calcular, compare o tamanho dos dois lados e escolha o menor.

Outra armadilha é misturar os universos: ao escolher duas meninas entre cinco e dois meninos entre sete, multiplique as combinações, pois as escolhas são etapas independentes; somar seria contar comissões só de meninas ou só de meninos. Em geometria, o erro clássico é contar triângulos com vértices colineares ou esquecer de subtrair os lados na contagem de diagonais. Em números formados com algarismos, o zero na primeira posição e a exigência de algarismos distintos são os dois pontos que mais derrubam candidatos.

Também fique atento a restrições escondidas no contexto: uma comissão de quatro pessoas escolhida entre casais, uma equipe em que não pode haver dois alunos da mesma turma, um sorteio em que o mesmo nome não pode sair duas vezes. Traduza cada condição para a linguagem de fixar, excluir, somar casos ou complementar antes de abrir qualquer fórmula. E confira somando os casos complementares: se os casos que você contou mais os que você excluiu não fecham o total, algum caso ficou de fora ou foi contado duas vezes.

## 5. Exemplo Resolvido Passo a Passo

Uma turma tem oito meninos e seis meninas. De quantas maneiras pode ser formada uma comissão de cinco alunos com pelo menos três meninas?

Passo um: identificar os casos permitidos. A comissão pode ter três, quatro ou cinco meninas, completando as vagas restantes com meninos.

Passo dois: contar cada caso multiplicando as escolhas de meninas e de meninos. Com exatamente três meninas e dois meninos: $C_{6,3} \cdot C_{8,2} = 20 \cdot 28 = 560$. Com exatamente quatro meninas e um menino: $C_{6,4} \cdot C_{8,1} = 15 \cdot 8 = 120$. Com cinco meninas e nenhum menino: $C_{6,5} = 6$.

Passo três: somar os casos, pois são situações mutuamente exclusivas: $560 + 120 + 6 = 686$ comissões.

Como conferência, o total de comissões sem restrição é $C_{14,5} = 2002$, e as comissões com no máximo duas meninas somam $C_{8,5} + C_{6,1}C_{8,4} + C_{6,2}C_{8,3} = 56 + 420 + 840 = 1316$. Somando os dois lados, $686 + 1316 = 2002$, exatamente o total, o que confirma a contagem.

## Pontos-chave

- Presença obrigatória: fixe o elemento dentro e escolha o restante; ausência obrigatória: retire o elemento do universo.
- Composição exata do grupo: multiplique as combinações de cada tipo; "pelo menos" pede soma de casos ou complementar.
- "Pelo menos um" costuma ser total menos nenhum; escolha sempre o lado com menos casos.
- Geometria: triângulos de $n$ pontos são $C_{n,3}$, retas são $C_{n,2}$ e diagonais do polígono de $n$ lados são $\dfrac{n(n-3)}{2}$.
- Arranjo com repetição: $n^p$ sequências, como senhas e placas; as opções não diminuem a cada posição.
- Confira somando casos permitidos e excluídos: a soma deve reproduzir o total sem restrição.

## Fontes

- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson; HAZZAN, Samuel. Fundamentos de Matemática Elementar: Combinatória e Probabilidade. São Paulo: Atual.
- MORGADO, Augusto César de Oliveira; CARVALHO, João Bosco Pitombeira de; CARVALHO, Paulo Cezar Pinto; FERNANDEZ, Pedro. Análise Combinatória e Probabilidade. Rio de Janeiro: SBM.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
