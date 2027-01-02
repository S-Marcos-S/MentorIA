# 06.1 - Sensoriamento Remoto - Fundamentos

## 1. Intuição e Cenário Real

Imagine acompanhar o desmatamento de uma floresta imensa, a expansão de uma cidade ou a chegada de uma frente fria sem pisar nesses lugares. É isso que o sensoriamento remoto permite: obter informações sobre a superfície terrestre à distância, por meio de sensores instalados em satélites, aviões ou drones. Em vez de coletar amostras ponto a ponto no terreno, o sensor registra, de uma só vez, uma faixa inteira do território, e esse registro pode ser repetido ao longo do tempo para comparar situações.

A frase central desta aula é a seguinte: **sensoriamento remoto é a obtenção de informações sobre um alvo sem contato físico direto com ele, pela captação e pelo registro da energia refletida ou emitida por esse alvo**. O mensageiro entre o alvo e o sensor é a radiação eletromagnética, a mesma família de ondas da luz visível, do infravermelho e das micro-ondas. Como cada material — água, floresta, solo exposto, asfalto — reflete e emite energia de um jeito próprio, o sensor consegue distinguir os elementos da paisagem mesmo de centenas de quilômetros de altitude.

![Diagrama da aula](images/sensoriamento-remoto-06-p1-fundamentos.svg)

Antes de avançar, convém fixar o vocabulário. **Alvo** é aquilo que se quer observar, como uma lavoura ou um rio. **Sensor** é o equipamento que capta a energia vinda do alvo. **Plataforma** é o suporte que carrega o sensor: satélite, avião, helicóptero ou drone. **Assinatura espectral** é o padrão de reflexão de um material nas diferentes faixas do espectro, uma espécie de impressão digital que permite reconhecê-lo na imagem. **Albedo** é a fração da energia solar incidente que uma superfície reflete: superfícies de tons claros, como neve e areia, têm albedo alto; superfícies escuras, como floresta densa e asfalto, têm albedo baixo.

## 2. Fundamentos Básicos

O funcionamento segue uma cadeia simples. Primeiro, uma fonte de energia ilumina o alvo: em geral, o Sol. Depois, a energia atravessa a atmosfera, interage com a superfície — parte é absorvida, parte refletida, parte transmitida — e volta em direção ao sensor, atravessando a atmosfera outra vez. O sensor registra essa energia em faixas selecionadas do espectro eletromagnético, chamadas de bandas, e transmite os dados para estações em terra, onde são processados e transformados em imagens e mapas.

Os sensores se dividem em dois grandes tipos. O **sensor passivo** apenas registra a energia que já existe: a luz do Sol refletida pelo alvo ou o calor emitido pela própria superfície. Câmeras e imageadores multiespectrais dos satélites de observação da Terra são passivos; nas bandas que dependem do Sol, eles só funcionam de dia e enxergam mal sob nuvens densas. O **sensor ativo**, ao contrário, emite a própria energia e mede o retorno: é o caso do radar, que envia micro-ondas e registra o eco, funcionando à noite e atravessando nuvens, e do LiDAR, que usa pulsos de laser para medir distâncias e alturas.

As plataformas também variam conforme a escala do trabalho. Satélites cobrem áreas enormes e revisitam o mesmo lugar periodicamente, ideais para monitoramento contínuo. Aviões fazem levantamentos fotográficos detalhados de áreas menores, a aerofotogrametria. Drones voam baixo e geram imagens de altíssimo detalhe de propriedades, obras ou encostas, mas cobrem áreas pequenas por voo. Nenhuma plataforma substitui as outras: cada uma responde a uma combinação de área, detalhe e frequência de observação.

[[interactive:int-1]]

## 3. Aprofundamento Técnico e Mecanismos

Os satélites de observação da Terra mais cobrados em prova formam um grupo conhecido. A série **Landsat**, dos Estados Unidos, observa o planeta desde 1972 e construiu o maior arquivo histórico de imagens da superfície, com resolução espacial de 30 metros nas bandas principais e revisita de 16 dias por satélite. O **CBERS** é o programa sino-brasileiro de satélites de recursos terrestres, parceria entre Brasil e China operada no Brasil pelo INPE, o Instituto Nacional de Pesquisas Espaciais; o CBERS-4A, lançado em 2019, tem câmera pancromática de 2 metros. O **Amazonia-1**, lançado em 2021, foi o primeiro satélite de observação da Terra projetado, integrado, testado e operado pelo Brasil, com resolução de 64 metros e revisita de 5 dias, voltado sobretudo ao monitoramento da Amazônia. O **Sentinel-2**, do programa europeu Copernicus, entrega imagens gratuitas de 10 metros. Já os satélites **GOES** são meteorológicos: acompanham nuvens, frentes frias e tempestades quase em tempo real.

