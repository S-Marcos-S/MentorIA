# 37.3 - Equações Logarítmicas: Avançado e Pegadinhas do ENEM

## 1. Intuição e Cenário Real

Uma aplicação rende cinco por cento ao mês e você quer saber quando o dinheiro dobra. Uma substância perde dez por cento da massa a cada hora e é preciso saber quando restará apenas um quarto dela. Uma população cresce a taxa constante e a pergunta é em que ano ela atingirá determinada meta. Nos três casos, a incógnita não é o valor final, que já foi dado, e sim o **tempo**, escondido no expoente.

É exatamente para tirar o tempo do expoente que servem as equações logarítmicas. Se o modelo é exponencial, o logaritmo desfaz a potenciação e transforma a pergunta “em quanto tempo?” numa divisão de dois logaritmos. Nesta parte avançada, o foco é montar a equação, isolar a potência, usar as aproximações da prova e interpretar o resultado.

Guarde a ideia central: o tempo para atingir uma meta depende da **razão** entre a meta e o valor inicial, e não da diferença entre eles. Dobrar de mil para dois mil leva o mesmo tempo que dobrar de um milhão para dois milhões, se a taxa for a mesma. Quase toda pegadinha do ENEM neste tema nasce de trocar razão por diferença, de aplicar logaritmo antes de isolar a potência ou de arredondar o tempo para o lado errado.

## 2. Fundamentos Básicos

Numa equação logarítmica, a incógnita aparece no logaritmando ou na base, como em $\log_2(x-1)=3$, ou surge ao resolver $1{,}05^t=2$. Em $\log_b a$, é preciso $a>0$, $b>0$ e $b\neq1$, e todo candidato deve ser conferido nessas condições.

O modelo básico das aplicações é $Q(t)=Q_0\cdot b^t$, em que $Q_0$ é o valor inicial, $b$ é o fator por período e $t$ é o tempo medido na mesma unidade da taxa. Crescer cinco por cento ao mês significa $b=1{,}05$; perder dez por cento por hora significa $b=0{,}90$. Para achar o tempo em que $Q(t)$ atinge a meta $M$, igualamos $Q_0\cdot b^t=M$, dividimos por $Q_0$ e obtemos $b^t=M/Q_0$. Aplicando logaritmo nos dois lados, o expoente desce multiplicando: $t\cdot\log b=\log(M/Q_0)$, logo $t=\log(M/Q_0)/\log b$. A base do logaritmo pode ser qualquer uma, desde que seja a mesma no numerador e no denominador.

Repare que só entra na fórmula a razão $M/Q_0$. Para dobrar, a razão é dois e $t=\log 2/\log b$, qualquer que seja o capital. Para cair a um quarto, a razão é $1/4$. Se o modelo tiver uma constante somada, $Q(t)=a\cdot b^t+c$, é obrigatório isolar primeiro a parte exponencial: $b^t=(M-c)/a$, e esse quociente precisa ser positivo para existir solução. Meta do outro lado da assíntota $y=c$ nunca é atingida.

Nas escalas logarítmicas, como pH e Richter, diferença de uma unidade multiplica a grandeza por dez; diferença de $k$ unidades, pelo fator $10^k$.

## 3. Aprofundamento Técnico e Mecanismos

O primeiro mecanismo é **isolar antes de logaritmar**. Logaritmo não separa soma: $\log(a\cdot b^t+c)$ não se decompõe em parcelas. Subtraia a constante, divida pelo coeficiente e só então aplique o logaritmo. Antes da conta, confira a viabilidade: se $(M-c)/a$ for negativo ou nulo, não há tempo que atinja a meta, e as alternativas com tempos positivos são armadilhas.

O segundo mecanismo é lidar com o **decaimento sem medo do sinal**. Se $0<b<1$ e a meta é menor que o inicial, então $\log b$ e $\log(M/Q_0)$ são ambos negativos, e o quociente é positivo, como deve ser. Quem estranha os sinais pode inverter os dois lados: de $0{,}90^t=1/4$ vem $(10/9)^t=4$, e o tempo é $\log 4/\log(10/9)$. Nas inequações, porém, o cuidado é real: dividir por $\log b$ negativo, ou comparar logaritmos de base entre zero e um, inverte o sentido da desigualdade.

