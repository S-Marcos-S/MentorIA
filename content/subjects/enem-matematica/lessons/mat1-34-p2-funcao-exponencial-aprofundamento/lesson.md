# 34.2 - Função Exponencial — Aprofundamento: Crescimento, Juros, Meia-Vida e Translações

## 1. Intuição e Cenário Real

Uma cultura de bactérias começa com quinhentas células e dobra a cada três horas. Depois de três horas são mil; depois de seis, duas mil; depois de nove, quatro mil. Repare no padrão: em intervalos iguais de tempo, a quantidade não aumenta sempre do mesmo valor, ela é **multiplicada** sempre pelo mesmo fator. É essa multiplicação repetida que define um fenômeno exponencial e faz o crescimento parecer lento no começo e explosivo depois.

O mesmo mecanismo governa situações muito diferentes. Uma população que cresce dez por cento ao ano multiplica-se por $1{,}1$ a cada ano. Um capital aplicado a juros compostos multiplica-se pelo fator $1 + i$ a cada período, porque os juros de um mês entram na base de cálculo do mês seguinte. Um medicamento eliminado pelo organismo cai à metade a cada meia-vida: multiplica-se por $\frac{1}{2}$ em intervalos iguais. Um material radioativo faz o mesmo, e é assim que se data um fóssil pelo carbono-14. Crescimento populacional, juros compostos e meia-vida são, no fundo, a mesma função com fatores diferentes.

Nesta parte de aprofundamento, o objetivo é dominar a **modelagem**: traduzir o enunciado para $N(t) = N_0 \cdot b^{t}$, identificando valor inicial, fator por período e o que o expoente conta; lidar com duplicações e meias-vidas a cada certo intervalo; e ler as **translações** do gráfico. Quem domina essas leituras resolve a família inteira de questões do tema.

## 2. Fundamentos Básicos

A função exponencial básica é $f(x) = b^{x}$, com base $b > 0$ e $b \neq 1$. A variável fica no expoente, e isso a distingue da função potência, como $x^2$, em que a variável fica na base. O domínio é o conjunto dos reais, a imagem é formada só por valores positivos e o gráfico sempre passa pelo ponto $(0, 1)$, pois $b^0 = 1$. Se $b > 1$, a função é **crescente**; se $0 < b < 1$, é **decrescente**, aproximando-se do eixo horizontal sem nunca tocá-lo: o eixo é uma **assíntota**, e uma exponencial pura nunca vale zero nem fica negativa.

Nos problemas aplicados, a forma de trabalho é $N(t) = N_0 \cdot b^{t}$. O coeficiente $N_0$ é o **valor inicial**, o valor da grandeza quando $t = 0$. A base $b$ é o **fator de multiplicação por período**: a cada unidade de $t$, a grandeza é multiplicada por $b$. Taxa percentual vira fator somando ou subtraindo de um: aumento de vinte por cento por período corresponde ao fator $1{,}20$; redução de quinze por cento, ao fator $0{,}85$. Confundir taxa com fator, escrevendo $0{,}20$ no lugar de $1{,}20$, é o erro mais frequente do tema.

Quando a multiplicação acontece a cada intervalo $T$, e não a cada unidade, o expoente conta **quantos intervalos** se passaram: $N(t) = N_0 \cdot k^{\frac{t}{T}}$, em que $k$ é o fator por intervalo. Se uma população dobra a cada quatro horas, o modelo é $N(t) = N_0 \cdot 2^{\frac{t}{4}}$; em doze horas, o expoente vale três e a população foi multiplicada por oito. Numa tabela, divida um valor pelo anterior em intervalos iguais: razão sempre igual indica padrão exponencial; diferença sempre igual indica padrão linear.

Por fim, o ponto de partida do relógio importa. Se o valor conhecido é o do instante inicial, o expoente é $t$. Se o valor conhecido é o do primeiro ano e a contagem começa nele, já houve zero aumentos naquele instante, e o expoente passa a ser $t - 1$. Essa troca de um no expoente é uma pegadinha clássica, e a conferência é simples: substitua o instante conhecido e veja se a fórmula devolve o valor dado.

