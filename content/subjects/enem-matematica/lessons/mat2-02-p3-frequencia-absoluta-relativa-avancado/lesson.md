# 2.3 - Frequência Absoluta e Relativa (Avançado)

## 1. Intuição e Cenário Real

Uma manchete anuncia que sessenta por cento dos alunos aprovados ganharam bolsa, e outra, que apenas doze por cento de todos os alunos ganharam bolsa. As duas podem estar certas ao mesmo tempo, porque cada porcentagem tem um **denominador** diferente: na primeira, o todo é o grupo dos aprovados; na segunda, o todo é a escola inteira. É esse o coração da frequência relativa avançada: não basta dividir, é preciso saber **em relação a quê** se está dividindo.

A frequência absoluta conta quantas vezes cada valor ou categoria aparece. A frequência relativa transforma essa contagem em fração do todo, permitindo comparar turmas, anos e pesquisas de tamanhos diferentes. O ENEM explora exatamente a fronteira entre as duas: tabelas que misturam contagens e porcentagens, gráficos de setores e de barras empilhadas, classes com fronteiras bem marcadas e perguntas com expressões como “até”, “pelo menos”, “menos de” e “entre”. Quem lê a tabela sem identificar o todo, a unidade e os extremos de cada classe acerta a conta e erra a questão.


## 2. Fundamentos Básicos

Se uma categoria aparece $f_i$ vezes num total de $n$ observações, sua **frequência absoluta** é $f_i$ e sua **frequência relativa** é $f_r=f_i/n$, que em porcentagem vale $100f_i/n$. A soma das frequências absolutas devolve $n$; a soma das relativas devolve um, ou cem por cento. Essas duas somas são o primeiro teste de sanidade de qualquer tabela: se não fecham, há categoria faltando, resposta múltipla, arredondamento ou erro de leitura.

A **frequência acumulada** soma as categorias em ordem crescente até certo ponto, e a acumulada relativa faz o mesmo em porcentagem. Ela responde perguntas com “até” e “no máximo”, enquanto o complemento, um menos a acumulada, responde “pelo menos” e “acima de”. Acumulada só faz sentido quando as categorias têm ordem natural, como notas, idades e faixas de renda; acumular cores ou esportes favoritos não significa nada.

Nos dados agrupados em **classes**, a notação decide quem entra onde. A classe $[10,20)$ inclui o dez e exclui o vinte; o vinte pertence à classe seguinte. Quando a tabela escreve “de dez a menos de vinte”, é a mesma convenção. Já “de dez a vinte”, sem esclarecimento, costuma ser lido com os dois extremos incluídos apenas se a classe vizinha começar depois do vinte.

Por fim, a frequência relativa é também uma **probabilidade empírica**: sortear ao acaso um elemento da tabela tem chance $f_i/n$ de cair na categoria.

## 3. Aprofundamento Técnico e Mecanismos

O primeiro mecanismo é **reconstruir o total e as partes que faltam**. Se quarenta e cinco alunos correspondem a dezoito por cento do total, então $n=45/0{,}18=250$, e qualquer outra porcentagem da mesma tabela usa esse total. Se a tabela traz contagens de quase todas as categorias, a que falta é o total menos a soma das demais. O erro clássico é aplicar a porcentagem sobre a soma parcial das categorias visíveis, esquecendo a categoria omitida, como “não responderam” ou “outros”.

O segundo mecanismo é a **porcentagem de porcentagem, com mudança de base**. Se quarenta por cento dos alunos foram aprovados e, entre os aprovados, vinte e cinco por cento ganharam bolsa, os bolsistas são $0{,}40\times0{,}25=0{,}10$, ou seja, dez por cento do total, e não sessenta e cinco nem quinze por cento. Porcentagens encadeadas se multiplicam quando cada uma incide sobre o resultado da anterior. Na direção contrária, para passar de “porcentagem do subgrupo” para “porcentagem do todo”, multiplica-se pela participação do subgrupo; para voltar, divide-se.

