# 33.3 - Equações e Inequações Exponenciais: Avançado e Pegadinhas do ENEM

## 1. Intuição e Cenário Real

Uma cultura de bactérias começa com quinhentos indivíduos e dobra a cada vinte minutos. Em quanto tempo ela chega a trinta e dois mil? A conta não é dividir trinta e dois mil por quinhentos e multiplicar por vinte, porque o crescimento não soma uma quantidade fixa: ele multiplica pelo mesmo fator em intervalos iguais. A razão entre o valor final e o inicial é sessenta e quatro, que é dois elevado a seis. Logo, são seis duplicações, ou seja, cento e vinte minutos.

O mesmo raciocínio aparece no sentido contrário. Um medicamento perde metade da concentração a cada seis horas. Se a concentração inicial é de oitocentos miligramas por litro, depois de vinte e quatro horas restam cinquenta, e não zero. Cada meia-vida corta metade do que ainda existe, nunca metade do valor original. Por isso ela se aproxima de zero sem atingi-lo, e as perguntas pedem quando fica abaixo de um limiar.

Esta parte avançada junta três frentes. A primeira é resolver sistemas em que as incógnitas aparecem nos expoentes, transformando cada equação numa relação simples entre expoentes ou numa substituição bem escolhida. A segunda é aplicar crescimento e decrescimento a contextos do ENEM, com duplicação, meia-vida, juros compostos e depreciação, contando períodos em vez de contar tempo bruto. A terceira é reconhecer as pegadinhas: inverter ou não o sinal da inequação, aceitar raiz negativa para uma potência, confundir o número de períodos com o tempo total e esquecer que desigualdade estrita exclui a igualdade.

## 2. Fundamentos Básicos

A base de tudo é a função exponencial $f(x) = a^x$, com $a > 0$ e $a \neq 1$. Ela é sempre positiva, passa pelo ponto $(0, 1)$ e é estritamente monótona. Se $a > 1$, expoente maior entrega valor maior e a função é crescente. Se $0 < a < 1$, expoente maior entrega valor menor e a função é decrescente. Dessa monotonicidade nascem as duas regras de comparação: com a mesma base maior que um, comparar potências equivale a comparar expoentes no mesmo sentido; com base entre zero e um, o sentido se inverte.

Na equação, a igualdade não se inverte nunca: $a^u = a^v$ implica $u = v$, qualquer que seja a base válida. Na inequação, é preciso olhar a base antes de cortar as bases. Por exemplo, $\left(\dfrac{1}{3}\right)^x \geq 27$ se reescreve como $\left(\dfrac{1}{3}\right)^x \geq \left(\dfrac{1}{3}\right)^{-3}$, e como a base está entre zero e um, conclui-se $x \leq -3$. Esquecer a inversão entrega exatamente o conjunto complementar, que costuma estar entre as alternativas.

O segundo fundamento é a **substituição** $t = a^x$, sempre com $t > 0$. Ela transforma somas de potências em equações polinomiais. Em $4^x - 5 \cdot 2^x + 4 = 0$, note que $4^x = (2^x)^2$. Com $t = 2^x$, obtém-se $t^2 - 5t + 4 = 0$, cujas raízes são $t = 1$ e $t = 4$, ambas positivas, gerando $x = 0$ e $x = 2$. Se uma raiz de $t$ fosse negativa ou nula, ela seria descartada, porque nenhuma potência de base positiva assume valor menor ou igual a zero.

O terceiro fundamento é o modelo aplicado $Q(t) = Q_0 \cdot q^{t/T}$. Aqui $Q_0$ é o valor inicial, $q$ é o fator de cada período e $T$ é a duração do período. O expoente $t/T$ conta quantos períodos cabem no tempo decorrido. Na duplicação, $q = 2$; na meia-vida, $q = \dfrac{1}{2}$; num aumento de dez por cento por período, $q = 1{,}1$; numa redução de vinte por cento, $q = 0{,}8$.

## 3. Aprofundamento Técnico e Mecanismos

