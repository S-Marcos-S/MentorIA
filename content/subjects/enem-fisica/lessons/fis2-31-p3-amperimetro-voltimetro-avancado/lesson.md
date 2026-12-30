# 31.3 - Amperímetro e Voltímetro: Avançado e Pegadinhas do ENEM

## 1. Intuição e Cenário Real

Um galvanômetro sensível pode virar amperímetro de dezenas de ampères ou voltímetro de centenas de volts com um único resistor bem escolhido. Shunt e resistor multiplicador são as adaptações que constroem instrumentos a partir do movimento básico.

Esta aula organiza o tema em seis ideias centrais: **resistor shunt**, **resistor multiplicador**, **fundo de escala do galvanômetro**, **projeto de amperímetro**, **projeto de voltímetro**, **instrumentos digitais modernos**. Nesta parte avançada, o objetivo é dominar as fronteiras entre conceitos parecidos, os casos-limite e as armadilhas que o ENEM monta com esse conteúdo. Quem domina essas seis ideias e as relações entre elas resolve a maioria das questões do tema, porque as questões variam o contexto, mas cobram sempre os mesmos mecanismos.

Como roteiro de leitura, guarde a frase central de cada ideia: Ligado em paralelo com o galvanômetro, desvia a maior parte da corrente e permite medir correntes muito maiores que a de fundo de escala do movimento. Ligado em série com o galvanômetro, absorve a maior parte da tensão e permite medir tensões muito maiores. Cada movimento tem corrente máxima e resistência interna próprias, que definem os cálculos de adaptação. Para medir corrente total máxima conhecida, o shunt é calculado impondo que, no fundo de escala, o galvanômetro receba exatamente sua corrente máxima. Para medir tensão máxima conhecida, o multiplicador é calculado impondo corrente de fundo de escala no conjunto em série. Conversores eletrônicos medem tensão com altíssima resistência de entrada e exibem o valor em dígitos. Ao longo da aula, cada frase dessas será desdobrada em mecanismo, exemplo e pegadinha, para que a definição vire ferramenta de resolução e não apenas texto decorado.

## 2. Fundamentos Básicos

O conceito de **resistor shunt** merece atenção especial. Ligado em paralelo com o galvanômetro, desvia a maior parte da corrente e permite medir correntes muito maiores que a de fundo de escala do movimento. Quanto menor o shunt, maior a corrente total mensurável. É a construção do amperímetro. Em prova, sublinhe as unidades e os instantes do enunciado, porque eles indicam exatamente qual grandeza a questão pede e quais conversões são necessárias. Contraste útil com o conceito vizinho, **resistor multiplicador**: Ligado em série com o galvanômetro, absorve a maior parte da tensão e permite medir tensões muito maiores. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

O conceito de **resistor multiplicador** merece atenção especial. Ligado em série com o galvanômetro, absorve a maior parte da tensão e permite medir tensões muito maiores. Quanto maior o multiplicador, maior a tensão de fundo de escala. É a construção do voltímetro. Confira sempre o resultado pela unidade final: se a conta deveria dar joules e deu graus, ou deveria dar metros e deu dioptrias, a relação escolhida está errada, por mais bonita que a álgebra pareça. Contraste útil com o conceito vizinho, **fundo de escala do galvanômetro**: Cada movimento tem corrente máxima e resistência interna próprias, que definem os cálculos de adaptação. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

O conceito de **fundo de escala do galvanômetro** merece atenção especial. Cada movimento tem corrente máxima e resistência interna próprias, que definem os cálculos de adaptação. No fundo de escala, a tensão sobre o galvanômetro é sua resistência vezes a corrente máxima. Todos os projetos partem desses dois dados. Repare na lógica do modelo: primeiro identifique as grandezas envolvidas e o sinal ou a convenção adotada, depois escolha a relação que liga exatamente os dados conhecidos à incógnita, sem carregar informação desnecessária. Contraste útil com o conceito vizinho, **projeto de amperímetro**: Para medir corrente total máxima conhecida, o shunt é calculado impondo que, no fundo de escala, o galvanômetro receba exatamente sua corrente máxima. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

## 3. Aprofundamento Técnico e Mecanismos

Em **projeto de amperímetro**, o mecanismo é o seguinte. Para medir corrente total máxima conhecida, o shunt é calculado impondo que, no fundo de escala, o galvanômetro receba exatamente sua corrente máxima. O restante passa pelo shunt, sob a mesma tensão. Divisor de corrente em ação. A leitura correta exige separar grandezas parecidas que medem coisas diferentes; vários distratores trocam esses pares e soam plausíveis para quem leu com pressa. Contraste útil com o conceito vizinho, **projeto de voltímetro**: Para medir tensão máxima conhecida, o multiplicador é calculado impondo corrente de fundo de escala no conjunto em série. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

