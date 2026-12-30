# 36.2 - Logaritmos e Propriedades — Aprofundamento: Mudança de Base, Cologaritmo e Aproximações

## 1. Intuição e Cenário Real

Uma calculadora comum só conhece logaritmos em duas bases: a base dez, escrita simplesmente como $\log$, e a base $e$, escrita como $\ln$. Mas os problemas reais raramente são tão educados. Quantas vezes uma população precisa dobrar para ficar doze vezes maior? Isso pergunta pelo expoente de dois que produz doze, ou seja, $\log_{2} 12$. Em quanto tempo um capital triplica a uma taxa dada? A resposta envolve um logaritmo cuja base é o fator de crescimento, não dez. Se só sabemos calcular na base dez, precisamos de uma ponte que traduza qualquer logaritmo para essa base sem alterar o seu valor. Essa ponte é a **mudança de base**, o tema central desta parte de aprofundamento.

Ao lado dela aparecem duas ferramentas companheiras. O **cologaritmo** é apenas o oposto de um logaritmo, mas surge em tabelas antigas, em química e em questões que testam se você reconhece um sinal trocado disfarçado. E as **aproximações** $\log 2 \approx 0{,}30$ e $\log 3 \approx 0{,}48$, fornecidas em praticamente toda prova do ENEM que usa logaritmos, permitem calcular uma família inteira de valores — $\log 6$, $\log 12$, $\log 5$, $\log 1{,}5$ — sem calculadora, apenas decompondo o número em fatores dois, três, cinco e dez.

O objetivo aqui é dominar essas três leituras: mudar a base de qualquer logaritmo para a base conveniente, reconhecer o cologaritmo e suas equivalências, e transformar aproximações dadas em respostas numéricas confiáveis, sempre conferindo se o resultado faz sentido entre duas potências vizinhas.

## 2. Fundamentos Básicos

Recorde a definição: $\log_{a} b = x$ significa $a^{x} = b$, com base $a > 0$, $a \neq 1$ e logaritmando $b > 0$. O logaritmo é um expoente, e é por isso que as propriedades operatórias transformam multiplicação em soma, divisão em subtração e potência em multiplicação: $\log_{a} (b \cdot c) = \log_{a} b + \log_{a} c$, $\log_{a} \left(\frac{b}{c}\right) = \log_{a} b - \log_{a} c$ e $\log_{a} b^{n} = n \cdot \log_{a} b$. Valem ainda $\log_{a} 1 = 0$, $\log_{a} a = 1$ e a identidade $a^{\log_{a} b} = b$.

A **fórmula de mudança de base** afirma que, para qualquer nova base $c$ válida, vale $\log_{a} b = \frac{\log_{c} b}{\log_{c} a}$. Em palavras: o logaritmo de $b$ na base $a$ é a razão entre o logaritmo de $b$ e o logaritmo de $a$, ambos calculados na nova base. O logaritmando original fica no numerador e a base original vai para o denominador. Escolhendo $c = 10$, obtemos a versão de calculadora: $\log_{a} b = \frac{\log b}{\log a}$. Por exemplo, $\log_{2} 12 = \frac{\log 12}{\log 2}$.

Dessa fórmula nascem consequências que resolvem questões inteiras em uma linha. Trocando os papéis de base e logaritmando, obtemos $\log_{a} b = \frac{1}{\log_{b} a}$: um logaritmo é o inverso do logaritmo com base e logaritmando permutados, e portanto $\log_{a} b \cdot \log_{b} a = 1$. Em cadeia, o produto $\log_{a} b \cdot \log_{b} c \cdot \log_{c} d$ simplifica para $\log_{a} d$, porque cada denominador cancela com o numerador seguinte. E quando base e logaritmando são potências de um mesmo número, os expoentes saem como fração: $\log_{a^{n}} b^{m} = \frac{m}{n} \cdot \log_{a} b$. Assim, $\log_{4} 8 = \log_{2^{2}} 2^{3} = \frac{3}{2}$, o que confere, pois $4^{\frac{3}{2}} = 8$.

