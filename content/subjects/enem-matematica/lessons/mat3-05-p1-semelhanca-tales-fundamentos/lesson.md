# 5.1 - Semelhança de Triângulos e Teorema de Tales (Fundamentos)

## 1. Intuição e Cenário Real

Conta a tradição que Tales de Mileto mediu a altura de uma pirâmide comparando a sombra dela com a sombra de uma vara de altura conhecida, no mesmo instante. Como os raios do Sol chegam praticamente paralelos, a vara e a pirâmide formam, com suas sombras, dois triângulos com os mesmos ângulos: são **triângulos semelhantes**, um é a versão ampliada do outro. Se a vara de $1{,}5$ m projeta sombra de $2$ m e a sombra da pirâmide mede $80$ m, a altura dela é $60$ m, sem subir em nada.

Semelhança é a ideia de mesma forma, tamanhos possivelmente diferentes: fotografias ampliadas, maquetes, mapas, plantas de casas e telas de celular exibindo a mesma imagem. O que se conserva são os ângulos e as proporções entre os lados. O **teorema de Tales** é a ferramenta que produz essas proporções: um feixe de retas paralelas corta duas transversais em segmentos proporcionais. Juntos, semelhança e Tales permitem medir o inacessível a partir do acessível.

Nesta parte, fixamos a definição de triângulos semelhantes, a razão de semelhança, os três casos que dispensam verificar tudo, o enunciado de Tales e sua versão dentro do triângulo, quando uma reta paralela a um lado corta os outros dois. É a base de quase toda a geometria métrica que vem depois: relações no triângulo retângulo, trigonometria e áreas.

![Dois triângulos semelhantes, um dentro do outro, com lados correspondentes proporcionais e uma reta paralela à base](images/semelhanca-tales.svg)

## 2. Fundamentos Básicos

Dois triângulos são **semelhantes** quando os ângulos correspondentes são congruentes e os lados correspondentes são proporcionais. Escrevemos $\\triangle ABC \\sim \\triangle DEF$ quando $\\hat{A} = \\hat{D}$, $\\hat{B} = \\hat{E}$, $\\hat{C} = \\hat{F}$ e vale a cadeia de razões $\\dfrac{AB}{DE} = \\dfrac{BC}{EF} = \\dfrac{CA}{FD} = k$. O número $k$ é a **razão de semelhança** do primeiro para o segundo: $k > 1$ indica ampliação, $k < 1$ indica redução e $k = 1$ é o caso particular da congruência.

A ordem das letras importa: ela declara quem corresponde a quem. Em $\\triangle ABC \\sim \\triangle DEF$, o lado $AB$ corresponde a $DE$ porque ambos estão entre os dois primeiros vértices nomeados. Montar a proporção com a correspondência trocada é o erro mais comum do assunto. Um hábito seguro é listar os ângulos iguais antes de escrever qualquer fração, e só então montar as razões lado a lado, sempre na mesma ordem: numerador de um triângulo, denominador do outro.

Verificar os três ângulos e os três lados é desnecessário. Valem três **casos de semelhança**: **AA**, dois ângulos congruentes bastam, pois o terceiro sai da soma de $180^\\circ$; **LAL**, dois lados proporcionais com o ângulo compreendido entre eles congruente; e **LLL**, os três lados proporcionais. O caso AA é o mais usado em prova, porque ângulos iguais aparecem de graça: ângulo comum aos dois triângulos, ângulos opostos pelo vértice e ângulos correspondentes formados por retas paralelas.

O **teorema de Tales** afirma: se um feixe de retas paralelas é cortado por duas transversais, os segmentos determinados numa transversal são proporcionais aos segmentos correspondentes na outra. Se as paralelas marcam $AB$ e $BC$ numa transversal e $DE$ e $EF$ na outra, então $\\dfrac{AB}{BC} = \\dfrac{DE}{EF}$, e também $\\dfrac{AB}{AC} = \\dfrac{DE}{DF}$. A leitura prática é montar a proporção sempre comparando pedaço com pedaço correspondente, ou pedaço com total dos dois lados, nunca misturando os dois critérios.

## 3. Aprofundamento Técnico e Mecanismos

A versão de Tales mais cobrada é o **teorema fundamental da semelhança**: toda reta paralela a um lado de um triângulo, cortando os outros dois lados, forma um triângulo menor semelhante ao original. Se $M$ está em $AB$, $N$ está em $AC$ e $MN \\parallel BC$, então $\\triangle AMN \\sim \\triangle ABC$ pelo caso AA, pois o ângulo em $A$ é comum e os ângulos em $M$ e $N$ são correspondentes aos de $B$ e $C$. Daí $\\dfrac{AM}{AB} = \\dfrac{AN}{AC} = \\dfrac{MN}{BC}$.

Repare que a proporção mistura pedaço e total: $AM$ é parte de $AB$. Quando o enunciado dá os dois pedaços de um lado, por exemplo $AM = 4$ e $MB = 6$, o total é $AB = 10$, e é esse total que entra na razão com o triângulo inteiro. Alternativamente, Tales permite comparar pedaço com pedaço: $\\dfrac{AM}{MB} = \\dfrac{AN}{NC}$. As duas montagens estão certas; o que não pode é usar $AM$ de um lado e $NC$ do outro como se fossem correspondentes.

