# 48.1 - Índice de Gini e Desigualdade - Fundamentos

## 1. Intuição e Cenário Real

Dois países podem ter a mesma renda média e, ainda assim, viver realidades muito diferentes. Num deles, quase todas as famílias ganham valores próximos da média; no outro, uma pequena parcela concentra grande parte da renda, enquanto a maioria sobrevive com pouco. A média, sozinha, não revela essa diferença. Para enxergar como a renda se reparte dentro de uma sociedade, a sociologia e a economia recorrem a dois instrumentos que trabalham juntos: a **curva de Lorenz**, que desenha a repartição, e o **índice de Gini**, que resume esse desenho em um único número.

A ideia central desta aula é a seguinte: **o índice de Gini mede o grau de concentração de renda de um grupo, variando de $0$, quando todos recebem o mesmo, a $1$, quando uma única pessoa concentra toda a renda**. Quanto mais próximo de zero, mais igualitária é a distribuição; quanto mais próximo de um, maior é a concentração. O instrumento foi proposto pelo estatístico italiano Corrado Gini em 1912, a partir do gráfico criado poucos anos antes pelo economista Max Lorenz, em 1905.

Antes de avançar, convém fixar o vocabulário. **Concentração de renda** é o acúmulo desproporcional da renda nas mãos de uma parcela pequena da população. **Curva de Lorenz** é o gráfico que acumula, ao mesmo tempo, a fração da população e a fração da renda que ela recebe. **Linha de igualdade perfeita** é a diagonal que representaria uma repartição totalmente igual. **Renda domiciliar per capita** é a renda total do domicílio dividida pelo número de moradores, base usual do cálculo brasileiro. Com esses quatro termos, a leitura do índice fica bem mais simples.

![Diagrama da aula](images/indice-gini-48-p1-fundamentos.svg)

## 2. Fundamentos Básicos

A construção da curva de Lorenz segue um roteiro fixo. Primeiro, ordenam-se as pessoas da menor para a maior renda. Depois, acumulam-se duas porcentagens em paralelo: a porcentagem da população já considerada e a porcentagem da renda total que esse grupo recebe. Assim, pergunta-se, por exemplo: os $20\%$ mais pobres ficam com que fatia da renda? E os $40\%$ mais pobres? Cada resposta vira um ponto no gráfico, com a população acumulada no eixo horizontal e a renda acumulada no eixo vertical, ambos de $0$ a $100\%$. Ligando os pontos, obtém-se a curva.

Se a renda fosse repartida com igualdade total, os $20\%$ mais pobres receberiam $20\%$ da renda, os $50\%$ mais pobres receberiam $50\%$, e o gráfico seria uma reta diagonal, a **linha de igualdade perfeita**. Na vida real, porém, os grupos de menor renda recebem uma fatia menor do que o seu peso na população, de modo que a curva real se afasta da diagonal e fica sempre abaixo dela, tocando-a apenas no início, em $(0, 0)$, e no fim, em $(100\%, 100\%)$. Quanto mais funda a curva mergulha, maior é a desigualdade daquela sociedade.

O índice de Gini transforma esse afastamento em número. Chamando de $A$ a área entre a diagonal e a curva, e de $B$ a área abaixo da curva, tem-se $G = \dfrac{A}{A+B}$. Como o gráfico é um quadrado de lado $1$, a área abaixo da diagonal vale sempre $0{,}5$, o que permite escrever também $G = 2A$ ou $G = 1 - 2B$. Na igualdade perfeita, a curva coincide com a diagonal, a área $A$ some e o índice vale zero. No extremo oposto, com toda a renda nas mãos de uma pessoa, a curva anda colada aos eixos e o índice se aproxima de um.

[[interactive:int-1]]

## 3. Aprofundamento Técnico e Mecanismos

Uma leitura frequente nas provas é a da escala de $0$ a $100$, obtida multiplicando o índice por cem. Um Gini de $0{,}50$ pode aparecer como $50$ pontos, sem que o significado mude: continua indicando concentração elevada. Países com distribuição mais igualitária costumam registrar valores em torno de $0{,}25$ a $0{,}35$, enquanto sociedades muito concentradas ultrapassam $0{,}50$. O Brasil, historicamente, figura nesse segundo grupo, tema da próxima aula desta sequência.

Vale notar que o índice não serve apenas para a renda. A mesma lógica mede a concentração de terra, de riqueza acumulada ou de qualquer grandeza que se reparte entre pessoas. Um Gini da posse da terra próximo de $1$, por exemplo, indicaria que quase toda a área agricultável pertence a poucos proprietários. Em todos os casos, o raciocínio é idêntico: ordena-se do menor para o maior, acumula-se a fração do grupo e compara-se com a diagonal da igualdade.

