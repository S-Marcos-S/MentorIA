# 14.1 - Poliedros (Fundamentos)

## 1. Intuição e Cenário Real

Um dado, uma caixa de sapato, uma bola de futebol costurada em pentágonos e hexágonos, um cristal de quartzo: todos esses objetos têm em comum serem limitados por superfícies planas que se encontram em segmentos de reta. São os **poliedros**, os sólidos de faces planas da geometria espacial. Diferente da esfera, do cilindro e do cone, que têm superfícies curvas, o poliedro é feito só de polígonos, e é exatamente essa simplicidade que permite contar seus elementos e descobrir relações surpreendentes entre eles.

A surpresa central é que vértices, arestas e faces não variam livremente: num poliedro convexo, eles obedecem sempre a $V - A + F = 2$, a **relação de Euler**. Um cubo tem $8$ vértices, $12$ arestas e $6$ faces, e de fato $8 - 12 + 6 = 2$. Uma pirâmide de base quadrada tem $5$ vértices, $8$ arestas e $5$ faces: $5 - 8 + 5 = 2$. Saber uma dessas quantidades permite descobrir outra sem desenhar o sólido inteiro, e é isso que as questões exploram.

![Diagrama de um octaedro com vértices, arestas e faces destacados](images/poliedros-fundamentos.svg)

Nesta parte definimos poliedro e seus três elementos, distinguimos convexo de não convexo, aprendemos a nomenclatura pelo número de faces e dominamos a contagem que alimenta a relação de Euler: somar os lados de todas as faces e dividir por dois para obter as arestas. Com esse ferramental, qualquer enunciado que descreva as faces de um sólido vira uma conta curta e segura.

## 2. Fundamentos Básicos

Um **poliedro** é um sólido limitado por um número finito de polígonos planos, chamados **faces**, dispostos de modo que cada lado de um polígono é lado comum a exatamente dois polígonos, e dois polígonos vizinhos não estão no mesmo plano. Os lados dos polígonos são as **arestas** do poliedro, e os vértices dos polígonos são os **vértices** do poliedro. Em cada vértice encontram-se pelo menos três arestas e três faces, formando um ângulo poliédrico.

O poliedro é **convexo** quando, para quaisquer dois pontos do sólido, o segmento que os liga está inteiramente contido nele; equivalentemente, o plano de cada face deixa o sólido todo de um só lado. Se existe um segmento entre dois pontos do sólido que sai dele, o poliedro é **não convexo** ou côncavo, como uma estrela tridimensional ou um cubo com uma cavidade. A relação de Euler, na forma $V - A + F = 2$, vale para todo poliedro convexo.

A nomenclatura segue o número de faces, com prefixos gregos: tetraedro tem $4$ faces, pentaedro $5$, hexaedro $6$, heptaedro $7$, octaedro $8$, decaedro $10$, dodecaedro $12$ e icosaedro $20$ faces. Atenção: o nome diz quantas faces há, mas não a forma delas. Um hexaedro pode ser um cubo, um paralelepípedo ou uma pirâmide de base pentagonal; quem decide as demais contagens é a descrição das faces, não o nome.

A contagem de arestas a partir das faces usa um truque de dupla contagem: somando os lados de todas as faces, cada aresta é contada exatamente duas vezes, porque pertence a duas faces. Logo, se as faces têm ao todo $S$ lados, o número de arestas é $A = \dfrac{S}{2}$. Por exemplo, um poliedro com $6$ faces quadrangulares tem $S = 6 \cdot 4 = 24$ lados contados, portanto $A = 12$ arestas, como no cubo.

## 3. Aprofundamento Técnico e Mecanismos

Combinando a dupla contagem com Euler, resolvemos os problemas clássicos. Dado um poliedro convexo com $10$ faces triangulares e $6$ faces quadrangulares, temos $F = 16$ faces e $S = 10 \cdot 3 + 6 \cdot 4 = 54$, donde $A = 27$ arestas. Euler fornece $V = A - F + 2 = 27 - 16 + 2 = 13$ vértices. O roteiro é sempre o mesmo: contar faces, somar lados, dividir por dois, aplicar Euler.

Também é possível contar vértices pela soma dos graus: somando, em cada vértice, quantas arestas dele partem, cada aresta é contada duas vezes, uma em cada extremidade. Se em todos os vértices partem $3$ arestas, então $3V = 2A$. Essa segunda dupla contagem, combinada com a das faces e com Euler, permite determinar completamente um poliedro descrito apenas por tipos de faces e pelo número de arestas por vértice, situação frequente em questões mais elaboradas.

