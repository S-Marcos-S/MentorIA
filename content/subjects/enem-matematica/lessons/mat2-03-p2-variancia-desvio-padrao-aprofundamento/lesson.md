# 3.2 - Variância e Desvio Padrão (Aprofundamento)

## 1. Intuição e Cenário Real

Duas turmas fizeram a mesma prova. Na turma A, as notas de quatro alunos foram $6$, $7$, $7$ e $8$. Na turma B, foram $4$, $4$, $10$ e $10$. A média das duas é $7$, mas seria estranho dizer que os desempenhos foram equivalentes: em A, todos ficaram perto da média; em B, metade ficou bem abaixo e metade tirou nota máxima. A média resume o centro, mas não diz nada sobre o **espalhamento** dos dados em torno dele. É esse espalhamento, chamado de dispersão, que a variância e o desvio padrão medem.

Nesta parte, o foco é o cálculo completo e a comparação: dados dois conjuntos, qual é o mais **regular**, constante e homogêneo? A resposta passa pelo desvio padrão quando as médias são parecidas e pelo **coeficiente de variação** quando as médias ou as unidades diferem muito.

## 2. Fundamentos Básicos

O ponto de partida é o **desvio** de cada valor em relação à média: para um valor $x_i$ e média $\bar{x}$, o desvio é $x_i - \bar{x}$. Somar os desvios não adianta, porque os positivos e os negativos sempre se cancelam e a soma é zero. A solução da variância é elevar cada desvio ao quadrado antes de tirar a média. Assim, a **variância** de um conjunto com $n$ valores é

$$\sigma^2 = \frac{(x_1 - \bar{x})^2 + (x_2 - \bar{x})^2 + \cdots + (x_n - \bar{x})^2}{n}.$$

Elevar ao quadrado tem dois efeitos: elimina o sinal e dá peso maior aos valores mais distantes da média. Um desvio de $6$ contribui com $36$, enquanto seis desvios de $1$ contribuiriam com $6$ no total. Por isso a variância é tão sensível a valores extremos.

O problema da variância é a unidade: se os dados estão em pontos, a variância está em pontos ao quadrado, algo difícil de interpretar. O **desvio padrão** resolve isso tirando a raiz quadrada: $\sigma = \sqrt{\sigma^2}$. A raiz devolve a medida à unidade original dos dados, e o desvio padrão pode ser lido como a distância típica de um valor até a média. Variância e desvio padrão nunca são negativos, e valem zero somente quando todos os valores são iguais.

Veja o cálculo com os valores $4$, $6$, $7$, $9$ e $14$. A média é $\frac{4 + 6 + 7 + 9 + 14}{5} = 8$. Os desvios são $-4$, $-2$, $-1$, $1$ e $6$, cujos quadrados são $16$, $4$, $1$, $1$ e $36$, somando $58$. A variância é $\frac{58}{5} = 11{,}6$ e o desvio padrão é $\sqrt{11{,}6} \approx 3{,}41$. Ou seja, um valor típico desse conjunto fica a cerca de $3{,}4$ unidades da média $8$.

Existe ainda uma fórmula alternativa, útil quando a média não é um número redondo: a variância é a **média dos quadrados menos o quadrado da média**, isto é, $\sigma^2 = \frac{x_1^2 + x_2^2 + \cdots + x_n^2}{n} - \bar{x}^2$. No exemplo, a média dos quadrados é $\frac{16 + 36 + 49 + 81 + 196}{5} = \frac{378}{5} = 75{,}6$, e $75{,}6 - 8^2 = 75{,}6 - 64 = 11{,}6$, o mesmo resultado. Quando os dados vêm numa tabela de frequências, cada quadrado de desvio entra multiplicado pela sua frequência, e o denominador é a soma das frequências.

Detalhe de divisor: para um conjunto completo, divide-se por $n$; para uma amostra que estima a dispersão de uma população maior, divide-se por $n - 1$ (variância amostral). No ENEM, salvo aviso do enunciado, o divisor é $n$.

