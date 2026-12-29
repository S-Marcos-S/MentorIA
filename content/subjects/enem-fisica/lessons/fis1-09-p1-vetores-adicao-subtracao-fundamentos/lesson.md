# 9.1 - Vetores: Adição e Subtração Vetorial: Fundamentos

## 1. Intuição e Cenário Real

Dizer que o vento sopra a trinta quilômetros por hora não basta para o piloto: é preciso saber de onde ele vem. Grandezas com direção pedem vetores, setas que carregam módulo, direção e sentido numa única representação.

Esta aula organiza o tema em seis ideias centrais: **definição de vetor**, **módulo, direção e sentido**, **vetor oposto**, **multiplicação por escalar**, **igualdade de vetores**, **vetor nulo e unitário**. Na parte de fundamentos, o objetivo é construir o vocabulário e o mecanismo básico de cada ideia, sempre ligando o conceito a um exemplo observável. Quem domina essas seis ideias e as relações entre elas resolve a maioria das questões do tema, porque as questões variam o contexto, mas cobram sempre os mesmos mecanismos.

Como roteiro de leitura, guarde a frase central de cada ideia: Um vetor é representado por um segmento orientado, uma seta cujo comprimento é proporcional ao módulo, cuja reta indica a direção e cuja ponta indica o sentido. O módulo é o valor numérico com unidade, a direção é a reta de atuação, como horizontal ou vertical, e o sentido é um dos dois lados dessa reta. O vetor oposto tem mesmo módulo e mesma direção, mas sentido contrário, e a soma de um vetor com seu oposto é o vetor nulo. Multiplicar um vetor por um número positivo altera seu módulo proporcionalmente, mantendo direção e sentido. Dois vetores são iguais quando têm mesmo módulo, mesma direção e mesmo sentido, independentemente de onde estejam desenhados. O vetor nulo tem módulo zero e direção e sentido indefinidos, resultado de somas que se cancelam. Ao longo da aula, cada frase dessas será desdobrada em mecanismo, exemplo e pegadinha, para que a definição vire ferramenta de resolução e não apenas texto decorado.

## 2. Fundamentos Básicos

O conceito de **definição de vetor** merece atenção especial. Um vetor é representado por um segmento orientado, uma seta cujo comprimento é proporcional ao módulo, cuja reta indica a direção e cuja ponta indica o sentido. Deslocamento, velocidade, aceleração e força são grandezas vetoriais. Em prova, sublinhe as unidades e os instantes do enunciado, porque eles indicam se a questão pede posição, velocidade, aceleração ou apenas a classificação do movimento. Contraste útil com o conceito vizinho, **módulo, direção e sentido**: O módulo é o valor numérico com unidade, a direção é a reta de atuação, como horizontal ou vertical, e o sentido é um dos dois lados dessa reta. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

O conceito de **módulo, direção e sentido** merece atenção especial. O módulo é o valor numérico com unidade, a direção é a reta de atuação, como horizontal ou vertical, e o sentido é um dos dois lados dessa reta. Direção e sentido são conceitos distintos, e confundi-los é erro clássico. Confira sempre o resultado pela unidade final: se a conta deveria dar metros e deu metros por segundo, a equação escolhida está errada, por mais bonita que a álgebra pareça. Contraste útil com o conceito vizinho, **vetor oposto**: O vetor oposto tem mesmo módulo e mesma direção, mas sentido contrário, e a soma de um vetor com seu oposto é o vetor nulo. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

O conceito de **vetor oposto** merece atenção especial. O vetor oposto tem mesmo módulo e mesma direção, mas sentido contrário, e a soma de um vetor com seu oposto é o vetor nulo. Trocar o sinal de um vetor é inverter seu sentido mantendo o comprimento. Repare na lógica do modelo: primeiro defina o referencial e o sinal adotado, depois escolha a equação que liga exatamente as grandezas conhecidas e a incógnita, sem carregar dados desnecessários. Contraste útil com o conceito vizinho, **multiplicação por escalar**: Multiplicar um vetor por um número positivo altera seu módulo proporcionalmente, mantendo direção e sentido. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

## 3. Aprofundamento Técnico e Mecanismos

Em **multiplicação por escalar**, o mecanismo é o seguinte. Multiplicar um vetor por um número positivo altera seu módulo proporcionalmente, mantendo direção e sentido. Multiplicar por número negativo também inverte o sentido, e multiplicar por zero produz o vetor nulo. Em prova, sublinhe as unidades e os instantes do enunciado, porque eles indicam se a questão pede posição, velocidade, aceleração ou apenas a classificação do movimento. Contraste útil com o conceito vizinho, **igualdade de vetores**: Dois vetores são iguais quando têm mesmo módulo, mesma direção e mesmo sentido, independentemente de onde estejam desenhados. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

