# 33.2 - Equações e Inequações Exponenciais — Aprofundamento

## 1. Intuição e Cenário Real

Uma cultura de bactérias dobra a cada hora. Se ela começa com mil indivíduos, depois de uma hora são dois mil, depois de duas são quatro mil, depois de três são oito mil. Perguntar **quando** a cultura atinge trinta e dois mil indivíduos é resolver uma equação exponencial: a incógnita não é a quantidade, é o tempo, e o tempo mora no expoente. Perguntar **a partir de quando** ela passa de trinta e dois mil já é uma inequação exponencial, cuja resposta não é um instante único, mas um intervalo de tempo.

O cenário oposto também aparece o tempo todo. Um medicamento perde metade da concentração no sangue a cada seis horas; um material radioativo decai pela metade a cada meia-vida; um equipamento perde valor ano após ano. Nesses casos a base da potência fica entre zero e um, a quantidade diminui conforme o expoente cresce, e é exatamente aí que mora a pegadinha mais cobrada do tema: ao comparar os expoentes, o sentido da desigualdade se inverte.

Nesta parte de aprofundamento, você vai dominar as duas ferramentas que resolvem praticamente toda questão desse tipo. A primeira é a **substituição** $y = a^x$, que transforma equações aparentemente assustadoras, com termos como $4^x$, $2^x$ e constantes misturados, em equações quadráticas comuns. A segunda é a **comparação de expoentes** nas inequações, separando com clareza o caso da base maior que um, em que o sinal se mantém, do caso da base entre zero e um, em que o sinal inverte. Quem separa esses dois casos antes de calcular dificilmente erra; quem mistura os dois entrega a resposta espelhada, que quase sempre está entre as alternativas.

## 2. Fundamentos Básicos

Uma equação exponencial é aquela em que a incógnita aparece no expoente, como em $2^x = 32$. A base precisa ser positiva e diferente de um, pois base um geraria sempre o mesmo valor e base negativa não define potência para todo expoente real. A função exponencial $f(x) = a^x$ tem duas propriedades que sustentam tudo o que vem depois. Primeiro, ela é **sempre positiva**: $a^x > 0$ para qualquer $x$ real, de modo que nenhuma equação do tipo $2^x = -8$ tem solução. Segundo, ela é **estritamente monótona**: se $a > 1$, a função é crescente, e expoente maior produz potência maior; se $0 < a < 1$, a função é decrescente, e expoente maior produz potência menor.

Da monotonicidade nasce a regra de ouro da igualdade: potências de mesma base só são iguais quando os expoentes são iguais. Se $a^u = a^v$, com $a > 0$ e $a \neq 1$, então $u = v$. É por isso que o primeiro movimento em quase toda questão é reescrever os dois lados como potências de uma mesma base, usando fatoração e propriedades de potência: $32 = 2^5$, $9 = 3^2$, $\frac{1}{8} = 2^{-3}$, $\sqrt{2} = 2^{\frac{1}{2}}$ e $4^x = (2^2)^x = 2^{2x} = (2^x)^2$.

Guarde também as propriedades que fazem a ponte entre os termos: $a^{u+v} = a^u \cdot a^v$, $a^{u-v} = \frac{a^u}{a^v}$, $(a^u)^v = a^{uv}$ e $a^{-u} = \frac{1}{a^u}$. Com elas, expressões como $2^{x+1}$ viram $2 \cdot 2^x$, e $3^{x-2}$ vira $\frac{3^x}{9}$. Essa tradução é o que permite enxergar, por trás de uma equação cheia de potências diferentes, uma equação algébrica simples disfarçada.

## 3. Aprofundamento Técnico e Mecanismos

