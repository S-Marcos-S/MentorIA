# 07 - Revisão Geral de Matemática

## 1. Intuição e Cenário Real

Uma revisão geral não é reler tudo do zero: é amarrar, em pouco tempo, os pares de ideias que a prova adora confundir. Pense num terreno em forma de trapézio, numa nota final com pesos diferentes, num gráfico de maré que sobe e desce como uma senoide e numa faixa de valores permitidos desenhada numa reta. São situações diferentes, mas o erro costuma nascer no mesmo lugar: trocar uma definição pela vizinha. Complementar por suplementar, bolinha aberta por fechada, amplitude por período, média simples por ponderada.

Esta aula organiza esse mapa em cinco frentes: ângulos e radianos, quadriláteros, números e conjuntos, médias e desvio padrão, e transformações da função seno. Antes de calcular, nomeie o que o enunciado pede, confira unidade e condições, e só então aplique a fórmula: as alternativas erradas do ENEM nascem de trocas pequenas e plausíveis.

## 2. Fundamentos Básicos

Dois ângulos são **complementares** quando somam **90°**, **suplementares** quando somam **180°** e **replementares** quando somam **360°**. O complementar de 37° é 53°, o suplementar de 37° é 143° e o replementar de 37° é 323°. A medida em **radianos** liga ângulo e comprimento de arco: **180° = π rad** e **360° = 2π rad**, de modo que 90° corresponde a π/2 rad e 60° corresponde a π/3 rad. Para converter, basta a proporção com π rad valendo 180°.

Nos quadriláteros, o **trapézio** tem pelo menos um par de lados paralelos, as bases maior B e menor b. Os **ângulos consecutivos** junto a um mesmo lado não paralelo são **suplementares**, pois são colaterais internos entre paralelas. A **base média** do trapézio, segmento que une os pontos médios dos lados não paralelos, mede **(B + b)/2**, e a **área** vale **(B + b) · h/2**, com h sendo a distância entre as bases. O **paralelogramo** tem lados opostos paralelos e congruentes, ângulos opostos congruentes, ângulos consecutivos suplementares e diagonais que se cortam no ponto médio; a diagonal, porém, nem sempre é bissetriz. O **losango** é o paralelogramo de quatro lados iguais, com diagonais perpendiculares e bissetrizes dos ângulos. O **quadrado** junta tudo: quatro lados iguais, quatro ângulos de 90°, diagonais iguais, perpendiculares e bissetrizes. Um losango com um ângulo reto é necessariamente um quadrado, e vale a hierarquia: todo quadrado é losango e retângulo, todo losango é paralelogramo e todo paralelogramo é trapézio, na definição inclusiva de trapézio.

Em conjuntos, **pertence** (∈) relaciona um elemento a um conjunto, enquanto **contido** (⊂) relaciona um conjunto a outro. Se A = {1, 2, {3}}, então 1 ∈ A e {3} ∈ A, porque {3} aparece como elemento; já 3 ∉ A e {1} ∉ A. Por outro lado, {{3}} ⊂ A e {1, 2} ⊂ A, pois todos os elementos desses conjuntos estão em A. Nos intervalos da reta real, a **bolinha aberta** exclui o extremo e a **bolinha fechada** inclui: [2, 5) contém o 2, mas não contém o 5, embora contenha valores tão próximos de 5 quanto se queira, como 4,999. O zero é **neutro**: não é positivo nem negativo, e deve ser excluído quando o enunciado fala só de positivos ou só de negativos.

Nas operações, o **resto máximo** de uma divisão por um divisor d é **d − 1**, porque resto igual ao divisor ainda permitiria mais um no quociente. O **MMC**, mínimo múltiplo comum, resolve problemas de coincidência de ciclos, como dois ônibus que partem juntos e voltam a coincidir. **Racionalizar** um denominador com raiz é multiplicar numerador e denominador pelo conjugado, usando o produto notável **(a + b) · (a − b) = a² − b²**, que elimina a raiz do denominador. No método do **produto e soma**, as raízes de x² − Sx + P = 0 somam S e multiplicam P; assim, x² − 7x + 12 = 0 tem raízes 3 e 4, pois 3 + 4 = 7 e 3 · 4 = 12.

## 3. Aprofundamento Técnico e Mecanismos

As médias medem centros diferentes. A **média aritmética** de n valores é a soma dividida por n. A **média ponderada** multiplica cada valor pelo seu peso, soma os produtos e divide pela soma dos pesos, e não pela quantidade de valores. A **média geométrica** de valores positivos é a raiz de índice n do produto deles, adequada a crescimentos e taxas que se multiplicam. A **média harmônica** é o inverso da média aritmética dos inversos, isto é, n dividido pela soma dos inversos, adequada a velocidades médias em trechos de mesma distância. Para valores positivos vale sempre a ordem **média aritmética ≥ média geométrica ≥ média harmônica**, com igualdade somente quando todos os valores são iguais. Com 4 e 9, por exemplo, a aritmética é 6,5, a geométrica é 6 e a harmônica é 72/13, aproximadamente 5,54.

O **desvio padrão** mede dispersão em torno da média, na mesma unidade dos dados. Desvio padrão alto indica amostra heterogênea, com valores afastados da média e comportamento irregular; desvio padrão baixo indica amostra homogênea, com valores próximos da média e comportamento regular. Dois conjuntos podem ter a mesma média e desvios bem diferentes, e é exatamente essa comparação que o ENEM explora ao pedir o processo mais regular, mais estável ou mais previsível: em geral, o de menor desvio padrão, desde que as médias sejam comparáveis.

