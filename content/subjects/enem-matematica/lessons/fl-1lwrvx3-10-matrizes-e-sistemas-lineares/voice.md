# Podcast da Aula — 08 - Matrizes e Sistemas Lineares

- Matéria: Matemática
- Tema: Matrizes e Sistemas Lineares
- Formato: Podcast 2 Apresentadores (Clara & Lucas)
- Duração estimada: 6 minutos

## Roteiro / transcrição

**Clara:** Uma matriz é uma tabela de números organizada em linhas e colunas. Pense na planilha de uma loja: cada linha é um produto, cada coluna é uma informação, como preço, estoque e quantidade vendida.

**Lucas:** E cada número dessa tabela tem um endereço bem definido. O elemento a i j fica na linha i e na coluna j. Então a dois três é o elemento da segunda linha com a terceira coluna.

**Clara:** Isso mesmo. E alguns formatos têm nome próprio. A matriz quadrada tem o mesmo número de linhas e colunas, e só ela possui diagonal principal, com os elementos em que a linha é igual à coluna, e diagonal secundária, em que a soma dos índices é a ordem mais um.

**Lucas:** A matriz identidade é a quadrada com uns na diagonal principal e zeros em todo o resto. Ela funciona como o número um da multiplicação: multiplicar qualquer matriz por ela, quando as ordens permitem, não muda nada. Já a transposta troca linhas por colunas, então uma matriz dois por três vira três por dois.

**Clara:** Nas operações, somar e subtrair só funciona entre matrizes de mesma ordem, elemento com elemento correspondente. Multiplicar por um número real atinge cada elemento. Mas a multiplicação de matrizes tem uma regra bem diferente, e é nela que mora a maior parte das pegadinhas.

**Lucas:** Para multiplicar A por B, o número de colunas de A precisa ser igual ao número de linhas de B. Se A é dois por três e B é três por quatro, o produto existe e o resultado é dois por quatro: linhas da primeira, colunas da segunda. Se os números do meio não combinam, o produto simplesmente não existe.

**Clara:** E o produto não é comutativo. A vezes B pode ser diferente de B vezes A, e às vezes um dos dois nem sequer existe, porque as ordens só combinam em um sentido.

**Lucas:** Cada elemento do resultado nasce de uma linha de A multiplicada por uma coluna de B, somando os produtos correspondentes, um a um. É linha com coluna, sempre nessa ordem. Quem multiplica elemento com elemento, como na soma, erra a questão inteira.

**Clara:** Toda matriz quadrada tem um número associado, o determinante, escrito com barras verticais no lugar dos parênteses. Na ordem dois, ele é o produto da diagonal principal menos o produto da diagonal secundária.

**Lucas:** Na ordem três, entra a regra de Sarrus, repetindo as duas primeiras colunas e somando os produtos em um sentido para subtrair os do outro. Mas atenção redobrada: Sarrus só vale para matriz três por três. Usar em ordem dois ou quatro é erro garantido.

**Clara:** Para ordens maiores, o caminho é o teorema de Laplace, que usa os cofatores de uma linha ou de uma coluna. O truque é escolher a linha ou a coluna com mais zeros, porque cada zero elimina um cálculo inteiro e encurta muito a conta.

**Lucas:** O determinante também decide se a matriz tem inversa. A inversa só existe quando o determinante é diferente de zero. Determinante igual a zero significa matriz sem inversa, do mesmo jeito que não existe divisão por zero. E não existe divisão de matrizes: quem faz esse papel é justamente a inversa.

**Clara:** Agora os sistemas lineares: várias equações valendo ao mesmo tempo. Dois cadernos e uma caneta custam vinte e três reais; um caderno e duas canetas custam dezenove reais. A pergunta é quais preços satisfazem as duas compras ao mesmo tempo.

**Lucas:** Se o determinante principal, formado pelos coeficientes, é diferente de zero, o sistema é possível e determinado: existe uma única solução. No exemplo, o determinante vale três, o caderno custa nove reais e a caneta custa cinco. Conferindo: dezoito mais cinco dá vinte e três, e nove mais dez dá dezenove.

**Clara:** Se o determinante principal é igual a zero, abre a dúvida, e quem decide são os determinantes secundários. Com todos eles iguais a zero, o sistema é possível e indeterminado, com infinitas soluções. Com pelo menos um secundário diferente de zero, o sistema é impossível, sem nenhuma solução.

**Lucas:** Geometricamente, infinitas soluções são duas retas coincidentes, uma exatamente sobre a outra, com todos os pontos em comum. Nenhuma solução são retas paralelas distintas, que nunca se encontram. E solução única é o cruzamento das retas em um único ponto.

**Clara:** O sistema homogêneo, com todos os termos independentes iguais a zero, tem uma particularidade elegante: ele sempre aceita a solução trivial, com todas as incógnitas iguais a zero. Se o determinante for diferente de zero, essa é a única; se for zero, aparecem infinitas outras. Homogêneo nunca é impossível.

**Lucas:** E quando o sistema é grande, com muitas equações, o método geral é o escalonamento: combinar as equações com operações elementares até isolar cada incógnita. Ele funciona em qualquer tamanho e já revela a classificação.

**Clara:** No ENEM, quase nunca aparece uma conta seca. A tabela vem disfarçada de preços, de produção de uma fábrica, de pontuação de campeonato ou de ingredientes de uma receita. Montar a estrutura certa, com linhas, colunas e unidades combinando, vale mais do que a conta em si.

**Lucas:** Então o resumo prático é este: confira a condição do produto antes de multiplicar, lembre que determinante diferente de zero significa solução única e inversa existente, use Sarrus só na ordem três e interprete o resultado dentro do contexto. Com isso, a questão longa de tabela vira uma conta curta e segura.
