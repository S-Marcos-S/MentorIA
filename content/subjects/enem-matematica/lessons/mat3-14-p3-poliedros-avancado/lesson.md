# 14.3 - Poliedros (Avançado)

## 1. Intuição e Cenário Real

Até aqui, o mundo era convexo e perfeito. Mas uma rosquinha poliédrica, um cubo com um túnel atravessando, uma estrela de muitas pontas: esses sólidos também são poliedros, e neles a relação de Euler pode falhar ou mudar de valor. Entender quando $V - A + F$ vale $2$, quando vale $0$ e por quê é o que separa a memorização da compreensão topológica do tema.

A ideia-chave é o **gênero** do sólido, o número de furos que o atravessam. Sem furo, mesmo com reentrâncias, a característica $V - A + F$ continua $2$; com um furo, ela cai para $0$; com dois furos, para $-2$. Cada túnel subtrai $2$ do valor. É por isso que uma moldura poliédrica não obedece à conta do cubo, embora seja feita só de faces planas.

![Diagrama de um octaedro com diagonal destacada, representando contagens avançadas](images/poliedros-avancado.svg)

Nesta parte tratamos poliedros não convexos e eulerianos, sólidos com furo, o truncamento que gera novos sólidos a partir dos de Platão, os arquimedianos como a bola de futebol, e contagens inversas completas: dado um conjunto de condições sobre faces e graus, determinar o sólido ou provar que ele não existe. É o nível das questões mais difíceis de contagem.

## 2. Fundamentos Básicos

Um poliedro é **euleriano** quando satisfaz $V - A + F = 2$. Todo poliedro convexo é euleriano, mas a recíproca é falsa: um cubo com uma pirâmide escavada para dentro, formando uma reentrância, continua euleriano, embora não convexo. O que destrói a relação não é a reentrância, e sim o furo: um sólido em forma de moldura, com um túnel, tem $V - A + F = 0$.

A fórmula geral é $V - A + F = 2 - 2g$, onde $g$ é o gênero, o número de furos. Para $g = 0$, recuperamos Euler; para $g = 1$, o valor é $0$; para $g = 2$, é $-2$. Nas questões escolares, o caso importante é reconhecer o furo e não aplicar $2$ automaticamente. Se o enunciado descreve um túnel, uma argola ou uma moldura, ajuste a constante antes de qualquer conta.

O **truncamento** corta os vértices de um poliedro por planos, criando uma face nova em cada vértice cortado. Truncar o cubo em todos os vértices gera um sólido com as $6$ faces originais virando octógonos e $8$ faces triangulares novas, total $14$ faces. A contagem acompanha: cada corte substitui um vértice por uma face e acrescenta arestas e vértices de forma controlada, e Euler continua valendo, pois o sólido segue convexo e sem furo.

Os **sólidos arquimedianos** têm faces de dois ou mais tipos de polígonos regulares e vértices todos iguais. A bola de futebol, com $12$ pentágonos e $20$ hexágonos e $2$ hexágonos e $1$ pentágono por vértice, é o icosaedro truncado. Contar seus elementos usa exatamente o ferramental das partes anteriores: lados somados, metade para arestas, Euler para vértices, graus para conferir.

## 3. Aprofundamento Técnico e Mecanismos

Contagens inversas combinam três equações: a das faces, somando lados; a dos graus, somando arestas por vértice; e Euler. Com tipos de faces desconhecidos em quantidade, montamos um sistema. Por exemplo, um poliedro com faces triangulares e quadrangulares, $3$ arestas por vértice e $10$ vértices: dos graus, $A = 15$; de Euler, $F = 7$; chamando $t$ e $q$ as quantidades, $t + q = 7$ e $3t + 4q = 30$, donde $q = 9$ e $t = -2$: impossível. Condições aparentemente razoáveis podem não se realizar.

Outra técnica avançada é contar diagonais e segmentos entre vértices. Num poliedro com $V$ vértices, o número de pares de vértices é $\dfrac{V(V-1)}{2}$; subtraindo as $A$ arestas, obtemos os segmentos que ligam vértices não vizinhos, que incluem diagonais das faces e diagonais internas do sólido. Separar umas das outras exige contar as diagonais de cada face e descontá-las, cuidado clássico em questões de octaedro e cubo.

