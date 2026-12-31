# 31.1 - Posições Relativas à Circunferência (Fundamentos)

## 1. Intuição e Cenário Real

Uma rua pode atravessar uma praça circular cortando-a em dois pontos, encostar nela num único ponto de tangência ou passar ao largo sem tocá-la. Essas três situações esgotam as posições de uma reta em relação a uma circunferência, e decidir em qual delas estamos é comparar uma única distância com o raio: a distância do centro até a reta.

O mesmo espírito vale para um ponto: dentro, sobre ou fora da curva, conforme sua distância ao centro seja menor, igual ou maior que o raio. Posições relativas são, no fundo, comparações de distâncias, e a geometria analítica transforma cada comparação numa conta curta com as fórmulas que já conhecemos de distância entre pontos e de ponto a reta.

![Diagrama de posições relativas à circunferência com os elementos principais da aula](images/posicoes-relativas-circunferencia-fundamentos.svg)

Nesta parte apresentamos a classificação de ponto e de reta em relação à circunferência, os dois métodos de decisão, geométrico pela distância e algébrico pelo discriminante do sistema, e a leitura dessas posições em contextos de ruas, cabos e alcance. É a base para achar interseções e tangentes nas partes seguintes deste tema.

## 2. Fundamentos Básicos

Um ponto $P$ é interior à circunferência de centro $C$ e raio $r$ quando $PC < r$, pertence a ela quando $PC = r$ e é exterior quando $PC > r$. Na prática, comparamos os quadrados para evitar a raiz: substituir $P$ na equação reduzida e comparar o resultado com $r^2$ decide a posição, e na forma geral o sinal da substituição faz o mesmo papel.

Uma reta é secante à circunferência quando a corta em dois pontos distintos, tangente quando tem exatamente um ponto comum, o ponto de tangência, e externa quando não tem ponto comum algum. Não há quarta possibilidade: uma reta e uma circunferência se encontram em zero, um ou dois pontos, nunca em três, porque o sistema das equações gera uma quadrática.

O método geométrico compara a distância $d$ do centro à reta com o raio: se $d < r$, a reta é secante; se $d = r$, tangente; se $d > r$, externa. A distância se calcula pela fórmula do módulo com a reta na forma geral, e a comparação final é uma única desigualdade entre dois números, o que torna esse o caminho mais rápido para classificar.

O método algébrico resolve o sistema formado pelas equações da reta e da circunferência, substituindo a variável isolada da reta na equação da curva. Surge uma equação de segundo grau cujo discriminante decide: positivo, duas soluções e reta secante; zero, solução dupla e tangente; negativo, nenhuma solução real e reta externa. É o caminho que também entrega os pontos de encontro.

[[interactive:int-1]]

## 3. Aprofundamento Técnico e Mecanismos

Os dois métodos dizem a mesma coisa em linguagens diferentes: o discriminante positivo corresponde à distância menor que o raio, e assim por diante. Para apenas classificar, o método da distância é mais curto; para encontrar os pontos de interseção ou de tangência, o sistema é necessário. Escolher conforme o que a questão pede economiza metade do trabalho em itens de classificação pura.

A reta tangente tem uma propriedade geométrica decisiva: ela é perpendicular ao raio traçado até o ponto de tangência. Isso significa que o segmento do centro ao ponto de tangência é exatamente a distância do centro à reta, e que qualquer outra reta pelo ponto de tangência cortaria a curva num segundo ponto. Essa perpendicularidade será a ferramenta para construir tangentes na próxima parte.

A reta secante determina uma corda, o segmento entre os dois pontos de interseção. A distância do centro à reta é a distância até o ponto médio dessa corda, e o triângulo formado por centro, ponto médio e uma extremidade da corda é retângulo, com hipotenusa igual ao raio. Daí sai o comprimento da corda em função de $r$ e de $d$, que calcularemos na parte de aprofundamento.

Posições em relação aos eixos são casos particulares imediatos: a circunferência cruza o eixo $x$ quando a distância do centro a ele, $|b|$, é menor que o raio, tangencia quando é igual e não alcança quando é maior. O mesmo vale para o eixo $y$ com $|a|$. Ler isso direto do centro e do raio dispensa resolver quadrática para saber se a curva encontra os eixos.

