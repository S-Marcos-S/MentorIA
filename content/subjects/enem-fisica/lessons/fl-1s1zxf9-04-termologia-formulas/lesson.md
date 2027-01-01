# 18 - Termologia — Fórmulas Essenciais

## 1. Intuição e Cenário Real

Um termômetro marca trinta e sete graus, uma receita americana pede o forno a trezentos e cinquenta graus, um chuveiro elétrico promete aquecer a água em segundos e um copo de refrigerante esfria com algumas pedras de gelo. Todos esses casos falam da mesma grandeza física, a **temperatura**, e da mesma forma de energia em trânsito, o **calor**. A termologia organiza essas situações com um conjunto pequeno de fórmulas, e o ENEM cobra justamente a capacidade de escolher a fórmula certa para cada cenário, sem confundir leitura de temperatura com variação de temperatura, nem aquecimento com mudança de estado físico.

A intuição central é simples: temperatura mede o grau de agitação das partículas de um corpo, enquanto calor é energia que passa de um corpo mais quente para um mais frio por causa da diferença de temperatura. Quando um corpo recebe calor, três coisas podem acontecer: sua temperatura aumenta, ele muda de estado físico mantendo a temperatura, ou parte da energia escapa para o ambiente. Cada possibilidade tem uma equação própria, e misturar as três é a fonte da maioria dos erros em prova.

Pense no gelo dentro do refrigerante. Primeiro, o gelo derrete a zero grau Celsius, absorvendo energia sem esquentar. Só depois de derretido é que a água resultante começa a aquecer junto com o refrigerante, até tudo atingir a mesma temperatura, o **equilíbrio térmico**. Um único problema pode encadear essas etapas, e a estratégia vencedora é sempre a mesma: separar o processo em fases, aplicar a fórmula de cada fase e somar os resultados com atenção aos sinais.

## 2. Fundamentos Básicos

As três escalas cobradas são **Celsius**, **Fahrenheit** e **Kelvin**. Nos pontos fixos da água sob pressão normal, o gelo em fusão marca zero grau Celsius, trinta e dois graus Fahrenheit e duzentos e setenta e três kelvins, enquanto a água em ebulição marca cem graus Celsius, duzentos e doze graus Fahrenheit e trezentos e setenta e três kelvins. Como as escalas são lineares, a conversão entre leituras obedece a uma proporção única:

$$\frac{\theta_C}{5} = \frac{\theta_F - 32}{9} = \frac{T_K - 273}{5}$$

Dela saem as formas práticas $T_K = \theta_C + 273$ e $\theta_F = 1{,}8 \cdot \theta_C + 32$. A escala Kelvin é absoluta: seu zero, o **zero absoluto**, corresponde a menos duzentos e setenta e três graus Celsius, e não existem temperaturas negativas nela. Note que kelvin não leva o símbolo de grau.

Para **variações** de temperatura, a regra muda, porque os zeros das escalas desaparecem na subtração. Uma variação de um grau Celsius equivale a uma variação de um kelvin e de um vírgula oito grau Fahrenheit:

$$\frac{\Delta\theta_C}{5} = \frac{\Delta\theta_F}{9} = \frac{\Delta T_K}{5}$$

Assim, esquentar vinte graus Celsius significa esquentar vinte kelvins, mas trinta e seis graus Fahrenheit. Converter variação como se fosse leitura, somando trinta e dois indevidamente, é a pegadinha clássica desse tema.

Na **calorimetria**, duas fórmulas dominam. O **calor sensível** é a energia que muda a temperatura sem mudar o estado físico: $Q = m \cdot c \cdot \Delta\theta$, em que $m$ é a massa, $c$ é o **calor específico** da substância e $\Delta\theta$ é a variação de temperatura. O **calor latente** é a energia que muda o estado físico sem mudar a temperatura: $Q = m \cdot L$, em que $L$ é o calor latente da transformação, como a fusão do gelo, cerca de oitenta calorias por grama. A **capacidade térmica** de um corpo, $C = m \cdot c$, resume quanto calor ele precisa para variar um grau, e permite escrever $Q = C \cdot \Delta\theta$.

[[interactive:int-1]]

## 3. Aprofundamento Técnico e Mecanismos

![Mapa das fórmulas essenciais da termologia: escalas, calor sensível, calor latente e equilíbrio](images/termologia-formulas.svg)

O calor específico explica por que a água demora a esquentar e a esfriar: seu valor, uma caloria por grama e grau Celsius, é alto em comparação com o dos metais, em geral abaixo de zero vírgula duas caloria por grama e grau Celsius. É por isso que uma panela de metal esquenta rápido, mas a água dentro dela leva minutos, e é também por isso que regiões litorâneas têm clima mais ameno, pois o mar funciona como um enorme reservatório térmico. Nas contas do ENEM, a conversão entre caloria e joule costuma ser aproximada por $1\ \text{cal} \approx 4{,}2\ \text{J}$, valor que o enunciado normalmente fornece.

Quando dois ou mais corpos trocam calor dentro de um recipiente isolado, vale a conservação de energia: a soma algébrica dos calores trocados é nula, $\sum Q = 0$, com sinal positivo para quem recebe e negativo para quem cede. Essa é a equação do equilíbrio térmico, e ela resolve misturas de água quente e fria, metal aquecido mergulhado em água e até o caso com gelo, desde que se verifique antes se o gelo derrete por completo. Se a energia disponível não basta para derreter tudo, a temperatura final fica travada em zero grau, com gelo e água coexistindo.

