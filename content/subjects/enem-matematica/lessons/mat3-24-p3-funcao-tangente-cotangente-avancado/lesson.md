# 24.3 - Função Tangente e Cotangente (Avançado)

## 1. Intuição e Cenário Real

A tangente é crescente, mas não é crescente: a frase parece paradoxo e resume o cuidado central deste nível. Em cada ramo, entre duas assíntotas vizinhas, ela cresce de $-\infty$ a $+\infty$ sem voltar atrás. Mas, ao cruzar uma assíntota, ela salta de valores enormes positivos para valores enormes negativos, de modo que, no domínio inteiro, existem pontos $x_1 < x_2$ com $\operatorname{tg} x_1 > \operatorname{tg} x_2$. Dizer simplesmente que a tangente é crescente é, portanto, falso.

Esse detalhe governa as **inequações trigonométricas** com tangente e cotangente: a solução não é um raio, e sim uma união de intervalos, um pedaço em cada ramo, repetidos com período $\pi$. Também governa a leitura de limites laterais nas assíntotas e a contagem de soluções em intervalos que começam ou terminam perto de pontos proibidos.

Nesta parte resolvemos inequações ramo a ramo, analisamos o comportamento lateral nas assíntotas, tratamos domínios de funções compostas como $\operatorname{tg}(\operatorname{sen} x)$ e fechamos com a contagem fina de soluções, incluindo os casos em que a extremidade do intervalo é assíntota ou zero da função.

![Ramos da tangente e da cotangente com regiões de sinal destacadas entre assíntotas](images/funcao-tangente-cotangente-avancado.svg)

## 2. Fundamentos Básicos

Para resolver $\operatorname{tg} x > 1$, trabalhe num ramo de referência, por exemplo $\left(-\dfrac{\pi}{2}, \dfrac{\pi}{2}\right)$, onde a tangente é crescente e vale $1$ em $\dfrac{\pi}{4}$. Nesse ramo, $\operatorname{tg} x > 1$ equivale a $\dfrac{\pi}{4} < x < \dfrac{\pi}{2}$. Depois, some o período: a solução geral é $\dfrac{\pi}{4} + k\pi < x < \dfrac{\pi}{2} + k\pi$, com $k$ inteiro. Cada ramo contribui com um intervalo aberto encostado na assíntota da direita, onde a tangente dispara para $+\infty$.

Para a cotangente, o ramo é decrescente, e a desigualdade se inverte na leitura: $\operatorname{cotg} x > 1$ no ramo $(0, \pi)$, onde a cotangente vale $1$ em $\dfrac{\pi}{4}$ e desce, equivale a $0 < x < \dfrac{\pi}{4}$, intervalo encostado na assíntota da esquerda, onde a cotangente vem de $+\infty$. A solução geral é $k\pi < x < \dfrac{\pi}{4} + k\pi$. Confundir o lado do intervalo entre tangente e cotangente é o erro simétrico mais comum desse tema.

Os **limites laterais** nas assíntotas descrevem o salto: quando $x$ se aproxima de $\dfrac{\pi}{2}$ pela esquerda, $\operatorname{tg} x$ cresce sem limite, tendendo a $+\infty$; pela direita, $\operatorname{tg} x$ vem de $-\infty$. Para a cotangente em $x = 0$, pela direita ela tende a $+\infty$ e pela esquerda, a $-\infty$. Não existe limite bilateral nesses pontos, e o gráfico não pode ser ligado através da assíntota: são ramos separados, e qualquer desenho que os conecte está errado.

A monotonicidade por ramo também decide comparações sem calculadora: dentro de um mesmo ramo, arco maior tem tangente maior; em ramos diferentes, nada se conclui diretamente. Por exemplo, $\operatorname{tg} 80^{\circ}$ é grande e positiva, enquanto $\operatorname{tg} 100^{\circ}$ é grande e negativa, embora $100$ graus seja o arco maior. A assíntota em $90$ graus separa os dois mundos, e a comparação correta passa pela redução ao ramo de referência, usando o período $\pi$.

