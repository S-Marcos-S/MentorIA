# 1.1 - Estatística: Medidas de Tendência Central (Fundamentos)

## 1. Intuição e Cenário Real

Imagine uma turma em que as notas de uma prova foram $4$, $5$, $5$, $6$, $7$, $7$, $7$, $8$ e $9$. Se alguém perguntar qual foi o desempenho típico da turma, uma única resposta numérica precisa resumir nove valores. Esse resumo é o trabalho das **medidas de tendência central**: números que indicam em torno de qual valor os dados se concentram. As três medidas fundamentais são a **média**, a **mediana** e a **moda**, e cada uma responde a uma pergunta ligeiramente diferente sobre o mesmo conjunto.

A média pergunta quanto caberia a cada um se o total fosse dividido igualmente. A mediana pergunta qual valor ocupa o centro da fila ordenada. A moda pergunta qual valor é o mais comum. Nas notas acima, a média é $\dfrac{58}{9} \approx 6{,}44$, a mediana é $7$ e a moda é $7$: as notas baixas puxam a média para baixo do centro da fila.

Essas medidas aparecem em salários, tempos de deslocamento, consumos e em quase toda tabela do ENEM. Calcular cada uma é metade da tarefa; a outra metade, frequentemente mais cobrada, é escolher a medida adequada e interpretar o que ela revela ou esconde. Nesta parte, o objetivo é dominar os fundamentos: definições, cálculo em listas simples, efeito de valores extremos e leitura de tabelas de frequência.

![Gráfico de barras das frequências das notas de quatro a nove, com linhas verticais marcando a média próxima de seis vírgula quatro, a mediana igual a sete e a moda igual a sete](images/tendencia-central.webp)

## 2. Fundamentos Básicos

A **média aritmética** de valores $x_1, x_2, \ldots, x_n$ é a soma de todos eles dividida pela quantidade de valores:

$$\bar{x} = \dfrac{x_1 + x_2 + \cdots + x_n}{n}.$$

A ideia é a da divisão igualitária do total. Por isso a média usa todos os dados e pode ser um número que não aparece na lista, como $6{,}44$ nas notas. Também por isso ela é sensível a valores extremos: um único valor muito alto ou muito baixo a desloca. Quando os valores têm importâncias diferentes, usa-se a **média ponderada**, em que cada valor é multiplicado pelo seu peso, e o denominador é a soma dos pesos:

$$\bar{x}_p = \dfrac{p_1 x_1 + p_2 x_2 + \cdots + p_n x_n}{p_1 + p_2 + \cdots + p_n}.$$

Notas com pesos diferentes em provas e trabalhos são o exemplo clássico de média ponderada.

A **mediana** é o valor central da lista **ordenada**; sem ordenar, não existe mediana. Se a quantidade $n$ de valores é ímpar, a mediana ocupa a posição $\dfrac{n+1}{2}$. Se $n$ é par, a mediana é a média dos dois valores centrais, nas posições $\dfrac{n}{2}$ e $\dfrac{n}{2} + 1$. Ela divide a lista em duas metades com a mesma quantidade de valores e, como depende apenas da posição, um valor gigantesco na ponta quase não a altera.

A **moda** é o valor de maior frequência, ou seja, o que mais se repete. Um conjunto pode ter uma única moda, chamado **unimodal**; duas modas, chamado **bimodal**; mais de duas, chamado **multimodal**; ou nenhuma moda, quando todos os valores aparecem a mesma quantidade de vezes, caso chamado **amodal**. Diferentemente da média e da mediana, a moda também se aplica a dados não numéricos: a cor de carro mais vendida, o tamanho de camiseta mais procurado ou o meio de transporte mais usado são modas de variáveis qualitativas.

## 3. Aprofundamento Técnico e Mecanismos

Considere os tempos, em minutos, que sete estudantes levam para chegar à escola: $12$, $15$, $15$, $18$, $20$, $25$ e $60$. A soma é $165$, e a média é $\dfrac{165}{7} \approx 23{,}6$ minutos. A lista já está ordenada e tem sete valores, logo a mediana é o quarto valor, $18$ minutos. A moda é $15$ minutos, único valor repetido. Repare no efeito do valor extremo $60$: ele puxa a média para $23{,}6$, acima de seis dos sete tempos reais. Dizer que o tempo médio é de quase $24$ minutos descreve mal a experiência da maioria, enquanto a mediana de $18$ minutos representa melhor o estudante típico. Esse contraste é o coração interpretativo do tema: a média sente os extremos, a mediana resiste a eles, e a moda apenas registra o mais comum.

Quando os dados vêm agrupados em uma tabela de frequências, cada valor $x_i$ aparece $f_i$ vezes, e a média passa a ser calculada ponderando cada valor pela sua frequência:

$$\bar{x} = \dfrac{f_1 x_1 + f_2 x_2 + \cdots + f_k x_k}{f_1 + f_2 + \cdots + f_k}.$$

É a mesma média ponderada, com as frequências fazendo o papel dos pesos. A moda, na tabela, é simplesmente o valor com maior frequência. Para a mediana, acumulam-se as frequências até alcançar a posição central. Por exemplo, se as quantidades de irmãos de $20$ alunos são $0$ para $4$ alunos, $1$ para $7$ alunos, $2$ para $6$ alunos e $3$ para $3$ alunos, a média é $\dfrac{0 \cdot 4 + 1 \cdot 7 + 2 \cdot 6 + 3 \cdot 3}{20} = \dfrac{28}{20} = 1{,}4$ irmão por aluno. A moda é $1$, com frequência $7$. Como são $20$ alunos, as posições centrais são a décima e a décima primeira; acumulando frequências, os valores $0$ ocupam as posições de $1$ a $4$, os valores $1$ ocupam de $5$ a $11$, logo ambas as posições centrais valem $1$, e a mediana é $1$.

