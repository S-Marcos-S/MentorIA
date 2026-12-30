# 3.1 - Variância e Desvio Padrão (Fundamentos)

## 1. Intuição e Cenário Real

Imagine duas turmas que fizeram a mesma prova. Na turma A, as notas de quatro alunos foram $6$, $7$, $7$ e $8$. Na turma B, as notas foram $4$, $7$, $7$ e $10$. Calculando a média, as duas turmas empatam: nas duas, a soma é $28$ e a média é $7$. Se a média fosse a única informação, pareceria desempenho idêntico. Mas na turma A todos ficaram perto da média; na turma B, há um aluno bem abaixo e outro bem acima, e o $7$ representa mal os extremos.

Essa diferença tem nome: **dispersão**, ou seja, o quanto os valores de um conjunto se espalham em torno da média. A média diz onde está o centro; as medidas de dispersão dizem se os dados estão concentrados perto desse centro ou afastados dele. As duas medidas mais importantes são a **variância** e o **desvio padrão**, presentes em contextos como regularidade de um atleta, estabilidade de uma máquina, variação de temperatura e risco de um investimento.

Nesta primeira parte, o objetivo é entender o significado dessas medidas, o roteiro de cálculo a partir dos desvios e a interpretação na unidade dos dados. Tabelas de frequência e propriedades de transformação ficam para as próximas partes.

![Duas retas numéricas com a mesma média 7: na turma A os pontos 6, 7, 7 e 8 estão concentrados perto da média; na turma B os pontos 4, 7, 7 e 10 estão mais espalhados](images/variancia-desvio-padrao.webp)

## 2. Fundamentos Básicos

O ponto de partida é o **desvio** de cada valor em relação à média. Se a média do conjunto é $\bar{x}$ e um valor observado é $x_i$, o desvio desse valor é $x_i - \bar{x}$. Desvio positivo significa valor acima da média; desvio negativo, valor abaixo; desvio zero, valor igual à média. Na turma A, com média $7$, os desvios são $-1$, $0$, $0$ e $1$. Na turma B, também com média $7$, os desvios são $-3$, $0$, $0$ e $3$. Só de olhar os desvios já se percebe qual turma é mais dispersa.

Surge então um problema: como resumir os desvios em um único número? A média simples dos desvios não serve, porque a soma dos desvios em relação à média é **sempre zero**: os desvios positivos cancelam exatamente os negativos. Nas duas turmas, a soma dos desvios é zero, embora as dispersões sejam bem diferentes. É preciso eliminar o sinal antes de tirar a média, e a estatística faz isso elevando cada desvio ao quadrado.

A **variância** é a média dos quadrados dos desvios. Para um conjunto com $n$ valores, ela é dada por:

$$V = \frac{(x_1 - \bar{x})^2 + (x_2 - \bar{x})^2 + \cdots + (x_n - \bar{x})^2}{n}.$$

Na turma A, os quadrados dos desvios são $1$, $0$, $0$ e $1$, cuja soma é $2$; dividindo por $4$, a variância é $0{,}5$. Na turma B, os quadrados são $9$, $0$, $0$ e $9$, cuja soma é $18$; dividindo por $4$, a variância é $4{,}5$. A variância da turma B é nove vezes a da turma A, o que traduz numericamente o espalhamento maior. Repare que elevar ao quadrado não só elimina o sinal: ele também dá peso maior aos desvios grandes, pois um desvio de $3$ vira $9$, enquanto três desvios de $1$ somam apenas $3$ nos quadrados.

A variância tem um inconveniente: sua unidade é a unidade dos dados elevada ao quadrado. Se as notas estão em pontos, a variância está em pontos ao quadrado, uma unidade difícil de interpretar. Para voltar à unidade original, tira-se a raiz quadrada da variância, obtendo o **desvio padrão**, representado por $DP$ ou pela letra grega $\sigma$:

$$DP = \sqrt{V}.$$

