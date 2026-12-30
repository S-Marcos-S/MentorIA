# 23.1 - Arranjos e Combinações (Fundamentos)

## 1. Intuição e Cenário Real

Dez atletas disputam uma final. Quantos pódios diferentes podem se formar, com ouro, prata e bronze? Agora imagine que os mesmos dez atletas vão escolher três representantes para uma foto oficial, sem cargos nem ordem entre eles. Quantos grupos de três podem ser formados? As duas perguntas parecem gêmeas, mas as respostas são bem diferentes: setecentos e vinte pódios contra cento e vinte grupos. A diferença está numa única pergunta: **a ordem importa?**

No pódio, trocar o campeão com o vice muda o resultado, então a ordem importa: é um **arranjo**. No grupo de representantes, trocar a ordem em que os nomes são citados não muda o grupo, então a ordem não importa: é uma **combinação**. Dominar essa distinção é o coração da análise combinatória, porque quase todo problema de contagem em prova se resume a escolher o modelo certo entre permutação, arranjo e combinação.

Nesta parte, definimos os dois modelos, deduzimos as fórmulas $A_{n,p} = \dfrac{n!}{(n-p)!}$ e $C_{n,p} = \dfrac{n!}{p!\,(n-p)!}$, e treinamos o reconhecimento de cada um pelo enunciado.

![Dez atletas formando pódio com ordem importando, setecentos e vinte arranjos, e grupo de três representantes sem ordem, cento e vinte combinações](images/arranjos-combinacoes-fundamentos.svg)

## 2. Fundamentos Básicos

Um **arranjo simples** de $n$ elementos tomados $p$ a $p$ é qualquer sequência ordenada de $p$ elementos distintos escolhidos entre os $n$. Contamos posição por posição: para a primeira posição, $n$ escolhas; para a segunda, $n-1$; e assim por diante, até a $p$-ésima posição, com $n-p+1$ escolhas. O produto dessas $p$ parcelas é

$$A_{n,p} = n \cdot (n-1) \cdots (n-p+1) = \frac{n!}{(n-p)!}.$$

Para o pódio com dez atletas, $A_{10,3} = 10 \cdot 9 \cdot 8 = 720$. Repare que a permutação simples é o caso particular em que usamos todos os elementos: $A_{n,n} = \dfrac{n!}{0!} = n! = P_n$, o que explica o papel da convenção $0! = 1$.

Uma **combinação simples** de $n$ elementos tomados $p$ a $p$ é qualquer subconjunto de $p$ elementos distintos escolhidos entre os $n$, sem ordem. Para deduzi-la, observe que cada grupo de $p$ elementos pode ser ordenado de $p!$ maneiras, gerando $p!$ arranjos. Como o total de arranjos é $A_{n,p}$, o número de grupos é esse total dividido por $p!$:

$$C_{n,p} = \frac{A_{n,p}}{p!} = \frac{n!}{p!\,(n-p)!}.$$

Para os representantes, $C_{10,3} = \dfrac{10 \cdot 9 \cdot 8}{3 \cdot 2 \cdot 1} = \dfrac{720}{6} = 120$ grupos. O número $C_{n,p}$ também é escrito como $\binom{n}{p}$ e lido "n escolhe p", a notação dos coeficientes binomiais.

A relação $A_{n,p} = C_{n,p} \cdot p!$ resume a diferença entre os modelos: o arranjo escolhe e ordena; a combinação apenas escolhe. Sempre que estiver em dúvida, faça o **teste da troca**: pegue dois elementos do agrupamento e troque suas posições ou a ordem em que foram escolhidos. Se o resultado for considerado diferente pelo enunciado, é arranjo; se for o mesmo resultado, é combinação.

## 3. Aprofundamento Técnico e Mecanismos

O reconhecimento pelo contexto segue padrões bem estáveis. Arranjo aparece em pódios, senhas sem repetição, cargos distintos como presidente, vice e secretário, sequências e filas parciais. Combinação aparece em comissões, equipes, grupos, escolhas de itens, apertos de mão e sorteios de conjuntos. Mas o contexto pode enganar: uma comissão com presidente, relator e secretário definidos é arranjo, porque os cargos distinguem as posições; já um pódio em que só importa quem são os três medalhistas, sem distinguir as medalhas, seria combinação.

O cálculo eficiente pede simplificação antes de multiplicar. Em $C_{12,4} = \dfrac{12 \cdot 11 \cdot 10 \cdot 9}{4 \cdot 3 \cdot 2 \cdot 1}$, cancele o $12$ com o $4 \cdot 3$, o $10$ com o $2$, e o resultado sai sem números grandes: $11 \cdot 5 \cdot 9 = 495$. Em arranjos, o produto tem exatamente $p$ fatores decrescentes a partir de $n$; escrever os fatores é mais rápido e seguro do que expandir fatoriais.

Duas propriedades da combinação merecem destaque desde já. A **simetria**: $C_{n,p} = C_{n,n-p}$, pois escolher os $p$ que entram equivale a escolher os $n-p$ que ficam de fora. Assim, $C_{10,8} = C_{10,2} = 45$, muito mais fácil de calcular. E os casos extremos: $C_{n,0} = C_{n,n} = 1$ e $C_{n,1} = n$. A simetria é também uma estratégia de prova: sempre que $p$ for maior que a metade de $n$, troque $p$ por $n-p$ antes de calcular.

