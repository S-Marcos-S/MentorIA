# 06.3 - Sensoriamento Remoto - Avançado

## 1. Intuição e Cenário Real

Uma equipe de fiscalização recebe um alerta de desmatamento, navega até o ponto exato da clareira, confere o limite da propriedade e cruza a informação com áreas protegidas e estradas. Nesse fluxo simples aparecem três tecnologias diferentes trabalhando juntas: o posicionamento por satélite que diz onde a equipe está, a imagem orbital que revelou a clareira e o sistema que sobrepõe mapas e cadastros para decidir a ação. Dominar o tema é, antes de tudo, não confundir essas três funções.

A frase central desta aula é a seguinte: **nas geotecnologias, o GNSS fornece coordenadas, o sensoriamento remoto fornece imagens e medidas da superfície, e o SIG armazena, sobrepõe e analisa dados espaciais em camadas**. Geoprocessamento é o conjunto de técnicas de tratamento de dados georreferenciados, isto é, dados ligados a uma localização na superfície terrestre. Quem separa bem essas funções resolve a maior parte das questões do tema, inclusive as que escondem a tecnologia dentro de uma situação prática.

![Diagrama da aula](images/sensoriamento-remoto-06-p3-avancado.svg)

Antes de avançar, convém fixar o vocabulário. **GNSS** é o nome genérico dos sistemas globais de navegação por satélite; o **GPS** é o sistema dos Estados Unidos, ao lado do GLONASS russo, do Galileo europeu e do BeiDou chinês. **Georreferenciamento** é atribuir coordenadas a um dado, como uma imagem ou um imóvel rural. **SIG**, ou GIS em inglês, é o Sistema de Informações Geográficas, programa e banco de dados que organiza informações em camadas. **Camada** é um conjunto de dados de um mesmo tema, como hidrografia, vegetação ou malha urbana, sobreposto aos demais na mesma referência espacial.

## 2. Fundamentos Básicos

O posicionamento por satélite funciona por trilateração. Cada satélite da constelação transmite sinais de rádio com sua posição e o horário exato de emissão. O receptor mede o tempo de viagem do sinal e calcula a distância até cada satélite; cruzando as distâncias de pelo menos quatro satélites, determina latitude, longitude e altitude do ponto, além de corrigir o próprio relógio. O receptor não envia sinal aos satélites: apenas recebe. E o GPS, sozinho, não gera mapa nem imagem; ele entrega coordenadas, que ganham sentido quando plotadas sobre uma base cartográfica ou um SIG.

O sensoriamento remoto, como visto nas aulas anteriores, entrega imagens e medidas da superfície: cobertura vegetal, área queimada, expansão urbana, nível de reservatórios. Sua força é a visão sinóptica, de grandes áreas de uma vez, repetida no tempo, formando séries históricas que revelam tendências e ritmos de mudança que nenhum levantamento de campo isolado mostraria.

O SIG recebe esses produtos e os combina. Nele, dados vetoriais representam pontos, linhas e polígonos — um posto de saúde, uma estrada, um município — e dados matriciais, ou raster, representam grades de pixels, como as imagens de satélite e os modelos de elevação. Sobrepor camadas permite responder perguntas compostas: onde a mancha urbana avança sobre área de preservação, quais propriedades rurais têm desmatamento recente, quais bairros combinam alta densidade e risco de inundação. É essa capacidade de cruzamento que transforma dado espacial em decisão.

[[interactive:int-1]]

## 3. Aprofundamento Técnico e Mecanismos

No Brasil, as aplicações mais cobradas nascem do monitoramento ambiental conduzido pelo INPE. O **PRODES** mede, uma vez por ano, a taxa de desmatamento por corte raso na Amazônia Legal, comparando imagens de satélite de anos sucessivos com interpretação cuidadosa. O **DETER** emite alertas quase diários de alteração da cobertura florestal, com imagens de revisita curta, para orientar a fiscalização em tempo útil; alerta não é taxa oficial, é aviso rápido. O programa **Queimadas** detecta focos de calor por sensores termais e acompanha incêndios em todo o país. Fora do INPE, o **MapBiomas** processa séries históricas de imagens e mapeia, ano a ano desde 1985, o uso e a cobertura da terra de todo o Brasil.

As aplicações se espalham por outros campos. Na agricultura de precisão, imagens e índices de vegetação revelam falhas e estresse dentro da lavoura, e o GNSS guia máquinas e amostragens, permitindo aplicar insumos só onde são necessários. No planejamento urbano, séries de imagens medem o crescimento da mancha construída, a ocupação de encostas e várzeas e a perda de áreas verdes. Na gestão de desastres, imagens antes e depois de enchentes e deslizamentos delimitam áreas atingidas e orientam socorro e reconstrução. Na saúde e nos serviços públicos, o SIG cruza localização de equipamentos, população e distâncias para planejar atendimento.

