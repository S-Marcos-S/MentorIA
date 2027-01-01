# 12 - Óptica Geométrica

## 1. Intuição e Cenário Real

Ao acordar, você se olha no espelho, coloca os óculos, tira uma foto com o celular e confere o trânsito pelo retrovisor. Sem perceber, atravessou quase toda a **óptica geométrica**: reflexão em espelho plano, refração nas lentes, imagem no sensor da câmera e campo visual ampliado por espelho convexo. Esse ramo da Física estuda o caminho da luz sem se preocupar com sua natureza ondulatória, assunto da óptica física. O modelo representa a luz por **raios de luz**, linhas orientadas que indicam direção e sentido de propagação.

Com esse modelo, fenômenos cotidianos viram geometria. Sombra, eclipse, canudo que parece quebrado no copo, lupa e telescópio obedecem às mesmas regras: em meios homogêneos e transparentes, a luz anda em linha reta, reflete segundo ângulos bem definidos e muda de velocidade ao trocar de meio. Quem domina essas regras prevê onde a imagem se forma e como ela é.

## 2. Fundamentos Básicos

Três princípios sustentam toda a construção. O **princípio da propagação retilínea** afirma que, em meios homogêneos e transparentes, a luz se propaga em linha reta; é ele que explica sombra, penumbra, câmara escura e eclipses. O **princípio da independência dos raios** garante que feixes que se cruzam não interferem um no outro. O **princípio da reversibilidade** diz que a trajetória de um raio é a mesma nos dois sentidos: se você vê os olhos do motorista pelo retrovisor, ele também vê os seus.

As fontes de luz podem ser **luminosas**, quando emitem luz própria, como o Sol e uma lâmpada acesa, ou **iluminadas**, quando apenas difundem a luz que recebem, como a Lua e uma parede. Quanto às dimensões, são **pontuais**, quando seu tamanho é desprezível diante das distâncias envolvidas, ou **extensas**, quando não é. Essa distinção decide a sombra: uma única fonte pontual produz apenas **sombra**, região que não recebe luz; uma fonte extensa, ou duas fontes pontuais, produz também **penumbra**, região parcialmente iluminada ao redor da sombra. Os meios, por sua vez, são **transparentes**, quando a luz os atravessa com trajetórias regulares e imagens nítidas; **translúcidos**, quando a luz passa de forma irregular, sem imagem nítida, como no vidro fosco; e **opacos**, quando a luz não se propaga. O **ano-luz**, apesar do nome, é unidade de distância: o espaço que a luz percorre no vácuo em um ano.

Na **reflexão**, o feixe retorna ao meio de onde veio. As leis são duas: o raio incidente, o raio refletido e a **reta normal** à superfície no ponto de incidência estão no mesmo plano; e o **ângulo de incidência**, medido entre o raio incidente e a normal, é igual ao **ângulo de reflexão**, medido entre o raio refletido e a normal. Se a superfície é polida, a reflexão é **regular** e forma imagem: é o caso dos **espelhos** e dos refletores dos faróis. Se a superfície é rugosa, a reflexão é **irregular** ou difusa, e os raios se espalham em várias direções, o que nos permite enxergar objetos que não emitem luz. A parcela de luz refletida depende do material, do polimento e do ângulo de incidência.

[[interactive:int-1]]

## 3. Aprofundamento Técnico e Mecanismos

![Diagrama de óptica geométrica: espelho côncavo convergindo raios paralelos ao foco, espelho convexo ampliando o campo visual e lente convergente formando imagem real invertida](images/optica-geometrica.svg)

No **espelho plano**, a imagem é **virtual**, **direita**, do mesmo tamanho do objeto e simétrica em relação ao espelho: objeto e imagem estão à mesma distância da superfície, e a imagem apresenta **enantiomorfismo**, a inversão esquerda-direita que faz o texto parecer espelhado. Associando dois espelhos planos que formam um ângulo $\alpha$ entre si, o número de imagens de um objeto colocado entre eles é dado por $N = \dfrac{360^{\circ}}{\alpha} - 1$, com $\alpha$ em graus, válido nas condições usuais de simetria do arranjo.

