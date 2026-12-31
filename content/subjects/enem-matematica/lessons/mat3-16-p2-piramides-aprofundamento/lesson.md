# 16.2 - Pirâmides (Aprofundamento)

## 1. Intuição e Cenário Real

Na pirâmide regular moram três triângulos retângulos escondidos, e quase todo problema do tema consiste em escolher o certo. Um liga altura, apótema da base e apótema da pirâmide. Outro liga apótema da pirâmide, metade do lado da base e aresta lateral. O terceiro liga altura, raio da base e aresta lateral. Dominar esse mapa é dominar pirâmides.

O tetraedro regular merece capítulo próprio dentro do capítulo: todas as arestas iguais, faces equiláteras, e fórmulas fechadas para altura, área total e volume em função da aresta. Ele aparece em química, em dados de quatro faces e em questões que pedem a altura de um sólido que não tem nenhuma face horizontal óbvia para apoiar o raciocínio.

![Diagrama de uma pirâmide quadrangular com altura e apótema destacados](images/piramides-aprofundamento.svg)

Nesta parte organizamos as relações entre as medidas, deduzimos as fórmulas do tetraedro regular e resolvemos pirâmides triangulares e hexagonais completas, em que a área da base já traz radicais e o apótema da base precisa ser calculado a partir da geometria do polígono regular.

## 2. Fundamentos Básicos

Chamando $h$ a altura, $a_b$ o apótema da base, $a_p$ o apótema da pirâmide, $l$ o lado da base e $e$ a aresta lateral, as relações são: $a_p^2 = h^2 + a_b^2$; $e^2 = a_p^2 + \left(\dfrac{l}{2}\right)^2$; e $e^2 = h^2 + R^2$, onde $R$ é o raio da circunferência circunscrita à base, distância do centro a um vértice. Qualquer duas medidas conhecidas costumam destravar as demais por esses triângulos.

O apótema da base depende do polígono: no quadrado de lado $l$, $a_b = \dfrac{l}{2}$ e $R = \dfrac{l\sqrt{2}}{2}$; no hexágono regular de lado $l$, $a_b = \dfrac{l\sqrt{3}}{2}$ e $R = l$, porque o hexágono se divide em triângulos equiláteros; no triângulo equilátero de lado $l$, $a_b = \dfrac{l\sqrt{3}}{6}$ e $R = \dfrac{l\sqrt{3}}{3}$, pois o centro divide a mediana na razão de dois para um.

No **tetraedro regular** de aresta $a$, cada face tem área $\dfrac{a^2\sqrt{3}}{4}$ e a área total é $A_t = a^2\sqrt{3}$. A altura é $h = \dfrac{a\sqrt{6}}{3}$, obtida por Pitágoras entre a aresta e o raio da base triangular. O volume, um terço da base vezes a altura, resulta $V = \dfrac{a^3\sqrt{2}}{12}$. São três fórmulas para guardar juntas, sempre em função da aresta.

Repare nos radicais: área total com $\sqrt{3}$, altura com $\sqrt{6}$, volume com $\sqrt{2}$. Trocar os radicais entre as fórmulas é o erro típico de quem decorou sem deduzir. Um antídoto é lembrar que a altura é menor que a aresta, e $\dfrac{\sqrt{6}}{3} \approx 0{,}82$ confirma isso, enquanto um coeficiente maior que $1$ denunciaria a troca.

## 3. Aprofundamento Técnico e Mecanismos

Na pirâmide triangular regular, a base é um triângulo equilátero e as faces laterais são isósceles; ela só é tetraedro regular quando as arestas laterais igualam as da base. Problemas completos pedem volume e área total a partir do lado da base e da aresta lateral: primeiro o apótema da pirâmide pelo triângulo da face, depois a altura pelo triângulo com o apótema da base, e só então as fórmulas.

Na pirâmide hexagonal regular, a base generosa de área $\dfrac{3l^2\sqrt{3}}{2}$ faz o volume crescer rápido, e o apótema da base $\dfrac{l\sqrt{3}}{2}$ entra no triângulo da altura. Como o raio da base é o próprio lado, a aresta lateral satisfaz $e^2 = h^2 + l^2$, relação especialmente limpa que as questões exploram dando $e$ e $l$ para pedir $h$ e o volume.

Também aparecem pirâmides com faces laterais equiláteras sobre base quadrada, o meio octaedro: se o lado da base é $l$ e as faces são triângulos equiláteros de lado $l$, o apótema da pirâmide é $\dfrac{l\sqrt{3}}{2}$ e a altura sai de $h^2 = \dfrac{3l^2}{4} - \dfrac{l^2}{4} = \dfrac{l^2}{2}$, ou seja, $h = \dfrac{l\sqrt{2}}{2}$. Duas dessas pirâmides coladas pela base formam o octaedro regular.

A estratégia geral de resolução é desenhar o corte que contém as medidas: o corte pelo apótema mostra altura e apótemas; o corte pela diagonal mostra altura, raio e aresta lateral; a face lateral isolada mostra apótema da pirâmide, metade do lado e aresta lateral. Escolher o corte certo transforma o problema espacial num triângulo retângulo plano.

