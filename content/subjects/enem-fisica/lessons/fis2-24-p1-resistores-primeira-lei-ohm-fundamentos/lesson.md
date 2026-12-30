# 24.1 - Resistores: 1ª Lei de Ohm: Fundamentos

## 1. Intuição e Cenário Real

Um resistor é o componente que coloca freio controlado na corrente, protegendo LEDs, dividindo tensão e transformando energia em calor. A primeira lei de Ohm resume seu comportamento numa relação simples entre tensão, resistência e corrente que sustenta toda a análise de circuitos.

Esta aula organiza o tema em seis ideias centrais: **resistor e resistência elétrica**, **primeira lei de Ohm**, **gráfico tensão por corrente**, **condutores ôhmicos e não ôhmicos**, **código de cores dos resistores**, **potência máxima do resistor**. Na parte de fundamentos, o objetivo é construir o vocabulário e o mecanismo básico de cada ideia, sempre ligando o conceito a um exemplo observável. Quem domina essas seis ideias e as relações entre elas resolve a maioria das questões do tema, porque as questões variam o contexto, mas cobram sempre os mesmos mecanismos.

Como roteiro de leitura, guarde a frase central de cada ideia: Resistor é o componente fabricado para ter resistência elétrica conhecida e estável, medida em ohms. Em um resistor ôhmico, a tensão aplicada é proporcional à corrente: U igual a R vezes i, com R constante. Para um resistor ôhmico, o gráfico de U em função de i é uma reta que passa pela origem. Metais a temperatura constante e resistores comuns são ôhmicos. Faixas coloridas no corpo do resistor indicam os algarismos do valor, o multiplicador e a tolerância. Cada resistor suporta dissipar até certa potência sem queimar, indicada pelo tamanho do corpo. Ao longo da aula, cada frase dessas será desdobrada em mecanismo, exemplo e pegadinha, para que a definição vire ferramenta de resolução e não apenas texto decorado.

## 2. Fundamentos Básicos

O conceito de **resistor e resistência elétrica** merece atenção especial. Resistor é o componente fabricado para ter resistência elétrica conhecida e estável, medida em ohms. Ele limita a corrente e converte energia elétrica em calor por efeito Joule. Sem resistores, circuitos eletrônicos não teriam controle de corrente nem de tensão. O ponto decisivo não é decorar a fórmula isolada, mas saber o que cada símbolo mede, em que unidade ele entra e o que acontece com o resultado quando uma grandeza dobra ou cai pela metade. Contraste útil com o conceito vizinho, **primeira lei de Ohm**: Em um resistor ôhmico, a tensão aplicada é proporcional à corrente: U igual a R vezes i, com R constante. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

O conceito de **primeira lei de Ohm** merece atenção especial. Em um resistor ôhmico, a tensão aplicada é proporcional à corrente: U igual a R vezes i, com R constante. Dobrar a tensão dobra a corrente, mantida a temperatura. É a relação mais usada da eletrodinâmica, em todas as suas três formas. Guarde também a ordem de grandeza esperada, porque o ENEM troca com frequência gramas por quilogramas, centímetros por metros ou graus Celsius por kelvin para testar se você percebe a troca antes de calcular. Contraste útil com o conceito vizinho, **gráfico tensão por corrente**: Para um resistor ôhmico, o gráfico de U em função de i é uma reta que passa pela origem. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

O conceito de **gráfico tensão por corrente** merece atenção especial. Para um resistor ôhmico, o gráfico de U em função de i é uma reta que passa pela origem. A inclinação da reta é a própria resistência: reta mais inclinada, maior R. Curva no gráfico denuncia comportamento não ôhmico. Quando o enunciado trouxer um contexto novo, procure primeiro o fenômeno conhecido por trás dele; o cenário muda, mas o mecanismo físico cobrado continua o mesmo. Contraste útil com o conceito vizinho, **condutores ôhmicos e não ôhmicos**: Metais a temperatura constante e resistores comuns são ôhmicos. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

## 3. Aprofundamento Técnico e Mecanismos

Em **condutores ôhmicos e não ôhmicos**, o mecanismo é o seguinte. Metais a temperatura constante e resistores comuns são ôhmicos. Lâmpadas incandescentes, diodos e LEDs são não ôhmicos: sua resistência muda com tensão, corrente ou temperatura. A lei de Ohm na forma simples só vale para os ôhmicos. A comparação com o conceito vizinho é o que fixa o aprendizado: os dois aparecem juntos nas alternativas justamente porque compartilham parte do vocabulário e diferem no significado físico. Contraste útil com o conceito vizinho, **código de cores dos resistores**: Faixas coloridas no corpo do resistor indicam os algarismos do valor, o multiplicador e a tolerância. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

Em **código de cores dos resistores**, o mecanismo é o seguinte. Faixas coloridas no corpo do resistor indicam os algarismos do valor, o multiplicador e a tolerância. É a etiqueta de um componente pequeno demais para números impressos. Ler o código é habilidade prática de eletrônica e de laboratório. Pense nos casos-limite: variação nula, equilíbrio atingido ou incidência perpendicular revelam se a relação faz sentido e eliminam alternativas que só parecem plausíveis. Contraste útil com o conceito vizinho, **potência máxima do resistor**: Cada resistor suporta dissipar até certa potência sem queimar, indicada pelo tamanho do corpo. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

