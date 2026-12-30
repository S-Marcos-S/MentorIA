# 26.2 - Probabilidade: Multiplicação (Aprofundamento)

## 1. Intuição e Cenário Real

Uma urna tem quatro bolas brancas e seis pretas. Alguém retira uma bola sem mostrar, e informa apenas que ela é branca. Se uma segunda bola for retirada, qual é a probabilidade de ela também ser branca? A informação mudou o cenário: restam três brancas em nove bolas, e a resposta é $\dfrac{3}{9} = \dfrac{1}{3}$, menor que os $\dfrac{4}{10}$ iniciais. Saber o que aconteceu na primeira etapa atualiza a probabilidade da segunda: essa é a **probabilidade condicional**, o conceito que completa a regra da multiplicação.

Na parte anterior, multiplicamos probabilidades em sequência, ajustando a segunda fração quando não havia reposição. Agora damos nome e fórmula a esse ajuste, aprendemos a ler árvores com dependência, a restringir o espaço amostral diante de uma informação e a contar caminhos quando o pedido é por uma quantidade exata de sucessos. É o nível em que o ENEM mistura tabela, condição e sequência na mesma questão.

![Diagrama da probabilidade condicional como restrição do espaço amostral e a regra geral da multiplicação](images/probabilidade-condicional.svg)

## 2. Fundamentos Básicos

A **probabilidade condicional** de $B$ dado $A$, indicada por $P(B \mid A)$, é a probabilidade de $B$ ocorrer sabendo que $A$ já ocorreu. A informação restringe o espaço amostral a $A$: dentro desse novo universo, interessa a parte que também está em $B$. A definição é:

$$P(B \mid A) = \frac{P(A \cap B)}{P(A)}, \qquad P(A) > 0.$$

Num dado honesto, qual é a probabilidade de sair número par, sabendo que saiu um número maior que três? O universo restrito é $\{4, 5, 6\}$, e os pares dentro dele são $\{4, 6\}$: a resposta é $\dfrac{2}{3}$, bem maior que o $\dfrac{1}{2}$ sem a informação. Pela fórmula, $P(\text{par} \mid \text{maior que três}) = \dfrac{P(\{4,6\})}{P(\{4,5,6\})} = \dfrac{2/6}{3/6} = \dfrac{2}{3}$, o mesmo resultado.

Rearranjando a definição, obtemos a **regra geral da multiplicação**, válida para quaisquer eventos: $P(A \cap B) = P(A) \cdot P(B \mid A)$. Ela também pode ser lida na outra ordem, $P(A \cap B) = P(B) \cdot P(A \mid B)$, e igualar as duas leituras é a ponte para inverter condicionais, assunto da próxima parte. Quando $A$ e $B$ são independentes, $P(B \mid A) = P(B)$ e a regra geral se reduz ao produto simples: independência significa exatamente que a informação não atualiza nada.

Nas tabelas de dupla entrada, a condicional aparece como porcentagem dentro de um grupo. Se, entre os alunos que fazem inglês, 30% também fazem espanhol, esse número é $P(\text{espanhol} \mid \text{inglês})$, e não a porcentagem de quem faz os dois no total da escola. Confundir a condicional com a interseção é um dos erros mais frequentes em questões de tabela: a condicional tem base restrita ao grupo da condição, enquanto a interseção tem base no total.

## 3. Aprofundamento Técnico e Mecanismos

A árvore de possibilidades continua sendo o mapa central, agora com probabilidades que mudam de ramo para ramo. Cada caminho completo vale o produto das probabilidades condicionais ao longo dele, e o evento pedido soma os caminhos que o realizam. Considere uma caixa com três peças boas e uma defeituosa, da qual retiramos duas peças sem reposição. A probabilidade de pelo menos uma defeituosa pode ser calculada pelo complementar: nenhuma defeituosa significa boa e boa, $\dfrac{3}{4} \cdot \dfrac{2}{3} = \dfrac{1}{2}$, logo pelo menos uma defeituosa também vale $\dfrac{1}{2}$. A árvore confirma somando os caminhos com defeituosa: $\dfrac{1}{4} + \dfrac{3}{4} \cdot \dfrac{1}{3} = \dfrac{1}{4} + \dfrac{1}{4} = \dfrac{1}{2}$.

Quando as etapas são independentes e repetidas, surge o pedido por **exatamente $k$ sucessos** em $n$ tentativas. Cada sequência específica com $k$ sucessos e $n-k$ fracassos tem a mesma probabilidade, $p^k (1-p)^{n-k}$, pela multiplicação das etapas. O que muda é o número de sequências possíveis, que é a combinação $\binom{n}{k}$: escolher em quais tentativas os sucessos acontecem. Portanto:

$$P(\text{exatamente } k \text{ sucessos}) = \binom{n}{k} p^k (1-p)^{n-k}.$$

É a **probabilidade binomial**, que conecta a multiplicação com os números binomiais do próximo tópico. Em três lançamentos de moeda, exatamente duas caras têm probabilidade $\binom{3}{2} \left(\dfrac{1}{2}\right)^2 \left(\dfrac{1}{2}\right) = 3 \cdot \dfrac{1}{8} = \dfrac{3}{8}$: três sequências possíveis, cada uma com um oitavo. Esquecer o fator combinatório, calculando só uma sequência, é o erro clássico aqui.

