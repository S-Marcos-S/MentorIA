# 16.3 - Regra de Cramer (Avançado)

## 1. Intuição e Cenário Real

A Regra de Cramer é elegante, mas tem custo: em ordem $n$, ela pede $n+1$ determinantes de ordem $n$, e o cálculo de determinantes por expansão cresce fatorialmente. Para sistemas grandes, o escalonamento é muito mais eficiente, e é por isso que computadores quase nunca usam Cramer. Saber quando a regra é a melhor ferramenta, e quando é armadilha de tempo, é o tema desta parte avançada.

Também tratamos de sistemas homogêneos, de discussão com parâmetro em ordem três, do uso de Cramer para obter uma única incógnita e da ligação fina com a adjunta. É o nível em que a regra deixa de ser receita e vira instrumento de análise.

![Diagrama escuro comparando o custo de Cramer e do escalonamento, com sistema homogêneo e discussão com parâmetro](images/mat2-16-regra-de-cramer.svg)

## 2. Fundamentos Básicos

Um sistema é **homogêneo** quando todos os termos independentes são zero. Ele sempre admite a solução trivial, com todas as incógnitas nulas. Se $D \ne 0$, essa é a única solução, pois os auxiliares, com uma coluna de zeros, valem zero e as razões são nulas. Se $D = 0$, há soluções não triviais, infinitas, e o sistema é possível e indeterminado, nunca impossível.

Esse é um critério muito cobrado: sistema homogêneo quadrado tem solução diferente da trivial se, e somente se, $D = 0$. Com parâmetro, a pergunta vira encontrar os valores que anulam o determinante principal, sem resolver sistema algum.

O **custo computacional** merece números. Em ordem três, Cramer pede quatro determinantes três por três, trabalho razoável à mão. Em ordem dez, seriam onze determinantes de ordem dez, cada um com milhões de termos pela expansão, enquanto o escalonamento resolve o sistema com poucas centenas de operações. A conclusão prática: Cramer é ferramenta de sistemas pequenos, de discussão teórica e de obtenção de uma única incógnita.

Justamente aí está sua vantagem fina: se a questão pede só o valor de $y$ em um sistema três por três, bastam $D$ e $D_y$, dois determinantes, sem calcular $x$ e $z$. Em questões de múltipla escolha com uma única incógnita pedida, esse atalho economiza metade do trabalho.

## 3. Aprofundamento Técnico e Mecanismos

A ligação com a **adjunta** mostra de onde a regra vem. A solução de $AX = B$ é $X = A^{-1}B = \frac{1}{\det A} \operatorname{adj}(A) B$. A coordenada correspondente a uma incógnita é o produto de uma linha da adjunta pela coluna $B$, e esse produto é exatamente o determinante auxiliar daquela incógnita, pela expansão de Laplace ao longo da coluna trocada. Cramer é, portanto, a fórmula da inversa lida coordenada a coordenada.

Com **parâmetro** em ordem três, o determinante principal costuma ser um polinômio no parâmetro, e a discussão segue o mapa de casos: fora das raízes, solução única; em cada raiz, análise separada com auxiliares ou escalonamento. Considere o sistema $x + y + z = 1$, $x + my + z = 1$, $x + y + mz = 1$. Subtraindo a primeira equação das demais, obtemos $(m-1)y = 0$ e $(m-1)z = 0$. Se $m \ne 1$, então $y = z = 0$ e $x = 1$, solução única. Se $m = 1$, as três equações coincidem e há infinitas soluções com $x + y + z = 1$. O determinante principal se anula exatamente em $m = 1$, como o mapa de casos prevê.

Em contextos aplicados, Cramer aparece em circuitos elétricos pequenos, em equilíbrio de forças com poucas incógnitas e em ajustes com três parâmetros, situações em que a fórmula fechada por incógnita é mais útil do que o processo iterativo do escalonamento. A escolha do método deve considerar o tamanho do sistema, o número de incógnitas pedidas e a necessidade de discutir casos.

Também vale registrar o que Cramer não faz: não resolve sistemas não quadrados, não decide sozinho o caso $D = 0$ com auxiliares nulos e não é eficiente em ordens grandes. Para essas situações, o escalonamento, tema da próxima aula, é a ferramenta geral.

