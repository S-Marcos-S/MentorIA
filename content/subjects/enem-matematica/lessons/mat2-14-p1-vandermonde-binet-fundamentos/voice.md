# Podcast da Aula — 14.1 - Vandermonde e Binet (Fundamentos)

- Matéria: Matemática
- Tema: Vandermonde e Binet
- Formato: Podcast 2 Apresentadores (Clara & Lucas)
- Duração estimada: 6 minutos

## Roteiro / transcrição

**Clara:** Algumas matrizes têm estrutura tão regular que o determinante sai por fórmula pronta. A matriz de Vandermonde é o exemplo clássico: primeira linha só de uns, segunda linha com os característicos e, abaixo, os quadrados, os cubos e as potências seguintes de cada característico.

**Lucas:** O teste visual é olhar as colunas: cada uma é uma progressão geométrica cuja razão é o característico da coluna. Se a primeira linha é de uns e abaixo de cada número vêm as potências dele, estamos diante de uma Vandermonde.

**Clara:** O determinante é o produto de todas as diferenças entre um característico e os que vêm antes dele, sempre posterior menos anterior. Em ordem três, com característicos a, b e c, o resultado é b menos a, vezes c menos a, vezes c menos b.

**Lucas:** Com característicos um, dois e três, as diferenças são um, dois e um, e o determinante vale dois. Por Sarrus daria o mesmo valor, mas com muito mais conta e muito mais chance de errar um sinal no caminho.

**Clara:** Se dois característicos forem iguais, uma diferença se anula e o determinante é zero. Isso também se enxerga direto na matriz, porque duas colunas ficam completamente iguais, e coluna repetida sempre zera o determinante.

**Lucas:** A segunda estrela da aula é o Teorema de Binet: o determinante do produto de duas matrizes quadradas de mesma ordem é o produto dos determinantes. Não precisamos multiplicar matriz alguma para saber o determinante do produto.

**Clara:** Se o determinante de A é cinco e o de B é três, o determinante de A vezes B é quinze. E o de B vezes A também é quinze, porque números comutam, mesmo que as matrizes produto sejam diferentes entre si.

**Lucas:** Aplicando Binet várias vezes, o determinante de A elevado a n é o determinante de A elevado a n. Se o determinante é menos dois, o quadrado da matriz tem determinante quatro e o cubo tem determinante menos oito.

**Clara:** Se um dos fatores tem determinante zero, o produto inteiro tem determinante zero. Geometricamente, aquela matriz achata o espaço, e nenhuma transformação aplicada depois consegue recuperar o volume que foi perdido.

**Lucas:** Mas atenção ao que Binet não diz: não existe fórmula parecida para a soma. O determinante de A mais B, em geral, não é a soma dos determinantes, e confundir produto com soma é a pegadinha mais comum do tema.

**Clara:** Outra pegadinha é o escalar: multiplicar a matriz inteira de ordem n por k multiplica o determinante por k elevado a n, e não apenas por k. O expoente é a ordem da matriz, sempre.

**Lucas:** Em Vandermonde, o erro clássico é a ordem das diferenças. Cada fator é posterior menos anterior, seguindo a ordem dos característicos nas colunas. Trocar a ordem de um único fator inverte o sinal do resultado final.

**Clara:** Também é comum esquecer uma diferença. Em ordem três são três fatores, um para cada par de característicos. Em ordem quatro já são seis fatores, e a contagem por pares ajuda a não deixar nenhum de fora.

**Lucas:** No exemplo da aula, os característicos eram dois, três e cinco. As diferenças deram um, três e dois, e o determinante da Vandermonde valeu seis, sem nenhuma expansão pela regra de Sarrus.

**Clara:** Depois, com uma matriz A de determinante menos três, Binet entregou o determinante do produto direto: seis vezes menos três, igual a menos dezoito. Nenhuma multiplicação de matrizes foi necessária em momento algum.

**Lucas:** O roteiro de prova fica assim: primeira linha de uns e colunas de potências pedem Vandermonde; determinante de produto ou de potência pede Binet. Só depois dessa leitura vale pensar em Sarrus ou Laplace.

**Clara:** E antes de multiplicar, confira os sinais: a ordem das diferenças em Vandermonde e o sinal de cada determinante em Binet. A conta é curta, e é justamente no sinal que a maioria dos pontos se perde.

**Lucas:** Resumindo: Vandermonde é produto de diferenças, Binet é produto de determinantes. Reconhecer a estrutura antes de calcular transforma uma questão trabalhosa em uma conta de poucos segundos.

**Clara:** Um exemplo de leitura rápida: com característicos zero, um e dois, o determinante é um vezes dois vezes um, igual a dois. O zero entre os característicos não anula nada; quem anula o determinante é a repetição de um característico.

**Lucas:** E se a questão só fornece os determinantes de A e de B e pede o determinante de A ao quadrado vezes B, Binet resolve em uma linha: eleva o primeiro ao quadrado e multiplica pelo segundo, sem montar matriz alguma.
