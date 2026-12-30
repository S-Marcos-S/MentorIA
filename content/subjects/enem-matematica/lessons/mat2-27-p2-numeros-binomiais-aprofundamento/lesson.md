# 27.2 - Números Binomiais (Aprofundamento)

## 1. Intuição e Cenário Real

Escreva os números binomiais em linhas, uma para cada valor de $n$, começando com $\binom{0}{0} = 1$. A linha seguinte é $1, 1$; depois $1, 2, 1$; depois $1, 3, 3, 1$; depois $1, 4, 6, 4, 1$. Cada número interior é a soma dos dois números imediatamente acima dele. Esse arranjo é o **triângulo de Pascal**, conhecido séculos antes de Pascal na China e na Pérsia, e ele organiza de uma vez todas as propriedades dos números binomiais: simetria, recorrência e somas.

O triângulo não é apenas uma curiosidade visual. Ele permite calcular binomiais sem fatoriais, somar linhas inteiras de uma só vez, resolver equações com binomiais e enxergar por que os coeficientes de $(x + y)^n$ são exatamente esses números. Nesta parte, estudamos a relação de Stifel, que gera o triângulo, a soma dos elementos de uma linha, a soma ao longo de uma coluna e a condição de igualdade entre binomiais de mesmo numerador.

![Triângulo de Pascal com as primeiras linhas de números binomiais e a relação de Stifel destacada](images/triangulo-pascal.svg)

## 2. Fundamentos Básicos

Na linha $n$ do triângulo de Pascal estão, em ordem, $\binom{n}{0}, \binom{n}{1}, \ldots, \binom{n}{n}$, totalizando $n+1$ números. As bordas valem um, pois $\binom{n}{0} = \binom{n}{n} = 1$, e a linha é simétrica, pela simetria dos complementares. A regra de formação é a **relação de Stifel**, também chamada de relação de Pascal:

$$\binom{n}{k} + \binom{n}{k+1} = \binom{n+1}{k+1}.$$

Em palavras: somando dois binomiais vizinhos de uma linha, com o mesmo numerador e denominadores consecutivos, obtemos o binomial da linha seguinte situado abaixo, entre os dois. Por exemplo, $\binom{5}{2} + \binom{5}{3} = 10 + 10 = 20 = \binom{6}{3}$. A interpretação por contagem é transparente: os subconjuntos de $k+1$ elementos entre $n+1$ ou contêm um elemento fixado, e então restam $k$ para escolher entre os outros $n$, ou não o contêm, e escolhem-se $k+1$ entre os outros $n$. Somando os dois casos, obtemos a relação.

A soma de todos os elementos da linha $n$ tem forma fechada: $\binom{n}{0} + \binom{n}{1} + \cdots + \binom{n}{n} = 2^n$. A leitura por contagem é imediata: o lado esquerdo conta todos os subconjuntos de um conjunto de $n$ elementos, agrupados pelo tamanho; o lado direito conta os mesmos subconjuntos decidindo, para cada elemento, se ele entra ou não, duas escolhas por elemento. Na linha quatro, $1 + 4 + 6 + 4 + 1 = 16 = 2^4$.

## 3. Aprofundamento Técnico e Mecanismos

Somando ao longo de uma **coluna** do triângulo, isto é, fixando o denominador e variando o numerador, também há forma fechada, conhecida como soma de coluna ou identidade do taco de hóquei: $\binom{r}{r} + \binom{r+1}{r} + \cdots + \binom{n}{r} = \binom{n+1}{r+1}$. Por exemplo, $\binom{2}{2} + \binom{3}{2} + \binom{4}{2} + \binom{5}{2} = 1 + 3 + 6 + 10 = 20 = \binom{6}{3}$. A prova é aplicar Stifel repetidamente, e a leitura por contagem classifica os subconjuntos de $r+1$ elementos pelo maior elemento escolhido.

A igualdade entre binomiais de mesmo numerador tem critério simples: se $\binom{n}{a} = \binom{n}{b}$, com $a$ e $b$ entre zero e $n$, então ou $a = b$, ou $a + b = n$, pela simetria. Isso resolve equações como $\binom{12}{x} = \binom{12}{2x-3}$: ou $x = 2x - 3$, dando $x = 3$, ou $x + 2x - 3 = 12$, dando $x = 5$. Ambos os valores são válidos e devem ser conferidos no domínio, pois denominador fora do intervalo de zero a $n$ não é aceito na definição elementar.

O triângulo também revela padrões de paridade e de divisibilidade. Na linha de um número primo $p$, todos os binomiais interiores são divisíveis por $p$: na linha cinco, $5, 10, 10, 5$ são múltiplos de cinco. Isso decorre de o numerador da fórmula conter o fator $p$ sem cancelamento no denominador, e tem consequências em álgebra e em teoria dos números, como o pequeno teorema de Fermat.

