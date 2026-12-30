# 34.3 - Função Exponencial: Avançado e Pegadinhas do ENEM

## 1. Intuição e Cenário Real

Uma população de peixes num lago não cresce para sempre: ao se aproximar da capacidade do ambiente, o crescimento desacelera. Um remédio no sangue também não desaparece de uma vez: a concentração cai cada vez mais devagar, rumo a um nível de fundo. Nos dois casos, é preciso somar uma constante ao modelo, e ela cria uma **assíntota horizontal**: um valor do qual a função se aproxima sem nunca atingi-lo em tempo finito.

Esta parte avançada junta três habilidades que o ENEM cobra ao mesmo tempo: montar o modelo a partir do texto, ler a assíntota e comparar crescimento linear com exponencial. A pergunta típica não é só calcular um valor: é decidir qual modelo descreve a tabela, quando uma meta é atingida, se ela é sequer possível e qual grandeza vence no longo prazo.

Guarde a frase que organiza tudo: na função afim, somamos sempre o mesmo tanto; na exponencial, multiplicamos sempre pelo mesmo fator. Quase toda pegadinha nasce de trocar soma por multiplicação ou de esquecer a constante que cria o teto ou o piso do modelo.

## 2. Fundamentos Básicos

A forma geral desta aula é $f(x) = a \cdot b^x + c$, com $a \neq 0$, $b > 0$ e $b \neq 1$. O número $b$ é o fator multiplicativo por unidade de $x$: crescer vinte por cento por período significa $b = 1{,}20$, e cair vinte por cento por período significa $b = 0{,}80$. A constante $c$ desloca o gráfico na vertical. Como $b^x$ é sempre positivo, o sinal de $a$ decide de que lado da assíntota o gráfico vive: se $a > 0$, então $f(x) > c$ para todo $x$; se $a < 0$, então $f(x) < c$ para todo $x$. A reta $y = c$ é a assíntota horizontal, e a imagem da função é um intervalo aberto num dos lados dela.

O valor inicial não é $a$, e sim $f(0) = a + c$, porque $b^0 = 1$. Ler $a$ como quantidade inicial quando existe o termo $+c$ é um dos erros mais frequentes: $a$ mede, com sinal, a distância inicial até a assíntota.

A monotonicidade depende de $a$ e de $b$ juntos. Com $a > 0$ e $b > 1$, a função cresce afastando-se da assíntota; com $a > 0$ e $0 < b < 1$, decresce aproximando-se dela por cima. Com $a < 0$ e $0 < b < 1$, cresce aproximando-se dela por baixo, como a população que tende à capacidade do lago; com $a < 0$ e $b > 1$, decresce afastando-se para baixo. Base menor que um só significa decrescimento quando $a$ é positivo.

O expoente conta períodos, não a unidade do relógio. Se uma grandeza dobra a cada três horas, o modelo é $N(t) = N_0 \cdot 2^{t/3}$, pois em $t$ horas cabem $t/3$ duplicações; se cai à metade a cada quatro horas, usa $(1/2)^{t/4}$. Trocar $t/3$ por $3t$ inverte o raciocínio.

## 3. Aprofundamento Técnico e Mecanismos

O primeiro mecanismo é **isolar a parte exponencial antes de resolver**: subtraia $c$, divida por $a$ e só então iguale as bases ou aplique logaritmo, pois logaritmo não separa soma. Antes da conta, confira se a meta está do lado certo da assíntota: com $a > 0$, nenhuma meta menor ou igual a $c$ é atingida; com $a < 0$, nenhuma meta maior ou igual a $c$. Essa checagem elimina alternativas impossíveis sem cálculo.

O segundo mecanismo é ler a **distância até a assíntota**: $f(x) - c = a \cdot b^x$ é a parte que multiplica pelo fator $b$ a cada período. Num resfriamento, é o excesso de temperatura sobre o ambiente que cai à metade, e não a temperatura total; num lago, é a folga até a capacidade que encolhe. Aplicar a metade sobre o valor total erra todos os valores seguintes.

O terceiro mecanismo é a **comparação entre linear e exponencial**. Em passos iguais de $x$, diferenças constantes indicam função afim e razões constantes indicam exponencial. Duas grandezas começam em cem: uma soma cinquenta por período (cem, cento e cinquenta, duzentos, duzentos e cinquenta); a outra multiplica por um e meio (cem, cento e cinquenta, duzentos e vinte e cinco, trezentos e trinta e sete e meio). Depois do empate inicial, a exponencial descola, porque seu acréscimo também cresce. No longo prazo, uma exponencial com $b > 1$ e $a > 0$ sempre ultrapassa qualquer função afim; no curto prazo, porém, a reta pode liderar, e o ENEM adora perguntar pelo intervalo inicial ou pelo instante da ultrapassagem.

![Diagrama de comparação entre crescimento linear e exponencial e de aproximação de uma assíntota horizontal](images/funcao-exponencial.webp)

O quarto mecanismo é converter taxas entre períodos. Dobrar a cada três horas não é crescer um terço por hora: o fator horário é a raiz cúbica de dois, cerca de $1{,}26$. E vinte por cento ao ano não vira dez por cento ao semestre, pois $1{,}10^2 = 1{,}21$, e não $1{,}20$. Taxas se compõem multiplicando fatores, nunca somando percentuais.

O quinto mecanismo é respeitar o domínio do contexto e o arredondamento. Tempo negativo ou quantidade fracionária de pessoas não fazem sentido no problema. Se a pergunta pede o primeiro instante em que uma meta é superada e a resposta exata cai entre dois inteiros, arredonda-se para cima; se pede por quanto tempo algo fica acima de um nível, o cuidado é o contrário.

As relações centrais desta aula são:

