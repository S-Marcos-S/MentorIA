# 12.3 - Determinante: Teorema de Laplace (Avançado)

## 1. Intuição e Cenário Real

Um sistema com quatro incógnitas pode ser representado por uma matriz quadrada de ordem quatro. Antes de resolvê-lo, importa saber se as equações trazem informação independente ou se alguma é combinação das outras. O **determinante** resume essa informação em um único número: se ele é diferente de zero, a matriz é invertível e o sistema associado tem solução única; se é zero, há dependência entre linhas ou colunas e a solução única desaparece.

A regra de Sarrus resolve apenas a ordem três. Para ordens maiores, o **teorema de Laplace** quebra o problema em determinantes menores: escolhe-se uma linha ou coluna, multiplica-se cada elemento pelo seu **cofator** e somam-se os produtos. No nível avançado, o ganho não está em repetir a fórmula, e sim em escolher a fila certa, criar zeros antes de expandir e usar propriedades para evitar contas longas e erros de sinal.

## 2. Fundamentos Básicos

O determinante só é definido para matriz **quadrada**. Na ordem um, $\det(a_{11})=a_{11}$, com o sinal preservado: não se toma módulo. Na ordem dois, multiplica-se a diagonal principal e subtrai-se o produto da secundária. Na ordem três, Sarrus ou Laplace chegam ao mesmo valor.

Dado o elemento $a_{ij}$, seu **menor complementar** $M_{ij}$ é o determinante da matriz que sobra ao eliminar a linha $i$ e a coluna $j$. O **cofator** é esse menor com o sinal da posição:

$$C_{ij}=(-1)^{i+j}M_{ij}$$

Se $i+j$ é par, o sinal é positivo; se é ímpar, negativo. O padrão forma um tabuleiro que começa com $+$ no canto superior esquerdo e alterna a cada passo. Menor e cofator não são sinônimos: eles coincidem nas posições pares e são opostos nas ímpares.

O teorema de Laplace afirma que, fixada uma linha $i$ qualquer,

$$\det A=\sum_{j=1}^{n} a_{ij}C_{ij}$$

e, fixada uma coluna $j$ qualquer,

$$\det A=\sum_{i=1}^{n} a_{ij}C_{ij}$$

Qualquer fila completa serve, e o resultado é o mesmo. Essa liberdade é a ferramenta: a fila escolhida deve ser a que gera menos trabalho, normalmente a com mais zeros.

## 3. Aprofundamento Técnico e Mecanismos

O primeiro mecanismo é **escolher a fila pelos zeros**. Cada elemento nulo anula seu termo, pois zero vezes qualquer cofator é zero, e o cofator correspondente nem precisa ser calculado. Numa matriz de ordem quatro, uma coluna com dois zeros reduz a expansão a dois determinantes de ordem três; com três zeros, a um único termo. Antes de calcular, conte os zeros de todas as linhas e colunas e só então decida. Expandir pela primeira linha por hábito é desperdiçar a liberdade que o teorema oferece.

![Matriz de ordem quatro com a segunda coluna destacada, o tabuleiro de sinais dos cofatores e o menor complementar obtido ao eliminar uma linha e uma coluna](images/determinante-laplace-cofatores.webp)

O segundo mecanismo é **criar zeros com operações que não alteram o determinante**. Somar a uma linha um múltiplo de outra linha, o chamado teorema de Jacobi, preserva o determinante; o mesmo vale para colunas. Assim, diante de uma fila sem zeros, pode-se zerar elementos usando uma linha conveniente, de preferência com um $1$ ou $-1$ como pivô, e só depois expandir. As demais operações exigem registro: trocar duas filas paralelas multiplica o determinante por $-1$, e multiplicar uma única fila por $k$ multiplica o determinante por $k$. Quem transforma a matriz sem anotar esses efeitos entrega o valor com sinal ou fator errado.

