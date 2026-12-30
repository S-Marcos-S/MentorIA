# 33.1 - Equações e Inequações Exponenciais (Fundamentos)

## 1. Intuição e Cenário Real

Uma cultura de bactérias dobra de tamanho a cada hora. Se ela começa com mil bactérias, depois de uma hora são duas mil, depois de duas horas quatro mil, depois de três horas oito mil. Repare que a quantidade não cresce somando sempre o mesmo valor: ela cresce multiplicando sempre pelo mesmo fator. Esse é o comportamento exponencial, e ele aparece em juros compostos, decaimento radioativo, meia-vida de medicamentos e crescimento populacional.

Nesse cenário, duas perguntas surgem naturalmente. A primeira é de igualdade: em quanto tempo a cultura atinge exatamente sessenta e quatro mil bactérias? A segunda é de comparação: a partir de que momento a quantidade ultrapassa certo limite? A primeira pergunta leva a uma **equação exponencial**, em que a incógnita aparece no expoente. A segunda leva a uma **inequação exponencial**, em que comparamos duas potências com um sinal de maior, menor, maior ou igual, ou menor ou igual.

Nesta aula de fundamentos, o objetivo é dominar o método que resolve a maioria dos casos cobrados no ENEM: reduzir os dois lados a potências de **mesma base** usando as propriedades de potência e, depois, comparar os expoentes. Nas equações, expoentes de mesma base iguais significam expoentes iguais. Nas inequações, é preciso ainda decidir se o sentido da desigualdade se mantém ou se inverte, e quem decide isso é o valor da base. Quem domina esse roteiro resolve o tema sem decorar casos isolados.

## 2. Fundamentos Básicos

Uma equação é exponencial quando a incógnita aparece no expoente de pelo menos uma potência, como em $2^{x} = 32$ ou $3^{x+1} = 27$. A base da potência deve satisfazer duas condições: ser positiva e diferente de um, ou seja, $a > 0$ e $a \neq 1$. Se a base fosse um, toda potência valeria um e a incógnita desapareceria. Se a base fosse negativa ou zero, potências com expoente fracionário deixariam de estar bem definidas nos números reais. Além disso, uma potência de base positiva é sempre positiva: $a^{x} > 0$ para todo $x$ real, fato que será importante para descartar soluções impossíveis.

O método da mesma base depende das propriedades de potência, que precisam estar na ponta da língua. Para bases positivas e expoentes reais, valem as regras a seguir.

- Produto de potências de mesma base: conserva-se a base e somam-se os expoentes, $a^{m} \cdot a^{n} = a^{m+n}$.
- Quociente de potências de mesma base: conserva-se a base e subtraem-se os expoentes, $\dfrac{a^{m}}{a^{n}} = a^{m-n}$.
- Potência de potência: conserva-se a base e multiplicam-se os expoentes, $(a^{m})^{n} = a^{m \cdot n}$.
- Expoente zero: $a^{0} = 1$, para $a \neq 0$.
- Expoente negativo: inverte-se a base, $a^{-n} = \dfrac{1}{a^{n}}$, e em particular $\left(\dfrac{1}{a}\right)^{n} = a^{-n}$.
- Expoente fracionário: $a^{\frac{m}{n}} = \sqrt[n]{a^{m}}$, o que transforma raízes em potências.

Com essas regras, números aparentemente diferentes revelam a mesma base escondida: $4 = 2^{2}$, $8 = 2^{3}$, $32 = 2^{5}$, $\dfrac{1}{16} = 2^{-4}$, $\sqrt{2} = 2^{\frac{1}{2}}$, $27 = 3^{3}$, $0{,}25 = \left(\dfrac{1}{2}\right)^{2}$ e $0{,}2 = 5^{-1}$. Reconhecer essas escritas é metade da resolução.

A ideia central é a seguinte: se duas potências de mesma base são iguais, os expoentes são iguais. Em símbolos, para $a > 0$ e $a \neq 1$, vale $a^{m} = a^{n}$ se, e somente se, $m = n$. Isso acontece porque a função exponencial é injetiva: cada valor de saída corresponde a um único expoente. Assim, resolver $2^{x+1} = 32$ é escrever $32 = 2^{5}$, igualar os expoentes, $x + 1 = 5$, e concluir $x = 4$. O roteiro geral tem quatro passos: escrever os dois lados como potências da mesma base, usar as propriedades para deixar uma única potência de cada lado, igualar os expoentes e resolver a equação que sobrar, conferindo o resultado na equação original.