O terceiro mecanismo é usar o **período de duplicação ou a meia-vida** quando eles são dados. Se algo dobra a cada $T$ unidades de tempo, o modelo é $Q(t)=Q_0\cdot2^{t/T}$, e o tempo para multiplicar por uma razão $r$ é $t=T\cdot\log r/\log 2$. Se cai à metade a cada $T$, usa-se $(1/2)^{t/T}$. O expoente conta quantos períodos cabem no tempo; trocar $t/T$ por $T\cdot t$ é um erro clássico.

O quarto mecanismo é **montar logaritmos a partir das aproximações dadas**. O ENEM costuma fornecer valores como $\log2\approx0{,}30$ e $\log3\approx0{,}48$. Com eles, $\log12=\log3+2\log2\approx1{,}08$, $\log0{,}8=\log8-\log10=3\log2-1\approx-0{,}10$ e $\log1{,}5=\log3-\log2\approx0{,}18$. Produto vira soma, quociente vira subtração e potência vira multiplicação, mas $\log(a+b)$ não vira nada simples: logaritmo de soma não é soma de logaritmos.

![Gráficos do tempo para atingir uma meta em crescimento e em decaimento exponencial](images/equacoes-logaritmicas.webp)

O quinto mecanismo é a **interpretação do arredondamento**, que decide muitas questões. Se o cálculo dá $t\approx14{,}3$ meses e a pergunta pede o primeiro mês inteiro em que a meta já foi atingida ou superada, a resposta é quinze, arredondando para cima. Se pede por quantos meses inteiros completos um nível ainda não foi ultrapassado, a resposta é quatorze. Se pede apenas o tempo aproximado, quatorze vírgula três é a resposta. A mesma conta gera três respostas diferentes conforme o enunciado, e as alternativas costumam trazer todas elas.

O sexto mecanismo é resolver equações logarítmicas puramente algébricas com domínio e substituição. Em $\log_2x+\log_2(x-2)=3$, o domínio exige $x>2$; juntando os logaritmos, $x(x-2)=8$, com candidatos $x=4$ e $x=-2$, mas só o quatro respeita o domínio. Em equações com $\log x$ e $(\log x)^2$, faça $y=\log x$, resolva a equação do segundo grau e volte com $x=10^y$. E lembre que $\log(x^2)=2\log|x|$: escrever $2\log x$ apaga as soluções negativas.

As relações centrais desta aula são:

$$Q_0\cdot b^t=M \qquad\Longrightarrow\qquad t=\frac{\log(M/Q_0)}{\log b}$$

$$a\cdot b^t+c=M \qquad\Longrightarrow\qquad b^t=\frac{M-c}{a}\quad\text{(exige }(M-c)/a>0\text{)}$$

$$t_{\text{dobrar}}=\frac{\log2}{\log(1+i)} \qquad\text{e}\qquad Q(t)=Q_0\cdot2^{t/T}\ \text{ou}\ Q_0\cdot\left(\frac{1}{2}\right)^{t/T}$$

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM cobra o tema em juros compostos, população, decaimento, resfriamento, pH e escala Richter. Estratégia: traduza a taxa para o fator $b$, monte a razão meta sobre inicial, isole a potência, aplique o logaritmo e interprete unidade e arredondamento.

Uma pegadinha frequente troca a razão pela diferença. Para saber quando um capital dobra, não importa quanto falta em reais, e sim que a razão é dois. Quem monta a equação com a diferença entre meta e inicial, ou divide o logaritmo da meta pelo logaritmo do inicial, cai numa alternativa preparada para esse erro. Note ainda que $\log(M/Q_0)$ é $\log M-\log Q_0$, e não o quociente $\log M/\log Q_0$.

Outra pegadinha é inverter a divisão final. O tempo é o logaritmo da razão dividido pelo logaritmo do fator, nessa ordem. Como $\log b$ costuma ser um número pequeno, por exemplo $\log1{,}05\approx0{,}021$, o tempo sai bem maior que um; se o seu resultado for menor que um período para uma meta distante, provavelmente a divisão foi invertida. Use a ordem de grandeza como conferência rápida.

Outra pegadinha está nas unidades e na taxa. Taxa mensal pede tempo em meses; taxa anual, em anos. Crescer cinco por cento ao mês é fator $1{,}05$, e não $0{,}05$; perder cinco por cento é fator $0{,}95$, e não $-0{,}05$. Também não se converte taxa dividindo o percentual: doze por cento ao ano não é um por cento ao mês em juros compostos, pois os fatores se multiplicam.

