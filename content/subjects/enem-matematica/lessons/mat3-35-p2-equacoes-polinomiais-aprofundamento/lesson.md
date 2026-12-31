# 35.2 - Equações Polinomiais (Aprofundamento)

## 1. Intuição e Cenário Real

Às vezes não precisamos das raízes uma a uma: basta a soma ou o produto delas. As relações de Girard entregam essas quantidades direto dos coeficientes, sem resolver a equação. E quando precisamos das raízes, o teorema da raiz racional limita as candidatas a uma lista finita de frações, transformando adivinhação em busca organizada.

![Soma e produto das raízes ligados aos coeficientes](images/equacoes-polinomiais-aprofundamento.svg)

Essas duas ferramentas, somadas à redução de grau por Briot-Ruffini, formam o método completo de resolução de cúbicas e quárticas com raízes racionais, o padrão das questões escolares e de vestibular. A teoria dos complexos conjugados completa o quadro, dizendo o que esperar das raízes não reais.

Nesta parte, derivamos Girard para graus dois, três e o padrão geral, aplicamos a raiz racional e resolvemos equações completas combinando teste de candidatas, redução e Bhaskara.


## 2. Fundamentos Básicos

Para $ax^2+bx+c=0$ de raízes $r_1$ e $r_2$, Girard diz $r_1+r_2=-\frac{b}{a}$ e $r_1r_2=\frac{c}{a}$. Para a cúbica $ax^3+bx^2+cx+d=0$ de raízes $r_1,r_2,r_3$: a soma é $-\frac{b}{a}$, a soma dos produtos dois a dois é $\frac{c}{a}$ e o produto das três é $-\frac{d}{a}$. O padrão alterna sinais: cada relação usa o coeficiente seguinte dividido por $a$, com sinal trocado nas posições ímpares.

A origem das relações é a decomposição: expandindo $a(x-r_1)(x-r_2)(x-r_3)$ e comparando coeficientes, as somas elementares das raízes aparecem multiplicadas por $a$, com sinais alternados. Por isso Girard vale também com raízes complexas e multiplicidades, sem exceção: é identidade algébrica, não aproximação.

O teorema da raiz racional afirma que, num polinômio com coeficientes inteiros, toda raiz racional $\frac{p}{q}$ em forma irredutível tem $p$ dividindo o termo independente e $q$ dividindo o coeficiente dominante. Para $2x^3-3x^2-11x+6$, as candidatas têm numerador divisor de $6$ e denominador divisor de $2$: $\pm1,\pm2,\pm3,\pm6,\pm\frac{1}{2},\pm\frac{3}{2}$. Testar essa lista é finito e rápido.

Se os coeficientes são reais e $z=a+bi$, com $b\ne0$, é raiz, então o conjugado $\bar{z}=a-bi$ também é raiz, com a mesma multiplicidade. O produto $(x-z)(x-\bar{z})=x^2-2ax+(a^2+b^2)$ é um quadrático de coeficientes reais, e é assim que fatores quadráticos irredutíveis aparecem na fatoração real. Conhecer uma raiz complexa entrega duas de uma vez.

Um aprofundamento de Girard é a leitura para graus maiores: numa quártica $ax^4+bx^3+cx^2+dx+e=0$, a soma das raízes é $-b/a$, a soma dos produtos dois a dois é $c/a$, a soma dos produtos três a três é $-d/a$ e o produto das quatro é $e/a$. O padrão de sinais alternados e coeficientes em sequência vale para qualquer grau, sem precisar decorar caso a caso.


[[interactive:int-1]]

## 3. Aprofundamento Técnico e Mecanismos

O método completo para uma cúbica de coeficientes inteiros é: listar as candidatas racionais, testar com Briot-Ruffini ou valor numérico até achar uma raiz, reduzir ao quociente quadrático e resolver por Bhaskara ou soma e produto. Se nenhuma candidata funciona, a cúbica não tem raiz racional, embora tenha raiz real irracional, fora do alcance desse método elementar.

Girard também resolve problemas inversos e de parâmetros. Se as raízes de $x^3-6x^2+11x-6=0$ somam $6$ e o produto é $6$, qualquer questão sobre soma de quadrados usa $(r_1+r_2+r_3)^2=r_1^2+r_2^2+r_3^2+2(r_1r_2+r_1r_3+r_2r_3)$, com os valores de Girard substituídos. Somar potências das raízes sem conhecê-las é uma aplicação clássica e elegante.

Com uma raiz complexa conhecida, o caminho é dividir pelo quadrático real associado ou aplicar Briot-Ruffini duas vezes, com $z$ e $\bar{z}$. Por exemplo, se $1+i$ é raiz de uma quártica real, o fator $(x-(1+i))(x-(1-i))=x^2-2x+2$ divide o polinômio, e o quociente quadrático entrega as outras duas raízes.

Também é útil a leitura de sinais das raízes por Girard: produto positivo numa cúbica de coeficiente dominante positivo, por exemplo, restringe as combinações de sinais possíveis. Combinar soma, produto e número de raízes reais possíveis antecipa a estrutura da resposta e detecta erros de conta antes do fim.

