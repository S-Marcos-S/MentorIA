# 05.3 - Convenções Cartográficas - Avançado

## 1. Intuição e Cenário Real

Nem todo mapa serve para localizar lugares. Muitos servem para mostrar como um fenômeno se distribui pelo espaço: onde chove mais, onde a população se concentra, onde o desmatamento avança, por onde circulam mercadorias e pessoas. Esses são os mapas temáticos, construídos sobre uma base cartográfica — contornos de países, estados ou municípios — à qual se sobrepõe um tema representado por cores, símbolos, linhas ou deformações deliberadas da própria forma dos territórios.

A frase central desta aula é a seguinte: **cada tipo de dado pede um modo de representação — valores relativos pedem cores graduadas por área, quantidades absolutas pedem símbolos proporcionais, fenômenos contínuos pedem isolinhas, deslocamentos pedem fluxos e comparações de grandeza podem deformar as áreas na anamorfose**. Escolher o modo errado, ou ler o mapa sem perceber qual modo foi usado, produz conclusões falsas mesmo com dados corretos.

![Diagrama da aula](images/convencoes-cartograficas-05-p3-avancado.svg)

Antes de avançar, convém fixar o vocabulário. **Mapa temático** é a representação da distribuição espacial de um fenômeno específico sobre uma base cartográfica. **Mapa coroplético** pinta áreas com tons graduados conforme classes de valores, em geral relativos, como taxas e densidades. **Símbolos proporcionais** são figuras cujo tamanho cresce com a quantidade absoluta representada. **Isolinhas** unem pontos de mesmo valor de um fenômeno contínuo, como temperatura ou altitude. **Anamorfose**, ou cartograma anamórfico, deforma a área dos territórios para torná-la proporcional a uma variável, como população ou produto interno bruto.

## 2. Fundamentos Básicos

A leitura de um mapa temático começa antes das cores. Primeiro, o título indica a variável, a unidade e o período: não é o mesmo mapear "casos de dengue" e "casos de dengue por cem mil habitantes". Depois, a legenda mostra as classes de valores e o que cada tom ou símbolo significa. Em seguida, a fonte e a data permitem julgar a origem e a atualidade dos dados. Só então se descreve o padrão espacial — concentrações, vazios, gradientes, corredores — e se relaciona esse padrão ao fenômeno perguntado, sem atribuir causalidade apenas porque duas manchas coloridas coincidem.

No mapa coroplético, áreas administrativas recebem tons de uma mesma cor, do mais suave ao mais intenso, conforme a classe em que se enquadram. O método combina com valores relativos — densidade demográfica, taxa de alfabetização, percentual de domicílios com saneamento — porque normaliza pelo tamanho da população ou da área. Usar coroplético com quantidades absolutas distorce a leitura: estados populosos tendem a acumular mais casos de quase tudo, e o mapa passaria a mostrar, no fundo, onde mora mais gente. Outra cautela é o tamanho das unidades: municípios extensos e pouco povoados ocupam grande área visual e podem dominar a impressão, mesmo com valores baixos.

Os símbolos proporcionais resolvem o problema inverso: representam quantidades absolutas por círculos, quadrados ou barras cujo tamanho acompanha o valor. Num mapa da produção industrial por cidade, círculos maiores marcam os maiores polos, independentemente da área do município. Os mapas de pontos, por sua vez, distribuem pontos de valor fixo — cada ponto vale, por exemplo, mil habitantes — e revelam concentrações e vazios com grande força visual. Já os mapas de fluxo usam setas cuja espessura ou intensidade indica direção e volume de deslocamentos, como migrações, exportações e tráfego aéreo.

As isolinhas tratam fenômenos que variam continuamente pelo espaço. Isotermas unem pontos de mesma temperatura, isoietas ligam pontos de mesma precipitação, isóbaras conectam pontos de mesma pressão atmosférica e curvas de nível unem pontos de mesma altitude. Entre duas isolinhas, o valor é intermediário, e o espaçamento entre elas indica a rapidez da variação: isolinhas próximas, mudança brusca; isolinhas afastadas, mudança gradual. É o mesmo princípio de leitura das curvas de nível, aplicado a outros fenômenos.

[[interactive:int-1]]

## 3. Aprofundamento Técnico e Mecanismos

A anamorfose leva a representação ao extremo: ela abandona a fidelidade das áreas reais para que o tamanho de cada território no desenho seja proporcional à variável analisada. Numa anamorfose da população mundial, Índia e China aparecem enormes, enquanto Rússia, Canadá e Austrália, extensos e menos povoados, encolhem. No Brasil, uma anamorfose populacional por estado amplia São Paulo, Minas Gerais e Rio de Janeiro e reduz Amazonas e Pará, de grande área e baixa densidade. A deformação é intencional e informativa: torna visível, de relance, a desigualdade de distribuição que um mapa convencional esconderia atrás dos contornos habituais.

Convém distinguir a anamorfose de representações vizinhas. O mapa coroplético mantém as formas e apenas colore as áreas; a anamorfose altera as próprias áreas. O cartograma de fluxos mostra deslocamentos por setas, enquanto a anamorfose mostra um estoque, uma quantidade acumulada em cada território. A hipsometria colore faixas de altitude sem deformar contornos. Reconhecer a técnica pelo desenho — territórios inflados ou encolhidos em relação ao formato conhecido — é o primeiro passo para não interpretar a área desenhada como área real.

