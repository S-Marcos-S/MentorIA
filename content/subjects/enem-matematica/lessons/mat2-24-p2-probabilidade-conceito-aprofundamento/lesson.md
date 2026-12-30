# 24.2 - Probabilidade: Conceito (Aprofundamento)

## 1. Intuição e Cenário Real

Qual é a probabilidade de, ao lançar dois dados, a soma ser sete? Quem responde "uma em onze", pensando nas somas de dois a doze como igualmente prováveis, erra: a resposta é um sexto. O motivo é que o espaço amostral correto não é o conjunto das somas, e sim o conjunto dos pares ordenados de resultados, que tem trinta e seis elementos equiprováveis, dos quais seis produzem soma sete.

Nesta parte, aprofundamos o conceito de probabilidade em três frentes: a **união de eventos**, com a correção da interseção contada duas vezes; o uso sistemático do **complementar** para eventos do tipo "pelo menos um"; e o cálculo de probabilidades por **contagem combinatória**, em que numerador e denominador são obtidos com arranjos, combinações e permutações. É a ponte entre os dois tópicos anteriores e a probabilidade, e é onde o ENEM concentra suas questões mais interessantes.

![Tabela de trinta e seis pares ordenados de dois dados com a diagonal da soma sete destacada, seis casos favoráveis](images/probabilidade-conceito-aprofundamento.svg)

## 2. Fundamentos Básicos

Dois eventos são **mutuamente exclusivos** quando não podem ocorrer ao mesmo tempo, isto é, quando sua interseção é vazia. Nesse caso, a probabilidade da união é a soma das probabilidades: $P(A \cup B) = P(A) + P(B)$. Ao sortear uma carta de um baralho, sair um ás ou um rei são eventos exclusivos, com probabilidade $\dfrac{4}{52} + \dfrac{4}{52} = \dfrac{8}{52} = \dfrac{2}{13}$.

Quando os eventos podem ocorrer juntos, a soma simples conta a interseção duas vezes, e a fórmula geral corrige isso:

$$P(A \cup B) = P(A) + P(B) - P(A \cap B).$$

Ao sortear uma carta, a probabilidade de sair um ás ou uma carta de copas é $\dfrac{4}{52} + \dfrac{13}{52} - \dfrac{1}{52} = \dfrac{16}{52} = \dfrac{4}{13}$, pois o ás de copas pertence aos dois eventos e foi contado duas vezes. A leitura em conjuntos é direta: somamos os tamanhos, subtraímos a parte comum, e dividimos pelo total do espaço amostral.

O **complementar** resolve os eventos formulados com "pelo menos um" e "nenhum". A probabilidade de sair pelo menos uma cara em três lançamentos de moeda é um menos a probabilidade de nenhuma cara, ou seja, $1 - \dfrac{1}{8} = \dfrac{7}{8}$, pois o espaço amostral tem oito sequências equiprováveis e apenas uma delas é coroa, coroa, coroa. Contar diretamente os casos com uma, duas ou três caras daria o mesmo resultado com muito mais trabalho. A regra prática: diante de "pelo menos um", calcule o complementar "nenhum" e subtraia de um.

## 3. Aprofundamento Técnico e Mecanismos

Quando o espaço amostral é grande, contar casos favoráveis e possíveis exige combinatória. A probabilidade vira uma razão entre duas contagens, e os modelos de permutação, arranjo e combinação entram em cena. Numa urna com cinco bolas vermelhas e cinco azuis, retirando duas bolas simultaneamente, qual é a probabilidade de as duas serem vermelhas? O total de pares possíveis é $C_{10,2} = 45$ e os pares favoráveis, formados só com vermelhas, são $C_{5,2} = 10$. A probabilidade é $\dfrac{10}{45} = \dfrac{2}{9}$. Repare que numerador e denominador foram contados com o mesmo modelo, combinação, de modo que a ordem das bolas não interfere: o que importa é usar o mesmo critério nos dois lados da fração.

O mesmo problema pode ser resolvido sequencialmente: a primeira bola é vermelha com probabilidade $\dfrac{5}{10}$ e, retirada uma vermelha, a segunda é vermelha com probabilidade $\dfrac{4}{9}$, pois restam quatro vermelhas entre nove bolas. O produto $\dfrac{5}{10} \cdot \dfrac{4}{9} = \dfrac{20}{90} = \dfrac{2}{9}$ confirma o resultado. Essa leitura sequencial, em que a composição da urna muda após cada retirada sem reposição, é a porta de entrada para a probabilidade condicional, que será estudada em tópico próprio.

Com dois dados, o espaço amostral dos pares ordenados tem $6 \cdot 6 = 36$ elementos. A soma sete ocorre nos pares $(1,6), (2,5), (3,4), (4,3), (5,2), (6,1)$: seis casos, probabilidade $\dfrac{6}{36} = \dfrac{1}{6}$. A soma dois ocorre só no par $(1,1)$: probabilidade $\dfrac{1}{36}$. A distribuição das somas forma uma pirâmide, crescendo de dois até sete e decrescendo até doze, e é por isso que o sete é a soma mais provável no jogo de dados. Montar a tabela seis por seis dos pares é a técnica mais segura para qualquer pergunta sobre dois dados.

