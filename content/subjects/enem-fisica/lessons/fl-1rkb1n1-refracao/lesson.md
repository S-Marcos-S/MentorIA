# 13 - Refração Luminosa

## 1. Intuição e Cenário Real

Mergulhe um canudo num copo com água e olhe de lado: ele parece quebrado na superfície. A piscina parece mais rasa do que é, a moeda no fundo de uma xícara vazia, invisível de certo ângulo, aparece quando se despeja água, e um peixe visto de fora nunca está exatamente onde os olhos indicam. Nada disso é defeito da visão. É a **refração**: a luz muda de velocidade ao passar de um meio transparente para outro e, quando chega inclinada à fronteira entre eles, muda também de direção. Nosso cérebro, acostumado a supor que a luz viaja em linha reta, prolonga o raio que chega ao olho e coloca o objeto no lugar errado.

A mesma física sustenta tecnologias inteiras. Os óculos desviam a luz antes que ela entre no olho, a lupa amplia com uma lente convergente, as fibras ópticas prendem a luz por **reflexão total** e o arco-íris nasce do desvio diferente de cada cor nas gotas de chuva.

Nesta aula, o caminho vai do **índice de refração** à **lei de Snell-Descartes** e às aplicações que o ENEM mais cobra: profundidade aparente, ângulo limite, reflexão total, dispersão e lentes. Guarde a frase que organiza tudo: ao mudar de meio, a luz muda de velocidade; o desvio é a consequência geométrica dessa mudança.

## 2. Fundamentos Básicos

O **índice de refração absoluto** de um meio, representado por $n$, compara a velocidade da luz no vácuo, $c$, com a velocidade da luz nesse meio, $v$:

$$n = \frac{c}{v}$$

Como nenhum meio material acelera a luz além de $c$, vale sempre $n \geq 1$. No vácuo, $n = 1$; no ar, aproximadamente $1$; na água, cerca de $1{,}33$; no vidro comum, em torno de $1{,}5$. Quanto maior o índice, mais **refringente** é o meio e menor a velocidade da luz nele: $v = \dfrac{c}{n}$. Um vidro de índice $1{,}5$ reduz a velocidade da luz a dois terços do valor no vácuo. O índice é uma grandeza **adimensional**, sem unidade, porque resulta da divisão de duas velocidades.

Ao atravessar a fronteira, a **frequência** da luz não muda, pois ela é determinada pela fonte. Como $v = \lambda \cdot f$, se a velocidade cai e a frequência se mantém, o **comprimento de onda** também cai, na mesma proporção: $\lambda = \dfrac{\lambda_0}{n}$, em que $\lambda_0$ é o comprimento de onda no vácuo. É por isso que a cor, ligada à frequência, não muda quando a luz entra na água, embora sua velocidade e seu comprimento de onda mudem.

Para descrever o desvio, desenha-se sempre a **reta normal**, a perpendicular à superfície no ponto de incidência. Todos os ângulos da refração são medidos em relação a ela, nunca em relação à superfície. A primeira lei afirma que raio incidente, raio refratado e normal estão no mesmo plano. A segunda é a **lei de Snell-Descartes**:

$$n_1 \cdot \operatorname{sen} \theta_1 = n_2 \cdot \operatorname{sen} \theta_2$$

em que $\theta_1$ é o ângulo de incidência e $\theta_2$, o de refração. Dela sai a regra qualitativa mais cobrada em prova: ao passar para um meio **mais refringente**, a luz diminui de velocidade e o raio **aproxima-se da normal**; ao passar para um meio **menos refringente**, a luz acelera e o raio **afasta-se da normal**. Se a incidência for perpendicular à superfície, ao longo da própria normal, não há desvio algum: a velocidade muda, mas a direção permanece.

[[interactive:int-1]]

## 3. Aprofundamento Técnico e Mecanismos

![Diagrama da refração: raio aproximando-se da normal ao entrar em meio mais refringente e reflexão total acima do ângulo limite](images/refracao.svg)

O índice de refração depende ligeiramente da cor da luz, fenômeno chamado **dispersão**. Nos meios materiais, a luz **violeta** tem o maior índice e, portanto, a menor velocidade; a luz **vermelha** tem o menor índice e a maior velocidade. Num prisma, a violeta desvia mais que a vermelha, e a luz branca se abre num espectro de cores, o mesmo princípio do arco-íris. Ao comparar cores, nunca inverta a relação: maior índice significa menor velocidade, sempre.

