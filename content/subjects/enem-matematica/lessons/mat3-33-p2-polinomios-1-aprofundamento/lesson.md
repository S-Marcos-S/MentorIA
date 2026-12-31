# 33.2 - Polinômios 1 (Aprofundamento)

## 1. Intuição e Cenário Real

Se a receita de uma loja é $R(x)=50x$ e o custo é $C(x)=2x^2+10x+300$, o lucro é a diferença $L(x)=R(x)-C(x)$, um polinômio obtido operando outros dois. Somar, subtrair e multiplicar polinômios é o que permite combinar modelos: área de um retângulo de lados $(x+3)$ e $(x-1)$, volume de uma caixa de dimensões polinomiais, lucro como receita menos custo.

![Multiplicação de polinômios termo a termo](images/polinomios-1-aprofundamento.svg)

As operações seguem as regras da álgebra que já conhecemos, com uma disciplina extra: só se somam termos semelhantes, de mesmo grau, e na multiplicação cada termo de um fator multiplica cada termo do outro. O grau do resultado também obedece a regras precisas, que permitem prever a forma da resposta antes de calcular.

Fechamos com o caminho inverso, a fatoração: escrever o polinômio como produto de fatores mais simples. Fatorar é a chave que abre as equações polinomiais, pois um produto é zero exatamente quando algum fator é zero.


## 2. Fundamentos Básicos

Na adição e na subtração, somam-se os coeficientes dos termos de mesmo grau. Com $P(x)=3x^2-2x+5$ e $Q(x)=x^2+4x-1$, temos $P+Q=4x^2+2x+4$ e $P-Q=2x^2-6x+6$. Na subtração, o sinal de todos os termos do segundo polinômio se inverte, erro clássico de quem troca só o primeiro sinal. O grau da soma é no máximo o maior dos graus, podendo cair se os termos dominantes se cancelarem.

Multiplicar por um número multiplica cada coeficiente: $3P(x)=9x^2-6x+15$ se $P$ é o polinômio acima. Na multiplicação de polinômios, aplica-se a distributiva: $(x+2)(x^2-3x+4)=x^3-3x^2+4x+2x^2-6x+8=x^3-x^2-2x+8$. Organizar por graus decrescentes e somar os semelhantes no fim mantém a conta sob controle.

O grau do produto é a soma dos graus, sem exceção para polinômios não nulos, e o coeficiente dominante do produto é o produto dos coeficientes dominantes. Assim, o produto de um polinômio de grau $3$ por um de grau $2$ tem grau $5$, e seu termo independente é o produto dos termos independentes. Essas previsões conferem a conta e detectam termos esquecidos.

Os produtos notáveis são multiplicações frequentes com resultado memorizado: $(a+b)^2=a^2+2ab+b^2$, $(a-b)^2=a^2-2ab+b^2$, $(a+b)(a-b)=a^2-b^2$ e $(a+b)^3=a^3+3a^2b+3ab^2+b^3$. Usá-los nos dois sentidos, expandir e fatorar, economiza tempo e evita o erro de esquecer o termo do meio no quadrado da soma.

Um aprofundamento natural é a potência de polinômio e o binômio de Newton: $(x+1)^n$ se expande com coeficientes binomiais, e a soma desses coeficientes é $2^n$, como confirma $P(1)$. Reconhecer expansões binomiais evita multiplicar fator a fator em potências altas e conecta polinômios com análise combinatória, outro bloco frequente da prova.


[[interactive:int-1]]

## 3. Aprofundamento Técnico e Mecanismos

Fatorar começa pelo fator comum: $6x^3-9x^2+3x=3x(2x^2-3x+1)$, extraindo o maior divisor comum dos coeficientes e a menor potência de $x$. Depois vêm o agrupamento, como em $x^3+x^2-4x-4=x^2(x+1)-4(x+1)=(x+1)(x^2-4)$, e a diferença de quadrados, que ainda fatora $x^2-4=(x-2)(x+2)$. A fatoração completa de um polinômio de grau $n$ em fatores lineares reais só existe quando todas as raízes são reais.

O trinômio do segundo grau se fatora pelas raízes: $ax^2+bx+c=a(x-r_1)(x-r_2)$, onde $r_1$ e $r_2$ são as raízes. Assim, $x^2-5x+6=(x-2)(x-3)$ e $2x^2-8x+6=2(x-1)(x-3)$. Reconhecer soma e produto das raízes acelera a fatoração de trinômios com raízes inteiras, sem passar pela fórmula de Bhaskara.

Identidades com parâmetros combinam operações e comparação de coeficientes. Se $(x+a)(x+b)=x^2+7x+12$ para todo $x$, expandindo obtemos $a+b=7$ e $ab=12$, logo $\{a,b\}=\{3,4\}$. O mesmo método determina coeficientes desconhecidos em decomposições e frações parciais, sempre igualando grau a grau depois de expandir.

Também vale registrar o efeito das operações sobre valores numéricos: $(P+Q)(a)=P(a)+Q(a)$ e $(P\cdot Q)(a)=P(a)Q(a)$. Em particular, se $r$ é raiz de $P$, é raiz de qualquer múltiplo $P\cdot Q$, e as raízes de um produto são a união das raízes dos fatores. É essa propriedade que transforma fatoração em método de resolução de equações.

