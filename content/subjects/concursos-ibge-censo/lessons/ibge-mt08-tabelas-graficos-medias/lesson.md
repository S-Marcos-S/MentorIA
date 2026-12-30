# 31 - Leitura de tabelas, gráficos e médias

Os resultados do Censo Agropecuário chegam ao público em tabelas e gráficos: número de estabelecimentos por município, área plantada por cultura, produção ao longo dos anos. A prova do Recenseador cobra ler essas representações sem se enganar e resumir conjuntos de dados com a **média aritmética**, simples e ponderada. É a aula que fecha a trilha de Matemática, juntando leitura atenta e conta curta.

![Diagrama de tabelas, gráficos e médias](images/ibge-mt08-tabelas-graficos-medias-diagrama.svg)

## 1. Intuição e Cenário Real

Uma equipe de coleta registrou, de segunda a sexta, o número de estabelecimentos visitados por dia: 32, 38, 35, 41 e 34. Para resumir a semana num único número, soma-se tudo e divide-se pelos dias: $32 + 38 + 35 + 41 + 34 = 180$ visitas, e $180 \div 5 = 36$ visitas por dia em média. A média não é nenhum dos valores observados, mas representa o ritmo típico da equipe e permite planejar quantos dias faltam para concluir o setor.

O mesmo resumo aparece nos resultados do Censo: área média dos estabelecimentos, produção média por hectare, número médio de pessoas ocupadas por estabelecimento. E quando os dados vêm agrupados, como em faixas de área com quantidades diferentes de estabelecimentos, a média precisa respeitar o **peso** de cada grupo: é a média ponderada, a conta mais importante desta aula.

## 2. Fundamentos Básicos

Uma **tabela** organiza dados em linhas e colunas. Antes de usar qualquer número, leia o **título**, que diz o que está sendo medido, os **rótulos** das linhas e colunas, que dizem a quem cada valor se refere, e a **unidade**, que pode estar em hectares, toneladas ou milhares de estabelecimentos. Um valor 85 numa tabela cuja unidade é mil estabelecimentos significa 85.000 estabelecimentos. A linha ou coluna de **total** serve de conferência: a soma das parcelas deve bater com o total; se não bater, alguma leitura está errada.

Os **gráficos** transformam a tabela em imagem. O **gráfico de barras** ou colunas compara categorias, como estabelecimentos por cultura, e a altura de cada barra é proporcional ao valor. O **gráfico de linhas** mostra a evolução no tempo, como a produção de leite ano a ano, e a inclinação indica crescimento ou queda. O **gráfico de setores**, o gráfico de pizza, mostra a participação de cada parte no todo, geralmente em porcentagem, e as fatias somam 100%. Em todos, leia os **eixos**: o que cada um mede, a unidade e a escala, prestando atenção se o eixo vertical começa no zero ou num valor cortado, o que pode exagerar visualmente as diferenças.

A **média aritmética simples** de um conjunto de valores é a soma de todos dividida pela quantidade de valores: $\bar{x} = \frac{x_1 + x_2 + \ldots + x_n}{n}$. A área média de cinco estabelecimentos de 12, 18, 20, 25 e 25 hectares é $\frac{100}{5} = 20$ hectares. A média tem uma propriedade útil: multiplicando a média pela quantidade, recupera-se a soma total, o que permite achar um valor que falta. Se a média de 4 dias de coleta deve ser 36 visitas e nos três primeiros dias foram 32, 38 e 35, o total necessário é $4 \times 36 = 144$ e o quarto dia precisa de $144 - 105 = 39$ visitas.

## 3. Aprofundamento Técnico e Mecanismos

A **média ponderada** é usada quando os valores têm pesos diferentes: multiplica-se cada valor pelo seu peso, somam-se os produtos e divide-se pela soma dos pesos. Exemplo do Censo: num município, 60 estabelecimentos têm área média de 10 hectares e 40 estabelecimentos têm área média de 35 hectares. A área média geral não é a média simples de 10 e 35, que daria 22,5, porque os grupos têm tamanhos diferentes. O cálculo correto pondera: $\frac{60 \times 10 + 40 \times 35}{60 + 40} = \frac{600 + 1.400}{100} = \frac{2.000}{100} = 20$ hectares. Repare que o numerador, 2.000 hectares, é a área total, e o denominador, 100, é o total de estabelecimentos: a média ponderada é, no fundo, total dividido por quantidade, como toda média.

O mesmo raciocínio vale para notas com pesos, preços médios de sacas vendidas em quantidades diferentes e produtividades de áreas de tamanhos distintos. Sempre que a questão der grupos com quantidades diferentes, desconfie da média simples dos valores dos grupos.

