# 25.2 - Probabilidade: Adição (Aprofundamento)

## 1. Intuição e Cenário Real

Uma escola oferece três oficinas: robótica, teatro e música. A secretaria sabe quantos alunos fazem cada uma, quantos fazem duas delas e quantos fazem as três, mas precisa responder a uma pergunta simples: quantos alunos participam de pelo menos uma oficina? Somar os três grupos conta em dobro quem faz duas oficinas e em triplo quem faz as três. A correção desse excesso, feita com sinais alternados, é o **princípio da inclusão-exclusão**, a generalização natural da regra da adição que estudamos na parte anterior.

Esse princípio aparece em pesquisas com várias categorias que se sobrepõem, em auditorias de sistemas, em genética e em questões do ENEM com diagramas de Venn de três conjuntos ou tabelas cheias de porcentagens. Dominá-lo é, em grande parte, dominar a leitura das regiões do diagrama: cada aluno pertence a uma única região, e toda pergunta do enunciado é uma soma de regiões bem escolhidas.

Nesta parte, estendemos a regra da adição para três eventos, aprendemos a preencher um diagrama de Venn de dentro para fora, lemos tabelas de dupla entrada sem somar bases erradas e tratamos pedidos como **exatamente um**, **exatamente dois** e **pelo menos um** com o complementar.

![Diagrama de Venn de três eventos com as regiões de interseção destacadas e a fórmula da inclusão-exclusão para três conjuntos](images/inclusao-exclusao.svg)

## 2. Fundamentos Básicos

Para três eventos $A$, $B$ e $C$, a regra da adição se generaliza para:

$$P(A \cup B \cup C) = P(A) + P(B) + P(C) - P(A \cap B) - P(A \cap C) - P(B \cap C) + P(A \cap B \cap C).$$

A lógica dos sinais é a contagem de quantas vezes cada região entra. Quem está em um único evento entra uma vez na soma inicial e não aparece nas subtrações: saldo um, como deve ser. Quem está em exatamente dois eventos entra duas vezes na soma e uma vez nas subtrações de pares: saldo um. Quem está nos três entra três vezes na soma, é subtraído três vezes, uma por par, e por isso precisa voltar com o termo final $+P(A \cap B \cap C)$: saldo um. Os sinais alternam, e cada região termina contada exatamente uma vez.

O diagrama de Venn de três conjuntos tem oito regiões, incluindo a parte de fora, que corresponde a **nenhum dos três**. A maneira segura de preenchê-lo é de dentro para fora: primeiro a interseção tripla, depois as interseções de pares descontando o centro, depois cada evento descontando o que já foi colocado, e por fim o exterior como o que falta para o total. Preencher nessa ordem evita o erro clássico de colocar na região de um par quem também está no terceiro conjunto.

Considere cem alunos, dos quais 40 fazem robótica, 35 teatro, 30 música, 15 robótica e teatro, 12 robótica e música, 10 teatro e música e 5 as três oficinas. A região central recebe 5. Só robótica e teatro: $15 - 5 = 10$. Só robótica e música: $12 - 5 = 7$. Só teatro e música: $10 - 5 = 5$. Só robótica: $40 - 10 - 7 - 5 = 18$. Só teatro: $35 - 10 - 5 - 5 = 15$. Só música: $30 - 7 - 5 - 5 = 13$. Somando as sete regiões internas, $18 + 15 + 13 + 10 + 7 + 5 + 5 = 73$ alunos fazem pelo menos uma oficina, e $100 - 73 = 27$ não fazem nenhuma.

## 3. Aprofundamento Técnico e Mecanismos

Confira o mesmo resultado pela inclusão-exclusão: $40 + 35 + 30 - 15 - 12 - 10 + 5 = 73$. As duas vias concordam, como devem. A fórmula é rápida quando o enunciado já entrega todas as interseções; o diagrama é melhor quando as perguntas são sobre regiões específicas, como **só robótica** ou **exatamente duas oficinas**. No exemplo, exatamente uma oficina soma $18 + 15 + 13 = 46$ alunos, e exatamente duas soma $10 + 7 + 5 = 22$.

Tabelas de dupla entrada são o outro formato clássico. Nelas, linhas e colunas cruzam duas classificações, por exemplo sexo e aprovação numa proposta, e cada célula guarda a contagem ou a porcentagem sobre o total geral. A probabilidade de uma linha é a soma das suas células; a da união de uma linha com uma coluna segue a regra da adição, descontando a célula do cruzamento, que é a interseção. O cuidado central é a base: se a tabela traz porcentagens dentro de cada linha, elas não podem ser somadas entre linhas sem ponderar pelos tamanhos dos grupos.

O complementar continua sendo o atalho para **pelo menos um**: $P(\text{pelo menos um}) = 1 - P(\text{nenhum})$. Em sorteios repetidos, o evento **nenhum** costuma ser mais fácil porque exige que todas as tentativas falhem, enquanto **pelo menos um** se desdobra em muitos casos. Da mesma forma, **no máximo um** pode ser calculado somando **nenhum** com **exatamente um**, duas regiões disjuntas, cuja soma é direta pela regra dos exclusivos.