Outra propriedade útil é a reversibilidade da média: conhecendo a média e a quantidade de valores, recupera-se a soma total multiplicando os dois. Se a média de $8$ notas é $7{,}5$, a soma é $8 \cdot 7{,}5 = 60$. Essa volta resolve problemas em que um novo valor entra no conjunto ou em que se procura o valor que falta para atingir certa média. Mediana e moda não oferecem essa volta, pois resumem posição e frequência, e não o total.

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM, as três medidas aparecem dentro de contextos: tabelas, gráficos de barras, salários, idades e consumos. A conta costuma ser simples; o que separa quem acerta é a leitura do enunciado e da figura. A primeira pegadinha é confundir as medidas: as alternativas trazem, lado a lado, média, mediana e moda, de modo que calcular a medida errada ainda encontra uma alternativa. Sublinhar qual medida é pedida vale pontos.

A segunda pegadinha clássica é esquecer de ordenar os dados antes de procurar a mediana. O valor do meio da lista na ordem em que ela foi apresentada não tem significado algum; a mediana exige a lista ordenada. A terceira é tratar a mediana de quantidade par como um dos dois valores centrais, em vez da média entre eles. A quarta aparece nas tabelas de frequência: calcular a média simples dos valores distintos, ignorando quantas vezes cada um se repete. Em uma tabela, a frequência é o peso, e ignorá-la produz um número que também costuma estar entre as alternativas.

Há ainda as questões de interpretação, em que o exame pergunta qual medida melhor representa um conjunto com valores extremos, como salários de uma empresa em que o dono ganha muito mais que todos os funcionários. Nesses casos, a mediana é a resposta esperada, porque a média seria puxada pelo salário extremo e descreveria mal o funcionário típico. Questões de moda em gráficos pedem apenas identificar a barra mais alta, mas atenção: a moda é o valor correspondente à maior frequência, e não a própria frequência. Se a barra mais alta tem altura $25$ sobre o valor $9$ anos, a moda é $9$ anos, e não $25$.

Por fim, desconfie de médias sem contexto: uma média pode esconder uma distribuição muito desigual, e essa leitura crítica é exatamente o que o ENEM valoriza.

## 5. Exemplo Resolvido Passo a Passo

As idades, em anos, de nove participantes de uma oficina são: $14$, $16$, $15$, $16$, $18$, $16$, $20$, $17$ e $22$. Determine a média, a mediana e a moda das idades, e diga qual medida melhor representa a idade típica do grupo.

Passo um: calcular a média. Somando todas as idades, obtemos $14 + 16 + 15 + 16 + 18 + 16 + 20 + 17 + 22 = 154$. Como são nove participantes, a média é $\dfrac{154}{9} \approx 17{,}1$ anos. Repare que a média não precisa ser uma idade existente no grupo, e de fato ninguém tem $17{,}1$ anos.

Passo dois: ordenar os dados e encontrar a mediana. Em ordem crescente, as idades ficam $14$, $15$, $16$, $16$, $16$, $17$, $18$, $20$ e $22$. Com nove valores, a posição central é a quinta, pois $\dfrac{9+1}{2} = 5$. O quinto valor da lista ordenada é $16$, logo a mediana é $16$ anos: quatro participantes têm idade menor ou igual a $16$, e quatro têm idade maior ou igual a $16$, com o participante central exatamente nos $16$.

Passo três: encontrar a moda. Contando as repetições, a idade $16$ aparece três vezes, e todas as outras aparecem uma única vez. Portanto a moda é $16$ anos, e o conjunto é unimodal.

Passo quatro: interpretar. A média de $17{,}1$ anos ficou acima da mediana e da moda porque as idades $20$ e $22$ puxam a soma para cima. A idade típica é melhor descrita por $16$ anos, mediana e moda ao mesmo tempo. Se um participante de $40$ anos entrasse, a média subiria para $\dfrac{194}{10} = 19{,}4$ anos, a mediana seria $\dfrac{16 + 17}{2} = 16{,}5$ anos e a moda seguiria $16$: a média sente o extremo, mediana e moda resistem.

## Pontos-chave

- Medidas de tendência central resumem um conjunto em um valor típico: média, mediana e moda respondem a perguntas diferentes sobre os mesmos dados.
- Média aritmética é a soma dos valores dividida pela quantidade deles; usa todos os dados, pode não pertencer à lista e é sensível a valores extremos.
- Média ponderada multiplica cada valor pelo seu peso e divide pela soma dos pesos; em tabelas de frequência, os pesos são as frequências.
- Mediana é o valor central da lista ordenada: posição $\dfrac{n+1}{2}$ se $n$ é ímpar, e média dos dois valores centrais se $n$ é par.
- Moda é o valor mais frequente; pode ser única, dupla, múltipla ou inexistente, e também se aplica a dados qualitativos.
- Diante de valores extremos, como salários muito desiguais, a mediana costuma representar melhor o caso típico que a média.
- Erros clássicos: não ordenar para a mediana, ignorar frequências na média de uma tabela e responder a frequência em vez do valor modal.

## Fontes

- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson; HAZZAN, Samuel; DEGENSZAJN, David. Fundamentos de Matemática Elementar: Matemática Comercial, Matemática Financeira, Estatística Descritiva. São Paulo: Atual.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
