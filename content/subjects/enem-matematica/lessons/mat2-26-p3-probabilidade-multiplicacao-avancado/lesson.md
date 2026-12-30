# 26.3 - Probabilidade: Multiplicação (Avançado)

## 1. Intuição e Cenário Real

Um teste detecta uma doença rara com 99% de acerto em quem está doente e dá falso positivo em apenas 1% de quem está saudável. Você fez o teste e o resultado foi positivo. Qual é a probabilidade de você realmente estar doente? A intuição grita 99%, mas a resposta pode ser muito menor: se a doença atinge uma em cada mil pessoas, entre os positivos haverá muito mais falsos positivos de pessoas saudáveis do que doentes de verdade. Inverter uma probabilidade condicional exige considerar a **taxa base**, a frequência inicial de cada cenário.

Essa inversão é o **teorema de Bayes**, a ferramenta que atualiza probabilidades diante de evidências: diagnósticos médicos, filtros de spam, perícia, previsão do tempo e aprendizado de máquina vivem dele. Nesta parte avançada, combinamos a regra da multiplicação com a **probabilidade total** para inverter condicionais com segurança, usando a árvore de cenários como mapa de cálculo e reconhecendo a falácia de ignorar a taxa base.

![Diagrama do teorema de Bayes invertendo uma probabilidade condicional com a probabilidade total no denominador](images/teorema-bayes.svg)

## 2. Fundamentos Básicos

Quando um evento $B$ pode acontecer por vários cenários que se excluem e cobrem todas as possibilidades, a probabilidade de $B$ é a soma, sobre os cenários, do produto da probabilidade do cenário pela probabilidade condicional de $B$ nele. É a **lei da probabilidade total**:

$$P(B) = P(B \mid A_1)P(A_1) + P(B \mid A_2)P(A_2) + \cdots + P(B \mid A_n)P(A_n).$$

Na árvore, $P(B)$ é a soma dos caminhos completos que terminam em $B$, cada um calculado pela regra da multiplicação. Uma fábrica tem duas máquinas: a máquina um produz 60% das peças, com 2% de defeito; a máquina dois produz 40%, com 5% de defeito. A probabilidade de uma peça sorteada ser defeituosa é $0{,}6 \cdot 0{,}02 + 0{,}4 \cdot 0{,}05 = 0{,}012 + 0{,}020 = 0{,}032$, ou 3,2%.

O **teorema de Bayes** inverte a condicional usando a probabilidade total no denominador:

$$P(A_i \mid B) = \frac{P(B \mid A_i) \cdot P(A_i)}{P(B)}.$$

Continuando o exemplo: sabendo que a peça é defeituosa, qual é a probabilidade de ela ter vindo da máquina dois? O caminho máquina dois e defeito vale $0{,}020$, e o total de defeitos vale $0{,}032$, logo a resposta é $\dfrac{0{,}020}{0{,}032} = 0{,}625$, ou 62,5%. Embora a máquina dois produza menos peças, ela responde pela maioria dos defeitos, porque sua taxa de defeito é maior. Bayes é, no fundo, uma fração de caminhos: o caminho de interesse dividido pela soma de todos os caminhos que produzem a evidência observada.

As probabilidades iniciais dos cenários, $P(A_i)$, são chamadas de **probabilidades a priori**, e as atualizadas, $P(A_i \mid B)$, de **probabilidades a posteriori**. A evidência $B$ repondera os cenários conforme a capacidade de cada um de produzi-la: cenários que geram a evidência com mais facilidade ganham peso na atualização.

## 3. Aprofundamento Técnico e Mecanismos

Voltemos ao teste diagnóstico. Suponha prevalência de 0,1%, ou seja, uma pessoa doente em cada mil; sensibilidade de 99%, a probabilidade de positivo dado doente; e falso positivo de 1%, a probabilidade de positivo dado saudável. A probabilidade total de positivo é $0{,}99 \cdot 0{,}001 + 0{,}01 \cdot 0{,}999 = 0{,}00099 + 0{,}00999 = 0{,}01098$. Por Bayes, a probabilidade de estar doente dado positivo é $\dfrac{0{,}00099}{0{,}01098} \approx 0{,}09$, cerca de 9%. O teste é excelente, mas a doença é tão rara que os falsos positivos dominam o grupo dos positivos.

Em frequências naturais, a conta fica transparente: em cem mil pessoas, cem estão doentes e cerca de noventa e nove testam positivo; das 99 900 saudáveis, 1% dá cerca de 999 falsos positivos. Entre os aproximadamente 1 098 positivos, só 99 estão doentes: os mesmos 9%. Traduzir porcentagens para contagens numa população imaginada é a técnica mais confiável para não errar inversões de condicional.