Na turma A, $DP = \sqrt{0{,}5} \approx 0{,}71$ ponto. Na turma B, $DP = \sqrt{4{,}5} \approx 2{,}12$ pontos. Agora a leitura fica direta: na turma A, os valores se afastam tipicamente cerca de $0{,}71$ ponto da média; na turma B, cerca de $2{,}12$ pontos. Quanto menor o desvio padrão, mais concentrados os dados em torno da média e mais regular o conjunto; quanto maior, mais espalhados e menos a média representa cada valor individual.

## 3. Aprofundamento Técnico e Mecanismos

O roteiro de cálculo é sempre o mesmo, em quatro passos: calcular a média, obter o desvio de cada valor, elevar os desvios ao quadrado e tirar a média desses quadrados para achar a variância; por fim, a raiz quadrada da variância fornece o desvio padrão. Uma tabela com valor, desvio e quadrado do desvio reduz os erros de conta.

Considere as notas $2$, $4$, $4$, $4$, $5$, $5$, $7$ e $9$. A soma é $40$ e, com $8$ valores, a média é $\bar{x} = 5$. Os desvios são $-3$, $-1$, $-1$, $-1$, $0$, $0$, $2$ e $4$, que somam zero, como deve ser. Os quadrados dos desvios são $9$, $1$, $1$, $1$, $0$, $0$, $4$ e $16$, cuja soma é $32$. A variância é $V = \dfrac{32}{8} = 4$ pontos ao quadrado, e o desvio padrão é $DP = \sqrt{4} = 2$ pontos. Interpretação: as notas se afastam tipicamente $2$ pontos da média $5$, o que combina com valores que vão de $2$ a $9$.

Algumas propriedades básicas ajudam a conferir resultados. A variância e o desvio padrão nunca são negativos, pois são construídos a partir de quadrados e de uma raiz quadrada. Eles valem zero somente quando todos os valores são iguais, caso em que não há dispersão alguma: se todos tiraram $7$, cada desvio é zero e a variância é zero. Além disso, um valor muito afastado dos demais, um ponto fora da curva, aumenta bastante a variância, porque seu desvio grande é elevado ao quadrado. É o que acontece com a nota $9$ no exemplo acima: sozinha, ela contribui com $16$ dos $32$ da soma dos quadrados, metade do total.

Vale registrar uma distinção que aparece em textos de estatística. Quando os dados representam **toda a população** de interesse, divide-se a soma dos quadrados por $n$, como fizemos aqui. Quando os dados são apenas uma **amostra** usada para estimar a dispersão da população, costuma-se dividir por $n - 1$. Nas questões do ENEM com conjuntos completos de valores, a divisão é por $n$, salvo indicação contrária do enunciado. Nesta aula, trabalhamos sempre com a divisão por $n$.

Por fim, a relação é de mão dupla: a variância é o quadrado do desvio padrão, e o desvio padrão é a raiz da variância. Se a variância é $25$, o desvio padrão é $5$, na unidade dos dados. A unidade ajuda a distingui-los: variância em unidade ao quadrado, desvio padrão na unidade original.

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM, variância e desvio padrão costumam aparecer em situações de comparação: dois atletas com a mesma média de pontos, duas máquinas que produzem peças com a mesma medida média, duas cidades com a mesma temperatura média. A pergunta típica é qual deles é mais regular, mais estável ou mais previsível. A resposta é sempre o de **menor desvio padrão**, pois menor dispersão significa valores mais próximos da média. Muitas vezes a questão nem pede a conta completa: basta perceber, pelos valores, qual conjunto está mais concentrado.

A primeira pegadinha é concluir que médias iguais significam desempenhos iguais. Como vimos nas turmas A e B, a média não enxerga o espalhamento; é exatamente para isso que existem as medidas de dispersão. A segunda é trocar variância por desvio padrão: se a questão pede o desvio padrão e você entrega a variância, o número estará errado e a unidade também. Confira sempre se o passo da raiz quadrada foi feito.

