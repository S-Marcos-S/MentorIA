# 18.3 - Cones (Avançado)

## 1. Intuição e Cenário Real

Um silo com telhado cônico, uma taça com haste, um funil com tubo cilíndrico, uma formiga andando sobre um chapéu de festa: os problemas avançados de cone combinam peças, furam sólidos e perguntam por caminhos sobre a superfície curva. A planificação em setor circular deixa de ser só fórmula de área e vira mapa: sobre o papel aberto, o caminho mais curto entre dois pontos do cone é um segmento de reta.

Também entram os equilíbrios: o maior cone dentro de uma esfera, o cone de maior volume com geratriz fixa, a taça que guarda mais com o mesmo material. Sem cálculo diferencial, a prova cobra montar a função volume com a relação entre as medidas e comparar opções, ou reconhecer a condição de equilíbrio clássica. O trabalho é traduzir a condição geométrica, Pitágoras ou semelhança, numa relação entre duas variáveis.

E há os problemas inversos do tronco e do setor: dado o papel em forma de setor, qual cone ele forma e quanto guarda; dado o volume do tronco e os raios, qual é a altura; dada a área lateral e o volume ao mesmo tempo, quais são raio e altura. Ir e voltar entre o sólido e a planificação, entre o tronco e o cone completo, é a habilidade que separa o nível avançado do intermediário neste tema.

![Diagrama de cone com planificação em setor circular e caminho sobre a superfície](images/cones-avancado.svg)

## 2. Fundamentos Básicos

Em **sólidos compostos** com cone, valem as regras gerais: volume soma as peças sem sobreposição e subtrai retiradas; área exposta soma as superfícies visíveis e desconta faces de contato. Um silo cilíndrico com telhado cônico tem volume do cilindro mais o do cone, e o círculo de contato entre eles não aparece por fora. Uma taça cônica sobre haste cilíndrica pede o volume interno do cone, não o do material da haste.

O **caminho mínimo sobre a superfície** do cone se resolve planificando: abra a lateral no setor circular, marque os dois pontos no papel e trace o segmento de reta entre eles. Esse segmento, ao fechar o cone, vira a curva mais curta sobre a superfície, a geodésica do cone. A formiga que anda do ponto médio de uma geratriz até o ponto oposto da base não segue a geratriz nem a circunferência: segue a reta do setor aberto.

O setor da planificação tem raio $g$ e ângulo $\theta=360^{\circ}\dfrac{r}{g}$. No caminho mínimo, os pontos marcados no setor formam um triângulo com o centro do setor, que é o vértice do cone, e a lei dos cossenos dá o comprimento do segmento. Metade da volta na base corresponde, no setor, a metade do ângulo central, detalhe que decide a conta da formiga e de cabos enrolados em cones.

Problemas inversos do setor invertem o caminho: um setor de raio $G$ e ângulo $\theta$ forma um cone de geratriz $g=G$ e raio $r=G\dfrac{\theta}{360^{\circ}}$, pois o arco do setor vira a circunferência da base. Daí a altura sai por Pitágoras e o volume pela fórmula. Chapéu feito de semicírculo, funil feito de três quartos de círculo e taça de papel são esse problema com roupas diferentes e números amigáveis.

## 3. Aprofundamento Técnico e Mecanismos

O maior cone inscrito numa esfera de raio $R$ equilibra base larga com altura: o ótimo tem altura $h=\dfrac{4R}{3}$ e raio da base $r=\dfrac{2\sqrt{2}R}{3}$. A montagem usa a meridiana, onde o triângulo do cone está inscrito no círculo, com a relação entre $r$, $h$ e $R$ vinda de Pitágoras. Em prova, o resultado costuma aparecer em comparação de opções ou com a condição de equilíbrio fornecida no enunciado.

Com geratriz fixa, o cone de maior volume também equilibra raio e altura pela relação $r^{2}+h^{2}=g^{2}$: o ótimo ocorre com $h=\dfrac{g}{\sqrt{3}}$ e $r=g\sqrt{\dfrac{2}{3}}$. É o mesmo equilíbrio do cilindro inscrito na esfera, porque nos dois casos o volume é proporcional a $r^{2}h$ com $r^{2}$ ligado a $h$ por Pitágoras. Reconhecer a mesma estrutura em sólidos diferentes economiza memória e evita decorar cada ótimo isoladamente.

Sistemas com área lateral e volume dados ao mesmo tempo determinam o cone: de $A_l=\pi r g$ e $V=\dfrac{1}{3}\pi r^{2}h$, com $g^{2}=r^{2}+h^{2}$, os números amigáveis da banca levam a um triângulo pitagórico escondido. Testar trios clássicos como três, quatro, cinco e seis, oito, dez, escalados, costuma revelar a solução sem resolver sistema pesado. A técnica é legítima: verificar o trio nas duas equações confirma a resposta.

