# 28.3 - Binômio de Newton (Avançado)

## 1. Intuição e Cenário Real

Uma moeda honesta é lançada dez vezes. Qual é a probabilidade de saírem exatamente três caras? Cada sequência de caras e coroas tem probabilidade $1/2^{10}$, e o número de sequências com três caras é $\binom{10}{3} = 120$. A probabilidade pedida é $120/1024$, aproximadamente $11{,}7\%$. Esse cálculo é o binômio de Newton em ação: $(\frac{1}{2}+\frac{1}{2})^{10}$ expandido, cada termo conta as sequências com certo número de caras.

Neste nível, o binômio deixa de ser apenas uma fórmula de desenvolvimento e vira uma máquina de identidades. Vamos demonstrar a fórmula, derivar somas ponderadas, somar quadrados de binomiais, conectar com probabilidade e usar aproximações para expoentes grandes e acréscimos pequenos, ferramentas que aparecem em questões difíceis e em olimpíadas.

![Diagrama de identidades avançadas do binômio de Newton, probabilidade binomial e aproximação para x pequeno](images/binomio-newton-avancado.svg)

## 2. Fundamentos Básicos

A demonstração combinatória já foi esboçada: em $(a+b)^n$, produto de $n$ fatores, o termo $a^{n-p}b^p$ surge quando escolhemos o $b$ em $p$ fatores, o que pode ser feito de $\binom{n}{p}$ maneiras. Como isso vale para cada $p$ de $0$ a $n$ e todos os termos possíveis são dessa forma, a fórmula está provada. É uma das demonstrações mais curtas e bonitas da matemática escolar.

Também há demonstração por **indução**. Para $n=1$, $(a+b)^1 = a+b$ confere. Supondo a fórmula válida para $n$, multiplicamos por $(a+b)$ e agrupamos os termos em $a^{n+1-p}b^p$: o coeficiente resultante é $\binom{n}{p} + \binom{n}{p-1}$, que pela relação de Stifel é $\binom{n+1}{p}$. Logo, a fórmula vale para $n+1$, e portanto para todo $n$ natural. Repare como Stifel, que constrói o triângulo, é exatamente o passo da indução.

Uma observação de fronteira: a fórmula finita vale para expoente natural. Newton generalizou o binômio para expoentes fracionários e negativos, obtendo séries infinitas, como $(1+x)^{1/2} = 1 + \frac{x}{2} - \frac{x^2}{8} + \cdots$, válidas para $|x| < 1$. Esse é o teorema binomial generalizado, fora do escopo do ENEM, mas explica por que o nome de Newton está ligado ao assunto: o caso finito já era conhecido antes dele.

## 3. Aprofundamento Técnico e Mecanismos

Derivando a identidade $(1+x)^n = \sum \binom{n}{p}x^p$ em relação a $x$, obtemos $n(1+x)^{n-1} = \sum p\binom{n}{p}x^{p-1}$. Fazendo $x=1$, resulta $\sum p\binom{n}{p} = n2^{n-1}$. Há também leitura combinatória: escolher um comitê de qualquer tamanho entre $n$ pessoas e um presidente dentro dele pode ser feito escolhendo primeiro o presidente, $n$ maneiras, e depois qualquer subconjunto das outras $n-1$ pessoas, $2^{n-1}$ maneiras. As duas contagens coincidem.

A soma dos quadrados dos binomiais de uma linha é $\sum \binom{n}{p}^2 = \binom{2n}{n}$. A prova combinatória usa a simetria $\binom{n}{p} = \binom{n}{n-p}$: escolher $n$ pessoas entre $2n$, divididas em dois grupos de $n$, pode ser feito tomando $p$ do primeiro grupo e $n-p$ do segundo, para algum $p$. Somando sobre $p$, obtemos a identidade. Para $n=4$: $1+16+36+16+1 = 70 = \binom{8}{4}$.

Na probabilidade, se um experimento com sucesso de probabilidade $q$ é repetido $n$ vezes de forma independente, a probabilidade de exatamente $k$ sucessos é $\binom{n}{k}q^k(1-q)^{n-k}$. É o termo correspondente do desenvolvimento de $(q + (1-q))^n$, cuja soma total é um, como deve ser. Essa é a distribuição binomial, base de testes de qualidade, pesquisas de opinião e genética.

Para aproximações, quando $|x|$ é pequeno, $(1+x)^n \approx 1 + nx$, desprezando termos em $x^2$ em diante. Assim, $(1{,}01)^{10} \approx 1{,}10$, e o valor exato é cerca de $1{,}1046$. A aproximação melhora quando $nx$ é pequeno e piora quando o produto cresce; incluir o termo quadrático, $\binom{n}{2}x^2$, refina bastante a estimativa.

## 4. Como o ENEM Cobra e Pegadinhas

Questões avançadas costumam esconder o binômio em probabilidade de exatamente $k$ acertos, em divisibilidade ou em somas de coeficientes com pesos. O reconhecimento do padrão é a etapa decisiva: sequências com $k$ sucessos pedem $\binom{n}{k}$; soma ponderada por $p$ pede $n2^{n-1}$; soma de quadrados pede $\binom{2n}{n}$.

Em divisibilidade, o binômio resolve restos: $(1+9)^{10}$ expandido mostra que $10^{10}$ deixa resto um na divisão por nove, pois todos os termos exceto o primeiro têm fator nove. Da mesma forma, $(a+b)^n$ com $b$ múltiplo de $m$ tem resto igual ao de $a^n$ módulo $m$. A pegadinha é expandir demais: em geral só os dois primeiros termos importam para o resto.

