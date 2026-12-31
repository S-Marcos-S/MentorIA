# 15.3 - Prismas (Avançado)

## 1. Intuição e Cenário Real

No nível avançado, o prisma deixa de ser a caixa perfeita e vira peça de problemas maiores: cortado por um plano inclinado, colado a outro sólido, furado por um túnel, ou transformado em embalagem que precisa gastar o mínimo de material para guardar um volume dado. O ferramental continua o mesmo, área da base vezes altura e planificação, mas aplicado com estratégia.

Três ideias organizam esta parte. Primeira: sólidos compostos se calculam por soma e diferença de peças conhecidas. Segunda: o caminho mais curto sobre a superfície mora na planificação, onde vira um segmento de reta. Terceira: otimizar uma embalagem é equilibrar dimensões, e o cubo aparece como a caixa mais econômica para um dado volume, fato que a desigualdade entre médias aritmética e geométrica torna preciso.

![Diagrama de um paralelepípedo com diagonal sobre a superfície planificada](images/prismas-avancado.svg)

Também tratamos o **prisma truncado**, cortado por plano não paralelo às bases, cujo volume usa a média das arestas laterais, e as seções oblíquas que geram sólidos novos. São os temas das questões mais difíceis de geometria espacial, em que reconhecer a peça certa vale mais que qualquer fórmula decorada.

## 2. Fundamentos Básicos

Um **prisma truncado** é o que resta de um prisma reto cortado por um plano que intercepta todas as arestas laterais, sem ser paralelo às bases. Se as arestas laterais do tronco medem $h_1, h_2, \ldots, h_n$ sobre os vértices da base, o volume é a área da base vezes a média dessas arestas: $V = A_b \cdot \dfrac{h_1 + h_2 + \cdots + h_n}{n}$. A intuição é Cavalieri outra vez: o corte inclinado compensa alturas maiores e menores.

No caso triangular, o tronco tem arestas laterais $a$, $b$ e $c$ e volume $V = A_b \cdot \dfrac{a + b + c}{3}$. Uma piscina com fundo inclinado, uma rampa ou um telhado de uma água são troncos disfarçados: a profundidade média, média das profundidades nos cantos, vezes a área da superfície dá o volume de água, conta que engenheiros fazem sem chamar de prisma truncado.

Sólidos compostos seguem soma e diferença: um bloco com um prisma triangular retirado do canto tem volume igual ao do bloco menos o do prisma retirado; uma casa com telhado prismático soma o bloco das paredes com o prisma do telhado. O cuidado é não contar duas vezes a região comum e identificar, em cada peça, qual é a base e qual é a altura verdadeira.

O **caminho mais curto sobre a superfície** de um prisma, como o trajeto de uma formiga entre dois vértices andando só pelas faces, resolve-se planificando as faces envolvidas e traçando o segmento de reta entre os pontos no plano. Como há várias planificações possíveis, calculamos o comprimento em cada uma e ficamos com o menor: a formiga escolhe a abertura mais favorável.

## 3. Aprofundamento Técnico e Mecanismos

A otimização de embalagens pergunta: fixado o volume, qual caixa gasta menos material? Para o paralelepípedo, a resposta é o cubo. Com volume $1000$ cm$^3$, o cubo de aresta $10$ cm tem área $600$ cm$^2$; uma caixa $20$ por $10$ por $5$ cm, mesmo volume, tem área $700$ cm$^2$; e uma caixa muito achatada gasta ainda mais. Dimensões equilibradas economizam superfície, e é por isso que embalagens extremas só existem por motivos de transporte ou prateleira.

Quando a caixa é aberta, sem tampa, o ótimo muda: para base quadrada e volume fixo, a altura ótima é metade do lado da base. Esse resultado sai igualando as contribuições de área, e questões de otimização escolar costumam pedir apenas comparar candidatos dados, não deduzir o ótimo: calcule área e volume de cada opção e compare a razão entre eles.

Seções oblíquas de um cubo geram polígonos de $3$ a $6$ lados: triângulos, quadriláteros, pentágonos e hexágonos, nunca heptágonos, porque o plano intercepta no máximo uma vez cada uma das $6$ faces. O hexágono regular obtido cortando pelo centro, perpendicularmente à diagonal do espaço, é um clássico de visualização espacial cobrado em provas de desenho e de matemática.

Por fim, prismas inscritos e circunscritos: o maior prisma de base quadrada dentro de um cilindro, ou o prisma triangular dentro de um cubo, pedem relacionar medidas pela diagonal. A estratégia é desenhar a seção que contém as medidas críticas, geralmente um retângulo ou triângulo retângulo, e deixar Pitágoras amarrar as dimensões antes de calcular volume ou área.

