# 24.2 - Resistores: 1ª Lei de Ohm: Aprofundamento e Aplicações

## 1. Intuição e Cenário Real

Girar o botão de volume, regular o brilho de uma luminária e proteger um LED têm algo em comum: resistores ajustando tensão e corrente. Divisor de tensão e reostato são as duas aplicações clássicas que transformam a lei de Ohm em ferramenta de projeto.

Esta aula organiza o tema em seis ideias centrais: **divisor de tensão**, **reostato e potenciômetro**, **resistor limitador de LED**, **sensor resistivo**, **aquecimento controlado**, **tolerância e valor real**. Nesta parte de aprofundamento, o objetivo é conectar os mecanismos entre si e aplicar cada ideia a situações experimentais, gráficas e cotidianas. Quem domina essas seis ideias e as relações entre elas resolve a maioria das questões do tema, porque as questões variam o contexto, mas cobram sempre os mesmos mecanismos.

Como roteiro de leitura, guarde a frase central de cada ideia: Dois resistores em série dividem a tensão da fonte na proporção de suas resistências. Resistor variável que ajusta corrente ou tensão ao girar um eixo ou deslizar um contato. Um LED precisa de corrente controlada, pois sua resistência é muito baixa quando conduz. Termistores mudam a resistência com a temperatura e fotorresistores com a luz. Resistências de chuveiros, fornos e aquecedores são resistores projetados para dissipar muita potência em calor. O valor nominal do resistor tem tolerância, como cinco por cento para mais ou para menos. Ao longo da aula, cada frase dessas será desdobrada em mecanismo, exemplo e pegadinha, para que a definição vire ferramenta de resolução e não apenas texto decorado.

## 2. Fundamentos Básicos

O conceito de **divisor de tensão** merece atenção especial. Dois resistores em série dividem a tensão da fonte na proporção de suas resistências. A tensão sobre cada um é a total vezes sua fração da soma. Sensores e entradas de circuitos leem essa tensão intermediária como sinal. Guarde também a ordem de grandeza esperada, porque o ENEM troca com frequência gramas por quilogramas, centímetros por metros ou graus Celsius por kelvin para testar se você percebe a troca antes de calcular. Contraste útil com o conceito vizinho, **reostato e potenciômetro**: Resistor variável que ajusta corrente ou tensão ao girar um eixo ou deslizar um contato. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

O conceito de **reostato e potenciômetro** merece atenção especial. Resistor variável que ajusta corrente ou tensão ao girar um eixo ou deslizar um contato. Como reostato, controla a corrente em série; como potenciômetro, fornece tensão ajustável entre os extremos. Volume de aparelhos antigos e dimmers usam esse princípio. Quando o enunciado trouxer um contexto novo, procure primeiro o fenômeno conhecido por trás dele; o cenário muda, mas o mecanismo físico cobrado continua o mesmo. Contraste útil com o conceito vizinho, **resistor limitador de LED**: Um LED precisa de corrente controlada, pois sua resistência é muito baixa quando conduz. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

O conceito de **resistor limitador de LED** merece atenção especial. Um LED precisa de corrente controlada, pois sua resistência é muito baixa quando conduz. O resistor em série absorve o excesso de tensão e fixa a corrente segura. Sem ele, o LED queima quase instantaneamente. A comparação com o conceito vizinho é o que fixa o aprendizado: os dois aparecem juntos nas alternativas justamente porque compartilham parte do vocabulário e diferem no significado físico. Contraste útil com o conceito vizinho, **sensor resistivo**: Termistores mudam a resistência com a temperatura e fotorresistores com a luz. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

## 3. Aprofundamento Técnico e Mecanismos

Em **sensor resistivo**, o mecanismo é o seguinte. Termistores mudam a resistência com a temperatura e fotorresistores com a luz. Ligados num divisor de tensão, transformam temperatura ou luminosidade em sinal elétrico mensurável. Termômetros digitais e postes automáticos nascem dessa ideia. Pense nos casos-limite: variação nula, equilíbrio atingido ou incidência perpendicular revelam se a relação faz sentido e eliminam alternativas que só parecem plausíveis. Contraste útil com o conceito vizinho, **aquecimento controlado**: Resistências de chuveiros, fornos e aquecedores são resistores projetados para dissipar muita potência em calor. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

Em **aquecimento controlado**, o mecanismo é o seguinte. Resistências de chuveiros, fornos e aquecedores são resistores projetados para dissipar muita potência em calor. O material, geralmente nicromo, suporta altas temperaturas sem derreter. Controlar a potência é controlar o aquecimento. Note que o sinal não é enfeite: ele codifica sentido de transferência, de deslocamento ou de posição em relação à convenção adotada, e muitos erros nascem de ignorar essa convenção. Contraste útil com o conceito vizinho, **tolerância e valor real**: O valor nominal do resistor tem tolerância, como cinco por cento para mais ou para menos. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