Um uso teórico fino da regra é a dependência contínua da solução em relação aos dados: como cada incógnita é razão de determinantes, que são polinômios nos coeficientes e nos termos independentes, pequenas variações nos dados produzem pequenas variações na solução, desde que o determinante principal esteja longe de zero. Quando $D$ é pequeno em módulo, ao contrário, a solução fica sensível e grandes mudanças podem surgir de pequenas perturbações, fenômeno estudado em análise numérica. Mesmo sem aprofundar esse estudo, a leitura qualitativa já orienta a prática: determinante principal próximo de zero pede cautela redobrada com arredondamentos e com a interpretação do resultado.

## 4. Como o ENEM Cobra e Pegadinhas

Em nível avançado, as pegadinhas são de interpretação. A primeira é afirmar que sistema homogêneo pode ser impossível: nunca pode, pois a solução trivial sempre existe; a discussão é apenas entre solução única trivial e infinitas soluções. A segunda é pedir solução não trivial e esquecer que a condição é $D = 0$, não $D \ne 0$.

A terceira é aplicar Cramer em sistema grande ou com muitos zeros sem olhar a estrutura: se a matriz é triangular, a substituição regressiva resolve em segundos, e os determinantes de Cramer são trabalho desnecessário. Antes de escolher o método, olhe o tamanho e a estrutura do sistema.

Com parâmetro, o erro clássico é dividir por uma expressão no parâmetro sem separar o caso em que ela se anula, perdendo justamente os casos especiais que a questão quer discutir. Cada divisão por expressão com parâmetro exige o registro do caso excluído.

Por fim, cuidado com a leitura de $D_x = 0$: se $D \ne 0$, isso significa apenas que $x = 0$ na solução única, e não qualquer degeneração do sistema. Auxiliar nulo com determinante principal não nulo é informação sobre a incógnita, não sobre a classificação.

## 5. Exemplo Resolvido Passo a Passo

Determine os valores de $m$ para os quais o sistema homogêneo $x + my = 0$, $mx + y = 0$ admite solução diferente da trivial, e encontre as soluções nesses casos.

Passo um: calcular o determinante principal: $D = \det \begin{bmatrix} 1 & m \\ m & 1 \end{bmatrix} = 1 - m^2$. Sistema homogêneo tem solução não trivial exatamente quando $D = 0$, ou seja, $m = 1$ ou $m = -1$.

Passo dois: analisar $m = 1$. As equações viram $x + y = 0$ e $x + y = 0$, a mesma reta, com infinitas soluções da forma $y = -x$, para $x$ qualquer.

Passo três: analisar $m = -1$. As equações viram $x - y = 0$ e $-x + y = 0$, também equivalentes, com soluções da forma $y = x$. Fora desses valores, $D \ne 0$ e a única solução é a trivial, $x = y = 0$, como Cramer confirma com auxiliares nulos.

## 6. Síntese e Estratégia de Prova

O uso avançado de Cramer é seletivo: sistemas pequenos, uma única incógnita pedida, discussão teórica e sistemas homogêneos são o seu território; sistemas grandes, não quadrados ou com estrutura triangular pedem escalonamento ou substituição regressiva. E o mapa de casos continua valendo: $D \ne 0$ é solução única, $D = 0$ pede análise, e homogêneo nunca é impossível.

Em resumo, Cramer é fórmula fechada com domínio bem delimitado, e reconhecer esse domínio é parte do domínio do conteúdo.

## Pontos-chave

- Sistema homogêneo sempre tem a solução trivial; há solução não trivial se, e somente se, $D = 0$.
- Cramer pede $n+1$ determinantes de ordem $n$: ótimo em sistemas pequenos, inviável em ordens grandes, onde o escalonamento vence.
- Se só uma incógnita é pedida, bastam $D$ e o auxiliar correspondente, sem calcular as demais.
- Cramer é a fórmula da inversa lida coordenada a coordenada, via adjunta e expansão de Laplace.
- Com parâmetro, as raízes de $D$ são os casos especiais; nunca divida por expressão no parâmetro sem separar o caso nulo.
- Auxiliar nulo com $D \ne 0$ significa apenas incógnita nula na solução única, sem degeneração do sistema.

## Fontes

- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson; HAZZAN, Samuel. Fundamentos de Matemática Elementar: Sequências, Matrizes, Determinantes e Sistemas. São Paulo: Atual.
- BOLDRINI, José Luiz; COSTA, Sueli I. Rodrigues; FIGUEIREDO, Vera Lúcia; WETZLER, Henry G. Álgebra Linear. São Paulo: Harbra.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
