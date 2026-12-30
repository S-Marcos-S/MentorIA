# 19.3 - Sistema Linear Homogêneo (Avançado)

## 1. Intuição e Cenário Real

O sistema homogêneo não vive isolado: ele é a peça que explica a estrutura de qualquer sistema linear. Dado um sistema completo $AX=B$, com $B$ não nulo, o **sistema homogêneo associado** é $AX=0$, com a mesma matriz de coeficientes e termos independentes zerados. A relação entre os dois é um dos resultados mais úteis da álgebra linear elementar.

Se $X_p$ é uma **solução particular** do sistema completo e $X_h$ é qualquer solução do homogêneo associado, então $X_p+X_h$ também resolve o sistema completo. Reciprocamente, a diferença entre duas soluções do completo resolve o homogêneo associado. Em resumo: a solução geral do completo é uma particular somada a todas as soluções do homogêneo.

Nesta parte, formalizamos essa estrutura, conectamos grau de liberdade ao teorema do posto-nulidade e aplicamos o homogêneo a problemas como balanceamento de equações químicas e condições sobre parâmetros.

Para fechar, observe como o tema se conecta com o que vem depois no curso. A pergunta sobre soluções não triviais de um homogêneo reaparece ao estudar dependência linear, autovalores e sistemas de equações diferenciais, sempre com a mesma estrutura: uma matriz, um segundo membro nulo e a busca por direções que a matriz anula. Quem domina agora a leitura por determinante, posto e grau de liberdade reconhece o mesmo problema em contextos novos, em vez de tratá-lo como assunto inédito. É esse reconhecimento que transforma um tópico de ensino médio em ferramenta duradoura de matemática aplicada e de ciência em geral.

![Diagrama escuro da estrutura avançada: solução particular somada a todas as soluções do homogêneo associado gera a solução geral do sistema completo](images/sistema-linear-homogeneo.svg)

## 2. Fundamentos Básicos

A demonstração da estrutura é curta e vale conhecer. Se $AX_p=B$ e $AX_h=0$, somando as igualdades, $A(X_p+X_h)=B+0=B$, logo a soma resolve o completo. Se $X_1$ e $X_2$ resolvem o completo, subtraindo, $A(X_1-X_2)=B-B=0$, logo a diferença resolve o homogêneo associado. Conclusão: fixada uma particular, todas as soluções do completo são obtidas somando as soluções do homogêneo, sem faltar nem sobrar nenhuma.

Isso explica a geometria da discussão: se o homogêneo associado só tem a trivial, o completo tem no máximo uma solução, o caso SPD quando ela existe. Se o homogêneo tem grau de liberdade um, o completo, quando possível, tem soluções sobre uma reta que não passa pela origem, deslocada pela solução particular: é o SPI com um parâmetro livre.

O **teorema do posto-nulidade** organiza as contas: para uma matriz com $n$ colunas, posto mais nulidade é igual a $n$, em que a **nulidade** é o grau de liberdade do homogêneo associado. É a mesma relação $p+(n-p)=n$, agora com nome próprio e leitura estrutural.

Vale aprofundar a leitura do posto-nulidade como um balanço de informação. Cada pivô corresponde a uma equação que realmente restringe as incógnitas, reduzindo a liberdade em uma unidade. Começamos com $n$ incógnitas livres em potencial; cada equação independente consome uma liberdade; o que sobra é a nulidade. Equações redundantes não consomem nada, porque repetem restrições já impostas. Essa contabilidade explica, sem conta alguma, por que mais incógnitas que equações garante liberdade positiva e por que o grau de liberdade nunca é negativo.

## 3. Aprofundamento Técnico e Mecanismos

Uma aplicação clássica é o **balanceamento de equações químicas**. Balancear é encontrar coeficientes inteiros positivos que igualem a quantidade de cada elemento dos dois lados da reação. Cada elemento gera uma equação linear homogênea nos coeficientes, pois tudo pode ser passado para um lado só, igualado a zero. Como há tipicamente mais coeficientes que elementos, o sistema homogêneo admite solução não trivial, e a solução geral, com um parâmetro livre, fornece os coeficientes a menos de um múltiplo comum, que se ajusta para obter os menores inteiros positivos.

Outra aplicação é a condição sobre parâmetro: pedir que o homogêneo admita solução não trivial é impor $D=0$ no caso quadrado, ou posto menor que $n$ no caso geral. Pedir que admita solução não trivial com alguma coordenada nula, ou com coordenadas em progressão, acrescenta equações ao sistema e muda a condição, exigindo discutir o sistema ampliado.

Também aparece a pergunta inversa: dado que certa ênupla é solução não trivial, o que se conclui sobre o parâmetro? Substituir a ênupla nas equações gera condições diretas sobre o parâmetro, geralmente mais simples que calcular o determinante inteiro.

