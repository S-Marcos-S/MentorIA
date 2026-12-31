# 32.3 - Cônicas (Avançado)

## 1. Intuição e Cenário Real

Um farol concentra luz porque o espelho parabólico reflete raios do foco em feixe paralelo; uma antena faz o caminho inverso e concentra o sinal no receptor, colocado no foco. Numa sala elíptica de sussurros, quem fala num foco é ouvido no outro. Essas aplicações nascem de propriedades geométricas das cônicas, e esta parte final trata das ferramentas para lidar com qualquer equação e qualquer reta que cruze a curva.

![Cônica com reta tangente e raios refletidos para o foco](images/conicas-avancado.svg)

A equação geral do segundo grau, $Ax^2+Bxy+Cy^2+Dx+Ey+F=0$, contém todas as cônicas e também os casos degenerados: um ponto, duas retas ou o conjunto vazio. Classificar essa equação, decidir se uma reta é secante, tangente ou externa e usar as propriedades reflexivas são as habilidades avançadas que fecham o tema e aparecem nas questões mais exigentes.

O fio condutor é o discriminante. Substituir a reta na cônica produz uma equação quadrática numa variável; o sinal do discriminante diz quantos pontos de interseção existem. Tangência, em particular, é o caso de discriminante zero: um único ponto comum, com multiplicidade dois. Essa ponte entre álgebra e geometria é a mesma que já usamos em circunferências, agora em toda a família.


## 2. Fundamentos Básicos

Sem o termo $xy$, a classificação é imediata pelos sinais de $A$ e $C$: mesmo sinal e $A\ne C$ indica elipse; $A=C$ indica circunferência; sinais opostos indicam hipérbole; um deles nulo indica parábola. Completar quadrados confirma a classificação e entrega centro, semieixos e focos. O termo $Bxy$, quando presente, indica eixos de simetria inclinados em relação aos eixos coordenados, caso de rotação que foge ao escopo usual da prova, mas cuja existência convém conhecer.

Os casos degenerados surgem quando, após completar quadrados, o segundo membro não acompanha o esperado: $\frac{x^2}{9}+\frac{y^2}{4}=0$ é só o ponto $(0,0)$; $\frac{x^2}{9}+\frac{y^2}{4}=-1$ é o conjunto vazio; $\frac{x^2}{9}-\frac{y^2}{4}=0$ são as duas retas $y=\pm\frac{2}{3}x$, exatamente as assíntotas da hipérbole correspondente. Reconhecer o degenerado evita anunciar uma elipse onde só há um ponto.

Para a interseção de uma reta com uma cônica, substitui-se a equação da reta na da curva. Se a reta é $y=mx+n$, a substituição gera uma quadrática em $x$: discriminante positivo, dois pontos; zero, tangência; negativo, nenhum ponto real. Reta vertical $x=k$ se trata substituindo diretamente e resolvendo em $y$. O método é mecânico e funciona para qualquer cônica, sem fórmula decorada.

As propriedades reflexivas são o coração das aplicações. Na parábola, raios paralelos ao eixo refletem para o foco, e raios do foco refletem paralelos ao eixo. Na elipse, um raio que sai de um foco reflete para o outro foco. Na hipérbole, um raio dirigido a um foco reflete como se viesse do outro. Em todos os casos, a reta tangente no ponto de incidência é a bissetriz do ângulo entre os raios focais.

Um refinamento importante é a equação da tangente num ponto conhecido da cônica. Para a elipse $\frac{x^2}{a^2}+\frac{y^2}{b^2}=1$, a tangente em $(x_0,y_0)$ é $\frac{xx_0}{a^2}+\frac{yy_0}{b^2}=1$; para a hipérbole, troca-se o sinal do segundo termo; para a parábola $y^2=4px$, a tangente é $yy_0=2p(x+x_0)$. Essas fórmulas, obtidas impondo discriminante zero, aceleram problemas de ótica e de reta tangente com ponto dado.


[[interactive:int-1]]

## 3. Aprofundamento Técnico e Mecanismos

Impor tangência é impor discriminante zero, e isso permite encontrar retas tangentes com inclinação dada ou o parâmetro que torna uma reta tangente. Por exemplo, as retas $y=x+n$ tangentes à parábola $y=x^2$ satisfazem $x^2-x-n=0$ com discriminante $1+4n=0$, logo $n=-\frac{1}{4}$ e o ponto de tangência é $\left(\frac{1}{2},\frac{1}{4}\right)$. O mesmo raciocínio vale para elipse e hipérbole, com contas um pouco maiores.

Numa hipérbole, uma reta paralela a uma assíntota corta a curva em um único ponto, mas não é tangente: a substituição degenera para uma equação linear, porque o coeficiente quadrático se anula. Esse é um caso especial que confunde quem só conta pontos: um ponto comum nem sempre é tangência. A distinção está em como a reta encontra a curva, e não apenas em quantos pontos têm em comum.

A localização por diferença de distâncias usa a hipérbole: se dois transmissores emitem sinais e a diferença dos tempos de chegada é conhecida, o receptor está sobre um ramo de hipérbole com focos nos transmissores. Com um terceiro transmissor, outro ramo cruza o primeiro e fixa a posição. É o princípio de sistemas de navegação por rádio e, em versão moderna, a ideia por trás de parte da geolocalização.

