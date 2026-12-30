# 29.3 - Inequações Produto e Quociente: Avançado e Pegadinhas do ENEM

## 1. Intuição e Cenário Real

Imagine uma regra de segurança que só libera um processo quando uma expressão fica menor ou igual a zero, e essa expressão mistura uma quadrática, um fator linear e uma divisão. Não basta achar as raízes: é preciso saber, em cada trecho da reta real, qual é o sinal de cada fator, onde a expressão zera e onde ela simplesmente não existe. Essa leitura completa é o coração das inequações produto e quociente em nível avançado.

Nas partes anteriores, o quadro de sinais resolvia produtos e quocientes com fatores simples. Agora entram três complicações que o ENEM adora esconder. A primeira é a **quadrática dentro do produto ou do quociente**, que pode ter duas raízes, uma raiz dupla ou nenhuma raiz real. A segunda é a **multiplicidade**: um fator elevado a expoente par não troca de sinal ao atravessar sua raiz, enquanto expoente ímpar troca. A terceira é o **domínio**: raiz do denominador nunca entra na solução, mesmo quando a desigualdade é não estrita e mesmo quando o mesmo fator aparece no numerador e parece cancelável.

A estratégia continua sendo uma só: fatorar tudo, marcar as raízes na reta, estudar o sinal em cada intervalo e decidir as extremidades uma a uma. Quem domina esse roteiro transforma uma expressão assustadora numa tabela de sinais. Quem tenta atalhos, como multiplicar os dois lados pelo denominador sem conhecer seu sinal, ou cancelar fatores comuns apagando restrições, cai exatamente nas alternativas erradas que a questão preparou.

## 2. Fundamentos Básicos

Uma inequação produto tem a forma $f(x) \cdot g(x) > 0$, ou com os sinais $\geq$, $<$ e $\leq$, e uma inequação quociente tem a forma $\dfrac{f(x)}{g(x)} > 0$, com as mesmas variações. O sinal do produto e o sinal do quociente obedecem à mesma regra: sinais iguais geram resultado positivo, sinais diferentes geram resultado negativo. A diferença está no zero e no domínio: no produto, a expressão zera quando qualquer fator zera; no quociente, ela zera apenas quando o numerador zera, e deixa de existir quando o denominador zera.

O primeiro passo é sempre deixar um lado da desigualdade igual a zero. Se a inequação compara uma fração com um número diferente de zero, passe tudo para um lado só e reduza a uma única fração antes de montar o quadro. Comparar frações multiplicando cruzado sem conhecer o sinal do denominador é o erro mais caro deste tema, porque multiplicar uma desigualdade por número negativo inverte o sentido, e o denominador muda de sinal conforme o valor de $x$.

Depois, fatore cada polinômio. Uma quadrática $ax^2 + bx + c$ com raízes reais $r_1$ e $r_2$ se escreve como $a(x - r_1)(x - r_2)$, e o sinal dela é o sinal de $a$ fora do intervalo entre as raízes e o sinal contrário dentro dele. Se o discriminante é negativo, a quadrática nunca zera e mantém sempre o sinal de $a$: ela vira apenas uma constante de sinal no quadro, sem marcar raiz alguma. Se o discriminante é zero, há raiz dupla, $a(x - r)^2$, e o sinal não troca ao atravessar $r$.

Com todos os fatores decompostos em fatores lineares, o quadro de sinais fica mecânico. Marque as raízes em ordem crescente, determine o sinal de cada fator em cada intervalo e combine os sinais linha a linha.

Por fim, decida as extremidades. Raiz do numerador entra somente se a desigualdade admite igualdade. Raiz do denominador nunca entra, porque a expressão não está definida ali. Essa decisão é feita raiz por raiz, nunca em bloco.

## 3. Aprofundamento Técnico e Mecanismos

