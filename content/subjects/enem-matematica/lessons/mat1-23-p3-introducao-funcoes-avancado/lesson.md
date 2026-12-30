# 23.3 - Introdução ao Estudo de Funções: Avançado e Pegadinhas do ENEM

## 1. Intuição e Cenário Real

Aplicar uma função no resultado de outra, desfazer uma regra e decidir quando isso é possível são as operações avançadas sobre funções. Composição e inversa preparam exponenciais, logaritmos e trigonometria.

Esta aula organiza o tema em seis ideias centrais: **função composta**, **função injetora**, **função sobrejetora**, **função bijetora e inversa**, **achar a inversa**, **restringir o domínio**. Nesta parte avançada, o objetivo é dominar as fronteiras entre conceitos parecidos, os casos-limite e as armadilhas que o ENEM monta com esse conteúdo. Quem domina essas seis ideias e as relações entre elas resolve a maioria das questões do tema, porque as questões variam o contexto, mas cobram sempre os mesmos mecanismos.

Como roteiro de leitura, guarde a frase central de cada ideia: Compor é aplicar uma função na saída da outra, respeitando a ordem: primeiro a de dentro, depois a de fora. Função injetora associa entradas diferentes a saídas diferentes, sem repetir valor. Função sobrejetora atinge todos os elementos do contradomínio, com imagem igual a ele. Bijetora é injetora e sobrejetora ao mesmo tempo, e só ela possui inversa definida em todo o contradomínio. Para inverter, troca-se x por y na lei e isola-se o novo y. Funções não injetoras podem ganhar inversa restringindo o domínio a um trecho onde são injetoras. Ao longo da aula, cada frase dessas será desdobrada em mecanismo, exemplo e pegadinha, para que a definição vire ferramenta de resolução e não apenas texto decorado.

## 2. Fundamentos Básicos

O conceito de **função composta** merece atenção especial. Compor é aplicar uma função na saída da outra, respeitando a ordem: primeiro a de dentro, depois a de fora. A composta de f com g difere, em geral, da de g com f. Ordem trocada, resultado trocado. Guarde também a ordem de grandeza esperada, porque o ENEM troca com frequência unidades, casas decimais e sinais para testar se você percebe a troca antes de calcular. Contraste útil com o conceito vizinho, **função injetora**: Função injetora associa entradas diferentes a saídas diferentes, sem repetir valor. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

O conceito de **função injetora** merece atenção especial. Função injetora associa entradas diferentes a saídas diferentes, sem repetir valor. No gráfico, retas horizontais cortam no máximo uma vez. Injetividade é condição para existir inversa. Quando o enunciado trouxer um contexto novo, procure primeiro a estrutura conhecida por trás dele; o cenário muda, mas a relação matemática cobrada continua a mesma. Contraste útil com o conceito vizinho, **função sobrejetora**: Função sobrejetora atinge todos os elementos do contradomínio, com imagem igual a ele. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

O conceito de **função sobrejetora** merece atenção especial. Função sobrejetora atinge todos os elementos do contradomínio, com imagem igual a ele. Depende do contradomínio declarado. Ajustar o contradomínio pode tornar a função sobrejetora. A comparação com o conceito vizinho é o que fixa o aprendizado: os dois aparecem juntos nas alternativas justamente porque compartilham parte do vocabulário e diferem no significado. Contraste útil com o conceito vizinho, **função bijetora e inversa**: Bijetora é injetora e sobrejetora ao mesmo tempo, e só ela possui inversa definida em todo o contradomínio. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

## 3. Aprofundamento Técnico e Mecanismos

Em **função bijetora e inversa**, o mecanismo é o seguinte. Bijetora é injetora e sobrejetora ao mesmo tempo, e só ela possui inversa definida em todo o contradomínio. A inversa desfaz a regra trocando entrada e saída. Graficamente, os gráficos são simétricos em relação à bissetriz. A comparação com o conceito vizinho é o que fixa o aprendizado: os dois aparecem juntos nas alternativas justamente porque compartilham parte do vocabulário e diferem no significado. Contraste útil com o conceito vizinho, **achar a inversa**: Para inverter, troca-se x por y na lei e isola-se o novo y. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

