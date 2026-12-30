# 22.2 - Permutações (Aprofundamento)

## 1. Intuição e Cenário Real

A palavra BANANA tem seis letras. Se aplicarmos a fórmula da permutação simples, obtemos $6! = 720$ anagramas. Mas esse número está errado: as três letras A são idênticas, e trocar dois As de lugar não cria uma palavra nova. A contagem correta é sessenta. Entre setecentos e vinte e sessenta há um fator doze de exagero, exatamente o efeito das repetições.

Nesta parte, aprofundamos as permutações em três frentes. A primeira é a **permutação com repetição**, que corrige a contagem quando há elementos iguais. A segunda são as restrições de vizinhança: elementos que devem ficar **juntos** ou que **não podem** ficar juntos, resolvidas com a técnica do bloco, com a contagem complementar e com o método das lacunas. A terceira é a **permutação circular**, em que os elementos se sentam ao redor de uma mesa redonda e girar todo mundo não gera uma disposição nova.

![Anagramas da palavra BANANA com a divisão de seis fatorial por três fatorial e dois fatorial, resultando em sessenta, e mesa redonda com cinco pessoas](images/permutacoes-aprofundamento.svg)

## 2. Fundamentos Básicos

Na **permutação com repetição**, temos $n$ elementos no total, dos quais um tipo se repete $a$ vezes, outro $b$ vezes, e assim por diante. Se as cópias fossem rotuladas e tratadas como distintas, haveria $n!$ ordenações. Porém, cada sequência visível foi contada várias vezes: as $a$ cópias de um tipo podem trocar entre si de $a!$ maneiras sem mudar a sequência, o mesmo valendo para os demais tipos. Para corrigir a contagem repetida, dividimos:

$$P_n^{a,b,c,\ldots} = \frac{n!}{a!\,b!\,c!\cdots}$$

Em BANANA, são seis letras, com A repetido três vezes e N repetido duas: $\dfrac{6!}{3!\,2!} = \dfrac{720}{6 \cdot 2} = 60$ anagramas. Em ARARA, cinco letras, três As e dois Rs: $\dfrac{5!}{3!\,2!} = \dfrac{120}{12} = 10$ anagramas. Repare que letras que aparecem uma única vez contribuem com $1! = 1$ no denominador e podem ser omitidas.

O mesmo raciocínio vale fora das palavras. Com três bandeiras vermelhas idênticas e duas azuis idênticas enfileiradas num mastro, o número de sinais distintos é $\dfrac{5!}{3!\,2!} = 10$. Com os algarismos $1, 1, 2, 3, 3, 3$, formamos $\dfrac{6!}{2!\,3!} = 60$ números de seis algarismos usando todos eles. A pergunta-chave é sempre: trocar cópias iguais muda o resultado visível? Se não muda, divida pelos fatoriais das repetições.

Restrições de posição combinam com a repetição fixando o elemento exigido e recalculando as repetições restantes. Quantos anagramas de BANANA começam com B? Fixado o B, restam cinco letras, com três As e dois Ns: $\dfrac{5!}{3!\,2!} = 10$. Quantos começam com A? Fixado um A, restam B, A, A, N, N: $\dfrac{5!}{2!\,2!} = 30$. Somando os casos pela letra inicial, $10 + 30 + 20 = 60$, em que o vinte corresponde aos anagramas iniciados por N, conferindo o total.

## 3. Aprofundamento Técnico e Mecanismos

Quando certos elementos devem ficar **juntos**, usamos o **método do bloco**: amarramos os elementos numa unidade, permutamos as unidades e multiplicamos pela permutação interna do bloco. Numa fila com seis pessoas, se um casal quer ficar junto, tratamos o casal como um bloco: são cinco unidades, $5! = 120$ ordens, vezes $2! = 2$ ordens internas, totalizando $240$ filas.

Quando os elementos **não podem** ficar juntos, há duas estratégias. A primeira é a **contagem complementar**: total de permutações menos as em que eles ficam juntos. Para o casal acima, as filas em que eles não ficam juntos são $6! - 240 = 720 - 240 = 480$. A segunda é o **método das lacunas**: permutamos primeiro os demais elementos e inserimos os elementos separados nos espaços entre eles. Para sentar três meninos e duas meninas em fila sem que as meninas fiquem juntas, ordenamos os meninos de $3! = 6$ maneiras, criando quatro lacunas, antes, entre e depois deles. Escolhemos duas lacunas distintas para as meninas e as ordenamos: $4 \cdot 3 = 12$ maneiras de posicioná-las. Total: $6 \cdot 12 = 72$ filas. O método das lacunas é indispensável quando vários elementos precisam ficar separados, pois o complementar ficaria cheio de casos.

Na **permutação circular**, os elementos ocupam posições ao redor de um círculo sem lugares numerados, como pessoas numa mesa redonda. Girar a mesa inteira não muda quem está ao lado de quem, portanto rotações da mesma disposição contam uma única vez. Para contar, fixamos um elemento como referência e permutamos os outros $n-1$ ao redor dele:

$$PC_n = (n-1)!$$

