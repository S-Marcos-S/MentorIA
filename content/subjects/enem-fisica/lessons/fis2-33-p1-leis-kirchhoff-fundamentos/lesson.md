# 33.1 - Leis de Kirchhoff: Fundamentos

## 1. Intuição e Cenário Real

Circuitos com vários ramos e fontes escapam da redução simples e pedem as leis de Kirchhoff, que são conservação de carga e de energia aplicadas a nós e malhas. Com elas, qualquer circuito de corrente contínua pode ser resolvido.

Esta aula organiza o tema em seis ideias centrais: **nó, ramo e malha**, **lei dos nós**, **lei das malhas**, **convenções de sinal**, **correntes de ramo como incógnitas**, **quando usar Kirchhoff**. Na parte de fundamentos, o objetivo é construir o vocabulário e o mecanismo básico de cada ideia, sempre ligando o conceito a um exemplo observável. Quem domina essas seis ideias e as relações entre elas resolve a maioria das questões do tema, porque as questões variam o contexto, mas cobram sempre os mesmos mecanismos.

Como roteiro de leitura, guarde a frase central de cada ideia: Nó é o ponto onde três ou mais condutores se encontram; ramo é o trecho entre dois nós; malha é qualquer caminho fechado do circuito. A soma das correntes que chegam a um nó é igual à soma das que saem, pois carga não se acumula no nó. Percorrendo uma malha fechada, a soma algébrica das tensões é zero: elevações igualam quedas. Adota-se um sentido de percurso e somam-se tensões positivas ao passar do menor para o maior potencial em fontes, e quedas negativas em resistores no sentido da corrente. Cada ramo tem sua corrente desconhecida, e as leis fornecem equações em número suficiente. Circuitos com mais de uma fonte, pontes desequilibradas e redes com vários ramos pedem Kirchhoff. Ao longo da aula, cada frase dessas será desdobrada em mecanismo, exemplo e pegadinha, para que a definição vire ferramenta de resolução e não apenas texto decorado.

## 2. Fundamentos Básicos

O conceito de **nó, ramo e malha** merece atenção especial. Nó é o ponto onde três ou mais condutores se encontram; ramo é o trecho entre dois nós; malha é qualquer caminho fechado do circuito. Nomear esses elementos organiza a análise. Circuitos complexos são redes de nós e malhas. Em prova, sublinhe as unidades e os instantes do enunciado, porque eles indicam exatamente qual grandeza a questão pede e quais conversões são necessárias. Contraste útil com o conceito vizinho, **lei dos nós**: A soma das correntes que chegam a um nó é igual à soma das que saem, pois carga não se acumula no nó. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

O conceito de **lei dos nós** merece atenção especial. A soma das correntes que chegam a um nó é igual à soma das que saem, pois carga não se acumula no nó. É a conservação da carga elétrica. Com sinais, a soma algébrica das correntes do nó é zero. Confira sempre o resultado pela unidade final: se a conta deveria dar joules e deu graus, ou deveria dar metros e deu dioptrias, a relação escolhida está errada, por mais bonita que a álgebra pareça. Contraste útil com o conceito vizinho, **lei das malhas**: Percorrendo uma malha fechada, a soma algébrica das tensões é zero: elevações igualam quedas. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

O conceito de **lei das malhas** merece atenção especial. Percorrendo uma malha fechada, a soma algébrica das tensões é zero: elevações igualam quedas. É a conservação da energia por unidade de carga. O sinal de cada tensão depende do sentido do percurso. Repare na lógica do modelo: primeiro identifique as grandezas envolvidas e o sinal ou a convenção adotada, depois escolha a relação que liga exatamente os dados conhecidos à incógnita, sem carregar informação desnecessária. Contraste útil com o conceito vizinho, **convenções de sinal**: Adota-se um sentido de percurso e somam-se tensões positivas ao passar do menor para o maior potencial em fontes, e quedas negativas em resistores no sentido da corrente. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

## 3. Aprofundamento Técnico e Mecanismos

Em **convenções de sinal**, o mecanismo é o seguinte. Adota-se um sentido de percurso e somam-se tensões positivas ao passar do menor para o maior potencial em fontes, e quedas negativas em resistores no sentido da corrente. Consistência de sinais é metade da resolução. Corrente negativa indica sentido real contrário. Em prova, sublinhe as unidades e os instantes do enunciado, porque eles indicam exatamente qual grandeza a questão pede e quais conversões são necessárias. Contraste útil com o conceito vizinho, **correntes de ramo como incógnitas**: Cada ramo tem sua corrente desconhecida, e as leis fornecem equações em número suficiente. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

