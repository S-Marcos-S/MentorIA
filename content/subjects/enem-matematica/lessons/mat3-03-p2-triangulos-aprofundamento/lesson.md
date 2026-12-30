# 3.2 - Triângulos (Aprofundamento)

## 1. Intuição e Cenário Real

Três varetas de comprimentos $3$, $4$ e $10$ centímetros não formam triângulo nenhum: por mais que se tente, as duas menores não alcançam as pontas da maior. Já varetas de $3$, $4$ e $5$ formam um triângulo perfeito, e o de ângulo reto, ainda por cima. Antes de calcular qualquer coisa sobre um triângulo, é preciso saber se ele existe, e é a **desigualdade triangular** que responde.

Nesta parte, aprofundamos três frentes. Primeiro, a condição de existência e o intervalo possível para o terceiro lado. Segundo, a **congruência** de triângulos, que permite concluir igualdades sem medir, comparando lados e ângulos correspondentes. Terceiro, a **área** e o **teorema de Pitágoras**, que ligam os lados do triângulo retângulo e classificam qualquer triângulo a partir dos quadrados dos lados.

São ferramentas de prova e de cálculo ao mesmo tempo: a congruência demonstra, Pitágoras calcula, e a desigualdade triangular delimita o que é geometricamente possível, em problemas de cercas, distâncias e estruturas.

![Diagrama de um triângulo com vértices A, B e C](images/existencia.svg)

## 2. Fundamentos Básicos

A **desigualdade triangular** afirma que, em qualquer triângulo, cada lado é menor que a soma dos outros dois: $a < b + c$, $b < a + c$ e $c < a + b$. Equivalentemente, cada lado é maior que o módulo da diferença dos outros dois, de modo que o terceiro lado $x$, dados $b$ e $c$, satisfaz $|b - c| < x < b + c$. Na prática, basta testar o maior lado contra a soma dos dois menores: se ele for menor que essa soma, o triângulo existe.

Dois triângulos são **congruentes** quando têm lados e ângulos correspondentes respectivamente congruentes, ou seja, um pode ser sobreposto ao outro. Para concluir a congruência sem conferir tudo, bastam três igualdades bem escolhidas, os **casos de congruência**: **LLL**, os três lados respectivamente congruentes; **LAL**, dois lados e o ângulo compreendido entre eles; **ALA**, dois ângulos e o lado compreendido entre eles; e **LAAo**, um lado, um ângulo adjacente e o ângulo oposto a esse lado.

A **área** do triângulo é metade do produto de uma base pela altura correspondente: $A = \dfrac{b \cdot h}{2}$, onde a altura é o segmento perpendicular traçado do vértice oposto à reta da base. A fórmula vem de duplicar o triângulo até formar um paralelogramo de mesma base e altura, cuja área é $b \cdot h$. Qualquer lado pode ser a base, desde que a altura seja a correspondente; num triângulo obtusângulo, a altura relativa a um lado pode cair fora do segmento, sobre seu prolongamento, e a fórmula continua válida.

## 3. Aprofundamento Técnico e Mecanismos

O **teorema de Pitágoras** afirma que, num triângulo retângulo de hipotenusa $a$ e catetos $b$ e $c$, vale $a^2 = b^2 + c^2$. Ele calcula o lado que falta conhecendo os outros dois e reconhece triângulos retângulos escondidos em rampas, escadas, diagonais de retângulos e distâncias no plano. Os ternos pitagóricos mais usados são $3$-$4$-$5$ e seus múltiplos, $5$-$12$-$13$, $8$-$15$-$17$ e $7$-$24$-$25$: reconhecê-los economiza contas preciosas na prova.

Pitágoras também classifica qualquer triângulo pelos lados. Comparando o quadrado do maior lado $a$ com a soma dos quadrados dos outros dois: se $a^2 = b^2 + c^2$, o triângulo é retângulo; se $a^2 < b^2 + c^2$, é acutângulo; se $a^2 > b^2 + c^2$, é obtusângulo. A ideia é que abrir o ângulo oposto ao maior lado além do ângulo reto estica esse lado, e fechá-lo o encurta. Assim, lados $4$, $5$ e $6$ formam triângulo acutângulo, pois $36 < 16 + 25 = 41$, enquanto $2$, $3$ e $4$ formam obtusângulo, pois $16 > 4 + 9 = 13$.

A congruência trabalha em demonstrações: para provar que dois segmentos ou dois ângulos são iguais, frequentemente os colocamos como elementos correspondentes de triângulos congruentes. É assim que se demonstra, por exemplo, que os ângulos da base do isósceles são congruentes, traçando a bissetriz do ângulo do vértice e aplicando o caso LAL aos dois triângulos formados. Atenção ao caso que não existe: dois lados e um ângulo não compreendido entre eles, o famoso LLA, não garantem congruência em geral.

