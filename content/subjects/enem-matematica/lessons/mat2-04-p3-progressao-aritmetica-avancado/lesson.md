# 4.3 - Progressão Aritmética: Definição e Termo Geral (Avançado)

## 1. Intuição e Cenário Real

Uma empresa vendeu trinta e três mil passagens em janeiro, trinta e quatro mil e quinhentas em fevereiro e trinta e seis mil em março, mantendo o mesmo aumento mensal. Quantas passagens venderá em dezembro? A resposta tentadora é somar mil e quinhentas doze vezes ao valor de janeiro, chegando a cinquenta e uma mil. Está errada: de janeiro a dezembro há onze saltos mensais, não doze, e o valor correto é quarenta e nove mil e quinhentas. Essa diferença de um salto é a pegadinha mais clássica da progressão aritmética, e ela aparece disfarçada em postes, prestações, anos, páginas e fileiras de cadeiras.

Uma **progressão aritmética**, ou PA, é uma sequência em que cada termo, a partir do segundo, nasce somando uma constante ao termo anterior. Essa constante é a **razão**, indicada por $r$. Quando a razão é positiva, a sequência cresce; quando é negativa, decresce; quando é zero, todos os termos são iguais. O ENEM raramente entrega a PA pronta e nomeada: ele esconde o padrão em aumentos mensais iguais, distâncias iguais entre postes, fileiras com a mesma quantidade a mais de assentos e ângulos que crescem de forma regular. Reconhecer o acréscimo constante é metade da questão; a outra metade é contar os saltos sem errar por um.

Nesta aula avançada, o foco é o termo geral e suas armadilhas: razão calculada entre termos não consecutivos, interpolação de meios, termos com incógnita, contagem inclusiva e a decisão sobre um valor pertencer ou não à sequência.

## 2. Fundamentos Básicos

Numa PA de primeiro termo $a_1$ e razão $r$, os termos são $a_1$, $a_1+r$, $a_1+2r$, $a_1+3r$ e assim por diante. Repare no padrão: o segundo termo recebeu uma razão, o terceiro recebeu duas, o quarto recebeu três. Logo, o termo de posição $n$ recebeu $n-1$ razões, o que gera a **fórmula do termo geral**: $a_n=a_1+(n-1)r$. O fator $n-1$ não é um capricho da fórmula; ele conta quantos saltos separam o primeiro termo do termo procurado. Quem usa $a_1+nr$ está contando um salto a mais, exatamente o erro das passagens de dezembro.

A razão pode ser obtida de quaisquer dois termos, e não apenas de vizinhos. Se conhecemos $a_3$ e $a_7$, a diferença entre eles corresponde a quatro saltos, ou seja, $a_7-a_3=4r$. De modo geral, $a_n-a_k=(n-k)r$, e portanto $r=(a_n-a_k)/(n-k)$. Dividir pela quantidade de termos entre eles, ou esquecer de dividir, são os dois erros típicos. Da mesma relação nasce a versão flexível do termo geral, $a_n=a_k+(n-k)r$, que permite partir de qualquer termo conhecido, sem precisar voltar ao primeiro.

Três termos consecutivos guardam uma propriedade poderosa: o termo do meio é a **média aritmética** dos vizinhos. Se $x$, $y$ e $z$ estão em PA nessa ordem, então $2y=x+z$. Essa condição resolve questões com incógnitas sem montar a sequência inteira. Ela também se estende: termos equidistantes de um centro têm soma constante, pois um está abaixo do centro o mesmo tanto que o outro está acima. Assim, numa PA finita, a soma de dois termos equidistantes dos extremos é igual à soma dos extremos.

## 3. Aprofundamento Técnico e Mecanismos

O primeiro mecanismo é **contar saltos, não termos**. Entre o termo de posição $k$ e o de posição $n$ existem $n-k$ saltos. Entre janeiro e dezembro, onze. Entre o primeiro e o décimo poste, nove intervalos. A pergunta que protege contra o erro é sempre a mesma: quantas vezes a razão foi somada para chegar aqui? Se a resposta for o número de termos, provavelmente há um salto a mais na conta.

