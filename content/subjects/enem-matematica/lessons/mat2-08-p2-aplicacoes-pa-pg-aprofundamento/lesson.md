# 8.2 - Aplicações de PA e PG (Aprofundamento)

## 1. Intuição e Cenário Real

Dois amigos aplicam 2.000 reais cada um, à mesma taxa de 10 por cento ao mês, mas em regimes diferentes. No regime simples, o saldo é 2.000, 2.200, 2.400, 2.600 reais: sobe sempre 200 reais por mês. No regime composto, o saldo é 2.000, 2.200, 2.420, 2.662 reais: sobe 200, depois 220, depois 242 reais. No primeiro mês os dois empatam; do segundo em diante, o composto fica na frente e a vantagem só aumenta. Em dez meses, o simples chega a 4.000 reais, enquanto o composto passa de 5.187 reais.

Essa é a aplicação mais importante das progressões: **juros simples são uma progressão aritmética** e **juros compostos são uma progressão geométrica**. Quem enxerga isso não decora duas fórmulas isoladas: reconhece uma reta e uma curva exponencial, sabe qual cresce mais rápido e entende por que uma dívida de cartão explode enquanto um salário com reajuste fixo em reais anda em passos iguais. O aprofundamento desta aula é comparar os regimes, converter taxas entre períodos, somar depósitos repetidos e calcular quanto tempo o dinheiro leva para dobrar.

## 2. Fundamentos Básicos

As grandezas são sempre as mesmas: o **capital** $C$, valor inicial; a **taxa** $i$ por período, escrita em forma decimal, de modo que 10 por cento vira $i = 0{,}10$; o **tempo** $t$, contado em períodos da mesma unidade da taxa; os **juros** $J$, o ganho ou custo acumulado; e o **montante** $M = C + J$, o valor final. Taxa mensal pede tempo em meses, taxa anual pede tempo em anos: misturar unidades é o erro que mais derruba candidato.

Nos **juros simples**, os juros de cada período incidem sempre sobre o capital inicial, então cada período acrescenta a mesma quantia $C \cdot i$. Os montantes formam uma PA de razão $r = C \cdot i$, e as fórmulas são:

$$J = C \cdot i \cdot t \qquad M = C \cdot (1 + i \cdot t)$$

Nos **juros compostos**, os juros de cada período incidem sobre o montante acumulado, os famosos juros sobre juros. Cada período multiplica o saldo pelo fator $1 + i$, então os montantes formam uma PG de razão $q = 1 + i$, e a fórmula é:

$$M = C \cdot (1 + i)^t \qquad J = M - C$$

Repare no índice: no instante inicial, $t = 0$ e o montante é o próprio capital. Se chamarmos o capital de primeiro termo da progressão, o montante após $t$ períodos é o termo de posição $t + 1$, e não o de posição $t$. É a mesma pegadinha de contagem da PA e da PG: o capital ainda não rendeu nada, então ele não recebe nenhum acréscimo. Quem usa o termo geral com expoente $t - 1$ sobre o capital perde um período inteiro de rendimento.

## 3. Aprofundamento Técnico e Mecanismos

Comparando os regimes com o mesmo capital e a mesma taxa, há três momentos. Em $t = 0$ e em $t = 1$, os montantes coincidem: nenhum rendimento ou um único período de juros sobre o capital. Para $t$ maior que 1, o composto vence sempre, porque os juros passam a render juros, e a diferença cresce sem parar. No exemplo inicial, a diferença é de apenas 20 reais no segundo mês, 62 reais no terceiro e mais de 1.187 reais no décimo. Em prazos longos, não há comparação: a curva exponencial deixa a reta para trás, e é por isso que investimentos e dívidas reais usam o regime composto.