Também vale o método dos coeficientes a determinar em identidades mais ricas: escrever um polinômio como combinação de outros, por exemplo $x^2+3x+5=A(x-1)^2+B(x-1)+C$, expandindo e comparando graus. Esse deslocamento de base aparece em problemas de resto e de valor numérico perto de um ponto, preparando técnicas de divisão que vêm a seguir.

Na fatoração, a ordem segura é: fator comum, diferença de quadrados, trinômio pelas raízes, agrupamento e, por fim, verificar se algum fator ainda fatora. Parar cedo é o erro mais comum; a fatoração completa sobre os reais só termina quando restam fatores lineares e quadráticos sem raízes reais.

Um aprofundamento das operações é o comportamento de graus em composições: substituir um polinômio em outro multiplica os graus, de modo que $P(Q(x))$ tem grau igual ao produto dos graus de $P$ e $Q$. Essa previsão ajuda a conferir expansões de $(x^2+1)^3$ ou de $P(x+1)$, em que o grau final e o coeficiente dominante são conhecidos antes da conta.


[[interactive:int-2]]

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM, as operações aparecem dentro de modelos: lucro como diferença, área como produto, volume como produto de três dimensões lineares. A questão pede o polinômio resultante, seu grau, um coeficiente ou o valor numérico depois da operação. Montar a expressão com parênteses corretos antes de expandir é o passo que evita a maioria dos erros.

As pegadinhas: esquecer de inverter todos os sinais na subtração; multiplicar só os termos correspondentes em vez de aplicar a distributiva completa; afirmar que o grau da soma é sempre o maior grau, ignorando cancelamentos; e fatorar parcialmente, parando no fator comum quando ainda há diferença de quadrados dentro dos parênteses.

Outra armadilha é o quadrado da soma sem o termo do meio: $(x+3)^2=x^2+6x+9$, e não $x^2+9$. Em questões de área e de identidade, esse termo esquecido é exatamente o distrator construído para quem expande de cabeça e sem método.

Por fim, operações com modelos pedem atenção às unidades e ao domínio: área polinomial negativa fora do intervalo físico não tem significado, e lucro polinomial só vale para quantidades não negativas. A álgebra entrega a expressão; o contexto decide onde ela pode ser usada, e a resposta final deve respeitar essa fronteira.

Também vale a técnica de avaliar operações sem expandir: o valor de $(P\cdot Q)(a)$ e de $(P+Q)(a)$ sai dos valores de $P$ e $Q$ em $a$, e o termo independente de qualquer produto sai dos termos independentes. Em questões que pedem só um coeficiente ou um valor, expandir tudo é desperdício e fonte de erro.


## 5. Exemplo Resolvido Passo a Passo

Uma caixa aberta é feita de uma folha retangular de lados $(x+6)$ e $(x+4)$, cortando quadrados de lado $2$ nos cantos e dobrando as abas. Qual é o polinômio do volume e seu valor para $x=5$? Passo um: após os cortes, a base mede $(x+6-4)$ por $(x+4-4)$, ou seja, $(x+2)$ por $x$, e a altura é $2$. O volume é $V(x)=2\cdot x\cdot(x+2)=2x^2+4x$.

Passo dois: para $x=5$, $V(5)=2\cdot25+20=70$ unidades de volume. Conferindo pela geometria: base de $7$ por $5$ e altura $2$ dão $7\cdot5\cdot2=70$. O grau dois do volume faz sentido, pois a altura é constante e a base é produto de dois fatores lineares; prever o grau antes de expandir confirma o modelo.

Um fechamento útil das operações é pensar em polinômios como objetos que podem ser somados, multiplicados e fatorados com as mesmas leis dos números inteiros: comutatividade, associatividade e distributividade valem integralmente, e os polinômios de grau um fazem o papel dos números primos na fatoração. Essa analogia com a aritmética explica por que fatoração, divisibilidade e resto se comportam de maneira tão familiar e previsível em todo o bloco.

Registrar essas analogias não é enfeite teórico: é o que permite transferir intuições da aritmética, como máximo divisor comum e fatoração em primos, para o mundo dos polinômios com segurança.

Essa transferência de intuições também orienta a escolha do método: diante de uma expressão nova, perguntar pelo fator comum, pelo grau e pelos termos extremos costuma revelar a estrutura antes de qualquer expansão longa e cansativa.


[[interactive:int-3]]

## Pontos-chave

- Soma e subtração juntam termos semelhantes; na subtração, todos os sinais do segundo polinômio invertem.
- Produto usa a distributiva completa; o grau do produto é a soma dos graus dos fatores.
- O grau da soma é no máximo o maior grau, e pode cair por cancelamento dos termos dominantes.
- Fatorar é o caminho inverso: fator comum, agrupamento, diferença de quadrados e raízes do trinômio.
- Raízes de um produto são a união das raízes dos fatores, base da resolução de equações.

## Fontes

- IEZZI, Gelson et al. Fundamentos de Matemática Elementar. São Paulo: Atual.
- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