Problemas de comissões e sorteios combinam combinação com probabilidade. Escolhendo três alunos ao acaso entre dez, dos quais quatro são meninas, a probabilidade de a comissão ter exatamente duas meninas é $\dfrac{C_{4,2} \cdot C_{6,1}}{C_{10,3}} = \dfrac{6 \cdot 6}{120} = \dfrac{36}{120} = \dfrac{3}{10}$. O numerador conta as comissões favoráveis pela composição exigida, e o denominador conta todas as comissões possíveis. Essa estrutura, favoráveis sobre possíveis com contagem combinatória dos dois lados, resolve a maioria das questões de probabilidade do ENEM que envolvem grupos.

Também vale registrar o caso de eventos independentes em sequência, como lançamentos repetidos de moeda ou dado, em que o resultado de um não altera as probabilidades do outro. A probabilidade de sair cara três vezes seguidas é $\left(\dfrac{1}{2}\right)^3 = \dfrac{1}{8}$, e a de sair o número seis em dois dados lançados em sequência é $\left(\dfrac{1}{6}\right)^2 = \dfrac{1}{36}$. Multiplicar probabilidades ao longo de etapas independentes é o análogo probabilístico do princípio fundamental da contagem.

## 4. Como o ENEM Cobra e Pegadinhas

As questões aprofundadas do ENEM combinam probabilidade com tabelas, contagem e leitura atenta do enunciado. Os contextos típicos são sorteios de comissões, retiradas de urnas, lançamentos de dados e moedas, e tabelas de dupla entrada em que o espaço amostral é um subgrupo da tabela.

A pegadinha mais comum é somar probabilidades de eventos que não são exclusivos sem subtrair a interseção. Sempre que o enunciado disser "ou", pergunte se os dois eventos podem acontecer juntos; se puderem, a fórmula da união completa é obrigatória. A segunda pegadinha é tratar somas de dados, ou outros resultados compostos, como equiprováveis: volte sempre aos elementos simétricos do espaço amostral, como pares ordenados e bolas individuais.

A terceira é misturar critérios de contagem entre numerador e denominador: se o denominador contou pares sem ordem, o numerador também deve contar sem ordem. A quarta é esquecer que a retirada sem reposição muda a composição da urna na segunda etapa, mantendo o denominador original. E a quinta é o complementar mal aplicado: "pelo menos um" tem complementar "nenhum", mas "pelo menos dois" tem complementar "nenhum ou exatamente um", que já exige somar dois casos.

Em tabelas, o denominador correto é o total de quem participa do sorteio descrito, que pode ser uma linha, uma coluna ou um subgrupo, e não necessariamente o total geral da tabela. Sublinhar no enunciado quem é sorteado e qual é a condição pedida evita a maioria desses erros. Por fim, confira se a probabilidade final está entre zero e um e se faz sentido em comparação com uma estimativa rápida: uma comissão com exatamente duas meninas em três vagas, num grupo com quarenta por cento de meninas, ter probabilidade de trinta por cento é perfeitamente plausível.

## 5. Exemplo Resolvido Passo a Passo

Uma urna contém seis bolas brancas e quatro bolas pretas. Retiram-se duas bolas simultaneamente, ao acaso. Qual é a probabilidade de as duas bolas serem de cores diferentes?

Passo um: contar o total de pares possíveis. São dez bolas, das quais escolhemos duas sem ordem: $C_{10,2} = 45$ pares equiprováveis.

Passo dois: contar os pares favoráveis, com uma bola branca e uma preta. Escolhemos a branca entre as seis e a preta entre as quatro: $6 \cdot 4 = 24$ pares.

Passo três: aplicar a definição de Laplace: $P = \dfrac{24}{45} = \dfrac{8}{15}$, aproximadamente cinquenta e três por cento.

Como conferência pelo complementar, os pares de mesma cor são $C_{6,2} + C_{4,2} = 15 + 6 = 21$, e $24 + 21 = 45$, o total de pares. A probabilidade de cores iguais é $\dfrac{21}{45} = \dfrac{7}{15}$, e somando com a de cores diferentes obtemos um, como deve ser.

## Pontos-chave

- União de eventos: $P(A \cup B) = P(A) + P(B) - P(A \cap B)$; sem interseção, basta somar.
- "Pelo menos um" se resolve pelo complementar: um menos a probabilidade de nenhum.
- Com contagem combinatória, numerador e denominador usam o mesmo modelo: combinação com combinação, arranjo com arranjo.
- Dois dados têm trinta e seis pares ordenados equiprováveis; as somas não são equiprováveis, e o sete é a soma mais provável.
- Retirada sem reposição muda a composição da urna a cada etapa; com reposição ou lançamentos independentes, multiplicam-se as probabilidades das etapas.
- Em tabelas, o denominador é o total de quem realmente participa do sorteio descrito.

## Fontes

- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson; HAZZAN, Samuel. Fundamentos de Matemática Elementar: Combinatória e Probabilidade. São Paulo: Atual.
- MORGADO, Augusto César de Oliveira; CARVALHO, João Bosco Pitombeira de; CARVALHO, Paulo Cezar Pinto; FERNANDEZ, Pedro. Análise Combinatória e Probabilidade. Rio de Janeiro: SBM.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
