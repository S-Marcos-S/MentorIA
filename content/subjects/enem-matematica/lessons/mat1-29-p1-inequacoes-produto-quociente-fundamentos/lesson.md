# 29.1 - Inequações Produto e Quociente (Fundamentos)

## 1. Intuição e Cenário Real

Imagine uma fábrica que só lucra produzindo acima de um mínimo, para cobrir os custos fixos, e abaixo de um máximo, para não estourar as máquinas. Fora dessa faixa, há prejuízo. Em problemas de produção, preço, temperatura e dosagem, a resposta quase nunca é um único número, e sim um **intervalo** de valores aceitáveis.

É exatamente esse tipo de pergunta que as inequações respondem. Enquanto uma equação pergunta "para qual valor a expressão vale zero?", uma inequação pergunta "para quais valores a expressão é positiva, negativa, maior ou igual a zero?". Nesta primeira parte do tema, o foco é a **inequação produto**, aquela em que dois ou mais fatores são multiplicados e comparados com zero, como em $(x+2)(x-3) > 0$. A inequação quociente, com uma fração, segue a mesma lógica e será aprofundada nas próximas partes; aqui, o objetivo é dominar a ferramenta central das duas: o **quadro de sinais**.

A ideia intuitiva é simples. O sinal de um produto depende apenas dos sinais dos fatores: positivo vezes positivo dá positivo, negativo vezes negativo dá positivo, e sinais diferentes geram produto negativo. Portanto, para saber onde o produto é positivo, não é preciso multiplicar nada: basta estudar, separadamente, onde cada fator é positivo ou negativo e combinar os resultados. O quadro de sinais é a tabela que organiza essa combinação sobre a reta real.

## 2. Fundamentos Básicos

Uma **inequação produto** é uma desigualdade da forma $f(x) \cdot g(x) > 0$, $f(x) \cdot g(x) < 0$, $f(x) \cdot g(x) \geq 0$ ou $f(x) \cdot g(x) \leq 0$, em que $f$ e $g$ são funções, em geral do primeiro grau nesta etapa. Resolver a inequação significa encontrar o **conjunto solução**: todos os valores reais de $x$ que tornam a desigualdade verdadeira. Esse conjunto costuma ser um intervalo ou a união de intervalos.

O primeiro passo é estudar o sinal de cada fator isolado. Para uma função do primeiro grau $f(x) = ax + b$, com $a \neq 0$, a **raiz** é o valor que anula a função, $x = -\dfrac{b}{a}$. De um lado da raiz a função é positiva e do outro é negativa. Se $a > 0$, a função é crescente: negativa antes da raiz e positiva depois. Se $a < 0$, a função é decrescente: positiva antes da raiz e negativa depois. Por exemplo, $f(x) = x - 3$ tem raiz $3$, é negativa para $x < 3$ e positiva para $x > 3$; já $g(x) = 5 - x$ tem raiz $5$, é positiva para $x < 5$ e negativa para $x > 5$.

Com os sinais de cada fator conhecidos, monta-se o quadro de sinais. As raízes de todos os fatores são marcadas na reta real, em ordem crescente, dividindo-a em intervalos. Em cada intervalo, escreve-se o sinal de cada fator e, na última linha, o sinal do produto, usando a regra de sinais da multiplicação. Por fim, escolhem-se os intervalos que satisfazem a desigualdade pedida.

![Quadro de sinais do produto (x+2)(x-3)](images/quadro-de-sinais.webp)

Observe o exemplo da imagem, $(x+2)(x-3) > 0$. O fator $x+2$ tem raiz $-2$ e o fator $x-3$ tem raiz $3$. Para $x < -2$, os dois fatores são negativos e o produto é positivo. Entre $-2$ e $3$, o primeiro fator é positivo e o segundo é negativo, logo o produto é negativo. Para $x > 3$, os dois são positivos e o produto volta a ser positivo. Como a inequação pede produto maior que zero, a solução é $x < -2$ ou $x > 3$, escrita em intervalos como $(-\infty, -2) \cup (3, +\infty)$.

