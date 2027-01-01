# 20 - Eletromagnetismo

## 1. Intuição e Cenário Real

Um ímã de geladeira segura um bilhete sem tocar em cola alguma, a bússola aponta para o norte no meio da mata, o carregador sem fio transfere energia através do ar e a luz do Sol atravessa o vazio até chegar aos seus olhos. Por trás dessas cenas tão diferentes existe uma única história: a do **eletromagnetismo**, a parte da Física que mostra que eletricidade e magnetismo são duas faces do mesmo fenômeno.

A virada aconteceu em etapas. Primeiro, percebeu-se que ímãs atraem ferro e que polos iguais se repelem, enquanto polos opostos se atraem. Depois, em 1820, Hans Christian Ørsted notou que uma corrente elétrica desviava a agulha de uma bússola: corrente gera magnetismo. Em 1831, Michael Faraday mostrou o caminho inverso: um campo magnético variável gera corrente elétrica. Décadas depois, Maxwell reuniu tudo em equações e previu as ondas eletromagnéticas, inclusive a luz.

No ENEM, o tema aparece ligado a tecnologia: geradores, transformadores, motores, ressonância magnética, antenas e espectro eletromagnético. Quatro ideias resolvem a maioria das questões: **campo magnético**, **força de Lorentz**, **indução de Faraday-Lenz** e **ondas eletromagnéticas**.

## 2. Fundamentos Básicos

Um **ímã** possui sempre dois **polos**, norte e sul, que são **inseparáveis**: ao partir um ímã ao meio, cada pedaço nasce com os dois polos, nunca surge um polo isolado. Polos de mesmo nome se repelem e polos de nomes diferentes se atraem. A **magnetita** é o ímã natural clássico; ímãs modernos usam ligas com neodímio, bário ou estrôncio.

Nem todo material responde igual ao magnetismo. Os **ferromagnéticos**, como ferro, níquel e cobalto, são fortemente atraídos e podem virar ímãs permanentes. Os **paramagnéticos** imantam-se fracamente no sentido do campo aplicado. Os **diamagnéticos** orientam-se em sentido contrário ao campo, com efeito muito fraco. Acima do **ponto Curie**, o ferromagnético perde a imantação, pois a agitação térmica desorganiza seus domínios.

O **campo magnético** é a região de influência ao redor de um ímã ou de uma corrente, representado pelo vetor $\vec{B}$, também chamado de vetor indução magnética, cuja unidade no Sistema Internacional é o **tesla**, símbolo T. As **linhas de campo** saem do polo norte e entram no polo sul fora do ímã, formando curvas fechadas; o vetor $\vec{B}$ é tangente a essas linhas em cada ponto, e linhas mais juntas indicam campo mais intenso.

A descoberta de Ørsted resume-se assim: **carga elétrica em movimento gera campo magnético**. Num fio reto e longo, as linhas de campo são circunferências ao redor do fio, e o sentido é dado pela **regra da mão direita**: o polegar aponta no sentido da corrente e os demais dedos curvados indicam o sentido das linhas de campo. Enrolando muitas espiras, obtemos o **solenoide**, de campo interno aproximadamente uniforme, como um ímã em barra.

[[interactive:int-1]]

## 3. Aprofundamento Técnico e Mecanismos

O módulo do campo gerado por um fio reto, a uma distância $r$ do fio, é

$$B = \frac{\mu_0 \cdot i}{2\pi \cdot r}$$

em que $i$ é a corrente e $\mu_0 = 4\pi \cdot 10^{-7}\ \mathrm{T \cdot m/A}$ é a permeabilidade magnética do vácuo. No centro de uma espira circular de raio $R$, vale $B = \frac{\mu_0 \cdot i}{2 \cdot R}$. Dentro de um solenoide longo com $N$ espiras, comprimento $L$ e permeabilidade $\mu$ do meio, o campo é

$$B = \frac{\mu \cdot N \cdot i}{L}$$

perpendicular ao plano das espiras. Mais corrente e espiras aumentam o campo; maior distância ou comprimento o enfraquecem.

Se corrente gera campo, campo também age sobre cargas. A **força magnética**, parte magnética da **força de Lorentz**, atua somente sobre **cargas em movimento** e é sempre **perpendicular** à velocidade $\vec{v}$ e ao campo $\vec{B}$. Seu módulo é

$$F = |q| \cdot v \cdot B \cdot \mathrm{sen}\,\theta$$

