# 18.2 - Cones (Aprofundamento)

## 1. Intuição e Cenário Real

Copo descartável, balde, vaso de planta, abajur e megafone não são cones completos: são cones com a ponta cortada, os **troncos de cone**. Cortar um cone por um plano paralelo à base separa um cone menor, semelhante ao original, e deixa o tronco com duas bases circulares de raios diferentes. Entender esse corte é entender metade das embalagens reais, porque quase nenhum recipiente termina em ponta.

A ferramenta central desta parte é a **semelhança**. O cone pequeno retirado e o cone original têm a mesma forma em escalas diferentes: comprimentos na razão $k$, áreas na razão $k^{2}$ e volumes na razão $k^{3}$. Com isso, o volume do tronco sai por subtração ou pela fórmula fechada, e perguntas como quanto sobra ao cortar na metade da altura ganham resposta elegante, sem conta pesada.

Também vamos ligar o cone aos outros sólidos: cone inscrito e circunscrito à esfera, cone dentro do cilindro e a planificação completa com o setor e a base. O fio condutor continua sendo a seção meridiana, onde tronco vira trapézio, cone vira triângulo e esfera vira círculo. Quem desenha esse corte enxerga a semelhança antes de aplicar qualquer fórmula decorada do tronco.

![Diagrama de tronco de cone com raios das duas bases e altura](images/cones-aprofundamento.svg)

## 2. Fundamentos Básicos

Cortando um cone reto por um plano paralelo à base, obtemos um cone menor semelhante ao original e um **tronco de cone reto** de bases paralelas. Seus elementos são o raio maior $R$, o raio menor $r$, a altura $h$, distância entre as bases, e a geratriz $g$, segmento inclinado que liga as duas circunferências. Na seção meridiana, o tronco vira um trapézio isósceles, e Pitágoras dá $g^{2}=h^{2}+(R-r)^{2}$.

A semelhança governa o corte: se o cone menor tem altura igual a uma fração $k$ da altura total, seu raio também é a fração $k$ do raio original, sua área lateral é $k^{2}$ da original e seu volume é $k^{3}$ do original. Cortar na metade da altura retira um cone com um oitavo do volume; o tronco fica com sete oitavos. Essa fração, sete oitavos, é uma das respostas mais cobradas e mais erradas por quem chuta metade.

O volume do tronco é o volume do cone completo menos o do cone retirado, e a álgebra dessa subtração se resume à fórmula $V=\dfrac{\pi h}{3}(R^{2}+Rr+r^{2})$. Repare na estrutura: é a média heroniana das áreas das bases multiplicada pela altura, com o termo misto $Rr$ no meio. Se $r=0$, a fórmula volta ao volume do cone; se $r=R$, ela vira o volume do cilindro, conferências que validam a memória.

A área lateral do tronco é $A_l=\pi(R+r)g$, diferença entre as laterais dos dois cones. A área total soma as duas bases: $A_t=\pi(R+r)g+\pi R^{2}+\pi r^{2}$. Num copo aberto, desconta-se a base maior, que é a boca; num balde, idem. Como no cilindro e no cone, a primeira pergunta diante do objeto é quais superfícies realmente existem e quais são apenas a abertura do recipiente.

## 3. Aprofundamento Técnico e Mecanismos

Reconstruir o cone completo a partir do tronco é a técnica inversa mais útil. Por semelhança, a altura do cone retirado está para a altura total assim como $r$ está para $R$. Se $R=6$, $r=3$ e a altura do tronco é $4$, o cone retirado tem a mesma altura do tronco, pois seu raio é metade do maior. Com o cone completo reconstruído, qualquer medida do tronco sai por subtração, mesmo esquecendo a fórmula fechada do volume.

O cone inscrito numa esfera e o circunscrito a ela se resolvem na meridiana. No cone circunscrito, a esfera tangencia a base e a lateral; no inscrito, o vértice e a borda da base tocam a esfera. Em ambos, o desenho é um triângulo isósceles com um círculo inscrito ou circunscrito, e Pitágoras com semelhança ligam raio da esfera, raio da base e altura do cone. O caso clássico é o cone equilátero circunscrito, de razões simples.

Comparar cone e cilindro de mesma base e altura já deu a razão de um para três nos volumes. Com a esfera de mesmo raio e o cilindro circunscrito, as razões de Arquimedes completam o trio: cone, esfera e cilindro com volumes proporcionais a um, dois e três quando o cone e o cilindro têm raio e altura iguais ao diâmetro da esfera. Esse trio aparece em questões de comparação sem nenhum número, só com razões.

