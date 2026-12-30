# 42.1 - Capacitores: Fundamentos

## 1. Intuição e Cenário Real

O flash de uma câmera e o desfibrilador guardam energia para liberar de uma vez, e quem faz isso é o capacitor. Duas placas separadas por isolante armazenam carga e energia de forma controlada.

Esta aula organiza o tema em seis ideias centrais: **o que é um capacitor**, **capacitância**, **capacitor de placas paralelas**, **energia armazenada**, **dielétrico e tensão máxima**, **carga e descarga**. Na parte de fundamentos, o objetivo é construir o vocabulário e o mecanismo básico de cada ideia, sempre ligando o conceito a um exemplo observável. Quem domina essas seis ideias e as relações entre elas resolve a maioria das questões do tema, porque as questões variam o contexto, mas cobram sempre os mesmos mecanismos.

Como roteiro de leitura, guarde a frase central de cada ideia: Um capacitor é formado por dois condutores, as armaduras ou placas, separados por um isolante chamado dielétrico. A capacitância mede quanta carga o capacitor armazena por volt aplicado, sendo a razão entre carga e tensão. A capacitância de placas paralelas cresce com a área das placas e cai com a distância entre elas. A energia guardada num capacitor é metade do produto da capacitância pelo quadrado da tensão. Cada capacitor suporta uma tensão máxima antes de o dielétrico romper e conduzir, danificando o componente. Ao ligar o capacitor a uma fonte, ele carrega até a tensão da fonte, com corrente que diminui até zero. Ao longo da aula, cada frase dessas será desdobrada em mecanismo, exemplo e pegadinha, para que a definição vire ferramenta de resolução e não apenas texto decorado.

## 2. Fundamentos Básicos

O conceito de **o que é um capacitor** merece atenção especial. Um capacitor é formado por dois condutores, as armaduras ou placas, separados por um isolante chamado dielétrico. Ligado a uma fonte, uma placa acumula carga positiva e a outra, negativa de mesmo módulo. A carga do capacitor é o módulo da carga de uma das placas. Esse é um caso em que o gráfico conta a história mais rápido que a álgebra: inclinação, área, patamares e interceptos têm significados físicos diretos que a questão costuma cobrar. Contraste útil com o conceito vizinho, **capacitância**: A capacitância mede quanta carga o capacitor armazena por volt aplicado, sendo a razão entre carga e tensão. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

O conceito de **capacitância** merece atenção especial. A capacitância mede quanta carga o capacitor armazena por volt aplicado, sendo a razão entre carga e tensão. Sua unidade é o farad, coulomb por volt, e valores comuns são microfarads ou picofarads. Ela depende da geometria e do dielétrico, não da carga colocada. A leitura correta exige separar grandezas parecidas que medem coisas diferentes; vários distratores trocam esses pares e soam plausíveis para quem leu com pressa. Contraste útil com o conceito vizinho, **capacitor de placas paralelas**: A capacitância de placas paralelas cresce com a área das placas e cai com a distância entre elas. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

O conceito de **capacitor de placas paralelas** merece atenção especial. A capacitância de placas paralelas cresce com a área das placas e cai com a distância entre elas. Aproximar as placas aumenta a capacitância. O dielétrico entre elas também multiplica o valor por sua constante dielétrica. Relacione o conceito ao próximo passo do curso: temperatura, calor, trabalho e energia são linguagens conectadas, assim como raio, imagem e distância na óptica. Contraste útil com o conceito vizinho, **energia armazenada**: A energia guardada num capacitor é metade do produto da capacitância pelo quadrado da tensão. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

## 3. Aprofundamento Técnico e Mecanismos

Em **energia armazenada**, o mecanismo é o seguinte. A energia guardada num capacitor é metade do produto da capacitância pelo quadrado da tensão. Ela fica armazenada no campo elétrico entre as placas. Desfibriladores e flashes liberam essa energia em pulsos curtos e intensos. A comparação com o conceito vizinho é o que fixa o aprendizado: os dois aparecem juntos nas alternativas justamente porque compartilham parte do vocabulário e diferem no significado físico. Contraste útil com o conceito vizinho, **dielétrico e tensão máxima**: Cada capacitor suporta uma tensão máxima antes de o dielétrico romper e conduzir, danificando o componente. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

Em **dielétrico e tensão máxima**, o mecanismo é o seguinte. Cada capacitor suporta uma tensão máxima antes de o dielétrico romper e conduzir, danificando o componente. Ultrapassar esse limite pode destruir o capacitor. A etiqueta indica capacitância e tensão máxima de trabalho. Pense nos casos-limite: variação nula, equilíbrio atingido ou incidência perpendicular revelam se a relação faz sentido e eliminam alternativas que só parecem plausíveis. Contraste útil com o conceito vizinho, **carga e descarga**: Ao ligar o capacitor a uma fonte, ele carrega até a tensão da fonte, com corrente que diminui até zero. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

