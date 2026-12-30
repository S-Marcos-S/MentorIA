# 5.3 - Semelhança de Triângulos e Teorema de Tales (Avançado)

## 1. Intuição e Cenário Real

As fórmulas mais decoradas da geometria plana, como $h^2 = mn$ e $b^2 = am$ no triângulo retângulo, não são fatos isolados: são proporções entre triângulos semelhantes disfarçadas. Quem enxerga a semelhança por trás delas não precisa decorar a lista inteira, porque reconstrói qualquer relação em segundos a partir de uma única figura. Nesta parte, a semelhança deixa de ser o assunto e vira a ferramenta de demonstração.

O mesmo acontece com a potência de ponto, que organiza cordas, secantes e tangentes a uma circunferência numa única igualdade de produtos, e com as diagonais do trapézio, que se cortam na razão das bases. Em todos os casos, o gesto é o mesmo: identificar dois triângulos com ângulos iguais, declarar a correspondência e escrever a proporção, que às vezes aparece rearranjada como produto de dois segmentos.

Também tratamos de razões de áreas com cevianas e de problemas compostos, em que a proporção fornece um comprimento que depois alimenta Pitágoras, uma área ou uma segunda semelhança. É o nível em que o ENEM e os vestibulares combinam assuntos, e em que organizar a figura vale mais que conhecer fórmulas.

![Triângulo retângulo com altura relativa à hipotenusa formando dois triângulos semelhantes ao original](images/semelhanca-avancado.svg)

## 2. Fundamentos Básicos

Num triângulo retângulo $ABC$, reto em $A$, trace a altura $AH$ relativa à hipotenusa $BC$, com projeções $BH = m$ e $HC = n$, de modo que $m + n = a$, a hipotenusa. Os três triângulos da figura, $ABC$, $HBA$ e $HAC$, são semelhantes entre si pelo caso AA: todos têm um ângulo reto e compartilham um ângulo agudo com o triângulo maior. É dessa semelhança tripla que saem todas as relações métricas.

Comparando os dois triângulos menores, $\\dfrac{h}{n} = \\dfrac{m}{h}$, donde $h^2 = mn$: a altura é a média geométrica das projeções. Comparando cada menor com o maior, obtemos $c^2 = am$ e $b^2 = an$: cada cateto ao quadrado é a hipotenusa vezes a sua projeção. E de $\\dfrac{bc}{a} = h$ vem $ah = bc$, a igualdade das duas maneiras de calcular a área. Somando $b^2 + c^2 = a(m+n) = a^2$, recuperamos o teorema de Pitágoras.

A **potência de ponto** diz que, se por um ponto $P$ passam duas retas cortando uma circunferência em $A$ e $B$ e em $C$ e $D$, então $PA \\cdot PB = PC \\cdot PD$. Quando $P$ está dentro, são duas cordas que se cruzam; quando está fora, são duas secantes; e se uma reta é tangente, tocando em $T$, vale $PT^2 = PA \\cdot PB$. A prova é semelhança pelo caso AA, usando ângulos inscritos que enxergam o mesmo arco.

Nas diagonais de um trapézio de bases $B$ e $b$, o ponto de interseção divide cada diagonal na razão $B:b$. Os triângulos formados junto às bases são semelhantes, pois as bases paralelas geram ângulos alternos internos iguais, e os ângulos opostos pelo vértice no cruzamento completam o caso AA. Da mesma figura sai que os triângulos laterais, junto às pernas, têm áreas iguais.

## 3. Aprofundamento Técnico e Mecanismos

Razões de áreas com cevianas seguem a regra da mesma altura: se $D$ está sobre $BC$ com $\\dfrac{BD}{DC} = r$, então as áreas de $ABD$ e $ADC$ estão na razão $r$. Combinando duas cevianas, comparações em cadeia permitem achar a área de qualquer pedaço interno a partir de razões sobre os lados, sem conhecer medida alguma. É a técnica por trás dos problemas de área com pontos sobre os lados em frações simples, como terços e quartos.

Um caso clássico: ligando um vértice ao ponto médio do lado oposto, a mediana divide o triângulo em duas áreas iguais. Ligando os três pontos médios ou traçando as três medianas, surgem seis triângulos de mesma área ao redor do baricentro. E se um ponto sobre um lado está a um terço do vértice, a ceviana correspondente separa um terço da área total, fato que se lê direto da razão das bases com altura comum.