A diferença entre esses satélites está também na órbita. Os de observação de recursos terrestres voam em **órbita heliossíncrona**, quase polar, entre cerca de 600 e 800 quilômetros de altitude: passam sobre cada ponto sempre no mesmo horário solar local, o que padroniza a iluminação das cenas e facilita comparar imagens de datas diferentes. Os meteorológicos, como o GOES, ficam em **órbita geoestacionária**, a cerca de 36 mil quilômetros sobre o equador, girando junto com a Terra e observando sempre a mesma face do planeta. Um tipo prioriza detalhe e comparação ao longo do tempo; o outro, vigilância contínua de fenômenos rápidos, como o tempo atmosférico.

Vale entender por que a assinatura espectral funciona. A vegetação sadia absorve grande parte da luz visível para a fotossíntese, mas reflete intensamente o infravermelho próximo; a água absorve quase tudo e aparece escura; o solo exposto reflete de forma mais uniforme. É essa diferença de comportamento entre bandas que permite ao sensor separar floresta de pastagem, rio de estrada e área urbana de área agrícola, mesmo quando, a olho nu, as cores parecem parecidas. O sensoriamento remoto, portanto, não é uma fotografia comum: é uma medição física da energia, banda a banda.

Também é importante situar a técnica entre as geotecnologias. Sensoriamento remoto produz imagens e medidas da superfície. O GPS, ou GNSS, fornece coordenadas de posição. O SIG, Sistema de Informações Geográficas, armazena, sobrepõe e analisa dados espaciais em camadas. Confundir essas três funções é um erro clássico de prova, e as próximas aulas aprofundam imagens, resoluções e esse trio de ferramentas.

[[interactive:int-2]]

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM costuma apresentar uma situação de monitoramento — desmatamento, queimadas, expansão urbana, enchentes, safra agrícola — e perguntar qual tecnologia ou qual satélite a viabiliza, ou o que uma imagem permite concluir. A resposta depende de ligar o fenômeno à característica do sensor: acompanhar mudança ao longo do tempo pede revisita periódica; enxergar sob nuvens pede radar; prever o tempo pede satélite geoestacionário.

As armadilhas mais frequentes são quatro. Primeira: tratar sensoriamento remoto como sinônimo de GPS, quando um gera imagens e o outro, coordenadas. Segunda: supor que sensor óptico passivo enxerga através de nuvens ou à noite nas bandas solares. Terceira: achar que satélite geoestacionário serve para mapear detalhe do solo, quando sua função é vigilância meteorológica contínua de grandes áreas. Quarta: imaginar que a imagem de satélite é uma foto comum, ignorando que ela registra bandas fora do visível, como o infravermelho.

## 5. Exemplo Resolvido Passo a Passo

Considere três demandas. A primeira: medir, ano após ano, quanto da floresta amazônica foi derrubado. A segunda: acompanhar, de hora em hora, o deslocamento de uma frente fria sobre o país. A terceira: mapear em detalhe uma encosta urbana ocupada, para avaliar risco de deslizamento. Qual plataforma atende a cada demanda?

Passo um: mudança anual em área continental pede satélite de observação com arquivo histórico e revisita regular, como Landsat ou CBERS, base dos sistemas de monitoramento do INPE. Passo dois: fenômeno rápido e contínuo pede satélite geoestacionário meteorológico, como o GOES, que observa sempre a mesma região. Passo três: detalhe máximo em área pequena pede plataforma aérea de baixa altitude, como drone ou levantamento fotográfico. O método é sempre o mesmo: definir área, detalhe e frequência exigidos, e só então escolher sensor e plataforma.

[[interactive:int-3]]

## Pontos-chave

- **Sensoriamento remoto**: informação sobre o alvo sem contato direto, pela energia refletida ou emitida.
- **Assinatura espectral e albedo**: cada material reflete energia de um jeito próprio e reconhecível.
- **Sensor passivo**: registra energia natural; depende do Sol nas bandas refletidas e sofre com nuvens.
- **Sensor ativo**: emite a própria energia, como radar e LiDAR; funciona à noite e sob nuvens.
- **Satélites de prova**: Landsat, CBERS, Amazonia-1 e Sentinel-2 observam a superfície; GOES vigia o tempo.
- **Órbitas**: heliossíncrona padroniza a iluminação; geoestacionária observa sempre a mesma face da Terra.

## Fontes

- FLORENZANO, T. G. Iniciação em sensoriamento remoto. 3. ed. São Paulo: Oficina de Textos, 2011.
- MENESES, P. R.; ALMEIDA, T. de. Introdução ao processamento de imagens de sensoriamento remoto. Brasília: UnB/CNPq, 2012.
- NOVO, E. M. L. de M. Sensoriamento remoto: princípios e aplicações. 4. ed. São Paulo: Blucher, 2010.
- INPE. Programa CBERS e satélite Amazonia-1: materiais oficiais. São José dos Campos: INPE.
- IBGE. Manual técnico de uso da terra. 3. ed. Rio de Janeiro: IBGE, 2013.
- INEP. Matriz de Referência do ENEM: Ciências Humanas e suas Tecnologias. Brasília: Ministério da Educação.
