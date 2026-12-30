# 30 - Escala, mapas e croquis

O recenseador trabalha com o mapa do setor censitário: nele, estradas de terra, rios, comunidades e estabelecimentos aparecem reduzidos numa folha ou na tela do aparelho de coleta. A **escala** é a regra dessa redução, e saber usá-la permite estimar distâncias reais, planejar o deslocamento do dia e conferir se um estabelecimento está dentro do setor. Na prova, escala é razão e proporção disfarçadas de mapa, com uma pegadinha especial quando a pergunta é sobre área.

![Diagrama de escala de mapas](images/ibge-mt07-escala-mapas-croquis-diagrama.svg)

## 1. Intuição e Cenário Real

Um mapa é uma fotografia encolhida do território, encolhida por igual em todas as direções. Se o encolhimento foi de 50.000 vezes, cada centímetro no papel corresponde a 50.000 centímetros no terreno, ou seja, 500 metros. Essa informação vem escrita no mapa como **1 : 50.000**, lê-se **um para cinquenta mil**, e é a escala numérica. Medindo com a régua a distância entre duas comunidades, por exemplo 6 centímetros, o recenseador sabe que a distância real em linha reta é $6 \times 500 = 3.000$ metros, ou 3 quilômetros, antes mesmo de sair de casa.

O **croqui** do setor é um desenho simplificado, muitas vezes feito à mão pela equipe de supervisão, mostrando os limites do setor, as estradas, os rios e os pontos de referência. Nem sempre o croqui tem escala exata, mas o mapa oficial do setor, gerado a partir da base cartográfica do IBGE, tem. Ler legenda, orientação (a seta do norte) e escala em conjunto é o que transforma o desenho em instrumento de trabalho.

## 2. Fundamentos Básicos

**Escala** é a razão entre a medida no desenho e a medida real correspondente, nas mesmas unidades: $E = \frac{d}{D}$, em que $d$ é a distância no mapa e $D$ é a distância real. Na escala $1 : 50.000$, o denominador 50.000 indica quantas vezes a realidade foi reduzida. Quanto **maior** o denominador, **menor** a escala e maior a área representada com menos detalhe: um mapa do Brasil inteiro usa escala pequena, como $1 : 5.000.000$. Quanto **menor** o denominador, **maior** a escala e mais detalhe: a planta de um estabelecimento pode usar $1 : 1.000$, e o mapa de um setor censitário costuma ficar em escalas como $1 : 10.000$ ou $1 : 25.000$.

Para achar a **distância real**, multiplica-se a medida do mapa pelo denominador da escala e converte-se a unidade: $D = d \times N$. Exemplo: num mapa $1 : 25.000$, dois pontos distam 8 cm. A distância real é $8 \times 25.000 = 200.000$ cm, ou seja, 2.000 m, ou 2 km. Um atalho útil: em escala $1 : 100.000$, cada centímetro vale 1 km; em $1 : 50.000$, cada centímetro vale 500 m; em $1 : 10.000$, cada centímetro vale 100 m. Converter o denominador para metros ou quilômetros logo no início evita zeros perdidos no fim.

Para achar a **medida no mapa** a partir da distância real, divide-se: $d = \frac{D}{N}$, com $D$ convertido para a mesma unidade da medida do desenho. Uma estrada de 4 km, ou 400.000 cm, num mapa $1 : 50.000$ mede $400.000 \div 50.000 = 8$ cm. E para **descobrir a escala** de um mapa sem escala indicada, compara-se uma distância conhecida: se 5 cm no mapa correspondem a 2,5 km reais, ou 250.000 cm, a escala é $\frac{5}{250.000} = \frac{1}{50.000}$.

A **escala gráfica** é uma barra desenhada no mapa, dividida em trechos que representam distâncias reais, como 0, 500 m, 1 km, 1,5 km. Para usá-la, mede-se a distância entre os pontos com a régua e compara-se com o comprimento dos trechos da barra, sem fazer conta de conversão. A vantagem da escala gráfica é que, se o mapa for ampliado ou reduzido na impressão, a barra muda junto e continua correta, enquanto a escala numérica impressa ficaria errada.

## 3. Aprofundamento Técnico e Mecanismos

A pegadinha mais importante da escala aparece nas **áreas**: o fator de redução da área é o **quadrado** do denominador da escala. Se um terreno aparece no mapa como um retângulo de 2 cm por 3 cm, sua área no desenho é 6 cm². Num mapa $1 : 10.000$, cada centímetro vale 100 m, logo os lados reais são 200 m e 300 m, e a área real é $200 \times 300 = 60.000 \text{ m}^2$, ou 6 hectares. Repare: a área no desenho, 6 cm², multiplicada pelo quadrado do denominador, $10.000^2$, dá 600.000.000 cm², que convertidos são 60.000 m². Quem multiplica a área do desenho apenas pelo denominador erra por um fator enorme.

