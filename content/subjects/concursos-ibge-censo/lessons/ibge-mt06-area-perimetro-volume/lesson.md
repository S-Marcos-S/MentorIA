# 29 - Área, perímetro e volume

Cercar um pasto, plantar uma lavoura e encher um tanque são três perguntas diferentes que a geometria responde com três medidas diferentes: o **perímetro** mede o contorno, a **área** mede a superfície e o **volume** mede o espaço ocupado. Confundir essas três medidas é o erro mais comum nas questões de geometria da prova do Recenseador, e quase sempre a unidade entrega a resposta: perímetro em metros, área em metros quadrados, volume em metros cúbicos.

![Diagrama de área, perímetro e volume](images/ibge-mt06-area-perimetro-volume-diagrama.svg)

## 1. Intuição e Cenário Real

Imagine um pasto retangular de 80 metros de frente por 50 metros de fundo. Para **cercar** o pasto, o produtor precisa de arame ao redor de todo o contorno: $80 + 50 + 80 + 50 = 260$ metros de cerca. Para **plantar** capim em toda a superfície, importa o que cabe dentro: $80 \times 50 = 4.000$ metros quadrados, ou 0,4 hectare. Se nesse pasto houver um tanque retangular de 4 metros de comprimento, 3 de largura e 2 de altura, para **guardar** água importa o espaço interno: $4 \times 3 \times 2 = 24$ metros cúbicos, ou 24.000 litros.

Repare que os três números, 260, 4.000 e 24, respondem a perguntas diferentes sobre objetos parecidos. A prova costuma dar as mesmas dimensões e perguntar ora a cerca, ora a plantação, ora a capacidade. Ler o verbo do enunciado, cercar, cobrir, plantar, encher, guardar, é o primeiro passo para escolher a fórmula certa.

## 2. Fundamentos Básicos

O **perímetro** de uma figura plana é a soma das medidas de todos os lados, o comprimento do contorno. Num retângulo de lados $a$ e $b$, o perímetro é $P = 2a + 2b$. Num quadrado de lado $L$, é $P = 4L$. Num triângulo, somam-se os três lados. A unidade é de comprimento: metros, quilômetros, centímetros. Se a cerca tiver um portão de 4 metros sem arame, subtrai-se o portão do perímetro. Se a cerca der duas voltas de arame, multiplica-se o perímetro por 2.

A **área** mede a superfície. As fórmulas essenciais são: **retângulo**, $A = \text{base} \times \text{altura}$; **quadrado**, $A = L^2$; **triângulo**, $A = \frac{\text{base} \times \text{altura}}{2}$, metade do retângulo de mesma base e altura; **paralelogramo**, $A = \text{base} \times \text{altura}$, com a altura medida perpendicularmente à base, e não o lado inclinado; **trapézio**, $A = \frac{(B + b) \times h}{2}$, com as duas bases paralelas e a altura entre elas; e **círculo**, $A = \pi r^2$, com $r$ sendo o raio e $\pi$ aproximadamente 3,14. O **comprimento da circunferência** é $C = 2\pi r$. A unidade de área é quadrada: m², km², hectares.

O **volume** mede o espaço ocupado por um sólido. Para a **caixa retangular** (paralelepípedo) de dimensões $a$, $b$ e $c$, o volume é $V = a \times b \times c$. Para o **cubo** de aresta $L$, é $V = L^3$. Para o **cilindro** de raio $r$ e altura $h$, é $V = \pi r^2 h$, a área da base circular vezes a altura. A unidade é cúbica: m³, cm³, e a ponte com a capacidade é $1 \text{ m}^3 = 1.000 \text{ L}$.

## 3. Aprofundamento Técnico e Mecanismos

Figuras irregulares se resolvem por **decomposição**: divide-se o terreno em retângulos e triângulos conhecidos, calcula-se a área de cada parte e somam-se os resultados. Um terreno em forma de L, por exemplo, pode ser dividido em dois retângulos. O cuidado é não contar nenhuma parte duas vezes nem esquecer pedaços. Para o perímetro de figuras irregulares, somam-se todos os lados do contorno, incluindo os lados internos do L, que muita gente esquece.

Área e perímetro não variam juntos de forma simples. Um retângulo de 10 m por 10 m tem perímetro 40 m e área 100 m². Outro de 18 m por 2 m também tem perímetro 40 m, mas área de apenas 36 m². Mesmo perímetro, áreas bem diferentes: entre os retângulos de mesmo perímetro, o quadrado é o de maior área. Do mesmo modo, dobrar os lados de uma figura dobra o perímetro, mas multiplica a área por 4, pois a área depende do quadrado das medidas. Um quadrado de lado 5 m tem área 25 m²; com lado 10 m, a área é 100 m², quatro vezes maior.

