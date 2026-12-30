# 9.2 - Lei dos Senos e Cossenos (Aprofundamento)

## 1. Intuição e Cenário Real

Imagine duas hastes articuladas de comprimentos $3$ e $4$, como uma dobradiça. Com o ângulo entre elas de $90^\circ$, a distância entre as pontas livres é $5$, por Pitágoras. Fechando a dobradiça para $60^\circ$, as pontas se aproximam e a distância cai; abrindo para $120^\circ$, elas se afastam e a distância cresce. A **lei dos cossenos** é a fórmula que calcula essa distância para qualquer abertura, e Pitágoras aparece dentro dela como o caso particular do ângulo reto.

Ela é a ferramenta dos casos em que a lei dos senos não tem par completo: conhecidos dois lados e o ângulo entre eles, achamos o terceiro lado; conhecidos os três lados, achamos qualquer ângulo. São exatamente as configurações de quem mede um terreno por dois lados e um ângulo de esquina, ou confere os ângulos de uma peça triangular medindo só os lados com uma trena.

![Triângulo qualquer com lados a, b e c e ângulo entre b e c destacado](images/lei-senos-cossenos.svg)

Nesta parte, enunciamos a lei dos cossenos, lemos o sinal do termo corretivo conforme o ângulo seja agudo, reto ou obtuso, usamos a lei para classificar triângulos e para recuperar ângulos a partir dos lados, e fechamos com o critério de escolha entre a lei dos senos e a dos cossenos.

## 2. Fundamentos Básicos

A **lei dos cossenos** afirma que, em qualquer triângulo, o quadrado de um lado é a soma dos quadrados dos outros dois, menos o dobro do produto desses dois lados pelo cosseno do ângulo entre eles:

$$a^2 = b^2 + c^2 - 2bc \cos\hat{A}, \qquad b^2 = a^2 + c^2 - 2ac \cos\hat{B}, \qquad c^2 = a^2 + b^2 - 2ab \cos\hat{C}.$$

Repare no padrão de letras: o lado isolado à esquerda é oposto ao ângulo que aparece no cosseno, e os dois lados do produto são os que formam esse ângulo. Quem escreve a fórmula olhando para o desenho, e não de memória solta, não troca as letras. O termo $-2bc\cos\hat{A}$ é a correção em relação a Pitágoras: ele mede quanto o ângulo se afasta do ângulo reto.

O sinal da correção conta a história da dobradiça. Se o ângulo é reto, o cosseno é zero, a correção some e resta Pitágoras. Se o ângulo é agudo, o cosseno é positivo, a correção subtrai, e o lado oposto fica menor do que seria no caso reto. Se o ângulo é obtuso, o cosseno é negativo, o menos com menos vira soma, e o lado oposto fica maior. Com hastes de $3$ e $4$: a $60^\circ$, $a^2 = 9 + 16 - 24 \cdot \dfrac{1}{2} = 13$; a $90^\circ$, $a^2 = 25$; a $120^\circ$, como $\cos120^\circ = -\dfrac{1}{2}$, $a^2 = 9 + 16 + 12 = 37$. A distância cresce com a abertura, exatamente como a intuição da dobradiça promete.

Isolando o cosseno, a lei também entrega ângulos a partir dos três lados: $\cos\hat{A} = \dfrac{b^2 + c^2 - a^2}{2bc}$. Diferente do seno, o cosseno determina o ângulo sem ambiguidade entre $0^\circ$ e $180^\circ$, porque cada valor de cosseno corresponde a um único ângulo nesse intervalo, e o sinal já diz se ele é agudo ou obtuso. Por isso, para achar ângulo conhecendo lados, a lei dos cossenos é o caminho seguro, sem o fantasma do suplementar.

## 3. Aprofundamento Técnico e Mecanismos

A classificação de triângulos ganha uma leitura completa com a lei dos cossenos. Para o maior lado $a$, compare $a^2$ com $b^2 + c^2$: se $a^2$ é menor, o cosseno do ângulo oposto é positivo e o triângulo é acutângulo; se é igual, o cosseno é zero e o triângulo é retângulo; se é maior, o cosseno é negativo e o triângulo é obtusângulo. É a mesma comparação que fizemos com a recíproca de Pitágoras, agora justificada pelo sinal do cosseno. Basta testar o maior ângulo, pois se ele é agudo, todos são.

Um uso frequente é a distância entre dois pontos com rumos conhecidos, como dois barcos que partem do mesmo porto em direções que formam um ângulo conhecido, ou duas cidades ligadas a uma terceira. O desenho é sempre o mesmo: dois lados conhecidos saindo de um vértice, o ângulo entre eles conhecido, e o lado oposto é a distância procurada. Identificar esse desenho dentro da história é o passo decisivo; depois, é substituição direta.

