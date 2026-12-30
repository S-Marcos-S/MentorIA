# 17.1 - Método de Escalonamento (Fundamentos)

## 1. Intuição e Cenário Real

A Regra de Cramer resolve sistemas quadrados pequenos, mas o método geral, que funciona para qualquer sistema linear, é o **escalonamento**, também chamado de eliminação de Gauss. A ideia é transformar o sistema, passo a passo, em outro equivalente e muito mais simples, em forma de escada, no qual a última equação tem uma única incógnita e as demais são resolvidas de baixo para cima.

É o método que computadores usam, que decide a classificação de qualquer sistema e que está por trás do cálculo da matriz inversa por Gauss-Jordan. Nesta parte, fixamos as operações permitidas, a forma escalonada e a substituição regressiva, com o cuidado de registrar cada operação para não perder o fio da conta.

![Diagrama escuro com o sistema transformado em forma de escada pelas operações elementares e a substituição regressiva de baixo para cima](images/mat2-17-escalonamento.svg)

## 2. Fundamentos Básicos

Dois sistemas são **equivalentes** quando têm exatamente o mesmo conjunto solução. O escalonamento troca o sistema original por equivalentes cada vez mais simples, usando três **operações elementares** sobre as equações: trocar duas equações de posição; multiplicar uma equação por um número diferente de zero; e somar a uma equação um múltiplo de outra equação. Nenhuma delas altera o conjunto solução, pois todas são reversíveis.

Trabalhamos com a **matriz ampliada** do sistema, que junta os coeficientes das incógnitas e a coluna dos termos independentes, separada por uma barra. As operações sobre equações viram operações sobre as linhas dessa matriz, o que torna a conta visual e organizada: cada linha é uma equação, cada coluna é uma incógnita, sempre na mesma ordem.

Um sistema está **escalonado** quando os coeficientes nulos formam uma escada: a primeira equação pode ter todas as incógnitas, a segunda não tem a primeira incógnita, a terceira não tem as duas primeiras, e assim por diante. O primeiro coeficiente não nulo de cada linha é chamado de **pivô**, e os pivôs avançam para a direita à medida que descemos as linhas.

Uma vez escalonado, o sistema se resolve por **substituição regressiva**: a última equação entrega uma incógnita, que é substituída na equação acima, e assim sucessivamente, subindo a escada até a primeira equação. É a parte mais simples do método, desde que as contas anteriores estejam corretas.

## 3. Aprofundamento Técnico e Mecanismos

O procedimento padrão zera coluna a coluna. Primeiro, escolhemos uma equação com coeficiente do $x$ diferente de zero para ser a primeira, trocando linhas se necessário, e usamos múltiplos dela para zerar o $x$ em todas as equações abaixo. Depois, repetimos o processo com o $y$ nas equações restantes, e assim por diante, até a forma de escada.

Veja o sistema $x + y + z = 6$, $2x + y - z = 1$, $x + 2y + z = 8$. Na matriz ampliada, fazemos $L_2 \leftarrow L_2 - 2L_1$ para zerar o $x$ da segunda linha, obtendo $-y - 3z = -11$, e $L_3 \leftarrow L_3 - L_1$ para zerar o $x$ da terceira, obtendo $y = 2$. Trocando a segunda e a terceira linhas para manter a escada, o sistema fica $x + y + z = 6$, $y = 2$ e $-y - 3z = -11$.

A substituição regressiva agora é direta: da segunda equação, $y = 2$; substituindo na terceira, $-2 - 3z = -11$, donde $z = 3$; substituindo na primeira, $x + 2 + 3 = 6$, donde $x = 1$. A solução é $(1, 2, 3)$, e a conferência nas equações originais, $1 + 2 + 3 = 6$, $2 + 2 - 3 = 1$ e $1 + 4 + 3 = 8$, confirma o resultado.

Repare que cada operação foi registrada ao lado da linha alterada. Esse registro é o que permite revisar a conta e localizar um erro sem refazer tudo: se a conferência falhar, volta-se operação por operação até encontrar a linha em que o erro entrou.

Escolher pivôs iguais a um ou a menos um, trocando linhas quando possível, mantém as contas inteiras por mais tempo e reduz frações. Quando nenhum pivô unitário está disponível, multiplicar linhas por números convenientes para evitar frações também é uma estratégia válida, lembrando que multiplicar uma equação exige multiplicar todos os seus termos, incluindo o termo independente.

