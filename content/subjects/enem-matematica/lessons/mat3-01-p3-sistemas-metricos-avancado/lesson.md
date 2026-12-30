# 1.3 - Sistemas Métricos e Base Decimal (Avançado)

## 1. Intuição e Cenário Real

Numa planta em escala $1:100$, um cômodo ocupa $50\ \mathrm{cm}^2$ no papel. Qual é sua área real? Quem multiplica por cem encontra $5000\ \mathrm{cm}^2$, mas a resposta correta é $50\ \mathrm{m}^2$: a escala linear é cem, e a área escala com o quadrado, $100^2 = 10000$, de modo que $50 \cdot 10000 = 500000\ \mathrm{cm}^2 = 50\ \mathrm{m}^2$. Escalas, notação científica e unidades que não seguem a base dez são o nível avançado dos sistemas métricos.

Nesta parte, tratamos das escalas linear, superficial e volumétrica, da notação científica e ordem de grandeza, das unidades não decimais como tempo e ângulo, de unidades fora do sistema métrico e de conversões compostas com várias etapas, sempre com conferência de plausibilidade.

![Diagrama de escalas de área e volume, base sessenta do tempo e notação científica](images/sistemas-metricos-avancado.svg)

## 2. Fundamentos Básicos

Uma **escala** $1:N$ significa que cada unidade no desenho corresponde a $N$ unidades reais, na mesma unidade de comprimento. Comprimentos reais são os do desenho multiplicados por $N$; áreas, por $N^2$; volumes, por $N^3$. É o mesmo princípio do fator elevado à dimensão, agora aplicado a modelos, mapas e maquetes. Num mapa $1:50000$, um centímetro representa $50000\ \mathrm{cm} = 500\ \mathrm{m}$ reais, e uma área de $4\ \mathrm{cm}^2$ no mapa representa $4 \cdot 500^2 = 1000000\ \mathrm{m}^2 = 1\ \mathrm{km}^2$ reais.

A **notação científica** escreve um número como $a \cdot 10^k$, com $1 \le a < 10$ e $k$ inteiro. Ela é a base decimal em sua forma mais enxuta: $375000 = 3{,}75 \cdot 10^5$ e $0{,}00075 = 7{,}5 \cdot 10^{-4}$. Converter unidades com prefixos vira somar ou subtrair expoentes: $0{,}75\ \mu\mathrm{m} = 0{,}75 \cdot 10^{-6}\ \mathrm{m} = 7{,}5 \cdot 10^{-7}\ \mathrm{m}$.

A **ordem de grandeza** de um número é a potência de dez mais próxima dele, usada para estimativas rápidas. A massa da Terra é da ordem de $10^{24}\ \mathrm{kg}$; o diâmetro de uma célula, da ordem de $10^{-5}\ \mathrm{m}$. Estimar ordens de grandeza permite julgar se um resultado é plausível antes de qualquer conta exata, habilidade valiosa em questões de ciências da natureza.

Nem tudo é decimal: o tempo usa base sessenta, com $1\ \mathrm{h} = 60\ \mathrm{min} = 3600\ \mathrm{s}$, e o ângulo usa graus, minutos e segundos também em base sessenta. Assim, $2{,}5\ \mathrm{h}$ são $2$ horas e $30$ minutos, não $2$ horas e $50$ minutos: a fração de hora se multiplica por sessenta. Da mesma forma, $1{,}5$ grau é $1$ grau e $30$ minutos de arco.

## 3. Aprofundamento Técnico e Mecanismos

Unidades fora do sistema métrico aparecem em telas, aviação e navegação: a polegada vale $2{,}54\ \mathrm{cm}$ exatamente, o pé vale $12$ polegadas, cerca de $30{,}48\ \mathrm{cm}$, e a milha terrestre vale aproximadamente $1{,}609\ \mathrm{km}$. Uma tela de $55$ polegadas tem diagonal de $55 \cdot 2{,}54 = 139{,}7\ \mathrm{cm}$. O método do fator igual a um resolve essas conversões do mesmo jeito: multiplicar por $\frac{2{,}54\ \mathrm{cm}}{1\ \mathrm{pol}}$ e cancelar a polegada.

Conversões compostas encadeiam vários fatores. Um consumo de $12\ \mathrm{km/L}$ em milhas por galão, ou uma vazão de $3\ \mathrm{m}^3/\mathrm{h}$ em litros por segundo, pedem converter numerador e denominador separadamente: $3\ \mathrm{m}^3/\mathrm{h} = 3000\ \mathrm{L} / 3600\ \mathrm{s} \approx 0{,}83\ \mathrm{L/s}$. Escrever cada fator com suas unidades e cancelar sistematicamente é o que torna a conta confiável.

Em escalas de modelos, o volume é o ponto crítico: uma maquete $1:50$ de um reservatório de $100\ \mathrm{m}^3$ tem volume $100/50^3 = 100/125000 = 0{,}0008\ \mathrm{m}^3$, ou $0{,}8\ \mathrm{L}$. Quem divide só por cinquenta erra por um fator de $2500$. O mesmo cuidado vale para massa de modelos feitos do mesmo material, que escala com o volume.

Por fim, algarismos significativos e arredondamento: converter não cria precisão. Se uma medida é $3{,}2\ \mathrm{km}$, com dois algarismos significativos, escrevê-la como $3200{,}00\ \mathrm{m}$ sugere uma precisão que não existe. Em questões de estimativa, a ordem de grandeza correta vale mais que casas decimais inventadas.

