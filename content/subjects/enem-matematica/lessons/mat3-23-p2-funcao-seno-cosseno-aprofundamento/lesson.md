# 23.2 - Função Seno e Cosseno (Aprofundamento)

## 1. Intuição e Cenário Real

Na parte anterior, a onda era pura: oscilava entre $-1$ e $1$, com período $2\pi$. Fenômenos reais raramente são tão comportados. A altura da maré oscila entre $0{,}4$ m e $2{,}8$ m, com ciclo de cerca de $12$ horas; a cabine da roda-gigante oscila entre $2$ m e $22$ m, com volta de $4$ minutos; a temperatura do dia oscila em torno de uma média, com ciclo de $24$ horas. Modelar esses fenômenos é **transformar** a onda básica: esticar na vertical, deslocar para cima, comprimir no tempo e adiantar ou atrasar o ciclo.

A forma geral que organiza tudo é $f(x) = a + b \cdot \operatorname{sen}(mx + n)$, e o mesmo vale com cosseno no lugar do seno. Cada parâmetro tem um papel geométrico preciso: $a$ é a linha média, $|b|$ é a amplitude, $m$ controla o período e $n$ está ligado à fase. Quem lê esses quatro números numa fórmula enxerga o gráfico sem desenhar; quem lê máximo, mínimo e período num gráfico escreve a fórmula sem chutar.

Nesta parte dominamos as quatro transformações, aprendemos a extrair imagem e período de qualquer fórmula, a reconstruir a fórmula a partir do gráfico ou do fenômeno, e a resolver equações simples do tipo $\operatorname{sen} x = k$ dentro de um intervalo, que é como a prova pergunta, por exemplo, em que horários a maré atinge certa altura.

![Ondas seno e cosseno transformadas, com amplitude e deslocamentos indicados](images/funcao-seno-cosseno-aprofundamento.svg)

## 2. Fundamentos Básicos

O parâmetro $a$ desloca a onda na vertical: a **linha média**, centro da oscilação, passa a ser a reta $y = a$. O parâmetro $b$ estica ou comprime na vertical: a **amplitude** é $|b|$, a distância da linha média até o máximo, e também até o mínimo. Se $b$ é negativo, a onda ainda é refletida, começando a descer onde antes subia. Com isso, o máximo vale $a + |b|$, o mínimo vale $a - |b|$, e a imagem é o intervalo $[a - |b|, a + |b|]$. Atenção: amplitude é metade da variação total entre mínimo e máximo, não a variação inteira.

O parâmetro $m$, dentro do argumento, controla o ritmo horizontal. Como o seno completa um ciclo quando seu argumento avança $2\pi$, o **período** de $f(x) = a + b \cdot \operatorname{sen}(mx + n)$ é $T = \dfrac{2\pi}{|m|}$. Se $|m|$ é maior que $1$, a onda é comprimida e repete mais rápido; se é menor que $1$, é esticada e repete mais devagar. É o coeficiente que transforma radianos em horas, minutos ou metros, conforme a unidade do eixo horizontal do problema.

O parâmetro $n$ desloca a onda na horizontal, mas com um cuidado: o deslocamento, chamado **fase**, não é $n$, e sim $-\dfrac{n}{m}$, pois é preciso fatorar $m$ para enxergar o deslocamento: $mx + n = m\left(x + \dfrac{n}{m}\right)$. Assim, $\operatorname{sen}\left(2x - \dfrac{\pi}{2}\right) = \operatorname{sen}\left(2\left(x - \dfrac{\pi}{4}\right)\right)$ está deslocado de $\dfrac{\pi}{4}$ para a direita, e não de $\dfrac{\pi}{2}$. Esse é, de longe, o erro mais comum em questões de fase.

Resumindo a leitura de uma fórmula: linha média $a$, amplitude $|b|$, máximo $a + |b|$, mínimo $a - |b|$, imagem $[a - |b|, a + |b|]$, período $\dfrac{2\pi}{|m|}$ e fase $-\dfrac{n}{m}$. Por exemplo, em $f(x) = 5 - 3 \cdot \operatorname{sen}\left(\dfrac{\pi x}{6}\right)$, a linha média é $5$, a amplitude é $3$, o máximo é $8$, o mínimo é $2$, a imagem é $[2,8]$ e o período é $\dfrac{2\pi}{\pi/6} = 12$. O sinal negativo de $b$ indica que, no instante inicial, a função desce a partir da linha média, em vez de subir.

Na direção inversa, do fenômeno para a fórmula, o roteiro é: a linha média é a média entre máximo e mínimo, $a = \dfrac{\text{máx} + \text{mín}}{2}$; a amplitude é metade da diferença, $|b| = \dfrac{\text{máx} - \text{mín}}{2}$; o coeficiente $m$ sai do período, $|m| = \dfrac{2\pi}{T}$; e a escolha entre seno e cosseno, com o sinal de $b$, é decidida pelo instante inicial: se em $x = 0$ o fenômeno está no máximo, cosseno positivo; no mínimo, cosseno negativo; na linha média subindo, seno positivo; na linha média descendo, seno negativo.

## 3. Aprofundamento Técnico e Mecanismos

Considere a altura da maré modelada por $h(t) = 1{,}6 + 1{,}2 \cdot \operatorname{sen}\left(\dfrac{\pi t}{6}\right)$, com $t$ em horas. A linha média é $1{,}6$ m, a amplitude é $1{,}2$ m, a maré varia entre $0{,}4$ m e $2{,}8$ m, e o período é $12$ horas, como convém a um ciclo de maré. O máximo ocorre quando o seno vale $1$, isto é, $\dfrac{\pi t}{6} = \dfrac{\pi}{2} + 2k\pi$, donde $t = 3 + 12k$: maré cheia às $3$ h, às $15$ h, e assim por diante. Cada pergunta sobre horários vira uma equação trigonométrica simples.