O **espelho esférico** é uma calota de esfera polida: se a face refletora é a interna, ele é **côncavo** e converge os raios; se é a externa, é **convexo** e os diverge. Seus elementos são o **vértice**, o **centro de curvatura**, o **raio de curvatura** $R$ e o **foco principal** $F$, ponto médio entre o centro e o vértice, de modo que a distância focal vale $f = \dfrac{R}{2}$. Para imagens nítidas valem as **condições de Gauss**: pequeno ângulo de abertura e raios paralelos ou pouco inclinados e próximos ao eixo principal. O espelho convexo, com objeto real, forma sempre imagem **virtual, direita e menor**, localizada entre o foco e o vértice, atrás do espelho; por isso amplia o campo visual em retrovisores e espelhos de garagem. O côncavo é mais versátil: conforme a posição do objeto, forma imagem real ou virtual, maior ou menor, e por isso serve em espelhos de maquiagem, de dentista e em refletores.

Espelhos esféricos e lentes obedecem à mesma **equação de Gauss**, ou equação dos pontos conjugados:

$$\dfrac{1}{f} = \dfrac{1}{p} + \dfrac{1}{p'}$$

em que $p$ é a posição do objeto e $p'$ a posição da imagem, medidas a partir do vértice do espelho ou do centro óptico da lente. O **aumento linear transversal** é $A = \dfrac{i}{o} = -\dfrac{p'}{p}$, com $o$ o tamanho do objeto e $i$ o da imagem. Na convenção usual, imagem real tem $p' > 0$ e é invertida; imagem virtual tem $p' < 0$ e é direita. Foco real corresponde a $f > 0$, nos espelhos côncavos e nas lentes convergentes; foco virtual, a $f < 0$, nos convexos e nas divergentes.

Na **refração**, a luz troca de meio e muda de velocidade. O **índice de refração absoluto** de um meio compara a velocidade da luz no vácuo, $c$, com a velocidade no meio, $v$:

$$n = \dfrac{c}{v}$$

A superfície que separa dois meios homogêneos e transparentes é um **dioptro**; se ela é plana, trata-se de um dioptro plano, responsável pela profundidade aparente de uma piscina. A **lei de Snell-Descartes** relaciona os ângulos com a normal nos dois meios: $n_1 \cdot \mathrm{sen}\,\theta_1 = n_2 \cdot \mathrm{sen}\,\theta_2$. Ao passar para um meio mais refringente, de maior índice, a luz se aproxima da normal; ao passar para um menos refringente, afasta-se. Se a luz vai do meio mais refringente para o menos refringente com ângulo de incidência maior que o **ângulo limite** $L$, definido por $\mathrm{sen}\,L = \dfrac{n_{\mathrm{menor}}}{n_{\mathrm{maior}}}$, ocorre a **reflexão total**, princípio que confina a luz dentro das fibras ópticas. Como o índice depende da cor, a luz branca se separa num prisma, na **dispersão**; a velocidade das cores no meio diminui na ordem vermelha, alaranjada, amarela, verde, azul, anil e violeta, o famoso **VAAVAAV**.

As **lentes esféricas** desviam a luz por refração nas duas faces. No ar, as de bordas finas são **convergentes**: biconvexa, plano-convexa e côncavo-convexa. As de bordas grossas são **divergentes**: bicôncava, plano-côncava e convexa-côncava. A potência de uma lente é a sua **vergência** $V = \dfrac{1}{f}$, com $f$ em metros e $V$ em **dioptrias**, o popular grau dos óculos: vergência positiva para convergentes, negativa para divergentes. O **olho humano** funciona como uma câmera: a íris controla a entrada de luz, o **cristalino** é uma lente convergente cuja distância focal diminui, pela ação dos músculos ciliares, quando o objeto se aproxima, e a imagem real e invertida se forma sobre a **retina**. Na **miopia**, a imagem se forma antes da retina e a correção usa lente divergente; na **hipermetropia**, forma-se depois e a correção usa lente convergente.

