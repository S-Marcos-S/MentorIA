# 35.2 - Logaritmos: Definição e Existência — Aprofundamento: Consequências, Mudança de Base e Estimativas

## 1. Intuição e Cenário Real

Uma população de bactérias dobra a cada hora e, em certo instante, chega a vinte vezes a quantidade inicial. Quantas horas se passaram? Se a meta fosse dezesseis vezes, a resposta seria quatro horas, porque $2^4 = 16$. Se fosse trinta e duas vezes, seriam cinco horas, porque $2^5 = 32$. Como vinte está entre dezesseis e trinta e dois, o tempo procurado está entre quatro e cinco horas, mais perto de quatro. Esse número, o expoente que transforma a base dois em vinte, é o $\log_2 20$, aproximadamente $4{,}32$.

Na primeira parte, o logaritmo apareceu como a pergunta inversa da potenciação: dado o resultado, qual é o expoente? Nesta parte de aprofundamento, o objetivo é ganhar velocidade e autonomia com essa ideia. Primeiro, as **consequências da definição**, cinco resultados imediatos que resolvem de cabeça uma família inteira de contas. Depois, a **mudança de base**, que permite reescrever qualquer logaritmo numa base conveniente, em geral a base dez, cujos valores a prova costuma fornecer. Por fim, as **estimativas**: enquadrar um logaritmo entre dois inteiros, decidir seu sinal, comparar dois logaritmos e aproximar valores sem calculadora. Quem domina essas três frentes deixa de depender de potências exatas e passa a tratar qualquer expoente desconhecido.

## 2. Fundamentos Básicos

A definição continua sendo o ponto de partida: para base $a > 0$, $a \neq 1$ e logaritmando $b > 0$, vale $\log_a b = x$ se, e somente se, $a^x = b$. O logaritmo é o expoente, e toda conta deste tema é, no fundo, uma tradução entre a forma logarítmica e a forma exponencial. As condições de existência também permanecem: base positiva e diferente de um, logaritmando positivo. Sem elas, a pergunta sobre o expoente não tem resposta única, ou não tem resposta alguma.

Das potências mais simples nascem as consequências da definição. Como $a^0 = 1$ para qualquer base válida, o logaritmo de um é sempre zero: $\log_a 1 = 0$. Como $a^1 = a$, o logaritmo da própria base é um: $\log_a a = 1$. Como $a^k$ já é a base elevada ao expoente $k$, tem-se $\log_a a^k = k$, para qualquer $k$ real, inclusive frações e números negativos: $\log_3 3^{-2} = -2$ e $\log_5 \sqrt{5} = \frac{1}{2}$, pois $\sqrt{5} = 5^{\frac{1}{2}}$.

A quarta consequência é a mais elegante: $a^{\log_a b} = b$. Ela diz que elevar a base ao logaritmo de $b$ devolve o próprio $b$, porque o logaritmo foi definido exatamente como o expoente que produz $b$. Assim, $2^{\log_2 7} = 7$ e $10^{\log 5} = 5$, sem conta nenhuma. A quinta consequência compara logaritmos de mesma base: $\log_a b = \log_a c$ se, e somente se, $b = c$, pois expoentes iguais sobre a mesma base geram potências iguais. É ela que autoriza igualar os logaritmandos numa equação, depois de conferir a existência.

## 3. Aprofundamento Técnico e Mecanismos

As consequências também trabalham ao contrário, simplificando expressões que parecem complicadas. Em $3^{2 + \log_3 5}$, o expoente se separa: $3^2 \cdot 3^{\log_3 5} = 9 \cdot 5 = 45$. Em $\log_4 64$, basta reconhecer que $64 = 4^3$, logo o resultado é três; em $\log_{27} 9$, escreve-se tudo em potências de três: $27 = 3^3$ e $9 = 3^2$, e o expoente procurado satisfaz $(3^3)^x = 3^2$, ou seja, $3x = 2$ e $x = \frac{2}{3}$. Esse raciocínio de reduzir base e logaritmando a potências de um mesmo número resolve qualquer logaritmo exato entre potências de uma base comum.