O terceiro mecanismo é **reconhecer estruturas prontas**. Numa matriz **triangular**, superior ou inferior, o determinante é o produto dos elementos da diagonal principal: expandir sucessivamente pela fila com zeros mostra isso. Se uma fila é nula, se duas filas são iguais ou proporcionais, ou se uma fila é combinação linear das outras, o determinante é zero, sem conta alguma. A **regra de Chió** é outra redução: quando há um elemento igual a $1$, subtrai-se de cada outra linha o múltiplo adequado da linha do pivô para zerar sua coluna, e o determinante passa a ser o da submatriz restante, com o sinal controlado pelas trocas feitas para posicionar o pivô.

O quarto mecanismo reúne **propriedades que encurtam o caminho**. Transpor não muda o determinante, $\det(A^{T})=\det A$. Multiplicar a matriz inteira por um escalar multiplica cada uma das $n$ linhas por $k$, logo $\det(kA)=k^{n}\det A$; confundir com $k\det A$ é pegadinha clássica, pois $k\det A$ corresponde a multiplicar uma única fila. O determinante do produto é o produto dos determinantes, $\det(AB)=\det A\cdot\det B$, e daí segue que $\det(A^{-1})=1/\det A$ quando a inversa existe. Note que não há regra análoga para a soma: em geral, $\det(A+B)\neq\det A+\det B$.

O quinto mecanismo é **usar cofatores com parâmetro e cofatores de outra fila**. Quando um elemento contém uma incógnita $x$, expandir pela fila que o contém transforma o determinante numa expressão em $x$, muitas vezes do primeiro grau, e igualar ao valor dado resolve a equação. Já multiplicar os elementos de uma linha pelos cofatores de **outra** linha produz soma zero: é como expandir o determinante de uma matriz com duas linhas iguais. Esse fato, chamado de cofatores alienígenas, aparece em questões conceituais e também sustenta a construção da matriz adjunta e da inversa.

As relações centrais desta aula são:

$$C_{ij}=(-1)^{i+j}M_{ij} \qquad \det A=\sum_{j=1}^{n} a_{ij}C_{ij}=\sum_{i=1}^{n} a_{ij}C_{ij}$$

$$\det(kA)=k^{n}\det A \qquad \det(AB)=\det A\cdot\det B \qquad \det(A^{T})=\det A \qquad \det(A^{-1})=\frac{1}{\det A}$$

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM e os vestibulares cobram determinantes em matrizes com zeros estratégicos, parâmetros e propriedades, mais do que em contas brutas de ordem quatro. A primeira tarefa é olhar a estrutura: há fila nula, filas proporcionais, forma triangular ou fila cheia de zeros? Muitas questões terminam nessa inspeção.

A pegadinha mais frequente é **aplicar Sarrus em ordem quatro**, repetindo colunas como se a regra valesse para qualquer tamanho; ela só vale na ordem três. A segunda é **trocar menor por cofator**, esquecendo o sinal $(-1)^{i+j}$ nas posições ímpares. A terceira é **expandir pela fila errada** e se afogar em quatro determinantes de ordem três quando outra fila tinha zeros. A quarta é o **escalar parcial**: multiplicar a matriz toda por $k$ exige $k^{n}$, enquanto multiplicar uma fila exige apenas $k$. A quinta é **somar determinantes**, tratando $\det(A+B)$ como soma, e a sexta é **perder o sinal** ao trocar filas para criar zeros ou posicionar o pivô de Chió.

Há ainda o **parâmetro na fila errada**: expandir por uma fila sem a incógnita pode gerar expressão mais complicada do que expandir pela fila que a contém. E o **determinante nulo disfarçado**, com uma linha sendo soma ou múltiplo de outra, que as alternativas escondem atrás de números grandes. Inspecionar antes de calcular elimina metade das opções.

## 5. Exemplo Resolvido Passo a Passo

Calcule o determinante da matriz $A$ de ordem quatro cujas linhas são $(2, 0, 3, 1)$, $(1, 1, 0, 2)$, $(0, 2, 1, 0)$ e $(3, 0, 2, 1)$.

