# 28.1 - Circuito Simples: Gerador/Resistor: Fundamentos

## 1. Intuição e Cenário Real

O circuito mais simples do mundo, uma fonte e um resistor, já contém a lógica de todos os outros: a força eletromotriz empurra, as resistências interna e externa freiam, e a corrente resultante obedece à lei de Pouillet.

Esta aula organiza o tema em seis ideias centrais: **circuito simples**, **lei de Pouillet**, **tensão no resistor externo**, **energia no circuito simples**, **medindo a FEM e a resistência interna**, **interruptor e circuito aberto**. Na parte de fundamentos, o objetivo é construir o vocabulário e o mecanismo básico de cada ideia, sempre ligando o conceito a um exemplo observável. Quem domina essas seis ideias e as relações entre elas resolve a maioria das questões do tema, porque as questões variam o contexto, mas cobram sempre os mesmos mecanismos.

Como roteiro de leitura, guarde a frase central de cada ideia: É o laço único formado por um gerador e um resistor externo, sem ramificações. A corrente do circuito simples é a força eletromotriz dividida pela soma das resistências externa e interna: i igual a épsilon sobre R mais r. É R vezes i, e também é a tensão nos terminais do gerador. A potência total gerada se divide entre calor no resistor externo e calor dentro do gerador. Com circuito aberto, o voltímetro lê a FEM. Abrir o interruptor interrompe o caminho e a corrente zera, mas a tensão nos terminais do gerador continua presente. Ao longo da aula, cada frase dessas será desdobrada em mecanismo, exemplo e pegadinha, para que a definição vire ferramenta de resolução e não apenas texto decorado.

## 2. Fundamentos Básicos

O conceito de **circuito simples** merece atenção especial. É o laço único formado por um gerador e um resistor externo, sem ramificações. A mesma corrente atravessa todos os elementos. É o modelo base para entender circuitos maiores. Pense nos casos-limite: variação nula, equilíbrio atingido ou incidência perpendicular revelam se a relação faz sentido e eliminam alternativas que só parecem plausíveis. Contraste útil com o conceito vizinho, **lei de Pouillet**: A corrente do circuito simples é a força eletromotriz dividida pela soma das resistências externa e interna: i igual a épsilon sobre R mais r. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

O conceito de **lei de Pouillet** merece atenção especial. A corrente do circuito simples é a força eletromotriz dividida pela soma das resistências externa e interna: i igual a épsilon sobre R mais r. É a lei de Ohm aplicada ao laço inteiro. Toda a FEM se distribui entre queda interna e tensão no resistor. Note que o sinal não é enfeite: ele codifica sentido de transferência, de deslocamento ou de posição em relação à convenção adotada, e muitos erros nascem de ignorar essa convenção. Contraste útil com o conceito vizinho, **tensão no resistor externo**: É R vezes i, e também é a tensão nos terminais do gerador. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

O conceito de **tensão no resistor externo** merece atenção especial. É R vezes i, e também é a tensão nos terminais do gerador. Quanto maior R em relação a r, maior a fração da FEM entregue ao resistor. Circuito aberto corresponde a R infinito e corrente zero. Esse é um caso em que o gráfico conta a história mais rápido que a álgebra: inclinação, área, patamares e interceptos têm significados físicos diretos que a questão costuma cobrar. Contraste útil com o conceito vizinho, **energia no circuito simples**: A potência total gerada se divide entre calor no resistor externo e calor dentro do gerador. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

## 3. Aprofundamento Técnico e Mecanismos

Em **energia no circuito simples**, o mecanismo é o seguinte. A potência total gerada se divide entre calor no resistor externo e calor dentro do gerador. A fração útil cresce quando R é muito maior que r. Fontes eficientes trabalham nessa condição. Repare na lógica do modelo: primeiro identifique as grandezas envolvidas e o sinal ou a convenção adotada, depois escolha a relação que liga exatamente os dados conhecidos à incógnita, sem carregar informação desnecessária. Contraste útil com o conceito vizinho, **medindo a FEM e a resistência interna**: Com circuito aberto, o voltímetro lê a FEM. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

Em **medindo a FEM e a resistência interna**, o mecanismo é o seguinte. Com circuito aberto, o voltímetro lê a FEM. Com uma carga conhecida, a queda de tensão revela a resistência interna. Dois experimentos simples caracterizam completamente um gerador. O ponto decisivo não é decorar a fórmula isolada, mas saber o que cada símbolo mede, em que unidade ele entra e o que acontece com o resultado quando uma grandeza dobra ou cai pela metade. Contraste útil com o conceito vizinho, **interruptor e circuito aberto**: Abrir o interruptor interrompe o caminho e a corrente zera, mas a tensão nos terminais do gerador continua presente. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

