# 29.1 - Receptores Elétricos: Fundamentos

## 1. Intuição e Cenário Real

Um motor elétrico não é um resistor comum: ele transforma energia elétrica em movimento e, ao girar, gera uma tensão própria que se opõe à fonte. Receptores são os aparelhos que convertem eletricidade em outra forma útil de energia, e sua equação é o espelho da do gerador.

Esta aula organiza o tema em seis ideias centrais: **receptor elétrico**, **força contraeletromotriz**, **resistência interna do receptor**, **equação do receptor**, **motor travado**, **partida do motor**. Na parte de fundamentos, o objetivo é construir o vocabulário e o mecanismo básico de cada ideia, sempre ligando o conceito a um exemplo observável. Quem domina essas seis ideias e as relações entre elas resolve a maioria das questões do tema, porque as questões variam o contexto, mas cobram sempre os mesmos mecanismos.

Como roteiro de leitura, guarde a frase central de cada ideia: Dispositivo que transforma energia elétrica em outra forma de energia que não seja apenas calor, como movimento, luz ou energia química. É a energia útil convertida por unidade de carga no receptor, medida em volts. Parte da energia se perde em calor nos enrolamentos e contatos do receptor, representada por uma resistência interna r linha. A tensão aplicada é a força contraeletromotriz mais a queda interna: U igual a épsilon linha mais r linha vezes i. Com o eixo impedido de girar, a força contraeletromotriz some e o motor vira quase um resistor de baixa resistência. No instante de ligar, o motor ainda não gira e a corrente de partida é alta. Ao longo da aula, cada frase dessas será desdobrada em mecanismo, exemplo e pegadinha, para que a definição vire ferramenta de resolução e não apenas texto decorado.

## 2. Fundamentos Básicos

O conceito de **receptor elétrico** merece atenção especial. Dispositivo que transforma energia elétrica em outra forma de energia que não seja apenas calor, como movimento, luz ou energia química. Motores, LEDs e baterias em carga são receptores. Resistores puros, que só aquecem, não são receptores nesse sentido. Note que o sinal não é enfeite: ele codifica sentido de transferência, de deslocamento ou de posição em relação à convenção adotada, e muitos erros nascem de ignorar essa convenção. Contraste útil com o conceito vizinho, **força contraeletromotriz**: É a energia útil convertida por unidade de carga no receptor, medida em volts. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

O conceito de **força contraeletromotriz** merece atenção especial. É a energia útil convertida por unidade de carga no receptor, medida em volts. Num motor, nasce da rotação e se opõe à tensão aplicada, limitando a corrente. Representa a parcela da tensão que vira trabalho útil. Esse é um caso em que o gráfico conta a história mais rápido que a álgebra: inclinação, área, patamares e interceptos têm significados físicos diretos que a questão costuma cobrar. Contraste útil com o conceito vizinho, **resistência interna do receptor**: Parte da energia se perde em calor nos enrolamentos e contatos do receptor, representada por uma resistência interna r linha. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

O conceito de **resistência interna do receptor** merece atenção especial. Parte da energia se perde em calor nos enrolamentos e contatos do receptor, representada por uma resistência interna r linha. Essa perda é inevitável, mas deve ser pequena. Motor quente demais está dissipando energia em excesso. A leitura correta exige separar grandezas parecidas que medem coisas diferentes; vários distratores trocam esses pares e soam plausíveis para quem leu com pressa. Contraste útil com o conceito vizinho, **equação do receptor**: A tensão aplicada é a força contraeletromotriz mais a queda interna: U igual a épsilon linha mais r linha vezes i. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

## 3. Aprofundamento Técnico e Mecanismos

Em **equação do receptor**, o mecanismo é o seguinte. A tensão aplicada é a força contraeletromotriz mais a queda interna: U igual a épsilon linha mais r linha vezes i. A fonte precisa vencer a oposição e ainda cobrir a perda interna. Comparar com a equação do gerador fixa os sinais. Guarde também a ordem de grandeza esperada, porque o ENEM troca com frequência gramas por quilogramas, centímetros por metros ou graus Celsius por kelvin para testar se você percebe a troca antes de calcular. Contraste útil com o conceito vizinho, **motor travado**: Com o eixo impedido de girar, a força contraeletromotriz some e o motor vira quase um resistor de baixa resistência. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

Em **motor travado**, o mecanismo é o seguinte. Com o eixo impedido de girar, a força contraeletromotriz some e o motor vira quase um resistor de baixa resistência. A corrente dispara e pode queimar os enrolamentos. É por isso que motores travados esquentam e desarmam proteções. Quando o enunciado trouxer um contexto novo, procure primeiro o fenômeno conhecido por trás dele; o cenário muda, mas o mecanismo físico cobrado continua o mesmo. Contraste útil com o conceito vizinho, **partida do motor**: No instante de ligar, o motor ainda não gira e a corrente de partida é alta. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