Passo um: inspecione e escolha a fila. A segunda coluna é $(0, 1, 2, 0)$, com dois zeros; nenhuma outra fila tem mais. Expandindo por ela, só sobrevivem os termos de $a_{22}=1$ e $a_{32}=2$. Os sinais do tabuleiro nessas posições são $+$ para $(2,2)$, pois $2+2$ é par, e $-$ para $(3,2)$, pois $3+2$ é ímpar.

Passo dois: calcule o primeiro cofator. Eliminando a linha dois e a coluna dois, sobra a matriz de linhas $(2, 3, 1)$, $(0, 1, 0)$ e $(3, 2, 1)$. Expandindo essa submatriz pela sua segunda linha, que tem dois zeros, resta $1$ vezes o determinante de linhas $(2, 1)$ e $(3, 1)$, ou seja, $2\cdot1-1\cdot3=-1$. Logo, $C_{22}=-1$ e o termo vale $1\cdot(-1)=-1$.

Passo três: calcule o segundo cofator. Eliminando a linha três e a coluna dois, sobra a matriz de linhas $(2, 3, 1)$, $(1, 0, 2)$ e $(3, 2, 1)$. Por Sarrus, os produtos da direção principal somam $2\cdot0\cdot1+3\cdot2\cdot3+1\cdot1\cdot2=0+18+2=20$, e os da outra direção somam $1\cdot0\cdot3+2\cdot2\cdot2+3\cdot1\cdot1=0+8+3=11$. O menor é $20-11=9$, mas o sinal da posição $(3,2)$ é negativo, portanto $C_{32}=-9$ e o termo vale $2\cdot(-9)=-18$.

Passo quatro: some e confira. O determinante é $-1-18=-19$. Repare nas pegadinhas evitadas: expandir pela primeira linha geraria três determinantes de ordem três em vez de dois; esquecer o sinal de $C_{32}$ daria $-1+18=17$; e tentar Sarrus direto na ordem quatro não tem validade alguma. A escolha da fila e o tabuleiro de sinais decidiram a questão antes da aritmética.

Síntese para revisão ativa: conte zeros, escolha a fila, aplique o sinal da posição a cada menor, crie zeros com Jacobi quando necessário e desconfie de estruturas que já entregam zero ou o produto da diagonal.

## Pontos-chave

- Determinante é um número associado a uma matriz quadrada; diferente de zero indica matriz invertível e sistema com solução única.
- Menor complementar $M_{ij}$ é o determinante ao eliminar a linha $i$ e a coluna $j$; cofator é $C_{ij}=(-1)^{i+j}M_{ij}$.
- O sinal do cofator segue um tabuleiro que começa com $+$ no canto superior esquerdo e alterna a cada passo.
- Laplace: o determinante é a soma dos elementos de uma fila completa pelos seus cofatores, e qualquer fila serve.
- Escolha a fila com mais zeros: cada zero elimina um termo e o cálculo do cofator correspondente.
- Somar a uma fila um múltiplo de outra não altera o determinante e permite criar zeros antes de expandir.
- Trocar duas filas muda o sinal; multiplicar uma fila por $k$ multiplica o determinante por $k$.
- Matriz triangular tem determinante igual ao produto da diagonal principal; fila nula ou filas proporcionais dão zero.
- $\det(kA)=k^{n}\det A$ na ordem $n$, $\det(AB)=\det A\cdot\det B$ e $\det(A^{T})=\det A$; não há regra para $\det(A+B)$.
- Sarrus só vale na ordem três; em ordem maior, Laplace, Chió e propriedades fazem o trabalho.

## Fontes

- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson et al. Fundamentos de Matemática Elementar. São Paulo: Atual.
- LIMA, Elon Lages et al. A Matemática do Ensino Médio. Rio de Janeiro: Sociedade Brasileira de Matemática.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
