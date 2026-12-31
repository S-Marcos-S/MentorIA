# 24.2 - Função Tangente e Cotangente (Aprofundamento)

## 1. Intuição e Cenário Real

Transformar a tangente é transformar seus ramos: comprimir ou esticar na horizontal muda a distância entre assíntotas, deslocar move o ramo inteiro, e multiplicar por uma constante inclina a curva sem criar teto nem piso. A forma geral $f(x) = a \cdot \operatorname{tg}(mx + n) + b$ concentra as perguntas: qual é o período, onde estão as assíntotas, onde o ramo cruza a linha média e qual é o domínio.

O mesmo vale para a cotangente, com o ramo decrescente. Nesta parte aprendemos a ler período, assíntotas e centros de qualquer tangente ou cotangente transformada, a resolver equações do tipo $\operatorname{tg} x = k$ e $\operatorname{cotg} x = k$, que têm uma única solução por período, e a usar as identidades que ligam tangente e cotangente à secante e à cossecante.

O método é sempre o mesmo e dispensa decoreba: escreva a condição sobre o argumento. Assíntota é onde o argumento cai num ponto proibido da função básica; centro do ramo é onde o argumento zera; período é o avanço em $x$ que faz o argumento avançar $\pi$. Quem domina esse gesto resolve qualquer transformação, por mais enfeitada que a fórmula pareça.

![Ramos da tangente e da cotangente transformados, com assíntotas deslocadas](images/funcao-tangente-cotangente-aprofundamento.svg)

## 2. Fundamentos Básicos

Para $f(x) = a \cdot \operatorname{tg}(mx + n) + b$, com $a$ e $m$ não nulos, o **período** é $T = \dfrac{\pi}{|m|}$, pois o argumento precisa avançar $\pi$ para a tangente se repetir. A imagem continua sendo $\mathbb{R}$, qualquer que seja $a$ ou $b$: multiplicar por constante e somar constante não criam teto para uma função que já dispara para os dois infinitos. Não há amplitude, máximo nem mínimo, mesmo com a fórmula transformada.

As **assíntotas** ocorrem onde o argumento é um ponto proibido da tangente básica: $mx + n = \dfrac{\pi}{2} + k\pi$, ou seja, $x = \dfrac{\pi/2 + k\pi - n}{m}$. Os **centros dos ramos**, pontos em que o gráfico cruza a linha $y = b$ com a inclinação típica, ocorrem onde o argumento é múltiplo de $\pi$: $mx + n = k\pi$. Entre duas assíntotas vizinhas há exatamente um centro, a meio caminho entre elas, e a distância entre assíntotas vizinhas é o próprio período.

Para a cotangente transformada, $g(x) = a \cdot \operatorname{cotg}(mx + n) + b$, o período também é $\dfrac{\pi}{|m|}$ e a imagem também é $\mathbb{R}$, mas os papéis se trocam: as assíntotas ocorrem onde o argumento é múltiplo de $\pi$, $mx + n = k\pi$, e os centros, onde o gráfico cruza $y = b$, ocorrem onde o argumento é $\dfrac{\pi}{2} + k\pi$. Além disso, se $a$ e $m$ têm o mesmo sinal, os ramos da cotangente transformada são decrescentes; se têm sinais opostos, tornam-se crescentes, e o mesmo raciocínio de sinais vale para a tangente.

Um exemplo de leitura completa: $f(x) = 2 \cdot \operatorname{tg}\left(3x - \dfrac{\pi}{4}\right) + 1$ tem período $\dfrac{\pi}{3}$, imagem $\mathbb{R}$ e centros onde $3x - \dfrac{\pi}{4} = k\pi$, isto é, $x = \dfrac{\pi}{12} + \dfrac{k\pi}{3}$, pontos em que $f$ vale $1$. As assíntotas ficam onde $3x - \dfrac{\pi}{4} = \dfrac{\pi}{2} + k\pi$, ou seja, $x = \dfrac{\pi}{4} + \dfrac{k\pi}{3}$. O domínio é $\mathbb{R}$ menos essas assíntotas, e cada ramo, crescente, sobe de $-\infty$ a $+\infty$ entre duas delas.

