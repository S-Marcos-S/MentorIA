# 04.1 - Projeções Cartográficas - Fundamentos

## 1. Intuição e Cenário Real

Pegue uma laranja e tente espalhar a casca inteira sobre a mesa, sem rasgar nem sobrepor pedaços. Não funciona: a casca racha nas bordas ou se dobra sobre si mesma. Com a Terra acontece algo parecido. O planeta é quase esférico, mas o mapa de parede, a página do atlas e a tela do celular são planos. Passar a superfície curva para o plano sem nenhuma alteração é geometricamente impossível, e toda solução encontrada pelo cartógrafo envolve algum tipo de deformação.

A frase central desta aula é a seguinte: **projeção cartográfica é o conjunto de regras matemáticas que transfere pontos da superfície curva da Terra para um plano, e toda projeção deforma alguma coisa — área, forma, distância ou direção — porque uma esfera não pode ser aberta no plano sem esticar, comprimir ou rasgar**. Não existe, portanto, mapa-múndi plano perfeito; existe mapa adequado para cada finalidade.

![Diagrama da aula](images/projecoes-cartograficas-04-p1-fundamentos.svg)

Antes de avançar, convém fixar o vocabulário. **Projeção cartográfica** é o método de representação da superfície terrestre no plano. **Rede de coordenadas** é o conjunto de paralelos e meridianos desenhado no mapa. **Deformação** ou distorção é qualquer alteração de área, forma, distância ou direção produzida pela passagem ao plano. **Conforme** é a projeção que preserva os ângulos e, com isso, as formas locais. **Equivalente** é a que preserva as proporções entre áreas. **Equidistante** é a que preserva distâncias em certas direções. **Afilática** é a que não preserva integralmente nenhuma dessas propriedades, buscando um compromisso entre deformações.

## 2. Fundamentos Básicos

O globo terrestre é a representação mais fiel da Terra porque mantém a curvatura: nele, áreas, formas e distâncias guardam proporções próximas das reais. O problema é prático. Um globo é volumoso, mostra só metade do planeta de cada vez e não permite ver detalhes de uma região pequena nem ser impresso numa página. O mapa plano resolve essas dificuldades, mas cobra um preço: ao achatar a esfera, algo precisa ceder. É como a casca da laranja, que só fica plana se for cortada e esticada.

As propriedades que podem ser preservadas são quatro. A forma local depende dos ângulos: uma projeção conforme mantém os ângulos entre meridianos e paralelos e desenha os contornos reconhecíveis, mas altera os tamanhos. A área é preservada nas projeções equivalentes, que mostram cada território com sua proporção real de superfície, ainda que esticado ou achatado. A distância só pode ser mantida a partir de certos pontos ou ao longo de certas linhas, nas projeções equidistantes. A direção, por fim, pode ser preservada a partir de um centro, o que interessa a rotas e navegação.

O ponto decisivo é que essas propriedades não podem ser mantidas todas juntas num mapa plano do mundo inteiro. Preservar ângulos impede preservar áreas; preservar áreas deforma formas. Por isso, escolher uma projeção é escolher o que sacrificar. Um mapa para comparar o tamanho de países pede equivalência de áreas. Um mapa para navegar mantendo rumos pede conformidade. Um mapa geral de atlas pode aceitar deformações moderadas em tudo, sem preservar nada por completo, como fazem as projeções afiláticas de compromisso.

[[interactive:int-1]]

## 3. Aprofundamento Técnico e Mecanismos

Para organizar as soluções, os cartógrafos imaginam superfícies geométricas auxiliares encostadas no globo. Um cilindro envolvendo a Terra gera as projeções cilíndricas; um cone apoiado sobre ela gera as cônicas; um plano tocando o globo num ponto gera as azimutais, também chamadas planas. Depois de transferir a rede de paralelos e meridianos para essa superfície, ela é aberta e desenrolada no plano. A figura mental da luz projetando sombras ajuda a intuir o processo, embora as projeções modernas sejam definidas por fórmulas matemáticas, e não por sombras reais.

Um mecanismo importante é o lugar do contato. Perto da linha ou do ponto em que a superfície auxiliar toca o globo, a deformação tende a ser pequena; longe dele, cresce. Num cilindro tangente ao Equador, a faixa equatorial sai quase sem alteração, enquanto as regiões próximas aos polos são muito esticadas. Num plano tangente a um polo, o centro do mapa é a região mais fiel e as bordas concentram as maiores deformações. Por isso, a mesma projeção pode ser excelente para uma região e péssima para outra.

Outro cuidado é a escala. Num globo, a escala é uniforme; num mapa plano, ela varia de lugar para lugar, e a escala indicada na legenda vale com exatidão apenas em certas linhas ou pontos. Medir distâncias com régua sobre um mapa-múndi e multiplicar pela escala nominal pode gerar erros grandes, sobretudo longe da zona de menor deformação. Em mapas de áreas pequenas, como o de um município, a curvatura é desprezível e o problema quase desaparece; ele se torna grave nas representações de grandes extensões, como continentes e o planeta inteiro.

