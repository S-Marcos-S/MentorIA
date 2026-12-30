# 14.3 - Vandermonde e Binet (Avançado)

## 1. Intuição e Cenário Real

Por que o determinante de Vandermonde é exatamente o produto das diferenças? Entender a razão transforma a fórmula decorada em ferramenta flexível: ela explica o sinal, prevê o que acontece com característicos repetidos e conecta o tema à interpolação polinomial, em que procuramos um polinômio que passe por pontos dados. Nesta parte avançada, vemos a ideia da demonstração, as aplicações com parâmetro e os usos mais finos de Binet.

Também tratamos de situações de fronteira: matrizes quase Vandermonde, potências em progressão geométrica, determinante de produtos com a própria inversa e equações em que o determinante é um polinômio cujas raízes são lidas pela fatoração. É o nível cobrado em vestibulares mais exigentes e em questões discursivas.

![Diagrama escuro com a ideia da demonstração de Vandermonde por fatores e a ligação com interpolação polinomial e Binet](images/mat2-14-vandermonde-binet.svg)

## 2. Fundamentos Básicos

A ideia da demonstração usa o **Teorema de Jacobi** e a fatoração. Na matriz de ordem três, subtraímos a primeira coluna das demais: as colunas novas têm zeros na primeira linha e, abaixo, $b-a$, $b^2-a^2$ na segunda coluna e $c-a$, $c^2-a^2$ na terceira. Como $b^2-a^2 = (b-a)(b+a)$ e $c^2-a^2 = (c-a)(c+a)$, extraímos os fatores $(b-a)$ e $(c-a)$ das colunas e expandimos pela primeira linha, restando um determinante de ordem dois que vale $(c+a)-(b+a) = c-b$. O resultado é $(b-a)(c-a)(c-b)$, exatamente o produto das diferenças. O mesmo procedimento, repetido, prova o caso geral.

Outra leitura da demonstração é polinomial: fixados $b$ e $c$, o determinante é um polinômio em $a$ de grau dois que se anula quando $a = b$ e quando $a = c$, pois duas colunas ficam iguais. Logo, ele é múltiplo de $(a-b)(a-c)$, e a comparação de um coeficiente fixa a constante. Essa visão explica por que cada diferença aparece uma única vez.

A ligação com **interpolação** é direta. Procurar um polinômio $p(x) = \alpha + \beta x + \gamma x^2$ que assuma valores dados em $x = a$, $x = b$ e $x = c$ gera um sistema cuja matriz de coeficientes é a Vandermonde transposta. Como o determinante é o produto das diferenças, ele é diferente de zero exatamente quando os pontos têm abscissas distintas, e nesse caso existe um único polinômio interpolador de grau no máximo dois. É a justificativa teórica por trás de ajustar parábolas a três pontos.

## 3. Aprofundamento Técnico e Mecanismos

Com **característicos em progressão geométrica**, o produto das diferenças se simplifica. Para $1$, $2$, $4$ e $8$, em ordem quatro, as diferenças são $1$, $3$, $7$, $2$, $6$ e $4$, cujo produto é $1 \cdot 3 \cdot 7 \cdot 2 \cdot 6 \cdot 4 = 1008$. Repare que nenhum cálculo de determinante de ordem quatro foi feito: só multiplicações de diferenças.

Em equações, o determinante de Vandermonde com um característico variável é um polinômio já fatorado. Com característicos $0$, $1$ e $x$, o determinante é $(1-0)(x-0)(x-1) = x(x-1)$, e a equação determinante igual a $2$ vira $x^2 - x - 2 = 0$, com raízes $x = 2$ e $x = -1$. A estratégia é sempre a mesma: fatorar primeiro, expandir só se necessário.

Do lado de Binet, os usos avançados combinam o teorema com outras propriedades. Se $A$ é invertível e $\det A = d$, então $\det(A^{-1} B A) = \det(A^{-1}) \det B \det A = \det B$: matrizes semelhantes têm o mesmo determinante. Também vale $\det(A^2 - A)$ não se simplifica por Binet diretamente, mas fatorando a matriz, $A^2 - A = A(A-I)$, obtemos $\det(A^2-A) = \det A \cdot \det(A-I)$, desde que a fatoração matricial esteja correta, com atenção à ordem dos fatores.

Outro clássico: se $A^2 = A$ e $A$ é invertível, multiplicando pela inversa obtemos $A = I$; por Binet, $(\det A)^2 = \det A$, logo $\det A$ é $0$ ou $1$. Combinar equações matriciais com Binet costuma restringir o determinante a poucos valores possíveis, e a questão pede exatamente essa restrição.

Por fim, a fronteira do tema: Binet, na forma $\det(AB) = \det A \cdot \det B$, exige matrizes quadradas de mesma ordem. Para matrizes retangulares existe uma generalização, o teorema de Binet-Cauchy, que foge ao escopo do ensino médio, mas vale saber que a fórmula simples não se aplica fora do caso quadrado.

