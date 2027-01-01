# 07 - Fórmulas e Conceitos-Chave de Ciências da Natureza

## 1. Intuição e Cenário Real

Um velocímetro, a bateria do celular em miliampère-hora, a tampa metálica que afrouxa sob água quente e uma pilha num circuito parecem temas distantes. Todas perguntam quanto uma grandeza muda quando outra atua por certo tempo, ao longo de certa distância ou sob certa diferença de temperatura e de potencial.

Esta aula organiza as **fórmulas e os conceitos-chave** que mais retornam nas questões de Ciências da Natureza. O centro é a Física: MRUV, dilatação, termodinâmica, carga, corrente, campo, potencial e lei de Coulomb. Como o título promete Ciências da Natureza, entram as pontes com a Química: constante dos gases, mol e unidade de massa atômica. Contar moléculas por mol também serve à Biologia, ao ligar massa e número de entidades em processos vivos.

Para cada fórmula: identifique as grandezas, confira a unidade no Sistema Internacional, observe o sinal e só então substitua os números. Quem entende o que cada letra mede reconhece a mesma estrutura em contextos novos, como o ENEM costuma cobrar.

## 2. Fundamentos Básicos

O primeiro fundamento é distinguir **direção** de **sentido**. Direção é a linha ao longo da qual algo se move ou atua, como horizontal, vertical ou inclinada. Sentido é a orientação escolhida sobre essa linha, indicada pela ponta da seta: para a direita ou para a esquerda, para cima ou para baixo. Duas velocidades podem ter a mesma direção e sentidos opostos; o sinal positivo ou negativo registra essa escolha, e uma frenagem pode ter aceleração negativa.

O segundo fundamento é converter unidades antes de calcular. Para velocidade, $1\ \mathrm{m/s} = 3{,}6\ \mathrm{km/h}$: de metro por segundo para quilômetro por hora, multiplica-se por $3{,}6$; no caminho inverso, divide-se por $3{,}6$. Assim, $20\ \mathrm{m/s}$ correspondem a $72\ \mathrm{km/h}$, e $90\ \mathrm{km/h}$ correspondem a $25\ \mathrm{m/s}$. No Sistema Internacional, posição é em metro, tempo em segundo, velocidade em metro por segundo e aceleração em metro por segundo ao quadrado.

O terceiro fundamento trata das escalas de temperatura. A conversão entre Celsius e kelvin é $T_{\mathrm{K}} = \theta_{\mathrm{C}} + 273{,}15$, em que $T_{\mathrm{K}}$ é a temperatura absoluta, em kelvin, e $\theta_{\mathrm{C}}$ é a temperatura em grau Celsius. Nos exercícios escolares usa-se frequentemente $273$ no lugar de $273{,}15$. Uma **variação** tem o mesmo valor em kelvin e em grau Celsius. Já a variação em grau Fahrenheit obedece a $\Delta \theta_{\mathrm{F}} = 1{,}8 \cdot \Delta \theta_{\mathrm{C}}$, em que os deltas indicam variações, não temperaturas absolutas. Portanto, aquecer algo em $25\ ^{\circ}\mathrm{C}$ significa variar $25\ \mathrm{K}$ e $45\ ^{\circ}\mathrm{F}$.

Nas convenções escolares brasileiras, as **condições normais de temperatura e pressão**, as CNTP, correspondem a $0\ ^{\circ}\mathrm{C}$ e $1\ \mathrm{atm}$, enquanto as condições ambientes costumam ser tomadas como $25\ ^{\circ}\mathrm{C}$ e $1\ \mathrm{atm}$. A pressão de $1\ \mathrm{atm}$ vale aproximadamente $1{,}01 \cdot 10^{5}\ \mathrm{Pa}$, sendo o pascal a unidade de pressão no Sistema Internacional. O volume de um gás depende dessas referências.

[[interactive:int-1]]

## 3. Aprofundamento Técnico e Mecanismos

No **movimento retilíneo uniformemente variado**, o MRUV, a aceleração é constante. A função horária da velocidade é $$v = v_{0} + a \cdot t$$ em que $v$ e $v_{0}$ são as velocidades final e inicial, em metro por segundo, $a$ é a aceleração, em metro por segundo ao quadrado, e $t$ é o tempo, em segundo. A função horária da posição é $$s = s_{0} + v_{0} \cdot t + \frac{a \cdot t^{2}}{2}$$ em que $s$ e $s_{0}$ são as posições final e inicial, em metro. Sem o tempo, usa-se a equação de Torricelli, $$v^{2} = v_{0}^{2} + 2 \cdot a \cdot \Delta s$$ em que $\Delta s$ é o deslocamento, em metro.

