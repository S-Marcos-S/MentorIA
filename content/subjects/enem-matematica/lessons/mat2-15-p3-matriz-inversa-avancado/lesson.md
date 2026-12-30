# 15.3 - Matriz Inversa (Avançado)

## 1. Intuição e Cenário Real

Calcular a inversa por cofatores em ordem quatro exige dezesseis determinantes de ordem três, um trabalho pesado e sujeito a erro. O método de **Gauss-Jordan** resolve o problema com operações elementares sobre linhas: escreve-se a identidade ao lado da matriz e transforma-se o bloco da esquerda na identidade; o bloco da direita vira a inversa. É o mesmo escalonamento usado em sistemas, aplicado a vários termos independentes de uma só vez.

Nesta parte avançada, dominamos o Gauss-Jordan, a discussão de invertibilidade com parâmetro, potências negativas e aplicações como a resolução de vários sistemas com a mesma matriz e a ideia de codificação por matrizes. É o repertório de quem quer tratar a inversa como ferramenta, e não apenas como fórmula.

![Diagrama escuro com o método de Gauss-Jordan transformando a matriz ampliada com a identidade até obter a inversa, e discussão de parâmetro](images/mat2-15-matriz-inversa.svg)

## 2. Fundamentos Básicos

O método de Gauss-Jordan parte da **matriz ampliada** $[A \mid I]$, com a identidade colada à direita de $A$. Aplicando operações elementares sobre as linhas, trocar linhas, multiplicar uma linha por número diferente de zero e somar a uma linha um múltiplo de outra, transformamos o bloco esquerdo na identidade. Ao final, obtemos $[I \mid A^{-1}]$: o bloco direito é a inversa procurada.

A razão do método é que cada operação elementar corresponde a multiplicar, à esquerda, por uma matriz elementar invertível. Aplicar a sequência inteira a $A$ produz a identidade, e aplicar a mesma sequência à identidade produz exatamente a matriz que, multiplicada por $A$, dá a identidade, ou seja, a inversa. É por isso que as operações precisam ser feitas na linha inteira, incluindo o bloco da direita.

Se durante o processo aparecer uma linha de zeros no bloco esquerdo, a matriz é singular e não tem inversa: o método também serve como teste de invertibilidade. Na prática, escalonamos primeiro zerando abaixo da diagonal e depois acima dela, até a forma reduzida, ou zeramos coluna a coluna com o pivô igual a um.

Veja em ordem dois com $A = \begin{bmatrix} 2 & 1 \\ 1 & 1 \end{bmatrix}$. Partimos de $[A \mid I] = \begin{bmatrix} 2 & 1 & \mid & 1 & 0 \\ 1 & 1 & \mid & 0 & 1 \end{bmatrix}$. Trocando as linhas, $\begin{bmatrix} 1 & 1 & \mid & 0 & 1 \\ 2 & 1 & \mid & 1 & 0 \end{bmatrix}$; fazendo $L_2 \leftarrow L_2 - 2L_1$, obtemos $\begin{bmatrix} 1 & 1 & \mid & 0 & 1 \\ 0 & -1 & \mid & 1 & -2 \end{bmatrix}$; multiplicando a segunda linha por $-1$ e fazendo $L_1 \leftarrow L_1 - L_2$, chegamos a $\begin{bmatrix} 1 & 0 & \mid & 1 & -1 \\ 0 & 1 & \mid & -1 & 2 \end{bmatrix}$. O bloco direito é $\begin{bmatrix} 1 & -1 \\ -1 & 2 \end{bmatrix}$, a inversa já conhecida.

## 3. Aprofundamento Técnico e Mecanismos

Com **parâmetro**, a discussão é sempre pelo determinante. A matriz $\begin{bmatrix} m & 1 \\ 1 & m \end{bmatrix}$ tem determinante $m^2 - 1$ e é invertível exatamente quando $m \ne 1$ e $m \ne -1$; nesses valores proibidos, as linhas ficam proporcionais. Quando a inversa é pedida em função do parâmetro, a fórmula de ordem dois entrega $\frac{1}{m^2-1} \begin{bmatrix} m & -1 \\ -1 & m \end{bmatrix}$, válida fora dos valores proibidos.

As **potências negativas** estendem a notação: $A^{-2} = (A^{-1})^2 = (A^2)^{-1}$, e em geral $A^{-n} = (A^{-1})^n$ para $A$ invertível. Com Binet, $\det(A^{-n}) = (\det A)^{-n}$. Também valem as regras de expoente usuais, $A^{r}A^{s} = A^{r+s}$, porque todas as potências de uma mesma matriz comutam entre si.

Uma vantagem prática da inversa é resolver **vários sistemas com a mesma matriz** de coeficientes e termos independentes diferentes: calculada $A^{-1}$ uma única vez, cada sistema vira uma multiplicação $X = A^{-1}B$. É a situação de quem ajusta o mesmo modelo a vários cenários, mudando apenas os dados de entrada.

