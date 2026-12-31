# 20.1 - Inscrição de Sólidos (Fundamentos)

## 1. Intuição e Cenário Real

Uma bola de tênis dentro da lata cilíndrica, uma laranja na caixa cúbica da feira, o sorvete esférico apoiado na casquinha cônica: o cotidiano está cheio de sólidos dentro de sólidos. A **inscrição de sólidos** estuda exatamente esse encaixe perfeito, em que o sólido de dentro toca o de fora sem folga e sem atravessá-lo. Quem está dentro é o **inscrito**; quem envolve, tocando, é o **circunscrito**. É a mesma ideia do círculo inscrito no quadrado, agora com uma dimensão a mais.

Estar dentro, sozinho, não basta. Uma esfera solta no fundo de um cubo, sem tocar face alguma, está apenas contida, não inscrita. A inscrição exige contato determinado: a esfera inscrita no cubo tangencia as seis faces; o cubo inscrito na esfera tem os oito vértices sobre a superfície esférica; o cilindro inscrito no cubo toca as faces laterais e as bases. É esse contato que amarra as medidas dos dois sólidos e permite calcular uma a partir da outra.

Nesta parte apresentamos o conceito, os três tipos de contato e o método que resolve quase tudo: cortar os sólidos por um **plano de seção** que passa pelos pontos de contato e pelo centro, transformando o problema espacial num problema plano de círculo, quadrado, retângulo ou triângulo. Com ele obtemos as relações clássicas entre esfera e cubo, esfera e cilindro, cone e cilindro, prisma e cilindro, que são a base de todo o tema.

![Diagrama de um cubo com uma esfera inscrita tangente às faces](images/inscricao-solidos-fundamentos.svg)

## 2. Fundamentos Básicos

Um poliedro está **inscrito** numa esfera quando todos os seus vértices pertencem à superfície esférica; nesse caso a esfera está **circunscrita** ao poliedro. Um poliedro está **circunscrito** a uma esfera quando todas as suas faces são tangentes a ela; a esfera, então, está **inscrita** no poliedro. Repare na troca de papéis: dizer quem está inscrito em quem é dizer quem está dentro. Confundir os dois nomes é o erro número um do tema, e ele troca todas as fórmulas.

O contato pode ser de três tipos. **Tangência às faces**: a esfera inscrita no cubo toca cada face num ponto, o centro da face. **Contato pelos vértices**: os vértices do cubo inscrito estão sobre a esfera. **Tangência às arestas**: existe uma esfera centrada no centro do cubo que toca as doze arestas nos seus pontos médios; ela não está inscrita, pois ultrapassa as faces, mas aparece em questões que pedem justamente esse raio intermediário. Identificar o tipo de contato é o primeiro passo de qualquer resolução.

O **método da seção plana** é o coração do assunto. Cortamos os dois sólidos por um plano que passa pelo centro e pelos pontos de contato: a esfera vira um círculo, o cubo vira um quadrado ou um retângulo, o cilindro vira um retângulo, o cone vira um triângulo isósceles. A relação entre os sólidos aparece nessa figura plana e se resolve com Pitágoras, semelhança ou simples igualdade de segmentos. Quem desenha a seção certa quase não precisa decorar fórmula alguma.

Os exemplos fundamentais saem da seção. Esfera inscrita no cubo de aresta $a$: na seção, círculo inscrito no quadrado, logo o diâmetro é a aresta, $2r=a$ e $r=\dfrac{a}{2}$. Esfera circunscrita ao cubo: os vértices estão na esfera, o diâmetro é a diagonal do cubo, $2R=a\sqrt{3}$ e $R=\dfrac{a\sqrt{3}}{2}$. Esfera inscrita no cilindro: o raio da esfera é o raio da base e a altura do cilindro é o diâmetro, $h=2r$, ou seja, só o cilindro equilátero admite esfera inscrita tangente às bases e à lateral.

## 3. Aprofundamento Técnico e Mecanismos

Outros encaixes seguem o mesmo roteiro. Cilindro inscrito no cubo de aresta $a$, com eixo vertical: o diâmetro da base é a aresta, $r=\dfrac{a}{2}$, e a altura é a própria aresta, $h=a$. Cone inscrito no cilindro de mesmo raio e mesma altura: base coincidente e vértice no centro da base superior; como $V_{\text{cone}}=\dfrac{1}{3}\pi r^{2}h$ e $V_{\text{cil}}=\pi r^{2}h$, o cone ocupa exatamente um terço do cilindro, relação que o ENEM adora cobrar em embalagens e reservatórios.

Entre prisma e cilindro, quem manda é a base. Cilindro inscrito num prisma regular: o raio do cilindro é o **apótema** da base do prisma, pois o círculo da base é inscrito no polígono. Prisma inscrito num cilindro: o raio do cilindro é o raio da circunferência **circunscrita** à base do prisma, pois os vértices da base estão sobre o círculo. Num prisma hexagonal regular de aresta $a$, por exemplo, o apótema vale $\dfrac{a\sqrt{3}}{2}$ e o raio circunscrito vale $a$, porque o hexágono se divide em triângulos equiláteros.

