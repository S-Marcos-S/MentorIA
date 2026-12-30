# 28 - Medidas, conversões e hectare

O produtor informa a área em hectares, a distância da sede em quilômetros, a produção em toneladas e o tanque em litros. O questionário do Censo Agropecuário registra essas grandezas em unidades padronizadas, e a prova de Matemática cobra saber **converter** entre elas sem errar a vírgula. A unidade mais importante desta aula é o **hectare**, a régua oficial das áreas rurais no Brasil: quem sabe que 1 hectare vale 10.000 metros quadrados resolve metade das questões de medidas.

![Diagrama de conversões e hectare](images/ibge-mt05-medidas-conversoes-hectare-diagrama.svg)

## 1. Intuição e Cenário Real

Imagine um estabelecimento de 25 hectares. Para ter noção do tamanho, pense em quadrados de 100 metros de lado: cada um desses quadrados tem exatamente 1 hectare. O estabelecimento equivale a 25 desses quadrados, ou seja, 250.000 metros quadrados. Um campo de futebol oficial tem cerca de 0,7 hectare, então 25 hectares são aproximadamente 35 campos de futebol. Essa imagem mental ajuda a perceber quando uma conversão saiu errada por um fator de dez ou de cem, o erro mais comum em questões de medidas.

O sistema métrico foi feito para facilitar: todas as conversões são multiplicações ou divisões por potências de dez. O segredo está em saber **quantas casas** a vírgula anda em cada grandeza: no comprimento, cada degrau vale 10; na área, cada degrau vale 100, porque a unidade é quadrada; no volume, cada degrau vale 1.000, porque a unidade é cúbica. Quem entende esse porquê não decora tabela: deduz.

## 2. Fundamentos Básicos

No **comprimento**, a unidade padrão é o **metro (m)**. Os múltiplos são o quilômetro (km), o hectômetro (hm) e o decâmetro (dam); os submúltiplos são o decímetro (dm), o centímetro (cm) e o milímetro (mm). Cada degrau vale 10: $1 \text{ km} = 1.000 \text{ m}$, $1 \text{ m} = 100 \text{ cm}$ e $1 \text{ cm} = 10 \text{ mm}$. Converter é andar com a vírgula: 2,5 km são $2{,}5 \times 1.000 = 2.500$ m; 350 cm são $350 \div 100 = 3{,}5$ m. Para distâncias de estrada entre comunidades, o quilômetro é a unidade natural; para a largura de uma porteira, o metro e o centímetro.

Na **área**, a unidade padrão é o **metro quadrado (m²)**, a área de um quadrado de 1 metro de lado. Como a área é comprimento vezes comprimento, cada degrau vale $10 \times 10 = 100$: $1 \text{ m}^2 = 10.000 \text{ cm}^2$, pois $100 \text{ cm} \times 100 \text{ cm} = 10.000 \text{ cm}^2$. Para grandes superfícies usa-se o **quilômetro quadrado (km²)**: $1 \text{ km}^2 = 1.000.000 \text{ m}^2$, pois $1.000 \text{ m} \times 1.000 \text{ m} = 1.000.000 \text{ m}^2$.

O **hectare (ha)** é a unidade agrária de área: $1 \text{ ha} = 10.000 \text{ m}^2$, a área de um quadrado de 100 metros de lado, que também é 1 hectômetro quadrado. Daí decorrem as conversões mais cobradas: para transformar hectares em metros quadrados, multiplica-se por 10.000, de modo que 3,5 ha são 35.000 m²; para o caminho inverso, divide-se por 10.000, de modo que 48.000 m² são 4,8 ha. E como $1 \text{ km}^2 = 1.000.000 \text{ m}^2$, dividindo por 10.000 obtemos $1 \text{ km}^2 = 100 \text{ ha}$. Um município de 850 km² tem, portanto, 85.000 hectares.

Na **massa**, a unidade padrão é o **quilograma (kg)**: $1 \text{ t} = 1.000 \text{ kg}$ para a tonelada, usada em produção e carga, e $1 \text{ kg} = 1.000 \text{ g}$. Na **capacidade**, a unidade é o **litro (L)**: $1 \text{ L} = 1.000 \text{ mL}$, e a ponte com o volume é $1 \text{ m}^3 = 1.000 \text{ L}$, de modo que um tanque de 2,5 m³ guarda 2.500 litros. No **tempo**, as conversões fogem do sistema decimal: 1 hora tem 60 minutos e 1 minuto tem 60 segundos, de modo que 2,5 horas são 2 horas e 30 minutos, e não 2 horas e 50 minutos.

## 3. Aprofundamento Técnico e Mecanismos

A regra geral das conversões métricas é montar a escada da grandeza e contar os degraus. No comprimento: km, hm, dam, m, dm, cm, mm, com fator 10 por degrau. Na área: km², hm², dam², m², dm², cm², mm², com fator 100 por degrau, lembrando que o hectare é o hm² e que o are, pouco usado, é o dam², valendo 100 m². No volume: m³, dm³, cm³, com fator 1.000 por degrau, e $1 \text{ dm}^3 = 1 \text{ L}$.

