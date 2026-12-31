# 29.3 - Estudo Analítico da Reta (Avançado)

## 1. Intuição e Cenário Real

Uma mesma reta admite várias descrições, e cada uma ilumina um aspecto: onde ela cruza os eixos, como um ponto se move sobre ela ao longo do tempo, ou de que lado dela um ponto se encontra. Escolher a descrição certa para cada problema é a habilidade avançada deste tema, porque a forma errada transforma uma conta simples numa conta longa e sujeita a erro.

Pense num drone voando em linha reta com velocidade constante: sua posição a cada instante é o ponto inicial mais o deslocamento acumulado, e isso é uma equação paramétrica. Pense numa cerca dividindo um terreno: ela separa o plano em dois semiplanos, e o sinal da equação diz de que lado cada ponto está. São duas leituras da mesma reta, movimento e divisão.

![Diagrama de estudo analítico da reta com os elementos principais da aula](images/estudo-analitico-reta-avancado.svg)

Nesta parte final do estudo da reta, reunimos a forma segmentária, a paramétrica, o feixe de retas por um ponto, as bissetrizes como lugar dos pontos equidistantes, os semiplanos definidos por inequações e a mediatriz. Fechamos com a reflexão, técnica que resolve problemas de menor caminho encostando numa reta, clássico de otimização geométrica.

## 2. Fundamentos Básicos

Quando uma reta cruza o eixo $x$ em $(p, 0)$ e o eixo $y$ em $(0, q)$, com $p$ e $q$ não nulos, sua equação segmentária é $\dfrac{x}{p} + \dfrac{y}{q} = 1$. Ela entrega os dois interceptos de imediato e é ideal para esboçar a reta e para problemas em que os cruzamentos com os eixos são os dados principais, como áreas de triângulos formados com a origem.

A forma paramétrica descreve a reta como movimento: $x = x_0 + at$ e $y = y_0 + bt$, em que $(x_0, y_0)$ é um ponto da reta, $(a, b)$ é um vetor diretor e $t$ é o parâmetro, que pode ser lido como tempo. Cada valor de $t$ entrega um ponto da reta, e eliminar o parâmetro entre as duas equações devolve a forma geral ou a reduzida correspondente.

O feixe de retas por um ponto fixo $P_0 = (x_0, y_0)$ é a família $y - y_0 = m(x - x_0)$ com $m$ variando, acrescida da vertical $x = x_0$. Impor uma condição adicional, como passar por outro ponto, ser paralela a uma direção ou distar certa medida da origem, seleciona uma ou duas retas do feixe. É a estrutura por trás dos problemas de tangente e de distância prescrita.

A inequação $ax + by + c > 0$ descreve um semiplano aberto: todos os pontos de um dos lados da reta $ax + by + c = 0$. Para saber qual lado, basta testar um ponto conhecido, em geral a origem, quando ela não está sobre a reta. Sistemas de inequações lineares descrevem regiões poligonais, base da programação linear e de problemas de viabilidade com restrições.

[[interactive:int-1]]

## 3. Aprofundamento Técnico e Mecanismos

O lugar geométrico dos pontos equidistantes de duas retas concorrentes é o par de bissetrizes dos ângulos que elas formam, duas retas perpendiculares entre si. Igualando as distâncias com sinais, $\dfrac{a_1x + b_1y + c_1}{\sqrt{a_1^2 + b_1^2}} = \pm\dfrac{a_2x + b_2y + c_2}{\sqrt{a_2^2 + b_2^2}}$, obtemos as duas bissetrizes de uma só vez. O sinal positivo dá uma, o negativo dá a outra, e esquecer uma delas é perder metade da resposta.

A mediatriz de um segmento $AB$ é o lugar dos pontos equidistantes de $A$ e de $B$, e também é uma reta: perpendicular ao segmento e passando pelo seu ponto médio. Igualar os quadrados das distâncias, $(x - x_A)^2 + (y - y_A)^2 = (x - x_B)^2 + (y - y_B)^2$, cancela os termos quadráticos e deixa uma equação linear, a equação da mediatriz, sem precisar de coeficiente angular.

O ponto simétrico de $P$ em relação a uma reta se obtém projetando $P$ ortogonalmente sobre ela e dobrando o segmento: se $H$ é a projeção, o simétrico é $P' = 2H - P$. A reflexão preserva distâncias e ângulos, e é a chave dos problemas de menor percurso com parada numa reta, como ir de uma casa ao rio e depois a outra casa minimizando o caminho total.

Nesse problema clássico, reflete-se um dos pontos em relação à reta do rio e liga-se o refletido ao outro ponto por um segmento reto: o cruzamento com a reta é o ponto ótimo de parada. A justificativa é que o caminho quebrado tem o mesmo comprimento que o segmento até o refletido, e o segmento reto é o menor caminho possível entre dois pontos.

