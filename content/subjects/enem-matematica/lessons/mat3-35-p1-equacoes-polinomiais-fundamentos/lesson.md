# 35.1 - Equações Polinomiais (Fundamentos)

## 1. Intuição e Cenário Real

Em que instante um projétil atinge o solo? Para que produção o lucro zera? Perguntas assim viram equações polinomiais: um polinômio igualado a zero, $P(x)=0$, cujas soluções são as raízes de $P$. Resolver a equação é encontrar todos os valores que anulam o polinômio, com significado no contexto que a gerou.

![Gráfico polinomial com raízes marcadas no eixo horizontal](images/equacoes-polinomiais-fundamentos.svg)

O teorema fundamental da álgebra garante o tamanho do problema: todo polinômio de grau $n\ge1$ tem pelo menos uma raiz complexa e, contadas as multiplicidades, exatamente $n$ raízes complexas. Nem todas precisam ser reais: $x^2+1=0$ tem raízes $i$ e $-i$, invisíveis no gráfico real, mas presentes na fatoração complexa.

Nesta parte, organizamos a teoria: decomposição em fatores lineares, multiplicidade, e os métodos elementares de resolução, fatoração, equações biquadradas e redução de grau a partir de uma raiz conhecida.


## 2. Fundamentos Básicos

Uma equação polinomial de grau $n$ é $a_nx^n+\cdots+a_1x+a_0=0$, com $a_n\ne0$. Suas raízes são os zeros do polinômio, e o conjunto solução reúne as raízes no universo considerado, geralmente os reais nas questões de contexto e os complexos na teoria completa. Declarar o universo importa: $x^2+4=0$ não tem solução real, mas tem duas soluções complexas.

O teorema da decomposição afirma que $P(x)=a_n(x-r_1)(x-r_2)\cdots(x-r_n)$, onde $r_1,\dots,r_n$ são as raízes complexas contadas com multiplicidade. Assim, conhecer as raízes reconstrói o polinômio a menos do coeficiente dominante, e fatorar completamente equivale a resolver a equação. Uma raiz de multiplicidade $m$ aparece $m$ vezes na lista e conta $m$ vezes no total de $n$ raízes.

O método mais direto é fatorar e usar que um produto é zero somente quando algum fator é zero. De $(x-1)(x+2)(x-3)=0$ leem-se as raízes $1$, $-2$ e $3$ sem nenhuma conta adicional. Fator comum, agrupamento e diferença de quadrados, vistos nas operações, são as ferramentas que colocam a equação nessa forma.

Equações biquadradas têm a forma $ax^4+bx^2+c=0$ e se resolvem com a substituição $y=x^2$, que as transforma numa quadrática em $y$. Cada valor positivo de $y$ gera duas raízes reais opostas, $x=\pm\sqrt{y}$; valor negativo de $y$ gera raízes complexas; $y=0$ gera a raiz $0$ com multiplicidade dois. Esquecer o sinal $\pm$ ao voltar da substituição é o erro clássico.

Um aprofundamento importante é a relação entre multiplicidade e sinal já na resolução de inequações: fatorar completamente, marcar as raízes reais e alternar o sinal apenas nas de multiplicidade ímpar resolve $P(x)>0$ e $P(x)<0$ sem testar ponto a ponto. O sinal à direita da maior raiz é o sinal do coeficiente dominante, ponto de partida seguro do quadro.


[[interactive:int-1]]

## 3. Aprofundamento Técnico e Mecanismos

Quando uma raiz é conhecida ou adivinhada, o dispositivo de Briot-Ruffini reduz o grau: divide-se por $x-r$ e resolvem-se as raízes do quociente. Para uma cúbica com uma raiz inteira evidente, o problema cai numa quadrática. Esse é o método padrão das questões de grau três e quatro, e a busca da primeira raiz usa os divisores do termo independente, como veremos no teorema da raiz racional.

Equações recíprocas e outras simetrias também se reduzem por substituição. Em $x^4-5x^3+6x^2-5x+1=0$, os coeficientes são simétricos; dividindo por $x^2$ e agrupando, aparece $t=x+\frac{1}{x}$ e a equação vira quadrática em $t$. Reconhecer a simetria dos coeficientes é o sinal para tentar esse caminho.

A multiplicidade organiza o estudo de sinal da função polinomial: o sinal só pode trocar nas raízes reais de multiplicidade ímpar. Entre raízes consecutivas, o sinal é constante, o que resolve inequações polinomiais pelo quadro de sinais dos fatores. Raiz de multiplicidade par não troca o sinal, detalhe que decide intervalos inteiros da resposta.

Também vale a contagem qualitativa: grau ímpar garante pelo menos uma raiz real; grau par pode não ter nenhuma. E raízes complexas de polinômio com coeficientes reais vêm em pares conjugados, fato que a próxima parte explorará e que limita as possibilidades de raízes reais conforme o grau.

Também vale distinguir solução da equação de raiz do polinômio apenas pelo universo: nos reais, $x^2+1=0$ tem conjunto solução vazio; nos complexos, tem duas soluções. Questões que não declaram o universo geralmente trabalham nos reais, sobretudo em contextos de medida, tempo e quantidade, em que raiz complexa não tem interpretação.

