# 25.2 - 2ª Lei de Ohm: Fusíveis e Disjuntores: Aprofundamento e Aplicações

## 1. Intuição e Cenário Real

Quando muitos aparelhos ligam ao mesmo tempo ou um fio desencapado encosta no outro, algo precisa interromper a corrente antes que o aquecimento vire incêndio. Fusíveis e disjuntores são os guardiões da instalação, dimensionados pela corrente que os fios suportam.

Esta aula organiza o tema em seis ideias centrais: **sobrecarga e curto-circuito**, **fusível**, **disjuntor termomagnético**, **dimensionamento da proteção**, **corrente nominal e efeito Joule**, **aterramento e disjuntor diferencial**. Nesta parte de aprofundamento, o objetivo é conectar os mecanismos entre si e aplicar cada ideia a situações experimentais, gráficas e cotidianas. Quem domina essas seis ideias e as relações entre elas resolve a maioria das questões do tema, porque as questões variam o contexto, mas cobram sempre os mesmos mecanismos.

Como roteiro de leitura, guarde a frase central de cada ideia: Sobrecarga é corrente acima do previsto por tempo prolongado, como muitos aparelhos na mesma tomada. Elo de metal de baixo ponto de fusão ligado em série com o circuito. Interruptor automático que desarma por aquecimento em sobrecargas e por efeito magnético em curtos-circuitos. O fusível ou disjuntor deve suportar a corrente normal dos aparelhos, mas atuar antes de os fios superaquecerem. O aquecimento dos fios cresce com o quadrado da corrente, por isso pequenas sobrecargas já importam. O fio terra oferece caminho seguro para correntes de fuga, protegendo pessoas de choques em carcaças metálicas. Ao longo da aula, cada frase dessas será desdobrada em mecanismo, exemplo e pegadinha, para que a definição vire ferramenta de resolução e não apenas texto decorado.

## 2. Fundamentos Básicos

O conceito de **sobrecarga e curto-circuito** merece atenção especial. Sobrecarga é corrente acima do previsto por tempo prolongado, como muitos aparelhos na mesma tomada. Curto-circuito é contato direto entre fase e neutro, com resistência quase nula e corrente enorme. Ambos aquecem os fios perigosamente, o segundo de forma instantânea. Quando o enunciado trouxer um contexto novo, procure primeiro o fenômeno conhecido por trás dele; o cenário muda, mas o mecanismo físico cobrado continua o mesmo. Contraste útil com o conceito vizinho, **fusível**: Elo de metal de baixo ponto de fusão ligado em série com o circuito. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

O conceito de **fusível** merece atenção especial. Elo de metal de baixo ponto de fusão ligado em série com o circuito. Se a corrente supera o valor nominal, o elo derrete por efeito Joule e abre o circuito. Depois de atuar, o fusível precisa ser substituído por outro de mesmo valor. A comparação com o conceito vizinho é o que fixa o aprendizado: os dois aparecem juntos nas alternativas justamente porque compartilham parte do vocabulário e diferem no significado físico. Contraste útil com o conceito vizinho, **disjuntor termomagnético**: Interruptor automático que desarma por aquecimento em sobrecargas e por efeito magnético em curtos-circuitos. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

O conceito de **disjuntor termomagnético** merece atenção especial. Interruptor automático que desarma por aquecimento em sobrecargas e por efeito magnético em curtos-circuitos. Pode ser religado após corrigida a causa, sem troca de peça. É o padrão dos quadros de distribuição residenciais atuais. Pense nos casos-limite: variação nula, equilíbrio atingido ou incidência perpendicular revelam se a relação faz sentido e eliminam alternativas que só parecem plausíveis. Contraste útil com o conceito vizinho, **dimensionamento da proteção**: O fusível ou disjuntor deve suportar a corrente normal dos aparelhos, mas atuar antes de os fios superaquecerem. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

## 3. Aprofundamento Técnico e Mecanismos

Em **dimensionamento da proteção**, o mecanismo é o seguinte. O fusível ou disjuntor deve suportar a corrente normal dos aparelhos, mas atuar antes de os fios superaquecerem. Trocar por um de valor maior para parar de desarmar elimina a proteção e cria risco de incêndio. A bitola do fio manda no valor da proteção. Esse é um caso em que o gráfico conta a história mais rápido que a álgebra: inclinação, área, patamares e interceptos têm significados físicos diretos que a questão costuma cobrar. Contraste útil com o conceito vizinho, **corrente nominal e efeito Joule**: O aquecimento dos fios cresce com o quadrado da corrente, por isso pequenas sobrecargas já importam. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

Em **corrente nominal e efeito Joule**, o mecanismo é o seguinte. O aquecimento dos fios cresce com o quadrado da corrente, por isso pequenas sobrecargas já importam. A corrente nominal indica o limite seguro contínuo de fios e proteções. Trabalhar perto do limite por horas degrada o isolamento. A leitura correta exige separar grandezas parecidas que medem coisas diferentes; vários distratores trocam esses pares e soam plausíveis para quem leu com pressa. Contraste útil com o conceito vizinho, **aterramento e disjuntor diferencial**: O fio terra oferece caminho seguro para correntes de fuga, protegendo pessoas de choques em carcaças metálicas. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

