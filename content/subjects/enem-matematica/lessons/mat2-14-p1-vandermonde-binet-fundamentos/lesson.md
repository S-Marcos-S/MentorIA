# 14.1 - Vandermonde e Binet (Fundamentos)

## 1. Intuição e Cenário Real

Algumas matrizes têm uma estrutura tão regular que o determinante sai por uma fórmula pronta, sem Sarrus e sem Laplace. É o caso da **matriz de Vandermonde**, também chamada de matriz das potências: cada coluna é formada pelas potências sucessivas de um mesmo número. Reconhecer esse desenho em prova economiza vários minutos e elimina quase todos os erros de sinal da expansão direta.

Ao lado dela, esta aula apresenta o **Teorema de Binet**, que responde a outra pergunta frequente: o que acontece com o determinante quando multiplicamos duas matrizes? A resposta é elegante: o determinante do produto é o produto dos determinantes. Com Binet, calculamos determinantes de produtos, de potências e, mais adiante, o da matriz inversa, sem nunca montar a matriz produto.

Nesta parte, fixamos o reconhecimento da matriz de Vandermonde, a fórmula do produto das diferenças, o enunciado de Binet e os cuidados de sinal que mais derrubam candidatos.

![Diagrama escuro com a matriz de Vandermonde de característicos um, dois e três, o produto das diferenças igual a dois e a fórmula de Binet para o determinante do produto](images/mat2-14-vandermonde-binet.svg)

## 2. Fundamentos Básicos

Uma **matriz de Vandermonde** de ordem $n$ é aquela em que a primeira linha é formada só por uns, a segunda linha traz números chamados **elementos característicos**, a terceira traz os quadrados desses números, a quarta os cubos, e assim por diante, até a potência $n-1$. Em ordem três, com característicos $a$, $b$ e $c$, ela tem a forma

$$V = \begin{bmatrix} 1 & 1 & 1 \\ a & b & c \\ a^2 & b^2 & c^2 \end{bmatrix}.$$

Repare que cada coluna é uma **progressão geométrica** de razão igual ao característico da coluna: a coluna do $b$, por exemplo, é $1, b, b^2$. É esse o teste visual de reconhecimento: primeira linha de uns e, abaixo de cada característico, suas potências crescentes.

O determinante de Vandermonde é o **produto de todas as diferenças entre um característico e os que vêm antes dele**, sempre na ordem posterior menos anterior. Em ordem três:

$$\det V = (b-a)(c-a)(c-b).$$

São três diferenças, uma para cada par de característicos. Em ordem dois, com característicos $a$ e $b$, resta uma única diferença: $\det \begin{bmatrix} 1 & 1 \\ a & b \end{bmatrix} = b-a$, o que confere com o cálculo direto $1 \cdot b - 1 \cdot a$. Se dois característicos forem iguais, um dos fatores se anula e o determinante é zero, o que também se enxerga pelas duas colunas iguais.

Veja o exemplo numérico com característicos $1$, $2$ e $3$: a matriz é $\begin{bmatrix} 1 & 1 & 1 \\ 1 & 2 & 3 \\ 1 & 4 & 9 \end{bmatrix}$ e o determinante vale $(2-1)(3-1)(3-2) = 1 \cdot 2 \cdot 1 = 2$. Conferindo por Sarrus, $18 + 3 + 4 - 2 - 12 - 9 = 2$, o mesmo valor, com bem mais conta.

## 3. Aprofundamento Técnico e Mecanismos

O **Teorema de Binet** afirma que, para matrizes quadradas $A$ e $B$ de mesma ordem, vale $\det(AB) = \det A \cdot \det B$. Não é preciso multiplicar as matrizes: bastam os dois determinantes separados. Se $\det A = 5$ e $\det B = 3$, então $\det(AB) = 15$, e também $\det(BA) = 15$, pois o produto de números comuta, mesmo que $AB$ e $BA$ sejam matrizes diferentes.

Duas consequências imediatas aparecem o tempo todo. A primeira é a **potência**: aplicando Binet repetidas vezes, $\det(A^n) = (\det A)^n$. Se $\det A = -2$, então $\det(A^2) = 4$ e $\det(A^3) = -8$. A segunda envolve a **transposta**: como $\det(A^t) = \det A$, segue que $\det(A^t B) = \det A \cdot \det B$, sem nenhum ajuste de sinal.

Binet também explica quando um produto tem determinante zero: basta um dos fatores ter determinante zero. Se $\det A = 0$, então $\det(AB) = 0$ para qualquer $B$ quadrada da mesma ordem. Geometricamente, $A$ achata o espaço, e nenhuma transformação aplicada depois recupera o volume perdido.

Atenção ao que Binet não diz: não existe fórmula análoga para a soma. Em geral, $\det(A+B) \ne \det A + \det B$. Com $A = B = I_2$, por exemplo, $\det(A+B) = \det(2I_2) = 4$, enquanto $\det A + \det B = 2$. Confundir produto com soma é a pegadinha mais comum do tema.