![Diagrama dos conceitos de Capacitores](images/capacitores.webp)

Em **carga e descarga**, o mecanismo é o seguinte. Ao ligar o capacitor a uma fonte, ele carrega até a tensão da fonte, com corrente que diminui até zero. Ao desligar e ligar a um resistor, descarrega liberando a energia guardada. Em corrente contínua estacionária, capacitor carregado bloqueia a corrente. Note que o sinal não é enfeite: ele codifica sentido de transferência, de deslocamento ou de posição em relação à convenção adotada, e muitos erros nascem de ignorar essa convenção. Contraste útil com o conceito vizinho, **o que é um capacitor**: Um capacitor é formado por dois condutores, as armaduras ou placas, separados por um isolante chamado dielétrico. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

As relações centrais desta aula, já com a convenção de sinais adotada no texto, são:

$$C=\dfrac{Q}{U}$$

$$E=\dfrac{1}{2}CU^{2}=\dfrac{QU}{2}$$

$$C=\varepsilon\,\dfrac{A}{d}$$

Antes de substituir números, confira se todas as grandezas estão em unidades coerentes do Sistema Internacional e se o sinal de cada termo combina com a convenção adotada. Essa conferência de dez segundos elimina a maioria dos distratores numéricos.

Capacitância liga carga e tensão, a geometria das placas define seu valor e a energia guardada cresce com o quadrado da tensão aplicada.

Para consolidar, percorra mentalmente a sequência completa do tema: o que é um capacitor; capacitância; capacitor de placas paralelas; energia armazenada; dielétrico e tensão máxima; carga e descarga. Cada elo dessa sequência responde a uma pergunta diferente, o que é, como funciona, onde aparece e o que acontece quando falha, e as questões bem construídas cobram justamente a passagem de um elo para o seguinte. Repare na lógica do modelo: primeiro identifique as grandezas envolvidas e o sinal ou a convenção adotada, depois escolha a relação que liga exatamente os dados conhecidos à incógnita, sem carregar informação desnecessária. Relacione o conceito ao próximo passo do curso: temperatura, calor, trabalho e energia são linguagens conectadas, assim como raio, imagem e distância na óptica.

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM cobra capacitores menos pela definição decorada e mais pela interpretação de situações: um gráfico, uma tabela de tempos, um experimento, uma situação de trânsito ou um fenômeno cotidiano. A estratégia é identificar qual dos seis conceitos está em jogo, reconstruir a cadeia causal e só então ler as alternativas, eliminando as que invertem causa e efeito ou trocam um conceito pelo vizinho.

Uma pegadinha frequente afirma que a carga do capacitor é a soma das cargas das duas placas. Isso está errado: é o módulo da carga de uma placa; a outra tem o mesmo módulo com sinal oposto.

Uma pegadinha frequente afirma que capacitância aumenta quando a tensão aumenta. Isso está errado: capacitância é propriedade do dispositivo; quem aumenta com a tensão é a carga.

Uma pegadinha frequente afirma que capacitor carregado continua conduzindo corrente contínua. Isso está errado: após carregar, a corrente cessa e ele bloqueia a corrente contínua estacionária.

## 5. Exemplo Resolvido Passo a Passo

Um capacitor de dez microfarads é ligado a uma fonte de cem volts. Passo um: a carga armazenada é capacitância vezes tensão, dez vezes dez elevado a menos seis vezes cem, igual a um milicoulomb.

Passo dois: a energia guardada é metade de dez vezes dez elevado a menos seis vezes dez mil, ou seja, cinco centésimos de joule.

Passo três: se a tensão dobrar para duzentos volts, a carga dobra, mas a energia quadruplica para dois décimos de joule.

Síntese para revisão ativa: Capacitor: duas placas separadas por dielétrico. Capacitância é carga por volt, em farads. Placas maiores e mais próximas aumentam a capacitância. Energia guardada é metade de C vezes U ao quadrado. Cada capacitor tem tensão máxima de trabalho. Releia essa síntese tentando explicar cada frase em voz alta, com um exemplo próprio; onde a explicação travar, volte ao conceito correspondente, porque é ali que a questão vai explorar a lacuna.

## Pontos-chave

- Capacitor: duas placas separadas por dielétrico.
- Capacitância é carga por volt, em farads.
- Placas maiores e mais próximas aumentam a capacitância.
- Energia guardada é metade de C vezes U ao quadrado.
- Cada capacitor tem tensão máxima de trabalho.

## Fontes

- RAMALHO JÚNIOR, Francisco; NICOLAU, Gilberto Ferraro; SOARES, Paulo Antonio de Toledo. Os Fundamentos da Física. São Paulo: Moderna.
- HALLIDAY, David; RESNICK, Robert; WALKER, Jearl. Fundamentos de Física: Eletromagnetismo. Rio de Janeiro: LTC.
- INEP. Matriz de Referência do ENEM: Ciências da Natureza e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
