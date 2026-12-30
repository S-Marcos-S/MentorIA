# 28.3 - Circuito Simples: Gerador/Resistor: Avançado e Pegadinhas do ENEM

## 1. Intuição e Cenário Real

Duas pilhas em série numa lanterna, baterias em paralelo num nobreak e fontes ligadas em oposição num circuito de laboratório pedem a mesma análise: somar forças eletromotrizes com sinal, somar resistências e aplicar Pouillet ao laço resultante.

Esta aula organiza o tema em seis ideias centrais: **geradores em série concordante**, **geradores em oposição**, **geradores em paralelo**, **análise completa do laço**, **bateria de carro e alternador**, **limites da associação**. Nesta parte avançada, o objetivo é dominar as fronteiras entre conceitos parecidos, os casos-limite e as armadilhas que o ENEM monta com esse conteúdo. Quem domina essas seis ideias e as relações entre elas resolve a maioria das questões do tema, porque as questões variam o contexto, mas cobram sempre os mesmos mecanismos.

Como roteiro de leitura, guarde a frase central de cada ideia: Ligados positivo com negativo, as forças eletromotrizes se somam e as resistências internas também. Ligados positivo com positivo no mesmo laço, as FEM se subtraem e vence a maior, impondo o sentido da corrente. Geradores iguais em paralelo mantêm a FEM e a resistência interna equivalente cai à metade. Some as FEM com sinal conforme o sentido percorrido, some todas as resistências e divida: é Pouillet generalizado. Com o motor ligado, o alternador, de FEM maior, alimenta o carro e carrega a bateria, forçando corrente contrária nela. Somar pilhas em série aumenta tensão, mas também a resistência interna total. Ao longo da aula, cada frase dessas será desdobrada em mecanismo, exemplo e pegadinha, para que a definição vire ferramenta de resolução e não apenas texto decorado.

## 2. Fundamentos Básicos

O conceito de **geradores em série concordante** merece atenção especial. Ligados positivo com negativo, as forças eletromotrizes se somam e as resistências internas também. A tensão total aumenta, ideal para aparelhos que pedem mais volts. É a ligação típica de lanternas e controles. Esse é um caso em que o gráfico conta a história mais rápido que a álgebra: inclinação, área, patamares e interceptos têm significados físicos diretos que a questão costuma cobrar. Contraste útil com o conceito vizinho, **geradores em oposição**: Ligados positivo com positivo no mesmo laço, as FEM se subtraem e vence a maior, impondo o sentido da corrente. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

O conceito de **geradores em oposição** merece atenção especial. Ligados positivo com positivo no mesmo laço, as FEM se subtraem e vence a maior, impondo o sentido da corrente. O gerador menor pode ser forçado a receber corrente, como num carregamento. O sinal na equação de Pouillet decide tudo. A leitura correta exige separar grandezas parecidas que medem coisas diferentes; vários distratores trocam esses pares e soam plausíveis para quem leu com pressa. Contraste útil com o conceito vizinho, **geradores em paralelo**: Geradores iguais em paralelo mantêm a FEM e a resistência interna equivalente cai à metade. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

O conceito de **geradores em paralelo** merece atenção especial. Geradores iguais em paralelo mantêm a FEM e a resistência interna equivalente cai à metade. A corrente disponível dobra e a autonomia aumenta. Geradores diferentes em paralelo geram correntes circulantes indesejadas. Relacione o conceito ao próximo passo do curso: temperatura, calor, trabalho e energia são linguagens conectadas, assim como raio, imagem e distância na óptica. Contraste útil com o conceito vizinho, **análise completa do laço**: Some as FEM com sinal conforme o sentido percorrido, some todas as resistências e divida: é Pouillet generalizado. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

## 3. Aprofundamento Técnico e Mecanismos

Em **análise completa do laço**, o mecanismo é o seguinte. Some as FEM com sinal conforme o sentido percorrido, some todas as resistências e divida: é Pouillet generalizado. Depois calcule tensões e potências elemento a elemento. O método resolve qualquer laço único. Guarde também a ordem de grandeza esperada, porque o ENEM troca com frequência gramas por quilogramas, centímetros por metros ou graus Celsius por kelvin para testar se você percebe a troca antes de calcular. Contraste útil com o conceito vizinho, **bateria de carro e alternador**: Com o motor ligado, o alternador, de FEM maior, alimenta o carro e carrega a bateria, forçando corrente contrária nela. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

Em **bateria de carro e alternador**, o mecanismo é o seguinte. Com o motor ligado, o alternador, de FEM maior, alimenta o carro e carrega a bateria, forçando corrente contrária nela. Desligado o motor, a bateria assume sozinha. É gerador em oposição trabalhando a favor do sistema. Quando o enunciado trouxer um contexto novo, procure primeiro o fenômeno conhecido por trás dele; o cenário muda, mas o mecanismo físico cobrado continua o mesmo. Contraste útil com o conceito vizinho, **limites da associação**: Somar pilhas em série aumenta tensão, mas também a resistência interna total. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

