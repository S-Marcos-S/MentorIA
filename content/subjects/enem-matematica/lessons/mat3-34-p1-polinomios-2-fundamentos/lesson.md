# 34.1 - Polinômios 2 (Fundamentos)

## 1. Intuição e Cenário Real

Dividir $17$ por $5$ é escrever $17=5\cdot3+2$: quociente $3$, resto $2$, menor que o divisor. A divisão de polinômios copia essa estrutura: dados $P$ e um divisor $D$ não nulo, existem um quociente $Q$ e um resto $R$ com $P=D\cdot Q+R$ e grau de $R$ menor que o grau de $D$, ou $R$ nulo. É a divisão euclidiana, e ela é única.

![Divisão de polinômios pelo método da chave](images/polinomios-2-fundamentos.svg)

Essa identidade é a ferramenta que liga divisão, resto e raízes. Se o resto é zero, $D$ é fator de $P$; se o divisor é $x-a$, o resto é simplesmente $P(a)$, e a divisão vira um teste de raiz. Quase tudo o que faremos com equações polinomiais passa por essa porta.

Nesta parte, aprendemos o método da chave, a previsão dos graus de quociente e resto, e os dois teoremas que resumem a teoria: o teorema do resto e o teorema de D'Alembert.


## 2. Fundamentos Básicos

Na identidade $P=D\cdot Q+R$, os graus se relacionam de forma rígida: se o grau de $P$ é maior ou igual ao de $D$, o grau de $Q$ é a diferença dos graus, e o grau de $R$ é menor que o de $D$. Se o grau de $P$ é menor que o de $D$, o quociente é zero e o resto é o próprio $P$. Prever esses graus antes de dividir é um controle de qualidade da conta, como já fazíamos no produto.

O método da chave imita a divisão de números: divide-se o termo dominante do dividendo pelo termo dominante do divisor, obtendo o primeiro termo do quociente; multiplica-se esse termo pelo divisor inteiro e subtrai-se do dividendo; repete-se com o resultado até que o grau do resto parcial fique menor que o do divisor. Escrever os polinômios completos, com zeros nos graus ausentes, mantém as colunas alinhadas.

O teorema do resto afirma que o resto da divisão de $P(x)$ por $x-a$ é $P(a)$. A prova é uma linha: de $P(x)=(x-a)Q(x)+R$, substituindo $x=a$, obtemos $P(a)=R$, pois o resto é constante. Para o divisor $ax+b$, o resto é $P\left(-\frac{b}{a}\right)$, o valor de $P$ na raiz do divisor. Calcular resto vira, portanto, calcular um valor numérico.

O teorema de D'Alembert é o caso particular decisivo: $P$ é divisível por $x-a$ se, e somente se, $P(a)=0$, isto é, se $a$ é raiz de $P$. Divisibilidade, resto zero, raiz e fator $(x-a)$ são quatro maneiras de dizer a mesma coisa, e a prova explora essa equivalência em todas as direções.

Um aprofundamento importante é a divisão por divisor de grau maior com resto não constante em problemas de parâmetro: impor que o resto seja um valor dado, ou que a divisão seja exata, gera equações nos parâmetros ao comparar coeficientes da identidade $P=D\cdot Q+R$. O método é sempre o mesmo: escrever a identidade com coeficientes desconhecidos e igualar grau a grau.


[[interactive:int-1]]

## 3. Aprofundamento Técnico e Mecanismos

Quando o divisor tem grau dois ou mais, o resto tem grau menor que o dele e pode ser um polinômio, não só um número. Dividir por um quadrático deixa resto da forma $mx+n$, e determinar $m$ e $n$ a partir de condições, como valores de $P$ em dois pontos, é um problema clássico: se $P(x)=(x-1)(x-2)Q(x)+mx+n$, avaliar em $x=1$ e $x=2$ entrega duas equações para $m$ e $n$ sem conhecer $Q$.

A unicidade da divisão garante que quociente e resto não dependem do método: chave, Briot-Ruffini ou comparação de coeficientes chegam ao mesmo resultado. A comparação de coeficientes é útil quando os graus são pequenos: supor $Q$ e $R$ com coeficientes desconhecidos, expandir $D\cdot Q+R$ e igualar a $P$ grau a grau resolve o problema por um sistema linear.

Também é importante distinguir divisível de quociente inteiro: coeficientes podem ser fracionários sem problema, pois trabalhamos com coeficientes reais. Dividir $x^2+1$ por $2x+1$, por exemplo, produz quociente $\frac{1}{2}x-\frac{1}{4}$ e resto $\frac{5}{4}$. O que a teoria exige é apenas a identidade e a condição sobre o grau do resto.

Por fim, a divisão organiza a fatoração: cada raiz encontrada fornece um fator linear e um quociente de grau menor, cujas raízes são as restantes. Repetir o processo é o método de redução de grau que resolverá as equações de grau três e quatro nas próximas aulas.

