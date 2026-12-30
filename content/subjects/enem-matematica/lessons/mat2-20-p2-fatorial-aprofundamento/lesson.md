# 20.2 - Fatorial (Aprofundamento)

## 1. Intuição e Cenário Real

Na parte anterior, o fatorial tinha argumento numérico e a simplificação era um cancelamento direto. Agora o argumento passa a ser uma expressão com incógnita: $(n+1)!$, $(n-1)!$, $(2n)!$ e equações em que o fatorial esconde a incógnita. A ferramenta continua sendo a mesma, a **relação de recorrência**, aplicada com cuidado para abrir o maior fatorial até aparecer o menor.

O princípio organizador é simples: em qualquer expressão com vários fatoriais, identifique o **menor fatorial** e abra os demais até ele. Assim, o menor fatorial vira fator comum, pode ser cancelado numa razão ou colocado em evidência numa soma, e o que sobra é um polinômio comum, sem exclamações.

Nesta parte, tratamos de simplificações algébricas, fatoração de somas e diferenças de fatoriais e equações fatoriais, sempre lembrando que a incógnita deve ser natural e que raízes estranhas ao domínio devem ser descartadas.

Um formato de questão que combina tudo é a simplificação de expressões com três fatoriais, como $(n+1)!+(n+2)!$ sobre $n!$. O caminho é abrir os dois termos do numerador até $n!$, fatorar e cancelar: o numerador vira $n![(n+1)+(n+2)(n+1)]$ e, dividindo por $n!$, resta um polinômio quadrático em $n$. Quem tenta calcular valores numéricos para vários $n$ até enxergar o padrão perde tempo; quem aplica o gesto padrão, menor fatorial em evidência, resolve em três linhas para qualquer $n$ natural.

![Diagrama escuro das simplificações com fatorial: abrir pela recorrência, fatorar o menor fatorial e resolver equações](images/fatorial.svg)

## 2. Fundamentos Básicos

Considere a razão $(n+1)!/n!$. Abrindo o numerador uma vez pela recorrência, $(n+1)!=(n+1)\cdot n!$, e cancelando $n!$, obtemos simplesmente $n+1$. Da mesma forma, $(n+2)!/n!=(n+2)(n+1)$, abrindo dois passos, e $n!/(n-2)!=n(n-1)$. O padrão é claro: a razão de fatoriais consecutivos vira um produto de poucos fatores, tantos quantos forem os passos entre os argumentos.

Em somas, o menor fatorial vai para a evidência. Por exemplo, $n!+(n+1)! = n! + (n+1)n! = n!(1+n+1)=n!(n+2)$. E $5!+4! = 4!(5+1)=24\cdot6=144$, conferindo com $120+24=144$. Fatorar antes de calcular evita números grandes e, com incógnita, transforma a expressão em produto tratável.

Cuidado com o domínio: expressões como $(n-2)!$ exigem $n-2\ge0$, ou seja, $n\ge2$, para fazer sentido no ensino médio. Registrar essa condição antes de simplificar evita aceitar, no fim, uma raiz que tornaria algum fatorial de número negativo.

Um caso que merece atenção especial é o fatorial de expressão par, como $(2n)!$ e $(2n+1)!$. Abrir esses fatoriais até um menor conhecido exige escrever os fatores em função de $n$: $(2n)!=(2n)(2n-1)(2n-2)!$, e cada abertura adicional desce um unidade no argumento, não duas. O erro comum é supor que $(2n)!$ se relaciona com $n!$ por um fator simples, quando na verdade a razão $(2n)!/n!$ é um produto de $n$ fatores, de $n+1$ até $2n$, que só simplifica em casos numéricos concretos.

## 3. Aprofundamento Técnico e Mecanismos

Equações com fatorial se resolvem reduzindo tudo a um polinômio. Por exemplo, em $(n+1)!=20\cdot(n-1)!$, abrimos o lado esquerdo até $(n-1)!$: $(n+1)n(n-1)!=20(n-1)!$. Cancelando $(n-1)!$, que é diferente de zero, resta $(n+1)n=20$, ou seja, $n^2+n-20=0$, com raízes $n=4$ e $n=-5$. Como $n$ deve ser natural e ainda satisfazer $n\ge1$ pelo $(n-1)!$, descartamos $-5$ e ficamos com $n=4$.

Outro formato comum é a equação $n!=k$ com $k$ conhecido, resolvida por reconhecimento ou por divisões sucessivas: para $n!=720$, dividimos por $2,3,4,\ldots$ ou lembramos que $6!=720$. Como o fatorial é estritamente crescente a partir de $1$, há no máximo uma solução natural, e valores que não são fatoriais, como $100$, simplesmente não têm solução.

Também aparecem equações com soma fatorada, como $n!+(n+1)!=8\cdot n!$, que, dividindo por $n!$, vira $1+(n+1)=8$ e dá $n=6$. O gesto é sempre o mesmo: fatorar o menor fatorial, cancelar e resolver o polinômio resultante, conferindo o domínio no final.

Outro formato é a equação em que o fatorial aparece dentro de uma razão igualada a um polinômio, pedindo o valor de $n$ que também satisfaz uma condição extra, como ser par ou primo. Resolve-se a equação normalmente, obtendo candidatos, e só então aplica-se a condição extra como filtro. Inverter a ordem, tentando adivinhar $n$ pela condição, costuma gerar chute e erro. A disciplina de separar resolução e filtro é a mesma que usamos com o domínio natural, agora com uma condição a mais.

## 4. Como o ENEM Cobra e Pegadinhas

