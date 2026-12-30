# 38.3 - Funções Logarítmicas: Avançado, Escalas e Pegadinhas do ENEM

## 1. Intuição e Cenário Real

Um terremoto de magnitude oito não é apenas um pouco mais forte que um de magnitude seis. Uma solução de pH dois não é só três unidades mais ácida que uma de pH cinco. Um som de noventa decibéis não tem o triplo da intensidade de um som de trinta decibéis. Nos três casos, a escala foi construída para **comprimir** grandezas que variam por fatores enormes, transformando multiplicações repetidas em somas pequenas e legíveis. Essa compressão é exatamente o trabalho da função logarítmica.

A ideia central desta parte avançada é uma frase: na função logarítmica, **multiplicar a entrada por um fator soma uma constante à saída**. Dobrar o argumento de $f(x)=\log_2 x$ aumenta o resultado de exatamente uma unidade, esteja você saindo de dois para quatro ou de um milhão para dois milhões. Multiplicar o argumento por dez aumenta $\log_{10} x$ de uma unidade. É por isso que diferenças iguais numa escala logarítmica significam razões iguais na grandeza real, e não diferenças iguais.

O ENEM explora essa leitura em pH, escala Richter, intensidade sonora e comparação entre modelos. Quase toda pegadinha nasce de ler a escala como linear, esquecer o domínio, trocar o sentido da desigualdade com base entre zero e um ou confundir deslocamentos do gráfico.

## 2. Fundamentos Básicos

A função logarítmica é $f(x)=\log_b x$, com $b>0$, $b\neq1$ e domínio $x>0$. Ela é a inversa da exponencial $y=b^x$: dizer $y=\log_b x$ é o mesmo que dizer $b^y=x$. Por isso o gráfico logarítmico é o reflexo do exponencial em relação à reta $y=x$, o domínio é o conjunto dos reais positivos, a imagem é o conjunto de todos os reais e a reta $x=0$, o eixo vertical, é uma **assíntota**: a curva se aproxima dela sem jamais tocá-la, porque logaritmando nulo ou negativo não existe.

Se $b>1$, a função é crescente: entradas maiores geram saídas maiores, o zero está em $x=1$, valores entre zero e um têm logaritmo negativo e valores maiores que um têm logaritmo positivo. Se $0<b<1$, a função é decrescente: o zero continua em $x=1$, mas agora entradas entre zero e um têm logaritmo positivo e entradas maiores que um têm logaritmo negativo. Trocar a base por seu inverso apenas troca o sinal, pois $\log_{1/b} x=-\log_b x$; os gráficos de $\log_2 x$ e de $\log_{1/2} x$ são simétricos em relação ao eixo horizontal.

A forma geral das modelagens é $f(x)=a\cdot\log_b(k\cdot(x-h))+v$. O valor $h$ desloca na horizontal e move a assíntota para $x=h$, com domínio $x>h$ quando $k>0$; $v$ desloca na vertical. O coeficiente $a$ estica na vertical e, se negativo, inverte o crescimento: $-\log_{10} x$ é decrescente mesmo com base maior que um. O fator $k$ dentro equivale a deslocamento vertical, pois $\log_b(k\cdot x)=\log_b k+\log_b x$; assim, $\log_2(8x)$ fica sempre três unidades acima de $\log_2 x$.

Para comparar logaritmos, fixe uma variável. Com a mesma base maior que um, maior logaritmando dá maior logaritmo. Com o mesmo logaritmando maior que um, base maior dá logaritmo menor: $\log_2 50$ supera $\log_3 50$. E logaritmo de base entre zero e um de número maior que um é negativo.

## 3. Aprofundamento Técnico e Mecanismos

O primeiro mecanismo é **ler diferenças como razões**. Se $f(x)=a\cdot\log_b x+v$, então $f(k\cdot x)-f(x)=a\cdot\log_b k$, independentemente de $x$. O ganho ao multiplicar a entrada por $k$ não depende do ponto de partida. Em $f(x)=5+3\cdot\log_2 x$, dobrar $x$ soma sempre três ao resultado. Reciprocamente, para a saída aumentar de uma quantidade fixa, a entrada precisa ser multiplicada por um fator fixo, e é isso que torna o crescimento logarítmico tão lento: ganhos iguais exigem saltos multiplicativos cada vez maiores em valor absoluto.

