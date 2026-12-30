# 22.3 - Tensão e Potência Elétrica: Avançado e Pegadinhas do ENEM

## 1. Intuição e Cenário Real

Uma lâmpada feita para cento e vinte e sete volts ligada em duzentos e vinte pode queimar em segundos, e outra feita para duzentos e vinte ligada em cento e vinte e sete mal acende. A potência varia com o quadrado da tensão, e essa relação quadrática é a pegadinha favorita das provas.

Esta aula organiza o tema em seis ideias centrais: **potência fora da tensão nominal**, **resistência a partir da etiqueta**, **gráfico potência por tensão**, **fio de transmissão e perdas**, **potência máxima e fusível do aparelho**, **energia por carga e por tempo**. Nesta parte avançada, o objetivo é dominar as fronteiras entre conceitos parecidos, os casos-limite e as armadilhas que o ENEM monta com esse conteúdo. Quem domina essas seis ideias e as relações entre elas resolve a maioria das questões do tema, porque as questões variam o contexto, mas cobram sempre os mesmos mecanismos.

Como roteiro de leitura, guarde a frase central de cada ideia: A resistência do aparelho, calculada dos valores nominais, é aproximadamente fixa. Dos valores nominais obtém-se a resistência: R igual a U nominal ao quadrado sobre P nominal. Para resistência fixa, a potência cresce com o quadrado da tensão, desenhando uma parábola. A potência perdida nos fios é R do fio vezes i ao quadrado. Cada aparelho e cada fio suportam uma corrente máxima sem superaquecer. Tensão mede energia por carga e potência mede energia por tempo; multiplicar tensão por corrente combina as duas e dá energia por tempo. Ao longo da aula, cada frase dessas será desdobrada em mecanismo, exemplo e pegadinha, para que a definição vire ferramenta de resolução e não apenas texto decorado.

## 2. Fundamentos Básicos

O conceito de **potência fora da tensão nominal** merece atenção especial. A resistência do aparelho, calculada dos valores nominais, é aproximadamente fixa. Ligado em outra tensão, a nova potência é a nominal vezes o quadrado da razão entre as tensões. Metade da tensão significa um quarto da potência, não metade. O ponto decisivo não é decorar a fórmula isolada, mas saber o que cada símbolo mede, em que unidade ele entra e o que acontece com o resultado quando uma grandeza dobra ou cai pela metade. Contraste útil com o conceito vizinho, **resistência a partir da etiqueta**: Dos valores nominais obtém-se a resistência: R igual a U nominal ao quadrado sobre P nominal. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

O conceito de **resistência a partir da etiqueta** merece atenção especial. Dos valores nominais obtém-se a resistência: R igual a U nominal ao quadrado sobre P nominal. Esse valor permite prever corrente e potência em qualquer outra tensão. É o primeiro passo de quase toda questão de lâmpada fora da rede certa. Guarde também a ordem de grandeza esperada, porque o ENEM troca com frequência gramas por quilogramas, centímetros por metros ou graus Celsius por kelvin para testar se você percebe a troca antes de calcular. Contraste útil com o conceito vizinho, **gráfico potência por tensão**: Para resistência fixa, a potência cresce com o quadrado da tensão, desenhando uma parábola. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

O conceito de **gráfico potência por tensão** merece atenção especial. Para resistência fixa, a potência cresce com o quadrado da tensão, desenhando uma parábola. Dobrar a tensão quadruplica a potência e também dobra a corrente. Leituras gráficas cobram reconhecer essa curva, não uma reta. Quando o enunciado trouxer um contexto novo, procure primeiro o fenômeno conhecido por trás dele; o cenário muda, mas o mecanismo físico cobrado continua o mesmo. Contraste útil com o conceito vizinho, **fio de transmissão e perdas**: A potência perdida nos fios é R do fio vezes i ao quadrado. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

## 3. Aprofundamento Técnico e Mecanismos

Em **fio de transmissão e perdas**, o mecanismo é o seguinte. A potência perdida nos fios é R do fio vezes i ao quadrado. Transmitir em alta tensão reduz a corrente para a mesma potência entregue e corta as perdas pelo quadrado. Por isso linhas de transmissão usam centenas de milhares de volts. Guarde também a ordem de grandeza esperada, porque o ENEM troca com frequência gramas por quilogramas, centímetros por metros ou graus Celsius por kelvin para testar se você percebe a troca antes de calcular. Contraste útil com o conceito vizinho, **potência máxima e fusível do aparelho**: Cada aparelho e cada fio suportam uma corrente máxima sem superaquecer. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

Em **potência máxima e fusível do aparelho**, o mecanismo é o seguinte. Cada aparelho e cada fio suportam uma corrente máxima sem superaquecer. Potência total ligada ao mesmo tempo soma as correntes e pode derrubar o disjuntor. Dimensionar o circuito é comparar a soma das potências com o limite da instalação. Quando o enunciado trouxer um contexto novo, procure primeiro o fenômeno conhecido por trás dele; o cenário muda, mas o mecanismo físico cobrado continua o mesmo. Contraste útil com o conceito vizinho, **energia por carga e por tempo**: Tensão mede energia por carga e potência mede energia por tempo; multiplicar tensão por corrente combina as duas e dá energia por tempo. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