Problemas compostos pedem encadear etapas: a semelhança fornece um segmento, Pitágoras fornece outro, e a área fecha a questão; ou a razão de áreas fornece a razão linear, que fornece um perímetro. A organização que funciona é anotar na figura tudo o que cada etapa entrega, em vez de guardar números soltos. Também vale conferir ordens de grandeza: cateto menor que hipotenusa, altura menor que cada cateto, área parcial menor que a total.

Por fim, a semelhança aparece dentro de figuras maiores: um quadrado inscrito num triângulo, com a base sobre a base do triângulo e os vértices superiores sobre os lados, gera um triângulo menor semelhante no topo. Se a base do triângulo é $B$, a altura é $H$ e o lado do quadrado é $x$, vale $\\dfrac{x}{B} = \\dfrac{H-x}{H}$. É o modelo de muitos problemas de inscrição, e a equação sai de uma única proporção bem montada.

## 4. Como o ENEM Cobra e Pegadinhas

No nível avançado, o ENEM e os vestibulares cobram a figura sem nomear a semelhança: escada e parede com um caixote encostado, sombra com espelho, trapézio de um terreno, cordas de uma circunferência desenhada como roda ou arco. A habilidade testada é decompor a figura em triângulos semelhantes e decidir a ordem das etapas, mais do que aplicar uma fórmula decorada.

As pegadinhas incluem trocar projeção com cateto nas relações métricas, usando $b^2 = am$ com a projeção do outro cateto; aplicar potência de ponto com segmentos inteiros no lugar dos pedaços a partir de $P$; e, no trapézio, supor que as diagonais se cortam ao meio, o que só vale no paralelogramo. Também é comum dar a razão das áreas e esperar a raiz antes de montar a proporção de comprimentos.

Outra armadilha é a figura com informação demais ou de menos: dados que não entram na conta, para testar seleção, e o caso em que falta um dado mas a razão pedida não depende dele, como nas áreas com cevianas. Nesses problemas, atribuir um valor conveniente, por exemplo área total igual a $1$ ou lado igual a $6$, transforma a razão abstrata em aritmética concreta e costuma destravar a solução.

## 5. Exemplo Resolvido Passo a Passo

Num triângulo retângulo, a altura relativa à hipotenusa mede $6$ cm e uma das projeções mede $4$ cm. Determine a outra projeção, a hipotenusa e os catetos. Pela relação $h^2 = mn$, temos $36 = 4n$, logo $n = 9$ cm e a hipotenusa mede $a = m + n = 13$ cm. Repare que os números já anunciam um triângulo conhecido, o de lados $5$, $12$ e $13$, o que serve de conferência.

Os catetos saem de $c^2 = am = 13 \\cdot 4 = 52$, donde $c = 2\\sqrt{13}$ cm, e de $b^2 = an = 13 \\cdot 9 = 117$, donde $b = 3\\sqrt{13}$ cm. Conferindo por Pitágoras: $52 + 117 = 169 = 13^2$. E a área, por $ah = bc$, vale $\\dfrac{13 \\cdot 6}{2} = 39$ cm$^2$, que também é $\\dfrac{2\\sqrt{13} \\cdot 3\\sqrt{13}}{2} = 39$ cm$^2$. Três caminhos, um resultado.

Segundo exemplo, potência de ponto: duas cordas se cruzam dentro de uma circunferência, uma dividida em pedaços $4$ e $9$, a outra em $6$ e $x$. Pela igualdade dos produtos, $4 \\cdot 9 = 6x$, donde $x = 6$. Se o ponto estivesse fora, com secantes de pedaços externos $3$ e $5$ e cordas inteiras $3 + x$ e $5 + 7$, a conta seria $3(3+x) = 5 \\cdot 12$, donde $x = 17$: o cuidado é usar, a partir de $P$, o pedaço externo e a secante inteira.

## Pontos-chave

- Altura na hipotenusa: os três triângulos são semelhantes; $h^2 = mn$, $b^2 = an$, $c^2 = am$ e $ah = bc$.
- Potência de ponto: $PA \\cdot PB = PC \\cdot PD$; com tangente, $PT^2 = PA \\cdot PB$.
- Diagonais do trapézio se cortam na razão das bases; os triângulos laterais têm áreas iguais.
- Ceviana sobre a base na razão $r$ divide a área na mesma razão $r$, por altura comum.
- Quadrado inscrito no triângulo: $\\dfrac{x}{B} = \\dfrac{H-x}{H}$, uma proporção resolve a inscrição.

## Fontes

- DOLCE, Osvaldo; POMPEO, José Nicolau. Fundamentos de Matemática Elementar, volume 9: Geometria Plana. São Paulo: Atual.
- BARBOSA, João Lucas Marques. Geometria Euclidiana Plana. Rio de Janeiro: SBM.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