## 3. Aprofundamento Técnico e Mecanismos

Comparar regularidade é comparar dispersão: **menor desvio padrão, conjunto mais regular**. Volte às turmas da abertura. Na turma A, os desvios em relação à média $7$ são $-1$, $0$, $0$ e $1$; a variância é $\frac{1 + 0 + 0 + 1}{4} = 0{,}5$ e o desvio padrão é $\sqrt{0{,}5} \approx 0{,}71$ ponto. Na turma B, os desvios são $-3$, $-3$, $3$ e $3$; a variância é $\frac{9 + 9 + 9 + 9}{4} = 9$ e o desvio padrão é $3$ pontos. Mesma média, dispersões muito diferentes: A é bem mais regular. Repare que, para decidir quem é mais regular, comparar as variâncias basta, pois a raiz quadrada preserva a ordem; só tire a raiz se a questão pedir o desvio padrão.

Atalho para comparações: com o mesmo número de valores e a mesma média, basta comparar a **soma dos quadrados dos desvios**. E nem sempre é preciso calcular: se os valores de um conjunto estão visivelmente mais colados na média, a conclusão sai por inspeção, como muitas questões do ENEM esperam.

A amplitude, diferença entre o maior e o menor valor, é uma medida de dispersão mais fraca, porque usa só os dois extremos. Os conjuntos $\{0, 5, 5, 10\}$ e $\{0, 0, 10, 10\}$ têm a mesma média $5$ e a mesma amplitude $10$, mas variâncias diferentes: $\frac{25 + 0 + 0 + 25}{4} = 12{,}5$ no primeiro e $\frac{25 + 25 + 25 + 25}{4} = 25$ no segundo. O desvio padrão enxerga o que a amplitude não vê: no segundo conjunto, nenhum valor está perto da média.

O desvio padrão, porém, tem um limite: ele depende da escala. Um desvio de $5$ kg é muito para pacotes de massa média $50$ kg, mas um desvio de $8$ cm é pouco para alturas de média $160$ cm. Para comparar dispersões de conjuntos com médias muito diferentes ou unidades diferentes, usa-se o **coeficiente de variação**, definido por $CV = \frac{\sigma}{\bar{x}}$, geralmente expresso em porcentagem. No exemplo, o CV da massa é $\frac{5}{50} = 10\%$ e o da altura é $\frac{8}{160} = 5\%$: apesar do desvio padrão maior em valor absoluto, as alturas são relativamente mais homogêneas. O CV é adimensional, pois a unidade do desvio cancela com a da média, e **menor CV significa conjunto mais regular em termos relativos**.

![Dois conjuntos com a mesma média sete: pontos concentrados perto da média no conjunto regular e pontos afastados no conjunto disperso](images/variancia-desvio-padrao.webp)

As transformações dos dados têm efeitos previsíveis. Somar uma constante $k$ a todos os valores desloca a média em $k$, mas não muda nenhum desvio, logo variância e desvio padrão ficam iguais; o CV, porém, muda, porque o denominador muda. Multiplicar todos os valores por uma constante positiva $k$ multiplica a média e o desvio padrão por $k$, a variância por $k^2$ e deixa o CV inalterado. Nos valores $4$, $6$, $7$, $9$ e $14$, somar $10$ a cada um leva a média a $18$ e mantém o desvio em $3{,}41$; dobrar cada valor leva a média a $16$, a variância a $4 \cdot 11{,}6 = 46{,}4$ e o desvio a $2 \cdot 3{,}41 \approx 6{,}81$, com o mesmo CV de antes. Essas propriedades aparecem em questões de mudança de unidade, como converter metros para centímetros.

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM cobra dispersão quase sempre como interpretação: tabelas ou gráficos com dois ou mais conjuntos, mesma média ou médias próximas, e a pergunta sobre quem foi mais regular, mais constante ou mais homogêneo. O cálculo completo aparece com conjuntos pequenos, de quatro a seis valores, montados para as contas fecharem. Em geral, a estratégia é comparar somas de quadrados de desvios antes de pensar em raiz quadrada.

