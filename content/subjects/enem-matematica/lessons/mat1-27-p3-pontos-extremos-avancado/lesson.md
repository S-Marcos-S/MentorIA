# 27.3 - Pontos Extremos da Função Quadrática: Avançado e Pegadinhas do ENEM

## 1. Intuição e Cenário Real

Uma fábrica calcula que o lucro mensal cresce até produzir trinta unidades e depois passa a cair, por causa de horas extras, desperdício e descontos para escoar o estoque. O modelo quadrático aponta o melhor ponto em trinta unidades. Mas a fábrica só tem capacidade para vinte e cinco. Qual é, então, o lucro máximo de verdade? Não é o valor do vértice, porque esse ponto não pode ser alcançado. É o lucro em vinte e cinco unidades, na ponta do intervalo permitido.

Essa é a ideia central desta parte avançada: **otimização com restrição de domínio**. Nas partes anteriores, o vértice da parábola entregava o valor máximo ou mínimo da função considerada em todos os números reais. No ENEM, porém, quase nunca a variável pode assumir qualquer valor. Tempo não é negativo, quantidade produzida tem limite de capacidade, preço tem teto de mercado, comprimento de um lado não pode passar do perímetro disponível e, muitas vezes, a resposta precisa ser um número inteiro de pessoas, peças ou dias.

O problema completo tem três perguntas, nesta ordem: onde fica o vértice? Ele pertence ao domínio viável? Se não, qual ponta do intervalo está mais perto dele e entrega o melhor valor permitido? Quem pula a segunda pergunta acerta a fórmula e erra a questão, entregando um ótimo impossível, que costuma estar entre as alternativas.

Também separe duas perguntas parecidas: **onde** o extremo acontece, valor da variável, como vinte e cinco unidades; e **qual** é o valor extremo, resultado da função, como o lucro. Metade das pegadinhas troca essas respostas.

## 2. Fundamentos Básicos

Para a função quadrática $f(x) = ax^2 + bx + c$, com $a \neq 0$, o vértice tem abscissa $x_v = -\dfrac{b}{2a}$ e ordenada $y_v = f(x_v) = -\dfrac{\Delta}{4a}$, em que $\Delta = b^2 - 4ac$. Se $a > 0$, a concavidade é para cima e o vértice é o ponto de mínimo global. Se $a < 0$, a concavidade é para baixo e o vértice é o ponto de máximo global. A palavra global importa: esse extremo vale para a parábola inteira, sem restrição alguma.

O comportamento ao redor do vértice decide os casos com restrição. Com concavidade para cima, a função decresce antes do vértice e cresce depois; com concavidade para baixo, o contrário. Em resumo: quanto mais perto do vértice, melhor o valor; quanto mais longe, pior. Essa frase resolve quase todos os casos de intervalo fechado.

Num intervalo fechado, os candidatos a extremo são poucos: o vértice, se ele estiver dentro do intervalo, e as duas pontas. Para achar o máximo e o mínimo da função no intervalo, basta avaliar a função nesses candidatos e comparar. Não há outro ponto escondido, porque entre o vértice e cada ponta a função é monótona, isto é, só sobe ou só desce, sem mudar de sentido no meio do caminho.

Três situações resumem o estudo. Vértice dentro do intervalo: ele entrega um extremo, e o outro fica na ponta mais distante dele. Vértice fora: a função é monótona no intervalo, o melhor valor fica na ponta mais próxima do vértice e o pior na mais distante. Vértice sobre uma ponta: os dois raciocínios coincidem.

## 3. Aprofundamento Técnico e Mecanismos

O primeiro mecanismo é ler o domínio viável no enunciado, antes de qualquer fórmula: capacidade de produção, tempo de observação, faixa de preços, quantidade mínima de contrato, limite físico de material. Às vezes a restrição nasce do contexto, como $x \geq 0$ para quantidade ou tempo, ou um lado de retângulo positivo e menor que o semiperímetro. Traduzir o contexto para um intervalo é metade da resolução.

O segundo mecanismo é a **monotonicidade no intervalo**. Quando o vértice está fora, não é preciso comparar valores às cegas: basta saber de que lado ele ficou. Se a concavidade é para baixo e o vértice está à direita do intervalo, a função ainda está subindo em todo o intervalo, logo o máximo está na ponta direita. Se o vértice está à esquerda, a função já está descendo, e o máximo está na ponta esquerda. Para concavidade para cima, o raciocínio é espelhado e entrega o mínimo na ponta mais próxima do vértice. Desenhar a parábola e marcar o intervalo no eixo horizontal torna essa leitura imediata.

![Diagrama de otimização com restrição: vértice dentro e fora do intervalo](images/pontos-extremos.webp)

O terceiro mecanismo é a restrição de **variável inteira**. Se a variável conta unidades, pessoas ou dias, e o vértice cai num valor não inteiro, o ótimo viável é um dos inteiros vizinhos do vértice. Como a parábola é simétrica em torno do eixo vertical que passa pelo vértice, vence o inteiro mais próximo dele; em caso de empate de distância, os dois entregam o mesmo valor. O erro clássico é arredondar o vértice para o inteiro mais próximo sem conferir se esse inteiro respeita as demais restrições, como um teto de capacidade.

O quarto mecanismo é a **forma canônica**, ao completar quadrados: $f(x) = a(x - x_v)^2 + y_v$. O extremo se lê sem fórmula, porque o termo ao quadrado é sempre maior ou igual a zero, e o desvio em relação ao ótimo cresce com o quadrado da distância até $x_v$. Ela resolve questões com parâmetro, como achar a constante para a qual o valor mínimo é um número dado.