## 3. Aprofundamento Técnico e Mecanismos

Domínios compostos exigem encadear condições. Para $f(x) = \operatorname{tg}(\operatorname{sen} x)$, é preciso que $\operatorname{sen} x \neq \dfrac{\pi}{2} + k\pi$; mas $\operatorname{sen} x$ varia entre $-1$ e $1$, e $\dfrac{\pi}{2}$ é aproximadamente $1{,}57$, fora desse alcance. Logo, a condição é sempre satisfeita e o domínio é todo o $\mathbb{R}$, com imagem $[\operatorname{tg}(-1), \operatorname{tg}(1)]$, pois a tangente é crescente no intervalo $[-1, 1]$, que está dentro de um único ramo. Nem toda composição com tangente tem assíntota: depende do alcance do argumento interno.

Já $g(x) = \operatorname{tg}(2 \cdot \operatorname{sen} x)$ tem argumento variando entre $-2$ e $2$, que alcança $\dfrac{\pi}{2}$ e $-\dfrac{\pi}{2}$; portanto, há valores de $x$ em que o argumento cai na assíntota da tangente, e o domínio exclui os arcos com $\operatorname{sen} x = \dfrac{\pi}{4}$ ou $\operatorname{sen} x = -\dfrac{\pi}{4}$. A imagem, por sua vez, é todo o $\mathbb{R}$, pois perto desses pontos a função dispara para os dois infinitos. Comparar os dois exemplos mostra que domínio e imagem de composta se decidem pelo alcance do argumento interno.

A contagem fina de soluções combina período, soluções por ciclo e extremidades. Quantas soluções tem $\operatorname{tg} x = 0$ em $[0, 3\pi]$? Os zeros são os múltiplos de $\pi$: $0$, $\pi$, $2\pi$ e $3\pi$, quatro soluções, incluindo as duas extremidades. Já $\operatorname{tg} x = 1$ em $[0, 3\pi]$ tem soluções $\dfrac{\pi}{4}$, $\dfrac{5\pi}{4}$ e $\dfrac{9\pi}{4}$: três soluções, uma por período, sem nenhuma na extremidade. E a inequação $\operatorname{tg} x > 0$ em $[0, 2\pi)$ tem solução $\left(0, \dfrac{\pi}{2}\right) \cup \left(\pi, \dfrac{3\pi}{2}\right)$, os trechos dos quadrantes I e III.

Também aparecem equações que misturam tangente com as identidades derivadas, como $\sec^{2} x - \operatorname{tg} x = 1$, que pela identidade $ \sec^{2} x = 1 + \operatorname{tg}^{2} x$ vira $\operatorname{tg}^{2} x - \operatorname{tg} x = 0$, ou seja, $\operatorname{tg} x = 0$ ou $\operatorname{tg} x = 1$, sempre respeitando o domínio em que tangente e secante existem. Substituir a variável $t = \operatorname{tg} x$ transforma a equação trigonométrica numa equação algébrica em $t$, e cada valor de $t$ devolve uma família de soluções com período $\pi$.

Um refinamento útil é comparar a tangente com a cotangente no mesmo ramo de referência: em $\left(0, \dfrac{\pi}{2}\right)$, a tangente cresce de $0$ a $+\infty$ enquanto a cotangente decresce de $+\infty$ a $0$, e as duas se cruzam em $\dfrac{\pi}{4}$, onde valem $1$. Antes desse cruzamento, a cotangente é maior; depois, a tangente é maior. Inequações do tipo $\operatorname{tg} x > \operatorname{cotg} x$ resolvem-se exatamente por essa leitura: no primeiro quadrante, a solução é $\dfrac{\pi}{4} < x < \dfrac{\pi}{2}$, repetida com período $\pi$ nos demais ramos em que ambas estão definidas e têm o mesmo sinal.