O primeiro mecanismo é o **sistema exponencial por igualdade de bases**. Quando cada equação pode ser escrita como potência de uma mesma base, o sistema exponencial vira um sistema linear nos expoentes. De $2^{x+y} = 32$ e $2^{x-y} = 2$ saem $x + y = 5$ e $x - y = 1$, logo $x = 3$ e $y = 2$.

O segundo mecanismo é o **sistema por substituição**. Se as equações envolvem somas como $3^x + 3^y = 90$ com uma relação entre $x$ e $y$, escreva uma potência em função da outra. Com $x = y + 2$, tem-se $3^x = 9 \cdot 3^y$, e a soma vira $10 \cdot 3^y = 90$, donde $3^y = 9$, $y = 2$ e $x = 4$. O ponto decisivo é converter a diferença de expoentes em fator multiplicativo: somar dois ao expoente de base três multiplica o valor por nove, e não soma nove.

O terceiro mecanismo é a **inequação com substituição**, que combina os dois cuidados anteriores. Em $4^x - 3 \cdot 2^x + 2 < 0$, com $t = 2^x > 0$, resolve-se $t^2 - 3t + 2 < 0$, ou seja, $1 < t < 2$. Voltando à variável original, $2^0 < 2^x < 2^1$ e, como a base é maior que um, $0 < x < 1$. São três etapas: resolver a quadrática, respeitar $t > 0$ e comparar expoentes observando a base.

![Gráfico de crescimento e decrescimento exponencial com duplicação e meia-vida](images/exponenciais-avancado.webp)

O quarto mecanismo é contar **períodos, não tempo**. Se uma grandeza dobra a cada três horas, em doze horas ela foi multiplicada por $2^{12/3} = 2^4 = 16$, e não por $2^{12}$. O expoente é o número de períodos completos ou fracionários. O erro simétrico aparece na meia-vida: depois de três meias-vidas restam $\left(\dfrac{1}{2}\right)^3 = \dfrac{1}{8}$ do inicial, uma redução de oitenta e sete vírgula cinco por cento, e não de cento e cinquenta por cento, como sugeriria somar três reduções de cinquenta por cento.

O quinto mecanismo é tratar **limiares com desigualdade estrita**. Perguntar quando a concentração fica abaixo de cinquenta é diferente de perguntar quando ela vale cinquenta. Se o valor cinquenta é atingido exatamente em vinte e quatro horas, a resposta para abaixo de cinquenta é depois de vinte e quatro horas, com desigualdade estrita. Quando a pergunta pede o primeiro instante inteiro, em horas ou dias completos, é preciso ainda arredondar na direção correta: para cima, se o limiar só é cruzado após o instante calculado.

As relações centrais desta aula são:

$$a^u = a^v \Longrightarrow u = v \qquad (a > 0,\ a \neq 1)$$

$$a > 1:\ a^u < a^v \iff u < v; \qquad 0 < a < 1:\ a^u < a^v \iff u > v$$

$$Q(t) = Q_0 \cdot q^{t/T}, \qquad t = a^x > 0$$

Antes de responder, confira a base, o sinal da desigualdade, a positividade da substituição e a unidade do tempo pedido.

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM cobra exponenciais em contextos de população, epidemia, juros, depreciação, radioatividade e medicamentos. A estratégia segura é declarar o valor inicial, o fator por período, a duração do período e o que a pergunta pede, nessa ordem, antes de montar a equação.

Uma pegadinha frequente é não inverter o sinal da inequação com base entre zero e um. A afirmação de que basta cortar as bases mantendo o sinal está errada nesse caso: base fracionária inverte a ordem dos expoentes. A alternativa errada costuma ser exatamente o conjunto obtido sem a inversão.

Outra pegadinha aceita raiz negativa na substituição. Ao resolver a equação quadrática em $t = a^x$, raízes menores ou iguais a zero não geram solução real para $x$, porque a exponencial é sempre positiva. Contar essas raízes infla o número de soluções, e a questão pode perguntar justamente quantas soluções existem ou qual é a soma delas.