O mecanismo central desta aula é a substituição $y = a^x$. Ela aparece quando a equação mistura potências que são múltiplas umas das outras no expoente, como $4^x - 5 \cdot 2^x + 4 = 0$. Repare que $4^x = (2^x)^2$: chamando $y = 2^x$, a equação vira $y^2 - 5y + 4 = 0$, uma quadrática comum, com raízes $y = 1$ e $y = 4$. Depois é preciso **voltar** à variável original: $2^x = 1$ dá $x = 0$, e $2^x = 4$ dá $x = 2$. O passo da volta é obrigatório e é onde mora um cuidado decisivo: como $y = a^x > 0$, qualquer raiz negativa ou nula da quadrática deve ser descartada, pois nenhuma potência de base positiva resulta em número negativo ou zero. Se a quadrática entregar $y = -3$ e $y = 2$, só o segundo valor gera solução.

O mesmo mecanismo resolve somas deslocadas. Em $2^{x+1} + 2^x = 24$, escrevemos $2^{x+1} = 2 \cdot 2^x$ e, com $y = 2^x$, obtemos $2y + y = 24$, ou seja, $y = 8$ e $x = 3$. Em equações com frações, como $3^x + \frac{9}{3^x} = 10$, a substituição $y = 3^x$ produz $y + \frac{9}{y} = 10$, que multiplicada por $y$ vira $y^2 - 10y + 9 = 0$, com raízes $y = 1$ e $y = 9$, gerando $x = 0$ e $x = 2$. O padrão é sempre o mesmo: reconhecer a potência que se repete, dar um nome a ela, resolver a equação algébrica e voltar descartando o que não for positivo.

Nas inequações, o mecanismo é comparar expoentes depois de igualar as bases, e aqui a base manda no sinal. Se $a > 1$, a função é crescente e o sentido da desigualdade se mantém: $a^u > a^v$ equivale a $u > v$. Assim, $2^x > 32$ vira $2^x > 2^5$ e, portanto, $x > 5$. Se $0 < a < 1$, a função é decrescente e o sentido se inverte: $a^u > a^v$ equivale a $u < v$. Assim, $\left(\frac{1}{2}\right)^x > \frac{1}{32}$ vira $\left(\frac{1}{2}\right)^x > \left(\frac{1}{2}\right)^5$ e, invertendo, $x < 5$. A intuição confirma: cada vez que o expoente aumenta, metade de metade fica menor, então para a potência continuar maior que um trinta e dois avos, o expoente precisa ser menor que cinco.

![Gráfico das curvas crescente e decrescente com a regra de inversão do sinal](images/equacoes-inequacoes-exponenciais.webp)

Um atalho seguro para a base fracionária é reescrevê-la com base maior que um usando expoente negativo: $\left(\frac{1}{2}\right)^x = 2^{-x}$. A inequação $\left(\frac{1}{2}\right)^x > \frac{1}{32}$ vira $2^{-x} > 2^{-5}$ e, como a base dois mantém o sinal, $-x > -5$, ou seja, $x < 5$. Os dois caminhos chegam ao mesmo lugar; escolha o que deixar você mais seguro, mas nunca aplique os dois ao mesmo tempo, invertendo o sinal duas vezes.

Quando o expoente é uma expressão quadrática, a comparação de expoentes entrega uma inequação do segundo grau. Em $2^{x^2 - 3x} \leq 16$, escrevemos $16 = 2^4$ e, mantendo o sinal, $x^2 - 3x \leq 4$, isto é, $x^2 - 3x - 4 \leq 0$, cujas raízes são $-1$ e $4$; como a parábola abre para cima, o sinal é negativo entre as raízes, e a solução é $-1 \leq x \leq 4$. Com base entre zero e um, o mesmo raciocínio vale, apenas invertendo a desigualdade dos expoentes antes de estudar o sinal da quadrática.

