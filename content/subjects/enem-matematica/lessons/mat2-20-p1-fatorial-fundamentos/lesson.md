# 20.1 - Fatorial (Fundamentos)

## 1. Intuição e Cenário Real

De quantas maneiras cinco pessoas podem se organizar em uma fila? Para o primeiro lugar, há cinco escolhas; para o segundo, restam quatro; depois três, duas e uma. Multiplicando, $5\cdot4\cdot3\cdot2\cdot1=120$ filas diferentes. Esse produto decrescente aparece tanto em contagem que ganhou nome e símbolo próprios: é o **fatorial** de cinco, escrito $5!$ e lido cinco fatorial.

O fatorial é a ferramenta básica da análise combinatória: ele conta ordenações, aparece nas fórmulas de arranjos, permutações e combinações e permite escrever produtos longos de forma compacta. Dominar sua definição e suas propriedades de simplificação é pré-requisito para todo o estudo de contagem que vem a seguir.

Nesta parte, definimos o fatorial de um número natural, tratamos o caso especial do zero, apresentamos a relação de recorrência que permite simplificar expressões e observamos a velocidade impressionante com que os valores crescem.

Um exercício de leitura que ajuda muito é traduzir cada fatorial em palavras antes de calcular: $6!$ é o número de filas de seis pessoas distintas, $6!/4!$ é o número de maneiras de escolher ordenadamente dois lugares entre seis, e $6!/(3!3!)$ é o número de maneiras de separar seis pessoas em dois grupos de três sem ordem interna. Quando a expressão ganha significado de contagem, a simplificação deixa de ser manipulação cega e passa a ser conferível pelo bom senso: o resultado precisa ser um número inteiro positivo e compatível com o tamanho do problema.

![Diagrama escuro do fatorial: definição como produto decrescente, zero fatorial igual a um e relação de recorrência](images/fatorial.svg)

## 2. Fundamentos Básicos

Para um número natural $n\ge1$, o **fatorial de $n$**, indicado por $n!$, é o produto de todos os naturais de $n$ até $1$: $n!=n\cdot(n-1)\cdot(n-2)\cdots2\cdot1$. Assim, $1!=1$, $2!=2\cdot1=2$, $3!=3\cdot2\cdot1=6$, $4!=24$, $5!=120$ e $6!=720$. Repare que o fatorial só está definido, neste nível, para naturais: não faz sentido falar em fatorial de número negativo ou de fração nas fórmulas de contagem do ensino médio.

O caso $n=0$ recebe definição especial: **$0!=1$**. Não é um capricho: é a definição que mantém a recorrência funcionando e que faz as fórmulas de contagem valerem também nos casos-limite. Por exemplo, o número de maneiras de ordenar zero objetos é um, a ordenação vazia, e a fórmula de combinações precisa de $0!=1$ para dar o resultado correto quando escolhemos todos os elementos.

A **relação de recorrência** é a propriedade mais usada: $n!=n\cdot(n-1)!$ para $n\ge1$. Ela diz que o fatorial de $n$ é $n$ vezes o fatorial anterior, e permite abrir um fatorial só até onde interessa, sem calcular o produto inteiro. É essa abertura parcial que torna as simplificações da próxima parte tão rápidas.

Vale insistir na leitura do símbolo: a exclamação vem depois do número e indica o produto decrescente inteiro, não uma ênfase nem uma operação sobre o algarismo final. Em expressões como $3!+2$, o fatorial se aplica só ao três, gerando $6+2=8$; já em $(3+2)!$, os parênteses mandam somar antes, gerando $5!=120$. Respeitar a ordem das operações e o alcance do símbolo evita erros bobos que custam questões fáceis, justamente aquelas que deveriam garantir pontos na prova.

## 3. Aprofundamento Técnico e Mecanismos

O crescimento do fatorial é muito rápido, mais rápido que qualquer potência fixa. Temos $7!=5040$, $8!=40320$, $9!=362880$ e $10!=3628800$, mais de três milhões. Com $15!$ já passamos de um trilhão, e $20!$ tem dezenove algarismos. Por isso, em prova, quase nunca calculamos fatoriais grandes por extenso: simplificamos antes, cancelando fatores comuns, e só multiplicamos o que sobra.

A ligação com contagem é direta: o número de **permutações** de $n$ elementos distintos, isto é, de ordenações possíveis, é $n!$. Cinco livros distintos numa prateleira podem ser arrumados de $5!=120$ maneiras; as letras de uma palavra com sete letras todas diferentes formam $7!=5040$ anagramas. Cada ordenação corresponde a uma sequência de escolhas com $n$, $n-1$, até $1$ possibilidades, exatamente o produto que define o fatorial.

Também vale notar o que o fatorial não é: $n!$ não é $n$ multiplicado por algo fixo, nem é potência. Confundir $4!$ com $4^2$ ou com $4\cdot3$ apenas são erros comuns de quem está começando. O produto vai até o $1$, incluindo todos os naturais intermediários, sem pular nenhum.

