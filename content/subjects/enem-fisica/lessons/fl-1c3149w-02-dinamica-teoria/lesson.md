# 03 - Dinâmica

## 1. Intuição e Cenário Real

Um ônibus freia de repente e os passageiros em pé são projetados para a frente. Nenhuma força misteriosa os empurrou nesse sentido: o veículo diminuiu a velocidade, mas o corpo de cada passageiro tentou manter o movimento que já tinha. Imagine ainda empurrar um armário pesado: no começo ele não sai do lugar, mas, quando desliza, parece exigir menos força. E pense numa bola chutada: o contato do pé dura uma fração de segundo, mas muda completamente a velocidade dela.

Essas três cenas resumem a **Dinâmica**, a parte da Mecânica que estuda as causas do movimento e das mudanças de movimento. A Cinemática descreve onde o corpo está, com que velocidade se desloca e qual é a sua aceleração. A Dinâmica responde por que a velocidade muda, por que um corpo permanece em repouso e o que acontece quando dois corpos interagem. A palavra central é **força**: uma interação capaz de deformar um corpo ou de alterar o seu estado de movimento. Força não é uma propriedade guardada dentro do objeto. Ela sempre envolve, no mínimo, dois corpos: um que exerce e outro que recebe.

A intuição central contraria o senso comum: não é preciso força resultante para manter velocidade constante. Ela é necessária para **mudar** a velocidade, em módulo ou direção. Um carro em velocidade constante usa o motor para vencer atrito e resistência do ar, não porque o movimento consuma força.

## 2. Fundamentos Básicos

A **primeira lei de Newton**, ou **lei da inércia**, afirma que um corpo permanece em repouso ou em **movimento retilíneo uniforme** quando a força resultante sobre ele é nula. **Inércia** é a tendência de conservar o estado de movimento, e a sua medida é a **massa**, em quilogramas. Quanto maior a massa, mais difícil é acelerar, frear ou desviar o corpo. Cinto de segurança e airbag existem por causa dessa lei.

A **segunda lei de Newton**, o **princípio fundamental da Dinâmica**, quantifica essa mudança. A **força resultante** $\vec{F}_R$ é igual ao produto da massa pela aceleração:

$$\vec{F}_R = m \cdot \vec{a}$$

A aceleração tem a mesma direção e o mesmo sentido da resultante. No Sistema Internacional, a força é medida em **newton**, símbolo $\mathrm{N}$, com $1\ \mathrm{N} = 1\ \mathrm{kg \cdot m/s^2}$. Repare que a lei usa a resultante, isto é, a soma vetorial de todas as forças externas, e não uma força isolada. Empurrar uma caixa com $50\ \mathrm{N}$ não garante aceleração correspondente a $50\ \mathrm{N}$ se o atrito exercer $20\ \mathrm{N}$ em sentido contrário: a resultante vale $30\ \mathrm{N}$.

A **terceira lei de Newton**, da **ação e reação**, afirma que, se um corpo A exerce uma força sobre um corpo B, então B exerce sobre A uma força de mesmo módulo, mesma direção e sentido oposto. O ponto decisivo é que as duas forças atuam em **corpos diferentes**. Por isso, elas nunca se anulam no diagrama de um único corpo. Ao caminhar, o pé empurra o chão para trás e o chão empurra o pé para a frente; num foguete, os gases expelidos para baixo empurram o foguete para cima.

Entre as forças mais frequentes estão o **peso**, a **normal**, a **tração**, o **atrito** e a **força elástica**. O peso é a atração gravitacional sobre o corpo, $\vec{P} = m \cdot \vec{g}$, dirigido para o centro da Terra. Massa e peso não são sinônimos: na Lua, a massa permanece a mesma, mas o peso diminui porque a aceleração da gravidade lunar é menor. A normal é a força de contato exercida por uma superfície, sempre perpendicular a ela. A tração é exercida por fios, cordas e cabos esticados, ao longo deles e para fora do corpo. O atrito surge entre superfícies em contato e se opõe ao deslizamento ou à tendência de deslizamento. A força elástica de uma mola obedece à **lei de Hooke**, $F_{el} = k \cdot x$, em que $k$ é a constante elástica e $x$, a deformação.

