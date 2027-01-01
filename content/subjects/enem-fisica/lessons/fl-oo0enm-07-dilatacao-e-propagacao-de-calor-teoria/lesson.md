# 09 - Dilatação e Propagação de Calor

## 1. Intuição e Cenário Real

Numa tarde de verão, os trilhos de uma ferrovia ficam mais longos do que estavam pela manhã. Se não houvesse pequenas folgas entre os segmentos, o metal empurraria o vizinho e a via poderia entortar. O mesmo cuidado aparece nas juntas de dilatação de pontes e viadutos, nos fios da rede elétrica, que afrouxam no calor e esticam no frio, e na tampa metálica de um pote de vidro, que se solta com mais facilidade depois de aquecida em água morna.

Ao mesmo tempo, o calor que aquece esses corpos precisa chegar até eles. O Sol aquece a Terra atravessando o vácuo do espaço. A chama aquece a água da panela fazendo a própria água circular. E a colher de metal esquecida dentro da sopa quente esquenta até a ponta que está fora do líquido, sem que o metal se desloque. São três caminhos diferentes para a energia térmica viajar: **irradiação**, **convecção** e **condução**.

Esta aula junta os dois assuntos porque eles nascem da mesma ideia: a **temperatura** mede a agitação média das partículas de um corpo. Quando essa agitação aumenta, as partículas ocupam, em média, mais espaço, e o corpo **dilata**. E quando dois corpos em temperaturas diferentes se relacionam, a energia térmica flui espontaneamente do mais quente para o mais frio, até o **equilíbrio térmico**. Dominar dilatação e propagação de calor é dominar boa parte da termologia cobrada no ENEM, quase sempre em situações do cotidiano: conforto térmico, isolamento, garrafa térmica, brisas, roupas e materiais de construção.

## 2. Fundamentos Básicos

A **dilatação térmica** é a variação das dimensões de um corpo causada pela variação de sua temperatura. Ela depende de três fatores: a dimensão inicial do corpo, a variação de temperatura sofrida e o material de que ele é feito. Cada material tem um **coeficiente de dilatação**, que indica quanto ele dilata para cada grau de variação de temperatura. Em geral, os gases dilatam muito mais que os líquidos, e os líquidos, mais que os sólidos.

Quando interessa apenas o comprimento, como numa barra, num fio ou num trilho, fala-se em **dilatação linear**. O coeficiente correspondente é o **coeficiente de dilatação linear**, representado pela letra grega $\alpha$ e medido em $^{\circ}\mathrm{C}^{-1}$ ou $\mathrm{K}^{-1}$. O aço, por exemplo, tem $\alpha$ próximo de $12 \cdot 10^{-6}\ ^{\circ}\mathrm{C}^{-1}$: cada metro de aço alonga cerca de $0{,}012\ \mathrm{mm}$ por grau aquecido. Parece pouco, mas numa ponte de dezenas de metros, com variação de dezenas de graus, o efeito chega a centímetros.

Quando interessa a área, como numa chapa ou numa placa, usa-se a **dilatação superficial**, com coeficiente $\beta$. Quando interessa o volume, como num bloco, numa esfera ou num líquido, usa-se a **dilatação volumétrica**, com coeficiente $\gamma$. Para um mesmo sólido, valem as relações aproximadas $\beta = 2\alpha$ e $\gamma = 3\alpha$, porque a área envolve duas dimensões e o volume, três.

Na propagação de calor, a **condução** é a transferência de energia partícula a partícula, por contato e vibração, sem transporte de matéria. É o processo típico dos sólidos, sobretudo dos metais, que são bons **condutores térmicos**. Madeira, lã, isopor e ar parado são maus condutores, isto é, **isolantes térmicos**. A **convecção** ocorre em fluidos, líquidos e gases, com transporte de matéria: a porção aquecida dilata, fica menos densa e sobe, enquanto a porção fria, mais densa, desce, formando **correntes de convecção**. A **irradiação** é a transferência por **ondas eletromagnéticas**, principalmente o infravermelho, e é o único processo que dispensa meio material, acontecendo também no vácuo.

[[interactive:int-1]]

## 3. Aprofundamento Técnico e Mecanismos

As três dilatações seguem o mesmo padrão matemático: a variação da grandeza é proporcional à grandeza inicial, ao coeficiente do material e à variação de temperatura $\Delta T = T - T_0$. Para a dilatação linear:

