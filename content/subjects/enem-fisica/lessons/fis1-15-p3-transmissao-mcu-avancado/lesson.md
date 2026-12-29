# 15.3 - Transmissão de MCU: Avançado e Pegadinhas do ENEM

## 1. Intuição e Cenário Real

Trocar a marcha muda a força nas rodas sem mudar a potência do motor, porque transmissão troca velocidade por força conservando a energia por segundo. É o mesmo princípio da alavanca e da polia móvel. Entender essa troca explica por que o carro sobe a serra devagar e por que a bicicleta leve de subida anda pouco por pedalada.

Esta aula organiza o tema em seis ideias centrais: **potência conservada na transmissão**, **torque e força nas rodas**, **velocidade do veículo e rotação**, **diferencial do automóvel**, **perdas e rendimento da transmissão**, **síntese das transmissões**. Nesta parte avançada, o objetivo é dominar as fronteiras entre conceitos parecidos, os casos-limite e as armadilhas que o ENEM monta com esse conteúdo. Quem domina essas seis ideias e as relações entre elas resolve a maioria das questões do tema, porque as questões variam o contexto, mas cobram sempre os mesmos mecanismos.

Como roteiro de leitura, guarde a frase central de cada ideia: Desprezadas as perdas, a potência que entra numa transmissão é a que sai, pois engrenagens e correias não criam energia. O torque no eixo das rodas dividido pelo raio do pneu dá a força de tração no solo. A velocidade do carro é a velocidade angular das rodas multiplicada pelo raio do pneu, quando não há derrapagem. O diferencial permite que as rodas motrizes girem com velocidades diferentes numa curva, pois a roda externa percorre caminho maior. Atrito nos dentes, flexão da correia e agitação do óleo dissipam parte da potência como calor. Correia e contato igualam velocidade linear, mesmo eixo iguala velocidade angular, e a potência atravessa o sistema quase intacta trocando torque por rotação. Ao longo da aula, cada frase dessas será desdobrada em mecanismo, exemplo e pegadinha, para que a definição vire ferramenta de resolução e não apenas texto decorado.

## 2. Fundamentos Básicos

O conceito de **potência conservada na transmissão** merece atenção especial. Desprezadas as perdas, a potência que entra numa transmissão é a que sai, pois engrenagens e correias não criam energia. Se a rotação cai pela metade, o torque dobra, e o produto dos dois permanece o mesmo. Note que sinal não é enfeite: ele codifica sentido em relação à trajetória orientada, e metade dos erros em dinâmica nasce de ignorar essa convenção. Contraste útil com o conceito vizinho, **torque e força nas rodas**: O torque no eixo das rodas dividido pelo raio do pneu dá a força de tração no solo. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

O conceito de **torque e força nas rodas** merece atenção especial. O torque no eixo das rodas dividido pelo raio do pneu dá a força de tração no solo. Marchas baixas aumentam o torque nas rodas e, com ele, a capacidade de vencer subidas e acelerar a carga. Esse é um caso em que o gráfico conta a história mais rápido que a álgebra: inclinação, área e intercepto têm significados físicos diretos que a questão costuma cobrar. Contraste útil com o conceito vizinho, **velocidade do veículo e rotação**: A velocidade do carro é a velocidade angular das rodas multiplicada pelo raio do pneu, quando não há derrapagem. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

O conceito de **velocidade do veículo e rotação** merece atenção especial. A velocidade do carro é a velocidade angular das rodas multiplicada pelo raio do pneu, quando não há derrapagem. Conhecida a relação total de transmissão, a rotação do motor se traduz diretamente em velocidade na estrada. A leitura correta exige separar distância percorrida de deslocamento e velocidade média de média das velocidades; vários distratores trocam esses pares e soam plausíveis para quem leu com pressa. Contraste útil com o conceito vizinho, **diferencial do automóvel**: O diferencial permite que as rodas motrizes girem com velocidades diferentes numa curva, pois a roda externa percorre caminho maior. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

## 3. Aprofundamento Técnico e Mecanismos

Em **diferencial do automóvel**, o mecanismo é o seguinte. O diferencial permite que as rodas motrizes girem com velocidades diferentes numa curva, pois a roda externa percorre caminho maior. Sem ele, os pneus arrastariam e o carro resistiria a virar. Repare na lógica do modelo: primeiro defina o referencial e o sinal adotado, depois escolha a equação que liga exatamente as grandezas conhecidas e a incógnita, sem carregar dados desnecessários. Contraste útil com o conceito vizinho, **perdas e rendimento da transmissão**: Atrito nos dentes, flexão da correia e agitação do óleo dissipam parte da potência como calor. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

Em **perdas e rendimento da transmissão**, o mecanismo é o seguinte. Atrito nos dentes, flexão da correia e agitação do óleo dissipam parte da potência como calor. Transmissões reais entregam tipicamente de noventa a noventa e cinco por cento da potência recebida. O ponto decisivo não é decorar a fórmula isolada, mas saber o que cada símbolo mede, em que unidade ele entra e o que acontece com o resultado quando uma grandeza dobra ou cai pela metade. Contraste útil com o conceito vizinho, **síntese das transmissões**: Correia e contato igualam velocidade linear, mesmo eixo iguala velocidade angular, e a potência atravessa o sistema quase intacta trocando torque por rotação. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

