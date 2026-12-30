# 8.1 - Triângulo Retângulo (Fundamentos)

## 1. Intuição e Cenário Real

Uma escada encostada numa parede, a diagonal de um terreno retangular, a distância em linha reta entre dois pontos de uma cidade: por trás dessas situações existe quase sempre um **triângulo retângulo**, isto é, um triângulo com um ângulo interno de $90^\circ$. Ele é a figura mais importante da geometria escolar porque transforma distâncias inclinadas, difíceis de medir diretamente, em contas com distâncias horizontais e verticais, fáceis de medir com trena e nível.

Dois resultados governam tudo o que faremos nesta parte. O primeiro é o **teorema de Pitágoras**, que relaciona os três lados entre si. O segundo é o trio de razões trigonométricas, **seno**, **cosseno** e **tangente**, que relacionam lados com ângulos. Com Pitágoras, dois lados determinam o terceiro; com as razões, um lado e um ângulo agudo determinam os demais lados. Juntos, eles resolvem por completo qualquer triângulo retângulo a partir de pouquíssima informação.

![Triângulo retângulo com hipotenusa a, catetos b e c e marca do ângulo reto](images/triangulo-retangulo.svg)

Nesta parte, fixamos os nomes dos elementos, enunciamos Pitágoras com sua recíproca, reconhecemos os ternos pitagóricos mais frequentes e definimos seno, cosseno e tangente, incluindo os valores exatos dos ângulos notáveis de $30^\circ$, $45^\circ$ e $60^\circ$, que o ENEM cobra sem calculadora.

## 2. Fundamentos Básicos

Num triângulo retângulo, o lado oposto ao ângulo reto chama-se **hipotenusa** e é sempre o maior lado. Os outros dois, que formam o ângulo reto, são os **catetos**. Adotaremos a convenção clássica: hipotenusa $a$, catetos $b$ e $c$, ângulos agudos $\hat{B}$ oposto ao cateto $b$ e $\hat{C}$ oposto ao cateto $c$. Como a soma dos ângulos internos é $180^\circ$ e um deles já vale $90^\circ$, os dois ângulos agudos são complementares: $\hat{B} + \hat{C} = 90^\circ$.

O **teorema de Pitágoras** afirma que o quadrado da hipotenusa é a soma dos quadrados dos catetos:

$$a^2 = b^2 + c^2.$$

Geometricamente, a área do quadrado construído sobre a hipotenusa iguala a soma das áreas dos quadrados construídos sobre os catetos. Da fórmula isolamos qualquer lado: $a = \sqrt{b^2 + c^2}$ e, para um cateto, $b = \sqrt{a^2 - c^2}$. Repare na troca de sinal: hipotenusa pede soma; cateto pede diferença, porque o quadrado do cateto é o que falta para completar o quadrado da hipotenusa. Confundir soma com diferença é o erro mais comum de quem começa.

Vale também a **recíproca**: se os lados de um triângulo satisfazem $a^2 = b^2 + c^2$, com $a$ o maior lado, então o triângulo é retângulo, com ângulo reto oposto a $a$. É assim que pedreiros conferem esquadros com a corda de nós $3$, $4$, $5$. Comparando $a^2$ com $b^2 + c^2$ classificamos qualquer triângulo: igualdade indica ângulo reto; $a^2$ menor indica triângulo acutângulo; $a^2$ maior indica obtusângulo, sempre olhando o maior lado.

Três inteiros positivos que satisfazem Pitágoras formam um **terno pitagórico**. Os que mais aparecem em prova são $3$, $4$, $5$; $5$, $12$, $13$; $6$, $8$, $10$; $8$, $15$, $17$; $9$, $12$, $15$; $7$, $24$, $25$; e $20$, $21$, $29$. Qualquer múltiplo de um terno também é terno: $9$, $12$, $15$ é o $3$, $4$, $5$ multiplicado por três. Reconhecer o terno disfarçado por um fator comum economiza a conta inteira, porque dispensa elevar ao quadrado e extrair raiz.

## 3. Aprofundamento Técnico e Mecanismos

Fixado um ângulo agudo $\theta$, cada cateto ganha um papel: o **cateto oposto** fica de frente para o ângulo, e o **cateto adjacente** encosta nele, sem ser a hipotenusa. As três razões são definidas por:

$$\operatorname{sen}\theta = \frac{\text{cateto oposto}}{\text{hipotenusa}}, \qquad \cos\theta = \frac{\text{cateto adjacente}}{\text{hipotenusa}}, \qquad \operatorname{tg}\theta = \frac{\text{cateto oposto}}{\text{cateto adjacente}}.$$

O ponto decisivo é que essas razões dependem só do ângulo, e não do tamanho do triângulo: triângulos retângulos com o mesmo ângulo agudo são semelhantes, logo têm lados proporcionais e razões iguais. É por isso que uma tabela de senos serve para a escada da sala e para a torre de televisão. Note ainda que oposto e adjacente trocam de papel quando mudamos de ângulo: o cateto oposto a $\hat{B}$ é o adjacente a $\hat{C}$, donde $\operatorname{sen}\hat{B} = \cos\hat{C}$ e $\cos\hat{B} = \operatorname{sen}\hat{C}$, a complementaridade que reaparecerá em toda a trigonometria.

