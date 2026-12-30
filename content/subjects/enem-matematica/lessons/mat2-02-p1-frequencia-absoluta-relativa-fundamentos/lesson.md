# 2.1 - Frequência Absoluta e Relativa (Fundamentos)

## 1. Intuição e Cenário Real

Uma escola quer saber como seus alunos chegam para a aula. Perguntando a $40$ estudantes, as respostas foram: $16$ vêm de ônibus, $10$ de bicicleta, $8$ a pé e $6$ de carro. Esses quatro números já contam uma história, mas contam só metade dela. Dizer que $16$ alunos vêm de ônibus é uma **contagem**; dizer que eles representam $40\%$ da turma pesquisada é uma **participação no todo**. A estatística trabalha com essas duas leituras o tempo todo, e cada uma tem nome próprio: **frequência absoluta** e **frequência relativa**.

A diferença aparece quando comparamos grupos de tamanhos diferentes. Imagine que outra escola, com $200$ alunos pesquisados, também tenha $16$ estudantes vindo de ônibus. A contagem é a mesma, mas o significado muda completamente: na primeira escola, o ônibus é o meio de transporte de $40\%$ dos alunos; na segunda, de apenas $8\%$. Quem olha só para o número bruto conclui que as duas escolas são iguais nesse aspecto, e erra. Quem olha para a participação no todo enxerga a diferença na hora.

É por isso que pesquisas, censos, notícias e questões de prova apresentam os dados quase sempre das duas formas. A frequência absoluta responde à pergunta "quantos são?". A frequência relativa responde à pergunta "que parte do total eles representam?". Nesta primeira parte, o objetivo é dominar essas duas ideias, montar a tabela de frequências, converter entre fração, decimal e porcentagem, e aprender a conferir se a tabela está coerente somando as colunas.

![Gráfico de barras com o meio de transporte de quarenta alunos: ônibus dezesseis, bicicleta dez, a pé oito e carro seis, com as porcentagens quarenta, vinte e cinco, vinte e quinze por cento](images/frequencia-absoluta-relativa.webp)

## 2. Fundamentos Básicos

A **frequência absoluta** de um valor ou categoria, indicada por $f_i$, é o número de vezes que ele aparece no conjunto de dados. É uma contagem pura: no exemplo do transporte, a frequência absoluta de "ônibus" é $16$, a de "bicicleta" é $10$, e assim por diante. O total de observações, indicado por $n$, é a soma de todas as frequências absolutas. Aqui, $n = 16 + 10 + 8 + 6 = 40$, que é exatamente o número de alunos pesquisados. Essa soma é a primeira conferência de qualquer tabela: se as frequências absolutas não somam o total de observações, algum dado ficou de fora ou foi contado duas vezes.

A **frequência relativa** de um valor ou categoria, indicada por $fr_i$, é a razão entre a sua frequência absoluta e o total de observações:

$$fr_i = \dfrac{f_i}{n}.$$

Para o ônibus, $fr = \dfrac{16}{40} = 0{,}40$. Esse número pode ser lido de três maneiras equivalentes: como fração, $\dfrac{16}{40}$ ou simplificada $\dfrac{2}{5}$; como número decimal, $0{,}40$; e como porcentagem, $40\%$, que se obtém multiplicando o decimal por $100$. As três formas dizem a mesma coisa, e a prova alterna entre elas sem avisar, então vale treinar a conversão nos dois sentidos: de porcentagem para decimal, dividindo por $100$, e de decimal para porcentagem, multiplicando por $100$.

Organizando tudo em uma **tabela de frequências**, cada linha traz uma categoria, sua frequência absoluta e sua frequência relativa:

| Transporte | Frequência absoluta ($f_i$) | Frequência relativa ($fr_i$) | Porcentagem |
|---|---|---|---|
| Ônibus | $16$ | $0{,}40$ | $40\%$ |
| Bicicleta | $10$ | $0{,}25$ | $25\%$ |
| A pé | $8$ | $0{,}20$ | $20\%$ |
| Carro | $6$ | $0{,}15$ | $15\%$ |
| Total | $40$ | $1{,}00$ | $100\%$ |

