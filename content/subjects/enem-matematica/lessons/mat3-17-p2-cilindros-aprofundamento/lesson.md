# 17.2 - Cilindros (Aprofundamento)

## 1. Intuição e Cenário Real

Imagine uma pilha de moedas perfeitamente alinhada e depois empurrada de lado, ficando inclinada como uma torre torta. Nenhuma moeda mudou, nenhuma fatia horizontal mudou de área, então o volume continua o mesmo. Essa observação simples é o **princípio de Cavalieri**, e ele explica de uma vez por que o cilindro oblíquo tem o mesmo volume do reto, por que o cilindro compartilha a fórmula do prisma e por que sólidos bem diferentes podem guardar a mesma quantidade de água.

Nesta parte, o cilindro deixa de ser só fórmula e vira ferramenta de comparação. Vamos encaixar cilindros dentro de cubos e prismas, circunscrever cilindros em torno de sólidos, comparar embalagens por razões de escala e medir capacidade em litros sem tropeçar nas unidades. Também aparece o tronco de cilindro, o sólido de um copo cortado na diagonal, cuja altura varia de um lado para o outro e pede uma média inteligente.

O fio condutor é sempre o mesmo: identificar qual medida manda em cada fórmula. No volume manda a altura perpendicular entre as bases, nunca a geratriz inclinada. Na inscrição manda o diâmetro, que precisa caber na aresta ou na largura disponível. Na escala mandam os expoentes: comprimento na primeira potência, área no quadrado e volume no cubo. Quem enxerga quem manda, resolve sem decorar casos.

![Diagrama de cilindro oblíquo e cilindro inscrito em um cubo](images/cilindros-aprofundamento.svg)

## 2. Fundamentos Básicos

O **princípio de Cavalieri** afirma que dois sólidos com a mesma altura têm volumes iguais se todo plano paralelo às bases, cortando os dois na mesma cota, produzir seções de áreas iguais. No cilindro, toda seção transversal é um círculo de área $\pi r^{2}$, reto ou oblíquo. Logo, $V=\pi r^{2}h$ vale também para o oblíquo, desde que $h$ seja a distância perpendicular entre os planos das bases, e não o comprimento da geratriz inclinada.

A área lateral, porém, muda com a inclinação: no oblíquo ela não é simplesmente $2\pi r h$, porque a superfície desenrolada não forma o mesmo retângulo. Por isso as questões de área lateral quase sempre tratam do cilindro reto, enquanto as de volume podem inclinar o sólido à vontade. Separar o que Cavalieri preserva, o volume, do que ele não preserva, a área da casca, evita aplicar a fórmula certa no sólido errado.

Nas inscrições, o diâmetro é a medida de encaixe. Um cilindro inscrito num cubo de aresta $a$, com bases nas faces opostas, tem $2r=a$ e $h=a$, ou seja, é equilátero. Um cilindro circunscrito a um prisma de base quadrada tem o raio igual à metade da diagonal da base. Um cilindro inscrito num prisma reto tem o raio igual à metade do lado da base quadrada. Desenhar a vista de cima transforma o encaixe tridimensional num círculo dentro ou fora de um quadrado.

As **razões de escala** governam sólidos semelhantes: se todas as medidas lineares são multiplicadas por $k$, as áreas são multiplicadas por $k^{2}$ e os volumes por $k^{3}$. Para cilindros que não são semelhantes, a razão entre volumes é $\dfrac{V_1}{V_2}=\dfrac{r_1^{2}h_1}{r_2^{2}h_2}$, com $\pi$ cancelado. Essa fração, escrita antes de qualquer número, mostra imediatamente se o raio ou a altura está decidindo a comparação entre duas embalagens.

## 3. Aprofundamento Técnico e Mecanismos

O **tronco de cilindro** nasce do corte oblíquo de um cilindro reto: um lado fica com altura maior $H$ e o outro com altura menor $h$. Por Cavalieri e simetria, o volume é o da base multiplicado pela altura média, $V=\pi r^{2}\dfrac{H+h}{2}$. A intuição é emparelhar o sólido com sua cópia virada: juntos formam um cilindro completo de altura $H+h$, e cada um fica com metade do volume. É a fórmula do copo cortado na diagonal e de certos reservatórios inclinados.

Capacidade pede conversão disciplinada. Como $1\ \text{L}=1\ \text{dm}^{3}=1000\ \text{cm}^{3}$ e $1\ \text{m}^{3}=1000\ \text{L}$, uma caixa d'água cilíndrica de raio $1\ \text{m}$ e altura $1\ \text{m}$ guarda $\pi\ \text{m}^{3}$, cerca de $3140\ \text{L}$ com $\pi=3{,}14$. Em questões de vazão, o volume que entra por minuto dividido pela área da base dá a velocidade de subida do nível: $\Delta h=\dfrac{\Delta V}{\pi r^{2}}$, relação que liga geometria a problemas de enchimento.