Nos problemas de tanque e reservatório, o volume útil nem sempre é o volume total: se o tanque é enchido até 80% da altura, o volume de água é 80% do volume total, pois a base é a mesma. Um tanque de $4 \times 3 \times 2$ m tem volume total de 24 m³; cheio até 1,5 m de altura, guarda $4 \times 3 \times 1{,}5 = 18$ m³, ou 18.000 litros. E para saber a altura que a água atinge dado o volume, divide-se o volume pela área da base: $18 \div 12 = 1{,}5$ m.

Também aparece a conversão entre área calculada e hectares. Uma lavoura retangular de 400 m por 250 m tem área de $400 \times 250 = 100.000 \text{ m}^2$, exatamente 10 hectares. Uma área circular de irrigação por pivô central com raio de 100 m tem área $A = 3{,}14 \times 100^2 = 31.400 \text{ m}^2$, ou 3,14 hectares. O pivô central é o exemplo perfeito de círculo no campo, e a questão costuma pedir a área irrigada em hectares.

## 4. Como a Prova Cobra e Pegadinhas

A pegadinha central é **trocar área por perímetro**: dar as dimensões de um terreno e perguntar quantos metros de cerca são necessários, esperando que o candidato multiplique os lados. A unidade da resposta denuncia: cerca se mede em metros, plantação em metros quadrados ou hectares, água guardada em metros cúbicos ou litros. A segunda pegadinha é usar o **diâmetro no lugar do raio** no círculo e no cilindro: se o diâmetro é 20 m, o raio é 10 m, e a área é $3{,}14 \times 10^2 = 314 \text{ m}^2$, e não $3{,}14 \times 20^2$. A terceira é esquecer de **dividir por 2** na área do triângulo e do trapézio. A quarta é ignorar o portão, a volta dupla do arame ou a parte já cercada por um rio ou por uma estrada, detalhes que mudam o perímetro útil.

Antes de entregar, confira a ordem de grandeza: um pasto de 80 m por 50 m não pode ter área de 260 m², pois só a frente já tem 80 m; e um tanque de poucos metros não guarda 24.000 m³, e sim 24 m³, que são 24.000 litros.

## 5. Exemplo Resolvido Passo a Passo

Um produtor vai cercar um pasto retangular de 120 metros de comprimento por 80 metros de largura, deixando um portão de 5 metros sem arame. A cerca terá 3 fios de arame. Quantos metros de arame serão necessários? Qual é a área do pasto em hectares?

**Passo 1: calcular o perímetro.** $P = 2 \times 120 + 2 \times 80 = 240 + 160 = 400$ metros de contorno.

**Passo 2: descontar o portão.** O trecho com arame em cada volta é $400 - 5 = 395$ metros.

**Passo 3: multiplicar pelos fios.** Com 3 fios, são $395 \times 3 = 1.185$ metros de arame.

**Passo 4: calcular a área.** $A = 120 \times 80 = 9.600 \text{ m}^2$. Em hectares: $9.600 \div 10.000 = 0{,}96$ ha, pouco menos de 1 hectare.

**Passo 5: conferir as unidades e a grandeza.** Arame em metros, 1.185 m, cerca de 1,2 km de fio, plausível para três voltas num pasto desse tamanho. Área em hectares, 0,96 ha. Resposta: **1.185 metros de arame** e área de **0,96 hectare**.

## Pontos-chave

- Perímetro é contorno, em metros; área é superfície, em metros quadrados; volume é espaço, em metros cúbicos. A unidade entrega a medida.
- Retângulo: área base vezes altura. Triângulo e trapézio: dividir por 2. Círculo: $\pi r^2$, com o raio, e não o diâmetro.
- Caixa: volume comprimento vezes largura vezes altura; cilindro: área da base vezes altura; 1 m³ guarda 1.000 litros.
- Figuras irregulares se decompõem em retângulos e triângulos; no perímetro, somam-se todos os lados do contorno.
- Mesmo perímetro pode ter áreas diferentes, e dobrar os lados multiplica a área por 4.

## Fontes

- BRASIL. Ministério da Educação. **Base Nacional Comum Curricular (BNCC)** — Matemática, Ensino Fundamental: geometria, áreas, perímetros e volumes.
- FUNDAÇÃO CESGRANRIO. **Edital nº 03/2026**, Anexo III — conteúdo programático de Matemática do Recenseador.
- IBGE/ENCE. **Conhecimentos básicos para o Censo Agropecuário, Florestal e Aquícola** — apostila oficial de apoio ao Recenseador.
- DANTE, Luiz Roberto. **Matemática: Contexto e Aplicações**. São Paulo: Ática.
- IMPA. **Portal da OBMEP** — material de geometria plana e espacial.
