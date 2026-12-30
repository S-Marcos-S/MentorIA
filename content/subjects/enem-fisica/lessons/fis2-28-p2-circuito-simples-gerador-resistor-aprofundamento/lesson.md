# 28.2 - Circuito Simples: Gerador/Resistor: Aprofundamento e Aplicações

## 1. Intuição e Cenário Real

Girar um reostato ligado a uma bateria muda corrente, tensão e brilho de forma previsível, mas não linear. Analisar como cada grandeza responde à variação da resistência externa é o aprofundamento natural do circuito simples.

Esta aula organiza o tema em seis ideias centrais: **corrente em função de R**, **tensão útil em função de R**, **potência útil em função de R**, **reostato no circuito**, **curto-circuito parcial**, **escolha da carga para a fonte**. Nesta parte de aprofundamento, o objetivo é conectar os mecanismos entre si e aplicar cada ideia a situações experimentais, gráficas e cotidianas. Quem domina essas seis ideias e as relações entre elas resolve a maioria das questões do tema, porque as questões variam o contexto, mas cobram sempre os mesmos mecanismos.

Como roteiro de leitura, guarde a frase central de cada ideia: A corrente cai com o aumento da resistência externa segundo uma curva hiperbólica: i igual a épsilon sobre R mais r. A tensão no resistor cresce com R e se aproxima da FEM quando R é muito maior que r. Começa zero no curto, sobe até o máximo quando R iguala r e volta a cair para R grande. Variar R continuamente permite controlar corrente e brilho, como em dimmers antigos e controles de velocidade simples. Um caminho de baixa resistência em paralelo com a carga rouba corrente e derruba a tensão útil. Fontes de energia devem alimentar cargas de resistência muito maior que r, para alto rendimento. Ao longo da aula, cada frase dessas será desdobrada em mecanismo, exemplo e pegadinha, para que a definição vire ferramenta de resolução e não apenas texto decorado.

## 2. Fundamentos Básicos

O conceito de **corrente em função de R** merece atenção especial. A corrente cai com o aumento da resistência externa segundo uma curva hiperbólica: i igual a épsilon sobre R mais r. Com R zero, corrente máxima de curto; com R enorme, corrente tende a zero. Dobrar R não reduz a corrente exatamente à metade por causa de r. Note que o sinal não é enfeite: ele codifica sentido de transferência, de deslocamento ou de posição em relação à convenção adotada, e muitos erros nascem de ignorar essa convenção. Contraste útil com o conceito vizinho, **tensão útil em função de R**: A tensão no resistor cresce com R e se aproxima da FEM quando R é muito maior que r. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

O conceito de **tensão útil em função de R** merece atenção especial. A tensão no resistor cresce com R e se aproxima da FEM quando R é muito maior que r. Com R igual a r, a tensão útil é metade da FEM. É o divisor de tensão entre resistência interna e externa. Esse é um caso em que o gráfico conta a história mais rápido que a álgebra: inclinação, área, patamares e interceptos têm significados físicos diretos que a questão costuma cobrar. Contraste útil com o conceito vizinho, **potência útil em função de R**: Começa zero no curto, sobe até o máximo quando R iguala r e volta a cair para R grande. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

O conceito de **potência útil em função de R** merece atenção especial. Começa zero no curto, sobe até o máximo quando R iguala r e volta a cair para R grande. A curva em sino explica por que existe uma carga ideal para máxima entrega de potência. Rendimento, porém, cresce sempre com R. A leitura correta exige separar grandezas parecidas que medem coisas diferentes; vários distratores trocam esses pares e soam plausíveis para quem leu com pressa. Contraste útil com o conceito vizinho, **reostato no circuito**: Variar R continuamente permite controlar corrente e brilho, como em dimmers antigos e controles de velocidade simples. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

## 3. Aprofundamento Técnico e Mecanismos

Em **reostato no circuito**, o mecanismo é o seguinte. Variar R continuamente permite controlar corrente e brilho, como em dimmers antigos e controles de velocidade simples. Parte da energia se perde no próprio reostato em forma de calor. Eletrônica moderna substitui esse desperdício por chaveamento rápido. O ponto decisivo não é decorar a fórmula isolada, mas saber o que cada símbolo mede, em que unidade ele entra e o que acontece com o resultado quando uma grandeza dobra ou cai pela metade. Contraste útil com o conceito vizinho, **curto-circuito parcial**: Um caminho de baixa resistência em paralelo com a carga rouba corrente e derruba a tensão útil. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

Em **curto-circuito parcial**, o mecanismo é o seguinte. Um caminho de baixa resistência em paralelo com a carga rouba corrente e derruba a tensão útil. Aparelhos param de funcionar e os fios aquecem. É a versão prática e perigosa de reduzir R demais. Guarde também a ordem de grandeza esperada, porque o ENEM troca com frequência gramas por quilogramas, centímetros por metros ou graus Celsius por kelvin para testar se você percebe a troca antes de calcular. Contraste útil com o conceito vizinho, **escolha da carga para a fonte**: Fontes de energia devem alimentar cargas de resistência muito maior que r, para alto rendimento. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

