# 2.1 - Noções Primitivas de Geometria Plana (Fundamentos)

## 1. Intuição e Cenário Real

Uma marca de lápis bem apontado sobre o papel, um fio bem esticado entre dois pregos e o tampo de uma mesa: essas três imagens do cotidiano sugerem os três entes com que a geometria começa. A marca sugere o **ponto**, o fio esticado sugere a **reta** e o tampo sugere o **plano**. Nenhuma das imagens é o ente geométrico em si, porque a marca tem tamanho, o fio tem espessura e o tampo tem bordas, mas elas apontam para a ideia que queremos idealizar.

Toda a geometria plana, dos triângulos aos círculos, é construída a partir desses três entes e das relações entre eles. Quando dizemos que três pontos formam um triângulo, que uma reta tangencia uma circunferência ou que duas retas são paralelas, estamos usando a linguagem que nasce aqui. Dominar as noções primitivas é dominar o vocabulário de tudo o que vem depois, inclusive das questões de geometria do ENEM, que pressupõem esse vocabulário sem explicá-lo.

Nesta parte, entendemos por que ponto, reta e plano não são definidos, aprendemos a notação correta de cada um, os postulados de existência e de determinação e as primeiras noções derivadas: pontos colineares e coplanares, semirreta e segmento de reta.

![Diagrama com um plano, uma reta que o atravessa e dois pontos marcados sobre ela](images/primitivas.svg)

## 2. Fundamentos Básicos

Definir é explicar um conceito com conceitos anteriores. Se tentássemos definir tudo, cairíamos num círculo ou numa regressão sem fim: ponto seria definido com reta, reta com ponto, e assim por diante. A saída da geometria é aceitar alguns conceitos **sem definição**, chamados de **noções primitivas** ou entes primitivos: o ponto, a reta e o plano. Eles são compreendidos intuitivamente, pelas imagens do cotidiano, e tudo o mais é definido a partir deles. Segmento, ângulo, triângulo e circunferência, por exemplo, são definições construídas sobre essa base.

O **ponto** é adimensional: não tem comprimento, largura nem espessura, apenas indica uma posição. É representado por uma letra latina maiúscula, como $A$, $B$ ou $P$. A **reta** é unidimensional e infinita nos dois sentidos: não tem começo nem fim, e qualquer desenho dela é apenas um pedaço. É representada por uma letra latina minúscula, como $r$ ou $s$, ou pelos dois pontos que a determinam. O **plano** é bidimensional e infinito em todas as direções, como uma folha sem bordas; é representado por uma letra grega minúscula, como $\alpha$ ou $\beta$. A geometria plana estuda as figuras cujos pontos estão todos num mesmo plano.

As relações básicas são de pertinência e de inclusão. Um ponto pertence ou não pertence a uma reta ou a um plano, e escrevemos $A \in r$ ou $A \notin r$. Uma reta está contida ou não está contida num plano, e escrevemos $r \subset \alpha$. Trocar esses símbolos é um erro clássico: pertinência liga ponto a reta ou plano, enquanto inclusão liga reta a plano, porque a reta é um conjunto de pontos.

## 3. Aprofundamento Técnico e Mecanismos

Sobre os entes primitivos aceitamos, sem demonstração, algumas afirmações chamadas **postulados** ou axiomas. O **postulado da existência** garante que há infinitos pontos numa reta e também fora dela, e infinitos pontos num plano. Sem ele, nada garantiria que a reta desenhada tem pontos além dos marcados. Dele decorre que por um ponto passam infinitas retas: basta girar uma reta em torno do ponto como uma agulha de relógio.

O **postulado da determinação da reta** afirma que dois pontos distintos determinam uma única reta que passa por eles. É por isso que uma régua apoiada em dois pontos não balança e que a reta $AB$ é a mesma que a reta $BA$. Já o **postulado da determinação do plano** afirma que três pontos não colineares determinam um único plano. É o princípio do tripé: três pernas apoiam uma mesa sem balançar, enquanto uma quarta perna pode ficar fora do plano das outras três. Pontos que pertencem a uma mesma reta são **colineares**; pontos que pertencem a um mesmo plano são **coplanares**. Quaisquer dois pontos são sempre colineares, e quaisquer três são sempre coplanares, mas quatro pontos podem não ser coplanares.

