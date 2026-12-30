# 30.1 - Gerador, Receptor e Resistores: Fundamentos

## 1. Intuição e Cenário Real

Um circuito real junta fonte, motor e resistências de fios e controles no mesmo laço. A lei de Pouillet generalizada resolve esse conjunto: somam-se forças eletromotrizes e contraeletromotrizes com sinal e dividem-se pelas resistências totais.

Esta aula organiza o tema em seis ideias centrais: **laço com gerador e receptor**, **lei de Pouillet generalizada**, **sentido da corrente**, **tensões em cada elemento**, **balanço de potências**, **exemplos do cotidiano**. Na parte de fundamentos, o objetivo é construir o vocabulário e o mecanismo básico de cada ideia, sempre ligando o conceito a um exemplo observável. Quem domina essas seis ideias e as relações entre elas resolve a maioria das questões do tema, porque as questões variam o contexto, mas cobram sempre os mesmos mecanismos.

Como roteiro de leitura, guarde a frase central de cada ideia: Gerador e receptor no mesmo circuito disputam a tensão: a FEM empurra e a FCEM se opõe. A corrente é a soma algébrica das FEM e FCEM, com sinal conforme o sentido, dividida pela soma de todas as resistências do laço. O sinal do numerador indica o sentido real: positivo no sentido adotado, negativo no contrário. Calculada a corrente, cada elemento tem sua tensão: gerador entrega épsilon menos r i, receptor recebe épsilon linha mais r linha i, resistor fica com R i. A potência gerada se reparte entre potência útil do receptor e calor em todas as resistências. Furadeira ligada na tomada, carregador de bateria e motor com resistor de partida são laços com gerador, receptor e resistores. Ao longo da aula, cada frase dessas será desdobrada em mecanismo, exemplo e pegadinha, para que a definição vire ferramenta de resolução e não apenas texto decorado.

## 2. Fundamentos Básicos

O conceito de **laço com gerador e receptor** merece atenção especial. Gerador e receptor no mesmo circuito disputam a tensão: a FEM empurra e a FCEM se opõe. A corrente é determinada pela diferença entre elas. Se a FCEM igualasse a FEM, a corrente seria zero. Esse é um caso em que o gráfico conta a história mais rápido que a álgebra: inclinação, área, patamares e interceptos têm significados físicos diretos que a questão costuma cobrar. Contraste útil com o conceito vizinho, **lei de Pouillet generalizada**: A corrente é a soma algébrica das FEM e FCEM, com sinal conforme o sentido, dividida pela soma de todas as resistências do laço. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

O conceito de **lei de Pouillet generalizada** merece atenção especial. A corrente é a soma algébrica das FEM e FCEM, com sinal conforme o sentido, dividida pela soma de todas as resistências do laço. Resistências internas e externas entram igualmente no denominador. É a equação mestra dos circuitos de malha única. A leitura correta exige separar grandezas parecidas que medem coisas diferentes; vários distratores trocam esses pares e soam plausíveis para quem leu com pressa. Contraste útil com o conceito vizinho, **sentido da corrente**: O sinal do numerador indica o sentido real: positivo no sentido adotado, negativo no contrário. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

O conceito de **sentido da corrente** merece atenção especial. O sinal do numerador indica o sentido real: positivo no sentido adotado, negativo no contrário. Quem tem maior força, FEM ou FCEM, impõe o sentido. Interpretar o sinal é parte da resposta. Relacione o conceito ao próximo passo do curso: temperatura, calor, trabalho e energia são linguagens conectadas, assim como raio, imagem e distância na óptica. Contraste útil com o conceito vizinho, **tensões em cada elemento**: Calculada a corrente, cada elemento tem sua tensão: gerador entrega épsilon menos r i, receptor recebe épsilon linha mais r linha i, resistor fica com R i. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

## 3. Aprofundamento Técnico e Mecanismos

Em **tensões em cada elemento**, o mecanismo é o seguinte. Calculada a corrente, cada elemento tem sua tensão: gerador entrega épsilon menos r i, receptor recebe épsilon linha mais r linha i, resistor fica com R i. A soma das quedas iguala a soma das elevações no laço. Conferir essa soma valida a conta. A comparação com o conceito vizinho é o que fixa o aprendizado: os dois aparecem juntos nas alternativas justamente porque compartilham parte do vocabulário e diferem no significado físico. Contraste útil com o conceito vizinho, **balanço de potências**: A potência gerada se reparte entre potência útil do receptor e calor em todas as resistências. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

Em **balanço de potências**, o mecanismo é o seguinte. A potência gerada se reparte entre potência útil do receptor e calor em todas as resistências. Nenhum watt some nem aparece. O balanço é a prova real da resolução. Pense nos casos-limite: variação nula, equilíbrio atingido ou incidência perpendicular revelam se a relação faz sentido e eliminam alternativas que só parecem plausíveis. Contraste útil com o conceito vizinho, **exemplos do cotidiano**: Furadeira ligada na tomada, carregador de bateria e motor com resistor de partida são laços com gerador, receptor e resistores. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

