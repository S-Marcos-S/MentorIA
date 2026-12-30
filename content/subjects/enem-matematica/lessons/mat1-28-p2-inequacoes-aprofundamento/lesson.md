# 28.2 - Inequações do Primeiro e Segundo Grau: Aprofundamento e Aplicações

## 1. Intuição e Cenário Real

Uma empresa só lucra em uma faixa de produção: vende pouco e o custo fixo engole o resultado; vende demais e o desconto para escoar o estoque corrói a margem. Entre esses dois extremos, o lucro é positivo. Um projétil lançado para cima fica acima de certa altura apenas durante um intervalo de tempo. Uma raiz quadrada só existe quando o radicando não é negativo. Nos três casos, a pergunta não é "para qual valor a expressão vale zero?", e sim "para quais valores ela é positiva, negativa ou nula?". Essa é a pergunta que a **inequação quadrática** responde, e a resposta quase nunca é um número isolado: é um intervalo, uma união de intervalos, o conjunto vazio ou a reta real inteira.

Na parte anterior, as inequações do primeiro grau foram resolvidas isolando a incógnita, porque a reta associada troca de sinal uma única vez. Com a parábola, isolar o $x$ não funciona: a expressão $ax^2+bx+c$ mistura $x^2$ e $x$, e tentar tirar raiz quadrada dos dois lados perde metade da solução. O caminho correto é outro: transformar a inequação em um **estudo do sinal** da função quadrática associada. Quem domina esse estudo resolve de uma vez a inequação, o domínio de raízes e logaritmos e as condições de existência que aparecem em toda a matemática do ensino médio.

## 2. Fundamentos Básicos

Toda inequação do segundo grau pode ser escrita comparando uma expressão quadrática com zero:

$$ax^2+bx+c>0, \qquad ax^2+bx+c<0, \qquad ax^2+bx+c\geq 0, \qquad ax^2+bx+c\leq 0,$$

com $a\neq 0$. Se a inequação vier em outra forma, como $x^2+6\geq 5x$, o primeiro passo é passar todos os termos para um único lado, obtendo $x^2-5x+6\geq 0$. Só depois disso faz sentido falar em sinal, porque é a comparação com zero que separa a região positiva da negativa.

Associada à inequação está a função $f(x)=ax^2+bx+c$, cujo gráfico é uma parábola. Resolver a inequação é descobrir onde essa parábola está acima do eixo $x$ (onde $f(x)>0$), abaixo dele (onde $f(x)<0$) ou sobre ele (onde $f(x)=0$, isto é, nas raízes). Três informações determinam esse desenho: o **sinal de $a$**, que dá a concavidade (para cima se $a>0$, para baixo se $a<0$); o **discriminante** $\Delta=b^2-4ac$, que diz quantas vezes a parábola toca o eixo $x$; e as **raízes**, quando existem, que marcam as fronteiras entre as regiões de sinal.

O caso mais comum é $\Delta>0$, com duas raízes reais distintas $x_1<x_2$. A parábola cruza o eixo duas vezes, e o sinal se organiza em três trechos. Com concavidade para cima ($a>0$), a função é **positiva fora das raízes** e **negativa entre elas**: $f(x)>0$ para $x<x_1$ ou $x>x_2$, e $f(x)<0$ para $x_1<x<x_2$. Com concavidade para baixo ($a<0$), inverte tudo: positiva entre as raízes, negativa fora delas. Uma frase resume o caso $a>0$: "fora, o sinal de $a$; entre, o sinal contrário". Nas pontas da reta, longe das raízes, quem manda é o termo $ax^2$, por isso o sinal externo coincide com o sinal de $a$.

Falta decidir se as raízes entram na solução. Nas desigualdades estritas ($>$ e $<$), não entram, pois nelas $f(x)=0$, que não é maior nem menor que zero: na reta numérica, marca-se bolinha aberta. Nas desigualdades não estritas ($\geq$ e $\leq$), as raízes entram, com bolinha fechada. Esse detalhe, aparentemente pequeno, é o que separa alternativas muito parecidas nas provas.

Um cuidado algébrico atravessa todo o tema: multiplicar ou dividir uma inequação por número negativo **inverte** o sentido da desigualdade. Assim, $-x^2+7x-10>0$ equivale, multiplicando por $-1$, a $x^2-7x+10<0$. Muita gente prefere fazer essa troca logo no início para trabalhar sempre com $a>0$ e aplicar a regra "fora positivo, entre negativo" sem inversões mentais. É uma estratégia legítima, desde que a inversão do sinal não seja esquecida.

