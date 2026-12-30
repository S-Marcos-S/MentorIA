# 8.3 - Aplicações de PA e PG (Avançado)

## 1. Intuição e Cenário Real

Dois planos começam com o mesmo valor, cem reais, e crescem por doze meses. No primeiro, entram vinte reais a mais a cada mês: cem, cento e vinte, cento e quarenta. No segundo, o valor aumenta vinte por cento a cada mês: cem, cento e vinte, cento e quarenta e quatro. No segundo mês os planos empatam, e é aí que mora a armadilha: quem olha só o começo conclui que crescem igual. No décimo segundo mês, o primeiro plano vale trezentos e vinte reais, enquanto o segundo já passou de setecentos e quarenta. Somar sempre o mesmo valor e multiplicar sempre pelo mesmo fator parecem parecidos no início, mas produzem futuros completamente diferentes.

Essa é a essência das aplicações de progressão aritmética e progressão geométrica no ENEM. A prova quase nunca escreve os nomes PA e PG no enunciado. Ela fala de produção que aumenta a mesma quantidade por mês, de bactérias que dobram, de luz que perde uma fração da intensidade a cada metro, de mensagem que é copiada e colada, de juros, de fileiras, de quadrados cada vez menores. O primeiro trabalho é traduzir a história: o acréscimo é constante em valor absoluto ou constante em proporção? O segundo trabalho é decidir o que foi pedido: o valor num instante, que é um termo, ou o acumulado até ali, que é uma soma. Confundir essas duas perguntas é a pegadinha mais lucrativa para a banca, porque a conta sai certa e a resposta sai errada.

Nesta aula avançada, o foco é aplicar PA e PG com precisão: reconhecer o modelo escondido, escolher entre termo e soma, lidar com índices deslocados, limiares, soma infinita e sequências que misturam as duas ideias.

## 2. Fundamentos Básicos

Na **progressão aritmética**, cada termo nasce somando a razão $r$ ao anterior, e o termo geral é $a_n=a_1+(n-1)r$. A soma dos $n$ primeiros termos é $S_n=\frac{n(a_1+a_n)}{2}$, ou seja, a quantidade de termos multiplicada pela média entre o primeiro e o último. Na **progressão geométrica**, cada termo nasce multiplicando o anterior pela razão $q$, o termo geral é $a_n=a_1\cdot q^{n-1}$ e a soma finita, para $q$ diferente de um, é $S_n=a_1\cdot\frac{q^n-1}{q-1}$. Quando a razão da PG está entre menos um e um, a soma de infinitos termos converge para $S_{\infty}=\frac{a_1}{1-q}$.

O teste de reconhecimento é mecânico e deve virar reflexo. Diante de três valores consecutivos da história, calcule as diferenças e os quocientes. Diferença constante indica PA; quociente constante indica PG. Aumento de dez por cento ao mês é PG de razão um vírgula dez, porque cada mês multiplica o valor anterior por esse fator. Aumento de dez reais ao mês é PA de razão dez. Aumento de dez por cento do valor inicial, todo mês, também é PA, porque o acréscimo em reais é sempre o mesmo, calculado sobre uma base fixa.

Outro fundamento é separar **termo** de **soma** antes de qualquer conta. Perguntar quanto a empresa produziu em dezembro é pedir um termo. Perguntar quanto produziu no ano inteiro é pedir uma soma. Perguntar quantas figuras há na última etapa da mensagem é termo; quantas figuras a mensagem enviada contém no total, somando as etapas, é soma.

## 3. Aprofundamento Técnico e Mecanismos

O primeiro mecanismo é **contar aplicações da razão, não termos**. Numa PG de bactérias que dobram a cada três horas, doze horas significam quatro duplicações, e a população inicial é multiplicada por $2^4$, não por $2^5$. O expoente conta quantas vezes a razão foi aplicada. Se o enunciado chama o instante inicial de etapa zero, o valor inicial é $a_0$ e, depois de $n$ aplicações, o valor é $a_0\cdot q^n$; se chama de primeira etapa, o expoente vira $n-1$. As duas escritas estão certas, mas misturá-las gera exatamente um fator $q$ de erro, que costuma ser uma das alternativas.

![Gráfico comparando uma progressão aritmética, que cresce em linha reta somando sempre o mesmo valor, com uma progressão geométrica, que acelera multiplicando sempre pelo mesmo fator](images/pa-vs-pg-aplicacoes.webp)

O segundo mecanismo é o **limiar**: a partir de quando o valor passa de certo limite, ou em quanto tempo cai abaixo dele. Em PA, o limiar vira inequação linear em $n$. Em PG, vira inequação exponencial, resolvida comparando potências ou testando valores inteiros de $n$, que no ENEM costuma ser o caminho mais rápido e seguro. Ao testar, confira sempre o termo anterior ao encontrado: a resposta é o primeiro inteiro que satisfaz a condição, e a alternativa vizinha corresponde a quem parou um passo antes ou depois.

O terceiro mecanismo é a **soma infinita com contexto físico**. Uma bola cai de doze metros e, a cada quique, sobe três quartos da altura anterior. As alturas de subida formam uma PG de primeiro termo nove e razão três quartos, cuja soma infinita é trinta e seis. Mas a distância total percorrida conta a descida inicial mais cada subida e cada descida seguinte, ou seja, doze mais duas vezes trinta e seis, totalizando oitenta e quatro metros. A pegadinha aqui é dupla: esquecer de dobrar os trechos repetidos e esquecer a queda inicial.

