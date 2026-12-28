# 03 - Conjuntos e Funções de 1º e 2º grau

## 1. Intuição e Cenário Real

Um plano de celular com taxa fixa mais valor por gigabyte é uma **função de primeiro grau**: cada gigabyte a mais soma o mesmo valor à conta. Já a altura de uma bola lançada para cima sobe, para no ponto mais alto e desce: esse comportamento é uma **função de segundo grau**, desenhada como uma **parábola**. Reconhecer qual modelo descreve cada situação é metade da questão.

Antes das funções, vêm os **conjuntos numéricos**, que dizem onde cada número mora. Saber se um número é natural, inteiro, racional ou irracional decide, por exemplo, se uma raiz é aceita como resposta em um problema de contagem de pessoas ou de peças. O ENEM gosta de misturar contexto e conjunto: a conta pode dar dois valores, mas só um faz sentido na situação.

A ponte entre conjuntos e funções é a ideia de **domínio**: o conjunto de valores que a variável pode assumir. Em um problema de produção, o número de peças é natural; em um problema de temperatura, pode ser qualquer real. Ler o domínio antes de resolver evita aceitar resposta impossível.

## 2. Fundamentos Básicos

Os **naturais** são zero, um, dois, três, em diante, incluindo o zero nesta convenção; os naturais não nulos começam em um. Os **inteiros** acrescentam os negativos. Os **racionais** são os números que podem ser escritos como razão de dois inteiros, incluindo dízimas periódicas e decimais finitos. Os **irracionais** são os reais que não são racionais, como a raiz de dois e o número pi. Juntos, racionais e irracionais formam os **reais**.

A notação com asterisco exclui o zero: inteiros não nulos são todos os inteiros menos o zero. Sinais de mais e menos indicam não negativos ou não positivos, e a combinação restringe ainda mais, como os inteiros negativos sem o zero. Todo inteiro é racional, pois pode ser escrito com denominador um, e todo natural é inteiro: os conjuntos são encaixados, um dentro do outro.

Operações entre conjuntos aparecem em problemas de pesquisa: **união** junta quem está em pelo menos um grupo, **intersecção** fica com quem está nos dois, e a **diferença** retira um grupo do outro. Em diagramas de Venn, o cuidado é não contar duas vezes quem está na intersecção. **Intervalos reais** descrevem faixas contínuas: extremos incluídos usam colchete fechado para dentro, extremos excluídos usam colchete aberto, e a escrita com desigualdades deve combinar com o desenho na reta.

Uma **função** associa a cada valor de entrada um único valor de saída. O **domínio** é o conjunto das entradas, o **contradomínio** é o conjunto de chegada declarado e a **imagem** é o que efetivamente é atingido. No gráfico, uma reta vertical deve cruzar a curva no máximo uma vez para ser função.

## 3. Aprofundamento Técnico e Mecanismos

A **função afim**, f de x igual a a x mais b, tem gráfico em **reta**. O **coeficiente angular** a mede a inclinação: se a é positivo, a função é crescente; se negativo, decrescente; se a é zero, é constante. O **coeficiente linear** b é o valor quando x é zero, ou seja, onde a reta cruza o eixo vertical. A raiz, onde f de x é zero, é menos b sobre a.

![Conjuntos e Funções: reta e parábola](images/conjuntos-funcoes.webp)

Modelos afins aparecem em tarifas, salários com comissão, conversão de temperaturas e movimento uniforme. Montar a função a partir de dois pontos é montar um sistema: substituem-se os pares conhecidos em a x mais b e resolvem-se as duas equações. A taxa de variação entre dois pontos também pode ser lida como a diferença dos valores de f dividida pela diferença dos valores de x.

A **função quadrática**, f de x igual a a x ao quadrado mais b x mais c, com a diferente de zero, tem gráfico em **parábola**. Se a é positivo, a concavidade é para cima e há ponto de mínimo; se a é negativo, concavidade para baixo e ponto de máximo. O coeficiente c é onde a parábola cruza o eixo vertical, e o sinal de b indica se esse cruzamento acontece com a curva subindo ou descendo.

