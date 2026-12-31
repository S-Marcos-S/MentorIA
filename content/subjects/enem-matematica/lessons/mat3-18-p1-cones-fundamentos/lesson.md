# 18.1 - Cones (Fundamentos)

## 1. Intuição e Cenário Real

Casquinha de sorvete, chapéu de festa, funil, cone de trânsito, pilha de areia e o telhado de uma torre têm a mesma forma idealizada: o **cone**. Ele nasce quando um círculo é ligado a um único ponto fora do seu plano, como uma tenda de circo esticada a partir do mastro central. Girando um triângulo retângulo em torno de um dos catetos, geramos exatamente esse sólido, e é essa rotação que explica todos os seus elementos.

A ideia central desta parte é o triângulo retângulo escondido dentro do cone. Raio da base, altura e geratriz formam esse triângulo, e quase toda questão começa achando a medida que falta nele. A segunda ideia é a planificação: desenrolando a superfície lateral, surge um setor circular, e é dele que sai a área lateral. A terceira é o volume, exatamente um terço do cilindro de mesma base e mesma altura.

Nomear os elementos com precisão evita os erros mais comuns: usar a altura no lugar da geratriz na área lateral, usar o diâmetro no lugar do raio, e esquecer o fator um terço no volume. Cone é o sólido em que cada fórmula usa uma medida diferente, e a prova explora exatamente essa troca. Quem desenha o triângulo interno e marca cada medida antes de calcular, desarma a questão logo no início.

![Diagrama de um cone circular reto com raio, altura e geratriz destacados](images/cones-fundamentos.svg)

## 2. Fundamentos Básicos

Considere um círculo de centro $O$ e raio $r$ num plano e um ponto $V$, o **vértice**, fora desse plano. O **cone circular** é a reunião de todos os segmentos que ligam $V$ aos pontos do círculo. O círculo é a **base**, a distância de $V$ ao plano da base é a **altura** $h$, cada segmento de $V$ até a circunferência da base é uma **geratriz** $g$, e a reta $VO$ é o **eixo** do cone.

Se o eixo é perpendicular ao plano da base, o cone é **reto**, ou de revolução, e todas as geratrizes têm o mesmo comprimento. Nesse caso, raio, altura e geratriz formam um triângulo retângulo, com a geratriz como hipotenusa: $g^{2}=r^{2}+h^{2}$. Se o eixo é inclinado, o cone é **oblíquo** e as geratrizes têm comprimentos diferentes. O **cone equilátero** é o cone reto cuja geratriz é igual ao diâmetro da base, $g=2r$, e sua seção meridiana é um triângulo equilátero.

Planificando a superfície lateral do cone reto, obtemos um **setor circular** de raio $g$, cujo arco precisa dar a volta completa na base, medindo $2\pi r$. A área desse setor é a área lateral: $A_l=\pi r g$. Somando a base, a área total é $A_t=\pi r g+\pi r^{2}=\pi r(g+r)$. Repare que a área lateral usa a geratriz, medida inclinada da superfície, e não a altura, que é uma medida interna do sólido.

O volume do cone é um terço do volume do cilindro de mesma base e mesma altura: $V=\dfrac{1}{3}\pi r^{2}h$. A intuição clássica é encher o cone de areia e despejar no cilindro: são necessárias exatamente três cones cheios. Pelo princípio de Cavalieri, o cone tem o mesmo volume que uma pirâmide de mesma altura e base de mesma área, e é daí que o fator um terço vem, o mesmo das pirâmides.

## 3. Aprofundamento Técnico e Mecanismos

Cortando o cone por um plano que contém o eixo, obtemos a **seção meridiana**: no cone reto, um triângulo isósceles de lados $g$, $g$ e base $2r$, cuja altura é a altura $h$ do cone. É esse triângulo que aparece quando o cone é visto de frente. No cone equilátero, ele é equilátero e a altura vale $h=r\sqrt{3}$. Já o corte por plano paralelo à base produz um círculo menor, semelhante à base, tema da próxima parte.

A planificação em setor também se lê pelo ângulo central. Como o arco do setor mede $2\pi r$ e o raio do setor é $g$, o ângulo central em graus é $\theta=360^{\circ}\cdot\dfrac{r}{g}$. Se $r$ é metade de $g$, como no cone equilátero, o setor é um semicírculo de $180^{\circ}$. Essa relação permite ir e voltar entre o cone e o papel: dado o setor, acha-se o cone; dado o cone, desenha-se o setor para fabricar o chapéu.

As fórmulas se invertem como no cilindro. Dado o volume e o raio, $h=\dfrac{3V}{\pi r^{2}}$. Dada a área lateral e o raio, $g=\dfrac{A_l}{\pi r}$, e da geratriz sai a altura por Pitágoras. O roteiro seguro é sempre o mesmo: primeiro complete o triângulo retângulo interno com as três medidas $r$, $h$ e $g$, e só depois escolha a fórmula de área ou de volume que a pergunta pede.