![Diagrama dos conceitos de Receptores Elétricos](images/receptores-eletricos.webp)

Em **partida do motor**, o mecanismo é o seguinte. No instante de ligar, o motor ainda não gira e a corrente de partida é alta. Conforme acelera, a força contraeletromotriz cresce e a corrente cai ao valor normal. Disjuntores de motores toleram esse pico breve. A comparação com o conceito vizinho é o que fixa o aprendizado: os dois aparecem juntos nas alternativas justamente porque compartilham parte do vocabulário e diferem no significado físico. Contraste útil com o conceito vizinho, **receptor elétrico**: Dispositivo que transforma energia elétrica em outra forma de energia que não seja apenas calor, como movimento, luz ou energia química. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

As relações centrais desta aula, já com a convenção de sinais adotada no texto, são:

$$U=\varepsilon' + r'\,i$$

Antes de substituir números, confira se todas as grandezas estão em unidades coerentes do Sistema Internacional e se o sinal de cada termo combina com a convenção adotada. Essa conferência de dez segundos elimina a maioria dos distratores numéricos.

O receptor converte energia com uma oposição interna própria: a força contraeletromotriz. Sua equação, U igual a épsilon linha mais r linha i, explica partida, funcionamento e travamento de motores.

Para consolidar, percorra mentalmente a sequência completa do tema: receptor elétrico; força contraeletromotriz; resistência interna do receptor; equação do receptor; motor travado; partida do motor. Cada elo dessa sequência responde a uma pergunta diferente, o que é, como funciona, onde aparece e o que acontece quando falha, e as questões bem construídas cobram justamente a passagem de um elo para o seguinte. Confira sempre o resultado pela unidade final: se a conta deveria dar joules e deu graus, ou deveria dar metros e deu dioptrias, a relação escolhida está errada, por mais bonita que a álgebra pareça. Note que o sinal não é enfeite: ele codifica sentido de transferência, de deslocamento ou de posição em relação à convenção adotada, e muitos erros nascem de ignorar essa convenção.

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM cobra receptores elétricos menos pela definição decorada e mais pela interpretação de situações: um gráfico, uma tabela de tempos, um experimento, uma situação de trânsito ou um fenômeno cotidiano. A estratégia é identificar qual dos seis conceitos está em jogo, reconstruir a cadeia causal e só então ler as alternativas, eliminando as que invertem causa e efeito ou trocam um conceito pelo vizinho.

Uma pegadinha frequente afirma que motor elétrico é apenas um resistor que gira. Isso está errado: ele converte energia em movimento e gera força contraeletromotriz.

Uma pegadinha frequente afirma que com o motor travado, a corrente diminui porque ele não trabalha. Isso está errado: sem força contraeletromotriz, a corrente dispara e pode queimar o motor.

Uma pegadinha frequente afirma que a força contraeletromotriz ajuda a fonte a empurrar a corrente. Isso está errado: ela se opõe à tensão aplicada, limitando a corrente.

## 5. Exemplo Resolvido Passo a Passo

Um motor ligado a doze volts tem força contraeletromotriz de dez volts e resistência interna de um ohm. Passo um: a tensão disponível para a queda interna é dois volts.

Passo dois: a corrente é dois sobre um, dois ampères.

Passo três: se o eixo travar, a corrente sobe a doze ampères, seis vezes a normal, com risco de queima.

Síntese para revisão ativa: Receptor converte energia elétrica em útil. FCEM se opõe à tensão aplicada. Equação: U igual a épsilon linha mais r linha i. Motor travado puxa corrente altíssima. Corrente de partida é maior que a normal. Releia essa síntese tentando explicar cada frase em voz alta, com um exemplo próprio; onde a explicação travar, volte ao conceito correspondente, porque é ali que a questão vai explorar a lacuna.

## Pontos-chave

- Receptor converte energia elétrica em útil.
- FCEM se opõe à tensão aplicada.
- Equação: U igual a épsilon linha mais r linha i.
- Motor travado puxa corrente altíssima.
- Corrente de partida é maior que a normal.

## Fontes

- RAMALHO JÚNIOR, Francisco; NICOLAU, Gilberto Ferraro; SOARES, Paulo Antonio de Toledo. Os Fundamentos da Física. São Paulo: Moderna.
- HALLIDAY, David; RESNICK, Robert; WALKER, Jearl. Fundamentos de Física: Eletromagnetismo. Rio de Janeiro: LTC.
- INEP. Matriz de Referência do ENEM: Ciências da Natureza e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