Também vale registrar o teste de independência: $A$ e $B$ são independentes se, e somente se, $P(A \cap B) = P(A) \cdot P(B)$. Diante de dados de uma pesquisa, esse teste decide se a informação de um evento atualiza o outro. Se 40% fazem inglês, 30% fazem espanhol e 12% fazem os dois, então $0{,}4 \cdot 0{,}3 = 0{,}12$ e os eventos são independentes nessa população: saber que o aluno faz inglês não muda a chance de fazer espanhol, que continua em 30%.

Por fim, a condicional não é simétrica: $P(B \mid A)$ e $P(A \mid B)$ são, em geral, números diferentes, pois têm bases diferentes. A probabilidade de um aluno fazer espanhol dado que faz inglês não é a de fazer inglês dado que faz espanhol. Trocar a ordem da condição sem recalcular é a raiz de muitos erros, inclusive na interpretação de testes diagnósticos.

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM, a condicional aparece em tabelas de pesquisa, em sorteios com informação parcial e em contextos de saúde e consumo. Expressões como **dentre os que**, **sabendo que**, **considerando apenas** e **dos alunos que** sinalizam a restrição do espaço amostral: o denominador deixa de ser o total e passa a ser o grupo da condição. Quem mantém o denominador antigo responde a interseção no lugar da condicional.

A primeira pegadinha é exatamente essa troca de base. A segunda é inverter a condição, calculando $P(A \mid B)$ quando o pedido é $P(B \mid A)$. A terceira é esquecer o fator combinatório em exatamente $k$ sucessos, ou aplicá-lo quando a ordem já está fixada pelo enunciado, como **sucesso nas duas primeiras e fracasso na terceira**, que é uma sequência única. A quarta é tratar retiradas sem reposição como independentes na árvore, repetindo as probabilidades dos ramos.

Outra armadilha é o pelo menos um em várias etapas calculado somando casos um a um, quando o complementar resolve numa multiplicação só. E há ainda a leitura de porcentagens condicionais em tabelas: 30% entre os que fazem inglês não são 30% da escola, e somar condicionais de grupos diferentes não produz probabilidade alguma.

Por fim, desconfie de condicional maior que um ou de interseção maior que a condição: como $P(A \cap B) \le P(A)$, a condicional $P(B \mid A)$ fica sempre entre zero e um. Se a sua conta passar disso, a base foi trocada em algum ponto.

## 5. Exemplo Resolvido Passo a Passo

Numa escola, 40% dos alunos fazem inglês, 30% fazem espanhol e 18% fazem os dois cursos. Um aluno é sorteado ao acaso. Sabendo que ele faz inglês, qual é a probabilidade de também fazer espanhol? E sabendo que faz espanhol, qual é a probabilidade de também fazer inglês?

Passo um: restringir o universo a quem faz inglês, que são 40% da escola. Dentro desse grupo, quem também faz espanhol são 18% da escola. Logo $P(\text{espanhol} \mid \text{inglês}) = \dfrac{0{,}18}{0{,}40} = 0{,}45$, ou 45%.

Passo dois: restringir agora a quem faz espanhol, 30% da escola, mantendo os mesmos 18% de interseção. $P(\text{inglês} \mid \text{espanhol}) = \dfrac{0{,}18}{0{,}30} = 0{,}60$, ou 60%.

As duas condicionais são diferentes porque as bases são diferentes, embora a interseção seja a mesma. Note ainda que 45% é maior que os 30% de espanhol na escola toda: fazer inglês está associado a maior chance de fazer espanhol nessa população, ou seja, os eventos não são independentes, pois $0{,}4 \cdot 0{,}3 = 0{,}12 \ne 0{,}18$.

## Pontos-chave

- Probabilidade condicional: $P(B \mid A) = \dfrac{P(A \cap B)}{P(A)}$; a informação restringe o espaço amostral ao evento da condição.
- Regra geral da multiplicação: $P(A \cap B) = P(A) \cdot P(B \mid A)$, válida sempre; independência é o caso em que $P(B \mid A) = P(B)$.
- Condicional não é interseção nem é simétrica: a base é o grupo da condição, e trocar a ordem muda o valor.
- Exatamente $k$ sucessos em $n$ tentativas independentes: $\binom{n}{k} p^k (1-p)^{n-k}$, com o fator combinatório contando as sequências.
- Teste de independência: comparar $P(A \cap B)$ com $P(A) \cdot P(B)$ nos dados da situação.

## Fontes

- MORGADO, Augusto César; CARVALHO, João Bosco Pitombeira; CARVALHO, Paulo Cezar Pinto; FERNANDEZ, Pedro. Análise Combinatória e Probabilidade. Rio de Janeiro: SBM.
- IEZZI, Gelson; HAZZAN, Samuel; DEGENSZAJN, David. Fundamentos de Matemática Elementar: Combinatória e Probabilidade. São Paulo: Atual.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
