# 16.1 - Regra de Cramer (Fundamentos)

## 1. Intuição e Cenário Real

Resolver um sistema linear por substituição funciona, mas em sistemas com três incógnitas a conta fica longa e cheia de frações intermediárias. A **Regra de Cramer** oferece um caminho direto e mecânico: cada incógnita é a razão entre dois determinantes, calculados a partir da matriz dos coeficientes e da coluna dos termos independentes. Sem isolar variáveis, sem substituir expressões, apenas determinantes e divisões.

O preço dessa elegância é uma condição: o sistema precisa ser quadrado, com o mesmo número de equações e de incógnitas, e o determinante principal precisa ser diferente de zero. Nesta parte, fixamos o vocabulário, a regra em sistemas dois por dois e o significado da condição, que é a mesma da matriz inversa e da solução única.

![Diagrama escuro com o sistema dois por dois, os determinantes D, Dx e Dy formados pela troca de colunas e as razões que dão x e y](images/mat2-16-regra-de-cramer.svg)

## 2. Fundamentos Básicos

Considere um sistema linear com o mesmo número de equações e de incógnitas. A **matriz dos coeficientes** reúne os coeficientes das incógnitas, na ordem em que elas aparecem, e a **coluna dos termos independentes** reúne os números do lado direito das igualdades. O determinante da matriz dos coeficientes é chamado de **determinante principal** e denotado por $D$.

Para cada incógnita, formamos um determinante auxiliar trocando, na matriz dos coeficientes, a coluna daquela incógnita pela coluna dos termos independentes, mantendo as demais colunas intactas. Em um sistema com incógnitas $x$ e $y$, obtemos $D_x$, trocando a primeira coluna, e $D_y$, trocando a segunda.

A **Regra de Cramer** afirma: se $D \ne 0$, o sistema tem solução única, dada por $x = D_x/D$ e $y = D_y/D$. Em geral, cada incógnita é o determinante auxiliar correspondente dividido pelo determinante principal. O denominador é sempre o mesmo, e é por isso que a condição $D \ne 0$ é indispensável: sem ela, as razões nem sequer estão definidas.

Um sistema quadrado com $D \ne 0$ é chamado de **sistema de Cramer**, e ele é necessariamente possível e determinado, com uma única solução. A ligação com o tema anterior é direta: $D \ne 0$ significa que a matriz dos coeficientes é invertível, e a solução também poderia ser escrita como $X = A^{-1}B$. Cramer é, no fundo, a fórmula da inversa aplicada a uma única coluna.

## 3. Aprofundamento Técnico e Mecanismos

Veja a regra no sistema $2x + y = 5$, $x + 3y = 10$. A matriz dos coeficientes é $\begin{bmatrix} 2 & 1 \\ 1 & 3 \end{bmatrix}$ e o determinante principal é $D = 2 \cdot 3 - 1 \cdot 1 = 5$, diferente de zero, logo há solução única.

Para $D_x$, trocamos a coluna do $x$ pela coluna dos termos independentes, $5$ e $10$: $D_x = \det \begin{bmatrix} 5 & 1 \\ 10 & 3 \end{bmatrix} = 15 - 10 = 5$. Para $D_y$, trocamos a coluna do $y$: $D_y = \det \begin{bmatrix} 2 & 5 \\ 1 & 10 \end{bmatrix} = 20 - 5 = 15$. Portanto, $x = 5/5 = 1$ e $y = 15/5 = 3$, e a conferência nas equações originais, $2 + 3 = 5$ e $1 + 9 = 10$, confirma a solução.

Repare no que não foi trocado: em $D_x$, a coluna do $y$ permaneceu $1$ e $3$; em $D_y$, a coluna do $x$ permaneceu $2$ e $1$. Trocar a coluna errada, ou trocar uma linha em vez de coluna, é o erro que mais aparece quando a regra é aplicada de memória, sem escrever as matrizes.

Outro cuidado é a **ordem das equações e das incógnitas**: a matriz dos coeficientes deve ser montada com as incógnitas sempre na mesma ordem em todas as equações. Se uma equação vem escrita como $y + 2x = 5$, o coeficiente do $x$ continua sendo $2$ e o do $y$, $1$, independentemente da ordem em que os termos foram escritos. Organizar o sistema antes de montar a matriz evita a troca silenciosa de colunas.

Quando $D = 0$, a Regra de Cramer não se aplica, e o sistema pode ser impossível ou possível e indeterminado. Decidir entre esses casos pede outra análise, que faremos no aprofundamento. O que já se pode afirmar é que solução única está descartada: determinante principal zero e solução única são incompatíveis.

