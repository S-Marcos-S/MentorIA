# 20.3 - Fatorial (Avançado)

## 1. Intuição e Cenário Real

Nas partes anteriores, o fatorial foi ferramenta de contagem e de simplificação. Agora ele vira objeto de estudo: quantos zeros tem $100!$ no final, por quais números um fatorial grande é divisível, quão rápido ele cresce comparado a potências e como somas envolvendo fatoriais podem se cancelar em cadeia.

Essas perguntas parecem exigir calcular números gigantescos, mas todas se resolvem olhando para a **estrutura de fatores** do produto $n!=1\cdot2\cdots n$, sem multiplicar nada. Contar quantas vezes um primo aparece nesse produto é a ideia central, formalizada pela **fórmula de Legendre**.

Nesta parte, tratamos de zeros finais, divisibilidade, crescimento e da soma telescópica $n\cdot n!=(n+1)!-n!$, fechando o tópico com a aproximação de Stirling para estimar fatoriais grandes.

Uma última conexão importante é com probabilidade. Muitos problemas de probabilidade em espaços amostrais de ordenações têm numerador e denominador com fatoriais que se cancelam quase por completo, deixando uma fração simples. Por exemplo, a probabilidade de uma ordenação aleatória de cinco pessoas colocar uma pessoa específica em primeiro lugar é $4!/5!=1/5$, sem calcular fatorial algum. Reconhecer o cancelamento antes de multiplicar é o que torna esses problemas viáveis em prova, e a estrutura de fatores é a garantia de que o cancelamento é legítimo.

![Diagrama escuro do fatorial avançado: zeros finais por fatores dois e cinco, divisibilidade e soma telescópica](images/fatorial.svg)

## 2. Fundamentos Básicos

Um zero no final de um número vem de um fator $10=2\cdot5$. Em $n!$, fatores $2$ são abundantes, pois metade dos números do produto é par; os fatores $5$ são o gargalo. Portanto, o número de zeros finais de $n!$ é igual à quantidade de fatores $5$ no produto, contados com multiplicidade: múltiplos de $5$ contribuem com um fator, múltiplos de $25$ com um a mais, múltiplos de $125$ com outro, e assim por diante.

A **fórmula de Legendre** generaliza: o expoente do primo $p$ na fatoração de $n!$ é a soma dos quocientes inteiros de $n$ por $p$, por $p^2$, por $p^3$, até zerar. Para os zeros de $100!$, somamos $100/5=20$ com $100/25=4$, total $24$ zeros finais. Para $25!$, são $5+1=6$ zeros, e não apenas cinco, porque o próprio $25$ traz dois fatores $5$.

A mesma contagem decide divisibilidade: $n!$ é divisível por qualquer produto cujos fatores primos caibam nos expoentes disponíveis. Em particular, para $n\ge$ certo ponto, $n!$ é divisível por números como $2^k$, $3^k$ e até por primos menores ou iguais a $n$, que aparecem como fatores do produto.

Vale conectar a fórmula de Legendre com a fatoração completa de fatoriais pequenos, para ver a contagem funcionando. Em $10!$, os expoentes são: primo $2$ com expoente $8$, primo $3$ com expoente $4$, primo $5$ com expoente $2$ e primo $7$ com expoente $1$, de modo que $10!=2^8\cdot3^4\cdot5^2\cdot7$. Conferir esse produto dá $3628800$, o valor conhecido. A fatoração mostra, de uma só vez, todos os divisores possíveis e explica por que $10!$ tem exatamente dois zeros finais, limitados pelo expoente do $5$.

## 3. Aprofundamento Técnico e Mecanismos

O crescimento do fatorial supera qualquer exponencial de base fixa: para $n$ grande, $n!$ é muito maior que $2^n$, $3^n$ ou $10^n$ com $n$ fixo na base e crescendo no expoente, porque os fatores do produto também crescem. Comparações simples usam cancelamento: $10!/2^{10}$ pode ser estimado agrupando fatores, e desigualdades como $n!>2^{n-1}$ para $n\ge3$ se provam observando que, a partir do fator $3$, cada fator do produto é pelo menos $2$, com sobra.

Para estimar o tamanho de $n!$ sem calculá-lo, a **aproximação de Stirling** afirma que $n!$ é aproximadamente $\sqrt{2\pi n}\\,(n/e)^n$, com erro relativo pequeno para $n$ grande. Ela explica por que o número de algarismos de $n!$ cresce como $n\log n$ e é a ferramenta padrão quando a questão pede ordem de grandeza de fatoriais enormes, como os que aparecem em probabilidade e estatística.

Outra identidade elegante é a **soma telescópica**: como $n\cdot n!=(n+1-1)n!=(n+1)!-n!$, a soma de $k\cdot k!$ de $k=1$ até $n$ se cancela em cadeia e resulta $(n+1)!-1$. Somar termos que parecem monstruosos vira, assim, uma única subtração.