Os **ângulos notáveis** têm valores exatos que devem estar memorizados. Para $45^\circ$, o triângulo é isósceles, com catetos iguais e hipotenusa $\sqrt{2}$ vezes o cateto, logo $\operatorname{sen}45^\circ = \cos45^\circ = \dfrac{\sqrt{2}}{2}$ e $\operatorname{tg}45^\circ = 1$. Para $30^\circ$ e $60^\circ$, cortamos um triângulo equilátero de lado $2$ ao meio: a hipotenusa vale $2$, o cateto menor vale $1$ e o maior vale $\sqrt{3}$, por Pitágoras. Resulta $\operatorname{sen}30^\circ = \dfrac{1}{2}$, $\cos30^\circ = \dfrac{\sqrt{3}}{2}$, $\operatorname{tg}30^\circ = \dfrac{\sqrt{3}}{3}$, e os valores de $60^\circ$ são os complementares: $\operatorname{sen}60^\circ = \dfrac{\sqrt{3}}{2}$, $\cos60^\circ = \dfrac{1}{2}$, $\operatorname{tg}60^\circ = \sqrt{3}$.

Como os catetos são menores que a hipotenusa, seno e cosseno de ângulo agudo ficam sempre entre $0$ e $1$; já a tangente pode passar de $1$ quando o cateto oposto supera o adjacente, isto é, quando o ângulo passa de $45^\circ$. Um seno maior que $1$ numa conta é, portanto, sinal certo de erro, assim como uma hipotenusa menor que um cateto. Esses testes de sanidade, aplicados antes de marcar a alternativa, eliminam boa parte dos deslizes.

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM, o triângulo retângulo quase nunca vem desenhado e nomeado: ele se esconde numa escada, numa rampa, na diagonal de uma tela, no cabo de sustentação de um poste ou na trajetória de um avião. A primeira habilidade cobrada é enxergar o triângulo e decidir qual lado é a hipotenusa, pois é ela que fica oposta ao ângulo reto formado, em geral, por uma parede vertical e um chão horizontal.

A pegadinha clássica é somar os quadrados quando se procura um cateto: se a escada de $5$ metros tem a base a $3$ metros da parede, a altura alcançada é $\sqrt{25 - 9} = 4$ metros, e não $\sqrt{34}$. Outra é trocar oposto com adjacente ao montar seno e cosseno, erro que some quando marcamos o ângulo de referência na figura antes de escrever qualquer fração. Há ainda a confusão de unidades, com lados em centímetros e metros na mesma conta, e o esquecimento de que a diagonal de um retângulo é a hipotenusa dos dois triângulos que ela forma.

Também é frequente a questão fornecer o valor aproximado de seno ou cosseno de um ângulo não notável, como $\operatorname{sen}20^\circ \approx 0{,}34$, esperando apenas a montagem correta da proporção. Nesses casos, quem decorou a tabela e não sabe montar a razão fica travado, enquanto quem domina a definição resolve em duas linhas. Por fim, desconfie de alternativas que sejam a soma simples dos catetos ou a média deles: são distratores construídos para quem não aplica Pitágoras.

## 5. Exemplo Resolvido Passo a Passo

Uma escada de $10$ metros está apoiada numa parede vertical, com a base a $6$ metros do pé da parede. A que altura a escada toca a parede? Qual é o seno do ângulo que a escada forma com o chão?

Passo um: desenhe o triângulo. O chão e a parede formam o ângulo reto; a escada, inclinada, é a hipotenusa, $a = 10$. O cateto do chão vale $6$ e o cateto da parede, que chamaremos de $h$, é o desconhecido. Reconhecemos o terno $6$, $8$, $10$, múltiplo do $3$, $4$, $5$ por dois, logo $h = 8$ metros. Conferindo por Pitágoras: $h^2 = 10^2 - 6^2 = 100 - 36 = 64$, portanto $h = 8$.

Passo dois: o ângulo com o chão tem cateto oposto igual à altura, $8$, e hipotenusa $10$. Assim, $\operatorname{sen}\theta = \dfrac{8}{10} = 0{,}8$. De quebra, $\cos\theta = \dfrac{6}{10} = 0{,}6$ e $\operatorname{tg}\theta = \dfrac{8}{6} \approx 1{,}33$. Repare que o seno do ângulo com o chão é o cosseno do ângulo com a parede, pela complementaridade, e que nenhum valor passou de $1$, como deve ser.

## Pontos-chave

- Hipotenusa é o lado oposto ao ângulo reto e o maior lado; os catetos formam o ângulo reto e os ângulos agudos somam $90^\circ$.
- Teorema de Pitágoras: $a^2 = b^2 + c^2$; para achar um cateto, subtraia os quadrados, nunca some.
- Recíproca: se $a^2 = b^2 + c^2$ para o maior lado $a$, o triângulo é retângulo; a comparação classifica acutângulo e obtusângulo.
- Seno é oposto sobre hipotenusa, cosseno é adjacente sobre hipotenusa e tangente é oposto sobre adjacente, sempre em relação ao ângulo marcado.
- Ângulos notáveis: $\operatorname{sen}30^\circ = \cos60^\circ = \dfrac{1}{2}$, $\operatorname{sen}60^\circ = \cos30^\circ = \dfrac{\sqrt{3}}{2}$, $\operatorname{sen}45^\circ = \cos45^\circ = \dfrac{\sqrt{2}}{2}$.

## Fontes

- DOLCE, Osvaldo; POMPEO, José Nicolau. Fundamentos de Matemática Elementar, volume 9: Geometria Plana. São Paulo: Atual.
- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- LIMA, Elon Lages; CARVALHO, Paulo Cezar Pinto; WAGNER, Eduardo; MORGADO, Augusto César. A Matemática do Ensino Médio, volume 2. Rio de Janeiro: SBM.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