Outro ponto técnico importante é a unidade de análise. O IBGE calcula o Gini brasileiro a partir do **rendimento domiciliar per capita**: soma-se a renda de todos os moradores, divide-se pelo número de pessoas da casa e atribui-se esse valor a cada morador. Pesquisas de outros países podem usar a renda individual do trabalho ou a renda disponível depois dos impostos, o que gera números um pouco diferentes para a mesma realidade. Por isso, comparações sérias sempre indicam a fonte, o ano e o tipo de renda medido.

[[interactive:int-2]]

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM, o tema aparece sobretudo na área de Ciências Humanas, ligado à estratificação social, à cidadania e às políticas públicas, mas também pode surgir em Matemática, na leitura de gráficos e porcentagens acumuladas. A questão típica apresenta uma curva de Lorenz ou uma tabela de frações da renda e pede a interpretação correta: qual grupo concentra mais, o que aconteceria se a curva se aproximasse da diagonal, ou o que um índice maior significa na comparação entre dois países ou dois anos.

As armadilhas mais frequentes são quatro. Primeira: inverter o sentido da escala, supondo que Gini alto indica igualdade, quando indica concentração. Segunda: confundir desigualdade com pobreza, pois um país pode ser pobre e relativamente igualitário, ou rico e muito desigual. Terceira: tratar o índice como medida do nível de renda, quando ele mede apenas a repartição, sem dizer se o país é rico ou pobre. Quarta: confundir a curva de Lorenz com outras curvas de nome parecido, como a curva de Laffer, que trata de impostos e arrecadação e nada tem a ver com distribuição de renda.

## 5. Exemplo Resolvido Passo a Passo

Considere uma cidade fictícia dividida em cinco grupos iguais, cada um com $20\%$ da população, recebendo as seguintes fatias da renda total: $5\%$, $10\%$, $15\%$, $25\%$ e $45\%$, do grupo mais pobre ao mais rico. Pergunta-se: como fica a curva de Lorenz e qual é, aproximadamente, o índice de Gini dessa cidade?

Passo um: acumulam-se as fatias. Os $20\%$ mais pobres detêm $5\%$ da renda; os $40\%$ mais pobres, $15\%$; os $60\%$, $30\%$; os $80\%$, $55\%$; e toda a população, $100\%$. Passo dois: esses pares formam os pontos da curva, bem abaixo da diagonal, sinal de concentração relevante, sobretudo no grupo mais rico. Passo três: somando as áreas dos trapézios abaixo da curva, obtém-se $B \approx 0{,}31$, e portanto $G = 1 - 2B \approx 0{,}38$. A cidade fictícia é desigual, mas menos concentrada que o Brasil atual. O método fica assim: ordenar, acumular, desenhar a curva e só então resumir o afastamento da diagonal em um número entre zero e um.

[[interactive:int-3]]
 Esse cuidado de leitura, repetido em todas as aulas da sequência, é o que transforma um dado solto em argumento sociológico consistente, capaz de sustentar tanto uma questão objetiva quanto um parágrafo de redação bem construído.

## Pontos-chave

- **Índice de Gini**: número de $0$ a $1$ que mede a concentração de renda; perto de zero, igualdade; perto de um, concentração máxima.
- **Curva de Lorenz**: população acumulada, do mais pobre ao mais rico, contra renda acumulada; fica abaixo da diagonal.
- **Linha de igualdade perfeita**: diagonal em que cada fração da população recebe a mesma fração da renda.
- **Fórmula**: $G = \dfrac{A}{A+B} = 2A = 1 - 2B$, com $A$ entre a diagonal e a curva e $B$ abaixo da curva.
- **Origem**: gráfico de Max Lorenz (1905) e índice de Corrado Gini (1912).
- **Base brasileira**: rendimento domiciliar per capita medido pelo IBGE na PNAD Contínua.

## Fontes

- IBGE. Pesquisa Nacional por Amostra de Domicílios Contínua: rendimento de todas as fontes 2024. Rio de Janeiro: IBGE, 2025.
- IPEA. O que é? Índice de Gini. Revista Desafios do Desenvolvimento. Brasília: IPEA.
- GINI, C. Variabilità e mutabilità. Bolonha: Tipografia di Paolo Cuppinelli, 1912.
- LORENZ, M. O. Methods of measuring the concentration of wealth. Journal of the American Statistical Association, v. 9, n. 70, 1905.
- INEP. Matriz de Referência do ENEM: Ciências Humanas e suas Tecnologias. Brasília: Ministério da Educação.