## 3. Aprofundamento Técnico e Mecanismos

O estudo completo do sinal combina o sinal de $a$ com os três casos do discriminante, gerando seis configurações possíveis. A tabela resume o comportamento de $f(x)=ax^2+bx+c$ em cada uma delas.

| Concavidade | Discriminante | Sinal de $f(x)$ |
| --- | --- | --- |
| $a>0$ | $\Delta>0$ | Positiva fora das raízes, negativa entre elas |
| $a>0$ | $\Delta=0$ | Positiva para todo $x$ diferente da raiz dupla, zero nela |
| $a>0$ | $\Delta<0$ | Positiva para todo $x$ real |
| $a<0$ | $\Delta>0$ | Positiva entre as raízes, negativa fora delas |
| $a<0$ | $\Delta=0$ | Negativa para todo $x$ diferente da raiz dupla, zero nela |
| $a<0$ | $\Delta<0$ | Negativa para todo $x$ real |

![Os três casos do discriminante no estudo do sinal da parábola](images/inequacoes.webp)

O caso $\Delta=0$ merece atenção porque a parábola apenas **toca** o eixo $x$ no vértice, sem atravessá-lo. A função pode ser escrita como um quadrado perfeito multiplicado por $a$, por exemplo $x^2-6x+9=(x-3)^2$. Como um quadrado nunca é negativo, $f(x)\geq 0$ para todo $x$, com igualdade apenas em $x=3$. Consequências práticas: $x^2-6x+9\leq 0$ tem solução única $x=3$; $x^2-6x+9<0$ não tem solução alguma; $x^2-6x+9>0$ vale para todo $x\neq 3$. O sinal **não troca** ao passar pela raiz dupla, ao contrário do que acontece nas raízes simples do caso $\Delta>0$.

No caso $\Delta<0$, a parábola nem toca o eixo: ela fica inteiramente acima dele, se $a>0$, ou inteiramente abaixo, se $a<0$. A função tem, portanto, **sinal constante**, igual ao sinal de $a$, para todo $x$ real. É aqui que nascem as soluções extremas: $x^2+2x+5>0$ vale para todo real, pois $\Delta=4-20=-16<0$ e $a=1>0$, logo o conjunto solução é $\mathbb{R}$; já $x^2+2x+5<0$ tem conjunto solução vazio, $\emptyset$. Concluir "sem raízes, sem solução" é um erro clássico: a ausência de raízes significa apenas que o sinal nunca muda, e ele pode ser justamente o sinal procurado.

A forma fatorada torna o mecanismo transparente. Quando $\Delta\geq 0$, vale $f(x)=a(x-x_1)(x-x_2)$, e o sinal de $f$ é o produto dos sinais de cada fator. Entre as raízes, os fatores $(x-x_1)$ e $(x-x_2)$ têm sinais opostos, e o produto é negativo; fora delas, têm o mesmo sinal, e o produto é positivo. Multiplicar por $a$ mantém ou inverte esse resultado conforme o sinal de $a$. Essa leitura é a porta de entrada para as **inequações-produto** e **inequações-quociente**, em que cada fator ganha uma linha no quadro de sinais e o sinal final é o produto dos sinais linha a linha. No quociente, há um cuidado extra: o denominador nunca pode ser zero, então a raiz do denominador fica fora da solução mesmo em desigualdades não estritas.

Duas extensões aparecem com frequência. A primeira é a **inequação simultânea**, como $0<x^2-5x+6<2$, que se desdobra em duas inequações resolvidas separadamente, com a solução final dada pela **interseção** dos dois conjuntos. A segunda é a discussão com **parâmetro**: para que $x^2-2x+m$ seja positiva para todo $x$ real, é preciso concavidade para cima e nenhum toque no eixo, ou seja, $\Delta=4-4m<0$, o que dá $m>1$. Se a exigência fosse $f(x)\geq 0$ para todo $x$, bastaria $\Delta\leq 0$, isto é, $m\geq 1$, pois tocar o eixo é permitido. A diferença entre $\Delta<0$ e $\Delta\leq 0$ é exatamente a diferença entre $>$ e $\geq$.

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM, a inequação quadrática raramente aparece "pura". Ela surge disfarçada de condição: o lucro precisa ser positivo, a altura precisa superar um obstáculo, a área precisa caber em um limite, o radicando ou o logaritmando precisa existir. O trabalho é traduzir a condição para uma desigualdade, resolver pelo estudo do sinal e, por fim, **filtrar a solução pelo contexto**: tempo não é negativo, quantidade de peças é inteira, comprimento é positivo. Uma solução matemática como $2<x<8$ pode virar, no contexto, os inteiros $3,4,5,6,7$, e é esse conjunto que a alternativa correta apresenta.