Um desdobramento elegante da leitura polinomial é o determinante com duas linhas de potências repetidas em deslocamento, que aparece em problemas de fatoração: ele se anula quando dois característicos coincidem e, por grau, deve ser múltiplo do produto das diferenças, restando determinar o fator restante, que costuma ser uma soma simétrica dos característicos. Mesmo sem fechar a conta, essa leitura já diz onde estão as raízes e qual é o grau do polinômio resultante. Em Binet, o análogo avançado é usar o teorema para provar impossibilidades: se $AB = I$ com matrizes quadradas, então $\det A \cdot \det B = 1$, logo nenhum dos fatores pode ter determinante zero, e de fato $B$ é a inversa de $A$. Argumentos de impossibilidade via determinante são curtos, rigorosos e muito valorizados em questões discursivas.

## 4. Como o ENEM Cobra e Pegadinhas

Em nível avançado, as pegadinhas são de estrutura. A primeira é a matriz quase Vandermonde, com um expoente trocado ou uma linha fora do padrão: a fórmula não se aplica e insistir nela gera um número plausível, porém errado. Confira linha por linha se os expoentes são $0, 1, 2, \ldots$ na ordem.

A segunda é fatorar matrizes como se fossem números, ignorando a não comutatividade: $A^2 - B^2$ não é $(A-B)(A+B)$ em geral, pois $AB$ pode diferir de $BA$. Já $A^2 - A = A(A-I)$ é válido porque $A$ comuta consigo mesma e com a identidade. Antes de aplicar Binet a uma fatoração, verifique se ela é legítima.

A terceira é concluir igualdade de matrizes a partir de igualdade de determinantes: $\det(AB) = \det(BA)$ não implica $AB = BA$, e $\det A = \det B$ não implica $A = B$. O determinante resume a matriz em um único número e perde quase toda a informação.

Também cuidado com o sinal em característicos negativos ou fracionários: as diferenças posterior menos anterior podem ser negativas, e o sinal final é o produto dos sinais. Escrever cada diferença entre parênteses, sem simplificar de cabeça, evita o erro mais frequente desse nível.

## 5. Exemplo Resolvido Passo a Passo

Seja $A$ uma matriz quadrada de ordem três com $\det A = 2$. Calcule $\det(3A^{-1} A^t)$ e o determinante da Vandermonde de característicos $-1$, $0$ e $2$.

Passo um: separar os efeitos. O escalar $3$ multiplica a matriz inteira de ordem três, contribuindo com $3^3 = 27$. Restam os determinantes de $A^{-1}$ e de $A^t$.

Passo dois: aplicar Binet e as propriedades conhecidas: $\det(A^{-1}) = 1/\det A = 1/2$ e $\det(A^t) = \det A = 2$. Logo, $\det(3A^{-1}A^t) = 27 \cdot (1/2) \cdot 2 = 27$.

Passo três: na Vandermonde, multiplicar as diferenças na ordem dada: $(0-(-1))(2-(-1))(2-0) = 1 \cdot 3 \cdot 2 = 6$. Os dois resultados saíram sem montar matriz alguma, apenas combinando estrutura e propriedades.

## 6. Síntese e Estratégia de Prova

O nível avançado pede três reflexos: reconhecer a estrutura mesmo disfarçada, fatorar antes de expandir, tanto em determinantes com parâmetro quanto em expressões matriciais, e combinar Binet com transposta, escalar e inversa sem perder o expoente da ordem. Quem domina a ideia da demonstração não decora a fórmula: reconstrói o sinal e sabe exatamente quando ela deixa de valer.

## Pontos-chave

- A demonstração de Vandermonde usa Jacobi e fatoração: subtrair a primeira coluna das demais faz surgir cada diferença uma única vez.
- Interpolação polinomial: o sistema do polinômio interpolador tem matriz de Vandermonde, e a unicidade equivale a abscissas distintas.
- Com característico variável, o determinante já vem fatorado e as raízes da equação são lidas das diferenças.
- Matrizes semelhantes têm o mesmo determinante: $\det(A^{-1}BA) = \det B$, por Binet e pelo determinante da inversa.
- Fatorações matriciais exigem cuidado com a ordem: $A^2-A = A(A-I)$ é válido, mas $A^2-B^2$ não fatora em geral.
- Igualdade de determinantes não implica igualdade de matrizes, e a fórmula de Binet simples exige matrizes quadradas de mesma ordem.

## Fontes

- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson; HAZZAN, Samuel. Fundamentos de Matemática Elementar: Sequências, Matrizes, Determinantes e Sistemas. São Paulo: Atual.
- BOLDRINI, José Luiz; COSTA, Sueli I. Rodrigues; FIGUEIREDO, Vera Lúcia; WETZLER, Henry G. Álgebra Linear. São Paulo: Harbra.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