![Diagrama dos conceitos de 2ª Lei de Ohm: Fusíveis e Disjuntores](images/segunda-lei-ohm-fusiveis-disjuntores.webp)

Em **aterramento e disjuntor diferencial**, o mecanismo é o seguinte. O fio terra oferece caminho seguro para correntes de fuga, protegendo pessoas de choques em carcaças metálicas. O dispositivo diferencial residual detecta fugas pequenas e desliga em milissegundos. Proteção de pessoas e de fios são funções distintas e complementares. Relacione o conceito ao próximo passo do curso: temperatura, calor, trabalho e energia são linguagens conectadas, assim como raio, imagem e distância na óptica. Contraste útil com o conceito vizinho, **sobrecarga e curto-circuito**: Sobrecarga é corrente acima do previsto por tempo prolongado, como muitos aparelhos na mesma tomada. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

As relações centrais desta aula, já com a convenção de sinais adotada no texto, são:

$$P_{\text{aquecimento}}=R\,i^{2}$$

$$i_{\text{curto}}\approx\dfrac{U}{R_{\text{fios}}}$$

Antes de substituir números, confira se todas as grandezas estão em unidades coerentes do Sistema Internacional e se o sinal de cada termo combina com a convenção adotada. Essa conferência de dez segundos elimina a maioria dos distratores numéricos.

Sobrecarga e curto-circuito ameaçam pelo efeito Joule; fusível e disjuntor interrompem a corrente no limite certo. Dimensionar a proteção pela bitola do fio é a regra de ouro da segurança elétrica.

Para consolidar, percorra mentalmente a sequência completa do tema: sobrecarga e curto-circuito; fusível; disjuntor termomagnético; dimensionamento da proteção; corrente nominal e efeito joule; aterramento e disjuntor diferencial. Cada elo dessa sequência responde a uma pergunta diferente, o que é, como funciona, onde aparece e o que acontece quando falha, e as questões bem construídas cobram justamente a passagem de um elo para o seguinte. A leitura correta exige separar grandezas parecidas que medem coisas diferentes; vários distratores trocam esses pares e soam plausíveis para quem leu com pressa. Esse é um caso em que o gráfico conta a história mais rápido que a álgebra: inclinação, área, patamares e interceptos têm significados físicos diretos que a questão costuma cobrar.

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM cobra 2ª lei de ohm: fusíveis e disjuntores menos pela definição decorada e mais pela interpretação de situações: um gráfico, uma tabela de tempos, um experimento, uma situação de trânsito ou um fenômeno cotidiano. A estratégia é identificar qual dos seis conceitos está em jogo, reconstruir a cadeia causal e só então ler as alternativas, eliminando as que invertem causa e efeito ou trocam um conceito pelo vizinho.

Uma pegadinha frequente afirma que se o disjuntor desarma sempre, basta trocar por um maior. Isso está errado: isso elimina a proteção dos fios e cria risco de incêndio.

Uma pegadinha frequente afirma que fusível protege contra choques elétricos em pessoas. Isso está errado: ele protege a instalação contra sobrecorrente; pessoas são protegidas por aterramento e diferencial.

Uma pegadinha frequente afirma que curto-circuito é apenas uma sobrecarga um pouco maior. Isso está errado: no curto a resistência é quase nula e a corrente é enorme e instantânea.

## 5. Exemplo Resolvido Passo a Passo

Um circuito de duzentos e vinte volts alimenta aparelhos que somam três mil e trezentos watts. Passo um: a corrente normal é quinze ampères.

Passo dois: um disjuntor de dez ampères desarmaria no uso normal, e um de quarenta não protegeria fios dimensionados para vinte.

Passo três: a escolha correta fica entre a corrente de uso e o limite dos fios, por exemplo vinte ampères.

Síntese para revisão ativa: Sobrecarga e curto aquecem os fios. Fusível derrete e abre o circuito. Disjuntor desarma e pode ser religado. Proteção é dimensionada pela bitola do fio. Aterramento e diferencial protegem pessoas. Releia essa síntese tentando explicar cada frase em voz alta, com um exemplo próprio; onde a explicação travar, volte ao conceito correspondente, porque é ali que a questão vai explorar a lacuna.

## Pontos-chave

- Sobrecarga e curto aquecem os fios.
- Fusível derrete e abre o circuito.
- Disjuntor desarma e pode ser religado.
- Proteção é dimensionada pela bitola do fio.
- Aterramento e diferencial protegem pessoas.

## Fontes

- RAMALHO JÚNIOR, Francisco; NICOLAU, Gilberto Ferraro; SOARES, Paulo Antonio de Toledo. Os Fundamentos da Física. São Paulo: Moderna.
- HALLIDAY, David; RESNICK, Robert; WALKER, Jearl. Fundamentos de Física: Eletromagnetismo. Rio de Janeiro: LTC.
- INEP. Matriz de Referência do ENEM: Ciências da Natureza e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