Na **codificação por matrizes**, uma mensagem convertida em números é multiplicada por uma matriz chave invertível, gerando o texto cifrado; quem conhece a inversa decodifica multiplicando por $A^{-1}$. A segurança desse esquema simples é fraca, mas ele ilustra bem a ideia de transformação e sua desfazimento, a mesma usada, em versões muito mais sofisticadas, em computação gráfica para desfazer rotações e escalas.

Por fim, matrizes com estrutura especial têm inversas rápidas: a inversa de uma matriz de permutação é a sua transposta; a de uma matriz ortogonal, definida por $A^tA = I$, também é a transposta. Reconhecer a estrutura dispensa o cálculo geral e aparece em questões que testam leitura, não conta.

## 4. Como o ENEM Cobra e Pegadinhas

Em nível avançado, as questões combinam método e discussão: calcular a inversa por escalonamento, determinar o parâmetro que torna a matriz singular ou resolver equações com potências negativas. O erro mais comum no Gauss-Jordan é aplicar a operação só no bloco esquerdo, esquecendo de atualizar o bloco da identidade, o que destrói a correspondência do método.

Outra pegadinha é concluir que a matriz é invertível porque o escalonamento começou bem: a linha de zeros pode aparecer só no fim. O teste completo é chegar à identidade no bloco esquerdo; qualquer linha nula nesse bloco encerra o processo com a conclusão de singularidade.

Com parâmetro, cuidado para responder o que foi pedido: valores que tornam a matriz invertível são o complementar dos que anulam o determinante, e confundir os dois conjuntos é o erro clássico. Também não se deve simplificar frações com o parâmetro sem registrar os valores proibidos, pois a inversa só existe fora deles.

Em potências, a armadilha é tratar $A^{-1}$ como $1/A$ elemento a elemento ou supor que $(A+B)^{-1} = A^{-1} + B^{-1}$, igualdade falsa em geral. A inversa respeita o produto, com ordem invertida, mas não se distribui sobre a soma.

## 5. Exemplo Resolvido Passo a Passo

Determine, por Gauss-Jordan, a inversa de $A = \begin{bmatrix} 1 & 2 & 0 \\ 0 & 1 & 3 \\ 0 & 0 & 1 \end{bmatrix}$ e diga para quais valores de $m$ a matriz $\begin{bmatrix} m & 2 \\ 2 & m \end{bmatrix}$ é invertível.

Passo um: montar a ampliada $[A \mid I]$ e zerar acima da diagonal. Fazendo $L_2 \leftarrow L_2 - 3L_3$, a segunda linha vira $[0 \ \ 1 \ \ 0 \mid -0 \ \ 1 \ \ -3]$ no bloco direito correspondente; em seguida, $L_1 \leftarrow L_1 - 2L_2$ zera o elemento acima do pivô da segunda coluna.

Passo dois: ler o bloco direito. O resultado é $[I \mid A^{-1}]$ com $A^{-1} = \begin{bmatrix} 1 & -2 & 6 \\ 0 & 1 & -3 \\ 0 & 0 & 1 \end{bmatrix}$, triangular superior como a original, com diagonal de uns. A verificação da primeira linha do produto, $1$, $-2+2=0$ e $6-6=0$, confirma o cálculo.

Passo três: discutir o parâmetro pelo determinante: $m^2 - 4 \ne 0$, ou seja, $m \ne 2$ e $m \ne -2$. Para $m = 2$ ou $m = -2$, as linhas ficam proporcionais, a matriz é singular e não tem inversa.

## 6. Síntese e Estratégia de Prova

O nível avançado pede escolher o método pela estrutura: ordem dois pede a fórmula, ordem maior pede Gauss-Jordan, matriz triangular ou diagonal pede leitura direta e parâmetro pede discussão pelo determinante antes de qualquer conta. Em todos os casos, a verificação pelo produto e o registro dos valores proibidos fecham a questão com segurança.

## Pontos-chave

- Gauss-Jordan: transformar $[A \mid I]$ em $[I \mid A^{-1}]$ com operações elementares nas linhas inteiras, incluindo o bloco da direita.
- Linha de zeros no bloco esquerdo durante o processo indica matriz singular, sem inversa.
- Com parâmetro, a invertibilidade é decidida por $\det A \ne 0$; os valores proibidos são as raízes do determinante.
- Potências negativas: $A^{-n} = (A^{-1})^n$ e $\det(A^{-n}) = (\det A)^{-n}$ para $A$ invertível.
- Calculada a inversa uma vez, vários sistemas com a mesma matriz se resolvem por multiplicação $X = A^{-1}B$.
- A inversa não se distribui sobre a soma: $(A+B)^{-1} \ne A^{-1} + B^{-1}$ em geral.

## Fontes

- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson; HAZZAN, Samuel. Fundamentos de Matemática Elementar: Sequências, Matrizes, Determinantes e Sistemas. São Paulo: Atual.
- BOLDRINI, José Luiz; COSTA, Sueli I. Rodrigues; FIGUEIREDO, Vera Lúcia; WETZLER, Henry G. Álgebra Linear. São Paulo: Harbra.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
