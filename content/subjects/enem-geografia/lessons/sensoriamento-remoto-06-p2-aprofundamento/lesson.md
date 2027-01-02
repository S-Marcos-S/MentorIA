# 06.2 - Sensoriamento Remoto - Aprofundamento

## 1. Intuição e Cenário Real

Duas imagens da mesma cidade podem contar histórias bem diferentes. Numa, cada quarteirão aparece com nitidez, mas a cena cobre só um bairro e foi feita uma única vez. Noutra, a cidade inteira cabe no quadro, repetida a cada poucos dias, mas ruas estreitas somem dentro de pixels grandes. Nenhuma das duas está errada: elas resultam de escolhas diferentes de sensor. Ler uma imagem de satélite, portanto, começa por entender como ela foi produzida, e não apenas por olhar suas cores.

A frase central desta aula é a seguinte: **toda imagem de sensoriamento remoto é definida por quatro resoluções — espacial, espectral, radiométrica e temporal — e melhorar uma delas costuma custar outra**. A imagem é uma grade de pixels, e cada pixel guarda um número que representa a energia média refletida ou emitida pela porção de terreno correspondente. Interpretar a imagem é relacionar esses números, organizados em bandas, com os elementos reais da paisagem.

![Diagrama da aula](images/sensoriamento-remoto-06-p2-aprofundamento.svg)

Antes de avançar, convém fixar o vocabulário. **Pixel** é a menor unidade da imagem, correspondente a um quadrado de terreno. **Resolução espacial** é o tamanho desse quadrado: pixel de 10 metros significa que cada ponto da imagem representa 10 por 10 metros no solo. **Resolução espectral** diz quantas bandas o sensor registra e quão estreitas elas são. **Resolução radiométrica** é a sensibilidade para distinguir diferenças de energia, expressa em bits. **Resolução temporal** é o intervalo de revisita, o tempo para o satélite imagear de novo a mesma área.

## 2. Fundamentos Básicos

Na resolução espacial, o número menor indica maior detalhe. Uma imagem de 2 metros, como a câmera pancromática do CBERS-4A, distingue telhados, ruas e pequenas clareiras. Uma de 10 metros, como a do Sentinel-2, separa talhões agrícolas e manchas urbanas. Uma de 30 metros, como a do Landsat, mostra padrões regionais de uso da terra, mas mistura elementos menores que o pixel. Uma de 55 ou 64 metros, como as câmeras de larga cobertura do CBERS-4A e do Amazonia-1, serve para acompanhar fenômenos extensos, como frentes de desmatamento e queimadas, com revisita curta.

Na resolução espectral, importa o conjunto de bandas. Sensores registram faixas do visível — azul, verde e vermelho —, do infravermelho próximo, muito sensível à vegetação, do infravermelho médio, útil para umidade e áreas queimadas, e do infravermelho termal, que mede temperatura da superfície. Quanto mais bandas e mais estreitas, maior a capacidade de separar materiais parecidos. Sensores hiperespectrais registram centenas de bandas finas; os multiespectrais comuns, de quatro a treze.

Na resolução temporal, importa a frequência. O Landsat revisita a mesma área a cada 16 dias por satélite; dois satélites da série reduzem o intervalo para 8 dias. O Sentinel-2, com dois satélites, revisita em cerca de 5 dias. Câmeras de larga faixa, como a do Amazonia-1, também voltam em 5 dias, trocando detalhe por frequência. Para fenômenos rápidos, como enchentes e focos de incêndio, revisita curta vale mais que detalhe fino; para cadastro urbano, ocorre o inverso.

[[interactive:int-1]]

## 3. Aprofundamento Técnico e Mecanismos

O compromisso entre as resoluções tem explicação física e orbital. Para enxergar detalhe fino, o sensor observa uma faixa estreita do terreno a cada passagem, e por isso demora a cobrir de novo a mesma área. Para cobrir faixas largas e revisitar logo, aceita pixels maiores. O CBERS-4A ilustra bem: sua câmera WPM tem 2 metros de resolução, faixa de cerca de 92 quilômetros e revisita de 31 dias; sua câmera WFI tem 55 metros, faixa de cerca de 684 quilômetros e revisita de até 5 dias. O mesmo satélite carrega, portanto, um instrumento de detalhe e outro de vigilância frequente.

Com as bandas registradas, montam-se composições de cor. Na **cor verdadeira**, as bandas vermelha, verde e azul ocupam os canais correspondentes, e a paisagem aparece parecida com o que o olho veria. Na **falsa cor**, bandas fora do visível entram na composição: ao exibir o infravermelho próximo no canal vermelho, a vegetação sadia, que reflete muito nessa faixa, aparece em tons intensos de vermelho, enquanto água e áreas urbanas ficam escuras ou azuladas. É por isso que, em muitas imagens de prova, floresta aparece vermelha: não é erro, é escolha de bandas para realçar a vegetação.

