# 25.3 - Probabilidade: Adição (Avançado)

## 1. Intuição e Cenário Real

Dois sensores vigiam uma mesma máquina. O primeiro detecta uma falha com probabilidade de 80%, o segundo, de forma independente, com probabilidade de 70%. Qual é a probabilidade de pelo menos um deles detectar a falha? Somar 80% com 70% passa de 100%, sinal de que há sobreposição a descontar: os dois detectam juntos com probabilidade $0{,}8 \cdot 0{,}7 = 0{,}56$, e a união vale $0{,}8 + 0{,}7 - 0{,}56 = 0{,}94$. Sistemas redundantes, testes diagnósticos combinados e campanhas de mídia com públicos sobrepostos vivem dessa conta.

Nesta parte avançada, combinamos a regra da adição com a independência, estudamos os limites que a probabilidade da união pode assumir quando a interseção é desconhecida, tratamos repetições com **pelo menos um** pelo complementar e usamos as leis de De Morgan para traduzir negações de uniões e interseções. É o nível em que a questão não entrega a interseção pronta: é preciso deduzi-la, limitá-la ou contorná-la.

![Diagrama com a fórmula da união de eventos independentes e os limites inferior e superior da probabilidade da união](images/uniao-independencia.svg)

## 2. Fundamentos Básicos

Quando $A$ e $B$ são **independentes**, a interseção é o produto $P(A \cap B) = P(A) \cdot P(B)$, e a regra da adição se escreve:

$$P(A \cup B) = P(A) + P(B) - P(A) \cdot P(B) = 1 - (1 - P(A))(1 - P(B)).$$

A segunda forma é a leitura pelo complementar: pelo menos um ocorre quando não acontece de nenhum ocorrer, e, por independência, a probabilidade de nenhum é o produto dos complementares. No exemplo dos sensores, $1 - 0{,}2 \cdot 0{,}3 = 1 - 0{,}06 = 0{,}94$, o mesmo resultado, com menos conta. Para vários eventos independentes, a generalização é imediata: $P(\text{pelo menos um}) = 1 - \prod (1 - P(A_i))$.

É essencial não confundir independência com exclusão mútua. Eventos exclusivos com probabilidade positiva são fortemente dependentes: se um ocorreu, o outro certamente não ocorreu. Eventos independentes, ao contrário, podem ocorrer juntos, e é justamente a interseção positiva que precisa ser descontada na união. Trocar os dois conceitos é o erro conceitual mais caro desse tema.

As **leis de De Morgan** traduzem negações: o complementar da união é a interseção dos complementares, $\overline{A \cup B} = \bar{A} \cap \bar{B}$, ou seja, **nem $A$ nem $B$** é **não $A$ e não $B$**. E o complementar da interseção é a união dos complementares, $\overline{A \cap B} = \bar{A} \cup \bar{B}$: **não ambos** é **pelo menos um falha**. Essas traduções permitem escolher, para cada enunciado, a forma mais fácil de calcular.

## 3. Aprofundamento Técnico e Mecanismos

Quando a interseção não é conhecida, a união ainda pode ser limitada. Como a união contém cada evento e está contida no espaço amostral, vale $\max(P(A), P(B)) \le P(A \cup B) \le \min(1, P(A) + P(B))$. São os **limites de Bonferroni** na sua forma mais simples: a soma das probabilidades é um teto para a união, com igualdade apenas quando os eventos são exclusivos. Se $P(A) = 0{,}7$ e $P(B) = 0{,}6$, a união está entre $0{,}7$ e $1$, e a interseção, pela regra da adição rearranjada, está entre $0{,}3$ e $0{,}6$: os dois eventos são obrigados a se sobrepor em pelo menos 30% dos casos. Esse raciocínio de sobreposição forçada aparece em questões que perguntam o que se pode concluir de uma pesquisa sem a parte comum.

Em repetições independentes, **pelo menos um sucesso** em $n$ tentativas com probabilidade $p$ de sucesso em cada uma vale $1 - (1-p)^n$. Com $p = 0{,}1$ e dez tentativas, $1 - 0{,}9^{10} \approx 1 - 0{,}349 = 0{,}651$: mesmo com chance pequena por tentativa, o acúmulo passa de 65%. É a matemática por trás de **uma hora vai sair** ser uma intuição parcialmente correta, embora cada tentativa isolada continue com os mesmos 10%, sem memória do passado.

A inclusão-exclusão também se estende a qualquer número de eventos, com sinais alternados: somam-se os individuais, subtraem-se os pares, somam-se os trios, e assim por diante. Com muitos eventos, os primeiros termos já fornecem limites úteis: a soma dos individuais é um teto, e a soma menos os pares é um piso para a união. Em problemas de contagem com restrições, como permutações em que ninguém fica no lugar original, é essa alternância que produz a resposta exata.

