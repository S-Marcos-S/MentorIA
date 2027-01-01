# 14 - Ondulatória

## 1. Intuição e Cenário Real

Uma ambulância se aproxima com a sirene ligada. Enquanto ela vem em sua direção, o som parece mais agudo; no instante em que passa e começa a se afastar, o som fica mais grave, embora a sirene continue emitindo exatamente a mesma nota. Nada mudou na fonte. O que mudou foi o modo como as frentes de onda chegam ao seu ouvido. Esse fenômeno, o **efeito Doppler**, resume a ideia central da ondulatória: uma onda é um padrão que se propaga, e quase tudo o que percebemos depende de como esse padrão é gerado, do meio em que ele viaja e de como ele é recebido.

Pense também numa pedra lançada num lago. Os círculos se expandem, alcançam uma folha flutuante e fazem a folha subir e descer, mas a folha não viaja com os círculos até a margem. A perturbação se desloca; a matéria, em média, permanece onde estava. É por isso que dizemos que uma onda **transporta energia sem transportar matéria**. O mesmo vale para o som que atravessa o ar, para a luz que chega do Sol e para o sinal que o celular recebe: em todos esses casos, algo oscila e a oscilação se propaga, carregando energia e informação.

O mapa desta aula é um só: classificar as ondas, medir suas grandezas, estudar o som e reunir os fenômenos que o ENEM mais cobra, da reflexão ao efeito Doppler. Todas as questões do tema são variações dessas poucas ideias.

## 2. Fundamentos Básicos

Um **pulso** é uma perturbação isolada que se propaga, como um único empurrão numa corda. Uma **onda periódica** é uma sequência regular de pulsos, produzida por uma fonte que oscila de forma repetitiva. Na propagação, cada ponto do meio oscila em torno de sua posição de equilíbrio e transmite a perturbação ao ponto vizinho.

As ondas se classificam de dois modos independentes. Quanto à **natureza**, são **mecânicas**, quando exigem um meio material, como o som, as ondas numa corda e as ondas na superfície da água; ou **eletromagnéticas**, quando são oscilações de campos elétrico e magnético e se propagam também no vácuo, como a luz, as ondas de rádio, as micro-ondas, os raios X e os raios gama, estes últimos usados, por exemplo, em tratamentos contra o câncer. No vácuo, todas as ondas eletromagnéticas viajam com a mesma velocidade, aproximadamente $c = 3 \cdot 10^{8}\ \text{m/s}$.

Quanto à **forma**, ou direção de vibração, são **transversais**, quando a vibração é perpendicular à direção de propagação, como numa corda sacudida e em todas as ondas eletromagnéticas; ou **longitudinais**, quando a vibração é paralela à propagação, como no som no ar, feito de compressões e rarefações sucessivas. Ondas na superfície da água combinam movimentos e costumam ser tratadas, no nível escolar, como predominantemente transversais.

Quatro grandezas descrevem uma onda periódica. A **amplitude** é o afastamento máximo em relação ao equilíbrio e está ligada à energia transportada. O **comprimento de onda**, representado por $\lambda$, é a distância entre dois pontos consecutivos em mesma fase, como duas cristas vizinhas. O **período** $T$ é o tempo de uma oscilação completa. A **frequência** $f$ é o número de oscilações por segundo, medida em hertz, e é o inverso do período:

$$f = \frac{1}{T}$$

Em um período, a onda avança exatamente um comprimento de onda. Disso nasce a **equação fundamental da ondulatória**:

$$v = \lambda \cdot f$$

Guarde quem manda em cada grandeza: a **frequência é determinada pela fonte** e não muda quando a onda troca de meio; a **velocidade é determinada pelo meio**; e o comprimento de onda se ajusta, pois $\lambda = \dfrac{v}{f}$. Numa corda, a velocidade também depende da tração e da densidade linear, relação conhecida como **equação de Taylor**:

$$v = \sqrt{\frac{F}{\mu}}$$

[[interactive:int-1]]

## 3. Aprofundamento Técnico e Mecanismos

