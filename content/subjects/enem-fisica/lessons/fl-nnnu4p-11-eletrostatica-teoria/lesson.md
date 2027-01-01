# 15 - Eletrostática

## 1. Intuição e Cenário Real

Um balão atritado no cabelo gruda na parede, uma blusa de lã estala ao ser retirada e, em dias secos, a maçaneta devolve um pequeno choque. Nada disso exige uma tomada: são cargas elétricas acumuladas em repouso, ou quase em repouso, interagindo à distância. A **eletrostática** é o ramo da Física que estuda essas cargas, as forças entre elas, o campo que criam no espaço, a energia associada às suas posições e os dispositivos que armazenam carga, os capacitores.

A intuição que organiza toda a aula é simples: carga elétrica não surge do nada nem desaparece. Ela é transferida, sobretudo por elétrons, e o saldo dessa transferência decide se um corpo fica positivo, negativo ou neutro. A partir daí, três perguntas guiam o estudo. Quanta carga um corpo tem? Que força essa carga exerce sobre outra? E quanta energia está guardada nessa configuração? Campo, potencial e capacitância são maneiras diferentes de responder a essas perguntas.

O ENEM apresenta a eletrostática em contextos concretos: para-raios, carro seguro na tempestade, pintura eletrostática e desfibrilador. Por trás deles estão os mesmos princípios desta aula.

## 2. Fundamentos Básicos

Toda matéria é formada por átomos, com **prótons** de carga positiva e **nêutrons** sem carga no núcleo, e **elétrons** de carga negativa ao redor. Próton e elétron têm cargas de mesmo módulo e sinais contrários. Esse módulo é a **carga elementar**, $e = 1{,}6 \cdot 10^{-19}\ \text{C}$, medida em **coulomb**, símbolo C. Um corpo neutro tem tantos prótons quanto elétrons. Se perde elétrons, fica **positivo**; se ganha elétrons, fica **negativo**. Como só se transferem elétrons inteiros, a carga de qualquer corpo é múltipla da carga elementar: $Q = n \cdot e$, em que $n$ é o número de elétrons em falta ou em excesso. Essa é a **quantização da carga**.

Nos **condutores**, como os metais, há elétrons livres que se movem com facilidade; nos **isolantes**, também chamados de **dielétricos**, as cargas ficam praticamente presas aos átomos. Cargas de mesmo sinal se **repelem** e cargas de sinais contrários se **atraem**. Em um sistema eletricamente isolado vale a **conservação da carga**: a soma algébrica das cargas permanece constante, ainda que elas mudem de corpo.

Há três processos clássicos de eletrização. No **atrito**, dois materiais diferentes são esfregados e elétrons passam de um para o outro; os corpos terminam com cargas de mesmo módulo e sinais opostos, e o sinal de cada um depende dos materiais envolvidos. No **contato**, um condutor eletrizado toca outro e a carga em excesso se redistribui; entre corpos idênticos, ela se divide igualmente, e os dois terminam com o mesmo sinal. Na **indução**, um corpo eletrizado, o **indutor**, é apenas aproximado de um condutor neutro, o **induzido**, e separa as cargas dele sem tocá-lo. Se o induzido for aterrado e o fio terra for cortado ainda com o indutor próximo, ele termina com carga de sinal contrário ao do indutor. A Terra é um reservatório imenso de elétrons, de potencial praticamente constante. Detecta-se eletrização com eletroscópios, como o **pêndulo eletrostático** e o de **folhas**.

[[interactive:int-1]]

## 3. Aprofundamento Técnico e Mecanismos

![Diagrama de eletrostática: linhas de campo de uma carga positiva para uma negativa e um capacitor de placas paralelas com cargas opostas](images/eletrostatica.svg)

A força entre duas cargas puntiformes é descrita pela **lei de Coulomb**: seu módulo é diretamente proporcional ao produto dos módulos das cargas e inversamente proporcional ao quadrado da distância entre elas.

$$F = \dfrac{k \cdot |Q_1| \cdot |Q_2|}{d^2}$$

No vácuo, a **constante eletrostática** vale aproximadamente $k = 9 \cdot 10^{9}\ \text{N} \cdot \text{m}^2/\text{C}^2$. A força atua ao longo da reta que une as cargas, é de atração para sinais contrários e de repulsão para sinais iguais, e forma um par de ação e reação: a força sobre a primeira carga tem o mesmo módulo da força sobre a segunda, mesmo que uma carga seja muito maior que a outra. Dobrar a distância reduz a força a um quarto, porque a dependência é com o quadrado da distância.

