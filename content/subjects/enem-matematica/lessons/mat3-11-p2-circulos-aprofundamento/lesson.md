# 11.2 - Círculos (Aprofundamento)

## 1. Intuição e Cenário Real

Uma fatia de pizza, o vão de uma porta giratória, a pista de atletismo com dois semicírculos nas pontas, o anel de uma rosquinha e a região entre duas praças concêntricas: quase nunca o problema real pede o círculo inteiro. Pede um pedaço dele, ou a diferença entre dois círculos, ou uma figura montada com pedaços circulares e poligonais. Esta parte é sobre fatiar o círculo com método.

As três fatias clássicas têm nome próprio. O **setor circular** é a fatia delimitada por dois raios e o arco entre eles, como a fatia de pizza com a ponta no centro. O **segmento circular** é a região entre uma corda e o arco correspondente, a fatia sem a ponta. A **coroa circular** é o anel entre dois círculos de mesmo centro e raios diferentes. Dominadas essas três, qualquer área sombreada vira uma soma ou subtração de regiões conhecidas.

A ideia unificadora é a proporcionalidade: um setor de ângulo $\theta$ é a fração $\dfrac{\theta}{360^\circ}$ do círculo inteiro, tanto em área quanto em arco. Todo o resto, segmento, coroa, semicírculo e figuras compostas, é aritmética de regiões: somar o que entra, subtrair o que sai, e nunca calcular diretamente uma região complicada se ela é diferença de duas simples.

![Diagrama de setor, segmento e coroa circulares com suas fórmulas de área](images/circulos-aprofundamento.svg)

## 2. Fundamentos Básicos

O setor circular de raio $r$ e ângulo central $\theta$, em graus, tem área $A_{setor} = \dfrac{\theta}{360^\circ} \cdot \pi r^2$ e arco $\ell = \dfrac{\theta}{360^\circ} \cdot 2\pi r$. Com $\theta$ em radianos, as fórmulas encurtam para $A_{setor} = \dfrac{1}{2} r^2 \theta$ e $\ell = r\theta$, de onde também segue $A_{setor} = \dfrac{\ell r}{2}$, metade do produto do arco pelo raio, lembrando a área do triângulo. O perímetro do setor inclui os dois raios: $P = 2r + \ell$, detalhe frequentemente esquecido quando se pede a cerca da fatia, e não só o arco.

O **semicírculo** é o setor de $180^\circ$: área $\dfrac{\pi r^2}{2}$ e arco $\pi r$. Seu perímetro, porém, é $\pi r + 2r$, pois inclui o diâmetro que fecha a região. O quarto de círculo, setor de $90^\circ$, tem área $\dfrac{\pi r^2}{4}$. Esses dois casos aparecem em janelas, túneis, pistas e figuras compostas, e o erro típico é esquecer o lado reto no perímetro ou contar o diâmetro duas vezes ao juntar dois semicírculos.

A coroa circular de raio externo $R$ e raio interno $r$ tem área $A_{coroa} = \pi R^2 - \pi r^2 = \pi (R^2 - r^2)$. Atenção ao parêntese: subtraem-se os quadrados, e não se eleva ao quadrado a diferença dos raios. Uma coroa com $R = 10$ cm e $r = 6$ cm tem área $\pi (100 - 36) = 64\pi \approx 201$ cm², e não $\pi (10-6)^2 = 16\pi$. A largura do anel é $R - r$, mas a área depende também do tamanho absoluto: anéis de mesma largura em círculos maiores têm área maior.

O segmento circular menor, entre a corda $AB$ e o arco menor $AB$, obtém-se subtraindo do setor $OAB$ o triângulo $OAB$, onde $O$ é o centro: $A_{segmento} = A_{setor} - A_{triângulo}$. A área do triângulo isósceles de lados $r$, $r$ e ângulo $\theta$ entre eles é $\dfrac{1}{2} r^2 \operatorname{sen} \theta$. Logo, com $\theta$ em radianos, $A_{segmento} = \dfrac{r^2}{2} (\theta - \operatorname{sen} \theta)$. O segmento maior é o complementar: área do círculo menos o segmento menor.

## 3. Aprofundamento Técnico e Mecanismos

A estratégia geral para áreas sombreadas é decompor. Diante de uma figura, pergunte: ela é soma de quais regiões simples? É diferença entre quais? Há simetria que permita rearranjar pedaços? Um exemplo clássico é a região entre um quadrado de lado $2r$ e o círculo inscrito de raio $r$: área $4r^2 - \pi r^2 = r^2 (4 - \pi)$, os quatro cantinhos fora do círculo. O complementar, círculo menos quadrado inscrito de diagonal $2r$, usa o lado $r\sqrt{2}$ e área $2r^2$, resultando em $\pi r^2 - 2r^2$.

