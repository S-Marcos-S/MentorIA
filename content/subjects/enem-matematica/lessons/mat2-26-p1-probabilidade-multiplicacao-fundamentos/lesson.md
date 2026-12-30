# 26.1 - Probabilidade: Multiplicação (Fundamentos)

## 1. Intuição e Cenário Real

Uma moeda honesta é lançada duas vezes. Qual é a probabilidade de sair cara nas duas? Cada lançamento tem chance de $\dfrac{1}{2}$ de dar cara, e a resposta é $\dfrac{1}{2} \cdot \dfrac{1}{2} = \dfrac{1}{4}$. A intuição é a da fração de uma fração: metade dos casos tem cara no primeiro lançamento e, dentro dessa metade, metade tem cara também no segundo, restando um quarto do total. Essa é a **regra da multiplicação de probabilidades**, a companheira da regra da adição estudada no tópico anterior.

Se a adição responde ao **ou**, a multiplicação responde ao **e em sequência**: a probabilidade de uma coisa acontecer e, depois, outra também acontecer. Ela governa sorteios repetidos, senhas, sequências de acertos, genética e qualquer processo em etapas. A pergunta central, em cada problema, é se a primeira etapa altera as chances da segunda. Quando não altera, multiplicamos direto; quando altera, ajustamos a segunda probabilidade antes de multiplicar.

Nesta parte, fixamos a regra para eventos independentes, o contraste entre sorteios com e sem reposição e a árvore de possibilidades como mapa do problema.

![Árvore de possibilidades de dois lançamentos de moeda com as probabilidades de cada ramo e a regra da multiplicação](images/probabilidade-multiplicacao.svg)

## 2. Fundamentos Básicos

Dois eventos são **independentes** quando a ocorrência de um não altera a probabilidade do outro. Lançamentos de uma moeda, de um dado ou sorteios com reposição são os exemplos clássicos: o passado não pesa sobre o futuro. Para eventos independentes $A$ e $B$, a probabilidade de ambos ocorrerem é o produto:

$$P(A \cap B) = P(A) \cdot P(B).$$

Num dado lançado duas vezes, a probabilidade de sair seis nas duas é $\dfrac{1}{6} \cdot \dfrac{1}{6} = \dfrac{1}{36}$. A contagem confirma: são $6 \cdot 6 = 36$ pares ordenados possíveis e apenas um deles é o par seis e seis. A multiplicação de probabilidades e o princípio multiplicativo da contagem são duas faces da mesma moeda.

A **árvore de possibilidades** desenha esse raciocínio: de cada resultado da primeira etapa saem ramos com as probabilidades da segunda, e a probabilidade de um caminho completo é o produto das probabilidades ao longo dos seus ramos. Para dois lançamentos de moeda, a árvore tem quatro folhas, cara-cara, cara-coroa, coroa-cara e coroa-coroa, cada uma com probabilidade $\dfrac{1}{4}$. Eventos que reúnem vários caminhos, como **sair exatamente uma cara**, somam as probabilidades das folhas correspondentes: $\dfrac{1}{4} + \dfrac{1}{4} = \dfrac{1}{2}$. Multiplica-se ao longo do caminho e soma-se entre caminhos, combinando as duas regras.

O contraste decisivo é a **reposição**. Uma urna tem três bolas vermelhas e duas azuis. Retirando uma bola, devolvendo-a e retirando outra, a probabilidade de duas vermelhas é $\dfrac{3}{5} \cdot \dfrac{3}{5} = \dfrac{9}{25}$, pois a urna volta a ser a mesma. Sem reposição, a segunda retirada acontece numa urna menor, com duas vermelhas em quatro bolas, e a probabilidade é $\dfrac{3}{5} \cdot \dfrac{2}{4} = \dfrac{6}{20} = \dfrac{3}{10}$. A regra continua sendo multiplicar, mas a segunda probabilidade precisa ser recalculada no novo cenário.

## 3. Aprofundamento Técnico e Mecanismos

A forma geral da regra, válida sempre, usa a **probabilidade condicional**: $P(A \cap B) = P(A) \cdot P(B \mid A)$, em que $P(B \mid A)$ é a probabilidade de $B$ sabendo que $A$ ocorreu. No sorteio sem reposição, $P(\text{segunda vermelha} \mid \text{primeira vermelha}) = \dfrac{2}{4}$, exatamente o ajuste que fizemos. Quando os eventos são independentes, saber de $A$ não muda nada, $P(B \mid A) = P(B)$, e recuperamos o produto simples. A independência é, portanto, o caso particular em que o ajuste é desnecessário.

A regra se estende a qualquer número de etapas: multiplicam-se as probabilidades de cada etapa, sempre avaliadas no cenário deixado pelas anteriores. Três caras seguidas numa moeda honesta têm probabilidade $\left(\dfrac{1}{2}\right)^3 = \dfrac{1}{8}$. Uma senha de quatro dígitos, cada um de zero a nove e escolhido ao acaso, coincide com uma senha específica com probabilidade $\left(\dfrac{1}{10}\right)^4 = \dfrac{1}{10000}$, o que explica por que senhas mais longas são mais seguras: cada etapa multiplica a dificuldade.

