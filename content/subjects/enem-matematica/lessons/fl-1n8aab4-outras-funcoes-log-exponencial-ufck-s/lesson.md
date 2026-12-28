# 04 - Funções Logarítmicas e Exponenciais

## 1. Intuição e Cenário Real

Uma cultura de bactérias que dobra a cada hora, um capital que rende juros sobre juros e um remédio cuja concentração cai pela metade a cada período têm o mesmo esqueleto matemático: multiplicação repetida pelo mesmo fator. Esse é o território da **função exponencial**, em que a variável está no expoente e o crescimento acelera, ou o decaimento desacelera, de um jeito que a função afim não reproduz.

O **logaritmo** nasce da pergunta inversa: se dois elevado a x é igual a trinta e dois, quanto vale x? A resposta, cinco, é o logaritmo de trinta e dois na base dois. Em problemas de tempo, como descobrir em quantos meses um capital dobra, a incógnita está no expoente, e é o logaritmo que a traz para o chão, transformando potência em multiplicação.

No ENEM, esse par aparece em juros compostos, crescimento populacional, decaimento radioativo, escala Richter, pH e intensidade sonora. Em todos, a leitura do modelo vem antes da conta: qual é o valor inicial, qual é o fator de multiplicação por período e o que exatamente está sendo pedido, valor final ou tempo.

## 2. Fundamentos Básicos

A função exponencial tem a forma f de x igual a a elevado a x, com **base** a positiva e diferente de um. Se a é maior que um, a função é crescente; se a está entre zero e um, é decrescente. O gráfico nunca toca o eixo horizontal, pois potência de base positiva é sempre positiva, e passa pelo ponto de abscissa zero e ordenada um, já que qualquer base elevada a zero vale um.

Modelos reais costumam ter valor inicial: quantidade igual a valor inicial vezes fator elevado ao tempo. Fator maior que um indica crescimento, como um vírgula um para aumento de dez por cento ao período; fator entre zero e um indica decaimento, como zero vírgula nove para queda de dez por cento. Confundir a taxa com o fator, usando zero vírgula um em vez de um vírgula um, destrói o modelo.

O **logaritmo** de b na base a é o expoente c tal que a elevado a c é igual a b. Exige base positiva e diferente de um, e **logaritmando** b positivo. Quando a base não aparece, ela é dez: log de mil é três, pois dez elevado a três é mil. O logaritmo de um em qualquer base é zero, e o logaritmo da própria base é um.

As **propriedades** são a tradução das regras de potência: logaritmo do produto é soma dos logaritmos; logaritmo do quociente é diferença; logaritmo de potência é o expoente multiplicando o logaritmo da base da potência. A **mudança de base** escreve um logaritmo em outra base como quociente: log de b na base a é log de b na base c dividido por log de a na base c, útil quando a prova fornece logaritmos decimais.

## 3. Aprofundamento Técnico e Mecanismos

Equações exponenciais simples se resolvem igualando as bases: se dois elevado a x é igual a trinta e dois, escreve-se trinta e dois como dois elevado a cinco e conclui-se x igual a cinco. Quando aparece a mesma potência em vários termos, a substituição ajuda: na equação dois elevado a x vezes dois elevado a x, menos seis vezes dois elevado a x, mais oito, igual a zero, troca-se dois elevado a x por y e resolve-se a quadrática em y, lembrando de voltar para x no final.

![Exponencial e Logaritmo: operações inversas](images/log-exponencial.webp)

Quando as bases não se igualam, aplica-se logaritmo dos dois lados. Para saber em quanto tempo um capital dobra a dez por cento ao mês, escreve-se dois igual a um vírgula um elevado a t; aplicando log, t é log de dois dividido por log de um vírgula um. Como log de onze costuma ser dado, usa-se que log de um vírgula um é log de onze menos um. O tempo sai um pouco acima de sete meses, e a interpretação pode pedir o primeiro mês inteiro em que o dobro é atingido.

Com logaritmos dados, decompor o logaritmando é a técnica central: log de quarenta e cinco, com log de dois e log de três conhecidos, escreve quarenta e cinco como três ao quadrado vezes dez sobre dois, virando dois log de três mais um menos log de dois. Fatorar e usar produto, quociente e potência resolve quase tudo que a prova fornece.

