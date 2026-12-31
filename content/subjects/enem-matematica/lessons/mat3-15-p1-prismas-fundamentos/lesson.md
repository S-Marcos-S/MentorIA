# 15.1 - Prismas (Fundamentos)

## 1. Intuição e Cenário Real

Uma caixa de leite, um tijolo, uma barraca de camping, a embalagem triangular de chocolate: todos são **prismas**, sólidos com duas bases iguais e paralelas ligadas por faces laterais. O prisma é o poliedro mais presente no cotidiano porque empilha bem, transporta bem e tem volume fácil de calcular: basta multiplicar a área da base pela altura, como encher uma caixa camada por camada.

A intuição do volume é a de empilhamento: imagine a base subindo e varrendo o espaço até a outra base; cada camada fina tem o volume da área da base vezes sua espessura, e somando as camadas obtemos $V = A_b \cdot h$. Essa fórmula vale para qualquer prisma, triangular, quadrangular, hexagonal, reto ou oblíquo, desde que $h$ seja a distância entre os planos das bases.

![Diagrama de um paralelepípedo com diagonal do espaço destacada](images/prismas-fundamentos.svg)

Nesta parte definimos o prisma e seus elementos, classificamos reto, oblíquo e regular, contamos vértices, arestas e faces em função do número de lados da base, e deduzimos área lateral, área total e volume. Os casos especiais cubo e paralelepípedo, com suas diagonais, fecham o ferramental básico que as próximas partes vão aprofundar.

## 2. Fundamentos Básicos

Um **prisma** é o poliedro com duas faces congruentes e paralelas, as **bases**, e as demais faces, as **laterais**, são paralelogramos que ligam os lados correspondentes das bases. As arestas que ligam os vértices correspondentes são as **arestas laterais**, todas paralelas e congruentes entre si. A **altura** $h$ do prisma é a distância entre os planos das bases, e nem sempre coincide com a aresta lateral.

O prisma é **reto** quando as arestas laterais são perpendiculares às bases; nesse caso as faces laterais são retângulos e a altura é o comprimento da aresta lateral. É **oblíquo** quando as arestas laterais são inclinadas, e as faces laterais são paralelogramos não retangulares. É **regular** quando é reto e as bases são polígonos regulares. O nome vem da base: prisma triangular, quadrangular, pentagonal, hexagonal.

Se a base tem $n$ lados, o prisma tem $F = n + 2$ faces, sendo $n$ laterais e $2$ bases; $V = 2n$ vértices, $n$ em cada base; e $A = 3n$ arestas, $n$ em cada base e $n$ laterais. Confira Euler: $2n - 3n + (n + 2) = 2$. Um prisma hexagonal, por exemplo, tem $8$ faces, $12$ vértices e $18$ arestas, contagem que aparece disfarçada em questões de poliedros.

A **área lateral** $A_l$ é a soma das áreas das faces laterais; no prisma reto, cada face lateral é um retângulo de lados iguais ao lado da base e à altura, logo $A_l$ é o perímetro da base vezes a altura. A **área total** é $A_t = A_l + 2A_b$, somando as duas bases. O **volume** é $V = A_b \cdot h$. Área se mede em unidades quadradas e volume em cúbicas: conferir a unidade é um teste rápido de sanidade.

## 3. Aprofundamento Técnico e Mecanismos

O **paralelepípedo retângulo**, ou bloco retangular, é o prisma reto de base retangular, com dimensões $a$, $b$ e $c$. Seu volume é $V = a \cdot b \cdot c$, sua área total é $A_t = 2(ab + ac + bc)$ e sua diagonal do espaço é $d = \sqrt{a^2 + b^2 + c^2}$, obtida aplicando Pitágoras duas vezes: primeiro na diagonal da base, depois no triângulo que junta essa diagonal com a altura.

O **cubo** é o caso em que todas as arestas medem $a$: volume $V = a^3$, área total $A_t = 6a^2$, diagonal da face $a\sqrt{2}$ e diagonal do espaço $d = a\sqrt{3}$. Dobrar a aresta multiplica a área por $4$ e o volume por $8$, efeito de escala que as questões adoram testar em embalagens e reservatórios: capacidade cresce muito mais rápido que a superfície.

Para prismas de base triangular ou hexagonal, o trabalho está na área da base. A base triangular equilátera de lado $l$ tem área $\dfrac{l^2\sqrt{3}}{4}$; a hexagonal regular de lado $l$ é formada por $6$ triângulos equiláteros e tem área $\dfrac{3l^2\sqrt{3}}{2}$. Calculada a área da base, volume e área total seguem as fórmulas gerais, sem nenhuma novidade: o prisma sempre se reduz à sua base.

