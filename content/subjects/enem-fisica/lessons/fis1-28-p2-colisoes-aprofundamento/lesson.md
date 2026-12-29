# 28.2 - Colisões Unidimensionais e Bidimensionais: Aprofundamento e Aplicações

## 1. Intuição e Cenário Real

Na sinuca, a bola branca acerta outra de mesma massa de frente e para quase por completo, enquanto a outra sai com a rapidez que ela tinha. Um canhão recua ao disparar e um foguete avança ejetando gases para trás. Troca, recuo e explosão são a mesma conservação com sinais diferentes.

Esta aula organiza o tema em seis ideias centrais: **troca de velocidades entre massas iguais**, **alvo parado e projétil leve**, **projétil pesado contra alvo leve**, **explosões e fragmentação**, **recuo de armas e canhões**, **pêndulo balístico**. Nesta parte de aprofundamento, o objetivo é conectar os mecanismos entre si e aplicar cada ideia a situações experimentais, gráficas e cotidianas. Quem domina essas seis ideias e as relações entre elas resolve a maioria das questões do tema, porque as questões variam o contexto, mas cobram sempre os mesmos mecanismos.

Como roteiro de leitura, guarde a frase central de cada ideia: Numa colisão elástica frontal entre massas iguais, os corpos simplesmente trocam de velocidade. Quando um corpo leve bate elasticamente num alvo muito pesado e parado, ele rebate com rapidez quase igual e o alvo mal se move. Quando um corpo pesado bate elasticamente num alvo leve parado, o alvo sai com quase o dobro da velocidade do projétil. Numa explosão, os fragmentos saem em sentidos opostos de modo que a quantidade de movimento total continua a inicial. No disparo, a quantidade de movimento do projétil para a frente é compensada pelo recuo da arma para trás. No pêndulo balístico, a bala gruda num bloco suspenso e o conjunto sobe até certa altura. Ao longo da aula, cada frase dessas será desdobrada em mecanismo, exemplo e pegadinha, para que a definição vire ferramenta de resolução e não apenas texto decorado.

## 2. Fundamentos Básicos

O conceito de **troca de velocidades entre massas iguais** merece atenção especial. Numa colisão elástica frontal entre massas iguais, os corpos simplesmente trocam de velocidade. Se um estava parado, ele sai com a velocidade do outro, que para no lugar do impacto. Note que sinal não é enfeite: ele codifica sentido em relação à trajetória orientada, e metade dos erros em dinâmica nasce de ignorar essa convenção. Contraste útil com o conceito vizinho, **alvo parado e projétil leve**: Quando um corpo leve bate elasticamente num alvo muito pesado e parado, ele rebate com rapidez quase igual e o alvo mal se move. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

O conceito de **alvo parado e projétil leve** merece atenção especial. Quando um corpo leve bate elasticamente num alvo muito pesado e parado, ele rebate com rapidez quase igual e o alvo mal se move. É o que acontece com uma bola de pingue-pongue contra uma parede maciça. Esse é um caso em que o gráfico conta a história mais rápido que a álgebra: inclinação, área e intercepto têm significados físicos diretos que a questão costuma cobrar. Contraste útil com o conceito vizinho, **projétil pesado contra alvo leve**: Quando um corpo pesado bate elasticamente num alvo leve parado, o alvo sai com quase o dobro da velocidade do projétil. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

O conceito de **projétil pesado contra alvo leve** merece atenção especial. Quando um corpo pesado bate elasticamente num alvo leve parado, o alvo sai com quase o dobro da velocidade do projétil. O corpo pesado segue quase sem perder rapidez, como um caminhão tocando uma bolinha. A leitura correta exige separar distância percorrida de deslocamento e velocidade média de média das velocidades; vários distratores trocam esses pares e soam plausíveis para quem leu com pressa. Contraste útil com o conceito vizinho, **explosões e fragmentação**: Numa explosão, os fragmentos saem em sentidos opostos de modo que a quantidade de movimento total continua a inicial. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

## 3. Aprofundamento Técnico e Mecanismos

Em **explosões e fragmentação**, o mecanismo é o seguinte. Numa explosão, os fragmentos saem em sentidos opostos de modo que a quantidade de movimento total continua a inicial. Se o objeto estava parado, os momentos dos fragmentos se cancelam vetorialmente. O ponto decisivo não é decorar a fórmula isolada, mas saber o que cada símbolo mede, em que unidade ele entra e o que acontece com o resultado quando uma grandeza dobra ou cai pela metade. Contraste útil com o conceito vizinho, **recuo de armas e canhões**: No disparo, a quantidade de movimento do projétil para a frente é compensada pelo recuo da arma para trás. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

Em **recuo de armas e canhões**, o mecanismo é o seguinte. No disparo, a quantidade de movimento do projétil para a frente é compensada pelo recuo da arma para trás. Armas mais pesadas recuam com menor velocidade para o mesmo projétil disparado. Guarde também a ordem de grandeza esperada, porque o ENEM troca com frequência metros por quilômetros ou segundos por horas para testar se você percebe a troca antes de calcular. Contraste útil com o conceito vizinho, **pêndulo balístico**: No pêndulo balístico, a bala gruda num bloco suspenso e o conjunto sobe até certa altura. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

