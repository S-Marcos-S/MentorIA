# 25.1 - Probabilidade: Adição (Fundamentos)

## 1. Intuição e Cenário Real

Numa pesquisa com uma turma, 40% dos alunos gostam de futebol, 30% gostam de vôlei e 10% gostam dos dois esportes. Se um aluno for sorteado, qual é a probabilidade de ele gostar de futebol **ou** de vôlei? A resposta tentadora é somar 40% com 30% e responder 70%, mas isso está errado: quem gosta dos dois esportes foi contado duas vezes, uma em cada grupo. O correto é $40\% + 30\% - 10\% = 60\%$. Esse desconto da parte comum é o coração da **regra da adição de probabilidades**.

A palavra-chave é o **ou**. Sempre que a pergunta é pela probabilidade de ocorrer um evento ou outro, estamos falando da **união** dos dois eventos, e a regra da adição diz como calculá-la sem contar ninguém em dobro. Ela aparece em pesquisas de opinião, em controle de qualidade, em genética, em seguros e, claro, nas questões de probabilidade do ENEM, quase sempre disfarçada em tabelas, sorteios e situações do cotidiano.

Nesta parte, fixamos a fórmula geral, o caso particular dos eventos que não podem ocorrer juntos e o papel do evento complementar. O objetivo é que, diante de qualquer **ou**, você pergunte automaticamente: os eventos podem acontecer ao mesmo tempo? Se podem, há uma interseção para descontar.

![Diagrama de Venn de dois eventos que se sobrepõem, com a interseção destacada, e a fórmula da regra da adição da probabilidade da união](images/probabilidade-adicao.svg)

## 2. Fundamentos Básicos

Um **experimento aleatório** é um procedimento cujo resultado não pode ser previsto com certeza, como lançar um dado ou sortear uma carta. O conjunto de todos os resultados possíveis é o **espaço amostral**, indicado por $\Omega$, e qualquer subconjunto dele é um **evento**. Num dado honesto, $\Omega = \{1, 2, 3, 4, 5, 6\}$ e o evento **sair número par** é $A = \{2, 4, 6\}$. Quando todos os resultados têm a mesma chance, a probabilidade é a razão entre casos favoráveis e casos possíveis: $P(A) = \dfrac{n(A)}{n(\Omega)} = \dfrac{3}{6} = \dfrac{1}{2}$.

Dados dois eventos $A$ e $B$, a **união** $A \cup B$ reúne os resultados que estão em $A$, em $B$ ou em ambos: é o evento **$A$ ou $B$**. A **interseção** $A \cap B$ reúne os resultados que estão nos dois ao mesmo tempo: é o evento **$A$ e $B$**. Com o dado, se $A$ é **sair par**, $\{2,4,6\}$, e $B$ é **sair maior que três**, $\{4,5,6\}$, então $A \cup B = \{2,4,5,6\}$ e $A \cap B = \{4,6\}$.

A **regra da adição** afirma que, para quaisquer eventos $A$ e $B$:

$$P(A \cup B) = P(A) + P(B) - P(A \cap B).$$

No exemplo do dado, $P(A \cup B) = \dfrac{3}{6} + \dfrac{3}{6} - \dfrac{2}{6} = \dfrac{4}{6} = \dfrac{2}{3}$, o que confere com a contagem direta dos quatro resultados favoráveis. A subtração existe porque, ao somar $P(A)$ com $P(B)$, os resultados da interseção entram duas vezes; descontar $P(A \cap B)$ uma única vez corrige a contagem dupla.

Quando os eventos não têm nenhum resultado em comum, dizemos que são **mutuamente exclusivos**, ou **disjuntos**: $A \cap B = \varnothing$ e, portanto, $P(A \cap B) = 0$. Nesse caso a regra se simplifica para $P(A \cup B) = P(A) + P(B)$. É o que acontece ao lançar um dado e pedir **sair dois ou sair cinco**: $P = \dfrac{1}{6} + \dfrac{1}{6} = \dfrac{1}{3}$, pois um único lançamento não pode mostrar dois números.

## 3. Aprofundamento Técnico e Mecanismos

Um caso especial muito útil é o do **evento complementar**. O complementar de $A$, indicado por $\bar{A}$, reúne tudo o que está fora de $A$, isto é, o evento **não $A$**. Como $A$ e $\bar{A}$ são mutuamente exclusivos e juntos cobrem todo o espaço amostral, a regra da adição fornece $P(A) + P(\bar{A}) = 1$, ou seja:

$$P(\bar{A}) = 1 - P(A).$$

Essa identidade resolve de imediato perguntas com **pelo menos um**: a probabilidade de pelo menos um sucesso é um menos a probabilidade de nenhum sucesso. Se a chance de chover num dia é de 30%, a de não chover é de 70%, sem nenhuma conta adicional.

A regra também permite andar para trás. Conhecendo $P(A)$, $P(B)$ e $P(A \cup B)$, obtemos a interseção por $P(A \cap B) = P(A) + P(B) - P(A \cup B)$. Na pesquisa da turma, se 40% gostam de futebol, 30% de vôlei e 60% de pelo menos um dos dois, então $P(\text{ambos}) = 0{,}40 + 0{,}30 - 0{,}60 = 0{,}10$, ou seja, 10% gostam dos dois. E a probabilidade de não gostar de nenhum é o complementar da união: $1 - 0{,}60 = 0{,}40$.

