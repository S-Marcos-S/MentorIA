# 1.2 - Sistemas Métricos e Base Decimal (Aprofundamento)

## 1. Intuição e Cenário Real

Um metro quadrado tem quantos centímetros quadrados? A resposta apressada é cem, mas a correta é dez mil: um quadrado de $1\ \mathrm{m}$ de lado mede $100\ \mathrm{cm}$ de lado, e sua área é $100 \cdot 100 = 10000\ \mathrm{cm}^2$. Esse é o erro de conversão mais famoso das provas, e ele nasce de aplicar à área o fator do comprimento.

A regra geral é elegante: o fator de conversão se eleva à dimensão da grandeza. Comprimento, uma dimensão, fator dez por degrau; área, duas dimensões, fator cem; volume, três dimensões, fator mil. Nesta parte, aprofundamos área, volume, a ponte com a capacidade, medidas agrárias e a conversão de velocidade, onde duas unidades mudam ao mesmo tempo.

![Diagrama dos fatores de conversão por dimensão e da ponte entre volume e capacidade](images/sistemas-metricos-aprofundamento.svg)

## 2. Fundamentos Básicos

As unidades de área são quadrados das de comprimento: $\mathrm{km}^2$, $\mathrm{hm}^2$, $\mathrm{dam}^2$, $\mathrm{m}^2$, $\mathrm{dm}^2$, $\mathrm{cm}^2$, $\mathrm{mm}^2$. Entre degraus vizinhos, o fator é $10^2 = 100$: descer multiplica por cem, subir divide por cem. Assim, $1\ \mathrm{m}^2 = 100\ \mathrm{dm}^2 = 10000\ \mathrm{cm}^2$, e $1\ \mathrm{km}^2 = 1000000\ \mathrm{m}^2$. Converter $2{,}5\ \mathrm{m}^2$ para centímetros quadrados pede dois degraus descendo, ou seja, multiplicar por $10000$: $25000\ \mathrm{cm}^2$.

As unidades de volume são cubos: $\mathrm{m}^3$, $\mathrm{dm}^3$, $\mathrm{cm}^3$, com fator $10^3 = 1000$ entre degraus vizinhos. Um cubo de $1\ \mathrm{m}$ de aresta mede $100\ \mathrm{cm}$ de aresta e tem volume $100^3 = 1000000\ \mathrm{cm}^3$. Logo, $1\ \mathrm{m}^3 = 1000\ \mathrm{dm}^3 = 1000000\ \mathrm{cm}^3$.

A ponte entre volume e capacidade é dada por três igualdades que devem estar na ponta da língua: $1\ \mathrm{dm}^3 = 1\ \mathrm{L}$, $1\ \mathrm{m}^3 = 1000\ \mathrm{L}$ e $1\ \mathrm{cm}^3 = 1\ \mathrm{mL}$. Elas permitem passar das dimensões de um reservatório, medidas em metros, para a capacidade em litros, que é como as questões costumam pedir a resposta.

Nas medidas agrárias, o hectare é a unidade usual: $1\ \mathrm{ha} = 10000\ \mathrm{m}^2$, que é a área de um quadrado de $100\ \mathrm{m}$ de lado, ou seja, $1\ \mathrm{hm}^2$. O are vale $100\ \mathrm{m}^2$, e $1\ \mathrm{ha} = 100\ \mathrm{a}$. Um quilômetro quadrado tem $100$ hectares.

## 3. Aprofundamento Técnico e Mecanismos

O método do fator igual a um continua valendo, agora com o fator elevado à dimensão. Para converter $3\ \mathrm{m}^2$ em centímetros quadrados, multiplicamos por $\left(\frac{100\ \mathrm{cm}}{1\ \mathrm{m}}\right)^2 = \frac{10000\ \mathrm{cm}^2}{1\ \mathrm{m}^2}$, obtendo $30000\ \mathrm{cm}^2$. Elevar o fator à potência certa é o gesto que separa o acerto do erro clássico. O mesmo vale para volume, com o fator ao cubo.