As pegadinhas mais comuns são estas. Escolher o maior desvio como mais regular, quando o correto é o menor. Confundir variância com desvio padrão, esquecendo a raiz ou tirando-a sem necessidade; a unidade denuncia o erro. Comparar desvios de conjuntos com médias muito diferentes sem o coeficiente de variação. Achar que somar uma constante aumenta a dispersão, quando ela só desloca a média. Multiplicar os dados por $k$ e a variância só por $k$, esquecendo o quadrado. Dividir por $n - 1$ numa questão descritiva comum. E usar a amplitude como se medisse a dispersão inteira. Diante das alternativas, pergunte o que está sendo comparado: centro, dispersão absoluta ou relativa.

## 5. Exemplo Resolvido Passo a Passo

Dois jogadores marcaram gols em quatro partidas. O jogador A fez $2$, $3$, $3$ e $4$ gols; o jogador B fez $0$, $3$, $3$ e $6$ gols. Determine quem foi mais regular e calcule o coeficiente de variação de cada um.

Passo um, as médias. Para A, $\bar{x}_A = \frac{2 + 3 + 3 + 4}{4} = 3$. Para B, $\bar{x}_B = \frac{0 + 3 + 3 + 6}{4} = 3$. As médias são iguais, então a comparação de regularidade pode ser feita direto pelos desvios, sem precisar do CV para decidir, embora a questão também o peça.

Passo dois, desvios e quadrados. Em A, os desvios em relação a $3$ são $-1$, $0$, $0$ e $1$, com quadrados $1$, $0$, $0$ e $1$, somando $2$. A variância é $\frac{2}{4} = 0{,}5$ gol ao quadrado e o desvio padrão é $\sqrt{0{,}5} \approx 0{,}71$ gol. Em B, os desvios são $-3$, $0$, $0$ e $3$, com quadrados $9$, $0$, $0$ e $9$, somando $18$. A variância é $\frac{18}{4} = 4{,}5$ e o desvio padrão é $\sqrt{4{,}5} \approx 2{,}12$ gols.

Passo três, a conclusão e os coeficientes de variação. Como $0{,}71 < 2{,}12$, o jogador A foi o mais regular. Os coeficientes são $CV_A = \frac{0{,}71}{3} \approx 23{,}6\%$ e $CV_B = \frac{2{,}12}{3} \approx 70{,}7\%$. Com médias iguais, o CV confirma a ordem do desvio padrão; ele é indispensável quando as médias diferem.

## Pontos-chave

- A média resume o centro; variância e desvio padrão medem o espalhamento em torno dela.
- Variância é a média dos quadrados dos desvios em relação à média; desvio padrão é a raiz quadrada da variância.
- A variância fica na unidade ao quadrado; o desvio padrão volta à unidade original e lê-se como distância típica até a média.
- Menor desvio padrão, ou menor variância, significa conjunto mais regular, constante e homogêneo.
- Para comparar regularidade, comparar as variâncias basta; a raiz só é necessária se pedirem o desvio padrão.
- Com o mesmo $n$ e a mesma média, compare direto a soma dos quadrados dos desvios.
- A amplitude usa só os extremos; conjuntos com a mesma amplitude podem ter dispersões bem diferentes.
- O coeficiente de variação, $CV = \frac{\sigma}{\bar{x}}$, compara dispersões relativas quando as médias ou as unidades diferem; menor CV, mais homogêneo.
- Somar constante a todos os dados não muda variância nem desvio padrão; multiplicar por $k$ multiplica o desvio por $k$ e a variância por $k^2$, sem mudar o CV.
- Em questões descritivas do ENEM, o divisor da variância é $n$; o $n - 1$ é da variância amostral.

## Fontes

- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson et al. Fundamentos de Matemática Elementar: Estatística. São Paulo: Atual.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
