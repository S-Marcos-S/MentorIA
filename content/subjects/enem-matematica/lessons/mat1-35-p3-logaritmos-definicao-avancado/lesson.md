# 35.3 - Logaritmos: Definição e Existência — Avançado e Pegadinhas do ENEM

## 1. Intuição e Cenário Real

Um terremoto de magnitude $9$ não é apenas um pouco mais forte que um de magnitude $7$: na escala Richter, essa diferença de dois pontos corresponde a uma amplitude cem vezes maior. Uma solução com pH $3$ não é um pouco mais ácida que uma com pH $5$: ela tem cem vezes mais íons hidrogênio. E um som de $80$ decibéis não é o dobro de um de $40$ decibéis: a intensidade física dele é dez mil vezes maior. Nos três casos, a escala é **logarítmica**: cada passo igual na escala corresponde a multiplicar a grandeza real por um fator fixo, e não a somar uma quantidade fixa.

Esta parte avançada junta definição, condições de existência e a leitura das escalas que o ENEM cobra em química, geologia e acústica. A pergunta típica pede a razão entre duas grandezas, o intervalo de uma concentração ou a classificação de um fenômeno a partir da fórmula dada. Quem lê a escala como régua comum erra por ordens de magnitude.

Guarde a frase que organiza tudo: o logaritmo é um expoente, e a escala logarítmica transforma multiplicação em soma. Diferenças na escala viram razões na grandeza real: é essa tradução que a prova testa.

## 2. Fundamentos Básicos

A definição é a porta de entrada: $\log_b a = x$ significa $b^x = a$. O número $b$ é a base, $a$ é o logaritmando e $x$ é o logaritmo, isto é, o expoente procurado. Quando a base é $10$, escrevemos apenas $\log a$, e é essa a base das três escalas desta aula. Da definição decorrem os valores que economizam tempo: $\log_b 1 = 0$, $\log_b b = 1$, $\log_b (b^k) = k$ e $b^{\log_b a} = a$.

As **condições de existência** são três e não admitem exceção nos reais: o logaritmando deve ser positivo, $a > 0$; a base deve ser positiva, $b > 0$; e a base deve ser diferente de um, $b \neq 1$. Não existe logaritmo de zero nem de número negativo, porque uma potência de base positiva nunca resulta em zero ou em valor negativo. Quando o logaritmando ou a base contêm a incógnita, a condição vira uma inequação que precisa ser resolvida antes, ou conferida depois, para descartar raízes estranhas.

A consequência mais útil é a tradução entre soma e produto: somar logaritmos multiplica os logaritmandos, e subtrair divide. Por isso importa quase sempre a **diferença** entre dois valores da escala, e não cada valor isolado. Se $\log A - \log B = 2$, a razão $A/B$ vale $10^2 = 100$, qualquer que seja o tamanho de $A$ e de $B$.

Domine também o sinal e a ordem: com base maior que um, logaritmo maior significa logaritmando maior; com sinal de menos na frente, como no pH, a relação se inverte. Confundir esse sentido é pegadinha frequente do ENEM.

## 3. Aprofundamento Técnico e Mecanismos

O primeiro mecanismo é o **pH**, definido por $\text{pH} = -\log [\text{H}^+]$, em que $[\text{H}^+]$ é a concentração de íons hidrogênio em mol por litro. Se a concentração é $10^{-4}$, o pH vale $4$; se é $10^{-7}$, o pH vale $7$, o neutro. Cada unidade a menos no pH multiplica a concentração por dez, e cada unidade a mais divide a concentração por dez. Assim, passar do pH $5$ para o pH $3$ multiplica a acidez por cem. Repare no sinal negativo: ele existe justamente para que concentrações minúsculas virem números positivos e manejáveis, mas inverte a leitura, pois o meio mais ácido tem o menor pH.