O caminho seguro para áreas é converter **os lados primeiro** e só depois multiplicar, como no exemplo acima. O mesmo vale para estimar a área de um setor censitário desenhado no mapa: mede-se o desenho, convertem-se as dimensões e calcula-se a área real, que pode então ser expressa em hectares ou quilômetros quadrados.

Escala também se combina com velocidade e tempo de deslocamento. Se duas comunidades distam 6 cm num mapa $1 : 50.000$, a distância real em linha reta é 3 km. Percorrendo a estrada de terra a 20 km/h, o tempo seria de $\frac{3}{20}$ de hora, ou 9 minutos, se a estrada fosse reta. Na prática, a estrada faz curvas e o trajeto real é maior que a distância em linha reta medida no mapa: a escala fornece a distância direta, e o planejamento deve considerar o caminho.

Na leitura do croqui e do mapa do setor, três elementos trabalham juntos: a **legenda**, que explica os símbolos de estrada, rio, limite de setor e estabelecimento; a **orientação**, geralmente a seta indicando o norte, que permite saber para que lado fica cada comunidade; e a **escala**, que dá as distâncias. Um limite de setor frequentemente segue um rio ou uma estrada, e é o mapa que permite ao recenseador decidir de que lado da linha um estabelecimento se encontra, evitando invadir o setor do colega ou deixar estabelecimento sem visita.

## 4. Como a Prova Cobra e Pegadinhas

As pegadinhas clássicas são quatro. Primeira: **esquecer de converter a unidade** no fim, respondendo 200.000 quando a pergunta pede quilômetros, ou seja, 2 km. Segunda: **inverter a escala**, dividindo em vez de multiplicar e obtendo uma distância real menor que a do desenho, o que é absurdo num mapa de redução. Terceira: **tratar área como comprimento**, multiplicando a área do desenho pelo denominador em vez de converter os lados ou usar o denominador ao quadrado. Quarta: confundir **escala grande e pequena**: $1 : 1.000$ é escala maior que $1 : 50.000$, porque o denominador é menor e o detalhe é maior, embora o número pareça menor.

Um teste de sanidade resolve as duas primeiras: a distância real tem de ser muito maior que a medida no papel, e o resultado final deve ser plausível para o contexto, quilômetros entre comunidades, metros dentro de um estabelecimento.

## 5. Exemplo Resolvido Passo a Passo

No mapa de um setor censitário em escala $1 : 25.000$, a distância em linha reta entre a sede da comunidade e um estabelecimento mede 12 cm. Um pasto retangular aparece no mesmo mapa medindo 4 cm por 2,5 cm. Qual é a distância real até o estabelecimento? Qual é a área real do pasto, em hectares?

**Passo 1: converter o denominador.** Na escala $1 : 25.000$, cada centímetro no mapa vale 25.000 cm reais, ou seja, 250 metros.

**Passo 2: distância real.** $12 \times 250 = 3.000$ metros, ou 3 quilômetros em linha reta.

**Passo 3: converter os lados do pasto.** O lado de 4 cm corresponde a $4 \times 250 = 1.000$ m. O lado de 2,5 cm corresponde a $2{,}5 \times 250 = 625$ m.

**Passo 4: área real.** $A = 1.000 \times 625 = 625.000 \text{ m}^2$. Em hectares: $625.000 \div 10.000 = 62{,}5$ ha.

**Passo 5: conferir.** A área no desenho é $4 \times 2{,}5 = 10 \text{ cm}^2$. Cada centímetro quadrado do desenho corresponde a $250 \times 250 = 62.500 \text{ m}^2$ reais, e $10 \times 62.500 = 625.000 \text{ m}^2$. Resposta: **3 quilômetros** de distância e pasto de **62,5 hectares**.

## Pontos-chave

- Escala é a razão entre a medida no desenho e a medida real: $E = \frac{d}{D}$; o denominador diz quantas vezes a realidade foi reduzida.
- Distância real é a medida do mapa vezes o denominador, com conversão de unidade no fim.
- Denominador menor significa escala maior e mais detalhe; denominador maior, escala menor e área maior representada.
- Na área, o fator é o denominador ao quadrado: converta os lados primeiro e só depois multiplique.
- A escala gráfica é uma barra graduada que continua correta mesmo se o mapa for ampliado ou reduzido.

## Fontes

- BRASIL. Ministério da Educação. **Base Nacional Comum Curricular (BNCC)** — Matemática e Geografia, Ensino Fundamental: escalas e representações cartográficas.
- FUNDAÇÃO CESGRANRIO. **Edital nº 03/2026**, Anexo III — conteúdo programático de Matemática do Recenseador.
- IBGE. **Atlas Escolar** e base cartográfica dos setores censitários — escala, legenda e orientação dos mapas.
- IBGE/ENCE. **Conhecimentos básicos para o Censo Agropecuário, Florestal e Aquícola** — apostila oficial de apoio ao Recenseador.
- DANTE, Luiz Roberto. **Matemática: Contexto e Aplicações**. São Paulo: Ática.