Um exemplo de leitura rápida: diante de $\begin{bmatrix} 1 & 1 & 1 \\ 0 & 1 & 2 \\ 0 & 1 & 4 \end{bmatrix}$, os característicos são $0$, $1$ e $2$, e o determinante é $(1-0)(2-0)(2-1) = 2$, sem tocar na regra de Sarrus. Repare que o característico zero não anula nada: quem anula é a repetição. Da mesma forma, se uma questão fornece apenas $\det A = 6$ e $\det B = -1$ e pede $\det(A^2B)$, Binet entrega $36 \cdot (-1) = -36$ em uma linha. Treinar esse reconhecimento, olhando primeiro para a estrutura e só depois para os números, é o que separa a resolução rápida da expansão trabalhosa e sujeita a erro de sinal.

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM, determinantes raramente aparecem de forma direta, mas Vandermonde e Binet são clássicos de vestibulares e concursos. A questão típica apresenta uma matriz de potências e espera o reconhecimento imediato, ou fornece $\det A$ e $\det B$ e pede $\det(AB)$, $\det(A^2)$ ou algo semelhante. Quem tenta expandir tudo perde tempo; quem reconhece a estrutura resolve em segundos.

A primeira pegadinha é a **ordem das diferenças** em Vandermonde: cada fator é posterior menos anterior, seguindo a ordem em que os característicos aparecem nas colunas. Trocar a ordem de um único fator inverte o sinal do resultado. A segunda é esquecer uma diferença: em ordem três são três fatores; em ordem quatro, seis. O número de fatores é o número de pares de característicos.

A terceira pegadinha mistura Binet com o escalar: $\det(kA) = k^n \det A$, com o expoente igual à ordem da matriz, e não $k \det A$. E a quarta é aplicar Binet a matrizes de ordens diferentes ou não quadradas: o teorema, nesta forma, exige matrizes quadradas de mesma ordem.

Antes de calcular qualquer determinante, faça a varredura estrutural: a primeira linha é de uns e as colunas são potências? É Vandermonde. O pedido é determinante de produto ou de potência? É Binet. Só depois dessa leitura vale partir para Sarrus ou Laplace.

## 5. Exemplo Resolvido Passo a Passo

Calcule o determinante de $V = \begin{bmatrix} 1 & 1 & 1 \\ 2 & 3 & 5 \\ 4 & 9 & 25 \end{bmatrix}$ e, sabendo que $\det A = -3$ para uma matriz $A$ de ordem três, calcule $\det(VA)$.

Passo um: reconhecer a estrutura. A primeira linha é de uns, a segunda traz $2$, $3$ e $5$ e a terceira traz os quadrados $4$, $9$ e $25$. É uma matriz de Vandermonde com característicos $2$, $3$ e $5$, nessa ordem.

Passo dois: aplicar o produto das diferenças, posterior menos anterior: $\det V = (3-2)(5-2)(5-3) = 1 \cdot 3 \cdot 2 = 6$.

Passo três: usar Binet no produto $VA$, com matrizes quadradas de ordem três: $\det(VA) = \det V \cdot \det A = 6 \cdot (-3) = -18$. Nenhuma multiplicação de matrizes foi necessária, e o sinal negativo veio apenas do determinante de $A$.

## 6. Síntese e Estratégia de Prova

Guarde o par de reconhecimentos: potências em coluna com primeira linha de uns pedem Vandermonde, e determinante de produto ou de potência pede Binet. Nos dois casos, a conta é curta e o risco está no sinal: confira a ordem das diferenças e o sinal de cada determinante antes de multiplicar. Se um característico se repete, responda zero sem calcular; se um fator do produto tem determinante zero, o produto inteiro tem determinante zero.

## Pontos-chave

- Matriz de Vandermonde: primeira linha de uns, segunda linha com os característicos e, abaixo, suas potências crescentes; cada coluna é uma progressão geométrica.
- O determinante de Vandermonde é o produto de todas as diferenças posterior menos anterior entre os característicos: em ordem três, $(b-a)(c-a)(c-b)$.
- Característicos repetidos anulam o determinante de Vandermonde, pois duas colunas ficam iguais.
- Teorema de Binet: para matrizes quadradas de mesma ordem, $\det(AB) = \det A \cdot \det B$, sem montar o produto.
- Consequências de Binet: $\det(A^n) = (\det A)^n$ e, se um fator tem determinante zero, o produto também tem.
- Não há regra análoga para a soma: em geral, $\det(A+B) \ne \det A + \det B$, e $\det(kA) = k^n \det A$.

## Fontes

- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson; HAZZAN, Samuel. Fundamentos de Matemática Elementar: Sequências, Matrizes, Determinantes e Sistemas. São Paulo: Atual.
- BOLDRINI, José Luiz; COSTA, Sueli I. Rodrigues; FIGUEIREDO, Vera Lúcia; WETZLER, Henry G. Álgebra Linear. São Paulo: Harbra.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