## 4. Como o ENEM Cobra e Pegadinhas

Escalas de mapas e plantas, notação científica em contextos de astronomia e microbiologia, e conversões de tempo e velocidade são os formatos avançados mais cobrados. Muitas questões misturam duas conversões: escala com área, vazão com tempo, velocidade média com unidades diferentes nos dados.

As pegadinhas: primeira, aplicar a escala linear à área ou ao volume, esquecendo o quadrado e o cubo. Segunda, tratar tempo como decimal, lendo $2{,}5\ \mathrm{h}$ como duas horas e cinquenta minutos ou $1{,}20\ \mathrm{h}$ como uma hora e vinte minutos, quando são uma hora e doze minutos. Terceira, errar o expoente na notação científica ao deslocar a vírgula, especialmente com números menores que um. Quarta, confundir ordem de grandeza com o próprio número, ou escolher a potência errada quando o coeficiente passa de $\sqrt{10} \approx 3{,}16$ no critério mais fino.

Quinta pegadinha: polegada e pé tratados como decimais, ou milha confundida com quilômetro em distâncias de corrida. Sexta: em vazão e consumo, converter só o numerador e esquecer o denominador, como passar de metros cúbicos por hora para litros sem ajustar a hora para segundos. O antídoto continua sendo escrever unidades em cada fator e conferir a plausibilidade final.

## 5. Exemplo Resolvido Passo a Passo

Num mapa em escala $1:25000$, uma reserva florestal ocupa $16\ \mathrm{cm}^2$. Qual é sua área real em hectares? Um drone sobrevoa a reserva a $36\ \mathrm{km/h}$; quantos minutos leva para percorrer $3\ \mathrm{km}$ em linha reta?

Passo um: a escala linear é $25000$, logo áreas escalam por $25000^2$. A área real é $16 \cdot 25000^2\ \mathrm{cm}^2$. Como $1\ \mathrm{cm}$ no mapa representa $25000\ \mathrm{cm} = 250\ \mathrm{m}$ reais, cada centímetro quadrado representa $250^2 = 62500\ \mathrm{m}^2$. A área real é $16 \cdot 62500 = 1000000\ \mathrm{m}^2$.

Passo dois: convertendo para hectares, com $1\ \mathrm{ha} = 10000\ \mathrm{m}^2$, obtemos $1000000/10000 = 100\ \mathrm{ha}$.

Passo três: a velocidade é $36\ \mathrm{km/h} = 10\ \mathrm{m/s}$, dividindo por $3{,}6$. Percorrer $3\ \mathrm{km} = 3000\ \mathrm{m}$ leva $3000/10 = 300$ segundos, ou $5$ minutos. Conferindo em horas: $3/36 = 1/12$ de hora, que são $5$ minutos, e não $0{,}083$ minuto nem oito minutos e pouco: a fração de hora se converte multiplicando por sessenta.

## 6. Conexões e Treino Guiado

Escalas e ordens de grandeza se encontram na leitura de fenômenos extremos. A distância da Terra ao Sol é cerca de $1{,}5 \cdot 10^{11}\ \mathrm{m}$, enquanto o raio de um átomo é da ordem de $10^{-10}\ \mathrm{m}$: são vinte e uma ordens de grandeza de diferença, e só a notação científica torna essa comparação enunciável. Sem potências de dez, nem a astronomia nem a nanotecnologia conseguiriam escrever seus números de forma utilizável.

Um treino avançado combina escala com notação científica: num mapa $1:1000000$, uma distância de $3{,}5\ \mathrm{cm}$ representa $3{,}5 \cdot 10^6\ \mathrm{cm} = 35\ \mathrm{km}$ reais. Escrever a escala como potência de dez simplifica a conta e mostra que mapas de país inteiro são, no fundo, conversões de unidade com fator um milhão.

Também vale praticar a conversão de taxas compostas do cotidiano: um chuveiro de $5500\ \mathrm{W}$ ligado por $10$ minutos consome $5500 \cdot (10/60)\ \mathrm{Wh} \approx 917\ \mathrm{Wh}$, ou $0{,}917\ \mathrm{kWh}$. Aqui convertem-se minutos para horas, em base sessenta, e watts-hora para quilowatts-hora, em base decimal, na mesma conta. Misturar as duas bases sem confundir é exatamente a habilidade que este nível treina.

Para consolidar, adote um protocolo final em qualquer problema de medidas: identifique as grandezas e suas unidades, uniformize antes de calcular, eleve fatores à dimensão quando houver área ou volume, trate tempo em base sessenta, escreva unidades em cada etapa e confira a plausibilidade da ordem de grandeza. Com esse protocolo, sistemas métricos deixam de ser uma tabela para decorar e viram um método para pensar quantidades.

## Pontos-chave

- Escala $1:N$: comprimentos multiplicam por $N$, áreas por $N^2$, volumes por $N^3$.
- Notação científica: $a \cdot 10^k$ com $1 \le a < 10$; prefixos viram expoentes de dez.
- Ordem de grandeza estima a potência de dez mais próxima e julga plausibilidade.
- Tempo e ângulo são base sessenta: fração de hora multiplica por sessenta, nunca se lê como decimal.
- Conversões compostas convertem numerador e denominador, com unidades escritas e canceladas em cada fator.

## Fontes

- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
- INMETRO. Sistema Internacional de Unidades (SI). Rio de Janeiro: Inmetro.
- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
