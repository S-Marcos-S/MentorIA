# 34.1 - Resolução de Circuitos Elétricos: Fundamentos

## 1. Intuição e Cenário Real

Diante de um circuito desconhecido, o caminho seguro é um roteiro: redesenhar, identificar associações, reduzir, calcular a corrente principal e só então detalhar cada elemento. Método geral vale mais que decorar casos particulares.

Esta aula organiza o tema em seis ideias centrais: **leitura do esquema**, **redesenho do circuito**, **redução das associações**, **corrente principal e tensões**, **grandezas pedidas e conferência**, **instrumentos no esquema**. Na parte de fundamentos, o objetivo é construir o vocabulário e o mecanismo básico de cada ideia, sempre ligando o conceito a um exemplo observável. Quem domina essas seis ideias e as relações entre elas resolve a maioria das questões do tema, porque as questões variam o contexto, mas cobram sempre os mesmos mecanismos.

Como roteiro de leitura, guarde a frase central de cada ideia: Identifique fontes, resistores, chaves e instrumentos, e marque os nós com letras. Reorganize o desenho colocando a fonte à esquerda e os ramos em ordem, sem cruzar fios desnecessariamente. Substitua grupos em série e em paralelo por suas equivalentes, de dentro para fora, até sobrar um resistor único ou um laço simples. Com a equivalente e a fonte, calcule a corrente total e as tensões dos trechos principais. Volte ao enunciado e responda exatamente o que foi pedido, com unidades. Amperímetros ideais são fios e voltímetros ideais são circuitos abertos para efeito de redução. Ao longo da aula, cada frase dessas será desdobrada em mecanismo, exemplo e pegadinha, para que a definição vire ferramenta de resolução e não apenas texto decorado.

## 2. Fundamentos Básicos

O conceito de **leitura do esquema** merece atenção especial. Identifique fontes, resistores, chaves e instrumentos, e marque os nós com letras. Pontos ligados por fio ideal têm o mesmo potencial e recebem a mesma letra. Essa marcação revela séries e paralelos escondidos. Confira sempre o resultado pela unidade final: se a conta deveria dar joules e deu graus, ou deveria dar metros e deu dioptrias, a relação escolhida está errada, por mais bonita que a álgebra pareça. Contraste útil com o conceito vizinho, **redesenho do circuito**: Reorganize o desenho colocando a fonte à esquerda e os ramos em ordem, sem cruzar fios desnecessariamente. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

O conceito de **redesenho do circuito** merece atenção especial. Reorganize o desenho colocando a fonte à esquerda e os ramos em ordem, sem cruzar fios desnecessariamente. Circuitos redesenhados costumam revelar a estrutura verdadeira. Muitos problemas difíceis são desenhos confusos de circuitos simples. Repare na lógica do modelo: primeiro identifique as grandezas envolvidas e o sinal ou a convenção adotada, depois escolha a relação que liga exatamente os dados conhecidos à incógnita, sem carregar informação desnecessária. Contraste útil com o conceito vizinho, **redução das associações**: Substitua grupos em série e em paralelo por suas equivalentes, de dentro para fora, até sobrar um resistor único ou um laço simples. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

O conceito de **redução das associações** merece atenção especial. Substitua grupos em série e em paralelo por suas equivalentes, de dentro para fora, até sobrar um resistor único ou um laço simples. Anote cada etapa para poder desfazer depois. A redução é o coração da resolução. O ponto decisivo não é decorar a fórmula isolada, mas saber o que cada símbolo mede, em que unidade ele entra e o que acontece com o resultado quando uma grandeza dobra ou cai pela metade. Contraste útil com o conceito vizinho, **corrente principal e tensões**: Com a equivalente e a fonte, calcule a corrente total e as tensões dos trechos principais. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

## 3. Aprofundamento Técnico e Mecanismos

Em **corrente principal e tensões**, o mecanismo é o seguinte. Com a equivalente e a fonte, calcule a corrente total e as tensões dos trechos principais. Depois desfaça as reduções, distribuindo correntes nos paralelos e tensões nas séries. Trabalhar de fora para dentro evita becos sem saída. Repare na lógica do modelo: primeiro identifique as grandezas envolvidas e o sinal ou a convenção adotada, depois escolha a relação que liga exatamente os dados conhecidos à incógnita, sem carregar informação desnecessária. Contraste útil com o conceito vizinho, **grandezas pedidas e conferência**: Volte ao enunciado e responda exatamente o que foi pedido, com unidades. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

Em **grandezas pedidas e conferência**, o mecanismo é o seguinte. Volte ao enunciado e responda exatamente o que foi pedido, com unidades. Confira pelo balanço de potências ou por uma lei de Kirchhoff não usada. Resposta sem unidade está incompleta. O ponto decisivo não é decorar a fórmula isolada, mas saber o que cada símbolo mede, em que unidade ele entra e o que acontece com o resultado quando uma grandeza dobra ou cai pela metade. Contraste útil com o conceito vizinho, **instrumentos no esquema**: Amperímetros ideais são fios e voltímetros ideais são circuitos abertos para efeito de redução. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