Um exemplo dois por dois mostra o método em miniatura: no sistema $x + y = 5$, $x - y = 1$, fazendo $L_2 \leftarrow L_2 - L_1$ obtemos $-2y = -4$, donde $y = 2$ e, substituindo na primeira equação, $x = 3$. É o mesmo procedimento da eliminação pelo método da adição, apenas organizado na matriz ampliada e generalizado para qualquer número de equações e incógnitas. Reconhecer essa continuidade ajuda: o escalonamento não é um truque novo, e sim a versão sistemática e registrável das eliminações que já fazíamos, com a vantagem de funcionar também quando há redundância, contradição ou variáveis livres, casos em que a substituição simples costuma travar sem explicar o motivo.

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM, sistemas lineares aparecem em contextos aplicados, e o escalonamento é um caminho seguro de resolução, especialmente com três incógnitas. Em vestibulares e concursos, ele é cobrado também como método em si, pedindo a forma escalonada, a classificação do sistema ou o valor de uma incógnita após certas operações.

A pegadinha mais comum é aplicar a operação só em parte da linha, esquecendo o termo independente. A linha inteira muda, sempre: coeficientes e termo independente participam de cada operação. A segunda é multiplicar uma equação por zero, operação proibida porque destrói informação e não é reversível.

A terceira é zerar um coeficiente e, na operação seguinte, desfazer o zero já criado, andando em círculo. O procedimento coluna a coluna, usando apenas as linhas abaixo do pivô, evita esse vaivém: zeros criados em uma coluna não são mais tocados.

Também aparece a troca da ordem das incógnitas no meio da conta, misturando as colunas da matriz ampliada. A ordem é fixada no início e mantida até o fim; quem muda é a posição das equações, nunca o significado das colunas.

## 5. Exemplo Resolvido Passo a Passo

Resolva, por escalonamento, o sistema $x + y + z = 6$, $x + 2y + 3z = 14$, $x + 4y + 9z = 36$.

Passo um: zerar o $x$ abaixo da primeira linha. Fazendo $L_2 \leftarrow L_2 - L_1$, obtemos $y + 2z = 8$. Fazendo $L_3 \leftarrow L_3 - L_1$, obtemos $3y + 8z = 30$.

Passo dois: zerar o $y$ na terceira linha. Fazendo $L_3 \leftarrow L_3 - 3L_2$, obtemos $2z = 6$, ou seja, o sistema escalonado é $x + y + z = 6$, $y + 2z = 8$ e $2z = 6$, em forma de escada perfeita.

Passo três: substituição regressiva. Da última equação, $z = 3$. Substituindo na segunda, $y + 6 = 8$, donde $y = 2$. Substituindo na primeira, $x + 2 + 3 = 6$, donde $x = 1$. A solução é $(1, 2, 3)$, confirmada nas equações originais: $1 + 4 + 9 = 14$ e $1 + 8 + 27 = 36$.

## 6. Síntese e Estratégia de Prova

O escalonamento é o método geral: operações elementares nas linhas inteiras, zeros coluna a coluna, forma de escada e substituição regressiva. Registrar cada operação, preferir pivôs unitários e conferir a solução nas equações originais são os três hábitos que tornam o método confiável. Diferente de Cramer, ele não exige sistema quadrado nem determinante diferente de zero, e é essa generalidade que o aprofundamento vai explorar na classificação dos sistemas.

## Pontos-chave

- Sistemas equivalentes têm o mesmo conjunto solução; o escalonamento transforma o sistema em equivalentes mais simples.
- Operações elementares: trocar equações, multiplicar por número diferente de zero e somar múltiplo de outra equação, sempre na linha inteira.
- Na forma escalonada, os zeros formam uma escada e os pivôs avançam para a direita ao descer as linhas.
- O procedimento zera coluna a coluna, usando as linhas abaixo de cada pivô, sem desfazer zeros já criados.
- A solução sai por substituição regressiva, da última equação para a primeira, subindo a escada.
- Registrar cada operação e conferir a solução nas equações originais localiza erros sem refazer tudo.

## Fontes

- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson; HAZZAN, Samuel. Fundamentos de Matemática Elementar: Sequências, Matrizes, Determinantes e Sistemas. São Paulo: Atual.
- BOLDRINI, José Luiz; COSTA, Sueli I. Rodrigues; FIGUEIREDO, Vera Lúcia; WETZLER, Henry G. Álgebra Linear. São Paulo: Harbra.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
