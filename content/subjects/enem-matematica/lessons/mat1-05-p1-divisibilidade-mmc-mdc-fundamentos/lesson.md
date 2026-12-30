# 5.1 - Divisibilidade, MMC e MDC: Fundamentos

## 1. Intuição e Cenário Real

Descobrir se um número grande é divisível por três ou por nove sem fazer a divisão é truque de mágica com explicação simples. A estrutura dos inteiros, com primos e divisores, sustenta frações, MMC e MDC.

Esta aula organiza o tema em seis ideias centrais: **múltiplos de um número**, **divisores de um número**, **números primos**, **critérios de divisibilidade**, **fatoração em primos**, **quantidade de divisores**. Na parte de fundamentos, o objetivo é construir o vocabulário e o mecanismo básico de cada ideia, sempre ligando o conceito a um exemplo observável. Quem domina essas seis ideias e as relações entre elas resolve a maioria das questões do tema, porque as questões variam o contexto, mas cobram sempre os mesmos mecanismos.

Como roteiro de leitura, guarde a frase central de cada ideia: Múltiplos são os resultados de multiplicar o número por inteiros, formando uma sequência infinita nos dois sentidos. Divisores são os inteiros que dividem o número sem deixar resto, em quantidade finita para número não nulo. Primo é o natural maior que um cujos únicos divisores são um e ele mesmo. Regras rápidas testam divisibilidade por dois, três, cinco, nove e dez olhando algarismos e somas de algarismos. Todo inteiro maior que um se escreve como produto de primos de maneira única, a menos da ordem. Somando um a cada expoente da fatoração e multiplicando os resultados, obtém-se quantos divisores o número tem. Ao longo da aula, cada frase dessas será desdobrada em mecanismo, exemplo e pegadinha, para que a definição vire ferramenta de resolução e não apenas texto decorado.

## 2. Fundamentos Básicos

O conceito de **múltiplos de um número** merece atenção especial. Múltiplos são os resultados de multiplicar o número por inteiros, formando uma sequência infinita nos dois sentidos. Zero é múltiplo de qualquer número. A tabuada é a lista dos primeiros múltiplos naturais. Note que o sinal não é enfeite: ele codifica direção, ganho ou perda e sentido em relação à convenção adotada, e muitos erros nascem de ignorar essa convenção. Contraste útil com o conceito vizinho, **divisores de um número**: Divisores são os inteiros que dividem o número sem deixar resto, em quantidade finita para número não nulo. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

O conceito de **divisores de um número** merece atenção especial. Divisores são os inteiros que dividem o número sem deixar resto, em quantidade finita para número não nulo. Um e o próprio número sempre são divisores. Divisores vêm em pares que se multiplicam até o número. Esse é um caso em que estimar antes de calcular conta a história mais rápido que a conta exata: um resultado muito maior ou muito menor que o esperado denuncia o erro na hora. Contraste útil com o conceito vizinho, **números primos**: Primo é o natural maior que um cujos únicos divisores são um e ele mesmo. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

O conceito de **números primos** merece atenção especial. Primo é o natural maior que um cujos únicos divisores são um e ele mesmo. Dois é o único primo par, e um não é primo nem composto. Primos são os átomos a partir dos quais os inteiros se constroem. A leitura correta exige separar grandezas parecidas que medem coisas diferentes; vários distratores trocam esses pares e soam plausíveis para quem leu com pressa. Contraste útil com o conceito vizinho, **critérios de divisibilidade**: Regras rápidas testam divisibilidade por dois, três, cinco, nove e dez olhando algarismos e somas de algarismos. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

## 3. Aprofundamento Técnico e Mecanismos

Em **critérios de divisibilidade**, o mecanismo é o seguinte. Regras rápidas testam divisibilidade por dois, três, cinco, nove e dez olhando algarismos e somas de algarismos. Por três e por nove, olha-se a soma dos algarismos. Critério certo evita divisão longa desnecessária. Guarde também a ordem de grandeza esperada, porque o ENEM troca com frequência unidades, casas decimais e sinais para testar se você percebe a troca antes de calcular. Contraste útil com o conceito vizinho, **fatoração em primos**: Todo inteiro maior que um se escreve como produto de primos de maneira única, a menos da ordem. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

Em **fatoração em primos**, o mecanismo é o seguinte. Todo inteiro maior que um se escreve como produto de primos de maneira única, a menos da ordem. Essa decomposição é a impressão digital do número. Dela saem divisores, MMC e MDC com um só método. Quando o enunciado trouxer um contexto novo, procure primeiro a estrutura conhecida por trás dele; o cenário muda, mas a relação matemática cobrada continua a mesma. Contraste útil com o conceito vizinho, **quantidade de divisores**: Somando um a cada expoente da fatoração e multiplicando os resultados, obtém-se quantos divisores o número tem. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

