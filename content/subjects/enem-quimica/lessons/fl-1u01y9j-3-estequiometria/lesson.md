# 11 - Estequiometria

## 1. Intuição e Cenário Real

Uma indústria que produz amônia para fertilizantes precisa saber exatamente quanto nitrogênio e quanto hidrogênio comprar para obter certa quantidade de produto, sem desperdiçar matéria-prima cara nem interromper a produção por falta de um reagente. O mesmo raciocínio aparece numa estação de tratamento que dosa um reagente para neutralizar um efluente, numa siderúrgica que calcula o minério necessário para produzir ferro e até na cozinha, quando uma receita para quatro pessoas é adaptada para dez. Em todos esses casos, existe uma proporção fixa entre os ingredientes, e é ela que permite prever quantidades.

Na Química, essa proporção é dada pela **equação química balanceada**. A **estequiometria** é o estudo das relações quantitativas entre reagentes e produtos de uma reação: quanto se consome, quanto se forma, o que sobra e quanto do produto esperado realmente se obtém. O nome vem do grego "stoicheion", elemento, e "metron", medida. Dominar esse cálculo é dominar a linguagem quantitativa da Química, e é por isso que o ENEM o cobra em contextos industriais, ambientais, agrícolas e de saúde, quase sempre disfarçado numa situação do cotidiano.

A ideia central pode ser resumida numa frase: a equação balanceada funciona como uma receita em **mols**. Se a receita diz que dois mols de hidrogênio reagem com um mol de oxigênio, então quatro mols de hidrogênio exigem dois mols de oxigênio, e assim por diante, sempre na mesma proporção. Todo o resto da aula consiste em traduzir massas, volumes de gás e porcentagens para essa linguagem dos mols, aplicar a proporção e traduzir de volta para a unidade pedida.

## 2. Fundamentos Básicos

O **mol** é a unidade de **quantidade de matéria**: um mol de qualquer substância contém $6{,}02 \times 10^{23}$ partículas, sejam átomos, moléculas ou íons. Esse número é a **constante de Avogadro**, $N_A = 6{,}02 \times 10^{23}\ \mathrm{mol^{-1}}$. Assim como uma dúzia significa doze unidades, um mol significa $6{,}02 \times 10^{23}$ unidades, só que numa escala adequada para contar partículas invisíveis. Para converter mols em número de partículas, multiplica-se pela constante de Avogadro; para o caminho inverso, divide-se por ela.

A **massa molar**, representada por $MM$ ou $M$, é a massa de um mol da substância, expressa em gramas por mol. Ela é calculada somando as massas atômicas dos elementos da fórmula, multiplicadas pelos respectivos índices. A água, $\mathrm{H_2O}$, tem massa molar de $2 \times 1 + 16 = 18\ \mathrm{g/mol}$; o gás carbônico, $\mathrm{CO_2}$, tem $12 + 2 \times 16 = 44\ \mathrm{g/mol}$; o carbonato de cálcio, $\mathrm{CaCO_3}$, tem $40 + 12 + 3 \times 16 = 100\ \mathrm{g/mol}$. Com a massa molar, convertemos massa em mols e mols em massa pela relação fundamental:

$$n = \frac{m}{MM}$$

Nessa expressão, $n$ é a quantidade de matéria em mols, $m$ é a massa da amostra e $MM$ é a massa molar. É a ponte entre o mundo da balança, onde pesamos gramas, e o mundo das partículas, onde a reação acontece na proporção dos coeficientes.

Os **coeficientes estequiométricos** são os números escritos antes das fórmulas na equação balanceada. Na síntese da amônia, $\mathrm{N_2 + 3H_2 \rightarrow 2NH_3}$, os coeficientes são $1$, $3$ e $2$: um mol de nitrogênio reage com três mols de hidrogênio e forma dois mols de amônia. Repare no ponto que mais gera erro: os coeficientes contam partículas e, portanto, mols. Eles não indicam gramas. Um mol de $\mathrm{N_2}$ pesa $28$ gramas, enquanto três mols de $\mathrm{H_2}$ pesam apenas $6$ gramas, de modo que a proporção em massa, $28$ para $6$, é completamente diferente da proporção em mols, $1$ para $3$. Antes de qualquer cálculo, a equação precisa estar **balanceada**, com o mesmo número de átomos de cada elemento nos dois lados, em respeito à **lei da conservação da massa**, de Lavoisier, e à **lei das proporções definidas**, de Proust.

