# 26.3 - Associação de Resistores e Resistores no Dia-a-Dia: Avançado e Pegadinhas do ENEM

## 1. Intuição e Cenário Real

Redes simétricas, resistores entre vértices de um cubo e associações que se repetem infinitamente parecem problemas de olimpíada, mas cedem a duas ideias: pontos de mesmo potencial podem ser fundidos e estruturas que se repetem podem ser nomeadas e resolvidas por equação.

Esta aula organiza o tema em seis ideias centrais: **pontos equipotenciais**, **simetria da rede**, **associação infinita**, **resistor entre nós do mesmo potencial**, **divisão de corrente**, **conferência por limites**. Nesta parte avançada, o objetivo é dominar as fronteiras entre conceitos parecidos, os casos-limite e as armadilhas que o ENEM monta com esse conteúdo. Quem domina essas seis ideias e as relações entre elas resolve a maioria das questões do tema, porque as questões variam o contexto, mas cobram sempre os mesmos mecanismos.

Como roteiro de leitura, guarde a frase central de cada ideia: Nós ligados por fios ideais ou simetria do circuito têm o mesmo potencial. Se a rede é simétrica em relação aos terminais de entrada, correntes em ramos simétricos são iguais. Uma escada de resistores que se repete indefinidamente tem resistência equivalente que satisfaz uma equação: retirar o primeiro estágio deixa a mesma estrutura. Se os dois extremos de um resistor estão no mesmo potencial, a corrente nele é zero e ele não dissipa potência. Entre dois ramos em paralelo, a corrente se divide na razão inversa das resistências. Testar casos extremos valida a equivalente: se um resistor tende a zero ou a infinito, o resultado deve fazer sentido físico. Ao longo da aula, cada frase dessas será desdobrada em mecanismo, exemplo e pegadinha, para que a definição vire ferramenta de resolução e não apenas texto decorado.

## 2. Fundamentos Básicos

O conceito de **pontos equipotenciais** merece atenção especial. Nós ligados por fios ideais ou simetria do circuito têm o mesmo potencial. Fundi-los num único nó redesenha a rede e revela séries e paralelos escondidos. É a técnica central dos circuitos simétricos. Pense nos casos-limite: variação nula, equilíbrio atingido ou incidência perpendicular revelam se a relação faz sentido e eliminam alternativas que só parecem plausíveis. Contraste útil com o conceito vizinho, **simetria da rede**: Se a rede é simétrica em relação aos terminais de entrada, correntes em ramos simétricos são iguais. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

O conceito de **simetria da rede** merece atenção especial. Se a rede é simétrica em relação aos terminais de entrada, correntes em ramos simétricos são iguais. Resistores entre pontos equipotenciais não conduzem corrente e podem ser removidos ou fundidos. A simetria corta o problema pela metade. Note que o sinal não é enfeite: ele codifica sentido de transferência, de deslocamento ou de posição em relação à convenção adotada, e muitos erros nascem de ignorar essa convenção. Contraste útil com o conceito vizinho, **associação infinita**: Uma escada de resistores que se repete indefinidamente tem resistência equivalente que satisfaz uma equação: retirar o primeiro estágio deixa a mesma estrutura. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

O conceito de **associação infinita** merece atenção especial. Uma escada de resistores que se repete indefinidamente tem resistência equivalente que satisfaz uma equação: retirar o primeiro estágio deixa a mesma estrutura. Nomear a equivalente de X e montar a equação resolve o infinito com álgebra simples. Esse é um caso em que o gráfico conta a história mais rápido que a álgebra: inclinação, área, patamares e interceptos têm significados físicos diretos que a questão costuma cobrar. Contraste útil com o conceito vizinho, **resistor entre nós do mesmo potencial**: Se os dois extremos de um resistor estão no mesmo potencial, a corrente nele é zero e ele não dissipa potência. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

## 3. Aprofundamento Técnico e Mecanismos

Em **resistor entre nós do mesmo potencial**, o mecanismo é o seguinte. Se os dois extremos de um resistor estão no mesmo potencial, a corrente nele é zero e ele não dissipa potência. Retirá-lo não muda o circuito. Pontes equilibradas exploram exatamente essa situação. Em prova, sublinhe as unidades e os instantes do enunciado, porque eles indicam exatamente qual grandeza a questão pede e quais conversões são necessárias. Contraste útil com o conceito vizinho, **divisão de corrente**: Entre dois ramos em paralelo, a corrente se divide na razão inversa das resistências. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

Em **divisão de corrente**, o mecanismo é o seguinte. Entre dois ramos em paralelo, a corrente se divide na razão inversa das resistências. O ramo de menor resistência fica com a maior fração da corrente total. A fórmula do divisor de corrente evita passar pela tensão intermediária. Confira sempre o resultado pela unidade final: se a conta deveria dar joules e deu graus, ou deveria dar metros e deu dioptrias, a relação escolhida está errada, por mais bonita que a álgebra pareça. Contraste útil com o conceito vizinho, **conferência por limites**: Testar casos extremos valida a equivalente: se um resistor tende a zero ou a infinito, o resultado deve fazer sentido físico. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

