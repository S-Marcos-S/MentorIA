# 30.1 - Função Composta e Inversa (Fundamentos)

## 1. Intuição e Cenário Real

Imagine uma loja virtual que calcula o preço final de um produto em duas etapas. Primeiro, um cupom aplica um desconto sobre o preço anunciado. Depois, sobre o valor já descontado, a loja soma o frete. O resultado da primeira etapa vira a entrada da segunda: sem conhecer o preço com desconto, não é possível calcular o preço final. Quando cada etapa é descrita por uma função, o encadeamento das duas recebe o nome de **função composta**. Nesta primeira parte do tópico, o foco é a composição: entender a notação, calcular valores e leis de formação, perceber que a ordem das funções importa e determinar o domínio da composta. A função inversa, que desfaz o caminho de uma função, será construída nas partes seguintes a partir exatamente desta ideia de encadeamento.

A imagem mental mais útil é a de duas máquinas em sequência: a primeira recebe $x$ e entrega um resultado intermediário; a segunda recebe esse resultado e entrega o valor final. A composta é a máquina única equivalente.

## 2. Fundamentos Básicos

Dadas duas funções $f$ e $g$, a **composta de $f$ com $g$**, indicada por $f \circ g$, é a função definida por

$$(f \circ g)(x) = f(g(x)).$$

Lê-se "$f$ composta com $g$" ou "$f$ de $g$ de $x$". Na expressão $f(g(x))$, a função $g$ é chamada de **função interna**, porque está dentro dos parênteses, e $f$ é a **função externa**. Quem age primeiro é sempre a função interna: calcula-se $g(x)$ e, em seguida, aplica-se $f$ sobre esse resultado. A leitura da notação é, portanto, de dentro para fora, ao contrário do que a ordem escrita $f \circ g$ sugere à primeira vista.

Um exemplo numérico fixa a ideia. Sejam $f(x) = 2x + 1$ e $g(x) = x^2$. Para calcular $(f \circ g)(3)$, primeiro aplica-se $g$: $g(3) = 9$. Depois aplica-se $f$ sobre o $9$: $f(9) = 2 \cdot 9 + 1 = 19$. Logo, $(f \circ g)(3) = 19$. O caminho pode ser registrado como uma cadeia de setas: $3 \to 9 \to 19$. Cada seta corresponde a uma função, e o número do meio é o resultado intermediário, que não aparece na resposta final, mas decide o cálculo.

Também é possível obter a **lei de formação** da composta, válida para qualquer $x$. O procedimento é substituir, na lei da função externa, a variável pela lei inteira da função interna, sempre entre parênteses. Com as mesmas $f$ e $g$ do exemplo:

$$(f \circ g)(x) = f(g(x)) = f(x^2) = 2x^2 + 1.$$

Se a externa tiver a variável em mais de um lugar, a substituição acontece em todos eles. Com $f(t) = 3t^2 - 2t + 1$ e $g(x) = x - 2$, vem $(f \circ g)(x) = 3(x-2)^2 - 2(x-2) + 1 = 3x^2 - 14x + 17$. Os parênteses em torno de $x - 2$ são indispensáveis.

![Diagrama da função composta: x passa por g, gera o valor intermediário g(x) e depois passa por f, gerando f(g(x))](images/funcao-composta.webp)

É essencial não confundir composição com multiplicação. O símbolo $\circ$ não é um ponto de produto: $(f \circ g)(x)$ é diferente de $f(x) \cdot g(x)$. No exemplo anterior, $f(3) \cdot g(3) = 7 \cdot 9 = 63$, enquanto $(f \circ g)(3) = 19$. Na multiplicação, as duas funções agem sobre o mesmo $x$, em paralelo; na composição, elas agem em sequência, uma sobre o resultado da outra.

## 3. Aprofundamento Técnico e Mecanismos

A primeira propriedade importante é que a composição, em geral, **não é comutativa**: trocar a ordem das funções muda o resultado. Com $f(x) = 2x + 1$ e $g(x) = x^2$, já obtivemos $(f \circ g)(x) = 2x^2 + 1$. Na ordem contrária, $(g \circ f)(x) = g(2x + 1) = (2x + 1)^2 = 4x^2 + 4x + 1$. São funções diferentes, com valores diferentes: em $x = 3$, a primeira vale $19$ e a segunda vale $g(f(3)) = g(7) = 49$. Descontar e depois somar o frete não é o mesmo que somar o frete e depois descontar tudo.

A segunda questão central é o **domínio da função composta**. Para que $(f \circ g)(x)$ exista, duas condições precisam ser satisfeitas ao mesmo tempo: $x$ deve pertencer ao domínio de $g$, para que a primeira etapa aconteça; e o resultado $g(x)$ deve pertencer ao domínio de $f$, para que a segunda etapa consiga recebê-lo. Em símbolos:

$$D_{f \circ g} = \{x \in D_g : g(x) \in D_f\}.$$

Não basta intersectar os domínios de $f$ e de $g$: a externa recebe o valor intermediário $g(x)$, e é ele que precisa ser aceito. Exemplo: sejam $f(x) = \sqrt{x}$ e $g(x) = x - 4$. A composta é $(f \circ g)(x) = \sqrt{x - 4}$. Como a raiz quadrada real só aceita números não negativos, é preciso que $x - 4 \geq 0$, ou seja, $x \geq 4$. Para $x = 3$, a primeira etapa funciona, $g(3) = -1$, mas a segunda trava, porque não existe $\sqrt{-1}$ nos reais. Portanto, $D_{f \circ g} = [4, +\infty)$.