em que $\theta$ é o ângulo entre $\vec{v}$ e $\vec{B}$. Se a carga está em repouso ou se move paralelamente ao campo, a força é nula. O sentido é obtido pela regra da mão esquerda de Fleming para cargas positivas, invertendo-se para cargas negativas. Como a força é perpendicular ao deslocamento, ela **não realiza trabalho**: não altera o módulo da velocidade, apenas sua direção. Por isso, uma carga lançada perpendicularmente a um campo uniforme descreve **movimento circular uniforme**, com raio $R = \frac{m \cdot v}{|q| \cdot B}$, e uma carga lançada obliquamente descreve uma **hélice**, combinando avanço ao longo do campo com giro ao redor dele. Num fio, a soma dessas forças resulta em $F = B \cdot i \cdot L \cdot \mathrm{sen}\,\theta$, princípio dos motores e alto-falantes.

![Diagrama do eletromagnetismo: linhas de campo de um ímã, força de Lorentz, indução numa bobina e onda eletromagnética](images/eletromagnetismo.svg)

O caminho inverso é a **indução eletromagnética**. Define-se o **fluxo magnético** através de uma superfície de área $A$ como $\Phi = B \cdot A \cdot \cos\theta$, em que $\theta$ é o ângulo entre $\vec{B}$ e a normal à superfície; sua unidade é o weber, símbolo Wb. A **lei de Faraday** afirma que, havendo variação do fluxo através de um circuito, surge uma **força eletromotriz induzida** $\varepsilon$, dada em módulo por

$$|\varepsilon| = N \cdot \frac{|\Delta\Phi|}{\Delta t}$$

para uma bobina de $N$ espiras. Não basta o campo ser intenso: é a **variação** do fluxo que induz. Mover o ímã, girar a bobina ou mudar a corrente vizinha varia o fluxo. A **lei de Lenz** completa o quadro: a corrente induzida tem sentido tal que o campo que ela cria **se opõe à variação** do fluxo que a originou. Por isso aproximar um ímã de uma bobina exige esforço: ela repele o ímã que chega e atrai o que se afasta, convertendo trabalho mecânico em energia elétrica.

Dessas leis nascem duas máquinas fundamentais. O **gerador** gira uma bobina num campo magnético, ou gira ímãs ao redor de bobinas, produzindo força eletromotriz alternada, com valor máximo $\varepsilon_{\mathrm{máx}} = N \cdot B \cdot A \cdot \omega$, em que $\omega$ é a velocidade angular de rotação. Assim, queda-d'água, vento ou vapor viram eletricidade. O **transformador**, por sua vez, tem duas bobinas independentes, a **primária** e a **secundária**, enroladas num núcleo ferromagnético. A corrente alternada na primária cria fluxo variável no núcleo, que induz tensão na secundária segundo a razão de espiras:

$$\frac{U_s}{U_p} = \frac{N_s}{N_p}$$

Transformadores só funcionam com **corrente alternada**, pois corrente contínua produz fluxo constante e não induz tensão. Elevar a tensão na transmissão reduz a corrente e as perdas por efeito Joule; perto das casas, outro transformador a abaixa.

Maxwell deu o passo final: campo elétrico variável gera campo magnético, e campo magnético variável gera campo elétrico. Essa oscilação se propaga como **onda eletromagnética** transversal, com os campos perpendiculares entre si e à propagação, no vácuo a $c = 3{,}0 \cdot 10^{8}\ \mathrm{m/s}$, sem meio material. Vale a relação $c = \lambda \cdot f$ entre comprimento de onda e frequência. Ordenando as ondas por frequência crescente, temos ondas de rádio, micro-ondas, infravermelho, luz visível, ultravioleta, raios X e raios gama: é o **espectro eletromagnético**, em que maior frequência significa maior energia por fóton.

[[interactive:int-2]]

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM costuma apresentar o eletromagnetismo dentro de uma situação tecnológica e cobrar interpretação, não apenas substituição em fórmula. Em geradores e usinas, a chave é reconhecer a conversão de energia mecânica em elétrica pela variação de fluxo. Em transformadores, cobra-se a razão de espiras e a razão de elevar a tensão na transmissão para diminuir perdas. Em ondas, comparam-se faixas do espectro: raios X, infravermelho, micro-ondas e rádio.

