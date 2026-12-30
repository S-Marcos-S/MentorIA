# 2.2 - Frequência Absoluta e Relativa (Aprofundamento)

## 1. Intuição e Cenário Real

Uma turma de quarenta alunos fez uma prova valendo dez pontos. Dizer apenas que doze alunos tiraram nota entre quatro e seis já informa alguma coisa, mas a pergunta que decide a aprovação é outra: quantos ficaram abaixo de seis? Para responder, não basta olhar uma linha da tabela; é preciso somar as linhas anteriores. Essa soma corrida é a **frequência acumulada**, e ela transforma uma tabela de contagens numa ferramenta de leitura de limiares: abaixo de quanto, acima de quanto, até onde vai a metade da turma.

Nesta parte, três ideias se juntam: acumular, somando frequências de cima para baixo na ordem dos valores; agrupar em **classes**, intervalos que resumem variáveis contínuas como altura e tempo; e desenhar, com o **histograma** de barras encostadas e a **ogiva**, a curva da acumulada. Quem domina essas leituras resolve a maioria das questões de estatística do ENEM só interpretando a tabela ou o gráfico certos.

## 2. Fundamentos Básicos

A **frequência absoluta** $f_i$ é a contagem de observações num valor ou numa classe. A **frequência relativa** $f_{ri}$ é a fração do total, $f_{ri} = \frac{f_i}{n}$, em que $n$ é o número total de observações; multiplicada por cem, vira porcentagem. As somas de conferência são obrigatórias: as absolutas somam $n$ e as relativas somam um, ou cem por cento, a menos de arredondamento.

A **frequência absoluta acumulada** $F_i$ soma as absolutas da primeira linha até a linha considerada: $F_i = f_1 + f_2 + \cdots + f_i$. A **frequência relativa acumulada** $F_{ri}$ faz o mesmo com as relativas, ou divide $F_i$ por $n$. Veja a turma das notas, agrupada em classes de amplitude dois:

| Classe de notas | $f_i$ | $f_{ri}$ | $F_i$ | $F_{ri}$ |
| --- | ---: | ---: | ---: | ---: |
| $0 \vdash 2$ | 4 | 10% | 4 | 10% |
| $2 \vdash 4$ | 8 | 20% | 12 | 30% |
| $4 \vdash 6$ | 12 | 30% | 24 | 60% |
| $6 \vdash 8$ | 10 | 25% | 34 | 85% |
| $8 \vdash 10$ | 6 | 15% | 40 | 100% |

A leitura acumulada responde de imediato: abaixo de seis estão vinte e quatro alunos, sessenta por cento da turma. Acima de seis, portanto, estão quarenta por cento, que é o complemento da acumulada: $100\% - 60\%$. A última acumulada é sempre o total, quarenta e cem por cento; se não for, há erro de contagem ou de soma. A acumulada só faz sentido com linhas ordenadas; somar categorias sem ordem não produz leitura de limiar.

Da acumulada recupera-se a frequência simples desfazendo a soma: $f_i = F_i - F_{i-1}$. Se uma tabela traz só as acumuladas $4, 12, 24, 34, 40$, as frequências das classes são $4$, $12 - 4 = 8$, $24 - 12 = 12$, $34 - 24 = 10$ e $40 - 34 = 6$. A prova adora entregar só a acumulada e pedir uma classe do meio.

## 3. Aprofundamento Técnico e Mecanismos

Quando a variável é contínua ou tem valores demais, agrupamos em classes. Cada classe tem **limite inferior**, **limite superior** e **amplitude** $h$, a diferença entre os limites. A notação $4 \vdash 6$ indica que o quatro entra na classe e o seis não: o limite inferior é incluído e o superior fica para a classe seguinte. Sem essa convenção, uma nota exatamente igual a seis seria contada duas vezes ou nenhuma. A última classe costuma ser fechada dos dois lados, para não perder o maior valor observado. O **ponto médio** da classe, a média dos limites, representa a classe nos cálculos aproximados: na classe $4 \vdash 6$, o ponto médio é cinco.

