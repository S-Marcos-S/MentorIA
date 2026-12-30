# 14.2 - Vandermonde e Binet (Aprofundamento)

## 1. Intuição e Cenário Real

Na parte anterior, a matriz de Vandermonde apareceu na forma clássica: primeira linha de uns e potências descendo pelas colunas. Nas provas, porém, ela costuma vir disfarçada: transposta, com um fator comum numa linha, com as potências nas linhas em vez das colunas ou com característicos em outra ordem. O aprofundamento desta aula é aprender a enxergar a estrutura sob o disfarce e a corrigir o sinal quando a ordem muda.

Do lado de Binet, avançamos para produtos de três ou mais matrizes, combinações com transposta e escalar, e o uso do teorema para decidir invertibilidade e calcular o determinante da inversa. É o repertório que transforma questões aparentemente trabalhosas em contas de uma linha.

![Diagrama escuro com Vandermonde de ordem quatro e suas seis diferenças, além de Binet aplicado a produto de três matrizes e à inversa](images/mat2-14-vandermonde-binet.svg)

## 2. Fundamentos Básicos

A forma **transposta** de Vandermonde também é comum: as potências crescem ao longo das linhas, com a primeira coluna de uns e cada linha formada por $1, a, a^2$ para o seu característico. Como o determinante da transposta é igual ao da matriz, a fórmula não muda: continua sendo o produto das diferenças posterior menos anterior, agora seguindo a ordem dos característicos nas linhas.

Em **ordem quatro**, com característicos $a$, $b$, $c$ e $d$, são seis diferenças, uma para cada par: $(b-a)(c-a)(d-a)(c-b)(d-b)(d-c)$. Com característicos $1$, $2$, $3$ e $4$, o determinante vale $1 \cdot 2 \cdot 3 \cdot 1 \cdot 2 \cdot 1 = 12$. O padrão de contagem ajuda a não esquecer fatores: o primeiro característico aparece subtraindo em três fatores, o segundo em dois e o terceiro em um.

Quando a primeira linha não é de uns, mas de um mesmo número, há um **fator comum** para extrair. Em $\begin{bmatrix} 2 & 2 & 2 \\ 2 & 4 & 6 \\ 2 & 8 & 18 \end{bmatrix}$, a primeira coluna tem fator $2$, a segunda tem fator $2$ e a terceira também; extraindo $2$ de cada coluna, sobra a Vandermonde de característicos $1$, $2$ e $3$, de determinante $2$. O determinante original é $2 \cdot 2 \cdot 2 \cdot 2 = 16$. A regra geral: fator extraído de uma fila multiplica o determinante, fila por fila.

Também é possível que as potências comecem deslocadas, por exemplo com linhas $a, b, c$, depois $a^2, b^2, c^2$ e depois $a^3, b^3, c^3$. Nesse caso, cada coluna tem o característico como fator comum: extraindo $a$, $b$ e $c$ das colunas, volta-se à Vandermonde clássica e o determinante é $abc(b-a)(c-a)(c-b)$.

## 3. Aprofundamento Técnico e Mecanismos

Binet se estende a qualquer número de fatores: $\det(ABC) = \det A \cdot \det B \cdot \det C$, para matrizes quadradas de mesma ordem. Combinando com a transposta e com o escalar, obtemos expressões como $\det(2A^t B) = 2^n \det A \cdot \det B$ em ordem $n$, lembrando que o escalar multiplica a matriz inteira e por isso entra elevado à ordem.

A aplicação mais importante é o **determinante da inversa**. Se $A$ é invertível, $A A^{-1} = I$ e, aplicando Binet, $\det A \cdot \det(A^{-1}) = \det I = 1$, logo $\det(A^{-1}) = 1/\det A$. Se $\det A = 4$, o determinante da inversa é $1/4$, sem calcular inversa alguma. Daí também se conclui que matriz invertível tem determinante diferente de zero: se fosse zero, o produto com qualquer matriz teria determinante zero, nunca um.

Outra leitura útil: $\det(AB) = \det(BA)$ sempre, pois os dois lados são $\det A \cdot \det B$. Isso vale mesmo quando $AB \ne BA$, situação comum com matrizes. E se $A$ e $B$ comutam ou não, Binet não se importa: o teorema só fala dos determinantes.

Com Vandermonde, um uso frequente é a **equação com parâmetro**. Se os característicos são $1$, $2$ e $x$, o determinante é $(2-1)(x-1)(x-2) = (x-1)(x-2)$, e ele se anula exatamente quando $x = 1$ ou $x = 2$, isto é, quando o parâmetro repete um característico existente. A fórmula fatorada entrega as raízes sem expandir polinômio algum.

