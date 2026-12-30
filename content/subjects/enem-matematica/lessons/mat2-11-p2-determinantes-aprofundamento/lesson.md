# 11.2 - Determinantes: Definição e Cálculo (Aprofundamento)

## 1. Intuição e Cenário Real

Dois vetores no plano, $u = (3, 1)$ e $v = (1, 4)$, formam um paralelogramo. Quanto vale a área dele? A resposta sai de um único número: $3 \cdot 4 - 1 \cdot 1 = 11$. Esse número é o **determinante** da matriz cujas linhas são os dois vetores. Se os vetores fossem proporcionais, o paralelogramo desabaria numa reta, a área seria zero e o determinante também. É essa a intuição central: o determinante mede quanto uma matriz quadrada "expande" ou "achata" o espaço, e o valor zero sinaliza achatamento total.

Nesta parte, o foco é calcular com estratégia. Além das fórmulas das ordens um, dois e três, você vai usar as propriedades para encurtar contas: reconhecer filas nulas, iguais ou proporcionais, explorar matrizes triangulares, expandir por cofatores escolhendo a fila com mais zeros e controlar o efeito de multiplicar a matriz por um número. Quem domina essas leituras resolve em segundos questões que, pela conta bruta, levariam minutos.

## 2. Fundamentos Básicos

O determinante é um número real associado a cada **matriz quadrada**, indicado por $\det A$ ou pelas barras verticais no lugar dos parênteses. Matriz retangular não tem determinante: sem o mesmo número de linhas e colunas, a definição não se aplica.

Na ordem um, o determinante é o próprio elemento: $\det \begin{pmatrix} -7 \end{pmatrix} = -7$. Na ordem dois, multiplica-se a diagonal principal e subtrai-se o produto da secundária: $\det \begin{pmatrix} a & b \\ c & d \end{pmatrix} = ad - bc$. Por exemplo, $\det \begin{pmatrix} 3 & 2 \\ 1 & 4 \end{pmatrix} = 3 \cdot 4 - 2 \cdot 1 = 10$. Repare que o sinal da fórmula já está embutido: é sempre principal **menos** secundária, mesmo quando os elementos são negativos.

Na ordem três, usa-se a **regra de Sarrus**: repetem-se as duas primeiras colunas à direita da matriz, somam-se os produtos das três diagonais descendentes e subtraem-se os produtos das três diagonais ascendentes. Para $A = \begin{pmatrix} 1 & 2 & 3 \\ 0 & 1 & 4 \\ 5 & 6 & 0 \end{pmatrix}$, as descendentes dão $1 \cdot 1 \cdot 0 + 2 \cdot 4 \cdot 5 + 3 \cdot 0 \cdot 6 = 40$ e as ascendentes dão $3 \cdot 1 \cdot 5 + 1 \cdot 4 \cdot 6 + 2 \cdot 0 \cdot 0 = 39$, logo $\det A = 40 - 39 = 1$. Atenção: Sarrus só vale para a ordem três. Aplicar o dispositivo a uma matriz de ordem quatro é um erro clássico, porque faltariam produtos na soma.

![Esquema da regra de Sarrus: matriz três por três com as duas primeiras colunas repetidas, diagonais descendentes em verde somadas e diagonais ascendentes em laranja subtraídas](images/regra-de-sarrus.webp)

## 3. Aprofundamento Técnico e Mecanismos

Para ordens maiores, e também como alternativa na ordem três, entra o **teorema de Laplace**: escolhe-se uma linha ou coluna e soma-se, para cada elemento dela, o produto do elemento pelo seu **cofator**. O cofator de $a_{ij}$ é $C_{ij} = (-1)^{i+j} \det M_{ij}$, em que $M_{ij}$ é a matriz obtida apagando a linha $i$ e a coluna $j$. O sinal $(-1)^{i+j}$ forma um tabuleiro de xadrez que começa positivo na posição $(1, 1)$. A estratégia é escolher a fila com mais zeros, pois cada zero anula um termo inteiro da expansão. Em $\begin{pmatrix} 2 & 0 & 1 \\ 1 & 3 & 2 \\ 0 & 1 & 1 \end{pmatrix}$, expandir pela primeira linha deixa só dois termos: $2 \cdot (3 \cdot 1 - 2 \cdot 1) + 1 \cdot (1 \cdot 1 - 3 \cdot 0) = 2 + 1 = 3$.

Antes de qualquer conta, leia a estrutura. Se uma linha ou coluna é toda nula, o determinante é zero. Se duas filas paralelas são iguais ou proporcionais, o determinante também é zero, pois uma é múltipla da outra. Se a matriz é **triangular** ou **diagonal**, o determinante é simplesmente o produto dos elementos da diagonal principal: $\det \begin{pmatrix} 2 & 5 & 9 \\ 0 & -1 & 4 \\ 0 & 0 & 3 \end{pmatrix} = 2 \cdot (-1) \cdot 3 = -6$, sem importar os valores acima da diagonal. Em particular, $\det I_n = 1$.

