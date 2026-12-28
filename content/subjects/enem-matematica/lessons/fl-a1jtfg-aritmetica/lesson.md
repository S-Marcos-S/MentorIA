# 06 - Aritmética

## 1. Intuição e Cenário Real

A aritmética é a linguagem das quantidades do dia a dia: dividir uma conta sem sobrar centavos, saber em que dia da semana uma obra termina, comparar preços por quilo, entender por que uma pesquisa maior tem margem de erro menor. No ENEM, raramente a pergunta é apenas "calcule": o enunciado descreve uma situação — maquete, ciclo de ônibus, receita, amostra — e a habilidade testada é traduzir a situação para a operação certa.

Esta aula organiza os fatos que mais aparecem juntos: conjuntos numéricos, divisibilidade e primos, MMC e MDC, frações e dízimas, razão e proporção, regra de três, porcentagem, potências e raízes, escala e o termo geral da progressão aritmética. Quase todo problema aplicado da prova começa com uma dessas traduções.

## 2. Fundamentos Básicos

Os **conjuntos numéricos** formam uma hierarquia. Os **naturais** são os números de contagem: 0, 1, 2, 3, e assim por diante. Os **inteiros** acrescentam os negativos: ..., −2, −1, 0, 1, 2, ... Os **racionais** são todos os números que podem ser escritos como fração de dois inteiros, com denominador diferente de zero: entram aí os decimais exatos, como 3,4 = 34/10, e as dízimas periódicas, como 0,333... = 1/3. Os **irracionais** são os decimais infinitos e não periódicos, que não admitem fração geratriz: π = 3,14159..., √2 = 1,41421... e o número de Euler. Racionais e irracionais juntos formam os **reais**. Note que uma raiz não exata de um inteiro é irracional, mas √9 = 3 é natural, inteiro e racional ao mesmo tempo.

Um número natural maior que 1 é **primo** quando tem exatamente dois divisores: 1 e ele mesmo. É por isso que **1 não é primo**: ele tem um único divisor. A sequência dos primos começa em 2, 3, 5, 7, 11, 13, 17, 19, 23, 29, 31... O 2 é o único primo par. Quem não é primo nem 1 é **composto** e pode ser decomposto em **fatores primos** de maneira única: 60 = 2² × 3 × 5. Essa é a ideia do teorema fundamental da aritmética e é a base de quase tudo o que vem depois.

**Divisibilidade** é a pergunta "a divisão é exata, com resto zero?". Critérios úteis: por 2, o número é par; por 3 ou 9, a soma dos algarismos é múltipla de 3 ou 9; por 4, os dois últimos algarismos formam múltiplo de 4; por 5, termina em 0 ou 5; por 6, é divisível por 2 e por 3; por 10, termina em 0. Com a fatoração, o **MMC** (mínimo múltiplo comum) usa todos os primos, com o **maior** expoente; o **MDC** (máximo divisor comum) usa só os primos **comuns**, com o **menor** expoente. Para 12 = 2² × 3 e 18 = 2 × 3², MMC = 36 e MDC = 6. Outras rotas para o MDC: a fatoração simultânea, multiplicando só os primos que dividem todos os números ao mesmo tempo, e o algoritmo de Euclides.

Uma **fração** a/b indica a partes de um todo dividido em b partes iguais; frações **equivalentes** representam o mesmo número (2/4 = 1/2), e somar frações exige denominador comum, em geral o MMC dos denominadores. Todo racional tem escrita decimal exata (3/8 = 0,375) ou dízima periódica (1/7 = 0,142857...). A **fração geratriz** é a fração que origina uma dízima periódica. Numa dízima simples, o numerador é o período e o denominador tem tantos algarismos 9 quantos forem os do período: 0,333... = 3/9 = 1/3, 0,232323... = 23/99 e 0,123123... = 123/999.