A soma dos ângulos das faces continua valendo para todo poliedro convexo, $S = (V - 2) \cdot 360^\circ$, e combinada com os tipos de faces determina quantidades. Se um poliedro convexo tem faces triangulares e pentagonais, $12$ faces ao todo e soma de ângulos $4320^\circ$, então $180t + 540(12 - t) = 4320$ fornece $t = 6$ triângulos e $6$ pentágonos. Três fontes de equações, faces, graus e ângulos, resolvem quase qualquer descrição.

Por fim, a planificação avançada: contar quantas planificações distintas tem um sólido, ou decidir quais figuras planas fecham um cubo, exige imaginar dobraduras e identificar vértices que se encontram. O critério prático para o cubo é conhecido: a figura de $6$ quadrados fecha o cubo se não tiver fileira de $5$ nem o padrão em cruz dupla; são $11$ planificações distintas. Questões de embalagem cobram esse reconhecimento visual.

## 4. Como o ENEM Cobra e Pegadinhas

Nas provas mais difíceis, o poliedro vem descrito por condições simultâneas e a pergunta é o número de faces de um tipo, ou mesmo se o sólido existe. O caminho é sempre traduzir cada condição em equação: tipos de faces viram soma de lados, arestas por vértice viram soma de graus, e Euler fecha o sistema. Quem tenta adivinhar o sólido pelo nome costuma errar quando ele não é nenhum dos famosos.

Pegadinhas deste nível: aplicar Euler com constante $2$ em sólido com furo; esquecer que truncar cria faces novas e transforma as antigas, mudando o número de lados delas; contar diagonais internas incluindo as das faces; e aceitar soluções com quantidades negativas ou fracionárias de faces, que na verdade provam impossibilidade.

Também é comum o enunciado dar a soma dos ângulos das faces esperando o uso de $S = (V - 2) \cdot 360^\circ$ para achar vértices, e só então pedir arestas via Euler. São dois passos encadeados, e pular o primeiro deixa o problema sem entrada. Organize a resolução escrevendo o que cada dado fornece antes de calcular qualquer número.

Um exemplo concreto de sólido com furo ajuda a fixar a constante corrigida: imagine um bloco em forma de moldura quadrada, como um quadro com espessura. Contando com cuidado, ele tem $16$ vértices, $32$ arestas e $16$ faces, e de fato $16 - 32 + 16 = 0$, como manda o gênero um. Se alguém aplicasse Euler com constante $2$, concluiria um número errado de arestas e ainda acharia a conta coerente. Por isso, antes de qualquer contagem, a primeira pergunta diante de um sólido descrito é topológica: ele tem furo? A resposta decide a constante, e só depois entram faces, lados e graus. Essa ordem de leitura, primeiro a forma global, depois os detalhes, é o hábito que separa resoluções seguras de contas bem-feitas sobre o modelo errado.

## 5. Exemplo Resolvido Passo a Passo

Um poliedro convexo tem faces triangulares e quadrangulares, de cada vértice partem $3$ arestas e o número de vértices é $12$. Determine quantas faces de cada tipo ele tem e a soma dos ângulos de todas as faces.

Passo um: pela dupla contagem dos graus, $3 \cdot 12 = 2A$, logo $A = 18$ arestas. Passo dois: por Euler, $F = A - V + 2 = 18 - 12 + 2 = 8$ faces. Passo três: chamando $t$ os triângulos e $q$ os quadriláteros, $t + q = 8$ e, somando os lados, $3t + 4q = 2A = 36$. Resolvendo, $q = 12$ e $t = -4$, quantidade negativa: as condições são impossíveis e tal poliedro não existe. A lição é que o sistema não só calcula, ele também julga a existência do sólido descrito.

## Pontos-chave

- Euleriano: $V - A + F = 2$; todo convexo é euleriano, mas há eulerianos não convexos com reentrâncias.
- Com $g$ furos, $V - A + F = 2 - 2g$; um túnel faz o valor cair para $0$.
- Truncar vértices cria uma face nova por corte e altera as faces vizinhas; Euler continua valendo.
- Arquimedianos: faces regulares de tipos diferentes e vértices iguais; a bola de futebol é o icosaedro truncado.
- Três equações resolvem contagens: soma de lados das faces, soma de graus e Euler.
- Quantidade negativa ou fracionária de faces prova que o sólido descrito não existe.

## Fontes

- DOLCE, Osvaldo; POMPEO, José Nicolau. Fundamentos de Matemática Elementar, volume 10: Geometria Espacial. São Paulo: Atual.
- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
