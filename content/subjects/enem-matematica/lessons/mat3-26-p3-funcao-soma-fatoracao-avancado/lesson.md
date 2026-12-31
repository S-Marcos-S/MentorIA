# 26.3 - Função Soma e Fatoração (Avançado)

## 1. Intuição e Cenário Real

Dois diapasões com frequências quase iguais, tocados juntos, produzem um som que pulsa: ora forte, ora fraco, num ritmo lento chamado batimento. A matemática por trás é uma fatoração: a soma de dois senos de frequências próximas se escreve como produto de um seno rápido por um cosseno lento, o envelope que modula a intensidade. Transformar soma em produto é, portanto, enxergar a estrutura escondida de uma oscilação.

Essa transformação tem nome clássico, prostaferese, e foi a calculadora dos astrônomos antes dos logaritmos: multiplicar era mais fácil que somar tabelas de senos. Hoje seu papel é outro: fatorar expressões trigonométricas para resolver equações, simplificar frações e comparar valores exatos sem calculadora.

![Gráfico de duas ondas próximas gerando batimento](images/funcao-soma-fatoracao-avancado.svg)

Nesta parte apresentamos as quatro fórmulas de soma em produto, a versão para tangentes, e as aplicações que mais importam: fatorar para anular fatores, simplificar somas de termos simétricos e interpretar extremos e batimentos. É o fechamento do tema e a ponte direta para as equações trigonométricas da próxima aula.

## 2. Fundamentos Básicos

As quatro fórmulas são: $\operatorname{sen} p + \operatorname{sen} q = 2 \operatorname{sen} \frac{p+q}{2} \cos \frac{p-q}{2}$; $\operatorname{sen} p - \operatorname{sen} q = 2 \cos \frac{p+q}{2} \operatorname{sen} \frac{p-q}{2}$; $\cos p + \cos q = 2 \cos \frac{p+q}{2} \cos \frac{p-q}{2}$; e $\cos p - \cos q = -2 \operatorname{sen} \frac{p+q}{2} \operatorname{sen} \frac{p-q}{2}$. Em todas, aparecem a meia soma e a meia diferença dos arcos, e o fator $2$ na frente.

A demonstração é curta: escreva $p = a + b$ e $q = a - b$, de modo que $a = \frac{p+q}{2}$ e $b = \frac{p-q}{2}$. Somando $\operatorname{sen}(a+b)$ e $\operatorname{sen}(a-b)$ pelas fórmulas da soma, os termos em $\operatorname{sen} b \cos a$ se cancelam e sobra $2 \operatorname{sen} a \cos b$, que é a primeira fórmula. As outras três saem de combinações análogas, e o sinal negativo da diferença de cossenos é o detalhe que não pode ser esquecido.

Para tangentes, a fatoração usa seno e cosseno: $\operatorname{tg} p + \operatorname{tg} q = \frac{\operatorname{sen}(p+q)}{\cos p \cos q}$ e $\operatorname{tg} p - \operatorname{tg} q = \frac{\operatorname{sen}(p-q)}{\cos p \cos q}$, sempre que os cossenos sejam diferentes de zero. Basta escrever cada tangente como fração e somar: o numerador vira exatamente o seno da soma ou da diferença. É um atalho elegante para somas de tangentes de ângulos complementares ou suplementares.

Um uso imediato é o cálculo exato: $\operatorname{sen} 75^\circ + \operatorname{sen} 15^\circ = 2 \operatorname{sen} 45^\circ \cos 30^\circ = 2 \cdot \frac{\sqrt{2}}{2} \cdot \frac{\sqrt{3}}{2} = \frac{\sqrt{6}}{2}$. Repare que os valores individuais têm raízes complicadas, mas a soma simplifica lindamente porque a meia soma e a meia diferença caem em ângulos notáveis. Sempre que dois arcos forem simétricos em torno de um notável, a fatoração é o caminho curto.

## 3. Aprofundamento Técnico e Mecanismos

A aplicação mais poderosa é resolver equações fatorando: $\operatorname{sen} 5x + \operatorname{sen} x = 0$ vira $2 \operatorname{sen} 3x \cos 2x = 0$, e um produto é zero quando um dos fatores é zero, gerando duas famílias simples de soluções. Sem fatorar, a equação pareceria intratável; fatorada, ela se parte em $\operatorname{sen} 3x = 0$ ou $\cos 2x = 0$. Esse é o padrão de muitas questões avançadas e de olimpíadas.

O batimento é a leitura física da primeira fórmula: $\operatorname{sen}(2\pi f_1 t) + \operatorname{sen}(2\pi f_2 t) = 2 \operatorname{sen}\left(2\pi \frac{f_1+f_2}{2} t\right) \cos\left(2\pi \frac{f_1-f_2}{2} t\right)$. O primeiro fator oscila na frequência média, a nota que ouvimos; o segundo, na metade da diferença, modula a amplitude e produz as pulsações. Afinadores usam o fenômeno: quando o batimento some, as frequências coincidem.

Somas longas também cedem à fatoração por pares simétricos: $\cos 20^\circ + \cos 100^\circ + \cos 140^\circ$ se agrupa como $(\cos 20^\circ + \cos 140^\circ) + \cos 100^\circ = 2 \cos 80^\circ \cos 60^\circ + \cos 100^\circ = \cos 80^\circ + \cos 100^\circ = 2 \cos 90^\circ \cos 10^\circ = 0$. O truque é emparelhar termos cuja meia soma seja notável ou complementar de outro termo, fazendo a soma colapsar em etapas.