A **falácia da taxa base** é ignorar a prevalência e responder a sensibilidade como se fosse a probabilidade de estar doente dado positivo. É a confusão entre $P(\text{positivo} \mid \text{doente})$ e $P(\text{doente} \mid \text{positivo})$, condicionais inversas com valores muito diferentes quando um cenário é raro. A mesma estrutura aparece em perícia forense, em detectores de fraude e em qualquer alarme para eventos raros: alarmes frequentes em eventos raros são, em sua maioria, falsos.

Bayes também se aplica em sequência: a posteriori de hoje vira a priori de amanhã quando chega nova evidência. Um segundo teste positivo independente atualiza de novo a probabilidade, agora partindo dos 9% e subindo drasticamente, porque dois falsos positivos seguidos são muito mais raros que um. É a matemática por trás de repetir exames antes de concluir um diagnóstico.

Por fim, note o papel da multiplicação em tudo isso: cada caminho da árvore é um produto de priori por condicional, a probabilidade total soma caminhos, e Bayes divide um caminho pela soma. Dominar a árvore de cenários é dominar o cálculo inteiro, sem decorar fórmula alguma além da regra do produto.

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM e em vestibulares, Bayes aparece disfarçado de tabela ou de árvore: máquinas com taxas de defeito, urnas escolhidas ao acaso, testes com sensibilidade e especificidade, grupos com proporções diferentes. A pergunta típica dá a evidência, defeito, positivo, bola branca, e pede a probabilidade do cenário de origem. O roteiro é sempre o mesmo: montar os caminhos, multiplicar ao longo deles, somar os que produzem a evidência e dividir o caminho de interesse por essa soma.

A primeira pegadinha é responder a condicional direta no lugar da invertida, a falácia da taxa base. A segunda é esquecer de ponderar os cenários pelas suas probabilidades iniciais, tratando máquinas ou grupos de tamanhos diferentes como se fossem iguais. A terceira é montar a probabilidade total somando condicionais sem multiplicar pelas priori, gerando valores sem sentido. A quarta é confundir sensibilidade, positivo dado doente, com valor preditivo, doente dado positivo, que é justamente o que Bayes calcula.

Outra armadilha é a evidência composta: dois testes positivos em sequência exigem atualizar duas vezes ou montar a árvore completa, e não apenas dobrar a probabilidade. E há ainda os enunciados com porcentagens sobre bases diferentes, em que cada taxa precisa ser associada ao seu cenário antes de qualquer multiplicação.

Por fim, um teste de sanidade: as probabilidades a posteriori de todos os cenários, dada a evidência, somam um. Se as suas frações de caminho não fecharem o todo, algum caminho foi esquecido na probabilidade total.

## 5. Exemplo Resolvido Passo a Passo

Duas urnas são usadas num sorteio. A urna um, escolhida com probabilidade de 30%, tem oito bolas brancas e duas pretas. A urna dois, escolhida com probabilidade de 70%, tem três bolas brancas e sete pretas. Uma bola é retirada da urna escolhida e sai branca. Qual é a probabilidade de ela ter vindo da urna um?

Passo um: montar os caminhos que terminam em branca. Urna um e branca: $0{,}3 \cdot \dfrac{8}{10} = 0{,}3 \cdot 0{,}8 = 0{,}24$. Urna dois e branca: $0{,}7 \cdot \dfrac{3}{10} = 0{,}7 \cdot 0{,}3 = 0{,}21$.

Passo dois: a probabilidade total de branca é a soma dos caminhos: $0{,}24 + 0{,}21 = 0{,}45$.

Passo três: Bayes divide o caminho de interesse pelo total da evidência: $P(\text{urna um} \mid \text{branca}) = \dfrac{0{,}24}{0{,}45} \approx 0{,}533$, cerca de 53,3%.

Embora a urna um seja escolhida com apenas 30% de probabilidade, a bola branca torna esse cenário o mais provável dos dois, porque nele bolas brancas são muito mais frequentes. A evidência reponderou os cenários, exatamente como Bayes descreve. E a posteriori da urna dois é o complementar, cerca de 46,7%, fechando os 100%.

## Pontos-chave

- Probabilidade total: soma dos caminhos que produzem a evidência, cada um sendo priori vezes condicional, pela regra da multiplicação.
- Teorema de Bayes: $P(A_i \mid B) = \dfrac{P(B \mid A_i)P(A_i)}{P(B)}$, a fração do caminho de interesse no total da evidência.
- Taxa base importa: condicional invertida difere da direta, sobretudo com cenários raros; ignorá-la é a falácia da taxa base.
- Frequências naturais, contagens numa população imaginada, tornam a inversão transparente e evitam o erro.
- Evidências em sequência atualizam em cadeia: a posteriori de uma etapa vira a priori da seguinte.

## Fontes

- MORGADO, Augusto César; CARVALHO, João Bosco Pitombeira; CARVALHO, Paulo Cezar Pinto; FERNANDEZ, Pedro. Análise Combinatória e Probabilidade. Rio de Janeiro: SBM.
- ROSS, Sheldon. Probabilidade: Um Curso Moderno com Aplicações. Porto Alegre: Bookman.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
