# 19.1 - Sistema Linear Homogêneo (Fundamentos)

## 1. Intuição e Cenário Real

Na discussão de sistemas, vimos três casos possíveis: SPD, SPI e SI. Existe, porém, uma família especial de sistemas em que um dos casos simplesmente desaparece. É o **sistema linear homogêneo**, aquele em que todos os **termos independentes** são iguais a zero. Um exemplo é o sistema formado por $x+y=0$ e $2x-y=0$: repare que, à direita do sinal de igualdade, só aparece o zero.

A consequência imediata é que a **solução trivial**, aquela com zero em todas as incógnitas, sempre funciona: substituindo $x=0$ e $y=0$, cada equação vira $0=0$, uma igualdade verdadeira. Portanto, um sistema homogêneo sempre tem pelo menos uma solução e **nunca é impossível**. O caso SI está fora do mapa, e a discussão se resume a duas possibilidades.

Nesta parte, definimos o sistema homogêneo com precisão, entendemos o papel da solução trivial e aprendemos o critério do determinante principal para decidir entre solução única e infinitas soluções, com exemplos nos dois casos e as pegadinhas mais comuns do tema.

Antes de avançar, fixe um exemplo mental que resume a aula inteira: duas retas pela origem. Se elas têm direções diferentes, cruzam-se apenas na origem e a única solução é a trivial, caso SPD. Se têm a mesma direção, são a mesma reta e todos os seus pontos são soluções, caso SPI. Não há como desenhar duas retas pela origem paralelas e distintas, e é exatamente por isso que o caso impossível não existe aqui. Sempre que a memória falhar, volte a esse desenho: ele contém a definição, os dois casos e a razão de o terceiro caso desaparecer, tudo numa imagem só, fácil de reconstruir sob pressão de prova.

![Diagrama escuro do sistema homogêneo: termos independentes nulos, solução trivial sempre presente e impossibilidade do caso SI](images/sistema-linear-homogeneo.svg)

## 2. Fundamentos Básicos

Um sistema linear é **homogêneo** quando todas as suas equações têm termo independente nulo. Em forma matricial, escrevemos $AX=0$, em que $A$ é a matriz dos coeficientes, $X$ é a coluna das incógnitas e o segundo membro é a coluna nula. Se pelo menos um termo independente for diferente de zero, o sistema é **não homogêneo**, também chamado de sistema completo em alguns livros.

A **solução trivial** é a ênupla $(0,0,\ldots,0)$, com zeros em todas as posições. Ela sempre satisfaz um sistema homogêneo, porque cada equação se reduz a uma soma de produtos de coeficientes por zero, igual a zero. Qualquer outra solução, com pelo menos uma incógnita diferente de zero, é chamada de **solução não trivial**, ou solução própria.

Como a solução trivial sempre existe, restam dois casos. Se ela for a única solução, o sistema é **SPD**. Se existirem soluções não triviais, então existem infinitas, pois múltiplos de uma solução também são soluções, e o sistema é **SPI**. Não há terceira possibilidade, e é essa simplificação que torna a discussão do homogêneo mais curta que a do sistema geral.

Vale comparar o homogêneo com o sistema geral para fixar a diferença. No sistema geral, $D=0$ abre dois caminhos, SPI ou SI, e é preciso um segundo olhar para decidir. No homogêneo, $D=0$ fecha a questão: é SPI, com soluções não triviais garantidas. Essa economia acontece porque os termos independentes nulos eliminam a possibilidade de contradição, que era justamente o que separava os dois casos. Quem entende o porquê não decora a regra: ela vira consequência natural da solução trivial sempre presente e da proporcionalidade forçada quando o determinante se anula.

## 3. Aprofundamento Técnico e Mecanismos

Para sistema homogêneo quadrado, o critério é o **determinante principal** $D$, formado pelos coeficientes das incógnitas. Se $D\ne 0$, o sistema é SPD e a única solução é a trivial. Se $D=0$, o sistema é SPI e admite infinitas soluções, incluindo soluções não triviais. Repare que, diferente do sistema geral, aqui $D=0$ decide sozinho: não é preciso comparar termos independentes, porque eles são todos nulos e a contradição do caso SI nunca aparece.

Veja os dois casos. No sistema $x+y=0$ e $2x-y=0$, temos $D=1\cdot(-1)-2\cdot1=-3\ne0$, logo a única solução é $(0,0)$. Já no sistema $x+y=0$ e $2x+2y=0$, temos $D=1\cdot2-2\cdot1=0$, logo há infinitas soluções: qualquer par da forma $(t,-t)$, como $(1,-1)$ ou $(3,-3)$, satisfaz as duas equações.

