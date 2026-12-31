# 30.1 - Circunferência (Fundamentos)

## 1. Intuição e Cenário Real

Um irrigador giratório molha todos os pontos até certa distância dele, uma praça circular tem a borda sempre à mesma distância do centro e o alcance de uma antena é descrito por um raio máximo. A circunferência é a curva dos pontos que estão exatamente a uma distância fixa de um ponto central, e essa frase, traduzida para coordenadas, vira uma equação.

A tradução usa a fórmula da distância entre dois pontos, que já conhecemos: um ponto genérico $P = (x, y)$ pertence à circunferência de centro $C = (a, b)$ e raio $r$ quando a distância $PC$ vale exatamente $r$. Elevando ao quadrado, a raiz desaparece e surge a equação reduzida, a forma que entrega centro e raio numa leitura direta.

![Diagrama de circunferência com os elementos principais da aula](images/circunferencia-fundamentos.svg)

Nesta parte apresentamos a definição como lugar geométrico, a equação reduzida e sua leitura cuidadosa dos sinais, os pontos extremos da curva, a diferença entre circunferência, círculo e disco, e como montar a equação quando os dados são o centro e um ponto, ou as extremidades de um diâmetro. É a base de tudo que envolve a curva nas próximas partes.

## 2. Fundamentos Básicos

A equação reduzida da circunferência de centro $C = (a, b)$ e raio $r > 0$ é $(x - a)^2 + (y - b)^2 = r^2$. Ela nasce de $\sqrt{(x - a)^2 + (y - b)^2} = r$, a condição de distância constante, e por isso cada termo tem significado: os quadrados medem os deslocamentos horizontal e vertical até o centro, e a soma deles é o quadrado da distância.

A leitura exige dois cuidados. Primeiro, os sinais dentro dos parênteses são opostos aos do centro: em $(x + 2)^2 + (y - 3)^2 = 25$, o centro é $(-2, 3)$, pois $x + 2 = x - (-2)$. Segundo, o lado direito é $r^2$, não $r$: nesse exemplo o raio é $5$, a raiz quadrada de $25$. Trocar qualquer um desses dois pontos gera a alternativa errada clássica.

Quando o centro é a origem, a equação simplifica para $x^2 + y^2 = r^2$, a circunferência centrada em $(0, 0)$. Seus encontros com os eixos são $(r, 0)$, $(-r, 0)$, $(0, r)$ e $(0, -r)$. No caso geral, os pontos extremos são $(a + r, b)$, $(a - r, b)$, $(a, b + r)$ e $(a, b - r)$, os mais à direita, à esquerda, acima e abaixo da curva.

Circunferência é só a borda, o conjunto dos pontos a distância exatamente $r$ do centro. O círculo, ou disco, inclui também o interior: $(x - a)^2 + (y - b)^2 \le r^2$. A igualdade seleciona a curva, a desigualdade seleciona a região, e confundir as duas é trocar comprimento de borda por área, erro que aparece em questões de alcance e de cobertura.

[[interactive:int-1]]

## 3. Aprofundamento Técnico e Mecanismos

Conhecidos o centro e um ponto da circunferência, o raio é a distância entre eles, e nem é preciso extrair a raiz: o que a equação pede é $r^2$, que é o quadrado dessa distância. Para centro $(2, -1)$ e ponto $(5, 3)$, temos $r^2 = (5 - 2)^2 + (3 + 1)^2 = 9 + 16 = 25$, e a equação é $(x - 2)^2 + (y + 1)^2 = 25$, com raio $5$ pelo triângulo $3$-$4$-$5$.

Se os dados são as extremidades de um diâmetro, o centro é o ponto médio delas e o raio é metade da distância entre elas. Para extremidades $(1, 2)$ e $(7, 10)$, o centro é $(4, 6)$ e a distância entre elas é $\sqrt{36 + 64} = 10$, logo o raio é $5$ e a equação é $(x - 4)^2 + (y - 6)^2 = 25$. Ponto médio e metade da distância resolvem sem sistema.

Testar se um ponto pertence à circunferência é substituir suas coordenadas e conferir a igualdade. Se o lado esquerdo ficar menor que $r^2$, o ponto é interior; se ficar maior, é exterior. Essa comparação de quadrados evita calcular a distância com raiz e já classifica a posição do ponto, assunto que a parte de posições relativas vai aprofundar com retas e com duas circunferências.

