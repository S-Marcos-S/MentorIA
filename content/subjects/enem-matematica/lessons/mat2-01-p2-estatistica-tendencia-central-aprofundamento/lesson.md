# 1.2 - Estatística: Medidas de Tendência Central (Aprofundamento)

## 1. Intuição e Cenário Real

Uma empresa tem dez funcionários: nove ganham 2 mil reais por mês e o gerente ganha 20 mil reais. A média salarial é $\frac{9 \cdot 2 + 20}{10} = 3{,}8$ mil reais, mas nenhum funcionário ganha perto disso: nove estão abaixo da média e um está muito acima. Já a mediana, o valor central da lista ordenada, é 2 mil reais, e a moda, o valor mais frequente, também é 2 mil reais. As três medidas resumem o mesmo conjunto, mas contam histórias diferentes. Saber calcular cada uma é a parte fácil; o aprofundamento está em saber qual delas representa bem os dados e como calculá-las quando os valores vêm com pesos, frequências ou agrupados em classes.

Três situações avançam além do básico: a **média ponderada**, com importâncias diferentes para cada valor; a **mediana em dados agrupados**, estimada por interpolação quando só conhecemos os intervalos; e a **escolha da medida**, decidir entre média, mediana e moda conforme o contexto, que é o que o ENEM costuma cobrar.

## 2. Fundamentos Básicos

A média aritmética simples é o ponto de equilíbrio dos dados: $\bar{x} = \frac{x_1 + x_2 + \cdots + x_n}{n}$. Quando cada valor $x_i$ tem um peso $p_i$, a **média ponderada** multiplica cada valor pelo seu peso e divide pela soma dos pesos:

$$\bar{x}_p = \frac{p_1 x_1 + p_2 x_2 + \cdots + p_k x_k}{p_1 + p_2 + \cdots + p_k}$$

Um estudante com nota 7 na prova de peso 3, nota 9 no trabalho de peso 2 e nota 8 na participação de peso 1 tem média $\frac{3 \cdot 7 + 2 \cdot 9 + 1 \cdot 8}{3 + 2 + 1} = \frac{47}{6} \approx 7{,}83$. A média simples das três notas seria 8, mas ela ignora que a prova vale mais. Repare que a média ponderada sempre fica entre o menor e o maior valor, puxada para perto dos valores de maior peso. Se todos os pesos forem iguais, ela coincide com a média simples.

A frequência de um valor numa tabela funciona como peso. Se os valores 2, 5 e 8 aparecem com frequências 3, 4 e 3, a média é $\frac{3 \cdot 2 + 4 \cdot 5 + 3 \cdot 8}{10} = \frac{50}{10} = 5$. O mesmo raciocínio vale para juntar grupos: uma turma de 20 alunos com média 6 e outra de 30 alunos com média 8 têm média conjunta $\frac{20 \cdot 6 + 30 \cdot 8}{50} = \frac{360}{50} = 7{,}2$, e não 7, porque o grupo maior pesa mais. Média de médias só funciona com pesos iguais; com tamanhos diferentes, o peso é o tamanho de cada grupo.

A mediana divide a lista ordenada ao meio: com quantidade ímpar, é o termo central; com quantidade par, a média dos dois centrais. Em tabelas de frequência, as posições centrais vêm da frequência acumulada, sem escrever a lista inteira. A moda é o valor de maior frequência; pode não existir ou haver duas ou mais em caso de empate. Para dados qualitativos, como o meio de transporte mais usado, ela é a única medida que faz sentido.

## 3. Aprofundamento Técnico e Mecanismos

Quando os dados vêm **agrupados em classes**, perdemos os valores exatos e passamos a trabalhar com estimativas. Considere o tempo de espera, em minutos, de 40 pessoas:

| Classe (min) | Frequência | Frequência acumulada |
| --- | --- | --- |
| 0 a 10 | 6 | 6 |
| 10 a 20 | 14 | 20 |
| 20 a 30 | 12 | 32 |
| 30 a 40 | 8 | 40 |

