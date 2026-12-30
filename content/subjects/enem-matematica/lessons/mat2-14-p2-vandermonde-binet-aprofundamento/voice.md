# Podcast da Aula — 14.2 - Vandermonde e Binet (Aprofundamento)

- Matéria: Matemática
- Tema: Vandermonde e Binet
- Formato: Podcast 2 Apresentadores (Clara & Lucas)
- Duração estimada: 6 minutos

## Roteiro / transcrição

**Clara:** Na forma clássica, Vandermonde tem primeira linha de uns e potências descendo pelas colunas. Nas provas, ela aparece disfarçada: transposta, com fator comum numa fila ou com os característicos em outra ordem, e o trabalho é enxergar a estrutura sob o disfarce.

**Lucas:** Na forma transposta, as potências crescem ao longo das linhas e a primeira coluna é de uns. Como o determinante da transposta é igual ao da matriz, a fórmula não muda: produto das diferenças, seguindo a ordem dos característicos nas linhas.

**Clara:** Em ordem quatro são seis diferenças, uma para cada par de característicos. Com um, dois, três e quatro, o produto é um vezes dois vezes três vezes um vezes dois vezes um, total doze, sem expandir determinante algum.

**Lucas:** Quando a primeira linha não é de uns, mas de um mesmo número, há fator comum para extrair. Cada fila da qual extraímos um fator multiplica o determinante por esse fator, uma única vez por fila.

**Clara:** Se as potências começam deslocadas, com linhas a, b, c, depois os quadrados e depois os cubos, cada coluna tem o característico como fator comum. Extraindo a, b e c das colunas, voltamos à Vandermonde clássica.

**Lucas:** Do lado de Binet, o teorema vale para vários fatores: o determinante de A vezes B vezes C é o produto dos três determinantes. Combinando com transposta e escalar, resolvemos expressões inteiras sem montar matriz alguma.

**Clara:** A aplicação mais importante é o determinante da inversa. Como A vezes a inversa é a identidade, Binet mostra que o determinante da inversa é o inverso do determinante de A. Se um vale quatro, o outro vale um quarto.

**Lucas:** Daí sai também que matriz invertível tem determinante diferente de zero. Se fosse zero, o produto com qualquer matriz teria determinante zero, e nunca chegaria ao determinante um da matriz identidade.

**Clara:** Outro fato útil: o determinante de A vezes B é igual ao de B vezes A, sempre. Isso vale mesmo quando os produtos são matrizes diferentes, porque Binet só enxerga os determinantes, não as matrizes.

**Lucas:** Com parâmetro entre os característicos, a fórmula fatorada entrega as raízes. Se os característicos são um, dois e x, o determinante é x menos um vezes x menos dois, e zera exatamente quando x repete um característico.

**Clara:** A pegadinha de sinal mais comum é trocar colunas sem perceber. Trocar duas colunas inverte o sinal do determinante, então anote os característicos na ordem em que aparecem antes de montar as diferenças.

**Lucas:** Outra armadilha é extrair fator comum de uma fila e esquecer de multiplicar o determinante por ele. E o contrário também acontece: tratar como fator da matriz inteira algo que está em uma fila só.

**Clara:** Em Binet, os erros clássicos são aplicar o teorema à soma, esquecer o expoente do escalar e concluir que A vezes B é igual a B vezes A só porque os determinantes coincidem.

**Lucas:** Também aparece o pedido do determinante da inversa de uma matriz com determinante zero. Essa inversa simplesmente não existe, e a resposta correta é reconhecer a impossibilidade, não inventar um número.

**Clara:** Cuidado ainda com a Vandermonde incompleta: se as potências pulam um expoente, como um, a e a ao cubo, a fórmula das diferenças não se aplica diretamente e é preciso voltar ao cálculo com propriedades.

**Lucas:** No exemplo da aula, as linhas traziam característicos três, um e dois, nessa ordem. As diferenças deram menos dois, menos um e um, e o determinante valeu dois, com o sinal conferido por uma troca de linhas.

**Clara:** O roteiro fica assim: identificar característicos e ordem, extrair fatores comuns das filas e só então multiplicar as diferenças. Em produto, potência, transposta ou inversa, o caminho é Binet com o escalar elevado à ordem.

**Lucas:** Nos dois temas, o ponto frágil é o sinal. Ordem dos característicos, número de trocas de filas e sinal de cada determinante merecem uma conferência rápida antes da multiplicação final.

**Clara:** Um teste de sanidade útil: característicos em ordem estritamente crescente geram todas as diferenças positivas e determinante positivo. Se o resultado sair negativo, alguma diferença foi montada na ordem trocada e vale revisar.

**Lucas:** Do lado de Binet, confira a paridade da ordem com escalar negativo: em ordem três, o determinante de menos A é o oposto do determinante de A; em ordem dois, os dois determinantes são iguais.