Também é comum encadear as duas leis: primeiro a lei dos cossenos acha um lado que faltava, criando um par completo, e então a lei dos senos acha os ângulos restantes com menos conta. Ou o contrário: a lei dos senos acha um lado, e a dos cossenos fecha um ângulo com segurança. Resolver um triângulo por completo, com os três lados e os três ângulos, costuma alternar as duas ferramentas, e a escolha da ordem economiza álgebra.

Cuidado com os valores de cosseno de ângulos obtusos notáveis: $\cos120^\circ = -\dfrac{1}{2}$, $\cos135^\circ = -\dfrac{\sqrt{2}}{2}$ e $\cos150^\circ = -\dfrac{\sqrt{3}}{2}$, sempre o negativo do cosseno do suplementar. Esquecer o sinal negativo transforma uma soma em subtração e produz um lado menor que o do caso reto, resultado que a intuição da dobradiça denuncia na hora: ângulo obtuso pede lado oposto grande.

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM, a lei dos cossenos aparece em distâncias entre pontos com ângulo conhecido, em terrenos triangulares, em forças resultantes e em trajetórias com mudança de direção. O enunciado costuma dar dois lados e o ângulo entre eles, às vezes disfarçado de ângulo de desvio ou de rumo, e pede a distância final. Converter o ângulo da história para o ângulo interno do triângulo é, muitas vezes, a verdadeira questão.

As pegadinhas são bem conhecidas. Usar o ângulo errado no cosseno, isto é, um ângulo que não é o oposto ao lado procurado nem o formado pelos lados conhecidos. Esquecer o fator dois do termo corretivo. Trocar o sinal, escrevendo mais onde a fórmula pede menos, sem perceber que o sinal do cosseno já cuida do caso obtuso. E aplicar Pitágoras puro num triângulo que não é retângulo, ignorando a correção inteira.

Outra armadilha é o ângulo externo: se dois rumos formam $60^\circ$ de desvio, o ângulo interno do triângulo pode ser $120^\circ$, o suplementar, dependendo do desenho. Desenhar os vetores ou os caminhos antes de escolher o ângulo evita o erro. Por fim, confira a desigualdade triangular no resultado: cada lado deve ser menor que a soma dos outros dois e maior que a diferença entre eles; um lado fora desse intervalo denuncia conta errada.

## 5. Exemplo Resolvido Passo a Passo

Dois barcos partem do mesmo porto. Um navega $8$ km em uma direção e o outro navega $5$ km em uma direção que forma $60^\circ$ com a primeira. Qual é a distância entre os barcos ao final?

Passo um: o desenho é um triângulo com dois lados conhecidos, $8$ e $5$, e o ângulo entre eles de $60^\circ$. A distância procurada é o lado oposto a esse ângulo, caso clássico da lei dos cossenos, pois não há par completo para a lei dos senos.

Passo dois: substituindo, $a^2 = 8^2 + 5^2 - 2 \cdot 8 \cdot 5 \cdot \cos60^\circ = 64 + 25 - 80 \cdot \dfrac{1}{2} = 89 - 40 = 49$, logo $a = 7$ km. Confira a sanidade: com ângulo reto, a distância seria $\sqrt{89} \approx 9{,}4$ km; com o ângulo agudo de $60^\circ$, ela deve ser menor, e $7$ km está entre a diferença dos lados, $3$, e a soma, $13$, respeitando a desigualdade triangular.

## Pontos-chave

- Lei dos cossenos: $a^2 = b^2 + c^2 - 2bc\cos\hat{A}$, com o ângulo oposto ao lado isolado.
- Ângulo reto anula a correção e devolve Pitágoras; agudo subtrai; obtuso soma, pelo sinal do cosseno.
- Com três lados, $\cos\hat{A} = \dfrac{b^2 + c^2 - a^2}{2bc}$ entrega o ângulo sem ambiguidade de suplementar.
- Classificação: compare $a^2$ com $b^2 + c^2$ para o maior lado $a$; menor é acutângulo, igual é retângulo, maior é obtusângulo.
- Dois lados e o ângulo entre eles, ou três lados, pedem lei dos cossenos; par completo pede lei dos senos.

## Fontes

- DOLCE, Osvaldo; POMPEO, José Nicolau. Fundamentos de Matemática Elementar, volume 9: Geometria Plana. São Paulo: Atual.
- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- LIMA, Elon Lages; CARVALHO, Paulo Cezar Pinto; WAGNER, Eduardo; MORGADO, Augusto César. A Matemática do Ensino Médio, volume 2. Rio de Janeiro: SBM.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
