# 14 - Radioatividade

## 1. Intuição e Cenário Real

Em 1987, em Goiânia, catadores abriram uma cápsula abandonada de um aparelho de radioterapia e encontraram um pó azulado que brilhava no escuro: era cloreto de césio-137. O acidente de Goiânia, o maior acidente radiológico do Brasil, mostra a ideia central desta aula: alguns núcleos atômicos são **instáveis** e, para se tornarem mais estáveis, emitem espontaneamente partículas ou radiação eletromagnética. Esse fenômeno é a **radioatividade**, descoberta em 1896 por Henri Becquerel e estudada em profundidade por Marie Curie e Pierre Curie, que isolaram o polônio e o rádio.

A mesma física salva vidas: o iodo-131 trata a tireoide, o tecnécio-99m permite exames de imagem, o cobalto-60 destrói tumores, o carbono-14 data materiais antigos, a fissão do urânio-235 move usinas como Angra 1 e 2 e a fusão do hidrogênio alimenta o Sol. 

## 2. Fundamentos Básicos

A **radioatividade** é a emissão espontânea de partículas ou de radiação eletromagnética por **núcleos instáveis**, que assim se transformam em núcleos mais estáveis. É um fenômeno **nuclear**: acontece no núcleo do átomo, e não na eletrosfera, por isso não é afetado por temperatura, pressão, estado físico ou ligações químicas. Quando a emissão muda o número de prótons, o átomo se transforma em outro elemento químico: é a **transmutação radioativa**, como quando o rádio-226 emite uma partícula alfa e vira radônio-222.

A estabilidade depende do equilíbrio entre prótons e nêutrons: em núcleos leves a razão entre eles fica próxima de 1, em núcleos pesados chega a cerca de 1,5 e, acima de 83 prótons, não há isótopos estáveis. A radioatividade pode ser **natural**, presente em elementos como urânio e rádio encontrados na natureza, ou **artificial**, produzida em laboratório e em reatores, como o césio-137 e o tecnécio-99m.

As três emissões clássicas são as seguintes. A **partícula alfa** é um núcleo de hélio, formado por 2 prótons e 2 nêutrons, com **carga +2** e **número de massa 4**; é pesada, lenta em comparação com as demais, muito ionizante e pouco penetrante, sendo barrada por uma folha de papel ou pela camada externa da pele. A **partícula beta** comum, chamada beta menos, é um **elétron de alta energia** emitido pelo núcleo quando um nêutron se transforma em próton; tem carga $-1$ e massa desprezível nas contas escolares, penetração intermediária, atravessa o papel e é barrada por uma placa fina de metal ou alguns milímetros de alumínio. Existe ainda o **pósitron**, ou beta mais, antipartícula do elétron, com carga $+1$, emitido quando há prótons em excesso; ele é usado no exame PET. A **radiação gama** não é partícula: é uma **onda eletromagnética** de altíssima energia, sem carga e sem massa, com comprimento de onda muito curto, em geral abaixo de $10^{-11}$ m; é a mais penetrante das três e exige placas espessas de chumbo ou paredes de concreto para ser atenuada.

![Poder de penetração das radiações alfa, beta e gama diante de papel, metal e chumbo](images/penetracao-radiacoes.webp)

Duas leis organizam as transformações. Pela **primeira lei de Soddy**, ao emitir uma partícula alfa, o número atômico diminui 2 unidades e o número de massa diminui 4. Pela **segunda lei de Soddy**, também chamada lei de Soddy-Fajans-Russell, ao emitir uma partícula beta menos, o número atômico aumenta 1 unidade e o número de massa não se altera, pois um nêutron vira próton. Na emissão de pósitron, o número atômico diminui 1 e a massa não muda. A emissão gama, sozinha, não altera nem o número atômico nem o número de massa: apenas libera o excesso de energia do núcleo, geralmente logo após uma emissão alfa ou beta.

## 3. Aprofundamento Técnico e Mecanismos

A emissão alfa do urânio-238 é escrita assim:

$${}^{238}_{92}\mathrm{U} \rightarrow {}^{234}_{90}\mathrm{Th} + {}^{4}_{2}\alpha$$