## 3. Aprofundamento Técnico e Mecanismos

No **crescimento populacional** com taxa constante, o modelo é $P(t) = P_0 \cdot (1 + i)^{t}$. Uma cidade com cinquenta mil habitantes crescendo dois por cento ao ano segue $P(t) = 50000 \cdot 1{,}02^{t}$; em dez anos, o fator acumulado é $1{,}02^{10} \approx 1{,}219$, e a população chega a cerca de sessenta e um mil habitantes. Repare que dois por cento ao ano por dez anos não é vinte por cento no total, e sim aproximadamente vinte e um vírgula nove, porque cada aumento incide sobre a população já aumentada. Taxa constante é hipótese temporária: recursos limitam qualquer população real.

Nos **juros compostos**, o montante é $M = C \cdot (1 + i)^{t}$, em que $C$ é o capital inicial, $i$ é a taxa por período escrita em decimal e $t$ é o número de períodos. É exatamente uma função exponencial do tempo, enquanto os juros simples, $M = C \cdot (1 + i \cdot t)$, formam uma função afim. Mil reais a dez por cento ao mês viram, em três meses, $1000 \cdot 1{,}1^{3} = 1331$ reais no regime composto, contra mil e trezentos no simples; a diferença, pequena no início, cresce sem parar porque a curva exponencial se afasta da reta. A regra de ouro é casar as unidades: taxa mensal pede tempo em meses, taxa anual pede tempo em anos. E lembre que montante é capital mais juros: se a pergunta pede só os juros, subtraia o capital no fim.

Na **meia-vida**, o tempo $T$ necessário para a quantidade cair à metade gera o modelo $Q(t) = Q_0 \cdot \left(\frac{1}{2}\right)^{\frac{t}{T}}$. Depois de uma meia-vida restam cinquenta por cento do inicial; depois de duas, vinte e cinco; depois de três, doze vírgula cinco. Cada intervalo corta metade do que ainda existe, nunca metade do valor original, e por isso a quantidade se aproxima de zero sem atingi-lo em tempo finito. Um medicamento de cento e sessenta miligramas com meia-vida de quatro horas deixa oitenta, quarenta e vinte miligramas após quatro, oito e doze horas. O número de meias-vidas não precisa ser inteiro: o expoente fracionário cuida dos instantes intermediários. Na datação por carbono-14, de meia-vida de cerca de cinco mil setecentos e trinta anos, compara-se a quantidade atual com a original em potências de dois.

![Diagrama com curva de crescimento exponencial e barras de meia-vida](images/funcao-exponencial.webp)

As **translações** deslocam o gráfico sem mudar sua forma. Em $f(x) = b^{x - h} + k$, o termo $k$, fora do expoente, desloca a curva verticalmente: somar $k$ sobe o gráfico, a assíntota passa a ser a reta $y = k$ e, com coeficiente positivo, a imagem passa a ser $y > k$. É o modelo do resfriamento, em que a temperatura se aproxima da temperatura ambiente, e não de zero. Já o termo $h$, dentro do expoente, desloca horizontalmente: $b^{x - h}$ anda $h$ unidades para a direita, e $b^{x + h}$ anda para a esquerda, ao contrário do sinal que aparece. Há ainda a leitura algébrica: $2^{x + 2} = 4 \cdot 2^{x}$, ou seja, deslocar para a esquerda equivale a multiplicar por uma constante. Um coeficiente positivo, como em $3 \cdot 2^{x}$, estica o gráfico e muda o valor inicial para três, sem tocar a assíntota. Trocar o sinal do expoente inverte o comportamento, pois $b^{-x} = \left(\frac{1}{b}\right)^{x}$. Constantes desconhecidas se descobrem substituindo pontos conhecidos do gráfico.