Da reta nascem duas figuras derivadas essenciais. Um ponto $O$ sobre uma reta a divide em duas **semirretas** de origem $O$, que se prolongam infinitamente num só sentido; a semirreta de origem $A$ que passa por $B$ é indicada por $\overrightarrow{AB}$, e note que $\overrightarrow{AB}$ e $\overrightarrow{BA}$ são semirretas diferentes. Dados dois pontos distintos $A$ e $B$, o **segmento de reta** $\overline{AB}$ é formado por $A$, $B$ e todos os pontos entre eles: é a parte finita da reta, com extremos bem definidos, e seu comprimento é a distância entre $A$ e $B$.

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM, as noções primitivas raramente aparecem pelo nome, mas sustentam tudo: mapas e escalas usam a ideia de plano, trajetórias e alinhamentos usam a reta, e posições usam o ponto. Questões de geometria espacial cobram, por exemplo, que três pontos não colineares determinam um plano, ao falar de apoios, prateleiras e estruturas que não balançam. Quem domina o vocabulário lê o enunciado sem tropeçar.

As pegadinhas são de linguagem e de conceito. A primeira é achar que o desenho é a figura: a reta desenhada termina na borda do papel, mas a reta geométrica não termina. A segunda é confundir reta, semirreta e segmento, que diferem por terem zero, um ou dois extremos. A terceira é trocar pertinência por inclusão, escrevendo que um ponto está contido numa reta. A quarta é supor que três pontos quaisquer determinam um plano, esquecendo que, se forem colineares, infinitos planos passam por eles, como as páginas de um livro em torno da lombada.

Também aparece a contagem de retas determinadas por pontos: com pontos em posição geral, cada par define uma reta, mas pontos colineares fazem vários pares definirem a mesma reta, reduzindo a contagem. Guardar os postulados com as palavras exatas, em especial o **única** da determinação e o **não colineares** do plano, evita quase todos esses erros.

Vale notar como as definições seguintes se apoiam nessa base sem circularidade. O ângulo é definido por duas semirretas de mesma origem; o triângulo, por três pontos não colineares e os segmentos que os ligam; a circunferência, pelo conjunto dos pontos de um plano a uma distância fixa de um centro. Cada definição nova usa apenas entes primitivos e conceitos já definidos, como tijolos assentados sobre o alicerce. Quando uma definição parece confusa, quase sempre o problema está em não identificar quais entes primitivos a sustentam.

Também é importante separar a figura geométrica de sua representação. O ponto desenhado tem área, a reta desenhada tem espessura e o plano desenhado tem bordas, mas nenhum desses defeitos pertence ao ente ideal. A geometria raciocina sobre o ideal e usa o desenho apenas como apoio visual. Por isso, medir com régua um desenho para concluir uma igualdade não é demonstração: a igualdade precisa decorrer dos dados e dos postulados, não da precisão do traço.

## 5. Exemplo Resolvido Passo a Passo

Considere cinco pontos de um plano, dos quais exatamente três são colineares, sobre uma reta $r$, e os outros dois estão fora dela, sem nenhum outro alinhamento. Quantas retas distintas são determinadas por esses pontos?

Passo um: cada par de pontos distintos determina uma reta. O total de pares entre cinco pontos é $\dfrac{5 \cdot 4}{2} = 10$. Passo dois: os três pontos colineares formam $\dfrac{3 \cdot 2}{2} = 3$ pares, mas todos determinam a mesma reta $r$, ou seja, contam como uma só em vez de três, um excesso de dois. Passo três: o número de retas distintas é $10 - 2 = 8$.

Repare no papel do postulado da determinação: é ele que garante que cada par define exatamente uma reta, e é a colinearidade que faz pares diferentes coincidirem na mesma reta. Esse raciocínio de contar pares e descontar repetições reaparece em combinatória e em problemas de alinhamento de postes, árvores e estrelas.

Como fechamento do tópico, vale montar um quadro de revisão com os três entes primitivos, suas notações, os postulados e as figuras derivadas, e relê-lo antes de avançar. A geometria que vem a seguir, triângulos, quadriláteros, circunferências e áreas, usa esse vocabulário em todas as páginas, e qualquer fragilidade aqui reaparece como dificuldade de leitura depois. Revisar a base com calma é o investimento de maior retorno no estudo da geometria plana.

Nesta parte, o foco foi a base: entes primitivos, notação e postulados de existência e determinação.

## Pontos-chave

- Ponto, reta e plano são noções primitivas: aceitos sem definição, compreendidos intuitivamente.
- Notação: ponto com maiúscula latina, reta com minúscula latina, plano com minúscula grega.
- Postulado da existência: infinitos pontos na reta, fora dela e no plano.
- Determinação: dois pontos distintos definem uma única reta; três não colineares, um único plano.
- Colineares estão numa mesma reta; coplanares, num mesmo plano. Semirreta tem origem; segmento tem dois extremos.

## Fontes

- DOLCE, Osvaldo; POMPEU, José Nicolau. Fundamentos de Matemática Elementar, volume 9: Geometria Plana. São Paulo: Atual.
- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