![Diagrama dos conceitos de Tensão e Potência Elétrica](images/tensao-potencia-eletrica.webp)

Em **energia por carga e por tempo**, o mecanismo é o seguinte. Tensão mede energia por carga e potência mede energia por tempo; multiplicar tensão por corrente combina as duas e dá energia por tempo. Conferir unidades é o teste rápido de qualquer fórmula elétrica. Volt vezes ampère é watt, sem exceção. A comparação com o conceito vizinho é o que fixa o aprendizado: os dois aparecem juntos nas alternativas justamente porque compartilham parte do vocabulário e diferem no significado físico. Contraste útil com o conceito vizinho, **potência fora da tensão nominal**: A resistência do aparelho, calculada dos valores nominais, é aproximadamente fixa. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

As relações centrais desta aula, já com a convenção de sinais adotada no texto, são:

$$P=P_{\text{nominal}}\left(\dfrac{U}{U_{\text{nominal}}}\right)^{2}$$

$$R=\dfrac{U_{\text{nominal}}^{2}}{P_{\text{nominal}}}$$

$$P_{\text{perda}}=R_{\text{fio}}\,i^{2}$$

Antes de substituir números, confira se todas as grandezas estão em unidades coerentes do Sistema Internacional e se o sinal de cada termo combina com a convenção adotada. Essa conferência de dez segundos elimina a maioria dos distratores numéricos.

A dependência quadrática da potência com a tensão explica lâmpadas queimadas, gráficos em parábola e a transmissão em alta tensão. Quem domina a razão ao quadrado resolve a família inteira dessas questões.

Para consolidar, percorra mentalmente a sequência completa do tema: potência fora da tensão nominal; resistência a partir da etiqueta; gráfico potência por tensão; fio de transmissão e perdas; potência máxima e fusível do aparelho; energia por carga e por tempo. Cada elo dessa sequência responde a uma pergunta diferente, o que é, como funciona, onde aparece e o que acontece quando falha, e as questões bem construídas cobram justamente a passagem de um elo para o seguinte. Note que o sinal não é enfeite: ele codifica sentido de transferência, de deslocamento ou de posição em relação à convenção adotada, e muitos erros nascem de ignorar essa convenção. Confira sempre o resultado pela unidade final: se a conta deveria dar joules e deu graus, ou deveria dar metros e deu dioptrias, a relação escolhida está errada, por mais bonita que a álgebra pareça.

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM cobra tensão e potência elétrica menos pela definição decorada e mais pela interpretação de situações: um gráfico, uma tabela de tempos, um experimento, uma situação de trânsito ou um fenômeno cotidiano. A estratégia é identificar qual dos seis conceitos está em jogo, reconstruir a cadeia causal e só então ler as alternativas, eliminando as que invertem causa e efeito ou trocam um conceito pelo vizinho.

Uma pegadinha frequente afirma que ligar a lâmpada em metade da tensão reduz a potência à metade. Isso está errado: reduz a um quarto, pelo quadrado da razão de tensões.

Uma pegadinha frequente afirma que transmitir energia em alta tensão aumenta as perdas nos fios. Isso está errado: alta tensão reduz a corrente e as perdas caem com o quadrado da corrente.

Uma pegadinha frequente afirma que a potência nominal é a potência consumida em qualquer ligação. Isso está errado: ela só vale na tensão nominal indicada na etiqueta.

## 5. Exemplo Resolvido Passo a Passo

Uma lâmpada de cem watts e duzentos volts é ligada em cem volts. Passo um: a resistência é duzentos ao quadrado sobre cem, quatrocentos ohms.

Passo dois: em cem volts, a potência é cem ao quadrado sobre quatrocentos, vinte e cinco watts.

Passo três: metade da tensão gerou um quarto da potência, e o brilho cai drasticamente.

Síntese para revisão ativa: Potência varia com o quadrado da tensão. R da etiqueta: U nominal ao quadrado sobre P nominal. Gráfico P por U é parábola. Alta tensão de transmissão corta perdas. Volt vezes ampère é watt. Releia essa síntese tentando explicar cada frase em voz alta, com um exemplo próprio; onde a explicação travar, volte ao conceito correspondente, porque é ali que a questão vai explorar a lacuna.

## Pontos-chave

- Potência varia com o quadrado da tensão.
- R da etiqueta: U nominal ao quadrado sobre P nominal.
- Gráfico P por U é parábola.
- Alta tensão de transmissão corta perdas.
- Volt vezes ampère é watt.

## Fontes

- RAMALHO JÚNIOR, Francisco; NICOLAU, Gilberto Ferraro; SOARES, Paulo Antonio de Toledo. Os Fundamentos da Física. São Paulo: Moderna.
- HALLIDAY, David; RESNICK, Robert; WALKER, Jearl. Fundamentos de Física: Eletromagnetismo. Rio de Janeiro: LTC.
- INEP. Matriz de Referência do ENEM: Ciências da Natureza e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