Comparar material e capacidade é o coração das questões de embalagem. Para volume fixo, latas muito altas e finas ou muito baixas e largas gastam mais material que proporções equilibradas. Sem cálculo diferencial, a prova cobra a comparação entre duas ou três opções concretas: calcule a área total de cada uma para o mesmo volume, ou o volume de cada uma para a mesma área, e escolha a mais econômica. Igualar primeiro a grandeza fixada organiza a conta.

Também vale dominar o caminho inverso com escala. Se um modelo em escala $1:10$ de um tanque cilíndrico guarda $2\ \text{L}$, o tanque real guarda $2\cdot 10^{3}=2000\ \text{L}$, porque o volume escala com o cubo. Já a tinta para pintar a superfície escala com o quadrado: cem vezes a área do modelo. Confundir os expoentes dois e três é o erro clássico de maquetes, mapas tridimensionais e miniaturas em geral.

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM, este nível aparece em caixas d'água com vazão, latas comparadas pelo custo do material, cilindros dentro de caixas para transporte e modelos em escala. O enunciado mistura unidades, centímetros com litros ou metros com mililitros, e a conversão vira parte da questão. Anotar a unidade de cada número e converter tudo para uma unidade só, logo no início, elimina a maior fonte de erro desse tipo de problema.

As pegadinhas específicas são: usar a geratriz do cilindro oblíquo no lugar da altura no volume; supor que inclinar o sólido muda o volume, quando Cavalieri garante que não; encaixar o raio onde cabe o diâmetro, dobrando o tamanho do cilindro inscrito; e aplicar a razão linear de escala ao volume, esquecendo o cubo. Cada uma dessas armadilhas corresponde a trocar quem manda na fórmula, exatamente o tema desta parte.

Outra armadilha é a lata aberta comparada com a fechada: ao comparar material, confira se as duas opções têm tampa ou não, porque uma base a mais muda o vencedor em disputas apertadas. E em problemas de nível de água, lembre que a altura do líquido é o volume dividido pela área da base, não pelo volume total do tanque: tanques largos sobem devagar, tanques estreitos sobem depressa, com a mesma vazão.

Vale ainda um hábito de conferência: depois de calcular, compare o resultado com um sólido de referência conhecido. Um cilindro de raio um metro e altura um metro guarda pouco mais de três metros cúbicos; se a sua caixa d'água doméstica deu trezentos metros cúbicos, alguma unidade escapou no caminho. Essa estimativa rápida, feita antes de marcar a alternativa, é barata e evita o erro mais caro da questão, que é acertar o raciocínio e errar a escala.

## 5. Exemplo Resolvido Passo a Passo

Um cilindro está inscrito num cubo de aresta $6\ \text{cm}$, com as bases apoiadas em faces opostas do cubo. Calcule o volume do cilindro e o volume do espaço vazio dentro do cubo, em função de $\pi$. Primeiro passo: o encaixe manda no diâmetro. A base circular precisa caber na face quadrada, logo $2r=6$ e $r=3\ \text{cm}$; a altura do cilindro é a própria aresta, $h=6\ \text{cm}$, e ele é equilátero.

Segundo passo: o volume do cilindro é $V=\pi r^{2}h=\pi\cdot 9\cdot 6=54\pi\ \text{cm}^{3}$. O volume do cubo é $6^{3}=216\ \text{cm}^{3}$. Terceiro passo: o espaço vazio é a diferença, $216-54\pi\ \text{cm}^{3}$. Com $\pi=3$, o cilindro ocupa $162\ \text{cm}^{3}$ e sobram $54\ \text{cm}^{3}$ vazios, exatamente um quarto do cubo, resultado elegante que confirma a conta.

Repare no roteiro: desenhar a vista de cima para achar o raio pelo encaixe, usar a aresta como altura, calcular cada volume separadamente e subtrair no final. A razão entre o cilindro e o cubo, $\dfrac{54\pi}{216}=\dfrac{\pi}{4}$, vale para qualquer aresta, porque os dois sólidos escalam juntos. Guardar razões que não dependem do tamanho é um atalho poderoso em questões de inscrição.

## Pontos-chave

- Cavalieri: seções de áreas iguais na mesma cota implicam volumes iguais; vale para o cilindro oblíquo.
- Volume do oblíquo: $V=\pi r^{2}h$ com $h$ perpendicular entre as bases, nunca a geratriz.
- Inscrito no cubo de aresta $a$: $r=\dfrac{a}{2}$, $h=a$, cilindro equilátero de volume $\dfrac{\pi a^{3}}{4}$.
- Escala $k$: áreas multiplicam por $k^{2}$ e volumes por $k^{3}$; razão de volumes cancela o $\pi$.
- Tronco de cilindro: $V=\pi r^{2}\dfrac{H+h}{2}$; capacidade usa $1\ \text{dm}^{3}=1\ \text{L}$.

## Fontes

- DOLCE, Osvaldo; POMPEO, José Nicolau. Fundamentos de Matemática Elementar, volume 10: Geometria Espacial. São Paulo: Atual.
- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson et al. Fundamentos de Matemática Elementar, volume 10: Geometria Espacial. São Paulo: Atual.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
