# 17.1 - Cilindros (Fundamentos)

## 1. Intuição e Cenário Real

Uma lata de refrigerante, uma caixa d'água, um cano, um rolo de papel e o tronco de uma árvore têm a mesma forma idealizada: o **cilindro**. Ele aparece sempre que um círculo é deslocado em linha reta, mantendo o mesmo tamanho do começo ao fim. É por isso que o cilindro é o sólido das embalagens e dos reservatórios: empilhar, transportar e medir a capacidade dele é simples, porque toda fatia horizontal é um círculo idêntico às bases.

A ideia central desta parte é enxergar o cilindro de dois jeitos complementares. Para o volume, ele é uma pilha de discos circulares: área da base multiplicada pela altura. Para a área, ele é uma folha enrolada: ao desenrolar a superfície lateral, surge um retângulo cuja base é o comprimento da circunferência. Quem guarda essas duas imagens nunca decora fórmula no escuro, porque cada fórmula vira a tradução de uma figura conhecida.

Também vamos nomear os elementos com precisão: bases, raio, altura, eixo e geratrizes. A maioria dos erros em prova não nasce da fórmula, e sim de trocar diâmetro por raio, altura por geratriz no cilindro oblíquo, ou área lateral por área total quando o recipiente é aberto. Nomear bem é metade da questão, e é esse cuidado que organiza tudo o que vem depois neste tema.

![Diagrama de um cilindro circular reto com raio da base e altura destacados](images/cilindros-fundamentos.svg)

## 2. Fundamentos Básicos

Considere dois planos paralelos e, em cada um deles, um círculo de mesmo raio $r$. Ligando os pontos correspondentes das duas circunferências por segmentos paralelos, obtemos um **cilindro circular**. Os dois círculos são as **bases**, a distância entre os planos é a **altura** $h$, a reta que passa pelos centros das bases é o **eixo**, e cada segmento que liga as circunferências é uma **geratriz**. Girando um retângulo em torno de um dos lados, geramos o mesmo sólido, por isso ele é um sólido de revolução.

Se o eixo é perpendicular aos planos das bases, o cilindro é **reto** e a geratriz tem o mesmo comprimento da altura, $g=h$. Se o eixo é inclinado, o cilindro é **oblíquo** e a geratriz é maior que a altura. Um caso especial importante é o **cilindro equilátero**, cilindro reto cuja altura é igual ao diâmetro da base, isto é, $h=2r$. Nas questões do ENEM, salvo aviso contrário, o cilindro é reto, mas a palavra oblíquo muda a relação entre geratriz e altura.

A planificação do cilindro reto separa a superfície em três peças: dois círculos de raio $r$ e um retângulo. O retângulo vem da superfície lateral desenrolada: um lado é a altura $h$ e o outro precisa dar a volta completa na base, logo mede o comprimento da circunferência, $2\pi r$. Daí saem as áreas: área de uma base $A_b=\pi r^{2}$, área lateral $A_l=2\pi r h$ e área total $A_t=2\pi r^{2}+2\pi r h=2\pi r(r+h)$, somando as duas bases com a lateral.

O volume segue a lógica do prisma: como toda seção paralela à base é um círculo de área $\pi r^{2}$, o volume é a área da base multiplicada pela altura, $V=\pi r^{2}h$. Repare que o raio entra ao quadrado e a altura entra uma única vez: dobrar a altura dobra o volume, mas dobrar o raio quadruplica o volume. Essa diferença de pesos entre $r$ e $h$ é a fonte de várias pegadinhas de comparação entre embalagens de mesmo material.

## 3. Aprofundamento Técnico e Mecanismos

Cortando o cilindro por um plano que contém o eixo, obtemos a **seção meridiana**: no cilindro reto, um retângulo de lados $2r$ e $h$. É esse retângulo que aparece quando o problema mostra o cilindro de frente, como uma silhueta. No cilindro equilátero, a seção meridiana é um quadrado, pois $h=2r$. Já o corte por um plano paralelo às bases, a **seção transversal**, é sempre um círculo congruente às bases, qualquer que seja a altura do corte.

As fórmulas se invertem com facilidade, e a prova adora o caminho de volta. Dado o volume e o raio, a altura é $h=\dfrac{V}{\pi r^{2}}$. Dada a área lateral e o raio, $h=\dfrac{A_l}{2\pi r}$. Dada a área total, usa-se a forma fatorada $A_t=2\pi r(r+h)$ para isolar $r+h$. Antes de substituir números, isole a incógnita na fórmula literal: isso evita refazer a conta e deixa claro se a resposta faz sentido em ordem de grandeza.