A circunferência não é gráfico de função de $x$, pois uma mesma abscissa, entre $a - r$ e $a + r$, corresponde a dois pontos da curva, um na metade superior e outro na inferior. Isolando $y$, obtemos $y = b \pm \sqrt{r^2 - (x - a)^2}$, duas semicircunferências. É por isso que a equação mantém $x$ e $y$ em pé de igualdade, sem isolar um deles.

Transladar a circunferência é trocar o centro: somar um vetor ao centro desloca a curva inteira sem deformá-la, e o raio permanece o mesmo. Essa leitura aparece em mapas e em gráficos de alcance, quando o centro muda de lugar mas o raio de cobertura continua igual. Na equação, só mudam os números dentro dos parênteses, com os sinais trocados de sempre.

[[interactive:int-2]]

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM, a circunferência aparece em praças, rotatórias, alcance de sinal, irrigação e trajetórias circulares sobre mapas quadriculados. A questão costuma dar o centro e o raio no desenho ou no texto e pedir a equação, ou dar a equação e pedir centro, raio ou um ponto da borda. Ler a forma reduzida com atenção aos sinais resolve a maior parte desses itens.

As pegadinhas são exatamente os dois cuidados da leitura: centro com sinais trocados e raio confundido com o seu quadrado. Uma terceira é usar o diâmetro como se fosse o raio, dobrando o tamanho da curva. E uma quarta é tratar a circunferência como disco, usando área quando a pergunta é sobre a borda, ou o contrário, conforme o contexto do enunciado.

Também aparece a escala do mapa: se cada unidade do plano vale cem metros, um raio de $5$ unidades corresponde a quinhentos metros reais, e a equação continua escrita nas unidades do desenho. Converter no fim, e não no meio da conta, evita misturar as duas escalas e entregar um raio que não combina com nenhuma alternativa.

Questões com ponto dado pedem, por exemplo, a equação da circunferência de centro conhecido passando por um ponto, ou o valor de um parâmetro para que um ponto pertença à curva. O caminho é substituir e resolver, lembrando que o que se calcula primeiro é $r^2$, o quadrado da distância, e só depois, se pedirem, o raio pela raiz quadrada.

Vale também reconhecer a circunferência quando ela vem descrita por palavras: conjunto dos pontos equidistantes de um ponto dado, borda de uma região circular de raio conhecido ou trajetória de um ponto que gira mantendo distância fixa. Todas essas descrições são a mesma definição de lugar geométrico, e o primeiro passo da resolução é identificar quem é o centro e qual é o raio antes de escrever qualquer equação.

## 5. Exemplo Resolvido Passo a Passo

Determine centro, raio e pontos extremos da circunferência $(x + 1)^2 + (y - 4)^2 = 36$, e verifique a posição do ponto $P = (5, 4)$. Passo um: comparando com $(x - a)^2 + (y - b)^2 = r^2$, temos $a = -1$, pois $x + 1 = x - (-1)$, e $b = 4$. O centro é $C = (-1, 4)$, com o sinal da abscissa trocado em relação ao que aparece no parêntese.

Passo dois: o lado direito é $r^2 = 36$, logo o raio é $r = 6$, e não $36$. Os pontos extremos são $(5, 4)$ à direita, $(-7, 4)$ à esquerda, $(-1, 10)$ acima e $(-1, -2)$ abaixo, obtidos somando e subtraindo o raio de cada coordenada do centro, uma de cada vez, mantendo a outra fixa.

Passo três: o ponto $P = (5, 4)$ é exatamente o extremo direito, portanto pertence à circunferência. Conferindo pela substituição: $(5 + 1)^2 + (4 - 4)^2 = 36 + 0 = 36$, igualdade verificada. Se o resultado fosse menor que $36$, o ponto seria interior; maior, exterior, e essa comparação dispensa calcular a distância até o centro.

[[interactive:int-3]]

## Pontos-chave

- Reduzida: $(x - a)^2 + (y - b)^2 = r^2$, centro $(a, b)$ e raio $r$.
- Sinais dentro dos parênteses são opostos aos do centro; o lado direito é $r^2$.
- Centro na origem: $x^2 + y^2 = r^2$; extremos somam e subtraem $r$ do centro.
- Circunferência é a borda, igualdade; disco inclui o interior, desigualdade.
- Diâmetro dado: centro é o ponto médio e raio é metade da distância.

## Fontes

- IEZZI, Gelson. Fundamentos de Matemática Elementar, volume 7: Geometria Analítica. São Paulo: Atual.
- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- LIMA, Elon Lages. Coordenadas no Plano. Rio de Janeiro: Sociedade Brasileira de Matemática.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