$$\Delta L = L_0 \cdot \alpha \cdot \Delta T$$

em que $\Delta L$ é a variação do comprimento e $L_0$, o comprimento inicial. O comprimento final é $L = L_0 + \Delta L$. Analogamente, para a área e para o volume:

$$\Delta A = A_0 \cdot \beta \cdot \Delta T \qquad \text{e} \qquad \Delta V = V_0 \cdot \gamma \cdot \Delta T$$

com $\beta \cong 2\alpha$ e $\gamma \cong 3\alpha$ nos sólidos. Um detalhe clássico: um furo numa placa dilata como se fosse feito do próprio material da placa. Ao aquecer uma chapa com um orifício circular, o diâmetro do orifício **aumenta**, e não diminui, porque todas as distâncias entre pontos do material crescem na mesma proporção. É por isso que aquecer a porca ou a tampa metálica facilita desenroscá-la.

Nos líquidos, só faz sentido falar em dilatação volumétrica, e há uma complicação: o recipiente também dilata. O que se observa, por exemplo, na subida do nível num frasco, é a **dilatação aparente**, diferença entre a dilatação real do líquido e a dilatação do recipiente:

$$\Delta V_{\text{ap}} = \Delta V_{\text{real}} - \Delta V_{\text{rec}} \qquad \text{ou} \qquad \gamma_{\text{ap}} = \gamma_{\text{real}} - \gamma_{\text{rec}}$$

A água apresenta ainda a famosa **dilatação anômala**: entre $0\ ^{\circ}\mathrm{C}$ e $4\ ^{\circ}\mathrm{C}$, ela se contrai ao ser aquecida, atingindo a **densidade máxima** a $4\ ^{\circ}\mathrm{C}$. Por isso, num lago que congela, a água a $4\ ^{\circ}\mathrm{C}$ afunda e permanece no fundo, enquanto o gelo, menos denso, flutua na superfície e isola o restante, permitindo a vida aquática sob a camada congelada.

![Diagrama da dilatação térmica e dos três processos de propagação de calor: condução, convecção e irradiação](images/dilatacao-propagacao-calor.svg)

Para quantificar a condução, usa-se o **fluxo de calor** $\Phi$, que é a quantidade de calor $Q$ transferida por unidade de tempo: $\Phi = \dfrac{Q}{\Delta t}$, medido em watts. A **lei de Fourier** descreve esse fluxo através de uma barra ou parede de área de seção $A$, espessura ou comprimento $L$, cujas faces estão a temperaturas diferentes:

$$\Phi = \frac{k \cdot A \cdot \Delta T}{L}$$

em que $k$ é a **condutividade térmica** do material. O fluxo cresce com a área e com a diferença de temperatura, e diminui com a espessura. Metais têm $k$ alto; isolantes, $k$ baixo. Dobrar a espessura de uma parede, mantido o resto, reduz o fluxo à metade, princípio por trás de paredes duplas, janelas com vidro duplo e roupas grossas, que aprisionam camadas de ar parado, um excelente isolante.

A garrafa térmica reúne o combate aos três processos: as paredes espelhadas refletem a irradiação, o vácuo entre as paredes elimina condução e convecção, e a tampa isolante reduz as trocas pela boca. Já o ar-condicionado é instalado no alto da parede porque o ar frio, mais denso, desce e mistura o ambiente por convecção; o congelador fica na parte superior da geladeira pelo mesmo motivo. As brisas marítimas e terrestres também são convecção em grande escala, geradas pelo aquecimento desigual da terra e do mar ao longo do dia.

[[interactive:int-2]]

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM costuma apresentar uma situação concreta e pedir o processo de propagação predominante ou uma estimativa de dilatação. A primeira tarefa é identificar o mecanismo: há contato e material sólido, sem deslocamento de matéria? Condução. Há fluido circulando, com sobe e desce? Convecção. Há ondas eletromagnéticas, Sol, superfícies escuras ou claras, vácuo? Irradiação. Roupas escuras aquecem mais ao Sol porque absorvem mais radiação; superfícies claras e espelhadas refletem.

