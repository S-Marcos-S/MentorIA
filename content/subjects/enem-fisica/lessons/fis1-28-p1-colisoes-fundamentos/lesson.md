# 28.1 - Colisões Unidimensionais e Bidimensionais: Fundamentos

## 1. Intuição e Cenário Real

Dois carrinhos de supermercado se encontram no corredor, um carregado e lento, outro vazio e rápido, e saem grudados empurrando juntos. Num jogo de sinuca, ao contrário, as bolas se separam quase sem perder rapidez. A diferença entre esses desfechos é a classificação das colisões.

Esta aula organiza o tema em seis ideias centrais: **colisão como interação breve**, **conservação nas colisões**, **colisão perfeitamente elástica**, **colisão perfeitamente inelástica**, **colisão parcialmente elástica**, **coeficiente de restituição**. Na parte de fundamentos, o objetivo é construir o vocabulário e o mecanismo básico de cada ideia, sempre ligando o conceito a um exemplo observável. Quem domina essas seis ideias e as relações entre elas resolve a maioria das questões do tema, porque as questões variam o contexto, mas cobram sempre os mesmos mecanismos.

Como roteiro de leitura, guarde a frase central de cada ideia: Uma colisão é uma interação curta e intensa em que forças internas grandes mudam as velocidades dos corpos. Em qualquer colisão de sistema isolado, a quantidade de movimento total antes é igual à quantidade de movimento total depois. Na colisão perfeitamente elástica, conservam-se a quantidade de movimento e a energia cinética total do sistema. Na colisão perfeitamente inelástica, os corpos saem grudados com a mesma velocidade final e a perda de energia cinética é máxima. Na colisão parcialmente elástica, os corpos se separam, mas parte da energia cinética vira calor, som e deformação permanente. O coeficiente de restituição compara a velocidade relativa de afastamento com a velocidade relativa de aproximação dos corpos. Ao longo da aula, cada frase dessas será desdobrada em mecanismo, exemplo e pegadinha, para que a definição vire ferramenta de resolução e não apenas texto decorado.

## 2. Fundamentos Básicos

O conceito de **colisão como interação breve** merece atenção especial. Uma colisão é uma interação curta e intensa em que forças internas grandes mudam as velocidades dos corpos. Durante o choque breve, os impulsos das forças externas são desprezíveis e o sistema se comporta como isolado. Pense nos casos-limite: tempo zero, velocidade zero ou ângulo de noventa graus revelam se a equação faz sentido e eliminam alternativas que só parecem plausíveis. Contraste útil com o conceito vizinho, **conservação nas colisões**: Em qualquer colisão de sistema isolado, a quantidade de movimento total antes é igual à quantidade de movimento total depois. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

O conceito de **conservação nas colisões** merece atenção especial. Em qualquer colisão de sistema isolado, a quantidade de movimento total antes é igual à quantidade de movimento total depois. Essa conservação vale para colisões elásticas, inelásticas e perfeitamente inelásticas, sem exceção. Note que sinal não é enfeite: ele codifica sentido em relação à trajetória orientada, e metade dos erros em dinâmica nasce de ignorar essa convenção. Contraste útil com o conceito vizinho, **colisão perfeitamente elástica**: Na colisão perfeitamente elástica, conservam-se a quantidade de movimento e a energia cinética total do sistema. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

O conceito de **colisão perfeitamente elástica** merece atenção especial. Na colisão perfeitamente elástica, conservam-se a quantidade de movimento e a energia cinética total do sistema. É o modelo ideal das bolas de sinuca e das moléculas de um gás, sem deformação permanente nem perda para calor. Esse é um caso em que o gráfico conta a história mais rápido que a álgebra: inclinação, área e intercepto têm significados físicos diretos que a questão costuma cobrar. Contraste útil com o conceito vizinho, **colisão perfeitamente inelástica**: Na colisão perfeitamente inelástica, os corpos saem grudados com a mesma velocidade final e a perda de energia cinética é máxima. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

## 3. Aprofundamento Técnico e Mecanismos

Em **colisão perfeitamente inelástica**, o mecanismo é o seguinte. Na colisão perfeitamente inelástica, os corpos saem grudados com a mesma velocidade final e a perda de energia cinética é máxima. Vagões que se acoplam e carros que se deformam e seguem juntos são os exemplos clássicos. Repare na lógica do modelo: primeiro defina o referencial e o sinal adotado, depois escolha a equação que liga exatamente as grandezas conhecidas e a incógnita, sem carregar dados desnecessários. Contraste útil com o conceito vizinho, **colisão parcialmente elástica**: Na colisão parcialmente elástica, os corpos se separam, mas parte da energia cinética vira calor, som e deformação permanente. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

Em **colisão parcialmente elástica**, o mecanismo é o seguinte. Na colisão parcialmente elástica, os corpos se separam, mas parte da energia cinética vira calor, som e deformação permanente. É o caso da maioria das colisões reais do cotidiano, entre os dois extremos ideais. O ponto decisivo não é decorar a fórmula isolada, mas saber o que cada símbolo mede, em que unidade ele entra e o que acontece com o resultado quando uma grandeza dobra ou cai pela metade. Contraste útil com o conceito vizinho, **coeficiente de restituição**: O coeficiente de restituição compara a velocidade relativa de afastamento com a velocidade relativa de aproximação dos corpos. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