Também a posição do centro do mapa é uma escolha. Qualquer ponto pode ser colocado no meio, e qualquer direção pode apontar para cima. O norte no topo e determinado continente no centro são convenções históricas, não obrigações da geometria. Reconhecer isso ajuda a ler mapas com espírito crítico: além de deformar, toda representação seleciona um ponto de vista, destaca algumas regiões e empurra outras para as bordas, onde costumam sofrer as maiores alterações de forma e tamanho.

[[interactive:int-2]]

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM costuma cobrar o tema pela interpretação: apresenta um mapa-múndi, um emblema ou uma situação de uso e pergunta o que a projeção preserva, o que ela deforma ou por que ela foi escolhida. A resposta exige ligar propriedade e finalidade, e não apenas repetir o nome da projeção. Quem entende o compromisso entre área, forma, distância e direção resolve a maioria dessas questões mesmo sem decorar catálogos.

As armadilhas mais frequentes são quatro. Primeira: supor que existe um mapa plano sem deformações, apenas mal desenhado nos outros casos; a deformação é inevitável, não um erro de desenho. Segunda: confundir conforme com equivalente, trocando preservação de formas por preservação de áreas. Terceira: acreditar que a escala vale igual em todo o mapa-múndi, medindo distâncias em qualquer latitude como se fosse um globo. Quarta: tratar o centro e o norte no topo como verdades naturais, quando são escolhas de quem produz o mapa.

## 5. Exemplo Resolvido Passo a Passo

Considere três pedidos. Uma professora quer comparar a extensão real dos continentes numa aula. Um navegador quer traçar rumos mantendo ângulos confiáveis. Uma equipe quer mostrar as rotas aéreas que partem de uma capital, com distâncias e direções corretas a partir dela. Qual propriedade cada mapa deve preservar?

Passo um: comparar extensões exige áreas proporcionais, logo uma projeção equivalente, aceitando formas esticadas. Passo dois: navegar por rumos exige ângulos preservados, logo uma projeção conforme, aceitando áreas deformadas, sobretudo longe do Equador. Passo três: rotas a partir de um centro pedem uma projeção centrada nesse ponto, com distâncias e direções preservadas a partir dele, aceitando deformações crescentes nas bordas. Nos três casos, o método é o mesmo: identificar a finalidade, escolher a propriedade indispensável e aceitar conscientemente a deformação correspondente.

[[interactive:int-3]]

Um exercício útil é imaginar o mesmo território desenhado de três maneiras. Se os contornos forem fiéis e os tamanhos variarem, a prioridade foi a forma. Se os tamanhos forem proporcionais e os contornos parecerem esticados, a prioridade foi a área. Se as distâncias a partir de um centro forem confiáveis e as bordas estiverem muito alteradas, a prioridade foi a posição em relação àquele centro. Esse diagnóstico dispensa decorar nomes no primeiro contato: ele lê o mapa pelo efeito visível da escolha feita pelo cartógrafo.

Também vale lembrar que deformar não significa mentir. Um mapa é um modelo construído para responder a perguntas específicas, como um gráfico que destaca uma variável e atenua outras. O problema surge quando o leitor usa o mapa para uma pergunta que ele não foi feito para responder, por exemplo comparar tamanhos num mapa feito para rumos. A alfabetização cartográfica consiste justamente em combinar pergunta, propriedade preservada e deformação aceita, antes de tirar qualquer conclusão da imagem.

## Pontos-chave

- **Projeção cartográfica**: regras matemáticas que transferem a superfície curva da Terra para o plano.
- **Deformação inevitável**: nenhum mapa plano preserva área, forma, distância e direção ao mesmo tempo.
- **Conforme**: preserva ângulos e formas locais; deforma áreas.
- **Equivalente**: preserva proporções entre áreas; deforma formas.
- **Equidistante e afilática**: distâncias em certas direções, ou compromisso sem preservar tudo.
- **Contato e centro**: perto do ponto ou linha de contato a deformação é menor; centro e norte no topo são escolhas.

## Fontes

- IBGE. Atlas Geográfico Escolar. Rio de Janeiro: IBGE.
- IBGE. Noções básicas de cartografia. Rio de Janeiro: IBGE, 1999.
- FITZ, Paulo Roberto. Cartografia básica. São Paulo: Oficina de Textos, 2008.
- MARTINELLI, Marcello. Mapas da geografia e cartografia temática. São Paulo: Contexto, 2003.
- SNYDER, John P. Map projections: a working manual. Washington: U.S. Geological Survey, 1987.
- INEP. Matriz de Referência do ENEM: Ciências Humanas e suas Tecnologias. Brasília: Ministério da Educação.
