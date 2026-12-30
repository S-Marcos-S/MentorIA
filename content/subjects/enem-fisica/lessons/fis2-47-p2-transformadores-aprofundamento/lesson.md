# 47.2 - Transformadores: Aprofundamento e Aplicações

## 1. Intuição e Cenário Real

Elevar a tensão para transmitir energia a longas distâncias reduz drasticamente as perdas nos fios, e é por isso que linhas de transmissão trabalham com centenas de milhares de volts. Potência se conserva, tensão e corrente trocam de papel.

Esta aula organiza o tema em seis ideias centrais: **relação entre correntes**, **conservação de potência**, **transmissão em alta tensão**, **perdas no transformador real**, **corrente no primário com carga**, **distribuição até a residência**. Nesta parte de aprofundamento, o objetivo é conectar os mecanismos entre si e aplicar cada ideia a situações experimentais, gráficas e cotidianas. Quem domina essas seis ideias e as relações entre elas resolve a maioria das questões do tema, porque as questões variam o contexto, mas cobram sempre os mesmos mecanismos.

Como roteiro de leitura, guarde a frase central de cada ideia: Num transformador ideal, a potência do secundário iguala a do primário, de modo que elevar a tensão reduz a corrente na mesma proporção. O transformador não cria energia: a potência entregue ao secundário vem do primário, descontadas pequenas perdas. Transmitir energia com tensão alta e corrente baixa reduz as perdas por efeito Joule nos fios, que crescem com o quadrado da corrente. Transformadores reais perdem energia por efeito Joule nos fios das bobinas e por correntes parasitas e histerese no núcleo. Ao ligar uma carga no secundário, a corrente no primário aumenta para fornecer a potência pedida. A energia chega ao bairro em tensão de alguns quilovolts e o transformador do poste reduz para cento e vinte e sete ou duzentos e vinte volts. Ao longo da aula, cada frase dessas será desdobrada em mecanismo, exemplo e pegadinha, para que a definição vire ferramenta de resolução e não apenas texto decorado.

## 2. Fundamentos Básicos

O conceito de **relação entre correntes** merece atenção especial. Num transformador ideal, a potência do secundário iguala a do primário, de modo que elevar a tensão reduz a corrente na mesma proporção. A razão entre correntes é inversa à razão entre espiras. Quem ganha em tensão perde em corrente. O ponto decisivo não é decorar a fórmula isolada, mas saber o que cada símbolo mede, em que unidade ele entra e o que acontece com o resultado quando uma grandeza dobra ou cai pela metade. Contraste útil com o conceito vizinho, **conservação de potência**: O transformador não cria energia: a potência entregue ao secundário vem do primário, descontadas pequenas perdas. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

O conceito de **conservação de potência** merece atenção especial. O transformador não cria energia: a potência entregue ao secundário vem do primário, descontadas pequenas perdas. Tensão maior no secundário significa corrente menor disponível. Essa troca é o coração das contas de transformadores. Guarde também a ordem de grandeza esperada, porque o ENEM troca com frequência gramas por quilogramas, centímetros por metros ou graus Celsius por kelvin para testar se você percebe a troca antes de calcular. Contraste útil com o conceito vizinho, **transmissão em alta tensão**: Transmitir energia com tensão alta e corrente baixa reduz as perdas por efeito Joule nos fios, que crescem com o quadrado da corrente. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

O conceito de **transmissão em alta tensão** merece atenção especial. Transmitir energia com tensão alta e corrente baixa reduz as perdas por efeito Joule nos fios, que crescem com o quadrado da corrente. Por isso usinas elevam a tensão para centenas de quilovolts nas linhas. Perto das cidades, transformadores abaixam em etapas até a tensão doméstica. Quando o enunciado trouxer um contexto novo, procure primeiro o fenômeno conhecido por trás dele; o cenário muda, mas o mecanismo físico cobrado continua o mesmo. Contraste útil com o conceito vizinho, **perdas no transformador real**: Transformadores reais perdem energia por efeito Joule nos fios das bobinas e por correntes parasitas e histerese no núcleo. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

## 3. Aprofundamento Técnico e Mecanismos

Em **perdas no transformador real**, o mecanismo é o seguinte. Transformadores reais perdem energia por efeito Joule nos fios das bobinas e por correntes parasitas e histerese no núcleo. Núcleos laminados e fios grossos reduzem essas perdas. Rendimentos acima de noventa e cinco por cento são comuns em grandes transformadores. Quando o enunciado trouxer um contexto novo, procure primeiro o fenômeno conhecido por trás dele; o cenário muda, mas o mecanismo físico cobrado continua o mesmo. Contraste útil com o conceito vizinho, **corrente no primário com carga**: Ao ligar uma carga no secundário, a corrente no primário aumenta para fornecer a potência pedida. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

Em **corrente no primário com carga**, o mecanismo é o seguinte. Ao ligar uma carga no secundário, a corrente no primário aumenta para fornecer a potência pedida. Sem carga no secundário, o primário consome só uma pequena corrente de magnetização. A fonte sente a demanda através do transformador. A comparação com o conceito vizinho é o que fixa o aprendizado: os dois aparecem juntos nas alternativas justamente porque compartilham parte do vocabulário e diferem no significado físico. Contraste útil com o conceito vizinho, **distribuição até a residência**: A energia chega ao bairro em tensão de alguns quilovolts e o transformador do poste reduz para cento e vinte e sete ou duzentos e vinte volts. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

