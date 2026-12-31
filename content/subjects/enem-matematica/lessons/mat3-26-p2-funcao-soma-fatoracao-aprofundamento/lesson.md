# 26.2 - Função Soma e Fatoração (Aprofundamento)

## 1. Intuição e Cenário Real

Se uma roda gira e um sensor registra a altura de um ponto da borda, dobrar a velocidade angular não dobra a altura: o seno do arco dobrado obedece a uma lei própria, $\operatorname{sen} 2x = 2 \operatorname{sen} x \cos x$. É a fórmula da soma com os dois arcos iguais, e ela aparece em física, em ondas e em praticamente toda equação trigonométrica um pouco mais elaborada.

Nesta parte, a soma de arcos vira uma máquina de gerar identidades: arco duplo, arco metade, arco triplo, produtos transformados em somas e a reunião de seno e cosseno do mesmo arco numa única senoide com amplitude e fase. Cada identidade nova é só uma leitura diferente das fórmulas da parte anterior, e enxergar essa genealogia facilita tanto a memorização quanto a escolha da ferramenta certa.

![Círculo trigonométrico com um arco e seu dobro marcados](images/funcao-soma-fatoracao-aprofundamento.svg)

O fio condutor é a troca de forma conforme o objetivo: produto vira soma para simplificar, soma vira senoide para achar extremos, arco dobrado vira arco simples para resolver equações. Quem domina as conversões não fica refém da forma em que o problema foi enunciado.

## 2. Fundamentos Básicos

Fazendo $b = a$ nas fórmulas da soma, obtemos o arco duplo: $\operatorname{sen} 2x = 2 \operatorname{sen} x \cos x$, $\cos 2x = \cos^2 x - \operatorname{sen}^2 x$ e $\operatorname{tg} 2x = \frac{2 \operatorname{tg} x}{1 - \operatorname{tg}^2 x}$. Usando a relação fundamental $\operatorname{sen}^2 x + \cos^2 x = 1$, o cosseno do arco duplo ganha duas formas alternativas: $\cos 2x = 2\cos^2 x - 1$ e $\cos 2x = 1 - 2\operatorname{sen}^2 x$. Escolher a forma conforme a função que já está na expressão é metade da estratégia.

Das formas do cosseno do arco duplo saem as fórmulas de redução de potência: $\operatorname{sen}^2 x = \frac{1 - \cos 2x}{2}$ e $\cos^2 x = \frac{1 + \cos 2x}{2}$. Elas transformam quadrados em cosseno de arco dobrado, recurso essencial para simplificar expressões, estudar gráficos e, mais adiante, integrar funções trigonométricas. Note o sinal: seno ao quadrado usa menos, cosseno ao quadrado usa mais.

Para o arco metade, substituímos $x$ por $\frac{x}{2}$ nas reduções: $\operatorname{sen}^2 \frac{x}{2} = \frac{1 - \cos x}{2}$ e $\cos^2 \frac{x}{2} = \frac{1 + \cos x}{2}$. Ao extrair a raiz, o sinal é decidido pelo quadrante de $\frac{x}{2}$, nunca por gosto. É assim que se calcula, por exemplo, $\operatorname{sen} 22{,}5^\circ$, metade de $45^\circ$, obtendo $\frac{\sqrt{2 - \sqrt{2}}}{2}$, valor exato com raiz dentro de raiz.

O arco triplo também sai da soma: $\operatorname{sen} 3x = \operatorname{sen}(2x + x)$ se desenvolve até $\operatorname{sen} 3x = 3 \operatorname{sen} x - 4 \operatorname{sen}^3 x$, e analogamente $\cos 3x = 4 \cos^3 x - 3 \cos x$. Não é preciso decorar para o ENEM, mas reconhecer que potências e múltiplos de arco se convertem uns nos outros explica por que equações como $\operatorname{sen} 3x = \operatorname{sen} x$ admitem tratamento algébrico.

## 3. Aprofundamento Técnico e Mecanismos

Somando e subtraindo as fórmulas de $\cos(a-b)$ e $\cos(a+b)$, os termos se cancelam em pares e nascem as transformações de produto em soma: $\cos a \cos b = \frac{\cos(a-b) + \cos(a+b)}{2}$, $\operatorname{sen} a \operatorname{sen} b = \frac{\cos(a-b) - \cos(a+b)}{2}$ e $\operatorname{sen} a \cos b = \frac{\operatorname{sen}(a+b) + \operatorname{sen}(a-b)}{2}$. Produto de funções vira soma de funções de arcos somados e subtraídos, forma muito mais amigável para simplificar e para somar séries de termos.

A reunião mais importante é a forma amplitude-fase: $A \operatorname{sen} x + B \cos x = R \operatorname{sen}(x + \varphi)$, com $R = \sqrt{A^2 + B^2}$ e $\varphi$ tal que $\cos \varphi = \frac{A}{R}$ e $\operatorname{sen} \varphi = \frac{B}{R}$. Ela mostra que somar seno e cosseno do mesmo arco produz uma única senoide de amplitude $R$, apenas deslocada. Consequência imediata: o máximo de $A \operatorname{sen} x + B \cos x$ é $\sqrt{A^2 + B^2}$ e o mínimo é o seu oposto.

Por exemplo, $\operatorname{sen} x + \cos x = \sqrt{2} \operatorname{sen}\left(x + 45^\circ\right)$, cujo máximo é $\sqrt{2} \approx 1{,}41$, e não $2$, porque seno e cosseno nunca atingem o pico ao mesmo tempo. Do mesmo modo, $3 \operatorname{sen} x + 4 \cos x$ tem amplitude $5$, o velho triângulo $3$-$4$-$5$ reaparecendo. Problemas de máximo e mínimo com soma de seno e cosseno se resolvem em uma linha com essa leitura.

