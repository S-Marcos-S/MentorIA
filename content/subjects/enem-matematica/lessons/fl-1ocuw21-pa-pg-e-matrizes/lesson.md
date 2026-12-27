# 16 - PA, PG e Matrizes (Revisão)

## 1. Dois ritmos de crescimento e uma tabela organizada

Imagine duas economias mensais. Na primeira, você guarda R$ 5 no primeiro mês e aumenta o valor guardado em R$ 3 a cada mês: 5, 8, 11, 14, 17... Na segunda, você começa com R$ 2 e triplica o valor a cada mês: 2, 6, 18, 54, 162... A primeira sequência cresce por **somas iguais**; a segunda, por **multiplicações iguais**. Essa é a diferença central entre uma **progressão aritmética (PA)** e uma **progressão geométrica (PG)**, dois modelos que aparecem em juros, populações, prestações, padrões geométricos e sequências de figuras.

Já uma **matriz** é uma tabela de números em **linhas** e **colunas** — notas por disciplina, transferências entre bancos — para operar muitos dados de uma vez. O objetivo aqui: achar qualquer termo sem escrever os anteriores, somar com fórmulas curtas e operar matrizes respeitando cada posição.

![PA soma constante, PG multiplica constante e multiplicação de matrizes linha por coluna](images/pa-pg-matrizes.webp)

## 2. Progressão aritmética: somar sempre a mesma razão

Numa PA, cada termo é o anterior somado à **razão r**, que pode ser positiva (sequência crescente), negativa (decrescente) ou zero (constante). Para chegar ao termo de posição n partindo do primeiro, damos **n − 1 saltos** de tamanho r. Daí o **termo geral**:

**a_n = a_1 + (n − 1) · r**

O erro mais comum é multiplicar r por n em vez de n − 1. Confira com a sequência 5, 8, 11, 14...: o quarto termo é 5 + 3 · 3 = 14, e não 5 + 4 · 3 = 17, que seria o quinto. Com a mesma lógica, o décimo segundo termo é 5 + 11 · 3 = **38**.

Para somar os n primeiros termos, pareie primeiro com último, segundo com penúltimo: todos os pares somam o mesmo. A **soma da PA** é:

**S_n = (a_1 + a_n) · n ÷ 2**

Nos doze primeiros termos do exemplo, S_12 = (5 + 38) · 12 ÷ 2 = 43 · 6 = **258**.

Às vezes a soma vem dada por uma fórmula, e é preciso recuperar a_1 e r. Se **S_n = 3n² − 2n**, então a soma de um único termo é o próprio primeiro termo: S_1 = 3 − 2 = 1, logo **a_1 = 1**. A soma dos dois primeiros é S_2 = 3 · 4 − 4 = 8, portanto a_2 = 8 − 1 = 7 e a razão é **r = 7 − 1 = 6**. O vigésimo termo vale a_20 = 1 + 19 · 6 = **115**. Note que a_2 = 7 não é a razão; confundir os dois é a armadilha clássica desse tipo de questão.

Outro uso é o encontro de duas PAs: andares 1, 3, 5, 7... (razão 2) e 1, 4, 7, 10... (razão 3) têm em comum 1, 7, 13, 19..., PA de razão igual ao **mínimo múltiplo comum** de 2 e 3, ou seja, 6. Em 20 encontros, o último andar comum é 1 + 19 · 6 = **115**.

## 3. Progressão geométrica: multiplicar sempre pela mesma razão

Numa PG, cada termo é o anterior multiplicado pela **razão q**. Partindo de a_1, temos a_1, a_1 · q, a_1 · q², a_1 · q³... e, após n − 1 multiplicações, o **termo geral**:

**a_n = a_1 · q^(n − 1)**

Na sequência 2, 6, 18, 54..., a razão é q = 3 e o sétimo termo é 2 · 3⁶ = 2 · 729 = **1 458**. Para recuperar q a partir de dois termos, divida um pelo outro: se a_1 · q = 6 e a_1 · q³ = 54, dividindo a segunda igualdade pela primeira obtemos q² = 9, ou seja, **q = 3** (para termos positivos) e **a_1 = 2**.

A **soma dos n primeiros termos** de uma PG finita, com q diferente de 1, é:

**S_n = a_1 · (q^n − 1) ÷ (q − 1)**

Para os cinco primeiros termos de 2, 6, 18, 54, 162: S_5 = 2 · (3⁵ − 1) ÷ 2 = 242, o que confere com a soma direta 2 + 6 + 18 + 54 + 162 = 242.

Quando a PG é infinita e a razão satisfaz **−1 < q < 1**, os termos encolhem até desaparecer e a soma converge para:

**S = a_1 ÷ (1 − q)**

Assim, 1 + 1/2 + 1/4 + 1/8 + ... tem a_1 = 1 e q = 1/2, logo S = 1 ÷ (1/2) = **2** (multiplicar a soma por 2 faz o segundo termo virar o primeiro e confirma o resultado). Outro exemplo: 6 + 2 + 2/3 + ... tem q = 1/3 e soma **9**. Se o módulo de q for maior ou igual a 1, a soma infinita não converge.

Um atalho valioso: três termos consecutivos de uma PG podem ser escritos fixando o termo do meio **b** como **b ÷ q, b, b · q**. O produto dos três é b³, pois os fatores q se cancelam. Se as dimensões de um paralelepípedo formam uma PG e a do meio vale b = 2, o volume é 2³ = **8**, sem descobrir q. O termo do meio é a **média geométrica** dos vizinhos.