Outra pegadinha confunde fator com taxa. Crescer vinte por cento por período é multiplicar por $1{,}2$, e não por $0{,}2$; cair vinte por cento é multiplicar por $0{,}8$, e não por $1{,}2$ com sinal trocado. Da mesma forma, dobrar a cada período é fator dois, e reduzir à metade é fator um meio, independentemente de o período durar minutos, horas ou anos.

Outra pegadinha troca o número de períodos pelo tempo total. Se a duplicação leva vinte minutos e foram necessárias seis duplicações, o tempo é cento e vinte minutos, ou duas horas, conforme a unidade pedida. Entregar seis, vinte ou cento e vinte na unidade errada são três formas do mesmo erro, e as alternativas costumam trazer todas elas.

Por fim, há a pegadinha do valor inicial deslocado. Se o enunciado dá o valor no primeiro ano e não no instante zero, o expoente conta os aumentos já ocorridos a partir daquele registro.

## 5. Exemplo Resolvido Passo a Passo

A concentração de um fármaco, inicialmente de oitocentos miligramas por litro, cai à metade a cada seis horas. Determine após quanto tempo a concentração fica abaixo de cinquenta miligramas por litro e qual é a concentração após dezoito horas.

Passo um: monte o modelo. O valor inicial é $Q_0 = 800$, o fator por período é $q = \dfrac{1}{2}$ e o período é $T = 6$ horas. Logo, $Q(t) = 800 \cdot \left(\dfrac{1}{2}\right)^{t/6}$, com $t$ em horas.

Passo dois: resolva a inequação do limiar. Queremos $800 \cdot \left(\dfrac{1}{2}\right)^{t/6} < 50$, ou seja, $\left(\dfrac{1}{2}\right)^{t/6} < \dfrac{1}{16} = \left(\dfrac{1}{2}\right)^4$. Como a base está entre zero e um, o sinal se inverte ao comparar os expoentes: $\dfrac{t}{6} > 4$, portanto $t > 24$ horas.

Passo três: interprete a desigualdade estrita. Em exatamente vinte e quatro horas, a concentração vale cinquenta, que não é abaixo de cinquenta. O limiar é cruzado logo depois das vinte e quatro horas; se a pergunta pedisse a primeira hora inteira, a resposta seria vinte e cinco horas.

Passo quatro: calcule o valor em dezoito horas. São três meias-vidas, pois $18/6 = 3$. Assim, $Q(18) = 800 \cdot \left(\dfrac{1}{2}\right)^3 = 800 \cdot \dfrac{1}{8} = 100$ miligramas por litro.

A resposta completa separa o tempo do valor: abaixo de cinquenta somente após vinte e quatro horas, e cem miligramas por litro às dezoito horas.

Síntese para revisão ativa: igualdade de bases iguala expoentes; base fracionária inverte a inequação; substituição exige $t > 0$; o expoente conta períodos; limiar estrito exclui a igualdade. Explique cada frase com um exemplo próprio.

## Pontos-chave

- Com a mesma base válida, igualdade de potências implica igualdade de expoentes, sem inversão alguma.
- Na inequação, base maior que um mantém o sinal e base entre zero e um inverte o sinal ao comparar expoentes.
- Na substituição $t = a^x$, vale sempre $t > 0$; raízes nulas ou negativas são descartadas.
- Sistemas exponenciais viram sistemas lineares nos expoentes ou se resolvem convertendo diferença de expoentes em fator multiplicativo.
- No modelo $Q(t) = Q_0 \cdot q^{t/T}$, o expoente conta períodos: duplicação usa fator dois e meia-vida usa fator um meio.
- Taxa vira fator: aumento de vinte por cento é $1{,}2$ e redução de vinte por cento é $0{,}8$.
- Limiar com abaixo de ou acima de usa desigualdade estrita e pode exigir arredondamento na direção correta.

## Fontes

- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson et al. Fundamentos de Matemática Elementar. São Paulo: Atual.
- LIMA, Elon Lages et al. A Matemática do Ensino Médio. Rio de Janeiro: Sociedade Brasileira de Matemática.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
