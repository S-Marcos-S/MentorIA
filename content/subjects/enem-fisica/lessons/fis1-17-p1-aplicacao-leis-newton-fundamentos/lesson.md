# 17.1 - Aplicação das Leis de Newton: Fundamentos

## 1. Intuição e Cenário Real

Dois blocos encostados são empurrados sobre a mesa, um carrinho puxa outro por um fio, e a pergunta é sempre a mesma: qual é a aceleração do conjunto e qual é a força entre eles? A aplicação das leis de Newton é um método: desenhar as forças, escolher o sistema e escrever a segunda lei para cada corpo.

Esta aula organiza o tema em seis ideias centrais: **diagrama de corpo livre**, **método de resolução**, **blocos em contato**, **blocos ligados por fio**, **sistema versus corpo isolado**, **sinais e eixos**. Na parte de fundamentos, o objetivo é construir o vocabulário e o mecanismo básico de cada ideia, sempre ligando o conceito a um exemplo observável. Quem domina essas seis ideias e as relações entre elas resolve a maioria das questões do tema, porque as questões variam o contexto, mas cobram sempre os mesmos mecanismos.

Como roteiro de leitura, guarde a frase central de cada ideia: O diagrama de corpo livre isola um corpo e desenha apenas as forças que agem sobre ele, nunca as que ele exerce nos outros. O método padrão é: desenhar os diagramas, escolher eixos e sinais, escrever a segunda lei para cada corpo e resolver o sistema de equações. Blocos encostados empurrados juntos têm a mesma aceleração, calculada tratando o conjunto como um corpo só de massa total. Um fio inextensível obriga os blocos a terem acelerações de mesmo módulo, e a tração é a mesma nas duas pontas do fio ideal. Tratar o conjunto como sistema elimina as forças internas e entrega a aceleração rapidamente, mas esconde trações e contatos. Escolher o sentido positivo como o da aceleração esperada simplifica os sinais e deixa a resultante positiva. Ao longo da aula, cada frase dessas será desdobrada em mecanismo, exemplo e pegadinha, para que a definição vire ferramenta de resolução e não apenas texto decorado.

## 2. Fundamentos Básicos

O conceito de **diagrama de corpo livre** merece atenção especial. O diagrama de corpo livre isola um corpo e desenha apenas as forças que agem sobre ele, nunca as que ele exerce nos outros. Peso, normal, atrito, tração e empurrões de contato são os suspeitos habituais, um para cada interação. Note que sinal não é enfeite: ele codifica sentido em relação à trajetória orientada, e metade dos erros em dinâmica nasce de ignorar essa convenção. Contraste útil com o conceito vizinho, **método de resolução**: O método padrão é: desenhar os diagramas, escolher eixos e sinais, escrever a segunda lei para cada corpo e resolver o sistema de equações. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

O conceito de **método de resolução** merece atenção especial. O método padrão é: desenhar os diagramas, escolher eixos e sinais, escrever a segunda lei para cada corpo e resolver o sistema de equações. Pular o desenho é a origem da maioria dos erros de sinal e de força esquecida. Esse é um caso em que o gráfico conta a história mais rápido que a álgebra: inclinação, área e intercepto têm significados físicos diretos que a questão costuma cobrar. Contraste útil com o conceito vizinho, **blocos em contato**: Blocos encostados empurrados juntos têm a mesma aceleração, calculada tratando o conjunto como um corpo só de massa total. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

O conceito de **blocos em contato** merece atenção especial. Blocos encostados empurrados juntos têm a mesma aceleração, calculada tratando o conjunto como um corpo só de massa total. A força de contato entre eles sai aplicando a segunda lei ao bloco da frente, que só é empurrado por essa força. A leitura correta exige separar distância percorrida de deslocamento e velocidade média de média das velocidades; vários distratores trocam esses pares e soam plausíveis para quem leu com pressa. Contraste útil com o conceito vizinho, **blocos ligados por fio**: Um fio inextensível obriga os blocos a terem acelerações de mesmo módulo, e a tração é a mesma nas duas pontas do fio ideal. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

## 3. Aprofundamento Técnico e Mecanismos

Em **blocos ligados por fio**, o mecanismo é o seguinte. Um fio inextensível obriga os blocos a terem acelerações de mesmo módulo, e a tração é a mesma nas duas pontas do fio ideal. A aceleração do conjunto usa a resultante externa total dividida pela massa total. Guarde também a ordem de grandeza esperada, porque o ENEM troca com frequência metros por quilômetros ou segundos por horas para testar se você percebe a troca antes de calcular. Contraste útil com o conceito vizinho, **sistema versus corpo isolado**: Tratar o conjunto como sistema elimina as forças internas e entrega a aceleração rapidamente, mas esconde trações e contatos. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

Em **sistema versus corpo isolado**, o mecanismo é o seguinte. Tratar o conjunto como sistema elimina as forças internas e entrega a aceleração rapidamente, mas esconde trações e contatos. Para achar essas forças internas, volta-se a um corpo isolado com a aceleração já conhecida. Quando o enunciado trouxer um contexto novo, procure primeiro o movimento conhecido por trás dele; o cenário muda, mas a estrutura dinâmica cobrada continua a mesma. Contraste útil com o conceito vizinho, **sinais e eixos**: Escolher o sentido positivo como o da aceleração esperada simplifica os sinais e deixa a resultante positiva. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