Escolher o número de classes $k$ equilibra detalhe e leitura: classes demais picotam a tabela, de menos escondem a forma. A referência clássica é a **regra de Sturges**, $k \approx 1 + 3{,}322 \log_{10} n$; para $n = 100$, $k \approx 7{,}6$, umas oito classes. A amplitude de cada classe é a amplitude total dividida por $k$, arredondada para cima para o maior valor caber na última classe. Dados de doze a sessenta e oito têm amplitude total cinquenta e seis; com oito classes, $56 / 8 = 7$ por classe.

O agrupamento tem um preço: perde-se o valor exato de cada observação. Da tabela das notas não sabemos se os doze alunos da classe $4 \vdash 6$ tiraram quatro, cinco ou quase seis. Por isso, média e mediana calculadas de dados agrupados são **estimativas**. A média agrupada usa os pontos médios ponderados pelas frequências: $\bar{x} \approx \frac{\sum f_i x_i}{n}$, em que $x_i$ é o ponto médio da classe. Para a turma, $\bar{x} \approx \frac{4 \cdot 1 + 8 \cdot 3 + 12 \cdot 5 + 10 \cdot 7 + 6 \cdot 9}{40} = \frac{212}{40} = 5{,}3$. A **classe modal** é a de maior frequência, aqui $4 \vdash 6$, e indica uma faixa frequente, não uma nota exata repetida. A acumulada localiza a mediana: com quarenta alunos, as posições centrais são a vigésima e a vigésima primeira; como a acumulada salta de doze para vinte e quatro na classe $4 \vdash 6$, é nela que está a mediana.

![Histograma das notas de quarenta alunos com barras encostadas por classe e a curva da frequência acumulada subindo até quarenta](images/frequencia-acumulada-histograma.webp)

O **histograma** desenha a tabela de classes: no eixo horizontal, as classes em ordem; barras **encostadas**, sem espaço entre elas, porque as classes cobrem um contínuo; a largura de cada barra é a amplitude da classe. Com classes de mesma amplitude, a altura pode ser a frequência absoluta ou a relativa, e a forma é a mesma. Isso o diferencia do gráfico de colunas de categorias, cujas barras são separadas e podem ser reordenadas. No histograma, reordenar as barras destruiria a informação: a posição horizontal é o valor da variável.

O cuidado maior aparece com **classes de amplitudes diferentes**. Aí, quem deve ser proporcional à frequência é a **área** da barra, não a altura. A altura passa a ser a **densidade de frequência**, $d_i = \frac{f_i}{h_i}$. Suponha duas classes de renda: de zero a dez, com vinte famílias, e de dez a trinta, com trinta famílias. A segunda tem mais famílias, mas é o dobro de larga; as densidades são $20/10 = 2$ e $30/20 = 1{,}5$ famílias por unidade, e a barra da primeira classe fica mais alta. Quem lê só a altura conclui o contrário da verdade. Em histogramas bem construídos com classes desiguais, o eixo vertical traz densidade, e a frequência de cada classe é a área do retângulo.

Duas curvas completam o desenho. O **polígono de frequências** liga ponto médio e frequência de cada classe, resumindo a forma numa linha. A **ogiva** liga limite superior e frequência acumulada; só sobe e termina no total. Nela, um limiar na horizontal dá quantos estão abaixo dele, e a metade do total na vertical estima a mediana.

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM entrega a tabela ou o histograma pronto e pede uma leitura: porcentagem abaixo de um valor, observações num intervalo, classe modal, comparação entre turmas. A conta é curta; o erro está em ler a coluna errada.