![Diagrama dos conceitos de Resistores: 1ª Lei de Ohm](images/resistores-primeira-lei-ohm.webp)

Em **tolerância e valor real**, o mecanismo é o seguinte. O valor nominal do resistor tem tolerância, como cinco por cento para mais ou para menos. Circuitos de precisão usam resistores de tolerância pequena. Medir com ohmímetro revela o valor real de cada componente. Esse é um caso em que o gráfico conta a história mais rápido que a álgebra: inclinação, área, patamares e interceptos têm significados físicos diretos que a questão costuma cobrar. Contraste útil com o conceito vizinho, **divisor de tensão**: Dois resistores em série dividem a tensão da fonte na proporção de suas resistências. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

As relações centrais desta aula, já com a convenção de sinais adotada no texto, são:

$$U_1=U\dfrac{R_1}{R_1+R_2}$$

$$U_2=U\dfrac{R_2}{R_1+R_2}$$

Antes de substituir números, confira se todas as grandezas estão em unidades coerentes do Sistema Internacional e se o sinal de cada termo combina com a convenção adotada. Essa conferência de dez segundos elimina a maioria dos distratores numéricos.

Dividir tensão, variar resistência e sentir o ambiente são as três grandes aplicações dos resistores. Todas nascem da mesma lei de Ohm aplicada a circuitos em série.

Para consolidar, percorra mentalmente a sequência completa do tema: divisor de tensão; reostato e potenciômetro; resistor limitador de led; sensor resistivo; aquecimento controlado; tolerância e valor real. Cada elo dessa sequência responde a uma pergunta diferente, o que é, como funciona, onde aparece e o que acontece quando falha, e as questões bem construídas cobram justamente a passagem de um elo para o seguinte. Esse é um caso em que o gráfico conta a história mais rápido que a álgebra: inclinação, área, patamares e interceptos têm significados físicos diretos que a questão costuma cobrar. A comparação com o conceito vizinho é o que fixa o aprendizado: os dois aparecem juntos nas alternativas justamente porque compartilham parte do vocabulário e diferem no significado físico.

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM cobra resistores: 1ª lei de ohm menos pela definição decorada e mais pela interpretação de situações: um gráfico, uma tabela de tempos, um experimento, uma situação de trânsito ou um fenômeno cotidiano. A estratégia é identificar qual dos seis conceitos está em jogo, reconstruir a cadeia causal e só então ler as alternativas, eliminando as que invertem causa e efeito ou trocam um conceito pelo vizinho.

Uma pegadinha frequente afirma que num divisor de tensão, o resistor menor fica com a maior tensão. Isso está errado: a tensão é proporcional à resistência: o maior fica com a maior fatia.

Uma pegadinha frequente afirma que LED pode ser ligado direto na fonte sem resistor. Isso está errado: sem limitador, a corrente dispara e o LED queima.

Uma pegadinha frequente afirma que potenciômetro muda a tensão da fonte. Isso está errado: ele apenas divide a tensão existente entre seus terminais.

## 5. Exemplo Resolvido Passo a Passo

Uma fonte de doze volts alimenta resistores em série de dois e quatro quilohms. Passo um: a resistência total é seis quilohms e a corrente é dois miliampères.

Passo dois: a tensão no resistor de quatro quilohms é doze vezes quatro sextos, oito volts.

Passo três: o outro resistor fica com quatro volts, somando os doze da fonte.

Síntese para revisão ativa: Divisor: tensão proporcional à resistência. Reostato ajusta corrente; potenciômetro, tensão. LED exige resistor limitador em série. Sensores resistivos viram sinal elétrico. Resistência de aquecimento é resistor de potência. Releia essa síntese tentando explicar cada frase em voz alta, com um exemplo próprio; onde a explicação travar, volte ao conceito correspondente, porque é ali que a questão vai explorar a lacuna.

## Pontos-chave

- Divisor: tensão proporcional à resistência.
- Reostato ajusta corrente; potenciômetro, tensão.
- LED exige resistor limitador em série.
- Sensores resistivos viram sinal elétrico.
- Resistência de aquecimento é resistor de potência.

## Fontes

- RAMALHO JÚNIOR, Francisco; NICOLAU, Gilberto Ferraro; SOARES, Paulo Antonio de Toledo. Os Fundamentos da Física. São Paulo: Moderna.
- HALLIDAY, David; RESNICK, Robert; WALKER, Jearl. Fundamentos de Física: Eletromagnetismo. Rio de Janeiro: LTC.
- INEP. Matriz de Referência do ENEM: Ciências da Natureza e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
