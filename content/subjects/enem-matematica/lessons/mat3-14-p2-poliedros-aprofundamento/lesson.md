# 14.2 - Poliedros (Aprofundamento)

## 1. Intuição e Cenário Real

Há sólidos que a humanidade admira há mais de dois mil anos: o tetraedro, o cubo, o octaedro, o dodecaedro e o icosaedro. Platão os associou aos elementos do universo, e Euclides encerrou os Elementos provando que não existe um sexto. São os **poliedros de Platão**, os sólidos mais simétricos possíveis: todas as faces são polígonos regulares congruentes e em cada vértice encontra-se o mesmo número de faces.

A pergunta natural é por que só cinco. A resposta está nos ângulos em torno de um vértice: para fechar um sólido convexo, a soma dos ângulos das faces que se encontram num vértice precisa ser menor que $360^\circ$, deixando uma falta que permite dobrar o papel para cima. Se a soma fosse exatamente $360^\circ$, as faces ficariam planas; se passasse disso, elas se sobreporiam. Essa única desigualdade limita todas as possibilidades.

![Diagrama de um octaedro regular, um dos poliedros de Platão](images/poliedros-aprofundamento.svg)

Nesta parte formalizamos as condições de Platão, montamos a tabela completa dos cinco sólidos com vértices, arestas e faces, deduzimos a soma dos ângulos de todas as faces e exploramos a dualidade entre cubo e octaedro e entre dodecaedro e icosaedro. Também combinamos as duas duplas contagens, faces e graus, para determinar poliedros descritos por condições simultâneas.

## 2. Fundamentos Básicos

Um poliedro convexo é **de Platão** quando satisfaz três condições: todas as faces têm o mesmo número de lados; de cada vértice parte o mesmo número de arestas; e vale a relação de Euler. Se, além disso, as faces são polígonos regulares congruentes e os ângulos poliédricos são congruentes, o poliedro é **regular**. Todo poliedro regular é de Platão, e cada classe de Platão corresponde a um único sólido regular, a menos de semelhança.

Seja $p$ o número de lados de cada face e $q$ o número de faces em cada vértice. A dupla contagem dá $pF = 2A$ e $qV = 2A$. Substituindo em Euler, obtemos uma relação só entre $p$ e $q$ que admite apenas cinco soluções inteiras com $p \geq 3$ e $q \geq 3$: faces triangulares com $q = 3$, $4$ ou $5$; faces quadrangulares com $q = 3$; e faces pentagonais com $q = 3$. São exatamente os cinco sólidos.

A leitura pelos ângulos confirma: o ângulo interno do triângulo equilátero é $60^\circ$, e cabem $3$, $4$ ou $5$ deles num vértice, somando $180^\circ$, $240^\circ$ ou $300^\circ$, sempre abaixo de $360^\circ$; seis triângulos somariam $360^\circ$ e ficariam planos. O quadrado tem $90^\circ$ e admite $3$ por vértice; o pentágono regular, $108^\circ$, admite $3$; o hexágono, $120^\circ$, já somaria $360^\circ$ com três, e polígonos maiores passam disso. Não há sexta possibilidade.

A tabela dos cinco sólidos é: tetraedro, $F = 4$, $V = 4$, $A = 6$; cubo ou hexaedro, $F = 6$, $V = 8$, $A = 12$; octaedro, $F = 8$, $V = 6$, $A = 12$; dodecaedro, $F = 12$, $V = 20$, $A = 30$; icosaedro, $F = 20$, $V = 12$, $A = 30$. Repare nos pares: cubo e octaedro trocam faces e vértices, assim como dodecaedro e icosaedro, mantendo as arestas. É a dualidade.

## 3. Aprofundamento Técnico e Mecanismos

A **soma dos ângulos de todas as faces** de um poliedro convexo depende só do número de vértices: $S = (V - 2) \cdot 360^\circ$. A dedução soma os ângulos internos de cada face, usando que uma face de $p$ lados contribui $(p - 2) \cdot 180^\circ$, e reorganiza a conta com a dupla contagem e Euler. Para o cubo, $S = 6 \cdot 360^\circ = 2160^\circ$, o que confere com $6$ faces de $360^\circ$ cada uma.

Essa fórmula resolve problemas inversos: se a soma dos ângulos das faces é $2880^\circ$, então $V - 2 = 8$ e $V = 10$ vértices, sem saber nada sobre as faces. Combinada com informações sobre tipos de faces, ela também determina quantas faces de cada tipo existem, porque cada face contribui com sua soma conhecida: triângulo $180^\circ$, quadrilátero $360^\circ$, pentágono $540^\circ$, hexágono $720^\circ$.

