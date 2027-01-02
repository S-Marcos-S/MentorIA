# 05.2 - Convenções Cartográficas - Aprofundamento

## 1. Intuição e Cenário Real

Representar o relevo numa folha plana é um problema antigo: a montanha tem altura, mas o papel só tem comprimento e largura. A solução consagrada pela cartografia é imaginar o terreno cortado por planos horizontais igualmente espaçados, como fatias de um bolo. Cada plano toca a encosta ao longo de uma linha; projetadas no mapa, essas linhas formam as curvas de nível. Com elas, uma carta topográfica guarda, em duas dimensões, a forma tridimensional de morros, vales e encostas, e permite medir altitudes e inclinações sem sair do papel.

A frase central desta aula é a seguinte: **curvas de nível são linhas que unem pontos de mesma altitude, separadas por uma diferença vertical constante chamada equidistância, e o espaçamento entre elas no mapa revela a inclinação do terreno**. Curvas próximas indicam encosta íngreme; curvas afastadas indicam terreno suave. A partir dessas linhas constrói-se o perfil topográfico, o corte vertical que mostra subidas e descidas ao longo de um trajeto.

![Diagrama da aula](images/convencoes-cartograficas-05-p2-aprofundamento.svg)

Antes de avançar, convém fixar o vocabulário. **Curva de nível**, ou isoípsa, é a linha que liga pontos de igual altitude em relação ao nível médio do mar. **Equidistância** é a diferença de altitude constante entre duas curvas vizinhas, informada na legenda da carta. **Curva mestra** é a curva desenhada com traço mais grosso e numerada com sua altitude, geralmente a cada cinco curvas. **Perfil topográfico** é a representação lateral do relevo ao longo de uma linha traçada no mapa. **Declividade** é a inclinação do terreno, calculada pela razão entre o desnível e a distância horizontal.

## 2. Fundamentos Básicos

Cada curva de nível corresponde a uma altitude determinada: 100 metros, 120 metros, 140 metros, e assim por diante, conforme a equidistância adotada. No mapeamento sistemático brasileiro, a equidistância varia com a escala da carta: cerca de 10 metros nas cartas de 1:25.000, 20 metros nas de 1:50.000, 50 metros nas de 1:100.000 e 100 metros nas de 1:250.000. Quanto maior a escala e menor a área representada, menor a equidistância e mais fino o retrato do relevo. A primeira leitura de qualquer carta topográfica é, portanto, conferir na legenda a escala e a equidistância.

As curvas de nível obedecem a propriedades bem definidas. Elas são linhas fechadas, ainda que o fechamento ocorra fora da folha; em regra, não se cruzam nem se fundem, porque um mesmo ponto do terreno não pode ter duas altitudes ao mesmo tempo — o toque entre curvas só aparece em paredões verticais, cachoeiras e saliências. Tendem a correr quase paralelas entre si e nunca desaparecem de repente: cada curva continua até fechar-se ou sair da área mapeada. Essas regras ajudam a distinguir uma curva de nível de outros traços da carta, como estradas e limites.

A leitura das formas do relevo decorre do desenho das curvas. Conjuntos de curvas fechadas e concêntricas com valores crescentes para o centro indicam uma elevação, um morro ou uma colina; se os valores diminuem para o centro, trata-se de uma depressão, frequentemente assinalada por pequenos traços internos, as hachuras, voltados para dentro. Nos vales, as curvas desenham um V cujo vértice aponta para montante, isto é, para as maiores altitudes, de onde a água desce; nos espigões e divisores de água, o V aponta para jusante, em direção às menores altitudes. Um rio, portanto, corre sempre perpendicularmente às curvas, do valor maior para o menor.

O espaçamento horizontal entre curvas traduz a declividade. Se a equidistância é fixa, curvas muito próximas significam que a altitude muda bastante num curto trecho horizontal: encosta íngreme. Curvas afastadas significam mudança lenta de altitude: terreno plano ou suavemente ondulado. Essa leitura visual, sem nenhum cálculo, já permite comparar vertentes, escolher o trajeto menos inclinado para uma estrada e reconhecer áreas de risco de deslizamento, onde encostas íngremes se combinam com ocupação humana.

[[interactive:int-1]]

## 3. Aprofundamento Técnico e Mecanismos

O perfil topográfico transforma o mapa de curvas numa vista lateral do relevo. O procedimento tem cinco passos. Primeiro, traça-se uma linha reta entre dois pontos, A e B, sobre a carta. Segundo, marcam-se os pontos em que essa linha cruza cada curva de nível, anotando a altitude de cada cruzamento. Terceiro, num gráfico, o eixo horizontal recebe as distâncias ao longo do trajeto, convertidas pela escala, e o eixo vertical recebe as altitudes. Quarto, cada cruzamento é projetado para o gráfico na posição correspondente. Quinto, ligam-se os pontos projetados, obtendo a linha do perfil, com seus picos, vales e trechos íngremes ou suaves.