A **dilatação térmica** é a mudança de dimensões com a temperatura. Na linear, $\Delta L = L_{0} \cdot \alpha \cdot \Delta \theta$: $\Delta L$ e $L_{0}$ são variação e comprimento inicial, em metro; $\alpha$ é o coeficiente linear, em inverso de kelvin; $\Delta \theta$ é a variação de temperatura, em kelvin. Na superficial, $$\Delta A = A_{0} \cdot \beta \cdot \Delta \theta$$ $\Delta A$ e $A_{0}$ são variação e área inicial, em metro quadrado; $\beta$, coeficiente superficial em inverso de kelvin, vale aproximadamente $2 \cdot \alpha$ em sólidos isotrópicos. Na volumétrica, $$\Delta V = V_{0} \cdot \gamma \cdot \Delta \theta$$ $\Delta V$ e $V_{0}$ são variação e volume inicial, em metro cúbico; $\gamma$, coeficiente volumétrico em inverso de kelvin, vale aproximadamente $3 \cdot \alpha$ nesses sólidos.

![Mapa das fórmulas-chave de movimento, calor, gases e eletricidade](images/formulas-ciencias-natureza.svg)

A **potência térmica** é $P = \frac{Q}{\Delta t}$: $P$ em watt, $Q$ é o calor, em joule, e $\Delta t$ é o tempo, em segundo. A primeira lei da termodinâmica conserva energia: $$\Delta U = Q - W$$ $\Delta U$ é a variação da energia interna, $Q$ o calor trocado e $W$ o trabalho, todos em joule. $Q$ é positivo ao receber calor e negativo ao perder; $W$ é positivo na expansão e negativo na compressão. $\Delta U$ positivo indica aumento da energia interna e, num gás ideal, da temperatura.

A ponte com a Química é a equação dos gases ideais, $$p \cdot V = n \cdot R \cdot T$$ $p$ é a pressão, em pascal; $V$, o volume, em metro cúbico; $n$, a quantidade de matéria, em mol; $T$, a temperatura absoluta, em kelvin; $R$, a constante universal dos gases, aproximadamente $8{,}31\ \mathrm{J/(mol \cdot K)}$ no Sistema Internacional ou $0{,}082\ \mathrm{atm \cdot L/(mol \cdot K)}$ com atmosfera e litro. Um mol contém aproximadamente $6{,}02 \cdot 10^{23}$ entidades, átomos ou moléculas: é a constante de Avogadro. A unidade de massa atômica vale $1\ \mathrm{u} \approx 1{,}66 \cdot 10^{-24}\ \mathrm{g}$, ou $1{,}66 \cdot 10^{-27}\ \mathrm{kg}$.

Na eletricidade, a **carga elementar**, módulo da carga do próton e do elétron, vale $e \approx 1{,}6 \cdot 10^{-19}\ \mathrm{C}$, sendo o coulomb a unidade de carga; a carga total é $Q = n \cdot e$, com $n$ cargas elementares em excesso ou falta. A corrente constante obedece a $$Q = i \cdot \Delta t$$ $Q$ em coulomb, $i$ é a corrente, em ampère, e $\Delta t$ o tempo, em segundo. Logo, $1\ \mathrm{Ah} = 3600\ \mathrm{C}$, conversão comum em baterias.

A lei de Coulomb dá o módulo da força entre cargas puntiformes: $$F_{\mathrm{e}} = k \cdot \frac{|Q| \cdot |q|}{d^{2}}$$ $F_{\mathrm{e}}$ em newton; $Q$ e $q$ em coulomb; $d$ é a distância, em metro; $k$ é a constante eletrostática do meio, em newton metro quadrado por coulomb quadrado, aproximadamente $9 \cdot 10^{9}\ \mathrm{N \cdot m^{2}/C^{2}}$ no vácuo. Mesmo sinal repele, sinais opostos atraem, ao longo da direção que une as cargas. A força sobre uma carga num campo é $F_{\mathrm{e}} = |q| \cdot E$, com $E$ em newton por coulomb, equivalente a volt por metro. Em campo uniforme, $|V_{A} - V_{B}| = E \cdot d$: $V_{A}$ e $V_{B}$ são potenciais, em volt, e $d$ é a distância ao longo do campo, em metro.

A energia potencial elétrica é $E_{\mathrm{p}} = q \cdot V$, em joule, com $q$ em coulomb e $V$ em volt. O trabalho da força elétrica de $A$ até $B$ é $$W_{AB} = q \cdot (V_{A} - V_{B})$$ em joule, com sinal conforme a carga e a mudança de potencial. Não confunda $E$ do campo com energia potencial: a unidade resolve a ambiguidade.