Fechando o tópico, o fatorial deve ser lembrado em três camadas: o produto decrescente que conta ordenações, a recorrência que simplifica expressões e equações, e a estrutura de fatores primos que decide zeros finais, divisibilidade e tamanho. Cada camada responde a um tipo de pergunta, e a habilidade avançada é identificar, pelo enunciado, qual camada está sendo cobrada. Com isso, o caminho está aberto para o princípio fundamental da contagem, que organiza as multiplicações de possibilidades em geral.

## 4. Como o ENEM Cobra e Pegadinhas

As pegadinhas avançadas são de contagem de fatores. Primeira: contar os zeros finais de $25!$ como cinco, esquecendo o fator $5$ extra do próprio $25$; o correto é seis. Segunda: achar que zeros finais vêm só dos múltiplos de $10$, quando pares como $2$ e $5$, ou $4$ e $25$, também produzem zeros ao se combinarem no produto.

Terceira: concluir que, se $a$ divide $n!$, então $a\le n$; na verdade, produtos de fatores menores, como $6\cdot7=42$ dividindo $7!$, mostram que divisores podem passar de $n$. Quarta: comparar $n!$ com $n^n$ e errar o sentido: cada fator de $n!$ é no máximo $n$, e vários são menores, logo $n!<n^n$ para $n>1$.

Quinta: aplicar Stirling como igualdade exata em $n$ pequeno, onde o erro relativo ainda é perceptível. A aproximação é assintótica: excelente para estimar ordens de grandeza com $n$ grande, inadequada para dar o valor exato de $10!$ numa questão de múltipla escolha.

Outra aplicação da contagem de fatores é decidir se uma fração com fatoriais é um número inteiro. A razão $(2n)!/(n!n!)$, que conta as combinações de $2n$ elementos tomados $n$ a $n$, é sempre inteira, embora isso não seja óbvio olhando os fatores. A prova usa Legendre: para cada primo, o expoente no numerador é pelo menos o dobro do expoente em $n!$, garantindo que o denominador caiba no numerador. É um exemplo bonito de como a estrutura de fatores prova integridade sem calcular valor algum.

## 5. Exemplo Resolvido Passo a Passo

Quantos zeros finais tem $50!$ e qual é o valor da soma $1\cdot1!+2\cdot2!+\cdots+10\cdot10!$?

Passo um: conte os fatores $5$ em $50!$ pela fórmula de Legendre. Múltiplos de $5$ até $50$: $50/5=10$ fatores. Múltiplos de $25$: $50/25=2$ fatores extras, vindos do $25$ e do $50$. Múltiplos de $125$: nenhum. Total: $10+2=12$ fatores $5$, e como há fatores $2$ de sobra, $50!$ termina com $12$ zeros.

Passo dois: na soma, use a identidade telescópica $k\cdot k!=(k+1)!-k!$ em cada parcela. A soma vira $(2!-1!)+(3!-2!)+\cdots+(11!-10!)$, e todos os termos intermediários se cancelam, sobrando $11!-1!=11!-1$.

Passo três: calcule o resultado final: $11!=39916800$, logo a soma vale $39916800-1=39916799$. Repare na economia: dez parcelas com fatoriais até $10!$ foram somadas sem calcular nenhuma delas individualmente, apenas reconhecendo a estrutura de cancelamento em cadeia.

## 6. Estratégia e Síntese

A estratégia avançada com fatoriais é olhar a estrutura, não o valor: conte fatores primos com Legendre para zeros finais e divisibilidade, compare crescimentos por cancelamento e desigualdades simples, estime ordens de grandeza com Stirling quando $n$ é grande e procure cancelamentos telescópicos em somas.

Com isso, o fatorial está completo: definição e recorrência, simplificação algébrica e equações, e agora a análise estrutural do produto. É a base para o próximo tópico, o princípio fundamental da contagem, que organiza as multiplicações de possibilidades das quais o fatorial é o caso mais famoso.

Por fim, o crescimento do fatorial tem consequência prática em computação e probabilidade: fatoriais transbordam rapidamente a capacidade de calculadoras e planilhas, e por isso programas trabalham com logaritmos de fatoriais ou com a aproximação de Stirling. Saber que $100!$ tem $158$ algarismos, e não um valor calculável na mão, muda a estratégia diante de qualquer problema que envolva fatoriais grandes: estima-se, compara-se e simplifica-se, em vez de multiplicar.

## Pontos-chave

- Zeros finais de $n!$ são os fatores $5$ do produto, contados com multiplicidade pela fórmula de Legendre.
- Expoente do primo $p$ em $n!$: soma dos quocientes inteiros de $n$ por $p$, $p^2$, $p^3$, até zerar.
- $100!$ tem $24$ zeros finais e $25!$ tem $6$, por causa do fator $5$ extra do próprio $25$.
- Soma telescópica: $k\cdot k!=(k+1)!-k!$, e a soma até $n$ resulta $(n+1)!-1$.
- Stirling estima $n!$ por $\sqrt{2\pi n}(n/e)^n$ para $n$ grande; não é igualdade exata.

## Fontes

- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson; HAZZAN, Samuel. Fundamentos de Matemática Elementar: Combinatória e Probabilidade. São Paulo: Atual.
- MORGADO, Augusto César et al. Análise Combinatória e Probabilidade. Rio de Janeiro: SBM.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