Outra pegadinha é a meta impossível ou já ultrapassada. Se a meta está do outro lado da assíntota, não existe tempo; se a razão indica tempo negativo, a meta teria sido atingida no passado, o que em contexto de aplicação futura significa que ela já foi superada no início. Alternativas com tempos negativos devem ser lidas com esse cuidado, e não marcadas automaticamente.

Por fim, a pegadinha do domínio nas equações algébricas: juntar logaritmos de um produto pode criar candidato que anula ou negativiza um logaritmando, e base variável exige base positiva e diferente de um, o que elimina raízes negativas de equações como $\log_x49=2$, cuja única solução é $x=7$. Conferir cada candidato nas condições de existência é parte da resolução, não um enfeite.

## 5. Exemplo Resolvido Passo a Passo

Um capital de 2.000 reais é aplicado a juros compostos de cinco por cento ao mês. Usando $\log2\approx0{,}301$, $\log3\approx0{,}477$ e $\log1{,}05\approx0{,}021$, determine em quantos meses, no mínimo, o capital dobra, e em quantos meses, no mínimo, ele triplica.

Passo um: monte o modelo e a razão. O montante é $M(t)=2000\cdot1{,}05^t$, com $t$ em meses, porque a taxa é mensal. Dobrar significa atingir 4.000 reais, e a razão entre meta e inicial é dois. Igualando e dividindo os dois lados por 2.000, o capital se cancela e sobra $1{,}05^t=2$. Repare que o valor inicial não influencia o tempo de duplicação, apenas a razão importa.

Passo dois: aplique o logaritmo nos dois lados. Vem $t\cdot\log1{,}05=\log2$, ou seja, $t=\log2/\log1{,}05\approx0{,}301/0{,}021\approx14{,}3$ meses. Esse é o instante exato, aproximado, em que o capital dobra, no meio do décimo quinto mês.

Passo três: interprete o “no mínimo, em meses inteiros”. Em quatorze meses, o capital ainda não dobrou, pois quatorze é menor que o instante da duplicação. O primeiro mês inteiro em que a meta já foi atingida é o décimo quinto, arredondando para cima. Responder quatorze seria cair na pegadinha do arredondamento para o inteiro mais próximo.

Passo quatro: repita para triplicar. A razão passa a ser três, $1{,}05^t=3$ e $t=\log3/\log1{,}05\approx0{,}477/0{,}021\approx22{,}7$ meses. Em meses inteiros, no mínimo, são vinte e três meses. Note que triplicar não leva o triplo do tempo de dobrar, porque o tempo cresce com o logaritmo da razão, e não proporcionalmente a ela.

Passo cinco: confira a ordem de grandeza. Dividir setenta e dois pela taxa percentual estima a duplicação em cerca de quatorze meses, compatível com o cálculo. Resposta: quinze meses para dobrar e vinte e três para triplicar, em meses inteiros.

Síntese para revisão ativa: isole a potência antes do logaritmo, trabalhe com a razão entre meta e inicial, divida o logaritmo da razão pelo logaritmo do fator, confira domínio e viabilidade, e arredonde o tempo conforme a pergunta. Explique cada frase com um exemplo próprio.

## Pontos-chave

- O tempo para atingir uma meta é $t=\log(M/Q_0)/\log b$: depende da razão entre meta e valor inicial, não da diferença.
- Isole a parte exponencial antes de aplicar logaritmo; logaritmo não separa soma, e meta do outro lado da assíntota é impossível.
- No decaimento, $\log b$ e o logaritmo da razão são negativos e o tempo sai positivo; em inequações, o sentido se inverte.
- Com período de duplicação ou meia-vida $T$, o expoente é $t/T$, e o tempo escala com o logaritmo da razão desejada.
- Monte logaritmos novos das aproximações dadas: produto vira soma, quociente vira subtração, potência vira multiplicação.
- Arredonde conforme o enunciado: primeiro mês inteiro que atinge a meta pede teto, meses completos sem ultrapassar pede piso.
- Confira o domínio de cada candidato: logaritmando positivo, base positiva e diferente de um.

## Fontes

- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson et al. Fundamentos de Matemática Elementar. São Paulo: Atual.
- LIMA, Elon Lages et al. A Matemática do Ensino Médio. Rio de Janeiro: Sociedade Brasileira de Matemática.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