Outro clássico é a **lúnula** e as regiões entre semicírculos: quando dois semicírculos são construídos sobre os catetos de um triângulo retângulo e um terceiro sobre a hipotenusa, as áreas se compensam pelo teorema de Pitágoras, pois as áreas dos semicírculos são proporcionais aos quadrados dos diâmetros. Esse tipo de cancelamento, em que $\pi$ some da resposta, é sinal de figura bem montada e aparece em questões que parecem difíceis, mas se resolvem por soma e subtração cuidadosas.

Em pistas e figuras com trechos retos e curvos, separe perímetro e área com disciplina. Uma pista em formato de estádio, retângulo de lados $a$ e $2r$ com dois semicírculos de raio $r$ nas pontas, tem perímetro $2a + 2\pi r$, pois os dois semicírculos formam uma circunferência inteira, e área $2ar + \pi r^2$, retângulo mais círculo inteiro. Reconhecer que os pedaços se completam evita contar diâmetros internos, que não fazem parte nem do contorno externo nem da fronteira da região.

Também é comum o caminho inverso: dada a área do setor e o raio, recuperar o ângulo; dado o arco e o raio, recuperar o setor por $A = \dfrac{\ell r}{2}$. Um setor de raio $6$ cm e arco $4\pi$ cm tem área $\dfrac{4\pi \cdot 6}{2} = 12\pi$ cm², sem precisar do ângulo, que seria $\theta = \dfrac{\ell}{r} = \dfrac{2\pi}{3}$ radianos, ou $120^\circ$. Guardar as três formas da área do setor, por ângulo em graus, por radianos e por arco, dá flexibilidade para usar o dado que o enunciado entregar.

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM, setores, coroas e áreas sombreadas aparecem em praças, jardins, pistas, peças mecânicas, logotipos e regiões de irrigação parcial. A figura costuma vir desenhada, e a habilidade cobrada é enxergar a decomposição: o que é círculo inteiro, o que é metade, o que foi retirado. Antes de qualquer conta, redesenhe mentalmente a região como soma e diferença de peças nomeáveis; se uma peça não tem nome, provavelmente a decomposição está errada.

As pegadinhas se repetem: elevar ao quadrado a diferença dos raios na coroa; esquecer os raios no perímetro do setor e o diâmetro no perímetro do semicírculo; usar o ângulo do setor maior quando a região é o setor menor, ou o contrário; e confundir segmento com setor, incluindo o triângulo que deveria sair. Outra é tratar a área sombreada como se fosse a região complementar, aquela que não foi pintada; conferir com uma estimativa, a parte sombreada é maior ou menor que a metade da figura, pega esse erro.

Há ainda a armadilha das unidades e da aproximação de $\pi$: áreas compostas misturam termos com $\pi$ e termos sem, como $100 - 25\pi$, e só no fim se substitui $\pi \approx 3{,}14$. Substituir cedo demais acumula erro e pode trocar a alternativa. E quando a questão pede a área a ser pintada, gramada ou pavimentada, confira se bordas, calçadas e coroas de largura dada entram ou saem da conta: largura de calçada é diferença de raios, e a área dela é uma coroa.

## 5. Exemplo Resolvido Passo a Passo

Um jardim circular de raio $10$ m tem uma fonte circular central de raio $4$ m e uma calçada em forma de coroa de largura $2$ m junto à borda externa. Qual é a área de grama, usando $\pi \approx 3{,}14$?

Passo um: a grama ocupa a coroa entre a fonte, de raio $4$ m, e o início da calçada. Como a calçada tem largura $2$ m junto à borda de raio $10$ m, ela começa no raio $8$ m. Logo, a grama é a coroa de raio externo $8$ m e interno $4$ m.

Passo dois: $A = \pi (8^2 - 4^2) = \pi (64 - 16) = 48\pi \approx 48 \cdot 3{,}14 = 150{,}72$ m². Repare que subtraímos os quadrados, e não elevamos a diferença dos raios ao quadrado. Se a pergunta fosse a área da calçada, seria a coroa entre os raios $10$ m e $8$ m: $\pi (100 - 64) = 36\pi \approx 113{,}04$ m², menor que a da grama apesar de estar mais longe do centro, porque sua largura é menor.

## Pontos-chave

- Setor de ângulo $\theta$: área $\dfrac{\theta}{360^\circ} \pi r^2 = \dfrac{1}{2} r^2 \theta = \dfrac{\ell r}{2}$; perímetro $2r + \ell$.
- Semicírculo: área $\dfrac{\pi r^2}{2}$, perímetro $\pi r + 2r$, incluindo o diâmetro.
- Coroa: $A = \pi (R^2 - r^2)$; subtraem-se os quadrados, nunca o quadrado da diferença.
- Segmento menor: setor menos triângulo, $A = \dfrac{r^2}{2} (\theta - \operatorname{sen} \theta)$ com $\theta$ em radianos.
- Área sombreada é soma e diferença de regiões simples; pedaços que se completam viram círculo inteiro.

## Fontes

- DOLCE, Osvaldo; POMPEO, José Nicolau. Fundamentos de Matemática Elementar, volume 9: Geometria Plana. São Paulo: Atual.
- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
