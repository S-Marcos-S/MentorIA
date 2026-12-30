# 30.3 - Função Composta e Inversa: Avançado e Pegadinhas do ENEM

## 1. Intuição e Cenário Real

Uma loja aplica primeiro um desconto de dez por cento sobre o preço de um produto e depois acrescenta vinte reais de frete. Se o cliente pagou cento e cinquenta e cinco reais, qual era o preço original? Para desfazer o processo, não basta inverter cada etapa isoladamente: é preciso desfazê-las na ordem contrária. Primeiro retira-se o frete, que foi a última operação, e só depois desfaz-se o desconto. Assim, o preço antes do frete era cento e trinta e cinco reais e o preço original era cento e cinquenta reais.

Essa é a ideia central desta parte avançada: **a inversa de uma composta inverte também a ordem das funções**. É o princípio de tirar os sapatos antes das meias: a última coisa que foi colocada é a primeira a ser retirada. Quem inverte cada função mas mantém a ordem original obtém outra função, com valor diferente, e essa resposta errada costuma estar entre as alternativas.

O segundo tema avançado é a equação $f(x) = f^{-1}(x)$, em que se procura onde uma função e sua inversa assumem o mesmo valor. Geometricamente, são os pontos de encontro dos dois gráficos, que são simétricos em relação à reta $y = x$. A pergunta delicada é: esses encontros acontecem sempre sobre a reta $y = x$, ou podem acontecer fora dela? A resposta depende de a função ser crescente ou decrescente, e é aí que mora a pegadinha mais refinada do assunto.


## 2. Fundamentos Básicos

Relembre as definições. A composta de $g$ com $f$ é $(g \circ f)(x) = g(f(x))$: aplica-se primeiro a função de dentro, $f$, e depois a de fora, $g$. A inversa $f^{-1}$ de uma função bijetora $f$ desfaz o que $f$ fez: se $f(a) = b$, então $f^{-1}(b) = a$. Compor uma função com sua inversa, em qualquer ordem, devolve a identidade: $f^{-1}(f(x)) = x$ para $x$ no domínio de $f$, e $f(f^{-1}(x)) = x$ para $x$ no domínio de $f^{-1}$, que é a imagem de $f$.

O domínio e a imagem trocam de papel: o domínio de $f^{-1}$ é a imagem de $f$, e a imagem de $f^{-1}$ é o domínio de $f$. Os gráficos de $f$ e de $f^{-1}$ são simétricos em relação à reta $y = x$, porque cada ponto $(a, b)$ do gráfico de $f$ corresponde ao ponto $(b, a)$ no gráfico da inversa.

Três fatos serão usados o tempo todo. Primeiro, a inversa da inversa é a função original: $(f^{-1})^{-1} = f$. Segundo, a notação $f^{-1}(x)$ não significa o recíproco $\dfrac{1}{f(x)}$; o expoente $-1$ é apenas o símbolo da inversão. Terceiro, uma função só tem inversa se for bijetora no domínio considerado; quando não é, restringir o domínio pode torná-la invertível, como acontece com $f(x) = x^2$ restrita a $x \geq 0$, cuja inversa é $f^{-1}(x) = \sqrt{x}$.

## 3. Aprofundamento Técnico e Mecanismos

O primeiro mecanismo é a **inversa da composta**: se $f$ e $g$ são bijetoras, então $(g \circ f)^{-1} = f^{-1} \circ g^{-1}$. A ordem se inverte porque, para desfazer o caminho $x \to f(x) \to g(f(x))$, é preciso primeiro desfazer $g$, a última etapa, e depois desfazer $f$. O mesmo vale para três ou mais funções: a inversa de $h \circ g \circ f$ é $f^{-1} \circ g^{-1} \circ h^{-1}$.

Veja um exemplo. Com $f(x) = 2x - 3$ e $g(x) = \dfrac{x + 1}{2}$, a composta é $(g \circ f)(x) = \dfrac{2x - 3 + 1}{2} = x - 1$, cuja inversa é $x + 1$. Pela regra, $f^{-1}(x) = \dfrac{x + 3}{2}$ e $g^{-1}(x) = 2x - 1$, logo $(f^{-1} \circ g^{-1})(x) = \dfrac{2x - 1 + 3}{2} = x + 1$, como esperado. Já a ordem errada daria $(g^{-1} \circ f^{-1})(x) = 2 \cdot \dfrac{x + 3}{2} - 1 = x + 2$, que é outra função.