![Diagrama dos conceitos de Transmissão de MCU](images/transmissao-mcu.webp)

Em **síntese das transmissões**, o mecanismo é o seguinte. Correia e contato igualam velocidade linear, mesmo eixo iguala velocidade angular, e a potência atravessa o sistema quase intacta trocando torque por rotação. Com essas três regras, qualquer sistema de polias e engrenagens vira conta simples. Guarde também a ordem de grandeza esperada, porque o ENEM troca com frequência metros por quilômetros ou segundos por horas para testar se você percebe a troca antes de calcular. Contraste útil com o conceito vizinho, **potência conservada na transmissão**: Desprezadas as perdas, a potência que entra numa transmissão é a que sai, pois engrenagens e correias não criam energia. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

As relações centrais desta aula, já com a convenção de sinais adotada no texto, são:

$$P = \tau \cdot \omega$$

$$v_{carro} = \omega_{roda} \cdot R_{pneu}$$

Antes de substituir números, confira se todas as grandezas estão em unidades coerentes do Sistema Internacional e se o sinal de cada termo combina com a orientação escolhida para a trajetória. Essa conferência de dez segundos elimina a maioria dos distratores numéricos.

Transmissão é comércio entre força e velocidade com a potência como moeda conservada. Marchas, catracas e reduções são apenas maneiras de escolher a taxa de câmbio desse comércio.

Para consolidar, percorra mentalmente a sequência completa do tema: potência conservada na transmissão; torque e força nas rodas; velocidade do veículo e rotação; diferencial do automóvel; perdas e rendimento da transmissão; síntese das transmissões. Cada elo dessa sequência responde a uma pergunta diferente, o que é, como funciona, onde aparece e o que acontece quando falha, e as questões bem construídas cobram justamente a passagem de um elo para o seguinte. Confira sempre o resultado pela unidade final: se a conta deveria dar metros e deu metros por segundo, a equação escolhida está errada, por mais bonita que a álgebra pareça. Guarde também a ordem de grandeza esperada, porque o ENEM troca com frequência metros por quilômetros ou segundos por horas para testar se você percebe a troca antes de calcular.

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM cobra transmissão de mcu menos pela definição decorada e mais pela interpretação de situações: um gráfico, uma tabela de tempos, um experimento, uma situação de trânsito ou um fenômeno cotidiano. A estratégia é identificar qual dos seis conceitos está em jogo, reconstruir a cadeia causal e só então ler as alternativas, eliminando as que invertem causa e efeito ou trocam um conceito pelo vizinho.

Uma pegadinha frequente afirma que a marcha baixa aumenta a potência do motor. Isso está errado: a potência é a mesma; a marcha baixa aumenta o torque nas rodas e reduz a rotação.

Uma pegadinha frequente afirma que numa curva, as duas rodas motrizes giram com a mesma velocidade. Isso está errado: a externa gira mais rápido; o diferencial existe para permitir essa diferença.

Uma pegadinha frequente afirma que engrenagens podem multiplicar a energia entregue. Isso está errado: multiplicam torque ou rotação, nunca a potência, que no máximo se conserva.

## 5. Exemplo Resolvido Passo a Passo

Um motor entrega quarenta quilowatts a três mil rotações por minuto, e a transmissão reduz a rotação das rodas para setecentas e cinquenta rotações por minuto. Passo um: a redução é de quatro para um.

Passo dois: desprezando perdas, a potência nas rodas continua quarenta quilowatts. Passo três: como a rotação caiu a um quarto, o torque nas rodas é quatro vezes o torque do motor.

Passo quatro: com rendimento de noventa por cento, chegariam às rodas trinta e seis quilowatts, e o restante viraria calor na transmissão.

Síntese para revisão ativa: Transmissão conserva a potência, trocando torque por rotação. Força de tração é torque dividido pelo raio do pneu. Velocidade do carro é rotação da roda vezes raio do pneu. Diferencial permite rotações diferentes nas curvas. Perdas reais ficam em torno de cinco a dez por cento. Releia essa síntese tentando explicar cada frase em voz alta, com um exemplo próprio; onde a explicação travar, volte ao conceito correspondente, porque é ali que a questão vai explorar a lacuna.

## Pontos-chave

- Transmissão conserva a potência, trocando torque por rotação.
- Força de tração é torque dividido pelo raio do pneu.
- Velocidade do carro é rotação da roda vezes raio do pneu.
- Diferencial permite rotações diferentes nas curvas.
- Perdas reais ficam em torno de cinco a dez por cento.

## Fontes

- RAMALHO JÚNIOR, Francisco; NICOLAU, Gilberto Ferraro; SOARES, Paulo Antonio de Toledo. Os Fundamentos da Física. São Paulo: Moderna.
- HALLIDAY, David; RESNICK, Robert; WALKER, Jearl. Fundamentos de Física: Mecânica. Rio de Janeiro: LTC.
- INEP. Matriz de Referência do ENEM: Ciências da Natureza e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