A substituição também serve nas inequações. Em $4^x - 3 \cdot 2^x + 2 < 0$, com $y = 2^x > 0$, obtemos $y^2 - 3y + 2 < 0$, ou seja, $1 < y < 2$. Voltando, $1 < 2^x < 2$ significa $2^0 < 2^x < 2^1$ e, mantendo o sinal, $0 < x < 1$. Repare na ordem: primeiro resolve-se a inequação em $y$, respeitando $y > 0$, e só depois traduz-se o intervalo de volta para $x$.

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM costuma vestir a exponencial com contexto: crescimento populacional, decaimento radioativo, juros compostos, resfriamento, propagação de uma notícia. A leitura deve caçar o valor inicial, o fator de multiplicação por período e a pergunta exata: ela pede o instante em que algo é atingido, o que gera uma equação, ou o intervalo em que algo fica acima ou abaixo de um limite, o que gera uma inequação. Traduzir o contexto para a forma $N(t) = N_0 \cdot a^t$ antes de calcular evita a maioria dos erros.

A primeira pegadinha é esquecer de inverter o sinal quando a base está entre zero e um, entregando o intervalo espelhado. A segunda é aceitar raiz negativa para $y = a^x$, inventando uma solução que não existe. A terceira é parar na substituição e responder o valor de $y$ em vez do valor de $x$. A quarta é confundir $(2^x)^2$, que vale $2^{2x}$, com $2^{x^2}$, que são coisas bem diferentes. A quinta é errar a tradução de frações e raízes: $\frac{1}{9} = 3^{-2}$ e $\sqrt{3} = 3^{\frac{1}{2}}$, e um sinal trocado aqui inverte a resposta inteira. Por fim, em contextos de tempo, confira se a resposta faz sentido: tempo negativo ou fração de período quando a contagem é inteira costumam indicar erro de montagem, e testar um valor dentro e um fora do intervalo encontrado é a conferência mais rápida que existe.

## 5. Exemplo Resolvido Passo a Passo

Uma substância se decompõe de modo que sua massa, em gramas, após $t$ horas é dada por $M(t) = 80 \cdot \left(\frac{1}{2}\right)^t$. Depois de quanto tempo a massa fica menor que cinco gramas?

Passo um, montar a inequação. Queremos $80 \cdot \left(\frac{1}{2}\right)^t < 5$. Dividindo os dois lados por oitenta, obtemos $\left(\frac{1}{2}\right)^t < \frac{5}{80} = \frac{1}{16}$.

Passo dois, igualar as bases. Como $\frac{1}{16} = \left(\frac{1}{2}\right)^4$, a inequação vira $\left(\frac{1}{2}\right)^t < \left(\frac{1}{2}\right)^4$.

Passo três, comparar os expoentes olhando a base. A base um meio está entre zero e um, a função é decrescente e o sinal se inverte: $t > 4$. Portanto, a massa fica menor que cinco gramas depois de quatro horas.

Passo quatro, conferir com valores de teste. Em $t = 4$, a massa é exatamente $80 \cdot \frac{1}{16} = 5$ gramas, o ponto de fronteira. Em $t = 5$, a massa cai para dois gramas e meio, menor que cinco, como manda a solução. Em $t = 3$, a massa ainda é de dez gramas, maior que cinco, fora do intervalo. Se tivéssemos esquecido de inverter o sinal, responderíamos $t < 4$, exatamente o contrário do comportamento real da decomposição. É essa conferência de dez segundos que separa a resposta certa da alternativa-armadilha.

## Pontos-chave

- Potências de mesma base só são iguais quando os expoentes são iguais.
- A substituição $y = a^x$ transforma a equação exponencial em equação algébrica; volte para $x$ no final.
- Como $a^x > 0$, descarte raízes negativas ou nulas de $y$.
- Base maior que um: ao comparar expoentes, o sinal da desigualdade se mantém.
- Base entre zero e um: ao comparar expoentes, o sinal da desigualdade se inverte.
- Confira a resposta testando um valor dentro e um fora do intervalo encontrado.

## Fontes

- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson et al. Fundamentos de Matemática Elementar: Logaritmos. São Paulo: Atual.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