Repare em um detalhe decisivo: nas raízes, o produto vale exatamente zero. Por isso, em inequações estritas, com $>$ ou $<$, as raízes **não** entram na solução e os intervalos são abertos. Em inequações com $\geq$ ou $\leq$, as raízes entram, pois o zero satisfaz a desigualdade, e os intervalos são fechados nesses extremos. No exemplo acima, se a inequação fosse $(x+2)(x-3) \geq 0$, a solução seria $(-\infty, -2] \cup [3, +\infty)$.

## 3. Aprofundamento Técnico e Mecanismos

O quadro de sinais funciona porque o sinal de cada fator só pode mudar na sua própria raiz. Dentro de um intervalo entre duas raízes consecutivas, nenhum fator se anula, então nenhum deles troca de sinal, e o sinal do produto permanece constante em todo o intervalo. É por isso que basta analisar um trecho de cada vez, sem testar infinitos valores: a tabela resume o comportamento da expressão na reta inteira.

Um padrão útil aparece quando todos os fatores são do primeiro grau com coeficiente positivo, como em $(x+1)(x-2)(x-5) > 0$. À direita da maior raiz, todos os fatores são positivos e o produto é positivo. Ao atravessar cada raiz da direita para a esquerda, exatamente um fator troca de sinal, e o sinal do produto alterna. Assim, os sinais dos intervalos, da esquerda para a direita, são $-, +, -, +$, e a solução é $(-1, 2) \cup (5, +\infty)$. Essa alternância é um atalho poderoso, mas exige atenção: ela vale quando cada raiz é simples e os fatores são crescentes. Se um fator for decrescente, como $5 - x$, o sinal inicial muda e o quadro precisa ser montado com cuidado, linha por linha.

Outra leitura importante é a ligação com a inequação do segundo grau. Expandir $(x+2)(x-3)$ produz $x^2 - x - 6$, uma função quadrática cujas raízes são $-2$ e $3$. O quadro de sinais mostra que ela é positiva fora do intervalo entre as raízes e negativa dentro dele, o que combina com a parábola de concavidade voltada para cima. Ou seja, fatorar uma expressão quadrática e montar o quadro é uma maneira completa de resolver a inequação do segundo grau, sem decorar casos separados.

Também existe o método da decomposição: produto positivo com os dois fatores positivos ou os dois negativos, gerando dois sistemas. O quadro de sinais, porém, é mais rápido e se generaliza para três ou mais fatores. Na prova, ele é o caminho padrão.

Por fim, a ponte com o quociente: numa fração $\dfrac{f(x)}{g(x)}$, o sinal segue a mesma regra da multiplicação. A diferença, detalhada nas próximas partes, é que a raiz do denominador nunca entra na solução, pois divisão por zero não existe.

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM, a inequação produto raramente aparece "nua". Ela vem em contextos: faixa de produção com lucro, preços em que a receita supera o custo, valores em que uma grandeza passa de um limite. O primeiro trabalho é traduzir o contexto para a desigualdade, comparando com zero e já na forma fatorada.

A pegadinha mais comum é o sinal do fator decrescente. Em $(x-1)(4-x) \geq 0$, as raízes são $1$ e $4$, mas o segundo fator é positivo antes de $4$ e negativo depois. Quem monta o quadro como se os dois fatores fossem crescentes encontra a solução invertida. A solução correta é o intervalo fechado $[1, 4]$: entre as raízes, os dois fatores são positivos ou nulos. Sempre confira o sinal de cada fator pelo coeficiente de $x$: positivo significa crescente, negativo significa decrescente.