Para a **média de dados agrupados**, cada classe é representada pelo seu ponto médio, com peso igual à frequência: $\frac{6 \cdot 5 + 14 \cdot 15 + 12 \cdot 25 + 8 \cdot 35}{40} = \frac{840}{40} = 21$ minutos. É uma estimativa, pois supõe que os valores de cada classe se concentram no centro dela. Para a **moda**, indicamos a classe modal, a de maior frequência, aqui 10 a 20 minutos; a estimativa mais simples é o ponto médio dela, 15 minutos, chamada de moda bruta.

Para a **mediana de dados agrupados**, o procedimento tem três passos. Primeiro, calculamos a posição central $\frac{n}{2} = \frac{40}{2} = 20$. Segundo, procuramos a **classe mediana**: a primeira cuja frequência acumulada alcança esse valor, aqui a classe de 10 a 20, cuja acumulada é exatamente 20. Terceiro, interpolamos dentro da classe supondo distribuição uniforme, com a fórmula:

$$Md = L + \frac{\frac{n}{2} - F_{ant}}{f_{Md}} \cdot h$$

em que $L$ é o limite inferior da classe mediana, $F_{ant}$ é a frequência acumulada até a classe anterior, $f_{Md}$ é a frequência da classe mediana e $h$ é a amplitude da classe. No exemplo, $Md = 10 + \frac{20 - 6}{14} \cdot 10 = 10 + 10 = 20$ minutos. A leitura é intuitiva: já havia 6 pessoas abaixo de 10 minutos, faltavam 14 para chegar à metade, e a classe tem exatamente 14 pessoas, então a mediana cai no fim dela. Note que em dados agrupados usa-se $\frac{n}{2}$, e não $\frac{n+1}{2}$, porque a classe é tratada como um contínuo. Se a tabela trouxer frequências percentuais, a lógica é a mesma: a classe mediana é aquela em que a acumulada cruza os 50 por cento.

![Histograma assimétrico à direita com as linhas da moda, da mediana e da média, nesta ordem, mostrando a média puxada pela cauda de valores altos](images/estatistica-tendencia-central.webp)

Na imagem, com cauda à direita, a moda fica no pico, a mediana no meio e a média é puxada em direção à cauda, como em salários e tempos de espera. Numa distribuição simétrica, as três coincidem ou ficam próximas. Com cauda à esquerda, como notas de prova fácil com teto em 10, a média fica abaixo da mediana. Comparar média e mediana revela o sentido da assimetria sem desenhar o gráfico.

Somar uma constante a todos os valores soma a mesma constante à média, à mediana e à moda; multiplicar todos por uma constante positiva multiplica as três medidas por ela. Se todos os salários sobem 10 por cento, média e mediana também sobem 10 por cento. A média tem ainda uma propriedade exclusiva: a soma total se recupera por $\text{soma} = \bar{x} \cdot n$. Quando a pergunta envolve total ou gasto conjunto, ela é a medida certa, mesmo com valores extremos.

A escolha da medida segue então um roteiro. Dados qualitativos ou a categoria mais comum pedem a **moda**. Distribuição assimétrica, presença de valores extremos ou a pergunta pelo valor típico pedem a **mediana**, que resiste a outliers porque depende só da posição. Dados simétricos, necessidade do total ou cálculos posteriores com a soma pedem a **média**. E quando os valores têm importâncias ou tamanhos diferentes, a média precisa ser **ponderada**, com pesos explícitos, frequências ou tamanhos de grupo.

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM traz tabelas de frequência e contextos de renda, consumo e desempenho, cobrando cálculo e interpretação. Pegadinhas comuns: média simples quando os pesos são diferentes, em notas ou ao juntar turmas de tamanhos distintos; dividir pela quantidade de valores em vez da soma dos pesos; na mediana, esquecer de ordenar ou pegar o valor central da tabela em vez da posição central dos dados; em dados agrupados, usar $\frac{n+1}{2}$, trocar a acumulada anterior pela frequência simples da classe anterior ou esquecer a amplitude; confundir classe modal com classe mediana; e tratar a média como valor típico numa distribuição muito assimétrica.

