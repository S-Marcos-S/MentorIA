# 32.3 - Módulo e Função Modular: Avançado e Pegadinhas do ENEM

## 1. Intuição e Cenário Real

Um pacote deve pesar quinhentos gramas, com desvio aceito de no máximo quatro gramas para mais ou para menos. Quais massas passam? Não um único número, e sim um intervalo: de quatrocentos e noventa e seis a quinhentos e quatro gramas. A condição é $|m - 500| \leq 4$, uma **inequação modular**: o módulo mede a distância entre a massa e a meta, e ela não pode passar da tolerância.

Imagine agora dois pontos de entrega numa estrada reta, nas posições $-2$ e $4$, e um entregador que quer minimizar a soma das distâncias até os dois. A intuição manda parar no meio, mas qualquer ponto entre $-2$ e $4$ entrega a mesma soma mínima, igual à distância entre os pontos. Essa é a **soma de módulos**, com gráfico de fundo achatado, um platô, em vez de um único ponto de mínimo.

Esses cenários resumem esta parte avançada. Antes, o módulo apareceu como distância, o gráfico em V foi construído e equações foram resolvidas. Agora o foco é desigualdade: soluções que são intervalos, uniões de semirretas ou o conjunto vazio, e somas de módulos com mínimo em platô. O ENEM cobra essa leitura: transformar tolerância e desvio em inequação e reconhecer quando a resposta é um intervalo inteiro.

## 2. Fundamentos Básicos

O módulo de um número real é a sua distância até a origem: $|x| = x$ se $x \geq 0$ e $|x| = -x$ se $x < 0$. Mais geralmente, $|x - a|$ é a distância entre $x$ e $a$, leitura que resolve metade das questões antes de qualquer conta. Consequências imediatas: o módulo nunca é negativo, $|x| \geq 0$, e só vale zero quando a expressão interna é zero.

Para $k > 0$, há duas formas básicas. **Dentro do intervalo**: $|u| < k$ equivale a $-k < u < k$, e $|u| \leq k$ equivale a $-k \leq u \leq k$; as duas condições valem ao mesmo tempo, ligadas pelo **e**. **Fora do intervalo**: $|u| > k$ equivale a $u < -k$ ou $u > k$, e $|u| \geq k$ equivale a $u \leq -k$ ou $u \geq k$; basta uma condição valer, ligadas pelo **ou**, e a solução é a união de duas semirretas.

Trocar o **e** pelo **ou** é o erro mais comum do tema. Menor que um número positivo prende a variável num intervalo; maior que um número positivo expulsa a variável para fora dele. Antes de resolver, desenhe a reta, marque os pontos de fronteira e pergunte se a solução fica dentro ou fora.

Os casos com $k \leq 0$ fogem das fórmulas e se resolvem pela não negatividade: $|u| < 0$ não tem solução, $|u| \leq 0$ só admite $u = 0$, $|u| > -3$ e $|u| \geq 0$ valem para todo real, e $|u| > 0$ exclui apenas o ponto em que $u = 0$. Aplicar a fórmula com $k$ negativo produz intervalos invertidos e sem sentido.

## 3. Aprofundamento Técnico e Mecanismos

O primeiro mecanismo é o **estudo de sinais por intervalos**, a ferramenta geral para soma de módulos. Cada expressão interna se anula numa quebra, e as quebras dividem a reta em intervalos; em cada um, cada módulo abre com sinal fixo e a função vira afim. Resolve-se pedaço a pedaço e só se aceitam soluções que pertencem ao próprio pedaço. Esquecer essa conferência é a pegadinha clássica do método.

O segundo mecanismo é a **soma de dois módulos**. Para $f(x) = |x - a| + |x - b|$, com $a < b$, o gráfico desce com inclinação $-2$ até $a$, fica constante e igual a $b - a$ entre $a$ e $b$, e sobe com inclinação $2$ depois de $b$. O mínimo é a distância $b - a$, em todo o platô $[a, b]$. Entre os pontos, aproximar-se de um é afastar-se do outro na mesma medida; fora, os afastamentos se somam.

![Diagrama de inequação modular na reta e soma de módulos com platô mínimo](images/modulo-avancado.webp)

Desse desenho saem conclusões cobradas em prova. A equação $|x - a| + |x - b| = k$ não tem solução se $k < b - a$, tem infinitas, todo o intervalo $[a, b]$, se $k = b - a$, e exatamente duas, simétricas em relação ao ponto médio, se $k > b - a$. A inequação com menor ou igual produz um intervalo fechado maior que o platô; com maior, duas semirretas. Com três ou mais módulos, o gráfico é uma poligonal convexa e o mínimo fica onde a inclinação troca de sinal, na região central.

O terceiro mecanismo é a **desigualdade triangular**: $|a + b| \leq |a| + |b|$, com igualdade apenas quando $a$ e $b$ têm o mesmo sinal ou um deles é zero. Ela garante $|x - a| + |x - b| \geq b - a$ para todo $x$, sem o gráfico. Distribuir o módulo sobre a soma é falso em geral: com $a = 3$ e $b = -7$, o lado esquerdo vale $4$ e o direito, $10$.

O quarto mecanismo trata de módulo dos dois lados ou expressão no lado direito. Em $|f(x)| < |g(x)|$, elevar ao quadrado é seguro, pois os lados são não negativos: equivale a $f(x)^2 < g(x)^2$. Em $|f(x)| < g(x)$, vale a equivalência $-g(x) < f(x) < g(x)$; elevar ao quadrado sem garantir o sinal de $g(x)$ cria soluções estranhas. E $\sqrt{x^2} = |x|$, não simplesmente $x$.