Entre duas retas paralelas, o **teorema dos bicos** trata de uma poligonal em zigue-zague: a soma dos ângulos dos bicos voltados para um lado iguala a soma dos ângulos dos bicos voltados para o outro lado. A justificativa é traçar, por cada vértice, uma paralela às duas retas, decompondo cada ângulo em ângulos alternos internos iguais aos das extremidades. É um atalho poderoso em figuras com várias dobras entre paralelas, desde que os bicos sejam classificados pelo lado para o qual apontam.

Nas transformações da função seno, cada parâmetro tem um papel próprio e intransferível. Em **f(x) = sen x + k**, somar k **desloca o gráfico na vertical**: sobe se k é positivo, desce se k é negativo, sem mudar amplitude nem período; a imagem passa a ser [k − 1, k + 1]. Em **f(x) = a · sen x**, o coeficiente a muda a **amplitude**, que passa a ser o módulo de a, esticando ou achatando a onda na vertical, sem mudar o período; a imagem é [−|a|, |a|]. Em **f(x) = sen(bx)**, o coeficiente b muda o **período**, que passa a ser **2π/|b|**: se b = 2, o período cai pela metade, valendo π, e a onda oscila duas vezes mais rápido; se b = 1/2, o período dobra, valendo 4π. A imagem continua [−1, 1]. Resumindo: fora do seno, mexe na altura; dentro, junto do x, mexe na largura do ciclo.

![Quadro comparativo: ângulos de 90, 180 e 360 graus e as transformações de sen x](images/angulos-e-transformacoes.webp)

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM raramente pede a definição isolada; ele a esconde num contexto e oferece alternativas geradas pelos erros clássicos. Na geometria, a pegadinha é usar a soma errada: complementar com 180°, suplementar com 90°, ou esquecer que ângulos consecutivos do trapézio e do paralelogramo somam 180°, enquanto os opostos do paralelogramo são iguais. Outra troca frequente é afirmar que toda diagonal de paralelogramo é bissetriz, o que só vale em casos especiais como losango e quadrado, ou negar que um quadrado seja losango e paralelogramo ao mesmo tempo.

Em conjuntos e intervalos, o erro é misturar pertence com contido e incluir o extremo da bolinha aberta. Em médias, é dividir a ponderada pela quantidade de notas em vez da soma dos pesos, ou aplicar média aritmética a velocidades em trechos iguais, situação da harmônica. Em estatística, é escolher o maior desvio padrão achando que ele indica melhor desempenho, quando regularidade pede o menor. Na função seno, a pegadinha clássica é dizer que sen(2x) tem período maior: o correto é o contrário, o período é π, metade do período de sen x, porque o argumento atinge 2π já quando x vale π.

A defesa é um ritual curto. Primeiro, sublinhe o pedido e a unidade da resposta: graus ou radianos, metros ou metros quadrados. Segundo, verifique as condições: valores positivos para geométrica e harmônica, extremo incluído ou não, bases paralelas identificadas. Terceiro, estime fronteiras: média entre o menor e o maior valor, área do trapézio entre b · h e B · h. Alternativa fora da fronteira está errada antes da conta fina.

## 5. Exemplo Resolvido Passo a Passo

Um terreno tem forma de trapézio, com bases de 18 m e 10 m e altura de 6 m. No mesmo lote, um canteiro triangular tem um ângulo de 35° e outro é o complementar dele. Determine a área do terreno, a base média do trapézio e o terceiro ângulo do triângulo, em radianos.

Primeiro, a área do trapézio usa a média das bases multiplicada pela altura: área = (18 + 10) · 6/2 = 28 · 3 = 84 m². Repare na unidade: metros vezes metros, metros quadrados. A base média é (18 + 10)/2 = 14 m, e note que a área também pode ser lida como base média vezes altura, 14 · 6 = 84 m², uma conferência rápida do resultado.

Depois, o complementar de 35° é 55°. Como os ângulos internos somam 180°, o terceiro mede 180° − 35° − 55° = 90°, ou seja, π/2 rad: o triângulo é retângulo. Conferência: área entre 60 e 108, base média entre 10 e 18, ângulos somando 180°. Tudo coerente.

## Pontos-chave

- Ângulos: complementares somam 90°, suplementares 180° (= π rad) e replementares 360° (= 2π rad); converta sempre conferindo a unidade pedida.
- Trapézio: ângulos consecutivos somam 180°, base média (B + b)/2 e área (B + b) · h/2; paralelogramo tem opostos iguais e diagonais com mesmo ponto médio, losango e quadrado têm diagonais bissetrizes, e entre paralelas vale o teorema dos bicos.
- Conjuntos e operações: pertence liga elemento a conjunto, contido liga conjunto a conjunto; bolinha aberta exclui o extremo, fechada inclui; resto máximo é divisor menos um; MMC resolve coincidência de ciclos; racionalizar usa o conjugado; produto e soma resolve quadráticas simples.
- Médias e dispersão: ponderada divide pela soma dos pesos; para valores positivos, aritmética ≥ geométrica ≥ harmônica; desvio padrão baixo indica regularidade, alto indica heterogeneidade.
- Seno transformado: somar k desloca na vertical, multiplicar por a muda a amplitude para |a| e sen(bx) muda o período para 2π/|b|; em sen(2x) o período cai pela metade e vale π.

## Fontes

- BRASIL. Ministério da Educação. Base Nacional Comum Curricular (BNCC): Matemática e suas Tecnologias no Ensino Médio. Brasília: MEC, 2018.
- BRASIL. Instituto Nacional de Estudos e Pesquisas Educacionais Anísio Teixeira (INEP). Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson; DOLCE, Osvaldo; DEGENSZAJN, David; PÉRIGO, Roberto; ALMEIDA, Nilze de. Matemática: Ciência e Aplicações. São Paulo: Saraiva.