Também é útil combinar Girard com uma raiz conhecida para achar as demais sem dividir: se uma raiz da cúbica é conhecida, soma e produto das outras duas saem das relações, e elas viram raízes de uma quadrática montada por soma e produto. É um atalho elegante quando a divisão parece trabalhosa, embora o dispositivo continue sendo o caminho mais mecânico.

Na raiz racional, um refinamento é eliminar candidatas por sinal e tamanho antes de testar: se todos os coeficientes são positivos, não há raiz positiva; se o polinômio cresce rápido, candidatas grandes podem ser descartadas avaliando o sinal. Ordenar os testes dos divisores menores para os maiores costuma encontrar a raiz cedo nas questões escolares.

Um problema clássico de Girard é determinar o terceiro coeficiente a partir de duas raízes conhecidas e da soma total: conhecida a soma das três raízes e duas delas, a terceira sai por subtração, e o produto entrega o termo independente. Esse caminho dispensa a divisão e mostra como as relações funcionam como sistema de informações sobre as raízes.


[[interactive:int-2]]

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM e nos vestibulares, Girard aparece pedindo soma ou produto das raízes sem resolvê-las, ou um coeficiente a partir de uma raiz dada e das relações. A raiz racional aparece disfarçada: a questão dá que a equação tem raiz inteira e pede as demais, esperando o teste dos divisores do termo independente.

As pegadinhas: errar o sinal da soma, esquecendo o menos em $-\frac{b}{a}$; usar o produto da cúbica como $\frac{d}{a}$ em vez de $-\frac{d}{a}$; listar candidatas racionais esquecendo os denominadores quando o coeficiente dominante não é um; e tratar raiz complexa isolada, sem o par conjugado, em polinômio de coeficientes reais.

Outra armadilha é aplicar a raiz racional a coeficientes não inteiros sem antes multiplicar a equação para torná-los inteiros, ou concluir que não há raiz real porque nenhuma candidata racional funcionou: a cúbica sempre tem raiz real, apenas pode ser irracional.

Por fim, a conferência por Girard deve virar reflexo ao terminar qualquer resolução: soma e produto das raízes encontradas comparados aos coeficientes detectam raiz trocada, sinal errado e multiplicidade esquecida. É uma verificação de segundos que protege questões longas de grau três e quatro.

Também se cobram equações com raízes em relação simples, como uma raiz o dobro da outra ou raízes consecutivas: escreve-se a relação, usa-se soma e produto de Girard e resolve-se o sistema resultante. A estrutura é sempre a mesma: traduzir a relação entre raízes para as somas elementares conhecidas pelos coeficientes.


## 5. Exemplo Resolvido Passo a Passo

Resolva $2x^3-3x^2-11x+6=0$ e confira por Girard. Passo um: as candidatas racionais têm numerador divisor de $6$ e denominador divisor de $2$. Testando $x=3$: $54-27-33+6=0$, logo $3$ é raiz. Passo dois: Briot-Ruffini com coeficientes $2,-3,-11,6$ e $a=3$ gera quociente $2x^2+3x-2$, cujas raízes são $\frac{-3\pm5}{4}$, ou seja, $\frac{1}{2}$ e $-2$.

Passo três, conferência por Girard: a soma das raízes é $3+\frac{1}{2}-2=\frac{3}{2}$, e $-\frac{b}{a}=-\frac{-3}{2}=\frac{3}{2}$. O produto é $3\cdot\frac{1}{2}\cdot(-2)=-3$, e $-\frac{d}{a}=-\frac{6}{2}=-3$. As relações confirmam as três raízes sem refazer nenhuma conta, exatamente o papel de controle que Girard desempenha.

Como síntese, Girard e raiz racional são ferramentas complementares: uma lê informações das raízes direto dos coeficientes, a outra limita onde as raízes racionais podem estar. Juntas com a redução de grau, elas formam um método completo e auditável, em que cada etapa pode ser conferida pela seguinte, e nenhum passo depende de adivinhação sem controle ao longo da resolução.

Essa auditabilidade é a maior virtude do método: se algo não confere, sabe-se exatamente em qual etapa procurar o erro, em vez de recomeçar a questão do zero sob pressão.

Em prova, essa capacidade de localizar o erro numa etapa específica vale tanto quanto acertar o método, porque permite corrigir sem perder o restante da resolução já construída até ali.

Manter esse controle por etapas é o que transforma um método longo em procedimento seguro, mesmo sob pressão de tempo e com coeficientes pouco amigáveis no enunciado da questão proposta.


[[interactive:int-3]]

## Pontos-chave

- Girard: soma das raízes é $-b/a$; produtos elementares alternam sinais sobre os coeficientes.
- Na cúbica, soma dos produtos dois a dois é $c/a$ e o produto das três raízes é $-d/a$.
- Raiz racional $p/q$ irredutível: $p$ divide o termo independente e $q$ divide o dominante.
- Coeficientes reais: raiz complexa vem com a conjugada, formando quadrático real associado.
- Método completo: candidatas, teste, Briot-Ruffini, quociente quadrático e conferência por Girard.

## Fontes

- IEZZI, Gelson et al. Fundamentos de Matemática Elementar. São Paulo: Atual.
- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