As pegadinhas mais recorrentes são bem conhecidas. A primeira é tentar isolar o $x$ tirando raiz quadrada: de $x^2>9$ concluir apenas $x>3$, esquecendo o trecho $x<-3$. A segunda é dividir os dois lados por uma expressão que contém $x$ sem conhecer o sinal dela, o que pode inverter a desigualdade ou eliminar soluções. A terceira é multiplicar por $-1$ e esquecer de inverter o sinal. A quarta é incluir as raízes em desigualdade estrita, ou excluí-las na não estrita. A quinta é, diante de $\Delta<0$, responder conjunto vazio sem olhar o sinal de $a$ e o sentido da desigualdade. A sexta é trocar "entre" e "fora" ao ler a concavidade: com $a<0$, a região positiva é a de dentro, e quem aplica a regra do $a>0$ sem pensar entrega exatamente o complementar da resposta.

Um antídoto simples contra quase todas elas é o **teste de um valor**: escolhido um número de cada trecho candidato, substitui-se na inequação original e confere-se se a sentença é verdadeira. Testar $x=0$, quando ele pertence a algum trecho, costuma ser a conta mais rápida da prova e denuncia na hora uma troca de "entre" por "fora".

## 5. Exemplo Resolvido Passo a Passo

Uma pequena fábrica modela o lucro diário, em milhares de reais, por $L(x)=-x^2+7x-10$, em que $x$ é a quantidade produzida, em centenas de peças. Para quais produções o lucro é positivo?

Passo um: a condição é $L(x)>0$, ou seja, $-x^2+7x-10>0$. O coeficiente $a=-1$ é negativo, então a parábola tem concavidade para baixo e a região positiva, se existir, fica entre as raízes.

Passo dois: as raízes de $-x^2+7x-10=0$ vêm de $\Delta=49-40=9$ e da fórmula $x=\dfrac{-7\pm 3}{-2}$, que dá $x_1=2$ e $x_2=5$.

Passo três: com concavidade para baixo, $L(x)>0$ entre as raízes. Como a desigualdade é estrita, as raízes ficam de fora: a solução é $2<x<5$, isto é, produzir mais de $200$ e menos de $500$ peças por dia. Nos extremos, o lucro é exatamente zero; fora da faixa, há prejuízo.

Passo quatro, a conferência: para $x=3$, $L(3)=-9+21-10=2>0$, como previsto. Para $x=6$, $L(6)=-36+42-10=-4<0$, também como previsto. Se a pergunta fosse pelas produções inteiras de centenas com lucro positivo, a resposta contextual seria $x=3$ ou $x=4$.

Síntese para revisão ativa: inequação quadrática é estudo do sinal da parábola. Fora das raízes, o sinal é o de $a$; entre elas, o contrário. Raiz dupla não troca o sinal. Sem raízes reais, o sinal é constante e igual ao de $a$. Desigualdade estrita exclui as raízes; a não estrita inclui. Explique cada frase com um exemplo próprio; onde a explicação travar, volte à seção correspondente.

## Pontos-chave

- Resolver $ax^2+bx+c$ comparado a zero é estudar o sinal da parábola associada: acima do eixo $x$, positiva; abaixo, negativa.
- Com $\Delta>0$ e $a>0$, a função é positiva fora das raízes e negativa entre elas; com $a<0$, o contrário.
- Com $\Delta=0$, a parábola toca o eixo na raiz dupla e o sinal não troca: vale o sinal de $a$ dos dois lados.
- Com $\Delta<0$, não há raízes reais e o sinal é constante, igual ao sinal de $a$; a solução pode ser $\mathbb{R}$ ou $\emptyset$.
- Nas desigualdades estritas as raízes ficam fora da solução; nas não estritas, entram.
- Multiplicar por número negativo inverte a desigualdade, e a solução final deve ser filtrada pelo contexto do problema.

## Fontes

- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson et al. Fundamentos de Matemática Elementar. São Paulo: Atual.
- FERRETTO, Professor. Inequações do 2º Grau. Blog do Professor Ferretto. Disponível em: https://blog.professorferretto.com.br/matematica/funcao-quadratica/inequacoes-do-2-grau/
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