$$f(x) = a \cdot b^x + c, \qquad f(0) = a + c, \qquad \text{assíntota: } y = c$$

$$f(x) - c = a \cdot b^x \qquad \text{(a distância até a assíntota multiplica por } b \text{ a cada período)}$$

$$N(t) = N_0 \cdot 2^{t/T} \qquad \text{e} \qquad Q(t) = Q_0 \cdot \left(\frac{1}{2}\right)^{t/T}$$

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM cobra função exponencial em contextos de população, epidemias, juros compostos, decaimento radioativo, medicamentos, resfriamento e capacidade de um ambiente. A estratégia segura tem quatro passos: identifique o valor inicial e a assíntota, traduza a taxa para o fator $b$, monte o expoente contando períodos e só então resolva, conferindo a viabilidade da meta.

Uma pegadinha frequente afirma que a grandeza atinge a assíntota depois de tempo suficiente. Isso está errado no modelo: ela se aproxima cada vez mais, mas a distância até a assíntota, que multiplica por um fator positivo, nunca chega a zero em tempo finito. Metas iguais à assíntota ou do outro lado dela são impossíveis, e alternativas com esses valores devem ser descartadas de imediato.

Outra pegadinha troca o valor inicial pelo coeficiente $a$. Com o termo $+c$ presente, o valor em $x = 0$ é $a + c$, e $a$ sozinho é apenas a distância inicial até a assíntota. Quem monta a equação usando $a$ como quantidade inicial desloca todos os valores do problema.

Outra pegadinha envolve percentuais sucessivos: subir vinte por cento e depois cair vinte por cento não volta ao valor original, porque os fatores se multiplicam, $1{,}20 \cdot 0{,}80 = 0{,}96$, e o resultado final é quatro por cento menor. O mesmo vale para meia-vida: cair à metade duas vezes deixa um quarto do valor, e não zero, porque cada metade é metade do que restava.

Outra pegadinha está na comparação com o modelo linear: a exponencial nem sempre é maior no curto prazo, pois uma reta inclinada pode liderar por vários períodos; mas, com fator maior que um, ela sempre ultrapassa a reta no longo prazo. A pergunta decide se quer o comportamento inicial, o cruzamento ou o comportamento final.

Por fim, a pegadinha do sinal de $a$: base entre zero e um com $a$ negativo gera função crescente, como a população rumo à capacidade. Decidir só pela base erra o sentido do gráfico e a imagem. Nas inequações com $0 < b < 1$, o sentido da desigualdade entre os expoentes se inverte.

## 5. Exemplo Resolvido Passo a Passo

Um lago comporta no máximo mil peixes de certa espécie. Hoje há duzentos peixes, e a folga até a capacidade cai à metade a cada dois anos. Modele a população, calcule a população daqui a seis anos e determine em quanto tempo ela chega a novecentos e cinquenta peixes.

Passo um: identifique a assíntota e o valor inicial. A capacidade de mil peixes é o limite do modelo, logo $c = 1000$. O valor inicial é duzentos, portanto $a + c = 200$, o que dá $a = -800$. O sinal negativo confirma que a população vive abaixo da assíntota e sobe em direção a ela.

Passo dois: monte o fator e o expoente. A folga cai à metade a cada dois anos, então o fator por período de dois anos é $1/2$, e em $t$ anos cabem $t/2$ períodos. O modelo é $N(t) = 1000 - 800 \cdot (1/2)^{t/2}$.

Passo três: em seis anos, o expoente vale três, $(1/2)^3 = 1/8$, e a folga restante é $800/8 = 100$. Logo $N(6) = 900$ peixes. Quem cai à metade é a folga (oitocentos, quatrocentos, duzentos, cem), e não a população.

Passo quatro: ache o tempo para novecentos e cinquenta peixes, isolando a parte exponencial. De $1000 - 800 \cdot (1/2)^{t/2} = 950$, vem $800 \cdot (1/2)^{t/2} = 50$, ou seja, $(1/2)^{t/2} = 1/16 = (1/2)^4$. Igualando os expoentes, $t/2 = 4$ e $t = 8$ anos.

Passo cinco: confira a viabilidade. Novecentos e cinquenta está abaixo da assíntota de mil, logo a meta é atingível; mil exatos, ou mais, nunca seriam atingidos. Resposta: novecentos peixes em seis anos e meta atingida em oito anos.

Síntese para revisão ativa: o fator $b$ traduz a taxa, a constante $c$ é a assíntota, o valor inicial é $a + c$, a distância até a assíntota é quem multiplica pelo fator, e a exponencial vence a reta no longo prazo, mas pode perder no começo. Explique cada frase com um exemplo próprio.

## Pontos-chave

- Na forma $f(x) = a \cdot b^x + c$, a reta $y = c$ é a assíntota horizontal e o valor inicial é $f(0) = a + c$.
- A distância até a assíntota, $f(x) - c$, é a parte que multiplica pelo fator $b$ a cada período.
- Metas iguais à assíntota ou do outro lado dela nunca são atingidas em tempo finito; confira a viabilidade antes de calcular.
- Crescimento ou decrescimento depende de $a$ e de $b$ juntos: $a$ negativo com base entre zero e um gera função crescente.
- Diferenças constantes indicam modelo linear; razões constantes indicam modelo exponencial, que vence no longo prazo se $b > 1$.
- Percentuais e taxas se compõem multiplicando fatores: subir e cair vinte por cento deixa o valor quatro por cento menor.

## Fontes

- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson et al. Fundamentos de Matemática Elementar. São Paulo: Atual.
- LIMA, Elon Lages et al. A Matemática do Ensino Médio. Rio de Janeiro: Sociedade Brasileira de Matemática.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