O **dioptro plano** é a superfície plana que separa dois meios, como a superfície da piscina. Para um observador olhando quase na vertical, a **profundidade aparente** $p'$ relaciona-se com a profundidade real $p$ por:

$$\frac{p'}{p} = \frac{n_{\text{observador}}}{n_{\text{objeto}}}$$

Quem está no ar e olha um objeto na água enxerga esse objeto mais perto da superfície, porque $n_{\text{observador}} < n_{\text{objeto}}$ e, assim, $p' < p$. É a razão de a piscina parecer rasa e de o pescador precisar mirar abaixo do peixe que vê. Vale também o caminho inverso: um peixe olhando para fora da água vê os objetos do ar mais afastados, em posição aparente mais alta.

Quando a luz tenta sair de um meio mais refringente para um menos refringente, o raio refratado afasta-se da normal. Aumentando o ângulo de incidência, chega-se ao **ângulo limite** $L$, para o qual o raio refratado sairia rasante à superfície, com $90^\circ$ em relação à normal. Aplicando Snell-Descartes a essa situação:

$$\operatorname{sen} L = \frac{n_{\text{menor}}}{n_{\text{maior}}}$$

Para incidências **maiores que $L$**, não há raio refratado: toda a luz volta ao meio de origem, no fenômeno da **reflexão total**. Ela exige duas condições simultâneas: partir do meio mais refringente e incidir acima do ângulo limite. É esse aprisionamento que guia a luz dentro das fibras ópticas, cujos núcleos têm índice maior que o revestimento, e que faz brilhar o diamante, de índice altíssimo e ângulo limite pequeno. Numa **lâmina de faces paralelas**, como uma vidraça, o raio aproxima-se da normal ao entrar e afasta-se na mesma medida ao sair, emergindo paralelo ao raio incidente, apenas deslocado lateralmente.

As **lentes esféricas** exploram a refração em superfícies curvas. A lente **convergente**, mais espessa no centro, reúne os raios paralelos num **foco**; a **divergente**, mais espessa nas bordas, espalha os raios como se viessem de um foco virtual. A relação entre distância do objeto $p$, distância da imagem $p'$ e distância focal $f$ é a **equação de Gauss**:

$$\frac{1}{f} = \frac{1}{p} + \frac{1}{p'}$$

O **aumento linear transversal** é $A = \dfrac{i}{o} = -\dfrac{p'}{p}$: sinal negativo indica imagem invertida, e o módulo indica quantas vezes ela é maior ou menor que o objeto. A **vergência** ou convergência da lente, o popular grau dos óculos, é $V = \dfrac{1}{f}$, com $f$ em metros e $V$ em **dioptrias**; lente convergente tem vergência positiva, divergente, negativa. Lentes justapostas somam as vergências: $V_{\text{eq}} = V_1 + V_2$. Já a **equação de Halley**, ou dos fabricantes de lentes, liga a distância focal aos índices e aos raios de curvatura das faces:

$$\frac{1}{f} = \left(\frac{n_{\text{lente}}}{n_{\text{meio}}} - 1\right) \cdot \left(\frac{1}{R_1} + \frac{1}{R_2}\right)$$

Na lente convergente, os casos de imagem devem ser memorizados com natureza, orientação, tamanho e posição. Objeto além do ponto antiprincipal objeto, $A_o$, forma imagem **real, invertida e menor**, entre o foco imagem $F_i$ e o antiprincipal imagem $A_i$, como na máquina fotográfica. Objeto em $A_o$ forma imagem real, invertida e de **mesmo tamanho**, em $A_i$. Objeto entre $A_o$ e o foco objeto $F_o$ forma imagem real, invertida e **maior**, além de $A_i$, caso do projetor. Objeto em $F_o$ gera imagem **imprópria**, formada no infinito. Objeto entre $F_o$ e a lente forma imagem **virtual, direita e maior**, do mesmo lado do objeto: é a lupa. Um objeto muito distante, no infinito, forma imagem praticamente pontual em $F_i$. A lente divergente, por sua vez, forma sempre imagem virtual, direita e menor, qualquer que seja a posição do objeto real.

[[interactive:int-2]]

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM costuma apresentar a refração dentro de situações reais: fibra óptica, miragem, arco-íris, óculos, profundidade de piscina, detecção de gasolina adulterada pelo índice de refração. A leitura decisiva é comparar os índices dos dois meios e concluir para que lado o raio desvia, antes de qualquer conta. Quem desenha a superfície, a normal e os dois raios resolve a maioria das questões sem decorar casos.

A primeira pegadinha é medir os ângulos em relação à superfície. Em Snell-Descartes, incidência e refração são sempre ângulos com a **normal**. A segunda é afirmar que a frequência muda na refração: quem muda é a velocidade e o comprimento de onda; a frequência, e portanto a cor, permanece. A terceira é propor reflexão total no sentido errado, do meio menos para o mais refringente: sem partir do meio de maior índice, não existe ângulo limite. A quarta é trocar as cores na dispersão, dizendo que a vermelha desvia mais: quem mais desvia é a violeta, de maior índice. Por fim, atenção às unidades da vergência: a distância focal deve estar em metros para o resultado sair em dioptrias, e o sinal da vergência distingue lente convergente de divergente.

[[interactive:int-3]]

## 5. Exemplo Resolvido Passo a Passo

Um raio de luz passa do ar, de índice $1$, para um vidro de índice $1{,}5$, com seno do ângulo de incidência igual a $0{,}6$. Determine o seno do ângulo de refração e diga se o raio se aproxima ou se afasta da normal. Passo um: identifique os meios. O raio sai do meio menos refringente para o mais refringente, logo deve aproximar-se da normal, e o ângulo de refração deve ser menor que o de incidência. Passo dois: aplique a lei de Snell-Descartes, $n_1 \cdot \operatorname{sen} \theta_1 = n_2 \cdot \operatorname{sen} \theta_2$, substituindo os valores: $1 \cdot 0{,}6 = 1{,}5 \cdot \operatorname{sen} \theta_2$. Passo três: isole o seno procurado, $\operatorname{sen} \theta_2 = \dfrac{0{,}6}{1{,}5} = 0{,}4$. O seno diminuiu de $0{,}6$ para $0{,}4$, confirmando que o ângulo de refração é menor e que o raio se aproximou da normal, como previsto no passo um. Conferir a coerência entre a previsão qualitativa e o resultado numérico é o hábito que evita a maioria dos erros nesse tema.

## Pontos-chave

- O **índice de refração** $n = \dfrac{c}{v}$ mede quanto o meio reduz a velocidade da luz; maior índice, menor velocidade, e a frequência nunca muda.
- A **lei de Snell-Descartes**, $n_1 \cdot \operatorname{sen} \theta_1 = n_2 \cdot \operatorname{sen} \theta_2$, usa ângulos medidos em relação à normal: para meio mais refringente, o raio aproxima-se da normal; para meio menos refringente, afasta-se.
- Na **dispersão**, a luz violeta tem maior índice, menor velocidade e maior desvio; a vermelha, o contrário.
- No **dioptro plano**, $\dfrac{p'}{p} = \dfrac{n_{\text{observador}}}{n_{\text{objeto}}}$: a piscina parece mais rasa para quem olha do ar.
- A **reflexão total** exige partir do meio mais refringente com incidência acima do ângulo limite, $\operatorname{sen} L = \dfrac{n_{\text{menor}}}{n_{\text{maior}}}$, e sustenta as fibras ópticas.
- Nas lentes, valem Gauss, $\dfrac{1}{f} = \dfrac{1}{p} + \dfrac{1}{p'}$, a vergência $V = \dfrac{1}{f}$ em dioptrias, a soma de vergências na justaposição e a equação de Halley dos fabricantes.

## Fontes

- HALLIDAY, David; RESNICK, Robert; WALKER, Jearl. Fundamentos de Física: Óptica e Física Moderna. Rio de Janeiro: LTC.
- HEWITT, Paul G. Física Conceitual. Porto Alegre: Bookman.
- TIPLER, Paul A.; MOSCA, Gene. Física para Cientistas e Engenheiros: Eletricidade, Magnetismo e Óptica. Rio de Janeiro: LTC.
- INEP. Matriz de Referência do ENEM: Ciências da Natureza e suas Tecnologias. Ministério da Educação.
- BRASIL. Ministério da Educação. Base Nacional Comum Curricular. Brasília: MEC.