O terceiro mecanismo é **comparar grupos de tamanhos diferentes**. Uma turma com dezoito aprovados em trinta alunos tem sessenta por cento de aprovação; outra com vinte e quatro aprovados em quarenta e oito tem cinquenta por cento. A segunda tem mais aprovados em número absoluto e desempenho relativo menor. A regra é simples: para comparar desempenho, use a relativa; para dimensionar recursos, como salas e vagas, use a absoluta.

![Gráfico de barras com frequências absolutas e relativas de tempos de estudo, destacando o acumulado a partir de duas horas](images/frequencia-absoluta-relativa.webp)

O quarto mecanismo envolve **gráficos que escondem o denominador**. No gráfico de setores, o ângulo central é proporcional à frequência relativa: setenta e dois graus correspondem a $72/360=20\%$ do todo. Nas barras empilhadas em porcentagem, cada barra soma cem por cento, mas as barras podem representar totais muito diferentes; um segmento maior em porcentagem pode ser menor em contagem. E no gráfico de barras com eixo vertical truncado, diferenças pequenas parecem enormes: leia os valores, não a altura visual.

O quinto mecanismo é o **histograma com classes de amplitudes diferentes**. Quando as classes têm larguras distintas, a altura da barra deve ser a densidade de frequência, $f_i$ dividido pela amplitude, para que a área represente a contagem. Uma classe de zero a dez com quarenta observações tem densidade quatro por unidade; a classe de dez a trinta, com sessenta observações, tem densidade três. A segunda tem mais observações, mas a primeira é mais concentrada. Comparar alturas sem corrigir a amplitude inverte a conclusão.

O sexto mecanismo liga frequências a **média e mediana**. A média de uma tabela é a soma de cada valor multiplicado por sua frequência absoluta, dividida por $n$: é a média ponderada em que os pesos são as frequências. A mediana se localiza pela acumulada: procura-se a primeira classe cuja acumulada atinge metade do total.

As relações centrais desta aula são:

$$f_r=\frac{f_i}{n}\qquad\sum f_i=n\qquad\sum f_r=1$$

$$F_k=f_1+f_2+\cdots+f_k\qquad\text{“pelo menos”}=1-\frac{F_{k-1}}{n}$$

$$\bar{x}=\frac{\sum x_i f_i}{n}\qquad\text{densidade}=\frac{f_i}{\text{amplitude da classe}}$$

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM cobra o tema em pesquisas de opinião, notas, tempos de deslocamento, consumo, saúde e meio ambiente, quase sempre com tabela ou gráfico e uma pergunta de leitura fina. A sequência segura é: identifique o total, o denominador de cada porcentagem, as fronteiras das classes e o sentido de “até” ou “pelo menos”; depois calcule.

A pegadinha mais frequente é o **denominador trocado**. “Sessenta por cento das meninas praticam esporte” não é sessenta por cento da escola. Antes de multiplicar, sublinhe de quem a porcentagem é. A segunda é o **complemento esquecido**: se a acumulada até duas horas é quarenta e cinco por cento, quem estuda pelo menos duas horas é cinquenta e cinco por cento, e não quarenta e cinco. A terceira é a **fronteira da classe**: quem tem exatamente vinte anos não está em $[10,20)$, e sim na classe seguinte.

Há ainda o **arredondamento**: porcentagens arredondadas podem somar noventa e nove ou cento e um por cento sem que haja erro; três categorias iguais dão trinta e três por cento cada uma. Não force a soma ajustando uma categoria. E cuidado com **respostas múltiplas**: se cada entrevistado pode marcar mais de uma opção, as porcentagens somam mais de cem, e isso é legítimo; para “pelo menos uma das opções”, usa-se a inclusão e exclusão, subtraindo quem marcou as duas.

Por fim, distinga **pontos percentuais** de variação percentual. Subir de vinte para vinte e cinco por cento é um aumento de cinco pontos percentuais, mas de vinte e cinco por cento em termos relativos. As alternativas oferecem os dois números esperando a leitura descuidada. O mesmo cuidado vale para gráficos truncados: a variação real está nos rótulos do eixo, não no impacto visual das barras.