Mapas temáticos também carregam escolhas que influenciam a leitura. Os limites das classes na legenda podem acentuar ou suavizar contrastes: classes estreitas no topo da escala fazem poucos lugares parecerem extremos; classes largas escondem diferenças internas. A paleta de cores orienta a emoção do leitor, com vermelhos sugerindo alerta e verdes sugerindo normalidade, mesmo quando os valores são neutros. E a unidade territorial escolhida muda o padrão: dados por estado suavizam desigualdades que apareceriam por município, enquanto dados por setor censitário revelam contrastes dentro da mesma cidade. Ler criticamente é perguntar quem fez o mapa, com quais dados, em que ano e com que recorte.

No ENEM, essa leitura crítica se combina com conteúdo geográfico. Um mapa de densidade demográfica pode sustentar uma questão sobre urbanização; um mapa de isoietas, sobre climas e agricultura; uma anamorfose de emissões de carbono, sobre geopolítica e responsabilidade ambiental. A habilidade cobrada é interpretar a representação e relacioná-la ao fenômeno, eliminando alternativas que afirmam mais do que o mapa permite concluir — por exemplo, inferir a causa de um padrão apenas pela coincidência das cores, ou tratar valores relativos como se fossem absolutos.

[[interactive:int-2]]

## 4. Como o ENEM Cobra e Pegadinhas

As questões mais exigentes apresentam dois mapas do mesmo fenômeno em representações diferentes — um coroplético de taxas e um de símbolos proporcionais de totais, por exemplo — e pedem a conclusão compatível com ambos. Outras mostram uma anamorfose e pedem a variável que explica a deformação, ou apresentam classes de legenda e pedem o município ou estado enquadrado em determinada faixa. Em todos os casos, o caminho é o mesmo: título e unidade, legenda e classes, fonte e data, padrão espacial, e só então a relação com o comando da questão.

As armadilhas mais frequentes são quatro. Primeira: confundir quantidade absoluta com taxa, concluindo que o lugar com mais casos é o de maior risco, quando sua população também é muito maior. Segunda: ler a área desenhada numa anamorfose como área territorial real, afirmando que um país "cresceu" ou é geograficamente maior. Terceira: ignorar as classes da legenda e comparar tons de mapas diferentes como se tivessem a mesma escala de valores. Quarta: atribuir causalidade direta a uma coincidência espacial, sem considerar outros fatores que o mapa não mostra.

## 5. Exemplo Resolvido Passo a Passo

Considere dois mapas do Brasil sobre a mesma doença num mesmo ano. O primeiro, coroplético, mostra a taxa de casos por cem mil habitantes, com tons mais intensos em estados do Norte. O segundo, de símbolos proporcionais, mostra o número absoluto de casos, com os maiores círculos em São Paulo e Minas Gerais. Pergunta-se onde o risco individual de contrair a doença é maior e onde se concentra o maior número de doentes.

Passo um: ler os títulos e as unidades separa os dois fenômenos — taxa num mapa, total no outro. Passo dois: no coroplético, os tons intensos do Norte indicam maior taxa, ou seja, maior risco por habitante, ainda que a população total seja menor. Passo três: nos símbolos proporcionais, os círculos maiores no Sudeste indicam maior número absoluto de casos, reflexo da grande população. Passo quatro: as duas conclusões coexistem sem contradição, porque respondem a perguntas diferentes. Quem troca os mapas de lugar erra a questão: risco se lê na taxa, volume se lê no total.

[[interactive:int-3]]

## Pontos-chave

- **Mapa temático**: distribuição de um fenômeno sobre uma base cartográfica; leia título, unidade, legenda, fonte e data.
- **Coroplético**: tons graduados por área, adequado a taxas, densidades e percentuais.
- **Símbolos proporcionais e pontos**: tamanho ou quantidade de pontos para valores absolutos e concentrações.
- **Isolinhas**: pontos de mesmo valor em fenômenos contínuos; espaçamento indica rapidez da variação.
- **Fluxos**: setas de direção e volume para migrações, comércio e transportes.
- **Anamorfose**: área desenhada proporcional à variável, não ao território real; Índia e China enormes na população mundial.
- **Leitura crítica**: classes da legenda, cores e recorte territorial influenciam o padrão percebido.

## Fontes

- MARTINELLI, M. Mapas da geografia e cartografia temática. São Paulo: Contexto, 2003.
- IBGE. Atlas geográfico escolar. Rio de Janeiro: IBGE.
- IBGE. Noções básicas de cartografia. Rio de Janeiro: IBGE, 1999.
- FITZ, P. R. Cartografia básica. São Paulo: Oficina de Textos, 2008.
- ARCHELA, R. S.; THÉRY, H. Orientação metodológica para construção e leitura de mapas temáticos. Confins, n. 3, 2008.
- INEP. Matriz de Referência do ENEM: Ciências Humanas e suas Tecnologias. Brasília: Ministério da Educação.
