# 1.3 - Estatística: Medidas de Tendência Central (Avançado)

## 1. Intuição e Cenário Real

Uma empresa anuncia que o salário médio dos funcionários é de três mil e oitocentos reais. Ao visitar o local, você descobre que nove pessoas recebem dois mil reais e apenas o diretor recebe vinte mil reais. A conta está certa: a soma é trinta e oito mil reais, dividida por dez pessoas. Mesmo assim, quase ninguém ganha perto da média anunciada. O valor típico da empresa é dois mil reais, e é a mediana, não a média, que conta essa história.

Esse é o coração da estatística avançada no ENEM: calcular média, mediana e moda costuma ser fácil; o difícil é perceber quando uma delas mente por omissão. Um valor muito afastado dos demais, chamado de **outlier** ou valor atípico, puxa a média na sua direção, mas quase não move a mediana e não altera a moda. Por isso, renda, preço de imóvel e tempo de espera costumam ser resumidos pela mediana, enquanto o tamanho de roupa mais vendido e o sabor mais pedido pedem a moda.

Há um segundo engano frequente: juntar dois grupos tirando a média das médias. Se uma turma de dez alunos tem média seis e outra de trinta tem média oito, a média geral não é sete, e sim sete e meio, porque a turma maior pesa mais. Nesta aula, você vai dominar essas armadilhas e a soma escondida atrás da média.

## 2. Fundamentos Básicos

A **média aritmética** de $n$ valores é a soma de todos eles dividida por $n$. Ela é o ponto de equilíbrio dos dados: os desvios positivos e negativos em relação a ela se cancelam. Dessa definição nasce a relação mais útil da aula: a soma total é a média multiplicada pela quantidade de valores. Quem guarda a soma resolve problemas de entrada, saída e valor faltante sem precisar conhecer cada dado.

Quando os valores têm importâncias diferentes, usa-se a **média ponderada**: multiplica-se cada valor pelo seu peso, somam-se os produtos e divide-se pela soma dos pesos, nunca pela quantidade de valores. Notas com pesos, frequências em tabela e tamanhos de grupos são, no fundo, a mesma ideia: cada valor entra na soma tantas vezes quanto o seu peso indica.

A **mediana** é o valor central depois de ordenar os dados. Com quantidade ímpar, é o termo do meio, na posição $(n+1)/2$. Com quantidade par, é a média dos dois termos centrais, nas posições $n/2$ e $n/2+1$. Em tabela de frequências, não se escreve a lista inteira: acumula-se a frequência até alcançar a posição central. A mediana divide o conjunto ordenado em duas metades e, por depender só da ordem, resiste aos outliers.

A **moda** é o valor de maior frequência. Um conjunto pode ser amodal, bimodal ou multimodal, conforme nenhum, dois ou vários valores empatem no topo. Em dados agrupados, fala-se em classe modal, sem inventar valor exato que a tabela não fornece. É a única das três medidas que faz sentido para variáveis qualitativas, como cor preferida.

## 3. Aprofundamento Técnico e Mecanismos

O primeiro mecanismo é a **média de médias**, que só funciona ponderando pelos tamanhos dos grupos. Se um grupo tem $n_1$ elementos com média $\bar{x}_1$ e outro tem $n_2$ elementos com média $\bar{x}_2$, as somas são $n_1\bar{x}_1$ e $n_2\bar{x}_2$. A média geral é a soma total dividida pela quantidade total. Tirar a média simples das duas médias só acerta quando os grupos têm o mesmo tamanho. O mesmo raciocínio vale para percentuais de grupos diferentes, médias de escolas de uma rede e consumo médio de cidades com populações distintas: o denominador manda.

