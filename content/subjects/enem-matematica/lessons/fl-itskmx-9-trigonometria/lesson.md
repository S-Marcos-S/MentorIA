# 13 - Trigonometria

## 1. Intuição e Cenário Real

Medir o que não se alcança é uma das ideias mais antigas e úteis da Matemática. Como saber a altura de um prédio sem subir nele, a largura de um rio sem atravessá-lo ou a distância até uma estrela sem viajar até lá? A resposta está em observar ângulos e relacioná-los com comprimentos conhecidos. É exatamente isso que a trigonometria faz: ela transforma uma inclinação, que é fácil de medir com um instrumento simples, em uma distância ou altura, que muitas vezes é impossível medir diretamente.

Imagine que você está a certa distância de um poste e olha para o topo dele, formando um ângulo com o solo. Conhecendo a distância até a base e esse ângulo, você calcula a altura sem encostar no poste. O mesmo raciocínio serve para rampas, telhados, escadas, sombras, navegação, topografia e fenômenos que se repetem, como marés e ondas sonoras.

A palavra trigonometria vem do grego e significa medida dos triângulos. Mas o assunto vai além: ao girar um ponto em torno de um círculo, surgem as funções seno e cosseno, que descrevem qualquer movimento periódico. Por isso, no ENEM, o tema aparece em problemas de alturas e distâncias e em gráficos de fenômenos cíclicos, como o nível da água em um porto. Dominar razões no triângulo retângulo, ângulos notáveis, ciclo trigonométrico e leis dos senos e dos cossenos cobre praticamente tudo o que a prova cobra.

## 2. Fundamentos Básicos

O ponto de partida é o **triângulo retângulo**, aquele que possui um ângulo de 90°. O lado oposto ao ângulo reto é a **hipotenusa**, sempre o maior lado. Os outros dois lados são os **catetos**. Em relação a um ângulo agudo escolhido, um cateto fica de frente para ele, o **cateto oposto**, e o outro fica ao lado dele, o **cateto adjacente**. Atenção: oposto e adjacente dependem do ângulo de referência; ao trocar o ângulo, os papéis dos catetos também trocam.

Com esses elementos, definem-se três **razões trigonométricas**. O **seno** de um ângulo é a razão entre o cateto oposto e a hipotenusa. O **cosseno** é a razão entre o cateto adjacente e a hipotenusa. A **tangente** é a razão entre o cateto oposto e o cateto adjacente, e também pode ser escrita como seno dividido pelo cosseno. Um mnemônico conhecido é SOH-CAH-TOA.

Essas razões dependem apenas do ângulo, não do tamanho do triângulo, porque triângulos retângulos com o mesmo ângulo agudo são semelhantes. Medindo um ângulo e um lado, descobrimos os demais por proporção.

Alguns ângulos aparecem tanto que seus valores devem ser conhecidos de memória: os **ângulos notáveis** de 30°, 45° e 60°. Para 30°, o seno vale 1/2, o cosseno vale √3/2 e a tangente vale √3/3. Para 45°, seno e cosseno valem √2/2 e a tangente vale 1. Para 60°, o seno vale √3/2, o cosseno vale 1/2 e a tangente vale √3. Note a simetria: o seno de 30° é igual ao cosseno de 60°, e o seno de 60° é igual ao cosseno de 30°, porque 30° e 60° são ângulos complementares, isto é, somam 90°.

Também é essencial converter entre graus e **radianos**, a unidade natural para medir ângulos em funções. Um radiano é o ângulo cujo arco tem comprimento igual ao raio da circunferência. A volta completa mede 360°, ou 2π radianos; meia volta mede 180°, ou π radianos; um quarto de volta mede 90°, ou π/2 radianos. Daí vêm as conversões clássicas: 30° corresponde a π/6, 45° a π/4 e 60° a π/3. Para converter, basta usar a proporção com 180° igual a π radianos.

## 3. Aprofundamento Técnico e Mecanismos