![Gráfico de pontos de uma progressão aritmética crescente, mostrando que do primeiro ao sexto termo há cinco saltos de razão, e não seis](images/progressao-aritmetica-saltos.webp)

O segundo mecanismo é a **interpolação aritmética**: inserir $k$ meios entre dois números dados, formando uma PA em que eles são os extremos. Se inserimos quatro meios entre três e vinte e oito, a sequência final tem seis termos e cinco intervalos, logo a razão é $(28-3)/5=5$ e os meios são oito, treze, dezoito e vinte e três. A pegadinha é dividir por $k$, a quantidade de meios, em vez de dividir por $k+1$, a quantidade de intervalos. Meios inseridos e intervalos diferem sempre por um, o mesmo erro de contagem em outra roupa.

O terceiro mecanismo trata de **termos com incógnita**. Quando três expressões estão em PA, aplica-se a condição do termo médio: o dobro do central é a soma dos outros dois. Para três, quatro ou cinco termos desconhecidos, a notação simétrica facilita: três termos escrevem-se $x-r$, $x$ e $x+r$; cinco termos, $x-2r$, $x-r$, $x$, $x+r$ e $x+2r$. Com essa escrita, a soma dos termos elimina a razão e entrega o termo central de imediato. Já em quatro termos, usa-se $x-3r$, $x-r$, $x+r$ e $x+3r$ quando se quer simetria, lembrando que aí a razão verdadeira da PA é $2r$, detalhe que derruba muita gente.

O quarto mecanismo é decidir **pertencimento e posição**. Dado um valor candidato, isola-se $n$ na fórmula do termo geral. Se $n$ resultar inteiro e positivo, o valor pertence à PA e $n$ é sua posição; se resultar fracionário, o valor nunca aparece, por mais próximo que pareça. O mesmo raciocínio conta múltiplos num intervalo: numa lista de múltiplos de sete entre cem e quinhentos, o primeiro é cento e cinco e o último é quatrocentos e noventa e sete, e a quantidade de termos é $(497-105)/7+1=57$. O mais um final é a contagem inclusiva: a diferença dividida pela razão conta os saltos, e os termos são um a mais que os saltos.

O quinto mecanismo envolve **razão negativa e limiares**. Numa PA decrescente, perguntas como em que mês o estoque fica negativo ou a partir de qual termo o valor passa de certo limite viram inequações em $n$. Resolve-se a inequação e toma-se o primeiro inteiro que a satisfaz, conferindo o termo anterior para não errar por um. Se o primeiro termo é cem e a razão é menos seis, o termo fica negativo quando $100-6(n-1)<0$, ou seja, $n$ maior que dezessete vírgula sessenta e seis; o primeiro termo negativo é o décimo oitavo. Arredondar para dezessete seria a resposta de quem resolveu a conta e esqueceu de testar.

As relações centrais desta aula são:

$$a_n=a_1+(n-1)r\qquad\text{e}\qquad a_n=a_k+(n-k)r$$

$$r=\frac{a_n-a_k}{n-k}\qquad\text{e}\qquad 2y=x+z\ \text{para }x,y,z\text{ em PA}$$

$$r=\frac{b-a}{k+1}\ \text{ao interpolar }k\text{ meios entre }a\text{ e }b$$

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM cobra PA em vendas mensais, postes e cercas, fileiras de teatro, prestações, treinamento com aumento semanal de distância, ângulos de polígonos e crescimento populacional aproximado por acréscimos iguais. A primeira pegadinha é o **salto a mais**: usar $nr$ em vez de $(n-1)r$, ou somar a razão doze vezes de janeiro a dezembro. A segunda é a **contagem inclusiva** esquecida: numa estrada de dois quilômetros com postes a cada cinquenta metros, incluindo os dois extremos, são quarenta intervalos e quarenta e um postes, não quarenta.

