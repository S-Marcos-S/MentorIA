# 12.3 - Ângulos na Circunferência (Avançado)

## 1. Intuição e Cenário Real

Até aqui, os ângulos na circunferência serviram para medir ângulos a partir de arcos. No nível avançado, eles viram ferramenta de prova e de cálculo de comprimentos: ângulos inscritos iguais geram triângulos semelhantes, o quadrilátero cíclico obedece ao teorema de Ptolomeu ligando lados e diagonais, e todo triângulo inscrito satisfaz a lei dos senos com o diâmetro da circunferência circunscrita como constante.

Essas três pontes, semelhança, Ptolomeu e lei dos senos, transformam problemas de figura em álgebra. É assim que se calcula o raio de uma circunferência a partir de um lado e do ângulo oposto, a diagonal de um quadrilátero inscrito a partir dos lados, ou a razão entre segmentos de cordas que se cruzam, sem medir ângulo algum diretamente.

Nesta parte reunimos os critérios para reconhecer um quadrilátero cíclico, a lei dos senos na forma $\dfrac{a}{\operatorname{sen} A} = 2R$, o teorema de Ptolomeu e as semelhanças escondidas nas cordas, fechando com o roteiro de problemas combinados, em que ângulos, potência de ponto e trigonometria aparecem na mesma figura.

![Diagrama de triângulo inscrito com circunferência circunscrita e quadrilátero cíclico](images/angulos-circunferencia-avancado.svg)

## 2. Fundamentos Básicos

Um quadrilátero é cíclico, com os quatro vértices sobre uma mesma circunferência, se e somente se qualquer uma destas condições vale: ângulos opostos suplementares; um ângulo externo igual ao ângulo interno oposto; dois vértices enxergando um mesmo lado sob ângulos iguais, do mesmo lado da reta; ou, para comprimentos, a igualdade de Ptolomeu entre diagonais e lados. Reconhecer a ciclicidade escondida é frequentemente o passo que destrava a questão, porque libera todos os ângulos inscritos da figura.

A **lei dos senos** afirma que, num triângulo de lados $a$, $b$, $c$ opostos aos ângulos $A$, $B$, $C$, vale $\dfrac{a}{\operatorname{sen} A} = \dfrac{b}{\operatorname{sen} B} = \dfrac{c}{\operatorname{sen} C} = 2R$, onde $R$ é o raio da circunferência circunscrita. A demonstração é um ângulo inscrito: traçando o diâmetro pelo vértice $B$, forma-se um triângulo retângulo em que o lado $a$ é cateto oposto a um ângulo igual a $A$, com hipotenusa $2R$. Logo, $a = 2R \operatorname{sen} A$. Conhecidos um lado e o ângulo oposto, o raio da circunscrita sai imediatamente.

O **teorema de Ptolomeu** diz que, num quadrilátero cíclico $ABCD$, o produto das diagonais é a soma dos produtos dos lados opostos: $AC \cdot BD = AB \cdot CD + BC \cdot AD$. Num retângulo de lados $3$ e $4$, as diagonais medem $5$ e a igualdade confere: $5 \cdot 5 = 3 \cdot 3 + 4 \cdot 4 = 25$. Num quadrado de lado $1$, a diagonal é $\sqrt{2}$ e $\sqrt{2} \cdot \sqrt{2} = 1 \cdot 1 + 1 \cdot 1 = 2$. Ptolomeu calcula uma diagonal ou um lado quando os demais são conhecidos, sem passar por ângulos.

Ângulos inscritos iguais também geram **semelhanças**. Quando duas cordas $AB$ e $CD$ se cruzam em $P$, os triângulos $APC$ e $DPB$ têm ângulos opostos pelo vértice em $P$ e ângulos inscritos que subtendem o mesmo arco, logo são semelhantes, e a proporção resultante é exatamente a potência de ponto, $PA \cdot PB = PC \cdot PD$. Do mesmo modo, a tangente e a secante de um ponto externo geram triângulos semelhantes cuja proporção é $PT^2 = PA \cdot PB$. Potência de ponto é, no fundo, semelhança disfarçada de produto.

## 3. Aprofundamento Técnico e Mecanismos

A lei dos senos com $2R$ resolve o problema inverso do arco capaz: dado um segmento $AB$ de comprimento $10$ cm enxergado sob ângulo de $30^\circ$, o raio da circunferência do arco capaz é $R = \dfrac{10}{2 \operatorname{sen} 30^\circ} = \dfrac{10}{1} = 10$ cm. Se o ângulo fosse $90^\circ$, o raio seria $5$ cm, metade do segmento, como manda o teorema de Tales. Ângulos de visão menores correspondem a circunferências maiores e mais achatadas, intuição útil em navegação e em posicionamento por ângulos.

Ptolomeu também tem uma versão de desigualdade: para quatro pontos quaisquer do plano, vale $AC \cdot BD \le AB \cdot CD + BC \cdot AD$, com igualdade se e somente se os pontos são concíclicos na ordem adequada. Isso transforma o teorema num critério: se a igualdade se verifica, os pontos estão sobre uma mesma circunferência. Em problemas de máximo, a igualdade de Ptolomeu marca a configuração extrema, truque recorrente em olimpíadas e vestibulares exigentes.

