# 23.3 - Função Seno e Cosseno (Avançado)

## 1. Intuição e Cenário Real

Some duas ondas de mesma frequência, uma senoidal e uma cossenoidal, e o resultado não é uma bagunça: é uma única onda, com amplitude e fase novas. Esse fato, simples de enunciar e poderoso de usar, aparece em eletricidade, em acústica e em questões avançadas de trigonometria que pedem o valor máximo de expressões como $3 \cdot \operatorname{sen} x + 4 \cdot \cos x$ sem nenhuma calculadora.

Neste nível avançado, tratamos também de **inequações trigonométricas**, em que a resposta é um intervalo de arcos lido no ciclo, da contagem precisa de soluções em intervalos grandes, e de funções construídas a partir do seno e do cosseno, como $\operatorname{sen}^{2} x$, $|\operatorname{sen} x|$ e $\operatorname{sen}(\cos x)$, cujo período e cuja imagem fogem do padrão básico.

O fio condutor é um só: voltar sempre ao ciclo e ao gráfico. Quem enxerga onde o ponto está, e como a onda se comporta, resolve a soma, a inequação e a contagem com o mesmo gesto, sem decorar uma fórmula nova para cada enunciado.

![Soma de seno e cosseno resultando numa única onda de amplitude maior](images/funcao-seno-cosseno-avancado.svg)

## 2. Fundamentos Básicos

A identidade central é a **soma de ondas**: para constantes $a$ e $b$ não ambas nulas, $a \cdot \operatorname{sen} x + b \cdot \cos x = R \cdot \operatorname{sen}(x + \varphi)$, em que $R = \sqrt{a^{2} + b^{2}}$ e o ângulo $\varphi$ satisfaz $\cos \varphi = \dfrac{a}{R}$ e $\operatorname{sen} \varphi = \dfrac{b}{R}$. A demonstração é expandir o lado direito pela fórmula do seno da soma e comparar coeficientes. A consequência imediata é que o máximo da expressão é $R$ e o mínimo é $-R$: por exemplo, $3 \cdot \operatorname{sen} x + 4 \cdot \cos x$ oscila entre $-5$ e $5$, pois $\sqrt{9 + 16} = 5$.

Repare que o máximo da soma é menor que a soma dos máximos separados, $3 + 4 = 7$, porque seno e cosseno não atingem o máximo no mesmo arco: quando um está no topo, o outro está no zero. A amplitude $R$ mede exatamente esse compromisso entre as duas ondas defasadas de um quarto de período. É também por isso que a expressão pode ser reescrita com cosseno deslocado, $R \cdot \cos(x - \psi)$, conforme a conveniência do problema.

Nas **inequações**, o método é marcar no ciclo os arcos que satisfazem a condição e depois escrever o intervalo com a periodicidade. Para $\operatorname{sen} x > \dfrac{1}{2}$, os arcos da primeira volta são aqueles entre $\dfrac{\pi}{6}$ e $\dfrac{5\pi}{6}$, a faixa de cima do ciclo em que a ordenada passa de um meio; a solução geral é $\dfrac{\pi}{6} + 2k\pi < x < \dfrac{5\pi}{6} + 2k\pi$. Para $\cos x \leq -\dfrac{\sqrt{2}}{2}$, os arcos ficam entre $\dfrac{3\pi}{4}$ e $\dfrac{5\pi}{4}$, a faixa da esquerda em que a abscissa é suficientemente negativa.

A leitura geométrica evita o erro de tratar inequação trigonométrica como inequação algébrica comum. Não se isola $x$ aplicando função inversa dos dois lados, porque seno e cosseno não são monótonos no período inteiro: cada valor interior corresponde a dois arcos, e a região solução é um arco do ciclo, não um raio. Desenhar a reta horizontal ou vertical do valor de corte e sombrear o lado certo do ciclo é o procedimento que não falha.

## 3. Aprofundamento Técnico e Mecanismos

Funções derivadas do seno e do cosseno têm período e imagem próprios. Como $\operatorname{sen}^{2} x = \dfrac{1 - \cos(2x)}{2}$, a função $\operatorname{sen}^{2} x$ oscila entre $0$ e $1$ com período $\pi$, metade do período do seno, pois os valores se repetem já na meia volta. Do mesmo modo, $|\operatorname{sen} x|$ e $|\cos x|$ têm período $\pi$ e imagem $[0,1]$: o módulo dobra a parte negativa da onda para cima, e o desenho passa a se repetir a cada meia volta. Já $\operatorname{sen} x + \cos x$ mantém período $2\pi$, com amplitude $\sqrt{2}$, pela identidade da soma.

Composições pedem atenção à imagem interna. Em $f(x) = \operatorname{sen}(\cos x)$, o argumento do seno externo é $\cos x$, que varia entre $-1$ e $1$ radiano; como o seno é crescente nesse intervalo, a imagem de $f$ é $[-\operatorname{sen} 1, \operatorname{sen} 1]$, bem menor que $[-1,1]$. Em $g(x) = \cos(\operatorname{sen} x)$, o argumento varia entre $-1$ e $1$ e o cosseno, par e decrescente de $0$ a $1$, produz imagem $[\cos 1, 1]$. O erro comum é declarar imagem $[-1,1]$ para qualquer composição com seno ou cosseno por fora.