O **cologaritmo** de $b$ na base $a$ é definido como o oposto do logaritmo: $\operatorname{colog}_{a} b = -\log_{a} b$. Como trocar o sinal equivale a inverter o logaritmando, vale também $\operatorname{colog}_{a} b = \log_{a} \left(\frac{1}{b}\right)$. Por exemplo, $\operatorname{colog}_{2} 8 = -\log_{2} 8 = -3$, e de fato $\log_{2} \left(\frac{1}{8}\right) = -3$. Seu companheiro histórico é o antilogaritmo, que desfaz o logaritmo: se $\log_{a} b = x$, então $\operatorname{antilog}_{a} x = b = a^{x}$.

## 3. Aprofundamento Técnico e Mecanismos

A mudança de base não é um truque decorado: ela vem da definição. Se $\log_{a} b = x$, então $a^{x} = b$. Aplicando $\log_{c}$ aos dois lados, vem $x \cdot \log_{c} a = \log_{c} b$, e isolando $x$ surge a fórmula. Entender essa origem protege contra a inversão mais comum da prova, escrever $\frac{\log a}{\log b}$ no lugar de $\frac{\log b}{\log a}$. Um teste rápido resolve a dúvida: $\log_{2} 8$ vale três, e $\frac{\log 8}{\log 2} \approx \frac{0{,}90}{0{,}30} = 3$, enquanto a razão invertida daria um terço. Sempre que possível, confira a fórmula num caso de resposta conhecida.

Na prática, a nova base deve ser escolhida para simplificar, e nem sempre é dez. Diante de $\log_{9} 27$, mudar para a base três dá $\frac{\log_{3} 27}{\log_{3} 9} = \frac{3}{2}$ sem nenhuma aproximação. Diante de $\log_{25} 125$, a base cinco entrega $\frac{3}{2}$ do mesmo modo. A regra de bolso é: se base e logaritmando são potências de um mesmo número pequeno, mude para esse número; se o problema fornece aproximações decimais, mude para a base dez; se aparece $\ln$, mude para a base $e$.

![Diagrama com a fórmula de mudança de base, o cologaritmo e aproximações de log 2 e log 3](images/logaritmos-propriedades.webp)

As **aproximações** seguem um roteiro fixo. Com $\log 2 \approx 0{,}30$ e $\log 3 \approx 0{,}48$, qualquer número cujos fatores primos sejam dois, três e cinco pode ser calculado, porque o cinco se escreve como dez dividido por dois: $\log 5 = \log 10 - \log 2 \approx 1 - 0{,}30 = 0{,}70$. Daí, $\log 6 = \log 2 + \log 3 \approx 0{,}78$; $\log 12 = \log (2^{2} \cdot 3) = 2\log 2 + \log 3 \approx 1{,}08$; $\log 1{,}5 = \log 3 - \log 2 \approx 0{,}18$; $\log 15 = \log 3 + \log 5 \approx 1{,}18$; e $\log 50 = \log 5 + \log 10 \approx 1{,}70$. Raízes viram frações do logaritmo: $\log \sqrt{3} = \frac{1}{2}\log 3 \approx 0{,}24$. Potências de dez apenas somam inteiros: $\log 300 = \log 3 + \log 100 \approx 2{,}48$, e a parte inteira, chamada característica, indica quantos algarismos o número tem: um logaritmo entre dois e três corresponde a um número de três algarismos.

Combinando as duas ferramentas, qualquer logaritmo em outra base vira uma divisão de aproximações. Para $\log_{2} 12$, mudamos para a base dez e usamos os valores acima: $\frac{\log 12}{\log 2} \approx \frac{1{,}08}{0{,}30} = 3{,}6$. A conferência por enquadramento confirma: $2^{3} = 8$ e $2^{4} = 16$, logo o expoente que produz doze está entre três e quatro, mais perto de quatro, como $3{,}6$ indica. Esse enquadramento entre potências vizinhas é o detector de erros mais rápido do tema: se o resultado cair fora do intervalo, alguma fração foi invertida ou algum sinal trocou.

O cologaritmo, por sua vez, obedece às mesmas propriedades com o sinal global invertido: $\operatorname{colog}_{a} (b \cdot c) = \operatorname{colog}_{a} b + \operatorname{colog}_{a} c$ continua valendo, porque os dois lados são o oposto da identidade correspondente. Em química, o pH é definido como $\operatorname{pH} = -\log [\mathrm{H}^{+}]$, ou seja, o cologaritmo decimal da concentração de íons hidrogênio; é por isso que multiplicar a concentração por dez diminui o pH de exatamente uma unidade. Reconhecer o cologaritmo disfarçado de menos logaritmo encurta várias questões de ciências da natureza.

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM costuma fornecer $\log 2$ e $\log 3$ aproximados e pedir um tempo, uma quantidade de algarismos ou uma comparação de escalas, como pH, intensidade sonora e magnitude de terremotos. A leitura deve caçar três coisas: qual é a base do logaritmo escondido no problema, quais aproximações foram fornecidas e se a pergunta pede o logaritmo, o seu oposto ou o número original, caso em que é preciso desfazer a operação elevando a base ao resultado.