As pegadinhas mais frequentes são conceituais. Primeira: campo magnético intenso e constante **não** induz corrente; sem variação de fluxo, não há força eletromotriz induzida, e é por isso que transformador não funciona com pilha. Segunda: a força magnética não acelera a carga no sentido de aumentar sua rapidez, pois é perpendicular à velocidade; ela curva a trajetória sem realizar trabalho. Terceira: carga em repouso ou movendo-se paralelamente ao campo não sofre força magnética, mesmo com campo fortíssimo. Quarta: a lei de Lenz opõe-se à **variação** do fluxo, não ao campo em si; se o fluxo está diminuindo, a corrente induzida tenta mantê-lo. Quinta: no espectro eletromagnético, todas as ondas têm a mesma velocidade no vácuo; o que muda é frequência, comprimento de onda e energia. Sexta: o norte da bússola é atraído pelo polo magnético sul da Terra, próximo ao norte geográfico.

Questões de proporcionalidade pedem olhar cada grandeza: dobrar espiras e corrente quadruplica o campo do solenoide, mas quadruplicar o comprimento devolve o valor original.

[[interactive:int-3]]

## 5. Exemplo Resolvido Passo a Passo

Uma bobina de $200$ espiras, de área $0{,}05\ \mathrm{m^2}$, está inicialmente perpendicular a um campo magnético uniforme de $0{,}40\ \mathrm{T}$. Em $0{,}20\ \mathrm{s}$, a bobina é girada até ficar paralela ao campo. Determine o módulo da força eletromotriz média induzida e explique o sentido da corrente pela lei de Lenz.

Primeiro, calculamos o fluxo inicial. Como a bobina está perpendicular ao campo, o ângulo entre $\vec{B}$ e a normal vale zero e $\cos 0^{\circ} = 1$: $\Phi_i = B \cdot A = 0{,}40 \cdot 0{,}05 = 0{,}020\ \mathrm{Wb}$. Ao final, com a bobina paralela ao campo, o ângulo vale $90^{\circ}$, o cosseno é nulo e $\Phi_f = 0$. A variação de fluxo em cada espira é, em módulo, $|\Delta\Phi| = 0{,}020\ \mathrm{Wb}$.

Aplicando a lei de Faraday, $|\varepsilon| = N \cdot \frac{|\Delta\Phi|}{\Delta t} = 200 \cdot \frac{0{,}020}{0{,}20} = 200 \cdot 0{,}10 = 20\ \mathrm{V}$. Se a resistência total do circuito fosse $10\ \Omega$, a corrente induzida média seria $i = \frac{\varepsilon}{R} = 2{,}0\ \mathrm{A}$.

Pela lei de Lenz, como o fluxo no sentido original está diminuindo, a corrente induzida circula no sentido de criar um campo no **mesmo** sentido do campo original, tentando compensar a perda de fluxo. A oposição é à variação, não ao campo: girando de volta, a corrente se inverteria, alternância que, no gerador, produz a corrente da tomada.

## Pontos-chave

- **Campo magnético**: linhas saem do norte e entram no sul fora do ímã; corrente elétrica gera campo, com sentido pela regra da mão direita, e no solenoide $B = \frac{\mu \cdot N \cdot i}{L}$.
- **Força de Lorentz**: $F = |q| \cdot v \cdot B \cdot \mathrm{sen}\,\theta$, perpendicular a $\vec{v}$ e a $\vec{B}$, nula para carga em repouso ou paralela ao campo, e incapaz de realizar trabalho.
- **Trajetórias**: lançamento perpendicular ao campo gera movimento circular de raio $R = \frac{m \cdot v}{|q| \cdot B}$; lançamento oblíquo gera movimento helicoidal.
- **Faraday-Lenz**: $|\varepsilon| = N \cdot \frac{|\Delta\Phi|}{\Delta t}$; só a variação de fluxo induz, e a corrente induzida se opõe a essa variação.
- **Geradores, transformadores e ondas**: gerador converte energia mecânica em elétrica; transformador exige corrente alternada e obedece a $\frac{U_s}{U_p} = \frac{N_s}{N_p}$; ondas eletromagnéticas propagam-se no vácuo a $c = \lambda \cdot f$.

## Fontes

- HALLIDAY, David; RESNICK, Robert; WALKER, Jearl. **Fundamentos de Física**, volume 3: Eletromagnetismo. Rio de Janeiro: LTC.
- YOUNG, Hugh D.; FREEDMAN, Roger A. **Física III: Eletromagnetismo**. São Paulo: Pearson.
- BRASIL. Ministério da Educação. **Base Nacional Comum Curricular (BNCC)**: Ciências da Natureza e suas Tecnologias, Ensino Médio. Brasília: MEC, 2018.
- INEP. **Matriz de Referência do ENEM**: Ciências da Natureza e suas Tecnologias. Brasília: Instituto Nacional de Estudos e Pesquisas Educacionais Anísio Teixeira.
- GREF. **Física 3: Eletromagnetismo**. São Paulo: Editora da Universidade de São Paulo.
