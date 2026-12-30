# 30.3 - Gerador, Receptor e Resistores: Avançado e Pegadinhas do ENEM

## 1. Intuição e Cenário Real

Problemas completos misturam gerador, receptor, resistores em série e em paralelo e pedem corrente, tensão num trecho e potência útil. O método é sempre o mesmo: reduzir resistências, aplicar Pouillet ao laço e depois detalhar cada elemento.

Esta aula organiza o tema em seis ideias centrais: **redução prévia das resistências**, **tensão entre dois pontos**, **potência em cada ramo**, **interpretação física do resultado**, **circuito com chave e configurações**, **estratégia geral de resolução**. Nesta parte avançada, o objetivo é dominar as fronteiras entre conceitos parecidos, os casos-limite e as armadilhas que o ENEM monta com esse conteúdo. Quem domina essas seis ideias e as relações entre elas resolve a maioria das questões do tema, porque as questões variam o contexto, mas cobram sempre os mesmos mecanismos.

Como roteiro de leitura, guarde a frase central de cada ideia: Associações de resistores externos devem ser reduzidas a uma equivalente antes de aplicar Pouillet. Com a corrente principal conhecida, a tensão entre pontos do laço é calculada somando quedas e elevações ao longo do caminho entre eles. Ramos em paralelo têm a mesma tensão e potências proporcionais ao inverso das resistências. Corrente negativa, tensão maior que a FEM ou rendimento acima de cem por cento sinalizam interpretação ou erro. Abrir ou fechar uma chave muda a associação e, portanto, corrente e potências. Desenhe, reduza, aplique Pouillet, detalhe tensões e potências e confira pelo balanço de energia. Ao longo da aula, cada frase dessas será desdobrada em mecanismo, exemplo e pegadinha, para que a definição vire ferramenta de resolução e não apenas texto decorado.

## 2. Fundamentos Básicos

O conceito de **redução prévia das resistências** merece atenção especial. Associações de resistores externos devem ser reduzidas a uma equivalente antes de aplicar Pouillet. Só então o laço vira o modelo simples de FEM, FCEM e resistência total. Pular essa etapa é a maior fonte de erro. Relacione o conceito ao próximo passo do curso: temperatura, calor, trabalho e energia são linguagens conectadas, assim como raio, imagem e distância na óptica. Contraste útil com o conceito vizinho, **tensão entre dois pontos**: Com a corrente principal conhecida, a tensão entre pontos do laço é calculada somando quedas e elevações ao longo do caminho entre eles. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

O conceito de **tensão entre dois pontos** merece atenção especial. Com a corrente principal conhecida, a tensão entre pontos do laço é calculada somando quedas e elevações ao longo do caminho entre eles. Escolher o caminho mais simples evita contas longas. O resultado independe do caminho, conferência útil. Em prova, sublinhe as unidades e os instantes do enunciado, porque eles indicam exatamente qual grandeza a questão pede e quais conversões são necessárias. Contraste útil com o conceito vizinho, **potência em cada ramo**: Ramos em paralelo têm a mesma tensão e potências proporcionais ao inverso das resistências. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

O conceito de **potência em cada ramo** merece atenção especial. Ramos em paralelo têm a mesma tensão e potências proporcionais ao inverso das resistências. Calcular a tensão do trecho primeiro simplifica todas as parcelas. A soma das potências dos ramos é a do trecho. Confira sempre o resultado pela unidade final: se a conta deveria dar joules e deu graus, ou deveria dar metros e deu dioptrias, a relação escolhida está errada, por mais bonita que a álgebra pareça. Contraste útil com o conceito vizinho, **interpretação física do resultado**: Corrente negativa, tensão maior que a FEM ou rendimento acima de cem por cento sinalizam interpretação ou erro. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

## 3. Aprofundamento Técnico e Mecanismos

Em **interpretação física do resultado**, o mecanismo é o seguinte. Corrente negativa, tensão maior que a FEM ou rendimento acima de cem por cento sinalizam interpretação ou erro. Cada número deve contar uma história física plausível. Revisar o sentido dos elementos faz parte da resolução. Note que o sinal não é enfeite: ele codifica sentido de transferência, de deslocamento ou de posição em relação à convenção adotada, e muitos erros nascem de ignorar essa convenção. Contraste útil com o conceito vizinho, **circuito com chave e configurações**: Abrir ou fechar uma chave muda a associação e, portanto, corrente e potências. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

Em **circuito com chave e configurações**, o mecanismo é o seguinte. Abrir ou fechar uma chave muda a associação e, portanto, corrente e potências. Resolver cada configuração separadamente, comparando os resultados, é o padrão dessas questões. A chave em curto pode anular resistores inteiros. Esse é um caso em que o gráfico conta a história mais rápido que a álgebra: inclinação, área, patamares e interceptos têm significados físicos diretos que a questão costuma cobrar. Contraste útil com o conceito vizinho, **estratégia geral de resolução**: Desenhe, reduza, aplique Pouillet, detalhe tensões e potências e confira pelo balanço de energia. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