![Diagrama dos conceitos de Circuito Simples: Gerador/Resistor](images/circuito-simples-gerador-resistor.webp)

Em **escolha da carga para a fonte**, o mecanismo é o seguinte. Fontes de energia devem alimentar cargas de resistência muito maior que r, para alto rendimento. Fontes de sinal, como antenas e sensores, buscam casamento de impedância para máxima potência. O objetivo decide a condição ideal. Quando o enunciado trouxer um contexto novo, procure primeiro o fenômeno conhecido por trás dele; o cenário muda, mas o mecanismo físico cobrado continua o mesmo. Contraste útil com o conceito vizinho, **corrente em função de R**: A corrente cai com o aumento da resistência externa segundo uma curva hiperbólica: i igual a épsilon sobre R mais r. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

As relações centrais desta aula, já com a convenção de sinais adotada no texto, são:

$$i=\dfrac{\varepsilon}{R+r}$$

$$P_{\text{útil}}=\dfrac{\varepsilon^{2}R}{(R+r)^{2}}$$

Antes de substituir números, confira se todas as grandezas estão em unidades coerentes do Sistema Internacional e se o sinal de cada termo combina com a convenção adotada. Essa conferência de dez segundos elimina a maioria dos distratores numéricos.

Corrente, tensão e potência respondem de formas diferentes à variação de R, e confundir essas curvas é erro comum. O circuito simples ensina a ler cada resposta separadamente.

Para consolidar, percorra mentalmente a sequência completa do tema: corrente em função de r; tensão útil em função de r; potência útil em função de r; reostato no circuito; curto-circuito parcial; escolha da carga para a fonte. Cada elo dessa sequência responde a uma pergunta diferente, o que é, como funciona, onde aparece e o que acontece quando falha, e as questões bem construídas cobram justamente a passagem de um elo para o seguinte. Confira sempre o resultado pela unidade final: se a conta deveria dar joules e deu graus, ou deveria dar metros e deu dioptrias, a relação escolhida está errada, por mais bonita que a álgebra pareça. A comparação com o conceito vizinho é o que fixa o aprendizado: os dois aparecem juntos nas alternativas justamente porque compartilham parte do vocabulário e diferem no significado físico.

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM cobra circuito simples: gerador/resistor menos pela definição decorada e mais pela interpretação de situações: um gráfico, uma tabela de tempos, um experimento, uma situação de trânsito ou um fenômeno cotidiano. A estratégia é identificar qual dos seis conceitos está em jogo, reconstruir a cadeia causal e só então ler as alternativas, eliminando as que invertem causa e efeito ou trocam um conceito pelo vizinho.

Uma pegadinha frequente afirma que dobrar a resistência externa sempre reduz a corrente à metade. Isso está errado: a resistência interna impede a redução exata à metade.

Uma pegadinha frequente afirma que a potência útil cresce sempre que R aumenta. Isso está errado: ela tem máximo em R igual a r e depois diminui.

Uma pegadinha frequente afirma que rendimento e potência útil são máximos na mesma condição. Isso está errado: rendimento cresce com R; potência máxima ocorre em R igual a r.

## 5. Exemplo Resolvido Passo a Passo

Um gerador de FEM doze volts e r igual a dois ohms alimenta um reostato. Passo um: com R igual a dois ohms, a corrente é três ampères e a tensão útil é seis volts.

Passo dois: com R igual a dez ohms, a corrente cai a um ampère e a tensão útil sobe a dez volts.

Passo três: a potência útil é dezoito watts no primeiro caso e dez watts no segundo, embora o rendimento seja maior no segundo.

Síntese para revisão ativa: Corrente cai hiperbolicamente com R. Tensão útil tende à FEM para R grande. Potência útil máxima em R igual a r. Rendimento cresce sempre com R. Curto parcial derruba a tensão útil. Releia essa síntese tentando explicar cada frase em voz alta, com um exemplo próprio; onde a explicação travar, volte ao conceito correspondente, porque é ali que a questão vai explorar a lacuna.

## Pontos-chave

- Corrente cai hiperbolicamente com R.
- Tensão útil tende à FEM para R grande.
- Potência útil máxima em R igual a r.
- Rendimento cresce sempre com R.
- Curto parcial derruba a tensão útil.

## Fontes

- RAMALHO JÚNIOR, Francisco; NICOLAU, Gilberto Ferraro; SOARES, Paulo Antonio de Toledo. Os Fundamentos da Física. São Paulo: Moderna.
- HALLIDAY, David; RESNICK, Robert; WALKER, Jearl. Fundamentos de Física: Eletromagnetismo. Rio de Janeiro: LTC.
- INEP. Matriz de Referência do ENEM: Ciências da Natureza e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