Repare na linha do total: as frequências absolutas somam $n = 40$, e as relativas somam $1$, ou $100\%$. Isso não é coincidência. Somar todas as frequências relativas é somar todas as partes do todo, e as partes juntas formam o todo inteiro. Essa é a segunda conferência da tabela: se as porcentagens não somam $100\%$, há erro de conta, de arredondamento exagerado ou alguma categoria esquecida.

## 3. Aprofundamento Técnico e Mecanismos

O caminho de ida, da contagem para a porcentagem, é o mais comum, mas o caminho de volta aparece tanto quanto. Se uma pesquisa com $250$ pessoas informa que $36\%$ preferem determinada marca, quantas pessoas são essas? Basta multiplicar a frequência relativa pelo total: $0{,}36 \cdot 250 = 90$ pessoas. A fórmula se inverte sem mistério: $f_i = fr_i \cdot n$. E quando conhecemos a contagem e a porcentagem, mas não o total, dividimos: se $90$ pessoas correspondem a $36\%$ dos entrevistados, o total é $n = \dfrac{90}{0{,}36} = 250$. As três quantidades, frequência absoluta, frequência relativa e total, estão ligadas por uma única relação, e conhecendo duas delas encontramos a terceira.

Outro ponto importante é o arredondamento. Nem toda divisão termina em decimal exato: se $7$ alunos em $30$ escolheram certa opção, a frequência relativa é $\dfrac{7}{30} \approx 0{,}233$, ou aproximadamente $23{,}3\%$. Ao arredondar cada linha da tabela, a soma das porcentagens pode dar $99{,}9\%$ ou $100{,}1\%$, e isso é aceitável quando o arredondamento é declarado. O que não é aceitável é uma soma como $92\%$ ou $108\%$, sinal de erro de verdade. Em questões de múltipla escolha, as alternativas costumam respeitar o arredondamento correto, então confira quantas casas decimais o enunciado pede antes de marcar.

Quando os valores têm uma ordem natural, como número de irmãos, idade ou nota, faz sentido acumular as frequências: a **frequência acumulada** de uma linha é a soma da sua frequência absoluta com as de todas as linhas anteriores, e responde a perguntas do tipo "quantos têm no máximo dois irmãos?". Para categorias sem ordem, como meio de transporte ou cor preferida, acumular não significa nada, porque a ordem das linhas é arbitrária. Esse cuidado com o tipo de variável evita uma armadilha clássica: aplicar a coluna acumulada onde ela não tem interpretação. Nas próximas partes, a acumulada e os dados agrupados em classes serão trabalhados em detalhe.

Por fim, a leitura comparativa. Frequências absolutas servem para dimensionar: quantos ônibus a escola precisa contratar, quantas vagas abrir, quantos itens produzir. Frequências relativas servem para comparar: qual turma usa mais bicicleta proporcionalmente, em qual cidade a taxa de aprovação é maior, qual produto cresceu mais em participação. Confundir os dois papéis é a fonte dos erros mais comuns, inclusive fora da prova, em manchetes que anunciam recordes de casos sem dizer em relação a qual total.

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM, frequência absoluta e relativa aparecem dentro de tabelas e gráficos de pesquisas: intenção de voto, consumo de energia, distribuição de idades, resultados de exames. A conta em si é simples; o que decide a questão é ler o cabeçalho com atenção e identificar qual é o total de referência. Antes de calcular, pergunte: este número é uma contagem ou uma porcentagem? E porcentagem de quê, do total geral ou de um subgrupo?

A pegadinha mais frequente é o **total errado**. Um gráfico pode mostrar, por exemplo, a distribuição de $60\%$ dos alunos que praticam esporte, divididos entre futebol, vôlei e natação. Se o futebol tem $50\%$ dentro desse subgrupo, ele não representa $50\%$ da escola, e sim $50\%$ de $60\%$, ou seja, $30\%$ do total. Porcentagem de porcentagem se multiplica, nunca se soma nem se lê direto. Sempre que o enunciado restringir o universo com expressões como "dentre os que", "dos entrevistados que responderam sim" ou "nesse grupo", o denominador mudou.

