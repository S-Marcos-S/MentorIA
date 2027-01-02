# 04.2 - Projeções Cartográficas - Aprofundamento

## 1. Intuição e Cenário Real

Dois mapas-múndi pendurados na mesma sala podem mostrar planetas bem diferentes. Num deles, a Groenlândia parece quase do tamanho da África e a Europa ocupa posição de destaque no centro e no alto. No outro, a África e a América do Sul aparecem alongadas, enormes, enquanto a Europa encolhe. Nenhum dos dois é um desenho errado: são as projeções de Mercator e de Peters, duas respostas opostas ao problema de achatar a esfera, cada uma preservando uma propriedade e sacrificando outra.

A frase central desta aula é a seguinte: **a projeção de Mercator, cilíndrica e conforme, preserva ângulos e formas locais e serve à navegação, mas amplia enormemente as áreas das altas latitudes; a projeção de Peters, cilíndrica e equivalente, preserva as proporções entre áreas, mas deforma as formas, alongando os continentes próximos ao Equador**. Comparar as duas é comparar finalidades, e não procurar um vencedor absoluto.

![Diagrama da aula](images/projecoes-cartograficas-04-p2-aprofundamento.svg)

Antes de avançar, convém fixar o vocabulário. **Projeção de Mercator** é a cilíndrica conforme criada por Gerardus Mercator em 1569. **Loxodromia** é a linha de rumo constante, que cruza os meridianos sempre no mesmo ângulo. **Projeção de Peters**, ou de Gall-Peters, é a cilíndrica equivalente divulgada por Arno Peters em 1973 a partir de formulação anterior de James Gall, de 1855. **Eurocentrismo cartográfico** é a leitura que coloca a Europa no centro e no alto do mapa, associada ao uso histórico de Mercator. **Projeção de Robinson** é uma afilática de compromisso, comum em atlas, que equilibra deformações de área e de forma.

## 2. Fundamentos Básicos

Mercator desenhou seu mapa para navegadores do século XVI, em plena expansão marítima europeia. Numa projeção cilíndrica comum, os meridianos viram retas verticais igualmente espaçadas e os paralelos, retas horizontais. O truque de Mercator foi espaçar os paralelos cada vez mais ao afastar-se do Equador, na mesma proporção em que os meridianos se afastam da realidade. Com isso, os ângulos locais são preservados: a projeção é conforme, os contornos são reconhecíveis e uma linha reta no mapa corresponde a um rumo constante de bússola, a loxodromia. Para traçar rotas marítimas, era uma ferramenta revolucionária.

O preço aparece nas áreas. Como o espaçamento cresce com a latitude, as regiões longe do Equador são ampliadas nos dois sentidos. A Groenlândia, com cerca de 2,2 milhões de quilômetros quadrados, pode parecer comparável à África, que tem cerca de 30 milhões, mais de treze vezes maior. Rússia, Canadá e Antártida também ganham dimensões exageradas, enquanto os países tropicais, próximos ao Equador, aparecem relativamente menores. Nos polos, a deformação tende ao infinito, e o mapa de Mercator nem sequer consegue representar os polos, sendo cortado antes deles.

Peters inverteu a prioridade. Sua projeção, também cilíndrica, mantém meridianos e paralelos em retas perpendiculares, mas distribui os paralelos de modo a conservar as proporções entre áreas: cada país ocupa no mapa uma fração da folha correspondente à sua fração real da superfície terrestre. Em compensação, as formas são deformadas. Perto do Equador, os continentes parecem esticados no sentido norte-sul; nas altas latitudes, aparecem achatados. África e América do Sul ganham a imponência que Mercator lhes tirava, e a Europa aparece menor e mais comprimida.

[[interactive:int-1]]

## 3. Aprofundamento Técnico e Mecanismos

A diferença entre as duas pode ser lida na rede de coordenadas. Em ambas, meridianos e paralelos formam uma grade de retas perpendiculares, típica das cilíndricas normais. O que muda é o espaçamento vertical dos paralelos: em Mercator ele aumenta rumo aos polos, ampliando áreas; em Peters ele diminui rumo aos polos, compensando o esticamento horizontal e mantendo as áreas. Quem observa apenas o contorno dos continentes perde esse mecanismo; quem observa a grade entende onde cada deformação nasce.

A leitura política dos mapas nasce desse contraste. Durante séculos, o mapa de Mercator, com a Europa no centro, no alto e ampliada, foi o padrão escolar e jornalístico em grande parte do mundo. Críticos apontaram que essa imagem reforçava uma visão eurocêntrica, diminuindo visualmente África, América Latina e Ásia tropical. Peters apresentou sua proposta nos anos 1970 justamente como alternativa que devolvesse aos países do Sul suas dimensões reais, e o mapa foi adotado por organizações internacionais e movimentos de educação. Ao mesmo tempo, cartógrafos lembram que Peters também deforma, só que as formas, e que nenhum mapa plano é neutro ou perfeito.