Na emissão beta menos do carbono-14, que se transforma em nitrogênio-14, vale ${}^{14}_{6}\mathrm{C} \rightarrow {}^{14}_{7}\mathrm{N} + {}^{0}_{-1}\beta$: a massa se conserva e o número atômico sobe de 6 para 7. 
A **cinética radioativa** estuda a velocidade dessas desintegrações. A **constante radioativa**, indicada por $C$ ou pela letra grega lambda, mede a fração dos átomos que decai por unidade de tempo e é uma característica de cada isótopo. A **atividade** ou intensidade da fonte, isto é, o número de desintegrações por unidade de tempo, é dada por $i = C \cdot n$, em que $n$ é o número de átomos radioativos. 
Dessa proporcionalidade nasce o conceito mais cobrado: a **meia-vida**, ou período de semidesintegração, é o tempo necessário para que metade dos átomos radioativos de uma amostra se desintegre. Decorrida uma meia-vida, restam 50 por cento; duas, 25 por cento; três, 12,5 por cento. Se $x$ é o número de meias-vidas decorridas, a quantidade restante obedece a:

$$n = \frac{n_0}{2^{x}}, \qquad x = \frac{t}{T}$$

em que $n_0$ é a quantidade inicial, $t$ é o tempo total e $T$ é a meia-vida. A mesma relação vale para massa do isótopo, número de átomos e atividade. A **vida média**, por sua vez, é o tempo médio de existência dos átomos de um conjunto, e não de um átomo isolado; ela se relaciona com a constante por $V_m = 1/C$ e é um pouco maior que a meia-vida. 
Exemplos: iodo-131, cerca de 8 dias; césio-137, cerca de 30 anos; carbono-14, 5.730 anos; urânio-238, cerca de 4,5 bilhões de anos. É a meia-vida do carbono-14 que permite a **datação por carbono-14**. Vivo, o organismo mantém a proporção atmosférica de carbono-14; ao morrer, ela decai sem reposição, e a fração restante indica a idade. O método só funciona para materiais de origem viva, como osso, madeira e tecido, e para idades de até cerca de 50 mil anos, pois depois disso resta carbono-14 em quantidade pequena demais para medir com precisão. 
Na **fissão nuclear**, um núcleo pesado, como o urânio-235, ao absorver um nêutron, divide-se em dois núcleos menores, liberando grande quantidade de energia e novos nêutrons livres. Esses nêutrons podem fissionar outros núcleos, gerando uma **reação em cadeia**. Para que a cadeia se sustente, é preciso uma quantidade mínima de material físsil, a **massa crítica**, e uma proporção suficiente de urânio-235. Como o urânio natural contém apenas cerca de 0,7 por cento de urânio-235, ele passa pelo **enriquecimento**, processo físico que retira parte do urânio-238 e eleva o percentual de urânio-235, sem criar nenhum átomo novo dele. Na usina, a energia da fissão aquece água, produz vapor e gira turbinas; a água de resfriamento devolvida ao rio ou ao mar mais quente causa a **poluição térmica**. 
Na **fusão nuclear**, dois núcleos leves se unem formando um núcleo mais pesado, como na reação entre deutério e trítio, isótopos do hidrogênio, que gera hélio e um nêutron. A fusão libera, por unidade de massa, ainda mais energia que a fissão, mas exige temperaturas altíssimas para vencer a repulsão elétrica entre os núcleos positivos. É o processo que alimenta o Sol e as estrelas, onde núcleos de hidrogênio se fundem formando hélio. 
Os **efeitos biológicos** decorrem da ionização, que quebra moléculas e danifica o DNA, podendo destruir células, causar queimaduras, câncer e alterações genéticas. O dano depende de intensidade, tempo, tipo de radiação e localização da fonte: alfa fora do corpo é barrada pela pele, mas inalada ou ingerida deposita toda a energia no tecido vizinho. É essencial distinguir **irradiação**, que é ficar exposto à radiação sem se tornar radioativo, de **contaminação**, que é ter o material radioativo sobre ou dentro do corpo, emitindo continuamente. Os acidentes mais lembrados são Three Mile Island, na Pensilvânia, em 1979, Chernobyl, em 1986, Goiânia, em 1987, com o césio-137, e Fukushima, em 2011.

## 4. Como o ENEM Cobra e Pegadinhas