Também vale registrar a distância entre retas paralelas pela forma geral normalizada: se as retas são $ax + by + c_1 = 0$ e $ax + by + c_2 = 0$, com os mesmos $a$ e $b$, a distância é $\dfrac{|c_1 - c_2|}{\sqrt{a^2 + b^2}}$. Antes de usar, é preciso igualar os coeficientes das duas equações, multiplicando uma delas se necessário, sob pena de medir com escalas diferentes.

[[interactive:int-2]]

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM, a forma paramétrica aparece como posição em função do tempo, e a segmentária, em gráficos que cruzam os eixos em valores marcados. Semiplanos surgem em regiões de viabilidade, como combinações de produtos sob restrições de orçamento e de matéria-prima. Reconhecer qual forma o enunciado está usando é o primeiro passo, antes de qualquer conta.

As pegadinhas: usar a forma segmentária quando a reta passa pela origem ou é paralela a um eixo, casos em que um intercepto não existe ou é zero; esquecer a reta vertical ao varrer um feixe pelo coeficiente angular; e entregar só uma bissetriz quando o lugar geométrico pede as duas. Cada uma dessas omissões corresponde a uma alternativa incompleta na prova.

Outra armadilha é tratar o parâmetro $t$ como se fosse a abscissa: em $x = x_0 + at$, o ponto correspondente a $t = 1$ não é necessariamente o de abscissa um. Para achar onde a trajetória cruza um eixo ou atinge certa posição, resolve-se a equação paramétrica correspondente e substitui-se o valor de $t$ na outra coordenada, sempre nessa ordem.

Em problemas de menor caminho, a tentação é parar no ponto médio ou no pé da perpendicular de um dos pontos, mas o ótimo é o cruzamento dado pela reflexão. Sem refletir, qualquer chute de ponto de parada entrega um percurso maior que o mínimo, e as alternativas costumam incluir exatamente esses valores maiores para quem não usa a técnica.

Um último cuidado envolve a leitura de regiões em gráficos de restrições: a fronteira pertence à região quando a inequação é do tipo maior ou igual, e fica de fora quando é estrita. Em problemas de otimização, o melhor valor costuma ocorrer num vértice da região viável, interseção de duas retas de fronteira, o que conecta semiplanos, sistemas lineares e a busca por máximos e mínimos sob restrições.

## 5. Exemplo Resolvido Passo a Passo

Uma reta cruza os eixos em $(4, 0)$ e $(0, 3)$. Escreva suas equações segmentária, geral e paramétrica, e a área do triângulo que ela forma com os eixos. Passo um: a segmentária é $\dfrac{x}{4} + \dfrac{y}{3} = 1$, pois os interceptos são $p = 4$ e $q = 3$, lidos diretamente dos pontos dados no enunciado.

Passo dois: multiplicando por $12$, obtemos a forma geral $3x + 4y - 12 = 0$, da qual lemos coeficiente angular $-\dfrac{3}{4}$ e vetor normal $(3, 4)$. Para a paramétrica, tomamos o ponto $(4, 0)$ e o vetor diretor $(-4, 3)$, que aponta de um intercepto ao outro: $x = 4 - 4t$ e $y = 3t$, com $t = 0$ num intercepto e $t = 1$ no outro.

Passo três: o triângulo com os eixos tem catetos $4$ e $3$, logo área $\dfrac{4 \cdot 3}{2} = 6$. A hipotenusa, que é o segmento da reta entre os interceptos, mede $5$, pelo triângulo $3$-$4$-$5$. Conferindo um ponto da paramétrica, $t = \dfrac{1}{2}$ dá $(2, \dfrac{3}{2})$, que satisfaz $3 \cdot 2 + 4 \cdot \dfrac{3}{2} = 12$, como devia ser.

[[interactive:int-3]]

## Pontos-chave

- Segmentária $\dfrac{x}{p} + \dfrac{y}{q} = 1$: interceptos $p$ e $q$ lidos de imediato.
- Paramétrica: ponto mais $t$ vezes o vetor diretor; eliminar $t$ devolve a forma geral.
- Feixe por um ponto: variar $m$ em $y - y_0 = m(x - x_0)$, sem esquecer a vertical.
- Equidistante de duas retas: as duas bissetrizes, obtidas igualando distâncias com sinais.
- Semiplano é o sinal da equação; testar um ponto decide qual lado é qual.

## Fontes

- IEZZI, Gelson. Fundamentos de Matemática Elementar, volume 7: Geometria Analítica. São Paulo: Atual.
- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- LIMA, Elon Lages. Coordenadas no Plano. Rio de Janeiro: Sociedade Brasileira de Matemática.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
