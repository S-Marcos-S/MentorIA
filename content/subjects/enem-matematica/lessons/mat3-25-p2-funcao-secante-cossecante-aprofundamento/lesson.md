# 25.2 - Função Secante e Cossecante (Aprofundamento)

## 1. Intuição e Cenário Real

Transformar a secante e a cossecante é transformar seus U: multiplicar por uma constante afasta os ramos da faixa proibida, somar uma constante desloca a faixa inteira, e mexer no argumento comprime o desenho e aproxima as assíntotas. A forma geral $f(x) = a \cdot \sec(mx + n) + b$ concentra as perguntas de período, domínio e imagem, com um detalhe novo em relação ao seno: a imagem tem um buraco, uma faixa de valores nunca atingidos.

Nesta parte aprendemos a ler período, assíntotas e imagem de qualquer secante ou cossecante transformada, a resolver equações do tipo $\sec x = k$ e $\operatorname{cossec} x = k$ invertendo para cosseno e seno, e a usar as identidades pitagóricas derivadas para calcular valores sem conhecer o arco.

O método continua sendo impor condições sobre o argumento e lembrar do espelho com a função original. Quem enxerga o esqueleto de cosseno ou seno por trás do U lê a fórmula transformada sem decorar casos, do mesmo modo que lia a onda transformada nas aulas de seno e cosseno.

![Curvas em U da secante e da cossecante transformadas, com faixa excluída deslocada](images/funcao-secante-cossecante-aprofundamento.svg)

## 2. Fundamentos Básicos

Para $f(x) = a \cdot \sec(mx + n) + b$, com $a$ e $m$ não nulos, o **período** é $T = \dfrac{2\pi}{|m|}$, herdado do cosseno. As **assíntotas** ocorrem onde o argumento é ponto proibido da secante básica: $mx + n = \dfrac{\pi}{2} + k\pi$. Os fundos e topos dos ramos, onde o gráfico toca os valores extremos locais, ocorrem onde o argumento é múltiplo de $\pi$, com $\sec$ valendo $1$ ou $-1$ conforme a paridade do múltiplo.

A **imagem** é onde mora a novidade: como $\sec$ varia em $(-\infty, -1] \cup [1, \infty)$, a função transformada varia em $(-\infty, b - |a|] \cup [b + |a|, \infty)$. A faixa aberta $(b - |a|, b + |a|)$ é proibida, centrada em $b$ e com largura $2|a|$. Por exemplo, $f(x) = 2 \cdot \sec x + 1$ tem imagem $(-\infty, -1] \cup [3, \infty)$: nenhum valor entre $-1$ e $3$ é atingido, embora a função assuma valores arbitrariamente grandes em módulo perto das assíntotas.

Para a cossecante transformada, $g(x) = a \cdot \operatorname{cossec}(mx + n) + b$, o período também é $\dfrac{2\pi}{|m|}$ e a imagem tem a mesma forma, $(-\infty, b - |a|] \cup [b + |a|, \infty)$, mas as assíntotas ocorrem onde o argumento é múltiplo de $\pi$, $mx + n = k\pi$, e os fundos e topos dos ramos, onde o argumento é $\dfrac{\pi}{2} + k\pi$. Trocar as condições de assíntota entre secante e cossecante continua sendo o erro simétrico a evitar.

Um exemplo de leitura completa: $f(x) = 3 \cdot \sec\left(2x - \dfrac{\pi}{3}\right) - 1$ tem período $\pi$, imagem $(-\infty, -4] \cup [2, \infty)$ e assíntotas onde $2x - \dfrac{\pi}{3} = \dfrac{\pi}{2} + k\pi$, isto é, $x = \dfrac{5\pi}{12} + \dfrac{k\pi}{2}$. O deslocamento horizontal, fatorando o $2$, é $\dfrac{\pi}{6}$ para a direita. Cada leitura saiu de uma condição sobre o argumento ou da forma da imagem, sem desenho algum.

Repare que não faz sentido falar em amplitude da secante transformada no sentido das ondas limitadas: o parâmetro $|a|$ não é distância até um máximo global, que não existe, e sim metade da largura da faixa proibida e distância de $b$ até o fundo do ramo superior e até o topo do ramo inferior. Nomear corretamente o papel de cada parâmetro evita importar, sem pensar, o vocabulário do seno e do cosseno.

## 3. Aprofundamento Técnico e Mecanismos

Equações com secante e cossecante resolvem-se invertendo: $\sec x = k$ só tem solução se $|k| \geq 1$, e nesse caso equivale a $\cos x = \dfrac{1}{k}$; $\operatorname{cossec} x = k$ só tem solução se $|k| \geq 1$, equivalendo a $\operatorname{sen} x = \dfrac{1}{k}$. Assim, $\sec x = 2$ vira $\cos x = \dfrac{1}{2}$, com soluções $x = \pm \dfrac{\pi}{3} + 2k\pi$, duas por período, como manda a simetria do cosseno. E $\operatorname{cossec} x = -2$ vira $\operatorname{sen} x = -\dfrac{1}{2}$, com soluções nos quadrantes III e IV.

Quando a equação vem transformada, isole primeiro a secante ou a cossecante: $2 \cdot \sec x - 1 = 3$ dá $\sec x = 2$, e daí $\cos x = \dfrac{1}{2}$. Se o isolamento produzir um valor entre $-1$ e $1$, como em $\sec x = \dfrac{1}{2}$, a equação não tem solução, e a resposta é o conjunto vazio, não um arco inventado. Conferir a faixa proibida antes de inverter é o passo que separa a solução correta da solução impossível aceita.