![Diagrama dos conceitos de Gerador, Receptor e Resistores](images/gerador-receptor-resistores.webp)

Em **estratégia geral de resolução**, o mecanismo é o seguinte. Desenhe, reduza, aplique Pouillet, detalhe tensões e potências e confira pelo balanço de energia. Esse roteiro resolve qualquer circuito de malha única com gerador e receptor. Disciplina de método vale mais que pressa. A leitura correta exige separar grandezas parecidas que medem coisas diferentes; vários distratores trocam esses pares e soam plausíveis para quem leu com pressa. Contraste útil com o conceito vizinho, **redução prévia das resistências**: Associações de resistores externos devem ser reduzidas a uma equivalente antes de aplicar Pouillet. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

As relações centrais desta aula, já com a convenção de sinais adotada no texto, são:

$$i=\dfrac{\sum\varepsilon-\sum\varepsilon'}{\sum R}$$

Antes de substituir números, confira se todas as grandezas estão em unidades coerentes do Sistema Internacional e se o sinal de cada termo combina com a convenção adotada. Essa conferência de dez segundos elimina a maioria dos distratores numéricos.

Reduzir, aplicar Pouillet, detalhar e conferir: o roteiro completo dos circuitos com gerador, receptor e resistores. A interpretação física fecha cada problema.

Para consolidar, percorra mentalmente a sequência completa do tema: redução prévia das resistências; tensão entre dois pontos; potência em cada ramo; interpretação física do resultado; circuito com chave e configurações; estratégia geral de resolução. Cada elo dessa sequência responde a uma pergunta diferente, o que é, como funciona, onde aparece e o que acontece quando falha, e as questões bem construídas cobram justamente a passagem de um elo para o seguinte. Guarde também a ordem de grandeza esperada, porque o ENEM troca com frequência gramas por quilogramas, centímetros por metros ou graus Celsius por kelvin para testar se você percebe a troca antes de calcular. Confira sempre o resultado pela unidade final: se a conta deveria dar joules e deu graus, ou deveria dar metros e deu dioptrias, a relação escolhida está errada, por mais bonita que a álgebra pareça.

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM cobra gerador, receptor e resistores menos pela definição decorada e mais pela interpretação de situações: um gráfico, uma tabela de tempos, um experimento, uma situação de trânsito ou um fenômeno cotidiano. A estratégia é identificar qual dos seis conceitos está em jogo, reconstruir a cadeia causal e só então ler as alternativas, eliminando as que invertem causa e efeito ou trocam um conceito pelo vizinho.

Uma pegadinha frequente afirma que pode-se aplicar Pouillet antes de reduzir associações de resistores. Isso está errado: a redução prévia é necessária para obter a resistência total.

Uma pegadinha frequente afirma que a tensão entre dois pontos depende do caminho escolhido para calcular. Isso está errado: o valor é único; caminhos diferentes devem concordar.

Uma pegadinha frequente afirma que fechar uma chave em curto aumenta a resistência total. Isso está errado: o curto anula trechos e reduz a resistência total.

## 5. Exemplo Resolvido Passo a Passo

Um gerador de FEM trinta volts e r igual a dois ohms alimenta um motor de FCEM dezoito volts e r linha igual a dois ohms, em série com o paralelo de doze e seis ohms. Passo um: o paralelo equivale a quatro ohms.

Passo dois: a corrente é trinta menos dezoito, sobre dois mais dois mais quatro, doze sobre oito, um vírgula cinco ampère.

Passo três: a tensão no trecho em paralelo é seis volts, e o motor converte vinte e sete watts úteis.

Síntese para revisão ativa: Reduza resistências antes de Pouillet. Tensão entre pontos independe do caminho. Confira pelo balanço de potências. Chave muda a configuração do circuito. Interprete sinais e magnitudes. Releia essa síntese tentando explicar cada frase em voz alta, com um exemplo próprio; onde a explicação travar, volte ao conceito correspondente, porque é ali que a questão vai explorar a lacuna.

## Pontos-chave

- Reduza resistências antes de Pouillet.
- Tensão entre pontos independe do caminho.
- Confira pelo balanço de potências.
- Chave muda a configuração do circuito.
- Interprete sinais e magnitudes.

## Fontes

- RAMALHO JÚNIOR, Francisco; NICOLAU, Gilberto Ferraro; SOARES, Paulo Antonio de Toledo. Os Fundamentos da Física. São Paulo: Moderna.
- HALLIDAY, David; RESNICK, Robert; WALKER, Jearl. Fundamentos de Física: Eletromagnetismo. Rio de Janeiro: LTC.
- INEP. Matriz de Referência do ENEM: Ciências da Natureza e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