Além da média, duas outras medidas resumem um conjunto. A **mediana** é o valor central dos dados ordenados: em 12, 18, 20, 25, 25, a mediana é 20. Com quantidade par de valores, a mediana é a média dos dois centrais: em 10, 14, 20, 26, a mediana é $\frac{14 + 20}{2} = 17$. A **moda** é o valor que mais se repete: em 12, 18, 20, 25, 25, a moda é 25. A **amplitude** é a diferença entre o maior e o menor valor: $25 - 12 = 13$ hectares. A mediana é menos sensível a valores extremos: se um estabelecimento gigante de 500 hectares entrar na lista, a média dispara, mas a mediana quase não muda, e é por isso que relatórios de área frequentemente destacam a mediana.

Nos gráficos de setores, a leitura se faz por porcentagem e, quando necessário, pelo ângulo: a volta completa tem 360 graus, de modo que uma fatia de 25% corresponde a $0{,}25 \times 360 = 90$ graus, e uma fatia de 90 graus representa 25% do total. Se o total é 400 estabelecimentos e a fatia da pecuária é de 40%, são $0{,}40 \times 400 = 160$ estabelecimentos.

## 4. Como a Prova Cobra e Pegadinhas

A pegadinha mais frequente é a **média simples no lugar da ponderada**, quando os grupos têm tamanhos diferentes. A segunda é **ler o gráfico sem olhar a unidade ou a escala do eixo**, confundindo milhares com unidades. A terceira é **somar porcentagens de bases diferentes** ao ler tabelas, como somar a participação de duas culturas calculadas sobre totais distintos. A quarta é esquecer que a média pode ser um número **que não aparece** nos dados e que não precisa ser inteiro: média de 36,5 visitas por dia é perfeitamente válida como resumo, mesmo não existindo meia visita.

Em questões com tabela, sublinhe mentalmente título, unidade e total antes de calcular. Em questões com gráfico, identifique o tipo, os eixos e se o eixo vertical começa no zero. E em questões de média com valor faltante, use a propriedade inversa: total necessário é média vezes quantidade.

## 5. Exemplo Resolvido Passo a Passo

Num município, os estabelecimentos foram agrupados por tamanho. São 50 estabelecimentos pequenos, com área média de 8 hectares; 30 médios, com área média de 20 hectares; e 20 grandes, com área média de 55 hectares. Qual é a área média geral dos estabelecimentos do município?

**Passo 1: reconhecer os pesos.** Os grupos têm quantidades diferentes, 50, 30 e 20 estabelecimentos, logo a média é ponderada, com pesos iguais às quantidades.

**Passo 2: calcular a área total de cada grupo.** Pequenos: $50 \times 8 = 400$ ha. Médios: $30 \times 20 = 600$ ha. Grandes: $20 \times 55 = 1.100$ ha.

**Passo 3: somar áreas e estabelecimentos.** Área total: $400 + 600 + 1.100 = 2.100$ ha. Total de estabelecimentos: $50 + 30 + 20 = 100$.

**Passo 4: dividir.** Área média geral: $2.100 \div 100 = 21$ hectares por estabelecimento.

**Passo 5: conferir contra a média simples errada.** A média simples de 8, 20 e 55 seria $\frac{83}{3}$, aproximadamente 27,7 hectares, maior que a correta, porque trataria os 20 grandes como se pesassem o mesmo que os 50 pequenos. Resposta: **21 hectares** de área média geral.

## Pontos-chave

- Antes de usar uma tabela, leia título, rótulos e unidade; confira se as parcelas somam o total.
- Barras comparam categorias, linhas mostram evolução no tempo e setores mostram participação no todo.
- Média simples é soma dividida pela quantidade; média vezes quantidade devolve o total.
- Com grupos de tamanhos diferentes, a média é ponderada pelos tamanhos dos grupos.
- Mediana é o valor central ordenado, moda é o mais frequente e amplitude é maior menos menor.

## Fontes

- BRASIL. Ministério da Educação. **Base Nacional Comum Curricular (BNCC)** — Matemática, Ensino Fundamental: probabilidade e estatística, tabelas, gráficos e médias.
- FUNDAÇÃO CESGRANRIO. **Edital nº 03/2026**, Anexo III — conteúdo programático de Matemática do Recenseador.
- IBGE. **Censo Agropecuário** — tabelas e gráficos de resultados por município, cultura e tamanho de estabelecimento.
- IBGE/ENCE. **Conhecimentos básicos para o Censo Agropecuário, Florestal e Aquícola** — apostila oficial de apoio ao Recenseador.
- DANTE, Luiz Roberto. **Matemática: Contexto e Aplicações**. São Paulo: Ática.
