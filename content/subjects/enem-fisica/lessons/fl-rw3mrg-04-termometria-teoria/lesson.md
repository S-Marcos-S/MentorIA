# 08 - Termometria

## 1. Intuição e Cenário Real

Um termômetro de farmácia marca $38{,}5\ ^\circ\mathrm{C}$, a previsão do tempo de uma cidade dos Estados Unidos anuncia $86\ ^\circ\mathrm{F}$ e um artigo científico registra a temperatura de uma estrela em milhares de kelvins. As três leituras falam da mesma grandeza física, mas usam **escalas** diferentes, como réguas com zeros e divisões diferentes medindo o mesmo comprimento. A **termometria** é o ramo da termologia que estuda a medida da temperatura e as escalas usadas para expressá-la. Sem dominar essa tradução entre escalas, um número isolado não diz quase nada: $86$ pode ser calor agradável em Fahrenheit ou febre altíssima se fosse lido em Celsius.

A intuição de partida é simples. Todo corpo é formado por partículas em movimento incessante, e a **temperatura** está associada ao grau de **agitação** dessas partículas: quanto maior a temperatura, maior a agitação média. Já o **calor** não é algo que um corpo possui, e sim **energia térmica em trânsito**, transferida espontaneamente do corpo de maior temperatura para o de menor temperatura. Quando dois corpos em contato atingem a mesma temperatura, cessa a transferência líquida de calor e dizemos que estão em **equilíbrio térmico**. É esse equilíbrio que permite medir: o termômetro troca calor com o corpo até igualar sua temperatura à dele, e então lemos a temperatura do próprio termômetro.

## 2. Fundamentos Básicos

O primeiro fundamento é a distinção entre **temperatura**, **calor** e **energia interna**. A energia interna de um corpo está ligada à agitação e às interações de suas partículas. A temperatura indica, de forma macroscópica, o nível médio dessa agitação. O calor, por sua vez, só existe durante a transferência: um corpo não contém calor, ele contém energia interna. Por isso, frases como "feche a porta para o frio não entrar" são fisicamente imprecisas: o que ocorre é a saída de energia térmica do ambiente mais quente para o mais frio. Também não faz sentido dizer que um termômetro mede calor; ele mede temperatura, depois de entrar em equilíbrio térmico com o sistema.

O segundo fundamento é o funcionamento do **termômetro**. Todo termômetro explora alguma propriedade que varia de modo regular com a temperatura, chamada **propriedade termométrica**. Nos termômetros clássicos de líquido, o mercúrio ou o álcool se **expande** ao aquecer e sobe pelo tubo capilar; nos digitais, varia uma resistência elétrica; nos de infravermelho, mede-se a radiação emitida pela superfície. Em todos os casos, é preciso **calibrar** o instrumento, isto é, associar leituras a temperaturas conhecidas e reproduzíveis.

O terceiro fundamento são os **pontos fixos**. Historicamente, as escalas foram construídas a partir de dois estados bem definidos da água à pressão atmosférica normal: o **ponto de gelo**, fusão do gelo, e o **ponto de vapor**, ebulição da água. A escala **Celsius**, usada no Brasil e na maior parte do mundo, atribui $0\ ^\circ\mathrm{C}$ ao ponto de gelo e $100\ ^\circ\mathrm{C}$ ao ponto de vapor, dividindo o intervalo em $100$ partes iguais. A escala **Fahrenheit**, comum nos Estados Unidos, atribui $32\ ^\circ\mathrm{F}$ ao ponto de gelo e $212\ ^\circ\mathrm{F}$ ao ponto de vapor, dividindo o intervalo em $180$ partes iguais. A escala **Kelvin**, a **escala absoluta** usada na ciência e no Sistema Internacional, atribui aproximadamente $273\ \mathrm{K}$ ao ponto de gelo e $373\ \mathrm{K}$ ao ponto de vapor, também com $100$ partes entre eles. Repare: Celsius e Kelvin têm divisões do mesmo tamanho; Fahrenheit tem divisões menores.

[[interactive:int-1]]

## 3. Aprofundamento Técnico e Mecanismos

![Diagrama das escalas Celsius, Fahrenheit e Kelvin alinhadas pelos pontos de gelo e de vapor e pelo zero absoluto](images/escalas-termometricas.svg)

