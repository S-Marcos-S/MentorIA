# 3.3 - Variância e Desvio Padrão (Avançado)

## 1. Intuição e Cenário Real

Dois atletas têm a mesma média de pontos por jogo. Um entrega quase sempre o mesmo desempenho; o outro alterna partidas apagadas e partidas brilhantes. Para o técnico que precisa de previsibilidade, eles não são equivalentes, e é a dispersão que separa os dois. A variância e o desvio padrão medem esse espalhamento em torno da média: quanto menores, mais regulares e homogêneos são os dados.

Nesta parte avançada, o ENEM pergunta o que acontece com a dispersão quando todos os valores recebem um bônus fixo, são reajustados em porcentagem, mudam de unidade, quando um dado entra ou sai, ou quando dois grupos são reunidos. Quem conhece as regras de transformação responde em duas linhas: **deslocar todos os dados não muda o espalhamento; esticar todos os dados estica o espalhamento na mesma proporção**.

## 2. Fundamentos Básicos

Para dados $x_1, x_2, \ldots, x_n$ com média $\bar{x}$, o desvio de cada valor é $x_i-\bar{x}$. A soma de todos os desvios é sempre zero, porque os desvios positivos compensam os negativos; por isso eles são elevados ao quadrado antes de tirar a média. A **variância** é essa média dos quadrados dos desvios, e o **desvio padrão** é a raiz quadrada da variância:

$$\text{Var}=\frac{(x_1-\bar{x})^2+(x_2-\bar{x})^2+\cdots+(x_n-\bar{x})^2}{n}\qquad\text{e}\qquad \sigma=\sqrt{\text{Var}}$$

A variância fica na unidade ao quadrado; o desvio padrão volta à unidade original e é a distância típica de um valor até a média. Ambos nunca são negativos e valem zero somente quando todos os valores são iguais. No ENEM, salvo indicação contrária, divide-se por $n$; a divisão por $n-1$ é da variância amostral corrigida.

Duas ferramentas algébricas sustentam tudo o que vem depois. A primeira é a identidade que troca a média dos quadrados dos desvios pela diferença entre a média dos quadrados e o quadrado da média:

$$\text{Var}=\frac{x_1^2+x_2^2+\cdots+x_n^2}{n}-\bar{x}^2$$

A segunda é a recuperação das somas a partir da média e da variância. Se conhecemos $n$, $\bar{x}$ e a variância, conhecemos também a soma dos dados e a soma dos quadrados dos dados, sem precisar da lista original:

$$\sum x_i=n\bar{x}\qquad\text{e}\qquad \sum x_i^2=n\left(\text{Var}+\bar{x}^2\right)$$

Com essas somas, acrescentar, retirar ou substituir um valor vira uma atualização de somas. Em tabela de frequências, cada quadrado de desvio entra multiplicado pela sua frequência, e o denominador é a soma das frequências.

## 3. Aprofundamento Técnico e Mecanismos

O primeiro mecanismo é a **transformação afim** $y_i=ax_i+b$, aplicada a todos os dados. A média acompanha a transformação inteira, mas a dispersão só sente o fator de escala:

$$\bar{y}=a\bar{x}+b\qquad\text{e}\qquad \text{Var}_y=a^2\,\text{Var}_x\qquad\text{e}\qquad \sigma_y=|a|\,\sigma_x$$

Somar uma constante desloca o conjunto sem alterar as distâncias internas: a média sobe, variância e desvio padrão ficam iguais. Multiplicar por $a$ multiplica cada desvio por $a$, cada quadrado por $a^2$ e o desvio padrão por $|a|$; o módulo impede desvio padrão negativo quando $a$ é negativo. Converter minutos para segundos multiplica média e desvio padrão por sessenta e a variância por três mil e seiscentos. Um reajuste de dez por cento multiplica média e desvio padrão por $1{,}10$ e a variância por $1{,}21$, alta de vinte e um por cento.

