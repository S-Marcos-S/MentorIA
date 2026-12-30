# 26 - Porcentagem

Dos 400 estabelecimentos de um setor, 320 já foram visitados: isso é 80% do trabalho. A área de pastagem cresceu 15% em dez anos. O preço da saca caiu 20% na entressafra. A **porcentagem** é a linguagem oficial para falar de partes, crescimentos e quedas, nos relatórios do IBGE e na prova do Recenseador. Ela parece simples, e é, desde que se responda sempre à pergunta central: **porcentagem de quê?** Quem identifica corretamente qual valor representa 100% acerta; quem confunde a base erra, mesmo fazendo a conta certa.

![Diagrama de porcentagem e fator multiplicativo](images/ibge-mt03-porcentagem-diagrama.svg)

## 1. Intuição e Cenário Real

Imagine dois setores censitários: no primeiro, 90 de 120 estabelecimentos já foram visitados; no segundo, 140 de 200. Em qual deles a coleta está mais adiantada? Em números absolutos, o segundo visitou mais. Em porcentagem, o primeiro concluiu $\frac{90}{120} = 0{,}75 = 75\%$ e o segundo, $\frac{140}{200} = 0{,}70 = 70\%$. O primeiro está proporcionalmente mais adiantado. É por isso que acompanhamentos de coleta, resultados de censo e notícias de economia usam porcentagem: ela coloca quantidades de tamanhos diferentes na mesma régua, a régua do **por cento**, isto é, de cada cem.

A mesma régua mede mudanças. Se o rebanho de um município passou de 80 mil para 92 mil cabeças, o aumento foi de 12 mil cabeças, mas a notícia dirá que cresceu 15%, porque 12 mil é 15% de 80 mil. O valor inicial é a base, o 100%. Guardar isso é metade da aula.

## 2. Fundamentos Básicos

**Porcentagem** é uma razão de denominador 100: $15\% = \frac{15}{100} = 0{,}15$. Calcular 15% de 240 é multiplicar: $0{,}15 \times 240 = 36$. Também vale o caminho mental: 10% de 240 é 24 e 5% é 12, somando 36. Para saber quanto uma parte representa do todo, divide-se a parte pelo todo e multiplica-se por 100: 36 de 240 corresponde a $\frac{36}{240} = 0{,}15 = 15\%$. E para achar o todo conhecendo uma parte e seu percentual, divide-se a parte pelo percentual em decimal: se 36 estabelecimentos são 15% do setor, o setor tem $36 \div 0{,}15 = 240$ estabelecimentos.

Frações, decimais e porcentagens são três escritas do mesmo número, e converter entre elas acelera a prova: $\frac{1}{2} = 0{,}5 = 50\%$; $\frac{1}{4} = 25\%$; $\frac{1}{5} = 20\%$; $\frac{3}{4} = 75\%$; $\frac{1}{10} = 10\%$; $\frac{3}{8} = 37{,}5\%$. Quando a questão diz que três quartos dos estabelecimentos têm energia elétrica, ela está dizendo 75%.

O método mais seguro para aumentos e descontos é o **fator multiplicativo**. Aumento de 15% significa multiplicar por $1{,}15$, pois o novo valor é 100% mais 15%, ou seja, 115% do original. Desconto de 20% significa multiplicar por $0{,}80$, pois restam 80% do original. Exemplo: uma saca de 200 reais com desconto de 20% passa a custar $200 \times 0{,}80 = 160$ reais. Um rebanho de 80 mil cabeças com aumento de 15% passa a $80.000 \times 1{,}15 = 92.000$ cabeças. Um único fator substitui as duas contas de calcular a parte e somar ou subtrair.

## 3. Aprofundamento Técnico e Mecanismos

**Porcentagens sucessivas não se somam: multiplicam-se os fatores.** Um produto de 200 reais com desconto de 20% e depois novo desconto de 10% sobre o preço já reduzido custa $200 \times 0{,}80 \times 0{,}90 = 144$ reais. O desconto total foi de 200 para 144, ou seja, $\frac{56}{200} = 28\%$, e não 30%, porque o segundo desconto incidiu sobre 160, e não sobre 200. Do mesmo modo, um aumento de 10% seguido de desconto de 10% não volta ao valor original: $200 \times 1{,}10 \times 0{,}90 = 198$ reais, uma perda de 1%, pois o desconto incide sobre o valor já aumentado.

Para **voltar ao valor original**, divide-se pelo fator, nunca se soma a porcentagem de volta. Se após um desconto de 20% o preço é 160 reais, o original é $160 \div 0{,}80 = 200$ reais. Somar 20% de 160 daria 192, que está errado, porque os 20% do desconto incidiram sobre 200. Da mesma forma, se após um aumento de 25% um valor chegou a 250, o original é $250 \div 1{,}25 = 200$. A regra é simétrica: aplicou multiplicando, volta dividindo.