![Diagrama dos conceitos de Circuito Simples: Gerador/Resistor](images/circuito-simples-gerador-resistor.webp)

Em **interruptor e circuito aberto**, o mecanismo é o seguinte. Abrir o interruptor interrompe o caminho e a corrente zera, mas a tensão nos terminais do gerador continua presente. É por isso que tomadas desligadas ainda podem apresentar tensão. Circuito aberto não significa ausência de tensão. Guarde também a ordem de grandeza esperada, porque o ENEM troca com frequência gramas por quilogramas, centímetros por metros ou graus Celsius por kelvin para testar se você percebe a troca antes de calcular. Contraste útil com o conceito vizinho, **circuito simples**: É o laço único formado por um gerador e um resistor externo, sem ramificações. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

As relações centrais desta aula, já com a convenção de sinais adotada no texto, são:

$$i=\dfrac{\varepsilon}{R+r}$$

$$U=R\,i=\varepsilon-r\,i$$

Antes de substituir números, confira se todas as grandezas estão em unidades coerentes do Sistema Internacional e se o sinal de cada termo combina com a convenção adotada. Essa conferência de dez segundos elimina a maioria dos distratores numéricos.

Pouillet resume o circuito simples numa fração: FEM sobre resistência total. Tensão útil, perdas e medições do gerador decorrem diretamente dessa relação.

Para consolidar, percorra mentalmente a sequência completa do tema: circuito simples; lei de pouillet; tensão no resistor externo; energia no circuito simples; medindo a fem e a resistência interna; interruptor e circuito aberto. Cada elo dessa sequência responde a uma pergunta diferente, o que é, como funciona, onde aparece e o que acontece quando falha, e as questões bem construídas cobram justamente a passagem de um elo para o seguinte. Em prova, sublinhe as unidades e os instantes do enunciado, porque eles indicam exatamente qual grandeza a questão pede e quais conversões são necessárias. Quando o enunciado trouxer um contexto novo, procure primeiro o fenômeno conhecido por trás dele; o cenário muda, mas o mecanismo físico cobrado continua o mesmo.

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM cobra circuito simples: gerador/resistor menos pela definição decorada e mais pela interpretação de situações: um gráfico, uma tabela de tempos, um experimento, uma situação de trânsito ou um fenômeno cotidiano. A estratégia é identificar qual dos seis conceitos está em jogo, reconstruir a cadeia causal e só então ler as alternativas, eliminando as que invertem causa e efeito ou trocam um conceito pelo vizinho.

Uma pegadinha frequente afirma que a corrente do circuito simples é épsilon sobre R, ignorando o gerador. Isso está errado: a resistência interna também entra no denominador.

Uma pegadinha frequente afirma que com o interruptor aberto, não há tensão em lugar nenhum. Isso está errado: a tensão nos terminais do gerador continua igual à FEM.

Uma pegadinha frequente afirma que aumentar R sempre aumenta a potência útil sem limite. Isso está errado: a corrente cai e a potência útil tem máximo quando R iguala r.

## 5. Exemplo Resolvido Passo a Passo

Um gerador de FEM doze volts e resistência interna um ohm alimenta um resistor de cinco ohms. Passo um: a corrente é doze sobre seis, dois ampères.

Passo dois: a tensão no resistor é cinco vezes dois, dez volts.

Passo três: os dois volts restantes caem dentro do gerador, somando os doze da FEM.

Síntese para revisão ativa: Circuito simples é um laço único. Pouillet: i igual a épsilon sobre R mais r. Tensão útil é R vezes i. Circuito aberto tem tensão, sem corrente. R muito maior que r rende melhor. Releia essa síntese tentando explicar cada frase em voz alta, com um exemplo próprio; onde a explicação travar, volte ao conceito correspondente, porque é ali que a questão vai explorar a lacuna.

## Pontos-chave

- Circuito simples é um laço único.
- Pouillet: i igual a épsilon sobre R mais r.
- Tensão útil é R vezes i.
- Circuito aberto tem tensão, sem corrente.
- R muito maior que r rende melhor.

## Fontes

- RAMALHO JÚNIOR, Francisco; NICOLAU, Gilberto Ferraro; SOARES, Paulo Antonio de Toledo. Os Fundamentos da Física. São Paulo: Moderna.
- HALLIDAY, David; RESNICK, Robert; WALKER, Jearl. Fundamentos de Física: Eletromagnetismo. Rio de Janeiro: LTC.
- INEP. Matriz de Referência do ENEM: Ciências da Natureza e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