![Dois conjuntos de pontos sobre retas numéricas com a mesma média e dispersões diferentes, e o efeito de deslocar e de esticar os dados](images/variancia-desvio-padrao.webp)

O segundo mecanismo é comparar dispersões quando as médias são diferentes, usando o **coeficiente de variação**, a razão entre o desvio padrão e a média, geralmente em porcentagem:

$$CV=\frac{\sigma}{\bar{x}}$$

Um desvio padrão de dois gramas é enorme para pacotes de cinquenta gramas e desprezível para sacos de cinco quilogramas: em regularidade relativa, quem decide é o coeficiente de variação. Multiplicar todos os dados por constante positiva não o muda, pois numerador e denominador ganham o mesmo fator; somar constante positiva o diminui, porque a média cresce e o desvio padrão fica parado. Por isso um bônus fixo igual para todos torna os salários relativamente mais homogêneos.

O terceiro mecanismo é **atualizar o conjunto sem a lista**. Num grupo de nove valores com média dez e variância quatro, a soma é noventa e a soma dos quadrados é $9\cdot(4+100)=936$. Se entra um décimo valor igual a vinte, a nova média é onze, a nova soma de quadrados é $1336$ e a nova variância é $1336/10-121=12{,}6$. Retirar ou corrigir um valor é subtrair das duas somas, e somar o certo no caso da correção. Caso surpreendente: retirar um valor igual à média mantém a média, mas aumenta a variância, pois a mesma soma de quadrados de desvios é dividida por menos dados; acrescentar um valor igual à média diminui a variância.

O quarto mecanismo é **reunir dois grupos**. A média do conjunto reunido é a média ponderada das médias, com pesos iguais aos tamanhos dos grupos. A variância reunida, porém, não é a média das variâncias: ela soma a dispersão interna de cada grupo com um termo que mede o afastamento entre as médias dos grupos. Se os dois grupos têm o mesmo tamanho, médias $\bar{x}_A$ e $\bar{x}_B$ e variâncias $\text{Var}_A$ e $\text{Var}_B$, vale:

$$\text{Var}_{\text{total}}=\frac{\text{Var}_A+\text{Var}_B}{2}+\left(\frac{\bar{x}_A-\bar{x}_B}{2}\right)^2$$

Dois grupos internamente regulares, mas com médias bem diferentes, formam um total bem disperso. Para qualquer tamanho de grupo, some dados e quadrados dos dois grupos e aplique a identidade uma única vez.

O quinto mecanismo é a **sensibilidade a valores extremos**. Como os desvios são elevados ao quadrado, um desvio de vinte contribui com quatrocentos, o quádruplo de um desvio de dez: um único dado aberrante pode inverter uma comparação de regularidade. A amplitude, que só enxerga os extremos, pode apontar para um lado enquanto o desvio padrão, que usa todos os dados, aponta para o outro.

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM cobra regularidade de atletas e máquinas, qualidade, notas, salários e tempos de produção, entregando média e desvio padrão prontos ou comparando dois grupos. Menor desvio padrão significa maior regularidade absoluta; com médias muito diferentes, compare o coeficiente de variação.

A pegadinha mais frequente é **confundir variância com desvio padrão na transformação**. Se todos os dados são multiplicados por três, o desvio padrão triplica, mas a variância fica multiplicada por nove. As alternativas trazem os dois fatores lado a lado. O antídoto é perguntar, antes de calcular, se o número dado no enunciado está na unidade dos dados ou na unidade ao quadrado.

Outra pegadinha é o **bônus fixo contra o reajuste percentual**. Somar o mesmo valor a todos os salários não altera o desvio padrão, mas reduz o coeficiente de variação; reajustar todos em porcentagem aumenta média e desvio padrão na mesma proporção e mantém o coeficiente de variação. Quem conclui que o bônus fixo aumenta a dispersão porque os salários ficaram maiores erra a questão inteira.