Para ângulos maiores que 90°, o triângulo retângulo já não basta. A solução é o **ciclo trigonométrico**: uma circunferência de raio 1 centrada na origem do plano cartesiano. Cada ângulo marca um ponto sobre essa circunferência, contando a partir do eixo horizontal positivo, no sentido anti-horário. A coordenada horizontal desse ponto é o cosseno do ângulo, e a coordenada vertical é o seno. Como o raio vale 1, seno e cosseno ficam sempre entre −1 e 1.

![Ciclo trigonométrico com os quatro quadrantes, os sinais de seno e cosseno e os ângulos notáveis](images/ciclo-trigonometrico.webp)

O ciclo se divide em quatro **quadrantes**, e os sinais de seno e cosseno seguem a posição do ponto. No primeiro quadrante, entre 0° e 90°, seno e cosseno são positivos. No segundo, entre 90° e 180°, o seno continua positivo, mas o cosseno fica negativo, pois o ponto está à esquerda da origem. No terceiro, entre 180° e 270°, ambos são negativos. No quarto, entre 270° e 360°, o seno é negativo e o cosseno volta a ser positivo. Como a tangente é seno sobre cosseno, ela é positiva no primeiro e no terceiro quadrantes, e negativa no segundo e no quarto. Um resumo rápido: o seno é positivo na metade de cima do ciclo, e o cosseno é positivo na metade da direita.

Desse desenho nasce a **relação fundamental da trigonometria**: sen²θ + cos²θ = 1, válida para qualquer ângulo θ. Ela nada mais é do que o teorema de Pitágoras aplicado ao triângulo de hipotenusa 1 formado dentro do ciclo. Com ela, conhecendo o seno de um ângulo e o quadrante em que ele está, é possível descobrir o cosseno, e vice-versa, cuidando sempre do sinal.

Ao girar o ponto pelo ciclo e registrar sua altura, obtemos o gráfico da função seno: uma onda suave chamada **senoide**, que sobe até 1, desce até −1 e se repete a cada volta. O **período** de seno e cosseno é 2π; o da tangente é π. Em modelos como f(x) = A + B · sen(kx), A desloca a onda para cima ou para baixo, B é a **amplitude**, metade da distância entre máximo e mínimo, e k controla a rapidez da repetição: o período passa a ser 2π dividido por k. Esse formato descreve marés, rodas-gigantes e pressão sonora.

Quando o triângulo não é retângulo, entram duas ferramentas gerais. A **lei dos senos** afirma que, em qualquer triângulo, cada lado dividido pelo seno do ângulo oposto a ele resulta sempre no mesmo valor: a/sen A = b/sen B = c/sen C. Ela é ideal quando conhecemos dois ângulos e um lado, ou dois lados e um ângulo oposto a um deles. Já a **lei dos cossenos** relaciona um lado com os outros dois e o cosseno do ângulo entre eles: a² = b² + c² − 2 · b · c · cos A. Ela generaliza o teorema de Pitágoras: quando o ângulo A vale 90°, o cosseno é zero e a fórmula se reduz à de Pitágoras. A lei dos cossenos é a escolha certa quando conhecemos dois lados e o ângulo entre eles, ou os três lados e queremos um ângulo.

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM, a trigonometria raramente aparece como conta isolada. Ela vem em situações reais: altura de um prédio estimada pela sombra, inclinação de uma rampa, distância entre pontos separados por um lago, nível da maré em função do tempo ou altura numa roda-gigante. O primeiro passo é desenhar a situação, identificar o triângulo, marcar o ângulo e decidir qual razão liga o conhecido ao procurado.

A pegadinha mais comum é confundir cateto oposto com adjacente ao trocar o ângulo de referência. Outra é esquecer de somar a altura dos olhos do observador ou do instrumento de medição ao resultado final: a trigonometria fornece a altura acima da linha de visão, não a altura total do objeto. Também é frequente a prova fornecer o ângulo de depressão, medido de cima para baixo, que é igual ao ângulo de elevação visto de baixo, por serem ângulos alternos internos entre paralelas.