A segunda pegadinha é incluir ou excluir as raízes sem olhar o símbolo da inequação. Com $>$ ou $<$, extremos abertos; com $\geq$ ou $\leq$, extremos fechados. Em contextos com quantidades inteiras, isso muda a resposta: se a solução é $10 < x < 50$ e $x$ conta unidades, o menor valor possível é $11$ e o maior é $49$, e não $10$ e $50$. A terceira pegadinha é trocar "produto positivo" por "cada fator positivo": esquecer o caso em que os dois fatores são negativos elimina metade da solução, justamente os intervalos externos.

Há ainda o erro de dividir os dois lados por uma expressão de sinal desconhecido: se ela for negativa, o sentido da desigualdade inverte; se for zero, a operação nem existe. O procedimento seguro é passar tudo para um lado, fatorar e montar o quadro.

Uma estratégia de prova em quatro passos resume a aula. Primeiro, escreva a inequação comparada com zero e fatorada. Segundo, ache a raiz de cada fator e marque-as em ordem na reta. Terceiro, determine o sinal de cada fator em cada intervalo, respeitando fatores decrescentes, e combine os sinais na linha do produto. Quarto, selecione os intervalos pedidos, decida se as raízes entram e traduza a resposta para o contexto, com unidades e restrições como valores inteiros ou positivos.

## 5. Exemplo Resolvido Passo a Passo

Uma empresa estima que seu lucro mensal, em milhares de reais, ao produzir $x$ centenas de unidades de certo produto, é dado por $L(x) = (x-2)(10-x)$. Para quais quantidades produzidas o lucro é positivo?

Passo um: identificar a inequação. Queremos $L(x) > 0$, ou seja, $(x-2)(10-x) > 0$. A expressão já está fatorada e comparada com zero, como manda o método.

Passo dois: encontrar as raízes de cada fator. De $x-2 = 0$, vem $x = 2$. De $10-x = 0$, vem $x = 10$. As raízes $2$ e $10$ dividem a reta em três intervalos: $x < 2$, $2 < x < 10$ e $x > 10$.

Passo três: montar o quadro de sinais. O fator $x-2$ é crescente: negativo antes de $2$ e positivo depois. O fator $10-x$ é decrescente: positivo antes de $10$ e negativo depois. Combinando: para $x < 2$, negativo vezes positivo dá produto negativo; entre $2$ e $10$, positivo vezes positivo dá produto positivo; para $x > 10$, positivo vezes negativo dá produto negativo.

Passo quatro: selecionar e interpretar. O lucro é positivo apenas no intervalo do meio, $2 < x < 10$. Como $x$ está em centenas de unidades, a empresa lucra produzindo mais de $200$ e menos de $1000$ unidades por mês. Nas quantidades exatas de $200$ e $1000$ unidades, o lucro é zero, pois um dos fatores se anula; por isso os extremos ficam de fora, coerente com a inequação estrita. A conferência com um valor interno confirma: para $x = 6$, $L(6) = (6-2)(10-6) = 4 \cdot 4 = 16$, ou seja, lucro de $16$ mil reais, positivo como previsto.

## Pontos-chave

- Inequação produto compara um produto de fatores com zero; a resposta é um intervalo ou união de intervalos, o conjunto solução.
- O sinal de cada fator do primeiro grau muda na sua raiz: crescente é negativo antes e positivo depois; decrescente é o contrário.
- No quadro de sinais, marque as raízes em ordem, preencha o sinal de cada fator por intervalo e combine com a regra de sinais da multiplicação.
- Produto positivo ocorre com fatores de mesmo sinal, inclusive os dois negativos; produto negativo ocorre com sinais diferentes.
- Raízes só entram na solução em inequações com $\geq$ ou $\leq$; com $>$ ou $<$, os intervalos são abertos.
- Nunca divida os dois lados por uma expressão de sinal desconhecido: fatore, compare com zero e use o quadro.

## Fontes

- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson; MURAKAMI, Carlos. Fundamentos de Matemática Elementar: Conjuntos e Funções. São Paulo: Atual.
- BENEVIDES, Fabrício Siqueira. Inequações Produto e Quociente de Primeiro Grau. Portal da OBMEP, IMPA, 2018.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