Quando o logaritmo não é exato, entra a **mudança de base**: para uma nova base $c$ válida, vale $\log_a b = \frac{\log_c b}{\log_c a}$. Em palavras, o logaritmo de $b$ na base $a$ é o quociente entre o logaritmo de $b$ e o logaritmo de $a$, ambos calculados na nova base. A fórmula não é mágica: se $x = \log_a b$, então $a^x = b$; tomando logaritmo na base $c$ dos dois lados, o expoente $x$ desce multiplicando, $x \cdot \log_c a = \log_c b$, e isolando $x$ aparece o quociente. Repare na ordem: o logaritmando original fica no numerador e a base original, no denominador. Inverter essa ordem é o erro clássico da fórmula.

A escolha prática da nova base é quase sempre dez, porque o enunciado fornece valores como $\log 2 \approx 0{,}30$ e $\log 3 \approx 0{,}48$, e porque $\log 10 = 1$. Com isso, $\log_2 10 = \frac{\log 10}{\log 2} \approx \frac{1}{0{,}30} \approx 3{,}33$: são necessárias cerca de três duplicações e um terço para multiplicar por dez. Do mesmo modo, $\log_2 3 = \frac{\log 3}{\log 2} \approx \frac{0{,}48}{0{,}30} = 1{,}6$, o que combina com a intuição, pois $2^{1{,}6}$ está perto de três. Uma consequência imediata da mudança de base é a **inversão**: $\log_a b = \frac{1}{\log_b a}$, trocando base e logaritmando o resultado vira o inverso. Assim, $\log_9 3 = \frac{1}{\log_3 9} = \frac{1}{2}$, conferindo com $9^{\frac{1}{2}} = 3$.

![Diagrama da curva do logaritmo na base dois com o enquadramento de log de vinte entre quatro e cinco](images/logaritmos-aprofundamento.webp)

A terceira frente é a **estimativa**, e sua ferramenta básica é o enquadramento entre potências vizinhas. Para estimar $\log_2 20$, compare vinte com potências de dois: $2^4 = 16 < 20 < 32 = 2^5$, logo $4 < \log_2 20 < 5$. Como vinte está mais perto de dezesseis do que de trinta e dois na escala multiplicativa, o valor fica perto de quatro, cerca de $4{,}32$. O mesmo gesto decide o sinal de um logaritmo: com base maior que um, logaritmando maior que um dá logaritmo positivo, logaritmando entre zero e um dá logaritmo negativo, e logaritmando igual a um dá zero. Por exemplo, $\log_2 \frac{1}{8} = -3$, porque $2^{-3} = \frac{1}{8}$. Com base entre zero e um, o sinal inverte: $\log_{\frac{1}{2}} 8 = -3$, pois $\left(\frac{1}{2}\right)^{-3} = 8$.

Estimar também serve para comparar e para contar dígitos. Entre $\log_2 100$ e $\log_3 100$, o primeiro é maior, porque a base menor precisa de expoente maior para alcançar o mesmo número: $\log_2 100$ está entre seis e sete, já que $2^6 = 64$ e $2^7 = 128$, enquanto $\log_3 100$ está entre quatro e cinco, pois $3^4 = 81$ e $3^5 = 243$. Na base dez, a parte inteira do logaritmo conta as ordens de grandeza: como $10^5 = 100000$ e $10^6 = 1000000$, o $\log 450000$ está entre cinco e seis, e um número com esse logaritmo tem seis dígitos. Em geral, um inteiro positivo tem $n$ dígitos quando seu logaritmo decimal está entre $n - 1$ e $n$.

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM, este aprofundamento aparece disfarçado de contexto: tempo para uma população atingir certa meta, número de duplicações, escala de intensidade, ordem de grandeza de um número enorme. O enunciado costuma fornecer $\log 2$ e $\log 3$ aproximados, e a solução esperada é montar a equação exponencial, aplicar logaritmo dos dois lados e usar a mudança de base para chegar a um quociente calculável com os dados. Antes de calcular, enquadre a resposta entre inteiros: se o tempo de duplicação para multiplicar por vinte deve estar entre quatro e cinco horas, uma alternativa com $0{,}23$ ou $6{,}7$ horas está descartada sem conta alguma.