Vale ainda registrar o caso da Vandermonde com característicos simétricos. Com $-2$, $0$ e $2$, as diferenças são $2$, $4$ e $2$, e o determinante vale $16$, positivo porque todas as diferenças posterior menos anterior são positivas quando os característicos estão em ordem crescente. Esse é um teste de sanidade útil: característicos em ordem estritamente crescente geram determinante positivo, e qualquer sinal negativo no resultado indica erro de ordem em alguma diferença. Do lado de Binet, o mesmo teste aparece ao combinar escalar negativo com ordem ímpar: em ordem três, $\det(-A) = -\det A$, enquanto em ordem dois, $\det(-A) = \det A$. Conferir a paridade da ordem antes de decidir o sinal evita uma família inteira de erros.

## 4. Como o ENEM Cobra e Pegadinhas

As questões de aprofundamento costumam combinar disfarce e sinal. Trocar duas colunas de uma Vandermonde inverte o sinal do determinante, porque trocar filas paralelas inverte o sinal; equivalentemente, a ordem dos característicos muda e uma das diferenças troca de sinal. Antes de aplicar a fórmula, anote os característicos na ordem em que aparecem, da esquerda para a direita ou de cima para baixo.

Outra pegadinha é extrair fator comum de uma fila e esquecer de multiplicar o determinante por ele, ou extrair o fator da matriz inteira quando ele está em uma fila só. Cada fila da qual se extrai um fator contribui com esse fator uma única vez.

Em Binet, os erros clássicos são aplicar o teorema à soma, esquecer o expoente do escalar e concluir que $AB = BA$ porque os determinantes coincidem. Também aparece a armadilha de pedir $\det(A^{-1})$ de uma matriz com determinante zero: essa inversa simplesmente não existe.

Por fim, cuidado com Vandermonde incompleta: se as potências pulam um expoente, como $1$, $a$, $a^3$, a fórmula do produto das diferenças não se aplica diretamente. Nesse caso, volte às propriedades e ao cálculo direto, ou fatore com cuidado usando Jacobi.

## 5. Exemplo Resolvido Passo a Passo

Calcule o determinante de $M = \begin{bmatrix} 1 & 3 & 9 \\ 1 & 1 & 1 \\ 1 & 2 & 4 \end{bmatrix}$.

Passo um: reconhecer o disfarce. Cada linha traz $1$, um característico e seu quadrado: a primeira linha tem característico $3$, a segunda tem $1$ e a terceira tem $2$. É a Vandermonde transposta, com característicos na ordem $3$, $1$, $2$.

Passo dois: aplicar o produto das diferenças respeitando essa ordem, posterior menos anterior: $(1-3)(2-3)(2-1) = (-2)(-1)(1) = 2$.

Passo três: conferir o sinal por uma troca de linhas. Trocando a primeira linha com a segunda, os característicos ficam $1$, $3$, $2$ e o determinante troca de sinal; pela fórmula, $(3-1)(2-1)(2-3) = 2 \cdot 1 \cdot (-1) = -2$, que é o oposto de $2$, como devia ser. Logo, $\det M = 2$.

## 6. Síntese e Estratégia de Prova

Diante de uma matriz de potências, o roteiro é: identificar os característicos e sua ordem, extrair fatores comuns de filas quando existirem e só então multiplicar as diferenças. Diante de produto, potência, transposta ou inversa, o roteiro é Binet com atenção ao escalar elevado à ordem. Nos dois temas, o sinal é o ponto frágil: ordem dos característicos, número de trocas de filas e sinal de cada determinante devem ser conferidos antes da multiplicação final.

## Pontos-chave

- A Vandermonde transposta, com potências nas linhas e primeira coluna de uns, tem o mesmo determinante: produto das diferenças na ordem dos característicos.
- Em ordem quatro são seis diferenças; o número de fatores é o número de pares de característicos.
- Fator comum extraído de uma fila multiplica o determinante uma vez por fila; potências deslocadas se resolvem extraindo o característico de cada coluna.
- Binet vale para vários fatores: $\det(ABC) = \det A \cdot \det B \cdot \det C$, e $\det(AB) = \det(BA)$ mesmo se $AB \ne BA$.
- O determinante da inversa é o inverso do determinante: $\det(A^{-1}) = 1/\det A$, e matriz invertível tem determinante diferente de zero.
- Com parâmetro entre os característicos, o determinante fatorado se anula quando o parâmetro repete outro característico.

## Fontes

- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson; HAZZAN, Samuel. Fundamentos de Matemática Elementar: Sequências, Matrizes, Determinantes e Sistemas. São Paulo: Atual.
- BOLDRINI, José Luiz; COSTA, Sueli I. Rodrigues; FIGUEIREDO, Vera Lúcia; WETZLER, Henry G. Álgebra Linear. São Paulo: Harbra.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
