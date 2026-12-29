# 47.2 - 2ª Lei da Termodinâmica: Aprofundamento e Aplicações

## 1. Intuição e Cenário Real

Um motor de carro aproveita cerca de um quarto da energia do combustível; o resto sai pelo escapamento e pelo radiador. Existe um teto teórico para esse aproveitamento, calculado por Carnot em mil oitocentos e vinte e quatro, que nenhuma engenharia ultrapassa.

Esta aula organiza o tema em seis ideias centrais: **rendimento de uma máquina térmica**, **ciclo de Carnot**, **rendimento máximo de Carnot**, **coeficiente de desempenho de refrigeradores**, **fontes térmicas e temperaturas absolutas**, **limites práticos de rendimento**. Nesta parte de aprofundamento, o objetivo é conectar os mecanismos entre si e aplicar cada ideia a situações experimentais, gráficas e cotidianas. Quem domina essas seis ideias e as relações entre elas resolve a maioria das questões do tema, porque as questões variam o contexto, mas cobram sempre os mesmos mecanismos.

Como roteiro de leitura, guarde a frase central de cada ideia: O rendimento é a razão entre o trabalho realizado e o calor retirado da fonte quente, sempre menor que um. O ciclo de Carnot, com duas isotérmicas e duas adiabáticas reversíveis, é a máquina ideal de maior rendimento possível entre duas fontes. O rendimento de Carnot é um menos a razão entre a temperatura absoluta da fonte fria e a da fonte quente. Para geladeiras e ares-condicionados, o desempenho é o calor retirado da fonte fria dividido pelo trabalho consumido, e pode ser maior que um. Nas fórmulas de rendimento e de Carnot entram sempre temperaturas absolutas em kelvin das fontes quente e fria. Atrito, trocas de calor irreversíveis e materiais que não suportam temperaturas extremas mantêm máquinas reais abaixo do teto de Carnot. Ao longo da aula, cada frase dessas será desdobrada em mecanismo, exemplo e pegadinha, para que a definição vire ferramenta de resolução e não apenas texto decorado.

## 2. Fundamentos Básicos

O conceito de **rendimento de uma máquina térmica** merece atenção especial. O rendimento é a razão entre o trabalho realizado e o calor retirado da fonte quente, sempre menor que um. Motores reais ficam tipicamente entre vinte e quarenta por cento. O ponto decisivo não é decorar a fórmula isolada, mas saber o que cada símbolo mede, em que unidade ele entra e o que acontece com o resultado quando uma grandeza dobra ou cai pela metade. Contraste útil com o conceito vizinho, **ciclo de Carnot**: O ciclo de Carnot, com duas isotérmicas e duas adiabáticas reversíveis, é a máquina ideal de maior rendimento possível entre duas fontes. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

O conceito de **ciclo de Carnot** merece atenção especial. O ciclo de Carnot, com duas isotérmicas e duas adiabáticas reversíveis, é a máquina ideal de maior rendimento possível entre duas fontes. Nenhuma máquina real entre as mesmas temperaturas o supera. Guarde também a ordem de grandeza esperada, porque o ENEM troca com frequência gramas por quilogramas, centímetros por metros ou graus Celsius por kelvin para testar se você percebe a troca antes de calcular. Contraste útil com o conceito vizinho, **rendimento máximo de Carnot**: O rendimento de Carnot é um menos a razão entre a temperatura absoluta da fonte fria e a da fonte quente. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

O conceito de **rendimento máximo de Carnot** merece atenção especial. O rendimento de Carnot é um menos a razão entre a temperatura absoluta da fonte fria e a da fonte quente. Só seria cem por cento com fonte fria a zero kelvin, inatingível. Quando o enunciado trouxer um contexto novo, procure primeiro o fenômeno conhecido por trás dele; o cenário muda, mas o mecanismo físico cobrado continua o mesmo. Contraste útil com o conceito vizinho, **coeficiente de desempenho de refrigeradores**: Para geladeiras e ares-condicionados, o desempenho é o calor retirado da fonte fria dividido pelo trabalho consumido, e pode ser maior que um. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

## 3. Aprofundamento Técnico e Mecanismos

Em **coeficiente de desempenho de refrigeradores**, o mecanismo é o seguinte. Para geladeiras e ares-condicionados, o desempenho é o calor retirado da fonte fria dividido pelo trabalho consumido, e pode ser maior que um. Valores típicos ficam entre dois e cinco. Quando o enunciado trouxer um contexto novo, procure primeiro o fenômeno conhecido por trás dele; o cenário muda, mas o mecanismo físico cobrado continua o mesmo. Contraste útil com o conceito vizinho, **fontes térmicas e temperaturas absolutas**: Nas fórmulas de rendimento e de Carnot entram sempre temperaturas absolutas em kelvin das fontes quente e fria. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

Em **fontes térmicas e temperaturas absolutas**, o mecanismo é o seguinte. Nas fórmulas de rendimento e de Carnot entram sempre temperaturas absolutas em kelvin das fontes quente e fria. Usar Celsius é o erro clássico que a questão espera. A comparação com o conceito vizinho é o que fixa o aprendizado: os dois aparecem juntos nas alternativas justamente porque compartilham parte do vocabulário e diferem no significado físico. Contraste útil com o conceito vizinho, **limites práticos de rendimento**: Atrito, trocas de calor irreversíveis e materiais que não suportam temperaturas extremas mantêm máquinas reais abaixo do teto de Carnot. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

