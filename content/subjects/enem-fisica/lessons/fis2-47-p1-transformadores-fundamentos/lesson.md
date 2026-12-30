# 47.1 - Transformadores: Fundamentos

## 1. Intuição e Cenário Real

O transformador do poste reduz a tensão da rede para a da sua casa sem nenhuma peça móvel, usando apenas indução mútua. A razão entre espiras decide se a tensão sobe ou desce.

Esta aula organiza o tema em seis ideias centrais: **estrutura do transformador**, **princípio de funcionamento**, **relação de espiras e tensões**, **transformador elevador e abaixador**, **isolamento elétrico**, **por que não funciona com contínua**. Na parte de fundamentos, o objetivo é construir o vocabulário e o mecanismo básico de cada ideia, sempre ligando o conceito a um exemplo observável. Quem domina essas seis ideias e as relações entre elas resolve a maioria das questões do tema, porque as questões variam o contexto, mas cobram sempre os mesmos mecanismos.

Como roteiro de leitura, guarde a frase central de cada ideia: Um transformador tem duas bobinas, primário e secundário, enroladas num núcleo comum de ferro laminado, sem ligação elétrica entre elas. Corrente alternada no primário cria fluxo magnético variável no núcleo, que induz tensão alternada no secundário pela lei de Faraday. A razão entre as tensões do secundário e do primário é igual à razão entre os números de espiras. Elevador tem mais espiras no secundário e aumenta a tensão, usado na saída das usinas para transmissão. Primário e secundário não têm contato elétrico, o que isola os circuitos e aumenta a segurança em muitos equipamentos. Ligado a uma fonte contínua estacionária, o fluxo fica constante após o instante inicial e a indução cessa, além de a corrente no primário poder ficar excessiva e queimar a bobina. Ao longo da aula, cada frase dessas será desdobrada em mecanismo, exemplo e pegadinha, para que a definição vire ferramenta de resolução e não apenas texto decorado.

## 2. Fundamentos Básicos

O conceito de **estrutura do transformador** merece atenção especial. Um transformador tem duas bobinas, primário e secundário, enroladas num núcleo comum de ferro laminado, sem ligação elétrica entre elas. A energia atravessa pelo campo magnético do núcleo. O núcleo concentra e guia o fluxo entre as bobinas. Repare na lógica do modelo: primeiro identifique as grandezas envolvidas e o sinal ou a convenção adotada, depois escolha a relação que liga exatamente os dados conhecidos à incógnita, sem carregar informação desnecessária. Contraste útil com o conceito vizinho, **princípio de funcionamento**: Corrente alternada no primário cria fluxo magnético variável no núcleo, que induz tensão alternada no secundário pela lei de Faraday. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

O conceito de **princípio de funcionamento** merece atenção especial. Corrente alternada no primário cria fluxo magnético variável no núcleo, que induz tensão alternada no secundário pela lei de Faraday. Sem variação de fluxo, não há indução. Por isso transformador só funciona com corrente alternada. O ponto decisivo não é decorar a fórmula isolada, mas saber o que cada símbolo mede, em que unidade ele entra e o que acontece com o resultado quando uma grandeza dobra ou cai pela metade. Contraste útil com o conceito vizinho, **relação de espiras e tensões**: A razão entre as tensões do secundário e do primário é igual à razão entre os números de espiras. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

O conceito de **relação de espiras e tensões** merece atenção especial. A razão entre as tensões do secundário e do primário é igual à razão entre os números de espiras. Mais espiras no secundário elevam a tensão; menos espiras reduzem. A frequência da tensão não muda no transformador. Guarde também a ordem de grandeza esperada, porque o ENEM troca com frequência gramas por quilogramas, centímetros por metros ou graus Celsius por kelvin para testar se você percebe a troca antes de calcular. Contraste útil com o conceito vizinho, **transformador elevador e abaixador**: Elevador tem mais espiras no secundário e aumenta a tensão, usado na saída das usinas para transmissão. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

## 3. Aprofundamento Técnico e Mecanismos

Em **transformador elevador e abaixador**, o mecanismo é o seguinte. Elevador tem mais espiras no secundário e aumenta a tensão, usado na saída das usinas para transmissão. Abaixador tem menos espiras e reduz a tensão, usado na distribuição até as casas. O mesmo aparelho pode funcionar nos dois sentidos. Guarde também a ordem de grandeza esperada, porque o ENEM troca com frequência gramas por quilogramas, centímetros por metros ou graus Celsius por kelvin para testar se você percebe a troca antes de calcular. Contraste útil com o conceito vizinho, **isolamento elétrico**: Primário e secundário não têm contato elétrico, o que isola os circuitos e aumenta a segurança em muitos equipamentos. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

Em **isolamento elétrico**, o mecanismo é o seguinte. Primário e secundário não têm contato elétrico, o que isola os circuitos e aumenta a segurança em muitos equipamentos. A energia passa só pelo campo magnético. Fontes de aparelhos usam esse isolamento. Quando o enunciado trouxer um contexto novo, procure primeiro o fenômeno conhecido por trás dele; o cenário muda, mas o mecanismo físico cobrado continua o mesmo. Contraste útil com o conceito vizinho, **por que não funciona com contínua**: Ligado a uma fonte contínua estacionária, o fluxo fica constante após o instante inicial e a indução cessa, além de a corrente no primário poder ficar excessiva e queimar a bobina. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

