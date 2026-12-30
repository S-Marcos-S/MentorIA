# 13.1 - Teorema de Jacobi e Propriedades (Fundamentos)

## 1. Intuição e Cenário Real

Calcular um determinante pela regra de Sarrus ou por Laplace funciona, mas pode virar uma conta longa e cheia de sinais. Antes de calcular, vale perguntar: a matriz tem alguma estrutura que entrega a resposta de graça? Uma linha proporcional a outra, uma fila de zeros, uma forma triangular? As **propriedades dos determinantes** são exatamente esses atalhos: regras que dizem o que acontece com o determinante quando mexemos nas linhas e colunas da matriz, sem precisar recalcular tudo.

A estrela desta aula é o **Teorema de Jacobi**: somar a uma fila um múltiplo de outra fila paralela não altera o determinante. Geometricamente, o determinante mede área (em ordem dois) ou volume (em ordem três) com sinal, e a operação de Jacobi é um cisalhamento: desliza-se um lado do paralelogramo paralelamente à base, mudando a forma, mas não a área. Na prática, usamos Jacobi para fabricar zeros e deixar a matriz quase triangular, onde o determinante vira um produto simples.

Nesta parte, fixamos o enunciado de Jacobi, as propriedades que anulam, mantêm ou multiplicam o determinante e as pegadinhas clássicas de sinal e de escalar.

![Matriz de ordem três transformada pelo Teorema de Jacobi, subtraindo múltiplos da primeira linha das demais para criar zeros, com determinante igual a menos seis antes e depois, e resumo das propriedades de troca de filas, fila proporcional e matriz triangular](images/jacobi-propriedades.webp)

## 2. Fundamentos Básicos

Chamamos de **fila** qualquer linha ou qualquer coluna de uma matriz quadrada. Duas filas são **paralelas** quando são ambas linhas ou ambas colunas. Quase todas as propriedades são enunciadas para filas, valendo igualmente para linhas e colunas.

O **Teorema de Jacobi** afirma: se substituirmos uma fila de uma matriz quadrada pela soma dela com um múltiplo de outra fila paralela, o determinante não muda. Em símbolos, para linhas, $L_i \leftarrow L_i + kL_j$, com $i \ne j$, mantém o determinante; o mesmo vale para colunas, $C_i \leftarrow C_i + kC_j$. Repare em dois detalhes: a fila que serve de referência, $L_j$, permanece intacta, e a fila alterada entra com coeficiente um, isto é, ela é somada, não multiplicada.

Veja em ordem dois. A matriz $A = \begin{bmatrix} 3 & 1 \\ 5 & 2 \end{bmatrix}$ tem determinante $3 \cdot 2 - 1 \cdot 5 = 1$. Aplicando Jacobi nas colunas, $C_1 \leftarrow C_1 - 3C_2$, obtemos $\begin{bmatrix} 0 & 1 \\ -1 & 2 \end{bmatrix}$, cujo determinante é $0 \cdot 2 - 1 \cdot (-1) = 1$. Criamos um zero e o valor ficou o mesmo. É essa fabricação de zeros que torna o teorema útil: cada zero elimina termos no cálculo seguinte.

Três situações anulam o determinante de imediato. Se uma fila é **nula**, só com zeros, o determinante é zero. Se duas filas paralelas são **iguais ou proporcionais**, o determinante é zero: em $\begin{bmatrix} 2 & 4 \\ 3 & 6 \end{bmatrix}$, a segunda linha é uma vez e meia a primeira, e de fato $2 \cdot 6 - 4 \cdot 3 = 0$. E se uma fila é **combinação linear** de outras filas paralelas, por exemplo $L_3 = 2L_1 - L_2$, o determinante também é zero, pois Jacobi permite subtrair essa combinação e gerar uma fila nula sem mudar o valor.

## 3. Aprofundamento Técnico e Mecanismos

Outras operações alteram o determinante de forma controlada. **Trocar duas filas paralelas de posição** troca o sinal do determinante. Como $\det \begin{bmatrix} 2 & 1 \\ 3 & 4 \end{bmatrix} = 8 - 3 = 5$, trocando as linhas obtemos $\det \begin{bmatrix} 3 & 4 \\ 2 & 1 \end{bmatrix} = 3 - 8 = -5$. Trocar duas vezes devolve o sinal original, o que ajuda a reorganizar a matriz pagando apenas um sinal por troca.

**Multiplicar uma única fila por um número $k$** multiplica o determinante por $k$. Multiplicando a primeira linha da matriz acima por três, $\det \begin{bmatrix} 6 & 3 \\ 3 & 4 \end{bmatrix} = 24 - 9 = 15 = 3 \cdot 5$. Atenção à consequência: multiplicar a **matriz inteira** de ordem $n$ por $k$ multiplica cada uma das $n$ filas, logo $\det(kA) = k^n \det A$. Se $A$ é de ordem três e $\det A = -6$, então $\det(2A) = 2^3 \cdot (-6) = -48$, e não o dobro.