O mecanismo central da conversão é a **proporcionalidade** entre os intervalos. Uma mesma temperatura física ocupa a mesma fração do caminho entre o ponto de gelo e o ponto de vapor em qualquer escala. É dessa igualdade de frações que nasce a relação geral de conversão entre temperaturas específicas:

$$\frac{T_{\mathrm{C}}}{5}=\frac{T_{\mathrm{F}}-32}{9}=\frac{T_{\mathrm{K}}-273}{5}$$

Nessa expressão, $T_{\mathrm{C}}$, $T_{\mathrm{F}}$ e $T_{\mathrm{K}}$ são as leituras da mesma temperatura em Celsius, Fahrenheit e Kelvin. Os denominadores $5$, $9$ e $5$ vêm dos intervalos entre os pontos fixos, $100$, $180$ e $100$, simplificados pela divisão por $20$. Os termos $32$ e $273$ corrigem o deslocamento dos zeros: o zero Fahrenheit não coincide com o ponto de gelo, e o zero Kelvin fica muito abaixo dele. Desdobrando a relação, obtemos as formas práticas $T_{\mathrm{F}}=1{,}8\cdot T_{\mathrm{C}}+32$, $T_{\mathrm{C}}=\dfrac{T_{\mathrm{F}}-32}{1{,}8}$ e $T_{\mathrm{K}}=T_{\mathrm{C}}+273$. Nos cálculos do ENEM, usa-se quase sempre $273$ em vez do valor mais preciso $273{,}15$, salvo indicação contrária do enunciado.

Diferente é a conversão de **variação de temperatura**, indicada pela letra grega delta. Quando uma temperatura sobe de $20\ ^\circ\mathrm{C}$ para $30\ ^\circ\mathrm{C}$, a variação é $\Delta T_{\mathrm{C}}=10\ ^\circ\mathrm{C}$. Como os deslocamentos dos zeros se cancelam na subtração entre leitura final e inicial, a relação para variações não contém $32$ nem $273$:

$$\frac{\Delta T_{\mathrm{C}}}{5}=\frac{\Delta T_{\mathrm{F}}}{9}=\frac{\Delta T_{\mathrm{K}}}{5}$$

Assim, uma variação de $10\ ^\circ\mathrm{C}$ corresponde a uma variação de $18\ ^\circ\mathrm{F}$ e de $10\ \mathrm{K}$. Note a consequência importante: variações em Celsius e em Kelvin têm sempre o mesmo valor numérico, porque as divisões das duas escalas têm o mesmo tamanho. Já cada grau Celsius de variação vale $1{,}8$ grau Fahrenheit de variação.

O limite inferior de temperatura é o **zero absoluto**, $0\ \mathrm{K}$, equivalente a aproximadamente $-273\ ^\circ\mathrm{C}$ e a $-459{,}67\ ^\circ\mathrm{F}$. Nesse limite, a agitação térmica das partículas seria mínima. O zero absoluto é um limite teórico: pode-se aproximar dele cada vez mais, mas não atingi-lo nem ultrapassá-lo, de modo que não existem temperaturas negativas em kelvin. É por começar nesse limite físico, e não num ponto arbitrário, que a escala Kelvin é chamada de absoluta e é obrigatória em fórmulas como a dos gases ideais e a da radiação térmica. Também por isso não se escreve grau kelvin nem o símbolo com o sinal de grau: escreve-se apenas $300\ \mathrm{K}$.

[[interactive:int-2]]

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM cobra termometria quase sempre dentro de um contexto: febre medida em outro país, forno de receita estrangeira, temperatura de um planeta, variação térmica entre o dia e a noite ou um termômetro mal calibrado. A primeira pegadinha é confundir **temperatura específica** com **variação de temperatura**. Se o enunciado diz que a temperatura subiu, caiu ou variou tantos graus, use a relação com delta, sem somar $32$ ou $273$. Se ele pede a leitura correspondente numa outra escala, use a relação completa. Misturar as duas é o erro mais frequente e costuma aparecer como alternativa pronta esperando o descuido.