[[interactive:int-1]]

## 3. Aprofundamento Técnico e Mecanismos

O procedimento padrão de um cálculo estequiométrico tem quatro passos: balancear a equação, converter a quantidade dada para mols, aplicar a **proporção da equação** e converter o resultado para a unidade pedida. A proporção pode ser montada como uma **regra de três estequiométrica**: se $1$ mol de $\mathrm{CaCO_3}$ produz $1$ mol de $\mathrm{CO_2}$, então $0{,}5$ mol de $\mathrm{CaCO_3}$ produz $0{,}5$ mol de $\mathrm{CO_2}$. Quem domina esse roteiro resolve praticamente qualquer questão do tema, porque as variações são apenas sobre a forma de entrar e de sair da conta.

![Diagrama do roteiro estequiométrico: massa, mols, proporção da equação, reagente limitante, rendimento e volume de gás](images/roteiro-estequiometrico.svg)

Quando as quantidades dos dois reagentes são dadas, quase nunca estão na proporção exata. O reagente que se esgota primeiro é o **reagente limitante**: é ele que determina quanto produto se forma, porque a reação para quando ele acaba. O outro é o **reagente em excesso**, do qual sobra uma parte sem reagir. Para identificar o limitante, um método seguro é dividir a quantidade em mols de cada reagente pelo seu coeficiente; o menor resultado indica o limitante. Outro método equivalente é calcular quanto produto cada reagente formaria sozinho: o que formar menos é o limitante. Atenção: o limitante não é necessariamente o reagente de menor massa nem o de menor número de mols, pois os coeficientes pesam na comparação.

Na prática, nem tudo sai como o cálculo prevê. O **rendimento teórico** é a quantidade máxima de produto calculada a partir do reagente limitante, supondo reação completa e sem perdas. O **rendimento real** é o que se obtém de fato, sempre menor ou igual ao teórico, por causa de reações paralelas, perdas na separação e equilíbrio químico. O **rendimento percentual** compara os dois:

$$\mathrm{Rendimento\ (\%)} = \frac{\mathrm{rendimento\ real}}{\mathrm{rendimento\ teórico}} \times 100$$

A **pureza** entra pelo outro lado da conta: se uma amostra de calcário tem $80\%$ de $\mathrm{CaCO_3}$, apenas essa fração reage, e o cálculo deve começar pela massa pura, obtida multiplicando a massa da amostra pela porcentagem de pureza. Pureza corrige a entrada; rendimento corrige a saída. Confundir os dois é uma pegadinha clássica.

Quando um dos participantes é gás, o volume pode substituir a massa. Nas **condições normais de temperatura e pressão**, as **CNTP**, definidas como $0\ ^\circ\mathrm{C}$ e $1\ \mathrm{atm}$, um mol de qualquer gás ideal ocupa cerca de $22{,}4$ litros, o **volume molar**. Fora das CNTP, usa-se a **equação de Clapeyron**, $P \cdot V = n \cdot R \cdot T$, em que $R$ é a **constante universal dos gases**. O valor de $R$ depende das unidades: $R = 0{,}082\ \mathrm{atm \cdot L/(mol \cdot K)}$ com pressão em atmosferas e volume em litros; $R = 8{,}314\ \mathrm{J/(mol \cdot K)}$ no Sistema Internacional, com pressão em pascais e volume em metros cúbicos; e $R = 1{,}987\ \mathrm{cal/(mol \cdot K)}$ quando a energia é medida em calorias. A temperatura, como em toda lei dos gases, deve estar em kelvin. Para gases nas mesmas condições de pressão e temperatura, vale ainda a **hipótese de Avogadro**: volumes iguais contêm o mesmo número de mols, de modo que os coeficientes da equação também dão a proporção entre volumes gasosos.

[[interactive:int-2]]

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM raramente pede um cálculo estequiométrico "seco". Ele apresenta um contexto — produção de fertilizantes, emissão de gás carbônico na queima de combustíveis, tratamento de água, fabricação de cal a partir do calcário, airbag que infla gerando gás — e embute a proporção dentro dele. A habilidade cobrada é traduzir o texto para a equação, identificar a proporção e executar a conversão com as unidades corretas. Muitas vezes a equação já vem fornecida e balanceada, e as massas molares aparecem no enunciado ou podem ser calculadas com os dados dados.

