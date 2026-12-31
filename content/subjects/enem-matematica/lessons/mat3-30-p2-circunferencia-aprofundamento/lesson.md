# 30.2 - Circunferência (Aprofundamento)

## 1. Intuição e Cenário Real

A mesma circunferência pode ser apresentada de forma expandida, sem parênteses, e nessa escrita o centro e o raio ficam escondidos. É como receber o endereço de uma praça circular codificado: a informação está toda lá, mas é preciso decodificar. A forma geral é essa escrita expandida, e completar quadrados é a chave que devolve a forma reduzida legível.

Expandir $(x - a)^2 + (y - b)^2 = r^2$ produz $x^2 + y^2 - 2ax - 2by + a^2 + b^2 - r^2 = 0$. Chamando $D = -2a$, $E = -2b$ e $F = a^2 + b^2 - r^2$, obtemos a forma geral $x^2 + y^2 + Dx + Ey + F = 0$. Os coeficientes lineares guardam o centro com sinal trocado e dobrado, e o termo independente mistura centro e raio.

![Diagrama de circunferência com os elementos principais da aula](images/circunferencia-aprofundamento.svg)

Nesta parte aprendemos a ir e voltar entre as duas formas, a reconhecer quando uma equação de segundo grau realmente representa uma circunferência, e a usar as condições especiais de passar pela origem e de tangenciar os eixos. São as leituras que a prova cobra quando entrega a equação já expandida, sem o centro à vista.

## 2. Fundamentos Básicos

Da forma geral $x^2 + y^2 + Dx + Ey + F = 0$, o centro é $\left(-\dfrac{D}{2}, -\dfrac{E}{2}\right)$ e o raio satisfaz $r^2 = \dfrac{D^2 + E^2}{4} - F$. Essas fórmulas são o completamento de quadrados já feito de uma vez por todas, e servem para conferir a conta quando o procedimento passo a passo é executado à mão na questão.

Completar quadrados segue um roteiro fixo: agrupar os termos em $x$ e em $y$, passar o termo independente para o outro lado, somar aos dois lados o quadrado da metade do coeficiente linear de cada variável e reescrever cada grupo como quadrado de binômio. O passo mais esquecido é somar dos dois lados: o que entra num lado da igualdade precisa entrar também no outro.

Para uma equação de segundo grau representar uma circunferência, três condições são necessárias: os coeficientes de $x^2$ e de $y^2$ devem ser iguais e não nulos, não pode haver termo em $xy$, e o valor calculado para $r^2$ deve ser positivo. Se os coeficientes quadráticos forem iguais mas diferentes de um, divide-se a equação inteira por esse valor antes de qualquer leitura.

Quando $r^2 = 0$, a equação representa um único ponto, a circunferência degenerada de raio zero; quando $r^2 < 0$, não há ponto real algum, pois uma soma de quadrados não pode ser negativa. Reconhecer esses casos evita anunciar centro e raio de uma curva que não existe no plano real, pegadinha fina de questões de verdadeiro ou falso.

[[interactive:int-1]]

## 3. Aprofundamento Técnico e Mecanismos

Exemplo de completamento: em $x^2 + y^2 - 6x + 4y - 12 = 0$, agrupamos $(x^2 - 6x) + (y^2 + 4y) = 12$. Somando $9$ e $4$, os quadrados das metades de $-6$ e de $4$, aos dois lados, obtemos $(x - 3)^2 + (y + 2)^2 = 25$. O centro é $(3, -2)$ e o raio é $5$, lidos na forma reduzida recuperada pelo procedimento.

A circunferência passa pela origem quando o termo independente da forma geral é zero, $F = 0$, pois substituir $(0, 0)$ deixa só esse termo. Na forma reduzida, isso equivale a $r^2 = a^2 + b^2$: o raio é exatamente a distância do centro à origem. É uma leitura rápida para questões que pedem a equação de uma curva pelo centro e pela origem.

Tangenciar o eixo $x$ significa que a distância do centro a esse eixo é o raio: $r = |b|$, e o ponto de tangência é $(a, 0)$. Tangenciar o eixo $y$ significa $r = |a|$, com tangência em $(0, b)$. Se tangencia os dois eixos, o centro está sobre uma bissetriz, com $|a| = |b| = r$, e há quatro posições possíveis conforme o quadrante escolhido.

Os encontros da circunferência com os eixos se acham fazendo $y = 0$ ou $x = 0$ e resolvendo a equação quadrática resultante. O discriminante decide se há dois encontros, um só, no caso de tangência, ou nenhum, quando a curva não alcança o eixo. É a mesma lógica de posições relativas que será sistematizada na próxima aula, aplicada aos eixos coordenados.