[[interactive:int-1]]

## 3. Aprofundamento Técnico e Mecanismos

![Diagrama de forças sobre um bloco: peso para baixo, normal para cima, força aplicada para a direita, atrito para a esquerda e a resultante como soma vetorial](images/dinamica-forcas.svg)

Resolver um problema de Dinâmica começa pelo **diagrama de corpo livre**: isola-se o corpo e desenham-se apenas as forças sobre ele. Depois, aplica-se a segunda lei em cada direção: soma zero onde não há aceleração e $m \cdot a$ onde há. Isso evita misturar forças de corpos diferentes ou inventar uma força extra só porque o corpo se move.

O **atrito estático** atua quando não há deslizamento relativo. Ele se ajusta à força aplicada, até um valor máximo dado por $f_{at,e}^{máx} = \mu_e \cdot N$, em que $\mu_e$ é o coeficiente de atrito estático e $N$ é o módulo da normal. Se você empurra o armário com $60\ \mathrm{N}$ e ele não se move, o atrito estático vale $60\ \mathrm{N}$, e não o seu valor máximo. Já o **atrito cinético**, durante o deslizamento, tem módulo aproximadamente constante, $f_{at,c} = \mu_c \cdot N$, em geral menor que o máximo estático. Por isso, iniciar o movimento custa mais do que mantê-lo. Sem atrito, não seria possível andar, frear ou fazer curvas.

A normal nem sempre tem o módulo do peso. Num plano inclinado, só a componente perpendicular do peso é equilibrada por ela. Num elevador que acelera para cima, a normal supera o peso; para baixo, fica menor. A balança mede a normal, não diretamente o peso. Em movimento circular, a resultante aponta para o centro e é a **resultante centrípeta**, $F_{cp} = \dfrac{m \cdot v^2}{R}$: não é força nova, mas o papel de forças reais, como o atrito numa curva.

Quando uma força atua durante um intervalo de tempo, o efeito acumulado é o **impulso**. Para uma força resultante média constante, $\vec{I} = \vec{F}_R \cdot \Delta t$. A grandeza que o impulso modifica é a **quantidade de movimento**, $\vec{Q} = m \cdot \vec{v}$, também chamada de momento linear. O **teorema do impulso** relaciona as duas: $\vec{I} = \Delta \vec{Q}$. A mesma variação pode vir de força intensa por pouco tempo ou de força menor por mais tempo; airbags aumentam o tempo da colisão e reduzem a força média.

Num sistema isolado, a quantidade de movimento total se conserva, inclusive em colisões, o que permite calcular a velocidade final de carrinhos que se chocam e seguem juntos. A energia cinética pode não se conservar numa colisão inelástica; a quantidade de movimento, sim, respeitados os sinais.

[[interactive:int-2]]

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM apresenta a Dinâmica em contextos cotidianos: frenagem, elevadores, curvas, esportes, colisões e rampas. Muitas questões são conceituais, mas exigem distinguir resultante de força isolada, massa de peso e ação e reação de forças equilibradas num mesmo corpo.

A primeira pegadinha é afirmar que um corpo em movimento precisa de força resultante no sentido do movimento. Se a velocidade é constante em linha reta, a resultante é nula, ainda que existam forças individuais se cancelando. A segunda é dizer que ação e reação se anulam. Elas têm mesmo módulo e sentidos opostos, mas atuam em corpos diferentes, portanto não entram juntas no diagrama de um só corpo. Peso e normal sobre um livro apoiado na mesa, por exemplo, não formam par ação e reação: ambas atuam no livro, têm naturezas distintas e só têm módulos iguais em situações particulares.