Para descrever a influência de uma carga sobre o espaço ao redor, define-se o **campo elétrico** em cada ponto como a força que uma carga de prova positiva sofreria ali, dividida pelo valor dessa carga: $\vec{E} = \dfrac{\vec{F}}{q}$. O campo é uma grandeza **vetorial**, medida em newton por coulomb. Para uma carga geradora puntiforme $Q$, seu módulo é $E = \dfrac{k \cdot |Q|}{d^2}$, com direção radial: aponta para fora da carga positiva e para dentro da carga negativa. As **linhas de campo** representam esse vetor em cada ponto: nascem nas cargas positivas, terminam nas negativas, nunca se cruzam e ficam mais juntas onde o campo é mais intenso. Com várias cargas, o campo resultante é a soma vetorial dos campos individuais.

A descrição energética usa o **potencial elétrico**, grandeza **escalar** medida em **volt**. Para uma carga puntiforme, $V = \dfrac{k \cdot Q}{d}$, com o sinal da própria carga: potencial positivo perto de carga positiva e negativo perto de carga negativa. A **diferença de potencial** entre dois pontos é $U = V_A - V_B$, e o trabalho da força elétrica ao levar uma carga $q$ de A até B é $\tau_{AB} = q \cdot (V_A - V_B)$, dependendo apenas dos pontos inicial e final, pois a força elétrica é conservativa. A **energia potencial elétrica** de duas cargas é $E_{pel} = \dfrac{k \cdot Q_1 \cdot Q_2}{d}$. Cargas positivas tendem a se deslocar espontaneamente do maior para o menor potencial; cargas negativas, do menor para o maior. Pontos de mesmo potencial formam as **superfícies equipotenciais**, sempre perpendiculares às linhas de campo. Num **campo uniforme**, como o entre placas paralelas próximas, vale $U = E \cdot d$.

Num condutor em **equilíbrio eletrostático**, as cargas em excesso se distribuem pela superfície, o campo no interior do material é nulo e todo o condutor está no mesmo potencial. É a **blindagem eletrostática**, o princípio da gaiola de Faraday, que protege o interior de um carro fechado. Nas regiões de menor raio de curvatura, as pontas, a densidade de carga e o campo são maiores: é o **poder das pontas**, que ajuda a explicar para-raios e descargas. Todo isolante tem um limite de campo acima do qual deixa de isolar: a **rigidez dielétrica**; quando o campo no ar a ultrapassa, ocorre a ruptura e salta a faísca ou o raio.

O **capacitor** é formado por dois condutores, as **armaduras**, separados por um isolante. Carregado, uma armadura fica com carga $+Q$ e a outra com $-Q$, de modo que a carga total é zero; chama-se carga do capacitor a carga da armadura positiva. A **capacitância** mede quanta carga ele armazena por unidade de diferença de potencial: $C = \dfrac{Q}{U}$, medida em **farad**, símbolo F. Num capacitor plano, a capacitância cresce com a área das placas, diminui com a distância entre elas e depende do dielétrico. A energia armazenada é $E = \dfrac{Q \cdot U}{2} = \dfrac{C \cdot U^2}{2}$. Na associação em **paralelo**, todos os capacitores têm a mesma diferença de potencial e as capacitâncias se somam. Na associação em **série**, todos têm a mesma carga e o inverso da capacitância equivalente é a soma dos inversos: $\dfrac{1}{C_{eq}} = \dfrac{1}{C_1} + \dfrac{1}{C_2}$.

[[interactive:int-2]]

## 4. Como o ENEM Cobra e Pegadinhas

O exame raramente pede conta longa. Prefere situações do cotidiano em que é preciso reconhecer o princípio: o balão na parede, o carro que protege do raio, a ponta que concentra descargas. Quando há cálculo, costuma ser proporcionalidade: força com distância dobrada, campo com carga triplicada, carga do capacitor com tensão alterada.

