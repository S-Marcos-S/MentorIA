# 02 - Gráficos e Estatística

## 1. Intuição e Cenário Real

Um gráfico de salários pode mostrar uma média alta e, ao mesmo tempo, a maioria das pessoas ganhando bem menos. Isso acontece porque **média**, **mediana** e **moda** respondem a perguntas diferentes: a média reparte o total igualmente, a mediana aponta o valor do meio e a moda revela o valor mais frequente. Quem confunde as três lê a manchete, mas não entende os dados.

No ENEM, a estatística quase nunca aparece como fórmula solta. Ela vem dentro de uma notícia, de uma pesquisa de saúde, de uma tabela de consumo ou de um gráfico de barras. O primeiro passo é sempre identificar o que foi medido, em que unidade, em qual período e sobre qual grupo. Só depois faz sentido calcular. Essa leitura inicial evita o erro mais comum: fazer a conta certa para a pergunta errada.

Também é preciso separar **população** de **amostra**. A população é o conjunto completo que se quer estudar; a amostra é a parte efetivamente observada. Quando uma pesquisa entrevista duas mil pessoas para falar de um país inteiro, ela usa a amostra para fazer **inferência estatística**, isto é, tirar conclusões prováveis sobre a população. O tamanho e a representatividade da amostra importam tanto quanto o cálculo.

## 2. Fundamentos Básicos

Os gráficos mais frequentes são os de **colunas** ou **barras**, bons para comparar categorias; os de **linhas**, bons para mostrar evolução no tempo; e os de **setores**, o gráfico de pizza, bons para mostrar partes de um todo que soma cem por cento. No gráfico de setores, o ângulo de cada fatia é proporcional à sua participação: uma categoria com vinte e cinco por cento ocupa noventa graus, um quarto do círculo de trezentos e sessenta graus.

O **histograma** parece um gráfico de colunas, mas representa intervalos de uma variável contínua, por isso suas barras ficam encostadas, sem espaços. A forma do histograma conta uma história: distribuição **simétrica** tem os dois lados parecidos e média próxima da mediana; distribuição com **dois picos** pode indicar dois grupos misturados; um **platô** mostra frequências centrais semelhantes; e uma barra isolada, separada por lacuna, pode sinalizar valor atípico ou erro de registro.

A **média aritmética** é a soma de todos os valores dividida pela quantidade de valores. A **média ponderada** entra quando os valores têm pesos diferentes, como notas com pesos distintos: multiplica-se cada valor pelo seu peso, soma-se tudo e divide-se pela soma dos pesos. Esquecer de dividir pela soma dos pesos, e não pela quantidade de notas, é uma pegadinha clássica.

A **mediana** exige ordenar os dados. Com quantidade ímpar, é o valor central; com quantidade par, é a média dos dois valores centrais. A **moda** é o valor de maior frequência; um conjunto pode não ter moda, quando todos aparecem o mesmo número de vezes, ou ter duas modas, caso chamado **bimodal**. Em dados agrupados em classes, fala-se em **classe modal**, a faixa de maior frequência.

## 3. Aprofundamento Técnico e Mecanismos

Centro não basta: dois conjuntos podem ter a mesma média e comportamentos muito diferentes. É aí que entram as medidas de **dispersão**. A **amplitude** é a diferença entre o maior e o menor valor, simples, mas sensível a extremos. O **desvio** de cada dado é a diferença entre ele e a média; desvios positivos e negativos se cancelam na soma, por isso a **variância** usa os quadrados dos desvios: ela é a média desses quadrados e vem expressa na unidade ao quadrado.

![Gráficos e Estatística: do dado à conclusão](images/graficos-estatistica.webp)

O **desvio padrão** é a raiz quadrada da variância e volta à unidade original dos dados, o que facilita a interpretação: ele indica, em média, quanto os valores se afastam da média. Variância pequena e desvio padrão pequeno significam dados concentrados; valores grandes indicam espalhamento. Trocar variância e desvio padrão, esquecendo a raiz quadrada, é erro recorrente em prova.

Para comparar a dispersão de conjuntos com médias muito diferentes, usa-se o **coeficiente de variação**, que é o desvio padrão dividido pela média, geralmente em porcentagem. Um desvio de oito sobre média quarenta representa vinte por cento; um desvio de doze sobre média oitenta representa quinze por cento. O segundo conjunto tem desvio absoluto maior, mas dispersão relativa menor, ou seja, é relativamente mais homogêneo.