O primeiro mecanismo é a **multiplicidade**. Se um fator aparece com expoente par, como $(x-2)^2$ ou $(x+1)^4$, ele é sempre maior ou igual a zero: contribui com sinal positivo em todos os intervalos e zera apenas na sua raiz. Atravessar essa raiz não troca o sinal da expressão. Se o expoente é ímpar, como $(x-2)^3$, o sinal do fator acompanha o sinal da base, e a troca acontece normalmente. Raiz repetida em vários fatores: some as multiplicidades e olhe a paridade da soma.

O segundo mecanismo é o **ponto isolado na solução**. Um fator quadrado no numerador pode fazer a expressão zerar num ponto cercado por intervalos que não satisfazem a desigualdade. Por exemplo, em $\dfrac{(x-3)^2}{x+2} \leq 0$, o quociente é negativo apenas quando $x < -2$, mas em $x = 3$ ele vale zero, que satisfaz o menor ou igual. A solução é $(-\infty, -2) \cup \{3\}$, com um ponto solto longe do intervalo principal. Quem monta o quadro e esquece de testar as raízes do numerador perde esse ponto, e a alternativa sem ele está esperando.

O terceiro mecanismo é a **quadrática sem raízes reais**. Se $\Delta < 0$, a quadrática tem sempre o sinal do coeficiente dominante. Em $(x^2 + 2x + 5)(x - 4) < 0$, a quadrática é sempre positiva, pois $\Delta = 4 - 20 < 0$ e o coeficiente de $x^2$ é positivo; a inequação se reduz a $x - 4 < 0$. Já $(-x^2 - 4)(x - 2) \geq 0$ tem quadrática sempre negativa, o que inverte a exigência sobre o outro fator e entrega $x \leq 2$.

O quarto mecanismo é o **cancelamento com restrição preservada**. Em $\dfrac{x^2 - x - 6}{x^2 - 4} \geq 0$, fatorando, obtemos $\dfrac{(x-3)(x+2)}{(x-2)(x+2)}$. Cancelar $(x+2)$ simplifica o estudo do sinal, mas $x = -2$ continua proibido, porque zerava o denominador original. A solução do sinal simplificado precisa excluir esse ponto, gerando um furo no meio de um intervalo que parecia contínuo. Cancelar sem anotar a restrição é uma das pegadinhas mais eficientes do ENEM e dos vestibulares.

![Quadro de sinais de inequação quociente com quadrática fatorada](images/inequacoes-produto-quociente.webp)

O quinto mecanismo é a **comparação com número diferente de zero**. Em $\dfrac{1}{x-2} \geq 1$, o caminho seguro é subtrair um dos dois lados e reduzir a uma fração: $\dfrac{1 - (x-2)}{x-2} \geq 0$, ou seja, $\dfrac{3-x}{x-2} \geq 0$, cuja solução é $2 < x \leq 3$. Multiplicar os dois lados por $x-2$ como se ele fosse positivo entregaria apenas $x \leq 3$, incluindo valores proibidos e errados.

As relações centrais desta aula são:

$$\text{sinal do produto} = \text{sinal do quociente: iguais} \Rightarrow +, \quad \text{diferentes} \Rightarrow -$$

$$ax^2 + bx + c = a(x - r_1)(x - r_2), \qquad \Delta < 0 \Rightarrow \text{sinal constante igual ao de } a$$

$$\text{troca de sinal ao atravessar a raiz} \iff \text{multiplicidade total ímpar}$$

$$\text{raiz do denominador: nunca entra} \qquad \text{raiz do numerador: entra só com igualdade}$$

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM cobra este tema disfarçado de domínio de função, de condição para uma expressão fazer sentido, de intervalo de valores viáveis num modelo ou de contagem de inteiros que satisfazem uma condição. A tradução é sempre a mesma: monte a inequação, deixe um lado zerado, fatore, monte o quadro e decida as extremidades.

Uma pegadinha frequente inclui a raiz do denominador quando a desigualdade é não estrita. Isso está errado: $\geq$ e $\leq$ autorizam o zero do numerador, mas nenhum sinal de desigualdade autoriza dividir por zero. Toda raiz do denominador aparece com intervalo aberto, sem exceção.

