# 03.3 - Escala Cartográfica - Avançado

## 1. Intuição e Cenário Real

Dois mapas podem mostrar o mesmo lugar de maneiras quase opostas. Numa planta urbana, enxergam-se quadras, lotes, ruas e até a largura das calçadas, mas só cabe um pedaço pequeno da cidade. Num mapa do Brasil, cabe o país inteiro numa folha, mas as cidades viram pontinhos e as estradas, linhas finas. A diferença entre esses dois documentos não é qualidade nem capricho: é a escala escolhida, e entender essa escolha é entender o que cada mapa pode e não pode mostrar.

A frase central desta aula é a seguinte: **escala grande tem denominador pequeno, mostra área menor com muito detalhe; escala pequena tem denominador grande, mostra área maior com pouco detalhe**. A confusão nasce porque a intuição associa "grande" ao número grande, mas a escala é uma fração: $\dfrac{1}{25.000}$ é maior que $\dfrac{1}{1.000.000}$, assim como meio é maior que um décimo. Quem lê a escala como fração nunca mais inverte os termos.

![Diagrama da aula](images/escala-cartografica-03-p3-avancado.svg)

Antes de avançar, convém fixar o vocabulário. **Grande escala** é a de denominador pequeno, como $1:1.000$ ou $1:10.000$. **Pequena escala** é a de denominador grande, como $1:5.000.000$. **Generalização cartográfica** é o conjunto de seleções e simplificações feitas para caber a realidade na folha. **Carta topográfica** é o documento detalhado do terreno, com relevo, hidrografia e vias, produzido em escalas como $1:25.000$, $1:50.000$ e $1:100.000$.

## 2. Fundamentos Básicos

A comparação entre escalas segue a lógica das frações. Entre $1:10.000$ e $1:100.000$, a maior é $1:10.000$, porque seu denominador é dez vezes menor e cada centímetro representa uma porção dez vezes menor do terreno, com mais espaço para detalhar. Dizer que um mapa está em escala maior que outro significa, portanto, que ele reduz menos a realidade. A escala $1:10.000$ é cem vezes maior que $1:1.000.000$, pois $\dfrac{1}{10.000}$ dividido por $\dfrac{1}{1.000.000}$ resulta em $100$.

Cada faixa de escala atende a um tipo de documento. Plantas de imóveis, projetos de engenharia e cadastros urbanos trabalham com escalas grandes, como $1:500$, $1:1.000$ e $1:5.000$, em que cada centímetro vale poucos metros. Cartas topográficas de referência, produzidas no Brasil pelo IBGE e pelo Exército, usam $1:25.000$, $1:50.000$, $1:100.000$ e $1:250.000$ para representar relevo, rios, estradas e povoados de uma região. Mapas de estado, de país e planisférios usam escalas pequenas, de $1:1.000.000$ em diante, trocando detalhe por visão de conjunto.

Não existe escala certa em abstrato; existe escala adequada ao objetivo. Para planejar a rede de esgoto de um bairro, um mapa do país é inútil, por mais bonito que seja. Para comparar a distribuição das capitais brasileiras, uma planta de quadra não serve. A pergunta que orienta a escolha é sempre a mesma: qual é a menor feição que precisa aparecer, e qual é a maior área que precisa caber na folha?

[[interactive:int-1]]

## 3. Aprofundamento Técnico e Mecanismos

Quando a escala diminui, o cartógrafo é obrigado a **generalizar**: selecionar o que permanece, omitir o que não cabe, simplificar traçados sinuosos e substituir objetos por símbolos. Uma cidade que, em grande escala, aparece com seu desenho urbano completo vira, em pequena escala, um ponto ou um pequeno círculo. Um rio cheio de meandros vira uma linha suave. Estradas secundárias desaparecem para não poluir a leitura. Generalizar não é errar; é a condição para o mapa continuar legível, e reconhecer esse processo evita interpretar ausências no mapa como ausências no terreno.

A escala também comanda a precisão das medidas. Num mapa de $1:10.000$, um erro de $1$ milímetro na régua corresponde a $10$ metros no terreno. Num mapa de $1:1.000.000$, o mesmo milímetro corresponde a $1$ quilômetro. Por isso, medir distâncias curtas em mapa de escala muito pequena gera resultados grosseiros, e questões bem formuladas respeitam essa margem, oferecendo alternativas espaçadas o bastante para absorver pequenas diferenças de medição.

Outro efeito aparece ao **comparar mapas de escalas diferentes** do mesmo lugar. Se um mapa é desenhado em escala duas vezes maior que outro, cada distância no papel dobra, e a área ocupada pela mesma feição fica quatro vezes maior, seguindo a regra do quadrado. É esse raciocínio que resolve questões em que a mesma área de desmatamento, de plantio ou de mancha urbana aparece em duas figuras e se pede a relação entre as escalas ou entre as áreas desenhadas.

