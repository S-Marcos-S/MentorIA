# 12.2 - Ângulos na Circunferência (Aprofundamento)

## 1. Intuição e Cenário Real

Na parte anterior, o vértice do ângulo estava em dois lugares privilegiados: no centro ou sobre a circunferência. Mas as figuras reais são menos comportadas: duas cordas se cruzam dentro do círculo, duas secantes partem de um ponto de fora, uma tangente encontra uma corda exatamente sobre a linha. Cada posição nova do vértice gera uma regra nova, e todas elas são variações de um mesmo tema: o ângulo é metade de uma soma ou de uma diferença de arcos.

A classificação completa é feita pela posição do vértice. No centro, ângulo central, igual ao arco. Sobre a circunferência, ângulo inscrito ou de segmento, metade do arco. Dentro do círculo, sem ser o centro, ângulo interno, metade da soma dos arcos interceptados. Fora do círculo, ângulo externo, metade da diferença dos arcos interceptados. Quem classifica pelo vértice nunca precisa decorar a fórmula isolada: ela segue da posição.

Nesta parte tratamos do ângulo de segmento, entre tangente e corda, do ângulo interno formado por duas cordas e do ângulo externo formado por secantes e tangentes, fechando com o arco capaz. O método continua o mesmo: localizar o vértice, identificar os arcos que os lados interceptam e aplicar soma ou diferença, sempre dividindo por dois.

![Diagrama de ângulos interno, externo e de segmento formados por cordas, secantes e tangente](images/angulos-circunferencia-aprofundamento.svg)

## 2. Fundamentos Básicos

O **ângulo de segmento**, também chamado semi-inscrito, tem vértice sobre a circunferência e é formado por uma tangente e uma corda que parte do ponto de tangência. Sua medida é metade do arco interceptado pela corda, exatamente como um ângulo inscrito. Se a corda subtende um arco de $110^\circ$, o ângulo entre a tangente e a corda, do lado correspondente, mede $55^\circ$; o ângulo do outro lado, suplementar, mede $125^\circ$ e enxerga o arco maior. O ângulo de segmento é igual ao ângulo inscrito que subtende o mesmo arco no segmento oposto, fato conhecido como teorema do segmento alterno.

O **ângulo interno** é formado por duas cordas que se cruzam dentro do círculo, num ponto que não é o centro. Se as cordas são $AB$ e $CD$, cruzando-se em $P$, o ângulo $APC$ intercepta o arco $AC$ e seu oposto pelo vértice intercepta o arco $BD$; a medida é metade da soma: $APC = \dfrac{\text{arco } AC + \text{arco } BD}{2}$. O ângulo vizinho, suplementar, usa os outros dois arcos. Quando o cruzamento é no centro, os arcos opostos são iguais e a fórmula devolve o ângulo central, mostrando que o caso interno generaliza o central.

O **ângulo externo** tem vértice fora do círculo e lados que são secantes, tangentes ou uma de cada. Sua medida é metade da diferença entre os arcos interceptados: o arco maior, entre os pontos mais distantes, menos o arco menor, entre os pontos mais próximos. Para duas tangentes que partem de $P$ e tocam a circunferência em $A$ e $B$, o ângulo em $P$ e o arco menor $AB$ são suplementares: se o arco menor mede $140^\circ$, o ângulo entre as tangentes mede $40^\circ$, pois metade da diferença entre $220^\circ$ e $140^\circ$ é $40^\circ$.

O **arco capaz** de um ângulo $\alpha$ sobre um segmento $AB$ é o lugar geométrico dos pontos $P$ de um mesmo lado da reta $AB$ tais que o ângulo $APB$ mede $\alpha$. Esse lugar é um arco de circunferência que passa por $A$ e $B$, e o ângulo inscrito correspondente enxerga o arco complementar de $2\alpha$. O arco capaz explica o jogador e o gol da parte anterior e serve para construir pontos que enxergam um segmento sob ângulo dado, problema clássico de navegação e de posicionamento.

## 3. Aprofundamento Técnico e Mecanismos

As três regras se demonstram reduzindo ao ângulo inscrito. No ângulo interno, ligando dois extremos das cordas forma-se um triângulo em que o ângulo em $P$ é externo, igual à soma de dois ângulos inscritos, cada um metade de um arco; daí a semissoma. No ângulo externo, o mesmo triângulo auxiliar mostra o ângulo em $P$ como diferença entre um inscrito que enxerga o arco maior e outro que enxerga o menor; daí a semidiferença. No ângulo de segmento, o raio ao ponto de tangência é perpendicular à tangente, e o ângulo procurado se relaciona com o ângulo central do arco por complementaridade.