Essas identidades também explicam fenômenos físicos: o produto de duas ondas vira soma de ondas de frequências soma e diferença, princípio por trás da modulação em rádio; e a soma de duas oscilações de mesma frequência é outra oscilação, fato usado em circuitos e em acústica. A matemática da soma de arcos é a linguagem comum desses fenômenos, e o ENEM gosta de vesti-la com contextos de ondas, marés e movimento circular.

As identidades deste capítulo também servem para comparar valores sem calculadora: para decidir se $\operatorname{sen} 50^\circ$ é maior que $\cos 50^\circ$, basta notar que $50^\circ$ passou de $45^\circ$, onde seno e cosseno se igualam, e o seno cresce enquanto o cosseno decresce no primeiro quadrante. Do mesmo modo, $\operatorname{sen} 2x$ comparado a $\operatorname{sen} x$ depende do sinal de $2 \cos x - 1$, leitura que transforma comparação em estudo de sinal.

## 4. Como o ENEM Cobra e Pegadinhas

Nas provas, o arco duplo aparece em três disfarces principais: simplificar uma expressão como $\frac{\operatorname{sen} 2x}{\operatorname{sen} x}$, que vira $2 \cos x$; resolver equações em que $\operatorname{sen} 2x$ e $\operatorname{sen} x$ coexistem; e calcular valores a partir de um dado, como achar $\operatorname{sen} 2x$ conhecendo $\operatorname{sen} x$ e o quadrante. Em todos, o primeiro passo é reescrever tudo em função de um único arco.

As pegadinhas: esquecer o fator $2$ em $\operatorname{sen} 2x$; afirmar que $\cos 2x = 2 \cos x$; extrair raiz no arco metade sem discutir o sinal pelo quadrante; e supor que o máximo de $\operatorname{sen} x + \cos x$ é $2$. Outra armadilha é cancelar $\operatorname{sen} x$ dos dois lados de uma equação sem registrar a possibilidade $\operatorname{sen} x = 0$, perdendo soluções, tema que volta na próxima aula.

Também é comum a questão dar $\operatorname{tg} x$ e pedir $\operatorname{tg} 2x$, ou dar $\operatorname{sen} x$ num quadrante e pedir $\cos 2x$ pela forma $1 - 2\operatorname{sen}^2 x$, que dispensa achar o cosseno. Escolher a forma do arco duplo que usa só o dado fornecido economiza tempo e evita erro de sinal.

Outra cobrança típica é a simplificação de expressões com frações, como $\frac{1 - \cos 2x}{\operatorname{sen} 2x}$, que pelas reduções vira $\frac{2 \operatorname{sen}^2 x}{2 \operatorname{sen} x \cos x} = \operatorname{tg} x$, válida onde o denominador não se anula. O padrão é reconhecer numerador e denominador como arco duplo disfarçado. Quem tenta expandir tudo em seno e cosseno sem enxergar a estrutura gasta o dobro do tempo e multiplica as chances de erro algébrico.

## 5. Exemplo Resolvido Passo a Passo

Se $\operatorname{sen} x = \frac{3}{5}$ e $x$ está no primeiro quadrante, calcule $\operatorname{sen} 2x$, $\cos 2x$ e o valor máximo de $3 \operatorname{sen} t + 4 \cos t$.

Passo um: pela relação fundamental, $\cos^2 x = 1 - \frac{9}{25} = \frac{16}{25}$ e, no primeiro quadrante, $\cos x = \frac{4}{5}$. Então $\operatorname{sen} 2x = 2 \cdot \frac{3}{5} \cdot \frac{4}{5} = \frac{24}{25}$ e $\cos 2x = \cos^2 x - \operatorname{sen}^2 x = \frac{16}{25} - \frac{9}{25} = \frac{7}{25}$. Confira com a relação fundamental: $\left(\frac{24}{25}\right)^2 + \left(\frac{7}{25}\right)^2 = \frac{576 + 49}{625} = 1$, como deve ser.

Passo dois: a expressão $3 \operatorname{sen} t + 4 \cos t$ é uma senoide de amplitude $R = \sqrt{3^2 + 4^2} = 5$. Logo seu valor máximo é $5$ e o mínimo é $-5$, atingidos quando o arco deslocado vale $90^\circ$ e $270^\circ$, respectivamente. Repare que o máximo é menor que $3 + 4 = 7$, porque seno e cosseno não têm pico simultâneo.

## Pontos-chave

- $\operatorname{sen} 2x = 2 \operatorname{sen} x \cos x$ e $\cos 2x = \cos^2 x - \operatorname{sen}^2 x = 2\cos^2 x - 1 = 1 - 2\operatorname{sen}^2 x$.
- $\operatorname{sen}^2 x = \frac{1 - \cos 2x}{2}$ e $\cos^2 x = \frac{1 + \cos 2x}{2}$: redução de potência.
- Arco metade: $\operatorname{sen}^2 \frac{x}{2} = \frac{1 - \cos x}{2}$, com sinal da raiz decidido pelo quadrante de $\frac{x}{2}$.
- Produto vira soma: $\cos a \cos b = \frac{\cos(a-b) + \cos(a+b)}{2}$ e análogas.
- $A \operatorname{sen} x + B \cos x$ é senoide de amplitude $\sqrt{A^2 + B^2}$; máximo e mínimo são esse valor e seu oposto.

## Fontes

- IEZZI, Gelson. Fundamentos de Matemática Elementar, volume 3: Trigonometria. São Paulo: Atual.
- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