![Diagrama dos conceitos de 2ª Lei da Termodinâmica](images/segunda-lei-termodinamica.webp)

Em **limites práticos de rendimento**, o mecanismo é o seguinte. Atrito, trocas de calor irreversíveis e materiais que não suportam temperaturas extremas mantêm máquinas reais abaixo do teto de Carnot. Elevar a temperatura da fonte quente é o caminho clássico para melhorar o rendimento. Pense nos casos-limite: variação nula, equilíbrio atingido ou incidência perpendicular revelam se a relação faz sentido e eliminam alternativas que só parecem plausíveis. Contraste útil com o conceito vizinho, **rendimento de uma máquina térmica**: O rendimento é a razão entre o trabalho realizado e o calor retirado da fonte quente, sempre menor que um. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

As relações centrais desta aula, já com a convenção de sinais adotada no texto, são:

$$\eta = \dfrac{W}{Q_{\text{quente}}} = 1 - \dfrac{Q_{\text{fria}}}{Q_{\text{quente}}}$$

$$\eta_{\text{Carnot}} = 1 - \dfrac{T_{\text{fria}}}{T_{\text{quente}}}$$

$$\text{COP} = \dfrac{Q_{\text{fria}}}{W}$$

Antes de substituir números, confira se todas as grandezas estão em unidades coerentes do Sistema Internacional e se o sinal de cada termo combina com a convenção adotada. Essa conferência de dez segundos elimina a maioria dos distratores numéricos.

Rendimento mede a máquina real, Carnot fixa o teto teórico entre as mesmas fontes e o COP mede o refrigerador. As temperaturas absolutas das fontes decidem o limite antes de qualquer engenharia.

Para consolidar, percorra mentalmente a sequência completa do tema: rendimento de uma máquina térmica; ciclo de carnot; rendimento máximo de carnot; coeficiente de desempenho de refrigeradores; fontes térmicas e temperaturas absolutas; limites práticos de rendimento. Cada elo dessa sequência responde a uma pergunta diferente, o que é, como funciona, onde aparece e o que acontece quando falha, e as questões bem construídas cobram justamente a passagem de um elo para o seguinte. Note que o sinal não é enfeite: ele codifica sentido de transferência, de deslocamento ou de posição em relação à convenção adotada, e muitos erros nascem de ignorar essa convenção. O ponto decisivo não é decorar a fórmula isolada, mas saber o que cada símbolo mede, em que unidade ele entra e o que acontece com o resultado quando uma grandeza dobra ou cai pela metade.

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM cobra 2ª lei da termodinâmica menos pela definição decorada e mais pela interpretação de situações: um gráfico, uma tabela de tempos, um experimento, uma situação de trânsito ou um fenômeno cotidiano. A estratégia é identificar qual dos seis conceitos está em jogo, reconstruir a cadeia causal e só então ler as alternativas, eliminando as que invertem causa e efeito ou trocam um conceito pelo vizinho.

Uma pegadinha frequente afirma que o rendimento de Carnot pode chegar a cem por cento com boa tecnologia. Isso está errado: só com fonte fria a zero kelvin, o que é inatingível; o teto é sempre menor que um.

Uma pegadinha frequente afirma que coeficiente de desempenho maior que um viola a conservação de energia. Isso está errado: ele compara calor movido com trabalho gasto; a energia total continua conservada.

Uma pegadinha frequente afirma que para calcular Carnot entre cem e zero graus Celsius, usa-se um menos zero sobre cem. Isso está errado: as temperaturas devem estar em kelvin: trezentos e setenta e três e duzentos e setenta e três.

## 5. Exemplo Resolvido Passo a Passo

Uma máquina de Carnot opera entre fonte quente a seiscentos kelvin e fonte fria a trezentos kelvin. Passo um: o rendimento máximo é um menos trezentos sobre seiscentos.

Passo dois: trezentos sobre seiscentos é zero vírgula cinco, logo o rendimento máximo é cinquenta por cento.

Passo três: recebendo mil joules da fonte quente, ela entregaria no máximo quinhentos joules de trabalho, rejeitando os outros quinhentos.

Síntese para revisão ativa: Rendimento é trabalho sobre calor quente. Carnot é o teto entre duas fontes. Rendimento de Carnot usa kelvin das fontes. COP de refrigerador pode passar de um. Fonte quente mais quente eleva o teto. Releia essa síntese tentando explicar cada frase em voz alta, com um exemplo próprio; onde a explicação travar, volte ao conceito correspondente, porque é ali que a questão vai explorar a lacuna.

## Pontos-chave

- Rendimento é trabalho sobre calor quente.
- Carnot é o teto entre duas fontes.
- Rendimento de Carnot usa kelvin das fontes.
- COP de refrigerador pode passar de um.
- Fonte quente mais quente eleva o teto.

## Fontes

- RAMALHO JÚNIOR, Francisco; NICOLAU, Gilberto Ferraro; SOARES, Paulo Antonio de Toledo. Os Fundamentos da Física. São Paulo: Moderna.
- HALLIDAY, David; RESNICK, Robert; WALKER, Jearl. Fundamentos de Física: Gravitação, Ondas e Termodinâmica. Rio de Janeiro: LTC.
- INEP. Matriz de Referência do ENEM: Ciências da Natureza e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