## 5. Exemplo Resolvido Passo a Passo

Uma escola pesquisou o tempo diário de estudo de duzentos e quarenta alunos. Os resultados foram: de zero a menos de uma hora, trinta e seis alunos; de uma a menos de duas horas, setenta e dois; de duas a menos de três horas, oitenta e quatro; de três a menos de quatro horas, trinta e seis; e quatro horas ou mais, doze alunos. Determine a porcentagem que estuda pelo menos duas horas, a porcentagem que estuda menos de duas horas e em qual classe está um aluno que estuda exatamente duas horas.

Passo um: confira o total. Somando as frequências absolutas, $36+72+84+36+12=240$, que confere com o enunciado. As relativas são quinze, trinta, trinta e cinco, quinze e cinco por cento, somando cem por cento. A tabela está íntegra, sem categoria omitida.

Passo dois: traduza “pelo menos duas horas”. Entram as classes a partir de duas horas: $84+36+12=132$ alunos. A frequência relativa é $132/240=0{,}55$, ou seja, cinquenta e cinco por cento. Pelo complemento, quem estuda menos de duas horas são $36+72=108$ alunos, e $108/240=0{,}45$, quarenta e cinco por cento. Repare que cinquenta e cinco mais quarenta e cinco fecha cem, como deve ser: as duas perguntas dividem o todo sem sobreposição.

Passo três: resolva a fronteira. As classes são da forma “de $a$ a menos de $b$”, isto é, intervalos $[a,b)$ que incluem o extremo esquerdo e excluem o direito. Quem estuda exatamente duas horas pertence à classe de duas a menos de três horas, a de maior frequência, e portanto já está contado nos cento e trinta e dois do “pelo menos duas horas”. Se a pergunta fosse “mais de duas horas”, esse aluno ficaria de fora, e a resposta mudaria sem que nenhum número da tabela mudasse.

Passo quatro: confira com a acumulada. A acumulada até menos de duas horas é $36+72=108$, quarenta e cinco por cento; a acumulada até menos de três horas é $108+84=192$, oitenta por cento. Como a metade de duzentos e quarenta é cento e vinte, a mediana cai na classe de duas a menos de três horas, coerente com a maior concentração da tabela.

Síntese para revisão ativa: identifique o denominador de cada porcentagem, confira as somas, traduza “até” e “pelo menos” pela acumulada e pelo complemento, respeite as fronteiras das classes e desconfie de gráficos que escondem o total. Explique cada frase com um exemplo próprio.

## Pontos-chave

- Frequência absoluta conta; frequência relativa divide pelo total: $f_r=f_i/n$, e as somas fecham em $n$ e em cem por cento.
- Toda porcentagem tem um denominador: sublinhe de quem ela é antes de multiplicar, sobretudo em subgrupos.
- Porcentagem de porcentagem se multiplica: quarenta por cento de aprovados com vinte e cinco por cento de bolsistas entre eles dão dez por cento do todo.
- “Até” e “no máximo” usam a acumulada; “pelo menos” usa o complemento, um menos a acumulada anterior.
- Classes $[a,b)$ incluem o extremo esquerdo e excluem o direito: o valor da fronteira pertence à classe seguinte.
- Comparar desempenho pede frequência relativa; dimensionar recursos pede frequência absoluta.
- Em setores, o ângulo é proporcional à relativa; em barras empilhadas em porcentagem e eixos truncados, o gráfico esconde o total e exagera diferenças.
- Histograma com amplitudes diferentes exige densidade: área proporcional à contagem, não altura.
- Arredondamentos podem somar noventa e nove ou cento e um por cento; respostas múltiplas somam mais de cem legitimamente.
- De vinte para vinte e cinco por cento são cinco pontos percentuais e vinte e cinco por cento de aumento relativo.

## Fontes

- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson et al. Fundamentos de Matemática Elementar. São Paulo: Atual.
- LIMA, Elon Lages et al. A Matemática do Ensino Médio. Rio de Janeiro: Sociedade Brasileira de Matemática.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