A conversão de taxas muda conforme o regime. Nos juros simples, as taxas são **proporcionais**: 1 por cento ao mês equivale a 12 por cento ao ano, basta multiplicar. Nos juros compostos, as taxas são **equivalentes** e a conversão é uma potência: $(1 + i_{anual}) = (1 + i_{mensal})^{12}$. Assim, 1 por cento ao mês equivale a $(1{,}01)^{12} - 1 \approx 12{,}68$ por cento ao ano, e não a 12 por cento. Somar percentuais em vez de multiplicar fatores é o erro clássico: dois aumentos sucessivos de 10 por cento dão fator $1{,}1 \cdot 1{,}1 = 1{,}21$, ou seja, 21 por cento no total.

Quando há depósitos iguais repetidos, entra a soma da PG. Depositando 500 reais ao fim de cada mês, a 1 por cento ao mês, durante 12 meses, cada depósito rende por um tempo diferente, e o montante final é a soma de uma PG: $500 \cdot \frac{(1{,}01)^{12} - 1}{0{,}01} \approx 6.341$ reais, embora o total depositado seja só 6.000 reais. Se os depósitos forem no início de cada mês, cada um rende um período a mais e o resultado é multiplicado por $1{,}01$. O mesmo raciocínio vale, ao contrário, para parcelas de financiamento e para o sistema de amortização em que as prestações caem em PA.

A PG também descreve perdas percentuais constantes, com razão menor que 1. Um carro de 80.000 reais que desvaloriza 10 por cento ao ano vale $80.000 \cdot (0{,}9)^3 = 58.320$ reais após três anos: a cada ano ele conserva 90 por cento do valor anterior, e a perda em reais diminui com o tempo. Populações, decaimento radioativo e a eliminação de um remédio do organismo seguem o mesmo modelo multiplicativo.

Por fim, inverter a fórmula composta pede logaritmo. Para saber em quanto tempo o capital dobra a 10 por cento ao mês, resolve-se $(1{,}1)^t = 2$, ou seja, $t = \frac{\log 2}{\log 1{,}1} \approx 7{,}3$ meses: no oitavo mês o saldo já passou do dobro. A regra prática dos 72 resume isso: divida 72 pela taxa percentual e obtenha o tempo aproximado para dobrar, aqui $72 \div 10 = 7{,}2$ meses. Nos juros simples, dobrar a 10 por cento ao mês levaria 10 meses, porque cada mês rende só um décimo do capital inicial.

![Gráfico comparando o montante em juros simples, uma reta de acréscimos iguais, com o montante em juros compostos, uma curva que se afasta da reta a partir do segundo mês](images/juros-simples-pa-juros-compostos-pg.webp)

Na imagem, os dois regimes partem do mesmo capital e empatam no primeiro mês; depois, a reta da PA segue em passos iguais enquanto a curva da PG acelera, pois cada acréscimo é calculado sobre um saldo maior.

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM apresenta situações de compra parcelada, aplicação, empréstimo e desconto, e cobra a leitura do regime: acréscimo fixo em reais indica PA, acréscimo percentual fixo indica PG. As pegadinhas se repetem. A primeira é a unidade: taxa ao ano com tempo em meses exige conversão antes de qualquer conta. A segunda é usar a taxa em porcentagem sem passar para decimal, escrevendo $i = 10$ em vez de $i = 0{,}10$. A terceira é confundir juros com montante: a fórmula composta entrega o montante, e os juros são a diferença para o capital. A quarta é o índice inicial: capital é $t = 0$, de modo que três meses de rendimento significam expoente 3, e não 2.

Outras armadilhas são somar taxas equivalentes como se fossem proporcionais, somar percentuais sucessivos em vez de multiplicar os fatores $1 + i$, e supor que o regime simples rende mais por ter taxa nominal maior sem comparar o prazo: uma taxa simples maior pode vencer no começo e perder depois que a curva composta cruza a reta. Quando o expoente é grande, o enunciado costuma fornecer o valor da potência ou de um logaritmo; procure esse dado antes de tentar multiplicar na mão. E atenção ao sinal do modelo: desconto e desvalorização usam fator menor que 1, como $0{,}9$ para perder 10 por cento, nunca subtrair 10 por cento do valor inicial repetidas vezes.

