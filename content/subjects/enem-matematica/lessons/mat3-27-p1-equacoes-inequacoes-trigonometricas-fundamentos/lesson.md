# 27.1 - Equações e Inequações Trigonométricas (Fundamentos)

## 1. Intuição e Cenário Real

Uma maré sobe e desce segundo uma senoide, e a pergunta prática é: em que instantes a altura vale exatamente dois metros? Traduzida para a matemática, a pergunta vira uma equação trigonométrica, em que a incógnita está dentro do seno, do cosseno ou da tangente. Diferente de uma equação polinomial, ela costuma ter infinitas soluções, porque as funções se repetem a cada volta.

O coração do tema é entender essa repetição. Resolver $ \operatorname{sen} x = \frac{1}{2}$ não é responder apenas $x = 30^\circ$: há outro arco na mesma volta, $150^\circ$, com o mesmo seno, e todos os arcos côngruos a esses dois, somando voltas inteiras de $360^\circ$. Quem entrega uma solução só resolveu um pedaço do problema.

![Círculo trigonométrico com reta horizontal cortando em dois pontos de mesmo seno](images/equacoes-inequacoes-trigonometricas-fundamentos.svg)

Nesta parte tratamos das equações fundamentais, $\operatorname{sen} x = c$, $\cos x = c$ e $\operatorname{tg} x = c$, das famílias gerais de soluções e da restrição a um intervalo dado, formato favorito das provas. O ciclo trigonométrico é o mapa: cada equação pergunta quais pontos do ciclo têm ordenada, abscissa ou tangente igual ao valor pedido.

## 2. Fundamentos Básicos

Para o seno, a equação $\operatorname{sen} x = \operatorname{sen} a$ tem soluções $x = a + 2k\pi$ ou $x = \pi - a + 2k\pi$, com $k$ inteiro. A razão geométrica é a simetria em relação ao eixo vertical: dois pontos do ciclo com a mesma ordenada são simétricos, e seus arcos somam $\pi$. Se o valor $c$ estiver fora de $[-1, 1]$, como em $\operatorname{sen} x = 2$, não há solução real, pois a ordenada de um ponto do ciclo unitário nunca passa de $1$ em módulo.

Para o cosseno, $\cos x = \cos a$ gera $x = a + 2k\pi$ ou $x = -a + 2k\pi$, que se escreve de forma compacta como $x = \pm a + 2k\pi$. Aqui a simetria é em relação ao eixo horizontal: pontos com a mesma abscissa têm arcos opostos. Também vale a exigência $|c| \le 1$ para existir solução, e os casos extremos $c = 1$ e $c = -1$ têm uma única família, pois os dois pontos simétricos coincidem.

Para a tangente, $\operatorname{tg} x = \operatorname{tg} a$ tem soluções $x = a + k\pi$, com período $\pi$ em vez de $2\pi$, porque pontos diametralmente opostos têm a mesma tangente. Qualquer valor real $c$ é atingido, já que a tangente percorre todos os reais, mas é preciso lembrar onde ela não existe: $x = \frac{\pi}{2} + k\pi$ nunca é solução de equação alguma com tangente, pois ali a função não está definida.

Quando a prova restringe o intervalo, por exemplo $x \in [0, 2\pi)$, o trabalho é listar as famílias e selecionar os representantes dentro do intervalo, cuidando dos extremos: se o intervalo é fechado em $2\pi$, o arco $2\pi$ conta, embora seja côngruo a $0$. Contar soluções num intervalo maior, como $[0, 4\pi]$, é contar quantos representantes de cada família caem ali, tarefa em que desenhar o ciclo ou a reta numérica evita esquecimentos.

## 3. Aprofundamento Técnico e Mecanismos

As equações fundamentais também se leem no gráfico: $\operatorname{sen} x = c$ pergunta onde a reta horizontal $y = c$ corta a senoide. Para $-1 < c < 1$, há dois cortes por período; para $c = \pm 1$, a reta tangencia os picos e há um corte por período; para $|c| > 1$, nenhum. Essa leitura gráfica é a que o ENEM mais explora, com marés, temperatura, pressão e movimento circular modelados por senoides.

Quando o argumento é múltiplo ou deslocado, como $\operatorname{sen} 2x = \frac{1}{2}$ ou $\cos\left(x - \frac{\pi}{3}\right) = 0$, resolve-se primeiro para o argumento inteiro e só depois se isola $x$. Em $\operatorname{sen} 2x = \frac{1}{2}$, temos $2x = \frac{\pi}{6} + 2k\pi$ ou $2x = \frac{5\pi}{6} + 2k\pi$, logo $x = \frac{\pi}{12} + k\pi$ ou $x = \frac{5\pi}{12} + k\pi$. Dividir o período junto com o arco é o passo que muita gente esquece, gerando soluções faltantes no intervalo.