## 4. Como o ENEM Cobra e Pegadinhas

No nível avançado, caem inequações com tangente e cotangente, afirmações de verdadeiro ou falso sobre monotonicidade e limites laterais, domínios de compostas e contagens em intervalos fechados. São questões de leitura fina: o enunciado testa se o aluno enxerga os ramos separados ou se trata a tangente como uma função comum da reta inteira.

As pegadinhas: declarar a tangente crescente em todo o domínio; resolver $\operatorname{tg} x > 1$ como $x > \dfrac{\pi}{4}$, esquecendo as assíntotas e a periodicidade; inverter o lado do intervalo na cotangente; ligar os ramos através da assíntota no esboço; e contar soluções sem conferir se a extremidade do intervalo é zero, assíntota ou nenhum dos dois.

Outra armadilha é o sinal do limite lateral: à esquerda de $\dfrac{\pi}{2}$ a tangente tende a $+\infty$, à direita a $-\infty$, e trocar esses lados inverte a resposta de inequações e de esboços. O antídoto é sempre o mesmo: localizar o ramo, marcar zero e assíntotas, e ler o comportamento dentro do ramo antes de generalizar com o período.

## 5. Exemplo Resolvido Passo a Passo

Resolva a inequação $\operatorname{tg} x \leq \sqrt{3}$ no intervalo $[0, 2\pi)$ e determine o domínio e a imagem de $f(x) = \operatorname{tg}(\cos x)$.

Passo um: num ramo de referência, $\left(-\dfrac{\pi}{2}, \dfrac{\pi}{2}\right)$, a tangente é crescente e vale $\sqrt{3}$ em $\dfrac{\pi}{3}$; logo, $\operatorname{tg} x \leq \sqrt{3}$ equivale a $-\dfrac{\pi}{2} < x \leq \dfrac{\pi}{3}$ nesse ramo. Somando o período $\pi$ e intersectando com $[0, 2\pi)$, obtemos $\left[0, \dfrac{\pi}{3}\right] \cup \left(\dfrac{\pi}{2}, \dfrac{4\pi}{3}\right] \cup \left(\dfrac{3\pi}{2}, 2\pi\right)$, observando que em $\dfrac{\pi}{2}$ e $\dfrac{3\pi}{2}$ a tangente não existe, e que logo após cada assíntota ela recomeça de $-\infty$, portanto abaixo de $\sqrt{3}$.

Passo dois: em $f(x) = \operatorname{tg}(\cos x)$, o argumento $\cos x$ varia entre $-1$ e $1$, intervalo contido no ramo $\left(-\dfrac{\pi}{2}, \dfrac{\pi}{2}\right)$ da tangente, pois $\dfrac{\pi}{2}$ é aproximadamente $1{,}57$. Logo, o argumento nunca atinge uma assíntota, o domínio é todo o $\mathbb{R}$ e, como a tangente é crescente nesse trecho, a imagem é $[\operatorname{tg}(-1), \operatorname{tg}(1)]$. A composta, apesar do nome, é uma função limitada e definida em toda a reta.

## Pontos-chave

- A tangente é crescente em cada ramo, mas não no domínio inteiro: cruzar a assíntota salta de $+\infty$ para $-\infty$.
- Inequação com tangente ou cotangente se resolve num ramo de referência e se repete com período $\pi$.
- Limites laterais nas assíntotas são infinitos de sinais opostos; não há limite bilateral nem ligação entre ramos.
- Em compostas, o alcance do argumento interno decide domínio e imagem: se ele não alcança a assíntota, não há exclusão.
- Contagem de soluções exige conferir as extremidades: zero conta, assíntota não conta.

## Fontes

- DOLCE, Osvaldo; POMPEO, José Nicolau. Fundamentos de Matemática Elementar, volume 3: Trigonometria. São Paulo: Atual.
- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson. Fundamentos de Matemática Elementar, volume 3: Trigonometria. São Paulo: Atual.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