As identidades derivadas, $1 + \operatorname{tg}^{2} x = \sec^{2} x$ e $1 + \operatorname{cotg}^{2} x = \operatorname{cossec}^{2} x$, calculam uma função a partir de outra. Se $\sec x = \dfrac{5}{3}$ e $x$ está no quadrante IV, então $\operatorname{tg}^{2} x = \dfrac{25}{9} - 1 = \dfrac{16}{9}$ e $\operatorname{tg} x = -\dfrac{4}{3}$, negativo porque no quadrante IV a tangente é negativa. Da secante também sai o cosseno, $\cos x = \dfrac{3}{5}$, e do cosseno com o quadrante sai o seno, $\operatorname{sen} x = -\dfrac{4}{5}$. Um valor e um quadrante reconstróem o sexteto inteiro.

Também é útil reconhecer expressões que simplificam pelas identidades: $\sec^{2} x - \operatorname{tg}^{2} x = 1$ em todo o domínio comum, e $\operatorname{cossec}^{2} x - \operatorname{cotg}^{2} x = 1$ idem. Em questões de simplificação, trocar $\sec^{2} x$ por $1 + \operatorname{tg}^{2} x$, ou o contrário, costuma desmontar a expressão inteira. O cuidado é o domínio: a simplificação vale onde as funções envolvidas existem, e pontos excluídos continuam excluídos depois da simplificação.

Na reconstrução da fórmula a partir do gráfico, os fundos e topos dos ramos entregam os valores $b + a$ e $b - a$, dos quais saem $b$ e $|a|$ por média e semidiferença, exatamente como linha média e amplitude nas ondas limitadas, mas com o significado trocado: aqui eles delimitam a faixa proibida. As assíntotas entregam o período e a fase. Com faixa proibida e assíntotas lidas no desenho, a fórmula transformada fica determinada a menos do sinal de $a$, que se decide observando se o ramo superior está acima ou abaixo do centro da faixa.

## 4. Como o ENEM Cobra e Pegadinhas

Neste nível, caem imagem de secante transformada, equações recíprocas em intervalo, cálculo de tangente a partir da secante com quadrante dado e simplificações com as identidades derivadas. São questões em que a faixa proibida e o sinal pelo quadrante decidem a alternativa correta entre distratores muito parecidos.

As pegadinhas: declarar imagem $\mathbb{R}$ para a secante transformada, esquecendo a faixa excluída; aceitar solução para $\sec x = \dfrac{1}{2}$; esquecer a segunda solução por período ao inverter para o cosseno; trocar o sinal ao extrair a raiz na identidade derivada; e simplificar uma expressão estendendo o domínio sem perceber, incluindo pontos em que a função original nem existia.

Outra armadilha é o período: secante transformada usa $2\pi$ dividido pelo coeficiente, não $\pi$, porque o período básico da secante é $2\pi$. Confundir com a tangente, de período $\pi$, é o erro de família mais comum entre as seis funções, e o antídoto é lembrar quem oscila, quem dispara com período curto e quem forma U com período cheio.

## 5. Exemplo Resolvido Passo a Passo

Determine o período, a imagem e as soluções em $[0, 2\pi)$ da equação $2 \cdot \sec x - 1 = 3$, e calcule $\operatorname{tg} x$ sabendo que $\sec x = \dfrac{5}{3}$ com $x$ no quadrante IV.

Passo um: para $f(x) = 2 \cdot \sec x - 1$, o período é $2\pi$ e a imagem é $(-\infty, -3] \cup [1, \infty)$, pois a faixa proibida é centrada em $-1$ com meia largura $2$. Passo dois: a equação dá $2 \cdot \sec x = 4$, ou seja, $\sec x = 2$, que invertendo vira $\cos x = \dfrac{1}{2}$. Em $[0, 2\pi)$, as soluções são $x = \dfrac{\pi}{3}$ e $x = \dfrac{5\pi}{3}$, simétricas em relação ao eixo horizontal, como manda a paridade do cosseno.

Passo três: pela identidade derivada, $\operatorname{tg}^{2} x = \sec^{2} x - 1 = \dfrac{25}{9} - 1 = \dfrac{16}{9}$, logo $|\operatorname{tg} x| = \dfrac{4}{3}$. No quadrante IV, a tangente é negativa, portanto $\operatorname{tg} x = -\dfrac{4}{3}$. Módulo pela identidade, sinal pelo quadrante, e a faixa proibida conferida antes de inverter: os três gestos desta parte num único exercício.

## Pontos-chave

- Para $a \cdot \sec(mx + n) + b$ e $a \cdot \operatorname{cossec}(mx + n) + b$: período $\dfrac{2\pi}{|m|}$.
- Imagem com faixa proibida: $(-\infty, b - |a|] \cup [b + |a|, \infty)$.
- Assíntotas pela condição no argumento: $\dfrac{\pi}{2} + k\pi$ para secante, $k\pi$ para cossecante.
- $\sec x = k$ e $\operatorname{cossec} x = k$ só têm solução se $|k| \geq 1$; resolvem-se invertendo para cosseno e seno.
- Identidades derivadas calculam módulo; o quadrante decide o sinal.

## Fontes

- DOLCE, Osvaldo; POMPEO, José Nicolau. Fundamentos de Matemática Elementar, volume 3: Trigonometria. São Paulo: Atual.
- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson. Fundamentos de Matemática Elementar, volume 3: Trigonometria. São Paulo: Atual.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