Um exemplo de leitura rápida ajuda a fixar o mecanismo: no sistema $x + y = 3$, $x - y = 1$, o determinante principal é $-2$ e os auxiliares são $D_x = -4$ e $D_y = -2$, donde $x = 2$ e $y = 1$, a interseção das duas retas. Repare que nenhum passo isolou variável alguma: foram três determinantes de ordem dois e duas divisões. É essa previsibilidade que torna a regra atraente em prova, desde que a montagem das matrizes seja feita com calma, coluna por coluna, e a conferência final confirme o ponto encontrado nas duas equações.

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM, sistemas lineares aparecem em contextos de compras, misturas e tarifas, geralmente com duas incógnitas, e a Regra de Cramer é um dos caminhos de resolução, ao lado da adição e da substituição. Em vestibulares e concursos, ela é cobrada também de forma direta, pedindo os valores de $D$, $D_x$ e $D_y$ ou apenas de uma das incógnitas.

A primeira pegadinha é trocar a coluna errada no determinante auxiliar: para $D_x$, sai a coluna do $x$ e entra a dos termos independentes, na mesma posição. A segunda é montar a matriz dos coeficientes com as incógnitas em ordens diferentes nas equações, misturando as colunas. A terceira é aplicar a regra com $D = 0$, dividindo por zero sem perceber que a condição falhou.

Também aparece o sistema que não é quadrado, com mais equações do que incógnitas ou o contrário: Cramer não se aplica, e o caminho é o escalonamento. Reconhecer quando a regra vale é parte do conteúdo, e não um detalhe burocrático.

Por fim, confira sempre a solução nas equações originais. Como cada incógnita vem de uma razão de determinantes, um erro de sinal em qualquer determinante contamina o resultado, e a conferência de segundos denuncia o problema antes da entrega.

## 5. Exemplo Resolvido Passo a Passo

Resolva, pela Regra de Cramer, o sistema $3x + 2y = 12$, $x - y = 1$.

Passo um: montar a matriz dos coeficientes e calcular o determinante principal: $D = \det \begin{bmatrix} 3 & 2 \\ 1 & -1 \end{bmatrix} = 3 \cdot (-1) - 2 \cdot 1 = -5$, diferente de zero, logo o sistema é de Cramer e tem solução única.

Passo dois: calcular os determinantes auxiliares. Trocando a coluna do $x$ pela coluna dos termos independentes, $D_x = \det \begin{bmatrix} 12 & 2 \\ 1 & -1 \end{bmatrix} = -12 - 2 = -14$. Trocando a coluna do $y$, $D_y = \det \begin{bmatrix} 3 & 12 \\ 1 & 1 \end{bmatrix} = 3 - 12 = -9$.

Passo três: dividir pelo determinante principal: $x = (-14)/(-5) = 2{,}8$ e $y = (-9)/(-5) = 1{,}8$. Conferindo: $3 \cdot 2{,}8 + 2 \cdot 1{,}8 = 8{,}4 + 3{,}6 = 12$ e $2{,}8 - 1{,}8 = 1$. A solução está correta, com os sinais negativos se cancelando nas razões.

## 6. Síntese e Estratégia de Prova

O roteiro de Cramer é curto: organizar o sistema, montar a matriz dos coeficientes, calcular $D$ e confirmar que é diferente de zero, montar cada determinante auxiliar trocando a coluna certa e dividir. A regra brilha em sistemas dois por dois e quando só uma incógnita é pedida, pois dispensa calcular as demais. E a condição $D \ne 0$ deve ser lida como solução única garantida, a mesma informação da invertibilidade da matriz dos coeficientes.

## Pontos-chave

- A Regra de Cramer vale para sistemas quadrados, com o mesmo número de equações e de incógnitas.
- $D$ é o determinante da matriz dos coeficientes; $D_x$ e $D_y$ trocam a coluna da incógnita pela coluna dos termos independentes.
- Se $D \ne 0$, a solução é única e dada por $x = D_x/D$ e $y = D_y/D$, com o mesmo denominador para todas as incógnitas.
- Sistema com $D \ne 0$ é chamado de sistema de Cramer e é possível e determinado; com $D = 0$, a regra não se aplica.
- Monte a matriz com as incógnitas sempre na mesma ordem e troque colunas, nunca linhas, nos determinantes auxiliares.
- Confira a solução nas equações originais: um erro de sinal em qualquer determinante contamina a razão.

## Fontes

- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson; HAZZAN, Samuel. Fundamentos de Matemática Elementar: Sequências, Matrizes, Determinantes e Sistemas. São Paulo: Atual.
- BOLDRINI, José Luiz; COSTA, Sueli I. Rodrigues; FIGUEIREDO, Vera Lúcia; WETZLER, Henry G. Álgebra Linear. São Paulo: Harbra.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