A rapidez da troca também tem fórmula. Na **condução** através de uma parede, o **fluxo de calor** é dado pela lei de Fourier, $\Phi = \dfrac{k \cdot A \cdot \Delta\theta}{e}$, em que $k$ é a condutividade térmica do material, $A$ é a área, $\Delta\theta$ é a diferença de temperatura entre as faces e $e$ é a espessura. Parede mais grossa e material isolante, de $k$ pequeno, reduzem o fluxo, princípio de caixas térmicas, roupas de inverno e do isolamento de casas. Já a **potência térmica** de um aquecedor relaciona energia e tempo por $P = \dfrac{Q}{\Delta t}$, ligando a calorimetria à eletricidade do chuveiro e da chaleira elétrica.

Por fim, o aquecimento também muda dimensões. A **dilatação linear** de uma barra obedece a $\Delta L = L_0 \cdot \alpha \cdot \Delta\theta$, com $\alpha$ sendo o coeficiente de dilatação do material. Trilhos, pontes e fios recebem folgas justamente para acomodar essa variação, e a dilatação volumétrica de sólidos usa coeficiente próximo do triplo do linear. Em todos os casos, a variação de temperatura entra igual em Celsius e em kelvin, pois as duas escalas têm o mesmo tamanho de grau.

[[interactive:int-2]]

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM raramente pede a fórmula isolada; ele a esconde dentro de um contexto de chuveiro, panela de pressão, garrafa térmica, febre, receita ou clima. A primeira decisão é identificar o processo: há mudança de estado físico? Se sim, entra o calor latente; se a temperatura muda, entra o calor sensível; se há mistura em recipiente isolado, entra a soma dos calores igual a zero; se há tempo e aparelho elétrico, entra a potência. Problemas em duas etapas, como derreter o gelo e depois aquecer a água, devem ser resolvidos fase a fase, nunca com uma fórmula única.

As pegadinhas mais frequentes são bem conhecidas. A primeira é converter variação de temperatura somando trinta e dois, quando o correto é apenas multiplicar por um vírgula oito ao passar de Celsius para Fahrenheit. A segunda é usar massa em quilogramas com calor específico em calorias por grama, misturando unidades e errando por um fator de mil. A terceira é supor que todo o gelo derrete sem conferir o balanço de energia. A quarta é tratar calor como algo que o corpo possui, quando calor é energia em trânsito: o corpo possui energia interna, e o calor só existe durante a passagem. A quinta é esquecer o sinal negativo de quem cede calor, o que desloca a temperatura de equilíbrio para fora do intervalo entre as temperaturas iniciais, resultado fisicamente impossível e ótimo sinal de erro.

Um teste de sanidade fecha qualquer questão: a temperatura final de uma mistura deve estar entre a menor e a maior temperatura inicial; a energia calculada deve ter ordem de grandeza compatível com o aparelho citado; e aquecer um litro de água em cinquenta graus exige cerca de cinquenta mil calorias, referência útil para conferir contas. Quem aplica esses testes elimina alternativas absurdas antes mesmo de terminar o cálculo.

[[interactive:int-3]]

## 5. Exemplo Resolvido Passo a Passo

Uma chaleira elétrica de potência de setecentos watts aquece duzentos gramas de água de vinte para setenta graus Celsius. Admitindo que não há perdas e usando o calor específico da água igual a uma caloria por grama e grau Celsius, com uma caloria valendo quatro vírgula dois joules, quanto tempo dura o aquecimento?

O primeiro passo é reconhecer o processo: a água apenas esquenta, sem ferver, logo vale o calor sensível. A variação de temperatura é de cinquenta graus Celsius. Aplicando a fórmula, $Q = m \cdot c \cdot \Delta\theta = 200 \cdot 1 \cdot 50 = 10\,000\ \text{cal}$. O segundo passo é converter a unidade, porque a potência está em watts, isto é, joules por segundo: $Q = 10\,000 \cdot 4{,}2 = 42\,000\ \text{J}$. O terceiro passo usa a potência térmica, $P = \dfrac{Q}{\Delta t}$, isolando o tempo: $\Delta t = \dfrac{42\,000}{700} = 60\ \text{s}$. O aquecimento dura, portanto, um minuto.

Repare no roteiro: identificar o processo, escolher a fórmula, conferir as unidades e só então calcular. Se a pergunta fosse sobre derreter duzentos gramas de gelo a zero grau, a fórmula trocaria para o calor latente e o resultado seria dezesseis mil calorias, mais energia do que aquecer a mesma massa de água em cinquenta graus. Essa comparação mostra por que o gelo é tão eficiente para resfriar bebidas: a maior parte do resfriamento vem da fusão, não do aquecimento da água derretida.

## Pontos-chave

- Conversão de leitura: $T_K = \theta_C + 273$ e $\theta_F = 1{,}8 \cdot \theta_C + 32$; variação não soma trinta e dois.
- Calor sensível muda a temperatura: $Q = m \cdot c \cdot \Delta\theta$, com capacidade térmica $C = m \cdot c$.
- Calor latente muda o estado físico a temperatura constante: $Q = m \cdot L$.
- Em sistema isolado, a soma dos calores trocados é zero e a temperatura final fica entre as iniciais.
- Fluxo por condução cresce com área e diferença de temperatura e cai com a espessura; potência é energia dividida pelo tempo.

## Fontes

- INEP. Matriz de Referência do ENEM, Ciências da Natureza e suas Tecnologias.
- BRASIL. Ministério da Educação. Base Nacional Comum Curricular (BNCC), Ciências da Natureza.
- HEWITT, Paul G. Física Conceitual. Porto Alegre: Bookman.
- GASPAR, Alberto. Física. São Paulo: Ática.
- INMETRO. Sistema Internacional de Unidades (SI), tradução brasileira da publicação do BIPM.
