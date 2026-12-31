# Aula em Voz — 14.3 - Poliedros (Avançado)

- Matéria: Matemática
- Tema: Poliedros
- Formato: Aula em voz narrada (voz única)
- Duração estimada: 6 minutos

## Roteiro / transcrição

Até aqui, o mundo era convexo e perfeito. Mas uma moldura poliédrica, um cubo com um túnel atravessando, uma estrela de muitas pontas também são poliedros, e neles a relação de Euler pode mudar de valor.

A ideia-chave é o gênero: o número de furos que atravessam o sólido. Sem furo, vértices menos arestas mais faces vale dois. Com um furo, cai para zero. Com dois furos, para menos dois. Cada túnel subtrai dois.

Um poliedro é euleriano quando satisfaz a relação com valor dois. Todo convexo é euleriano, mas a recíproca é falsa: um cubo com uma cavidade para dentro continua euleriano, embora não seja convexo.

O que destrói a relação não é a reentrância, é o furo. Se o enunciado descreve túnel, argola ou moldura, ajuste a constante antes de qualquer conta. Aplicar o dois automaticamente é o erro que a questão espera.

A fórmula geral: vértices menos arestas mais faces igual a dois menos duas vezes o gênero. Nas provas escolares, o caso importante é reconhecer o furo e corrigir a constante; o resto da contagem segue igual.

Outra operação importante é o truncamento: cortar os vértices por planos cria uma face nova em cada corte. Truncar o cubo gera seis octógonos onde eram as faces e oito triângulos novos, quatorze faces ao todo.

A bola de futebol nasce assim: é o icosaedro truncado, com doze pentágonos e vinte hexágonos. Sólidos com faces regulares de tipos diferentes e vértices todos iguais são os arquimedianos, e a contagem deles usa o mesmo ferramental.

Nas contagens inversas, combinamos três equações: soma dos lados das faces, soma dos graus dos vértices e Euler. Cada condição do enunciado vira uma equação, e o sistema entrega as quantidades desconhecidas.

Às vezes o sistema devolve quantidade negativa de faces. Isso não é erro de conta: é a prova de que o sólido descrito não existe. Reconhecer a impossibilidade é parte da resposta, e as questões difíceis cobram exatamente isso.

Também dá para contar segmentos entre vértices: o total de pares é vértices vezes vértices menos um, dividido por dois. Subtraindo as arestas, sobram diagonais das faces e diagonais internas, que precisam ser separadas com cuidado.

A soma dos ângulos das faces continua valendo no convexo e vira mais uma fonte de equação. Triângulo contribui cento e oitenta graus, pentágono quinhentos e quarenta; combinando com o total de faces, descobrimos quantas há de cada tipo.

Na planificação avançada, a pergunta é quais figuras de seis quadrados fecham um cubo. São onze planificações distintas, e os padrões proibidos são a fileira de cinco e a cruz dupla. Questões de embalagem cobram esse reconhecimento visual.

Nas provas mais difíceis, o poliedro vem descrito por condições simultâneas, e tentar adivinhar o sólido pelo nome costuma falhar. Traduza cada condição em equação e deixe o sistema decidir, inclusive sobre a existência dele.

Pegadinhas deste nível: Euler com constante dois em sólido com furo; esquecer que truncar muda o número de lados das faces antigas; contar diagonais internas incluindo as das faces; aceitar fração de face como resposta.

Também é comum darem a soma dos ângulos das faces para você achar os vértices primeiro, e só depois as arestas por Euler. São dois passos encadeados. Escreva o que cada dado fornece antes de calcular qualquer número.

Exemplo: faces triangulares e quadrangulares, três arestas por vértice, doze vértices. Pelos graus, dezoito arestas. Por Euler, oito faces. Montando o sistema, os quadriláteros seriam doze e os triângulos, menos quatro.

Quantidade negativa de faces significa que as condições são impossíveis: tal poliedro não existe. O sistema não só calcula quantidades, ele julga se a descrição do enunciado pode corresponder a um sólido real.

Com isso fechamos os poliedros em geral. Nas próximas aulas, dois deles ganham capítulos próprios: os prismas, com bases paralelas, e as pirâmides, com um vértice e faces triangulares. A contagem de hoje vira conferência rápida.

Guarde o mapa: convexo ou com reentrância, Euler vale dois; com furo, ajuste pelo gênero; truncamento cria faces; e três equações, lados, graus e Euler, resolvem qualquer descrição completa de um poliedro.

Teste rápido: um sólido poliédrico em forma de moldura, com um túnel, tem dezesseis vértices e dezesseis faces. Quantas arestas? Com um furo, o valor é zero: arestas igual a dezesseis mais dezesseis, trinta e duas.