As pegadinhas mais frequentes são previsíveis. A primeira é usar os coeficientes como se fossem massas, esquecendo de passar pelos mols. A segunda é esquecer de balancear a equação, ou balancear alterando os índices das fórmulas, o que muda a substância. A terceira é o **reagente limitante** disfarçado: o enunciado dá as quantidades dos dois reagentes e espera que você perceba qual deles manda no resultado, em vez de calcular a partir do primeiro que aparece. A quarta envolve **pureza e rendimento**, que aparecem como porcentagens e precisam ser aplicadas no momento certo da conta. A quinta é de unidades: massa em quilogramas ou toneladas que precisa virar gramas, volume de gás fora das CNTP tratado como se fosse $22{,}4$ litros por mol, temperatura em graus Celsius usada direto na equação de Clapeyron sem converter para kelvin, e o valor de $R$ escolhido sem conferir se as unidades combinam. Por fim, há as questões de proporção simples, em que dobrar um reagente não dobra o produto porque o outro reagente vira limitante — o gráfico ou a tabela do enunciado costuma esconder essa virada.

Uma estratégia segura é escrever, antes de calcular, três coisas: a equação balanceada, a proporção em mols entre as substâncias envolvidas e o que exatamente a pergunta pede, com a unidade. Depois, conferir se o resultado faz sentido: a massa dos produtos não pode superar a massa total dos reagentes que reagiram, o rendimento não pode passar de $100\%$ e a quantidade de produto não pode exceder o que o reagente limitante permite.

[[interactive:int-3]]

## 5. Exemplo Resolvido Passo a Passo

Uma fábrica de cal aquece calcário e decompõe o carbonato de cálcio segundo a equação $\mathrm{CaCO_3 \rightarrow CaO + CO_2}$. Quantos gramas de óxido de cálcio, $\mathrm{CaO}$, são obtidos a partir de $250$ gramas de calcário com $80\%$ de pureza em $\mathrm{CaCO_3}$, sabendo que o rendimento do processo é de $75\%$? Dados: massas molares do $\mathrm{CaCO_3}$ igual a $100\ \mathrm{g/mol}$ e do $\mathrm{CaO}$ igual a $56\ \mathrm{g/mol}$.

Primeiro passo, a pureza corrige a entrada: a massa que realmente reage é $250 \times 0{,}80 = 200$ gramas de $\mathrm{CaCO_3}$. Segundo passo, converter para mols: $n = m/MM = 200/100 = 2$ mols de $\mathrm{CaCO_3}$. Terceiro passo, a proporção da equação é de $1$ para $1$, logo formam-se $2$ mols de $\mathrm{CaO}$ no rendimento teórico. Quarto passo, converter de volta para massa: $2 \times 56 = 112$ gramas de $\mathrm{CaO}$ seria o máximo possível. Quinto passo, o rendimento corrige a saída: $112 \times 0{,}75 = 84$ gramas de $\mathrm{CaO}$ efetivamente obtidos. Observe a ordem: pureza antes de tudo, rendimento no fim. Inverter essa ordem, ou aplicar as duas porcentagens no mesmo ponto, é o erro que a questão foi desenhada para capturar.

## Pontos-chave

- A equação balanceada é uma receita em mols: os coeficientes dão a proporção entre partículas, nunca entre gramas.
- A ponte massa–mols é $n = m/MM$; a ponte mols–partículas é a constante de Avogadro, $6{,}02 \times 10^{23}\ \mathrm{mol^{-1}}$.
- Com dois reagentes dados, identifique o reagente limitante dividindo os mols de cada um pelo seu coeficiente; é ele que fixa o produto.
- Pureza corrige a massa que entra na conta; rendimento percentual corrige a massa de produto que sai.
- Volume de gás: $22{,}4$ litros por mol só nas CNTP; fora delas, $P \cdot V = n \cdot R \cdot T$, com temperatura em kelvin e $R$ nas unidades certas, como $8{,}314\ \mathrm{J/(mol \cdot K)}$.

## Fontes

- INEP. Matriz de Referência do ENEM — Ciências da Natureza e suas Tecnologias.
- BRASIL. Ministério da Educação. Base Nacional Comum Curricular (BNCC) — Ciências da Natureza e suas Tecnologias no Ensino Médio.
- FELTRE, Ricardo. Química: Química Geral. São Paulo: Moderna.
- USBERCO, João; SALVADOR, Edgard. Química. São Paulo: Saraiva.
- ATKINS, Peter; JONES, Loretta. Princípios de Química: Questionando a Vida Moderna e o Meio Ambiente. Porto Alegre: Bookman.