Também é comum a equação vir disfarçada por uma manipulação simples: $2 \operatorname{sen} x - 1 = 0$ isola $\operatorname{sen} x = \frac{1}{2}$; $\sqrt{3} \operatorname{tg} x = 1$ isola $\operatorname{tg} x = \frac{\sqrt{3}}{3}$, com soluções $x = \frac{\pi}{6} + k\pi$. O roteiro é sempre o mesmo: isolar a função, conferir a imagem, achar os arcos de uma volta e escrever as famílias com o período correto.

Um cuidado com a unidade: se o problema está em graus, as famílias somam $360^\circ k$ para seno e cosseno e $180^\circ k$ para tangente; em radianos, $2k\pi$ e $k\pi$. Misturar as unidades na mesma resposta, ou entregar radianos quando o intervalo foi dado em graus, é erro de comunicação que a correção não perdoa.

As funções inversas entram como ferramenta de referência: $\arcsen c$ devolve o arco principal em $\left[-\frac{\pi}{2}, \frac{\pi}{2}\right]$ cujo seno é $c$, e $\arccos c$ devolve o arco em $[0, \pi]$ cujo cosseno é $c$. Eles fornecem um representante, não a solução completa: a partir dele, as simetrias geram a segunda família e as voltas geram as demais. Confundir o valor da inversa com o conjunto solução é o erro de quem resolve equação trigonométrica como se fosse equação do primeiro grau.

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM, equações trigonométricas aparecem embutidas em fenômenos periódicos: altura da maré, posição de uma roda-gigante, variação de temperatura, corrente alternada. A pergunta típica é o instante em que a grandeza atinge certo valor, ou quantas vezes isso ocorre num período. Modelar com a senoide dada, igualar ao valor e resolver a equação fundamental é o caminho completo.

As pegadinhas principais: entregar só o arco do primeiro quadrante, esquecendo o simétrico; esquecer as voltas, quando o intervalo cobre mais de um período; aceitar solução para $\operatorname{sen} x = 1{,}5$; e usar período $2\pi$ para a tangente, perdendo metade das soluções. Outra armadilha é o extremo do intervalo: $[0, 2\pi]$ fechado inclui os dois extremos, que são arcos côngruos mas instantes diferentes.

Também observe o argumento: em $\operatorname{sen}(2x) = 0$ com $x \in [0, 2\pi)$, há quatro soluções, e não duas, porque o argumento percorre duas voltas enquanto $x$ percorre uma. Contar quantas voltas o argumento dá no intervalo dado é a verificação que separa a resposta completa da resposta pela metade.

Questões de contagem em intervalos longos, como o número de soluções de $\operatorname{sen} x = \frac{1}{2}$ em $[0, 10\pi]$, se resolvem contando períodos completos: são cinco voltas, duas soluções por volta, total dez, desde que os extremos não coincidam com soluções. Sistematizar a contagem por período, em vez de listar arco por arco, evita esquecimentos e é o método que escala para intervalos grandes ou para argumentos múltiplos.

## 5. Exemplo Resolvido Passo a Passo

Resolva $\cos x = -\frac{1}{2}$ em $[0, 2\pi)$ e escreva a solução geral; depois resolva $\operatorname{tg} x = 1$ em $[0, 2\pi)$.

Passo um: o cosseno vale $-\frac{1}{2}$ nos arcos cujo ângulo de referência é $60^\circ$, nos quadrantes em que o cosseno é negativo, o segundo e o terceiro. Na primeira volta, $x = \frac{2\pi}{3}$ ou $x = \frac{4\pi}{3}$. A solução geral é $x = \pm \frac{2\pi}{3} + 2k\pi$, com $k$ inteiro, forma compacta que gera os dois arcos e todos os côngruos.

Passo dois: $\operatorname{tg} x = 1$ tem arco de referência $\frac{\pi}{4}$ e período $\pi$, logo a solução geral é $x = \frac{\pi}{4} + k\pi$. Em $[0, 2\pi)$ caem dois representantes, $\frac{\pi}{4}$ e $\frac{5\pi}{4}$, um no primeiro e outro no terceiro quadrante, onde a tangente também é positiva. Se usássemos período $2\pi$ por engano, perderíamos metade da resposta.

## Pontos-chave

- $\operatorname{sen} x = \operatorname{sen} a \Rightarrow x = a + 2k\pi$ ou $x = \pi - a + 2k\pi$: simetria no eixo vertical.
- $\cos x = \cos a \Rightarrow x = \pm a + 2k\pi$: simetria no eixo horizontal.
- $\operatorname{tg} x = \operatorname{tg} a \Rightarrow x = a + k\pi$: período $\pi$, metade do das outras.
- Seno e cosseno só assumem valores em $[-1, 1]$; fora disso, a equação não tem solução real.
- Argumento múltiplo multiplica as soluções no intervalo: resolva para o argumento e divida o período junto.

## Fontes

- IEZZI, Gelson. Fundamentos de Matemática Elementar, volume 3: Trigonometria. São Paulo: Atual.
- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