A terceira pegadinha está na conta: esquecer de elevar os desvios ao quadrado, somar os desvios e obter zero, ou dividir a soma dos quadrados por um número diferente da quantidade de valores. Um teste de sanidade ajuda: a soma dos desvios deve dar zero. Outra conferência é a ordem de grandeza: o desvio padrão costuma ser menor que a amplitude do conjunto.

Há ainda a leitura do contexto. Desvio padrão pequeno nem sempre é melhor: em um investimento, dispersão grande significa risco maior, mas também possibilidade de ganho maior. A matemática entrega a medida; o enunciado define o que é desejável.

## 5. Exemplo Resolvido Passo a Passo

Dois jogadores de basquete marcaram, em quatro partidas, os seguintes pontos. Jogador A: $18$, $20$, $20$ e $22$. Jogador B: $12$, $20$, $20$ e $28$. Qual deles foi mais regular? Calcule a variância e o desvio padrão de cada um.

Passo um: calcular as médias. Para o jogador A, a soma é $80$ e a média é $\bar{x}_A = \dfrac{80}{4} = 20$ pontos. Para o jogador B, a soma também é $80$ e a média é $\bar{x}_B = 20$ pontos. As médias empatam, então a decisão depende da dispersão.

Passo dois: obter os desvios e seus quadrados. Para o jogador A, os desvios em relação a $20$ são $-2$, $0$, $0$ e $2$, e os quadrados são $4$, $0$, $0$ e $4$, somando $8$. Para o jogador B, os desvios são $-8$, $0$, $0$ e $8$, e os quadrados são $64$, $0$, $0$ e $64$, somando $128$. Note como o quadrado amplifica os desvios grandes do jogador B.

Passo três: calcular as variâncias dividindo pelo número de partidas. Para o jogador A, $V_A = \dfrac{8}{4} = 2$ pontos ao quadrado. Para o jogador B, $V_B = \dfrac{128}{4} = 32$ pontos ao quadrado.

Passo quatro: tirar a raiz quadrada para obter os desvios padrão. Para o jogador A, $DP_A = \sqrt{2} \approx 1{,}41$ ponto. Para o jogador B, $DP_B = \sqrt{32} \approx 5{,}66$ pontos.

Conclusão: o jogador A foi mais regular, pois seu desvio padrão, cerca de $1{,}41$ ponto, é bem menor que o do jogador B, cerca de $5{,}66$ pontos. Os dois têm a mesma média de $20$ pontos, mas o jogador A oscila pouco em torno dela, enquanto o jogador B alterna partidas fracas e excelentes. O roteiro média, desvios, quadrados, variância e raiz resolve todos os casos fundamentais desta aula.

## Pontos-chave

- A média indica o centro; variância e desvio padrão medem a dispersão, isto é, o espalhamento dos valores em torno da média.
- O desvio de um valor é $x_i - \bar{x}$; a soma de todos os desvios é sempre zero, por isso os desvios são elevados ao quadrado.
- Variância é a média dos quadrados dos desvios: $V = \dfrac{(x_1 - \bar{x})^2 + \cdots + (x_n - \bar{x})^2}{n}$, em unidade ao quadrado.
- Desvio padrão é a raiz quadrada da variância, $DP = \sqrt{V}$, na mesma unidade dos dados; ele indica o afastamento típico em relação à média.
- Menor desvio padrão significa conjunto mais regular e concentrado; maior desvio padrão, conjunto mais espalhado.
- Variância e desvio padrão nunca são negativos e valem zero somente quando todos os valores são iguais.
- Médias iguais não implicam dispersões iguais: compare sempre o desvio padrão para decidir regularidade.

## Fontes

- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson; HAZZAN, Samuel; DEGENSZAJN, David. Fundamentos de Matemática Elementar: Matemática Comercial, Matemática Financeira e Estatística Descritiva. São Paulo: Atual.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
