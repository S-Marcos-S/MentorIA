# 03.2 - Escala Cartográfica - Aprofundamento

## 1. Intuição e Cenário Real

Saber o que é escala é apenas metade do caminho; a outra metade é calcular com ela sem tropeçar nas unidades. As situações são sempre as mesmas três: conhecendo a medida no mapa e a escala, descobrir a distância real; conhecendo a distância real e a escala, descobrir quanto ela ocupará no papel; conhecendo a medida no mapa e a distância real, descobrir qual é a escala do documento. Quem domina essas três operações e a conversão entre centímetros, metros e quilômetros resolve praticamente qualquer questão cartográfica de prova.

A frase central desta aula é a seguinte: **toda conta de escala nasce da proporção $E = \dfrac{d}{D} = \dfrac{1}{N}$, em que $d$ é a medida no desenho, $D$ é a medida real e $N$ é o denominador da escala**. Dessa única igualdade saem as três fórmulas de trabalho: $D = d \times N$, $d = \dfrac{D}{N}$ e $N = \dfrac{D}{d}$. O segredo não está em decorar três fórmulas, e sim em enxergar que são a mesma proporção rearranjada conforme a incógnita, sempre com $d$ e $D$ expressos na mesma unidade.

![Diagrama da aula](images/escala-cartografica-03-p2-aprofundamento.svg)

Antes de avançar, convém fixar as conversões que sustentam todas as contas. Um metro reúne $100$ centímetros. Um quilômetro reúne $1.000$ metros e, portanto, $100.000$ centímetros. Um hectare, unidade comum em áreas rurais, vale $10.000$ metros quadrados, o quadrado de $100$ metros de lado. Com esses três valores na ponta da língua, nenhuma conversão de escala exige calculadora.

## 2. Fundamentos Básicos

Para achar a **distância real**, multiplica-se a medida do mapa pelo denominador e converte-se o resultado. Num mapa de $1:250.000$, duas cidades separadas por $6$ centímetros distam $D = 6 \times 250.000 = 1.500.000$ centímetros no terreno; dividindo por $100.000$, chega-se a $15$ quilômetros. O atalho equivalente é converter primeiro o denominador: em $1:250.000$, cada centímetro vale $2{,}5$ quilômetros, e $6 \times 2{,}5 = 15$ quilômetros. Os dois caminhos dão o mesmo resultado; escolha o que deixar a conta menor.

Para achar a **medida no mapa**, faz-se o caminho inverso: converte-se a distância real para centímetros e divide-se pelo denominador. Uma estrada reta de $15$ quilômetros, desenhada em $1:500.000$, ocupa $d = \dfrac{1.500.000}{500.000} = 3$ centímetros no papel, porque $15$ quilômetros são $1.500.000$ centímetros. Esse tipo de conta aparece quando a questão pergunta quanto um trecho real ocupará numa planta ou numa carta de determinada escala.

Para achar o **denominador desconhecido**, divide-se a distância real, em centímetros, pela medida do mapa. Se um trecho de $150$ quilômetros ocupa $6$ centímetros num mapa sem escala indicada, então $N = \dfrac{15.000.000}{6} = 2.500.000$, e a escala do documento é $1:2.500.000$. É assim que se recupera a escala de um mapa recortado, de uma imagem de satélite impressa ou de uma figura de prova cuja indicação foi omitida de propósito.

[[interactive:int-1]]

## 3. Aprofundamento Técnico e Mecanismos

Com a **escala gráfica**, o cálculo vira regra de três simples usando a barra como referência. Se um segmento da barra mede $2$ centímetros no papel e está rotulado como $10$ quilômetros, cada centímetro vale $5$ quilômetros; dois pontos separados por $7$ centímetros distam, portanto, $35$ quilômetros. Não é preciso conhecer o denominador: a barra já entrega a equivalência, e a proporção faz o resto. O mesmo raciocínio vale quando o segmento não mede exatamente $1$ centímetro, situação comum em figuras redimensionadas.

O ponto mais cobrado e mais errado é o cálculo de **áreas**. A escala é uma relação entre comprimentos, mas uma área tem duas dimensões, e as duas são reduzidas ao mesmo tempo. Por isso, a área real é a área medida no mapa multiplicada pelo denominador ao quadrado: $A_{real} = A_{mapa} \times N^{2}$, com as áreas na mesma unidade. Em $1:20.000$, um quadradinho de $1$ centímetro de lado representa um quadrado de $200$ metros por $200$ metros, ou seja, $40.000$ metros quadrados, equivalentes a $4$ hectares. Quem multiplica a área apenas por $N$, sem elevar ao quadrado, erra por um fator enorme.

O caminho mais seguro para áreas é converter os lados primeiro e multiplicar depois. Um parque retangular de $4$ centímetros por $3$ centímetros num mapa de $1:50.000$ tem lados reais de $2$ quilômetros e $1{,}5$ quilômetro, pois cada centímetro vale $0{,}5$ quilômetro; sua área real é $2 \times 1{,}5 = 3$ quilômetros quadrados. Convertendo lado a lado, o quadrado da redução entra na conta de forma natural, sem precisar lembrar da fórmula pronta.

