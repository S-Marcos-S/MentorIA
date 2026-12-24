# 10 - Matrizes e Sistemas Lineares

- Matéria/grupo: ENEM · Matemática
- Tema: 10 - Matrizes e Sistemas Lineares
- Duração estimada: 15 min
- Flashcards cobertos: 59
- Gerada em: 2026-12-17

Uma **matriz** organiza elementos em **linhas e colunas**, e suas formas especiais dependem dessa organização. A partir dela, estudamos operações, **determinantes** e **sistemas lineares**. Dominar as condições de cada operação é o passo central desta aula.

## Matrizes e formas especiais
- **Matriz**: objeto organizado em **linhas e colunas**; elemento **Aij**, com **i** na linha e **j** na coluna.
- **Especiais** diferem pela **organização dos elementos**: quadrada, identidade, nula, linha, diagonal e coluna.
- **Linha**: uma única linha. **Coluna**: uma única coluna.
- Só a **quadrada**, com mesmo número de linhas e colunas, tem **diagonais principal e secundária**.
- **Identidade**: diagonal principal com elementos **1**. **Diagonal**: quadrada; fora da diagonal principal, elementos **nulos**.
- **Oposta**: troca de **sinal** dos elementos.
- **Transposta**: letra **t sobrescrita** à letra da matriz; linhas e colunas **trocam de posição**.

## Operações com matrizes
- **Adição**: exige o mesmo número de linhas e colunas; soma-se cada elemento ao seu **correspondente**.
- **Subtração**: subtrai-se cada elemento do seu correspondente; o resultado mantém **igual** número de linhas e colunas.
- **Número real × matriz**: multiplica-se **cada elemento** por esse número.
- **Multiplicação de matrizes**: o número de linhas de uma deve ser igual ao número de **colunas** da outra.
- Nela, elementos das **linhas** de uma são multiplicados pelos elementos da **coluna** da outra.
- **Não é possível definir a divisão** de matrizes.

## Determinantes
- Toda **matriz quadrada** está associada a um número chamado **determinante**, que a transforma em um **número real**.
- Na matriz de **primeira ordem**, o determinante é o **elemento único**.
- Se o determinante é **zero**, a matriz **não possui inversa**.
- Aplicações: **resolução de sistemas lineares** e definição da **área de um triângulo** no plano cartesiano.

## Regra de Sarrus e Teorema de Laplace
- **Sarrus, 2ª etapa**: multiplicar os elementos da **diagonal principal** e das diagonais à direita dela.
- **5ª etapa**: repetir esse procedimento com a **diagonal secundária**.
- **6ª etapa**: subtrair o produto da diagonal secundária com as demais.
- **Laplace — cofator**: **Aij = (-1)^(i+j) · Dij**.
- **i** é a linha e **j**, a coluna do elemento; **Dij** é o determinante após eliminar a linha **i** e a coluna **j**.

## Sistemas lineares
- Um sistema é sinalizado por **chaves {** no lado esquerdo.
- Os **coeficientes** de cada incógnita são números **reais**; após a igualdade ficam os **termos independentes**.
- É **normal** quando o número de coeficientes é igual ao de incógnitas.
- É **homogêneo** quando o termo independente é igual a **zero**.
- O resultado do sistema é dado pelo resultado de **cada equação**.

## Classificação dos sistemas
- **Possível e determinado**: existe **apenas uma solução**; determinante igual a **zero**.
- **Possível e indeterminado**: soluções **infinitas**.
- **Impossível**: determinante principal igual a **zero**.
- No sistema impossível, um ou mais **determinantes secundários** são **iguais a zero**.

## Para não confundir
- **Identidade**: 1 na diagonal **principal**, não na secundária.
- **Adição**: mesmo número de linhas e colunas. **Multiplicação**: linhas de uma iguais às colunas da outra.
- **Determinante zero**: matriz sem inversa.
- **Determinado**: uma solução. **Indeterminado**: infinitas soluções.

## Pontos-chave

- **Aij**: **i** indica a linha e **j**, a coluna; só matrizes **quadradas** têm diagonais principal e secundária.
- Adição e subtração atuam nos **elementos correspondentes**; a multiplicação exige linhas de uma iguais às **colunas** da outra, e **não há divisão** de matrizes.
- **Determinante** associa uma matriz quadrada a um **número real**; se for **zero**, não há inversa. Cofator: **Aij = (-1)^(i+j) · Dij**.
- Sistema **possível e determinado** tem uma solução; **possível e indeterminado**, infinitas; **impossível**, determinante principal zero.
- **Homogêneo**: termo independente **zero**. **Normal**: número de coeficientes igual ao de incógnitas.