Vale registrar os exemplos fundamentais e suas contagens. O tetraedro, pirâmide de base triangular, tem $V = 4$, $A = 6$ e $F = 4$. O cubo tem $V = 8$, $A = 12$ e $F = 6$. O octaedro regular tem $V = 6$, $A = 12$ e $F = 8$. O prisma triangular tem $V = 6$, $A = 9$ e $F = 5$. Conferir $V - A + F = 2$ em cada um é um bom teste de sanidade antes de usar os números em qualquer cálculo posterior.

Por fim, a planificação: abrir o poliedro sobre o plano, cortando algumas arestas, produz uma figura plana formada pelas faces. Contar faces na planificação é fácil, mas vértices e arestas do desenho plano não coincidem com os do sólido, porque pontos separados no papel podem ser o mesmo vértice depois da dobradura. Questões de planificação cobram exatamente essa identificação: imaginar o fechamento e reconhecer quais vértices se encontram.

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM, poliedros aparecem em embalagens, dados, cristais, bolas de futebol e estruturas arquitetônicas. A questão típica descreve as faces, por exemplo tantas faces pentagonais e tantas hexagonais, e pede vértices ou arestas. Quem monta o roteiro faces, lados, metade, Euler resolve em menos de um minuto; quem tenta desenhar o sólido perde tempo e ainda corre o risco de contar errado.

As pegadinhas principais são três. Primeira: esquecer de dividir por dois na soma dos lados, tratando cada lado de face como aresta distinta. Segunda: aplicar Euler a um sólido não convexo com furo, situação em que a relação muda, como veremos na parte avançada. Terceira: confundir o nome do poliedro com sua forma, supondo, por exemplo, que todo hexaedro é um cubo ou que todo octaedro é regular.

Outra armadilha é contar vértices na planificação ou na figura em perspectiva sem identificar os pontos escondidos atrás do sólido. Num desenho de cubo, há vértices ocultos que também contam. E quando o enunciado diz que de cada vértice partem tantas arestas, isso é um dado para a dupla contagem dos graus, não um detalhe decorativo: sem ele, o problema pode ter mais de uma solução.

Um exercício de fixação que vale repetir mentalmente é reconstruir a tabela dos sólidos mais simples sem olhar: tetraedro, cubo, octaedro, prisma triangular e pirâmide quadrangular, conferindo Euler em cada linha. Essa tabela funciona como repertório de conferência: quando uma questão descreve um sólido desconhecido e a conta devolve números iguais aos de um sólido conhecido, provavelmente é ele disfarçado, e qualquer propriedade adicional dele pode ser usada com segurança. Também vale treinar o caminho inverso, partindo de vértices e arestas para achar faces, porque o enunciado nem sempre entrega as quantidades na ordem do roteiro.

## 5. Exemplo Resolvido Passo a Passo

Um poliedro convexo tem $12$ faces pentagonais e $20$ faces hexagonais, como a bola de futebol clássica. Determine o número de arestas e de vértices desse poliedro, seguindo o roteiro completo da contagem.

Passo um: o número de faces é $F = 12 + 20 = 32$. Passo dois: somando os lados de todas as faces, $S = 12 \cdot 5 + 20 \cdot 6 = 60 + 120 = 180$. Como cada aresta pertence a duas faces, $A = \dfrac{180}{2} = 90$ arestas. Passo três: pela relação de Euler, $V = A - F + 2 = 90 - 32 + 2 = 60$ vértices. Resultado: $90$ arestas e $60$ vértices, exatamente os números do fulereno e da bola de futebol.

## Pontos-chave

- Poliedro: sólido limitado por polígonos planos; faces, arestas e vértices são seus elementos.
- Convexo: o segmento entre dois pontos do sólido fica dentro dele; o plano de cada face deixa o sólido de um só lado.
- Relação de Euler para poliedro convexo: $V - A + F = 2$.
- Somando os lados de todas as faces, cada aresta conta duas vezes: $A = \dfrac{S}{2}$.
- Somando os graus dos vértices, cada aresta conta duas vezes; se partem $3$ arestas de cada vértice, $3V = 2A$.
- O nome indica o número de faces: tetraedro $4$, hexaedro $6$, octaedro $8$, dodecaedro $12$, icosaedro $20$.

## Fontes

- DOLCE, Osvaldo; POMPEO, José Nicolau. Fundamentos de Matemática Elementar, volume 10: Geometria Espacial. São Paulo: Atual.
- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
