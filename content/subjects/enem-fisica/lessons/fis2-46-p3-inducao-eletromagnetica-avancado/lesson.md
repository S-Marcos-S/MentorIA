# 46.3 - Indução Eletromagnética: Avançado e Pegadinhas do ENEM

## 1. Intuição e Cenário Real

Uma bobina resiste a mudanças da própria corrente, guardando energia no seu campo magnético como um capacitor guarda no campo elétrico. Autoindução explica faíscas ao desligar circuitos e o comportamento de indutores.

Esta aula organiza o tema em seis ideias centrais: **autoindução**, **indutância**, **energia do campo magnético**, **faísca ao desligar**, **indutor em corrente alternada**, **indução mútua**. Nesta parte avançada, o objetivo é dominar as fronteiras entre conceitos parecidos, os casos-limite e as armadilhas que o ENEM monta com esse conteúdo. Quem domina essas seis ideias e as relações entre elas resolve a maioria das questões do tema, porque as questões variam o contexto, mas cobram sempre os mesmos mecanismos.

Como roteiro de leitura, guarde a frase central de cada ideia: Quando a corrente numa bobina varia, o fluxo do próprio campo através dela varia e induz tensão que se opõe à mudança. A indutância mede quanto fluxo a bobina gera por ampère de corrente, dependendo de espiras, área, comprimento e núcleo. A energia armazenada numa bobina com corrente é metade da indutância pelo quadrado da corrente, guardada no campo magnético. Ao abrir um circuito com bobina, a corrente tenta continuar e a tensão induzida pode ficar altíssima, gerando faísca nos contatos. Em corrente alternada, o indutor se opõe às variações e limita a corrente, com oposição maior em frequências altas. A corrente variável numa bobina induz tensão numa bobina vizinha, sem contato elétrico entre elas. Ao longo da aula, cada frase dessas será desdobrada em mecanismo, exemplo e pegadinha, para que a definição vire ferramenta de resolução e não apenas texto decorado.

## 2. Fundamentos Básicos

O conceito de **autoindução** merece atenção especial. Quando a corrente numa bobina varia, o fluxo do próprio campo através dela varia e induz tensão que se opõe à mudança. É a inércia elétrica da bobina. Corrente contínua estacionária não sofre autoindução. O ponto decisivo não é decorar a fórmula isolada, mas saber o que cada símbolo mede, em que unidade ele entra e o que acontece com o resultado quando uma grandeza dobra ou cai pela metade. Contraste útil com o conceito vizinho, **indutância**: A indutância mede quanto fluxo a bobina gera por ampère de corrente, dependendo de espiras, área, comprimento e núcleo. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

O conceito de **indutância** merece atenção especial. A indutância mede quanto fluxo a bobina gera por ampère de corrente, dependendo de espiras, área, comprimento e núcleo. Sua unidade é o henry. Bobinas com núcleo de ferro e muitas espiras têm indutância maior. Guarde também a ordem de grandeza esperada, porque o ENEM troca com frequência gramas por quilogramas, centímetros por metros ou graus Celsius por kelvin para testar se você percebe a troca antes de calcular. Contraste útil com o conceito vizinho, **energia do campo magnético**: A energia armazenada numa bobina com corrente é metade da indutância pelo quadrado da corrente, guardada no campo magnético. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

O conceito de **energia do campo magnético** merece atenção especial. A energia armazenada numa bobina com corrente é metade da indutância pelo quadrado da corrente, guardada no campo magnético. Ao desligar, essa energia precisa ir para algum lugar. É o análogo magnético da energia do capacitor. Quando o enunciado trouxer um contexto novo, procure primeiro o fenômeno conhecido por trás dele; o cenário muda, mas o mecanismo físico cobrado continua o mesmo. Contraste útil com o conceito vizinho, **faísca ao desligar**: Ao abrir um circuito com bobina, a corrente tenta continuar e a tensão induzida pode ficar altíssima, gerando faísca nos contatos. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

## 3. Aprofundamento Técnico e Mecanismos

Em **faísca ao desligar**, o mecanismo é o seguinte. Ao abrir um circuito com bobina, a corrente tenta continuar e a tensão induzida pode ficar altíssima, gerando faísca nos contatos. Interruptores e relés sofrem desgaste por isso. Diodos de proteção dão caminho à corrente da bobina. Guarde também a ordem de grandeza esperada, porque o ENEM troca com frequência gramas por quilogramas, centímetros por metros ou graus Celsius por kelvin para testar se você percebe a troca antes de calcular. Contraste útil com o conceito vizinho, **indutor em corrente alternada**: Em corrente alternada, o indutor se opõe às variações e limita a corrente, com oposição maior em frequências altas. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

Em **indutor em corrente alternada**, o mecanismo é o seguinte. Em corrente alternada, o indutor se opõe às variações e limita a corrente, com oposição maior em frequências altas. Ele bloqueia alternada de alta frequência e deixa passar contínua. É o comportamento inverso ao do capacitor. Quando o enunciado trouxer um contexto novo, procure primeiro o fenômeno conhecido por trás dele; o cenário muda, mas o mecanismo físico cobrado continua o mesmo. Contraste útil com o conceito vizinho, **indução mútua**: A corrente variável numa bobina induz tensão numa bobina vizinha, sem contato elétrico entre elas. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