Também é possível ler a posição de um ponto direto na forma geral: substituindo suas coordenadas em $x^2 + y^2 + Dx + Ey + F$, resultado zero indica ponto sobre a curva, negativo indica interior e positivo, exterior. O sinal dessa expressão é um teste rápido de pertinência e de posição, sem completar quadrado algum, útil quando só se pergunta onde o ponto está.

[[interactive:int-2]]

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM, a forma geral aparece quando a questão quer esconder o centro e o raio para testar o completamento de quadrados ou as fórmulas diretas. O enunciado entrega a equação expandida e pede o raio, o centro ou a distância do centro a algum ponto. Quem só sabe ler a forma reduzida trava; quem completa quadrados com método resolve em poucas linhas organizadas.

As pegadinhas: esquecer de somar os quadrados completados também do lado direito, o que encolhe o raio; ler o centro como $(D/2, E/2)$ sem trocar os sinais; e aplicar as fórmulas sem antes dividir a equação quando os coeficientes de $x^2$ e $y^2$ são iguais mas diferentes de um. Cada deslize produz um centro ou um raio plausível, pronto para virar alternativa.

Outra armadilha é declarar circunferência onde não há: coeficientes quadráticos diferentes indicam outra cônica, termo em $xy$ indica curva rodada, e $r^2$ negativo indica conjunto vazio. A questão pode pedir justamente esse reconhecimento, e a resposta certa é dizer que não é circunferência, em vez de forçar um centro e um raio inexistentes.

Em contextos de mapa, a equação geral pode vir de um sensor ou de um cadastro, e o trabalho é recuperar centro e alcance para decidir cobertura. O procedimento é o mesmo do exercício abstrato, e a interpretação final, como verificar se um ponto está dentro do alcance, usa o teste do sinal ou a comparação da distância com o raio recuperado.

Um recurso de conferência rápida é estimar o tamanho da curva antes de fechar a conta: o centro recuperado deve estar perto dos pontos que a equação sugere, e o raio deve ser compatível com os interceptos calculados. Se o centro sai muito longe da região onde a curva deveria estar, quase certamente um sinal foi trocado no completamento, e revisar o roteiro passo a passo sai mais barato do que refazer a questão inteira.

## 5. Exemplo Resolvido Passo a Passo

Determine centro e raio da circunferência $x^2 + y^2 + 2x - 8y + 8 = 0$ e verifique se ela tangencia algum eixo. Passo um: agrupando os termos, $(x^2 + 2x) + (y^2 - 8y) = -8$. As metades dos coeficientes lineares são $1$ e $-4$, cujos quadrados são $1$ e $16$, que somamos aos dois lados da igualdade para completar os binômios.

Passo dois: obtemos $(x + 1)^2 + (y - 4)^2 = -8 + 1 + 16 = 9$. O centro é $(-1, 4)$, com os sinais trocados em relação aos parênteses, e o raio é $3$, raiz quadrada de $9$. Conferindo pelas fórmulas diretas: centro $\left(-\dfrac{2}{2}, -\dfrac{-8}{2}\right) = (-1, 4)$ e $r^2 = \dfrac{4 + 64}{4} - 8 = 17 - 8 = 9$, tudo consistente.

Passo três: a distância do centro ao eixo $x$ é $|4| = 4$, diferente do raio $3$, e ao eixo $y$ é $|-1| = 1$, também diferente. Logo a circunferência não tangencia eixo algum: ela cruza o eixo $y$, pois o raio supera a distância até ele, e não alcança o eixo $x$, pois o raio é menor que a distância até esse eixo.

[[interactive:int-3]]

## Pontos-chave

- Geral: $x^2 + y^2 + Dx + Ey + F = 0$, centro $\left(-\dfrac{D}{2}, -\dfrac{E}{2}\right)$.
- Raio: $r^2 = \dfrac{D^2 + E^2}{4} - F$, que precisa ser positivo para haver curva.
- Completar quadrados: somar o quadrado da metade do coeficiente linear dos dois lados.
- É circunferência se os coeficientes de $x^2$ e $y^2$ são iguais, sem termo em $xy$.
- Tangente ao eixo $x$: $r = |b|$; ao eixo $y$: $r = |a|$; pela origem: $F = 0$.

## Fontes

- IEZZI, Gelson. Fundamentos de Matemática Elementar, volume 7: Geometria Analítica. São Paulo: Atual.
- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- LIMA, Elon Lages. Coordenadas no Plano. Rio de Janeiro: Sociedade Brasileira de Matemática.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