O segundo mecanismo é medir o **efeito de um outlier**. Trocar um valor $a$ por um valor muito maior aumenta a soma exatamente pela diferença, e a média sobe essa diferença dividida por $n$. Em conjuntos pequenos, um único valor extremo desloca a média de forma brutal; em conjuntos grandes, o efeito se dilui. Já a mediana só muda se o valor alterado atravessar o centro da lista ordenada, e mesmo assim muda pouco. Quando a média fica bem acima da mediana, a distribuição tem uma cauda longa à direita, como na renda; quando fica bem abaixo, a cauda está à esquerda. Em distribuição simétrica, média e mediana coincidem ou ficam muito próximas.

![Gráfico de pontos de salários com nove valores em dois mil reais e um outlier em vinte mil, mostrando a média puxada para três mil e oitocentos e a mediana em dois mil](images/tendencia-central-outlier.webp)

O terceiro mecanismo é **operar com a soma escondida**. Para inserir um valor, some-o ao total antigo e divida pela nova quantidade. Para retirar um valor, subtraia-o do total e divida pela quantidade restante. Para descobrir um valor faltante, calcule a soma que a média exige e subtraia a soma conhecida. Para descobrir quantos elementos um grupo tem, monte a equação da média geral e isole a incógnita. Em todos os casos, a pergunta do ENEM parece pedir um dado que não foi dado, mas a média já o carrega codificado.

O quarto mecanismo trata de **transformações nos dados**. Se somarmos uma constante a todos os valores, média, mediana e moda aumentam exatamente essa constante. Se multiplicarmos todos os valores por uma constante positiva, as três medidas são multiplicadas por ela. Um reajuste salarial de dez por cento, por exemplo, multiplica média, mediana e moda por $1{,}1$. Já um aumento fixo igual para todos desloca as três medidas pelo mesmo valor, sem alterar as distâncias entre elas.

O quinto mecanismo é escolher a medida certa e reconhecer médias especiais. Para velocidades em trechos de mesma distância, a velocidade média não é a média aritmética das velocidades, e sim a média harmônica, pois o tempo gasto em cada trecho é diferente: ir a sessenta e voltar a quarenta quilômetros por hora resulta em velocidade média de quarenta e oito, e não cinquenta. Para crescimento percentual acumulado, usa-se a média geométrica. O ENEM adora esconder essas situações em contextos de viagem, produção e rendimento, esperando que o candidato perceba que médias só se combinam diretamente quando os pesos são iguais.

As relações centrais desta aula são:

$$\bar{x}=\frac{x_1+x_2+\cdots+x_n}{n}\qquad\text{e}\qquad \text{soma}=n\cdot\bar{x}$$

$$\bar{x}_{\text{geral}}=\frac{n_1\bar{x}_1+n_2\bar{x}_2}{n_1+n_2}\qquad\text{e}\qquad \bar{x}_{p}=\frac{p_1x_1+p_2x_2+\cdots+p_kx_k}{p_1+p_2+\cdots+p_k}$$

$$v_{\text{média}}=\frac{2v_1v_2}{v_1+v_2}\quad\text{(trechos de mesma distância)}$$

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM cobra o tema em salários, notas, consumo de água e energia, tempo de deslocamento, produção agrícola e pesquisas de opinião, quase sempre com tabela ou gráfico. A primeira pegadinha é **trocar os conceitos**: as alternativas trazem a média, a mediana e a moda lado a lado, e quem calcula a medida errada encontra a própria resposta entre as opções. Sublinhar a palavra pedida no enunciado antes de calcular elimina esse erro.

A segunda pegadinha é **não ordenar antes da mediana**, pegando o valor do meio da lista como ela foi impressa. Com quantidade par, soma-se o erro de esquecer a média dos dois termos centrais, marcando um deles como resposta. Em tabela de frequências, o erro gêmeo é olhar a maior frequência e chamá-la de mediana, quando ela indica a moda.

A terceira pegadinha é a **média de médias sem ponderar**, já discutida: grupos de tamanhos diferentes exigem peso pelo tamanho de cada um. A versão disfarçada aparece em percentuais: dez por cento de um grupo grande e cinquenta por cento de um grupo pequeno não geram trinta por cento no total. Sempre volte às quantidades absolutas, some e só então divida.