Por fim, Stifel permite simplificar somas de binomiais vizinhos em expressões maiores, reduzindo dois termos a um. Diante de $\binom{8}{3} + \binom{8}{4}$, em vez de calcular cada um, reconhecemos $\binom{9}{4} = 126$. Reconhecer o padrão de numeradores iguais e denominadores consecutivos é o gesto que a prova premia, pois transforma contas longas em uma única leitura do triângulo.

Um exemplo de soma de coluna em contexto: de quantas maneiras uma comissão pode ser formada escolhendo pelo menos três alunos entre um grupo, com um líder designado como o aluno de maior matrícula da comissão? Classificar as comissões pelo líder transforma a contagem numa soma de binomiais de denominador fixo, exatamente a identidade do taco de hóquei. Esse gesto de classificar pelo elemento extremo é um dos mais produtivos da combinatória, pois converte somas longas em um único binomial. Sempre que uma soma de binomiais tiver denominador constante e numeradores consecutivos, desconfie de que ela colapsa num termo só.

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM e em vestibulares, o triângulo de Pascal aparece em questões de padrão numérico, soma de linha, equações com binomiais e coeficientes de desenvolvimentos. A questão pode mostrar as primeiras linhas e pedir um elemento distante, a soma de uma linha ou o valor de $x$ numa igualdade de binomiais. Quem conhece Stifel e a soma $2^n$ resolve sem montar o triângulo inteiro.

A primeira pegadinha é a contagem das linhas: a linha $n$ tem $n+1$ elementos e soma $2^n$, e a primeira linha, com um único um, é a linha zero. Errar o índice desloca todas as respostas. A segunda é aplicar Stifel com denominadores não consecutivos ou numeradores diferentes, fora do padrão da relação. A terceira é, numa equação de igualdade, esquecer um dos dois casos, $a = b$ ou $a + b = n$, perdendo uma solução. A quarta é aceitar solução com denominador negativo ou maior que o numerador, fora do domínio da definição.

Outra armadilha é somar uma coluna como se fosse uma linha, esperando potência de dois. Soma de coluna tem outra forma fechada, o binomial seguinte ao último termo. E há ainda a confusão entre o valor do elemento e sua posição: na linha $n$, o elemento $\binom{n}{k}$ é o de ordem $k+1$ contando a partir da borda esquerda, detalhe que decide questões de posição no triângulo.

Por fim, desconfie de simetria quebrada ao montar uma linha: se a linha não for palindrômica, algum número foi copiado errado. A simetria é uma conferência gratuita em qualquer linha do triângulo.

## 5. Exemplo Resolvido Passo a Passo

Resolva a equação $\binom{10}{x} = \binom{10}{3x-8}$ e calcule a soma dos elementos da linha dez do triângulo de Pascal.

Passo um: binomiais de mesmo numerador são iguais quando os denominadores são iguais ou complementares. Primeiro caso: $x = 3x - 8$, logo $2x = 8$ e $x = 4$. Segundo caso: $x + 3x - 8 = 10$, logo $4x = 18$ e $x = 4{,}5$, que não é inteiro e deve ser descartado, pois o denominador de um binomial é um número natural.

Passo dois: conferir o domínio da solução restante. Com $x = 4$, os denominadores são $4$ e $3 \cdot 4 - 8 = 4$, ambos entre zero e dez, e de fato os dois lados são o mesmo binomial, $\binom{10}{4} = 210$.

Passo três: a soma da linha dez é $2^{10} = 1024$, contando todos os subconjuntos de um conjunto de dez elementos, agrupados pelo tamanho.

Repare no papel do descarte: a álgebra fornece candidatos, mas o domínio do binomial decide quais são soluções de verdade. Esse cuidado final é parte da resolução, não um detalhe opcional.

## Pontos-chave

- Triângulo de Pascal: linha $n$ traz $\binom{n}{0}$ até $\binom{n}{n}$, com bordas um, simetria e $n+1$ elementos.
- Relação de Stifel: $\binom{n}{k} + \binom{n}{k+1} = \binom{n+1}{k+1}$; cada elemento é a soma dos dois acima dele.
- Soma da linha $n$: $2^n$, contando todos os subconjuntos de um conjunto de $n$ elementos.
- Soma de coluna: $\binom{r}{r} + \cdots + \binom{n}{r} = \binom{n+1}{r+1}$, por aplicações repetidas de Stifel.
- Igualdade com mesmo numerador: denominadores iguais ou complementares, conferindo sempre o domínio.

## Fontes

- MORGADO, Augusto César; CARVALHO, João Bosco Pitombeira; CARVALHO, Paulo Cezar Pinto; FERNANDEZ, Pedro. Análise Combinatória e Probabilidade. Rio de Janeiro: SBM.
- IEZZI, Gelson; HAZZAN, Samuel; DEGENSZAJN, David. Fundamentos de Matemática Elementar: Combinatória e Probabilidade. São Paulo: Atual.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
