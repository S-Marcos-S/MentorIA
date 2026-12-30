# 39.1 - Inequação Logarítmica (Fundamentos)

## 1. Intuição e Cenário Real

Nas equações logarítmicas, a pergunta era encontrar o valor exato da incógnita: em que instante a cultura de bactérias atinge determinada quantidade, ou qual é o tempo necessário para um capital dobrar. Na prática, porém, muitas perguntas são de comparação, e não de igualdade. A partir de que momento a população passa de certo limite? Para quais valores de concentração o pH fica abaixo de um nível considerado seguro? Depois de quantos meses o montante supera o dobro do investimento inicial? Quando a incógnita está dentro de um logaritmo e a relação é de maior, menor, maior ou igual, menor ou igual, temos uma **inequação logarítmica**.

A diferença parece pequena, apenas trocar o sinal de igual por um de desigualdade, mas muda a resposta: em vez de valores isolados, a solução costuma ser um **intervalo**, como $x > 8$ ou $-1 < x < 3$. E surge a pergunta central: ao eliminar os logaritmos, o sinal se mantém ou se inverte? Depende da base, e entender o porquê vale mais que decorar a regra.

Nesta primeira parte, o objetivo é dominar os fundamentos: comparar logaritmos de **mesma base**, decidir o sentido do sinal conforme a base seja maior que $1$ ou esteja entre $0$ e $1$, e impor as **condições de existência** antes de concluir. Casos com propriedades operatórias, bases diferentes e incógnita na base ficam para as próximas partes.

![Gráficos das funções logarítmicas de base 2, crescente, e de base um meio, decrescente, cruzando o eixo horizontal em x igual a 1](images/inequacao-logaritmica.webp)

## 2. Fundamentos Básicos

Uma inequação logarítmica é uma desigualdade em que a incógnita aparece dentro de um logaritmo, em geral no logaritmando. São exemplos: $\log_2(x-1) < 3$, $\log_3(2x-1) > \log_3(x+4)$ e $\log_{\frac{1}{2}} x \geq -2$. Resolver a inequação significa encontrar todos os valores reais de $x$ que tornam a desigualdade verdadeira, lembrando que todos os logaritmos envolvidos precisam existir.

A ferramenta central é o comportamento da função logarítmica. Para uma base válida $a$, com $a > 0$ e $a \neq 1$, há dois regimes bem distintos. Se $a > 1$, como nas bases $2$, $3$ e $10$, a função $\log_a x$ é **crescente**: quanto maior o logaritmando, maior o logaritmo. Se $0 < a < 1$, como nas bases $\dfrac{1}{2}$ e $\dfrac{1}{3}$, a função é **decrescente**: quanto maior o logaritmando, menor o logaritmo. O gráfico da imagem mostra os dois casos lado a lado, e os dois passam pelo ponto $(1, 0)$, pois $\log_a 1 = 0$ em qualquer base válida.

Desse comportamento nasce a regra de comparação entre logaritmos de mesma base. Com base maior que $1$, a ordem se preserva:

$$\log_a A < \log_a B \quad \Longleftrightarrow \quad A < B, \qquad a > 1.$$

Com base entre $0$ e $1$, a ordem se inverte:

$$\log_a A < \log_a B \quad \Longleftrightarrow \quad A > B, \qquad 0 < a < 1.$$

Um exemplo numérico fixa a ideia. Na base $2$, temos $\log_2 4 = 2$ e $\log_2 8 = 3$: como $4 < 8$, também vale $2 < 3$, ordem preservada. Na base $\dfrac{1}{2}$, temos $\log_{\frac{1}{2}} 4 = -2$ e $\log_{\frac{1}{2}} 8 = -3$: embora $4 < 8$, vale $-2 > -3$, ordem invertida. Não é um capricho da regra: é a leitura direta de uma função decrescente, em que entradas maiores produzem saídas menores.

Antes de qualquer comparação, impõem-se as condições de existência de cada logaritmo: logaritmando positivo, base positiva e base diferente de $1$. Nesta aula as bases são números fixos já válidos, então a condição que realmente trabalha é a do logaritmando: em $\log_2(x-1)$, exigimos $x-1 > 0$, ou seja, $x > 1$. Sem esse cuidado, a inequação algébrica resultante pode aceitar valores para os quais o logaritmo original nem sequer existe, e a resposta final fica maior do que deveria.