Em **projeto de voltímetro**, o mecanismo é o seguinte. Para medir tensão máxima conhecida, o multiplicador é calculado impondo corrente de fundo de escala no conjunto em série. A resistência total é a tensão máxima dividida pela corrente do movimento. Subtrai-se a resistência do galvanômetro para achar o multiplicador. Relacione o conceito ao próximo passo do curso: temperatura, calor, trabalho e energia são linguagens conectadas, assim como raio, imagem e distância na óptica. Contraste útil com o conceito vizinho, **instrumentos digitais modernos**: Conversores eletrônicos medem tensão com altíssima resistência de entrada e exibem o valor em dígitos. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

![Diagrama dos conceitos de Amperímetro e Voltímetro](images/amperimetro-voltimetro.webp)

Em **instrumentos digitais modernos**, o mecanismo é o seguinte. Conversores eletrônicos medem tensão com altíssima resistência de entrada e exibem o valor em dígitos. Corrente é medida pela tensão sobre um shunt interno de precisão. O princípio físico continua o mesmo dos analógicos. Em prova, sublinhe as unidades e os instantes do enunciado, porque eles indicam exatamente qual grandeza a questão pede e quais conversões são necessárias. Contraste útil com o conceito vizinho, **resistor shunt**: Ligado em paralelo com o galvanômetro, desvia a maior parte da corrente e permite medir correntes muito maiores que a de fundo de escala do movimento. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

As relações centrais desta aula, já com a convenção de sinais adotada no texto, são:

$$R_{\text{shunt}}=\dfrac{R_G\,i_G}{i_{\text{total}}-i_G}$$

$$R_{\text{multiplicador}}=\dfrac{U_{\text{máx}}}{i_G}-R_G$$

Antes de substituir números, confira se todas as grandezas estão em unidades coerentes do Sistema Internacional e se o sinal de cada termo combina com a convenção adotada. Essa conferência de dez segundos elimina a maioria dos distratores numéricos.

Shunt em paralelo amplia corrente e multiplicador em série amplia tensão: dois resistores transformam um galvanômetro em instrumento completo. Os cálculos são divisores de corrente e de tensão.

Para consolidar, percorra mentalmente a sequência completa do tema: resistor shunt; resistor multiplicador; fundo de escala do galvanômetro; projeto de amperímetro; projeto de voltímetro; instrumentos digitais modernos. Cada elo dessa sequência responde a uma pergunta diferente, o que é, como funciona, onde aparece e o que acontece quando falha, e as questões bem construídas cobram justamente a passagem de um elo para o seguinte. Quando o enunciado trouxer um contexto novo, procure primeiro o fenômeno conhecido por trás dele; o cenário muda, mas o mecanismo físico cobrado continua o mesmo. Guarde também a ordem de grandeza esperada, porque o ENEM troca com frequência gramas por quilogramas, centímetros por metros ou graus Celsius por kelvin para testar se você percebe a troca antes de calcular.

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM cobra amperímetro e voltímetro menos pela definição decorada e mais pela interpretação de situações: um gráfico, uma tabela de tempos, um experimento, uma situação de trânsito ou um fenômeno cotidiano. A estratégia é identificar qual dos seis conceitos está em jogo, reconstruir a cadeia causal e só então ler as alternativas, eliminando as que invertem causa e efeito ou trocam um conceito pelo vizinho.

Uma pegadinha frequente afirma que o shunt é ligado em série com o galvanômetro. Isso está errado: em paralelo, para desviar a maior parte da corrente.

Uma pegadinha frequente afirma que o resistor multiplicador é ligado em paralelo. Isso está errado: em série, para absorver a maior parte da tensão.

Uma pegadinha frequente afirma que instrumentos digitais não usam nenhum princípio dos analógicos. Isso está errado: a medida de corrente continua baseada num shunt interno.

## 5. Exemplo Resolvido Passo a Passo

Um galvanômetro de fundo de escala um miliampère e resistência cem ohms deve virar voltímetro de dez volts. Passo um: a resistência total necessária é dez sobre zero vírgula zero zero um, dez mil ohms.

Passo dois: o multiplicador é dez mil menos cem, nove mil e novecentos ohms, em série.

Passo três: no fundo de escala, quase toda a tensão cai no multiplicador e só zero vírgula um volt no galvanômetro.

Síntese para revisão ativa: Shunt em paralelo amplia a corrente. Multiplicador em série amplia a tensão. Fundo de escala define o projeto. Divisores de corrente e tensão calculam os resistores. Digitais mantêm o princípio do shunt. Releia essa síntese tentando explicar cada frase em voz alta, com um exemplo próprio; onde a explicação travar, volte ao conceito correspondente, porque é ali que a questão vai explorar a lacuna.

## Pontos-chave

- Shunt em paralelo amplia a corrente.
- Multiplicador em série amplia a tensão.
- Fundo de escala define o projeto.
- Divisores de corrente e tensão calculam os resistores.
- Digitais mantêm o princípio do shunt.

## Fontes

- RAMALHO JÚNIOR, Francisco; NICOLAU, Gilberto Ferraro; SOARES, Paulo Antonio de Toledo. Os Fundamentos da Física. São Paulo: Moderna.
- HALLIDAY, David; RESNICK, Robert; WALKER, Jearl. Fundamentos de Física: Eletromagnetismo. Rio de Janeiro: LTC.
- INEP. Matriz de Referência do ENEM: Ciências da Natureza e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