![Diagrama de uma função e sua inversa simétricas em relação à reta y igual a x](images/funcao-composta-inversa.webp)

O segundo mecanismo é a **equação $f(x) = f^{-1}(x)$**. Como os gráficos são simétricos em relação a $y = x$, todo ponto de encontro fora dessa reta vem acompanhado do seu simétrico: se $(a, b)$, com $a \neq b$, está nos dois gráficos, então $(b, a)$ também está. Se $f$ é estritamente crescente, isso é impossível fora da reta: de $f(a) = b$ e $f(b) = a$, com $a < b$, a monotonicidade daria $f(a) < f(b)$, isto é, $b < a$, contradição. Portanto, para $f$ crescente, resolver $f(x) = f^{-1}(x)$ equivale a resolver $f(x) = x$, a equação dos pontos fixos. Por exemplo, para $f(x) = x^3 + x$, crescente em toda a reta, a equação $f(x) = f^{-1}(x)$ se reduz a $x^3 + x = x$, ou seja, $x = 0$, sem que seja preciso calcular a inversa, que nem tem fórmula simples.

Se $f$ é decrescente, o atalho não vale: podem existir encontros fora da reta $y = x$, e até infinitos. A função $f(x) = 4 - x$ é a sua própria inversa, pois trocar $x$ por $y$ e isolar devolve a mesma lei; logo $f(x) = f^{-1}(x)$ vale para todo $x$ real, embora $f(x) = x$ só aconteça em $x = 2$. O mesmo ocorre com $f(x) = \dfrac{1}{x}$ para $x > 0$. Funções iguais à própria inversa são chamadas de involutivas, e toda função afim $f(x) = -x + b$ é involutiva.

O terceiro mecanismo é o **cuidado com o domínio ao inverter**. A fórmula da inversa pode aceitar valores que a inversa de verdade não aceita. Se $f(x) = \sqrt{x - 1}$, com domínio $x \geq 1$ e imagem $y \geq 0$, a inversa é $f^{-1}(x) = x^2 + 1$, mas apenas para $x \geq 0$. Calcular $f^{-1}(-2) = 5$ pela fórmula é um erro: $-2$ não está na imagem de $f$, logo não pertence ao domínio da inversa. A fórmula sem o domínio é uma função maior do que a inversa verdadeira.

As relações centrais desta aula são:

$$(g \circ f)^{-1} = f^{-1} \circ g^{-1}, \qquad (f^{-1})^{-1} = f$$

$$f^{-1}(f(x)) = x \ \text{para } x \in D(f), \qquad f(f^{-1}(x)) = x \ \text{para } x \in \text{Im}(f)$$

$$f \text{ crescente} \Rightarrow \big(f(x) = f^{-1}(x) \iff f(x) = x\big)$$


## 4. Como o ENEM Cobra e Pegadinhas

O ENEM cobra composta e inversa quase sempre disfarçadas em processos de duas etapas: desconto seguido de frete, conversão de unidade seguida de cálculo de preço, temperatura em função do tempo seguida de outra grandeza. A pergunta típica dá o resultado final e pede o valor inicial, o que exige aplicar a inversa da composta, desfazendo as etapas em ordem contrária.

Uma pegadinha frequente afirma que a inversa de $g \circ f$ é $g^{-1} \circ f^{-1}$, mantendo a ordem. Isso está errado: a ordem se inverte, e a resposta é $f^{-1} \circ g^{-1}$.

Outra pegadinha troca a inversa pelo recíproco: $f^{-1}(x)$ não é $\dfrac{1}{f(x)}$. Se $f(x) = 2x + 1$, a inversa é $\dfrac{x - 1}{2}$, e não $\dfrac{1}{2x + 1}$. O expoente $-1$ grudado no nome da função indica inversão, não potência.

Outra pegadinha ignora o domínio da inversa: a questão pede $f^{-1}$ de um valor fora da imagem de $f$, e a alternativa tentadora traz o resultado de substituir esse valor na fórmula. Sem conferir se o valor pertence à imagem, a conta parece certa e a resposta está errada.