![Diagrama dos conceitos de Colisões Unidimensionais e Bidimensionais](images/colisoes.webp)

Em **pêndulo balístico**, o mecanismo é o seguinte. No pêndulo balístico, a bala gruda num bloco suspenso e o conjunto sobe até certa altura. A conservação da quantidade de movimento no impacto e a conservação da energia na subida permitem medir a velocidade da bala. Quando o enunciado trouxer um contexto novo, procure primeiro o movimento conhecido por trás dele; o cenário muda, mas a estrutura dinâmica cobrada continua a mesma. Contraste útil com o conceito vizinho, **troca de velocidades entre massas iguais**: Numa colisão elástica frontal entre massas iguais, os corpos simplesmente trocam de velocidade. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

As relações centrais desta aula, já com a convenção de sinais adotada no texto, são:

$$m_{1}v_{1} = (m_{1}+m_{2})\,v' \quad \text{(grudados)}$$

$$m_{p}v_{p} = M\,V_{\text{recuo}}$$

Antes de substituir números, confira se todas as grandezas estão em unidades coerentes do Sistema Internacional e se o sinal de cada termo combina com a orientação escolhida para a trajetória. Essa conferência de dez segundos elimina a maioria dos distratores numéricos.

Troca de velocidades, recuo e explosão nascem de igualar a quantidade de movimento antes e depois, cuidando dos sinais. A razão entre as massas decide quem fica com a velocidade.

Para consolidar, percorra mentalmente a sequência completa do tema: troca de velocidades entre massas iguais; alvo parado e projétil leve; projétil pesado contra alvo leve; explosões e fragmentação; recuo de armas e canhões; pêndulo balístico. Cada elo dessa sequência responde a uma pergunta diferente, o que é, como funciona, onde aparece e o que acontece quando falha, e as questões bem construídas cobram justamente a passagem de um elo para o seguinte. Confira sempre o resultado pela unidade final: se a conta deveria dar metros e deu metros por segundo, a equação escolhida está errada, por mais bonita que a álgebra pareça. A comparação com o conceito vizinho é o que fixa o aprendizado: os dois aparecem juntos nas alternativas justamente porque compartilham parte do vocabulário e diferem no significado físico.

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM cobra colisões unidimensionais e bidimensionais menos pela definição decorada e mais pela interpretação de situações: um gráfico, uma tabela de tempos, um experimento, uma situação de trânsito ou um fenômeno cotidiano. A estratégia é identificar qual dos seis conceitos está em jogo, reconstruir a cadeia causal e só então ler as alternativas, eliminando as que invertem causa e efeito ou trocam um conceito pelo vizinho.

Uma pegadinha frequente afirma que na colisão elástica entre massas iguais, os dois saem com metade da velocidade. Isso está errado: eles trocam de velocidade; quem estava parado sai com a velocidade inteira do outro.

Uma pegadinha frequente afirma que o recuo do canhão tem a mesma velocidade do projétil. Isso está errado: os momentos têm o mesmo módulo, mas o canhão, mais pesado, recua bem mais devagar.

Uma pegadinha frequente afirma que numa explosão de objeto parado, a quantidade de movimento total aumenta. Isso está errado: ela continua zero; os fragmentos saem com momentos que se cancelam.

## 5. Exemplo Resolvido Passo a Passo

Um canhão de quinhentos quilogramas dispara um projétil de cinco quilogramas a duzentos metros por segundo, inicialmente em repouso. Passo um: a quantidade de movimento do projétil é cinco vezes duzentos, mil quilogramas metro por segundo.

Passo dois: para o total continuar zero, o canhão recua com momento de mil no sentido contrário. Passo três: a velocidade de recuo é mil dividido por quinhentos, dois metros por segundo.

Passo quatro: a energia cinética do projétil é muito maior que a do recuo, porque a energia favorece a massa menor para o mesmo momento.

Síntese para revisão ativa: Massas iguais em colisão elástica trocam de velocidade. Alvo pesado faz o projétil leve rebater. Alvo leve pode sair com quase o dobro da velocidade. Explosão conserva o momento total inicial. Recuo compensa o momento do projétil. Releia essa síntese tentando explicar cada frase em voz alta, com um exemplo próprio; onde a explicação travar, volte ao conceito correspondente, porque é ali que a questão vai explorar a lacuna.

## Pontos-chave

- Massas iguais em colisão elástica trocam de velocidade.
- Alvo pesado faz o projétil leve rebater.
- Alvo leve pode sair com quase o dobro da velocidade.
- Explosão conserva o momento total inicial.
- Recuo compensa o momento do projétil.

## Fontes

- RAMALHO JÚNIOR, Francisco; NICOLAU, Gilberto Ferraro; SOARES, Paulo Antonio de Toledo. Os Fundamentos da Física. São Paulo: Moderna.
- HALLIDAY, David; RESNICK, Robert; WALKER, Jearl. Fundamentos de Física: Mecânica. Rio de Janeiro: LTC.
- INEP. Matriz de Referência do ENEM: Ciências da Natureza e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