A semelhança fina aparece em líquidos dentro de taças cônicas: se o líquido ocupa metade da altura da taça, ele forma um cone semelhante de razão metade e volume um oitavo do total. Para guardar metade do volume, o nível precisa subir bem acima da metade da altura, até cerca de oitenta por cento dela. Marcas de volume em taças e funis são desigualmente espaçadas exatamente por causa do cubo da semelhança.

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM e nos vestibulares, o nível avançado aparece em silos, taças, funis compostos, formigas sobre cones e papéis em setor que viram chapéus. O enunciado descreve o objeto e a primeira tarefa é decompor: quais peças somam, quais subtraem, onde está o contato e se o caminho é sobre a superfície ou pelo interior. Caminho pelo interior é reta no espaço; caminho sobre a superfície pede planificação, e trocar os dois é a armadilha central.

As pegadinhas são: contar o círculo de contato na área do silo; medir o caminho da formiga pela geratriz e pela base em vez da reta do setor; supor que metade da altura da taça é metade do volume; e, no setor que vira cone, usar o raio do setor como raio da base, quando ele é a geratriz. Cada armadilha troca o mapa pela paisagem: a planificação certa, lida com as medidas certas, desarma todas elas.

Outra armadilha é o cone dentro do cilindro comparado sem atenção: cone e cilindro de mesma base e altura têm razão de volumes um para três, mas se o cone estiver invertido dentro do cilindro cheio de água, o volume deslocado continua sendo o do cone, qualquer que seja a orientação. E o espaço vazio ao redor do cone dentro do cilindro é dois terços do cilindro, resultado que aparece disfarçado em problemas de embalagem e de deslocamento de líquido.

Vale o hábito de conferir equilíbrios pelos extremos: cone muito achatado guarda pouco, cone muito fino e alto também guarda pouco, e o ótimo mora no meio, com raio e altura da mesma ordem de grandeza. Se a sua resposta de otimização deu um cone agulha ou um cone prato, o equilíbrio foi montado errado. Do mesmo modo, caminho sobre a superfície nunca é menor que a reta pelo interior entre os mesmos pontos.

## 5. Exemplo Resolvido Passo a Passo

Um setor circular de papel tem raio $10\ \text{cm}$ e ângulo central $216^{\circ}$. Ele é enrolado formando um cone aberto. Calcule o raio da base, a altura e o volume do cone. Primeiro passo: o raio do setor vira a geratriz, $g=10\ \text{cm}$. O arco do setor vira a circunferência da base, e a razão de ângulos dá o raio: $r=g\cdot\dfrac{216^{\circ}}{360^{\circ}}=10\cdot 0{,}6=6\ \text{cm}$.

Segundo passo: a altura sai do triângulo interno, $h=\sqrt{g^{2}-r^{2}}=\sqrt{100-36}=8\ \text{cm}$. É o triângulo seis, oito, dez, o três, quatro, cinco dobrado. Terceiro passo: o volume é $V=\dfrac{1}{3}\pi r^{2}h=\dfrac{1}{3}\pi\cdot 36\cdot 8=96\pi\ \text{cm}^{3}$. Com $\pi=3$, são $288\ \text{cm}^{3}$ de capacidade para o cone de papel aberto, sem base, como um funil ou uma taça.

O roteiro inverso fica assim: raio do setor é geratriz, ângulo do setor entrega o raio da base pela fração da volta completa, Pitágoras entrega a altura e a fórmula entrega o volume. Quem domina esse caminho de volta fabrica o cone a partir do papel e também desfaz o cone em papel para medir caminho mínimo, área de material e ângulo de corte. É a planificação trabalhando nos dois sentidos.

## Pontos-chave

- Composto com cone: somar peças, subtrair retiradas e descontar o círculo de contato da área.
- Caminho mínimo na superfície: reta no setor planificado, com lei dos cossenos no triângulo do setor.
- Setor que vira cone: raio do setor é $g$ e $r=g\dfrac{\theta}{360^{\circ}}$; altura por Pitágoras.
- Líquido em taça cônica: metade da altura é um oitavo do volume, pelo cubo da semelhança.
- Ótimos: maior cone na esfera tem $h=\dfrac{4R}{3}$; geratriz fixa equilibra $r$ e $h$ por Pitágoras.

## Fontes

- DOLCE, Osvaldo; POMPEO, José Nicolau. Fundamentos de Matemática Elementar, volume 10: Geometria Espacial. São Paulo: Atual.
- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson et al. Fundamentos de Matemática Elementar, volume 10: Geometria Espacial. São Paulo: Atual.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