Outro exemplo mostra que a restrição pode excluir pontos isolados. Sejam $f(x) = \dfrac{1}{x - 1}$ e $g(x) = x^2$. Então $(f \circ g)(x) = \dfrac{1}{x^2 - 1}$, e o denominador não pode ser zero: $x^2 - 1 \neq 0$, isto é, $x \neq 1$ e $x \neq -1$. O domínio é $\mathbb{R} \setminus \{-1, 1\}$. Mesmo $g$ aceitando qualquer real, a composta recusa dois valores: são dois os $x$ cujo resultado intermediário cai no valor proibido.

Simplificar a expressão não devolve valores excluídos: se alguma etapa recusava um $x$, ele continua fora do domínio, mesmo que a fórmula simplificada pareça aceitá-lo.

A composição pode envolver três funções, sempre de dentro para fora: $(f \circ g \circ h)(x) = f(g(h(x)))$, e até uma função com ela mesma, $(f \circ f)(x) = f(f(x))$. Nas partes seguintes, a inversa será definida pela propriedade de que compô-la com a função original devolve o próprio $x$.

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM, a função composta raramente aparece com esse nome. Ela vem disfarçada em situações de duas etapas encadeadas: o custo depende da quantidade produzida, que depende do tempo; o preço final depende do desconto, que depende do valor da compra; a conversão de uma unidade depende de outra conversão anterior. O primeiro passo é identificar as duas etapas e a ordem em que acontecem no contexto, traduzindo cada uma para uma função.

A pegadinha mais frequente é a troca de ordem. As alternativas costumam incluir o resultado de $g \circ f$ quando a questão pede $f \circ g$, e quem lê a notação da esquerda para a direita, aplicando $f$ primeiro, cai nela. O antídoto é verbalizar: em $f(g(x))$, quem está colado no $x$ age primeiro. Outra pegadinha comum é confundir composição com produto ou com soma de funções, calculando $f(x) \cdot g(x)$ ou $f(x) + g(x)$ no lugar de substituir uma lei dentro da outra.

Há armadilhas de cálculo: esquecer os parênteses gera erros como $(2x + 1)^2 = 4x^2 + 1$, sem o termo do meio; e substituir a variável só na primeira ocorrência deixa as demais intactas. Quando a questão pede só um valor, como $(f \circ g)(2)$, basta seguir a cadeia de setas, sem montar a lei completa.

Questões de domínio pedem as restrições clássicas (denominador não nulo, radicando de raiz par não negativo) impostas sobre o resultado intermediário, não sobre o $x$. Estratégia segura: identificar interna e externa; decidir se pedem valor ou lei completa; verificar o domínio etapa por etapa.

## 5. Exemplo Resolvido Passo a Passo

Uma fábrica produz peças cuja quantidade diária depende do número de horas de funcionamento das máquinas: em $t$ horas, são produzidas $q(t) = 40t$ peças. O custo diário de produção, em reais, depende da quantidade de peças e é dado por $C(q) = 3q + 500$, em que os $500$ reais representam custos fixos. Determine o custo diário em função do tempo de funcionamento e calcule esse custo para um dia de $6$ horas de máquinas ligadas.

Passo um: identificar as etapas e a ordem. O tempo $t$ gera a quantidade $q$, e a quantidade gera o custo $C$. Logo, $q$ é a função interna e $C$ é a externa: o custo em função do tempo é a composta $C \circ q$.

Passo dois: montar a lei da composta, substituindo $q$ por $40t$ na lei do custo:

$$(C \circ q)(t) = C(40t) = 3 \cdot (40t) + 500 = 120t + 500.$$

Cada hora adicional acrescenta $120$ reais ao custo, sobre o fixo de $500$ reais.

Passo três: calcular o valor pedido seguindo a cadeia. Para $t = 6$, a quantidade produzida é $q(6) = 40 \cdot 6 = 240$ peças. O custo correspondente é $C(240) = 3 \cdot 240 + 500 = 1220$ reais. Conferindo pela lei da composta: $(C \circ q)(6) = 120 \cdot 6 + 500 = 1220$ reais, o mesmo resultado.

Passo quatro: validar o domínio e a resposta. No contexto, $t \geq 0$, pois tempo negativo não faz sentido, e a quantidade de peças é automaticamente não negativa. Portanto, em um dia de $6$ horas, o custo de produção é de $1220$ reais, e a função que relaciona custo e tempo é $(C \circ q)(t) = 120t + 500$, para $t \geq 0$.

## Pontos-chave

- A composta de $f$ com $g$ é $(f \circ g)(x) = f(g(x))$: primeiro age a função interna $g$, depois a externa $f$, lendo de dentro para fora.
- Para obter a lei da composta, substitua a variável da função externa pela lei inteira da interna, entre parênteses e em todas as ocorrências.
- Composição não é multiplicação: $(f \circ g)(x)$ é diferente de $f(x) \cdot g(x)$, e em geral $f \circ g$ é diferente de $g \circ f$.
- O domínio da composta exige $x \in D_g$ e $g(x) \in D_f$ ao mesmo tempo; a restrição da externa recai sobre o valor intermediário.
- Simplificar a fórmula final não recupera valores excluídos em alguma etapa; o domínio nasce do processo.
- Se a questão pede só um valor, siga a cadeia de setas $x \to g(x) \to f(g(x))$ em vez de montar a lei completa.

## Fontes

- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson; MURAKAMI, Carlos. Fundamentos de Matemática Elementar: Conjuntos e Funções. São Paulo: Atual.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
