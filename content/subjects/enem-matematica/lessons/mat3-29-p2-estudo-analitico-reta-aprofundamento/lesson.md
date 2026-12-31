# 29.2 - Estudo Analítico da Reta (Aprofundamento)

## 1. Intuição e Cenário Real

Duas ruas podem correr lado a lado sem nunca se encontrar, cruzar-se formando um ângulo qualquer ou encontrar-se em esquina perfeita de noventa graus. No plano cartesiano, essas três situações correspondem a retas paralelas, concorrentes e perpendiculares, e a geometria analítica decide cada caso comparando coeficientes, sem precisar desenhar a cidade inteira em escala para enxergar o cruzamento.

Também surge a pergunta pela menor distância de um ponto a uma rua: não é a distância até qualquer ponto dela, e sim o comprimento do segmento perpendicular, o caminho mais curto até a reta. Essa ideia aparece em afastamentos de construções, largura de faixas, distância de uma antena a uma rodovia e, mais adiante, decide a posição de uma reta em relação a uma circunferência.

![Diagrama de estudo analítico da reta com os elementos principais da aula](images/estudo-analitico-reta-aprofundamento.svg)

Nesta parte reunimos as ferramentas de relação entre retas: montar a equação a partir de dois pontos, reconhecer paralelismo e perpendicularidade pelos coeficientes, encontrar o ponto de interseção resolvendo um sistema e calcular a distância de um ponto a uma reta pela fórmula do módulo. São os instrumentos que transformam desenho em decisão algébrica confiável.

## 2. Fundamentos Básicos

Dados dois pontos distintos, existe uma única reta passando por eles. O caminho prático é calcular o coeficiente angular pela razão das variações e aplicar a equação fundamental com um dos pontos. Há também a forma por determinante, em que um ponto genérico $(x, y)$ está alinhado com $A$ e $B$ quando o determinante das três linhas de coordenadas se anula, útil quando os números são grandes ou há parâmetro envolvido.

Duas retas não verticais são paralelas quando têm o mesmo coeficiente angular. Se, além disso, tiverem o mesmo coeficiente linear, são coincidentes, a mesma reta escrita de dois jeitos; se os coeficientes lineares diferirem, são paralelas distintas e não têm ponto comum. Retas verticais $x = k_1$ e $x = k_2$ também são paralelas entre si, caso que a comparação de coeficientes angulares não alcança e precisa ser lembrado à parte.

Duas retas são concorrentes quando se cruzam em um único ponto, o que ocorre quando os coeficientes angulares são diferentes. Esse ponto é a solução do sistema formado pelas duas equações: igualar as expressões de $y$ nas formas reduzidas, resolver para $x$ e substituir de volta. Geometricamente, resolver o sistema é procurar o endereço exato do cruzamento das duas ruas.

O caso especial de concorrência é a perpendicularidade: duas retas não verticais são perpendiculares quando o produto dos coeficientes angulares vale $-1$, isto é, $m_1 \cdot m_2 = -1$, ou $m_2 = -\dfrac{1}{m_1}$. Uma reta horizontal só é perpendicular a uma vertical, par que foge da regra do produto porque a vertical não tem coeficiente angular. Trocar o sinal e inverter a fração são os dois gestos simultâneos dessa condição.

Um cuidado importante é que coeficiente angular igual não basta para afirmar que há duas retas paralelas distintas: é preciso comparar também um ponto ou o coeficiente linear. Se um ponto da primeira reta satisfaz a equação da segunda, elas são coincidentes e têm infinitos pontos comuns; caso contrário, são paralelas distintas. Essa verificação de um único ponto separa os dois casos que o coeficiente angular, sozinho, não distingue.

[[interactive:int-1]]

## 3. Aprofundamento Técnico e Mecanismos

Pela forma geral, as posições relativas se leem nas proporções: retas $a_1x + b_1y + c_1 = 0$ e $a_2x + b_2y + c_2 = 0$ são paralelas quando $(a_1, b_1)$ é proporcional a $(a_2, b_2)$, pois seus vetores normais apontam na mesma direção. São coincidentes quando também $c_1$ e $c_2$ seguem a mesma proporção, e perpendiculares quando $a_1a_2 + b_1b_2 = 0$, o produto escalar dos vetores normais se anulando.

A distância de um ponto $P_0 = (x_0, y_0)$ à reta $ax + by + c = 0$ é $d = \dfrac{|ax_0 + by_0 + c|}{\sqrt{a^2 + b^2}}$. O numerador mede, a menos de escala, o quanto o ponto falha em satisfazer a equação; o denominador corrige essa escala pelo comprimento do vetor normal. O módulo garante distância não negativa, e o resultado é zero exatamente quando o ponto pertence à reta.

Antes de aplicar a fórmula, a reta precisa estar na forma geral com tudo de um lado. Se ela vem na reduzida $y = mx + n$, reescrevemos como $mx - y + n = 0$ e só então substituímos. Usar os coeficientes da reduzida diretamente na fórmula, sem essa conversão, é um dos erros mais frequentes do tema, porque o denominador passa a ser calculado com os números errados.