## 4. Matrizes: posição manda em tudo

Uma matriz de ordem **m × n** tem **m linhas** e **n colunas**, sempre nessa ordem: uma matriz 4 × 2 tem 4 linhas e 2 colunas. O elemento **a_ij** fica na linha i e na coluna j — primeiro a linha, depois a coluna, como num endereço. Se a_ij é o dinheiro transferido do banco i para o j, a soma da linha i é o que o banco i **enviou**; a da coluna j, o que ele **recebeu**. Índice trocado inverte a leitura.

A **matriz transposta** A^T troca linhas por colunas: a primeira linha de A vira a primeira coluna de A^T, e a ordem m × n vira n × m. Por exemplo, a transposta da matriz de linhas (1, 2, 3) e (4, 5, 6), de ordem 2 × 3, é a matriz de linhas (1, 4), (2, 5) e (3, 6), de ordem 3 × 2.

Somar matrizes exige **a mesma ordem**, posição com posição; multiplicar por um número atinge todos os elementos. Já o **produto** só existe quando o **número de colunas da primeira iguala o número de linhas da segunda**. Se A é 3 × 2 e B é 2 × 3, o produto A · B existe e tem ordem 3 × 3; o produto B · A também existe, mas tem ordem 2 × 2. Atenção: transpor uma matriz não é um remédio para forçar um produto impossível — isso muda o problema.

Cada elemento do produto nasce de uma **linha da primeira** combinada com uma **coluna da segunda**: multiplicam-se os pares correspondentes e somam-se os resultados. O elemento da linha 2 e coluna 2 de A · B, com A de ordem 3 × 2 e B de ordem 2 × 3, é a_21 · b_12 + a_22 · b_22. Exemplo completo: se A tem linhas (1, 2) e (3, 4) e B tem linhas (2, 0) e (1, 5), então A · B tem linhas (1 · 2 + 2 · 1, 1 · 0 + 2 · 5) = (4, 10) e (3 · 2 + 4 · 1, 3 · 0 + 4 · 5) = (10, 20). Já B · A tem linhas (2, 4) e (16, 22): em geral, **A · B é diferente de B · A**, ou seja, a multiplicação de matrizes não é comutativa.

## 5. Matriz inversa, identidade e estratégia de prova

A **matriz identidade** I é a matriz quadrada com 1 na diagonal principal e 0 nas demais posições; ela faz o papel do número 1. A **inversa** A⁻¹ de uma matriz quadrada A é a matriz que satisfaz **A · A⁻¹ = A⁻¹ · A = I**, como 2 · (1/2) = 1 nos números reais. Nem toda matriz tem inversa: para matrizes 2 × 2, ela existe somente quando o **determinante** é diferente de zero.

Para A com linhas (a, b) e (c, d), o determinante é **det A = a · d − b · c** e a inversa é 1 ÷ det A multiplicando a matriz de linhas (d, −b) e (−c, a): trocam-se os elementos da diagonal principal e trocam-se os sinais da outra diagonal. Exemplo: A com linhas (2, 1) e (5, 3) tem det A = 2 · 3 − 1 · 5 = 1, logo A⁻¹ tem linhas (3, −1) e (−5, 2). Conferindo, A · A⁻¹ resulta nas linhas (1, 0) e (0, 1): a identidade. Sem a fórmula à mão, monte A · A⁻¹ = I com incógnitas e resolva os sistemas.

Na prova, três checagens evitam quase todos os erros: identifique o ritmo (diferenças iguais, PA; quocientes iguais, PG); conte os saltos, sempre n − 1; e confira as ordens das matrizes antes de operar — soma pede ordens iguais, produto pede o encaixe de colunas com linhas, inversa pede quadrada com determinante não nulo.

## Pontos-chave

- **PA:** a_n = a_1 + (n − 1) · r e S_n = (a_1 + a_n) · n ÷ 2; de S_n = 3n² − 2n saem a_1 = 1, r = 6 e a_20 = 115.
- **Encontros de PAs:** os termos comuns formam PA de razão igual ao MMC das razões; 1, 7, 13... tem vigésimo termo 115.
- **PG:** a_n = a_1 · q^(n − 1), soma finita S_n = a_1 · (q^n − 1) ÷ (q − 1) e soma infinita S = a_1 ÷ (1 − q) quando −1 < q < 1; 1 + 1/2 + 1/4 + ... = 2.
- **Três termos em PG:** escreva b ÷ q, b, b · q; o produto é b³ (com b = 2, volume 8).
- **Matriz m × n:** m linhas e n colunas; em a_ij, i é a linha e j é a coluna; na transposta, linhas viram colunas.
- **Produto de matrizes:** existe quando as colunas da primeira igualam as linhas da segunda; cada elemento é linha por coluna, e em geral A · B ≠ B · A.
- **Inversa:** A · A⁻¹ = I; na 2 × 2, exige det A = a · d − b · c diferente de zero e troca a diagonal principal mudando o sinal da outra.

## Fontes

- BRASIL. Ministério da Educação. **Base Nacional Comum Curricular (BNCC)** — Ensino Médio, Matemática. Brasília: MEC, 2018.
- INEP. **Matriz de Referência do ENEM** — Matemática e suas Tecnologias. Brasília: INEP.
- IEZZI, Gelson; HAZZAN, Samuel. **Fundamentos de Matemática Elementar, v. 4: Sequências, Matrizes, Determinantes e Sistemas**. São Paulo: Atual Editora.
- DANTE, Luiz Roberto. **Matemática: Contexto e Aplicações**. São Paulo: Ática.
