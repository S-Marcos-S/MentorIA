# 1.1 - Sistemas Métricos e Base Decimal (Fundamentos)

## 1. Intuição e Cenário Real

Uma receita pede $0{,}5$ quilograma de farinha, a balança marca em gramas, e o pacote vem rotulado em miligramas de sódio por porção. Uma viagem de $3{,}2$ quilômetros vira $3200$ metros no aplicativo de corrida. Medir é comparar uma grandeza com um padrão, a unidade, e converter é reescrever a mesma medida em outra unidade, sem mudar a quantidade real.

O sistema métrico foi desenhado para que essas conversões sejam simples: tudo se baseia em potências de dez. É a **base decimal** aplicada às medidas. Quem entende os prefixos e a escada das unidades converte comprimento, massa e capacidade apenas deslocando a vírgula, e reconhece de imediato se o resultado faz sentido: unidade menor, número maior; unidade maior, número menor.

![Diagrama da escada das unidades de comprimento com o fator dez entre degraus vizinhos](images/sistemas-metricos.svg)

## 2. Fundamentos Básicos

O **Sistema Internacional de Unidades (SI)** adota unidades de base como o metro ($\mathrm{m}$), para comprimento, o quilograma ($\mathrm{kg}$), para massa, e o segundo ($\mathrm{s}$), para tempo. Os múltiplos e submúltiplos são formados por **prefixos**, cada um correspondendo a uma potência de dez: quilo ($\mathrm{k}$) vale $10^3$, hecto ($\mathrm{h}$) vale $10^2$, deca ($\mathrm{da}$) vale $10^1$, deci ($\mathrm{d}$) vale $10^{-1}$, centi ($\mathrm{c}$) vale $10^{-2}$ e mili ($\mathrm{m}$) vale $10^{-3}$. O prefixo significa o mesmo em qualquer unidade: quilo é sempre mil, mili é sempre um milésimo.

A escada do comprimento é $\mathrm{km}$, $\mathrm{hm}$, $\mathrm{dam}$, $\mathrm{m}$, $\mathrm{dm}$, $\mathrm{cm}$, $\mathrm{mm}$, e cada unidade é dez vezes maior que a vizinha da direita. Para converter para uma unidade menor, descendo a escada, multiplica-se por dez a cada degrau; para uma unidade maior, subindo, divide-se por dez a cada degrau. Assim, $3{,}2\ \mathrm{km} = 3200\ \mathrm{m}$, descendo três degraus, e $482\ \mathrm{mm} = 0{,}482\ \mathrm{m}$, subindo três.

A mesma escada vale para a massa, com o grama como referência prática: $\mathrm{kg}$, $\mathrm{hg}$, $\mathrm{dag}$, $\mathrm{g}$, $\mathrm{dg}$, $\mathrm{cg}$, $\mathrm{mg}$, e ainda a tonelada, $1\ \mathrm{t} = 1000\ \mathrm{kg}$. E para a capacidade: $\mathrm{kL}$, $\mathrm{hL}$, $\mathrm{daL}$, $\mathrm{L}$, $\mathrm{dL}$, $\mathrm{cL}$, $\mathrm{mL}$, com $1\ \mathrm{L} = 1000\ \mathrm{mL}$. Aprendida uma escada, as três estão aprendidas, porque a estrutura é idêntica.

## 3. Aprofundamento Técnico e Mecanismos

O método mais seguro de conversão é o **fator de conversão igual a um**. Como $1\ \mathrm{m} = 100\ \mathrm{cm}$, a razão $\frac{100\ \mathrm{cm}}{1\ \mathrm{m}}$ vale exatamente um, e multiplicar uma medida por ela não altera a quantidade, só a unidade: $3{,}2\ \mathrm{m} \cdot \frac{100\ \mathrm{cm}}{1\ \mathrm{m}} = 320\ \mathrm{cm}$, com o metro cancelando. Esse método funciona para qualquer conversão, inclusive as que não são decimais, e elimina a dúvida sobre multiplicar ou dividir: basta montar a fração de modo que a unidade indesejada cancele.

A base decimal também explica a escrita dos números: em $3{,}75$, o algarismo $7$ vale sete décimos e o $5$ vale cinco centésimos, porque cada posição vale dez vezes a posição à direita. Converter unidades e deslocar a vírgula são a mesma operação vista de dois lados. Por isso, $3{,}75\ \mathrm{km}$ em metros é $3750\ \mathrm{m}$: três degraus, vírgula três casas para a direita.

Prefixos maiores e menores aparecem em ciência e tecnologia: mega ($\mathrm{M}$) vale $10^6$, giga ($\mathrm{G}$) vale $10^9$, micro ($\mu$) vale $10^{-6}$ e nano ($\mathrm{n}$) vale $10^{-9}$. Um micrômetro é a milionésima parte do metro, e converter $0{,}75\ \mu\mathrm{m}$ para milímetros pede o fator $10^{-3}$, pois $1\ \mu\mathrm{m} = 0{,}001\ \mathrm{mm}$. A lógica é sempre a mesma: diferença de expoentes de dez entre os prefixos.

Por fim, a conferência de plausibilidade: ao passar para unidade menor, o número aumenta; para unidade maior, diminui. Se $2\ \mathrm{km}$ viraram $0{,}002\ \mathrm{m}$ na sua conta, o sentido da conversão foi invertido. Essa checagem de um segundo evita a maioria dos erros.

## 4. Como o ENEM Cobra e Pegadinhas