Convém separar três coisas que a discussão mistura. Primeiro, a propriedade matemática: Mercator é conforme, Peters é equivalente, e isso é fato verificável. Segundo, o uso adequado: navegar por rumos pede Mercator ou variantes; comparar áreas e densidades pede uma equivalente. Terceiro, a interpretação: centro, orientação e destaque são escolhas que podem reforçar ou questionar visões de mundo. Uma questão bem formulada cobra uma dessas camadas de cada vez, e a resposta certa depende de identificar qual delas está em jogo.

Há ainda os compromissos modernos. A projeção de Robinson e outras afiláticas tentam equilibrar forma e área para mapas gerais, aceitando deformar um pouco de tudo. Já os mapas digitais de rua usam uma variante chamada Web Mercator, porque a conformidade preserva ângulos em escala local e facilita a navegação urbana, embora continue ampliando as altas latitudes quando se afasta o zoom para o mundo inteiro. A permanência de Mercator no celular, portanto, tem razão técnica local, e não significa que ele seja o melhor mapa-múndi para comparar países.

[[interactive:int-2]]

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM costuma apresentar os dois mapas lado a lado, ou um deles com um texto sobre visão de mundo, e perguntar o que cada projeção preserva, deforma ou revela. Também aparece a situação prática: qual mapa usar para navegar, para comparar áreas ou para discutir a representação do Sul global. A chave é associar Mercator a ângulos, formas e navegação, com áreas ampliadas nas altas latitudes; e Peters a áreas proporcionais, com formas deformadas.

As armadilhas mais frequentes são quatro. Primeira: dizer que Mercator preserva as áreas, quando ele preserva ângulos e formas locais. Segunda: dizer que Peters é o mapa correto e sem deformações, quando ele deforma as formas. Terceira: atribuir a ampliação da Groenlândia a um erro de desenho, e não ao mecanismo conforme da projeção. Quarta: tratar a discussão política como se substituísse a propriedade matemática, esquecendo que centro e orientação são escolhas separadas da conformidade ou da equivalência.

## 5. Exemplo Resolvido Passo a Passo

Considere um mapa-múndi em que a Groenlândia aparece quase do tamanho da África, os meridianos e paralelos formam retas perpendiculares e os contornos dos continentes são bem reconhecíveis. Um segundo mapa mostra a África alongada e muito maior que a Europa, também com grade de retas perpendiculares. Identifique cada projeção e indique um uso adequado para cada uma.

Passo um: grade cilíndrica, formas reconhecíveis e áreas polares ampliadas indicam Mercator, conforme; uso adequado, navegação por rumos constantes. Passo dois: grade cilíndrica, áreas proporcionais e formas alongadas perto do Equador indicam Peters, equivalente; uso adequado, comparar extensões de países e continentes. Passo três: concluir sem absolutizar nenhum dos dois, pois cada um preserva uma propriedade e deforma outra, e a escolha depende da finalidade.

[[interactive:int-3]]

Um contraste numérico ajuda a fixar a diferença. A África tem cerca de 30 milhões de quilômetros quadrados e a Groenlândia, cerca de 2,2 milhões; caberiam mais de treze Groenlândias no continente africano. Num mapa de Mercator, porém, as duas massas podem ocupar espaços parecidos na folha, porque a Groenlândia está em latitude alta, onde a ampliação é intensa, e grande parte da África está perto do Equador, onde a deformação é pequena. Em Peters, a relação visual volta a se aproximar da relação real, embora os contornos africanos apareçam alongados.

O mesmo raciocínio vale para o Brasil, país tropical de grande extensão. Em Mercator, ele tende a parecer menor em comparação com países de latitudes médias e altas, como Rússia, Canadá e Estados Unidos. Em uma projeção equivalente, sua dimensão relativa cresce e a comparação fica mais justa. Perceber esse efeito é importante para não subestimar territórios tropicais ao ler planisférios escolares, jornais e mapas de notícias que ainda usam bases conformes.

## Pontos-chave

- **Mercator (1569)**: cilíndrica conforme; ângulos, formas locais e loxodromias retas; áreas ampliadas nas altas latitudes.
- **Groenlândia e África**: em Mercator parecem comparáveis; na realidade a África é mais de treze vezes maior.
- **Peters (1973)**: cilíndrica equivalente; áreas proporcionais; formas alongadas perto do Equador e achatadas nos polos.
- **Leitura política**: centro, alto e ampliação europeia em Mercator alimentam a crítica eurocêntrica; nenhum mapa é neutro.
- **Robinson e Web Mercator**: compromisso afilático nos atlas; variante conforme nos mapas digitais de rua.
- **Escolha pelo uso**: navegar pede conformidade; comparar áreas pede equivalência.

## Fontes

- IBGE. Atlas Geográfico Escolar. Rio de Janeiro: IBGE.
- IBGE. Noções básicas de cartografia. Rio de Janeiro: IBGE, 1999.
- FITZ, Paulo Roberto. Cartografia básica. São Paulo: Oficina de Textos, 2008.
- MARTINELLI, Marcello. Mapas da geografia e cartografia temática. São Paulo: Contexto, 2003.
- SNYDER, John P. Map projections: a working manual. Washington: U.S. Geological Survey, 1987.
- INEP. Matriz de Referência do ENEM: Ciências Humanas e suas Tecnologias. Brasília: Ministério da Educação.