Em resumo operacional: escalone, conte os pivôs, calcule o grau de liberdade e só então escreva a solução geral. Essa ordem evita parametrizar incógnita errada e deixa claro, antes da descrição, quantos parâmetros ela deve conter. Se a descrição final tiver número de parâmetros diferente do grau de liberdade calculado, há erro no caminho e a revisão deve começar pelo escalonamento, não pela resposta final.

## 4. Como o ENEM Cobra e Pegadinhas

As pegadinhas avançadas são estruturais. Primeira: somar duas soluções do sistema completo e esperar outra solução do completo; a soma resolve o sistema com o dobro do segundo membro, não o original. Quem soma bem é particular com homogênea. Segunda: concluir que o completo é SPI só porque o homogêneo associado tem soluções não triviais, esquecendo que o completo ainda pode ser SI por incompatibilidade dos termos independentes.

Terceira: no balanceamento, aceitar coeficientes fracionários ou negativos como resposta final, sem multiplicar pelo denominador comum e conferir a positividade. Quarta: impor $D=0$ quando o sistema não é quadrado, em vez de comparar posto e número de incógnitas. Quinta: tratar a nulidade como número de equações, quando ela é o grau de liberdade do homogêneo associado.

Por fim, cuidado com a solução particular: ela precisa resolver o completo exatamente. Uma particular errada desloca a reta inteira de soluções e contamina toda a descrição, mesmo com o homogêneo associado perfeito.

No balanceamento químico, a estrutura homogênea aparece com uma exigência extra: os coeficientes devem ser positivos, pois representam quantidades de substâncias. A solução geral pode conter direções com sinais misturados, e é o parâmetro livre que permite escolher o múltiplo que torna todos os coeficientes positivos e inteiros. Se nenhum múltiplo faz isso, a reação, como escrita, não é balanceável, o que também é uma informação química relevante, e não apenas um fracasso algébrico do método de balanceamento.

## 5. Exemplo Resolvido Passo a Passo

Descreva todas as soluções do sistema completo $x+y+z=4$ e $x-y=0$, usando o homogêneo associado.

Passo um: encontre uma solução particular. Tentando $z=0$, temos $x=y$ e $2x=4$, logo $x=y=2$: a particular é $X_p=(2,2,0)$, que de fato satisfaz $2+2+0=4$ e $2-2=0$.

Passo dois: resolva o homogêneo associado, $x+y+z=0$ e $x-y=0$. Como já sabemos, a solução geral é $(t,t,-2t)$, com grau de liberdade um: posto $2$, nulidade $1$, e $2+1=3$ incógnitas, como manda o posto-nulidade.

Passo três: some a particular com todas as soluções do homogêneo: a solução geral do completo é $(2+t,2+t,-2t)$, com $t$ real. Confira substituindo: $(2+t)+(2+t)+(-2t)=4$ e $(2+t)-(2+t)=0$, identidades em $t$. Geometricamente, é uma reta que não passa pela origem, paralela à reta de soluções do homogêneo, deslocada pelo ponto $(2,2,0)$.

## 6. Estratégia e Síntese

A estrutura completa fica assim: o homogêneo associado guarda as direções permitidas, a solução particular guarda a posição, e a soma das duas descreve todas as soluções do sistema completo. O posto-nulidade amarra as contagens, e aplicações como balanceamento químico mostram que sistemas homogêneos modelam problemas reais de conservação.

Com isso, o tópico se fecha: definição e solução trivial, critério do determinante, descrição por escalonamento e grau de liberdade, e a estrutura particular mais homogênea. É a base conceitual para matrizes invertíveis, espaços vetoriais e, no caminho do ENEM, para qualquer questão que pergunte quantas soluções um sistema pode ter e como elas se organizam.

Outra conexão importante é com matrizes invertíveis. Um sistema homogêneo quadrado só com a solução trivial equivale a dizer que a matriz dos coeficientes é invertível, e é exatamente essa a condição para o sistema completo correspondente ter solução única para qualquer segundo membro. Assim, discutir o homogêneo associado é, ao mesmo tempo, testar a invertibilidade da matriz e prever o comportamento de todos os sistemas completos com aquela matriz, qualquer que seja o lado direito das equações.

## Pontos-chave

- A solução geral do completo é uma solução particular somada a todas as soluções do homogêneo associado.
- A diferença entre duas soluções do completo resolve o homogêneo associado; a soma de duas do completo, não.
- Posto-nulidade: posto mais nulidade igual ao número de incógnitas, sendo a nulidade o grau de liberdade do homogêneo.
- Balanceamento químico é sistema homogêneo: coeficientes a menos de múltiplo, ajustados aos menores inteiros positivos.
- Homogêneo associado com não trivial não garante completo possível: o completo ainda pode ser SI.

## Fontes

- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson; HAZZAN, Samuel. Fundamentos de Matemática Elementar: Sequências, Matrizes, Determinantes e Sistemas. São Paulo: Atual.
- BOLDRINI, José Luiz et al. Álgebra Linear. São Paulo: Harbra.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