## 5. Exemplo Resolvido Passo a Passo

Uma aplicação de 5.000 reais rende 2 por cento ao mês. Compare os regimes simples e composto após 6 meses, ache a taxa anual equivalente à taxa mensal no regime composto e estime em quantos meses o capital dobra no regime composto, usando $\log 2 \approx 0{,}301$ e $\log 1{,}02 \approx 0{,}0086$.

Passo um, regime simples. Os juros de cada mês são $5.000 \cdot 0{,}02 = 100$ reais, sempre iguais, pois incidem só sobre o capital. Em 6 meses, $J = 5.000 \cdot 0{,}02 \cdot 6 = 600$ reais e $M = 5.600$ reais. Os saldos mensais formam uma PA de razão 100 reais.

Passo dois, regime composto. O montante é $M = 5.000 \cdot (1{,}02)^6 \approx 5.000 \cdot 1{,}1262 \approx 5.631$ reais, com juros de aproximadamente 631 reais. Os saldos formam uma PG de razão $1{,}02$: o primeiro mês rende os mesmos 100 reais do regime simples, mas os seguintes rendem sobre saldos crescentes, e é daí que vêm os 31 reais de vantagem em apenas meio ano.

Passo três, taxa anual equivalente. No regime composto, $(1 + i_{anual}) = (1{,}02)^{12} \approx 1{,}2682$, logo a taxa anual é de aproximadamente 26,82 por cento, e não os 24 por cento que a multiplicação simples sugeriria. A diferença é o efeito dos juros sobre juros ao longo dos doze meses.

Passo quatro, tempo para dobrar. Resolve-se $(1{,}02)^t = 2$ com logaritmos: $t = \frac{\log 2}{\log 1{,}02} \approx \frac{0{,}301}{0{,}0086} \approx 35$ meses, quase três anos, o que a regra dos 72 confirma: $72 \div 2 = 36$ meses, uma boa estimativa. No regime simples, dobrar levaria 50 meses, pois cada mês rende 2 por cento apenas do capital inicial. A comparação fecha a ideia central: mesmo capital, mesma taxa, e a PG vence a PA em qualquer prazo maior que um período.

## Pontos-chave

- Juros simples formam PA: acréscimo fixo $C \cdot i$ por período, com $J = C \cdot i \cdot t$ e $M = C \cdot (1 + i \cdot t)$.
- Juros compostos formam PG de razão $q = 1 + i$: $M = C \cdot (1 + i)^t$ e $J = M - C$.
- Capital corresponde a $t = 0$; após $t$ períodos o expoente é $t$, e o montante é o termo de posição $t + 1$ se o capital for o primeiro termo.
- Taxa e tempo precisam estar na mesma unidade, e a taxa entra na fórmula em forma decimal.
- Com mesmo capital e mesma taxa, os regimes empatam em $t = 0$ e $t = 1$; depois disso o composto vence e a diferença cresce.
- Taxas simples são proporcionais; taxas compostas são equivalentes por potência, como $(1{,}01)^{12} - 1 \approx 12{,}68$ por cento ao ano.
- Percentuais sucessivos se multiplicam pelos fatores $1 + i$: dois aumentos de 10 por cento totalizam 21 por cento.
- Depósitos iguais repetidos somam uma PG; depósito no início do período rende um período a mais que depósito no fim.
- Perda percentual constante é PG de razão menor que 1, como desvalorizar 10 por cento ao ano com fator $0{,}9$.
- Tempo para dobrar no regime composto sai por logaritmo, $t = \frac{\log 2}{\log (1 + i)}$, e a regra dos 72 dá a estimativa rápida.

## Fontes

- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson et al. Fundamentos de Matemática Elementar: Sequências, Matrizes, Determinantes e Sistemas. São Paulo: Atual.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