A terceira pegadinha envolve o atrito. Ele nem sempre se opõe ao movimento do corpo como um todo: ao caminhar ou ao acelerar um carro, o atrito do chão sobre o pé ou sobre o pneu aponta para a frente e é justamente o que impulsiona. O que o atrito se opõe é ao deslizamento relativo entre as superfícies. Também é erro usar automaticamente o atrito máximo: se o corpo está em repouso, o atrito estático vale o necessário para equilibrar as demais forças, até o seu limite. Por fim, em impulso e colisões, atenção aos sinais: uma bola que volta com a mesma rapidez em sentido contrário sofreu variação de quantidade de movimento de módulo dobrado, e não nula.

[[interactive:int-3]]

## 5. Exemplo Resolvido Passo a Passo

Um bloco de massa $10\ \mathrm{kg}$ está sobre uma superfície horizontal. Adote $g = 10\ \mathrm{m/s^2}$. Uma força horizontal de $50\ \mathrm{N}$ empurra o bloco, e o coeficiente de atrito cinético entre o bloco e a superfície vale $0{,}20$. Determine a aceleração do bloco enquanto ele desliza.

Passo um: desenhe o diagrama de corpo livre. Na vertical atuam o peso, para baixo, e a normal, para cima. Como não há aceleração vertical, $N = P = m \cdot g = 10 \cdot 10 = 100\ \mathrm{N}$. Passo dois: calcule o atrito cinético, contrário ao deslizamento: $f_{at,c} = \mu_c \cdot N = 0{,}20 \cdot 100 = 20\ \mathrm{N}$. Passo três: monte a resultante horizontal. A força aplicada vale $50\ \mathrm{N}$ num sentido e o atrito, $20\ \mathrm{N}$ no sentido oposto, logo $F_R = 50 - 20 = 30\ \mathrm{N}$. Passo quatro: aplique a segunda lei de Newton, $F_R = m \cdot a$, ou seja, $30 = 10 \cdot a$, donde $a = 3\ \mathrm{m/s^2}$, no sentido da força aplicada.

Confira: sem atrito, a aceleração seria $5\ \mathrm{m/s^2}$; com atrito, cai para $3\ \mathrm{m/s^2}$. Se a força fosse de $15\ \mathrm{N}$ e $\mu_e = 0{,}40$, o atrito máximo valeria $40\ \mathrm{N}$ e o bloco nem deslizaria: o atrito estático assumiria $15\ \mathrm{N}$, com resultante nula.

## Pontos-chave

- **Dinâmica** estuda as causas das mudanças de movimento; força resultante muda a velocidade, não a mantém.
- **Primeira lei:** resultante nula implica repouso ou movimento retilíneo uniforme; a massa mede a inércia.
- **Segunda lei:** $\vec{F}_R = m \cdot \vec{a}$, com a resultante como soma vetorial das forças externas.
- **Terceira lei:** ação e reação têm mesmo módulo e sentidos opostos, mas atuam em corpos diferentes.
- **Atrito estático** se ajusta até $\mu_e \cdot N$; **atrito cinético** vale aproximadamente $\mu_c \cdot N$ durante o deslizamento.
- **Impulso e quantidade de movimento:** $\vec{I} = \vec{F}_R \cdot \Delta t = \Delta \vec{Q}$, com $\vec{Q} = m \cdot \vec{v}$; em sistema isolado, $\vec{Q}$ total se conserva.

## Fontes

- BRASIL. Ministério da Educação. **Base Nacional Comum Curricular**. Brasília: MEC, 2018.
- BRASIL. Instituto Nacional de Estudos e Pesquisas Educacionais Anísio Teixeira. **Matriz de Referência do ENEM: Ciências da Natureza e suas Tecnologias**. Brasília: INEP.
- HALLIDAY, David; RESNICK, Robert; WALKER, Jearl. **Fundamentos de Física: Mecânica**. Rio de Janeiro: LTC.
- HEWITT, Paul G. **Física Conceitual**. Porto Alegre: Bookman.
- TIPLER, Paul A.; MOSCA, Gene. **Física para Cientistas e Engenheiros: Mecânica**. Rio de Janeiro: LTC.