Há ainda a **troca de unidade** e a **inversão de sinal**: de metros para centímetros, o desvio padrão multiplica por cem e a variância por dez mil, sem mudar a dispersão real; comparar desvios em unidades diferentes não faz sentido. Em $y=50-x$, o desvio padrão segue positivo e igual ao original. E desconfie: média maior não significa maior dispersão, e desvio padrão zero significa dados todos iguais, não dados nulos.

## 5. Exemplo Resolvido Passo a Passo

Os tempos de produção de uma peça, em minutos, têm média de vinte minutos e desvio padrão de quatro minutos. Um novo processo transforma cada tempo segundo a regra $y=1{,}5x+2$, isto é, cada tempo é multiplicado por um vírgula cinco e acrescido de dois minutos de inspeção. Determine a nova média, a nova variância, o novo desvio padrão e o que acontece com o coeficiente de variação.

Passo um: identifique a transformação. Ela é do tipo $y=ax+b$, com $a=1{,}5$ e $b=2$. A constante somada desloca os dados e não afeta a dispersão; o fator multiplicativo estica os desvios.

Passo dois: calcule a nova média aplicando a transformação inteira: $\bar{y}=1{,}5\cdot20+2=32$ minutos. A média sente tanto a multiplicação quanto a soma.

Passo três: calcule a dispersão. A variância original é o quadrado do desvio padrão, $16$ minutos quadrados. A nova variância é $a^2$ vezes a original: $2{,}25\cdot16=36$ minutos quadrados. O novo desvio padrão é $|a|$ vezes o original: $1{,}5\cdot4=6$ minutos, o que confere com a raiz quadrada de trinta e seis. Repare que os dois minutos de inspeção não entraram em nenhuma das duas contas de dispersão.

Passo quatro: compare a dispersão relativa. O coeficiente de variação original é $4/20=20\%$; o novo é $6/32=18{,}75\%$. Embora o desvio padrão tenha subido de quatro para seis minutos, a dispersão relativa diminuiu, porque a média cresceu proporcionalmente mais. Relativamente mais regular é o novo processo, apesar do desvio padrão maior: a inversão que o ENEM gosta de cobrar.

Síntese para revisão ativa: deslocar não muda a dispersão, multiplicar por $a$ multiplica o desvio padrão por $|a|$ e a variância por $a^2$, médias diferentes pedem coeficiente de variação, e entrar, sair ou reunir dados se resolve recuperando a soma e a soma dos quadrados. Explique cada frase com um exemplo próprio.

## Pontos-chave

- Variância é a média dos quadrados dos desvios em relação à média; desvio padrão é a sua raiz quadrada, na unidade original dos dados.
- Somar uma constante a todos os dados muda a média e não muda variância nem desvio padrão.
- Multiplicar todos os dados por $a$ multiplica o desvio padrão por $|a|$ e a variância por $a^2$; reajuste percentual e troca de unidade são casos desse tipo.
- Coeficiente de variação é desvio padrão dividido pela média e decide comparações de regularidade relativa entre grupos de médias diferentes.
- Bônus fixo igual para todos reduz o coeficiente de variação; reajuste percentual igual para todos mantém o coeficiente de variação.
- Com $n$, média e variância, recuperam-se a soma dos dados e a soma dos quadrados, o que resolve acrescentar, retirar, corrigir e reunir grupos.
- Reunir grupos com médias diferentes aumenta a variância total além da média das variâncias internas.
- Acrescentar um valor igual à média diminui a variância; retirar um valor igual à média aumenta a variância.
- Valores extremos pesam ao quadrado na variância e podem inverter comparações de regularidade.

## Fontes

- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson et al. Fundamentos de Matemática Elementar. São Paulo: Atual.
- BUSSAB, Wilton de Oliveira; MORETTIN, Pedro Alberto. Estatística Básica. São Paulo: Saraiva.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
