# 31.2 - Amperímetro e Voltímetro: Aprofundamento e Aplicações

## 1. Intuição e Cenário Real

Instrumentos reais têm resistência interna finita e alteram o circuito que medem: o voltímetro rouba um pouco de corrente e o amperímetro rouba um pouco de tensão. Quantificar esse efeito é o aprofundamento que separa leitura ingênua de medida consciente.

Esta aula organiza o tema em seis ideias centrais: **amperímetro real**, **voltímetro real**, **erro de inserção**, **escalas e fundo de escala**, **resistência interna do voltímetro por volt**, **medindo resistência com ohmímetro**. Nesta parte de aprofundamento, o objetivo é conectar os mecanismos entre si e aplicar cada ideia a situações experimentais, gráficas e cotidianas. Quem domina essas seis ideias e as relações entre elas resolve a maioria das questões do tema, porque as questões variam o contexto, mas cobram sempre os mesmos mecanismos.

Como roteiro de leitura, guarde a frase central de cada ideia: Tem resistência interna pequena, mas não nula, que se soma à do circuito e reduz ligeiramente a corrente medida. Tem resistência interna grande, mas finita, que desvia parte da corrente e reduz a tensão medida. É a alteração que o instrumento provoca no circuito ao ser ligado. Cada escala do instrumento tem valor máximo e precisão associados. Voltímetros analógicos especificam ohms por volt, indicando a resistência em cada escala. O ohmímetro aplica uma tensão conhecida e mede a corrente resultante, calculando a resistência. Ao longo da aula, cada frase dessas será desdobrada em mecanismo, exemplo e pegadinha, para que a definição vire ferramenta de resolução e não apenas texto decorado.

## 2. Fundamentos Básicos

O conceito de **amperímetro real** merece atenção especial. Tem resistência interna pequena, mas não nula, que se soma à do circuito e reduz ligeiramente a corrente medida. Quanto menor sua resistência frente à do circuito, menor o erro. Bons amperímetros têm resistência de frações de ohm. Relacione o conceito ao próximo passo do curso: temperatura, calor, trabalho e energia são linguagens conectadas, assim como raio, imagem e distância na óptica. Contraste útil com o conceito vizinho, **voltímetro real**: Tem resistência interna grande, mas finita, que desvia parte da corrente e reduz a tensão medida. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

O conceito de **voltímetro real** merece atenção especial. Tem resistência interna grande, mas finita, que desvia parte da corrente e reduz a tensão medida. Em circuitos de alta resistência, o erro pode ser enorme. Voltímetros eletrônicos têm resistência de megaohm e perturbam pouco. Em prova, sublinhe as unidades e os instantes do enunciado, porque eles indicam exatamente qual grandeza a questão pede e quais conversões são necessárias. Contraste útil com o conceito vizinho, **erro de inserção**: É a alteração que o instrumento provoca no circuito ao ser ligado. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

O conceito de **erro de inserção** merece atenção especial. É a alteração que o instrumento provoca no circuito ao ser ligado. Ele é sistemático e pode ser corrigido se conhecidas as resistências envolvidas. Medir bem é conhecer o próprio instrumento. Confira sempre o resultado pela unidade final: se a conta deveria dar joules e deu graus, ou deveria dar metros e deu dioptrias, a relação escolhida está errada, por mais bonita que a álgebra pareça. Contraste útil com o conceito vizinho, **escalas e fundo de escala**: Cada escala do instrumento tem valor máximo e precisão associados. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

## 3. Aprofundamento Técnico e Mecanismos

Em **escalas e fundo de escala**, o mecanismo é o seguinte. Cada escala do instrumento tem valor máximo e precisão associados. Medir perto do fundo de escala reduz o erro relativo da leitura. Começar pela escala maior protege o instrumento de sobrecargas. Esse é um caso em que o gráfico conta a história mais rápido que a álgebra: inclinação, área, patamares e interceptos têm significados físicos diretos que a questão costuma cobrar. Contraste útil com o conceito vizinho, **resistência interna do voltímetro por volt**: Voltímetros analógicos especificam ohms por volt, indicando a resistência em cada escala. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

Em **resistência interna do voltímetro por volt**, o mecanismo é o seguinte. Voltímetros analógicos especificam ohms por volt, indicando a resistência em cada escala. Escalas maiores têm resistência total maior e perturbam menos. É um dado essencial para prever o erro de medida. A leitura correta exige separar grandezas parecidas que medem coisas diferentes; vários distratores trocam esses pares e soam plausíveis para quem leu com pressa. Contraste útil com o conceito vizinho, **medindo resistência com ohmímetro**: O ohmímetro aplica uma tensão conhecida e mede a corrente resultante, calculando a resistência. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