Equações que se reduzem a polinomiais pedem cuidado com transformações que criam ou destroem soluções: elevar ao quadrado pode criar raízes estranhas, e dividir por expressão que se anula pode apagar raízes verdadeiras. Ao final, substituir as candidatas na equação original é a conferência que separa solução de artefato algébrico.

Um tipo frequente de problema é a equação que já vem quase fatorada, com um fator comum escondido entre os termos: $x^3-4x^2+4x=0$ fatora como $x(x-2)^2=0$, com raízes $0$ e $2$ dupla. Reconhecer o fator comum e o trinômio quadrado perfeito resolve em duas linhas o que, por tentativa de raízes, levaria muito mais tempo.


[[interactive:int-2]]

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM, equações polinomiais aparecem em modelos de lucro, volume, trajetória e crescimento, geralmente fatoráveis ou biquadradas, com raízes de significado no contexto. A questão pode pedir a raiz positiva, o número de soluções reais ou o valor de um parâmetro para que uma raiz dada exista. Descartar raízes fora do contexto, como tempo negativo, faz parte da resolução.

As pegadinhas: esquecer o $\pm$ na biquadrada; contar raiz dupla como uma só ao perguntar o número de raízes complexas; afirmar que grau quatro garante quatro raízes reais; e dividir os dois lados por um fator que pode ser zero, perdendo uma raiz no caminho. Dividir por $x$, por exemplo, elimina a raiz $x=0$ se ela existir.

Outra armadilha é a raiz estranha ao contexto: a equação pode ter três raízes reais, mas só uma serve como comprimento ou quantidade. A prova coloca as outras como distratores para quem resolve a álgebra e esquece de voltar ao enunciado.

Por fim, a contagem de raízes reais distintas a partir do gráfico ou da fatoração é uma pergunta frequente: multiplicidades contam para o grau, mas não aumentam o número de pontos de cruzamento ou toque com o eixo. Ler a pergunta com atenção, raízes complexas, reais ou distintas, evita entregar o número errado com a conta certa.

Também aparecem equações em que uma substituição reduz o grau sem ser biquadrada: $(x^2-3x)^2-2(x^2-3x)-8=0$ vira quadrática em $y=x^2-3x$, e cada valor de $y$ gera uma quadrática em $x$. Identificar o bloco que se repete é a habilidade cobrada, mais do que qualquer fórmula nova.


## 5. Exemplo Resolvido Passo a Passo

Resolva $x^4-5x^2+4=0$ nos reais e interprete as raízes. Passo um: é biquadrada; com $y=x^2$, obtemos $y^2-5y+4=0$, cujas raízes são $y=1$ e $y=4$, por soma $5$ e produto $4$. Passo dois: voltando, $x^2=1$ dá $x=\pm1$ e $x^2=4$ dá $x=\pm2$. O conjunto solução real é $\{-2,-1,1,2\}$, quatro raízes distintas, como o grau permite.

Conferindo a fatoração: $x^4-5x^2+4=(x^2-1)(x^2-4)=(x-1)(x+1)(x-2)(x+2)$. O gráfico cruza o eixo $x$ nos quatro pontos, pois todas as multiplicidades são ímpares, e o sinal alterna a cada raiz. Se o contexto fosse um comprimento, apenas as raízes positivas serviriam, e a resposta mudaria sem mudar a álgebra.

Como síntese, resolver uma equação polinomial é fatorar com inteligência: reconhecer fator comum, bloco repetido, biquadrada ou raiz evidente reduz o problema a fatores lineares e quadráticos conhecidos. A teoria garante quantas raízes existem e de que tipo podem ser; os métodos elementares encontram as que são racionais ou redutíveis, que são exatamente as cobradas nas questões de prova.

Antes de aplicar qualquer método, vale olhar a equação por alguns segundos procurando estrutura: fator comum, simetria, potências pares ou bloco repetido costumam estar visíveis para quem procura.

Essa pausa de leitura, de poucos segundos, frequentemente economiza minutos de conta e evita o caminho mais longo, que é resolver por força bruta uma equação desenhada para ser fatorada.

Essa leitura estrutural inicial é, em si, metade da resolução de qualquer equação polinomial bem posta em prova.


[[interactive:int-3]]

## Pontos-chave

- Equação polinomial é $P(x)=0$; suas soluções são as raízes de $P$ no universo considerado.
- Teorema fundamental: grau $n$ tem exatamente $n$ raízes complexas, contadas com multiplicidade.
- Decomposição: $P(x)=a_n(x-r_1)\cdots(x-r_n)$, ligando raízes, fatoração e coeficientes.
- Biquadrada $ax^4+bx^2+c=0$ se resolve com $y=x^2$, sem esquecer o $\pm$ na volta.
- Raiz conhecida reduz o grau por Briot-Ruffini; produto zero exige algum fator zero.

## Fontes

- IEZZI, Gelson et al. Fundamentos de Matemática Elementar. São Paulo: Atual.
- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