A dualidade merece atenção própria: ligando os centros das faces de um poliedro, obtemos seu dual, cujos vértices correspondem às faces do original e vice-versa, com o mesmo número de arestas. O dual do cubo é o octaedro, o do octaedro é o cubo, dodecaedro e icosaedro são duais entre si, e o tetraedro é dual de si mesmo. Questões que pedem o sólido obtido pelos centros das faces cobram exatamente essa troca.

Combinando as contagens, determinamos sólidos por condições duplas. Exemplo: poliedro convexo com faces triangulares e quadrangulares, $3$ arestas por vértice e $12$ vértices. Dos graus, $3 \cdot 12 = 2A$, logo $A = 18$; de Euler, $F = A - V + 2 = 8$ faces. Se $t$ são os triângulos e $q$ os quadriláteros, $t + q = 8$ e $3t + 4q = 36$, donde $q = 12$ e $t = -4$: impossível, ou seja, tais condições não se realizam. Reconhecer a impossibilidade também é resposta válida.

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM e nos vestibulares, os sólidos de Platão aparecem em dados especiais, cristais, moléculas e questões de contagem com soma de ângulos. A tabela dos cinco precisa estar na memória, porque a questão pode citar o icosaedro esperando que você saiba que são $20$ faces triangulares, $12$ vértices e $30$ arestas, sem fornecer esses números.

Pegadinhas frequentes: chamar de regular um poliedro que é só de Platão, com faces de mesmo número de lados mas não congruentes; supor que existe poliedro regular de faces hexagonais, quando três hexágonos já fecham $360^\circ$ no plano; e confundir a soma dos ângulos das faces, que envolve todas as faces, com a soma em torno de um vértice, que deve ser menor que $360^\circ$.

Outra armadilha é trocar vértices e faces do dodecaedro e do icosaedro, justamente os duais. Mnemônica: o nome conta as faces, dodeca são $12$ faces pentagonais e $20$ vértices; icosa são $20$ faces triangulares e $12$ vértices. E na soma dos ângulos, o fator é $(V - 2)$, com vértices, não com faces: trocar $V$ por $F$ é o erro mais comum da fórmula.

Vale ainda relacionar a falta angular com a curvatura do sólido: em cada vértice, a diferença entre $360^\circ$ e a soma dos ângulos das faces é o defeito angular, e somando os defeitos de todos os vértices de um poliedro convexo obtemos sempre $720^\circ$, qualquer que seja o sólido. No cubo, cada vértice tem defeito de $90^\circ$ e são $8$ vértices: total $720^\circ$. No tetraedro regular, cada vértice soma $180^\circ$ e tem defeito $180^\circ$, com $4$ vértices: novamente $720^\circ$. Esse teorema de Descartes é a versão angular da relação de Euler e mostra que a curvatura total de um sólido convexo é uma constante universal, ideia que reaparece na geometria das superfícies curvas.

## 5. Exemplo Resolvido Passo a Passo

Um poliedro convexo tem $20$ faces triangulares e de cada vértice partem $5$ arestas. Determine vértices, arestas e a soma dos ângulos de todas as faces, identificando o sólido.

Passo um: somando os lados das faces, $S = 20 \cdot 3 = 60$, logo $A = 30$ arestas. Passo dois: pela dupla contagem dos graus, $5V = 2A = 60$, donde $V = 12$ vértices, o que confere com Euler: $12 - 30 + 20 = 2$. Passo três: a soma dos ângulos das faces é $S = (V - 2) \cdot 360^\circ = 10 \cdot 360^\circ = 3600^\circ$, que também é $20$ faces triangulares de $180^\circ$. O sólido é o icosaedro regular, o de maior número de faces entre os de Platão.

## Pontos-chave

- Poliedro de Platão: faces com mesmo número de lados, mesmo número de arestas por vértice e relação de Euler.
- Regular: faces polígonos regulares congruentes e ângulos poliédricos congruentes; existem só cinco.
- Num vértice, a soma dos ângulos das faces é menor que $360^\circ$; isso limita $p$ e $q$ a cinco casos.
- Tabela: tetraedro $(4,6,4)$, cubo $(8,12,6)$, octaedro $(6,12,8)$, dodecaedro $(20,30,12)$, icosaedro $(12,30,20)$ em $(V,A,F)$.
- Soma dos ângulos de todas as faces: $S = (V - 2) \cdot 360^\circ$.
- Dualidade: cubo e octaedro, dodecaedro e icosaedro trocam $V$ e $F$; o tetraedro é autodual.

## Fontes

- DOLCE, Osvaldo; POMPEO, José Nicolau. Fundamentos de Matemática Elementar, volume 10: Geometria Espacial. São Paulo: Atual.
- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