A segunda pegadinha é comparar valores absolutos entre grupos de tamanhos diferentes. Se a cidade A tem $300$ casos de uma doença e a cidade B tem $200$, não conclua que A está pior sem olhar as populações: com $120\,000$ habitantes em A e $40\,000$ em B, as frequências relativas são $0{,}25\%$ e $0{,}5\%$, e proporcionalmente B tem o dobro de casos. A alternativa errada costuma ser exatamente a leitura bruta da contagem.

Há ainda os deslizes de conversão: tratar $0{,}04$ como $4$ em vez de $4\%$, esquecer de multiplicar por $100$, ou dividir pelo total da linha vizinha. E atenção às categorias que faltam: se uma tabela lista porcentagens que somam $85\%$, os $15\%$ restantes pertencem a alguma categoria omitida, como "outros" ou "não responderam", e a questão pode perguntar justamente por ela. Somar a coluna antes de responder é um hábito que resolve metade dessas questões.

## 5. Exemplo Resolvido Passo a Passo

Uma turma de $25$ alunos respondeu quantos livros leu no último mês. As respostas foram: $5$ alunos leram nenhum livro, $10$ leram um livro, $6$ leram dois livros e $4$ leram três livros. Monte a tabela de frequências e responda: que porcentagem da turma leu pelo menos dois livros?

Passo um: identificar as frequências absolutas e conferir o total. Os valores são $0$, $1$, $2$ e $3$ livros, com frequências absolutas $5$, $10$, $6$ e $4$. Somando, $5 + 10 + 6 + 4 = 25$, que é o tamanho da turma. A primeira conferência passou: nenhum aluno ficou de fora.

Passo dois: calcular cada frequência relativa dividindo pelo total $n = 25$. Para nenhum livro, $\dfrac{5}{25} = 0{,}20$, ou $20\%$. Para um livro, $\dfrac{10}{25} = 0{,}40$, ou $40\%$. Para dois livros, $\dfrac{6}{25} = 0{,}24$, ou $24\%$. Para três livros, $\dfrac{4}{25} = 0{,}16$, ou $16\%$. Somando as porcentagens, $20 + 40 + 24 + 16 = 100$, e a segunda conferência também passou.

Passo três: responder à pergunta juntando as linhas certas. "Pelo menos dois livros" significa dois ou três livros, ou seja, as duas últimas linhas. Em frequência absoluta, são $6 + 4 = 10$ alunos. Em frequência relativa, $24\% + 16\% = 40\%$ da turma. Repare que somar as porcentagens funciona aqui porque as duas têm o mesmo total de referência, os $25$ alunos. Se os denominadores fossem diferentes, essa soma seria inválida.

Para conferir, use o caminho inverso: $40\%$ de $25$ é $0{,}40 \cdot 25 = 10$, que bate com a contagem de alunos que leram dois ou três livros. O roteiro completo foi: contar, conferir a soma das absolutas, dividir pelo total, conferir a soma das relativas e só então interpretar a pergunta. Esse roteiro resolve os casos fundamentais e prepara o terreno para as frequências acumuladas e os dados agrupados das próximas partes.

## Pontos-chave

- Frequência absoluta $f_i$ é a contagem de ocorrências de cada valor ou categoria; a soma de todas elas é o total de observações $n$.
- Frequência relativa é a razão $fr_i = \dfrac{f_i}{n}$, lida como fração, decimal ou porcentagem, multiplicando o decimal por $100$.
- As frequências relativas somam $1$, ou $100\%$; somas muito diferentes indicam erro ou categoria esquecida.
- Conhecendo duas das três quantidades, frequência absoluta, relativa e total, a terceira sai das relações $f_i = fr_i \cdot n$ e $n = \dfrac{f_i}{fr_i}$.
- Para comparar grupos de tamanhos diferentes, use a frequência relativa; a absoluta serve para dimensionar quantidades.
- Porcentagem de um subgrupo tem denominador próprio: porcentagem de porcentagem se multiplica, como $50\%$ de $60\%$ igual a $30\%$ do total.

## Fontes

- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson; HAZZAN, Samuel; DEGENSZAJN, David. Fundamentos de Matemática Elementar: Matemática Comercial, Matemática Financeira e Estatística Descritiva. São Paulo: Atual.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
