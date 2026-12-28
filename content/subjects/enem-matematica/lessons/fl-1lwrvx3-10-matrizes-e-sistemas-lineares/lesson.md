# 08 - Matrizes e Sistemas Lineares

## 1. Intuição e Cenário Real

Imagine uma planilha de uma loja: cada linha é um produto, cada coluna é uma informação, como preço, estoque e quantidade vendida. Essa tabela organizada de números é exatamente a ideia de uma **matriz**. Quando os dados vêm em forma de tabela, a matriz permite guardar tudo de forma compacta e operar com o conjunto inteiro de uma só vez, sem tratar número por número.

Agora pense em duas compras. Na primeira, dois cadernos e uma caneta custam vinte e três reais. Na segunda, um caderno e duas canetas custam dezenove reais. Quanto custa cada item? Você acabou de montar um **sistema linear**: duas equações, duas incógnitas, e a pergunta é quais valores satisfazem as duas ao mesmo tempo. Matrizes e sistemas lineares andam juntos porque um sistema pode ser escrito como uma equação matricial, e é a matriz dos coeficientes que decide se existe solução, se ela é única ou se há infinitas.

No ENEM, esse tema aparece disfarçado de tabela de preços, de produção de uma fábrica, de pontuação de um campeonato ou de mistura de ingredientes. Quem reconhece a estrutura de tabela e de equações simultâneas transforma um enunciado longo em uma conta curta. É essa leitura que esta aula treina, do básico ao aprofundamento.

## 2. Fundamentos Básicos

Uma **matriz** de ordem **m × n** tem m **linhas** e n **colunas**. Cada elemento é indicado por **a_ij**, em que **i** é a linha e **j** é a coluna em que o elemento se encontra. Assim, a_23 é o elemento da segunda linha e da terceira coluna. Os elementos são escritos entre parênteses ou colchetes; barras verticais indicam **determinante**, que é um número associado à matriz, e não a própria matriz.

Algumas matrizes têm nomes especiais. A **matriz quadrada** tem o mesmo número de linhas e colunas e é a única que possui **diagonal principal**, formada pelos elementos com i igual a j, e **diagonal secundária**, formada pelos elementos em que i + j = n + 1, sendo n a ordem da matriz. A **matriz identidade** é quadrada, com uns na diagonal principal e zeros nas demais posições. A **matriz nula** tem todos os elementos iguais a zero. A **matriz linha** tem uma única linha, a **matriz coluna** tem uma única coluna, e a **matriz diagonal** é quadrada com zeros fora da diagonal principal. A **matriz oposta** troca o sinal de todos os elementos, e a **matriz transposta**, indicada pela letra t sobrescrita, troca linhas por colunas: a transposta de uma matriz 2 × 3 é uma matriz 3 × 2.

Nas operações, cada uma tem sua condição. A **adição** e a **subtração** só existem entre matrizes de mesma ordem, somando ou subtraindo elemento a elemento correspondente. Multiplicar uma matriz por um **número real** multiplica cada elemento por esse número. Já o **produto de matrizes** é diferente: para multiplicar A, de ordem m × n, por B, de ordem n × p, é obrigatório que o **número de colunas da primeira seja igual ao número de linhas da segunda**. O resultado é uma matriz m × p, e cada elemento dela é a soma dos produtos de uma linha de A pela coluna correspondente de B. Não existe divisão de matrizes; o papel parecido é o da **matriz inversa**.

Um **sistema linear** reúne equações em que cada incógnita aparece apenas com expoente um, multiplicada por um **coeficiente**, e do outro lado da igualdade fica o **termo independente**. Se todos os termos independentes são zero, o sistema é **homogêneo**. Resolver o sistema é encontrar os valores das incógnitas que satisfazem todas as equações simultaneamente.

## 3. Aprofundamento Técnico e Mecanismos

O produto de matrizes merece atenção porque ele **não é comutativo em geral**: A · B pode ser diferente de B · A, e muitas vezes um dos dois produtos nem sequer existe, porque a condição das ordens só se cumpre em um sentido. Por exemplo, com A de ordem 2 × 3 e B de ordem 3 × 4, o produto A · B existe e resulta em uma matriz 2 × 4, mas B · A exigiria que as quatro colunas de B combinassem com as duas linhas de A, o que não acontece. A matriz identidade funciona como o número um da multiplicação: multiplicar por ela, quando as ordens permitem, não altera a matriz.

Toda matriz quadrada está associada a um número real chamado **determinante**. Na ordem um, o determinante é o próprio elemento. Na ordem dois, para a matriz formada por a, b na primeira linha e c, d na segunda, o determinante é a · d − b · c: produto da diagonal principal menos produto da diagonal secundária. Na ordem três, usa-se a **regra de Sarrus**, que repete as duas primeiras colunas e soma os produtos das diagonais no sentido da principal, subtraindo os produtos no sentido da secundária. Atenção: Sarrus vale **somente para matrizes 3 × 3**; para ordens maiores, o caminho é o **teorema de Laplace**, que decompõe o determinante pela soma dos produtos de cada elemento de uma linha ou coluna pelo seu **cofator**. O cofator de a_ij é (−1)^(i+j) · D_ij, em que D_ij é o determinante da matriz que sobra ao eliminar a linha i e a coluna j. Escolher a linha ou coluna com mais zeros encurta muito a conta.