![Diagrama dos conceitos de Transformadores](images/transformadores.webp)

Em **distribuição até a residência**, o mecanismo é o seguinte. A energia chega ao bairro em tensão de alguns quilovolts e o transformador do poste reduz para cento e vinte e sete ou duzentos e vinte volts. Fusíveis e disjuntores protegem os dois lados. Cada etapa de abaixamento aproxima a tensão do uso final. Pense nos casos-limite: variação nula, equilíbrio atingido ou incidência perpendicular revelam se a relação faz sentido e eliminam alternativas que só parecem plausíveis. Contraste útil com o conceito vizinho, **relação entre correntes**: Num transformador ideal, a potência do secundário iguala a do primário, de modo que elevar a tensão reduz a corrente na mesma proporção. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

As relações centrais desta aula, já com a convenção de sinais adotada no texto, são:

$$U_p i_p=U_s i_s\quad\text{(ideal)}$$

$$\dfrac{i_s}{i_p}=\dfrac{N_p}{N_s}$$

$$P_{\text{perdas}}=R\,i^{2}$$

Antes de substituir números, confira se todas as grandezas estão em unidades coerentes do Sistema Internacional e se o sinal de cada termo combina com a convenção adotada. Essa conferência de dez segundos elimina a maioria dos distratores numéricos.

Potência se conserva e tensão e corrente trocam inversamente, permitindo transmitir energia em alta tensão com perdas pequenas e distribuir em baixa tensão com segurança.

Para consolidar, percorra mentalmente a sequência completa do tema: relação entre correntes; conservação de potência; transmissão em alta tensão; perdas no transformador real; corrente no primário com carga; distribuição até a residência. Cada elo dessa sequência responde a uma pergunta diferente, o que é, como funciona, onde aparece e o que acontece quando falha, e as questões bem construídas cobram justamente a passagem de um elo para o seguinte. Note que o sinal não é enfeite: ele codifica sentido de transferência, de deslocamento ou de posição em relação à convenção adotada, e muitos erros nascem de ignorar essa convenção. O ponto decisivo não é decorar a fórmula isolada, mas saber o que cada símbolo mede, em que unidade ele entra e o que acontece com o resultado quando uma grandeza dobra ou cai pela metade.

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM cobra transformadores menos pela definição decorada e mais pela interpretação de situações: um gráfico, uma tabela de tempos, um experimento, uma situação de trânsito ou um fenômeno cotidiano. A estratégia é identificar qual dos seis conceitos está em jogo, reconstruir a cadeia causal e só então ler as alternativas, eliminando as que invertem causa e efeito ou trocam um conceito pelo vizinho.

Uma pegadinha frequente afirma que transformador elevador aumenta também a potência disponível. Isso está errado: a potência se conserva; tensão maior vem com corrente menor.

Uma pegadinha frequente afirma que transmitir em baixa tensão reduz perdas nos fios. Isso está errado: perdas crescem com o quadrado da corrente, e tensão alta reduz a corrente.

Uma pegadinha frequente afirma que sem carga no secundário, o primário consome corrente máxima. Isso está errado: sem carga, o consumo do primário é mínimo, só a magnetização do núcleo.

## 5. Exemplo Resolvido Passo a Passo

Um transformador ideal recebe duzentos e vinte volts e entrega mil cento volts a uma carga que consome dois ampères no secundário. Passo um: a potência entregue é mil cento vezes dois, igual a dois mil e duzentos watts.

Passo dois: a corrente no primário é a potência dividida por duzentos e vinte, ou seja, dez ampères.

Passo três: a tensão subiu cinco vezes e a corrente caiu cinco vezes, conservando a potência.

Síntese para revisão ativa: Potência do primário igual à do secundário no ideal. Elevar tensão reduz corrente na mesma proporção. Alta tensão na transmissão reduz perdas por efeito Joule. Perdas reais: fios, correntes parasitas e histerese. Carga no secundário aumenta a corrente no primário. Releia essa síntese tentando explicar cada frase em voz alta, com um exemplo próprio; onde a explicação travar, volte ao conceito correspondente, porque é ali que a questão vai explorar a lacuna.

## Pontos-chave

- Potência do primário igual à do secundário no ideal.
- Elevar tensão reduz corrente na mesma proporção.
- Alta tensão na transmissão reduz perdas por efeito Joule.
- Perdas reais: fios, correntes parasitas e histerese.
- Carga no secundário aumenta a corrente no primário.

## Fontes

- RAMALHO JÚNIOR, Francisco; NICOLAU, Gilberto Ferraro; SOARES, Paulo Antonio de Toledo. Os Fundamentos da Física. São Paulo: Moderna.
- HALLIDAY, David; RESNICK, Robert; WALKER, Jearl. Fundamentos de Física: Eletromagnetismo. Rio de Janeiro: LTC.
- INEP. Matriz de Referência do ENEM: Ciências da Natureza e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