Nos problemas com ciclo e funções, as armadilhas são o sinal no quadrante errado, a conversão entre graus e radianos invertida e a leitura do período no gráfico. Em modelos de maré, o máximo é A + B e o mínimo é A − B; confundir amplitude com altura total é erro clássico. Na lei dos senos, emparelhe cada lado com o ângulo oposto. Na lei dos cossenos, cuidado com o ângulo errado e com o sinal negativo da fórmula, sobretudo com ângulo obtuso, cujo cosseno já é negativo.

Por fim, a prova costuma fornecer valores aproximados para ângulos não notáveis, ou esperar a tabela dos notáveis. Muitas questões se resolvem com uma única razão bem escolhida: o desenho correto vale mais que fórmula decorada.

## 5. Exemplo Resolvido Passo a Passo

Um observador está a 60 metros da base de um prédio e enxerga o topo sob um ângulo de elevação de 30°. A altura dos olhos do observador é de 1,7 metro. Qual é a altura do prédio? Considere √3 aproximadamente igual a 1,73.

Primeiro, desenhamos o triângulo retângulo: a distância horizontal de 60 metros é o cateto adjacente ao ângulo de 30°, e a altura do prédio acima dos olhos do observador, que chamaremos de h, é o cateto oposto. A razão que relaciona cateto oposto e cateto adjacente é a tangente. Portanto, tg 30° = h/60.

Sabemos que tg 30° = √3/3. Logo, h = 60 · √3/3 = 20 · √3. Com √3 aproximadamente 1,73, obtemos h aproximadamente igual a 34,6 metros. Esse valor é a altura acima da linha de visão. Somando a altura dos olhos, 1,7 metro, a altura total do prédio é de aproximadamente 36,3 metros.

Observe o caminho: desenhar, identificar os catetos, escolher a razão, substituir o valor notável e ajustar ao contexto. Esse roteiro resolve a maioria dos problemas de alturas e distâncias do ENEM. Com ângulo de 45°, a tangente vale 1 e a altura acima dos olhos iguala a distância, atalho muito explorado pela prova.

## Pontos-chave

- No triângulo retângulo: seno é oposto sobre hipotenusa, cosseno é adjacente sobre hipotenusa e tangente é oposto sobre adjacente, sempre em relação ao ângulo escolhido.
- Ângulos notáveis: sen 30° = cos 60° = 1/2, sen 60° = cos 30° = √3/2, sen 45° = cos 45° = √2/2, tg 30° = √3/3, tg 45° = 1 e tg 60° = √3; 180° corresponde a π radianos.
- No ciclo trigonométrico, o cosseno é a coordenada horizontal e o seno é a vertical; valem sen²θ + cos²θ = 1, período 2π para seno e cosseno e período π para a tangente.
- Lei dos senos para pares lado e ângulo oposto; lei dos cossenos para dois lados com o ângulo entre eles ou para os três lados.
- Em problemas de altura, desenhe o triângulo, escolha a razão certa e não esqueça de somar a altura dos olhos do observador.

## Fontes

- BRASIL. Ministério da Educação. Base Nacional Comum Curricular (BNCC): Ensino Médio, área de Matemática e suas Tecnologias. Brasília: MEC, 2018.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: Instituto Nacional de Estudos e Pesquisas Educacionais Anísio Teixeira.
- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson; DOLCE, Osvaldo; DEGENSZAJN, David; PÉRIGO, Roberto; ALMEIDA, Nilze de. Matemática: Ciência e Aplicações. São Paulo: Saraiva.
- LIMA, Elon Lages; CARVALHO, Paulo Cezar Pinto; WAGNER, Eduardo; MORGADO, Augusto César. A Matemática do Ensino Médio. Rio de Janeiro: Sociedade Brasileira de Matemática (SBM).