As armadilhas mais comuns são estas. Confundir frequência da classe com acumulada: doze alunos estão entre quatro e seis, mas vinte e quatro estão abaixo de seis. Somar a coluna das acumuladas esperando obter o total: cada observação entra várias vezes nessa soma, e o resultado não é $n$. Esquecer o complemento: quem pede acima do limiar quer cem por cento menos a acumulada até ele. Comparar frequências absolutas de grupos com totais diferentes: trinta aprovados em cinquenta é mais que quarenta aprovados em cem, pois sessenta por cento supera quarenta por cento; para comparar, use a relativa. Ler a altura do histograma com classes desiguais como se fosse frequência, ignorando a densidade. Contar o valor da fronteira na classe errada: na notação $4 \vdash 6$, o seis pertence à classe seguinte. Tratar média ou mediana de dados agrupados como exatas, quando são estimativas pelo ponto médio e pela classe. E afirmar a nota mais comum a partir da classe modal, que só entrega a faixa. Diante das alternativas, conferir se as absolutas somam o total e se a última acumulada fecha em cem por cento elimina boa parte dos distratores antes de qualquer cálculo.

## 5. Exemplo Resolvido Passo a Passo

Uma empresa registrou o tempo de entrega, em minutos, de cinquenta pedidos, agrupados assim: de dez a vinte minutos, cinco pedidos; de vinte a trinta, quinze; de trinta a quarenta, dezoito; de quarenta a cinquenta, doze. Determine a porcentagem de entregas que levaram trinta minutos ou mais, a classe da mediana e uma estimativa do tempo médio.

Passo um, montar as colunas. As frequências absolutas somam $5 + 15 + 18 + 12 = 50$, conferindo o total. As relativas são dez, trinta, trinta e seis e vinte e quatro por cento. As acumuladas absolutas são $5$, $20$, $38$ e $50$; as relativas acumuladas, dez, quarenta, setenta e seis e cem por cento.

Passo dois, ler o limiar pelo complemento. Abaixo de trinta minutos estão vinte pedidos, quarenta por cento. Logo, trinta minutos ou mais são $100\% - 40\% = 60\%$ das entregas, ou trinta pedidos, que também é a soma direta das duas últimas classes, $18 + 12$.

Passo três, localizar a mediana e estimar a média. Com cinquenta pedidos, as posições centrais são a vigésima quinta e a vigésima sexta. A acumulada chega a vinte na classe de vinte a trinta e salta para trinta e oito na de trinta a quarenta; portanto, a mediana está na classe de trinta a quarenta minutos. Para a média estimada, os pontos médios são quinze, vinte e cinco, trinta e cinco e quarenta e cinco: $\bar{x} \approx \frac{5 \cdot 15 + 15 \cdot 25 + 18 \cdot 35 + 12 \cdot 45}{50} = \frac{1620}{50} = 32{,}4$ minutos. Repare no roteiro: conferir o total, acumular, ler limiares pelo complemento e tratar média e mediana agrupadas como estimativas, nunca como valores exatos.

## Pontos-chave

- Frequência absoluta é contagem; relativa é a fração do total, e as relativas somam cem por cento.
- Acumulada soma da primeira linha até a linha considerada; a última acumulada é o total.
- Acima de um limiar é o complemento da acumulada: cem por cento menos a acumulada até ele.
- Da acumulada recupera-se a frequência simples: $f_i = F_i - F_{i-1}$.
- Na classe $4 \vdash 6$, o limite inferior entra e o superior vai para a classe seguinte.
- Regra de Sturges sugere o número de classes; a amplitude da classe cobre a amplitude total.
- Histograma tem barras encostadas, na ordem dos valores; não é gráfico de categorias.
- Com classes desiguais, a área é proporcional à frequência e a altura é a densidade $f_i / h_i$.
- Classe modal é faixa mais frequente; média e mediana agrupadas são estimativas.

## Fontes

- BUSSAB, Wilton de Oliveira; MORETTIN, Pedro Alberto. Estatística Básica. São Paulo: Saraiva.
- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