Há ainda a leitura geométrica: a média dos vetores unitários de arcos $p$ e $q$ aponta na direção da meia soma, com comprimento $\cos \frac{p-q}{2}$. É por isso que a soma de dois senos carrega a meia soma no fator principal: somar oscilações é somar vetores girantes, e a direção resultante é a bissetriz dos dois arcos. Essa imagem ajuda a prever sinais e a conferir fórmulas sem decorar.

A fatoração também organiza somas de três ou mais termos quando os arcos estão em progressão aritmética: $\operatorname{sen} x + \operatorname{sen} 2x + \operatorname{sen} 3x$ se agrupa como $(\operatorname{sen} x + \operatorname{sen} 3x) + \operatorname{sen} 2x = 2 \operatorname{sen} 2x \cos x + \operatorname{sen} 2x = \operatorname{sen} 2x (2 \cos x + 1)$. O termo do meio vira fator comum depois do emparelhamento simétrico, padrão que se repete em somas longas de senos em progressão e que aparece em problemas de interferência com várias fontes.

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM e em vestibulares, a fatoração aparece em contextos de ondas sonoras, interferência e somas de funções, e em simplificações algébricas com ângulos simétricos. A questão pode dar o gráfico de uma soma de senos e pedir a frequência do batimento, ou apresentar uma expressão como $\frac{\operatorname{sen} 3x + \operatorname{sen} x}{\cos 3x + \cos x}$ esperando o cancelamento após fatorar numerador e denominador.

As pegadinhas: esquecer o fator $2$; trocar meia soma com meia diferença; perder o sinal negativo em $\cos p - \cos q$; e aplicar a fórmula a somas de funções diferentes, como $\operatorname{sen} p + \cos q$, sem antes converter cosseno em seno do complementar. Também é erro comum fatorar e depois cancelar um fator que pode ser zero, perdendo soluções da equação.

Um teste de sanidade rápido: faça $p = q$. A soma de senos deve virar $2 \operatorname{sen} p$, e a fórmula dá $2 \operatorname{sen} p \cos 0 = 2 \operatorname{sen} p$, correto. Faça $q = -p$: a soma deve zerar, e a fórmula dá $2 \operatorname{sen} 0 \cos p = 0$. Conferir casos extremos em segundos protege contra troca de fórmula na hora da prova.

Em questões de valor máximo com soma de senos de frequências diferentes, a fatoração revela o envelope e, com ele, onde o máximo pode ocorrer: o produto só atinge o pico quando os dois fatores estão simultaneamente perto dos seus extremos, o que nem sempre acontece no mesmo arco. Por isso, afirmar que o máximo de $\operatorname{sen} 3x + \operatorname{sen} x$ é $2$ exige verificar se existe arco com os dois senos iguais a $1$ ao mesmo tempo; em geral, o máximo real é menor e a fatoração é quem mostra isso.

## 5. Exemplo Resolvido Passo a Passo

Resolva, em $[0, 2\pi)$, a equação $\operatorname{sen} 3x + \operatorname{sen} x = 0$ e calcule $\cos 75^\circ - \cos 15^\circ$.

Passo um: fatorando, $\operatorname{sen} 3x + \operatorname{sen} x = 2 \operatorname{sen} 2x \cos x = 0$. Logo $\operatorname{sen} 2x = 0$, que em $[0, 2\pi)$ dá $x \in \left\{0, \frac{\pi}{2}, \pi, \frac{3\pi}{2}\right\}$, ou $\cos x = 0$, que dá $x \in \left\{\frac{\pi}{2}, \frac{3\pi}{2}\right\}$. Unindo sem repetir, as soluções são $0$, $\frac{\pi}{2}$, $\pi$ e $\frac{3\pi}{2}$: quatro soluções, e nenhuma foi perdida porque fatoramos em vez de cancelar.

Passo dois: pela diferença de cossenos, $\cos 75^\circ - \cos 15^\circ = -2 \operatorname{sen} 45^\circ \operatorname{sen} 30^\circ = -2 \cdot \frac{\sqrt{2}}{2} \cdot \frac{1}{2} = -\frac{\sqrt{2}}{2}$. O sinal negativo é coerente: $\cos 75^\circ$ é menor que $\cos 15^\circ$, pois o cosseno decresce no primeiro quadrante. Esquecer o sinal da fórmula daria o valor oposto, erro clássico.

## Pontos-chave

- $\operatorname{sen} p + \operatorname{sen} q = 2 \operatorname{sen} \frac{p+q}{2} \cos \frac{p-q}{2}$: meia soma no seno, meia diferença no cosseno.
- $\cos p - \cos q = -2 \operatorname{sen} \frac{p+q}{2} \operatorname{sen} \frac{p-q}{2}$: o sinal negativo é obrigatório.
- $\operatorname{tg} p + \operatorname{tg} q = \frac{\operatorname{sen}(p+q)}{\cos p \cos q}$, com cossenos diferentes de zero.
- Fatorar transforma equação de soma em produto nulo: cada fator gera sua família de soluções, sem perdas.
- Batimento é soma de senos fatorada: frequência média na nota, metade da diferença no envelope.

## Fontes

- IEZZI, Gelson. Fundamentos de Matemática Elementar, volume 3: Trigonometria. São Paulo: Atual.
- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
