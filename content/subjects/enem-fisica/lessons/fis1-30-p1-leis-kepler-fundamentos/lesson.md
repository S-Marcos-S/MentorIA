# 30.1 - Leis de Kepler: Fundamentos

## 1. Intuição e Cenário Real

A Terra não gira em círculo perfeito ao redor do Sol e nem sempre com a mesma rapidez: em janeiro, perto do periélio, ela corre um pouco mais rápido que em julho. Kepler descobriu esse ritmo analisando anos de observações de Tycho Brahe. Três leis simples resumem o movimento de qualquer planeta.

Esta aula organiza o tema em seis ideias centrais: **primeira lei: órbitas elípticas**, **periélio e afélio**, **segunda lei: lei das áreas**, **velocidade ao longo da órbita**, **semieixo maior como raio médio**, **validade geral das leis**. Na parte de fundamentos, o objetivo é construir o vocabulário e o mecanismo básico de cada ideia, sempre ligando o conceito a um exemplo observável. Quem domina essas seis ideias e as relações entre elas resolve a maioria das questões do tema, porque as questões variam o contexto, mas cobram sempre os mesmos mecanismos.

Como roteiro de leitura, guarde a frase central de cada ideia: Cada planeta descreve uma elipse ao redor do Sol, com o Sol ocupando um dos focos da elipse. O periélio é o ponto da órbita mais próximo do Sol e o afélio é o ponto mais afastado dele. O segmento que liga o planeta ao Sol varre áreas iguais em intervalos de tempo iguais. A velocidade do planeta é máxima no periélio e mínima no afélio, variando continuamente entre esses extremos. O semieixo maior da elipse funciona como a distância média do planeta ao Sol para efeito das leis de Kepler. As leis de Kepler valem para qualquer corpo orbitando outro muito mais massivo, como luas ao redor de planetas e satélites ao redor da Terra. Ao longo da aula, cada frase dessas será desdobrada em mecanismo, exemplo e pegadinha, para que a definição vire ferramenta de resolução e não apenas texto decorado.

## 2. Fundamentos Básicos

O conceito de **primeira lei: órbitas elípticas** merece atenção especial. Cada planeta descreve uma elipse ao redor do Sol, com o Sol ocupando um dos focos da elipse. A órbita circular é apenas o caso particular em que os dois focos coincidem no centro. Esse é um caso em que o gráfico conta a história mais rápido que a álgebra: inclinação, área e intercepto têm significados físicos diretos que a questão costuma cobrar. Contraste útil com o conceito vizinho, **periélio e afélio**: O periélio é o ponto da órbita mais próximo do Sol e o afélio é o ponto mais afastado dele. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

O conceito de **periélio e afélio** merece atenção especial. O periélio é o ponto da órbita mais próximo do Sol e o afélio é o ponto mais afastado dele. A soma das distâncias nesses dois pontos é o dobro do semieixo maior da elipse. A leitura correta exige separar distância percorrida de deslocamento e velocidade média de média das velocidades; vários distratores trocam esses pares e soam plausíveis para quem leu com pressa. Contraste útil com o conceito vizinho, **segunda lei: lei das áreas**: O segmento que liga o planeta ao Sol varre áreas iguais em intervalos de tempo iguais. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

O conceito de **segunda lei: lei das áreas** merece atenção especial. O segmento que liga o planeta ao Sol varre áreas iguais em intervalos de tempo iguais. Perto do Sol, o planeta percorre um arco maior no mesmo tempo, ou seja, move-se mais rápido. Relacione o conceito ao próximo passo do curso: forças, trabalho, energia e quantidade de movimento são linguagens diferentes para a mesma interação. Contraste útil com o conceito vizinho, **velocidade ao longo da órbita**: A velocidade do planeta é máxima no periélio e mínima no afélio, variando continuamente entre esses extremos. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

## 3. Aprofundamento Técnico e Mecanismos

Em **velocidade ao longo da órbita**, o mecanismo é o seguinte. A velocidade do planeta é máxima no periélio e mínima no afélio, variando continuamente entre esses extremos. A relação entre velocidade e distância nesses pontos conserva o momento angular. A comparação com o conceito vizinho é o que fixa o aprendizado: os dois aparecem juntos nas alternativas justamente porque compartilham parte do vocabulário e diferem no significado físico. Contraste útil com o conceito vizinho, **semieixo maior como raio médio**: O semieixo maior da elipse funciona como a distância média do planeta ao Sol para efeito das leis de Kepler. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

Em **semieixo maior como raio médio**, o mecanismo é o seguinte. O semieixo maior da elipse funciona como a distância média do planeta ao Sol para efeito das leis de Kepler. É ele, e não uma distância instantânea, que entra na terceira lei dos períodos. Pense nos casos-limite: tempo zero, velocidade zero ou ângulo de noventa graus revelam se a equação faz sentido e eliminam alternativas que só parecem plausíveis. Contraste útil com o conceito vizinho, **validade geral das leis**: As leis de Kepler valem para qualquer corpo orbitando outro muito mais massivo, como luas ao redor de planetas e satélites ao redor da Terra. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