Em **correntes de ramo como incógnitas**, o mecanismo é o seguinte. Cada ramo tem sua corrente desconhecida, e as leis fornecem equações em número suficiente. Lei dos nós reduz as incógnitas e lei das malhas completa o sistema. Resolver o sistema linear entrega todas as correntes. Confira sempre o resultado pela unidade final: se a conta deveria dar joules e deu graus, ou deveria dar metros e deu dioptrias, a relação escolhida está errada, por mais bonita que a álgebra pareça. Contraste útil com o conceito vizinho, **quando usar Kirchhoff**: Circuitos com mais de uma fonte, pontes desequilibradas e redes com vários ramos pedem Kirchhoff. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

![Diagrama dos conceitos de Leis de Kirchhoff](images/leis-kirchhoff.webp)

Em **quando usar Kirchhoff**, o mecanismo é o seguinte. Circuitos com mais de uma fonte, pontes desequilibradas e redes com vários ramos pedem Kirchhoff. Circuitos redutíveis por série e paralelo dispensam o método completo. Escolher a ferramenta certa economiza tempo de prova. Repare na lógica do modelo: primeiro identifique as grandezas envolvidas e o sinal ou a convenção adotada, depois escolha a relação que liga exatamente os dados conhecidos à incógnita, sem carregar informação desnecessária. Contraste útil com o conceito vizinho, **nó, ramo e malha**: Nó é o ponto onde três ou mais condutores se encontram; ramo é o trecho entre dois nós; malha é qualquer caminho fechado do circuito. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

As relações centrais desta aula, já com a convenção de sinais adotada no texto, são:

$$\sum i_{\text{nó}}=0$$

$$\sum U_{\text{malha}}=0$$

Antes de substituir números, confira se todas as grandezas estão em unidades coerentes do Sistema Internacional e se o sinal de cada termo combina com a convenção adotada. Essa conferência de dez segundos elimina a maioria dos distratores numéricos.

Conservação de carga nos nós e de energia nas malhas: as leis de Kirchhoff resolvem qualquer rede de corrente contínua. Convenções de sinal consistentes são a chave do método.

Para consolidar, percorra mentalmente a sequência completa do tema: nó, ramo e malha; lei dos nós; lei das malhas; convenções de sinal; correntes de ramo como incógnitas; quando usar kirchhoff. Cada elo dessa sequência responde a uma pergunta diferente, o que é, como funciona, onde aparece e o que acontece quando falha, e as questões bem construídas cobram justamente a passagem de um elo para o seguinte. Quando o enunciado trouxer um contexto novo, procure primeiro o fenômeno conhecido por trás dele; o cenário muda, mas o mecanismo físico cobrado continua o mesmo. Note que o sinal não é enfeite: ele codifica sentido de transferência, de deslocamento ou de posição em relação à convenção adotada, e muitos erros nascem de ignorar essa convenção.

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM cobra leis de kirchhoff menos pela definição decorada e mais pela interpretação de situações: um gráfico, uma tabela de tempos, um experimento, uma situação de trânsito ou um fenômeno cotidiano. A estratégia é identificar qual dos seis conceitos está em jogo, reconstruir a cadeia causal e só então ler as alternativas, eliminando as que invertem causa e efeito ou trocam um conceito pelo vizinho.

Uma pegadinha frequente afirma que carga elétrica pode se acumular num nó do circuito. Isso está errado: em regime permanente, o que entra no nó sai do nó.

Uma pegadinha frequente afirma que a lei das malhas é conservação da carga. Isso está errado: é conservação da energia por unidade de carga.

Uma pegadinha frequente afirma que corrente calculada negativa significa erro de conta. Isso está errado: indica apenas sentido contrário ao adotado.

## 5. Exemplo Resolvido Passo a Passo

Num nó chegam correntes de três e dois ampères por dois ramos. Passo um: pela lei dos nós, a corrente que sai pelo terceiro ramo é a soma.

Passo dois: três mais dois dá cinco ampères saindo do nó.

Passo três: nenhuma carga se acumulou, como manda a conservação.

Síntese para revisão ativa: Nó, ramo e malha organizam a rede. Lei dos nós: conservação da carga. Lei das malhas: conservação da energia. Sinais consistentes são essenciais. Corrente negativa inverte o sentido adotado. Releia essa síntese tentando explicar cada frase em voz alta, com um exemplo próprio; onde a explicação travar, volte ao conceito correspondente, porque é ali que a questão vai explorar a lacuna.

## Pontos-chave

- Nó, ramo e malha organizam a rede.
- Lei dos nós: conservação da carga.
- Lei das malhas: conservação da energia.
- Sinais consistentes são essenciais.
- Corrente negativa inverte o sentido adotado.

## Fontes

- RAMALHO JÚNIOR, Francisco; NICOLAU, Gilberto Ferraro; SOARES, Paulo Antonio de Toledo. Os Fundamentos da Física. São Paulo: Moderna.
- HALLIDAY, David; RESNICK, Robert; WALKER, Jearl. Fundamentos de Física: Eletromagnetismo. Rio de Janeiro: LTC.
- INEP. Matriz de Referência do ENEM: Ciências da Natureza e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