Recipientes reais nem sempre têm as duas bases. Uma lata fechada usa a área total completa; um copo aberto tem só uma base, com área $\pi r^{2}+2\pi r h$; um rótulo cobre apenas a superfície lateral, $2\pi r h$; um cano aberto nas duas pontas também é só lateral, por dentro e por fora se a espessura importar. Ler o enunciado procurando quais peças da planificação realmente existem é o passo que separa a fórmula certa da fórmula decorada.

Unidades merecem o mesmo cuidado. Área sai em unidade quadrada e volume em unidade cúbica, e capacidade se converte por $1\ \text{dm}^{3}=1\ \text{L}$ e $1\ \text{m}^{3}=1000\ \text{L}$. Quando a questão pede litros, calcule o volume em decímetros cúbicos ou converta no final, nunca no meio sem anotar. E quando o enunciado der o diâmetro, divida por dois antes de qualquer fórmula: usar o diâmetro como raio multiplica a área da base e o volume por quatro.

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM, o cilindro aparece em caixas d'água, latas, tanques, rolos compressores, velas e embalagens que precisam ser comparadas. O enunciado costuma dar o diâmetro, pedir a capacidade em litros, ou perguntar quanto material é gasto no rótulo ou na lata aberta. Muitas vezes há uma aproximação indicada para $\pi$, como $3$ ou $3{,}14$, e usá-la só no passo final, mantendo $\pi$ simbólico durante a conta, reduz erro de arredondamento e acelera o cancelamento.

As pegadinhas clássicas são quatro. Primeira: diâmetro no lugar do raio, erro que quadruplica o volume. Segunda: área total quando o objeto é aberto ou é só o rótulo. Terceira: confundir área com volume, respondendo em litros uma pergunta de material. Quarta: achar que dobrar todas as medidas dobra o volume, quando na verdade a área multiplica por quatro e o volume por oito, porque área depende do quadrado e volume do cubo da escala.

Outra armadilha frequente é a comparação de duas embalagens: uma lata alta e fina contra outra baixa e larga, com o mesmo material ou a mesma altura. Igualar as fórmulas e cancelar $\pi$ costuma resolver sem calcular cada volume separadamente. Se as alturas forem iguais, vence o maior raio, e vence ao quadrado. Se os raios forem iguais, o volume acompanha a altura proporcionalmente. Escrever a razão entre os volumes antes de substituir números deixa essa comparação transparente.

## 5. Exemplo Resolvido Passo a Passo

Uma lata cilíndrica fechada tem diâmetro de $6\ \text{cm}$ e altura de $10\ \text{cm}$. Calcule a área total e o volume, deixando a resposta em função de $\pi$. Primeiro passo: o raio é metade do diâmetro, $r=3\ \text{cm}$. Esse é o passo que a pegadinha espera que você esqueça, então ele vem antes de qualquer fórmula, com a unidade anotada ao lado do número.

Segundo passo: as áreas. A base vale $A_b=\pi\cdot 3^{2}=9\pi\ \text{cm}^{2}$ e a lateral vale $A_l=2\pi\cdot 3\cdot 10=60\pi\ \text{cm}^{2}$. Somando as duas bases com a lateral, $A_t=2\cdot 9\pi+60\pi=78\pi\ \text{cm}^{2}$, que confere com a forma fatorada $2\pi r(r+h)=2\pi\cdot 3\cdot 13=78\pi$. Terceiro passo: o volume é $V=\pi r^{2}h=\pi\cdot 9\cdot 10=90\pi\ \text{cm}^{3}$.

Se a questão pedisse a capacidade em mililitros com $\pi=3$, bastaria trocar no fim: $V=90\cdot 3=270\ \text{cm}^{3}=270\ \text{mL}$. Repare no roteiro completo: converter diâmetro em raio, escolher as peças da superfície que realmente existem, aplicar área da base vezes altura para o volume e só aproximar $\pi$ no último passo. Esse roteiro, repetido com calma, resolve a grande maioria das questões de cilindro do exame.

## Pontos-chave

- Cilindro circular: duas bases circulares iguais e paralelas ligadas por geratrizes; no reto, $g=h$.
- Planificação: dois círculos e um retângulo de lados $2\pi r$ e $h$.
- Áreas: $A_b=\pi r^{2}$, $A_l=2\pi r h$ e $A_t=2\pi r(r+h)$.
- Volume: $V=\pi r^{2}h$, área da base multiplicada pela altura.
- Equilátero: $h=2r$ e seção meridiana quadrada; seção transversal é círculo congruente à base.

## Fontes

- DOLCE, Osvaldo; POMPEO, José Nicolau. Fundamentos de Matemática Elementar, volume 10: Geometria Espacial. São Paulo: Atual.
- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson et al. Fundamentos de Matemática Elementar, volume 10: Geometria Espacial. São Paulo: Atual.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