Em **igualdade de vetores**, o mecanismo é o seguinte. Dois vetores são iguais quando têm mesmo módulo, mesma direção e mesmo sentido, independentemente de onde estejam desenhados. Um vetor pode ser transportado paralelamente sem mudar, propriedade essencial para somar vetores. Confira sempre o resultado pela unidade final: se a conta deveria dar metros e deu metros por segundo, a equação escolhida está errada, por mais bonita que a álgebra pareça. Contraste útil com o conceito vizinho, **vetor nulo e unitário**: O vetor nulo tem módulo zero e direção e sentido indefinidos, resultado de somas que se cancelam. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

![Diagrama dos conceitos de Vetores: Adição e Subtração Vetorial](images/vetores-adicao-subtracao.webp)

Em **vetor nulo e unitário**, o mecanismo é o seguinte. O vetor nulo tem módulo zero e direção e sentido indefinidos, resultado de somas que se cancelam. Vetores unitários têm módulo um e servem para indicar direções, base dos versores estudados adiante. Repare na lógica do modelo: primeiro defina o referencial e o sinal adotado, depois escolha a equação que liga exatamente as grandezas conhecidas e a incógnita, sem carregar dados desnecessários. Contraste útil com o conceito vizinho, **definição de vetor**: Um vetor é representado por um segmento orientado, uma seta cujo comprimento é proporcional ao módulo, cuja reta indica a direção e cuja ponta indica o sentido. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

As relações centrais desta aula, já com a convenção de sinais adotada no texto, são:

$$\vec{v} = |\vec{v}| \cdot \hat{u}$$

Antes de substituir números, confira se todas as grandezas estão em unidades coerentes do Sistema Internacional e se o sinal de cada termo combina com a orientação escolhida para a trajetória. Essa conferência de dez segundos elimina a maioria dos distratores numéricos.

Módulo, direção e sentido são as três informações de todo vetor, e oposto, múltiplo e igualdade são as operações elementares sobre ele.

Para consolidar, percorra mentalmente a sequência completa do tema: definição de vetor; módulo, direção e sentido; vetor oposto; multiplicação por escalar; igualdade de vetores; vetor nulo e unitário. Cada elo dessa sequência responde a uma pergunta diferente, o que é, como funciona, onde aparece e o que acontece quando falha, e as questões bem construídas cobram justamente a passagem de um elo para o seguinte. Quando o enunciado trouxer um contexto novo, procure primeiro o movimento conhecido por trás dele; o cenário muda, mas a estrutura cinemática cobrada continua a mesma. Note que sinal não é enfeite: ele codifica sentido em relação à trajetória orientada, e metade dos erros em cinemática nasce de ignorar essa convenção.

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM cobra vetores: adição e subtração vetorial menos pela definição decorada e mais pela interpretação de situações: um gráfico, uma tabela de tempos, um experimento, uma situação de trânsito ou um fenômeno cotidiano. A estratégia é identificar qual dos seis conceitos está em jogo, reconstruir a cadeia causal e só então ler as alternativas, eliminando as que invertem causa e efeito ou trocam um conceito pelo vizinho.

Uma pegadinha frequente afirma que direção e sentido são a mesma coisa. Isso está errado: direção é a reta; sentido é um dos dois lados dela, como leste e oeste na mesma direção horizontal.

Uma pegadinha frequente afirma que vetores desenhados em lugares diferentes não podem ser iguais. Isso está errado: a posição do desenho não importa; importam módulo, direção e sentido.

Uma pegadinha frequente afirma que multiplicar um vetor por menos dois apenas reduz seu tamanho. Isso está errado: o módulo dobra e o sentido se inverte.

## 5. Exemplo Resolvido Passo a Passo

Um deslocamento de cinco quilômetros para o leste é representado por uma seta horizontal para a direita. Passo um: o módulo é cinco quilômetros, a direção é a horizontal leste-oeste e o sentido é para leste.

Passo dois: o vetor oposto seria cinco quilômetros para oeste, mesma seta invertida. Passo três: o dobro do vetor seria dez quilômetros para leste, seta duas vezes mais longa na mesma direção.

Passo quatro: desenhar a mesma seta em outra parte do mapa não muda o vetor representado.

Síntese para revisão ativa: Vetor tem módulo, direção e sentido. Direção é a reta; sentido é o lado dela. Oposto inverte o sentido, mantém o módulo. Escalar negativo inverte o sentido. Vetores iguais podem estar em lugares diferentes. Releia essa síntese tentando explicar cada frase em voz alta, com um exemplo próprio; onde a explicação travar, volte ao conceito correspondente, porque é ali que a questão vai explorar a lacuna.

## Pontos-chave

- Vetor tem módulo, direção e sentido.
- Direção é a reta; sentido é o lado dela.
- Oposto inverte o sentido, mantém o módulo.
- Escalar negativo inverte o sentido.
- Vetores iguais podem estar em lugares diferentes.

## Fontes

- RAMALHO JÚNIOR, Francisco; NICOLAU, Gilberto Ferraro; SOARES, Paulo Antonio de Toledo. Os Fundamentos da Física. São Paulo: Moderna.
- HALLIDAY, David; RESNICK, Robert; WALKER, Jearl. Fundamentos de Física: Mecânica. Rio de Janeiro: LTC.
- INEP. Matriz de Referência do ENEM: Ciências da Natureza e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
