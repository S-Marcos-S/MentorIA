# 33.2 - Leis de Kirchhoff: Aprofundamento e Aplicações

## 1. Intuição e Cenário Real

Duas malhas compartilhando um resistor central é o problema clássico de Kirchhoff: três correntes desconhecidas, uma equação de nó e duas de malha. Dominar esse formato abre caminho para redes maiores.

Esta aula organiza o tema em seis ideias centrais: **montando o sistema**, **resistor compartilhado**, **duas fontes no circuito**, **resolução algébrica**, **potências após as correntes**, **simplificações possíveis**. Nesta parte de aprofundamento, o objetivo é conectar os mecanismos entre si e aplicar cada ideia a situações experimentais, gráficas e cotidianas. Quem domina essas seis ideias e as relações entre elas resolve a maioria das questões do tema, porque as questões variam o contexto, mas cobram sempre os mesmos mecanismos.

Como roteiro de leitura, guarde a frase central de cada ideia: Atribua correntes aos ramos com sentidos arbitrários e escreva a lei dos nós num dos nós principais. O ramo central, comum às duas malhas, é atravessado pela soma ou diferença das correntes laterais, conforme a lei dos nós. Fontes em malhas diferentes podem colaborar ou disputar, e cada ramo responde ao balanço local. Substituir a equação do nó nas malhas reduz o problema a duas equações e duas incógnitas. Conhecidas as correntes, calculam-se tensões e potências em cada elemento e o balanço de energia do circuito inteiro. Simetrias, resistores em curto e ramos sem fonte às vezes reduzem o circuito antes de Kirchhoff. Ao longo da aula, cada frase dessas será desdobrada em mecanismo, exemplo e pegadinha, para que a definição vire ferramenta de resolução e não apenas texto decorado.

## 2. Fundamentos Básicos

O conceito de **montando o sistema** merece atenção especial. Atribua correntes aos ramos com sentidos arbitrários e escreva a lei dos nós num dos nós principais. Depois escreva a lei das malhas para cada malha independente. O número de equações deve igualar o de incógnitas. Confira sempre o resultado pela unidade final: se a conta deveria dar joules e deu graus, ou deveria dar metros e deu dioptrias, a relação escolhida está errada, por mais bonita que a álgebra pareça. Contraste útil com o conceito vizinho, **resistor compartilhado**: O ramo central, comum às duas malhas, é atravessado pela soma ou diferença das correntes laterais, conforme a lei dos nós. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

O conceito de **resistor compartilhado** merece atenção especial. O ramo central, comum às duas malhas, é atravessado pela soma ou diferença das correntes laterais, conforme a lei dos nós. Sua tensão entra nas duas equações de malha com sinais opostos. É o acoplamento entre as malhas. Repare na lógica do modelo: primeiro identifique as grandezas envolvidas e o sinal ou a convenção adotada, depois escolha a relação que liga exatamente os dados conhecidos à incógnita, sem carregar informação desnecessária. Contraste útil com o conceito vizinho, **duas fontes no circuito**: Fontes em malhas diferentes podem colaborar ou disputar, e cada ramo responde ao balanço local. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

O conceito de **duas fontes no circuito** merece atenção especial. Fontes em malhas diferentes podem colaborar ou disputar, e cada ramo responde ao balanço local. Uma fonte pode até receber corrente e funcionar como receptor. O sistema de equações revela esses papéis. O ponto decisivo não é decorar a fórmula isolada, mas saber o que cada símbolo mede, em que unidade ele entra e o que acontece com o resultado quando uma grandeza dobra ou cai pela metade. Contraste útil com o conceito vizinho, **resolução algébrica**: Substituir a equação do nó nas malhas reduz o problema a duas equações e duas incógnitas. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

## 3. Aprofundamento Técnico e Mecanismos

Em **resolução algébrica**, o mecanismo é o seguinte. Substituir a equação do nó nas malhas reduz o problema a duas equações e duas incógnitas. Resolver por adição ou substituição exige cuidado com sinais. Conferir substituindo os valores nas equações originais valida o resultado. Confira sempre o resultado pela unidade final: se a conta deveria dar joules e deu graus, ou deveria dar metros e deu dioptrias, a relação escolhida está errada, por mais bonita que a álgebra pareça. Contraste útil com o conceito vizinho, **potências após as correntes**: Conhecidas as correntes, calculam-se tensões e potências em cada elemento e o balanço de energia do circuito inteiro. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

Em **potências após as correntes**, o mecanismo é o seguinte. Conhecidas as correntes, calculam-se tensões e potências em cada elemento e o balanço de energia do circuito inteiro. Fontes que recebem corrente absorvem potência em vez de fornecer. O balanço fecha a análise. Repare na lógica do modelo: primeiro identifique as grandezas envolvidas e o sinal ou a convenção adotada, depois escolha a relação que liga exatamente os dados conhecidos à incógnita, sem carregar informação desnecessária. Contraste útil com o conceito vizinho, **simplificações possíveis**: Simetrias, resistores em curto e ramos sem fonte às vezes reduzem o circuito antes de Kirchhoff. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

