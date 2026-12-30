# 15.1 - Matriz Inversa (Fundamentos)

## 1. Intuição e Cenário Real

Multiplicar um número por dois e depois por meio devolve o número original: o meio é o inverso do dois. Com matrizes, a pergunta análoga é: dada uma matriz quadrada $A$, existe outra matriz que desfaz o efeito dela, recuperando qualquer entrada? Quando existe, essa matriz é a **matriz inversa** de $A$, denotada por $A^{-1}$, e ela é a ferramenta que permite resolver equações matriciais e sistemas lineares do mesmo modo que dividimos os dois lados de uma equação comum.

Nem toda matriz tem inversa, e entender quando ela existe é metade do tema. A outra metade é calculá-la, começando pela fórmula fechada em ordem dois, que é rápida e muito cobrada. Nesta parte, fixamos a definição, a condição de existência ligada ao determinante, a fórmula de ordem dois e a verificação do resultado, que é o hábito que evita entregar uma inversa errada.

![Diagrama escuro com a definição da matriz inversa, a condição do determinante diferente de zero e a fórmula de ordem dois com troca da diagonal principal e sinais da secundária](images/mat2-15-matriz-inversa.svg)

## 2. Fundamentos Básicos

A **matriz identidade** $I_n$, de ordem $n$, tem uns na diagonal principal e zeros nas demais posições, e funciona como o número um da multiplicação de matrizes: $AI = IA = A$ para qualquer matriz quadrada $A$ da mesma ordem. Uma matriz quadrada $A$ é **invertível** quando existe uma matriz $B$, da mesma ordem, tal que $AB = BA = I$. Nesse caso, $B$ é chamada de inversa de $A$ e escrevemos $B = A^{-1}$.

Repare que a definição exige os dois produtos iguais à identidade, e que o expoente $-1$ é apenas notação: $A^{-1}$ não é a matriz oposta $-A$, que desfaz a soma, nem a matriz dos recíprocos dos elementos. A inversa desfaz o produto, e só faz sentido falar dela quando ela existe. Quando existe, ela é **única**: se $B$ e $C$ fossem inversas de $A$, teríamos $B = BI = B(AC) = (BA)C = IC = C$.

A condição de existência é o **determinante**: uma matriz quadrada é invertível se, e somente se, $\det A \ne 0$. Matriz quadrada com determinante zero é chamada de **singular** e não tem inversa. Geometricamente, determinante zero significa que a transformação achata o espaço, perdendo informação, e nenhuma operação posterior recupera o que foi perdido. Antes de tentar calcular uma inversa, o primeiro passo é sempre conferir o determinante.

Em ordem um, a inversa de $[a]$, com $a \ne 0$, é $[1/a]$, exatamente o inverso do número. Em ordem dois, há fórmula fechada: se $A = \begin{bmatrix} a & b \\ c & d \end{bmatrix}$ e $\det A = ad - bc \ne 0$, então

$$A^{-1} = \frac{1}{ad-bc} \begin{bmatrix} d & -b \\ -c & a \end{bmatrix}.$$

Em palavras: trocam-se de lugar os elementos da diagonal principal, trocam-se os sinais dos elementos da diagonal secundária e divide-se tudo pelo determinante. É uma receita de três movimentos, e a ordem deles importa.

## 3. Aprofundamento Técnico e Mecanismos

Veja a fórmula em ação com $A = \begin{bmatrix} 2 & 1 \\ 1 & 1 \end{bmatrix}$. O determinante é $2 \cdot 1 - 1 \cdot 1 = 1$, diferente de zero, logo a inversa existe. Trocando a diagonal principal e os sinais da secundária, obtemos $\begin{bmatrix} 1 & -1 \\ -1 & 2 \end{bmatrix}$, e dividindo pelo determinante, que vale um, nada muda: $A^{-1} = \begin{bmatrix} 1 & -1 \\ -1 & 2 \end{bmatrix}$.

A **verificação** fecha o cálculo: $AA^{-1} = \begin{bmatrix} 2 & 1 \\ 1 & 1 \end{bmatrix} \begin{bmatrix} 1 & -1 \\ -1 & 2 \end{bmatrix} = \begin{bmatrix} 1 & 0 \\ 0 & 1 \end{bmatrix} = I$. Conferir pelo menos um produto é rápido e detecta os erros mais comuns, como trocar a diagonal errada ou esquecer um sinal. Em prova, essa conferência de segundos vale mais do que refazer a conta inteira.

Quando o determinante não é um, a divisão aparece de verdade. Para $A = \begin{bmatrix} 4 & 7 \\ 2 & 6 \end{bmatrix}$, o determinante é $24 - 14 = 10$ e a inversa é $\frac{1}{10} \begin{bmatrix} 6 & -7 \\ -2 & 4 \end{bmatrix} = \begin{bmatrix} 0{,}6 & -0{,}7 \\ -0{,}2 & 0{,}4 \end{bmatrix}$. Elementos fracionários ou decimais na inversa são normais e não indicam erro.

Matrizes diagonais têm inversa imediata: a inversa de $\begin{bmatrix} 4 & 0 \\ 0 & 2 \end{bmatrix}$ é $\begin{bmatrix} 1/4 & 0 \\ 0 & 1/2 \end{bmatrix}$, trocando cada elemento da diagonal pelo seu inverso, desde que nenhum seja zero. A identidade é a própria inversa, $I^{-1} = I$, e a inversa da inversa devolve a matriz original, $(A^{-1})^{-1} = A$.