As pegadinhas mais frequentes são bem conhecidas. Primeira: confundir calor com temperatura, dizendo que um corpo **contém** calor; calor é energia em trânsito, por diferença de temperatura. Segunda: achar que o furo da placa encolhe ao aquecer; ele dilata como o material. Terceira: usar $\alpha$ onde o problema pede área ou volume, esquecendo de dobrar ou triplicar o coeficiente. Quarta: na dilatação de líquidos, ignorar o recipiente e tomar a dilatação aparente como real. Quinta: na lei de Fourier, inverter a relação com a espessura, imaginando que parede mais grossa conduz mais; ela conduz menos, pois $L$ está no denominador.

Também aparece a ideia de que o isolante **produz** calor ou **impede** totalmente a troca. O cobertor não aquece: ele reduz a perda do calor do corpo para o ambiente. O gelo numa caixa de isopor demora a derreter porque o fluxo de calor que entra é pequeno, e não porque o isopor gere frio. Da mesma forma, tocar metal e madeira à mesma temperatura gera sensações diferentes porque o metal conduz o calor da mão mais rapidamente, e não porque esteja mais frio.

[[interactive:int-3]]

## 5. Exemplo Resolvido Passo a Passo

Considere um trilho de aço com $L_0 = 20\ \mathrm{m}$ a $10\ ^{\circ}\mathrm{C}$. Num dia muito quente, sua temperatura chega a $50\ ^{\circ}\mathrm{C}$. Sendo $\alpha_{\text{aço}} = 12 \cdot 10^{-6}\ ^{\circ}\mathrm{C}^{-1}$, qual é o alongamento do trilho?

**Passo 1: variação de temperatura.** $\Delta T = 50 - 10 = 40\ ^{\circ}\mathrm{C}$.

**Passo 2: aplicar a dilatação linear.** Substituindo os valores na fórmula:

$$\Delta L = L_0 \cdot \alpha \cdot \Delta T = 20 \cdot 12 \cdot 10^{-6} \cdot 40 = 9\,600 \cdot 10^{-6}\ \mathrm{m} = 9{,}6 \cdot 10^{-3}\ \mathrm{m}$$

**Passo 3: interpretar.** O alongamento é de $9{,}6\ \mathrm{mm}$, quase um centímetro por trilho. Somando muitos segmentos sem folga, o empurrão acumulado entortaria a via, o que explica as juntas de dilatação. Repare no método: identificar a dimensão envolvida, escolher o coeficiente certo, calcular $\Delta T$ e só então substituir, conferindo a ordem de grandeza no fim. Se o problema pedisse a área de uma chapa do mesmo aço, o coeficiente seria $\beta = 2\alpha = 24 \cdot 10^{-6}\ ^{\circ}\mathrm{C}^{-1}$; se pedisse o volume de um bloco, $\gamma = 3\alpha = 36 \cdot 10^{-6}\ ^{\circ}\mathrm{C}^{-1}$.

## Pontos-chave

- Dilatação: $\Delta L = L_0 \cdot \alpha \cdot \Delta T$, $\Delta A = A_0 \cdot \beta \cdot \Delta T$ e $\Delta V = V_0 \cdot \gamma \cdot \Delta T$, com $\beta \cong 2\alpha$ e $\gamma \cong 3\alpha$ nos sólidos; o furo dilata como o material.
- Líquidos: a dilatação aparente é a real menos a do recipiente; a água tem densidade máxima a $4\ ^{\circ}\mathrm{C}$ e dilatação anômala entre $0\ ^{\circ}\mathrm{C}$ e $4\ ^{\circ}\mathrm{C}$.
- Condução transfere energia sem transporte de matéria; convecção, com circulação de fluido; irradiação, por ondas eletromagnéticas, inclusive no vácuo.
- Lei de Fourier: $\Phi = \dfrac{k \cdot A \cdot \Delta T}{L}$; maior área e maior diferença de temperatura aumentam o fluxo, maior espessura o diminui.
- Isolantes não produzem calor nem frio: apenas reduzem o fluxo de calor entre o corpo e o ambiente.

## Fontes

- BRASIL. Ministério da Educação. **Base Nacional Comum Curricular**. Brasília: MEC, 2018.
- HEWITT, Paul G. **Física Conceitual**. 12. ed. Porto Alegre: Bookman, 2015.
- HALLIDAY, David; RESNICK, Robert; WALKER, Jearl. **Fundamentos de Física: gravitação, ondas e termodinâmica**. 10. ed. Rio de Janeiro: LTC, 2016.
- GASPAR, Alberto. **Compreendendo a Física: ensino médio**. 3. ed. São Paulo: Ática, 2016.
