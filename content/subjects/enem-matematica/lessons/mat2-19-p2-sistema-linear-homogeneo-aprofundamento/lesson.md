# 19.2 - Sistema Linear Homogêneo (Aprofundamento)

## 1. Intuição e Cenário Real

Quando o determinante principal é diferente de zero, o sistema homogêneo tem apenas a solução trivial e não há o que descrever. O trabalho interessante começa quando $D=0$, ou quando o sistema nem é quadrado: existem soluções não triviais, em número infinito, e precisamos descrever **todas** elas de forma organizada, e não apenas exibir um exemplo solto.

A descrição completa é a **solução geral**: uma expressão com parâmetros livres que gera cada solução do sistema quando os parâmetros assumem valores reais. Por exemplo, dizer que as soluções de $x+y=0$ são $(t,-t)$, com $t$ real, descreve todas de uma vez, incluindo a trivial, que corresponde a $t=0$.

Nesta parte, aprendemos a obter a solução geral por escalonamento, a identificar incógnitas principais e livres e a calcular o grau de liberdade, incluindo o caso importante de mais incógnitas que equações, em que a solução não trivial é garantida sem calcular determinante algum.

Um hábito que rende muito é terminar cada resolução escrevendo o grau de liberdade e uma solução não trivial de exemplo, quando ela existir. O grau de liberdade resume a estrutura do conjunto-solução, e o exemplo concreto serve de teste: substituindo o exemplo nas equações originais, qualquer erro de sinal ou de parametrização aparece na hora. Se o exemplo não satisfaz o sistema, a descrição está errada, por mais elegante que pareça. Essa dupla conferência, estrutura e exemplo, é rápida e elimina a maioria dos erros de descrição que aparecem em provas e listas de exercícios sobre sistemas homogêneos.

![Diagrama escuro da descrição das soluções do homogêneo: escalonamento, incógnita livre como parâmetro e grau de liberdade](images/sistema-linear-homogeneo.svg)

## 2. Fundamentos Básicos

O procedimento é o **escalonamento** do sistema homogêneo. Como os termos independentes são nulos e continuam nulos durante as operações, trabalhamos só com a matriz dos coeficientes. Ao final, cada equação não nula tem uma **incógnita principal**, aquela do pivô, expressa em função das demais. As incógnitas sem pivô são as **incógnitas livres**: elas recebem parâmetros, como $t$ ou $s$, e as principais são escritas em função desses parâmetros.

O número de parâmetros é o **grau de liberdade** do sistema, dado por $n-p$, em que $n$ é o número de incógnitas e $p$ é o posto da matriz dos coeficientes, isto é, o número de pivôs. Grau de liberdade zero significa apenas a solução trivial; grau um significa soluções sobre uma reta pela origem; grau dois, sobre um plano pela origem.

Veja o sistema $x+y+z=0$ e $x-y=0$. Da segunda equação, $y=x$; substituindo na primeira, $2x+z=0$, ou seja, $z=-2x$. Com $x=t$ livre, a solução geral é $(t,t,-2t)$: grau de liberdade um, pois $n=3$ e $p=2$.

Um detalhe prático do escalonamento homogêneo é que nunca surge a equação contraditória $0=c$ com $c\ne0$, porque os termos independentes permanecem nulos em todas as operações. O que pode surgir é a equação $0=0$, sinal de redundância, que simplesmente é descartada, reduzindo o posto. Por isso, escalonar um homogêneo é mais simples que escalonar um sistema completo: não há coluna de termos independentes para acompanhar, e cada linha nula apenas informa que aquela equação não acrescentava informação nova ao sistema.

## 3. Aprofundamento Técnico e Mecanismos

Um teorema de grande utilidade prática: todo sistema homogêneo com **mais incógnitas que equações** admite solução não trivial. A razão é a contagem de pivôs: com $m$ equações, há no máximo $m$ pivôs; se $n>m$, sobra pelo menos uma incógnita livre, e atribuir a ela um valor diferente de zero produz solução não trivial. O grau de liberdade é pelo menos $n-m$.

Isso dispensa determinante em situações como duas equações homogêneas e três incógnitas: a solução não trivial está garantida, e o trabalho é apenas descrever a solução geral. É o que acontece, por exemplo, ao procurar um vetor perpendicular a dois vetores dados no espaço: as condições de perpendicularidade formam um sistema homogêneo dois por três, cuja solução geral dá a direção procurada.

O recíproco não vale: mais equações que incógnitas não garante apenas a trivial, pois as equações podem ser redundantes. Nesse caso, quem decide é o posto: se $p=n$, só a trivial; se $p<n$, há incógnita livre e soluções não triviais, mesmo com equações sobrando.

Em resumo operacional: escalone, conte os pivôs, calcule o grau de liberdade e só então escreva a solução geral. Essa ordem evita parametrizar incógnita errada e deixa claro, antes da descrição, quantos parâmetros ela deve conter. Se a descrição final tiver número de parâmetros diferente do grau de liberdade calculado, há erro no caminho e a revisão deve começar pelo escalonamento, não pela resposta final.