## 3. Aprofundamento Técnico e Mecanismos

O método de resolução tem quatro passos: escrever as condições de existência, deixar os dois lados como logaritmos de mesma base, comparar os logaritmandos mantendo ou invertendo o sinal conforme a base, e por fim intersectar o resultado com as condições. A interseção final não é opcional: a solução precisa satisfazer as duas exigências ao mesmo tempo.

Quando um dos lados é um número, escrevemos esse número como logaritmo da mesma base. Em $\log_2(x-1) < 3$, a condição é $x > 1$ e, como $2^3 = 8$, temos $3 = \log_2 8$. A inequação vira $\log_2(x-1) < \log_2 8$; a base $2$ é maior que $1$, o sinal se mantém e obtemos $x-1 < 8$, ou seja, $x < 9$. Intersectando com $x > 1$, a solução é $1 < x < 9$. Repare que esquecer a condição daria apenas $x < 9$, incluindo valores como $x = 0$, para os quais $\log_2(-1)$ não existe.

Quando os dois lados já são logaritmos de mesma base, comparamos diretamente. Em $\log_3(2x-1) > \log_3(x+4)$, as condições são $2x-1 > 0$ e $x+4 > 0$, isto é, $x > \dfrac{1}{2}$. A base $3$ é maior que $1$, então mantemos o sinal: $2x-1 > x+4$, donde $x > 5$. A interseção com $x > \dfrac{1}{2}$ é simplesmente $x > 5$, pois essa exigência já é a mais forte das duas.

O caso que exige atenção redobrada é a base entre $0$ e $1$. Em $\log_{\frac{1}{2}} x \geq -2$, a condição é $x > 0$ e escrevemos $-2 = \log_{\frac{1}{2}} 4$, pois $\left(\dfrac{1}{2}\right)^{-2} = 4$. Como a base está entre $0$ e $1$, ao comparar os logaritmandos o sinal se inverte: $x \leq 4$. Intersectando com $x > 0$, obtemos $0 < x \leq 4$. Note que o extremo $x = 4$ entra na solução, porque a desigualdade original admite igualdade e o logaritmando $4$ é positivo; já o extremo $x = 0$ nunca entra, pois logaritmando zero é proibido. Distinguir extremo aberto de extremo fechado é parte da resposta, e não um detalhe de notação.

O mesmo raciocínio vale com dois logaritmandos contendo a incógnita. Em $\log_{\frac{1}{3}}(2x+1) < \log_{\frac{1}{3}}(x+4)$, as condições dão $x > -\dfrac{1}{2}$; invertendo o sinal pela base $\dfrac{1}{3}$, obtemos $2x+1 > x+4$, ou seja, $x > 3$, que já respeita a condição. Em resumo: base maior que $1$ mantém, base entre $0$ e $1$ inverte, e a condição de existência corta o que sobrar fora do domínio.

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM, inequações logarítmicas costumam aparecer disfarçadas em contextos de crescimento e de escalas: tempo mínimo para uma população ultrapassar certo valor, faixa de concentração compatível com um pH, intensidade sonora acima de um limiar, montante que supera uma meta. A tradução do enunciado gera uma desigualdade, e a pergunta pede um intervalo, um valor mínimo ou um valor máximo. Quem resolve como se fosse equação encontra apenas a fronteira do intervalo e pode marcar a alternativa errada se não decidir para qual lado dela está a solução.

A pegadinha mais frequente é esquecer a condição de existência. As alternativas costumam trazer, lado a lado, o intervalo correto e o intervalo sem o corte do domínio, como $x < 9$ no lugar de $1 < x < 9$. A segunda pegadinha é o sinal: com base entre $0$ e $1$, quem mantém o sinal em vez de inverter obtém um intervalo completamente diferente, e esse intervalo também costuma estar entre as alternativas. Antes de comparar logaritmandos, pergunte sempre: a base é maior que $1$ ou está entre $0$ e $1$?