Vale registrar três propriedades que servem de teste de sanidade. Primeiro, toda probabilidade está entre zero e um: se a sua soma passar de um, provavelmente você esqueceu de subtrair a interseção. Segundo, $P(A \cup B)$ nunca é menor que a maior das duas probabilidades individuais, pois a união contém cada evento. Terceiro, $P(A \cap B)$ nunca supera a menor delas, pois a interseção está contida em cada evento. Conferir esses limites pega boa parte dos erros antes de marcar a alternativa.

Por fim, atenção à linguagem: na matemática, o **ou** é inclusivo. **$A$ ou $B$** significa pelo menos um dos dois, incluindo a possibilidade de os dois ocorrerem. Quando a questão quer exatamente um, ela costuma dizer **ou um ou outro, mas não ambos**, e aí o cálculo muda: somamos as partes exclusivas, $P(A) + P(B) - 2P(A \cap B)$, descontando a interseção das duas somas.

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM, a regra da adição aparece sobretudo em tabelas de pesquisa, diagramas de Venn e contextos de saúde e consumo: porcentagem de pessoas com uma doença ou outra, alunos que fazem um curso ou outro, clientes que compram um produto ou outro. O enunciado fornece as porcentagens de cada grupo e da parte comum, e pede a de pelo menos um, a de nenhum ou a de exatamente um. Quem lê com calma e monta o diagrama resolve em segundos; quem soma direto cai no distrator.

A primeira pegadinha é somar sem subtrair a interseção, gerando até valores acima de 100%. A segunda é confundir **ou** com **e**: união pede adição com desconto, interseção é outra conta, que veremos na regra da multiplicação. A terceira é tratar eventos que se sobrepõem como se fossem exclusivos, ou o contrário: antes de somar, pergunte se os dois podem ocorrer juntos na mesma realização do experimento. Num único sorteio de carta, **ser rei** e **ser de copas** podem ocorrer juntos, pois existe o rei de copas; já **ser rei** e **ser dama** não podem.

Outra armadilha frequente é a base de cálculo: porcentagens de grupos diferentes não se somam. Se 40% dos homens e 30% das mulheres aprovam uma proposta, não faz sentido somar os dois números sem conhecer os tamanhos dos grupos. A regra da adição só vale para eventos do mesmo espaço amostral, medidos sobre o mesmo total.

Por fim, cuidado com o complementar disfarçado: **nenhum**, **pelo menos um**, **no máximo** e **não** são sinais de que talvez seja mais rápido calcular o evento oposto e subtrair de um. Identificar essa troca de caminho é uma das habilidades mais premiadas da prova.

## 5. Exemplo Resolvido Passo a Passo

Uma carta é retirada ao acaso de um baralho comum de 52 cartas. Qual é a probabilidade de ela ser um rei ou uma carta de copas?

Passo um: definir os eventos. Seja $A$ o evento **ser rei** e $B$ o evento **ser de copas**. Há quatro reis no baralho, logo $P(A) = \dfrac{4}{52}$. Há treze cartas de copas, logo $P(B) = \dfrac{13}{52}$.

Passo dois: verificar a sobreposição. Rei e copas podem ocorrer juntos, pois existe o rei de copas, uma única carta. Portanto $P(A \cap B) = \dfrac{1}{52}$ e os eventos não são mutuamente exclusivos.

Passo três: aplicar a regra da adição, subtraindo a interseção contada em dobro:

$$P(A \cup B) = \frac{4}{52} + \frac{13}{52} - \frac{1}{52} = \frac{16}{52} = \frac{4}{13} \approx 30{,}8\%.$$

Conferindo por contagem direta: são quatro reis mais treze cartas de copas, menos o rei de copas contado duas vezes, totalizando dezesseis cartas favoráveis em cinquenta e duas. Se alguém somasse sem descontar, obteria $\dfrac{17}{52}$, o distrator clássico desse tipo de questão.

## Pontos-chave

- Regra da adição: $P(A \cup B) = P(A) + P(B) - P(A \cap B)$; o **ou** matemático é inclusivo e a interseção é subtraída para corrigir a contagem dupla.
- Eventos mutuamente exclusivos não ocorrem juntos, $P(A \cap B) = 0$, e a regra vira $P(A \cup B) = P(A) + P(B)$.
- Complementar: $P(\bar{A}) = 1 - P(A)$; **pelo menos um** é um menos a probabilidade de nenhum.
- Conhecidas as probabilidades individuais e a da união, a interseção sai por $P(A \cap B) = P(A) + P(B) - P(A \cup B)$.
- Testes de sanidade: probabilidade entre zero e um, união pelo menos tão grande quanto cada evento, interseção no máximo tão grande quanto o menor deles.

## Fontes

- MORGADO, Augusto César; CARVALHO, João Bosco Pitombeira; CARVALHO, Paulo Cezar Pinto; FERNANDEZ, Pedro. Análise Combinatória e Probabilidade. Rio de Janeiro: SBM.
- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