Também vale registrar a divisão de polinômios como ferramenta de simplificação de frações algébricas: $\frac{P(x)}{D(x)}=Q(x)+\frac{R(x)}{D(x)}$, separando a parte polinomial da fração própria. Essa decomposição aparece em problemas de comportamento para $x$ grande e prepara o estudo de funções racionais, em que o quociente descreve a assíntota polinomial.

Na prática da chave, o erro mais custoso é o sinal na subtração de cada etapa: subtrair o produto termo a termo exige inverter todos os sinais, como na subtração de polinômios. Escrever a linha subtraída entre parênteses, ou somar o oposto explicitamente, reduz drasticamente esse tipo de deslize em divisões longas.

Um problema clássico é o resto da divisão por um binômio com parâmetro no dividendo: impor resto igual a um valor dado gera uma equação linear no parâmetro ao avaliar $P$ na raiz do divisor. É a aplicação mais direta do teorema do resto e costuma valer a questão inteira para quem faz a tradução correta logo na leitura do enunciado.


[[interactive:int-2]]

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM, a divisão de polinômios aparece pedindo resto, quociente, um coeficiente determinado por divisibilidade ou o valor de um parâmetro para que $x-a$ seja fator. A leitura vencedora é traduzir a condição: resto da divisão por $x-a$ é $P(a)$; divisível por $x-a$ é $P(a)=0$. Com essa tradução, a questão vira uma equação simples no parâmetro.

As pegadinhas: usar $P(a)$ quando o divisor é $x+a$, caso em que o resto é $P(-a)$; esquecer os coeficientes zero dos graus ausentes no método da chave; e afirmar que o resto tem sempre grau menor que o dividendo, quando a condição correta é grau menor que o divisor. Outra armadilha é parar a divisão cedo demais, com resto de grau ainda maior ou igual ao do divisor.

Também aparece o resto da divisão por um produto $(x-a)(x-b)$ disfarçado de sistema: avaliar $P$ em $a$ e em $b$ determina o resto linear. Quem tenta dividir de fato, sem conhecer $P$ por completo, trava; quem usa a identidade $P=D\cdot Q+R$ resolve com duas substituições.

Por fim, a conferência final de qualquer divisão é expandir $D\cdot Q+R$ e comparar com $P$. Essa verificação, que leva segundos em graus pequenos, detecta sinal trocado, termo esquecido e resto com grau errado antes da entrega, e deve virar hábito em toda questão de divisão.

Também se pede, com frequência, o quociente e o resto simultaneamente em divisões por quadráticos simples, resolvidos por comparação de coeficientes com resto $mx+n$. Escrever a identidade completa, com graus previstos para quociente e resto, organiza o sistema e evita o método da chave quando ele seria longo e sujeito a sinais.


## 5. Exemplo Resolvido Passo a Passo

Divida $P(x)=x^3-2x^2-5x+6$ por $D(x)=x-3$ e interprete o resultado. Passo um, pelo teorema do resto, o resto é $P(3)=27-18-15+6=0$. Logo $3$ é raiz de $P$ e $x-3$ é fator. Passo dois, pelo método da chave ou por comparação: $x^3-2x^2-5x+6=(x-3)(x^2+x-2)$, pois expandindo o produto obtemos $x^3+x^2-2x-3x^2-3x+6$, que confere.

Passo três: o quociente $x^2+x-2$ se fatora como $(x+2)(x-1)$, com raízes $-2$ e $1$. Portanto $P(x)=(x-3)(x+2)(x-1)$ e as raízes de $P$ são $3$, $-2$ e $1$. A divisão reduziu o grau e entregou a fatoração completa, exatamente o caminho que usaremos nas equações polinomiais.

Como síntese, a divisão euclidiana é a operação que conecta todas as outras: o resto mede o que falta para a divisibilidade, o quociente reduz o grau, e o teorema do resto traduz resto em valor numérico. Quem enxerga essa rede resolve problemas de resto, fator e raiz como variações de uma única identidade, em vez de decorar três teoremas separados sem relação entre si.


[[interactive:int-3]]

## Pontos-chave

- Divisão euclidiana: $P=D\cdot Q+R$, com grau de $R$ menor que o grau de $D$, e unicidade.
- Grau do quociente é a diferença dos graus de $P$ e $D$ quando o primeiro é maior.
- Teorema do resto: o resto da divisão por $x-a$ é $P(a)$; por $x+a$, é $P(-a)$.
- D'Alembert: $x-a$ divide $P$ se, e somente se, $a$ é raiz de $P$.
- Resto de divisão por quadrático é da forma $mx+n$, determinado avaliando $P$ nas raízes do divisor.

## Fontes

- IEZZI, Gelson et al. Fundamentos de Matemática Elementar. São Paulo: Atual.
- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