![Diagrama de ondulatória: crista, vale, amplitude e comprimento de onda, com interferência construtiva e destrutiva e efeito Doppler](images/ondulatoria.svg)

O **som** é uma onda mecânica longitudinal e, no ar a cerca de $20\ ^\circ\text{C}$, propaga-se a aproximadamente $340\ \text{m/s}$. Três qualidades o descrevem. A **altura** depende da frequência: frequência maior, som mais **agudo**, também chamado de som alto; frequência menor, som mais **grave**, ou baixo. A **intensidade** depende da amplitude e da energia que chega ao ouvido: é o que distingue um som forte de um som fraco. O **timbre** depende da forma da onda e dos harmônicos presentes, e é o que permite reconhecer instrumentos diferentes tocando a mesma nota com a mesma intensidade.

A intensidade sonora $I$ mede a potência que atravessa cada unidade de área, $I = \dfrac{P}{A}$. Como a energia de uma fonte pontual se espalha pela superfície de uma esfera, a intensidade cai com o quadrado da distância. O **nível de intensidade sonora**, em decibéis, compara a intensidade com a referência $I_0 = 10^{-12}\ \text{W/m}^2$:

$$\beta = 10 \cdot \log\left(\frac{I}{I_0}\right)$$

A escala é logarítmica: multiplicar a intensidade por dez soma $10\ \text{dB}$; dobrar a distância reduz a intensidade a um quarto e o nível em cerca de $6\ \text{dB}$.

Os fenômenos ondulatórios formam o coração das questões. Na **reflexão**, a onda retorna ao meio de origem; numa corda com extremidade fixa, o pulso refletido sofre **inversão de fase**, enquanto na extremidade livre não há inversão. Na **refração**, a onda muda de meio, sua velocidade e seu comprimento de onda mudam, mas a frequência permanece a da fonte. Na **difração**, a onda contorna obstáculos ou se espalha ao passar por uma abertura, efeito mais evidente quando o tamanho da abertura é comparável ao comprimento de onda; é por isso que ouvimos uma conversa atrás de uma porta entreaberta, mas não enxergamos quem fala, pois o comprimento de onda do som é da ordem de metros e o da luz visível é menor que um micrômetro.

Na **interferência**, duas ou mais ondas se superpõem. Se chegam em fase, com diferença de caminho igual a um número inteiro de comprimentos de onda, a interferência é **construtiva** e as amplitudes se somam. Se chegam em oposição de fase, com diferença de caminho igual a um número ímpar de meios comprimentos de onda, a interferência é **destrutiva** e as amplitudes se cancelam, princípio dos fones com cancelamento de ruído. Depois da superposição, cada onda segue seu caminho como se nada tivesse acontecido. Na **polarização**, apenas ondas transversais podem ter sua vibração restrita a um único plano, como acontece com a luz ao atravessar um filtro polarizador; o som, longitudinal, não pode ser polarizado. Na **ressonância**, um sistema oscila com amplitude crescente quando excitado em sua frequência natural, como um balanço empurrado no ritmo certo.

O **efeito Doppler** fecha o quadro: quando há movimento relativo entre fonte e observador, a frequência percebida difere da emitida. Na aproximação, as frentes de onda chegam mais juntas e o som parece mais agudo; no afastamento, chegam mais espaçadas e o som parece mais grave. Para o som, com $v$ sendo a velocidade do som no meio, $v_O$ a do observador e $v_F$ a da fonte:

$$f' = f \cdot \frac{v \pm v_O}{v \mp v_F}$$

Os sinais se escolhem pela situação: numerador maior e denominador menor aumentam a frequência percebida. O efeito também vale para a luz e para ondas de rádio, e é a base dos radares que medem a velocidade de veículos pelo sinal refletido.

[[interactive:int-2]]

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM raramente pede a fórmula isolada. Ele descreve uma situação, como um radar de trânsito, um fone que cancela ruído, uma ambulância, um instrumento musical ou um exame de ultrassom, e pergunta qual fenômeno explica o fato ou qual grandeza muda. O primeiro passo é sempre classificar: a onda é mecânica ou eletromagnética, transversal ou longitudinal? O segundo é perguntar o que permanece constante: trocou de meio, a frequência fica; mudou a fonte, a frequência muda; aproximou-se, a frequência percebida aumenta.