Área e congruência se combinam na observação de que triângulos com mesma base e mesma altura têm a mesma área, mesmo com formas diferentes, como acontece com triângulos entre duas retas paralelas. E uma mediana divide o triângulo em dois de mesma área, pois as bases são iguais e a altura é comum, fato que será central no estudo dos pontos notáveis.

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM, a desigualdade triangular aparece em problemas de distâncias entre cidades, cercas e percursos: o caminho direto é sempre menor que o caminho com desvio, e o terceiro lado de um triângulo de distâncias fica preso entre a diferença e a soma dos outros dois. Questões de existência pedem quais conjuntos de medidas podem formar triângulo, e a resposta se decide testando o maior lado.

Pitágoras é talvez o teorema mais cobrado da geometria plana: escadas encostadas, rampas de acessibilidade, diagonais, sombras e distâncias entre pontos do plano cartesiano. A pegadinha clássica é aplicar a fórmula sem identificar a hipotenusa, somando quadrados quando deveria subtrair, ou usar Pitágoras num triângulo que não é retângulo. Outra é esquecer a raiz quadrada no fim, entregando $a^2$ como se fosse $a$.

Na área, o erro típico é multiplicar dois lados quaisquer e dividir por dois, sem que um deles seja a altura relativa ao outro: a altura precisa ser perpendicular à base escolhida. E na congruência, a armadilha é invocar LLA como se fosse caso válido, ou corresponder os vértices na ordem errada, igualando elementos que não se correspondem.

A desigualdade triangular tem uma leitura física elegante: entre dois pontos, o segmento de reta é o caminho mais curto. Qualquer desvio por um terceiro ponto forma dois lados de um triângulo cuja soma supera o lado direto, e a igualdade só ocorreria com o ponto sobre o segmento, caso degenerado. É o princípio por trás de rotas otimizadas, cabos tensionados e da própria ideia de distância: a distância entre dois pontos é o comprimento do segmento que os liga, e nenhum caminho quebrado é mais curto que ele.

Na congruência, um cuidado prático é escrever a correspondência entre vértices na ordem certa. Se o triângulo $ABC$ é congruente ao triângulo $DEF$ nessa ordem, então $A$ corresponde a $D$, $B$ a $E$ e $C$ a $F$, e as igualdades de lados e ângulos seguem essa correspondência. Trocar a ordem ao nomear os triângulos é uma fonte silenciosa de erros em demonstrações, porque os elementos igualados deixam de ser os correspondentes. Nomear com correspondência é metade da prova.

## 5. Exemplo Resolvido Passo a Passo

Um terreno triangular tem lados de $30$ m e $40$ m formando ângulo reto entre si. Calcule o terceiro lado, o perímetro e a área. Depois, verifique se um segundo terreno, de lados $9$ m, $12$ m e $20$ m, pode existir e como se classifica quanto aos ângulos.

Passo um: o terceiro lado é a hipotenusa, e por Pitágoras $a^2 = 30^2 + 40^2 = 900 + 1600 = 2500$, logo $a = 50$ m, o terno $3$-$4$-$5$ multiplicado por dez. Passo dois: o perímetro é $30 + 40 + 50 = 120$ m. Passo três: tomando um cateto como base e o outro como altura, pois são perpendiculares, a área é $\dfrac{30 \cdot 40}{2} = 600$ m². Passo quatro: no segundo terreno, o maior lado satisfaz $20 < 9 + 12 = 21$, logo o triângulo existe; como $20^2 = 400$ é maior que $9^2 + 12^2 = 81 + 144 = 225$, o triângulo é obtusângulo.

O exemplo encadeia as ferramentas da parte: Pitágoras para o lado, perímetro, área com catetos como base e altura, desigualdade triangular para a existência e comparação de quadrados para a classificação. É o roteiro típico de uma questão completa de geometria plana no ENEM.

Como fechamento, vale montar um quadro de revisão do triângulo com classificação, soma dos ângulos, desigualdade triangular, congruência, área, Pitágoras e as leis dos senos e dos cossenos, indicando ao lado de cada item o padrão de dados que o aciona. Em prova, reconhecer o padrão é a etapa que decide a questão; a conta, depois disso, costuma ser curta. Revisar por padrões de dados, e não só por fórmulas isoladas, é o que transforma conhecimento em velocidade.

Nesta parte, o foco foi o aprofundamento: existência, congruência, área e teorema de Pitágoras.

## Pontos-chave

- Desigualdade triangular: cada lado é menor que a soma dos outros dois; teste o maior lado.
- Terceiro lado entre a diferença e a soma: $|b - c| < x < b + c$.
- Casos de congruência: LLL, LAL, ALA e LAAo; LLA não garante congruência.
- Área: $A = \dfrac{b \cdot h}{2}$, com altura perpendicular à base escolhida.
- Pitágoras: $a^2 = b^2 + c^2$; comparar $a^2$ com $b^2 + c^2$ classifica o triângulo.

## Fontes

- DOLCE, Osvaldo; POMPEU, José Nicolau. Fundamentos de Matemática Elementar, volume 9: Geometria Plana. São Paulo: Atual.
- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