Repare que o deslocamento horizontal também exige fatorar: $3x - \dfrac{\pi}{4} = 3\left(x - \dfrac{\pi}{12}\right)$, logo o gráfico está deslocado de $\dfrac{\pi}{12}$ para a direita em relação a $2 \cdot \operatorname{tg}(3x) + 1$, e não de $\dfrac{\pi}{4}$. É o mesmo cuidado com a fase que vimos no seno e no cosseno, agora aplicado aos ramos da tangente.

## 3. Aprofundamento Técnico e Mecanismos

As equações $\operatorname{tg} x = k$ e $\operatorname{cotg} x = k$ têm, para qualquer real $k$, **uma única solução em cada período**, ao contrário do seno e do cosseno, que têm duas. A razão é a monotonicidade de cada ramo: a tangente cresce de $-\infty$ a $+\infty$ sem voltar atrás, cruzando cada altura uma única vez. A solução geral de $\operatorname{tg} x = \operatorname{tg} \alpha$ é simplesmente $x = \alpha + k\pi$, e a de $\operatorname{cotg} x = \operatorname{cotg} \alpha$ também é $x = \alpha + k\pi$.

Assim, $\operatorname{tg} x = \sqrt{3}$ tem soluções $x = \dfrac{\pi}{3} + k\pi$; em $[0, 2\pi)$, são $\dfrac{\pi}{3}$ e $\dfrac{4\pi}{3}$, uma em cada período contido no intervalo. E $\operatorname{cotg} x = 1$ tem soluções $x = \dfrac{\pi}{4} + k\pi$. Quando a equação vem transformada, como $\operatorname{tg}(2x) = 1$, resolve-se primeiro no argumento, $2x = \dfrac{\pi}{4} + k\pi$, e depois divide-se por dois: $x = \dfrac{\pi}{8} + \dfrac{k\pi}{2}$, com o cuidado de manter o $k$ inteiro após a divisão.

As identidades que ligam as funções nascem da relação fundamental dividida por $\cos^{2} x$ ou por $\operatorname{sen}^{2} x$. Dividindo $\operatorname{sen}^{2} x + \cos^{2} x = 1$ por $\cos^{2} x$, obtemos $1 + \operatorname{tg}^{2} x = \sec^{2} x$, válida onde o cosseno não zera. Dividindo por $\operatorname{sen}^{2} x$, obtemos $1 + \operatorname{cotg}^{2} x = \operatorname{cossec}^{2} x$, válida onde o seno não zera. São as **relações pitagóricas derivadas**, ferramentas para calcular uma função a partir de outra sem passar pelo arco.

Por exemplo, se $\operatorname{tg} x = 2$ e $x$ está no quadrante I, então $\sec^{2} x = 1 + 4 = 5$ e $\sec x = \sqrt{5}$, positivo porque no quadrante I o cosseno é positivo; daí $\cos x = \dfrac{1}{\sqrt{5}}$ e $\operatorname{sen} x = \operatorname{tg} x \cdot \cos x = \dfrac{2}{\sqrt{5}}$. Um único valor da tangente, com o quadrante, reconstrói seno, cosseno, secante, cossecante e cotangente. Sem o quadrante, os sinais de seno e cosseno ficam ambíguos em conjunto, pois a tangente não distingue quadrantes opostos.

Também é possível reconstruir a fórmula a partir do gráfico transformado: a distância entre assíntotas vizinhas entrega o período e, dele, o coeficiente $|m|$; o centro de um ramo entrega um ponto em que a função vale $b$ e fixa a fase; e um segundo ponto conhecido, por exemplo onde a função vale $b + a$, confirma o coeficiente vertical. Com assíntotas e centro marcados, o esboço inteiro fica determinado, ramo a ramo, sem precisar tabelar valores. É o mesmo raciocínio de reconstrução usado nas ondas de seno e cosseno, adaptado aos ramos com assíntotas.

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM e nos vestibulares, este nível aparece em período e domínio de tangente transformada, em equações com tangente em intervalo dado e em identidades para achar seno ou cosseno a partir da tangente. A leitura pelo argumento resolve os três tipos com o mesmo gesto, e é isso que a prova está medindo: método, não memória de casos.