Outra armadilha é aplicar a fórmula finita a expoente fracionário ou negativo como se o desenvolvimento terminasse. Para $(1+x)^{-1}$, o desenvolvimento é série infinita $1 - x + x^2 - \cdots$, e truncar sem critério gera erro. Também é comum confundir probabilidade de exatamente $k$ sucessos com a de pelo menos $k$, que exige somar vários termos binomiais.

Por fim, em aproximações, declare sempre que é aproximação: $(1{,}02)^{50}$ não é $2$, embora $1 + 50 \cdot 0{,}02 = 2$; o valor exato é cerca de $2{,}69$, porque $nx = 1$ já não é pequeno. Saber quando a aproximação falha é parte do domínio do tema.

## 5. Exemplo Resolvido Passo a Passo

Uma prova tem cinco questões de múltipla escolha com quatro alternativas cada, e um aluno responde tudo ao acaso. Qual é a probabilidade de acertar exatamente duas questões? E a de acertar pelo menos uma?

Passo um: cada questão é um experimento independente com probabilidade de acerto $q = 1/4$ e de erro $3/4$, repetido $n=5$ vezes. A probabilidade de exatamente $k$ acertos é $\binom{5}{k}(1/4)^k(3/4)^{5-k}$.

Passo dois: para $k=2$, temos $\binom{5}{2} = 10$ maneiras de escolher quais questões são acertadas, e a probabilidade é $10 \cdot (1/4)^2 \cdot (3/4)^3 = 10 \cdot \frac{1}{16} \cdot \frac{27}{64} = \frac{270}{1024} = \frac{135}{512}$, cerca de $26{,}4\%$.

Passo três: acertar pelo menos uma é o complementar de errar todas. Errar todas tem probabilidade $(3/4)^5 = 243/1024$. Logo, pelo menos um acerto tem probabilidade $1 - 243/1024 = 781/1024$, cerca de $76{,}3\%$. Repare como o complementar evita somar cinco termos binomiais: escolher a leitura certa do problema é tão importante quanto a fórmula.

## 6. Conexões e Treino Guiado

As identidades desta parte têm uma moral comum: somar sobre todos os valores de $p$ com pesos diferentes extrai informações diferentes da mesma expansão. Sem peso, obtemos $2^n$; com peso $(-1)^p$, obtemos zero; com peso $p$, obtemos $n2^{n-1}$; com peso $\binom{n}{p}$, obtemos $\binom{2n}{n}$. Cada peso corresponde a uma pergunta combinatória distinta sobre subconjuntos, e a arte está em traduzir a pergunta para o peso certo.

Um treino avançado é a soma $\sum \frac{\binom{n}{p}}{p+1}$, que vale $\frac{2^{n+1}-1}{n+1}$. Ela se obtém integrando $(1+x)^n$ de zero a um, do mesmo modo que a soma ponderada por $p$ se obtém derivando. Derivar e integrar a identidade binomial geram famílias inteiras de somas, e reconhecer esse mecanismo vale mais que decorar cada resultado isolado.

Na probabilidade, a distribuição binomial é a porta de entrada da estatística: pesquisas eleitorais, controle de qualidade e testes clínicos usam a mesma estrutura de sucessos independentes. Quando $n$ é grande e $q$ é moderado, a distribuição se aproxima de uma curva em sino, e o termo central concentra a maior probabilidade, embora ela diminua com o crescimento de $n$, aproximadamente como $1/\sqrt{n}$. Entender esse comportamento evita a intuição errada de que o resultado mais provável fica cada vez mais certo em termos absolutos.

Para fechar, um cuidado de método: identidades binomiais podem ser provadas por álgebra, por contagem ou por derivação, e a prova por contagem costuma ser a mais esclarecedora. Diante de uma soma com binomiais, pergunte sempre o que cada termo conta. Se a pergunta combinatória ficar clara, a identidade praticamente se escreve sozinha, e a conferência com um caso pequeno, como $n=4$, confirma o resultado antes de qualquer generalização apressada.

Um último exercício de síntese: calcule $\sum \binom{8}{p}$ e $\sum p\binom{8}{p}$ sem somar termo a termo. A primeira soma é $2^8 = 256$ e a segunda é $8 \cdot 2^7 = 1024$. Se as duas respostas parecerem grandes demais para uma linha de apenas nove coeficientes, lembre que o coeficiente central já vale $70$ e que os pesos $p$ amplificam os termos da direita. Conferir a ordem de grandeza antes de aceitar o resultado é parte do método, e não um enfeite final da resolução apresentada.

## Pontos-chave

- Demonstração combinatória: coeficiente conta escolhas do $b$ entre os $n$ fatores; indução usa Stifel.
- Soma ponderada: $\sum p\binom{n}{p} = n2^{n-1}$; soma dos quadrados: $\sum \binom{n}{p}^2 = \binom{2n}{n}$.
- Probabilidade de exatamente $k$ sucessos: $\binom{n}{k}q^k(1-q)^{n-k}$, termo de $(q+(1-q))^n$.
- Restos e divisibilidade: em $(a+b)^n$, termos com fator comum somem no resto.
- Aproximação $(1+x)^n \approx 1+nx$ só é boa com $|x|$ pequeno e $nx$ moderado; expoente não natural gera série infinita.

## Fontes

- MORGADO, Augusto César; CARVALHO, João Bosco Pitombeira; CARVALHO, Paulo Cezar Pinto; FERNANDEZ, Pedro. Análise Combinatória e Probabilidade. Rio de Janeiro: SBM.
- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