Na prática, o trabalho é identificar os arcos certos. No ângulo interno, os arcos são os que ficam entre os lados do ângulo e os do seu oposto pelo vértice. No externo, o arco maior é o que fica entre os dois pontos distantes, atravessando o fundo do círculo, e o menor entre os dois pontos próximos. Desenhar os quatro pontos de interseção e nomear os arcos entre eles, conferindo que somam $360^\circ$, evita trocar soma por diferença e arco maior por menor.

Um exemplo interno: cordas que se cruzam interceptando arcos de $70^\circ$ e $110^\circ$ formam ângulo de $\dfrac{70^\circ + 110^\circ}{2} = 90^\circ$, ou seja, cordas perpendiculares. Em geral, duas cordas são perpendiculares quando a soma dos arcos opostos é $180^\circ$. Um exemplo externo: secantes que interceptam arcos de $160^\circ$ e $60^\circ$ formam ângulo de $\dfrac{160^\circ - 60^\circ}{2} = 50^\circ$. E uma tangente com uma secante segue a mesma semidiferença, com o ponto de tangência contando como os dois pontos coincidentes.

Essas regras também andam ao contrário: conhecido o ângulo e um dos arcos, recupera-se o outro. Se um ângulo externo mede $35^\circ$ e o arco menor interceptado mede $80^\circ$, o arco maior mede $80^\circ + 2 \cdot 35^\circ = 150^\circ$. Se um ângulo interno mede $100^\circ$ e um arco mede $90^\circ$, o arco oposto mede $2 \cdot 100^\circ - 90^\circ = 110^\circ$. Isolar o arco desconhecido na fórmula da semissoma ou da semidiferença é o movimento padrão das questões com incógnita na figura.

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM e nos vestibulares, ângulos excêntricos aparecem em figuras com cordas cruzadas, tangentes a rodas e polias, e pontos externos enxergando um círculo, como um observador diante de uma praça circular. A figura costuma trazer alguns arcos ou ângulos marcados e pedir outro; a solução é classificar cada vértice e montar as equações de semissoma e semidiferença. Quem tenta aplicar a regra do inscrito em vértice interno ou externo erra por um arco inteiro.

As pegadinhas principais: usar soma onde é diferença e vice-versa; no ângulo externo, subtrair os arcos na ordem errada ou usar o arco menor como se fosse o maior; no ângulo de segmento, esquecer que os dois ângulos formados pela tangente e a corda são suplementares e enxergam arcos complementares; e confundir o ângulo entre duas tangentes com o arco menor, quando na verdade são suplementares.

Outra armadilha é o ângulo formado por uma corda e o prolongamento de outra, com vértice sobre a circunferência mas um lado sendo prolongamento: ele é suplementar do inscrito correspondente. E quando a figura mistura potência de ponto com ângulos, separe os dados: comprimentos pedem potência, ângulos pedem arcos. Misturar as ferramentas na mesma equação costuma indicar leitura errada da figura.

## 5. Exemplo Resolvido Passo a Passo

De um ponto $P$ externo a uma circunferência partem uma tangente que toca o círculo em $T$ e uma secante que entra em $A$ e sai em $B$. O arco menor $TA$ mede $70^\circ$ e o arco maior $TB$, que não contém $A$, mede $190^\circ$. Determine o ângulo em $P$ e o ângulo de segmento entre a tangente e a corda $TA$.

Passo um: o ângulo em $P$ é externo, formado por tangente e secante. Os arcos interceptados são o maior $TB$, de $190^\circ$, entre os pontos distantes, e o menor $TA$, de $70^\circ$, entre os próximos. Logo, o ângulo em $P$ mede metade da diferença: $\dfrac{190^\circ - 70^\circ}{2} = 60^\circ$.

Passo dois: o ângulo de segmento entre a tangente em $T$ e a corda $TA$ enxerga o arco $TA$ de $70^\circ$, medindo metade dele, $35^\circ$, do lado correspondente; o ângulo suplementar, do outro lado da corda, mede $145^\circ$. Repare como o mesmo arco de $70^\circ$ aparece nas duas contas com papéis diferentes: na semidiferença do ângulo externo e sozinho, dividido por dois, no ângulo de segmento. Classificar o vértice antes de calcular é o que separa as duas regras.

## Pontos-chave

- A posição do vértice decide a regra: centro igual ao arco; sobre a linha, metade; dentro, semissoma; fora, semidiferença.
- Ângulo de segmento, entre tangente e corda, mede metade do arco da corda, como um ângulo inscrito.
- Ângulo interno de duas cordas: metade da soma dos arcos interceptados pelo ângulo e seu oposto pelo vértice.
- Ângulo externo de secantes ou tangentes: metade da diferença entre o arco maior e o arco menor interceptados.
- Ângulo entre duas tangentes e arco menor entre os pontos de tangência são suplementares.

## Fontes

- DOLCE, Osvaldo; POMPEO, José Nicolau. Fundamentos de Matemática Elementar, volume 9: Geometria Plana. São Paulo: Atual.
- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
