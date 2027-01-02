# 06.2 - Sensoriamento Remoto - Aprofundamento

## Roteiro / transcrição

Duas imagens da mesma cidade podem contar histórias bem diferentes. Numa, cada quarteirão aparece com nitidez, mas a cena cobre só um bairro. Noutra, a cidade inteira cabe no quadro, repetida a cada poucos dias, com menos detalhe.

Toda imagem de sensoriamento remoto é definida por quatro resoluções: espacial, espectral, radiométrica e temporal. Melhorar uma delas costuma custar outra, e é esse compromisso que orienta a escolha do sensor.

A imagem é uma grade de pixels. Cada pixel guarda um número que representa a energia média refletida ou emitida pela porção de terreno correspondente, registrada banda a banda.

Resolução espacial é o tamanho do quadrado de terreno de cada pixel. Pixel de dez metros significa que cada ponto da imagem representa dez por dez metros no solo. Número menor indica maior detalhe.

Uma imagem de dois metros, como a da câmera pancromática do CBERS-4A, distingue telhados e ruas. Uma de trinta metros, como a do Landsat, mostra padrões regionais, mas mistura elementos menores que o pixel.

Resolução espectral diz quantas bandas o sensor registra e quão estreitas elas são. Além do visível, há o infravermelho próximo, sensível à vegetação, o infravermelho médio e o termal, que mede temperatura.

Resolução temporal é o intervalo de revisita, o tempo para imagear de novo a mesma área. O Landsat volta em dezesseis dias por satélite. O Sentinel-2, com dois satélites, revisita em cerca de cinco dias.

Resolução radiométrica é a sensibilidade para distinguir diferenças de energia, expressa em bits. Oito bits registram duzentos e cinquenta e seis níveis por pixel. Doze bits registram mais de quatro mil níveis.

O compromisso entre detalhe e frequência tem explicação orbital. Para enxergar detalhe fino, o sensor observa uma faixa estreita a cada passagem e demora a voltar. Faixas largas revisitam logo, com pixels maiores.

O CBERS-4A ilustra bem esse compromisso. Uma câmera tem dois metros e revisita de trinta e um dias. Outra tem cinquenta e cinco metros, faixa muito mais larga e revisita de até cinco dias.

Na composição em cor verdadeira, as bandas vermelha, verde e azul ocupam os canais correspondentes. A paisagem aparece parecida com o que o olho humano veria de cima.

Na falsa cor, bandas fora do visível entram na composição. Ao exibir o infravermelho próximo no canal vermelho, a vegetação sadia aparece em tons intensos de vermelho, e a água fica escura.

É por isso que, em muitas imagens de prova, a floresta aparece vermelha. Não é erro nem queimada: é uma escolha de bandas feita para realçar a vegetação e separar melhor os elementos.

O NDVI é um índice que contrasta o infravermelho próximo com o vermelho. Vegetação densa e sadia tem NDVI alto. Solo exposto, água e área urbana têm valores baixos ou negativos.

Séries de NDVI ao longo do ano revelam o ciclo das lavouras, a seca da vegetação e a perda de cobertura florestal. Outros índices destacam água, áreas construídas e cicatrizes de queimada.

O radar de abertura sintética emite micro-ondas e mede o eco. A imagem depende da rugosidade e da umidade da superfície, atravessa nuvens e funciona à noite, mas sua leitura é menos intuitiva, porque o brilho da imagem expressa rugosidade e umidade, e não a cor que o olho reconheceria na paisagem.

Comparar imagens de datas diferentes exige cuidado com a estação do ano. Uma lavoura recém-plantada e a mesma lavoura madura têm assinaturas bem distintas, e a vegetação de uma região seca muda de aspecto entre o período chuvoso e o período de estiagem.

Também importa a cobertura de nuvens da cena escolhida. Em regiões tropicais, muitas passagens do satélite são descartadas por nebulosidade, e a imagem útil pode demorar mais que o intervalo nominal de revisita para aparecer.

A escala de leitura completa o quadro. Padrões regionais, como frentes de expansão agrícola, aparecem bem em pixels de dezenas de metros. Já o limite exato de um lote urbano ou de uma pequena clareira pede pixel de poucos metros ou levantamento aéreo.

Índices de água e de área construída seguem a mesma lógica do NDVI, combinando bandas em que cada alvo se comporta de modo oposto. O resultado é um mapa de valores que destaca um elemento e apaga os demais.

Antes de concluir qualquer mudança, o procedimento correto é conferir data, bandas, resolução e legenda da imagem. Boa parte dos erros de interpretação nasce de comparar cenas produzidas de modos diferentes como se fossem equivalentes.

Em resumo, a tarefa define a resolução exigida. Detalhe pede pixel pequeno. Fenômeno rápido pede revisita curta. Vigor vegetal pede infravermelho e NDVI. Nenhuma imagem maximiza tudo ao mesmo tempo, e reconhecer esse limite é o primeiro passo para interpretar qualquer cena de satélite com segurança.