Conversões aparecem no ENEM embutidas em problemas de geometria, velocidade, consumo, dosagem e escala, raramente como pergunta isolada. A questão fornece dados em unidades misturadas e espera que o aluno uniformize antes de calcular. A regra de ouro é: converta tudo para a mesma unidade antes de iniciar a conta principal.

As pegadinhas clássicas: primeira, inverter o sentido, dividindo quando deveria multiplicar; a conferência unidade menor, número maior resolve. Segunda, errar o número de degraus, por exemplo tratando $1\ \mathrm{km}$ como $100\ \mathrm{m}$ em vez de $1000\ \mathrm{m}$. Terceira, confundir prefixos parecidos, como deci e deca, ou mili e micro. Quarta, esquecer a tonelada e o mililitro nas conversões de massa e capacidade, muito comuns em contextos de transporte e saúde.

Quinta pegadinha: somar ou comparar medidas em unidades diferentes sem converter, como $1{,}5\ \mathrm{m} + 30\ \mathrm{cm}$ resultando em $1{,}8$ sem unidade definida; o correto é $1{,}8\ \mathrm{m}$ após converter $30\ \mathrm{cm} = 0{,}3\ \mathrm{m}$, ou $180\ \mathrm{cm}$. Sexta: em dosagens, confundir miligrama com grama, erro de fator mil com consequências sérias fora da prova e clássico dentro dela.

## 5. Exemplo Resolvido Passo a Passo

Um tanque recebe água de uma torneira que despeja $250\ \mathrm{mL}$ por segundo. Quantos litros entram em $2$ minutos? E quantos quilolitros seriam em $2$ horas?

Passo um: uniformizamos as unidades. A vazão é $250\ \mathrm{mL/s} = 0{,}25\ \mathrm{L/s}$, dividindo por mil, pois o litro é unidade maior que o mililitro. Em $2$ minutos, ou $120$ segundos, entram $0{,}25 \cdot 120 = 30\ \mathrm{L}$.

Passo dois: em $2$ horas, são $7200$ segundos, e o volume é $0{,}25 \cdot 7200 = 1800\ \mathrm{L}$. Convertendo para quilolitros, unidade mil vezes maior, dividimos por mil: $1{,}8\ \mathrm{kL}$.

Repare que cada conversão foi conferida pelo sentido: mililitro para litro, número menor; litro para quilolitro, número menor de novo. E o tempo foi convertido para segundos para casar com a vazão, porque multiplicar vazão por tempo só faz sentido com unidades compatíveis.

## 6. Conexões e Treino Guiado

A base decimal das medidas conversa diretamente com a base decimal dos números e com o dinheiro. Um real tem cem centavos, um quilômetro tem mil metros, um quilograma tem mil gramas: em todos os casos, converter é deslocar a vírgula. Quem percebe essa unidade de estrutura para de decorar tabelas isoladas e passa a enxergar um único sistema, no qual o nome da unidade carrega a potência de dez correspondente.

Um treino eficaz é estimar antes de converter. Antes de calcular quantos milímetros tem uma mesa de $1{,}2\ \mathrm{m}$, estime: metro para milímetro multiplica por mil, então o resultado deve estar perto de mil e duzentos. Se a conta entregar doze ou cento e vinte mil, o erro está no número de degraus. Estimativa prévia e conferência posterior formam uma pinça que captura quase todos os deslizes de conversão.

Também vale conhecer os prefixos fora da escada escolar, porque eles aparecem em notícias e tecnologia: um gigawatt é um bilhão de watts, um microssegundo é um milionésimo de segundo, um nanômetro é um bilionésimo de metro, escala dos transistores modernos. Ler esses nomes como potências de dez transforma manchetes em quantidades compreensíveis e comparáveis.

Por fim, registre as conversões mais usadas no cotidiano como âncoras: $1\ \mathrm{km} = 1000\ \mathrm{m}$, $1\ \mathrm{m} = 100\ \mathrm{cm}$, $1\ \mathrm{kg} = 1000\ \mathrm{g}$, $1\ \mathrm{L} = 1000\ \mathrm{mL}$, $1\ \mathrm{t} = 1000\ \mathrm{kg}$. Com essas cinco âncoras e a escada de prefixos, qualquer outra conversão decimal se reconstrói em segundos, sem depender de tabela decorada.

Para fechar, um exercício de leitura de rótulos: um alimento informa $450\ \mathrm{mg}$ de sódio por porção de $30\ \mathrm{g}$. Em $100\ \mathrm{g}$ do alimento, o sódio é proporcionalmente $450 \cdot 100/30 = 1500\ \mathrm{mg}$, ou $1{,}5\ \mathrm{g}$. A conta mistura proporção e conversão, como acontece fora da escola, e o cuidado é não confundir miligrama com grama no resultado final. Ler unidades em rótulos, receitas e bulas com essa fluência é uma competência prática que o sistema métrico, bem compreendido, entrega sem esforço adicional de memorização.

## Pontos-chave

- SI: metro, quilograma e segundo são unidades de base; prefixos são potências de dez com significado fixo.
- Escadas de comprimento, massa e capacidade têm a mesma estrutura: cada degrau vale dez.
- Descer a escada multiplica por dez por degrau; subir divide por dez por degrau.
- Fator de conversão igual a um cancela a unidade indesejada e elimina a dúvida do sentido.
- Conferência: unidade menor, número maior; uniformize as unidades antes de calcular.

## Fontes

- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
- INMETRO. Sistema Internacional de Unidades (SI). Rio de Janeiro: Inmetro.
- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
