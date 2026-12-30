# 4.3 - Pontos Notáveis de um Triângulo (Avançado)

## 1. Intuição e Cenário Real

Desenhe um triângulo qualquer, marque o circuncentro, o baricentro e o ortocentro, e uma surpresa aparece: os três pontos estão perfeitamente alinhados, sobre uma mesma reta, com o baricentro entre os outros dois e a um terço do caminho. Ninguém impôs esse alinhamento; ele é uma consequência profunda da estrutura do triângulo, descoberta por Euler no século XVIII e chamada de **reta de Euler**.

Nesta parte avançada, estudamos as relações entre os pontos notáveis: a reta de Euler e sua razão, a circunferência dos nove pontos, as coordenadas do incentro como média ponderada pelos lados e os teoremas de Ceva e Menelaus, que caracterizam quando três cevianas concorrem e quando três pontos são colineares. São resultados que unificam o tema e aparecem em olimpíadas e questões difíceis.

O fio condutor é que os pontos notáveis não são quatro curiosidades isoladas, mas peças de uma mesma estrutura, com distâncias e alinhamentos precisos entre si.

![Diagrama de um triângulo com medianas e baricentro](images/euler.svg)

## 2. Fundamentos Básicos

A **reta de Euler** afirma que, em qualquer triângulo não equilátero, o circuncentro $O$, o baricentro $G$ e o ortocentro $H$ são colineares, nessa ordem, com $OG : GH = 1 : 2$, ou seja, $GH = 2 \cdot OG$ e $OH = 3 \cdot OG$. No equilátero, os três coincidem e a reta fica indeterminada. O incentro, em geral, não está sobre a reta de Euler, exceto no isósceles, em que todos os pontos estão no eixo de simetria.

A **circunferência dos nove pontos** passa por nove pontos especiais: os pontos médios dos três lados, os pés das três alturas e os pontos médios dos segmentos que ligam o ortocentro aos vértices. Seu centro é o ponto médio do segmento $OH$, sobre a reta de Euler, e seu raio é metade do raio circunscrito, $\dfrac{R}{2}$. É um dos teoremas mais bonitos da geometria elementar: nove pontos definidos de maneiras diferentes sobre um mesmo círculo.

Em coordenadas, o **incentro** é a média ponderada dos vértices pelos comprimentos dos lados opostos: $I = \dfrac{aA + bB + cC}{a+b+c}$, onde $a$, $b$, $c$ são os lados opostos a $A$, $B$, $C$. A intuição é a de pesos proporcionais aos lados colocados nos vértices. Comparando com o baricentro, média simples, vê-se como cada ponto notável corresponde a um esquema de pesos: iguais no baricentro, lados opostos no incentro.

## 3. Aprofundamento Técnico e Mecanismos

Uma **ceviana** é qualquer segmento de um vértice a um ponto do lado oposto: medianas, bissetrizes e alturas são cevianas especiais. O **teorema de Ceva** caracteriza a concorrência: cevianas de $A$, $B$, $C$ a pontos $D$, $E$, $F$ dos lados opostos concorrem num único ponto se, e somente se, $\dfrac{BD}{DC} \cdot \dfrac{CE}{EA} \cdot \dfrac{AF}{FB} = 1$. É a ferramenta geral por trás da concorrência das medianas, bissetrizes e alturas, que são casos particulares com razões conhecidas.

O **teorema de Menelaus** é o dual de Ceva para colinearidade: pontos $D$, $E$, $F$ sobre as retas dos lados são colineares se, e somente se, o mesmo produto de razões vale $1$ em módulo, com sinal negativo na versão orientada. Ceva e Menelaus transformam perguntas de concorrência e alinhamento em contas com razões de segmentos, método poderoso em problemas de geometria com pontos sobre os lados.

Distâncias entre pontos notáveis também têm fórmulas. A distância entre circuncentro e incentro obedece à **fórmula de Euler**: $OI^2 = R(R - 2r)$, de onde sai a desigualdade $R \ge 2r$, com igualdade só no equilátero. E a distância do circuncentro ao ortocentro satisfaz $OH^2 = 9R^2 - (a^2+b^2+c^2)$, ligando a reta de Euler aos lados. São resultados que mostram como $R$ e $r$ controlam a geometria interna do triângulo.

O teorema da bissetriz interna, parente próximo, afirma que a bissetriz divide o lado oposto em partes proporcionais aos lados adjacentes: se a bissetriz de $A$ encontra $BC$ em $D$, então $\dfrac{BD}{DC} = \dfrac{AB}{AC}$. É ele que permite calcular os segmentos da base e, com Ceva, confirmar a concorrência das bissetrizes no incentro.

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM, o nível avançado aparece de forma indireta: coordenadas de pontos notáveis, distâncias em estruturas e questões que combinam área, raios e razões. A reta de Euler e Ceva raramente são pedidos pelo nome, mas o raciocínio de razões sobre cevianas e de médias ponderadas resolve questões difíceis de geometria analítica e plana.