## 3. Aprofundamento Técnico e Mecanismos

Nas inequações, o roteiro é parecido, mas surge uma decisão extra. Depois de reduzir os dois lados à mesma base, comparamos os expoentes, e o sentido da comparação depende da base. Se $a > 1$, a função exponencial é crescente: expoente maior produz potência maior, e o sentido da desigualdade se mantém. Se $0 < a < 1$, a função é decrescente: expoente maior produz potência menor, e o sentido da desigualdade se inverte. Em símbolos, para $a > 1$, $a^{m} < a^{n}$ equivale a $m < n$; para $0 < a < 1$, $a^{m} < a^{n}$ equivale a $m > n$.

Um exemplo de cada caso fixa a regra. Na inequação $2^{x} > 8$, escrevemos $8 = 2^{3}$ e, como a base $2$ é maior que um, mantemos o sinal: $x > 3$. Já em $\left(\dfrac{1}{2}\right)^{x} > 8$, escrevemos $8 = \left(\dfrac{1}{2}\right)^{-3}$ e, como a base $\dfrac{1}{2}$ está entre zero e um, invertemos o sinal: $x < -3$. A conferência confirma: para $x = -4$, $\left(\dfrac{1}{2}\right)^{-4} = 16$, que é de fato maior que $8$. Um teste rápido com um valor simples, feito no canto da folha, protege contra a inversão esquecida.

Também é comum o número um aparecer de um dos lados. Nesse caso, escrevemos $1 = a^{0}$ e seguimos o mesmo roteiro. Por exemplo, em $\left(\dfrac{1}{3}\right)^{x-2} \leq 1$, temos $\left(\dfrac{1}{3}\right)^{x-2} \leq \left(\dfrac{1}{3}\right)^{0}$; como a base está entre zero e um, invertemos: $x - 2 \geq 0$, ou seja, $x \geq 2$.

Outra situação frequente é a soma ou a diferença de potências, como em $2^{x+1} + 2^{x} = 24$. Aqui não igualamos expoentes de imediato, porque há uma soma. O caminho é usar a propriedade do produto para colocar a potência comum em evidência: $2^{x+1} = 2 \cdot 2^{x}$, logo a equação vira $2 \cdot 2^{x} + 2^{x} = 3 \cdot 2^{x} = 24$, donde $2^{x} = 8 = 2^{3}$ e $x = 3$. O mesmo cuidado vale para bases diferentes que são potências de uma mesma base: em $4^{x+1} = 8^{x}$, escrevemos $4 = 2^{2}$ e $8 = 2^{3}$, obtemos $2^{2x+2} = 2^{3x}$, igualamos os expoentes, $2x + 2 = 3x$, e concluímos $x = 2$.

Por fim, lembre que a resposta de uma inequação é um conjunto de valores, um intervalo, e não um único número. Escrever o conjunto solução, como $\{x \in \mathbb{R} \mid x > 3\}$, e respeitar se a extremidade entra ou não, conforme o sinal seja estrito ou inclua a igualdade, faz parte da resolução completa.

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM, equações e inequações exponenciais quase nunca aparecem como contas soltas. Elas vêm dentro de contextos de crescimento e decaimento: população que dobra em intervalos fixos, quantidade de uma substância que cai pela metade a cada período de meia-vida, montante a juros compostos, número de infectados em um modelo simplificado. O primeiro passo é montar a expressão exponencial a partir do texto, identificando o valor inicial, o fator de multiplicação por período e o que a pergunta pede: o instante em que um valor é atingido, o que gera uma equação, ou a partir de quando um limite é ultrapassado, o que gera uma inequação.

