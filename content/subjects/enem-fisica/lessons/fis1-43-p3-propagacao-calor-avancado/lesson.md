# 43.3 - Propagação de Calor: Avançado e Pegadinhas do ENEM

## 1. Intuição e Cenário Real

Uma barra de ferro aquecida passa do vermelho escuro ao laranja e depois ao branco, irradiando cada vez muito mais energia. A potência irradiada cresce com a quarta potência da temperatura absoluta, uma dependência brutal. Cor, superfície e temperatura decidem quanto um corpo troca por radiação.

Esta aula organiza o tema em seis ideias centrais: **lei de Stefan-Boltzmann**, **corpo negro e emissividade**, **absorção e cor das superfícies**, **lei do resfriamento de Newton**, **radiação e temperatura de equilíbrio**, **janelas duplas e isolamento moderno**. Nesta parte avançada, o objetivo é dominar as fronteiras entre conceitos parecidos, os casos-limite e as armadilhas que o ENEM monta com esse conteúdo. Quem domina essas seis ideias e as relações entre elas resolve a maioria das questões do tema, porque as questões variam o contexto, mas cobram sempre os mesmos mecanismos.

Como roteiro de leitura, guarde a frase central de cada ideia: A potência irradiada por um corpo negro é proporcional à área e à quarta potência da temperatura absoluta. Um corpo negro ideal absorve toda a radiação incidente e é também o melhor emissor; corpos reais emitem uma fração disso, dada pela emissividade. Superfícies escuras absorvem mais radiação solar e aquecem mais ao sol que superfícies claras, que refletem boa parte. Para diferenças moderadas de temperatura, a taxa de resfriamento de um corpo é aproximadamente proporcional à diferença entre sua temperatura e a do ambiente. Um objeto ao sol atinge equilíbrio quando a potência absorvida iguala a potência emitida e perdida por outros mecanismos. Vidros duplos com camada de ar ou gás inerte reduzem condução e convecção, e revestimentos de baixa emissividade cortam a irradiação. Ao longo da aula, cada frase dessas será desdobrada em mecanismo, exemplo e pegadinha, para que a definição vire ferramenta de resolução e não apenas texto decorado.

## 2. Fundamentos Básicos

O conceito de **lei de Stefan-Boltzmann** merece atenção especial. A potência irradiada por um corpo negro é proporcional à área e à quarta potência da temperatura absoluta. Dobrar a temperatura em kelvin multiplica a potência irradiada por dezesseis. Em prova, sublinhe as unidades e os instantes do enunciado, porque eles indicam exatamente qual grandeza a questão pede e quais conversões são necessárias. Contraste útil com o conceito vizinho, **corpo negro e emissividade**: Um corpo negro ideal absorve toda a radiação incidente e é também o melhor emissor; corpos reais emitem uma fração disso, dada pela emissividade. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

O conceito de **corpo negro e emissividade** merece atenção especial. Um corpo negro ideal absorve toda a radiação incidente e é também o melhor emissor; corpos reais emitem uma fração disso, dada pela emissividade. Superfícies escuras e rugosas têm emissividade alta, as polidas e claras têm baixa. Confira sempre o resultado pela unidade final: se a conta deveria dar joules e deu graus, ou deveria dar metros e deu dioptrias, a relação escolhida está errada, por mais bonita que a álgebra pareça. Contraste útil com o conceito vizinho, **absorção e cor das superfícies**: Superfícies escuras absorvem mais radiação solar e aquecem mais ao sol que superfícies claras, que refletem boa parte. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

O conceito de **absorção e cor das superfícies** merece atenção especial. Superfícies escuras absorvem mais radiação solar e aquecem mais ao sol que superfícies claras, que refletem boa parte. É por isso que telhados claros e roupas claras são mais frescos no verão. Repare na lógica do modelo: primeiro identifique as grandezas envolvidas e o sinal ou a convenção adotada, depois escolha a relação que liga exatamente os dados conhecidos à incógnita, sem carregar informação desnecessária. Contraste útil com o conceito vizinho, **lei do resfriamento de Newton**: Para diferenças moderadas de temperatura, a taxa de resfriamento de um corpo é aproximadamente proporcional à diferença entre sua temperatura e a do ambiente. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

## 3. Aprofundamento Técnico e Mecanismos

Em **lei do resfriamento de Newton**, o mecanismo é o seguinte. Para diferenças moderadas de temperatura, a taxa de resfriamento de um corpo é aproximadamente proporcional à diferença entre sua temperatura e a do ambiente. O resfriamento é rápido no início e desacelera ao se aproximar do equilíbrio. A leitura correta exige separar grandezas parecidas que medem coisas diferentes; vários distratores trocam esses pares e soam plausíveis para quem leu com pressa. Contraste útil com o conceito vizinho, **radiação e temperatura de equilíbrio**: Um objeto ao sol atinge equilíbrio quando a potência absorvida iguala a potência emitida e perdida por outros mecanismos. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

Em **radiação e temperatura de equilíbrio**, o mecanismo é o seguinte. Um objeto ao sol atinge equilíbrio quando a potência absorvida iguala a potência emitida e perdida por outros mecanismos. Painéis solares térmicos exploram absorção alta e perdas baixas para aquecer água. Relacione o conceito ao próximo passo do curso: temperatura, calor, trabalho e energia são linguagens conectadas, assim como raio, imagem e distância na óptica. Contraste útil com o conceito vizinho, **janelas duplas e isolamento moderno**: Vidros duplos com camada de ar ou gás inerte reduzem condução e convecção, e revestimentos de baixa emissividade cortam a irradiação. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

