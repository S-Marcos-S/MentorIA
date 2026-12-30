# 31.2 - Inequações: Aprofundamento e Aplicações

## 1. Intuição e Cenário Real

Até aqui, resolver uma inequação significava encontrar os valores de $x$ que tornam uma desigualdade verdadeira. Neste aprofundamento, a pergunta muda de figura em dois sentidos. No primeiro, aparece uma letra a mais, o **parâmetro**: em vez de perguntar para quais $x$ vale $x^2-4x+m>0$, pergunta-se para quais valores de $m$ essa desigualdade vale para **todo** $x$ real, sem exceção. No segundo, a inequação nem aparece escrita: ela se esconde dentro da pergunta "para quais valores de $x$ esta função existe?". É o **domínio** de uma função com raiz quadrada ou com logaritmo, e determiná-lo é, no fundo, resolver uma ou mais inequações.

Os dois temas se encontram em situações bem concretas. Um engenheiro que projeta uma estrutura quer uma margem de segurança que nunca fique negativa, qualquer que seja a carga: isso é uma condição sobre o parâmetro do modelo. Um modelo de crescimento com logaritmo só faz sentido enquanto o logaritmando for positivo: isso é uma condição sobre o domínio. Nos dois casos, quem manda é o estudo do sinal da parábola, agora usado com uma exigência a mais: o sinal precisa ser o mesmo na reta inteira, ou a expressão precisa respeitar uma fronteira estrita ou não estrita.

A boa notícia é que nenhuma ferramenta nova é necessária. Concavidade, discriminante e raízes continuam decidindo tudo. O que muda é a leitura: em vez de recortar um intervalo da reta, muitas vezes a resposta será uma condição sobre o parâmetro, ou a diferença sutil entre incluir e excluir um extremo do domínio.

## 2. Fundamentos Básicos

Comecemos pelo domínio. Uma função real só está definida onde todas as operações da sua fórmula podem ser executadas nos números reais. Três operações impõem restrições clássicas, e cada uma vira uma inequação ou uma exclusão:

| Operação na fórmula | Condição de existência | Tipo de fronteira |
| --- | --- | --- |
| Raiz de índice par, como $\sqrt{g(x)}$ | $g(x)\geq 0$ | Extremo incluído |
| Logaritmo, como $\log_a g(x)$ | $g(x)>0$ | Extremo excluído |
| Fração com denominador $h(x)$ | $h(x)\neq 0$ | Ponto excluído |

A diferença entre as duas primeiras linhas é o coração desta aula. A raiz quadrada aceita o zero, pois $\sqrt{0}=0$ existe; o logaritmo não aceita, pois não há expoente que produza zero a partir de uma base positiva. Assim, para a mesma expressão $x^2-5x+6$, cujas raízes são $2$ e $3$ e cuja parábola abre para cima, o domínio de $f(x)=\sqrt{x^2-5x+6}$ é dado por $x^2-5x+6\geq 0$, ou seja, $x\leq 2$ ou $x\geq 3$, com os extremos incluídos. Já o domínio de $g(x)=\log_2(x^2-5x+6)$ exige $x^2-5x+6>0$, ou seja, $x<2$ ou $x>3$, com os extremos de fora. Uma única troca de símbolo, de $\geq$ para $>$, muda a resposta, e é exatamente esse tipo de detalhe que separa alternativas em prova.

Quando a expressão dentro da raiz ou do logaritmo abre para baixo, o domínio vira um intervalo limitado. Para $f(x)=\sqrt{9-x^2}$, a condição $9-x^2\geq 0$ equivale a $x^2\leq 9$, isto é, $-3\leq x\leq 3$. Para $g(x)=\log(9-x^2)$, a condição estrita $9-x^2>0$ dá $-3<x<3$. Repare que aqui não se pode "tirar a raiz dos dois lados" sem pensar: de $x^2\leq 9$ conclui-se $-3\leq x\leq 3$, e não apenas $x\leq 3$, porque os valores negativos também têm quadrado pequeno.

Se a fórmula combina operações, todas as condições valem ao mesmo tempo, e o domínio é a **interseção** dos conjuntos obtidos. Em $f(x)=\dfrac{\ln(x-1)}{\sqrt{5-x}}$, o logaritmo exige $x-1>0$, ou seja, $x>1$; a raiz no denominador exige $5-x>0$, com desigualdade estrita, porque radicando zero anularia o denominador. Logo, $x<5$, e o domínio é $1<x<5$. Raiz no denominador é sempre condição estrita: esse é um dos pontos mais cobrados e mais errados.