Nas equações logarítmicas, a **condição de existência** manda: todo logaritmando precisa ser positivo. Igualar logaritmandos de logaritmos de mesma base é válido, mas as raízes encontradas devem ser testadas nas condições originais. Cuidado: a condição recai sobre o logaritmando, não sobre x isoladamente, então uma raiz negativa pode ser perfeitamente válida se os logaritmandos ficarem positivos.

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM cobra exponencial e logaritmo principalmente em contexto: juros compostos pedindo tempo ou montante, meia-vida de substância, crescimento de população ou de casos, pH como menos log da concentração e escala Richter, em que cada unidade a mais significa dez vezes mais amplitude. A questão fornece os logaritmos necessários, então o trabalho é montar o modelo e aplicar as propriedades sem tropeçar na álgebra.

Pegadinhas frequentes: somar porcentagens em vez de multiplicar fatores em aumentos sucessivos; usar a taxa no lugar do fator; esquecer que log de soma não é soma de logs; e aceitar logaritmando negativo ou zero. Também aparece a comparação entre crescimento linear e exponencial em gráficos, em que a curva exponencial começa abaixo e ultrapassa a reta.

Outra frente é a leitura de escalas logarítmicas: se o pH cai de cinco para três, a concentração de íons hidrogênio multiplica por cem, não por dois. Em Richter, diferença de duas unidades é cem vezes a amplitude. Quem trata escala logarítmica como linear erra por ordens de grandeza, e é exatamente isso que a questão quer testar.

## 5. Exemplo Resolvido Passo a Passo

Dados log de dois igual a zero vírgula trinta e log de três igual a zero vírgula quarenta e oito, calcule log de quarenta e cinco. O primeiro passo é decompor quarenta e cinco usando dois, três e dez: quarenta e cinco é nove vezes cinco, e cinco é dez sobre dois. Logo, quarenta e cinco é três ao quadrado vezes dez dividido por dois.

Aplicando as propriedades: log de quarenta e cinco é dois vezes log de três, mais log de dez, menos log de dois. Isso dá dois vezes zero vírgula quarenta e oito, mais um, menos zero vírgula trinta, ou seja, zero vírgula noventa e seis mais um menos zero vírgula trinta, igual a um vírgula sessenta e seis.

Os erros vizinhos contam a história: zero vírgula sessenta e seis esquece o log de dez igual a um; dois vírgula vinte e seis soma log de dois em vez de subtrair no quociente. Conferir cada propriedade aplicada, produto vira soma e quociente vira diferença, protege contra os dois.

A base **e**, número de Euler, aproximadamente dois vírgula setenta e um oito, aparece em crescimento contínuo, como juros capitalizados a cada instante e modelos de população. Seu logaritmo natural, escrito ln, é o inverso da exponencial de base e. No ENEM, quando e aparece, geralmente a questão fornece valores ou pede apenas reconhecer o modelo, sem exigir cálculo pesado com essa constante.

Comparar crescimento **linear** e **exponencial** é tema recorrente em gráficos: a reta soma sempre o mesmo valor, a exponencial multiplica sempre pelo mesmo fator. No começo, a reta pode estar acima; com o tempo, a multiplicação repetida ultrapassa qualquer soma constante. Em epidemias, dívidas e investimentos, subestimar esse cruzamento é o erro que a questão quer revelar, muitas vezes pedindo em que período um modelo passa o outro.

## Pontos-chave

- Exponencial multiplica pelo mesmo fator a cada período; fator é um mais a taxa no crescimento.
- Logaritmo é o expoente: log de b na base a é c quando a elevado a c é b.
- Produto vira soma, quociente vira diferença e potência desce multiplicando.
- Incógnita no expoente se resolve com logaritmo dos dois lados.
- Logaritmando precisa ser positivo; teste as raízes na condição de existência.

## Fontes

- INEP. Matriz de Referência do ENEM — Matemática e suas Tecnologias.
- BRASIL. Base Nacional Comum Curricular (BNCC) — Matemática, Ensino Médio. Ministério da Educação.
- IEZZI, Gelson et al. Fundamentos de Matemática Elementar. Atual Editora.
- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. Ática.