![Diagrama dos conceitos de Propagação de Calor](images/propagacao-calor.webp)

Em **janelas duplas e isolamento moderno**, o mecanismo é o seguinte. Vidros duplos com camada de ar ou gás inerte reduzem condução e convecção, e revestimentos de baixa emissividade cortam a irradiação. O conjunto pode reduzir o fluxo de calor a uma fração do vidro simples. Em prova, sublinhe as unidades e os instantes do enunciado, porque eles indicam exatamente qual grandeza a questão pede e quais conversões são necessárias. Contraste útil com o conceito vizinho, **lei de Stefan-Boltzmann**: A potência irradiada por um corpo negro é proporcional à área e à quarta potência da temperatura absoluta. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

As relações centrais desta aula, já com a convenção de sinais adotada no texto, são:

$$P = \varepsilon\,\sigma\,A\,T^{4}$$

$$\dfrac{dT}{dt} = -k\,(T - T_{\text{amb}})$$

Antes de substituir números, confira se todas as grandezas estão em unidades coerentes do Sistema Internacional e se o sinal de cada termo combina com a convenção adotada. Essa conferência de dez segundos elimina a maioria dos distratores numéricos.

Stefan-Boltzmann governa quanto se irradia, a emissividade ajusta para corpos reais e o resfriamento de Newton descreve a aproximação do equilíbrio. Juntos, explicam do filamento da lâmpada ao telhado claro.

Para consolidar, percorra mentalmente a sequência completa do tema: lei de stefan-boltzmann; corpo negro e emissividade; absorção e cor das superfícies; lei do resfriamento de newton; radiação e temperatura de equilíbrio; janelas duplas e isolamento moderno. Cada elo dessa sequência responde a uma pergunta diferente, o que é, como funciona, onde aparece e o que acontece quando falha, e as questões bem construídas cobram justamente a passagem de um elo para o seguinte. Quando o enunciado trouxer um contexto novo, procure primeiro o fenômeno conhecido por trás dele; o cenário muda, mas o mecanismo físico cobrado continua o mesmo. Guarde também a ordem de grandeza esperada, porque o ENEM troca com frequência gramas por quilogramas, centímetros por metros ou graus Celsius por kelvin para testar se você percebe a troca antes de calcular.

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM cobra propagação de calor menos pela definição decorada e mais pela interpretação de situações: um gráfico, uma tabela de tempos, um experimento, uma situação de trânsito ou um fenômeno cotidiano. A estratégia é identificar qual dos seis conceitos está em jogo, reconstruir a cadeia causal e só então ler as alternativas, eliminando as que invertem causa e efeito ou trocam um conceito pelo vizinho.

Uma pegadinha frequente afirma que dobrar a temperatura em Celsius dobra a potência irradiada. Isso está errado: a lei usa kelvin e quarta potência; dobrar o kelvin multiplica a potência por dezesseis.

Uma pegadinha frequente afirma que um corpo negro é aquele pintado de preto fosco comum. Isso está errado: corpo negro é um ideal físico de absorção total; tinta preta apenas se aproxima dele.

Uma pegadinha frequente afirma que um café quente esfria em ritmo constante até a temperatura ambiente. Isso está errado: o ritmo cai à medida que a diferença de temperatura diminui, em curva exponencial.

## 5. Exemplo Resolvido Passo a Passo

Um corpo negro a trezentos kelvin irradia certa potência por metro quadrado. Passo um: ao aquecer para seiscentos kelvin, a temperatura absoluta dobra.

Passo dois: a potência cresce com a quarta potência, dois elevado a quatro, dezesseis vezes maior.

Passo três: é por isso que fornos e filamentos incandescentes perdem tanta energia por radiação e precisam de isolamento e blindagem.

Síntese para revisão ativa: Potência irradiada cresce com T elevado a quatro. Emissividade mede a fração do corpo negro ideal. Superfície escura absorve e emite mais. Resfriamento desacelera perto do equilíbrio. Vidro duplo ataca condução, convecção e irradiação. Releia essa síntese tentando explicar cada frase em voz alta, com um exemplo próprio; onde a explicação travar, volte ao conceito correspondente, porque é ali que a questão vai explorar a lacuna.

## Pontos-chave

- Potência irradiada cresce com T elevado a quatro.
- Emissividade mede a fração do corpo negro ideal.
- Superfície escura absorve e emite mais.
- Resfriamento desacelera perto do equilíbrio.
- Vidro duplo ataca condução, convecção e irradiação.

## Fontes

- RAMALHO JÚNIOR, Francisco; NICOLAU, Gilberto Ferraro; SOARES, Paulo Antonio de Toledo. Os Fundamentos da Física. São Paulo: Moderna.
- HALLIDAY, David; RESNICK, Robert; WALKER, Jearl. Fundamentos de Física: Gravitação, Ondas e Termodinâmica. Rio de Janeiro: LTC.
- INEP. Matriz de Referência do ENEM: Ciências da Natureza e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
