# 21.3 - Princípio Fundamental da Contagem (Avançado)

## 1. Intuição e Cenário Real

Com o princípio multiplicativo, restrições e complementar dominados, os problemas avançados combinam várias exigências ao mesmo tempo: duas pessoas precisam ficar juntas, ou justamente separadas; o código precisa de letra e dígito com condições simultâneas; os casos se sobrepõem e a soma direta contaria resultados duas vezes. A arte está em decompor o problema em contagens que o PFC resolve e recombiná-las sem dupla contagem.

Duas técnicas organizam quase tudo: o **bloco**, para elementos que devem ficar juntos, tratados como um único elemento que depois se permuta internamente; e o **complementar**, para elementos separados ou condições do tipo pelo menos um, contando o total e subtraindo o caso proibido. Quando os casos se sobrepõem, entra a **inclusão-exclusão**: somar os casos e subtrair a interseção contada duas vezes.

Nesta parte, aplicamos essas técnicas e fazemos a ponte para arranjos, permutações e combinações, que nada mais são que produtos do PFC com nomes próprios.

Fechando o tópico, vale registrar o mapa completo das técnicas: etapas multiplicam, casos excludentes somam, restrições ajustam fatores, complementar troca pelo menos um por total menos proibidos, bloco trata juntos, intercalação trata separados, inclusão-exclusão corrige sobreposição e divisão por fatorial corrige ordem que não importa. Cada técnica responde a uma estrutura do enunciado, e o problema avançado é apenas a combinação de duas ou três delas, decomposta com calma e recombinada sem dupla contagem.

![Diagrama escuro da contagem avançada: elementos juntos como bloco, separados por complementar ou intercalação e soma de casos excludentes](images/principio-fundamental-da-contagem.svg)

## 2. Fundamentos Básicos

Para elementos **juntos**, forme um bloco com eles e conte as ordenações tratando o bloco como um elemento só; depois, multiplique pelas permutações internas do bloco. Cinco pessoas em fila, com duas específicas sempre juntas: o bloco mais as outras três pessoas formam quatro elementos, ordenáveis de $4!$ maneiras, e dentro do bloco as duas pessoas trocam de lugar de $2!$ maneiras, total $4!\cdot2!=48$ filas.

Para elementos **separados**, há dois caminhos. O complementar subtrai os casos juntos do total: $5!-48=120-48=72$ filas com as duas pessoas não juntas. A intercalação ordena primeiro os demais elementos e encaixa os separados nos espaços entre eles, garantindo que nunca fiquem vizinhos. A escolha entre complementar e intercalação depende de quantos elementos precisam ficar separados e da força da exigência: não juntos é mais fraco que nenhum par vizinho.

Na **inclusão-exclusão** elementar, para contar resultados com a propriedade A ou a propriedade B, somamos os dois casos e subtraímos os que têm ambas, contados duas vezes. Números de dois algarismos que são pares ou múltiplos de cinco: pares são $45$, múltiplos de cinco são $18$, e pares múltiplos de cinco, isto é, múltiplos de dez, são $9$; total $45+18-9=54$.

Vale aprofundar a intercalação, porque ela resolve o que o complementar nem sempre alcança. Se três pessoas específicas não podem ficar vizinhas entre si, subtrair os casos juntos fica complicado, pois há vários jeitos de estarem juntas. A intercalação ordena primeiro as demais pessoas, criando espaços entre elas, e coloca cada pessoa restrita num espaço diferente, garantindo a separação total. Contar os espaços e as escolhas de espaços é, de novo, o princípio multiplicativo, agora aplicado à estrutura de encaixes da fila.

## 3. Aprofundamento Técnico e Mecanismos

A ponte para as fórmulas clássicas é direta. **Permutação** de $n$ elementos distintos é o produto $n\cdot(n-1)\cdots1=n!$, o PFC sem repetição usando todos os elementos. **Arranjo** de $n$ elementos tomados $k$ a $k$, com ordem importando, é o produto de $k$ fatores decrescentes a partir de $n$: escolher presidente e vice entre seis pessoas é $6\cdot5=30$, um arranjo de seis tomados dois a dois.

**Combinação**, em que a ordem não importa, divide o arranjo pelo número de ordenações internas do grupo escolhido, porque cada grupo foi contado $k!$ vezes, uma para cada ordem. Escolher uma comissão de duas pessoas entre seis dá $6\cdot5/2!=15$ comissões. Entender essa divisão como correção de dupla contagem, e não como fórmula decorada, é o que permite decidir, em cada problema, se a ordem importa ou não.

Essa leitura unificada mostra que arranjos, permutações e combinações não são assuntos novos: são o princípio fundamental da contagem aplicado a escolhas ordenadas, com ou sem uso de todos os elementos, com ou sem importância da ordem. Quem enxerga isso escolhe a ferramenta pelo significado, e não pelo nome que o enunciado sugere.