O quinto mecanismo é a **imagem restrita**: os valores assumidos num intervalo vão do mínimo ao máximo nele, incluindo tudo entre eles, porque a parábola é contínua. Com vértice fora, a imagem vai de uma ponta à outra; com vértice dentro, um limite é o valor do vértice. Confundir imagem restrita com global é pegadinha frequente.

As relações centrais desta aula são:

$$x_v = -\frac{b}{2a}, \qquad y_v = -\frac{\Delta}{4a}, \qquad \Delta = b^2 - 4ac$$

$$f(x) = a(x - x_v)^2 + y_v$$

$$\text{extremos em } [m, n] \text{ ocorrem em } x_v \text{ (se } m \leq x_v \leq n \text{), em } m \text{ ou em } n$$

Antes de responder, confira se o ponto pertence ao domínio, se a pergunta pede o onde ou o quanto, e se a unidade combina com o pedido.

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM cobra pontos extremos em contextos de lucro, custo, área, altura e produção, quase sempre com restrição embutida no texto. A estratégia segura: montar a função, declarar o domínio viável, localizar o vértice, decidir se ele é viável e só então calcular o pedido.

Uma pegadinha frequente afirma que o valor ótimo é sempre o do vértice. Isso está errado: com domínio restrito, se o vértice está fora do intervalo, o ótimo fica numa das pontas, a mais próxima do vértice. O valor do vértice continua aparecendo entre as alternativas, calculado corretamente, mas correspondendo a uma situação impossível.

Outra pegadinha troca o onde pelo quanto: a questão pergunta quantas unidades maximizam o lucro e a alternativa tentadora traz o lucro máximo, ou o contrário. As duas respostas saem da mesma conta, e só a leitura do enunciado decide qual delas entregar. Sublinhar o que a pergunta pede, com a unidade esperada, elimina essa armadilha.

Outra pegadinha esconde a restrição no contexto: capacidade da máquina, estoque, tempo de observação, preço máximo aceito. Nenhuma frase traz a palavra domínio, mas todas limitam a variável. Se o vértice viola qualquer uma, descarte-o e use a ponta viável mais próxima.

Outra pegadinha envolve o extremo que ninguém pediu: num intervalo com vértice dentro, o máximo pode estar no vértice, mas o mínimo está numa ponta, e a questão pode perguntar justamente pelo mínimo. Avaliar os três candidatos, vértice e pontas, protege contra essa troca.

Por fim, há a pegadinha do sinal da concavidade: com $a > 0$ o vértice é mínimo, e o máximo num intervalo fechado está numa das pontas; com $a < 0$ acontece o inverso. Quem decora que vértice é máximo erra todas as questões de custo mínimo e de área mínima.

## 5. Exemplo Resolvido Passo a Passo

Uma empresa estima o lucro mensal, em reais, ao produzir e vender $x$ unidades de um produto por $L(x) = -2x^2 + 120x - 1000$. A capacidade instalada permite produzir no máximo vinte e cinco unidades por mês. Determine a quantidade que maximiza o lucro e o lucro máximo atingível.

Passo um: monte o domínio viável. A quantidade não pode ser negativa nem passar da capacidade, logo $0 \leq x \leq 25$, com $x$ inteiro.

Passo dois: localize o vértice. Como $a = -2 < 0$, a concavidade é para baixo e o vértice é o máximo global. A abscissa é $x_v = -\dfrac{120}{2 \cdot (-2)} = 30$. Sem restrição, o melhor seria produzir trinta unidades, com lucro $L(30) = -1800 + 3600 - 1000 = 800$ reais.

Passo três: confira a viabilidade. Trinta unidades passam da capacidade de vinte e cinco, portanto o vértice está fora do intervalo, à direita dele. Como a função ainda está crescendo em todo o intervalo permitido, o máximo viável está na ponta direita, a mais próxima do vértice.

Passo quatro: calcule o valor na ponta. $L(25) = -2 \cdot 625 + 120 \cdot 25 - 1000 = -1250 + 3000 - 1000 = 750$. A quantidade ótima viável é vinte e cinco unidades e o lucro máximo atingível é de setecentos e cinquenta reais, e não os oitocentos do vértice impossível.

A resposta completa traz o onde e o quanto, cada um com sua unidade. Se a capacidade fosse de trinta e cinco unidades, o vértice seria viável e a resposta voltaria a trinta unidades e oitocentos reais: a restrição, e só ela, mudou a resposta.

Síntese para revisão ativa: o vértice só manda se for viável; fora do intervalo, manda a ponta mais próxima; dentro, o outro extremo fica na ponta mais distante; variável inteira pede o vizinho mais próximo do vértice; onde e quanto são números diferentes. Explique cada frase com um exemplo próprio.

## Pontos-chave

- O vértice entrega o extremo global; com restrição de domínio, ele só vale se pertencer ao intervalo viável.
- Vértice fora do intervalo: a função é monótona no intervalo e o ótimo fica na ponta mais próxima do vértice.
- Vértice dentro do intervalo: um extremo é o vértice e o outro fica na ponta mais distante dele.
- Os únicos candidatos a extremo num intervalo fechado são o vértice e as duas pontas.
- Variável inteira: o ótimo é o inteiro vizinho mais próximo do vértice, respeitadas as demais restrições.
- Separe o onde, valor da variável, do quanto, valor da função, e confira a unidade pedida.

## Fontes

- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson et al. Fundamentos de Matemática Elementar. São Paulo: Atual.
- LIMA, Elon Lages et al. A Matemática do Ensino Médio. Rio de Janeiro: Sociedade Brasileira de Matemática.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