A segunda pegadinha é tratar calor e temperatura como sinônimos. Alternativas que dizem que um corpo de maior massa necessariamente tem mais temperatura, ou que o termômetro mede a quantidade de calor, estão erradas: temperatura não depende da massa, e calor é transferência, não conteúdo. A terceira pegadinha envolve o zero absoluto: qualquer alternativa com temperatura negativa em kelvin, ou afirmando que é possível resfriar abaixo de $-273\ ^\circ\mathrm{C}$, deve ser descartada. A quarta é o sinal e a ordem das operações na conversão para Celsius: primeiro subtrai-se $32$ da leitura Fahrenheit e só depois divide-se por $1{,}8$; inverter a ordem gera um valor plausível, mas errado, que também costuma estar entre as alternativas.

Há ainda as questões de **escala arbitrária** ou termômetro defeituoso, em que uma escala inventada marca certo valor no ponto de gelo e outro no ponto de vapor. O método é sempre o mesmo da proporcionalidade: a fração do intervalo percorrida na escala dada é igual à fração percorrida na escala pedida. Quem monta a proporção com os pontos fixos resolve sem decorar fórmula nova. Por fim, desconfie de resultados absurdos no contexto: febre de $100\ ^\circ\mathrm{C}$, ambiente a $300\ ^\circ\mathrm{C}$ ou gelo a $273\ ^\circ\mathrm{C}$ indicam troca de escala no meio da conta.

[[interactive:int-3]]

## 5. Exemplo Resolvido Passo a Passo

Considere o enunciado modelo: durante uma viagem, uma pessoa mede a temperatura do corpo com um termômetro em Fahrenheit e lê $101{,}3\ ^\circ\mathrm{F}$. Sabendo que a febre é considerada a partir de $37{,}8\ ^\circ\mathrm{C}$, ela está com febre? E qual é a leitura correspondente em kelvin? O primeiro passo é identificar o tipo de problema: pede-se uma temperatura específica, não uma variação, logo vale a relação completa. O segundo passo é converter para Celsius subtraindo $32$ antes de dividir: $T_{\mathrm{C}}=\dfrac{101{,}3-32}{1{,}8}=\dfrac{69{,}3}{1{,}8}=38{,}5\ ^\circ\mathrm{C}$. Como $38{,}5$ é maior que $37{,}8$, a pessoa está com febre. O terceiro passo é passar para kelvin somando $273$: $T_{\mathrm{K}}=38{,}5+273=311{,}5\ \mathrm{K}$. A conferência de sanidade fecha a resolução: $38{,}5\ ^\circ\mathrm{C}$ é uma febre plausível e $311{,}5\ \mathrm{K}$ está acima dos $273\ \mathrm{K}$ do ponto de gelo, como esperado para um corpo humano. Se alguém tivesse dividido antes de subtrair, obteria um valor sem sentido no contexto, sinal clássico de erro de ordem das operações.

## Pontos-chave

- **Temperatura** está associada à agitação das partículas; **calor** é energia térmica em trânsito, do corpo mais quente para o mais frio, até o **equilíbrio térmico**.
- O **termômetro** mede temperatura por uma propriedade termométrica, como a expansão de um líquido, após equilibrar-se com o corpo.
- Pontos fixos: gelo e vapor valem $0$ e $100\ ^\circ\mathrm{C}$, $32$ e $212\ ^\circ\mathrm{F}$, $273$ e $373\ \mathrm{K}$; intervalos de $100$, $180$ e $100$ partes.
- Temperatura específica: $\dfrac{T_{\mathrm{C}}}{5}=\dfrac{T_{\mathrm{F}}-32}{9}=\dfrac{T_{\mathrm{K}}-273}{5}$; variação: $\dfrac{\Delta T_{\mathrm{C}}}{5}=\dfrac{\Delta T_{\mathrm{F}}}{9}=\dfrac{\Delta T_{\mathrm{K}}}{5}$, sem $32$ nem $273$.
- O **zero absoluto**, $0\ \mathrm{K}\approx-273\ ^\circ\mathrm{C}$, é o limite inferior de temperatura; não há kelvin negativo nem grau kelvin.

## Fontes

- HEWITT, Paul G. Física Conceitual. Porto Alegre: Bookman.
- TIPLER, Paul A.; MOSCA, Gene. Física para Cientistas e Engenheiros. Rio de Janeiro: LTC.
- HALLIDAY, David; RESNICK, Robert; WALKER, Jearl. Fundamentos de Física. Rio de Janeiro: LTC.
- INMETRO. Sistema Internacional de Unidades. Rio de Janeiro: Inmetro.
- INEP. Matriz de Referência do ENEM: Ciências da Natureza e suas Tecnologias. Ministério da Educação.