![Diagrama dos conceitos de Associação de Resistores e Resistores no Dia-a-Dia](images/associacao-resistores.webp)

Em **conferência por limites**, o mecanismo é o seguinte. Testar casos extremos valida a equivalente: se um resistor tende a zero ou a infinito, o resultado deve fazer sentido físico. Equivalente fora do intervalo esperado denuncia erro de redução. É o controle de qualidade do resolvedor. Repare na lógica do modelo: primeiro identifique as grandezas envolvidas e o sinal ou a convenção adotada, depois escolha a relação que liga exatamente os dados conhecidos à incógnita, sem carregar informação desnecessária. Contraste útil com o conceito vizinho, **pontos equipotenciais**: Nós ligados por fios ideais ou simetria do circuito têm o mesmo potencial. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

As relações centrais desta aula, já com a convenção de sinais adotada no texto, são:

$$i_1=i_{\text{total}}\dfrac{R_2}{R_1+R_2}$$

Antes de substituir números, confira se todas as grandezas estão em unidades coerentes do Sistema Internacional e se o sinal de cada termo combina com a convenção adotada. Essa conferência de dez segundos elimina a maioria dos distratores numéricos.

Equipotenciais, simetria e autorreferência domam redes que parecem impossíveis. O divisor de corrente e a conferência por limites completam o arsenal avançado das associações.

Para consolidar, percorra mentalmente a sequência completa do tema: pontos equipotenciais; simetria da rede; associação infinita; resistor entre nós do mesmo potencial; divisão de corrente; conferência por limites. Cada elo dessa sequência responde a uma pergunta diferente, o que é, como funciona, onde aparece e o que acontece quando falha, e as questões bem construídas cobram justamente a passagem de um elo para o seguinte. Em prova, sublinhe as unidades e os instantes do enunciado, porque eles indicam exatamente qual grandeza a questão pede e quais conversões são necessárias. Confira sempre o resultado pela unidade final: se a conta deveria dar joules e deu graus, ou deveria dar metros e deu dioptrias, a relação escolhida está errada, por mais bonita que a álgebra pareça.

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM cobra associação de resistores e resistores no dia-a-dia menos pela definição decorada e mais pela interpretação de situações: um gráfico, uma tabela de tempos, um experimento, uma situação de trânsito ou um fenômeno cotidiano. A estratégia é identificar qual dos seis conceitos está em jogo, reconstruir a cadeia causal e só então ler as alternativas, eliminando as que invertem causa e efeito ou trocam um conceito pelo vizinho.

Uma pegadinha frequente afirma que resistor entre pontos de mesmo potencial conduz a maior corrente. Isso está errado: com tensão nula sobre ele, a corrente é zero.

Uma pegadinha frequente afirma que associação infinita tem resistência infinita. Isso está errado: a equivalente converge para um valor finito, obtido por equação.

Uma pegadinha frequente afirma que a corrente se divide igualmente entre ramos em paralelo. Isso está errado: divide-se na razão inversa das resistências.

## 5. Exemplo Resolvido Passo a Passo

Uma escada infinita tem, em cada estágio, um resistor de um ohm em série e um de um ohm em paralelo com o restante. Passo um: chamando a equivalente de X, o restante também vale X.

Passo dois: a equação é X igual a um mais o paralelo de um com X, ou seja, X igual a um mais X sobre um mais X.

Passo três: resolvendo, X ao quadrado menos X menos um igual a zero, e X é a razão áurea, cerca de um vírgula sessenta e dois ohm.

Síntese para revisão ativa: Fundir equipotenciais simplifica a rede. Simetria iguala correntes de ramos gêmeos. Infinita se resolve nomeando X. Resistor sem tensão não conduz. Divisor de corrente usa razão inversa. Releia essa síntese tentando explicar cada frase em voz alta, com um exemplo próprio; onde a explicação travar, volte ao conceito correspondente, porque é ali que a questão vai explorar a lacuna.

## Pontos-chave

- Fundir equipotenciais simplifica a rede.
- Simetria iguala correntes de ramos gêmeos.
- Infinita se resolve nomeando X.
- Resistor sem tensão não conduz.
- Divisor de corrente usa razão inversa.

## Fontes

- RAMALHO JÚNIOR, Francisco; NICOLAU, Gilberto Ferraro; SOARES, Paulo Antonio de Toledo. Os Fundamentos da Física. São Paulo: Moderna.
- HALLIDAY, David; RESNICK, Robert; WALKER, Jearl. Fundamentos de Física: Eletromagnetismo. Rio de Janeiro: LTC.
- INEP. Matriz de Referência do ENEM: Ciências da Natureza e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