A pegadinha mais frequente é esquecer de inverter o sinal da desigualdade quando a base está entre zero e um, situação típica em problemas de decaimento, em que a base costuma ser uma fração como $\dfrac{1}{2}$ ou um decimal como $0{,}8$. A segunda pegadinha é igualar expoentes antes de igualar as bases: de $4^{x} = 8^{2}$ não se conclui $x = 2$; é preciso antes escrever os dois lados na base dois, obtendo $2^{2x} = 2^{6}$ e $x = 3$. A terceira é confundir as propriedades: no produto de potências de mesma base somam-se os expoentes, enquanto na potência de potência multiplicam-se os expoentes. Trocar essas duas regras gera alternativas erradas que a prova coloca de propósito.

Há ainda pegadinhas de interpretação. Às vezes a variável representa tempo em horas, dias ou anos inteiros, e a resposta precisa respeitar esse domínio: se a inequação fornece $t > 4{,}2$ e o tempo é contado em dias inteiros, a resposta é a partir do quinto dia. Em outros casos, pede-se o menor inteiro que satisfaz a condição, e arredondar para o inteiro errado, para baixo em vez de para cima, custa a questão. Também é comum a alternativa trazer o valor da potência quando a pergunta pede o expoente, isto é, o tempo, ou o contrário.

Uma estratégia segura segue quatro passos. Primeiro, monte a expressão e identifique a base, anotando se ela é maior que um ou está entre zero e um. Segundo, escreva os dois lados como potências da mesma base, fatorando os números e usando expoentes negativos e fracionários quando necessário. Terceiro, compare os expoentes, mantendo ou invertendo o sinal conforme a base, no caso das inequações. Quarto, responda exatamente o que foi perguntado, com a unidade do contexto, e confira com um valor de teste ou substituindo na expressão original.

## 5. Exemplo Resolvido Passo a Passo

Uma substância radioativa tem massa inicial de $160$ gramas e sua massa cai pela metade a cada $5$ anos. A massa após $t$ anos é dada por $M(t) = 160 \cdot \left(\dfrac{1}{2}\right)^{\frac{t}{5}}$. Depois de quantos anos a massa será menor que $10$ gramas?

Passo um: montar a inequação. Queremos $M(t) < 10$, ou seja, $160 \cdot \left(\dfrac{1}{2}\right)^{\frac{t}{5}} < 10$. Dividindo os dois lados por $160$, obtemos $\left(\dfrac{1}{2}\right)^{\frac{t}{5}} < \dfrac{10}{160} = \dfrac{1}{16}$.

Passo dois: reduzir à mesma base. Como $\dfrac{1}{16} = \left(\dfrac{1}{2}\right)^{4}$, a inequação fica $\left(\dfrac{1}{2}\right)^{\frac{t}{5}} < \left(\dfrac{1}{2}\right)^{4}$, com os dois lados na base $\dfrac{1}{2}$.

Passo três: comparar os expoentes decidindo o sinal. A base $\dfrac{1}{2}$ está entre zero e um, logo a função é decrescente e o sentido da desigualdade se inverte ao passar para os expoentes: $\dfrac{t}{5} > 4$, donde $t > 20$.

Passo quatro: interpretar e validar. A massa fica menor que $10$ gramas após mais de $20$ anos. A conferência confirma a fronteira: em $t = 20$ anos, são quatro meias-vidas, e a massa é $160$ dividido por $2^{4}$, isto é, $160$ dividido por $16$, igual a $10$ gramas exatamente; como a pergunta pede massa menor que $10$, o instante $20$ não entra, e a resposta é $t > 20$ anos. Se a pergunta pedisse o primeiro ano inteiro em que isso acontece, a resposta seria o ano $21$.

## Pontos-chave

- Equação exponencial tem a incógnita no expoente; a base satisfaz $a > 0$ e $a \neq 1$, e toda potência de base positiva é positiva.
- O método central é reduzir os dois lados à mesma base com as propriedades de potência: produto soma expoentes, quociente subtrai, potência de potência multiplica, expoente negativo inverte a base.
- Mesma base e potências iguais implicam expoentes iguais: $a^{m} = a^{n}$ equivale a $m = n$.
- Nas inequações, base maior que um mantém o sentido da desigualdade; base entre zero e um inverte o sentido.
- Somas de potências pedem colocar a potência comum em evidência antes de igualar expoentes, e a resposta de uma inequação é um intervalo, conferido com um valor de teste.

## Fontes

- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson; MURAKAMI, Carlos. Fundamentos de Matemática Elementar: Conjuntos e Funções. São Paulo: Atual.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