As pegadinhas são previsíveis. A primeira é inverter numerador e denominador na mudança de base, trocando $\frac{\log b}{\log a}$ por $\frac{\log a}{\log b}$; confira sempre com um caso conhecido, como $\log_2 8 = \frac{\log 8}{\log 2} = 3$. A segunda é achar que $\log_a 1$ vale um ou que $\log_a a$ vale zero, trocando as duas primeiras consequências. A terceira é esquecer que logaritmo de fração entre zero e um, em base maior que um, é negativo, e marcar um valor positivo. A quarta é tratar logaritmo como se fosse divisão comum, escrevendo $\log_2 20$ como dez ou como $\frac{20}{2}$: logaritmo é expoente, não quociente entre logaritmando e base. A quinta é ignorar a existência ao igualar logaritmandos: a igualdade $\log_a b = \log_a c$ só autoriza concluir $b = c$ quando os dois lados existem, com logaritmandos positivos.

Outra armadilha é a aproximação grosseira. Usar $\log 2 \approx 0{,}3$ é suficiente para escolher entre alternativas bem espaçadas, mas pode não bastar se as opções forem próximas; nesse caso, refine com os valores dados no enunciado, que podem vir com mais casas, como $0{,}301$ e $0{,}477$. E lembre que estimativa boa é aquela que vem acompanhada de um intervalo: dizer que o resultado está entre quatro e cinco, perto de quatro vírgula três, vale mais do que um decimal solto sem conferência.

## 5. Exemplo Resolvido Passo a Passo

Uma cultura de bactérias dobra a cada hora. Em quanto tempo, aproximadamente, a quantidade fica vinte vezes a inicial? Use $\log 2 \approx 0{,}30$.

Passo um, modelar e enquadrar. Se $t$ é o tempo em horas, a quantidade é multiplicada por $2^t$, e a meta é $2^t = 20$, ou seja, $t = \log_2 20$. Como $2^4 = 16$ e $2^5 = 32$, já sabemos que $4 < t < 5$, mais perto de quatro. Qualquer resultado fora desse intervalo denuncia erro.

Passo dois, mudar para a base dez. Pela fórmula, $t = \log_2 20 = \frac{\log 20}{\log 2}$. Falta o $\log 20$: escreva $20 = \frac{100}{5}$ ou, mais direto, $20 = 2 \cdot 10$, e use que multiplicar por dez soma um ao logaritmo decimal, pois $\log 10 = 1$; assim, $\log 20 = \log 2 + 1 \approx 0{,}30 + 1 = 1{,}30$. Portanto, $t \approx \frac{1{,}30}{0{,}30} \approx 4{,}33$ horas.

Passo três, interpretar e conferir. O resultado, cerca de quatro horas e vinte minutos, está dentro do intervalo previsto e perto de quatro, como o enquadramento sugeria. Conferindo ao contrário: $2^{4{,}33}$ deve dar aproximadamente vinte, e de fato $2^4 = 16$ multiplicado por $2^{0{,}33}$, que é perto da raiz cúbica de dois, cerca de $1{,}26$, resulta em aproximadamente vinte. Se a meta fosse cem vezes a inicial, o mesmo caminho daria $t = \frac{\log 100}{\log 2} \approx \frac{2}{0{,}30} \approx 6{,}67$ horas, entre seis e sete duplicações, coerente com $2^6 = 64$ e $2^7 = 128$.

## Pontos-chave

- Consequências da definição: $\log_a 1 = 0$, $\log_a a = 1$ e $\log_a a^k = k$, para qualquer $k$ real.
- A identidade $a^{\log_a b} = b$ devolve o logaritmando sem conta, pois o logaritmo é o expoente que o produz.
- Logaritmos iguais de mesma base têm logaritmandos iguais, desde que os dois lados existam.
- Mudança de base: $\log_a b = \frac{\log_c b}{\log_c a}$, com o logaritmando original no numerador e a base original no denominador.
- Inversão: trocar base e logaritmando inverte o resultado, $\log_a b = \frac{1}{\log_b a}$.
- Enquadre antes de calcular: compare o logaritmando com potências vizinhas da base para prender o logaritmo entre dois inteiros.
- Com base maior que um, logaritmando entre zero e um gera logaritmo negativo; com base entre zero e um, o sinal inverte.
- Na base dez, a parte inteira do logaritmo indica a ordem de grandeza e ajuda a contar dígitos.

## Fontes

- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson et al. Fundamentos de Matemática Elementar: Logaritmos. São Paulo: Atual.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
