# 16.2 - Regra de Cramer (Aprofundamento)

## 1. Intuição e Cenário Real

Em sistemas três por três, a Regra de Cramer pede quatro determinantes de ordem três: o principal e um auxiliar para cada incógnita. É uma conta organizada e previsível, muito usada quando o sistema é pequeno e os coeficientes são simples. O aprofundamento desta aula cobre esse caso, a discussão completa quando o determinante principal se anula e a leitura geométrica do que cada situação significa.

Entender o caso $D = 0$ é tão importante quanto aplicar a fórmula: é ele que separa sistema impossível de sistema com infinitas soluções, e a Regra de Cramer, sozinha, nem sempre decide essa questão. Saber onde a regra para é o que evita conclusões erradas em questões de discussão de sistemas.

![Diagrama escuro com sistema três por três, os quatro determinantes de Cramer e a discussão dos casos com determinante principal zero](images/mat2-16-regra-de-cramer.svg)

## 2. Fundamentos Básicos

Em um sistema com incógnitas $x$, $y$ e $z$, a matriz dos coeficientes é de ordem três e os determinantes auxiliares são $D_x$, $D_y$ e $D_z$, obtidos trocando, respectivamente, a primeira, a segunda e a terceira coluna pela coluna dos termos independentes. Se $D \ne 0$, a solução única é $x = D_x/D$, $y = D_y/D$ e $z = D_z/D$.

Cada determinante de ordem três pode ser calculado pela regra de Sarrus ou por Laplace, escolhendo a fila com mais zeros quando houver. Como são quatro determinantes, vale organizar o trabalho em uma tabela mental: primeiro $D$, confirmando que é diferente de zero, e só depois os auxiliares. Se $D = 0$, nenhum auxiliar precisa ser calculado para concluir que não há solução única.

Veja o sistema $x + y + z = 6$, $2x - y + z = 3$, $x + 2y - z = 2$. O determinante principal é $D = \det \begin{bmatrix} 1 & 1 & 1 \\ 2 & -1 & 1 \\ 1 & 2 & -1 \end{bmatrix} = 7$, diferente de zero. Os auxiliares valem $D_x = 7$, $D_y = 14$ e $D_z = 21$, donde $x = 1$, $y = 2$ e $z = 3$. A conferência é imediata: $1 + 2 + 3 = 6$, $2 - 2 + 3 = 3$ e $1 + 4 - 3 = 2$.

Repare que os auxiliares saíram múltiplos do determinante principal porque a solução é inteira. Em geral, $D_x = xD$, $D_y = yD$ e $D_z = zD$: cada auxiliar carrega a incógnita correspondente multiplicada por $D$, que é exatamente o conteúdo da regra.

## 3. Aprofundamento Técnico e Mecanismos

Quando $D = 0$, há duas possibilidades: sistema **impossível**, sem solução alguma, ou sistema **possível e indeterminado**, com infinitas soluções. A Regra de Cramer oferece um critério parcial: se $D = 0$ e algum determinante auxiliar é diferente de zero, o sistema é impossível, pois a razão correspondente exigiria divisão de número não nulo por zero.

Se $D = 0$ e todos os auxiliares também são zero, a regra não decide: o sistema pode ser indeterminado ou impossível, e é preciso analisar por escalonamento. Um exemplo indeterminado é $x + y = 2$, $2x + 2y = 4$, em que a segunda equação é o dobro da primeira e há infinitas soluções sobre a reta $x + y = 2$. Um exemplo impossível com todos os auxiliares nulos em ordem três é $x + y + z = 1$, $x + y + z = 2$, $2x + 2y + 2z = 2$: as duas primeiras equações já se contradizem, embora os determinantes auxiliares se anulem pela repetição de colunas.

Geometricamente, em duas incógnitas, cada equação é uma reta: $D \ne 0$ significa retas concorrentes, um único ponto de encontro; $D = 0$ significa retas paralelas, distintas no caso impossível e coincidentes no caso indeterminado. Em três incógnitas, cada equação é um plano, e a solução única é o ponto comum aos três planos.

A ligação com a matriz inversa explica a fórmula: a solução $X = A^{-1}B$, escrita com a adjunta dividida pelo determinante, produz em cada coordenada exatamente a razão de Cramer. É por isso que a condição é a mesma, $D = \det A \ne 0$, e que Cramer pode ser visto como a inversa aplicada a uma única coluna de termos independentes.