Outra armadilha é a pergunta inversa: dada a média desejada e os pesos, descobrir a nota que falta. Com pesos 2 e 3, primeira nota 6 e meta 7,5, montamos $\frac{2 \cdot 6 + 3x}{5} = 7{,}5$, donde $x = 8{,}5$; pela média simples, sairia 9, errado. Antes de calcular, pergunte: os pesos são iguais, os dados estão ordenados, há assimetria e a pergunta pede o típico, o mais comum ou o total?

## 5. Exemplo Resolvido Passo a Passo

Uma pesquisa registrou a idade de 60 pessoas, agrupada em classes: de 0 a 20 anos, 10 pessoas; de 20 a 40 anos, 25 pessoas; de 40 a 60 anos, 15 pessoas; de 60 a 80 anos, 10 pessoas. Estime a média, a mediana e a classe modal, e diga qual medida melhor representa a idade típica do grupo.

Passo um, montar as frequências acumuladas e os pontos médios. As acumuladas são 10, 35, 50 e 60. Os pontos médios das classes são 10, 30, 50 e 70 anos.

Passo dois, estimar a média pelos pontos médios com peso igual à frequência: $\bar{x} \approx \frac{10 \cdot 10 + 25 \cdot 30 + 15 \cdot 50 + 10 \cdot 70}{60} = \frac{2300}{60} \approx 38{,}3$ anos.

Passo três, estimar a mediana. A posição central é $\frac{60}{2} = 30$. A primeira acumulada que alcança 30 é 35, da classe de 20 a 40 anos, que é a classe mediana. Interpolando: $Md = 20 + \frac{30 - 10}{25} \cdot 20 = 20 + 16 = 36$ anos. A leitura confirma: faltavam 20 pessoas para a metade, a classe tem 25, então avançamos $\frac{20}{25}$ da amplitude de 20 anos a partir dos 20 anos.

Passo quatro, a classe modal é a de maior frequência, de 20 a 40 anos, com 25 pessoas; a moda bruta é o ponto médio, 30 anos.

Passo cinco, interpretar. A média, 38,3 anos, ficou acima da mediana, 36 anos: leve assimetria à direita, puxada pelas idades mais altas. Para a idade típica, a mediana é a mais fiel, pois metade do grupo tem até 36 anos; a média serve para recuperar a soma aproximada, $38{,}3 \cdot 60 \approx 2300$ anos.

## Pontos-chave

- Média ponderada multiplica cada valor pelo peso e divide pela soma dos pesos, nunca pela quantidade de valores.
- Frequência em tabela e tamanho de grupo funcionam como pesos ao calcular médias.
- Média de médias só vale com grupos do mesmo tamanho; tamanhos diferentes exigem ponderação.
- Em dados agrupados, a média usa o ponto médio de cada classe e a moda é indicada pela classe modal.
- A mediana agrupada usa a posição $\frac{n}{2}$, a classe mediana pela acumulada e interpolação com $Md = L + \frac{\frac{n}{2} - F_{ant}}{f_{Md}} \cdot h$.
- Na fórmula da mediana, $F_{ant}$ é a frequência acumulada até a classe anterior, não a frequência simples dela.
- Cauda à direita puxa a média acima da mediana; cauda à esquerda, abaixo; simetria aproxima as três medidas.
- Moda para categorias e valor mais comum, mediana para o típico com assimetria ou outliers, média para totais e dados simétricos.
- Somar ou multiplicar constante em todos os dados desloca média, mediana e moda do mesmo modo.

## Fontes

- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson et al. Fundamentos de Matemática Elementar: Estatística. São Paulo: Atual.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