As relações centrais desta aula são:

$$|u| \leq k \iff -k \leq u \leq k \qquad (k > 0)$$

$$|u| \geq k \iff u \leq -k \ \text{ou} \ u \geq k \qquad (k > 0)$$

$$|x - a| + |x - b| \geq b - a \quad \text{para } a < b, \text{ com igualdade em } [a, b]$$

$$|a + b| \leq |a| + |b|, \qquad \sqrt{x^2} = |x|$$

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM cobra módulo em tolerância, desvio, distância e erro de medida, pedindo o intervalo de valores aceitos. Estratégia segura: traduza o texto para uma inequação modular, decida se a solução fica dentro ou fora, resolva com **e** ou **ou** e confira as extremidades contra o enunciado.

Uma pegadinha frequente troca o **e** pelo **ou**: resolver $|x - 2| \leq 3$ como $x \leq 5$ ou $x \geq -1$ entrega a reta inteira, quando o correto é $[-1, 5]$, com as duas condições ao mesmo tempo. O desenho na reta denuncia o erro.

Outra pegadinha esconde o caso impossível ou trivial: $|x - 3| < 0$ tem solução vazia, e $|x + 1| > -2$ vale para todo real. A não negatividade decide antes de qualquer conta.

Outra envolve as extremidades: em $|x - 2| < 3$, os valores $-1$ e $5$ estão fora, pois a distância deles até dois é exatamente três. Contando soluções inteiras, são $0, 1, 2, 3$ e $4$: cinco, e não sete.

Na soma de módulos, a pegadinha é afirmar que o mínimo ocorre num único ponto, geralmente o ponto médio. Todo o intervalo entre as quebras entrega o mesmo mínimo, e a equação soma igual à distância entre os pontos tem infinitas soluções.

Por fim, a pegadinha algébrica: cancelar módulos dos dois lados sem os sinais opostos, distribuir o módulo sobre uma soma, ou escrever $\sqrt{(x - 2)^2} = x - 2$ em vez de $|x - 2|$. Cada simplificação dessas apaga ou inventa soluções.

## 5. Exemplo Resolvido Passo a Passo

Determine o valor mínimo de $f(x) = |x + 2| + |x - 4|$ e resolva a inequação $f(x) \leq 10$.

Passo um: localize as quebras, $x = -2$ e $x = 4$. A distância entre os pontos é $4 - (-2) = 6$, logo o mínimo da soma é $6$, em todo o platô $[-2, 4]$: entre os pontos, a soma das distâncias é constante.

Passo dois: monte o estudo de sinais. Para $x < -2$, os dois módulos abrem com sinal trocado: $f(x) = -(x + 2) + (4 - x) = 2 - 2x$. Para $-2 \leq x \leq 4$, o primeiro abre normal e o segundo trocado: $f(x) = (x + 2) + (4 - x) = 6$, confirmando o platô. Para $x > 4$, os dois abrem normais: $f(x) = (x + 2) + (x - 4) = 2x - 2$.

Passo três: resolva a inequação em cada pedaço, respeitando o intervalo de cada um. À esquerda, $2 - 2x \leq 10$ entrega $x \geq -4$, que combinado com $x < -2$ dá $-4 \leq x < -2$. No platô, $6 \leq 10$ é sempre verdade, e todo o intervalo $[-2, 4]$ entra. À direita, $2x - 2 \leq 10$ entrega $x \leq 6$, que combinado com $x > 4$ dá $4 < x \leq 6$.

Passo quatro: una os pedaços. A solução é o intervalo fechado $[-4, 6]$, simétrico em relação ao ponto médio $1$ das quebras. Confira: $f(-4) = 10$ e $f(6) = 10$, aceitas porque a inequação admite igualdade; com sinal estrito, seria o intervalo aberto $(-4, 6)$.

Síntese para revisão ativa: menor que prende dentro com **e**, maior que expulsa para fora com **ou**; módulo nunca é negativo, e isso decide os casos com lado direito não positivo; soma de dois módulos tem mínimo igual à distância entre as quebras, em platô; solução de cada pedaço só vale dentro do próprio pedaço. Explique cada frase com um desenho na reta.

## Pontos-chave

- $|x - a|$ é a distância entre $x$ e $a$; tolerância e desvio viram inequação modular com essa leitura.
- Para $k > 0$: $|u| \leq k$ prende $u$ entre $-k$ e $k$, com **e**; $|u| \geq k$ expulsa $u$ para fora, com **ou**.
- Lado direito não positivo se decide pela não negatividade: $|u| < 0$ é impossível e $|u| > -3$ vale para todo real.
- Soma de dois módulos tem valor mínimo igual à distância entre as quebras, atingido em todo o platô entre elas.
- No estudo de sinais, cada solução parcial só é aceita se pertencer ao intervalo em que foi encontrada.
- Não distribua o módulo sobre a soma nem simplifique $\sqrt{x^2}$ para $x$: o correto é $|x|$, e vale $|a + b| \leq |a| + |b|$.

## Fontes

- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson et al. Fundamentos de Matemática Elementar. São Paulo: Atual.
- LIMA, Elon Lages et al. A Matemática do Ensino Médio. Rio de Janeiro: Sociedade Brasileira de Matemática.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