Também é aqui que mora a diferença entre **e** e **ou** em sequência. **Cara no primeiro e cara no segundo** é um único caminho da árvore: multiplica-se. **Cara no primeiro ou cara no segundo**, entendido como pelo menos uma cara, reúne três folhas: soma-se, ou usa-se o complementar, $1 - P(\text{nenhuma cara}) = 1 - \dfrac{1}{4} = \dfrac{3}{4}$. Identificar se o pedido é um caminho ou uma reunião de caminhos é metade da resolução.

Por fim, note que probabilidades multiplicadas diminuem: o produto de números entre zero e um é menor que cada fator. Exigir mais condições em sequência torna o evento mais raro, nunca mais provável. Se o seu cálculo de um **e** der maior que as probabilidades individuais, algo está errado, provavelmente uma soma no lugar do produto.

Um último cuidado de leitura: a multiplicação vale para etapas de um mesmo processo, mas também descreve a interseção de eventos independentes num único experimento, como ser rei e ser de copas numa carta sorteada, em que $\dfrac{4}{52} \cdot \dfrac{13}{52} = \dfrac{1}{52}$ coincide com a contagem direta. Nem toda interseção, porém, é produto das probabilidades individuais: isso só acontece sob independência, e verificar essa condição faz parte da resolução. Quando ela não vale, voltamos à forma geral com a probabilidade condicional, que é o assunto aprofundado na próxima parte.

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM, a multiplicação aparece em sorteios em etapas, retiradas de urna com e sem reposição, sequências de acertos em testes, cruzamentos genéticos e senhas ou códigos. O enunciado costuma deixar claro se há reposição; quando não diz, o padrão em retiradas de objetos é sem reposição, pois a bola retirada não volta sozinha para a urna. Ler esse detalhe muda a segunda fração e, com ela, a alternativa correta.

A primeira pegadinha é somar onde deveria multiplicar, gerando probabilidades maiores que as individuais ou até acima de um. A segunda é multiplicar probabilidades de um **ou**, tratando alternativas do mesmo sorteio como se fossem etapas. A terceira é esquecer de ajustar a segunda probabilidade sem reposição, repetindo a fração inicial. A quarta é o caminho único versus vários caminhos: **exatamente uma cara em dois lançamentos** tem dois caminhos, e quem calcula só um deles responde metade do correto.

Outra armadilha é a ordem: **uma vermelha e uma azul, nessa ordem** é um caminho; **uma de cada cor, em qualquer ordem** são dois caminhos, e a probabilidade dobra. O enunciado nem sempre destaca a ordem, e cabe ao leitor perceber se ela importa para o evento pedido.

Por fim, cuidado com a independência presumida: dois eventos do mesmo sorteio, como ser rei e ser de copas numa única carta, têm interseção calculável por contagem, e só coincidem com o produto quando são de fato independentes. Multiplicar sem verificar a independência é um salto que a prova adora punir.

## 5. Exemplo Resolvido Passo a Passo

Uma urna contém quatro bolas brancas e seis bolas pretas. Duas bolas são retiradas em sequência, sem reposição. Qual é a probabilidade de as duas serem brancas? E a de serem de cores diferentes?

Passo um: duas brancas. A primeira retirada é branca com probabilidade $\dfrac{4}{10}$. Retirada uma branca, restam três brancas em nove bolas, logo a segunda é branca, dado que a primeira foi, com probabilidade $\dfrac{3}{9}$. Multiplicando as etapas: $\dfrac{4}{10} \cdot \dfrac{3}{9} = \dfrac{12}{90} = \dfrac{2}{15} \approx 13{,}3\%$.

Passo dois: cores diferentes reúne dois caminhos. Branca depois preta: $\dfrac{4}{10} \cdot \dfrac{6}{9} = \dfrac{24}{90}$. Preta depois branca: $\dfrac{6}{10} \cdot \dfrac{4}{9} = \dfrac{24}{90}$. Somando os caminhos, $\dfrac{48}{90} = \dfrac{8}{15} \approx 53{,}3\%$.

Repare na estrutura: dentro de cada caminho, multiplicamos as etapas ajustando a urna; entre caminhos que realizam o evento, somamos. É essa combinação de multiplicação ao longo do caminho e adição entre caminhos que resolve a maioria dos problemas de probabilidade em etapas.

## Pontos-chave

- Regra da multiplicação: em sequência, multiplica-se; para independentes, $P(A \cap B) = P(A) \cdot P(B)$.
- Forma geral: $P(A \cap B) = P(A) \cdot P(B \mid A)$; sem reposição, a segunda probabilidade é recalculada no novo cenário.
- Árvore de possibilidades: multiplica-se ao longo de cada caminho e soma-se entre os caminhos que realizam o evento.
- Com reposição as chances se repetem; sem reposição, numerador e denominador diminuem conforme o que saiu.
- Ordem importa ou não: uma de cada cor em qualquer ordem soma os dois caminhos e dobra o caminho único.

## Fontes

- MORGADO, Augusto César; CARVALHO, João Bosco Pitombeira; CARVALHO, Paulo Cezar Pinto; FERNANDEZ, Pedro. Análise Combinatória e Probabilidade. Rio de Janeiro: SBM.
- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
