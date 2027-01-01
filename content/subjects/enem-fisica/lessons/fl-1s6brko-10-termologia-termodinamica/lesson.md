# 11 - Termodinâmica

## 1. Intuição e Cenário Real

Um motor de automóvel, uma geladeira e uma usina termelétrica têm algo em comum: todos transformam energia segundo regras bem definidas. A **termodinâmica** é o ramo da física que estuda as relações entre calor, trabalho, temperatura e energia interna de um sistema.

Imagine o ar dentro de um cilindro com um pistão móvel, como no motor de um carro. Ao aquecer esse ar, as moléculas passam a se mover mais depressa, a pressão aumenta e o pistão é empurrado: parte da energia térmica virou movimento organizado, capaz de girar rodas. Se empurrarmos o pistão para dentro, comprimindo o ar rapidamente, ele esquenta, como percebe quem enche um pneu com bomba manual. A termodinâmica quantifica essas conversões e estabelece os limites que nenhuma máquina ultrapassa.

Três perguntas organizam a aula: o que acontece com a energia guardada em um sistema que recebe calor e realiza trabalho? É possível transformar todo o calor em trabalho útil? E por que certos processos só ocorrem em um sentido? As respostas são a primeira lei, a segunda lei com o ciclo de Carnot e a entropia.

## 2. Fundamentos Básicos

O **sistema** é a porção do Universo que escolhemos estudar, por exemplo o gás dentro do cilindro; tudo o que está fora é a **vizinhança**. O estado do gás é descrito por pressão, volume e temperatura, ligados, para um gás ideal, pela equação $p \cdot V = n \cdot R \cdot T$, com a temperatura sempre em kelvin.

A **energia interna** $U$ é a soma das energias microscópicas das partículas do sistema. Para um gás ideal, um resultado central simplifica tudo: a energia interna depende apenas da temperatura. Se a temperatura não muda, a energia interna não muda, ainda que pressão e volume variem. Para um gás ideal monoatômico, vale $U = \dfrac{3}{2} \cdot n \cdot R \cdot T$ e, portanto, $\Delta U = \dfrac{3}{2} \cdot n \cdot R \cdot \Delta T$.

**Calor** $Q$ é energia em trânsito entre sistema e vizinhança por causa de uma diferença de temperatura. Um corpo possui energia interna, não calor. **Trabalho** $W$ é a outra forma de transferir energia, quando uma força desloca a fronteira do sistema, como o pistão que se move. Para um gás que se expande ou se comprime, o trabalho é a área sob a curva em um diagrama pressão por volume; em uma transformação a pressão constante, $W = p \cdot \Delta V$.

A convenção de sinais adotada nos livros brasileiros e no ENEM é a seguinte: $Q$ é positivo quando o sistema recebe calor e negativo quando cede; $W$ é positivo quando o sistema realiza trabalho, isto é, quando o gás se expande, e negativo quando o trabalho é realizado sobre o sistema, na compressão.

Com isso, enuncia-se a **primeira lei da termodinâmica**, que é a conservação da energia aplicada aos sistemas térmicos:

$$\Delta U = Q - W$$

Se o gás recebe quinhentos joules de calor e realiza duzentos joules de trabalho, sua energia interna aumenta de trezentos joules. A energia não surge do nada: ela entra, sai ou fica guardada.

Quatro transformações particulares aparecem o tempo todo. Na **isotérmica**, a temperatura é constante, logo $\Delta U = 0$ e $Q = W$: todo o calor recebido vira trabalho. Na **isocórica** ou isovolumétrica, o volume é constante, o trabalho é nulo e $\Delta U = Q$: todo o calor recebido fica como energia interna. Na **isobárica**, a pressão é constante e $W = p \cdot \Delta V$. Na **adiabática**, não há troca de calor, $Q = 0$ e $\Delta U = -W$: se o gás se expande adiabaticamente, ele realiza trabalho à custa da própria energia interna e esfria; se é comprimido adiabaticamente, esquenta. É a expansão adiabática que resfria o gás de um spray, e a compressão adiabática que aquece o ar no motor a diesel.

[[interactive:int-1]]

## 3. Aprofundamento Técnico e Mecanismos