A recíproca também vale e aparece em questões de verificação: se uma reta corta dois lados de um triângulo em segmentos proporcionais, ela é paralela ao terceiro lado. É assim que se prova paralelismo sem medir ângulos. E o mesmo raciocínio vale para feixes com mais paralelas: três ou mais retas paralelas cortam transversais sempre na mesma proporção, o que resolve problemas de divisão de um segmento em partes proporcionais a números dados, como repartir um terreno em faixas.

Um cuidado de leitura: semelhança exige correspondência, não apenas lados proporcionais em qualquer ordem. Se um triângulo tem lados $3$, $4$ e $6$ e outro tem lados $6$, $8$ e $12$, eles são semelhantes com $k = 2$, casando menor com menor e maior com maior. Já lados $3$, $4$, $6$ contra $6$, $9$, $12$ não formam semelhança, porque as razões $\\dfrac{3}{6}$, $\\dfrac{4}{9}$ e $\\dfrac{6}{12}$ não coincidem. Ordenar os lados antes de comparar evita concluir semelhança onde só há coincidência parcial.

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM, semelhança e Tales aparecem disfarçados de sombra de prédio, altura de árvore, largura de rio, rampa, escada encostada, fotografia ampliada e planta de imóvel. O enunciado raramente diz semelhantes: ele dá retas paralelas, raios de Sol, espelhos ou uma figura dentro da outra, e espera que você enxergue os dois triângulos e monte a proporção. Desenhar a situação e marcar os ângulos iguais costuma destravar a questão.

As pegadinhas clássicas são quatro. Primeira: trocar a correspondência dos lados, invertendo uma das razões. Segunda: usar o pedaço no lugar do total, ou o total no lugar do pedaço, no triângulo cortado por paralela. Terceira: supor que lados proporcionais em dois pares bastam sem o ângulo compreendido, confundindo LAL com um caso inexistente. Quarta: esquecer que a razão depende do sentido: de $ABC$ para $DEF$ ela pode ser $2$, e de $DEF$ para $ABC$ será $\\dfrac{1}{2}$.

Também é comum a questão dar a sombra de uma pessoa e a sombra de um poste em horários diferentes, ou com a pessoa sobre uma rampa, quebrando a hipótese de raios paralelos sobre o mesmo plano. E há os problemas em que a semelhança é só a primeira etapa: descobre-se um lado por proporção e depois aplica-se Pitágoras, perímetro ou área. Ler o que a pergunta pede, e não parar no primeiro número encontrado, evita perder a questão no passo final.

## 5. Exemplo Resolvido Passo a Passo

Um poste projeta uma sombra de $12$ m no mesmo instante em que uma vara vertical de $1{,}8$ m projeta sombra de $2{,}4$ m. Qual é a altura do poste? Os raios do Sol são paralelos, os dois objetos são verticais e o chão é horizontal, logo os triângulos formados por objeto e sombra têm os mesmos ângulos: são semelhantes pelo caso AA, com ângulo reto junto ao chão e ângulo de incidência do Sol comum às duas figuras.

Montando a proporção altura sobre sombra, sempre na mesma ordem: $\\dfrac{h}{12} = \\dfrac{1{,}8}{2{,}4}$. Simplificando o lado direito, $\\dfrac{1{,}8}{2{,}4} = \\dfrac{3}{4}$, donde $h = 12 \\cdot \\dfrac{3}{4} = 9$ m. A razão de semelhança da vara para o poste é $5$, pois a sombra cresceu de $2{,}4$ para $12$, e a altura acompanha: $1{,}8 \\cdot 5 = 9$, conferindo o resultado por um segundo caminho.

Agora uma variante dentro do triângulo: em $\\triangle ABC$, o ponto $M$ está sobre $AB$ com $AM = 6$ e $MB = 4$, e a reta por $M$ paralela a $BC$ corta $AC$ em $N$, com $AN = 9$. Quanto mede $NC$? Por Tales comparando pedaço com pedaço, $\\dfrac{AM}{MB} = \\dfrac{AN}{NC}$, ou seja, $\\dfrac{6}{4} = \\dfrac{9}{NC}$, donde $NC = 6$. Repare que não foi preciso conhecer $AC$ inteiro: a proporção entre pedaços resolve direto, e $AC = 15$ sairia como consequência.

## Pontos-chave

- Semelhantes: ângulos correspondentes congruentes e lados correspondentes proporcionais, com razão $k$ constante.
- Casos de semelhança: AA (dois ângulos), LAL (lados proporcionais e ângulo compreendido) e LLL (três lados proporcionais).
- Tales: um feixe de paralelas corta duas transversais em segmentos proporcionais, pedaço com pedaço ou pedaço com total.
- Reta paralela a um lado do triângulo forma triângulo menor semelhante ao original; a recíproca garante o paralelismo.
- A ordem das letras declara a correspondência; trocar um lado de lugar é o erro mais frequente.

## Fontes

- DOLCE, Osvaldo; POMPEO, José Nicolau. Fundamentos de Matemática Elementar, volume 9: Geometria Plana. São Paulo: Atual.
- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