Como os desníveis são pequenos diante das distâncias horizontais, os perfis costumam usar escala vertical maior que a horizontal, recurso chamado exagero vertical. Com escala horizontal de 1:50.000 e vertical de 1:5.000, o relevo aparece dez vezes mais alto do que seria na proporção real, o que facilita a leitura das formas, mas exagera visualmente as inclinações. Quem interpreta um perfil precisa conferir os dois eixos antes de julgar se uma encosta é realmente íngreme ou apenas desenhada com exagero.

A declividade média entre dois pontos calcula-se dividindo o desnível pela distância horizontal e multiplicando por cem, para expressar o resultado em porcentagem. Suponha um ponto A sobre a curva de 120 metros e um ponto B sobre a curva de 180 metros, separados por 4 centímetros numa carta de 1:50.000. O desnível é de 60 metros; a distância horizontal real é de 4 vezes 500 metros, ou seja, 2.000 metros. A declividade resulta em 60 dividido por 2.000, igual a 3 por cento: uma rampa suave. O mesmo desnível em apenas 200 metros horizontais daria 30 por cento, uma encosta forte, inadequada para muitas construções e cultivos.

As curvas de nível têm aplicações que vão muito além da prova. Na agricultura, o plantio em nível segue as curvas para reter a água da chuva e reduzir a erosão; o terraceamento divide encostas em degraus apoiados nelas. No planejamento urbano, cartas topográficas orientam a rede de drenagem, o traçado de vias e a delimitação de áreas sujeitas a enchentes e deslizamentos. Na leitura ambiental, a combinação de curvas, hidrografia e uso do solo permite identificar nascentes, divisores de água e o sentido do escoamento superficial numa bacia hidrográfica.

[[interactive:int-2]]

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM, curvas de nível e perfis aparecem ligados a contextos socioambientais: erosão, ocupação de encostas, deslizamentos, escolha de traçado de rodovia, localização de uma represa ou de um aterro. A questão costuma apresentar uma carta simplificada ou um perfil pronto e pedir a interpretação: onde o terreno é mais íngreme, qual trajeto exige menos subida, para onde escoa a água, qual ponto está mais alto. A resposta exige cruzar equidistância, espaçamento das curvas e sentido dos valores, e não apenas reconhecer o desenho.

As armadilhas mais frequentes são quatro. Primeira: inverter a leitura do espaçamento, achando que curvas próximas indicam terreno plano, quando indicam encosta íngreme. Segunda: confundir morro com depressão, sem conferir se os valores das curvas fechadas sobem ou descem para o centro. Terceira: interpretar o perfil sem olhar o exagero vertical, exagerando a inclinação real das encostas. Quarta: calcular declividade usando a distância medida no papel sem converter pela escala, ou misturando metros com centímetros no mesmo cálculo.

## 5. Exemplo Resolvido Passo a Passo

Considere uma carta de escala 1:50.000 e equidistância de 20 metros. Um caminho liga o ponto P, sobre a curva de 300 metros, ao ponto Q, sobre a curva de 420 metros. No mapa, a distância em linha reta entre P e Q é de 3 centímetros, e as curvas ao longo do trajeto aparecem bem espaçadas na primeira metade e muito próximas na segunda. Pergunta-se o desnível, a distância horizontal real, a declividade média e em qual metade o caminho é mais íngreme.

Passo um: o desnível é a diferença entre as altitudes, 420 menos 300, igual a 120 metros de subida. Passo dois: a distância horizontal real é 3 centímetros multiplicados por 50.000, o que dá 150.000 centímetros, ou 1.500 metros. Passo três: a declividade média é 120 dividido por 1.500, igual a 8 por cento. Passo quatro: como as curvas estão próximas na segunda metade, é nela que a altitude muda mais depressa em pouco trecho horizontal, ou seja, a subida se concentra no trecho final, ainda que a média do percurso inteiro seja moderada. O exemplo mostra o método completo: ler cotas e equidistância, converter pela escala, calcular e só então interpretar a forma.

[[interactive:int-3]]

## Pontos-chave

- **Curva de nível**: linha que une pontos de mesma altitude em relação ao nível do mar.
- **Equidistância**: diferença vertical constante entre curvas vizinhas; menor nas cartas de maior escala.
- **Curva mestra**: traço mais grosso e numerado, em geral a cada cinco curvas.
- **Espaçamento**: curvas próximas, encosta íngreme; curvas afastadas, terreno suave.
- **Morro e depressão**: valores sobem para o centro no morro e descem na depressão, esta com hachuras internas.
- **Perfil topográfico**: corte vertical ao longo de uma linha, com distâncias no eixo horizontal e altitudes no vertical.
- **Declividade**: desnível dividido pela distância horizontal, em porcentagem; confira o exagero vertical do perfil.

## Fontes

- IBGE. Noções básicas de cartografia. Rio de Janeiro: IBGE, 1999.
- IBGE. Manual técnico de geomorfologia. 2. ed. Rio de Janeiro: IBGE, 2009.
- FITZ, P. R. Cartografia básica. São Paulo: Oficina de Textos, 2008.
- DUARTE, P. A. Fundamentos de cartografia. Florianópolis: Editora da UFSC, 2002.
- MARTINELLI, M. Mapas da geografia e cartografia temática. São Paulo: Contexto, 2003.
- INEP. Matriz de Referência do ENEM: Ciências Humanas e suas Tecnologias. Brasília: Ministério da Educação.