Um exemplo de matriz sem inversa: $\begin{bmatrix} 2 & 4 \\ 3 & 6 \end{bmatrix}$ tem linhas proporcionais e determinante $12 - 12 = 0$. Ela é singular, e qualquer tentativa de aplicar a fórmula esbarra na divisão por zero, que é exatamente o sinal de que a inversa não existe.

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM, matriz inversa aparece pouco de forma direta, mas é presença constante em vestibulares e concursos, geralmente pedindo a inversa de uma matriz de ordem dois, o valor de um elemento dela ou a condição para que ela exista. O roteiro seguro é: calcular o determinante, confirmar que é diferente de zero, aplicar os três movimentos da fórmula e verificar um produto.

A primeira pegadinha é trocar a diagonal errada: quem troca de lugar é a diagonal principal, e quem troca de sinal é a secundária. Inverter os papéis produz uma matriz plausível, porém errada, e só a verificação denuncia. A segunda é esquecer de dividir pelo determinante, entregando a matriz dos cofatores transposta como se fosse a inversa.

A terceira é confundir inversa com oposta ou com recíprocos elemento a elemento. A inversa de $\begin{bmatrix} 2 & 1 \\ 1 & 1 \end{bmatrix}$ não é $\begin{bmatrix} 1/2 & 1 \\ 1 & 1 \end{bmatrix}$; basta multiplicar para ver que o produto não é a identidade. A quarta é tentar inverter matriz não quadrada: inversa, neste sentido, é conceito de matriz quadrada.

Também aparece a pergunta com parâmetro: para quais valores de $m$ a matriz é invertível? A resposta vem da inequação $\det A \ne 0$, resolvida antes de qualquer cálculo de inversa. Quem começa pela fórmula sem olhar o determinante costuma travar na divisão por zero sem entender o motivo.

## 5. Exemplo Resolvido Passo a Passo

Determine a inversa de $A = \begin{bmatrix} 3 & 5 \\ 1 & 2 \end{bmatrix}$ e confira o resultado.

Passo um: calcular o determinante. $\det A = 3 \cdot 2 - 5 \cdot 1 = 6 - 5 = 1$, diferente de zero, logo a inversa existe.

Passo dois: aplicar os três movimentos. Trocando a diagonal principal, $3$ e $2$ mudam de lugar; trocando os sinais da secundária, $5$ vira $-5$ e $1$ vira $-1$. Obtemos $\begin{bmatrix} 2 & -5 \\ -1 & 3 \end{bmatrix}$ e, dividindo pelo determinante, que vale um, a inversa é $A^{-1} = \begin{bmatrix} 2 & -5 \\ -1 & 3 \end{bmatrix}$.

Passo três: verificar. $AA^{-1} = \begin{bmatrix} 3 & 5 \\ 1 & 2 \end{bmatrix} \begin{bmatrix} 2 & -5 \\ -1 & 3 \end{bmatrix} = \begin{bmatrix} 6-5 & -15+15 \\ 2-2 & -5+6 \end{bmatrix} = \begin{bmatrix} 1 & 0 \\ 0 & 1 \end{bmatrix}$. O produto é a identidade, e a inversa está confirmada.

## 6. Síntese e Estratégia de Prova

Guarde a sequência: determinante primeiro, fórmula depois, verificação no fim. A definição $AA^{-1} = A^{-1}A = I$ é o critério de correção de qualquer candidata a inversa, e a condição $\det A \ne 0$ decide a existência antes da conta. Em ordem dois, os três movimentos, trocar a diagonal principal, trocar os sinais da secundária e dividir pelo determinante, resolvem todos os casos, e a conferência de um produto protege contra os erros de sinal mais frequentes.

## Pontos-chave

- A inversa $A^{-1}$ satisfaz $AA^{-1} = A^{-1}A = I$ e, quando existe, é única; ela desfaz o produto, não a soma.
- Uma matriz quadrada é invertível se, e somente se, $\det A \ne 0$; com determinante zero, ela é singular e não tem inversa.
- Em ordem dois, $A^{-1} = \frac{1}{ad-bc} \begin{bmatrix} d & -b \\ -c & a \end{bmatrix}$: troca a diagonal principal, troca os sinais da secundária e divide pelo determinante.
- Verificar multiplicando $A$ pela candidata a inversa e obtendo a identidade é a conferência que detecta erros de sinal e de diagonal.
- Matriz diagonal se inverte trocando cada elemento da diagonal pelo seu inverso; $I^{-1} = I$ e $(A^{-1})^{-1} = A$.
- Inversa não é oposta nem recíproco elemento a elemento, e só matriz quadrada pode ter inversa.

## Fontes

- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson; HAZZAN, Samuel. Fundamentos de Matemática Elementar: Sequências, Matrizes, Determinantes e Sistemas. São Paulo: Atual.
- BOLDRINI, José Luiz; COSTA, Sueli I. Rodrigues; FIGUEIREDO, Vera Lúcia; WETZLER, Henry G. Álgebra Linear. São Paulo: Harbra.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