Objetos reais de cone quase nunca têm base: chapéu de festa, casquinha e funil são só superfície lateral, às vezes com a ponta cortada. Já um peso de papel maciço ou uma pilha de areia pedem volume. Ler o enunciado procurando se a base existe, se o sólido é maciço ou oco e se a medida dada é diâmetro ou raio decide a fórmula antes de qualquer conta, como acontecia com o cilindro.

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM, o cone aparece em casquinhas, chapéus, funis, reservatórios, pilhas de grãos e telhados. O enunciado costuma dar duas das três medidas do triângulo interno e pedir área de material ou capacidade, às vezes com aproximação para $\pi$. A questão raramente entrega a geratriz de bandeja quando pede área lateral: ela espera que você a descubra por Pitágoras, e esse passo intermediário é justamente o que está sendo avaliado.

As pegadinhas clássicas são quatro. Primeira: usar a altura no lugar da geratriz na área lateral, trocando a medida da superfície pela medida interna. Segunda: esquecer o um terço do volume e responder o volume do cilindro. Terceira: usar o diâmetro como raio, quadruplicando a base. Quarta: somar a área da base num chapéu ou casquinha que não têm base. Cada armadilha corresponde a uma medida ou a uma peça trocada no desenho.

Outra armadilha é o cone equilátero disfarçado: o enunciado diz que a seção meridiana é um triângulo equilátero, ou que a geratriz é igual ao diâmetro, sem usar a palavra equilátero. Quem traduz a frase para $g=2r$ e $h=r\sqrt{3}$ ganha as três medidas de uma vez. Do mesmo modo, dizer que a planificação é um semicírculo entrega $g=2r$ pela relação do ângulo central do setor.

Vale um hábito de conferência próprio do cone: a geratriz é sempre a maior das três medidas do triângulo interno, pois é a hipotenusa. Se a sua geratriz calculada ficou menor que o raio ou que a altura, o Pitágoras foi montado ao contrário. Do mesmo modo, o volume do cone é sempre menor que o do cilindro de mesma base e altura, exatamente um terço dele, e essa comparação rápida pega o esquecimento do fator um terço.

## 5. Exemplo Resolvido Passo a Passo

Um cone reto tem raio $3\ \text{cm}$ e altura $4\ \text{cm}$. Calcule a geratriz, a área total e o volume, em função de $\pi$. Primeiro passo: complete o triângulo interno. Por Pitágoras, $g^{2}=3^{2}+4^{2}=25$, logo $g=5\ \text{cm}$. É o triângulo de lados três, quatro e cinco, o mais amigável da geometria, e a banca o usa sem disfarce em questões de aquecimento.

Segundo passo: as áreas. A lateral usa a geratriz: $A_l=\pi r g=\pi\cdot 3\cdot 5=15\pi\ \text{cm}^{2}$. A base vale $A_b=\pi\cdot 9=9\pi\ \text{cm}^{2}$. A área total é $A_t=15\pi+9\pi=24\pi\ \text{cm}^{2}$, conferindo com a forma fatorada $\pi r(g+r)=\pi\cdot 3\cdot 8=24\pi$. Terceiro passo: o volume usa a altura e o um terço: $V=\dfrac{1}{3}\pi\cdot 9\cdot 4=12\pi\ \text{cm}^{3}$.

Repare na divisão de tarefas entre as medidas: a geratriz mandou na área lateral, a altura mandou no volume e o raio participou de tudo. Esse é o roteiro completo do cone: completar o triângulo interno, escolher a medida certa para cada fórmula e conferir se a geratriz é a maior das três. Com esse roteiro, casquinha, chapéu e funil viram a mesma questão com roupas diferentes.

## Pontos-chave

- Cone reto: base circular, vértice sobre o centro e geratrizes iguais; $g^{2}=r^{2}+h^{2}$.
- Planificação lateral: setor circular de raio $g$ e arco $2\pi r$, com ângulo $\theta=360^{\circ}\dfrac{r}{g}$.
- Áreas: $A_l=\pi r g$, $A_b=\pi r^{2}$ e $A_t=\pi r(g+r)$; lateral usa geratriz, não altura.
- Volume: $V=\dfrac{1}{3}\pi r^{2}h$, um terço do cilindro de mesma base e altura.
- Equilátero: $g=2r$, $h=r\sqrt{3}$ e seção meridiana triangular equilátera.

## Fontes

- DOLCE, Osvaldo; POMPEO, José Nicolau. Fundamentos de Matemática Elementar, volume 10: Geometria Espacial. São Paulo: Atual.
- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson et al. Fundamentos de Matemática Elementar, volume 10: Geometria Espacial. São Paulo: Atual.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
