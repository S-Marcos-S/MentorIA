# 15.1 - Transmissão de MCU: Fundamentos

## 1. Intuição e Cenário Real

A corrente da bicicleta liga a coroa grande à catraca pequena e faz a roda traseira girar várias vezes a cada pedalada. Em motores, correias ligam polias de tamanhos diferentes e mudam a rotação entre eixos. Toda transmissão circular se resume a uma pergunta: o que fica igual entre as duas rodas, a velocidade tangencial ou a angular?

Esta aula organiza o tema em seis ideias centrais: **transmissão por correia ou corrente**, **transmissão por contato direto**, **mesmo eixo de rotação**, **relação de transmissão**, **marchas da bicicleta**, **correia cruzada e sentidos**. Na parte de fundamentos, o objetivo é construir o vocabulário e o mecanismo básico de cada ideia, sempre ligando o conceito a um exemplo observável. Quem domina essas seis ideias e as relações entre elas resolve a maioria das questões do tema, porque as questões variam o contexto, mas cobram sempre os mesmos mecanismos.

Como roteiro de leitura, guarde a frase central de cada ideia: Quando duas polias são ligadas por correia ou corrente sem deslizamento, todos os pontos da correia e das bordas têm a mesma velocidade linear. Engrenagens encostadas têm a mesma velocidade linear nos dentes em contato, mas giram em sentidos opostos. Polias fixas no mesmo eixo giram juntas, com a mesma velocidade angular, frequência e período. A relação de transmissão compara as frequências ou os números de dentes das duas rodas e diz quantas voltas a movida dá para cada volta da motora. Trocar a catraca por uma menor aumenta a relação de transmissão e a velocidade da roda por pedalada, exigindo mais força nos pedais. Uma correia cruzada inverte o sentido de rotação entre as polias, recurso usado quando se quer o giro contrário sem engrenagem intermediária. Ao longo da aula, cada frase dessas será desdobrada em mecanismo, exemplo e pegadinha, para que a definição vire ferramenta de resolução e não apenas texto decorado.

## 2. Fundamentos Básicos

O conceito de **transmissão por correia ou corrente** merece atenção especial. Quando duas polias são ligadas por correia ou corrente sem deslizamento, todos os pontos da correia e das bordas têm a mesma velocidade linear. As polias giram no mesmo sentido, e a menor gira mais rápido, com frequência inversamente proporcional ao raio. A comparação com o conceito vizinho é o que fixa o aprendizado: os dois aparecem juntos nas alternativas justamente porque compartilham parte do vocabulário e diferem no significado físico. Contraste útil com o conceito vizinho, **transmissão por contato direto**: Engrenagens encostadas têm a mesma velocidade linear nos dentes em contato, mas giram em sentidos opostos. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

O conceito de **transmissão por contato direto** merece atenção especial. Engrenagens encostadas têm a mesma velocidade linear nos dentes em contato, mas giram em sentidos opostos. A relação entre frequências e raios é a mesma da correia: o produto frequência vezes raio é igual nos dois lados. Pense nos casos-limite: tempo zero, velocidade zero ou ângulo de noventa graus revelam se a equação faz sentido e eliminam alternativas que só parecem plausíveis. Contraste útil com o conceito vizinho, **mesmo eixo de rotação**: Polias fixas no mesmo eixo giram juntas, com a mesma velocidade angular, frequência e período. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

O conceito de **mesmo eixo de rotação** merece atenção especial. Polias fixas no mesmo eixo giram juntas, com a mesma velocidade angular, frequência e período. Nesse caso quem difere é a velocidade linear da borda, maior na polia de maior raio. Note que sinal não é enfeite: ele codifica sentido em relação à trajetória orientada, e metade dos erros em dinâmica nasce de ignorar essa convenção. Contraste útil com o conceito vizinho, **relação de transmissão**: A relação de transmissão compara as frequências ou os números de dentes das duas rodas e diz quantas voltas a movida dá para cada volta da motora. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

## 3. Aprofundamento Técnico e Mecanismos

Em **relação de transmissão**, o mecanismo é o seguinte. A relação de transmissão compara as frequências ou os números de dentes das duas rodas e diz quantas voltas a movida dá para cada volta da motora. Coroa com o dobro de dentes da catraca faz a roda girar duas vezes por pedalada. Em prova, sublinhe as unidades e os instantes do enunciado, porque eles indicam se a questão pede posição, velocidade, aceleração ou apenas a classificação do movimento. Contraste útil com o conceito vizinho, **marchas da bicicleta**: Trocar a catraca por uma menor aumenta a relação de transmissão e a velocidade da roda por pedalada, exigindo mais força nos pedais. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

Em **marchas da bicicleta**, o mecanismo é o seguinte. Trocar a catraca por uma menor aumenta a relação de transmissão e a velocidade da roda por pedalada, exigindo mais força nos pedais. Marchas leves usam catracas grandes para subidas, girando a roda menos vezes com menos esforço. Confira sempre o resultado pela unidade final: se a conta deveria dar metros e deu metros por segundo, a equação escolhida está errada, por mais bonita que a álgebra pareça. Contraste útil com o conceito vizinho, **correia cruzada e sentidos**: Uma correia cruzada inverte o sentido de rotação entre as polias, recurso usado quando se quer o giro contrário sem engrenagem intermediária. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