O segundo mecanismo é **traduzir cada escala pela sua definição**. No pH, $\text{pH}=-\log_{10}[H^+]$, e o sinal negativo faz a escala andar ao contrário: pH menor significa concentração maior. Cair de pH cinco para pH dois multiplica a concentração por $10^3$, mil vezes. Na escala Richter simplificada, a magnitude é logaritmo decimal da amplitude em relação a uma referência, de modo que duas unidades a mais significam amplitude cem vezes maior; uma unidade e meia a mais significa fator $10^{1{,}5}=10\cdot\sqrt{10}$, cerca de trinta e duas vezes. No nível sonoro, $L=10\cdot\log_{10}(I/I_0)$ decibéis, e o coeficiente dez muda a leitura: aumentar vinte decibéis multiplica a intensidade por cem, e dobrar a intensidade soma apenas $10\cdot\log_{10}2\approx3$ decibéis.

O terceiro mecanismo é **resolver domínio e inequação com o sinal certo**. O logaritmando deve ser positivo, e isso vem antes de qualquer manipulação: em $\log_{10}(x^2-9)$, é preciso $x^2>9$, ou seja, $x<-3$ ou $x>3$, e não apenas $x>3$. Nas inequações, base maior que um preserva o sentido ao comparar logaritmandos, mas base entre zero e um inverte: $\log_{1/2}(4-x)>2$ exige $0<4-x<1/4$, logo $15/4<x<4$. Esquecer a condição de positividade ou a inversão gera intervalos errados que costumam estar entre as alternativas.

![Gráficos de logaritmo de base dois e de base um meio, com assíntota vertical e ganhos iguais ao dobrar o argumento](images/funcoes-logaritmicas.webp)

O quarto mecanismo é **comparar modelos**. A função logarítmica crescente cresce sem limite, mas cada vez mais devagar, e no longo prazo perde para qualquer exponencial de base maior que um e até para uma reta de coeficiente positivo. Entre dois logaritmos, iguale as expressões: $\log_2 x$ e $\log_2(8x)$ diferem por constante e nunca se cruzam. Se as bases diferem, use a mudança de base, $\log_b x=\log x/\log b$.

O quinto mecanismo é **inverter o modelo**. Se a saída é dada e a entrada é a incógnita, isole o logaritmo e exponencie: de $y=2+\log_3(x-1)$ vem $x=1+3^{y-2}$. É esse passo que responde qual concentração corresponde a este pH. Atenção à ordem: subtraia o deslocamento, divida pelo coeficiente e só então exponencie.

As relações centrais desta aula são:

$$y=\log_b x \qquad\Longleftrightarrow\qquad b^y=x \qquad (x>0,\ b>0,\ b\neq1)$$

$$f(k\cdot x)-f(x)=a\cdot\log_b k \qquad\text{para}\qquad f(x)=a\cdot\log_b x+v$$

$$\text{pH}=-\log_{10}[H^+] \qquad L=10\cdot\log_{10}\left(\frac{I}{I_0}\right) \qquad \log_b x=\frac{\log x}{\log b}$$

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM cobra o tema em escalas científicas, crescimento que desacelera e comparação de modelos. Estratégia: identifique base e coeficiente, traduza a diferença na escala para uma razão na grandeza, confira o domínio e só então calcule.

A pegadinha mais frequente é **tratar a escala como linear**. Magnitude oito não é um terço maior que magnitude seis, pH dois não é duas vezes e meia o pH cinco e noventa decibéis não são o triplo de trinta. Sempre que a questão der dois valores de uma escala logarítmica, a pergunta real é pela razão entre as grandezas, obtida elevando a base à diferença, com o coeficiente da definição levado em conta.

Outra pegadinha é **esquecer o coeficiente e o sinal da definição**. No nível sonoro, o fator dez faz vinte decibéis valerem cem vezes a intensidade, e não $10^{20}$ vezes. No pH, o sinal negativo inverte a ordem: quem tem pH menor é mais ácido e tem concentração maior. Comparar duas soluções pelo pH sem inverter a conclusão é um erro clássico, e as alternativas trazem a razão invertida esperando esse deslize.

Outra pegadinha está nos **deslocamentos**. Em $f(x)=\log_2(x-3)+1$, o domínio é $x>3$, a assíntota é $x=3$ e o zero é $x=7/2$, porque é preciso $\log_2(x-3)=-1$. Quem lê o mais um como deslocamento horizontal, ou o menos três como vertical, erra domínio, assíntota e zero de uma só vez. Lembre: dentro do logaritmo desloca na horizontal e mexe no domínio; fora, desloca na vertical.