O ângulo entre duas retas se obtém dos coeficientes angulares por $\tan\theta = \left|\dfrac{m_2 - m_1}{1 + m_1m_2}\right|$, tomando o ângulo agudo entre elas. Quando o denominador se anula, $m_1m_2 = -1$ e recaímos na perpendicularidade, com ângulo de noventa graus. A fórmula é menos cobrada que as condições de paralelismo, mas explica por que o produto igual a menos um é tão especial.

A projeção ortogonal do ponto sobre a reta, o pé da perpendicular, também pode ser calculada: é a interseção da reta dada com a perpendicular a ela passando pelo ponto. Esse ponto é o mais próximo da reta e aparece em problemas de menor caminho, de sombra projetada e de ponto simétrico em relação a uma reta, obtido dobrando o segmento que liga o ponto à sua projeção.

[[interactive:int-2]]

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM, posições relativas aparecem em malhas de ruas, trajetórias que se cruzam, feixes de luz e rampas de acessibilidade. A questão costuma dar as equações ou dois pontos de cada reta e pedir se são paralelas, perpendiculares ou onde se encontram. Converter tudo para a forma reduzida e comparar coeficientes resolve a maioria dos casos em poucas linhas.

As pegadinhas: concluir paralelismo só pelo coeficiente angular e esquecer de verificar se as retas são coincidentes; aplicar o produto igual a menos um quando uma das retas é vertical ou horizontal; e esquecer o módulo na distância, entregando valor negativo como se distância pudesse ser negativa. Cada alternativa errada costuma corresponder a um desses deslizes específicos.

Outra armadilha é a distância entre retas paralelas calculada como distância entre dois pontos quaisquer, um de cada reta, sem garantir perpendicularidade. O correto é tomar um ponto de uma delas e aplicar a fórmula da distância até a outra. Ligar pontos arbitrários mede um segmento inclinado, maior que a distância verdadeira entre as retas.

Questões de parâmetro pedem o valor que torna duas retas paralelas ou perpendiculares: igualam-se os coeficientes angulares no primeiro caso e impõe-se o produto igual a menos um no segundo, resolvendo a equação resultante. Quando o parâmetro está na forma geral, converter para reduzida antes de comparar evita confundir coeficiente de $x$ com coeficiente angular, que são coisas diferentes.

Em contextos de movimento, duas trajetórias retilíneas se cruzam no ponto de interseção das retas, mas isso não significa encontro dos móveis: para haver encontro, eles precisam estar nesse ponto no mesmo instante. A geometria analítica entrega o lugar do cruzamento; o tempo de chegada de cada um é uma segunda conta, e confundir cruzamento de trajetórias com colisão é uma leitura apressada que as questões exploram.

## 5. Exemplo Resolvido Passo a Passo

Considere $r: y = 2x + 1$ e $s: x + 2y - 4 = 0$. Determine a posição relativa entre elas, o ponto de interseção e a distância do ponto $P = (1, 1)$ até $s$. Passo um: o coeficiente angular de $r$ é $2$; isolando $y$ em $s$, obtemos $y = -\dfrac{1}{2}x + 2$, com coeficiente $-\dfrac{1}{2}$. O produto vale $2 \cdot \left(-\dfrac{1}{2}\right) = -1$, logo as retas são perpendiculares e, portanto, concorrentes.

Passo dois: igualando as expressões, $2x + 1 = -\dfrac{1}{2}x + 2$, donde $\dfrac{5}{2}x = 1$ e $x = \dfrac{2}{5}$. Substituindo em $r$, $y = \dfrac{4}{5} + 1 = \dfrac{9}{5}$. O cruzamento é $\left(\dfrac{2}{5}, \dfrac{9}{5}\right)$, e conferir esse ponto na equação de $s$ confirma a conta: $\dfrac{2}{5} + \dfrac{18}{5} - 4 = 0$.

Passo três: a distância de $P$ a $s$ usa a forma geral de $s$: $d = \dfrac{|1 + 2 \cdot 1 - 4|}{\sqrt{1^2 + 2^2}} = \dfrac{|-1|}{\sqrt{5}} = \dfrac{\sqrt{5}}{5}$. O valor positivo e menor que um é coerente com o desenho, pois $P$ está próximo da reta sem pertencer a ela, e o módulo cuidou do sinal negativo que apareceu no numerador.

[[interactive:int-3]]

## Pontos-chave

- Paralelas: coeficientes angulares iguais; coincidentes se também os lineares forem iguais.
- Perpendiculares: $m_1 \cdot m_2 = -1$; horizontal só é perpendicular à vertical.
- Interseção de concorrentes é a solução do sistema das duas equações.
- Distância ponto-reta: $d = \dfrac{|ax_0 + by_0 + c|}{\sqrt{a^2 + b^2}}$, com a reta na forma geral.
- Na forma geral, paralelismo é proporcionalidade dos vetores normais $(a, b)$.

## Fontes

- IEZZI, Gelson. Fundamentos de Matemática Elementar, volume 7: Geometria Analítica. São Paulo: Atual.
- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- LIMA, Elon Lages. Coordenadas no Plano. Rio de Janeiro: Sociedade Brasileira de Matemática.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
