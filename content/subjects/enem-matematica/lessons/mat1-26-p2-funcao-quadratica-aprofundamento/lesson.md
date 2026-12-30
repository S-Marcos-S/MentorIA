# 26.2 - Introdução à Função Quadrática: Aprofundamento e Aplicações

## 1. Intuição e Cenário Real

O ponto mais alto da trajetória, o preço que maximiza o lucro, a área máxima com perímetro fixo: tudo mora no vértice da parábola. Localizar o vértice é resolver a classe inteira de problemas de otimização.

Esta aula organiza o tema em seis ideias centrais: **eixo de simetria**, **vértice da parábola**, **imagem da quadrática**, **forma do vértice**, **crescimento por trechos**, **otimização em contexto**. Nesta parte de aprofundamento, o objetivo é conectar os mecanismos entre si e aplicar cada ideia a situações de cálculo, leitura e cotidiano. Quem domina essas seis ideias e as relações entre elas resolve a maioria das questões do tema, porque as questões variam o contexto, mas cobram sempre os mesmos mecanismos.

Como roteiro de leitura, guarde a frase central de cada ideia: A parábola é simétrica em relação à reta vertical que passa pelo vértice, na abscissa menos b sobre dois a. O vértice é o ponto extremo da parábola, com abscissa menos b sobre dois a e ordenada dada pelo valor da função nela. Com concavidade para cima, a imagem é do valor mínimo até o infinito; para baixo, do infinito até o valor máximo. Reescrever a função como a vezes x menos h ao quadrado mais k expõe o vértice de coordenadas h e k. A quadrática decresce até o vértice e cresce depois, se abre para cima; o contrário se abre para baixo. Área máxima, lucro máximo e altura máxima são vértices de parábolas montadas a partir do contexto. Ao longo da aula, cada frase dessas será desdobrada em mecanismo, exemplo e pegadinha, para que a definição vire ferramenta de resolução e não apenas texto decorado.

## 2. Fundamentos Básicos

O conceito de **eixo de simetria** merece atenção especial. A parábola é simétrica em relação à reta vertical que passa pelo vértice, na abscissa menos b sobre dois a. Pontos simétricos têm o mesmo valor de função. A simetria permite achar um ponto a partir do outro. A comparação com o conceito vizinho é o que fixa o aprendizado: os dois aparecem juntos nas alternativas justamente porque compartilham parte do vocabulário e diferem no significado. Contraste útil com o conceito vizinho, **vértice da parábola**: O vértice é o ponto extremo da parábola, com abscissa menos b sobre dois a e ordenada dada pelo valor da função nela. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

O conceito de **vértice da parábola** merece atenção especial. O vértice é o ponto extremo da parábola, com abscissa menos b sobre dois a e ordenada dada pelo valor da função nela. É máximo se a é negativo e mínimo se a é positivo. Quase todo problema de otimização pede o vértice. Pense nos casos-limite: zero, um, números negativos e frações simples revelam se a regra faz sentido e eliminam alternativas que só parecem plausíveis. Contraste útil com o conceito vizinho, **imagem da quadrática**: Com concavidade para cima, a imagem é do valor mínimo até o infinito; para baixo, do infinito até o valor máximo. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

O conceito de **imagem da quadrática** merece atenção especial. Com concavidade para cima, a imagem é do valor mínimo até o infinito; para baixo, do infinito até o valor máximo. O extremo da imagem é a ordenada do vértice. Nem todo real é atingido pela quadrática. Note que o sinal não é enfeite: ele codifica direção, ganho ou perda e sentido em relação à convenção adotada, e muitos erros nascem de ignorar essa convenção. Contraste útil com o conceito vizinho, **forma do vértice**: Reescrever a função como a vezes x menos h ao quadrado mais k expõe o vértice de coordenadas h e k. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

## 3. Aprofundamento Técnico e Mecanismos

Em **forma do vértice**, o mecanismo é o seguinte. Reescrever a função como a vezes x menos h ao quadrado mais k expõe o vértice de coordenadas h e k. Completar quadrados faz essa conversão. A forma do vértice lê máximo, mínimo e simetria de imediato. Relacione o conceito ao próximo passo do curso: cada tema prepara o seguinte, e dominar a linguagem de um deles acelera todos os outros. Contraste útil com o conceito vizinho, **crescimento por trechos**: A quadrática decresce até o vértice e cresce depois, se abre para cima; o contrário se abre para baixo. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

