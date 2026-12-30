# 2.2 - Noções Primitivas de Geometria Plana (Aprofundamento)

## 1. Intuição e Cenário Real

Um esquadro sobre a folha, os trilhos de um trem que nunca se encontram, duas ruas que se cruzam numa esquina e uma estrada desenhada exatamente sobre outra no mapa: são as posições relativas entre retas aparecendo no mundo real. Saber nomear cada caso, e contar quantos pontos duas retas têm em comum, é a habilidade que organiza desenhos técnicos, mapas e qualquer figura plana.

Na parte anterior, fixamos ponto, reta, plano e os postulados de existência e determinação. Agora aprofundamos: como um plano pode ser determinado de outras maneiras além de três pontos, o que acontece quando uma reta tem dois pontos num plano, como uma reta divide o plano em semiplanos e como comparar segmentos pelo comprimento. São as ferramentas que permitem falar de paralelismo, perpendicularidade e ponto médio com precisão.

O fio condutor é a contagem de pontos comuns. Duas retas distintas num plano ou não se encontram, ou se encontram uma única vez; retas com dois pontos comuns são a mesma reta. Dessa observação simples nasce toda a classificação das posições relativas.

![Diagrama com plano e reta, ilustrando posições relativas entre retas](images/posicoes-relativas.svg)

## 2. Fundamentos Básicos

O **postulado da inclusão** afirma que, se uma reta tem dois pontos distintos num plano, então a reta inteira está contida nesse plano. É ele que autoriza dizer que a reta $AB$ está no plano determinado por $A$, $B$ e um terceiro ponto. Sem esse postulado, uma reta poderia furar o plano em dois pontos e sair dele, o que a intuição rejeita. Como consequência, para uma reta estar contida num plano basta conferir dois de seus pontos, e uma reta não contida num plano o encontra em no máximo um ponto.

O plano pode ser determinado de quatro maneiras equivalentes: por três pontos não colineares; por uma reta e um ponto fora dela; por duas retas concorrentes; e por duas retas paralelas distintas. Em cada caso, os dados contêm, escondidos, três pontos não colineares, e o plano é único. É assim que uma porta com dobradiças, uma prateleira apoiada numa parede e dois trilhos definem planos no espaço.

Uma reta contida num plano o divide em duas regiões chamadas **semiplanos**, além da própria reta, que é a origem ou fronteira de ambos. Dois pontos do plano estão no mesmo semiplano quando o segmento que os liga não cruza a reta; estão em semiplanos opostos quando o segmento a cruza. A ideia de semiplano sustenta a noção de ângulo e, mais adiante, as desigualdades do plano cartesiano.

## 3. Aprofundamento Técnico e Mecanismos

Duas retas de um mesmo plano são **coplanares** e só podem estar em três posições. São **paralelas distintas** quando não têm ponto comum, como os trilhos de um trem, e escrevemos $r \parallel s$. São **concorrentes** quando têm exatamente um ponto comum, como duas ruas que se cruzam. São **coincidentes** quando têm todos os pontos comuns, ou seja, são a mesma reta com dois nomes. Repare que dois pontos comuns já forçam a coincidência, pelo postulado da determinação: por dois pontos passa uma única reta.

Entre as concorrentes, um caso merece nome próprio: as **perpendiculares**, que se cruzam formando ângulos retos, de $90^\circ$, como os lados de um esquadro, e escrevemos $r \perp s$. O **postulado das paralelas**, de Euclides, afirma que por um ponto fora de uma reta passa uma única reta paralela a ela. É esse postulado que garante, por exemplo, que retas paralelas a uma terceira são paralelas entre si e que os ângulos alternos formados por uma transversal são iguais.

Segmentos também se comparam: dois segmentos são **congruentes** quando têm o mesmo comprimento, e escrevemos $\overline{AB} \equiv \overline{CD}$. O **ponto médio** de um segmento é o ponto que o divide em dois segmentos congruentes; se $M$ é o ponto médio de $\overline{AB}$ e $AB = 14$ cm, então $AM = MB = 7$ cm. Segmentos sobre uma mesma reta são colineares, e segmentos com um extremo comum e sem outros pontos comuns são adjacentes, como dois pedaços vizinhos de uma régua.

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM, posições relativas aparecem em mapas de ruas, malhas quadriculadas, trilhos, cercas e projetos de construção. A questão costuma pedir quantas retas paralelas ou perpendiculares existem numa figura, ou usa o paralelismo para transportar ângulos e comprimentos de um lugar para outro do desenho. Reconhecer a posição certa é o primeiro passo da resolução.