O quarto mecanismo trata de **modelos mistos e comparação**. Juros simples geram PA, porque o juro de cada mês é calculado sobre o capital inicial; juros compostos geram PG, porque o juro incide sobre o montante acumulado. Há também sequências definidas por recorrência, como dobrar e somar um a cada etapa, que não são PA nem PG, embora o termo somado de um forme uma PG. E há problemas em que uma PA e uma PG partem juntas e a pergunta é quando uma ultrapassa a outra: a solução é montar as duas listas lado a lado até a virada, sem tentar igualar fórmulas de naturezas diferentes. Em três termos desconhecidos em PG, a escrita simétrica $a/q$, $a$ e $aq$ faz o produto entregar o termo central de imediato, assim como a escrita simétrica da PA entrega o centro pela soma.

As relações centrais desta aula são:

$$a_n=a_1+(n-1)r\qquad\text{e}\qquad S_n=\frac{n(a_1+a_n)}{2}\quad\text{(PA)}$$

$$a_n=a_1\cdot q^{n-1}\qquad\text{e}\qquad S_n=a_1\cdot\frac{q^n-1}{q-1}\quad\text{(PG)}$$

$$S_{\infty}=\frac{a_1}{1-q}\quad\text{para }-1<q<1$$

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM cobra aplicações de PA e PG em produção industrial, treinamento esportivo, crescimento de bactérias, intensidade de luz, mensagem copiada, figuras geométricas encaixadas, juros, prestações, empilhamento de latas e escalas musicais. A primeira pegadinha é **trocar termo por soma**: calcular o valor do último mês quando o pedido era o total do período, ou somar tudo quando o pedido era só a última etapa. A segunda é o **índice deslocado**: contar a etapa inicial como se já tivesse sofrido um aumento, gerando um fator a mais na PG ou uma razão a mais na PA.

A terceira pegadinha é a **base da porcentagem**. Crescer dez por cento sobre o valor do mês anterior é PG; crescer dez por cento do valor inicial é PA; perder um terço do que restou é PG de razão dois terços, e não uma subtração fixa. A quarta é aplicar a fórmula da soma infinita fora das condições: ela só vale com razão entre menos um e um, e o primeiro termo da soma é o primeiro termo somado, que nem sempre é o valor inicial da história, como no exemplo da bola. A quinta é a **unidade do passo**: dobrar a cada três horas não é dobrar a cada hora, e aumentar a cada semana não é aumentar a cada dia; converta o tempo total para a quantidade de aplicações antes de montar a potência.

O ritual de defesa é curto: traduza a história para diferença ou quociente constante, marque qual é o termo inicial e quantas aplicações houve, decida entre termo e soma e teste o resultado num passo pequeno, contando na mão os dois primeiros valores.

## 5. Exemplo Resolvido Passo a Passo

Uma cultura tem duzentas bactérias no instante inicial e dobra de quantidade a cada três horas. Outra cultura, no mesmo instante, tem mil e oitocentas bactérias e aumenta trezentas bactérias a cada três horas. Determine a quantidade de cada cultura após doze horas, o instante em que a primeira ultrapassa a segunda e o total de bactérias da segunda cultura somando as contagens feitas de três em três horas, do instante inicial até doze horas, inclusive.

Passo um: traduza os modelos. A primeira cultura é uma PG de valor inicial duzentos e razão dois, aplicada a cada três horas. A segunda é uma PA de valor inicial mil e oitocentas e razão trezentos por período. Doze horas correspondem a quatro aplicações, não a doze e não a cinco.

Passo dois: calcule os valores após doze horas. A primeira cultura vale $200\cdot2^4=200\cdot16=3200$ bactérias. A segunda vale $1800+4\cdot300=3000$ bactérias.

Passo três: encontre a virada montando as listas por período. No instante inicial, duzentas contra mil e oitocentas. Após três horas, quatrocentas contra duas mil e cem. Após seis horas, oitocentas contra duas mil e quatrocentas. Após nove horas, mil e seiscentas contra duas mil e setecentas. Após doze horas, três mil e duzentas contra três mil. Logo, a primeira cultura ultrapassa a segunda pela primeira vez na contagem de doze horas.

Passo quatro: some as contagens da segunda cultura. São cinco contagens, nos instantes zero, três, seis, nove e doze horas, formando a PA de termos mil e oitocentas, duas mil e cem, duas mil e quatrocentas, duas mil e setecentas e três mil. A soma é $S_5=\frac{5(1800+3000)}{2}=12000$. Note a contagem inclusiva: quatro aplicações geram cinco contagens, e esquecer a inicial é o erro clássico. O problema misturou os quatro movimentos da aula: traduzir, contar aplicações, comparar modelos e distinguir termo de soma.

## Pontos-chave

- Diferença constante é PA; quociente constante é PG. Teste com três valores consecutivos da história.
- Porcentagem sobre a base que muda gera PG; porcentagem sobre base fixa gera PA.
- Termo é o valor num instante; soma é o acumulado. Sublinhe o pedido final antes de calcular.
- O expoente da PG e o fator $n-1$ da PA contam aplicações da razão, não termos.
- Limiar em PG resolve-se testando potências inteiras e conferindo o passo anterior.
- Decair vinte por cento por etapa é multiplicar por zero vírgula oito a cada etapa.
- Soma infinita exige razão entre menos um e um e atenção a qual é o primeiro termo somado.
- Lado, perímetro e área de figuras encaixadas podem seguir PGs de razões diferentes.

## Fontes

- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson et al. Fundamentos de Matemática Elementar. São Paulo: Atual.
- LIMA, Elon Lages et al. A Matemática do Ensino Médio. Rio de Janeiro: Sociedade Brasileira de Matemática.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