## 4. Como o ENEM Cobra e Pegadinhas

As pegadinhas desta etapa são de descrição. Primeira: exibir uma solução não trivial e parar, quando o enunciado pede a solução geral ou todas as soluções. Segunda: esquecer que a solução trivial faz parte da solução geral, correspondendo aos parâmetros iguais a zero; ela não deve ser excluída da descrição. Terceira: contar o grau de liberdade pelo número de equações, e não pelo posto, o que erra quando há equações redundantes.

Quarta: escolher como livre uma incógnita que tem pivô, gerando expressões inconsistentes. A escolha segura é: livres são as incógnitas sem pivô após o escalonamento, embora, em sistemas simples, qualquer incógnita possa ser parametrizada desde que as contas fechem. Quinta: em sistema com mais incógnitas que equações, tentar calcular determinante, que não existe, em vez de usar o teorema da garantia e escalonar.

Por fim, confira sempre a solução geral substituindo a expressão paramétrica nas equações originais: cada equação deve virar uma identidade em $t$, do tipo $0=0$, para todo valor do parâmetro.

A escolha das incógnitas livres também merece comentário. O procedimento padrão declara livres as incógnitas sem pivô, mas, em sistemas pequenos, muitas vezes é mais cômodo parametrizar outra incógnita, desde que as relações permitam expressar todas as demais em função dela. As descrições resultantes são equivalentes, apenas com parâmetros diferentes, e representam o mesmo conjunto de soluções. O que não pode mudar é o número de parâmetros: ele é o grau de liberdade, uma propriedade do sistema, e não da descrição escolhida.

## 5. Exemplo Resolvido Passo a Passo

Descreva todas as soluções do sistema homogêneo $x+2y-z=0$ e $2x+4y-2z=0$ e determine o grau de liberdade.

Passo um: observe que a segunda equação é o dobro da primeira, logo é redundante e o posto é $p=1$. Com $n=3$ incógnitas, o grau de liberdade é $n-p=2$: esperamos dois parâmetros livres na solução geral.

Passo dois: da equação restante, $x+2y-z=0$, isolamos a incógnita principal $x$, obtendo $x=z-2y$. As incógnitas livres são $y$ e $z$; chamando $y=s$ e $z=t$, a solução geral fica $(t-2s,s,t)$, com $s$ e $t$ reais quaisquer.

Passo três: confira e interprete. Substituindo na primeira equação, $(t-2s)+2s-t=0$, identidade válida para todos $s$ e $t$; a segunda equação, sendo o dobro, também se satisfaz. A solução trivial corresponde a $s=t=0$, e soluções não triviais abundam, como $(1,0,1)$ para $s=0$ e $t=1$. Geometricamente, as soluções formam um plano pela origem.

## 6. Estratégia e Síntese

A estratégia completa fica assim: escalone o sistema homogêneo, identifique os pivôs e o posto $p$, declare livres as incógnitas sem pivô, atribua parâmetros a elas e expresse as principais em função dos parâmetros. O grau de liberdade $n-p$ diz quantos parâmetros haverá e qual é a geometria do conjunto-solução: ponto, reta, plano ou além.

Com mais incógnitas que equações, a existência de solução não trivial é automática e o esforço vai todo para a descrição. Na próxima parte, conectamos o homogêneo ao sistema completo, cuja solução geral é uma solução particular somada a todas as soluções do homogêneo associado, e tratamos de aplicações como balanceamento de equações químicas e condições sobre o parâmetro.

Por fim, a solução geral tem uma estrutura algébrica bonita: somando duas soluções do homogêneo, obtemos outra solução, e multiplicando uma solução por qualquer número real, também. É por isso que o conjunto-solução é descrito por combinações dos parâmetros: cada parâmetro livre contribui com uma direção básica, e toda solução é combinação dessas direções. Essa estrutura, que aqui aparece de forma concreta, é a semente da ideia de espaço vetorial que a álgebra linear desenvolve depois.

## Pontos-chave

- A solução geral descreve todas as soluções com parâmetros livres, incluindo a trivial com parâmetros nulos.
- No escalonamento, incógnitas com pivô são principais; sem pivô, são livres e viram parâmetros.
- O grau de liberdade é $n-p$: zero é só a trivial, um é uma reta, dois é um plano pela origem.
- Mais incógnitas que equações garante solução não trivial, com grau de liberdade pelo menos $n-m$.
- Equações redundantes não aumentam o posto; quem conta para o grau de liberdade é o posto, não o número de equações.

## Fontes

- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson; HAZZAN, Samuel. Fundamentos de Matemática Elementar: Sequências, Matrizes, Determinantes e Sistemas. São Paulo: Atual.
- BOLDRINI, José Luiz et al. Álgebra Linear. São Paulo: Harbra.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