![Diagrama dos conceitos de Colisões Unidimensionais e Bidimensionais](images/colisoes.webp)

Em **coeficiente de restituição**, o mecanismo é o seguinte. O coeficiente de restituição compara a velocidade relativa de afastamento com a velocidade relativa de aproximação dos corpos. Ele vale um na colisão elástica, zero na perfeitamente inelástica e fica entre zero e um nas parcialmente elásticas. Guarde também a ordem de grandeza esperada, porque o ENEM troca com frequência metros por quilômetros ou segundos por horas para testar se você percebe a troca antes de calcular. Contraste útil com o conceito vizinho, **colisão como interação breve**: Uma colisão é uma interação curta e intensa em que forças internas grandes mudam as velocidades dos corpos. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

As relações centrais desta aula, já com a convenção de sinais adotada no texto, são:

$$m_{1}v_{1} + m_{2}v_{2} = m_{1}v'_{1} + m_{2}v'_{2}$$

$$e = \dfrac{v_{\text{afastamento}}}{v_{\text{aproximação}}}$$

Antes de substituir números, confira se todas as grandezas estão em unidades coerentes do Sistema Internacional e se o sinal de cada termo combina com a orientação escolhida para a trajetória. Essa conferência de dez segundos elimina a maioria dos distratores numéricos.

A quantidade de movimento sempre se conserva; a energia cinética é quem separa os tipos de colisão. O coeficiente de restituição resume essa separação num único número entre zero e um.

Para consolidar, percorra mentalmente a sequência completa do tema: colisão como interação breve; conservação nas colisões; colisão perfeitamente elástica; colisão perfeitamente inelástica; colisão parcialmente elástica; coeficiente de restituição. Cada elo dessa sequência responde a uma pergunta diferente, o que é, como funciona, onde aparece e o que acontece quando falha, e as questões bem construídas cobram justamente a passagem de um elo para o seguinte. Em prova, sublinhe as unidades e os instantes do enunciado, porque eles indicam se a questão pede posição, velocidade, aceleração ou apenas a classificação do movimento. Quando o enunciado trouxer um contexto novo, procure primeiro o movimento conhecido por trás dele; o cenário muda, mas a estrutura dinâmica cobrada continua a mesma.

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM cobra colisões unidimensionais e bidimensionais menos pela definição decorada e mais pela interpretação de situações: um gráfico, uma tabela de tempos, um experimento, uma situação de trânsito ou um fenômeno cotidiano. A estratégia é identificar qual dos seis conceitos está em jogo, reconstruir a cadeia causal e só então ler as alternativas, eliminando as que invertem causa e efeito ou trocam um conceito pelo vizinho.

Uma pegadinha frequente afirma que na colisão inelástica, a quantidade de movimento diminui junto com a energia. Isso está errado: a quantidade de movimento se conserva sempre; quem diminui é a energia cinética.

Uma pegadinha frequente afirma que colisão elástica é aquela em que os corpos grudam. Isso está errado: grudar é a colisão perfeitamente inelástica; na elástica eles se separam sem perda de energia cinética.

Uma pegadinha frequente afirma que o coeficiente de restituição pode valer mais que um numa colisão comum. Isso está errado: sem fonte de energia, o afastamento não supera a aproximação e o coeficiente fica entre zero e um.

## 5. Exemplo Resolvido Passo a Passo

Um carrinho de dois quilogramas a seis metros por segundo bate num carrinho parado de um quilograma e os dois seguem grudados. Passo um: a quantidade de movimento inicial é dois vezes seis, doze quilogramas metro por segundo.

Passo dois: depois do choque, a massa total é três quilogramas com velocidade comum desconhecida. Passo três: igualando, três vezes a velocidade final é doze, logo a velocidade final é quatro metros por segundo.

Passo quatro: a energia cinética caiu de trinta e seis joules para vinte e quatro joules, confirmando a colisão perfeitamente inelástica.

Síntese para revisão ativa: Quantidade de movimento se conserva em toda colisão isolada. Energia cinética só se conserva na colisão elástica. Corpos grudados indicam colisão perfeitamente inelástica. Coeficiente de restituição vai de zero a um. Choque breve permite desprezar impulsos externos. Releia essa síntese tentando explicar cada frase em voz alta, com um exemplo próprio; onde a explicação travar, volte ao conceito correspondente, porque é ali que a questão vai explorar a lacuna.

## Pontos-chave

- Quantidade de movimento se conserva em toda colisão isolada.
- Energia cinética só se conserva na colisão elástica.
- Corpos grudados indicam colisão perfeitamente inelástica.
- Coeficiente de restituição vai de zero a um.
- Choque breve permite desprezar impulsos externos.

## Fontes

- RAMALHO JÚNIOR, Francisco; NICOLAU, Gilberto Ferraro; SOARES, Paulo Antonio de Toledo. Os Fundamentos da Física. São Paulo: Moderna.
- HALLIDAY, David; RESNICK, Robert; WALKER, Jearl. Fundamentos de Física: Mecânica. Rio de Janeiro: LTC.
- INEP. Matriz de Referência do ENEM: Ciências da Natureza e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