A **variação percentual** é calculada sobre o valor inicial: $\text{variação} = \frac{\text{valor final} - \text{valor inicial}}{\text{valor inicial}} \times 100$. Se o preço da saca sobe de 80 para 92 reais, a variação é $\frac{12}{80} = 0{,}15$, um aumento de 15%. Note a **assimetria**: voltar de 92 para 80 é uma queda de $\frac{12}{92}$, aproximadamente 13%, e não de 15%, porque a base mudou. Quem calcula a variação sobre o valor final erra sempre que os valores são diferentes.

Outra distinção cobrada é entre **total** e **excesso**. Se o recomendado é consumir 10 gramas de um insumo por planta e um produtor usa 30 gramas, o consumo total é 300% do recomendado, mas o excesso é de 20 gramas, ou seja, 200% acima do recomendado. Do mesmo modo, produzir 150 sacas quando a meta era 100 significa atingir 150% da meta, superando-a em 50%. Ler se a questão pede o total ou quanto passou dele evita a troca.

Por fim, porcentagem também aparece como **ponto percentual**, que é diferente de variação percentual. Se a participação da agricultura familiar passou de 40% para 50% dos estabelecimentos, ela subiu 10 pontos percentuais, o que corresponde a um aumento relativo de $\frac{10}{40} = 25\%$. As duas leituras são verdadeiras, mas respondem a perguntas diferentes, e a prova gosta de trocá-las.

## 4. Como a Prova Cobra e Pegadinhas

A pegadinha número um é a **base errada**: calcular a porcentagem sobre o valor final quando ela incide sobre o inicial, como no retorno ao preço original. A segunda é **somar porcentagens sucessivas**, tratando 20% mais 10% de desconto como 30%. A terceira é achar que **aumentar e descontar o mesmo percentual** volta ao ponto de partida. A quarta é confundir **ponto percentual** com variação percentual. E a quinta é esquecer que uma porcentagem pode passar de 100%: 150% de 80 é 120, um valor maior que a base, o que é perfeitamente possível quando se fala de crescimento ou de metas superadas.

Um antídoto simples: antes de calcular, escreva ao lado do número **quem é o 100%**. Se a frase é desconto de 20% sobre o preço, o preço é o 100%. Se é aumento de 15% em relação ao ano passado, o ano passado é o 100%. Com a base identificada, a conta vira uma multiplicação ou uma divisão pelo fator.

## 5. Exemplo Resolvido Passo a Passo

Um setor censitário tem 400 estabelecimentos. Na primeira semana, a equipe visitou 35% deles. Na segunda semana, visitou 50% dos que restavam. Quantos estabelecimentos ainda faltam visitar?

**Passo 1: identificar a primeira base.** Os 35% incidem sobre os 400 estabelecimentos do setor: $0{,}35 \times 400 = 140$ visitados. Restam $400 - 140 = 260$.

**Passo 2: identificar a segunda base.** Os 50% da segunda semana incidem sobre os 260 restantes, e não sobre os 400 originais: $0{,}50 \times 260 = 130$ visitados.

**Passo 3: somar e subtrair.** Visitados no total: $140 + 130 = 270$. Faltam $400 - 270 = 130$ estabelecimentos.

**Passo 4: conferir pelo fator.** Restou $1 - 0{,}35 = 0{,}65$ após a primeira semana e metade disso após a segunda: $400 \times 0{,}65 \times 0{,}50 = 130$. As duas vias concordam.

**Passo 5: teste de sanidade.** Se os percentuais fossem somados, 35% mais 50% dariam 85% visitados e faltariam apenas 60, o que subestima o restante, porque a segunda porcentagem incidiu sobre uma base menor. Resposta: **faltam 130 estabelecimentos**, ou seja, 32,5% do setor.

## Pontos-chave

- Porcentagem é razão de denominador 100; antes de calcular, identifique quem representa 100%.
- Aumento e desconto se fazem pelo fator multiplicativo: mais 15% é vezes 1,15; menos 20% é vezes 0,80.
- Porcentagens sucessivas multiplicam os fatores, nunca se somam.
- Para voltar ao valor original, divide-se pelo fator; somar a porcentagem de volta está errado.
- Variação percentual é sobre o valor inicial, e ponto percentual não é a mesma coisa que variação percentual.

## Fontes

- BRASIL. Ministério da Educação. **Base Nacional Comum Curricular (BNCC)** — Matemática, Ensino Fundamental: porcentagens, acréscimos e decréscimos.
- FUNDAÇÃO CESGRANRIO. **Edital nº 03/2026**, Anexo III — conteúdo programático de Matemática do Recenseador.
- IBGE/ENCE. **Conhecimentos básicos para o Censo Agropecuário, Florestal e Aquícola** — apostila oficial de apoio ao Recenseador.
- DANTE, Luiz Roberto. **Matemática: Contexto e Aplicações**. São Paulo: Ática.
- IMPA. **Portal da OBMEP** — material de porcentagem e matemática financeira básica.