Cinco pessoas ao redor de uma mesa redonda podem se sentar de $4! = 24$ maneiras, e não $5! = 120$. Seis pessoas, de $5! = 120$ maneiras. Atenção: se as cadeiras forem numeradas ou houver um lugar de destaque, como a cabeceira ou a cadeira de frente para a porta, as rotações passam a ser disposições diferentes e voltamos à permutação simples, $n!$.

Restrições também aparecem no círculo. Com cinco pessoas na mesa redonda, de quantas maneiras um casal específico fica junto? Tratamos o casal como bloco: restam quatro unidades em círculo, $(4-1)! = 3! = 6$ disposições, vezes duas ordens internas, total doze. E as disposições em que o casal não fica junto são $24 - 12 = 12$, metade do total, um resultado que serve de conferência rápida.

Por fim, a permutação com repetição pode ser enxergada como escolha de posições. Para montar os anagramas de BANANA, escolha as três posições dos As entre as seis: são vinte maneiras. Das três posições restantes, escolha as duas dos Ns: três maneiras. A última posição fica para o B. O produto $20 \cdot 3 \cdot 1 = 60$ reproduz a fórmula. Essa leitura por posições será a ponte para as combinações do próximo tópico.

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM e os vestibulares cobram esses modelos com contextos variados: anagramas de palavras com letras repetidas, bandeiras e sinais, filas com casais ou amigos que querem ou não querem ficar juntos, mesas redondas de reunião ou de jantar. O enunciado quase nunca nomeia a técnica; cabe a você reconhecer o padrão.

A pegadinha mais frequente é esquecer de dividir pelas repetições, ou dividir apenas por uma delas. Em BANANA, quem divide só por $3!$ obtém cento e vinte, o dobro do correto. Outra é dividir pelo fatorial do número de tipos repetidos em vez de dividir pelo fatorial de cada quantidade: o denominador é $a!\,b!\cdots$, com um fatorial para cada tipo.

Nas questões de "não ficam juntos", o erro clássico é subtrair apenas um caso ou esquecer a permutação interna do bloco no cálculo complementar. No método das lacunas, cuidado para não colocar dois elementos separados na mesma lacuna, pois isso os colocaria juntos; cada lacuna recebe no máximo um deles. Na permutação circular, a pegadinha é usar $n!$ esquecendo que as rotações são equivalentes, ou usar $(n-1)!$ quando há lugar marcado, situação em que a resposta é $n!$.

Também aparece a restrição dupla: anagramas que começam e terminam com letras determinadas, ou filas em que um elemento fica numa extremidade e outro não. A estratégia continua sendo fixar primeiro o que é mais restrito, recalcular repetições e unidades, e só então permutar o restante. E sempre que possível, confira o resultado por um caminho alternativo, como somar os casos por letra inicial ou comparar com o total sem restrição: a resposta com restrição nunca pode superar o total livre.

## 5. Exemplo Resolvido Passo a Passo

Numa reunião, seis pessoas, entre elas Ana e Bruno, vão se sentar ao redor de uma mesa redonda. De quantas maneiras elas podem se sentar de modo que Ana e Bruno não fiquem um ao lado do outro?

Passo um: calcular o total de disposições circulares sem restrição. São seis pessoas em círculo: $PC_6 = (6-1)! = 5! = 120$ maneiras.

Passo dois: calcular as disposições em que Ana e Bruno ficam juntos. Amarramos os dois num bloco, restando cinco unidades para dispor em círculo: $(5-1)! = 4! = 24$ disposições. Dentro do bloco, Ana e Bruno trocam de lado de $2! = 2$ maneiras, gerando $24 \cdot 2 = 48$ disposições com o casal junto.

Passo três: aplicar a contagem complementar. As disposições em que eles não ficam juntos são $120 - 48 = 72$.

Portanto, há setenta e duas maneiras de sentar as seis pessoas na mesa redonda sem que Ana e Bruno fiquem lado a lado. Como conferência, fixando Ana como referência, Bruno tem cinco lugares possíveis ao redor da mesa, dos quais dois são vizinhos dela e três não são; a fração de disposições boas é três quintos de cento e vinte, ou seja, setenta e dois, confirmando o resultado.

## Pontos-chave

- Permutação com repetição: $\dfrac{n!}{a!\,b!\cdots}$, dividindo pelo fatorial de cada quantidade repetida.
- BANANA tem $\dfrac{6!}{3!\,2!} = 60$ anagramas; fixar a letra inicial exige recalcular as repetições restantes.
- Elementos juntos: método do bloco, permutando as unidades e multiplicando pela ordem interna do bloco.
- Elementos separados: contagem complementar, total menos juntos, ou método das lacunas, com no máximo um elemento por lacuna.
- Permutação circular: $PC_n = (n-1)!$, pois rotações da mesma disposição contam uma só vez; com lugar marcado, volta a ser $n!$.
- Confira sempre: o resultado com restrição não supera o total sem restrição.

## Fontes

- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson; HAZZAN, Samuel. Fundamentos de Matemática Elementar: Combinatória e Probabilidade. São Paulo: Atual.
- MORGADO, Augusto César de Oliveira; CARVALHO, João Bosco Pitombeira de; CARVALHO, Paulo Cezar Pinto; FERNANDEZ, Pedro. Análise Combinatória e Probabilidade. Rio de Janeiro: SBM.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