Também vale a leitura por excentricidade e diretriz que unifica a família: toda cônica é o conjunto dos pontos cuja distância a um foco é $e$ vezes a distância a uma diretriz. Com $e<1$, elipse; $e=1$, parábola; $e>1$, hipérbole. Essa definição única explica a escala da excentricidade e mostra que as três curvas são uma só ideia com um parâmetro variando, como os cortes do cone já sugeriam.

Também merece registro a interseção de duas cônicas, que pode ter até quatro pontos. Substituir uma equação na outra, ou subtrair as equações para eliminar termos quadráticos, reduz o sistema. Quando as duas são circunferências, a subtração entrega a reta radical, que passa pelos pontos de interseção; o mesmo truque funciona com elipses de mesmos coeficientes quadráticos.

Nas aplicações físicas, a precisão do foco é o ponto central: um receptor fora do foco de uma antena parabólica capta sinal enfraquecido, e um espelho elíptico mal posicionado perde a concentração entre focos. Por isso as questões de contexto pedem a posição do foco com unidades e referência claras, e a resposta deve declarar a partir de onde a distância foi medida.

Um problema avançado frequente é o da reta que passa por um ponto dado e é tangente à cônica: escreve-se a reta com inclinação desconhecida, substitui-se na cônica e impõe-se discriminante zero, obtendo uma equação quadrática na inclinação cujas soluções são as duas tangentes possíveis. Não esquecer de testar também a reta vertical pelo ponto, que a forma $y=mx+n$ não representa.


[[interactive:int-2]]

## 4. Como o ENEM Cobra e Pegadinhas

Nas questões avançadas, o ENEM mistura cônica com reta, com função quadrática ou com contexto físico: antena parabólica com receptor no foco, órbita elíptica com Sol num foco, espelho com propriedade reflexiva. A resolução pede traduzir o contexto para $a$, $c$, $p$ ou para a equação, e só então calcular. Quem começa pela fórmula sem montar o modelo costuma trocar foco com centro.

As pegadinhas incluem: anunciar elipse para uma equação degenerada de um ponto só; tratar reta paralela à assíntota como tangente; usar o discriminante da equação errada ao substituir a reta; e esquecer que a distância do Sol ao centro da órbita é $c$, não $a$, ao pedir a menor distância do planeta ao Sol, que é $a-c$. Cada distrator corresponde a uma dessas trocas.

Outra armadilha é a parábola dada como função: $y=ax^2+bx+c$ tem vértice em $x_v=-\frac{b}{2a}$ e parâmetro $p=\frac{1}{4a}$, com foco $\left(x_v,y_v+\frac{1}{4a}\right)$. Em problemas de antena ou de trajetória, é esse foco que a questão pede, e calculá-lo exige relacionar a forma de função com a forma geométrica $(x-h)^2=4p(y-k)$.

Como fechamento do tema, vale comparar as três cônicas numa tabela mental: definição focal, equação reduzida, relação entre parâmetros, excentricidade e propriedade reflexiva. Quem domina essa tabela reconhece qualquer cônica em segundos e escolhe a ferramenta certa, seja completar quadrados, discriminante ou propriedade focal, sem tentar todas ao mesmo tempo.

Também se cobram distâncias extremas entre ponto e cônica, resolvidas pela geometria dos focos e vértices antes de qualquer otimização algébrica. O ponto da elipse mais próximo de um foco é o vértice do mesmo lado, a distância $a-c$, e o mais distante é o vértice oposto, a $a+c$. Reconhecer esses extremos evita montar função distância e derivar sem necessidade.


## 5. Exemplo Resolvido Passo a Passo

Uma antena parabólica tem perfil $y=\frac{x^2}{8}$, com $x$ e $y$ em metros e vértice na origem. Onde deve ficar o receptor e qual é a profundidade da antena se o diâmetro da boca é $8$ metros? Passo um: reescrevemos como $x^2=8y$, comparando com $x^2=4py$; logo $4p=8$ e $p=2$. O foco é $(0,2)$, a dois metros do vértice, e é ali que o receptor concentra o sinal refletido.

Passo dois: a boca tem diâmetro $8$, portanto a borda está em $x=\pm4$. Substituindo, $y=\frac{16}{8}=2$ metros de profundidade. Curiosamente, a borda está na mesma altura do foco, o que confere com a propriedade da parábola: o ponto $(4,2)$ dista do foco $(0,2)$ exatamente $4$, e dista da diretriz $y=-2$ também $4$. A igualdade das distâncias valida o modelo e o cálculo.


[[interactive:int-3]]

## Pontos-chave

- Equação geral $Ax^2+Cy^2+Dx+Ey+F=0$: sinais de $A$ e $C$ classificam a cônica sem termo $xy$.
- Degeneradas: ponto, conjunto vazio ou par de retas, conforme o segundo membro após completar quadrados.
- Reta e cônica: substituir e olhar o discriminante; zero é tangência, com um ponto de multiplicidade dois.
- Reta paralela à assíntota da hipérbole corta num ponto só, mas não é tangente.
- Reflexão: parábola concentra no foco, elipse leva de um foco ao outro, hipérbole desvia entre focos.

## Fontes

- IEZZI, Gelson et al. Fundamentos de Matemática Elementar. São Paulo: Atual.
- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