![Diagrama dos conceitos de Indução Eletromagnética](images/inducao-eletromagnetica.webp)

Em **indução mútua**, o mecanismo é o seguinte. A corrente variável numa bobina induz tensão numa bobina vizinha, sem contato elétrico entre elas. É a indução mútua, base dos transformadores e carregadores sem fio. A proximidade e o núcleo comum aumentam o acoplamento. A comparação com o conceito vizinho é o que fixa o aprendizado: os dois aparecem juntos nas alternativas justamente porque compartilham parte do vocabulário e diferem no significado físico. Contraste útil com o conceito vizinho, **autoindução**: Quando a corrente numa bobina varia, o fluxo do próprio campo através dela varia e induz tensão que se opõe à mudança. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

As relações centrais desta aula, já com a convenção de sinais adotada no texto, são:

$$\varepsilon=-L\,\dfrac{\Delta i}{\Delta t}$$

$$E=\dfrac{1}{2}L\,i^{2}$$

$$L\ \text{em henry (H)}$$

Antes de substituir números, confira se todas as grandezas estão em unidades coerentes do Sistema Internacional e se o sinal de cada termo combina com a convenção adotada. Essa conferência de dez segundos elimina a maioria dos distratores numéricos.

Autoindução dá inércia à corrente, a energia fica no campo magnético e a indução mútua transfere energia entre bobinas vizinhas.

Para consolidar, percorra mentalmente a sequência completa do tema: autoindução; indutância; energia do campo magnético; faísca ao desligar; indutor em corrente alternada; indução mútua. Cada elo dessa sequência responde a uma pergunta diferente, o que é, como funciona, onde aparece e o que acontece quando falha, e as questões bem construídas cobram justamente a passagem de um elo para o seguinte. Note que o sinal não é enfeite: ele codifica sentido de transferência, de deslocamento ou de posição em relação à convenção adotada, e muitos erros nascem de ignorar essa convenção. Confira sempre o resultado pela unidade final: se a conta deveria dar joules e deu graus, ou deveria dar metros e deu dioptrias, a relação escolhida está errada, por mais bonita que a álgebra pareça.

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM cobra indução eletromagnética menos pela definição decorada e mais pela interpretação de situações: um gráfico, uma tabela de tempos, um experimento, uma situação de trânsito ou um fenômeno cotidiano. A estratégia é identificar qual dos seis conceitos está em jogo, reconstruir a cadeia causal e só então ler as alternativas, eliminando as que invertem causa e efeito ou trocam um conceito pelo vizinho.

Uma pegadinha frequente afirma que bobina com corrente contínua estacionária induz tensão em si mesma. Isso está errado: sem variação de corrente, não há autoindução.

Uma pegadinha frequente afirma que a energia da bobina desaparece ao desligar o circuito. Isso está errado: ela se converte em faísca, calor ou luz, conforme o caminho disponível.

Uma pegadinha frequente afirma que indutor deixa passar alternada de alta frequência com facilidade. Isso está errado: a oposição do indutor cresce com a frequência, bloqueando altas frequências.

## 5. Exemplo Resolvido Passo a Passo

Uma bobina de indutância dois henries conduz três ampères. Passo um: a energia armazenada é metade de dois vezes nove, igual a nove joules.

Passo dois: se a corrente cair a zero em um centésimo de segundo, a tensão autoinduzida média é dois vezes três dividido por zero vírgula zero um, ou seja, seiscentos volts.

Passo três: essa tensão alta explica faíscas ao desligar circuitos com bobinas, mesmo alimentados por fontes de baixa tensão.

Síntese para revisão ativa: Autoindução se opõe a variações da própria corrente. Indutância mede fluxo por ampère, em henries. Energia da bobina é metade de L vezes i ao quadrado. Desligar bobina gera tensão alta e possível faísca. Indução mútua transfere energia entre bobinas vizinhas. Releia essa síntese tentando explicar cada frase em voz alta, com um exemplo próprio; onde a explicação travar, volte ao conceito correspondente, porque é ali que a questão vai explorar a lacuna.

## Pontos-chave

- Autoindução se opõe a variações da própria corrente.
- Indutância mede fluxo por ampère, em henries.
- Energia da bobina é metade de L vezes i ao quadrado.
- Desligar bobina gera tensão alta e possível faísca.
- Indução mútua transfere energia entre bobinas vizinhas.

## Fontes

- RAMALHO JÚNIOR, Francisco; NICOLAU, Gilberto Ferraro; SOARES, Paulo Antonio de Toledo. Os Fundamentos da Física. São Paulo: Moderna.
- HALLIDAY, David; RESNICK, Robert; WALKER, Jearl. Fundamentos de Física: Eletromagnetismo. Rio de Janeiro: LTC.
- INEP. Matriz de Referência do ENEM: Ciências da Natureza e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