Na velocidade, duas unidades mudam ao mesmo tempo: quilômetros por hora para metros por segundo. Como $1\ \mathrm{km} = 1000\ \mathrm{m}$ e $1\ \mathrm{h} = 3600\ \mathrm{s}$, temos $1\ \mathrm{km/h} = \frac{1000}{3600}\ \mathrm{m/s} = \frac{1}{3{,}6}\ \mathrm{m/s}$. Portanto, de $\mathrm{km/h}$ para $\mathrm{m/s}$ divide-se por $3{,}6$, e de $\mathrm{m/s}$ para $\mathrm{km/h}$ multiplica-se por $3{,}6$. Assim, $72\ \mathrm{km/h} = 20\ \mathrm{m/s}$ e $15\ \mathrm{m/s} = 54\ \mathrm{km/h}$.

A densidade também combina unidades: $1\ \mathrm{g/cm}^3 = 1000\ \mathrm{kg/m}^3$, pois o numerador multiplica por mil ao passar de grama para quilograma na razão inversa e o denominador, sendo volume, traz fator um milhão, com saldo mil. A água tem densidade aproximadamente $1\ \mathrm{g/cm}^3$, ou $1000\ \mathrm{kg/m}^3$, o que explica por que um litro de água tem massa perto de um quilograma.

Em problemas de reservatório, o roteiro é: calcular o volume com as dimensões numa única unidade, converter para metros cúbicos ou decímetros cúbicos e atravessar a ponte para litros. Uma caixa de $2\ \mathrm{m}$ por $1{,}5\ \mathrm{m}$ por $1\ \mathrm{m}$ tem volume $3\ \mathrm{m}^3$, ou seja, $3000\ \mathrm{L}$ de capacidade.

## 4. Como o ENEM Cobra e Pegadinhas

Área, volume e capacidade estão entre os temas mais cobrados do ENEM, em contextos de construção, agricultura, consumo de água e embalagens. A conversão costuma ser a etapa decisiva: a geometria é simples, mas a resposta é pedida em outra unidade.

As pegadinhas são as esperadas. Primeira: usar fator dez ou cem onde o correto é cem ou mil, o erro do metro quadrado igual a cem centímetros quadrados. Segunda: esquecer a ponte volume-capacidade e entregar a resposta em metros cúbicos quando o pedido é em litros. Terceira: converter só uma das dimensões de um retângulo ou paralelepípedo, misturando metros com centímetros no produto. Quarta: na velocidade, multiplicar por $3{,}6$ quando deveria dividir; a conferência é que o número em metros por segundo é menor que o número em quilômetros por hora para a mesma velocidade.

Quinta pegadinha: hectare tratado como $1000\ \mathrm{m}^2$ em vez de $10000\ \mathrm{m}^2$. Sexta: em vazão, misturar litros por minuto com metros cúbicos por hora sem converter as duas unidades, a de volume e a de tempo. O antídoto é sempre o mesmo: escrever as unidades em cada etapa e só cancelar o que realmente cancela.

## 5. Exemplo Resolvido Passo a Passo

Uma piscina retangular tem $8\ \mathrm{m}$ de comprimento, $5\ \mathrm{m}$ de largura e $1{,}5\ \mathrm{m}$ de profundidade. Qual é sua capacidade em litros? Se ela for revestida com azulejos de $20\ \mathrm{cm}$ por $20\ \mathrm{cm}$ no fundo, quantos azulejos são necessários, sem considerar perdas?

Passo um: o volume é $8 \cdot 5 \cdot 1{,}5 = 60\ \mathrm{m}^3$. Pela ponte, $1\ \mathrm{m}^3 = 1000\ \mathrm{L}$, logo a capacidade é $60000\ \mathrm{L}$.