## 3. Aprofundamento Técnico e Mecanismos

Passemos ao parâmetro. Dizer que uma função quadrática é positiva para todo $x$ real significa que a parábola inteira está acima do eixo $x$: concavidade para cima e nenhum toque no eixo. Traduzindo, são duas condições simultâneas sobre os coeficientes: $a>0$ e $\Delta<0$. Se a exigência for não negativa para todo $x$, o toque é permitido, e as condições viram $a>0$ e $\Delta\leq 0$. Para ser negativa para todo $x$, pede-se $a<0$ e $\Delta<0$; não positiva para todo $x$, $a<0$ e $\Delta\leq 0$. A tabela resume o mecanismo:

| Exigência para todo $x$ real | Concavidade | Discriminante |
| --- | --- | --- |
| $f(x)>0$ | $a>0$ | $\Delta<0$ |
| $f(x)\geq 0$ | $a>0$ | $\Delta\leq 0$ |
| $f(x)<0$ | $a<0$ | $\Delta<0$ |
| $f(x)\leq 0$ | $a<0$ | $\Delta\leq 0$ |

![Parábola sempre acima do eixo e domínios de raiz e de logaritmo na reta real](images/inequacoes-parametro-dominio.webp)

Exemplo direto: para quais $m$ vale $x^2-4x+m>0$ para todo $x$? Como $a=1>0$, resta impor $\Delta=16-4m<0$, o que dá $m>4$. Se a exigência fosse $\geq 0$, bastaria $m\geq 4$: com $m=4$, a expressão vira $(x-2)^2$, que toca o zero em $x=2$ sem ficar negativa. Outro exemplo: $-x^2+2x+m<0$ para todo $x$ exige $\Delta=4+4m<0$, pois $a=-1<0$ já está garantido, logo $m<-1$.

O caso delicado é quando o parâmetro está no coeficiente $a$, porque aí a própria natureza da expressão pode mudar. Considere $(k-1)x^2+2x+1>0$ para todo $x$ real. Se $k=1$, o termo quadrático some e sobra a função afim $2x+1$, que assume valores negativos; logo, $k=1$ está fora. Para $k\neq 1$, é preciso concavidade para cima, $k-1>0$, e $\Delta=4-4(k-1)<0$, ou seja, $k>2$. A resposta final é $k>2$, que já contém a condição $k>1$. Esquecer de testar o valor que anula o coeficiente $a$ é o erro clássico desse tipo de questão: quando o parâmetro multiplica $x^2$, o caso degenerado precisa ser examinado separadamente, pois a expressão pode deixar de ser quadrática.

Os dois temas se combinam numa pergunta elegante: para quais $m$ a função $f(x)=\sqrt{x^2-2x+m}$ está definida para todo $x$ real? É preciso $x^2-2x+m\geq 0$ para todo $x$, ou seja, $\Delta=4-4m\leq 0$, o que dá $m\geq 1$. Trocando a raiz pelo logaritmo, $g(x)=\log(x^2-2x+m)$ definida em toda a reta exige desigualdade estrita, $m>1$. Mais uma vez, a fronteira entre $\geq$ e $>$ decide a inclusão do valor extremo do parâmetro.

Há ainda a base do logaritmo quando ela contém a incógnita. Em $\log_x(5-x)$, por exemplo, valem três condições: logaritmando positivo, $5-x>0$; base positiva, $x>0$; e base diferente de um, $x\neq 1$. O domínio é $0<x<5$, com $x\neq 1$. Base igual a um é proibida porque $1$ elevado a qualquer expoente continua $1$, e o logaritmo deixaria de ser função.

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM, esses conteúdos aparecem de forma aplicada: um modelo com raiz ou logaritmo só é válido em certa faixa, e a questão pede essa faixa, o maior ou o menor valor permitido, ou a condição para o modelo funcionar sempre. A tradução é sempre a mesma: identificar a restrição, escrever a inequação correspondente, resolver pelo estudo do sinal e conferir os extremos um a um.