As pegadinhas se repetem. A primeira é inverter a mudança de base, colocando a base original no numerador. A segunda é confundir $\frac{\log b}{\log a}$ com $\log \left(\frac{b}{a}\right)$: divisão de logaritmos não é logaritmo da divisão, assim como $\log (b + c)$ não se separa em soma. A terceira é esquecer que $\log 5$ não é dado, mas sai de $\log 10 - \log 2$. A quarta é tratar aproximação como valor exato e estranhar pequenas diferenças na última casa: com $\log 2 \approx 0{,}30$, o resultado $3{,}6$ é aproximado, e a alternativa correta é a mais próxima, não uma igualdade perfeita. A quinta é perder o sinal do cologaritmo ou do pH: concentração maior significa pH menor. A sexta é ignorar as condições de existência ao simplificar, aceitando base um, base negativa ou logaritmando negativo. Por fim, desconfie de respostas fora do enquadramento: antes de marcar, localize o logaritmando entre duas potências consecutivas da base e confira se o seu resultado mora nesse intervalo.

## 5. Exemplo Resolvido Passo a Passo

Sabendo que $\log 2 \approx 0{,}30$ e $\log 3 \approx 0{,}48$, calcule $\log_{2} 12$ e $\operatorname{colog}_{2} 12$.

Passo um, mudar a base. Como as aproximações fornecidas são decimais, escrevemos $\log_{2} 12 = \frac{\log 12}{\log 2}$, com o logaritmando doze no numerador e a base original dois no denominador.

Passo dois, decompor o numerador. Como $12 = 2^{2} \cdot 3$, as propriedades do produto e da potência dão $\log 12 = 2\log 2 + \log 3 \approx 2 \cdot 0{,}30 + 0{,}48 = 1{,}08$. Substituindo, $\log_{2} 12 \approx \frac{1{,}08}{0{,}30} = 3{,}6$.

Passo três, conferir por enquadramento. Temos $2^{3} = 8$ e $2^{4} = 16$; como doze está entre oito e dezesseis, o expoente procurado está entre três e quatro, e $3{,}6$ é coerente, pois doze está mais perto de dezesseis do que de oito na escala multiplicativa. Se tivéssemos invertido a fração, obteríamos cerca de $0{,}28$, fora do intervalo, o que denunciaria o erro na hora.

Passo quatro, o cologaritmo. Por definição, $\operatorname{colog}_{2} 12 = -\log_{2} 12 \approx -3{,}6$, o que também se escreve como $\log_{2} \left(\frac{1}{12}\right)$. O sinal negativo faz sentido: para obter um número menor que um a partir da base dois, o expoente precisa ser negativo.

## Pontos-chave

- Mudança de base: $\log_{a} b = \frac{\log_{c} b}{\log_{c} a}$, logaritmando no numerador e base original no denominador.
- Na base dez, $\log_{a} b = \frac{\log b}{\log a}$; confira a fórmula num caso conhecido, como $\log_{2} 8 = 3$.
- Permutar base e logaritmando inverte o valor: $\log_{a} b \cdot \log_{b} a = 1$.
- Potências de um mesmo número simplificam: $\log_{a^{n}} b^{m} = \frac{m}{n} \cdot \log_{a} b$.
- Cologaritmo é o oposto: $\operatorname{colog}_{a} b = -\log_{a} b = \log_{a} \left(\frac{1}{b}\right)$; o pH é um cologaritmo decimal.
- Com $\log 2 \approx 0{,}30$ e $\log 3 \approx 0{,}48$, decomponha em fatores dois, três e cinco, usando $\log 5 \approx 0{,}70$.
- Divisão de logaritmos não é logaritmo da divisão, e $\log (b + c)$ não se separa.
- Confira sempre por enquadramento entre potências vizinhas da base.

## Fontes

- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson et al. Fundamentos de Matemática Elementar: Logaritmos. São Paulo: Atual.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
