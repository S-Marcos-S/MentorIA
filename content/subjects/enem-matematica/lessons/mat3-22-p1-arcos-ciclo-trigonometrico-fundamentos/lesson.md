# 22.1 - Arcos e Ciclo Trigonométrico (Fundamentos)

## 1. Intuição e Cenário Real

Uma roda-gigante gira, um ponteiro de relógio avança, um atleta corre numa pista circular, a Terra completa mais uma volta em torno do Sol. Todos esses movimentos pedem uma linguagem para medir **arcos**: quanto se percorreu ao longo da circunferência e em que posição se parou. O grau, que divide a volta em $360$ partes, serve para a posição; o **radiano**, que compara o arco com o raio, serve para o comprimento percorrido. A trigonometria moderna nasce quando essas duas medidas se encontram no ciclo trigonométrico.

O triângulo retângulo só define seno e cosseno para ângulos agudos, entre $0^{\circ}$ e $90^{\circ}$. Mas a roda-gigante passa de $90^{\circ}$, completa voltas, gira no sentido contrário: precisamos de seno e cosseno para qualquer número real, positivo, negativo ou maior que uma volta. O **ciclo trigonométrico** é a máquina que faz essa extensão: uma circunferência de raio $1$ em que cada número real vira um ponto, e as coordenadas desse ponto são o cosseno e o seno do número.

Nesta parte apresentamos arco e ângulo central, as unidades grau e radiano e a conversão entre elas, o comprimento de um arco, a construção do ciclo trigonométrico com sua origem e seu sentido positivo, os quadrantes e a noção de arcos côngruos com a primeira determinação positiva. É o vocabulário mínimo para, na parte seguinte, ler seno, cosseno e tangente de qualquer arco diretamente no desenho.

![Diagrama do ciclo trigonométrico unitário com o ponto P de coordenadas cosseno e seno de θ](images/arcos-ciclo-trigonometrico-fundamentos.svg)

## 2. Fundamentos Básicos

Dois pontos sobre uma circunferência a dividem em dois **arcos**: o menor e o maior, salvo quando são diametralmente opostos e os arcos são semicircunferências iguais. A cada arco corresponde um **ângulo central**, com vértice no centro e lados passando pelos extremos do arco, e a medida do arco é definida como a medida desse ângulo. É importante separar medida angular de comprimento: um arco de $90^{\circ}$ numa circunferência de raio $10$ cm e outro de $90^{\circ}$ numa de raio $1$ m têm a mesma medida angular, mas comprimentos muito diferentes.

O **grau** divide a volta completa em $360$ partes iguais. O **radiano** é definido pelo comprimento: um arco de $1$ radiano é aquele cujo comprimento é igual ao raio da circunferência. Como a volta completa tem comprimento $2\pi r$, ela mede $2\pi$ radianos, e a meia-volta mede $\pi$ radianos. Daí a conversão fundamental, $180^{\circ}=\pi$ rad, e a regra de três que dela decorre: para passar de graus a radianos, multiplica-se por $\dfrac{\pi}{180}$; de radianos a graus, por $\dfrac{180}{\pi}$. Um radiano vale aproximadamente $57{,}3^{\circ}$.

O **comprimento de um arco** de ângulo central $\theta$, em radianos, numa circunferência de raio $r$ é $\ell=r\theta$. A fórmula é a própria definição de radiano rearranjada, e só vale com $\theta$ em radianos: com graus, é preciso converter antes. Ela governa correias, engrenagens, pistas de atletismo e o deslocamento de um ponto na borda de uma roda: conhecido o ângulo girado em radianos e o raio, o caminho percorrido sai de uma multiplicação. Em graus, a mesma conta vira $\ell=\dfrac{\pi r\theta}{180}$, com o fator de conversão embutido.

O **ciclo trigonométrico** é a circunferência de raio $1$ centrada na origem do plano cartesiano, com origem dos arcos no ponto $A=(1,0)$ e sentido positivo anti-horário. Cada número real $\theta$ corresponde ao ponto $P$ obtido percorrendo, a partir de $A$, um arco de comprimento $|\theta|$ sobre o ciclo, no sentido positivo se $\theta>0$ e no horário se $\theta<0$. Como o raio é $1$, o comprimento percorrido e a medida em radianos são o mesmo número, e é essa coincidência que torna o ciclo tão conveniente.

## 3. Aprofundamento Técnico e Mecanismos

Os eixos coordenados dividem o ciclo em quatro **quadrantes**, numerados no sentido anti-horário a partir do semieixo positivo das abscissas: o primeiro entre $0$ e $\dfrac{\pi}{2}$, o segundo entre $\dfrac{\pi}{2}$ e $\pi$, o terceiro entre $\pi$ e $\dfrac{3\pi}{2}$ e o quarto entre $\dfrac{3\pi}{2}$ e $2\pi$. Os pontos sobre os eixos são as fronteiras: $(1,0)$ para $0$, $(0,1)$ para $\dfrac{\pi}{2}$, $(-1,0)$ para $\pi$ e $(0,-1)$ para $\dfrac{3\pi}{2}$, e eles não pertencem a quadrante algum, detalhe que questões de classificação cobram com frequência.

Dois arcos são **côngruos** quando têm a mesma extremidade no ciclo, isto é, diferem por um número inteiro de voltas completas: $\alpha=\beta+2k\pi$ em radianos, ou $\alpha=\beta+360^{\circ}k$ em graus, com $k$ inteiro. Assim, $30^{\circ}$, $390^{\circ}$, $750^{\circ}$ e $-330^{\circ}$ são todos côngruos e apontam para o mesmo ponto do ciclo. A **primeira determinação positiva** de um arco é o seu representante entre $0$ e $360^{\circ}$, ou entre $0$ e $2\pi$ radianos, obtido retirando as voltas completas: é o resto da divisão por $360^{\circ}$, no caso dos graus.