## 4. Como o ENEM Cobra e Pegadinhas

Nas questões avançadas, o enunciado raramente diz prisma truncado ou caminho mínimo com esses nomes: fala de piscina com fundo inclinado, formiga sobre a caixa, embalagem econômica. Traduzir a situação para o modelo geométrico é metade da resolução; a outra metade é executar a conta sem trocar altura por aresta nem esquecer faces.

Pegadinhas: no tronco, usar a maior aresta lateral como altura em vez da média; no caminho da formiga, medir a diagonal do espaço, que atravessa o interior, quando o trajeto é só pela superfície; na otimização, comparar áreas sem fixar o volume, ou volumes sem fixar a área, trocando o que é dado pelo que é pedido.

Também cuidado com sólidos compostos em que a peça retirada atravessa o bloco inteiro, como um túnel prismático: o volume retirado é o do prisma do túnel, com base igual à seção do furo e altura igual ao comprimento atravessado. Identificar a seção do furo é o passo que destrava a questão.

A otimização também aparece na forma de razão entre volume e área, chamada de eficiência da embalagem: quanto maior o volume guardado por unidade de material, mais econômica é a caixa. Para sólidos semelhantes, essa razão cresce com o tamanho, porque o volume escala com o cubo e a área com o quadrado; embalagens grandes são, nesse sentido, mais eficientes que as pequenas, o que explica economicamente os tamanhos familiares e industriais. Comparar duas embalagens pela razão volume por área, e não só pelo preço, é uma leitura de consumidor que as questões de matemática financeira e geometria gostam de combinar.

Nos sólidos compostos, um desenho esquemático com as peças nomeadas evita o erro mais comum, que é somar volumes de peças que se sobrepõem. Antes de calcular, marque no esboço onde termina uma peça e começa a outra, e confira se a união das peças recompõe exatamente o sólido, sem sobras nem buracos. Essa conferência visual, de poucos segundos, vale mais que refazer a aritmética, porque erro de decomposição não aparece na conta: ele aparece no modelo, e só o desenho o denuncia.

Também vale registrar que planificação não serve só para o caminho da formiga: ela decide se uma embalagem pode ser cortada de uma folha de papelão de tamanho dado, quanto desperdício sobra nas bordas e onde ficam as abas de colagem. Problemas de produção industrial combinam área da planificação com dimensões da folha, e a melhor abertura nem sempre é a de menor perímetro, e sim a que encaixa melhor no retângulo disponível. Geometria, aqui, vira decisão de fábrica.

## 5. Exemplo Resolvido Passo a Passo

Uma formiga está num vértice de uma caixa retangular de dimensões $3$, $4$ e $5$ cm e quer chegar ao vértice oposto andando apenas sobre a superfície. Determine o comprimento do caminho mais curto possível.

Passo um: planificamos duas faces adjacentes, formando um retângulo, e o caminho vira a diagonal desse retângulo. Há três aberturas possíveis, conforme o par de faces escolhido: retângulos de lados $3$ e $4 + 5 = 9$, $4$ e $3 + 5 = 8$, ou $5$ e $3 + 4 = 7$. Passo dois: as diagonais medem $\sqrt{9 + 81} = \sqrt{90}$, $\sqrt{16 + 64} = \sqrt{80}$ e $\sqrt{25 + 49} = \sqrt{74}$. Passo três: o menor é $\sqrt{74}$ cm, aproximadamente $8{,}6$ cm, obtido abrindo as faces de modo que a maior dimensão fique sozinha de um lado do retângulo. A diagonal do espaço, $\sqrt{50}$, seria menor, mas atravessa o interior e não é permitida.

## Pontos-chave

- Prisma truncado: $V = A_b$ vezes a média das arestas laterais do tronco.
- Sólidos compostos: somar peças coladas e subtrair peças retiradas, sem contar região comum duas vezes.
- Caminho mínimo sobre a superfície: planificar as faces e traçar o segmento de reta; testar as aberturas.
- Para volume fixo, o cubo é o paralelepípedo de menor área total; dimensões equilibradas economizam material.
- Seção plana de um cubo tem no máximo $6$ lados, um por face interceptada.
- Túnel prismático retirado de um bloco: volume igual à seção do furo vezes o comprimento atravessado.

## Fontes

- DOLCE, Osvaldo; POMPEO, José Nicolau. Fundamentos de Matemática Elementar, volume 10: Geometria Espacial. São Paulo: Atual.
- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