A primeira pegadinha é confundir **irradiação** com **contaminação**: um alimento irradiado para eliminar microrganismos não se torna radioativo, assim como um paciente que faz um exame de raios X não passa a emitir radiação. A segunda é trocar as leis de Soddy: alfa reduz o número atômico em 2 e a massa em 4; beta menos aumenta o número atômico em 1 e mantém a massa. 
Nas contas de meia-vida, as armadilhas clássicas são três. Primeira: depois de duas meias-vidas não resta zero, resta um quarto; a amostra nunca zera de uma vez, apenas se aproxima de zero. Segunda: distinguir o que **resta** do que **decaiu**: se 75 por cento decaíram, restam 25 por cento, o que corresponde a duas meias-vidas. Terceira: converter as unidades de tempo antes de dividir, pois a meia-vida pode vir em dias e o tempo total em horas ou anos. 
Outra confusão frequente é entre fissão e fusão: a usina nuclear atual usa fissão do urânio; o Sol usa fusão do hidrogênio. O enriquecimento do urânio não cria urânio-235, apenas concentra o que já existe. E, quanto ao perigo, não existe uma radiação absolutamente mais perigosa: a gama é a mais penetrante e exige blindagem pesada, mas a alfa, se a fonte estiver dentro do corpo, é a que mais ioniza o tecido ao redor. A resposta certa depende sempre do contexto descrito no enunciado.

## 5. Exemplo Resolvido Passo a Passo

Um hospital recebe uma amostra de iodo-131, cuja meia-vida é de 8 dias, com atividade inicial correspondente a 160 mg do isótopo. Quanto restará após 32 dias? E, sabendo que o iodo-131 emite partícula beta menos, em qual elemento ele se transforma, sabendo que o número atômico do iodo é 53?

Primeiro passo: calcular o número de meias-vidas. Dividindo o tempo total pela meia-vida, temos $x = 32/8 = 4$ meias-vidas. Segundo passo: aplicar a redução sucessiva pela metade. Partindo de 160 mg, após 8 dias restam 80 mg; após 16 dias, 40 mg; após 24 dias, 20 mg; após 32 dias, 10 mg. Pela fórmula, $n = 160/2^{4} = 160/16 = 10$ mg, confirmando o resultado. Terceiro passo: aplicar a lei da emissão beta menos. O número de massa permanece 131 e o número atômico aumenta de 53 para 54, que corresponde ao xenônio. A equação fica ${}^{131}_{53}\mathrm{I} \rightarrow {}^{131}_{54}\mathrm{Xe} + {}^{0}_{-1}\beta$. 
## Pontos-chave

- Alfa é núcleo de hélio, carga +2 e massa 4, barrada por papel; beta menos é elétron nuclear, penetração intermediária; gama é onda eletromagnética sem carga nem massa, a mais penetrante, atenuada por chumbo ou concreto.
- Emissão alfa: número atômico cai 2 e massa cai 4. Emissão beta menos: número atômico sobe 1 e massa não muda. Pósitron: número atômico cai 1. Gama não altera nenhum dos dois.
- Meia-vida é o tempo para metade dos átomos decair; após $x$ meias-vidas resta $n_0/2^{x}$, e a atividade cai na mesma proporção. Temperatura e pressão não alteram o decaimento.
- Fissão divide núcleos pesados em cadeia e move as usinas atuais; fusão une núcleos leves, libera mais energia por massa e alimenta o Sol.
- Irradiação é exposição sem se tornar radioativo; contaminação é ter o material radioativo no corpo. O dano depende de dose, tempo, tipo de radiação e localização da fonte.

## Fontes

- ATKINS, Peter; JONES, Loretta. Princípios de Química: questionando a vida moderna e o meio ambiente. Porto Alegre: Bookman.
- BROWN, Theodore L. et al. Química: a ciência central. São Paulo: Pearson Prentice Hall.
- FELTRE, Ricardo. Química. São Paulo: Moderna.
- Comissão Nacional de Energia Nuclear (CNEN). Materiais sobre radioproteção e sobre o acidente radiológico de Goiânia com césio-137.
- Agência Internacional de Energia Atômica (AIEA). Publicações sobre segurança radiológica, medicina nuclear e energia nuclear.