Entre pirâmide e cone, a lógica é idêntica. Pirâmide regular inscrita num cone: mesma altura, e o raio do cone é o raio circunscrito à base da pirâmide, porque os vértices da base estão na circunferência da base do cone. Cone inscrito numa pirâmide regular: o raio do cone é o apótema da base, porque o círculo tangencia os lados da base. Em todos os casos, a pergunta que decide é: o contato é pelos vértices ou por tangência aos lados e faces?

Com as medidas amarradas, vêm as razões de volume e de área, que medem o aproveitamento do encaixe. A esfera inscrita no cubo de aresta $a$ tem volume $\dfrac{4}{3}\pi\left(\dfrac{a}{2}\right)^{3}=\dfrac{\pi a^{3}}{6}$, cerca de $52\%$ do volume $a^{3}$ do cubo: quase metade da caixa é ar. Já a esfera inscrita no cilindro equilátero ocupa $\dfrac{2}{3}$ do cilindro, resultado tão bonito que Arquimedes pediu que o gravassem em seu túmulo. Razão de volumes é razão de cubos das medidas lineares; razão de áreas, de quadrados.

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM, inscrição aparece em embalagens, latas de bolas, caixas, reservatórios, esculturas e brinquedos: um sólido dentro do outro, pedindo volume ocupado, volume livre, área de material ou quantidade de líquido. A questão raramente usa a palavra inscrição; ela descreve o encaixe e espera que você traduza o contato em igualdade de medidas. Desenhar a seção plana no rascunho é a tradução mais segura.

As pegadinhas clássicas: trocar raio por diâmetro, usando a aresta como raio da esfera inscrita; usar a diagonal da face $a\sqrt{2}$ no lugar da diagonal do cubo $a\sqrt{3}$ para a esfera circunscrita; supor que qualquer cilindro admite esfera inscrita, quando a altura precisa ser o dobro do raio; e inverter inscrito e circunscrito, calculando a esfera maior quando pedem a menor. Antes de calcular, nomeie quem está dentro e onde toca.

Outra armadilha é o volume livre: ele é a diferença entre o volume de fora e o de dentro, e não uma fórmula nova. Em questões de razão, cuidado com a direção: razão entre esfera e cubo é menor que um; entre cubo e esfera, maior que um. E quando a questão der a área total do cubo ou do cilindro, primeiro recupere a aresta ou o raio, e só depois passe ao sólido inscrito: a cadeia de medidas tem elos, e pular um deles contamina o resultado.

## 5. Exemplo Resolvido Passo a Passo

Uma esfera está inscrita num cubo de aresta $6$ cm. Calcule o volume da esfera, o volume livre dentro do cubo e o raio da esfera circunscrita ao mesmo cubo. Passo um: identificar o contato. A esfera inscrita tangencia as faces, logo seu diâmetro é a distância entre faces opostas, a própria aresta: $2r=6$, portanto $r=3$ cm. Na seção pelo centro, é o círculo de raio $3$ inscrito no quadrado de lado $6$.

Passo dois: os volumes. O da esfera é $V=\dfrac{4}{3}\pi r^{3}=\dfrac{4}{3}\pi\cdot 27=36\pi$ cm³, aproximadamente $113$ cm³. O do cubo é $6^{3}=216$ cm³. O volume livre é a diferença, $216-36\pi$ cm³, cerca de $103$ cm³: quase metade da caixa fica vazia, como prevê a razão $\dfrac{\pi}{6}\approx 0{,}52$ de ocupação. Conferir a ordem de grandeza com essa razão conhecida é um ótimo teste de sanidade.

Passo três: a esfera circunscrita passa pelos vértices, e seu diâmetro é a diagonal do cubo, $6\sqrt{3}$ cm, logo $R=3\sqrt{3}$ cm, aproximadamente $5{,}2$ cm. Repare no contraste: a esfera de dentro tem raio $3$, a de fora, $3\sqrt{3}$; o fator $\sqrt{3}$ é a assinatura da diagonal espacial. O roteiro geral ficou claro: nomear o contato, desenhar a seção, igualar o segmento comum e só então aplicar as fórmulas de área e volume.

## Pontos-chave

- Inscrito está dentro e tocando; circunscrito envolve tocando. Estar contido sem contato não é inscrição.
- O método da seção plana corta pelo centro e pelos contatos e transforma o problema espacial em figura plana.
- Esfera inscrita no cubo de aresta $a$: $r=\dfrac{a}{2}$. Esfera circunscrita ao cubo: $R=\dfrac{a\sqrt{3}}{2}$, metade da diagonal.
- Esfera inscrita no cilindro exige cilindro equilátero: raios iguais e $h=2r$; a esfera ocupa $\dfrac{2}{3}$ do cilindro.
- Cilindro no prisma usa o apótema da base; prisma no cilindro usa o raio circunscrito à base. O mesmo vale para cone e pirâmide.
- Volume livre é diferença de volumes; razão de volumes escala com o cubo das medidas lineares.

## Fontes

- DOLCE, Osvaldo; POMPEO, José Nicolau. Fundamentos de Matemática Elementar, volume 10: Geometria Espacial. São Paulo: Atual.
- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