Vale registrar um atalho de conferência em ordem três: somando as equações do sistema já resolvido, ou substituindo a solução em uma equação não usada nas contas, detecta-se qualquer erro de sinal em Sarrus antes da entrega. Outra economia é observar colunas proporcionais na matriz dos coeficientes: se duas colunas são múltiplas uma da outra, o determinante principal é zero de imediato, sem cálculo, e a discussão muda de rumo. O mesmo vale para linha combinação das outras. Essa varredura estrutural, herdada das propriedades dos determinantes, decide muitos casos de discussão em segundos e evita montar determinantes auxiliares desnecessários quando a classificação já está clara.

## 4. Como o ENEM Cobra e Pegadinhas

As questões de aprofundamento pedem a resolução três por três, a discussão de sistemas com parâmetro e a classificação em possível determinado, possível indeterminado ou impossível. O roteiro é calcular $D$ primeiro: se é diferente de zero, a classificação já está decidida e a regra entrega a solução; se é zero, olham-se os auxiliares e, persistindo a dúvida, escalona-se.

A pegadinha clássica é concluir que $D = 0$ implica sistema impossível. Não implica: pode ser indeterminado, com infinitas soluções, e a distinção exige os auxiliares ou o escalonamento. A pegadinha simétrica é concluir que auxiliares nulos garantem infinitas soluções, o que o exemplo dos planos contraditórios mostra ser falso.

Outra armadilha é calcular os quatro determinantes antes de olhar $D$: se $D = 0$ e a questão só pede a classificação ou uma incógnita, boa parte do trabalho era desnecessária. E, em sistemas três por três, um erro de sinal em Sarrus se propaga para a razão final, reforçando a conferência nas equações originais.

Com parâmetro, o determinante principal vira uma expressão no parâmetro, e os valores que o anulam são os casos especiais a discutir separadamente. Fora deles, o sistema é de Cramer e tem solução única, mesmo sem calcular a solução explicitamente.

## 5. Exemplo Resolvido Passo a Passo

Discuta o sistema $x + 2y = 3$, $2x + 4y = k$, conforme o valor de $k$.

Passo um: calcular o determinante principal: $D = \det \begin{bmatrix} 1 & 2 \\ 2 & 4 \end{bmatrix} = 4 - 4 = 0$. A Regra de Cramer não se aplica e não há solução única para nenhum valor de $k$, pois as retas são paralelas ou coincidentes.

Passo dois: olhar os auxiliares. $D_x = \det \begin{bmatrix} 3 & 2 \\ k & 4 \end{bmatrix} = 12 - 2k$ e $D_y = \det \begin{bmatrix} 1 & 3 \\ 2 & k \end{bmatrix} = k - 6$. Se $k \ne 6$, os auxiliares são diferentes de zero e o sistema é impossível: as retas são paralelas distintas.

Passo três: se $k = 6$, a segunda equação é o dobro da primeira, as retas coincidem e o sistema é possível e indeterminado, com infinitas soluções da forma $x = 3 - 2y$, para $y$ qualquer. A discussão está completa: impossível para $k \ne 6$, indeterminado para $k = 6$, nunca determinado.

## 6. Síntese e Estratégia de Prova

Em três por três, Cramer é organização: $D$ primeiro, auxiliares depois, conferência no fim. Na discussão, $D \ne 0$ decide pela solução única; $D = 0$ com algum auxiliar não nulo decide pela impossibilidade; e $D = 0$ com todos os auxiliares nulos pede escalonamento para separar o indeterminado do impossível. Guardar esse mapa de casos evita as duas conclusões precipitadas mais comuns do tema.

## Pontos-chave

- Em ordem três são quatro determinantes: $D$, $D_x$, $D_y$ e $D_z$, com $x = D_x/D$, $y = D_y/D$ e $z = D_z/D$ se $D \ne 0$.
- Calcule $D$ primeiro: se é zero, não há solução única e os auxiliares podem nem ser necessários.
- Se $D = 0$ e algum auxiliar é diferente de zero, o sistema é impossível.
- Se $D = 0$ e todos os auxiliares são zero, Cramer não decide: pode ser indeterminado ou impossível, e o escalonamento resolve.
- Geometricamente, $D \ne 0$ é retas concorrentes ou planos com um ponto comum; $D = 0$ é paralelismo.
- Com parâmetro, os valores que anulam $D$ são os casos especiais; fora deles, há solução única.

## Fontes

- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson; HAZZAN, Samuel. Fundamentos de Matemática Elementar: Sequências, Matrizes, Determinantes e Sistemas. São Paulo: Atual.
- BOLDRINI, José Luiz; COSTA, Sueli I. Rodrigues; FIGUEIREDO, Vera Lúcia; WETZLER, Henry G. Álgebra Linear. São Paulo: Harbra.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