A escolha da escala também aparece, de forma disfarçada, fora da cartografia clássica. Maquetes de empreendimentos, plantas de apartamentos em anúncios imobiliários e modelos reduzidos de máquinas seguem a mesma lógica: quanto maior a escala do modelo, mais detalhes ele mostra e maior o espaço físico que ocupa. Um apartamento desenhado em $1:50$ ocupa o dobro do comprimento do mesmo apartamento em $1:100$, e quatro vezes a área de papel. Reconhecer a mesma proporção em contextos diferentes é o que transforma um conteúdo de Geografia numa ferramenta geral de leitura de representações, cobrada também nas questões de Matemática do exame.

Vale ainda separar, uma vez mais, os dois sentidos da palavra. Um fenômeno de **escala geográfica** global, como as mudanças climáticas, costuma ser representado em mapas de **escala cartográfica** pequena, porque precisa mostrar o planeta inteiro. Já um fenômeno local, como o alagamento de uma rua, pede mapa de escala cartográfica grande. Os dois usos se relacionam, mas não são sinônimos, e a prova explora justamente essa fronteira.

[[interactive:int-2]]

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM, a escala aparece tanto em cálculo direto quanto em interpretação: escolher o mapa adequado para uma finalidade, comparar o nível de detalhe de duas representações, estimar a área de uma feição ou perceber que um elemento some do mapa por generalização, e não por inexistência. Questões interdisciplinares ainda combinam escala com Matemática, pedindo áreas e proporções em plantas, maquetes e fotografias aéreas.

As armadilhas mais frequentes são quatro. Primeira: afirmar que denominador maior significa escala maior, invertendo a leitura da fração. Segunda: supor que mapa de escala pequena é mais detalhado por mostrar uma área maior, quando ocorre o contrário. Terceira: tratar a ausência de uma estrada ou de um povoado num mapa de país como prova de que eles não existem, ignorando a generalização. Quarta: comparar áreas desenhadas em escalas diferentes sem aplicar o quadrado da relação entre elas.

## 5. Exemplo Resolvido Passo a Passo

Considere duas tarefas. A primeira: uma prefeitura precisa mapear um bairro de $2$ quilômetros de largura, mostrando quadras e lotes, numa folha de $50$ centímetros de largura útil. A segunda: um atlas precisa mostrar o Brasil inteiro, com cerca de $4.400$ quilômetros de largura, numa página de $22$ centímetros. Qual escala atende a cada tarefa, e o que muda no nível de detalhe?

Passo um: para o bairro, $2$ quilômetros são $200.000$ centímetros; dividindo pela largura útil, $N = \dfrac{200.000}{50} = 4.000$, ou seja, escala em torno de $1:4.000$, uma grande escala, em que cada centímetro vale $40$ metros e as quadras aparecem com folga. Passo dois: para o país, $4.400$ quilômetros são $440.000.000$ de centímetros; dividindo por $22$, obtém-se $N = 20.000.000$, escala de $1:20.000.000$, uma pequena escala, em que cada centímetro vale $200$ quilômetros e as cidades viram pontos. Passo três: comparar os denominadores mostra que a planta do bairro reduz o terreno cinco mil vezes menos que o mapa do país, e é essa diferença que explica o salto de detalhe entre os dois documentos. O método é sempre o mesmo: partir da área que precisa caber e do detalhe que precisa aparecer, e só então fixar a escala, conferindo em seguida se o documento final mostra exatamente aquilo que a tarefa pedia, sem sobras nem faltas.

[[interactive:int-3]]

## Pontos-chave

- **Grande escala**: denominador pequeno, área menor, muito detalhe, como plantas urbanas.
- **Pequena escala**: denominador grande, área maior, pouco detalhe, como mapas de país.
- **Leitura como fração**: $\dfrac{1}{25.000}$ é maior que $\dfrac{1}{1.000.000}$; denominador menor, escala maior.
- **Cartas topográficas**: $1:25.000$ a $1:250.000$, com relevo, hidrografia e vias.
- **Generalização**: seleção, omissão e simplificação para manter o mapa legível em escala pequena.
- **Precisão**: quanto menor a escala, maior o erro real de cada milímetro medido no papel.

## Fontes

- IBGE. Noções básicas de cartografia. Rio de Janeiro: IBGE, 1999.
- DUARTE, P. A. Fundamentos de cartografia. 3. ed. Florianópolis: Editora da UFSC, 2008.
- FITZ, P. R. Cartografia básica. São Paulo: Oficina de Textos, 2008.
- MARTINELLI, M. Mapas da geografia e cartografia temática. São Paulo: Contexto, 2003.
- JOLY, F. A cartografia. Campinas: Papirus, 1990.
- INEP. Matriz de Referência do ENEM: Ciências Humanas e suas Tecnologias. Brasília: Ministério da Educação.