O segundo mecanismo é a **escala Richter**. Na forma cobrada pelo ENEM, a magnitude pode aparecer como $R = \log (A/A_0)$, em que $A$ é a amplitude do movimento do solo e $A_0$ é uma amplitude de referência, ou na forma da energia, $M = \frac{2}{3} \log (E/E_0)$. Na primeira forma, cada ponto a mais multiplica a amplitude por dez, e dois pontos multiplicam por cem. Na segunda, o coeficiente $\frac{2}{3}$ muda a conta: uma diferença de dois pontos na magnitude corresponde a $\log (E_1/E_2) = 3$, ou seja, energia mil vezes maior. Ler a fórmula dada no enunciado, sem decorar um fator único, é o que separa o acerto do erro.

O terceiro mecanismo são os **decibéis**, definidos por $\beta = 10 \log (I/I_0)$, em que $I$ é a intensidade sonora e $I_0$ é a intensidade de referência, o limiar da audição. O coeficiente dez faz com que cada aumento de $10$ decibéis multiplique a intensidade por dez: subir de $40$ para $70$ decibéis multiplica a intensidade por mil. Já dobrar a intensidade aumenta o nível em apenas cerca de $3$ decibéis, pois $10 \log 2$ é aproximadamente $3$. Somar decibéis como se fossem intensidades é um erro clássico: duas fontes iguais juntas não dobram o nível em decibéis.

![Diagrama das escalas logarítmicas de pH, Richter e decibéis, mostrando que passos iguais multiplicam a grandeza real](images/escalas-logaritmicas.webp)

O quarto mecanismo é o método geral para comparar dois valores de uma escala. Escreva a fórmula para cada situação, subtraia as duas equações e use que a diferença de logaritmos é o logaritmo da razão. A constante de referência, seja $A_0$, $E_0$ ou $I_0$, cancela na subtração, e sobra apenas a razão pedida. Esse caminho dispensa conhecer os valores absolutos e funciona nas três escalas.

O quinto mecanismo é tratar intervalos com cuidado: uma faixa de pH entre $7$ e $8$ corresponde a concentrações entre $10^{-8}$ e $10^{-7}$, com a ordem invertida pelo sinal negativo. Nas inequações com base entre zero e um, o sentido também se inverte. E concentração, amplitude e intensidade são positivas: soluções que violem isso são descartadas.

As relações centrais desta aula são:

$$\log_b a = x \iff b^x = a, \qquad a > 0, \quad b > 0, \quad b \neq 1$$

$$\text{pH} = -\log [\text{H}^+], \qquad R = \log \left(\frac{A}{A_0}\right), \qquad \beta = 10 \log \left(\frac{I}{I_0}\right)$$

$$\text{diferença na escala} \;\longrightarrow\; \text{razão na grandeza} = 10^{\text{diferença ajustada pelo coeficiente}}$$

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM cobra logaritmos em contextos de acidez do solo e da água, magnitude de terremotos, nível sonoro, crescimento de plantas e juros compostos, quase sempre fornecendo a fórmula no enunciado e aproximações como $\log 2 \approx 0{,}30$. A estratégia segura tem quatro passos: identifique a fórmula e o coeficiente que multiplica o logaritmo, escreva a equação para cada situação, subtraia para eliminar a referência e traduza a diferença da escala em razão da grandeza.

Uma pegadinha frequente trata a escala como linear: afirmar que um terremoto de magnitude $9$ é apenas cerca de vinte e oito por cento mais forte que um de magnitude $7$, porque $9/7$ é aproximadamente $1{,}28$. Isso está errado: na forma $R = \log (A/A_0)$, dois pontos de diferença significam amplitude $10^2 = 100$ vezes maior. Alternativas com a razão entre as magnitudes, ou com a diferença simples, devem ser descartadas de imediato.

Outra pegadinha inverte o pH: dizer que pH maior significa meio mais ácido. O sinal negativo da definição faz o contrário: quanto menor o pH, maior a concentração de íons hidrogênio e mais ácido é o meio. Da mesma forma, uma faixa de pH entre $7$ e $8$ corresponde a concentrações entre $10^{-8}$ e $10^{-7}$, nessa ordem invertida, e não entre $7$ e $8$ nem acima de $10^{-7}$.