Em **crescimento por trechos**, o mecanismo é o seguinte. A quadrática decresce até o vértice e cresce depois, se abre para cima; o contrário se abre para baixo. Não é monótona em todo o domínio. O vértice separa os dois comportamentos. Em prova, sublinhe as unidades, as condições e as palavras que indicam a operação, porque elas apontam exatamente qual grandeza a questão pede e quais conversões são necessárias. Contraste útil com o conceito vizinho, **otimização em contexto**: Área máxima, lucro máximo e altura máxima são vértices de parábolas montadas a partir do contexto. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

![Diagrama dos conceitos de Introdução à Função Quadrática](images/funcao-quadratica.webp)

Em **otimização em contexto**, o mecanismo é o seguinte. Área máxima, lucro máximo e altura máxima são vértices de parábolas montadas a partir do contexto. Monta-se a função, acha-se o vértice e interpreta-se no problema. A resposta costuma pedir o valor ótimo e onde ele ocorre. Confira sempre o resultado pela operação inversa e pelo sentido final: se a conta deveria dar um valor positivo e deu negativo, ou deveria ser uma fração menor que um e deu maior, a relação escolhida está errada, por mais bonita que a álgebra pareça. Contraste útil com o conceito vizinho, **eixo de simetria**: A parábola é simétrica em relação à reta vertical que passa pelo vértice, na abscissa menos b sobre dois a. A fronteira entre os dois é exatamente o que as alternativas costumam testar.

As relações centrais desta aula, já com a convenção de sinais adotada no texto, são:

$$x_v = -\frac{b}{2a}$$

$$y_v = f(x_v) = -\frac{\Delta}{4a}$$

$$f(x) = a(x-h)^2 + k$$

Antes de substituir números, confira se todas as grandezas estão em unidades coerentes e se o sinal de cada termo combina com a convenção adotada. Essa conferência de dez segundos elimina a maioria dos distratores numéricos.

Vértice, simetria e imagem são o núcleo da função quadrática. A parte avançada estuda o sinal, a posição da parábola e problemas de otimização com restrições.

Para consolidar, percorra mentalmente a sequência completa do tema: eixo de simetria; vértice da parábola; imagem da quadrática; forma do vértice; crescimento por trechos; otimização em contexto. Cada elo dessa sequência responde a uma pergunta diferente, o que é, como funciona, onde aparece e o que acontece quando falha, e as questões bem construídas cobram justamente a passagem de um elo para o seguinte. Relacione o conceito ao próximo passo do curso: cada tema prepara o seguinte, e dominar a linguagem de um deles acelera todos os outros. Em prova, sublinhe as unidades, as condições e as palavras que indicam a operação, porque elas apontam exatamente qual grandeza a questão pede e quais conversões são necessárias.

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM cobra introdução à função quadrática menos pela definição decorada e mais pela interpretação de situações: um gráfico, uma tabela, um contexto de compra, medida ou escala. A estratégia é identificar qual dos seis conceitos está em jogo, reconstruir a cadeia de raciocínio e só então ler as alternativas, eliminando as que invertem a operação ou trocam um conceito pelo vizinho.

Uma pegadinha frequente afirma que o vértice é sempre ponto de máximo da parábola. Isso está errado: é máximo com concavidade para baixo e mínimo com concavidade para cima.

Uma pegadinha frequente afirma que a imagem da quadrática é todos os números reais. Isso está errado: a imagem é uma semirreta a partir do valor extremo do vértice.

Uma pegadinha frequente afirma que a função quadrática é crescente em todo o domínio. Isso está errado: ela muda de comportamento no vértice: decresce de um lado e cresce do outro.

## 5. Exemplo Resolvido Passo a Passo

Um projétil tem altura dada por menos cinco t ao quadrado mais vinte t, em metros, com t em segundos. Passo um: a abscissa do vértice é menos vinte dividido por duas vezes menos cinco, igual a dois segundos.

Passo dois: a altura máxima é menos cinco vezes quatro mais quarenta, igual a vinte metros.

Passo três: o projétil atinge o topo aos dois segundos, a vinte metros, e depois desce simetricamente.

Síntese para revisão ativa: Vértice é o extremo da parábola. Eixo de simetria passa pelo vértice. Imagem começa no valor extremo. Forma do vértice expõe máximo e mínimo. Otimização é achar o vértice. Releia essa síntese tentando explicar cada frase em voz alta, com um exemplo próprio; onde a explicação travar, volte ao conceito correspondente, porque é ali que a questão vai explorar a lacuna.

## Pontos-chave

- Vértice é o extremo da parábola.
- Eixo de simetria passa pelo vértice.
- Imagem começa no valor extremo.
- Forma do vértice expõe máximo e mínimo.
- Otimização é achar o vértice.

## Fontes

- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson et al. Fundamentos de Matemática Elementar. São Paulo: Atual.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