![Diagrama dos conceitos de Amperímetro e Voltímetro](images/amperimetro-voltimetro.webp)

Em **medindo resistência com ohmímetro**, o mecanismo é o seguinte. O ohmímetro aplica uma tensão conhecida e mede a corrente resultante, calculando a resistência. O componente deve estar desligado do circuito e sem alimentação externa. Medir resistência em circuito energizado danifica o aparelho. Relacione o conceito ao próximo passo do curso: temperatura, calor, trabalho e energia são linguagens conectadas, assim como raio, imagem e distância na óptica. Contraste útil com o conceito vizinho, **amperímetro real**: Tem resistência interna pequena, mas não nula, que se soma à do circuito e reduz ligeiramente a corrente medida. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

As relações centrais desta aula, já com a convenção de sinais adotada no texto, são:

$$i_{\text{medida}}=\dfrac{\varepsilon}{R+R_A}$$

$$U_{\text{medida}}=U\dfrac{R_V}{R+R_V}$$

Antes de substituir números, confira se todas as grandezas estão em unidades coerentes do Sistema Internacional e se o sinal de cada termo combina com a convenção adotada. Essa conferência de dez segundos elimina a maioria dos distratores numéricos.

Instrumentos reais perturbam o que medem, e a física quantifica esse erro de inserção. Conhecer resistências internas transforma leitura aproximada em medida confiável.

Para consolidar, percorra mentalmente a sequência completa do tema: amperímetro real; voltímetro real; erro de inserção; escalas e fundo de escala; resistência interna do voltímetro por volt; medindo resistência com ohmímetro. Cada elo dessa sequência responde a uma pergunta diferente, o que é, como funciona, onde aparece e o que acontece quando falha, e as questões bem construídas cobram justamente a passagem de um elo para o seguinte. Guarde também a ordem de grandeza esperada, porque o ENEM troca com frequência gramas por quilogramas, centímetros por metros ou graus Celsius por kelvin para testar se você percebe a troca antes de calcular. O ponto decisivo não é decorar a fórmula isolada, mas saber o que cada símbolo mede, em que unidade ele entra e o que acontece com o resultado quando uma grandeza dobra ou cai pela metade.

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM cobra amperímetro e voltímetro menos pela definição decorada e mais pela interpretação de situações: um gráfico, uma tabela de tempos, um experimento, uma situação de trânsito ou um fenômeno cotidiano. A estratégia é identificar qual dos seis conceitos está em jogo, reconstruir a cadeia causal e só então ler as alternativas, eliminando as que invertem causa e efeito ou trocam um conceito pelo vizinho.

Uma pegadinha frequente afirma que o voltímetro real não altera em nada o circuito. Isso está errado: sua resistência finita desvia corrente e reduz a tensão medida.

Uma pegadinha frequente afirma que medir resistência pode ser feito com o circuito ligado. Isso está errado: o ohmímetro exige componente desligado e sem alimentação.

Uma pegadinha frequente afirma que usar a menor escala sempre melhora a medida. Isso está errado: escala pequena demais pode sobrecarregar e danificar o instrumento.

## 5. Exemplo Resolvido Passo a Passo

Um voltímetro de resistência interna dez mil ohms mede a tensão sobre um resistor de dez mil ohms ligado a uma fonte de vinte volts por outro resistor igual. Passo um: sem o voltímetro, a tensão seria dez volts.

Passo dois: o paralelo do resistor com o voltímetro equivale a cinco mil ohms.

Passo três: a leitura cai para cerca de seis vírgula sete volts, erro enorme causado pela inserção.

Síntese para revisão ativa: Amperímetro real soma resistência ao circuito. Voltímetro real desvia corrente. Erro de inserção é corrigível. Escala adequada reduz erro relativo. Ohmímetro só em circuito desligado. Releia essa síntese tentando explicar cada frase em voz alta, com um exemplo próprio; onde a explicação travar, volte ao conceito correspondente, porque é ali que a questão vai explorar a lacuna.

## Pontos-chave

- Amperímetro real soma resistência ao circuito.
- Voltímetro real desvia corrente.
- Erro de inserção é corrigível.
- Escala adequada reduz erro relativo.
- Ohmímetro só em circuito desligado.

## Fontes

- RAMALHO JÚNIOR, Francisco; NICOLAU, Gilberto Ferraro; SOARES, Paulo Antonio de Toledo. Os Fundamentos da Física. São Paulo: Moderna.
- HALLIDAY, David; RESNICK, Robert; WALKER, Jearl. Fundamentos de Física: Eletromagnetismo. Rio de Janeiro: LTC.
- INEP. Matriz de Referência do ENEM: Ciências da Natureza e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