![Diagrama dos conceitos de Leis de Kirchhoff](images/leis-kirchhoff.webp)

Em **simplificações possíveis**, o mecanismo é o seguinte. Simetrias, resistores em curto e ramos sem fonte às vezes reduzem o circuito antes de Kirchhoff. Procurar essas simplificações primeiro economiza álgebra. Nem todo circuito de duas malhas precisa do sistema completo. O ponto decisivo não é decorar a fórmula isolada, mas saber o que cada símbolo mede, em que unidade ele entra e o que acontece com o resultado quando uma grandeza dobra ou cai pela metade. Contraste útil com o conceito vizinho, **montando o sistema**: Atribua correntes aos ramos com sentidos arbitrários e escreva a lei dos nós num dos nós principais. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

As relações centrais desta aula, já com a convenção de sinais adotada no texto, são:

$$i_3=i_1+i_2$$

$$\sum U=0\ \text{em cada malha}$$

Antes de substituir números, confira se todas as grandezas estão em unidades coerentes do Sistema Internacional e se o sinal de cada termo combina com a convenção adotada. Essa conferência de dez segundos elimina a maioria dos distratores numéricos.

Nó mais duas malhas formam o sistema que resolve o circuito clássico de duas fontes. O resistor compartilhado acopla as malhas e o balanço de potências confere tudo.

Para consolidar, percorra mentalmente a sequência completa do tema: montando o sistema; resistor compartilhado; duas fontes no circuito; resolução algébrica; potências após as correntes; simplificações possíveis. Cada elo dessa sequência responde a uma pergunta diferente, o que é, como funciona, onde aparece e o que acontece quando falha, e as questões bem construídas cobram justamente a passagem de um elo para o seguinte. A comparação com o conceito vizinho é o que fixa o aprendizado: os dois aparecem juntos nas alternativas justamente porque compartilham parte do vocabulário e diferem no significado físico. Esse é um caso em que o gráfico conta a história mais rápido que a álgebra: inclinação, área, patamares e interceptos têm significados físicos diretos que a questão costuma cobrar.

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM cobra leis de kirchhoff menos pela definição decorada e mais pela interpretação de situações: um gráfico, uma tabela de tempos, um experimento, uma situação de trânsito ou um fenômeno cotidiano. A estratégia é identificar qual dos seis conceitos está em jogo, reconstruir a cadeia causal e só então ler as alternativas, eliminando as que invertem causa e efeito ou trocam um conceito pelo vizinho.

Uma pegadinha frequente afirma que cada malha pode ser resolvida isoladamente, sem a outra. Isso está errado: o ramo compartilhado acopla as equações das malhas.

Uma pegadinha frequente afirma que uma fonte num circuito sempre fornece potência. Isso está errado: ela pode receber corrente e absorver potência.

Uma pegadinha frequente afirma que o número de equações pode ser menor que o de incógnitas. Isso está errado: é preciso uma equação independente para cada incógnita.

## 5. Exemplo Resolvido Passo a Passo

Duas malhas compartilham um resistor central de dois ohms; as fontes são doze e seis volts, com resistores laterais de quatro e dois ohms. Passo um: chamando as correntes laterais de i um e i dois, a central é a soma.

Passo dois: as malhas dão doze igual a quatro i um mais dois vezes a soma, e seis igual a dois i dois mais dois vezes a soma.

Passo três: resolvendo o sistema, i um é um vírgula oito ampère, i dois é zero vírgula seis ampère e a corrente central é dois vírgula quatro ampères.

Síntese para revisão ativa: Nó e malhas geram o sistema completo. Ramo central acopla as malhas. Fonte pode absorver potência. Confira substituindo nas equações. Procure simplificações antes da álgebra. Releia essa síntese tentando explicar cada frase em voz alta, com um exemplo próprio; onde a explicação travar, volte ao conceito correspondente, porque é ali que a questão vai explorar a lacuna.

## Pontos-chave

- Nó e malhas geram o sistema completo.
- Ramo central acopla as malhas.
- Fonte pode absorver potência.
- Confira substituindo nas equações.
- Procure simplificações antes da álgebra.

## Fontes

- RAMALHO JÚNIOR, Francisco; NICOLAU, Gilberto Ferraro; SOARES, Paulo Antonio de Toledo. Os Fundamentos da Física. São Paulo: Moderna.
- HALLIDAY, David; RESNICK, Robert; WALKER, Jearl. Fundamentos de Física: Eletromagnetismo. Rio de Janeiro: LTC.
- INEP. Matriz de Referência do ENEM: Ciências da Natureza e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