Os **instrumentos ópticos** combinam esses elementos. A **lupa** é uma lente convergente usada com o objeto dentro da distância focal, gerando imagem virtual, direita e maior. O **microscópio composto** associa objetiva e ocular convergentes. O **telescópio** usa objetiva de grande distância focal, lente ou espelho côncavo. A **câmara fotográfica** forma imagem real e invertida sobre o sensor, como a câmara escura de orifício, cuja imagem obedece a $\dfrac{i}{o} = \dfrac{p'}{p}$.

[[interactive:int-2]]

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM cobra óptica no cotidiano e na tecnologia: retrovisor, fibra óptica, óculos, eclipse, miragem, arco-íris e câmera de celular. A questão típica pede interpretação física ou cálculo curto com a equação de Gauss, a lei de Snell ou a vergência. Dominar sinais e leitura da imagem vale mais que decorar listas.

A primeira pegadinha é medir os ângulos de incidência e reflexão em relação à superfície, e não em relação à **normal**. Se o enunciado disser que o raio faz determinado ângulo com o espelho, o ângulo de incidência é o complementar. A segunda é afirmar que penumbra surge com uma única fonte pontual: não surge, pois ela exige fonte extensa ou duas pontuais. A terceira é trocar as lentes de correção: miopia pede divergente, de vergência negativa; hipermetropia pede convergente, de vergência positiva. A quarta é esquecer que toda imagem real é invertida e toda imagem virtual, em objeto real, é direita; quem anuncia imagem real e direita num sistema simples caiu na armadilha. A quinta é tratar ano-luz como tempo e esquecer que o espelho convexo reduz a imagem justamente para caber mais cena no campo visual, motivo do aviso de que os objetos estão mais próximos do que parecem.

[[interactive:int-3]]

## 5. Exemplo Resolvido Passo a Passo

Um objeto de altura $o = 4\ \mathrm{cm}$ é colocado a $p = 30\ \mathrm{cm}$ de uma lente convergente de distância focal $f = 10\ \mathrm{cm}$. Determine a posição, a natureza e o tamanho da imagem.

Passo um: aplique a equação de Gauss, $\dfrac{1}{f} = \dfrac{1}{p} + \dfrac{1}{p'}$, ou seja, $\dfrac{1}{10} = \dfrac{1}{30} + \dfrac{1}{p'}$. Passo dois: isole o termo da imagem, $\dfrac{1}{p'} = \dfrac{1}{10} - \dfrac{1}{30} = \dfrac{3 - 1}{30} = \dfrac{2}{30}$, logo $p' = 15\ \mathrm{cm}$. Como $p' > 0$, a imagem é **real**, forma-se do outro lado da lente e pode ser projetada numa tela. Passo três: calcule o aumento, $A = -\dfrac{p'}{p} = -\dfrac{15}{30} = -0{,}5$. O sinal negativo confirma a imagem **invertida**, e o módulo indica metade do tamanho do objeto. Passo quatro: obtenha a altura da imagem, $i = A \cdot o = -0{,}5 \cdot 4\ \mathrm{cm} = -2\ \mathrm{cm}$, isto é, imagem de $2\ \mathrm{cm}$, invertida. O objeto está além do dobro da distância focal, região em que a lente convergente forma imagem real, invertida e menor, como no sensor de uma câmera.

## Pontos-chave

- Propagação retilínea, independência e reversibilidade dos raios explicam sombra, penumbra, câmara escura e eclipses; penumbra exige fonte extensa ou duas pontuais.
- Na reflexão, ângulos de incidência e reflexão são medidos em relação à normal e são iguais; espelhos associados formam $N = \dfrac{360^{\circ}}{\alpha} - 1$ imagens.
- Espelho convexo forma imagem virtual, direita e menor, ampliando o campo visual; o côncavo varia conforme a posição do objeto, com $f = \dfrac{R}{2}$.
- Espelhos e lentes usam $\dfrac{1}{f} = \dfrac{1}{p} + \dfrac{1}{p'}$ e $A = -\dfrac{p'}{p}$; imagem real é invertida e imagem virtual, com objeto real, é direita.
- Na refração, $n = \dfrac{c}{v}$ e $n_1 \cdot \mathrm{sen}\,\theta_1 = n_2 \cdot \mathrm{sen}\,\theta_2$; a reflexão total sustenta a fibra óptica, e a vergência $V = \dfrac{1}{f}$ mede o grau da lente.

## Fontes

- HEWITT, Paul G. Física Conceitual. Porto Alegre: Bookman.
- GASPAR, Alberto. Física. São Paulo: Ática.
- TIPLER, Paul A.; MOSCA, Gene. Física para Cientistas e Engenheiros. Rio de Janeiro: LTC.
- INEP. Matriz de Referência do ENEM: Ciências da Natureza e suas Tecnologias. Ministério da Educação.