Outra pegadinha trata fator com expoente par como se trocasse de sinal. Quem alterna o sinal em todas as raízes, sem olhar a multiplicidade, inverte intervalos inteiros da solução. A correção é somar as multiplicidades de cada raiz e trocar o sinal apenas nas de total ímpar, lembrando de testar se a raiz de multiplicidade par entra como ponto isolado quando há igualdade permitida.

Outra pegadinha cancela fator comum entre numerador e denominador e apaga a restrição junto. O cancelamento vale para o sinal nos pontos onde a expressão existe; o ponto cancelado continua fora do domínio e precisa aparecer como furo na resposta.

Outra pegadinha multiplica a inequação pelo denominador sem discutir o sinal dele, ou compara frações cruzando produtos. O caminho seguro é um lado zerado e uma fração única, sempre.



## 5. Exemplo Resolvido Passo a Passo

Resolva, nos reais, a inequação $\dfrac{(x^2 - 5x + 6)(x + 1)}{x - 4} \leq 0$.

Passo um: o lado direito já é zero e há uma fração única, então fatore a quadrática. Como $x^2 - 5x + 6 = (x-2)(x-3)$, a inequação vira $\dfrac{(x-2)(x-3)(x+1)}{x-4} \leq 0$. As raízes do numerador são $-1$, $2$ e $3$, todas simples; a raiz do denominador é $4$, proibida.

Passo dois: determine o sinal à direita de todas as raízes. Para $x$ maior que $4$, todos os fatores são positivos, logo a expressão é positiva no intervalo $(4, +\infty)$.

Passo três: caminhe para a esquerda trocando o sinal a cada raiz de multiplicidade ímpar, que aqui são todas. Entre $3$ e $4$, o sinal fica negativo. Entre $2$ e $3$, positivo. Entre $-1$ e $2$, negativo. À esquerda de $-1$, positivo. Conferindo com um valor teste, em $x = 0$ a expressão vale $\dfrac{6 \cdot 1}{-4}$, que é negativo, combinando com o quadro.

Passo quatro: selecione os intervalos com sinal negativo ou zero, pois a desigualdade é $\leq 0$. São os intervalos entre $-1$ e $2$ e entre $3$ e $4$.

Passo cinco: decida as extremidades. As raízes do numerador, $-1$, $2$ e $3$, entram porque a igualdade é permitida. A raiz do denominador, $4$, fica fora, com intervalo aberto. A solução é $[-1, 2] \cup [3, 4)$.

Síntese para revisão ativa: um lado zerado e fração única; fatore tudo, inclusive a quadrática; discriminante negativo significa sinal constante; multiplicidade par não troca o sinal, mas pode gerar ponto isolado; denominador nunca entra; cancelar não apaga restrição. Explique cada frase com um exemplo próprio antes de seguir.

## Pontos-chave

- Deixe um lado da inequação igual a zero e reduza a uma única fração antes do quadro de sinais.
- Fatore a quadrática: com raízes reais ela vira produto de fatores lineares; com discriminante negativo, tem sinal constante igual ao do coeficiente dominante.
- A troca de sinal ao atravessar uma raiz depende da paridade da multiplicidade total: ímpar troca, par não troca.
- Raiz do denominador nunca entra na solução; raiz do numerador entra apenas quando a desigualdade admite igualdade.
- Fator de expoente par no numerador pode gerar ponto isolado na solução, cercado por intervalos excluídos.
- Cancelar fator comum simplifica o sinal, mas a restrição do denominador original permanece como furo na resposta.
- Nunca multiplique a inequação pelo denominador sem conhecer o sinal dele; confira o quadro com um valor teste.

## Fontes

- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson et al. Fundamentos de Matemática Elementar. São Paulo: Atual.
- LIMA, Elon Lages et al. A Matemática do Ensino Médio. Rio de Janeiro: Sociedade Brasileira de Matemática.
- PORTAL DA OBMEP. Material Teórico: Inequações Produto e Quociente do Segundo Grau. Rio de Janeiro: IMPA.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