Há ainda os deslizes de leitura. Base omitida significa base $10$, que é maior que $1$, portanto mantém o sinal: $\log x < 2$ equivale a $0 < x < 100$. Resultado negativo do logaritmo é permitido e não muda regra alguma. E atenção aos extremos: sinais de maior ou igual e menor ou igual incluem a fronteira apenas quando ela mantém os logaritmandos positivos; fronteira que zera um logaritmando fica sempre de fora, mesmo com sinal de igualdade na inequação.

Por fim, confira a sanidade no contexto: se $x$ é tempo ou quantidade, valores negativos também são cortados pelo significado da grandeza. Testar um valor interior na inequação original confirma se o sinal foi aplicado corretamente.

## 5. Exemplo Resolvido Passo a Passo

Resolva, nos reais, a inequação $\log_{\frac{1}{2}}(x+1) > -2$.

Passo um: condições de existência. O logaritmando deve ser positivo: $x+1 > 0$, ou seja, $x > -1$. A base $\dfrac{1}{2}$ já é válida, pois é positiva e diferente de $1$. Qualquer valor menor ou igual a $-1$ está fora do domínio e não poderá fazer parte da solução, aconteça o que acontecer nas contas seguintes.

Passo dois: escrever os dois lados na mesma base. O lado direito é o número $-2$, e sabemos que $\left(\dfrac{1}{2}\right)^{-2} = 4$, logo $-2 = \log_{\frac{1}{2}} 4$. A inequação se reescreve como $\log_{\frac{1}{2}}(x+1) > \log_{\frac{1}{2}} 4$, agora com logaritmos de mesma base dos dois lados.

Passo três: comparar os logaritmandos decidindo o sinal. A base $\dfrac{1}{2}$ está entre $0$ e $1$, a função é decrescente e o sinal se inverte: de $\log_{\frac{1}{2}}(x+1) > \log_{\frac{1}{2}} 4$ concluímos $x+1 < 4$, ou seja, $x < 3$. Se tivéssemos mantido o sinal por descuido, obteríamos $x > 3$, exatamente o intervalo oposto.

Passo quatro: intersectar com a condição de existência. Precisamos de $x > -1$ e de $x < 3$ ao mesmo tempo, portanto a solução é $-1 < x < 3$, ou, em notação de intervalo, $S = \mathopen{]}-1, 3\mathclose{[}$. Os dois extremos ficam abertos: em $x = -1$ o logaritmando seria zero, e em $x = 3$ teríamos igualdade, $\log_{\frac{1}{2}} 4 = -2$, que não satisfaz o sinal estrito de maior.

Para conferir, teste um valor interior, por exemplo $x = 0$: $\log_{\frac{1}{2}} 1 = 0$, e $0 > -2$ é verdade, como esperado. Teste também um valor exterior, $x = 7$: $\log_{\frac{1}{2}} 8 = -3$, e $-3 > -2$ é falso. O roteiro de quatro passos, condições, mesma base, sinal conforme a base e interseção, resolve todos os casos fundamentais desta aula e prepara o terreno para as propriedades operatórias da próxima parte.

## Pontos-chave

- Inequação logarítmica é a desigualdade com incógnita dentro de um logaritmo; a solução costuma ser um intervalo de valores reais.
- Base maior que $1$: função crescente, a comparação de logaritmos de mesma base mantém o sinal, $\log_a A < \log_a B$ equivale a $A < B$.
- Base entre $0$ e $1$: função decrescente, a comparação inverte o sinal, $\log_a A < \log_a B$ equivale a $A > B$.
- Condições de existência vêm primeiro: logaritmando positivo, base positiva e diferente de $1$; a solução final é a interseção com o domínio.
- Número do outro lado vira logaritmo da mesma base: $3 = \log_2 8$, $-2 = \log_{\frac{1}{2}} 4$, $0 = \log_a 1$.
- Extremo que zera o logaritmando nunca entra; extremo de igualdade entra apenas com sinal de maior ou igual ou menor ou igual e logaritmando positivo.

## Fontes

- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson; MURAKAMI, Carlos. Fundamentos de Matemática Elementar: Logaritmos. São Paulo: Atual.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