Índices espectrais combinam bandas em contas simples. O mais conhecido é o **NDVI**, índice de vegetação por diferença normalizada, que contrasta o infravermelho próximo com o vermelho: vegetação densa e sadia tem NDVI alto; solo exposto, água e área urbana têm valores baixos ou negativos. Séries de NDVI ao longo do ano revelam o ciclo das lavouras, a seca da vegetação e a perda de cobertura florestal. Outros índices destacam água, áreas construídas e cicatrizes de queimada, sempre a partir da mesma lógica de assinatura espectral.

O radar acrescenta outra forma de imagem. Sensores de abertura sintética, os SAR, emitem micro-ondas e medem o eco, gerando imagens que dependem da rugosidade e da umidade da superfície, e não da cor. Eles atravessam nuvens e funcionam à noite, o que os torna valiosos na Amazônia nebulosa e em enchentes. Em compensação, sua leitura é menos intuitiva: superfícies lisas, como água calma, devolvem pouco sinal e aparecem escuras; áreas rugosas ou construídas devolvem muito e aparecem brilhantes.

Por fim, a resolução radiométrica decide quantos tons a imagem distingue. Um sensor de 8 bits registra 256 níveis de energia por pixel; um de 12 bits, 4.096 níveis; um de 14 bits, 16.384. Mais níveis significam separar alvos de brilho parecido, como diferentes estágios de uma lavoura ou tons próximos de água com sedimentos.

[[interactive:int-2]]

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM costuma mostrar duas imagens de datas ou resoluções diferentes e perguntar o que mudou no território, ou apresentar uma tabela de satélites e pedir o mais adequado para certa tarefa. A chave é cruzar a exigência da tarefa com a resolução correspondente: detalhe pede pixel pequeno; acompanhamento frequente pede revisita curta; separar vegetação pede bandas de infravermelho.

As armadilhas mais frequentes são quatro. Primeira: inverter a leitura da resolução espacial, achando que 30 metros é mais detalhado que 10 metros, quando pixel menor significa mais detalhe. Segunda: confundir resolução espacial com temporal, trocando tamanho do pixel por intervalo de revisita. Terceira: estranhar a vegetação vermelha da falsa cor e interpretá-la como queimada ou solo exposto. Quarta: supor que a melhor imagem é sempre a de maior detalhe, ignorando que, para fenômenos rápidos ou áreas continentais, frequência e cobertura podem importar mais.

## 5. Exemplo Resolvido Passo a Passo

Considere três tarefas. A primeira: acompanhar semanalmente a evolução de uma enchente em uma bacia hidrográfica extensa. A segunda: identificar telhados e ruas estreitas de um bairro para um cadastro municipal. A terceira: avaliar o vigor de lavouras ao longo da safra, separando áreas sadias de áreas estressadas. Qual imagem atende a cada tarefa?

Passo um: fenômeno rápido e extenso pede revisita curta e cobertura larga, mesmo com pixel maior, como câmeras de larga faixa ou o Sentinel-2; se houver nuvens, radar SAR resolve. Passo dois: detalhe urbano fino pede pixel pequeno, como os 2 metros da câmera pancromática do CBERS-4A ou imagem de drone. Passo três: vigor vegetal pede bandas do vermelho e do infravermelho próximo combinadas em NDVI, repetidas ao longo da safra. O método é traduzir a tarefa em exigência de resolução e só então escolher o sensor.

[[interactive:int-3]]

## Pontos-chave

- **Pixel e resolução espacial**: pixel menor significa mais detalhe; 2 m, 10 m e 30 m servem a tarefas distintas.
- **Resolução espectral**: número e largura das bandas; infravermelho próximo realça a vegetação.
- **Resolução temporal**: intervalo de revisita; frequência alta acompanha fenômenos rápidos.
- **Resolução radiométrica**: níveis de energia por pixel, em bits; mais níveis, mais tons distinguidos.
- **Falsa cor e NDVI**: vegetação sadia aparece vermelha na falsa cor e tem NDVI alto.
- **Compromisso central**: detalhe, cobertura e frequência raramente melhoram juntos na mesma imagem.

## Fontes

- FLORENZANO, T. G. Iniciação em sensoriamento remoto. 3. ed. São Paulo: Oficina de Textos, 2011.
- MENESES, P. R.; ALMEIDA, T. de. Introdução ao processamento de imagens de sensoriamento remoto. Brasília: UnB/CNPq, 2012.
- NOVO, E. M. L. de M. Sensoriamento remoto: princípios e aplicações. 4. ed. São Paulo: Blucher, 2010.
- INPE. Câmeras imageadoras do CBERS-4A e do Amazonia-1: materiais oficiais. São José dos Campos: INPE.
- USGS. Landsat 8-9: características dos sensores OLI e TIRS. Reston: USGS.
- INEP. Matriz de Referência do ENEM: Ciências Humanas e suas Tecnologias. Brasília: Ministério da Educação.