Problemas mistos combinam escolha e ordenação em etapas. Para formar uma equipe de três jogadores entre dez, com um deles designado capitão, primeiro escolhemos o grupo, $C_{10,3} = 120$, e depois o capitão entre os três, $3$ opções, totalizando $360$ equipes com capitão. Alternativamente, escolhemos o capitão primeiro, $10$ opções, e depois os outros dois entre os nove restantes, $C_{9,2} = 36$, chegando aos mesmos $360$. Contar o mesmo objeto por dois caminhos e obter o mesmo número é uma conferência poderosa.

Note ainda o que esses modelos não cobrem: elementos repetidos ou escolhas com reposição. Uma senha de três dígitos em que os algarismos podem se repetir não é arranjo simples, e sim $10^3 = 1000$ possibilidades pelo princípio multiplicativo. Identificar se a repetição é permitida é tão importante quanto decidir se a ordem importa.

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM cobra arranjos e combinações em contextos de formação de equipes, escolha de representantes, senhas, placas, sorteios e organização de eventos. A questão típica não pede a fórmula pelo nome; ela descreve a situação e espera que você monte o modelo. Por isso, o teste da troca é a sua primeira ferramenta de leitura.

A pegadinha mais comum é usar arranjo onde a ordem não importa, inflando a resposta por um fator $p!$, ou usar combinação onde há cargos distintos, reduzindo a resposta. Outra é confundir os papéis de $n$ e $p$: $n$ é o total de elementos disponíveis e $p$ é quantos são escolhidos; trocar os dois produz números sem sentido. Há também o erro de contar senhas com repetição permitida como arranjo simples, esquecendo que o enunciado não proibiu repetir algarismos.

Em questões com alternativas numéricas próximas, os distratores costumam ser exatamente os resultados dos modelos trocados: para o pódio de dez atletas, as opções incluiriam $120$ ao lado de $720$. Se a sua resposta coincide com um distrator "óbvio", vale refazer o teste da troca antes de marcar. E atenção às palavras que mudam tudo: "pelo menos", "no máximo", "exatamente" e "todos" indicam soma de casos ou contagem complementar, técnicas que aprofundaremos na próxima parte.

Por fim, lembre que combinação conta subconjuntos, e subconjunto não tem ordem nem repetição. Se o problema envolve escolher itens de tipos diferentes, como dois sabores entre seis e uma cobertura entre quatro, multiplique as combinações de cada tipo pelo princípio fundamental da contagem, em vez de juntar tudo num único $C_{n,p}$.

## 5. Exemplo Resolvido Passo a Passo

Uma turma tem doze alunos. De quantas maneiras é possível escolher uma comissão de quatro alunos e, entre eles, designar um presidente e um secretário, cargos ocupados por alunos diferentes da comissão?

Passo um: escolher a comissão. Como a ordem dos quatro nomes não importa, usamos combinação: $C_{12,4} = \dfrac{12 \cdot 11 \cdot 10 \cdot 9}{4 \cdot 3 \cdot 2 \cdot 1} = 495$ comissões possíveis.

Passo dois: designar os cargos dentro da comissão escolhida. Para presidente, há quatro opções; para secretário, restam três. Pelo princípio multiplicativo, são $4 \cdot 3 = 12$ maneiras de distribuir os cargos em cada comissão.

Passo três: multiplicar as etapas: $495 \cdot 12 = 5940$ maneiras no total.

Como conferência, conte por outro caminho: escolha primeiro o presidente entre os doze, depois o secretário entre os onze restantes, e por fim os outros dois membros da comissão entre os dez que sobraram: $12 \cdot 11 \cdot C_{10,2} = 132 \cdot 45 = 5940$. Os dois caminhos concordam, como deve ser.

## Pontos-chave

- Arranjo simples: escolher $p$ entre $n$ com ordem importando, $A_{n,p} = \dfrac{n!}{(n-p)!}$, produto de $p$ fatores decrescentes.
- Combinação simples: escolher $p$ entre $n$ sem ordem, $C_{n,p} = \dfrac{n!}{p!\,(n-p)!}$.
- A relação $A_{n,p} = C_{n,p} \cdot p!$ mostra que o arranjo é a combinação seguida de ordenação.
- Teste da troca: se trocar dois elementos muda o resultado, é arranjo; se não muda, é combinação.
- Simetria da combinação: $C_{n,p} = C_{n,n-p}$; troque $p$ por $n-p$ quando isso simplificar a conta.
- Repetição permitida muda o modelo: senhas com dígitos repetidos usam o princípio multiplicativo, como $10^3$.

## Fontes

- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson; HAZZAN, Samuel. Fundamentos de Matemática Elementar: Combinatória e Probabilidade. São Paulo: Atual.
- MORGADO, Augusto César de Oliveira; CARVALHO, João Bosco Pitombeira de; CARVALHO, Paulo Cezar Pinto; FERNANDEZ, Pedro. Análise Combinatória e Probabilidade. Rio de Janeiro: SBM.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