Há ainda o caso das fotografias aéreas e das imagens de satélite impressas, em que a escala raramente vem indicada de forma direta. Nesses documentos, o caminho é o do denominador desconhecido: escolhe-se uma feição de tamanho real conhecido, como um quarteirão, uma pista ou um trecho de rodovia, mede-se essa feição na imagem e divide-se o valor real, em centímetros, pela medida obtida. Com a escala reconstruída, todas as demais distâncias e áreas da imagem passam a ser calculáveis pelo mesmo método. É uma aplicação direta da proporção, muito explorada em questões que apresentam a imagem sem a indicação numérica e fornecem apenas uma referência de tamanho.

Dois cuidados finais completam o método. Primeiro, a escala converte o comprimento da linha que foi medida: se a questão pede distância em linha reta, mede-se a reta; se pede o trajeto de uma estrada sinuosa ou de um rio, o comprimento deve seguir as curvas, com fio ou barbante sobre o mapa, antes de aplicar a proporção. Segundo, conferir a ordem de grandeza: um resultado de $15.000$ quilômetros entre cidades vizinhas ou de $15$ metros entre capitais denuncia erro de conversão antes mesmo de olhar as alternativas.

[[interactive:int-2]]

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM gosta de disfarçar a conta de escala dentro de contextos: a extensão de uma área desmatada medida numa imagem, o tamanho de um lote numa planta urbana, a distância percorrida por uma equipe de campo ou o comprimento de uma rodovia projetada. A habilidade cobrada é traduzir o enunciado para a proporção certa, e não apenas executar multiplicações. Ler a pergunta até o fim, para saber se ela pede comprimento ou área e em qual unidade a resposta deve sair, evita a maior parte dos erros.

As armadilhas mais frequentes são quatro. Primeira: esquecer de converter centímetros para quilômetros, entregando um número cem mil vezes maior que o esperado. Segunda: aplicar o denominador uma única vez em problema de área, quando o correto é elevá-lo ao quadrado. Terceira: medir a distância em linha reta quando o enunciado fala do trajeto ao longo de uma estrada ou de um rio. Quarta: usar a escala numérica impressa numa figura que foi ampliada ou reduzida em relação ao original, situação em que só a barra gráfica, se existir, continua confiável.

## 5. Exemplo Resolvido Passo a Passo

Considere uma reserva florestal desenhada como um retângulo de $5$ centímetros por $4$ centímetros numa carta de escala $1:100.000$. Pergunta-se: qual é a área real da reserva, em quilômetros quadrados? E quantos centímetros ocuparia, nessa mesma carta, uma trilha reta de $8$ quilômetros dentro da reserva?

Passo um: em $1:100.000$, cada centímetro vale $1$ quilômetro, de modo que os lados reais medem $5$ quilômetros e $4$ quilômetros. Passo dois: multiplicando os lados, a área real é $5 \times 4 = 20$ quilômetros quadrados. Repare que a área no papel é $20$ centímetros quadrados e, numericamente, o resultado coincidiu porque $1$ centímetro vale exatamente $1$ quilômetro nessa escala; em outra escala, a conversão lado a lado continua sendo o caminho seguro. Passo três: para a trilha, $d = \dfrac{D}{N}$; convertendo $8$ quilômetros para $800.000$ centímetros e dividindo por $100.000$, obtêm-se $8$ centímetros no papel. O método é sempre o mesmo: converter a equivalência de um centímetro, tratar comprimento e área de modos diferentes e conferir se o tamanho do resultado faz sentido.

[[interactive:int-3]]

## Pontos-chave

- **Uma proporção, três fórmulas**: $D = d \times N$, $d = \dfrac{D}{N}$ e $N = \dfrac{D}{d}$, sempre na mesma unidade.
- **Conversões básicas**: $1$ m $= 100$ cm; $1$ km $= 100.000$ cm; $1$ ha $= 10.000$ m².
- **Escala gráfica**: regra de três usando o segmento da barra como referência.
- **Áreas**: multiplicar pelo denominador ao quadrado, ou converter os lados primeiro e multiplicar depois.
- **Trajeto curvo**: medir seguindo as curvas antes de aplicar a proporção.
- **Conferência**: resultado fora da ordem de grandeza esperada indica erro de conversão.

## Fontes

- IBGE. Noções básicas de cartografia. Rio de Janeiro: IBGE, 1999.
- DUARTE, P. A. Fundamentos de cartografia. 3. ed. Florianópolis: Editora da UFSC, 2008.
- FITZ, P. R. Cartografia básica. São Paulo: Oficina de Textos, 2008.
- MARTINELLI, M. Mapas da geografia e cartografia temática. São Paulo: Contexto, 2003.
- IBGE. Manual técnico de uso da terra. 3. ed. Rio de Janeiro: IBGE, 2013.
- INEP. Matriz de Referência do ENEM: Ciências Humanas e suas Tecnologias. Brasília: Ministério da Educação.