![Diagrama dos conceitos de Resistores: 1ª Lei de Ohm](images/resistores-primeira-lei-ohm.webp)

Em **potência máxima do resistor**, o mecanismo é o seguinte. Cada resistor suporta dissipar até certa potência sem queimar, indicada pelo tamanho do corpo. Ultrapassar esse limite aquece, altera o valor e pode destruir o componente. Projetar o circuito inclui conferir a potência dissipada em cada resistor. Note que o sinal não é enfeite: ele codifica sentido de transferência, de deslocamento ou de posição em relação à convenção adotada, e muitos erros nascem de ignorar essa convenção. Contraste útil com o conceito vizinho, **resistor e resistência elétrica**: Resistor é o componente fabricado para ter resistência elétrica conhecida e estável, medida em ohms. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

As relações centrais desta aula, já com a convenção de sinais adotada no texto, são:

$$U=R\,i$$

$$i=\dfrac{U}{R}$$

$$R=\dfrac{U}{i}$$

Antes de substituir números, confira se todas as grandezas estão em unidades coerentes do Sistema Internacional e se o sinal de cada termo combina com a convenção adotada. Essa conferência de dez segundos elimina a maioria dos distratores numéricos.

Resistência, lei de Ohm e gráfico em reta formam o trio básico dos resistores. Com U igual a R i e a leitura da inclinação, qualquer trecho simples de circuito pode ser analisado.

Para consolidar, percorra mentalmente a sequência completa do tema: resistor e resistência elétrica; primeira lei de ohm; gráfico tensão por corrente; condutores ôhmicos e não ôhmicos; código de cores dos resistores; potência máxima do resistor. Cada elo dessa sequência responde a uma pergunta diferente, o que é, como funciona, onde aparece e o que acontece quando falha, e as questões bem construídas cobram justamente a passagem de um elo para o seguinte. Note que o sinal não é enfeite: ele codifica sentido de transferência, de deslocamento ou de posição em relação à convenção adotada, e muitos erros nascem de ignorar essa convenção. Quando o enunciado trouxer um contexto novo, procure primeiro o fenômeno conhecido por trás dele; o cenário muda, mas o mecanismo físico cobrado continua o mesmo.

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM cobra resistores: 1ª lei de ohm menos pela definição decorada e mais pela interpretação de situações: um gráfico, uma tabela de tempos, um experimento, uma situação de trânsito ou um fenômeno cotidiano. A estratégia é identificar qual dos seis conceitos está em jogo, reconstruir a cadeia causal e só então ler as alternativas, eliminando as que invertem causa e efeito ou trocam um conceito pelo vizinho.

Uma pegadinha frequente afirma que a lei de Ohm vale com R constante para qualquer componente. Isso está errado: só para condutores ôhmicos; lâmpada e diodo têm R variável.

Uma pegadinha frequente afirma que no gráfico U por i, a resistência é a área sob a reta. Isso está errado: a resistência é a inclinação da reta, U sobre i.

Uma pegadinha frequente afirma que resistor consome a corrente que passa por ele. Isso está errado: a corrente que entra é a mesma que sai; o que ele transforma é energia em calor.

## 5. Exemplo Resolvido Passo a Passo

Um resistor de quarenta e sete ohms é ligado a uma fonte de nove vírgula quatro volts. Passo um: a corrente é tensão sobre resistência.

Passo dois: nove vírgula quatro sobre quarenta e sete dá zero vírgula dois ampère.

Passo três: a potência dissipada é tensão vezes corrente, cerca de um vírgula nove watt, acima do limite de um resistor comum pequeno.

Síntese para revisão ativa: Resistor limita corrente e dissipa calor. Primeira lei de Ohm: U igual a R i. Gráfico U por i ôhmico é reta pela origem. Inclinação da reta é a resistência. Resistor tem potência máxima suportável. Releia essa síntese tentando explicar cada frase em voz alta, com um exemplo próprio; onde a explicação travar, volte ao conceito correspondente, porque é ali que a questão vai explorar a lacuna.

## Pontos-chave

- Resistor limita corrente e dissipa calor.
- Primeira lei de Ohm: U igual a R i.
- Gráfico U por i ôhmico é reta pela origem.
- Inclinação da reta é a resistência.
- Resistor tem potência máxima suportável.

## Fontes

- RAMALHO JÚNIOR, Francisco; NICOLAU, Gilberto Ferraro; SOARES, Paulo Antonio de Toledo. Os Fundamentos da Física. São Paulo: Moderna.
- HALLIDAY, David; RESNICK, Robert; WALKER, Jearl. Fundamentos de Física: Eletromagnetismo. Rio de Janeiro: LTC.
- INEP. Matriz de Referência do ENEM: Ciências da Natureza e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