Também vale registrar o caso limite em que a reta passa pelo centro: a distância é zero, menor que qualquer raio positivo, e a reta é secante cortando a curva nas extremidades de um diâmetro. É a secante de corda máxima, e qualquer reta pelo centro tem esse comportamento, o que serve de teste rápido de sanidade para classificações feitas por conta.

[[interactive:int-2]]

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM, posições relativas aparecem em ruas que tangenciam praças, cabos que tocam rodas, trajetórias que entram ou não numa zona circular de alcance e antenas cuja cobertura uma estrada atravessa. A questão costuma dar centro, raio e equação da reta, pedindo a classificação ou o número de pontos comuns. Comparar a distância do centro à reta com o raio resolve o item.

As pegadinhas: comparar a distância com o diâmetro em vez do raio; esquecer o módulo na fórmula da distância e concluir com um valor negativo; e usar a reta na forma reduzida direto na fórmula, sem passar para a forma geral. Outra é afirmar tangência só porque a reta passa perto no desenho, sem a igualdade exata entre distância e raio que a tangência exige.

Também aparece a pergunta inversa: dado que a reta é tangente, descobrir um parâmetro da equação dela ou da circunferência. O caminho é impor a igualdade entre distância e raio e resolver a equação resultante, lembrando do módulo, que costuma gerar duas soluções correspondentes às tangentes dos dois lados. Perder uma solução é a armadilha clássica desse formato.

Em contextos de alcance, um ponto dentro do disco está coberto e um ponto sobre a borda está no limite da cobertura. A leitura correta da desigualdade, incluindo ou não a igualdade conforme o enunciado, decide itens de verdadeiro ou falso sobre quem está dentro da zona. Traduzir a frase para comparação de distância com o raio é o primeiro passo.

Um recurso visual de conferência é imaginar a reta se aproximando da circunferência: enquanto a distância ao centro supera o raio, nada acontece; no instante em que iguala o raio, nasce o ponto de tangência; aproximando mais, esse ponto se desdobra nos dois pontos da secante, que se afastam um do outro até o diâmetro. Essa imagem de transição contínua explica por que a tangência é o caso-limite entre externa e secante, e por que o discriminante passa pelo zero exatamente nela.

Quando a reta é dada por dois pontos, e não pela equação, o primeiro passo é montar sua equação geral para poder aplicar a fórmula da distância do centro a ela. Tentar classificar a posição medindo distâncias dos dois pontos dados até o centro não decide nada, pois pontos da reta podem estar fora da curva mesmo quando a reta a corta entre eles, e é a distância perpendicular que manda na classificação.

## 5. Exemplo Resolvido Passo a Passo

Determine a posição da reta $s: 3x + 4y - 25 = 0$ em relação à circunferência $(x - 1)^2 + (y - 2)^2 = 16$. Passo um: lemos o centro $C = (1, 2)$ e o raio $r = 4$ na forma reduzida, com os sinais do centro trocados em relação aos parênteses e a raiz extraída do lado direito da equação.

Passo dois: a distância do centro à reta, já na forma geral, é $d = \dfrac{|3 \cdot 1 + 4 \cdot 2 - 25|}{\sqrt{3^2 + 4^2}} = \dfrac{|3 + 8 - 25|}{5} = \dfrac{14}{5} = 2{,}8$. O módulo cuidou do sinal negativo do numerador, e o denominador é o comprimento do vetor normal $(3, 4)$, que vale $5$ pelo triângulo clássico.

Passo três: comparando, $d = 2{,}8 < 4 = r$, portanto a reta é secante à circunferência, cortando-a em dois pontos distintos e determinando uma corda. Se a distância fosse exatamente $4$, seria tangente, com um único ponto comum; se superasse $4$, seria externa, sem ponto algum em comum com a curva dada.

[[interactive:int-3]]

## Pontos-chave

- Ponto: $PC < r$ interior, $PC = r$ sobre a curva, $PC > r$ exterior.
- Reta secante: $d < r$, dois pontos comuns; tangente: $d = r$, um ponto; externa: $d > r$, nenhum.
- Método geométrico compara a distância do centro à reta com o raio.
- Método algébrico: discriminante positivo, zero ou negativo no sistema das equações.
- A tangente é perpendicular ao raio no ponto de tangência.

## Fontes

- IEZZI, Gelson. Fundamentos de Matemática Elementar, volume 7: Geometria Analítica. São Paulo: Atual.
- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- LIMA, Elon Lages. Coordenadas no Plano. Rio de Janeiro: Sociedade Brasileira de Matemática.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