Com esse mapa, os próximos tópicos de arranjos, permutações e combinações serão formalizações curtas de contagens que já sabemos fazer, e a probabilidade poderá usar essas contagens como numerador e denominador de frações bem comportadas. A base conceitual está posta: contar é decompor em etapas e casos, multiplicar e somar com justificativa, e conferir a plausibilidade do total obtido contra o total sem restrição do mesmo problema.

## 4. Como o ENEM Cobra e Pegadinhas

As pegadinhas avançadas são de dupla contagem e de interpretação. Primeira: somar casos que se sobrepõem sem subtrair a interseção, inflando o total. Segunda: no bloco, esquecer as permutações internas dos elementos juntos, contando só as ordenações do bloco com os demais. Terceira: tratar não juntos como se fosse nenhum vizinho em qualquer sentido mais forte, ou o contrário, conforme o enunciado.

Quarta: dividir por $k!$ numa combinação quando a ordem na verdade importa, como em cargos diferentes, subcontando o total. Quinta: não dividir quando a ordem não importa, como em comissões e grupos, supercontando cada grupo várias vezes. A pergunta que decide é sempre a mesma: trocar a ordem dos escolhidos gera um resultado novo para o problema? Se sim, arranjo; se não, combinação.

Sexta: aplicar o complementar com o total errado, esquecendo restrições que valem para todos os casos, como o primeiro algarismo diferente de zero. O total do complementar precisa respeitar as condições gerais do problema, e só a condição especial é subtraída.

Outra conexão importante é com a probabilidade geométrica de vizinhança: em filas aleatórias, a fração de filas com duas pessoas juntas pode ser calculada pela razão entre a contagem com bloco e o total, sem enumerar fila alguma. Esse tipo de problema, comum no ENEM, mistura contagem e probabilidade e se resolve exatamente com as técnicas desta parte: bloco no numerador, total no denominador e simplificação da fração resultante até a forma mais simples.

## 5. Exemplo Resolvido Passo a Passo

Cinco pessoas, entre elas Ana e Bruno, vão se sentar em fila. Quantas filas têm Ana e Bruno juntos? E quantas têm os dois separados, isto é, não vizinhos?

Passo um: para juntos, forme o bloco Ana-Bruno. Tratando o bloco como um elemento, temos quatro elementos para ordenar: $4!=24$ maneiras. Dentro do bloco, Ana e Bruno trocam de posição de $2!=2$ maneiras. Pelo princípio multiplicativo, o total é $24\cdot2=48$ filas com os dois juntos.

Passo dois: o total de filas sem restrição é $5!=120$. Pelo complementar, as filas com Ana e Bruno não vizinhos são $120-48=72$. Repare que separados aqui significa apenas não vizinhos, a negação exata de juntos, o que legitima o complementar direto.

Passo três: confira a plausibilidade. Como há cinco posições, a chance de dois lugares sorteados serem vizinhos é menor que a de não serem, e $48$ contra $72$ reflete isso. Se o problema pedisse Ana e Bruno nas extremidades, ou separados por pelo menos uma pessoa, a contagem mudaria e pediria casos próprios, não apenas o complementar simples.

## 6. Estratégia e Síntese

A estratégia avançada é decompor e recombinar sem dupla contagem: bloco para juntos, com permutações internas; complementar ou intercalação para separados; inclusão-exclusão para casos que se sobrepõem; e divisão por $k!$ quando a ordem dos escolhidos não gera resultado novo. Em cada problema, a pergunta central é o que conta como resultado diferente e onde a dupla contagem pode se esconder.

Com isso, o princípio fundamental da contagem está completo e conectado a arranjos, permutações e combinações, que serão formalizados nos próximos tópicos. A base é uma só: etapas multiplicam, casos excludentes somam, e toda fórmula de contagem é um produto do PFC com interpretação cuidadosa.

Por fim, a inclusão-exclusão elementar é a porta para contagens com várias propriedades simultâneas, em que somar e subtrair interseções evita a dupla contagem de forma sistemática. Mesmo na versão com duas propriedades, ela já resolve problemas de números com divisibilidade combinada, códigos com pelo menos uma letra e um dígito em condições especiais e conjuntos com características sobrepostas. O cuidado central é identificar a interseção corretamente, pois é ela que a soma direta conta duas vezes.

## Pontos-chave

- Elementos juntos formam bloco: ordenar o bloco com os demais e multiplicar pelas permutações internas.
- Separados por complementar: total sem restrição menos os casos juntos, quando separados é a negação de juntos.
- Inclusão-exclusão: somar os casos e subtrair a interseção contada duas vezes.
- Arranjo é produto decrescente com ordem importando; combinação divide por $k!$ porque a ordem não importa.
- A pergunta que decide arranjo ou combinação é se trocar a ordem gera resultado novo.

## Fontes

- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson; HAZZAN, Samuel. Fundamentos de Matemática Elementar: Combinatória e Probabilidade. São Paulo: Atual.
- MORGADO, Augusto César et al. Análise Combinatória e Probabilidade. Rio de Janeiro: SBM.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