Outra pegadinha envolve a equação $f(x) = f^{-1}(x)$ com função decrescente ou involutiva: quem aplica o atalho dos pontos fixos, válido só para funções crescentes, perde soluções ou conclui que há uma única solução quando a igualdade vale para todo $x$.

Por fim, há a pegadinha da função que não é bijetora: pedir a inversa de $f(x) = x^2$ em toda a reta não faz sentido, porque $2$ e $-2$ têm a mesma imagem. Só com restrição de domínio, como $x \geq 0$, a inversa $\sqrt{x}$ existe. Se o enunciado não restringe, a resposta correta pode ser que a inversa não existe.

## 5. Exemplo Resolvido Passo a Passo

Considere $f(x) = 3x - 2$ e $g(x) = x + 4$, funções reais. Determine a inversa da composta $g \circ f$ e, depois, resolva a equação $f(x) = f^{-1}(x)$.

Passo um: monte a composta respeitando a ordem. A função de dentro é $f$, logo $(g \circ f)(x) = g(3x - 2) = 3x - 2 + 4 = 3x + 2$.

Passo dois: inverta a composta de duas maneiras para conferir. Diretamente, trocando $x$ por $y$ em $y = 3x + 2$ e isolando, obtemos $(g \circ f)^{-1}(x) = \dfrac{x - 2}{3}$. Pela regra da ordem invertida, $f^{-1}(x) = \dfrac{x + 2}{3}$ e $g^{-1}(x) = x - 4$, de modo que $(f^{-1} \circ g^{-1})(x) = \dfrac{x - 4 + 2}{3} = \dfrac{x - 2}{3}$. Os dois caminhos coincidem. A ordem errada, $(g^{-1} \circ f^{-1})(x) = \dfrac{x + 2}{3} - 4 = \dfrac{x - 10}{3}$, entregaria outra função.

Passo três: resolva $f(x) = f^{-1}(x)$. Como $f(x) = 3x - 2$ é crescente, a igualdade com a inversa equivale a $f(x) = x$, isto é, $3x - 2 = x$, donde $x = 1$. Conferindo: $f(1) = 1$ e $f^{-1}(1) = \dfrac{1 + 2}{3} = 1$, e o ponto de encontro é $(1, 1)$, sobre a reta $y = x$, como a teoria prevê.

Passo quatro: contraste com uma função decrescente. Se fosse $f(x) = 4 - x$, a inversa seria ela mesma e a equação $f(x) = f^{-1}(x)$ teria infinitas soluções, todos os reais, embora o ponto fixo seja apenas $x = 2$. A diferença entre os dois casos é só o sinal do coeficiente, e é exatamente isso que a pegadinha explora.

Síntese para revisão ativa: a inversa da composta inverte a ordem; compor com a inversa devolve a identidade, respeitados os domínios; $f^{-1}$ não é recíproco; para função crescente, $f(x) = f^{-1}(x)$ equivale a $f(x) = x$; para decrescente ou involutiva, pode haver soluções fora da reta $y = x$; a fórmula da inversa só vale no domínio certo, que é a imagem da função original. Explique cada frase com um exemplo próprio.

## Pontos-chave

- A inversa da composta inverte a ordem: $(g \circ f)^{-1} = f^{-1} \circ g^{-1}$, desfazendo primeiro a última etapa.
- Compor uma função com sua inversa devolve a identidade, cada composta no seu domínio.
- O domínio da inversa é a imagem da função original; a fórmula fora desse domínio não representa a inversa.
- A notação $f^{-1}(x)$ indica a função inversa, e não o recíproco $\dfrac{1}{f(x)}$.
- Se $f$ é crescente, $f(x) = f^{-1}(x)$ equivale a $f(x) = x$; os encontros dos gráficos ficam sobre a reta $y = x$.
- Se $f$ é decrescente ou involutiva, como $f(x) = -x + b$, a equação pode ter soluções fora da reta, ou valer para todo $x$.

## Fontes

- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson et al. Fundamentos de Matemática Elementar. São Paulo: Atual.
- LIMA, Elon Lages et al. A Matemática do Ensino Médio. Rio de Janeiro: Sociedade Brasileira de Matemática.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
