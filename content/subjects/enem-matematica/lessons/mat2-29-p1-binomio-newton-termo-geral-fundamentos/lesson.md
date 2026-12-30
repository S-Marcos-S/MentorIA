# 29.1 - Binômio de Newton: Termo Geral (Fundamentos)

## 1. Intuição e Cenário Real

Qual é o quarto termo do desenvolvimento de $(x+2)^5$? Desenvolver tudo para responder a uma pergunta sobre um único termo é desperdício, e com expoente cinquenta seria impossível. O **termo geral** é a fórmula que entrega qualquer termo isolado do desenvolvimento, diretamente, sem calcular os vizinhos. É a ferramenta mais cobrada deste assunto em provas.

A ideia é simples: no desenvolvimento de $(a+b)^n$, cada termo é determinado por um índice $p$, que conta quantas vezes o segundo termo $b$ foi escolhido. Conhecido $p$, o termo inteiro está determinado: coeficiente binomial, expoentes e potências dos números. Nesta parte, fixamos a fórmula, a relação entre posição do termo e índice, e o cálculo de termos e coeficientes específicos.

![Diagrama da fórmula do termo geral com a relação entre posição e índice e um exemplo calculado](images/termo-geral.svg)

## 2. Fundamentos Básicos

O termo geral do desenvolvimento de $(a+b)^n$ é:

$$T_{p+1} = \binom{n}{p} a^{n-p} b^p, \qquad p = 0, 1, 2, \ldots, n.$$

O detalhe que mais confunde é o deslocamento de índice: o termo de **posição** $p+1$ usa o índice $p$. O primeiro termo corresponde a $p=0$, o segundo a $p=1$, o quarto a $p=3$, e o último, de posição $n+1$, a $p=n$. Quem usa $p$ igual à posição erra todos os termos pedidos por posição. A regra de bolso é: posição pedida menos um é o $p$ da fórmula.

Cada parte da fórmula tem significado. O binomial $\binom{n}{p}$ conta as escolhas do $b$; o expoente de $a$ é $n-p$; o expoente de $b$ é $p$. A soma dos expoentes continua sendo $n$, o que serve de conferência imediata: se os expoentes do termo calculado não somam $n$, houve erro.

Quando os termos do binômio têm coeficientes, eles entram com suas potências: em $(2x+3)^5$, o termo geral é $T_{p+1} = \binom{5}{p}(2x)^{5-p}3^p$. O coeficiente final do termo reúne três fatores, e esquecer qualquer um deles é o erro clássico. Quando há subtração, $b$ é negativo e seu sinal entra na potência: em $(x-2)^5$, $T_{p+1} = \binom{5}{p}x^{5-p}(-2)^p$, com sinais alternados conforme $p$.

## 3. Aprofundamento Técnico e Mecanismos

Vamos calcular o quarto termo de $(x+2)^5$. Posição quatro significa $p=3$. Então $T_4 = \binom{5}{3}x^{5-3}2^3 = 10 \cdot x^2 \cdot 8 = 80x^2$. Conferindo os expoentes: $x$ aparece com expoente dois, e o $2$ constante com expoente três; dois mais três é cinco, o expoente do binômio. Correto.

Outro pedido frequente é o coeficiente de uma potência específica. Em $(x+3)^6$, qual é o coeficiente de $x^4$? O expoente de $x$ no termo geral é $6-p$, e queremos $6-p=4$, ou seja, $p=2$. O termo é $\binom{6}{2}x^4 3^2 = 15 \cdot 9 x^4 = 135x^4$, e o coeficiente pedido é $135$. Repare no método: primeiro igualar o expoente para descobrir $p$, depois calcular o termo. Esse roteiro em dois passos resolve a maioria das questões do tema.

Também é possível pedir o termo que contém certa potência da segunda variável, ou o termo em $x^k y^m$ num binômio de duas variáveis. Em $(x+y)^8$, o termo em $x^5y^3$ corresponde a $p=3$, pois o expoente de $y$ é o próprio $p$, e vale $\binom{8}{3}x^5y^3 = 56x^5y^3$. Se os expoentes pedidos não somarem $n$, o termo simplesmente não existe no desenvolvimento: não há termo em $x^5y^4$ em $(x+y)^8$, porque cinco mais quatro é nove.

Vale ainda distinguir **termo** de **coeficiente do termo**. O termo é a parcela completa, como $80x^2$; o coeficiente é só o número, $80$. Questões que pedem um e o aluno entrega o outro são comuns, e a leitura atenta do enunciado evita a perda.

## 4. Como o ENEM Cobra e Pegadinhas

O termo geral aparece em pedidos de termo específico, coeficiente de certa potência e, nas partes seguintes, termo independente e termo central. O ENEM pode disfarçar o pedido em contextos de probabilidade, mas a estrutura algébrica é sempre a mesma: descobrir $p$ e aplicar a fórmula.

As pegadinhas são bem conhecidas. Primeira: usar $p$ igual à posição, sem subtrair um. Segunda: esquecer a potência do coeficiente numérico, calculando só o binomial. Terceira: errar o sinal quando o segundo termo é negativo, especialmente com $p$ ímpar. Quarta: trocar os papéis de $a$ e $b$, elevando cada um ao expoente do outro; a conferência da soma dos expoentes e a lembrança de que o expoente de $b$ é o próprio $p$ protegem contra isso.