A primeira pegadinha é chamar de paralelas retas que apenas não se cruzam no desenho: se o prolongamento as faz encontrar, são concorrentes. A segunda é esquecer as coincidentes ao contar pontos comuns: retas com dois pontos comuns não são concorrentes, são a mesma reta. A terceira é confundir perpendicular com qualquer cruzamento: perpendicular exige ângulo reto, e o quadradinho no desenho é a marca que o garante. A quarta é tratar ponto médio como qualquer ponto entre os extremos, quando ele precisa dividir o segmento em partes congruentes.

Também cai a determinação do plano em contexto espacial: uma mesa de quatro pernas balança porque o quarto pé pode não estar no plano dos outros três, enquanto o tripé nunca balança. E atenção ao vocabulário: retas que não são coplanares, no espaço, podem não se encontrar sem serem paralelas, caso das retas reversas, que a geometria plana não estuda, mas que o enunciado pode mencionar.

As posições relativas também se leem pelo número de soluções de um sistema, ponte com a geometria analítica. Representadas por equações, retas concorrentes correspondem a um sistema com uma única solução, que é o ponto comum; paralelas distintas, a um sistema sem solução; coincidentes, a um sistema com infinitas soluções. A classificação geométrica e a algébrica dizem a mesma coisa em linguagens diferentes, e o ENEM adora transitar entre elas, por exemplo ao falar de trajetórias que se cruzam ou de planos de telefonia cujos gráficos se encontram.

Outro aprofundamento útil é o das retas determinadas por pontos de uma malha. Numa grade de pontos, muitas retas passam por três ou mais pontos alinhados na horizontal, na vertical e nas diagonais, e a contagem ingênua de pares superconta bastante. O procedimento seguro é listar as direções possíveis, contar as retas de cada direção e somar, conferindo se alguma reta foi contada duas vezes. É o mesmo cuidado do desconto das repetições, aplicado a uma figura com muitos alinhamentos simultâneos.

## 5. Exemplo Resolvido Passo a Passo

Num plano, considere as retas $r$, $s$ e $t$, duas a duas distintas, com $r \parallel s$ e $t$ concorrente com $r$. O que se pode afirmar sobre a posição de $t$ em relação a $s$? E se, além disso, $t \perp r$?

Passo um: $t$ encontra $r$ num ponto $P$. Se $t$ fosse paralela a $s$, teríamos duas retas por $P$ paralelas a $s$, a saber, $r$ e $t$, o que contraria o postulado das paralelas, que garante unicidade. Logo, $t$ não é paralela a $s$ e, sendo coplanar com ela, é concorrente com $s$. Passo dois: se $t \perp r$, o ângulo entre $t$ e $r$ é reto; como $s$ é paralela a $r$, o ângulo correspondente entre $t$ e $s$ também é reto, ou seja, $t \perp s$.

O exemplo mostra o postulado das paralelas trabalhando: ele não é um detalhe decorativo, é a peça que permite transportar paralelismo e perpendicularidade pela figura. Quase toda a geometria dos ângulos em retas paralelas cortadas por transversal depende dele.

Por fim, convém registrar o vocabulário das retas no espaço, mesmo numa aula de geometria plana, porque ele aparece em enunciados de geometria espacial. Duas retas são coplanares quando existe um plano que contém ambas; nesse caso valem as posições já estudadas. Quando nenhum plano contém as duas, elas são reversas: não se encontram, não são paralelas e não formam ângulo reto no sentido usual, embora se possa medir o ângulo entre suas direções. A aresta superior de uma caixa e uma aresta lateral oposta ilustram bem o caso. Reconhecer a reversa evita aplicar, no espaço, conclusões que só valem no plano.

Um teste rápido de domínio do tema é classificar, sem desenhar, todos os pares de retas de uma figura conhecida, como as retas que contêm os lados de um retângulo: lados opostos são paralelos, lados vizinhos são perpendiculares e nenhum par é coincidente. Quem faz isso com segurança está pronto para ângulos formados por paralelas e transversal, o próximo passo natural.

Nesta parte, o foco foi o aprofundamento: inclusão, posições relativas entre retas e ponto médio.

## Pontos-chave

- Inclusão: dois pontos de uma reta num plano implicam a reta inteira contida no plano.
- Plano é determinado por três pontos não colineares, reta e ponto externo, duas concorrentes ou duas paralelas.
- Retas coplanares: paralelas distintas, concorrentes ou coincidentes, conforme os pontos comuns.
- Perpendiculares são concorrentes com ângulo reto; postulado das paralelas garante unicidade da paralela.
- Ponto médio divide o segmento em dois segmentos congruentes; reta divide o plano em dois semiplanos.

## Fontes

- DOLCE, Osvaldo; POMPEU, José Nicolau. Fundamentos de Matemática Elementar, volume 9: Geometria Plana. São Paulo: Atual.
- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