![Diagrama dos conceitos de Leis de Kepler](images/leis-kepler.webp)

Em **validade geral das leis**, o mecanismo é o seguinte. As leis de Kepler valem para qualquer corpo orbitando outro muito mais massivo, como luas ao redor de planetas e satélites ao redor da Terra. Elas descrevem o movimento, mas não explicam a causa, que é a gravitação de Newton. Note que sinal não é enfeite: ele codifica sentido em relação à trajetória orientada, e metade dos erros em dinâmica nasce de ignorar essa convenção. Contraste útil com o conceito vizinho, **primeira lei: órbitas elípticas**: Cada planeta descreve uma elipse ao redor do Sol, com o Sol ocupando um dos focos da elipse. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

As relações centrais desta aula, já com a convenção de sinais adotada no texto, são:

$$r_{p} + r_{a} = 2a$$

$$\dfrac{\Delta A}{\Delta t} = \text{constante}$$

$$v_{p}\,r_{p} = v_{a}\,r_{a}$$

Antes de substituir números, confira se todas as grandezas estão em unidades coerentes do Sistema Internacional e se o sinal de cada termo combina com a orientação escolhida para a trajetória. Essa conferência de dez segundos elimina a maioria dos distratores numéricos.

Elipse, áreas iguais e velocidade variável são um pacote: a forma da órbita obriga o ritmo a mudar. O semieixo maior resume o tamanho da órbita para a lei dos períodos.

Para consolidar, percorra mentalmente a sequência completa do tema: primeira lei: órbitas elípticas; periélio e afélio; segunda lei: lei das áreas; velocidade ao longo da órbita; semieixo maior como raio médio; validade geral das leis. Cada elo dessa sequência responde a uma pergunta diferente, o que é, como funciona, onde aparece e o que acontece quando falha, e as questões bem construídas cobram justamente a passagem de um elo para o seguinte. Repare na lógica do modelo: primeiro defina o referencial e o sinal adotado, depois escolha a equação que liga exatamente as grandezas conhecidas e a incógnita, sem carregar dados desnecessários. Relacione o conceito ao próximo passo do curso: forças, trabalho, energia e quantidade de movimento são linguagens diferentes para a mesma interação.

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM cobra leis de kepler menos pela definição decorada e mais pela interpretação de situações: um gráfico, uma tabela de tempos, um experimento, uma situação de trânsito ou um fenômeno cotidiano. A estratégia é identificar qual dos seis conceitos está em jogo, reconstruir a cadeia causal e só então ler as alternativas, eliminando as que invertem causa e efeito ou trocam um conceito pelo vizinho.

Uma pegadinha frequente afirma que o Sol fica no centro da órbita elíptica do planeta. Isso está errado: o Sol ocupa um dos focos da elipse, deslocado do centro.

Uma pegadinha frequente afirma que o planeta move-se mais rápido no afélio, longe do Sol. Isso está errado: pela lei das áreas, ele é mais rápido no periélio, perto do Sol.

Uma pegadinha frequente afirma que as leis de Kepler só valem para planetas ao redor do Sol. Isso está errado: valem para luas, satélites e qualquer órbita em torno de um corpo central dominante.

## 5. Exemplo Resolvido Passo a Passo

Um planeta tem periélio de uma unidade astronômica e afélio de três unidades astronômicas. Passo um: o semieixo maior é a média das duas distâncias, duas unidades astronômicas.

Passo dois: pela lei das áreas, o produto velocidade vezes distância é o mesmo nos dois extremos. Passo três: como a distância no afélio é o triplo da do periélio, a velocidade no afélio é um terço da velocidade no periélio.

Passo quatro: o planeta passa bem mais tempo na região afastada e lenta da órbita do que na região próxima e rápida.

Síntese para revisão ativa: Órbitas são elipses com o Sol num foco. Áreas iguais são varridas em tempos iguais. Velocidade máxima no periélio e mínima no afélio. Semieixo maior é a distância média da órbita. As leis valem para qualquer sistema orbital. Releia essa síntese tentando explicar cada frase em voz alta, com um exemplo próprio; onde a explicação travar, volte ao conceito correspondente, porque é ali que a questão vai explorar a lacuna.

## Pontos-chave

- Órbitas são elipses com o Sol num foco.
- Áreas iguais são varridas em tempos iguais.
- Velocidade máxima no periélio e mínima no afélio.
- Semieixo maior é a distância média da órbita.
- As leis valem para qualquer sistema orbital.

## Fontes

- RAMALHO JÚNIOR, Francisco; NICOLAU, Gilberto Ferraro; SOARES, Paulo Antonio de Toledo. Os Fundamentos da Física. São Paulo: Moderna.
- HALLIDAY, David; RESNICK, Robert; WALKER, Jearl. Fundamentos de Física: Mecânica. Rio de Janeiro: LTC.
- INEP. Matriz de Referência do ENEM: Ciências da Natureza e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