Outra pegadinha ignora o coeficiente da fórmula. Nos decibéis, o fator dez significa que $10$ decibéis a mais multiplicam a intensidade por dez, e não que um decibel a mais faça isso. Na magnitude pela energia, o coeficiente $\frac{2}{3}$ faz dois pontos corresponderem a energia mil vezes maior, e não cem. Quem decora um fator único para todas as escalas erra justamente onde a prova quer testar a leitura da fórmula.

Por fim, a pegadinha da existência: aplicar propriedades sem conferir se o logaritmando é positivo, ou aceitar uma concentração negativa ou nula como resposta. Logaritmo de zero e de número negativo não existe nos reais, e raízes que violem a condição de existência são estranhas ao problema, mesmo que satisfaçam a equação algébrica obtida no caminho.

## 5. Exemplo Resolvido Passo a Passo

Um terremoto de magnitude $9{,}0$ atinge uma região, e outro, de magnitude $7{,}0$, atinge outra. A magnitude é dada por $R = \log (A/A_0)$, em que $A$ é a amplitude do movimento vertical do solo e $A_0$ é uma amplitude de referência. Determine a razão entre as amplitudes dos dois terremotos. Em seguida, considere uma solução cujo pH caiu de $5$ para $3$ e determine quantas vezes a concentração de íons hidrogênio aumentou.

Passo um: escreva a fórmula para cada terremoto. Para o primeiro, $9 = \log (A_1/A_0)$; para o segundo, $7 = \log (A_2/A_0)$. Repare que $A_0$ é a mesma referência nas duas equações.

Passo dois: subtraia as equações. A diferença $9 - 7 = 2$ é igual a $\log (A_1/A_0) - \log (A_2/A_0)$, que pela propriedade do quociente é $\log (A_1/A_2)$. A referência cancela, como previsto pelo método geral.

Passo três: traduza o logaritmo em potência. De $\log (A_1/A_2) = 2$, segue que $A_1/A_2 = 10^2 = 100$. A amplitude do primeiro terremoto é cem vezes a do segundo, e não apenas duas unidades maior nem cerca de vinte e oito por cento maior.

Passo quatro: aplique o mesmo raciocínio ao pH. Com $\text{pH} = -\log [\text{H}^+]$, a queda de $5$ para $3$ significa $-\log [\text{H}^+]_2 + \log [\text{H}^+]_1 = -2$, ou seja, $\log ([\text{H}^+]_2/[\text{H}^+]_1) = 2$. Logo a razão entre as concentrações é $10^2 = 100$: a solução ficou cem vezes mais concentrada em íons hidrogênio, portanto bem mais ácida, apesar de o número do pH ter diminuído.

Passo cinco: confira existência e sentido: amplitudes e concentrações são positivas; magnitude maior, amplitude maior; pH menor, acidez maior. Resposta: cem vezes maior nos dois casos.

Síntese: o logaritmo é um expoente com condições rígidas, diferenças na escala viram razões, o pH inverte a leitura e o coeficiente decide o fator de cada passo. Explique cada frase com um exemplo próprio.

## Pontos-chave

- $\log_b a = x$ significa $b^x = a$, com $a > 0$, $b > 0$ e $b \neq 1$; não existe logaritmo de zero ou de número negativo nos reais.
- Numa escala logarítmica, passos iguais multiplicam a grandeza real por um fator fixo; diferenças na escala viram razões na grandeza.
- No pH, $\text{pH} = -\log [\text{H}^+]$: cada unidade a menos multiplica a concentração por dez, e pH menor significa meio mais ácido.
- Na escala Richter $R = \log (A/A_0)$, dois pontos de diferença significam amplitude cem vezes maior; na forma da energia, com coeficiente $\frac{2}{3}$, significam energia mil vezes maior.
- Nos decibéis, $\beta = 10 \log (I/I_0)$: cada $10$ decibéis a mais multiplicam a intensidade por dez, e dobrar a intensidade soma apenas cerca de $3$ decibéis.
- Para comparar dois valores, subtraia as equações: a referência cancela e sobra o logaritmo da razão pedida.

## Fontes

- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson et al. Fundamentos de Matemática Elementar. São Paulo: Atual.
- LIMA, Elon Lages et al. A Matemática do Ensino Médio. Rio de Janeiro: Sociedade Brasileira de Matemática.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