Quinta pegadinha: quando o binômio é $(ax+b)^n$, o expoente de $x$ é $n-p$, mas o coeficiente carrega $a^{n-p}$. Quem trata $ax$ como se fosse só $x$ perde o fator $a^{n-p}$. Sexta: pedir um termo que não existe, com expoente fora do alcance; a resposta correta pode ser que o coeficiente é zero, e insistir em achar um $p$ fracionário ou fora do intervalo de zero a $n$ é sinal de leitura errada.

## 5. Exemplo Resolvido Passo a Passo

Determine o quinto termo do desenvolvimento de $(2x-1)^7$ e o coeficiente de $x^4$ nesse desenvolvimento.

Passo um: quinto termo significa posição cinco, logo $p=4$. O termo geral é $T_{p+1} = \binom{7}{p}(2x)^{7-p}(-1)^p$. Com $p=4$: $T_5 = \binom{7}{4}(2x)^3(-1)^4 = 35 \cdot 8x^3 \cdot 1 = 280x^3$.

Passo dois: o coeficiente de $x^4$ exige expoente de $x$ igual a quatro, ou seja, $7-p=4$ e $p=3$. O termo correspondente é $T_4 = \binom{7}{3}(2x)^4(-1)^3 = 35 \cdot 16x^4 \cdot (-1) = -560x^4$. Portanto, o coeficiente de $x^4$ é $-560$.

Repare que os dois pedidos usaram caminhos diferentes para achar $p$: pela posição, subtraindo um; pelo expoente, igualando $n-p$ ao expoente desejado. Dominar esses dois caminhos, e conferir sinais e potências dos coeficientes, é o núcleo desta parte.

## 6. Conexões e Treino Guiado

O termo geral também organiza desenvolvimentos em que os dois termos são mais complicados que monômios simples. Em $(x^2+2x)^4$, por exemplo, o termo geral é $\binom{4}{p}(x^2)^{4-p}(2x)^p = \binom{4}{p}2^p x^{8-p}$, e os expoentes de $x$ descem de oito até quatro, sem nunca chegar a zero. Reconhecer que não há termo constante nem termos de grau baixo nesse desenvolvimento é uma leitura que o termo geral entrega imediatamente, sem expandir nada.

Outra conexão importante é com progressões: os expoentes dos termos formam uma progressão aritmética, e os coeficientes binomiais crescem e decrescem de forma simétrica. Quando os coeficientes internos são diferentes, o coeficiente final de cada termo mistura as duas estruturas, e é por isso que a sequência de coeficientes finais não é simétrica nem monótona necessariamente. Observar essa mistura ajuda a prever onde estão os termos grandes antes de calcular.

Para treinar, monte uma tabela mental de verificação com três colunas: posição, valor de $p$ e expoentes resultantes. Em qualquer questão, preencha primeiro a linha do termo pedido e só depois calcule o coeficiente. Esse hábito separa a parte conceitual, que é achar $p$, da parte aritmética, que é multiplicar binomial e potências. A maioria dos erros em prova nasce de misturar as duas etapas e perder o controle de qual número é posição, qual é índice e qual é expoente.

Por fim, vale registrar o termo geral na forma que alguns livros usam, com índice $k$ contando a partir de um: $T_k = \binom{n}{k-1}a^{n-k+1}b^{k-1}$. É exatamente a mesma fórmula com outra letra. Reconhecer as duas notações evita estranhamento ao consultar fontes diferentes e reforça que o deslocamento de um entre posição e índice é estrutural, não um capricho de notação.

Como exercício de fechamento, determine o sétimo termo de $(x-3)^9$. A posição sete pede $p=6$, e o termo é $\binom{9}{6}x^{3}(-3)^6 = 84 \cdot 729x^3 = 61236x^3$. Repare que o sinal é positivo porque $p$ é par, mesmo havendo subtração no binômio, e que o expoente de $x$ é três porque nove menos seis é três. Esses três controles, posição, sinal e expoente, são exatamente os pontos em que as questões deste nível costumam derrubar quem calcula com pressa.

## Pontos-chave

- Termo geral: $T_{p+1} = \binom{n}{p}a^{n-p}b^p$, com $p$ de $0$ a $n$.
- Posição do termo é $p+1$: para achar $p$ pela posição, subtraia um.
- Para achar $p$ pelo expoente de $a$, iguale $n-p$ ao expoente pedido; o expoente de $b$ é o próprio $p$.
- Coeficientes internos entram com potências; sinal negativo alterna conforme $p$.
- Termo é a parcela completa; coeficiente é só o número. Expoentes que não somam $n$ indicam termo inexistente.

## Fontes

- MORGADO, Augusto César; CARVALHO, João Bosco Pitombeira; CARVALHO, Paulo Cezar Pinto; FERNANDEZ, Pedro. Análise Combinatória e Probabilidade. Rio de Janeiro: SBM.
- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