Para **resolver equações**, o caminho é igualar as bases: $2^{x + 1} = 32$ vira $2^{x + 1} = 2^{5}$, e os expoentes se igualam, dando $x = 4$. Quando o alvo não é potência exata da base, como em $2^{t} = 6$, entra o logaritmo, que é justamente a ferramenta feita para isolar um expoente: $t = \frac{\log 6}{\log 2}$. Confira o domínio do contexto: tempo ou quantidade negativa denuncia erro de montagem.

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM quase nunca entrega a função pronta: ele descreve a cultura, a cidade, a aplicação ou o remédio e espera que você monte o modelo. A leitura deve caçar quatro informações: o valor inicial, o fator ou a taxa por período, o intervalo em que a multiplicação acontece e o que exatamente a pergunta pede, um valor futuro ou o tempo para atingir uma meta.

As pegadinhas se repetem. A primeira é usar a taxa como fator, escrevendo $0{,}1$ onde deveria estar $1{,}1$. A segunda é o expoente deslocado: valor dado no primeiro ano pede $t - 1$, e valor dado no instante zero pede $t$; confira substituindo o instante conhecido. A terceira é esquecer de dividir o tempo pelo intervalo de duplicação ou de meia-vida, usando $2^{t}$ quando o correto é $2^{\frac{t}{T}}$. A quarta é tratar meia-vida como subtração fixa, imaginando que depois de duas meias-vidas a quantidade zera, quando na verdade resta um quarto do inicial. A quinta é misturar unidades, com taxa mensal e tempo em anos. A sexta é confundir montante com juros, ou valor restante com redução percentual: restar doze vírgula cinco por cento significa ter reduzido oitenta e sete vírgula cinco. Por fim, nas translações, desconfie do sinal: $b^{x - 3}$ desloca para a direita, e quem soma constante fora do expoente muda a assíntota, não o valor inicial apenas.

## 5. Exemplo Resolvido Passo a Passo

Uma cultura começa com quinhentas bactérias e dobra a cada três horas. Em quanto tempo a cultura atinge trinta e duas mil bactérias?

Passo um, modelar. O valor inicial é $N_0 = 500$, o fator por intervalo é dois e o intervalo de duplicação é $T = 3$ horas, logo $N(t) = 500 \cdot 2^{\frac{t}{3}}$, com $t$ em horas. Conferindo o ponto de partida: em $t = 0$, a fórmula devolve quinhentas, como deve ser; em $t = 3$, devolve mil, exatamente o dobro.

Passo dois, montar a equação da meta. Queremos $500 \cdot 2^{\frac{t}{3}} = 32000$. Dividindo os dois lados por quinhentos, sobra $2^{\frac{t}{3}} = 64$. Como sessenta e quatro é potência exata de dois, $64 = 2^{6}$, igualamos os expoentes: $\frac{t}{3} = 6$, e portanto $t = 18$ horas.

Passo três, interpretar e conferir. Dezoito horas são seis intervalos de duplicação: quinhentas viram mil, duas mil, quatro mil, oito mil, dezesseis mil e, na sexta duplicação, trinta e duas mil. A conta fecha com a sequência, e a unidade está certa, pois o intervalo era em horas. Se a meta fosse um valor que não é múltiplo exato por potências de dois, o passo dois terminaria em logaritmo, e a resposta viria aproximada, entre duas duplicações vizinhas.

## Pontos-chave

- Fenômeno exponencial multiplica pelo mesmo fator em intervalos iguais; linear soma o mesmo valor.
- Em $N(t) = N_0 \cdot b^{t}$, $N_0$ é o valor inicial e $b$ é o fator por período.
- Aumento de $i$ por cento vira fator $1 + i$; redução vira fator $1 - i$.
- Duplicação e meia-vida a cada intervalo $T$ pedem expoente $\frac{t}{T}$.
- Juros compostos são exponenciais do tempo: $M = C \cdot (1 + i)^{t}$, com taxa e tempo na mesma unidade.
- Após $n$ meias-vidas resta $\left(\frac{1}{2}\right)^{n}$ do inicial, nunca zero em tempo finito.
- Em $b^{x - h} + k$, $h$ desloca na horizontal e $k$ desloca na vertical, mudando a assíntota para $y = k$.
- Confira o modelo substituindo o instante conhecido antes de resolver.

## Fontes

- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson et al. Fundamentos de Matemática Elementar: Logaritmos. São Paulo: Atual.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