A primeira pegadinha é trocar campo e potencial. Campo é vetor, tem direção e sentido, e se soma vetorialmente; potencial é escalar, tem sinal, e se soma algebricamente. Um ponto pode ter campo nulo e potencial diferente de zero, e vice-versa. A segunda é esquecer o quadrado da distância na lei de Coulomb e no campo, tratando a variação como linear. A terceira é afirmar que o capacitor carregado tem carga total $Q$: a carga total é zero, pois as armaduras têm cargas opostas; $Q$ é a carga de uma só armadura. A quarta é inverter as associações: em série, a mesma carga e capacitância equivalente menor que a menor delas; em paralelo, a mesma diferença de potencial e capacitâncias somadas, ao contrário do que ocorre com resistores. A quinta é dizer que, na indução com aterramento, o corpo termina neutro ou com o mesmo sinal do indutor: cortado o fio terra com o indutor ainda próximo, o sinal final é o contrário. Por fim, cuidado com unidades: microcoulomb é $10^{-6}$ C e microfarad é $10^{-6}$ F; boa parte dos erros de conta nasce da conversão.

[[interactive:int-3]]

## 5. Exemplo Resolvido Passo a Passo

Considere duas cargas puntiformes no vácuo, $Q_1 = 2\ \mu\text{C}$ e $Q_2 = -3\ \mu\text{C}$, separadas por $d = 0{,}30\ \text{m}$. Queremos o módulo e o tipo da força entre elas. Passo um: os sinais são contrários, logo a força é de **atração**. Passo dois: converta as cargas, $Q_1 = 2 \cdot 10^{-6}\ \text{C}$ e $Q_2 = -3 \cdot 10^{-6}\ \text{C}$, e use o módulo na lei de Coulomb. Passo três: substitua, $F = \dfrac{9 \cdot 10^{9} \cdot 2 \cdot 10^{-6} \cdot 3 \cdot 10^{-6}}{(0{,}30)^2}$. O numerador vale $9 \cdot 10^{9} \cdot 6 \cdot 10^{-12} = 5{,}4 \cdot 10^{-2}$ e o denominador, $9 \cdot 10^{-2}$. Passo quatro: divida e obtenha $F = 0{,}60\ \text{N}$, de atração, exercida com o mesmo módulo sobre as duas cargas.

Agora, o campo e o potencial criados por uma carga de $4\ \mu\text{C}$ a $0{,}20\ \text{m}$ dela. O campo vale $E = \dfrac{9 \cdot 10^{9} \cdot 4 \cdot 10^{-6}}{(0{,}20)^2} = \dfrac{3{,}6 \cdot 10^{4}}{4 \cdot 10^{-2}} = 9 \cdot 10^{5}\ \text{N/C}$, apontando para fora, pois a carga é positiva. O potencial vale $V = \dfrac{9 \cdot 10^{9} \cdot 4 \cdot 10^{-6}}{0{,}20} = 1{,}8 \cdot 10^{5}\ \text{V}$. O campo cai com o quadrado da distância; o potencial, só com a distância.

Por fim, um capacitor de $10\ \mu\text{F}$ ligado a $12\ \text{V}$ armazena $Q = C \cdot U = 10 \cdot 10^{-6} \cdot 12 = 1{,}2 \cdot 10^{-4}\ \text{C}$ em cada armadura, com sinais opostos, e energia $E = \dfrac{C \cdot U^2}{2} = \dfrac{10 \cdot 10^{-6} \cdot 144}{2} = 7{,}2 \cdot 10^{-4}\ \text{J}$. É essa energia, liberada na descarga, que interessa em flashes e desfibriladores.

## Pontos-chave

- A carga é quantizada, $Q = n \cdot e$, e se conserva: eletrizar é transferir elétrons, nunca criar carga.
- Atrito gera sinais opostos; contato entre idênticos divide a carga com o mesmo sinal; indução com aterramento termina com sinal contrário ao do indutor.
- Lei de Coulomb e campo caem com o quadrado da distância; potencial cai apenas com a distância.
- Campo elétrico é vetor e nasce nas cargas positivas; potencial é escalar e tem o sinal da carga geradora.
- Capacitor tem carga total zero, $C = Q/U$ e energia $E = C \cdot U^2/2$; em série, mesma carga; em paralelo, mesma diferença de potencial.

## Fontes

- HALLIDAY, David; RESNICK, Robert; WALKER, Jearl. Fundamentos de Física: Eletromagnetismo. Rio de Janeiro: LTC.
- HEWITT, Paul G. Física Conceitual. Porto Alegre: Bookman.
- GASPAR, Alberto. Física: Eletromagnetismo e Física Moderna. São Paulo: Ática.
- INEP. Matriz de Referência do ENEM: Ciências da Natureza e suas Tecnologias. Ministério da Educação.
- BRASIL. Base Nacional Comum Curricular. Ministério da Educação.