As propriedades de manipulação controlam o que acontece quando a matriz muda. Trocar duas filas paralelas de lugar troca o sinal do determinante. Multiplicar **uma** fila por $k$ multiplica o determinante por $k$; como multiplicar a matriz inteira por $k$ atinge todas as $n$ filas, vale $\det(kA) = k^n \det A$, com o expoente igual à ordem. Somar a uma fila um múltiplo de outra fila paralela não altera o determinante, e é isso que permite criar zeros estrategicamente antes de expandir por Laplace. A transposta tem o mesmo determinante, $\det A^t = \det A$. E o **teorema de Binet** afirma que $\det(AB) = \det A \cdot \det B$ para matrizes quadradas de mesma ordem; como consequência, $\det(BA)$ tem o mesmo valor, mesmo que $BA$ seja uma matriz diferente de $AB$.

O valor zero tem significado próprio: $\det A = 0$ indica matriz **singular**, sem inversa, e o sistema linear associado não tem solução única. É por isso que questões pedem o valor de $x$ que anula um determinante: monta-se a equação e resolve-se. Em $\det \begin{pmatrix} x & 2 \\ 3 & 4 \end{pmatrix} = 10$, tem-se $4x - 6 = 10$, logo $x = 4$. Na geometria, o módulo do determinante de ordem dois é a área do paralelogramo formado pelos vetores das linhas, e a área do triângulo correspondente é metade disso, $\frac{|\det A|}{2}$.

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM, determinantes costumam aparecer embutidos em contexto: área de um terreno triangular a partir de coordenadas, condição para três pontos serem colineares, ou a leitura de uma tabela quadrada em que se pede o valor de uma incógnita. A conta em si é curta; o que a questão testa é montar a matriz certa e não tropeçar nos sinais.

As armadilhas mais comuns são estas. Tentar calcular determinante de matriz retangular. Usar Sarrus na ordem quatro. Esquecer que as diagonais ascendentes entram subtraindo, somando os seis produtos. Aplicar $\det(kA) = k \det A$, esquecendo o expoente da ordem: numa matriz de ordem três, multiplicar tudo por dois multiplica o determinante por oito. Confundir multiplicar uma fila com multiplicar a matriz inteira. Achar que $\det(A + B) = \det A + \det B$, o que é falso em geral: a multiplicatividade de Binet vale para o produto, não para a soma. E perder o sinal do cofator ao expandir por Laplace, ignorando o tabuleiro $(-1)^{i+j}$. Antes de marcar, confira três coisas: a matriz é quadrada, o método combina com a ordem e os sinais das diagonais ou dos cofatores foram respeitados.

## 5. Exemplo Resolvido Passo a Passo

Calcule $\det A$ para $A = \begin{pmatrix} 2 & 1 & 0 \\ 3 & 0 & 1 \\ 1 & 2 & 2 \end{pmatrix}$ e, sabendo o resultado, determine $\det(3A)$ e o determinante da matriz obtida trocando a primeira e a terceira linhas de $A$.

Passo um, escolher o método. A matriz é de ordem três e tem um zero na posição $(1, 3)$ e outro na $(2, 2)$; Sarrus é direto e dispensa cofatores. Repetindo as duas primeiras colunas, as diagonais descendentes dão $2 \cdot 0 \cdot 2 + 1 \cdot 1 \cdot 1 + 0 \cdot 3 \cdot 2 = 0 + 1 + 0 = 1$. As ascendentes dão $0 \cdot 0 \cdot 1 + 2 \cdot 1 \cdot 2 + 1 \cdot 3 \cdot 2 = 0 + 4 + 6 = 10$. Logo, $\det A = 1 - 10 = -9$.

Passo dois, aplicar as propriedades sem refazer a conta. Como a ordem é três, $\det(3A) = 3^3 \det A = 27 \cdot (-9) = -243$. Trocar duas linhas de lugar apenas inverte o sinal, portanto a matriz com a primeira e a terceira linhas trocadas tem determinante $9$.

Passo três, conferir por outro caminho. Expandindo $A$ pela primeira linha com Laplace: $2 \cdot (0 \cdot 2 - 1 \cdot 2) - 1 \cdot (3 \cdot 2 - 1 \cdot 1) + 0 = 2 \cdot (-2) - 5 = -9$, o mesmo valor. O roteiro geral é esse: ler a estrutura, escolher o método pela ordem e pelos zeros, calcular uma única vez e deixar as propriedades responderem pelas variações.

## Pontos-chave

- Determinante só existe para matriz quadrada e resulta num número real.
- Ordem um: o próprio elemento. Ordem dois: $\det \begin{pmatrix} a & b \\ c & d \end{pmatrix} = ad - bc$.
- Ordem três: regra de Sarrus, descendentes somando e ascendentes subtraindo; não vale para ordem quatro.
- Laplace: expandir pela fila com mais zeros, com cofator $C_{ij} = (-1)^{i+j} \det M_{ij}$.
- Fila nula, filas iguais ou proporcionais: determinante zero.
- Matriz triangular ou diagonal: determinante é o produto da diagonal principal; $\det I_n = 1$.
- Trocar duas filas inverte o sinal; somar múltiplo de outra fila não altera o valor.
- Multiplicar uma fila por $k$ multiplica o determinante por $k$; $\det(kA) = k^n \det A$.
- $\det A^t = \det A$ e, por Binet, $\det(AB) = \det A \cdot \det B$; para a soma, isso não vale.
- $\det A = 0$ significa matriz singular, sem inversa; $|\det A|$ é a área do paralelogramo dos vetores.

## Fontes

- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson; HAZZAN, Samuel. Fundamentos de Matemática Elementar: Sequências, Matrizes, Determinantes e Sistemas. São Paulo: Atual.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