Por fim, a leitura crítica de pesquisas: quando uma matéria soma porcentagens de categorias que se sobrepõem, como motivos para uma escolha em que cada pessoa podia marcar vários, o total passa de 100% legitimamente, pois cada respondente entra em várias categorias. O erro não está no total acima de cem, e sim em interpretar cada porcentagem como fatia exclusiva de um todo. Reconhecer se as categorias são exclusivas ou sobrepostas é parte da competência matemática que o ENEM avalia.

## 4. Como o ENEM Cobra e Pegadinhas

No nível avançado, a prova combina a adição com independência em contextos de sensores, testes, sorteios repetidos e genética, e pede conclusões a partir de dados incompletos. A pergunta pode dar as probabilidades individuais e a da união, pedindo a interseção; ou dar as individuais e perguntar o intervalo possível da união; ou ainda descrever **pelo menos um** em várias tentativas, esperando o complementar.

A primeira pegadinha é tratar independentes como exclusivos, somando sem descontar o produto. A segunda é o inverso: multiplicar probabilidades de eventos exclusivos como se fossem independentes. A terceira é aplicar $1 - (1-p)^n$ quando as tentativas não são independentes, por exemplo retiradas sem reposição de uma urna pequena, em que as probabilidades mudam a cada retirada. A quarta é ler **não ambos** como **nenhum**: por De Morgan, não ambos é pelo menos um falha, bem mais provável que nenhum dos dois.

Também aparecem questões de sobreposição forçada: se 70% usam um aplicativo e 60% usam outro, pelo menos 30% usam os dois, pois $0{,}7 + 0{,}6 - 1 = 0{,}3$. Quem responde que pode ser zero não percebeu que a soma passa do todo. Esse tipo de conclusão mínima é um clássico de provas de raciocínio lógico e de interpretação de pesquisas.

Por fim, cuidado com a falácia do jogador em repetições: a probabilidade de pelo menos um sucesso cresce com o número de tentativas futuras, mas resultados passados não aumentam a chance da próxima tentativa independente. A fórmula $1 - (1-p)^n$ conta tentativas que ainda vão acontecer, não compensa as que já falharam.

## 5. Exemplo Resolvido Passo a Passo

Uma doença é investigada por dois testes independentes. O teste um detecta a doença, num paciente doente, com probabilidade de 90%; o teste dois, com probabilidade de 80%. Um paciente doente faz os dois testes. Qual é a probabilidade de pelo menos um teste detectar a doença? E a de exatamente um detectar?

Passo um: pelo complementar e pela independência, nenhum teste detecta com probabilidade $(1 - 0{,}9)(1 - 0{,}8) = 0{,}1 \cdot 0{,}2 = 0{,}02$. Logo, pelo menos um detecta com probabilidade $1 - 0{,}02 = 0{,}98$, ou 98%.

Passo dois: conferir pela regra da adição. A interseção, os dois detectarem, vale $0{,}9 \cdot 0{,}8 = 0{,}72$ por independência. A união é $0{,}9 + 0{,}8 - 0{,}72 = 0{,}98$, o mesmo valor.

Passo três: exatamente um detectar é a união menos a interseção: $0{,}98 - 0{,}72 = 0{,}26$. Conferindo pelas regiões: só o teste um, $0{,}9 \cdot 0{,}2 = 0{,}18$; só o teste dois, $0{,}1 \cdot 0{,}8 = 0{,}08$; soma $0{,}26$, ou 26%.

Repare no ganho da redundância: o melhor teste sozinho detecta 90%, e os dois juntos sobem para 98%, porque a falha conjunta exige que ambos falhem ao mesmo tempo, evento raro quando as falhas são independentes.

## Pontos-chave

- Independentes: $P(A \cup B) = P(A) + P(B) - P(A)P(B) = 1 - (1-P(A))(1-P(B))$; pelo menos um é um menos nenhum.
- Exclusivos com probabilidade positiva são dependentes; independentes podem ocorrer juntos e exigem o desconto da interseção.
- Limites da união sem conhecer a interseção: entre o maior dos eventos e o menor valor entre um e a soma; soma acima de um força sobreposição.
- Repetições independentes: pelo menos um sucesso em $n$ tentativas vale $1 - (1-p)^n$, sem memória do passado.
- De Morgan: nem $A$ nem $B$ é não $A$ e não $B$; não ambos é pelo menos um falha.

## Fontes

- MORGADO, Augusto César; CARVALHO, João Bosco Pitombeira; CARVALHO, Paulo Cezar Pinto; FERNANDEZ, Pedro. Análise Combinatória e Probabilidade. Rio de Janeiro: SBM.
- ROSS, Sheldon. Probabilidade: Um Curso Moderno com Aplicações. Porto Alegre: Bookman.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