Resolver $\operatorname{sen} x = k$, com $-1 \leq k \leq 1$, exige lembrar que, em cada período, há em geral **duas** soluções: se $\alpha$ é um arco com seno $k$, o suplementar $\pi - \alpha$ tem o mesmo seno. A solução geral é $x = \alpha + 2k\pi$ ou $x = \pi - \alpha + 2k\pi$. Para o cosseno, as duas soluções do período são simétricas: $\cos x = \cos \alpha$ dá $x = \alpha + 2k\pi$ ou $x = -\alpha + 2k\pi$. Esquecer a segunda família é perder metade dos horários, metade dos instantes, metade da resposta.

Na prática da prova, o intervalo costuma ser limitado, como um dia de $24$ horas, e a contagem de soluções importa tanto quanto os valores. O método seguro é resolver no argumento: substitua $u = mx + n$, resolva a equação em $u$ dentro do intervalo correspondente, e só então volte para $x$. Contar quantos ciclos cabem no intervalo, multiplicando pelas soluções por ciclo e conferindo as bordas, evita tanto a solução esquecida quanto a solução contada duas vezes nas extremidades.

Também é preciso ler gráficos com eixos em unidades reais. Se o gráfico da temperatura ao longo do dia mostra máximo de $30$ graus às $15$ h e mínimo de $18$ graus às $3$ h, a linha média é $24$, a amplitude é $6$, e a distância entre mínimo e máximo vizinhos é meio período: $12$ horas, logo o período é $24$ horas, como esperado. A fórmula pode ser escrita com cosseno deslocado para o máximo: $T(t) = 24 + 6 \cdot \cos\left(\dfrac{\pi}{12}(t - 15)\right)$. Conferir a fórmula em dois instantes conhecidos, máximo e mínimo, valida a construção.

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM, este é um dos temas de função mais cobrados: marés, rodas-gigantes, molas, pressão arterial, temperatura, nível de um reservatório e movimento de um pistão aparecem com fórmula dada ou com gráfico dado, pedindo máximo, mínimo, período, amplitude ou o instante em que certo valor é atingido. O caminho é sempre traduzir entre fórmula, gráfico e fenômeno usando os quatro parâmetros.

As pegadinhas clássicas: confundir amplitude com variação total, esquecendo de dividir por dois; ler o período como distância entre um máximo e o mínimo seguinte, que é meio período; tomar a fase como o número $n$ sem fatorar o $m$; e ignorar o sinal negativo de $b$, concluindo que o máximo ocorre onde na verdade ocorre o mínimo. Outra armadilha é a unidade: se $t$ está em horas e o período calculado sai $12$, são $12$ horas, e não $12$ radianos.

Também aparece a pergunta inversa disfarçada: dado que a função atinge o máximo em certo instante e o mínimo em outro, pede-se o período; dado o gráfico com dois máximos marcados, pede-se a fórmula entre as alternativas. Nesses casos, teste as alternativas em $x = 0$ e no instante do máximo: em geral, dois testes eliminam três ou quatro opções, sem precisar desenvolver a teoria inteira.

## 5. Exemplo Resolvido Passo a Passo

Uma roda-gigante tem cabines cuja altura, em metros, é dada por $h(t) = 12 + 10 \cdot \cos\left(\dfrac{\pi t}{2}\right)$, com $t$ em minutos. Determine a altura máxima, a mínima, o período de uma volta e os instantes, na primeira volta, em que a cabine está a $12$ m de altura.

Passo um: a linha média é $12$ m e a amplitude é $10$ m, logo a altura máxima é $12 + 10 = 22$ m e a mínima é $12 - 10 = 2$ m, coerente com uma roda de raio $10$ m cujo centro está a $12$ m do solo. Passo dois: o período é $T = \dfrac{2\pi}{\pi/2} = 4$ minutos por volta. Como a fórmula usa cosseno positivo, em $t = 0$ a cabine está no topo, a $22$ m.

Passo três: estar a $12$ m é estar na linha média, ou seja, $\cos\left(\dfrac{\pi t}{2}\right) = 0$. Isso ocorre quando $\dfrac{\pi t}{2} = \dfrac{\pi}{2}$ ou $\dfrac{\pi t}{2} = \dfrac{3\pi}{2}$, donde $t = 1$ minuto, descendo, e $t = 3$ minutos, subindo. São as duas soluções do ciclo, como manda a simetria do cosseno. Em uma volta completa, a cabine cruza a altura do centro duas vezes, uma em cada sentido.

## Pontos-chave

- Em $f(x) = a + b \cdot \operatorname{sen}(mx + n)$: linha média $a$, amplitude $|b|$, período $\dfrac{2\pi}{|m|}$, fase $-\dfrac{n}{m}$.
- Máximo $a + |b|$, mínimo $a - |b|$, imagem $[a - |b|, a + |b|]$; amplitude é metade da variação total.
- Do fenômeno para a fórmula: $a$ é a média entre máximo e mínimo, $|b|$ é metade da diferença, $|m| = \dfrac{2\pi}{T}$.
- O instante inicial escolhe seno ou cosseno e o sinal de $b$: máximo pede cosseno positivo, linha média subindo pede seno positivo.
- Equações $\operatorname{sen} x = k$ e $\cos x = k$ têm, em geral, duas soluções por período; não esqueça a segunda família.

## Fontes

- DOLCE, Osvaldo; POMPEO, José Nicolau. Fundamentos de Matemática Elementar, volume 3: Trigonometria. São Paulo: Atual.
- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson. Fundamentos de Matemática Elementar, volume 3: Trigonometria. São Paulo: Atual.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