Passo dois: a área do fundo é $8 \cdot 5 = 40\ \mathrm{m}^2$. Cada azulejo tem área $0{,}2 \cdot 0{,}2 = 0{,}04\ \mathrm{m}^2$, convertendo os centímetros para metros antes de multiplicar. O número de azulejos é $40 / 0{,}04 = 1000$.

Repare nos dois gestos de conversão: volume para capacidade pela ponte dos mil litros, e centímetros para metros antes do produto de áreas. Quem convertesse a área do azulejo como $400\ \mathrm{cm}^2$ e a do fundo como $400000\ \mathrm{cm}^2$ chegaria ao mesmo mil, desde que usasse o fator dez mil entre metro quadrado e centímetro quadrado. Os dois caminhos são válidos; o erro está em misturar unidades no meio da conta.

## 6. Conexões e Treino Guiado

O princípio do fator elevado à dimensão aparece também em preços e custos. Se um terreno quadrado dobra o lado, a área quadruplica, e o preço por metro quadrado constante implica preço total quatro vezes maior. Se uma embalagem cúbica dobra a aresta, o volume multiplica por oito, e é por isso que embalagens maiores costumam ser proporcionalmente mais baratas: a área do material cresce com o quadrado, mas o conteúdo cresce com o cubo. Essa comparação entre superfície e volume explica desde o formato de garrafas até a economia de escala em reservatórios.

Um exercício de consolidação: um aquário de $60\ \mathrm{cm}$ por $40\ \mathrm{cm}$ por $50\ \mathrm{cm}$ tem volume $120000\ \mathrm{cm}^3$. Convertendo, são $120\ \mathrm{dm}^3$, ou $120\ \mathrm{L}$, e a massa da água é perto de $120\ \mathrm{kg}$. Repare na cadeia de conversões: centímetros cúbicos para decímetros cúbicos divide por mil, decímetros cúbicos viram litros pela ponte, e litros de água viram quilogramas pela densidade. Três gestos encadeados, cada um conferido pelo sentido.

Também é útil treinar a conversão de áreas de terrenos: um lote de $12\ \mathrm{m}$ por $30\ \mathrm{m}$ tem $360\ \mathrm{m}^2$, ou $0{,}036\ \mathrm{ha}$. Já uma fazenda de $250\ \mathrm{ha}$ tem $2{,}5\ \mathrm{km}^2$. Alternar entre metros quadrados, hectares e quilômetros quadrados conforme a escala do problema é parte da fluência métrica, e a escolha da unidade adequada torna os números legíveis.

Feche com a conferência dimensional: toda resposta deve carregar sua unidade, e a unidade deve ser do tipo pedido. Se o pedido é capacidade e a resposta está em metros quadrados, algo se perdeu no caminho. Tratar a unidade como parte do número, e não como enfeite, é o hábito que separa quem converte com segurança de quem apenas desloca vírgulas.

## Pontos-chave

- O fator de conversão se eleva à dimensão: comprimento dez, área cem, volume mil por degrau.
- $1\ \mathrm{m}^2 = 10000\ \mathrm{cm}^2$ e $1\ \mathrm{m}^3 = 1000000\ \mathrm{cm}^3$; nunca use o fator do comprimento em área e volume.
- Ponte volume-capacidade: $1\ \mathrm{dm}^3 = 1\ \mathrm{L}$, $1\ \mathrm{m}^3 = 1000\ \mathrm{L}$, $1\ \mathrm{cm}^3 = 1\ \mathrm{mL}$.
- Hectare: $1\ \mathrm{ha} = 10000\ \mathrm{m}^2$; $1\ \mathrm{km}^2 = 100\ \mathrm{ha}$.
- Velocidade: $\mathrm{km/h}$ para $\mathrm{m/s}$ divide por $3{,}6$; o caminho inverso multiplica.

## Fontes

- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
- INMETRO. Sistema Internacional de Unidades (SI). Rio de Janeiro: Inmetro.
- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