![Diagrama dos conceitos de Divisibilidade, MMC e MDC](images/divisibilidade-mmc-mdc.webp)

Em **quantidade de divisores**, o mecanismo é o seguinte. Somando um a cada expoente da fatoração e multiplicando os resultados, obtém-se quantos divisores o número tem. O mais um conta a opção de não usar aquele primo. É combinatória escondida dentro da aritmética. A comparação com o conceito vizinho é o que fixa o aprendizado: os dois aparecem juntos nas alternativas justamente porque compartilham parte do vocabulário e diferem no significado. Contraste útil com o conceito vizinho, **múltiplos de um número**: Múltiplos são os resultados de multiplicar o número por inteiros, formando uma sequência infinita nos dois sentidos. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

As relações centrais desta aula, já com a convenção de sinais adotada no texto, são:

$$360 = 2^3 \times 3^2 \times 5$$

$$d(n) = (a+1)(b+1)(c+1)$$

$$a \mid b \text{ significa } b = a \times k$$

Antes de substituir números, confira se todas as grandezas estão em unidades coerentes e se o sinal de cada termo combina com a convenção adotada. Essa conferência de dez segundos elimina a maioria dos distratores numéricos.

Múltiplos, divisores e fatoração em primos preparam o terreno para MMC e MDC. A parte seguinte define os dois e mostra quando cada um resolve o problema.

Para consolidar, percorra mentalmente a sequência completa do tema: múltiplos de um número; divisores de um número; números primos; critérios de divisibilidade; fatoração em primos; quantidade de divisores. Cada elo dessa sequência responde a uma pergunta diferente, o que é, como funciona, onde aparece e o que acontece quando falha, e as questões bem construídas cobram justamente a passagem de um elo para o seguinte. Confira sempre o resultado pela operação inversa e pelo sentido final: se a conta deveria dar um valor positivo e deu negativo, ou deveria ser uma fração menor que um e deu maior, a relação escolhida está errada, por mais bonita que a álgebra pareça. Note que o sinal não é enfeite: ele codifica direção, ganho ou perda e sentido em relação à convenção adotada, e muitos erros nascem de ignorar essa convenção.

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM cobra divisibilidade, mmc e mdc menos pela definição decorada e mais pela interpretação de situações: um gráfico, uma tabela, um contexto de compra, medida ou escala. A estratégia é identificar qual dos seis conceitos está em jogo, reconstruir a cadeia de raciocínio e só então ler as alternativas, eliminando as que invertem a operação ou trocam um conceito pelo vizinho.

Uma pegadinha frequente afirma que um é número primo, pois só é divisível por um e por ele mesmo. Isso está errado: primo exige exatamente dois divisores distintos; um tem apenas um divisor.

Uma pegadinha frequente afirma que zero não é múltiplo de número algum. Isso está errado: zero é múltiplo de qualquer número, pois é o produto dele por zero.

Uma pegadinha frequente afirma que número par maior que dois pode ser primo. Isso está errado: todo par maior que dois é divisível por dois, logo composto.

## 5. Exemplo Resolvido Passo a Passo

Fatore trezentos e sessenta em primos. Passo um: dividindo por dois três vezes, trezentos e sessenta vira cento e oitenta, noventa e quarenta e cinco.

Passo dois: quarenta e cinco dividido por três dá quinze, e quinze dividido por três dá cinco, que é primo.

Passo três: a fatoração é dois ao cubo vezes três ao quadrado vezes cinco. A quantidade de divisores é quatro vezes três vezes dois, igual a vinte e quatro.

Síntese para revisão ativa: Múltiplos são infinitos; divisores, finitos. Primo tem exatamente dois divisores. Soma dos algarismos testa três e nove. Fatoração em primos é única. Expoentes mais um contam divisores. Releia essa síntese tentando explicar cada frase em voz alta, com um exemplo próprio; onde a explicação travar, volte ao conceito correspondente, porque é ali que a questão vai explorar a lacuna.

## Pontos-chave

- Múltiplos são infinitos; divisores, finitos.
- Primo tem exatamente dois divisores.
- Soma dos algarismos testa três e nove.
- Fatoração em primos é única.
- Expoentes mais um contam divisores.

## Fontes

- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson et al. Fundamentos de Matemática Elementar. São Paulo: Atual.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