![Diagrama dos conceitos de Resolução de Circuitos Elétricos](images/resolucao-circuitos-eletricos.webp)

Em **instrumentos no esquema**, o mecanismo é o seguinte. Amperímetros ideais são fios e voltímetros ideais são circuitos abertos para efeito de redução. Substituí-los assim simplifica o circuito sem perder as leituras, que são a corrente do ramo e a tensão entre os pontos. É um atalho clássico de prova. Guarde também a ordem de grandeza esperada, porque o ENEM troca com frequência gramas por quilogramas, centímetros por metros ou graus Celsius por kelvin para testar se você percebe a troca antes de calcular. Contraste útil com o conceito vizinho, **leitura do esquema**: Identifique fontes, resistores, chaves e instrumentos, e marque os nós com letras. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

As relações centrais desta aula, já com a convenção de sinais adotada no texto, são:

$$R_{\text{eq}}=\dfrac{U_{\text{total}}}{i_{\text{total}}}$$

Antes de substituir números, confira se todas as grandezas estão em unidades coerentes do Sistema Internacional e se o sinal de cada termo combina com a convenção adotada. Essa conferência de dez segundos elimina a maioria dos distratores numéricos.

Marcar nós, redesenhar, reduzir, detalhar e conferir: o roteiro geral de resolução de circuitos. Instrumentos ideais entram na redução como fio e circuito aberto.

Para consolidar, percorra mentalmente a sequência completa do tema: leitura do esquema; redesenho do circuito; redução das associações; corrente principal e tensões; grandezas pedidas e conferência; instrumentos no esquema. Cada elo dessa sequência responde a uma pergunta diferente, o que é, como funciona, onde aparece e o que acontece quando falha, e as questões bem construídas cobram justamente a passagem de um elo para o seguinte. A comparação com o conceito vizinho é o que fixa o aprendizado: os dois aparecem juntos nas alternativas justamente porque compartilham parte do vocabulário e diferem no significado físico. Relacione o conceito ao próximo passo do curso: temperatura, calor, trabalho e energia são linguagens conectadas, assim como raio, imagem e distância na óptica.

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM cobra resolução de circuitos elétricos menos pela definição decorada e mais pela interpretação de situações: um gráfico, uma tabela de tempos, um experimento, uma situação de trânsito ou um fenômeno cotidiano. A estratégia é identificar qual dos seis conceitos está em jogo, reconstruir a cadeia causal e só então ler as alternativas, eliminando as que invertem causa e efeito ou trocam um conceito pelo vizinho.

Uma pegadinha frequente afirma que o desenho original do circuito sempre mostra a estrutura verdadeira. Isso está errado: redesenhar marcando nós revela séries e paralelos escondidos.

Uma pegadinha frequente afirma que voltímetro ideal deve ser tratado como fio na redução. Isso está errado: ele é circuito aberto; o amperímetro ideal é que é fio.

Uma pegadinha frequente afirma que responder sem unidades é aceitável se o número estiver certo. Isso está errado: unidade faz parte da resposta física.

## 5. Exemplo Resolvido Passo a Passo

Um circuito tem fonte de vinte e quatro volts, resistor de quatro ohms em série com o paralelo de doze e seis ohms. Passo um: o paralelo equivale a quatro ohms.

Passo dois: a resistência total é oito ohms e a corrente principal é três ampères.

Passo três: a tensão no paralelo é doze volts, com correntes de um e dois ampères nos ramos.

Síntese para revisão ativa: Marque nós de mesmo potencial. Redesenhe antes de calcular. Reduza de dentro para fora. Detalhe de fora para dentro. Confira pelo balanço de potências. Releia essa síntese tentando explicar cada frase em voz alta, com um exemplo próprio; onde a explicação travar, volte ao conceito correspondente, porque é ali que a questão vai explorar a lacuna.

## Pontos-chave

- Marque nós de mesmo potencial.
- Redesenhe antes de calcular.
- Reduza de dentro para fora.
- Detalhe de fora para dentro.
- Confira pelo balanço de potências.

## Fontes

- RAMALHO JÚNIOR, Francisco; NICOLAU, Gilberto Ferraro; SOARES, Paulo Antonio de Toledo. Os Fundamentos da Física. São Paulo: Moderna.
- HALLIDAY, David; RESNICK, Robert; WALKER, Jearl. Fundamentos de Física: Eletromagnetismo. Rio de Janeiro: LTC.
- INEP. Matriz de Referência do ENEM: Ciências da Natureza e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