![Diagrama dos conceitos de Gerador, Receptor e Resistores](images/gerador-receptor-resistores.webp)

Em **exemplos do cotidiano**, o mecanismo é o seguinte. Furadeira ligada na tomada, carregador de bateria e motor com resistor de partida são laços com gerador, receptor e resistores. Modelar cada um com Pouillet generalizado prevê corrente e aquecimento. É a física dos aparelhos de verdade. Note que o sinal não é enfeite: ele codifica sentido de transferência, de deslocamento ou de posição em relação à convenção adotada, e muitos erros nascem de ignorar essa convenção. Contraste útil com o conceito vizinho, **laço com gerador e receptor**: Gerador e receptor no mesmo circuito disputam a tensão: a FEM empurra e a FCEM se opõe. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

As relações centrais desta aula, já com a convenção de sinais adotada no texto, são:

$$i=\dfrac{\varepsilon-\varepsilon'}{R+r+r'}$$

Antes de substituir números, confira se todas as grandezas estão em unidades coerentes do Sistema Internacional e se o sinal de cada termo combina com a convenção adotada. Essa conferência de dez segundos elimina a maioria dos distratores numéricos.

Pouillet generalizado trata gerador, receptor e resistores numa única fração. Corrente, tensões e balanço de potências saem dessa equação em sequência.

Para consolidar, percorra mentalmente a sequência completa do tema: laço com gerador e receptor; lei de pouillet generalizada; sentido da corrente; tensões em cada elemento; balanço de potências; exemplos do cotidiano. Cada elo dessa sequência responde a uma pergunta diferente, o que é, como funciona, onde aparece e o que acontece quando falha, e as questões bem construídas cobram justamente a passagem de um elo para o seguinte. Repare na lógica do modelo: primeiro identifique as grandezas envolvidas e o sinal ou a convenção adotada, depois escolha a relação que liga exatamente os dados conhecidos à incógnita, sem carregar informação desnecessária. Relacione o conceito ao próximo passo do curso: temperatura, calor, trabalho e energia são linguagens conectadas, assim como raio, imagem e distância na óptica.

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM cobra gerador, receptor e resistores menos pela definição decorada e mais pela interpretação de situações: um gráfico, uma tabela de tempos, um experimento, uma situação de trânsito ou um fenômeno cotidiano. A estratégia é identificar qual dos seis conceitos está em jogo, reconstruir a cadeia causal e só então ler as alternativas, eliminando as que invertem causa e efeito ou trocam um conceito pelo vizinho.

Uma pegadinha frequente afirma que num laço com gerador e receptor, somam-se FEM e FCEM. Isso está errado: a FCEM se opõe e entra subtraindo no numerador.

Uma pegadinha frequente afirma que as resistências internas não entram no cálculo da corrente. Isso está errado: todas as resistências do laço entram no denominador.

Uma pegadinha frequente afirma que se a corrente calculada der negativa, a conta está errada. Isso está errado: o sinal apenas indica sentido contrário ao adotado.

## 5. Exemplo Resolvido Passo a Passo

Um gerador de FEM vinte e quatro volts e r igual a um ohm alimenta um motor de FCEM dezoito volts e r linha igual a um ohm, com resistor externo de quatro ohms. Passo um: o numerador é vinte e quatro menos dezoito, seis volts.

Passo dois: o denominador é um mais um mais quatro, seis ohms, e a corrente é um ampère.

Passo três: o resistor externo dissipa quatro watts e o motor converte dezoito watts úteis.

Síntese para revisão ativa: FCEM subtrai da FEM no numerador. Todas as resistências somam no denominador. Sinal da corrente indica o sentido. Tensões do laço somam zero no balanço. Potências também se conservam. Releia essa síntese tentando explicar cada frase em voz alta, com um exemplo próprio; onde a explicação travar, volte ao conceito correspondente, porque é ali que a questão vai explorar a lacuna.

## Pontos-chave

- FCEM subtrai da FEM no numerador.
- Todas as resistências somam no denominador.
- Sinal da corrente indica o sentido.
- Tensões do laço somam zero no balanço.
- Potências também se conservam.

## Fontes

- RAMALHO JÚNIOR, Francisco; NICOLAU, Gilberto Ferraro; SOARES, Paulo Antonio de Toledo. Os Fundamentos da Física. São Paulo: Moderna.
- HALLIDAY, David; RESNICK, Robert; WALKER, Jearl. Fundamentos de Física: Eletromagnetismo. Rio de Janeiro: LTC.
- INEP. Matriz de Referência do ENEM: Ciências da Natureza e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