Uma **máquina térmica** é um dispositivo que opera em ciclos, convertendo calor em trabalho de forma contínua: o fluido de trabalho retorna periodicamente ao estado inicial. Em cada ciclo, a máquina retira uma quantidade de calor $Q_{1}$ de uma **fonte quente**, realiza trabalho $W$ e rejeita o restante, $Q_{2}$, para uma **fonte fria**. Como ao fim do ciclo o sistema voltou ao estado inicial, $\Delta U = 0$ e a primeira lei fornece $W = Q_{1} - Q_{2}$. O **rendimento** $\eta$ mede a fração do calor recebido que vira trabalho útil:

$$\eta = \frac{W}{Q_{1}} = 1 - \frac{Q_{2}}{Q_{1}}$$

Em um diagrama pressão por volume, o trabalho de um ciclo é a área delimitada pela curva fechada. Ciclo percorrido no sentido horário corresponde a trabalho líquido positivo, o de um motor; no sentido anti-horário, trabalho líquido negativo, o de um refrigerador, que consome trabalho para retirar calor da fonte fria e rejeitá-lo na fonte quente, contra o sentido espontâneo. Geladeiras e ar-condicionado são máquinas térmicas operando ao contrário.

![Esquema de máquina térmica entre fonte quente e fonte fria, com o ciclo de Carnot no diagrama pressão por volume](images/maquina-termica-carnot.svg)

A primeira lei permitiria uma máquina perfeita, com rendimento de cem por cento. A natureza, porém, proíbe. A **segunda lei da termodinâmica** afirma, no enunciado de Kelvin e Planck, que é impossível construir uma máquina térmica cíclica que converta integralmente em trabalho todo o calor retirado de uma fonte, sem rejeitar parte dele. No enunciado de Clausius, ela afirma que o calor não passa espontaneamente de um corpo frio para um corpo quente: para isso, é preciso consumir trabalho, como faz a geladeira. Os dois enunciados são equivalentes e expressam que certos processos têm sentido privilegiado, são **irreversíveis**.

Qual é, então, o maior rendimento possível? Em 1824, Sadi Carnot mostrou que existe um teto teórico, atingido apenas por uma máquina ideal e reversível que opera entre duas temperaturas. O **ciclo de Carnot** é formado por quatro etapas: expansão isotérmica em contato com a fonte quente, expansão adiabática até a temperatura da fonte fria, compressão isotérmica em contato com a fonte fria e compressão adiabática de volta ao estado inicial. Seu rendimento depende somente das temperaturas absolutas das fontes:

$$\eta_{\text{Carnot}} = 1 - \frac{T_{2}}{T_{1}}$$

com $T_{1}$ a temperatura da fonte quente e $T_{2}$ a da fonte fria, obrigatoriamente em kelvin. Nenhuma máquina real entre as mesmas fontes supera esse valor. Para aumentar o rendimento, eleva-se a temperatura da fonte quente ou reduz-se a da fria; cem por cento exigiria $T_{2} = 0\ \text{K}$, o zero absoluto inatingível.

A segunda lei ganha sua forma mais geral com a **entropia** $S$, grandeza que mede, em linguagem simples, o grau de dispersão da energia e o número de arranjos microscópicos compatíveis com o estado macroscópico. Para uma troca de calor reversível a temperatura constante, a variação de entropia é $\Delta S = \dfrac{Q_{\text{rev}}}{T}$, medida em joules por kelvin. A afirmação central é que, em qualquer processo real, a entropia total do sistema mais a da vizinhança nunca diminui: ela permanece constante apenas no limite ideal reversível e aumenta em todos os processos irreversíveis. É essa seta que explica por que o café esfria, mas nunca esquenta sozinho absorvendo calor do ar mais frio.

A **lei zero** afirma que corpos em equilíbrio térmico com um terceiro estão em equilíbrio entre si, fundamentando o conceito de temperatura e o termômetro. A **terceira lei** afirma que o zero absoluto não pode ser atingido por nenhum processo finito.

[[interactive:int-2]]

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM cobra termodinâmica em situações concretas: motores, geladeiras, usinas termelétricas, aquecedores solares e eficiência energética.