A contagem de soluções em intervalos grandes combina período e soluções por ciclo. Quantas soluções tem $\operatorname{sen} x = \dfrac{1}{2}$ em $[0, 10\pi]$? Cada período de comprimento $2\pi$ contribui com duas soluções, e o intervalo contém cinco períodos completos, logo são dez soluções, conferindo que as extremidades $0$ e $10\pi$ não são soluções, pois nelas o seno vale zero. Quando uma extremidade é solução, ela é contada uma única vez, e é aí que as contagens costumam errar por um.

Também vale dominar as simetrias que encurtam contas: $\operatorname{sen}(\pi - x) = \operatorname{sen} x$, $\cos(\pi - x) = -\cos x$, $\operatorname{sen}(\pi + x) = -\operatorname{sen} x$, $\cos(\pi + x) = -\cos x$, $\operatorname{sen}(2\pi - x) = -\operatorname{sen} x$ e $\cos(2\pi - x) = \cos x$. Com elas, qualquer arco se reduz ao primeiro quadrante com o sinal certo, e somas de valores em arcos simétricos frequentemente se cancelam, truque recorrente em questões de somatório trigonométrico.

Vale ainda registrar o comportamento das somas com frequências diferentes, como $\operatorname{sen} x + \operatorname{sen}(2x)$: aí já não há uma única onda equivalente, e o gráfico ganha ondulações secundárias, embora continue periódico de período $2\pi$. A identidade da soma em onda única exige a mesma frequência nas duas parcelas, condição que os enunciados avançados costumam esconder no meio da expressão. Conferir a frequência de cada parcela antes de aplicar a identidade é, portanto, parte do método, e não um detalhe opcional.

## 4. Como o ENEM Cobra e Pegadinhas

No nível avançado, a prova e os vestibulares pedem máximo de soma de seno e cosseno, número de soluções em intervalo, conjunto solução de inequação e período de função modificada. São questões em que a fórmula decorada não basta: é preciso decidir qual ferramenta cabe, a identidade da soma, a leitura no ciclo ou a contagem por ciclos.

As pegadinhas: somar amplitudes como se os máximos coincidissem; resolver inequação como se o seno fosse crescente em todo o período; declarar período $2\pi$ para $\operatorname{sen}^{2} x$ ou $|\operatorname{sen} x|$, que têm período $\pi$; e afirmar imagem $[-1,1]$ para composições em que o argumento interno não varre uma volta inteira. Cada uma dessas armadilhas nasce de aplicar o padrão básico sem olhar o ciclo.

Outra armadilha fina é a fase da soma: escrever $a \cdot \operatorname{sen} x + b \cdot \cos x = R \cdot \operatorname{sen}(x + \varphi)$ com $\varphi$ trocado, usando $\operatorname{sen} \varphi = \dfrac{a}{R}$ em vez de $\dfrac{b}{R}$. A conferência rápida é testar $x = 0$: o lado esquerdo vale $b$, e o direito vale $R \cdot \operatorname{sen} \varphi$, logo $\operatorname{sen} \varphi = \dfrac{b}{R}$ necessariamente. Um teste de um segundo desfaz a troca.

## 5. Exemplo Resolvido Passo a Passo

Determine o valor máximo e o valor mínimo de $f(x) = 3 \cdot \operatorname{sen} x + 4 \cdot \cos x$ e resolva a inequação $f(x) > 0$ em $[0, 2\pi)$.

Passo um: pela identidade da soma, $R = \sqrt{3^{2} + 4^{2}} = 5$ e $f(x) = 5 \cdot \operatorname{sen}(x + \varphi)$, com $\cos \varphi = \dfrac{3}{5}$ e $\operatorname{sen} \varphi = \dfrac{4}{5}$, ou seja, $\varphi$ é o arco do primeiro quadrante com esses valores. Logo, o máximo de $f$ é $5$ e o mínimo é $-5$, atingidos quando $\operatorname{sen}(x + \varphi)$ vale $1$ e $-1$, respectivamente.

Passo dois: $f(x) > 0$ equivale a $\operatorname{sen}(x + \varphi) > 0$, isto é, $x + \varphi$ entre $0$ e $\pi$, a menos de voltas. Em $[0, 2\pi)$, a solução é $0 \leq x < \pi - \varphi$ ou $2\pi - \varphi < x < 2\pi$, conferindo que em $x = 0$ a função vale $4$, positivo, como a primeira parte do intervalo indica. A soma virou uma onda só, e a inequação virou leitura de sinal da senóide deslocada.

## Pontos-chave

- $a \cdot \operatorname{sen} x + b \cdot \cos x = R \cdot \operatorname{sen}(x + \varphi)$, com $R = \sqrt{a^{2} + b^{2}}$; máximo $R$, mínimo $-R$.
- Inequação trigonométrica se resolve marcando o arco solução no ciclo e acrescentando a periodicidade.
- $\operatorname{sen}^{2} x$, $|\operatorname{sen} x|$ e $|\cos x|$ têm período $\pi$, metade do período básico.
- Em composições, a imagem depende do intervalo que o argumento interno realmente varre.
- Contagem de soluções: soluções por ciclo vezes número de ciclos, conferindo as extremidades do intervalo.

## Fontes

- DOLCE, Osvaldo; POMPEO, José Nicolau. Fundamentos de Matemática Elementar, volume 3: Trigonometria. São Paulo: Atual.
- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson. Fundamentos de Matemática Elementar, volume 3: Trigonometria. São Paulo: Atual.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