![Diagrama dos conceitos de Aplicação das Leis de Newton](images/aplicacao-leis-newton.webp)

Em **sinais e eixos**, o mecanismo é o seguinte. Escolher o sentido positivo como o da aceleração esperada simplifica os sinais e deixa a resultante positiva. Se o resultado vier negativo, a aceleração real é no sentido contrário ao suposto, sem drama. A comparação com o conceito vizinho é o que fixa o aprendizado: os dois aparecem juntos nas alternativas justamente porque compartilham parte do vocabulário e diferem no significado físico. Contraste útil com o conceito vizinho, **diagrama de corpo livre**: O diagrama de corpo livre isola um corpo e desenha apenas as forças que agem sobre ele, nunca as que ele exerce nos outros. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

As relações centrais desta aula, já com a convenção de sinais adotada no texto, são:

$$a = \dfrac{F_{ext}}{m_{1} + m_{2}}$$

$$F_{contato} = m_{frente} \cdot a$$

Antes de substituir números, confira se todas as grandezas estão em unidades coerentes do Sistema Internacional e se o sinal de cada termo combina com a orientação escolhida para a trajetória. Essa conferência de dez segundos elimina a maioria dos distratores numéricos.

Sistema para a aceleração, corpo isolado para a força interna: essa dupla resolve blocos em contato, ligados por fio e quase toda a aplicação das leis de Newton.

Para consolidar, percorra mentalmente a sequência completa do tema: diagrama de corpo livre; método de resolução; blocos em contato; blocos ligados por fio; sistema versus corpo isolado; sinais e eixos. Cada elo dessa sequência responde a uma pergunta diferente, o que é, como funciona, onde aparece e o que acontece quando falha, e as questões bem construídas cobram justamente a passagem de um elo para o seguinte. Confira sempre o resultado pela unidade final: se a conta deveria dar metros e deu metros por segundo, a equação escolhida está errada, por mais bonita que a álgebra pareça. Note que sinal não é enfeite: ele codifica sentido em relação à trajetória orientada, e metade dos erros em dinâmica nasce de ignorar essa convenção.

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM cobra aplicação das leis de newton menos pela definição decorada e mais pela interpretação de situações: um gráfico, uma tabela de tempos, um experimento, uma situação de trânsito ou um fenômeno cotidiano. A estratégia é identificar qual dos seis conceitos está em jogo, reconstruir a cadeia causal e só então ler as alternativas, eliminando as que invertem causa e efeito ou trocam um conceito pelo vizinho.

Uma pegadinha frequente afirma que a força de contato entre blocos empurrados é igual à força aplicada. Isso está errado: é menor, pois só precisa acelerar o bloco da frente, não o conjunto.

Uma pegadinha frequente afirma que no diagrama de corpo livre entram também as forças que o corpo exerce. Isso está errado: entram só as forças recebidas pelo corpo isolado.

Uma pegadinha frequente afirma que a tração num fio que liga dois blocos acelerados é igual ao peso de um deles. Isso está errado: a tração é a força que acelera o bloco puxado e em geral difere dos pesos.

## 5. Exemplo Resolvido Passo a Passo

Uma força horizontal de trinta newtons empurra um bloco A de dois quilogramas, encostado num bloco B de quatro quilogramas, sobre piso liso. Passo um: tratando o conjunto como sistema, a aceleração é trinta dividido por seis, cinco metros por segundo ao quadrado.

Passo dois: isolando o bloco B, a única força horizontal sobre ele é o contato exercido por A. Passo três: essa força é a massa de B vezes a aceleração, quatro vezes cinco, vinte newtons.

Passo quatro: conferindo no bloco A, trinta menos vinte é igual a dois vezes cinco, fechando a conta.

Síntese para revisão ativa: Diagrama de corpo livre só traz forças recebidas. Conjunto como sistema dá a aceleração. Corpo isolado revela contato e tração. Fio inextensível iguala os módulos das acelerações. Forças internas somem na conta do sistema. Releia essa síntese tentando explicar cada frase em voz alta, com um exemplo próprio; onde a explicação travar, volte ao conceito correspondente, porque é ali que a questão vai explorar a lacuna.

## Pontos-chave

- Diagrama de corpo livre só traz forças recebidas.
- Conjunto como sistema dá a aceleração.
- Corpo isolado revela contato e tração.
- Fio inextensível iguala os módulos das acelerações.
- Forças internas somem na conta do sistema.

## Fontes

- RAMALHO JÚNIOR, Francisco; NICOLAU, Gilberto Ferraro; SOARES, Paulo Antonio de Toledo. Os Fundamentos da Física. São Paulo: Moderna.
- HALLIDAY, David; RESNICK, Robert; WALKER, Jearl. Fundamentos de Física: Mecânica. Rio de Janeiro: LTC.
- INEP. Matriz de Referência do ENEM: Ciências da Natureza e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