**Razão** é a comparação por divisão entre duas grandezas. Grandezas **diretamente proporcionais** conservam a razão: dobrar uma dobra a outra. **Inversamente proporcionais** conservam o produto: dobrar uma reduz a outra à metade, como operários e dias de obra. A **regra de três** resolve os dois casos com montagens opostas: na direta, multiplica-se cruzado; na inversa, paralelamente. A **porcentagem** é uma razão de denominador 100, e variações sucessivas se compõem multiplicando os fatores, nunca somando os percentuais.

Nas **potências**, expoente zero vale 1 (base não nula); **expoente negativo** inverte a base, 2⁻³ = 1/2³ = 1/8; **expoente fracionário** vira raiz, numerador como potência e denominador como índice: 8^(2/3) = (³√8)² = 4 — "o que está no sol vai para a sombra".

## 3. Aprofundamento Técnico e Mecanismos

![Diagrama dos conjuntos numéricos: naturais dentro dos inteiros, dentro dos racionais, ao lado dos irracionais, todos dentro dos reais](images/conjuntos-numericos.webp)

O diagrama mostra a hierarquia: se um número pode ser escrito como fração de inteiros, ele é racional, mesmo com escrita decimal infinita, desde que periódica. O erro clássico é classificar 0,333... como irracional "porque não termina": o critério é repetir um período, não terminar. Já 0,1010010001..., com blocos de zeros cada vez maiores, é irracional.

Para a geratriz de uma dízima composta, tome 2,1333... Igualando a x e multiplicando por 10, trazemos a parte não periódica para antes da vírgula: 10x = 21,333... Multiplicando de novo por 10, 100x = 213,333... Subtraindo, a parte periódica se cancela: 90x = 192, logo x = 32/15. Confira: 32 ÷ 15 = 2,1333..., correto.

A escolha entre MMC e MDC se decide pelo papel da resposta. Se os dados precisam **dividir** a resposta — reencontro de ciclos, menor comprimento que contém medidas inteiras dos dois tamanhos — é MMC. Se a resposta precisa **dividir** os dados — maior tamanho de corte sem sobra, maior número de kits idênticos — é MDC. Vale ainda a relação MMC(a, b) × MDC(a, b) = a × b, útil para conferir contas: 36 × 6 = 216 = 12 × 18.

O **resto da divisão** governa os problemas de ciclo. Se uma obra começa numa segunda-feira, contada como dia 1, e dura 31 dias, são 4 semanas completas (28 dias) e restam 3: o dia 29 volta a ser segunda, o 30 é terça e o 31 cai numa quarta-feira. O cuidado é a contagem inclusiva: o deslocamento no calendário é de 30 dias, resto 2 na divisão por 7. Confundir "daqui a 31 dias" com "no trigésimo primeiro dia" é a pegadinha.

Na **escala** de uma maquete ou mapa, a razão linear é distância no desenho dividida pela distância real. Como área é produto de dois comprimentos, a razão entre áreas é o **quadrado** da escala linear; como volume é produto de três comprimentos, a razão entre volumes é o **cubo**. Logo, para voltar da razão de áreas à escala linear, extrai-se a raiz quadrada; da razão de volumes, a raiz cúbica. Se as áreas estão na razão 1/2500 e os volumes na razão 1/125000, a escala linear é 1/50 nas duas verificações, pois 50² = 2500 e 50³ = 125000.

A **margem de erro** de uma pesquisa é proporcional a 1/√n, com n o tamanho da amostra: quanto maior o denominador, menor o resultado. Mas o retorno é decrescente — para reduzir a margem à metade, é preciso quadruplicar a amostra, pois √4 = 2. Por isso pesquisas com 2.000 ou 4.000 entrevistados têm margens parecidas.