As pegadinhas incluem colocar o incentro sobre a reta de Euler em qualquer triângulo, quando isso só vale no isósceles; inverter a razão $OG : GH$, que é $1:2$ com $G$ mais perto de $O$; e aplicar Ceva com as razões em ordem trocada, o que inverte o produto. Em coordenadas do incentro, o erro típico é ponderar pelo lado adjacente em vez do lado oposto ao vértice.

Também é comum confundir a circunferência dos nove pontos com a circunscrita: o raio dela é metade de $R$ e o centro é o ponto médio de $OH$, não o circuncentro. E atenção: no equilátero, a reta de Euler não está definida, pois os pontos coincidem; afirmações sobre ela pressupõem triângulo não equilátero.

A reta de Euler também pode ser demonstrada por homotetia, e a demonstração ilumina a razão $1:2$. A homotetia de centro no baricentro e razão $-\dfrac{1}{2}$ leva cada vértice ao ponto médio do lado oposto, transformando o triângulo no seu triângulo medial. Nessa transformação, o ortocentro do triângulo original vai para o circuncentro, e a colinearidade com a razão decorre das propriedades da homotetia. É um exemplo de como transformações geométricas explicam relações que a conta bruta apenas verifica.

O triângulo medial, formado pelos pontos médios dos lados, é semelhante ao original com razão $\dfrac{1}{2}$ e área um quarto da original. Seus vértices estão sobre a circunferência dos nove pontos, e seu circuncentro é o centro dessa circunferência. Ligar triângulo medial, nove pontos e reta de Euler num mesmo desenho mostra a estrutura inteira de uma vez e é um excelente exercício de síntese do tema.

Historicamente, os pontos notáveis ilustram como a geometria elementar continuou produzindo descobertas depois de Euclides: a reta de Euler é do século XVIII, a circunferência dos nove pontos foi estudada no século XIX, e hoje se conhecem milhares de centros de triângulo catalogados. O triângulo, a figura mais simples, revelou uma riqueza que dois mil anos de estudo não esgotaram, e cada centro novo é definido por uma propriedade de simetria ou de equilíbrio.

## 5. Exemplo Resolvido Passo a Passo

Num triângulo, o circuncentro $O$ e o baricentro $G$ distam $4$ cm. Determine a distância do baricentro ao ortocentro e a distância de $O$ a $H$. Depois, num triângulo de lados $6$, $8$ e $10$, calcule $R$, $r$ e a distância $OI$ entre circuncentro e incentro.

Passo um: pela reta de Euler, $GH = 2 \cdot OG = 8$ cm, com $G$ entre $O$ e $H$, logo $OH = OG + GH = 12$ cm. Passo dois: o triângulo de lados $6$, $8$, $10$ é retângulo, com $R$ metade da hipotenusa, $R = 5$, área $24$ e semiperímetro $12$, donde $r = \dfrac{24}{12} = 2$. Passo três: pela fórmula de Euler, $OI^2 = R(R - 2r) = 5(5 - 4) = 5$, logo $OI = \sqrt{5}$ cm, aproximadamente $2{,}24$ cm.

O exemplo usa as duas relações avançadas centrais: a razão da reta de Euler para posicionar $H$ a partir de $O$ e $G$, e a fórmula $OI^2 = R(R-2r)$ para a distância entre os centros das circunferências. São contas curtas que substituem construções longas quando os raios são conhecidos.

Como fechamento, vale montar um quadro de revisão com as quatro linhas, os quatro pontos, suas propriedades de equidistância, posições conforme o tipo do triângulo e fórmulas quantitativas principais. Em prova, a sequência vencedora é traduzir a situação para o ponto certo, lembrar sua propriedade característica e só então calcular. Quem domina esse quadro resolve a maioria das questões do tema sem desenhar a figura inteira, apenas com a correspondência certa entre linha, ponto e propriedade.

Nesta parte, o foco foi relacionar os pontos: reta de Euler, nove pontos, Ceva, Menelaus e fórmula de Euler.

## Pontos-chave

- Reta de Euler: $O$, $G$, $H$ colineares, com $GH = 2 \cdot OG$; incentro fora dela, em geral.
- Circunferência dos nove pontos: raio $\dfrac{R}{2}$, centro no ponto médio de $OH$.
- Incentro em coordenadas: média ponderada dos vértices pelos lados opostos.
- Ceva caracteriza concorrência de cevianas; Menelaus, colinearidade, pelo produto de razões.
- Fórmula de Euler: $OI^2 = R(R - 2r)$, donde $R \ge 2r$, com igualdade só no equilátero.

## Fontes

- DOLCE, Osvaldo; POMPEU, José Nicolau. Fundamentos de Matemática Elementar, volume 9: Geometria Plana. São Paulo: Atual.
- COXETER, Harold Scott MacDonald; GREITZER, Samuel L. Geometry Revisited. Washington: Mathematical Association of America.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