![Diagrama dos conceitos de Transmissão de MCU](images/transmissao-mcu.webp)

Em **correia cruzada e sentidos**, o mecanismo é o seguinte. Uma correia cruzada inverte o sentido de rotação entre as polias, recurso usado quando se quer o giro contrário sem engrenagem intermediária. Correia aberta mantém o sentido; engrenagem em contato inverte. Repare na lógica do modelo: primeiro defina o referencial e o sinal adotado, depois escolha a equação que liga exatamente as grandezas conhecidas e a incógnita, sem carregar dados desnecessários. Contraste útil com o conceito vizinho, **transmissão por correia ou corrente**: Quando duas polias são ligadas por correia ou corrente sem deslizamento, todos os pontos da correia e das bordas têm a mesma velocidade linear. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

As relações centrais desta aula, já com a convenção de sinais adotada no texto, são:

$$v_{A} = v_{B} \Rightarrow f_{A} \cdot R_{A} = f_{B} \cdot R_{B}$$

$$\omega_{A} = \omega_{B} \quad \text{(mesmo eixo)}$$

Antes de substituir números, confira se todas as grandezas estão em unidades coerentes do Sistema Internacional e se o sinal de cada termo combina com a orientação escolhida para a trajetória. Essa conferência de dez segundos elimina a maioria dos distratores numéricos.

Correia e contato igualam a velocidade linear; mesmo eixo iguala a angular. Identificar qual dos dois vínculos existe é noventa por cento da questão de transmissão.

Para consolidar, percorra mentalmente a sequência completa do tema: transmissão por correia ou corrente; transmissão por contato direto; mesmo eixo de rotação; relação de transmissão; marchas da bicicleta; correia cruzada e sentidos. Cada elo dessa sequência responde a uma pergunta diferente, o que é, como funciona, onde aparece e o que acontece quando falha, e as questões bem construídas cobram justamente a passagem de um elo para o seguinte. Relacione o conceito ao próximo passo do curso: forças, trabalho, energia e quantidade de movimento são linguagens diferentes para a mesma interação. Repare na lógica do modelo: primeiro defina o referencial e o sinal adotado, depois escolha a equação que liga exatamente as grandezas conhecidas e a incógnita, sem carregar dados desnecessários.

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM cobra transmissão de mcu menos pela definição decorada e mais pela interpretação de situações: um gráfico, uma tabela de tempos, um experimento, uma situação de trânsito ou um fenômeno cotidiano. A estratégia é identificar qual dos seis conceitos está em jogo, reconstruir a cadeia causal e só então ler as alternativas, eliminando as que invertem causa e efeito ou trocam um conceito pelo vizinho.

Uma pegadinha frequente afirma que polias ligadas por correia têm a mesma velocidade angular. Isso está errado: têm a mesma velocidade linear; a angular é maior na polia menor.

Uma pegadinha frequente afirma que engrenagens em contato giram no mesmo sentido. Isso está errado: giram em sentidos opostos, pois o contato inverte o giro.

Uma pegadinha frequente afirma que polias no mesmo eixo têm a mesma velocidade linear de borda. Isso está errado: têm a mesma velocidade angular; a linear cresce com o raio.

## 5. Exemplo Resolvido Passo a Passo

Uma polia motora de raio vinte centímetros gira a três hertz e move, por correia, uma polia de raio dez centímetros. Passo um: as velocidades lineares das bordas são iguais, logo o produto frequência vezes raio se conserva.

Passo dois: três vezes vinte é igual à frequência procurada vezes dez, portanto a polia menor gira a seis hertz. Passo três: seu período é um sexto de segundo, metade do período da motora.

Passo quatro: se a ligação fosse por contato direto, o resultado numérico seria o mesmo, mas os sentidos seriam opostos.

Síntese para revisão ativa: Correia e corrente igualam a velocidade linear. Engrenagens em contato invertem o sentido. Mesmo eixo iguala a velocidade angular. Frequência vezes raio se conserva na transmissão por correia. Coroa maior que a catraca multiplica as voltas da roda. Releia essa síntese tentando explicar cada frase em voz alta, com um exemplo próprio; onde a explicação travar, volte ao conceito correspondente, porque é ali que a questão vai explorar a lacuna.

## Pontos-chave

- Correia e corrente igualam a velocidade linear.
- Engrenagens em contato invertem o sentido.
- Mesmo eixo iguala a velocidade angular.
- Frequência vezes raio se conserva na transmissão por correia.
- Coroa maior que a catraca multiplica as voltas da roda.

## Fontes

- RAMALHO JÚNIOR, Francisco; NICOLAU, Gilberto Ferraro; SOARES, Paulo Antonio de Toledo. Os Fundamentos da Física. São Paulo: Moderna.
- HALLIDAY, David; RESNICK, Robert; WALKER, Jearl. Fundamentos de Física: Mecânica. Rio de Janeiro: LTC.
- INEP. Matriz de Referência do ENEM: Ciências da Natureza e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