Outra pegadinha é a **base entre zero e um nas inequações e nas comparações**. Com $0<b<1$, logaritmando maior dá logaritmo menor, e a desigualdade se inverte ao passar dos logaritmos para os logaritmandos, sempre mantendo o logaritmando positivo. O mesmo cuidado vale para $-\log_b x$ com $b>1$, que também é decrescente.

Por fim, a pegadinha da **comparação de crescimento**: um modelo logarítmico pode começar acima de um linear ou exponencial e ser ultrapassado depois, porque desacelera. Julgar o longo prazo pelo valor inicial, ou supor que dobrar a entrada dobra a saída, são os erros mais explorados.

## 5. Exemplo Resolvido Passo a Passo

O nível sonoro de uma fonte é dado por $L(I)=10\cdot\log_{10}(I/10^{-12})$ decibéis, em que $I$ é a intensidade em watts por metro quadrado. Usando $\log_{10}2\approx0{,}30$, determine a intensidade correspondente a setenta decibéis, quantos decibéis se somam quando a intensidade é multiplicada por mil e o que acontece com o nível quando a intensidade dobra.

Passo um: inverta o modelo para setenta decibéis. De $70=10\cdot\log_{10}(I/10^{-12})$, dividindo por dez, vem $\log_{10}(I/10^{-12})=7$. Exponenciando na base dez, $I/10^{-12}=10^7$, logo $I=10^{-5}$ watts por metro quadrado. Repare na ordem: primeiro o coeficiente dez é dividido, depois o logaritmo é desfeito; inverter essa ordem produziria um expoente absurdo.

Passo dois: multiplique a intensidade por mil e meça a diferença, sem precisar do valor inicial. A variação é $10\cdot\log_{10}1000=10\cdot3=30$ decibéis. Ou seja, uma intensidade mil vezes maior soa apenas trinta decibéis acima, porque a escala comprime razões enormes em somas moderadas. Quem respondesse que o nível triplica, ou que soma mil, estaria lendo a escala como linear.

Passo três: dobre a intensidade. A variação é $10\cdot\log_{10}2\approx10\cdot0{,}30=3$ decibéis, qualquer que seja a intensidade de partida. Dobrar a energia sonora soma cerca de três decibéis, e não dobra o nível. Para somar dez decibéis, é preciso multiplicar a intensidade por dez; para somar vinte, por cem.

Passo quatro: confira a coerência. Partindo de setenta decibéis, multiplicar a intensidade por mil leva a cem decibéis, com intensidade $10^{-2}$, que satisfaz $10\cdot\log_{10}(10^{-2}/10^{-12})=100$. A conta fecha nos dois sentidos.

Síntese para revisão ativa: diferença em escala logarítmica é razão na grandeza, o coeficiente e o sinal da definição fazem parte da tradução, deslocamento dentro do logaritmo mexe no domínio e na assíntota, e base entre zero e um inverte comparações e inequações. Explique cada frase com um exemplo próprio, um de pH, um de terremoto e um de som.

## Pontos-chave

- Multiplicar a entrada por um fator soma uma constante à saída: $f(k\cdot x)-f(x)=a\cdot\log_b k$, sem depender do ponto de partida.
- Domínio é logaritmando positivo, imagem é todos os reais e a assíntota vertical acompanha o deslocamento horizontal.
- Base maior que um cresce, base entre zero e um decresce, e coeficiente negativo também inverte o crescimento.
- Diferença em escala logarítmica vira razão na grandeza: pH, Richter e decibéis se leem elevando a base à diferença.
- O coeficiente e o sinal da definição importam: vinte decibéis são cem vezes a intensidade e pH menor é concentração maior.
- Dentro do logaritmo desloca na horizontal e muda o domínio; fora, desloca na vertical; fator multiplicando o argumento vira soma constante.
- Em inequações com base entre zero e um, o sentido se inverte e a positividade do logaritmando continua obrigatória.
- No longo prazo, o logaritmo perde para reta e para exponencial, porque ganhos iguais exigem multiplicações cada vez maiores.

## Fontes

- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson et al. Fundamentos de Matemática Elementar. São Paulo: Atual.
- LIMA, Elon Lages et al. A Matemática do Ensino Médio. Rio de Janeiro: Sociedade Brasileira de Matemática.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