A escolha da medida de centro também depende da forma dos dados. Com valores extremos, como salários com poucos rendimentos altíssimos, a média é puxada para cima e a mediana descreve melhor o valor típico. Para variável qualitativa, como o sabor de pizza mais pedido, só a moda faz sentido. A média é a escolha natural quando se quer repartir um total, por exemplo o consumo médio por pessoa.

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM cobra estatística em três frentes: leitura direta de gráfico ou tabela, cálculo de uma medida e interpretação do que ela significa no contexto. As pegadinhas mais comuns são eixo vertical que não começa em zero, exagerando diferenças; porcentagem calculada sobre a base errada; média de médias sem considerar quantidades diferentes; e mediana calculada sem ordenar os dados.

Outra armadilha é a **frequência relativa**: trezentos casos em mil e duzentos são vinte e cinco por cento, e a questão pode pedir a quantidade a partir da porcentagem, ou o contrário. Em tabelas de frequência, a coluna acumulada ajuda a localizar a posição da mediana: procura-se onde a contagem acumulada cruza a metade do total.

Também aparece a comparação entre conjuntos: qual é mais homogêneo, qual tem maior variabilidade, o que acontece com média e desvio padrão quando todos os valores aumentam de uma constante ou são multiplicados por um fator. Somar uma constante a todos os valores desloca a média, mas não muda o desvio padrão; multiplicar todos por um fator positivo multiplica média e desvio padrão pelo mesmo fator.

## 5. Exemplo Resolvido Passo a Passo

Considere as notas de um aluno: oitenta, cinquenta, quarenta e noventa, com pesos três, dois, três e dois. A média ponderada é oitenta vezes três, mais cinquenta vezes dois, mais quarenta vezes três, mais noventa vezes dois, tudo dividido pela soma dos pesos, que é dez. O numerador vale duzentos e quarenta mais cem mais cento e vinte mais cento e oitenta, ou seja, seiscentos e quarenta. Dividindo por dez, a média é sessenta e quatro.

Agora ordene as notas: quarenta, cinquenta, oitenta e noventa. Como são quatro valores, a mediana é a média dos dois centrais, cinquenta e oitenta, que dá sessenta e cinco. Não há moda, pois nenhuma nota se repete. Repare que média ponderada e mediana ficaram próximas, mas medem coisas distintas: uma incorpora os pesos das avaliações, a outra apenas a posição central.

Se uma quinta nota, cem, com peso dois, fosse incluída, o numerador passaria a oitocentos e quarenta e o denominador a doze, com média setenta. A mediana dos cinco valores ordenados, quarenta, cinquenta, oitenta, noventa e cem, seria oitenta. O exemplo mostra como um valor alto puxa a média e desloca a mediana de forma diferente, e por que a prova pede atenção a qual medida foi solicitada.

Em pesquisas eleitorais e de opinião, a **margem de erro** lembra que o resultado da amostra não é o valor exato da população. Se um candidato tem quarenta por cento com margem de dois pontos, o valor populacional plausível fica entre trinta e oito e quarenta e dois por cento. Comparar candidatos sem olhar a margem, ou tratar empate técnico como vitória, é erro de leitura que o ENEM explora em textos jornalísticos. Amostra maior tende a margem menor, mas amostra enviesada continua enviesada mesmo sendo grande.

Também vale dominar a **média geométrica** em contextos de crescimento: para taxas sucessivas, o fator médio é a raiz do produto dos fatores. Se algo cresce vinte por cento e depois cai vinte por cento, não volta ao início, pois um vírgula dois vezes zero vírgula oito é zero vírgula noventa e seis. A média aritmética das taxas daria zero, escondendo a perda. Em finanças e em variação de preços, essa diferença entre média aritmética e geométrica é exatamente o ponto da questão.

## Pontos-chave

- Média reparte o total, mediana é o meio ordenado e moda é o mais frequente; cada uma responde a uma pergunta.
- Na média ponderada, divide-se pela soma dos pesos, não pela quantidade de valores.
- Variância é a média dos quadrados dos desvios; desvio padrão é sua raiz quadrada, na unidade original.
- Coeficiente de variação compara dispersão relativa: desvio padrão dividido pela média.
- Antes de calcular, leia título, eixos, escala, legenda e fonte do gráfico.

## Fontes

- INEP. Matriz de Referência do ENEM — Matemática e suas Tecnologias.
- BRASIL. Base Nacional Comum Curricular (BNCC) — Matemática, Ensino Médio. Ministério da Educação.
- IEZZI, Gelson et al. Fundamentos de Matemática Elementar. Atual Editora.
- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. Ática.