O **discriminante** delta, igual a b ao quadrado menos quatro a c, decide as raízes reais: delta positivo, duas raízes distintas; delta zero, uma raiz dupla, com a parábola tocando o eixo horizontal; delta negativo, nenhuma raiz real. As raízes saem pela fórmula de Bhaskara, e a soma delas é menos b sobre a, enquanto o produto é c sobre a, atalhos úteis para conferir contas. O **vértice** tem abscissa menos b sobre dois a, exatamente no meio das raízes, e ordenada obtida substituindo esse x na função.

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM, função afim costuma vir disfarçada de tabela, gráfico ou texto de tarifa, e a pergunta pede o valor para certo consumo, o consumo para certo valor ou a comparação entre dois planos. Igualar as duas funções acha o ponto em que os planos empatam; antes e depois dele, um é mais vantajoso que o outro. Ler quem é a variável e quem é o valor evita inverter a função.

Na quadrática, o clássico é **máximo e mínimo**: lucro máximo, área máxima, altura máxima, quantidade que maximiza a receita. O caminho é montar a função, muitas vezes multiplicando preço por quantidade, e aplicar o vértice. Pegadinha frequente: maximizar a receita quando a pergunta pede lucro, esquecendo de subtrair o custo, ou achar o x do vértice quando a pergunta pede o valor máximo, que é o y do vértice.

Outra frente é o estudo do sinal e das inequações: para quais valores a função é positiva, negativa ou maior que certo limite. Na parábola, o sinal muda nas raízes; entre elas, o sinal é contrário ao de a quando há duas raízes. Em arrecadação mínima, por exemplo, resolve-se a inequação quadrática e interpreta-se o intervalo no contexto, respeitando o domínio.

## 5. Exemplo Resolvido Passo a Passo

Uma empresa tem receita F de n igual a menos n ao quadrado mais três mil e oitocentos n, e custo C de n igual a duzentos n mais três mil e duzentos, com n peças produzidas. O lucro é receita menos custo: menos n ao quadrado mais três mil e seiscentos n menos três mil e duzentos. Repare que o custo variável reduz o coeficiente de n.

Como o coeficiente de n ao quadrado é negativo, a parábola do lucro abre para baixo e o vértice é máximo. A abscissa do vértice é menos b sobre dois a: menos três mil e seiscentos dividido por menos dois, igual a mil e oitocentas peças. Esse é o número de peças do lucro máximo.

O valor mil e novecentas maximizaria apenas a receita, ignorando o custo de duzentos por peça. E três mil e seiscentas resultaria de esquecer o dois no denominador do vértice. Conferir o significado de cada alternativa é a melhor defesa: a resposta certa precisa responder à pergunta feita, lucro, e não a uma pergunta vizinha.

A **função composta** e a **função inversa** aparecem quando um processo tem etapas: primeiro aplica-se um desconto, depois um imposto sobre o valor já descontado. Compor funções é aplicar uma dentro da outra, na ordem certa, e trocar a ordem geralmente muda o resultado. A inversa desfaz o caminho: se a função converte reais em dólares por uma taxa, a inversa converte de volta, e graficamente as duas são simétricas em relação à reta y igual a x.

No estudo do sinal da função afim, a raiz divide a reta em duas regiões: de um lado f é positiva, do outro, negativa, conforme o sinal de a. Isso resolve inequações do tipo lucro maior que zero, ou seja, a partir de quantas unidades a empresa sai do prejuízo. Na quadrática, o sinal entre as raízes é contrário ao de a, e fora delas acompanha o sinal de a, desenho que vale memorizar com a parábola na cabeça.

## Pontos-chave

- Naturais estão dentro dos inteiros, dentro dos racionais, dentro dos reais; irracionais completam os reais.
- Na função afim, a é a inclinação da reta e b é onde ela cruza o eixo vertical.
- Na quadrática, o sinal de a dá a concavidade, c cruza o eixo vertical e delta decide as raízes.
- Vértice: x igual a menos b sobre dois a; máximo se a é negativo, mínimo se a é positivo.
- Lucro é receita menos custo; maximizar receita não é maximizar lucro.

## Fontes

- INEP. Matriz de Referência do ENEM — Matemática e suas Tecnologias.
- BRASIL. Base Nacional Comum Curricular (BNCC) — Matemática, Ensino Médio. Ministério da Educação.
- IEZZI, Gelson et al. Fundamentos de Matemática Elementar. Atual Editora.
- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. Ática.