As pegadinhas: usar período $2\pi$ para a tangente transformada, esquecendo que o período básico é $\pi$; esquecer de dividir o $k\pi$ ao resolver equação com argumento multiplicado, perdendo soluções; atribuir imagem limitada à tangente transformada por causa do $+b$; e aplicar $1 + \operatorname{tg}^{2} x = \sec^{2} x$ num ponto em que a tangente nem existe.

Outra armadilha é o centro do ramo: em $f(x) = a \cdot \operatorname{tg}(mx + n) + b$, o valor $b$ não é máximo nem mínimo, é o valor no centro de cada ramo, onde o argumento é múltiplo de $\pi$. Quem trata $b$ como linha média de onda limitada, no estilo do seno, conclui imagem errada e máximo inexistente.

## 5. Exemplo Resolvido Passo a Passo

Determine o período, o domínio e as soluções em $[0, \pi)$ da equação $\operatorname{tg}(2x) = \sqrt{3}$, e calcule $\sec x$ sabendo que $\operatorname{tg} x = \dfrac{3}{4}$ com $x$ no quadrante III.

Passo um: para $f(x) = \operatorname{tg}(2x)$, o período é $\dfrac{\pi}{2}$ e as assíntotas ocorrem onde $2x = \dfrac{\pi}{2} + k\pi$, isto é, $x = \dfrac{\pi}{4} + \dfrac{k\pi}{2}$; o domínio exclui esses pontos. Passo dois: $\operatorname{tg}(2x) = \sqrt{3}$ dá $2x = \dfrac{\pi}{3} + k\pi$, logo $x = \dfrac{\pi}{6} + \dfrac{k\pi}{2}$. Em $[0, \pi)$, as soluções são $x = \dfrac{\pi}{6}$ e $x = \dfrac{\pi}{6} + \dfrac{\pi}{2} = \dfrac{2\pi}{3}$, uma em cada período de comprimento $\dfrac{\pi}{2}$ contido no intervalo.

Passo três: pela identidade derivada, $\sec^{2} x = 1 + \operatorname{tg}^{2} x = 1 + \dfrac{9}{16} = \dfrac{25}{16}$, logo $|\sec x| = \dfrac{5}{4}$. No quadrante III, o cosseno é negativo, portanto a secante também é negativa: $\sec x = -\dfrac{5}{4}$. O sinal veio do quadrante, o módulo veio da identidade, e nenhum arco precisou ser calculado.

## Pontos-chave

- Para $a \cdot \operatorname{tg}(mx + n) + b$ e $a \cdot \operatorname{cotg}(mx + n) + b$: período $\dfrac{\pi}{|m|}$ e imagem $\mathbb{R}$, sem amplitude.
- Assíntotas e centros se acham impondo a condição sobre o argumento: proibido para assíntota, zero ou meio período para centro.
- $\operatorname{tg} x = k$ e $\operatorname{cotg} x = k$ têm uma única solução por período: $x = \alpha + k\pi$.
- Identidades derivadas: $1 + \operatorname{tg}^{2} x = \sec^{2} x$ e $1 + \operatorname{cotg}^{2} x = \operatorname{cossec}^{2} x$, nos domínios respectivos.
- O valor $b$ é o valor no centro do ramo, não máximo nem mínimo.

## Fontes

- DOLCE, Osvaldo; POMPEO, José Nicolau. Fundamentos de Matemática Elementar, volume 3: Trigonometria. São Paulo: Atual.
- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson. Fundamentos de Matemática Elementar, volume 3: Trigonometria. São Paulo: Atual.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