![Diagrama dos conceitos de Transformadores](images/transformadores.webp)

Em **por que não funciona com contínua**, o mecanismo é o seguinte. Ligado a uma fonte contínua estacionária, o fluxo fica constante após o instante inicial e a indução cessa, além de a corrente no primário poder ficar excessiva e queimar a bobina. Transformador exige fluxo variável. Pulsos de contínua só induzem nos instantes de ligar e desligar. A comparação com o conceito vizinho é o que fixa o aprendizado: os dois aparecem juntos nas alternativas justamente porque compartilham parte do vocabulário e diferem no significado físico. Contraste útil com o conceito vizinho, **estrutura do transformador**: Um transformador tem duas bobinas, primário e secundário, enroladas num núcleo comum de ferro laminado, sem ligação elétrica entre elas. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

As relações centrais desta aula, já com a convenção de sinais adotada no texto, são:

$$\dfrac{U_s}{U_p}=\dfrac{N_s}{N_p}$$

$$\text{frequência não muda}$$

$$\varepsilon_s=N_s\,\dfrac{|\Delta\Phi|}{\Delta t}$$

Antes de substituir números, confira se todas as grandezas estão em unidades coerentes do Sistema Internacional e se o sinal de cada termo combina com a convenção adotada. Essa conferência de dez segundos elimina a maioria dos distratores numéricos.

Fluxo variável no núcleo transfere energia do primário ao secundário, e a razão de espiras fixa a razão entre as tensões.

Para consolidar, percorra mentalmente a sequência completa do tema: estrutura do transformador; princípio de funcionamento; relação de espiras e tensões; transformador elevador e abaixador; isolamento elétrico; por que não funciona com contínua. Cada elo dessa sequência responde a uma pergunta diferente, o que é, como funciona, onde aparece e o que acontece quando falha, e as questões bem construídas cobram justamente a passagem de um elo para o seguinte. Pense nos casos-limite: variação nula, equilíbrio atingido ou incidência perpendicular revelam se a relação faz sentido e eliminam alternativas que só parecem plausíveis. Repare na lógica do modelo: primeiro identifique as grandezas envolvidas e o sinal ou a convenção adotada, depois escolha a relação que liga exatamente os dados conhecidos à incógnita, sem carregar informação desnecessária.

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM cobra transformadores menos pela definição decorada e mais pela interpretação de situações: um gráfico, uma tabela de tempos, um experimento, uma situação de trânsito ou um fenômeno cotidiano. A estratégia é identificar qual dos seis conceitos está em jogo, reconstruir a cadeia causal e só então ler as alternativas, eliminando as que invertem causa e efeito ou trocam um conceito pelo vizinho.

Uma pegadinha frequente afirma que transformador funciona com corrente contínua estacionária. Isso está errado: sem variação de fluxo não há indução no secundário.

Uma pegadinha frequente afirma que o transformador muda a frequência da tensão. Isso está errado: a frequência do secundário é a mesma do primário.

Uma pegadinha frequente afirma que primário e secundário são ligados por fios dentro do transformador. Isso está errado: não há ligação elétrica; a energia passa pelo campo magnético.

## 5. Exemplo Resolvido Passo a Passo

Um transformador tem mil espiras no primário e cem no secundário, ligado a duzentos e vinte volts alternados. Passo um: a razão de espiras é cem dividido por mil, igual a um décimo.

Passo dois: a tensão no secundário é duzentos e vinte vezes um décimo, ou seja, vinte e dois volts.

Passo três: é um transformador abaixador, como os usados para alimentar circuitos de baixa tensão.

Síntese para revisão ativa: Duas bobinas num núcleo comum, sem contato elétrico. Só funciona com corrente alternada, que varia o fluxo. Razão de tensões igual à razão de espiras. Mais espiras no secundário elevam a tensão. Frequência permanece a mesma. Releia essa síntese tentando explicar cada frase em voz alta, com um exemplo próprio; onde a explicação travar, volte ao conceito correspondente, porque é ali que a questão vai explorar a lacuna.

## Pontos-chave

- Duas bobinas num núcleo comum, sem contato elétrico.
- Só funciona com corrente alternada, que varia o fluxo.
- Razão de tensões igual à razão de espiras.
- Mais espiras no secundário elevam a tensão.
- Frequência permanece a mesma.

## Fontes

- RAMALHO JÚNIOR, Francisco; NICOLAU, Gilberto Ferraro; SOARES, Paulo Antonio de Toledo. Os Fundamentos da Física. São Paulo: Moderna.
- HALLIDAY, David; RESNICK, Robert; WALKER, Jearl. Fundamentos de Física: Eletromagnetismo. Rio de Janeiro: LTC.
- INEP. Matriz de Referência do ENEM: Ciências da Natureza e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