Reduzir um arco à primeira volta é a operação básica de todo o tema. Para $1140^{\circ}$, dividimos por $360^{\circ}$: são $3$ voltas completas, $1080^{\circ}$, e restam $60^{\circ}$, que está no primeiro quadrante. Para arcos negativos, somamos voltas até cair no intervalo: $-150^{\circ}+360^{\circ}=210^{\circ}$, terceiro quadrante. Em radianos, o mesmo raciocínio com múltiplos de $2\pi$: $\dfrac{25\pi}{6}=4\pi+\dfrac{\pi}{6}$, duas voltas e mais $\dfrac{\pi}{6}$. Quem domina essa redução nunca se perde em arco grande.

A expressão geral dos arcos côngruos a um arco $\alpha$ é $\alpha+2k\pi$, com $k$ inteiro, e ela descreve uma família infinita de medidas com a mesma extremidade. Essa linguagem de famílias é a que depois resolve equações trigonométricas: em vez de listar infinitas soluções, escreve-se a família com o parâmetro $k$. Também é ela que expressa a periodicidade: seno e cosseno repetem os valores a cada volta completa, porque o ponto do ciclo volta ao mesmo lugar.

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM, arcos e ciclo aparecem em rodas, relógios, engrenagens, pistas circulares, fases da Lua e movimentos periódicos, além das questões diretas de conversão e de quadrante. A questão pode dar o comprimento percorrido por um ponto na borda de uma roda e pedir o ângulo girado, ou dar o ângulo em graus e pedir o comprimento do arco, testando se o candidato converte para radianos antes de usar $\ell=r\theta$. Unidade errada aqui não é detalhe: é a questão inteira.

Pegadinhas clássicas: usar $\ell=r\theta$ com $\theta$ em graus; tratar $\pi$ radianos como se fosse o número $3{,}14$ graus; reduzir arco negativo subtraindo voltas em vez de somar; classificar ponto sobre o eixo como pertencente a um quadrante; e confundir medida do arco com comprimento do arco, respondendo em graus o que foi pedido em centímetros. Outra é achar que arcos côngruos têm a mesma medida: eles têm a mesma extremidade, e as medidas diferem por voltas inteiras.

Também é comum a questão misturar voltas e frações de volta em linguagem comum: três voltas e um quarto, por exemplo, são $3\cdot 360^{\circ}+90^{\circ}=1170^{\circ}$, ou $\dfrac{13\pi}{2}$ radianos, com extremidade em $\dfrac{\pi}{2}$. Traduzir a linguagem do enunciado para a expressão $\alpha+2k\pi$ é metade da resolução. E atenção ao sentido: giro horário é arco negativo, e a extremidade de $-90^{\circ}$ é a mesma de $270^{\circ}$, no ponto $(0,-1)$ do ciclo.

## 5. Exemplo Resolvido Passo a Passo

Um ponto na borda de uma roda de raio $40$ cm percorre um arco de $300^{\circ}$. Qual é o comprimento percorrido, e em que quadrante do ciclo está a extremidade desse arco? Passo um: converter o ângulo para radianos, porque a fórmula do comprimento exige radianos: $300^{\circ}=300\cdot\dfrac{\pi}{180}=\dfrac{5\pi}{3}$ rad. Passo dois: aplicar $\ell=r\theta=40\cdot\dfrac{5\pi}{3}=\dfrac{200\pi}{3}$ cm, aproximadamente $209$ cm, pouco mais de dois metros de caminho sobre a borda da roda.

Passo três: localizar a extremidade. O arco de $300^{\circ}$ já está na primeira volta, entre $270^{\circ}$ e $360^{\circ}$, portanto no quarto quadrante do ciclo. Em radianos, $\dfrac{5\pi}{3}$ está entre $\dfrac{3\pi}{2}$ e $2\pi$, confirmando o quarto quadrante. Se o ponto continuasse girando mais uma volta completa, o arco seria $660^{\circ}$, côngruo a $300^{\circ}$, com a mesma extremidade e o comprimento acrescido da circunferência inteira, $80\pi$ cm.

Conferência de sanidade: a circunferência completa da roda mede $2\pi\cdot 40=80\pi\approx 251$ cm, e $300^{\circ}$ são cinco sextos de volta; cinco sextos de $251$ cm são aproximadamente $209$ cm, como calculado. Comparar o arco com a volta completa é o teste rápido que denuncia conversão esquecida: quem usa $\ell=r\theta$ com graus obteria $40\cdot 300=12000$ cm, um absurdo visível de imediato.

## Pontos-chave

- $180^{\circ}=\pi$ rad; graus para radianos multiplica por $\dfrac{\pi}{180}$, e o inverso por $\dfrac{180}{\pi}$.
- Comprimento de arco: $\ell=r\theta$, somente com $\theta$ em radianos.
- Ciclo trigonométrico: raio $1$, centro na origem, origem dos arcos em $(1,0)$, positivo anti-horário.
- Quadrantes numerados no sentido anti-horário; pontos sobre os eixos não pertencem a quadrante algum.
- Arcos côngruos diferem por voltas inteiras: $\alpha+2k\pi$, com $k$ inteiro.
- Primeira determinação positiva é o representante na primeira volta, resto da divisão por $360^{\circ}$ ou por $2\pi$.

## Fontes

- IEZZI, Gelson. Fundamentos de Matemática Elementar, volume 3: Trigonometria. São Paulo: Atual.
- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