Também vale treinar a estimativa rápida de fatoriais intermediários. Saber que $7!=5040$, $8!=40320$ e $9!=362880$ permite julgar alternativas sem conta longa: se uma questão de ordenação de oito elementos oferece como resposta um número da ordem de centenas, ele está errado antes de qualquer cálculo. Essa familiaridade com as ordens de grandeza é parte do domínio do tema e se constrói com poucos valores memorizados e muitas simplificações feitas à mão, sempre cancelando antes de multiplicar.

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM, o fatorial aparece dentro de problemas de contagem e probabilidade, raramente isolado. A questão típica pede o número de ordenações, de anagramas ou de maneiras de organizar pessoas e objetos, e a resposta envolve um fatorial ou uma razão de fatoriais que precisa ser simplificada antes de qualquer multiplicação longa.

As pegadinhas são previsíveis. Primeira: tratar $0!$ como zero, quando vale um. Segunda: abrir o fatorial até o fim em expressões como $10!/8!$, calculando números enormes em vez de cancelar e obter $10\cdot9=90$. Terceira: somar fatoriais como se houvesse distributiva simples, achando que $3!+2!$ é $5!$; na verdade, $6+2=8$, bem longe de $120$.

Quarta: esquecer que o fatorial cresce rápido e chutar que $6!$ é um número pequeno, da ordem de dezenas, quando já é $720$. Em questões de estimativa e ordem de grandeza, saber que $10!$ passa de três milhões ajuda a eliminar alternativas absurdas sem conta completa.

Outra observação útil é que o fatorial aparece disfarçado em produtos que não trazem a exclamação. O produto $10\cdot9\cdot8$ é a razão $10!/7!$, e o produto $1\cdot2\cdot3\cdot4\cdot5$ é simplesmente $5!$. Reconhecer esses produtos como fatoriais ou razões de fatoriais permite usar cancelamentos e valores conhecidos, em vez de multiplicar tudo na mão. Em contagem, quase todo produto de naturais consecutivos decrescentes é, no fundo, um fatorial ou uma razão entre dois deles.

## 5. Exemplo Resolvido Passo a Passo

Calcule o valor de $6!/4!$ e o número de anagramas da palavra LIVRO, cujas cinco letras são todas diferentes.

Passo um: na razão de fatoriais, abra o numerador só até aparecer o denominador. Temos $6!=6\cdot5\cdot4!$, pela recorrência aplicada duas vezes. Substituindo, $6!/4!=(6\cdot5\cdot4!)/4!=6\cdot5=30$. O cancelamento do $4!$ evita calcular $720$ e $24$ separadamente, embora a conferência confirme: $720/24=30$.

Passo dois: anagramas de uma palavra com letras distintas são permutações das letras. LIVRO tem cinco letras diferentes, logo o número de anagramas é $5!=5\cdot4\cdot3\cdot2\cdot1=120$, incluindo a própria palavra LIVRO como uma das ordenações.

Passo três: observe a economia do método. Na razão, abrimos apenas dois fatores; no anagrama, o produto completo era pequeno e pôde ser calculado. A regra prática é: simplifique primeiro, multiplique depois, e só abra o fatorial até onde o cancelamento pede.

## 6. Estratégia e Síntese

A estratégia com fatoriais é sempre a mesma: reconheça o produto decrescente, use a recorrência $n!=n\cdot(n-1)!$ para abrir só o necessário, cancele o que for comum e multiplique apenas o que sobrar. Guarde os valores até $6!$ de memória e lembre que $0!=1$ e que o crescimento é rapidíssimo, o que torna a simplificação prévia indispensável.

Com essa base, a próxima parte ataca as simplificações algébricas e as equações com fatorial, em que a incógnita aparece dentro do símbolo e a recorrência é a ferramenta que destrava a resolução. Depois, a parte avançada trata de divisibilidade, zeros finais e estimativas de crescimento.

Por fim, o fatorial é a porta de entrada da análise combinatória inteira. Arranjos contam escolhas ordenadas e viram razões de fatoriais; combinações contam escolhas sem ordem e dividem por fatoriais; permutações com repetição dividem pelo fatorial das repetições. Quem domina definição, recorrência e cancelamento agora vai reconhecer essas fórmulas depois como variações do mesmo produto decrescente, e não como fórmulas soltas para decorar na véspera da prova.

## Pontos-chave

- $n!=n\cdot(n-1)\cdots2\cdot1$ para $n\ge1$, e $0!=1$ por definição.
- Recorrência: $n!=n\cdot(n-1)!$, que permite abrir o fatorial só até onde interessa.
- O número de ordenações de $n$ elementos distintos é $n!$.
- O fatorial cresce muito rápido: $10!$ já passa de três milhões; simplifique antes de multiplicar.
- Razões de fatoriais se resolvem por cancelamento: $6!/4!=6\cdot5=30$.

## Fontes

- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson; HAZZAN, Samuel. Fundamentos de Matemática Elementar: Combinatória e Probabilidade. São Paulo: Atual.
- MORGADO, Augusto César et al. Análise Combinatória e Probabilidade. Rio de Janeiro: SBM.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