Exemplo completo: um estabelecimento tem 1,2 km² de área total. Em hectares, são $1{,}2 \times 100 = 120$ ha. Em metros quadrados, são $120 \times 10.000 = 1.200.000 \text{ m}^2$, o que confere com $1{,}2 \times 1.000.000$. Se 30% dessa área é de pastagem, são $0{,}30 \times 120 = 36$ ha de pastagem, ou 360.000 m². Repare como a conversão e a porcentagem trabalham juntas, como nas questões da prova.

Velocidade também é conversão: para passar de quilômetros por hora para metros por segundo, divide-se por 3,6; para o caminho inverso, multiplica-se por 3,6. Um veículo a 72 km/h percorre $72 \div 3{,}6 = 20$ metros por segundo. O fator 3,6 vem de $1 \text{ km} = 1.000 \text{ m}$ e $1 \text{ h} = 3.600 \text{ s}$: $1.000 \div 3.600 = \frac{1}{3{,}6}$.

Medidas agrárias tradicionais ainda aparecem na conversa com o produtor, como o **alqueire**, cujo valor varia por região: o alqueire paulista vale 24.200 m², ou 2,42 ha, e o alqueire mineiro vale 48.400 m², ou 4,84 ha. Como o valor muda conforme o estado, a prova só pode cobrar alqueire se informar a equivalência no enunciado; nesse caso, basta aplicar a conversão dada. O registro oficial do Censo, porém, é em hectares, e é para hectares que o recenseador deve converter a informação do produtor.

Por fim, atenção às unidades compostas de produtividade e densidade. Se um estabelecimento colheu 90 toneladas em 30 hectares, a produtividade é $90 \div 30 = 3$ toneladas por hectare, ou 3.000 quilogramas por hectare. Converter a unidade do numerador ou a do denominador muda o número, mas não a grandeza: 3 t/ha e 3.000 kg/ha dizem a mesma coisa.

## 4. Como a Prova Cobra e Pegadinhas

A pegadinha clássica é tratar área como comprimento: dizer que $1 \text{ m}^2 = 100 \text{ cm}^2$, quando o correto é 10.000 cm², ou que $1 \text{ km}^2 = 1.000 \text{ m}^2$, quando é 1.000.000 m². O fator da área é o quadrado do fator do comprimento. A segunda pegadinha é confundir hectare com quilômetro quadrado: 1 km² tem 100 hectares, e não o contrário. A terceira é o tempo decimal: 1,5 hora é 1 hora e 30 minutos, e 90 minutos é 1,5 hora. A quarta é trocar tonelada com quilograma ao somar produções registradas em unidades diferentes: antes de somar, converta tudo para a mesma unidade.

Um teste de sanidade rápido: o número deve crescer quando passamos para uma unidade menor e diminuir quando passamos para uma unidade maior. Se 3,5 hectares viraram 350 metros quadrados, algo está errado, porque o metro quadrado é muito menor que o hectare e o número deveria crescer muito, para 35.000.

## 5. Exemplo Resolvido Passo a Passo

Um estabelecimento tem área total de 0,85 km². Desse total, 40% é ocupado por pastagem e o restante por lavoura e mata. Quantos hectares tem a pastagem? E quantos metros quadrados tem a área de lavoura e mata?

**Passo 1: converter a área total para hectares.** Como $1 \text{ km}^2 = 100 \text{ ha}$, a área total é $0{,}85 \times 100 = 85$ ha.

**Passo 2: calcular a pastagem.** 40% de 85 ha é $0{,}40 \times 85 = 34$ ha de pastagem.

**Passo 3: calcular o restante.** Lavoura e mata ocupam $85 - 34 = 51$ ha, que são os outros 60%.

**Passo 4: converter o restante para metros quadrados.** Como $1 \text{ ha} = 10.000 \text{ m}^2$, são $51 \times 10.000 = 510.000 \text{ m}^2$.

**Passo 5: conferir.** A área total em metros quadrados é $0{,}85 \times 1.000.000 = 850.000 \text{ m}^2$. A pastagem tem $34 \times 10.000 = 340.000 \text{ m}^2$, e $340.000 + 510.000 = 850.000 \text{ m}^2$. Resposta: **34 hectares de pastagem** e **510.000 metros quadrados** de lavoura e mata.

## Pontos-chave

- No comprimento cada degrau vale 10; na área, 100; no volume, 1.000, porque as unidades são quadradas e cúbicas.
- O hectare vale 10.000 m², o quadrado de 100 metros de lado; 1 km² corresponde a 100 hectares.
- Para converter, o número cresce ao passar para unidade menor e diminui ao passar para unidade maior: use isso como teste.
- Massa: 1 t = 1.000 kg. Capacidade: 1 m³ = 1.000 L. Tempo não é decimal: 1,5 hora é 1 hora e 30 minutos.
- Antes de somar ou comparar medidas, converta tudo para a mesma unidade.

## Fontes

- BRASIL. Ministério da Educação. **Base Nacional Comum Curricular (BNCC)** — Matemática, Ensino Fundamental: grandezas e medidas.
- FUNDAÇÃO CESGRANRIO. **Edital nº 03/2026**, Anexo III — conteúdo programático de Matemática do Recenseador.
- IBGE/ENCE. **Conhecimentos básicos para o Censo Agropecuário, Florestal e Aquícola** — apostila oficial de apoio ao Recenseador.
- INMETRO. **Sistema Internacional de Unidades (SI)** — unidades de comprimento, área, massa e volume.
- DANTE, Luiz Roberto. **Matemática: Contexto e Aplicações**. São Paulo: Ática.