[[interactive:int-2]]

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM raramente pede só substituir números: apresenta um velocímetro, uma bateria, um trilho, um gás ou uma placa eletrizada e espera a relação adequada, unidades convertidas e sinal interpretado. A primeira leitura deve sublinhar dados, pedido e grandezas constantes. Se o tempo não aparece num problema de MRUV, Torricelli costuma ser o caminho; se a área de uma chapa é o foco, o coeficiente é o superficial, não o linear.

As pegadinhas mais frequentes são previsíveis. Converter quilômetro por hora para metro por segundo exige dividir por $3{,}6$, e não multiplicar. Variação de temperatura não recebe a soma de $273$: variar $10\ ^{\circ}\mathrm{C}$ é variar $10\ \mathrm{K}$. Na dilatação, usar $\alpha$ no lugar de $\beta$ ou de $\gamma$ reduz o resultado por um fator dois ou três. Na termodinâmica, trocar o sinal de $Q$ ou de $W$ inverte a conclusão sobre aquecer ou resfriar. Na lei de Coulomb, dobrar a distância divide a força por quatro, porque a distância aparece ao quadrado. Em baterias, ampère-hora não é corrente: é carga, e precisa ser convertido para coulomb quando o cálculo pede a unidade do Sistema Internacional.

O enunciado também mistura referências: nas CNTP, $273\ \mathrm{K}$; nas condições ambientes, $298\ \mathrm{K}$. Usar $25$ na equação dos gases é erro grave, pois sua temperatura é absoluta. E $R$ depende das unidades: $0{,}082$ com atmosfera e litro; $8{,}31$ no Sistema Internacional.

[[interactive:int-3]]

## 5. Exemplo Resolvido Passo a Passo

Um carro trafega a $72\ \mathrm{km/h}$ quando o motorista freia com aceleração constante de módulo $4\ \mathrm{m/s^{2}}$, até parar. Qual é a distância percorrida durante a frenagem e quanto tempo ela dura?

Primeiro, converta a velocidade para a unidade do Sistema Internacional: $72$ dividido por $3{,}6$ resulta em $20\ \mathrm{m/s}$, que é a velocidade inicial $v_{0}$. A velocidade final é zero, pois o carro para. Como a distância é pedida sem que o tempo seja dado, a equação de Torricelli é a escolha natural. Adotando como positivo o sentido inicial do movimento, a aceleração da frenagem é $a = -4\ \mathrm{m/s^{2}}$.

Substituindo em $v^{2} = v_{0}^{2} + 2 \cdot a \cdot \Delta s$, obtém-se $0 = 20^{2} + 2 \cdot (-4) \cdot \Delta s$, ou seja, $0 = 400 - 8 \cdot \Delta s$. Logo, $\Delta s = 400$ dividido por $8$, que vale $50\ \mathrm{m}$. Para o tempo, usa-se a função horária da velocidade: $0 = 20 - 4 \cdot t$, donde $t = 5\ \mathrm{s}$. A conferência fecha o raciocínio: com velocidade média de $10\ \mathrm{m/s}$ durante $5\ \mathrm{s}$, o carro percorre exatamente $50\ \mathrm{m}$. Esquecer a conversão e usar $72$ como metro por segundo daria distância incompatível com uma frenagem urbana.

## Pontos-chave

- Direção é a linha do movimento; sentido é a orientação sobre ela, registrada pelo sinal.
- No MRUV, velocidade e posição dependem do tempo, enquanto Torricelli relaciona velocidade e deslocamento sem o tempo.
- Dilatação superficial usa coeficiente aproximadamente igual ao dobro do linear, e a volumétrica, ao triplo.
- A primeira lei da termodinâmica conserva energia: variação da energia interna igual a calor menos trabalho, com sinais bem definidos.
- Carga, corrente, campo, potencial e lei de Coulomb se ligam pelas unidades coulomb, ampère, newton por coulomb e volt.

## Fontes

- Brasil. Ministério da Educação. Base Nacional Comum Curricular: Ciências da Natureza e suas Tecnologias no Ensino Médio.
- Instituto Nacional de Estudos e Pesquisas Educacionais Anísio Teixeira, INEP. Matriz de Referência do ENEM: Ciências da Natureza e suas Tecnologias.
- Halliday, David; Resnick, Robert; Walker, Jearl. Fundamentos de Física. Rio de Janeiro: LTC.
- Bureau International des Poids et Mesures. O Sistema Internacional de Unidades, SI.
- Atkins, Peter; Jones, Loretta. Princípios de Química: Questionando a Vida Moderna e o Meio Ambiente. Porto Alegre: Bookman.