## 4. Como o ENEM Cobra e Pegadinhas

Nas provas, o aprofundamento aparece quando a altura não é dada e precisa ser descoberta, ou quando a aresta lateral é o dado e a área lateral é o pedido. A leitura deve listar as medidas conhecidas e identificar, no mapa dos três triângulos, qual relação conecta o conhecido ao procurado, em vez de tentar fórmulas decoradas de volume direto.

Pegadinhas: usar o apótema da base do quadrado, metade do lado, numa base hexagonal ou triangular; trocar os radicais das fórmulas do tetraedro regular; supor que pirâmide triangular regular é sempre tetraedro regular; e esquecer que, na base triangular, o centro divide a mediana na razão de dois para um, afetando apótema e raio.

Outra armadilha é dar a área lateral e pedir a altura: é preciso desfazer o caminho, da área lateral ao apótema da pirâmide, do apótema à altura por Pitágoras, e da altura ao volume. Problemas em cadeia punem quem só sabe andar para a frente nas fórmulas.

O tetraedro regular também é o sólido dos quatro pontos equidistantes no espaço, e por isso aparece em química na geometria do carbono tetraédrico, com ângulos de ligação de aproximadamente $109{,}5^\circ$ entre as arestas que partem de um vértice. Esse ângulo, cujo cosseno é $-\dfrac{1}{3}$, é um dos números mais famosos da geometria espacial aplicada. Reconhecer o tetraedro por trás da molécula de metano mostra como a contagem abstrata de vértices e arestas descreve estruturas reais da matéria.

Outro cuidado é com a pirâmide triangular regular de arestas laterais muito longas: as faces laterais ficam estreitas e altas, o apótema da pirâmide cresce, mas a altura cresce quase igual, e o volume continua governado pela base e pela altura. Comparar pirâmides de mesma base e alturas diferentes, percebendo que a área lateral pode variar muito sem que o volume acompanhe na mesma proporção, desfaz a intuição de que superfície grande significa sólido cheio.

Um último refinamento é perceber que todas as relações deste aprofundamento são Pitágoras com nomes diferentes. Não há fórmula nova de verdade: há três triângulos retângulos desenhados dentro do sólido, e a habilidade é enxergá-los. Quem desenha o corte adequado transforma qualquer pirâmide regular num problema plano de ensino fundamental, e é por isso que as questões mais difíceis do tema costumam ter resolução curta depois que a figura certa aparece no rascunho. Treinar o desenho dos três cortes, até fazê-los sem pensar, é o investimento com maior retorno neste capítulo.

Guarde também a ordem de conferência ao terminar um problema: a altura deve ser menor que o apótema da pirâmide e menor que a aresta lateral, e o apótema da pirâmide deve ser menor que a aresta lateral. Se alguma dessas desigualdades falhar, um triângulo foi montado com hipotenusa e cateto trocados, e a correção é rápida antes de entregar a resposta.

## 5. Exemplo Resolvido Passo a Passo

Uma pirâmide regular de base quadrada tem lado da base $8$ cm e aresta lateral $\sqrt{41}$ cm. Determine sua altura, seu volume e sua área lateral.

Passo um: pelo triângulo da face lateral, $a_p^2 = e^2 - \left(\dfrac{l}{2}\right)^2 = 41 - 16 = 25$, logo o apótema da pirâmide é $5$ cm. Passo dois: o apótema da base é $4$ cm, e a altura satisfaz $h^2 = a_p^2 - a_b^2 = 25 - 16 = 9$, donde $h = 3$ cm. Passo três: o volume é $V = \dfrac{1}{3} \cdot 64 \cdot 3 = 64$ cm$^3$. Passo quatro: a área lateral é $4$ triângulos de área $\dfrac{8 \cdot 5}{2} = 20$ cm$^2$, total $80$ cm$^2$. Dois triângulos retângulos em cadeia destravaram todas as medidas.

## Pontos-chave

- Três triângulos: $a_p^2 = h^2 + a_b^2$, $e^2 = a_p^2 + (l/2)^2$ e $e^2 = h^2 + R^2$.
- Apótema da base: quadrado $l/2$, hexágono $l\sqrt{3}/2$, triângulo equilátero $l\sqrt{3}/6$.
- Tetraedro regular de aresta $a$: $A_t = a^2\sqrt{3}$, $h = \dfrac{a\sqrt{6}}{3}$, $V = \dfrac{a^3\sqrt{2}}{12}$.
- Pirâmide triangular regular só é tetraedro regular se arestas laterais igualam as da base.
- Meio octaedro: faces equiláteras sobre base quadrada de lado $l$ dão altura $\dfrac{l\sqrt{2}}{2}$.
- Estratégia: escolher o corte certo, pelo apótema, pela diagonal ou pela face, e resolver o triângulo plano.

## Fontes

- DOLCE, Osvaldo; POMPEO, José Nicolau. Fundamentos de Matemática Elementar, volume 10: Geometria Espacial. São Paulo: Atual.
- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