A pegadinha mais frequente é usar graus Celsius na fórmula de Carnot: as temperaturas devem estar em kelvin, somando duzentos e setenta e três a cada valor. A segunda é confundir calor com temperatura: calor é energia em trânsito, medida em joules; temperatura mede agitação média e pode até subir enquanto o sistema perde calor, se houver compressão intensa. A terceira é errar o sinal do trabalho: expansão significa trabalho positivo realizado pelo gás; compressão, trabalho negativo, realizado sobre o gás. A quarta é esquecer que, em um ciclo completo, $\Delta U = 0$, de modo que trabalho e calor líquido se igualam. A quinta é tratar rendimento como se pudesse chegar a cem por cento com tecnologia melhor: a segunda lei impõe um limite físico, não apenas tecnológico, e uma máquina anunciada com rendimento acima do de Carnot entre as mesmas fontes é impossível, por mais sofisticada que seja.

Também aparece a leitura de gráficos pressão por volume, cuja área interna é o trabalho, e questões sobre entropia e degradação de energia: ela se conserva, mas sua qualidade para realizar trabalho diminui.

[[interactive:int-3]]

## 5. Exemplo Resolvido Passo a Passo

Uma usina termelétrica opera entre uma fonte quente a $527\ ^\circ\text{C}$ e uma fonte fria a $27\ ^\circ\text{C}$. Em cada ciclo, ela retira $2{,}0 \times 10^{6}\ \text{J}$ de calor da fonte quente e realiza $6{,}0 \times 10^{5}\ \text{J}$ de trabalho. Pergunta-se o rendimento real da usina, o rendimento máximo teórico entre essas fontes e se seria possível, com melhorias tecnológicas, ela passar a realizar $1{,}4 \times 10^{6}\ \text{J}$ de trabalho por ciclo retirando o mesmo calor.

Primeiro, o rendimento real é a razão entre trabalho e calor recebido: $\eta = \dfrac{6{,}0 \times 10^{5}}{2{,}0 \times 10^{6}} = 0{,}30$, ou seja, trinta por cento. O calor rejeitado para a fonte fria é $Q_{2} = Q_{1} - W = 1{,}4 \times 10^{6}\ \text{J}$ por ciclo.

Segundo, convertem-se as temperaturas para kelvin: $T_{1} = 527 + 273 = 800\ \text{K}$ e $T_{2} = 27 + 273 = 300\ \text{K}$. O rendimento de Carnot é $\eta_{\text{Carnot}} = 1 - \dfrac{300}{800} = 1 - 0{,}375 = 0{,}625$, ou sessenta e dois vírgula cinco por cento.

Terceiro, o trabalho proposto corresponderia a um rendimento de $\dfrac{1{,}4 \times 10^{6}}{2{,}0 \times 10^{6}} = 0{,}70$, setenta por cento, acima do limite de Carnot de sessenta e dois vírgula cinco por cento. Logo, é impossível entre essas fontes, independentemente da tecnologia: seria preciso elevar a temperatura da fonte quente ou baixar a da fonte fria. Note que, se alguém usasse Celsius diretamente, obteria $1 - \dfrac{27}{527} \approx 0{,}95$, um teto falso de noventa e cinco por cento, e concluiria erradamente que a proposta é viável.

## Pontos-chave

- Primeira lei: $\Delta U = Q - W$, com $Q$ positivo ao receber calor e $W$ positivo na expansão; para gás ideal, $U$ depende só da temperatura.
- Transformações: isotérmica tem $\Delta U = 0$; isocórica tem $W = 0$; adiabática tem $Q = 0$; isobárica tem $W = p \cdot \Delta V$.
- Em um ciclo, $\Delta U = 0$, $W = Q_{1} - Q_{2}$ e o trabalho é a área do ciclo no diagrama pressão por volume.
- Segunda lei: nenhum motor cíclico converte todo o calor em trabalho; o teto é o rendimento de Carnot, $1 - T_{2}/T_{1}$, com temperaturas em kelvin.
- Entropia total nunca diminui em processos reais; energia se conserva, mas se degrada e se dispersa.

## Fontes

- BRASIL. Ministério da Educação. Base Nacional Comum Curricular. Brasília: MEC, 2018.
- INEP. Matriz de Referência do ENEM: Ciências da Natureza e suas Tecnologias. Brasília: Inep.
- HEWITT, Paul G. Física Conceitual. Porto Alegre: Bookman.
- YOUNG, Hugh D.; FREEDMAN, Roger A. Física II: Termodinâmica e Ondas. São Paulo: Pearson.
- TIPLER, Paul A.; MOSCA, Gene. Física para Cientistas e Engenheiros. Rio de Janeiro: LTC.