A terceira pegadinha é calcular a razão entre termos distantes **sem dividir pela distância** entre as posições, ou dividindo pela quantidade de termos intermediários. A quarta é a interpolação dividida por $k$ em vez de $k+1$. A quinta é o **índice deslocado**: o enunciado pode chamar de ano zero o valor inicial, ou dar o valor de dois mil e vinte como primeiro termo e perguntar por dois mil e trinta, que é o décimo primeiro termo, não o décimo. Antes de aplicar a fórmula, escreva ao lado de cada dado a posição que ele ocupa.

Há ainda armadilhas de leitura: aumento percentual constante não é PA, e sim progressão geométrica; acréscimo constante em reais é PA mesmo quando o enunciado fala em porcentagem sobre um valor fixo. Sequências em que a diferença cresce também não são PA, ainda que pareçam regulares. E quando a pergunta pede a quantidade de termos, e não o último termo, o mais um da contagem inclusiva decide a alternativa. O ritual de defesa é curto: identifique a razão, marque as posições, conte os saltos e teste o resultado num termo pequeno conhecido.

## 5. Exemplo Resolvido Passo a Passo

Um teatro tem fileiras em que cada uma possui quatro assentos a mais que a anterior. A quinta fileira tem trinta e oito assentos. Determine quantos assentos tem a primeira fileira, quantos tem a décima segunda e qual é a primeira fileira com mais de oitenta assentos.

Passo um: organize as posições. Chamando de $a_n$ a quantidade de assentos da fileira $n$, a razão é $r=4$ e sabemos que $a_5=38$. Pela versão flexível do termo geral, $a_5=a_1+(5-1)\cdot4$, ou seja, $38=a_1+16$, logo $a_1=22$. Repare que da primeira à quinta fileira há quatro saltos, não cinco; usar cinco saltos daria dezoito, uma das alternativas erradas prováveis.

Passo dois: avance até a décima segunda fileira partindo da quinta, sem voltar ao início. De $a_5$ a $a_{12}$ são sete saltos de quatro assentos: $a_{12}=38+7\cdot4=66$. Conferindo pelo primeiro termo, $a_{12}=22+11\cdot4=66$, o mesmo resultado, como tinha de ser.

Passo três: encontre o limiar. Queremos o menor $n$ com $a_n$ maior que oitenta, isto é, $22+(n-1)\cdot4>80$. Daí $(n-1)\cdot4>58$, $n-1>14{,}5$ e $n>15{,}5$. O primeiro inteiro válido é $n=16$. Testando os vizinhos: a décima quinta fileira tem $22+14\cdot4=78$ assentos, ainda abaixo de oitenta, e a décima sexta tem $22+15\cdot4=82$, acima. Portanto, a primeira fileira com mais de oitenta assentos é a décima sexta.

Passo quatro: interprete. O problema misturou três movimentos típicos do ENEM: voltar ao primeiro termo, avançar de um termo intermediário e cruzar um limiar com inequação. Em todos, quem contou saltos em vez de termos acertou; quem somou a razão uma vez a mais errou por pouco, que é exatamente como as alternativas erradas são construídas.

## Pontos-chave

- PA é a sequência de acréscimo constante; a razão $r$ é esse acréscimo, positivo, negativo ou zero.
- Termo geral: $a_n=a_1+(n-1)r$, porque do primeiro ao enésimo termo há $n-1$ saltos.
- De qualquer termo conhecido: $a_n=a_k+(n-k)r$ e $r=(a_n-a_k)/(n-k)$.
- Três termos em PA obedecem a $2y=x+z$; o termo do meio é a média dos vizinhos.
- Interpolar $k$ meios divide a diferença por $k+1$ intervalos, nunca por $k$.
- Quantidade de termos é saltos mais um: contagem inclusiva em postes, múltiplos e intervalos.
- Valor pertence à PA somente se a posição calculada for inteira e positiva.
- Limiar em PA decrescente ou crescente vira inequação em $n$, com teste dos vizinhos.

## Fontes

- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson et al. Fundamentos de Matemática Elementar. São Paulo: Atual.
- LIMA, Elon Lages et al. A Matemática do Ensino Médio. Rio de Janeiro: Sociedade Brasileira de Matemática.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