A planificação do prisma reto mostra duas cópias da base e uma faixa de retângulos laterais que, juntos, formam um retângulo maior de lados iguais ao perímetro da base e à altura. É essa faixa que explica a fórmula da área lateral e que resolve problemas de embalagem: quanto papelão, quanta tinta, quanto material para revestir, sempre descontando tampas ou faces que não serão cobertas.

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM, prismas aparecem como caixas, reservatórios, piscinas, barracas e embalagens, quase sempre pedindo volume, capacidade em litros ou material de revestimento. Lembre que $1$ litro corresponde a $1$ decímetro cúbico e que $1$ metro cúbico guarda $1000$ litros: a conversão de unidades é parte da questão, não um detalhe final.

Pegadinhas principais: usar a aresta lateral como altura no prisma oblíquo; esquecer uma das bases na área total, ou contar bases que a embalagem não tem, como caixa sem tampa; confundir área lateral com área total; e tratar a diagonal do espaço como diagonal da face. Também é comum darem o volume e pedirem uma dimensão, exigindo inverter a fórmula com cuidado.

Outra armadilha é a base escolhida: qualquer par de faces paralelas congruentes pode ser chamado de base, e às vezes a conta fica mais fácil trocando a orientação do prisma, por exemplo deitando uma caixa e tomando a face lateral como nova base. O volume não muda; o que muda é qual área multiplica qual altura, e escolher bem economiza contas.

Um cuidado de leitura que economiza muitos pontos é identificar, no enunciado, se as medidas são internas ou externas e se o sólido é maciço ou oco. Uma caixa de papelão tem volume externo, capacidade interna e área de material, três quantidades diferentes calculadas com medidas ligeiramente distintas. Quando a espessura é desprezível, os três valores quase coincidem e a questão costuma aceitar a aproximação; quando a espessura é dada, ela precisa entrar na conta certa, subtraída dos dois lados para a capacidade e mantida para o material.

Também convém treinar a estimativa antes do cálculo exato: um prisma de base em torno de $20$ cm$^2$ e altura em torno de $10$ cm tem volume em torno de $200$ cm$^3$, e uma alternativa de $2000$ cm$^3$ está fora de escala, provavelmente por erro de unidade ou de casa decimal. Estimar a ordem de grandeza é uma conferência barata que pega trocas de metro por centímetro e de litro por mililitro, erros frequentes quando a questão mistura unidades de propósito.

Por fim, lembre que área e volume respondem perguntas diferentes sobre o mesmo objeto: quanta tinta para pintar e quanta água para encher. Misturar as duas, somando centímetros quadrados com cúbicos, é um sinal de alerta imediato de que alguma fórmula foi trocada. Antes de marcar a alternativa, pergunte se a unidade do resultado combina com a pergunta feita: revestimento pede área, capacidade pede volume, e comprimento de diagonal pede unidade simples de comprimento.

## 5. Exemplo Resolvido Passo a Passo

Um prisma reto tem base triangular equilátera de lado $6$ cm e altura $10$ cm. Determine seu volume e sua área total, apresentando os resultados com radicais simplificados.

Passo um: a área da base é $A_b = \dfrac{6^2\sqrt{3}}{4} = 9\sqrt{3}$ cm$^2$. Passo dois: o volume é $V = A_b \cdot h = 9\sqrt{3} \cdot 10 = 90\sqrt{3}$ cm$^3$. Passo três: a área lateral é o perímetro da base vezes a altura, $A_l = 18 \cdot 10 = 180$ cm$^2$. Passo quatro: a área total é $A_t = A_l + 2A_b = 180 + 18\sqrt{3}$ cm$^2$. Repare que volume e área total têm unidades diferentes e não se somam nem se comparam diretamente.

## Pontos-chave

- Prisma: duas bases congruentes e paralelas; faces laterais são paralelogramos.
- Reto: arestas laterais perpendiculares às bases; oblíquo: inclinadas; regular: reto com bases regulares.
- Base de $n$ lados: $F = n + 2$, $V = 2n$, $A = 3n$.
- Volume: $V = A_b \cdot h$, com $h$ a distância entre os planos das bases.
- Área total: $A_t = A_l + 2A_b$; no prisma reto, $A_l$ é perímetro da base vezes altura.
- Paralelepípedo $a$, $b$, $c$: $V = abc$, $A_t = 2(ab+ac+bc)$, diagonal $\sqrt{a^2+b^2+c^2}$; cubo de aresta $a$: $V = a^3$, $A_t = 6a^2$, diagonal $a\sqrt{3}$.

## Fontes

- DOLCE, Osvaldo; POMPEO, José Nicolau. Fundamentos de Matemática Elementar, volume 10: Geometria Espacial. São Paulo: Atual.
- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