A pegadinha mais comum mistura **altura** e **intensidade**: som alto, no sentido físico, é som agudo, ligado à frequência, e não som forte, ligado à amplitude. A segunda é afirmar que, na refração, a frequência muda junto com a velocidade; quem muda é o comprimento de onda. A terceira é tratar a difração como propriedade só da luz ou só do som: ela ocorre com qualquer onda, mas sua intensidade depende da comparação entre abertura e comprimento de onda. A quarta é dizer que, na interferência destrutiva, a energia desaparece; ela se redistribui, e as ondas continuam após o encontro. A quinta é aplicar o efeito Doppler ao contrário: aproximação aumenta a frequência percebida, afastamento diminui, tanto para o som quanto para o sinal refletido num radar.

Nas contas curtas, confira as unidades antes de calcular: metros, hertz e metros por segundo.

[[interactive:int-3]]

## 5. Exemplo Resolvido Passo a Passo

Uma sirene emite um som de frequência $f = 612\ \text{Hz}$ enquanto a ambulância se aproxima de um observador parado a $34\ \text{m/s}$. A velocidade do som no ar é $340\ \text{m/s}$. Qual é a frequência percebida pelo observador?

Passo um: identifique o fenômeno. Há movimento relativo de aproximação entre fonte e observador, logo é efeito Doppler, e a frequência percebida deve ser maior que $612\ \text{Hz}$. Qualquer alternativa menor que isso já pode ser descartada.

Passo dois: monte a relação. O observador está parado, portanto $v_O = 0$. A fonte se aproxima, portanto o denominador é $v - v_F = 340 - 34 = 306\ \text{m/s}$.

Passo três: calcule.

$$f' = 612 \cdot \frac{340}{306} = 612 \cdot \frac{10}{9} = 680\ \text{Hz}$$

O observador ouve $680\ \text{Hz}$, mais agudo que o emitido. No afastamento à mesma velocidade, ouviria cerca de $556\ \text{Hz}$, mais grave. Decida primeiro se a frequência percebida sobe ou desce; só então faça a conta.

## Pontos-chave

- Onda transporta **energia sem transportar matéria**; a frequência é da fonte, a velocidade é do meio e $\lambda$ se ajusta por $v = \lambda \cdot f$.
- Mecânicas exigem meio material; eletromagnéticas propagam-se no vácuo a $3 \cdot 10^{8}\ \text{m/s}$ e são sempre transversais; o som no ar é mecânico e longitudinal.
- **Altura** liga-se à frequência, agudo ou grave; **intensidade** liga-se à amplitude e ao nível em decibéis; **timbre** distingue fontes com mesma nota.
- Reflexão em extremidade fixa inverte a fase; refração muda velocidade e $\lambda$, não a frequência; difração depende da abertura comparada a $\lambda$.
- Interferência construtiva soma amplitudes e a destrutiva cancela; polarização só ocorre em ondas transversais; ressonância é excitação na frequência natural.
- No efeito Doppler, aproximação aumenta a frequência percebida e afastamento diminui, para som, luz e sinais de radar.

## Fontes

- INEP. Matriz de Referência do ENEM: Ciências da Natureza e suas Tecnologias. Ministério da Educação.
- BRASIL. Base Nacional Comum Curricular. Ministério da Educação, 2018.
- HALLIDAY, David; RESNICK, Robert; WALKER, Jearl. Fundamentos de Física: Gravitação, Ondas e Termodinâmica. Rio de Janeiro: LTC.
- YOUNG, Hugh D.; FREEDMAN, Roger A. Física II: Termodinâmica e Ondas. São Paulo: Pearson.
- RAMALHO JÚNIOR, Francisco; FERRARO, Nicolau Gilberto; SOARES, Paulo Antônio de Toledo. Os Fundamentos da Física. São Paulo: Moderna.