Todo esse poder tem limites que a prova também cobra. Imagem óptica sofre com nuvens, e a escolha da resolução pode esconder fenômenos menores que o pixel. A classificação automática de uma imagem comete erros, confundindo, por exemplo, pastagem degradada com solo exposto, e exige validação em campo. Dados de origens diferentes só se sobrepõem bem se compartilharem referência espacial compatível; no Brasil, o sistema oficial é o SIRGAS 2000. E nenhuma imagem, por si só, explica causas: ela mostra onde e quanto mudou, mas o porquê exige contexto social, econômico e histórico, exatamente a leitura que o ENEM valoriza.

Há ainda uma dimensão de poder e acesso. Quem controla satélites, imagens de alta resolução e plataformas de dados controla uma forma de ver o território. A gratuidade de imagens Landsat, Sentinel e CBERS democratizou o monitoramento e permitiu que sociedade civil, imprensa e órgãos de controle acompanhassem o desmatamento com os mesmos dados do governo. Ao mesmo tempo, imagens comerciais de altíssimo detalhe levantam debates sobre privacidade e vigilância. Geotecnologia, portanto, não é ferramenta neutra em seus efeitos: ela amplia a capacidade de fiscalizar, planejar e também de vigiar.

[[interactive:int-2]]

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM costuma embutir a tecnologia numa situação: um alerta de desmatamento, um aplicativo de rotas, um mapa de áreas de risco, um cadastro rural georreferenciado. A pergunta pede qual ferramenta cumpre cada papel, o que uma série de imagens permite concluir ou qual limitação compromete a análise. A resposta nasce de separar localizar, imagear e cruzar, e de relacionar o fenômeno à resolução e à frequência adequadas.

As armadilhas mais frequentes são quatro. Primeira: dizer que o GPS fotografa a Terra ou gera imagens, quando ele apenas fornece coordenadas a partir de sinais recebidos. Segunda: tratar o SIG como simples programa de desenhar mapas, ignorando o banco de dados e o cruzamento de camadas. Terceira: confundir alerta rápido, como o do DETER, com a taxa anual consolidada do PRODES. Quarta: concluir causas sociais ou econômicas apenas da imagem, sem contexto, ou ignorar limites como nuvens, tamanho do pixel e erro de classificação.

## 5. Exemplo Resolvido Passo a Passo

Considere um município serrano que quer reduzir mortes por deslizamento. A prefeitura dispõe de imagens de satélite de vários anos, do cadastro de moradias, do mapa de declividade e do registro de ocorrências. Como as geotecnologias se combinam nesse problema, e o que elas não resolvem sozinhas?

Passo um: as imagens de sensoriamento remoto mostram a expansão da ocupação sobre encostas ao longo do tempo. Passo dois: equipes em campo usam GNSS para georreferenciar moradias e pontos críticos com coordenadas precisas. Passo três: o SIG sobrepõe ocupação, declividade, geologia e ocorrências, gerando o mapa de áreas de risco que orienta obras, remoções e alertas. Passo quatro: reconhecer o limite — o mapa indica onde o risco é maior, mas não explica por que famílias ocupam a encosta nem substitui políticas de moradia. Tecnologia localiza e cruza; a decisão continua social e política.

[[interactive:int-3]]

## Pontos-chave

- **Trio das geotecnologias**: GNSS localiza, sensoriamento remoto imageia, SIG cruza camadas.
- **GPS/GNSS**: trilateração com pelo menos quatro satélites; o receptor só recebe sinais.
- **SIG**: vetores e raster sobrepostos na mesma referência, como o SIRGAS 2000 no Brasil.
- **Brasil**: PRODES mede a taxa anual, DETER alerta rápido, Queimadas detecta focos, MapBiomas mapeia séries.
- **Aplicações**: fiscalização ambiental, agricultura de precisão, cidade, desastres e serviços públicos.
- **Limites**: nuvens, pixel, erro de classificação e ausência de explicação causal na imagem.

## Fontes

- CÂMARA, G.; DAVIS, C.; MONTEIRO, A. M. V. (org.). Introdução à ciência da geoinformação. São José dos Campos: INPE, 2001.
- FLORENZANO, T. G. Iniciação em sensoriamento remoto. 3. ed. São Paulo: Oficina de Textos, 2011.
- INPE. PRODES, DETER e Programa Queimadas: materiais oficiais de monitoramento. São José dos Campos: INPE.
- MAPBIOMAS. Coleções de uso e cobertura da terra do Brasil: documentação técnica. MapBiomas, 2024.
- IBGE. SIRGAS 2000: sistema de referência geocêntrico oficial do Brasil. Rio de Janeiro: IBGE.
- INEP. Matriz de Referência do ENEM: Ciências Humanas e suas Tecnologias. Brasília: Ministério da Educação.