A quarta pegadinha envolve o **outlier que infla a média**. O enunciado pode perguntar qual medida representa melhor o conjunto, ou pedir a nova média depois de excluir o valor extremo, ou ainda apresentar um gráfico em que um único ponto distorce a leitura. Desconfie sempre que a média anunciada não se parece com nenhum valor típico dos dados: provavelmente há um extremo puxando o resultado, e a mediana conta a história verdadeira.

Há ainda armadilhas de leitura: frequência relativa no lugar da absoluta, classe modal tratada como valor exato e média ponderada dividida pela quantidade de notas. A defesa é um ritual curto: identifique a medida pedida, ordene se for mediana, confira os pesos e pergunte se um extremo comanda o resultado.

## 5. Exemplo Resolvido Passo a Passo

Uma rede de cursos tem duas turmas de redação. A turma A tem vinte alunos com média seis, e a turma B tem trinta alunos com média oito. Um aluno da turma A, cuja nota era dois, refaz a prova e passa a tirar dez. Determine a média geral inicial da rede, a nova média da turma A e a nova média geral.

Passo um: recupere as somas escondidas. A turma A soma $20\cdot6=120$ pontos, e a turma B soma $30\cdot8=240$ pontos. A soma total é trezentos e sessenta pontos para cinquenta alunos, logo a média geral inicial é $360/50=7{,}2$. Repare que a média simples entre seis e oito daria sete, errando porque a turma B, maior e com média mais alta, deve pesar mais.

Passo dois: atualize a turma A. A nota do aluno subiu de dois para dez, um aumento de oito pontos na soma da turma, que passa a cento e vinte e oito. A nova média da turma A é $128/20=6{,}4$. Observe o efeito diluído: um salto individual de oito pontos moveu a média da turma em apenas $8/20=0{,}4$, exatamente a diferença dividida pela quantidade de alunos.

Passo três: atualize a rede. A soma total passa a trezentos e sessenta e oito pontos, e a nova média geral é $368/50=7{,}36$. Conferindo pelo outro caminho, ponderar as médias atualizadas pelos tamanhos dá $(20\cdot6{,}4+30\cdot8)/50=(128+240)/50=7{,}36$, o mesmo resultado, como tinha de ser.

Passo quatro: interprete. A melhora de um aluno elevou a média da rede em $0{,}16$, o aumento de oito pontos dividido pelos cinquenta alunos. Numa turma pequena, um outlier deslocaria muito mais a média, e a mediana mal se moveria. Síntese: média guarda a soma, grupos se combinam ponderando pelos tamanhos e outlier puxa a média, poupando a mediana.

## Pontos-chave

- A soma total é a média multiplicada pela quantidade de valores; é ela que resolve inserção, retirada e valor faltante.
- Média de médias exige ponderar pelos tamanhos dos grupos; a média simples das médias só vale para grupos de mesmo tamanho.
- Outlier puxa a média na sua direção e quase não move a mediana; média bem acima da mediana indica cauda longa à direita.
- Mediana exige ordenar os dados; com quantidade par, é a média dos dois termos centrais; em tabela, acumule as frequências.
- Moda é o valor mais frequente, pode não existir ou ser múltipla, e é a medida certa para variáveis qualitativas.
- Média ponderada divide pela soma dos pesos, nunca pela quantidade de valores.
- Somar constante a todos os dados desloca média, mediana e moda pelo mesmo valor; multiplicar por constante positiva multiplica as três.
- Velocidade média em trechos de mesma distância é a média harmônica das velocidades, não a aritmética.

## Fontes

- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson et al. Fundamentos de Matemática Elementar. São Paulo: Atual.
- LIMA, Elon Lages et al. A Matemática do Ensino Médio. Rio de Janeiro: Sociedade Brasileira de Matemática.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