As pegadinhas algébricas são bem específicas. Primeira: tratar $(n+1)!$ como $n!+1$ ou como $(n+1)\cdot n$ apenas, esquecendo que a abertura correta é $(n+1)\cdot n!$, com o fatorial inteiro preservado. Segunda: cancelar parcelas em vez de fatores, como em $(n!+5)/n!$, onde nada cancela diretamente. Terceira: aceitar raiz negativa ou fracionária para a incógnita, ignorando que fatorial, aqui, só aceita naturais.

Quarta: em $(2n)!$, abrir como $2\cdot n!$ ou como $2n\cdot(2n-1)!$ parando cedo demais quando o cancelamento pede mais passos. Quinta: confundir $(n!)!$ com $n!!$ ou com $(n!)^2$: primeiro calcula-se o fatorial interno e depois o externo, como em $(3!)!=6!=720$.

Por fim, atenção às condições escondidas: se a expressão contém $(n-3)!$, então $n\ge3$; se contém divisão por $(n-1)!$, esse fator é positivo e pode ser cancelado sem medo, pois fatorial nunca vale zero. Registrar o domínio no início é o que separa a resolução correta da quase correta.

Também é frequente a expressão com fatorial no denominador de uma soma de frações, pedindo redução ao mesmo denominador fatorial. O procedimento é o mesmo de frações comuns, usando a recorrência para igualar os denominadores: por exemplo, $1/3!+1/4!$ vira $(4+1)/4!=5/24$, multiplicando a primeira fração por $4/4$. Reconhecer que $4!=4\cdot3!$ é o que permite a redução sem calcular os valores, embora aqui eles sejam pequenos e a conferência direta também funcione.

## 5. Exemplo Resolvido Passo a Passo

Resolva a equação $(n+2)!/(n)! = 56$, com $n$ natural, e simplifique a expressão $n!-(n-1)!$ em função de $(n-1)!$.

Passo um: abra o numerador dois passos pela recorrência: $(n+2)!=(n+2)(n+1)n!$. Cancelando $n!$ com o denominador, a equação vira $(n+2)(n+1)=56$, isto é, $n^2+3n+2=56$ e $n^2+3n-54=0$.

Passo dois: resolva a equação do segundo grau. O discriminante é $9+216=225$, cuja raiz é $15$; logo $n=(-3+15)/2=6$ ou $n=(-3-15)/2=-9$. Como $n$ é natural, descartamos $-9$ e concluímos $n=6$. Conferindo: $8!/6!=8\cdot7=56$, correto.

Passo três: na simplificação, o menor fatorial é $(n-1)!$. Como $n!=n(n-1)!$, temos $n!-(n-1)!=(n-1)!(n-1)$. A expressão fatorada mostra, por exemplo, que $6!-5!=120\cdot5=600$, conferindo com $720-120=600$, sem calcular fatorial algum por extenso além do menor.

Observe ainda que o mesmo gesto resolve a equação quando o coeficiente está do outro lado ou quando há soma nos dois membros: fatora-se o menor fatorial em cada membro, cancela-se o fator comum e o problema vira polinomial. A única cautela é não cancelar um fator que possa ser zero, o que nunca acontece com fatorial, e não dividir por expressão com a incógnita sem registrar a hipótese correspondente. Com esses cuidados, a equação fatorial é apenas uma equação polinomial disfarçada, e o disfarce sai em duas linhas de abertura pela recorrência.

## 6. Estratégia e Síntese

A estratégia algébrica com fatoriais se resume a três gestos: identifique o menor fatorial da expressão, abra os maiores até ele usando a recorrência e cancele ou fatore esse menor fatorial, reduzindo tudo a um polinômio. Resolva o polinômio e, no fim, filtre as raízes pelo domínio natural e pelas condições dos argumentos.

Com esse procedimento, razões, somas e equações fatoriais viram álgebra comum. Na próxima parte, o fatorial aparece em problemas mais profundos: divisibilidade, contagem de zeros finais, desigualdades de crescimento e somas telescópicas, em que a recorrência continua sendo a ferramenta central.

Por fim, equações fatoriais podem ter o fatorial dos dois lados com argumentos diferentes e um coeficiente no meio, e a estratégia não muda: abra o maior até o menor, cancele e resolva o polinômio. Se o polinômio resultante for de grau alto, desconfie de erro de abertura, porque em questões de ensino médio o grau costuma ser um ou dois. Essa autocrítica de grau é um detector de erros rápido e confiável durante a resolução. Treinar esse gesto em expressões variadas, com somas, razões e coeficientes, é o que torna a simplificação automática e libera atenção para a interpretação do problema de contagem que gerou a expressão.

## Pontos-chave

- Abra o maior fatorial até aparecer o menor: $(n+1)!=(n+1)n!$ e $(n+2)!=(n+2)(n+1)n!$.
- Em somas, o menor fatorial vai em evidência: $n!+(n+1)!=n!(n+2)$.
- Equação fatorial vira polinômio após o cancelamento; raízes fora dos naturais são descartadas.
- Argumentos como $(n-2)!$ exigem $n\ge2$; registre o domínio antes de simplificar.
- Fatorial nunca vale zero, por isso pode ser cancelado dos dois lados de uma equação.

## Fontes

- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson; HAZZAN, Samuel. Fundamentos de Matemática Elementar: Combinatória e Probabilidade. São Paulo: Atual.
- MORGADO, Augusto César et al. Análise Combinatória e Probabilidade. Rio de Janeiro: SBM.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