Combinando ângulos com comprimentos, o roteiro típico é: primeiro caçar ângulos iguais por arcos, depois declarar semelhanças ou ciclicidade, e só então montar proporções. Num triângulo inscrito com um lado sendo diâmetro, o ângulo reto libera Pitágoras e razões trigonométricas. Num quadrilátero cíclico com uma diagonal sendo diâmetro, surgem dois triângulos retângulos compartilhando a hipotenusa, e Ptolomeu ou Pitágoras fecham os comprimentos.

A área do triângulo também se escreve com o raio circunscrito: $S = \dfrac{abc}{4R}$, consequência de $a = 2R \operatorname{sen} A$ combinada com $S = \dfrac{1}{2} bc \operatorname{sen} A$. Um triângulo de lados $5$, $6$ e $7$ inscrito numa circunferência de raio $R$ tem área, por Heron, $\sqrt{9 \cdot 4 \cdot 3 \cdot 2} = 6\sqrt{6}$, e portanto $R = \dfrac{5 \cdot 6 \cdot 7}{4 \cdot 6\sqrt{6}} = \dfrac{35}{4\sqrt{6}} = \dfrac{35\sqrt{6}}{24}$. Ligar área, lados e raio numa fórmula só é o tipo de atalho que o nível avançado cobra.

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM, esse nível aparece de forma mais discreta: lei dos senos para achar distâncias inacessíveis, triângulo inscrito com diâmetro, quadrilátero cíclico em figura de terreno ou peça. Nos vestibulares mais exigentes, Ptolomeu e critérios de ciclicidade aparecem explicitamente. Em ambos os casos, o erro mais comum é aplicar as fórmulas sem verificar a hipótese: Ptolomeu exige quadrilátero cíclico, e a lei dos senos na forma $2R$ exige identificar corretamente o lado e o ângulo oposto.

As pegadinhas: trocar o ângulo oposto ao lado na lei dos senos, usando um ângulo adjacente; esquecer que a constante é o diâmetro $2R$, e não o raio; em Ptolomeu, emparelhar lados adjacentes em vez de opostos, ou trocar uma diagonal por um lado; e concluir ciclicidade de ângulos opostos iguais, quando o critério é suplementares, somando $180^\circ$. Ângulos opostos iguais caracterizam outra figura, não o quadrilátero cíclico em geral.

Outra armadilha é a ordem dos vértices: Ptolomeu e a suplementaridade pressupõem os vértices na ordem em que aparecem ao redor da circunferência. Se a figura cruza os lados, como num quadrilátero entrelaçado, as fórmulas mudam de sinal. Antes de aplicar, percorra a figura e confirme a ordem circular dos pontos. E em semelhanças geradas por cordas, confira a correspondência dos vértices antes de montar a proporção: trocar dois lados inverte a razão.

## 5. Exemplo Resolvido Passo a Passo

Um quadrilátero cíclico $ABCD$, nessa ordem, tem lados $AB = 3$, $BC = 4$, $CD = 5$ e $DA = 6$, e uma diagonal $AC = 7$. Determine a outra diagonal $BD$ e o raio da circunferência circunscrita ao triângulo $ABC$, sabendo que o ângulo $B$ do quadrilátero mede $90^\circ$.

Passo um: por Ptolomeu, $AC \cdot BD = AB \cdot CD + BC \cdot DA = 3 \cdot 5 + 4 \cdot 6 = 15 + 24 = 39$. Como $AC = 7$, segue $BD = \dfrac{39}{7} \approx 5{,}57$.

Passo dois: no triângulo $ABC$, o lado $AC = 7$ é oposto ao ângulo $B = 90^\circ$. Pela lei dos senos, $\dfrac{AC}{\operatorname{sen} 90^\circ} = 2R$, ou seja, $2R = 7$ e $R = 3{,}5$. Isso é coerente com o teorema de Tales: ângulo reto enxergando $AC$ significa que $AC$ é diâmetro da circunferência, e o mesmo vale para o triângulo $ADC$, cujo ângulo em $D$ também é reto, pois oposto ao de $B$ no quadrilátero cíclico. Duas ferramentas, Ptolomeu e lei dos senos, resolveram comprimentos sem nenhum arco ser medido.

## Pontos-chave

- Quadrilátero cíclico: opostos suplementares, externo igual ao oposto interno, ou igualdade de Ptolomeu.
- Lei dos senos: $\dfrac{a}{\operatorname{sen} A} = 2R$; lado e ângulo oposto determinam o raio circunscrito.
- Ptolomeu: $AC \cdot BD = AB \cdot CD + BC \cdot AD$, produto das diagonais igual à soma dos produtos dos lados opostos.
- Ângulos inscritos iguais geram semelhanças; potência de ponto é semelhança escrita como produto.
- Área do triângulo com raio circunscrito: $S = \dfrac{abc}{4R}$.

## Fontes

- DOLCE, Osvaldo; POMPEO, José Nicolau. Fundamentos de Matemática Elementar, volume 9: Geometria Plana. São Paulo: Atual.
- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