A planificação do tronco é um setor de coroa circular: o setor grande do cone completo menos o setor pequeno do cone retirado. Fabricar um abajur ou um copo de papel é desenhar essa coroa com os raios certos, as geratrizes dos dois cones. A largura da coroa é a geratriz do tronco, e o ângulo central é o mesmo dos dois setores, dado pela razão entre raio da base e geratriz do cone completo.

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM, o tronco aparece em copos, baldes, vasos, reservatórios e abajures, pedindo capacidade ou material. O enunciado dá os diâmetros das duas bocas, e a primeira tarefa é converter cada um no seu raio, sem trocar maior com menor. Depois, escolher entre a fórmula fechada do tronco e a subtração de cones: a fórmula é mais rápida para volume, a subtração é mais segura quando a questão também pede medidas do cone retirado.

As pegadinhas específicas são: achar que cortar na metade da altura retira metade do volume, quando retira um oitavo; usar $R-r$ errado na geratriz, somando os raios em vez de subtrair; esquecer o termo misto $Rr$ na fórmula do volume; e somar a boca aberta na área do copo ou do balde. Cada uma troca uma relação de semelhança ou uma peça do objeto, exatamente os dois temas desta parte do estudo.

Outra armadilha é a razão de semelhança invertida: se o cone menor tem raio metade do maior, seu volume é um oitavo, não oito vezes. Escrever a razão como fração menor sobre maior, antes de elevar ao quadrado ou ao cubo, mantém a direção certa. E em comparações de capacidade entre copos, lembre que o raio manda ao quadrado: copo um pouco mais largo guarda bem mais, mesmo com a mesma altura.

Vale o hábito de conferir o tronco pelos extremos: se o raio menor se aproxima do maior, o tronco se aproxima de um cilindro e o volume deve se aproximar de $\pi R^{2}h$; se o raio menor se aproxima de zero, ele se aproxima do cone e o volume, de um terço disso. Uma resposta fora desse intervalo entre um terço e o cilindro completo denuncia erro de fórmula antes mesmo de conferir a aritmética.

## 5. Exemplo Resolvido Passo a Passo

Um balde em forma de tronco de cone tem raio maior $6\ \text{cm}$, raio menor $3\ \text{cm}$ e altura $4\ \text{cm}$. Calcule a geratriz, a área lateral e o volume. Primeiro passo: a geratriz sai de Pitágoras no trapézio da meridiana, $g^{2}=h^{2}+(R-r)^{2}=16+9=25$, logo $g=5\ \text{cm}$. É de novo o triângulo três, quatro, cinco, agora com a diferença dos raios como cateto.

Segundo passo: a área lateral é $A_l=\pi(R+r)g=\pi\cdot 9\cdot 5=45\pi\ \text{cm}^{2}$. Terceiro passo: o volume pela fórmula fechada, $V=\dfrac{\pi\cdot 4}{3}(36+18+9)=\dfrac{4\pi}{3}\cdot 63=84\pi\ \text{cm}^{3}$. Conferindo por subtração: o cone completo tem raio $6$ e altura $8$, volume $96\pi$; o retirado tem raio $3$ e altura $4$, volume $12\pi$; a diferença é $84\pi$, exatamente o mesmo resultado.

O roteiro do tronco fica assim: converter diâmetros em raios, achar a geratriz pela diferença dos raios, aplicar área lateral com a soma dos raios e volume com a soma $R^{2}+Rr+r^{2}$. Quando der tempo, conferir por subtração de cones reconstruídos. As duas vias concordando é a assinatura de uma questão de tronco resolvida com segurança, pronta para qualquer roupa que o enunciado vestir no objeto.

## Pontos-chave

- Tronco de cone: corte paralelo à base gera cone menor semelhante e tronco de raios $R$ e $r$.
- Geratriz do tronco: $g^{2}=h^{2}+(R-r)^{2}$; área lateral $A_l=\pi(R+r)g$.
- Volume do tronco: $V=\dfrac{\pi h}{3}(R^{2}+Rr+r^{2})$, com o termo misto $Rr$.
- Semelhança de razão $k$: comprimentos $k$, áreas $k^{2}$, volumes $k^{3}$; metade da altura retira um oitavo.
- Reconstruir o cone completo por semelhança permite resolver o tronco por subtração.

## Fontes

- DOLCE, Osvaldo; POMPEO, José Nicolau. Fundamentos de Matemática Elementar, volume 10: Geometria Espacial. São Paulo: Atual.
- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson et al. Fundamentos de Matemática Elementar, volume 10: Geometria Espacial. São Paulo: Atual.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