Por fim, a **progressão aritmética** é a sequência em que cada termo soma a mesma **razão** r. Seu termo geral é aₙ = a₁ + (n − 1) × r: do primeiro ao n-ésimo termo há n − 1 saltos de tamanho r. Se a₁ = 5 e r = 3, o vigésimo termo é 5 + 19 × 3 = 62. O erro típico é usar n × r em vez de (n − 1) × r, contando um salto a mais.

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM cobra aritmética dentro de um contexto: escalas, ciclos de semáforos e ônibus, divisão de materiais, receitas, pesquisas, aumentos e descontos, sequências constantes. As pegadinhas se repetem: tratar 1 como primo ou 2 como composto por ser par; trocar MMC por MDC; somar percentuais sucessivos em vez de multiplicar fatores — aumento de 20% e desconto de 20% dão 1,20 × 0,80 = 0,96, queda de 4%, não retorno ao preço inicial.

Outras: aplicar regra de três direta a grandezas inversas, obtendo mais operários e mais dias; usar a razão linear da escala onde valem o quadrado (áreas) e o cubo (volumes); classificar dízima periódica como irracional ou errar a quantidade de algarismos 9 da geratriz; responder −8 para 2⁻³, quando o correto é 1/8; e, nos dias da semana, esquecer que o dia inicial conta como dia 1.

A defesa é sempre a mesma: antes de calcular, nomeie o papel da resposta. Ela divide os dados ou é dividida por eles? A grandeza cresce junto ou ao contrário? O percentual incide sobre qual valor? Trinta segundos de leitura assim valem mais que qualquer fórmula decorada.

## 5. Exemplo Resolvido Passo a Passo

Uma gráfica precisa cortar duas bobinas de papel, uma com 36 metros e outra com 120 metros, em tiras de mesmo comprimento, o maior possível, sem sobras. Quantas tiras serão obtidas no total?

Passo 1, interpretar: o comprimento da tira precisa dividir 36 e 120 exatamente, e queremos o maior possível. Resposta que divide os dados pede MDC.

Passo 2, fatorar: 36 = 2² × 3² e 120 = 2³ × 3 × 5. Os primos comuns são 2 e 3, com os menores expoentes 2² e 3¹. Logo, MDC = 4 × 3 = 12 metros por tira.

Passo 3, contar as tiras: da primeira bobina, 36 ÷ 12 = 3 tiras; da segunda, 120 ÷ 12 = 10 tiras. Total: 13 tiras de 12 metros.

Passo 4, conferir: 13 × 12 = 156 metros, exatamente 36 + 120. O MMC daria 360, maior que as próprias bobinas — sinal de escolha errada. Comparar a resposta com os dados é o hábito que mais salva pontos.

## Pontos-chave

- 1 não é primo, pois tem um único divisor; primos têm exatamente dois divisores, e 2 é o único primo par.
- MMC usa todos os primos com o maior expoente e resolve reencontros de ciclos; MDC usa só os primos comuns com o menor expoente e resolve divisões em partes iguais sem sobra.
- Dízima periódica é racional e tem fração geratriz: um algarismo 9 no denominador para cada algarismo do período, com ajuste algébrico quando há parte não periódica.
- Escala linear ao quadrado dá a razão das áreas e ao cubo dá a razão dos volumes; margem de erro cai com 1/√n, de modo que quadruplicar a amostra reduz a margem à metade.
- Percentuais sucessivos se multiplicam pelos fatores, grandezas inversas conservam o produto, expoente negativo inverte a base e expoente fracionário vira raiz; na PA, aₙ = a₁ + (n − 1) × r.

## Fontes

- BRASIL. Ministério da Educação. Base Nacional Comum Curricular (BNCC), Matemática e suas Tecnologias.
- INEP. Matriz de Referência do ENEM, área de Matemática e suas Tecnologias.
- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson; DOLCE, Osvaldo; DEGENSZAJN, David; PÉRIGO, Roberto; ALMEIDA, Nilze de. Matemática: Ciência e Aplicações. São Paulo: Saraiva.
- LIMA, Elon Lages; CARVALHO, Paulo Cezar Pinto; WAGNER, Eduardo; MORGADO, Augusto César. A Matemática do Ensino Médio. Rio de Janeiro: SBM.