O determinante decide a existência da **matriz inversa**: ela existe somente quando o determinante é **diferente de zero**. Se o determinante é zero, a matriz não tem inversa, do mesmo modo que não se divide por zero. Determinantes também aparecem no cálculo da área de um triângulo no plano cartesiano e, principalmente, na classificação dos sistemas lineares.

![Diagrama com a condição do produto de matrizes e a classificação dos sistemas lineares](images/produto-e-classificacao.webp)

Um sistema quadrado, com o mesmo número de equações e incógnitas, pode ser resolvido pela **regra de Cramer**: calcula-se o determinante principal D, formado pelos coeficientes, e os determinantes secundários, trocando a coluna de cada incógnita pelos termos independentes. A classificação é a seguinte. Se D é diferente de zero, o sistema é **possível e determinado (SPD)**, com solução única. Se D é igual a zero e todos os determinantes secundários também são zero, o sistema é **possível e indeterminado (SPI)**, com infinitas soluções, como duas retas coincidentes. Se D é igual a zero e pelo menos um determinante secundário é diferente de zero, o sistema é **impossível (SI)**, sem solução, como duas retas paralelas distintas. Um cuidado: essa leitura pelos determinantes secundários é direta no caso 2 × 2; em sistemas maiores, o método geral e seguro é o **escalonamento**, que usa operações elementares entre as equações até isolar as incógnitas, e revela a classificação em qualquer tamanho de sistema.

O sistema homogêneo tem uma particularidade elegante: ele **sempre admite a solução trivial**, com todas as incógnitas iguais a zero. Se o determinante principal é diferente de zero, essa é a única solução, e o sistema é SPD. Se o determinante é zero, surgem infinitas soluções além da trivial, e o sistema é SPI. Sistema homogêneo nunca é impossível.

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM raramente pede uma conta seca de determinante. O padrão é apresentar uma tabela, como quantidades de ingredientes por receita, preços por produto ou pontos por vitória e empate, e pedir um total, um custo ou o valor de uma incógnita. A primeira tarefa é montar a matriz ou o sistema corretamente, prestando atenção em qual grandeza ocupa as linhas e qual ocupa as colunas, porque trocar a leitura inverte o produto e muda o resultado.

As pegadinhas mais frequentes são de condição. Na multiplicação, conferir se as colunas da primeira matriz combinam com as linhas da segunda, e lembrar que o resultado tem as linhas da primeira e as colunas da segunda. Na classificação, não inverter os sinais: determinante diferente de zero é solução única; determinante zero abre a dúvida entre infinitas soluções e nenhuma solução, resolvida pelos determinantes secundários ou pelo escalonamento. Outra armadilha é aplicar Sarrus em matriz 2 × 2 ou 4 × 4, quando ele só funciona na ordem três. Também aparece a confusão entre matriz e determinante: barras verticais transformam a tabela em um único número.

Em sistemas com contexto, cuidado com a interpretação final. Se o sistema é impossível, a situação descrita não pode acontecer com aqueles dados; se é indeterminado, falta informação para fixar um único valor, e a questão pode pedir justamente uma relação entre as incógnitas, e não um número. Ler o que a pergunta pede antes de calcular evita resolver o sistema inteiro quando bastava uma soma ou uma diferença entre as equações.

## 5. Exemplo Resolvido Passo a Passo

Uma papelaria vende cadernos e canetas. Dois cadernos e uma caneta custam R$ 23,00, enquanto um caderno e duas canetas custam R$ 19,00. Determine o preço de cada item e quanto custam três cadernos e três canetas.

Chamando de x o preço do caderno e de y o preço da caneta, o sistema é: 2x + y = 23 e x + 2y = 19. Pela regra de Cramer, o determinante principal é D = 2 · 2 − 1 · 1 = 3. Como D é diferente de zero, o sistema é possível e determinado, com solução única. O determinante secundário de x troca a primeira coluna pelos termos independentes: Dx = 23 · 2 − 1 · 19 = 46 − 19 = 27, logo x = 27 ÷ 3 = 9. O determinante secundário de y é Dy = 2 · 19 − 23 · 1 = 38 − 23 = 15, logo y = 15 ÷ 3 = 5.

Conferindo nas equações originais: dois cadernos e uma caneta somam 18 + 5 = 23 reais, e um caderno e duas canetas somam 9 + 10 = 19 reais. Tudo fecha. Portanto, o caderno custa R$ 9,00 e a caneta custa R$ 5,00. Três cadernos e três canetas custam 27 + 15 = 42 reais, ou seja, R$ 42,00. Repare que, sem resolver tudo, somar as duas equações daria 3x + 3y = 42 diretamente: no ENEM, enxergar esse atalho economiza tempo precioso.

## Pontos-chave

- Produto A · B exige colunas de A iguais às linhas de B; o resultado tem as linhas de A e as colunas de B, e a ordem dos fatores importa.
- Determinante diferente de zero garante inversa e sistema com solução única; determinante zero exige investigar SPI ou SI.
- Sarrus só vale para matrizes 3 × 3; para ordens maiores, use Laplace com cofatores ou escalonamento.
- Sistema homogêneo sempre tem a solução trivial; com determinante zero, ele passa a ter infinitas soluções.
- Em questão de tabela, montar a estrutura certa vale mais que a conta: linhas, colunas e unidades precisam combinar.

## Fontes

- BRASIL. Ministério da Educação. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson; HAZZAN, Samuel. Fundamentos de Matemática Elementar: sequências, matrizes, determinantes e sistemas. São Paulo: Atual.