Duas propriedades mantêm o valor. O determinante da **transposta** é igual ao da matriz: $\det(A^t) = \det A$, e é por isso que tudo o que vale para linhas vale para colunas. E numa matriz **triangular**, com zeros abaixo ou acima da diagonal principal, o determinante é o produto dos elementos da diagonal: $\det \begin{bmatrix} 2 & 5 & 9 \\ 0 & 3 & 4 \\ 0 & 0 & -1 \end{bmatrix} = 2 \cdot 3 \cdot (-1) = -6$, sem olhar para os demais elementos.

Por fim, o **Teorema de Binet** trata do produto: para matrizes quadradas de mesma ordem, $\det(AB) = \det A \cdot \det B$. Com $A = \begin{bmatrix} 2 & 1 \\ 3 & 4 \end{bmatrix}$, de determinante cinco, e $B = \begin{bmatrix} 1 & 2 \\ 0 & 3 \end{bmatrix}$, de determinante três, o produto $AB = \begin{bmatrix} 2 & 7 \\ 3 & 18 \end{bmatrix}$ tem determinante $36 - 21 = 15 = 5 \cdot 3$. Note que não existe regra análoga para a soma: em geral, $\det(A + B) \ne \det A + \det B$.

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM, determinantes aparecem pouco de forma direta, mas as propriedades são cobradas em vestibulares e concursos, geralmente sem pedir a conta completa: a questão dá o determinante de uma matriz e pergunta o de outra obtida por trocas, multiplicações de filas ou transposição. O roteiro é identificar cada operação aplicada e acumular seus efeitos: Jacobi e transposta mantêm, cada troca de filas inverte o sinal, cada fila multiplicada por $k$ multiplica o determinante por $k$.

A primeira pegadinha é confundir Jacobi com multiplicar a fila alvo. A operação $L_2 \leftarrow 2L_2 - L_1$ não é Jacobi puro, porque a segunda linha entrou multiplicada por dois; o determinante fica multiplicado por dois. Jacobi exige coeficiente um na fila que está sendo substituída. A segunda é somar uma linha com uma coluna: filas precisam ser paralelas, linha com linha ou coluna com coluna. A terceira é o escalar na matriz inteira: $\det(kA) = k^n \det A$, com o expoente igual à ordem, e não apenas $k \det A$.

Também não confunda os efeitos: trocar filas muda o sinal, mas não anula; filas proporcionais anulam, mas apenas se forem paralelas; e a regra de Sarrus só vale em ordem três, enquanto as propriedades valem em qualquer ordem. Antes de calcular, faça a varredura: há fila nula ou proporcional? Dá para criar zeros com Jacobi e triangularizar? Essa leitura prévia costuma resolver a questão em segundos.

## 5. Exemplo Resolvido Passo a Passo

Calcule o determinante de $A = \begin{bmatrix} 1 & 2 & 3 \\ 2 & 5 & 4 \\ 3 & 4 & 7 \end{bmatrix}$ usando o Teorema de Jacobi.

Passo um: usar a primeira linha, que começa com um, para zerar os demais elementos da primeira coluna. Fazemos $L_2 \leftarrow L_2 - 2L_1$ e $L_3 \leftarrow L_3 - 3L_1$. Como são operações de Jacobi, o determinante não muda:

$$\det A = \det \begin{bmatrix} 1 & 2 & 3 \\ 0 & 1 & -2 \\ 0 & -2 & -2 \end{bmatrix}.$$

Passo dois: continuar zerando, agora abaixo da diagonal na segunda coluna. Fazemos $L_3 \leftarrow L_3 + 2L_2$, novamente Jacobi, e a matriz fica triangular superior:

$$\det A = \det \begin{bmatrix} 1 & 2 & 3 \\ 0 & 1 & -2 \\ 0 & 0 & -6 \end{bmatrix}.$$

Passo três: numa triangular, o determinante é o produto da diagonal principal: $\det A = 1 \cdot 1 \cdot (-6) = -6$. Nenhuma troca de filas foi feita e nenhuma fila foi multiplicada, por isso nenhum fator de correção aparece. Conferindo por Sarrus, $35 + 24 + 24 - 45 - 16 - 28 = -6$, o mesmo valor, com bem mais conta.

## Pontos-chave

- Teorema de Jacobi: somar a uma fila um múltiplo de outra fila paralela, $L_i \leftarrow L_i + kL_j$ com $i \ne j$, não altera o determinante; serve para criar zeros e triangularizar.
- Determinante zero imediato: fila nula, duas filas paralelas iguais ou proporcionais, ou uma fila como combinação linear de outras filas paralelas.
- Trocar duas filas paralelas de posição inverte o sinal do determinante; duas trocas devolvem o sinal original.
- Multiplicar uma fila por $k$ multiplica o determinante por $k$; multiplicar a matriz inteira de ordem $n$ por $k$ dá $\det(kA) = k^n \det A$.
- A transposta mantém o determinante, $\det(A^t) = \det A$, e na matriz triangular o determinante é o produto da diagonal principal.
- Teorema de Binet: $\det(AB) = \det A \cdot \det B$; para a soma não há regra análoga, e $L_2 \leftarrow 2L_2 - L_1$ não é Jacobi puro.

## Fontes

- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson; HAZZAN, Samuel. Fundamentos de Matemática Elementar: Sequências, Matrizes, Determinantes e Sistemas. São Paulo: Atual.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