A mesma regra vale em três incógnitas: $D\ne0$ implica apenas a solução trivial $(0,0,0)$, e $D=0$ garante soluções não triviais. É esse critério que transforma perguntas do tipo para que valor do parâmetro o sistema admite solução não trivial em uma simples equação $D=0$.

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM e em vestibulares, o sistema homogêneo aparece de três formas: reconhecer que ele nunca é impossível, decidir se admite solução não trivial e encontrar o parâmetro que permite solução diferente da trivial. As três se resolvem com o critério do determinante e com a lembrança de que a solução trivial sempre existe.

As pegadinhas são bem conhecidas. Primeira: classificar um homogêneo como SI, o que é impossível por definição. Segunda: concluir que, por ter a solução trivial, o sistema é SPD, esquecendo que pode haver infinitas outras soluções quando $D=0$. Terceira: achar que solução não trivial significa todas as incógnitas diferentes de zero; basta uma delas ser diferente de zero, como em $(1,0,-1)$ ou $(0,5,0)$.

Também é comum confundir homogêneo com sistema de coeficientes nulos. Homogêneo diz respeito aos termos independentes, não aos coeficientes: $3x-2y=0$ é homogênea, enquanto $0x+0y=5$ nem sequer é uma equação útil, pois é uma contradição. Guardar onde o zero precisa estar evita a confusão.

Outro ponto de atenção é a escrita do sistema. Muitas vezes o homogêneo aparece disfarçado, com termos dos dois lados da igualdade, como $x+y=2y$ ou $3x=z$. Antes de classificar, passe tudo para um lado só e confira se o termo independente é mesmo zero. Só depois dessa arrumação é que se pode afirmar que o sistema é homogêneo e aplicar o critério do determinante. Classificar antes de arrumar é fonte clássica de erro, porque um termo independente escondido muda completamente os casos possíveis.

## 5. Exemplo Resolvido Passo a Passo

Classifique o sistema homogêneo $x+2y-z=0$, $2x-y+z=0$ e $x-y+2z=0$ e, se houver soluções não triviais, exiba uma.

Passo um: monte a matriz dos coeficientes e calcule o determinante principal. Pelas linhas $(1,2,-1)$, $(2,-1,1)$ e $(1,-1,2)$, a regra de Sarrus dá $D=(-2+2+2)-(1-1+8)=2-8=-6$. Como $D=-6\ne0$, o sistema é SPD.

Passo dois: sendo SPD e homogêneo, a única solução é a trivial, $(0,0,0)$. Não existe solução não trivial para exibir, e qualquer terna diferente de zero falhará em pelo menos uma das equações. Confira, por exemplo, $(1,0,0)$: na primeira equação, $1+0-0=1\ne0$.

Passo três: conclua a classificação completa. O sistema é possível e determinado, com solução única trivial. Se o determinante tivesse dado zero, a conclusão seria SPI, com infinitas soluções, e o passo seguinte seria escalonar para descrevê-las com um parâmetro livre, tema da próxima parte desta aula.

## 6. Estratégia e Síntese

A estratégia para o sistema homogêneo cabe em poucas linhas. Primeiro, confirme que todos os termos independentes são nulos; se forem, descarte o caso SI de imediato, porque a solução trivial sempre existe. Depois, calcule o determinante principal: diferente de zero, SPD com apenas a solução trivial; igual a zero, SPI com infinitas soluções, incluindo não triviais.

Essa simplicidade faz do homogêneo um tema generoso em prova: metade da discussão some antes de qualquer conta. Na próxima parte, aprendemos a descrever todas as soluções quando $D=0$, usando escalonamento, incógnita livre e grau de liberdade, e a tratar sistemas homogêneos com mais incógnitas que equações, nos quais a solução não trivial é garantida.

Também é útil pensar geometricamente desde já. Em duas incógnitas, cada equação homogênea é uma reta que passa pela origem. Duas retas pela origem ou coincidem, gerando infinitas soluções sobre a reta comum, ou se cruzam só na origem, gerando apenas a solução trivial. Não existe a configuração de retas paralelas distintas, porque retas pela origem com a mesma direção são a mesma reta. A geometria, mais uma vez, explica por que o caso SI desaparece e por que só restam SPD e SPI.

## Pontos-chave

- Sistema homogêneo é aquele em que todos os termos independentes são nulos: $AX=0$.
- A solução trivial, com zero em todas as incógnitas, sempre satisfaz o sistema homogêneo.
- Por isso, sistema homogêneo nunca é SI: ou é SPD, só com a trivial, ou SPI, com infinitas soluções.
- Se $D\ne0$, a única solução é a trivial; se $D=0$, existem soluções não triviais.
- Solução não trivial é aquela com pelo menos uma incógnita diferente de zero, não necessariamente todas.

## Fontes

- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson; HAZZAN, Samuel. Fundamentos de Matemática Elementar: Sequências, Matrizes, Determinantes e Sistemas. São Paulo: Atual.
- BOLDRINI, José Luiz et al. Álgebra Linear. São Paulo: Harbra.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