Também vale notar a ligação com a contagem: a inclusão-exclusão vale para quantidades e para probabilidades, pois probabilidade, no modelo clássico, é contagem dividida pelo total. Se uma questão der números absolutos, trabalhe com os números e divida no fim; se der porcentagens sobre o mesmo total, trabalhe direto com as porcentagens. Misturar as duas escalas no meio da conta é fonte frequente de erro.

Por fim, quando os eventos são dois a dois exclusivos, todas as interseções valem zero e a probabilidade da união é a soma simples das probabilidades, qualquer que seja o número de eventos. É o caso das faces de um dado ou das categorias de uma única resposta em questionário de escolha única, em que cada respondente marca apenas uma opção.

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM, o formato mais comum é a tabela de pesquisa com porcentagens que se sobrepõem, seguida de perguntas sobre pelo menos um item, nenhum item ou exatamente um item. Outro formato é o diagrama de Venn já desenhado, com números nas regiões, pedindo a probabilidade de um sorteado pertencer a certa combinação. Nos dois casos, o trabalho é de leitura: identificar quais regiões a pergunta soma e quais ela exclui.

A pegadinha mais frequente na inclusão-exclusão de três eventos é esquecer o termo final da interseção tripla, ou subtraí-lo em vez de somá-lo. A segunda é interpretar **fazem robótica e teatro** como **só robótica e teatro**: nos enunciados usuais, quem faz as três oficinas também faz robótica e teatro, e está incluído nesse número. Só quando o texto diz **apenas** ou **somente** é que a região é exclusiva. Essa leitura decide a questão inteira.

Outra armadilha é somar porcentagens calculadas sobre bases diferentes, como aprovação entre homens e aprovação entre mulheres, sem conhecer a proporção de cada grupo no total. E há ainda a confusão entre **exatamente dois** e **pelo menos dois**, que inclui quem está nos três. Sublinhar os quantificadores do enunciado, exatamente, pelo menos, no máximo, nenhum, apenas, é um hábito simples que evita a maioria dessas perdas.

Por fim, desconfie de resultados impossíveis: região negativa no diagrama, união maior que o total ou interseção maior que um dos eventos indicam leitura errada dos dados, geralmente a inclusão indevida do centro numa região de par. Refazer o preenchimento de dentro para fora costuma revelar o ponto exato do erro.

## 5. Exemplo Resolvido Passo a Passo

Numa pesquisa com 200 consumidores, 90 usam o produto A, 80 usam o produto B, 70 usam o produto C, 40 usam A e B, 35 usam A e C, 30 usam B e C e 20 usam os três produtos. Um consumidor é sorteado ao acaso. Qual é a probabilidade de ele usar pelo menos um dos produtos? E de não usar nenhum?

Passo um: aplicar a inclusão-exclusão às contagens. Somamos os três grupos: $90 + 80 + 70 = 240$. Subtraímos os pares: $40 + 35 + 30 = 105$, restando $240 - 105 = 135$. Somamos de volta a interseção tripla: $135 + 20 = 155$ consumidores usam pelo menos um produto.

Passo dois: converter para probabilidade. $P(\text{pelo menos um}) = \dfrac{155}{200} = 0{,}775$, ou seja, 77,5%.

Passo três: o complementar. Quem não usa nenhum são $200 - 155 = 45$ consumidores, logo $P(\text{nenhum}) = \dfrac{45}{200} = 0{,}225$, ou 22,5%. Note que 77,5% mais 22,5% fecha os 100%, como manda o complementar.

Se a pergunta fosse por exatamente um produto, preencheríamos o diagrama: centro 20; só A e B: $40 - 20 = 20$; só A e C: $35 - 20 = 15$; só B e C: $30 - 20 = 10$; só A: $90 - 20 - 15 - 20 = 35$; só B: $80 - 20 - 10 - 20 = 30$; só C: $70 - 15 - 10 - 20 = 25$. Exatamente um soma $35 + 30 + 25 = 90$ consumidores, probabilidade de 45%.

## Pontos-chave

- Inclusão-exclusão para três eventos: somam-se os individuais, subtraem-se os pares e soma-se de volta a interseção tripla, para cada região ser contada uma vez.
- Diagrama de Venn se preenche de dentro para fora: centro, pares sem o centro, eventos sem o que já entrou, exterior por diferença.
- **Fazem A e B** inclui quem faz os três; só vira região exclusiva com **apenas** ou **somente** no enunciado.
- Exatamente um e exatamente dois são somas de regiões exclusivas; pelo menos um é o complementar de nenhum.
- Tabelas de dupla entrada: a célula do cruzamento é a interseção; porcentagens de bases diferentes não se somam sem ponderação.

## Fontes

- MORGADO, Augusto César; CARVALHO, João Bosco Pitombeira; CARVALHO, Paulo Cezar Pinto; FERNANDEZ, Pedro. Análise Combinatória e Probabilidade. Rio de Janeiro: SBM.
- IEZZI, Gelson; HAZZAN, Samuel; DEGENSZAJN, David. Fundamentos de Matemática Elementar: Combinatória e Probabilidade. São Paulo: Atual.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