Em **achar a inversa**, o mecanismo é o seguinte. Para inverter, troca-se x por y na lei e isola-se o novo y. Conferir compondo as duas funções deve devolver a identidade. Se o isolamento gera dois valores, a inversa não é função. Pense nos casos-limite: zero, um, números negativos e frações simples revelam se a regra faz sentido e eliminam alternativas que só parecem plausíveis. Contraste útil com o conceito vizinho, **restringir o domínio**: Funções não injetoras podem ganhar inversa restringindo o domínio a um trecho onde são injetoras. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

![Diagrama dos conceitos de Introdução ao Estudo de Funções](images/introducao-funcoes.webp)

Em **restringir o domínio**, o mecanismo é o seguinte. Funções não injetoras podem ganhar inversa restringindo o domínio a um trecho onde são injetoras. É o que se faz com a quadrática para definir a raiz quadrada. A restrição é declarada junto da inversa. Note que o sinal não é enfeite: ele codifica direção, ganho ou perda e sentido em relação à convenção adotada, e muitos erros nascem de ignorar essa convenção. Contraste útil com o conceito vizinho, **função composta**: Compor é aplicar uma função na saída da outra, respeitando a ordem: primeiro a de dentro, depois a de fora. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

As relações centrais desta aula, já com a convenção de sinais adotada no texto, são:

$$(f \circ g)(x) = f(g(x))$$

$$f^{-1}(f(x)) = x$$

$$\text{bijetora} = \text{injetora} + \text{sobrejetora}$$

Antes de substituir números, confira se todas as grandezas estão em unidades coerentes e se o sinal de cada termo combina com a convenção adotada. Essa conferência de dez segundos elimina a maioria dos distratores numéricos.

Composição, injetividade e inversa completam a introdução às funções. O próximo tema detalha a primeira pergunta sobre qualquer lei: para quais valores ela está definida, o domínio.

Para consolidar, percorra mentalmente a sequência completa do tema: função composta; função injetora; função sobrejetora; função bijetora e inversa; achar a inversa; restringir o domínio. Cada elo dessa sequência responde a uma pergunta diferente, o que é, como funciona, onde aparece e o que acontece quando falha, e as questões bem construídas cobram justamente a passagem de um elo para o seguinte. Esse é um caso em que estimar antes de calcular conta a história mais rápido que a conta exata: um resultado muito maior ou muito menor que o esperado denuncia o erro na hora. Guarde também a ordem de grandeza esperada, porque o ENEM troca com frequência unidades, casas decimais e sinais para testar se você percebe a troca antes de calcular.

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM cobra introdução ao estudo de funções menos pela definição decorada e mais pela interpretação de situações: um gráfico, uma tabela, um contexto de compra, medida ou escala. A estratégia é identificar qual dos seis conceitos está em jogo, reconstruir a cadeia de raciocínio e só então ler as alternativas, eliminando as que invertem a operação ou trocam um conceito pelo vizinho.

Uma pegadinha frequente afirma que compor funções é comutativo, como somar números. Isso está errado: a ordem da composição importa e geralmente muda o resultado.

Uma pegadinha frequente afirma que toda função possui função inversa. Isso está errado: só as bijetoras têm inversa em todo o contradomínio; as demais pedem restrição de domínio.

Uma pegadinha frequente afirma que inversa de uma função é um sobre a função, como fração. Isso está errado: inversa desfaz a regra trocando entrada e saída; não é o recíproco do valor.

## 5. Exemplo Resolvido Passo a Passo

Sejam f de x igual a dois x mais um e g de x igual a x ao quadrado. Passo um: a composta f de g de três começa por dentro: g de três é nove.

Passo dois: aplicando f em nove, dois vezes nove mais um dá dezenove.

Passo três: na ordem contrária, g de f de três seria g de sete, igual a quarenta e nove: a ordem da composição muda o resultado.

Síntese para revisão ativa: Composta aplica a de dentro primeiro. Injetora não repete saída. Sobrejetora atinge todo o contradomínio. Só bijetora tem inversa completa. Restringir domínio pode criar inversa. Releia essa síntese tentando explicar cada frase em voz alta, com um exemplo próprio; onde a explicação travar, volte ao conceito correspondente, porque é ali que a questão vai explorar a lacuna.

## Pontos-chave

- Composta aplica a de dentro primeiro.
- Injetora não repete saída.
- Sobrejetora atinge todo o contradomínio.
- Só bijetora tem inversa completa.
- Restringir domínio pode criar inversa.

## Fontes

- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson et al. Fundamentos de Matemática Elementar. São Paulo: Atual.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