As pegadinhas mais frequentes formam uma lista curta e previsível. A primeira é tratar raiz e logaritmo com o mesmo símbolo: radicando aceita zero, logaritmando não. A segunda é esquecer que raiz no denominador impõe condição estrita, pois o denominador não pode se anular. A terceira é, no problema com parâmetro, impor só o discriminante e esquecer a concavidade: $\Delta<0$ com $a<0$ produz função sempre negativa, não sempre positiva. A quarta é usar $\Delta<0$ quando a exigência é $\geq 0$, excluindo indevidamente o valor do parâmetro que produz o quadrado perfeito. A quinta é não testar o valor que anula o coeficiente de $x^2$ quando o parâmetro está nele. A sexta é resolver $x^2\leq 9$ como $x\leq 3$, perdendo todo o trecho negativo. A sétima é somar condições de domínio em vez de intersectá-las: quando há raiz e logaritmo na mesma fórmula, o domínio é onde **todas** as condições valem juntas, nunca a união delas.

Um antídoto eficiente é o teste dos extremos: depois de obter o intervalo, substitua cada fronteira na fórmula original e verifique, com as próprias mãos, se a expressão existe naquele ponto. Esse teste de poucos segundos denuncia quase todas as trocas entre $>$ e $\geq$.

## 5. Exemplo Resolvido Passo a Passo

Determine o domínio de $f(x)=\sqrt{x^2-7x+10}+\log_2(x-1)$ e, em seguida, os valores de $m$ para os quais $h(x)=\sqrt{x^2-6x+m}$ está definida para todo $x$ real.

Passo um: liste as condições. A raiz exige $x^2-7x+10\geq 0$. O logaritmo exige $x-1>0$, isto é, $x>1$.

Passo dois: resolva a inequação quadrática. As raízes de $x^2-7x+10=0$ são $2$ e $5$, pois a soma é $7$ e o produto é $10$. Como $a=1>0$, a expressão é não negativa fora das raízes: $x\leq 2$ ou $x\geq 5$, com extremos incluídos por ser raiz.

Passo três: intersecte com $x>1$. O trecho $x\leq 2$ combinado com $x>1$ vira $1<x\leq 2$; o trecho $x\geq 5$ permanece. O domínio é $1<x\leq 2$ ou $x\geq 5$. Confira os extremos: em $x=1$, o logaritmo não existe, fora; em $x=2$, a raiz vale zero e o logaritmo vale $\log_2 1=0$, dentro; em $x=5$, a raiz vale zero e o logaritmo existe, dentro.

Passo quatro: para $h$ existir em toda a reta, é preciso $x^2-6x+m\geq 0$ para todo $x$. Com $a=1>0$, impõe-se $\Delta=36-4m\leq 0$, logo $m\geq 9$. Com $m=9$, o radicando é $(x-3)^2$, sempre não negativo, e $h(x)=|x-3|$, definida em toda a reta, o que confirma a inclusão do extremo.

Síntese para revisão ativa: domínio é inequação disfarçada, com $\geq$ para a raiz, $>$ para o logaritmo e condição estrita para raiz no denominador. Sinal constante em toda a reta pede concavidade certa e discriminante com o sinal certo, estrito ou não conforme a exigência. Explique, com exemplos próprios, por que $m=9$ entra no exemplo acima e por que $x=1$ fica fora do domínio; onde a explicação travar, volte à seção correspondente.

## Pontos-chave

- Domínio de função com raiz de índice par: radicando maior ou igual a zero, com extremo incluído.
- Domínio de função com logaritmo: logaritmando maior que zero, com extremo excluído; base positiva e diferente de um.
- Raiz no denominador impõe condição estrita, pois o denominador não pode ser zero.
- Várias restrições na mesma fórmula se combinam por interseção, nunca por união.
- Positiva para todo $x$ real: $a>0$ e $\Delta<0$; não negativa para todo $x$: $a>0$ e $\Delta\leq 0$, e o análogo com $a<0$ para sinal negativo.
- Se o parâmetro está no coeficiente de $x^2$, teste separadamente o valor que o anula, pois a expressão pode deixar de ser quadrática.

## Fontes

- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson et al. Fundamentos de Matemática Elementar. São Paulo: Atual.
- FERRETTO, Professor. Inequações do 2º Grau. Blog do Professor Ferretto. Disponível em: https://blog.professorferretto.com.br/matematica/funcao-quadratica/inequacoes-do-2-grau/
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