![Diagrama dos conceitos de Circuito Simples: Gerador/Resistor](images/circuito-simples-gerador-resistor.webp)

Em **limites da associação**, o mecanismo é o seguinte. Somar pilhas em série aumenta tensão, mas também a resistência interna total. Em paralelo, correntes desiguais podem sobrecarregar uma das fontes. Associar exige geradores compatíveis e atenção aos limites de corrente. A comparação com o conceito vizinho é o que fixa o aprendizado: os dois aparecem juntos nas alternativas justamente porque compartilham parte do vocabulário e diferem no significado físico. Contraste útil com o conceito vizinho, **geradores em série concordante**: Ligados positivo com negativo, as forças eletromotrizes se somam e as resistências internas também. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

As relações centrais desta aula, já com a convenção de sinais adotada no texto, são:

$$i=\dfrac{\sum \varepsilon}{\sum R}$$

Antes de substituir números, confira se todas as grandezas estão em unidades coerentes do Sistema Internacional e se o sinal de cada termo combina com a convenção adotada. Essa conferência de dez segundos elimina a maioria dos distratores numéricos.

Somar FEM com sinal e resistências totais generaliza Pouillet para qualquer laço com vários geradores. Série, paralelo e oposição são apenas casos dessa regra única.

Para consolidar, percorra mentalmente a sequência completa do tema: geradores em série concordante; geradores em oposição; geradores em paralelo; análise completa do laço; bateria de carro e alternador; limites da associação. Cada elo dessa sequência responde a uma pergunta diferente, o que é, como funciona, onde aparece e o que acontece quando falha, e as questões bem construídas cobram justamente a passagem de um elo para o seguinte. Repare na lógica do modelo: primeiro identifique as grandezas envolvidas e o sinal ou a convenção adotada, depois escolha a relação que liga exatamente os dados conhecidos à incógnita, sem carregar informação desnecessária. Pense nos casos-limite: variação nula, equilíbrio atingido ou incidência perpendicular revelam se a relação faz sentido e eliminam alternativas que só parecem plausíveis.

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM cobra circuito simples: gerador/resistor menos pela definição decorada e mais pela interpretação de situações: um gráfico, uma tabela de tempos, um experimento, uma situação de trânsito ou um fenômeno cotidiano. A estratégia é identificar qual dos seis conceitos está em jogo, reconstruir a cadeia causal e só então ler as alternativas, eliminando as que invertem causa e efeito ou trocam um conceito pelo vizinho.

Uma pegadinha frequente afirma que pilhas em paralelo somam a tensão como em série. Isso está errado: em paralelo a tensão se mantém e a autonomia aumenta.

Uma pegadinha frequente afirma que dois geradores em oposição sempre anulam a corrente. Isso está errado: só se as FEM forem iguais; vence a maior.

Uma pegadinha frequente afirma que associar pilhas em série não altera a resistência interna total. Isso está errado: as resistências internas também se somam.

## 5. Exemplo Resolvido Passo a Passo

Duas pilhas de um vírgula cinco volt e resistência interna zero vírgula dois ohm cada, em série, alimentam um resistor de dois vírgula seis ohms. Passo um: a FEM total é três volts e a resistência total é três ohms.

Passo dois: a corrente é três sobre três, um ampère.

Passo três: a tensão no resistor é dois vírgula seis volts, e cada pilha perde zero vírgula dois volt internamente.

Síntese para revisão ativa: Série concordante soma FEM e r. Oposição subtrai FEM; vence a maior. Paralelo mantém tensão e divide corrente. Pouillet generalizado resolve o laço. Alternador carrega a bateria em oposição. Releia essa síntese tentando explicar cada frase em voz alta, com um exemplo próprio; onde a explicação travar, volte ao conceito correspondente, porque é ali que a questão vai explorar a lacuna.

## Pontos-chave

- Série concordante soma FEM e r.
- Oposição subtrai FEM; vence a maior.
- Paralelo mantém tensão e divide corrente.
- Pouillet generalizado resolve o laço.
- Alternador carrega a bateria em oposição.

## Fontes

- RAMALHO JÚNIOR, Francisco; NICOLAU, Gilberto Ferraro; SOARES, Paulo Antonio de Toledo. Os Fundamentos da Física. São Paulo: Moderna.
- HALLIDAY, David; RESNICK, Robert; WALKER, Jearl. Fundamentos de Física: Eletromagnetismo. Rio de Janeiro: LTC.
- INEP. Matriz de Referência do ENEM: Ciências da Natureza e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
