# 34.2 - Polinômios 2 (Aprofundamento)

## 1. Intuição e Cenário Real

Dividir por $x-a$ pelo método da chave repete sempre o mesmo gesto, e o dispositivo de Briot-Ruffini é esse gesto destilado: trabalham-se só os coeficientes, numa linha de multiplicações e somas. O que levava meia página vira uma tabela de duas linhas, e o resto aparece no fim como o valor $P(a)$, confirmando o teorema do resto em ação.

![Dispositivo de Briot-Ruffini com coeficientes](images/polinomios-2-aprofundamento.svg)

O dispositivo é a ferramenta de trabalho da fatoração: testa uma raiz candidata, entrega o quociente de grau menor e, repetido, revela multiplicidades e a fatoração completa. Quem domina o dispositivo resolve equações de grau três e quatro com rapidez e segurança.

Nesta parte, formalizamos o algoritmo, tratamos divisões sucessivas e o divisor $kx-a$, e conectamos repetições do dispositivo com a multiplicidade de uma raiz.


## 2. Fundamentos Básicos

Para dividir $P(x)$ por $x-a$, escrevem-se os coeficientes de $P$ em ordem decrescente de grau, completando com zeros os graus ausentes, e coloca-se $a$ à esquerda. Baixa-se o primeiro coeficiente; multiplica-se por $a$ e soma-se ao coeficiente seguinte; repete-se até o fim. O último número obtido é o resto, e os anteriores são os coeficientes do quociente, de grau uma unidade menor.

Exemplo: dividir $x^3-2x^2-5x+6$ por $x-3$. Coeficientes $1,-2,-5,6$ e $a=3$: baixa o $1$; $1\cdot3-2=1$; $1\cdot3-5=-2$; $-2\cdot3+6=0$. O resto é $0$ e o quociente é $x^2+x-2$. O sinal de $a$ é o ponto crítico: dividir por $x+2$ usa $a=-2$, pois $x+2=x-(-2)$.

Se o divisor é $kx-a$, com $k\ne1$, o dispositivo não se aplica diretamente, mas a adaptação é simples: divide-se por $x-\frac{a}{k}$ e depois divide-se o quociente por $k$, mantendo o mesmo resto. Isso porque $kx-a=k\left(x-\frac{a}{k}\right)$. O resto continua sendo $P\left(\frac{a}{k}\right)$, o valor na raiz do divisor.

Divisões sucessivas aplicam o dispositivo ao quociente obtido, testando outra raiz ou a mesma. Se $P$ dividido por $x-a$ tem resto zero e o quociente dividido novamente por $x-a$ também, então $(x-a)^2$ é fator de $P$ e $a$ é raiz de multiplicidade pelo menos dois. A multiplicidade é o número de vezes que o fator se repete na fatoração completa.

Um aprofundamento do dispositivo é a divisão sucessiva pelo mesmo binômio para obter os coeficientes da expansão em torno de um ponto: dividir $P$ por $x-a$, depois o quociente por $x-a$, e assim por diante, produz restos que são os coeficientes de $P$ escrito em potências de $(x-a)$. É a versão algébrica da expansão de Taylor, útil para estudar comportamento perto de $a$ e multiplicidades.


[[interactive:int-1]]

## 3. Aprofundamento Técnico e Mecanismos

A multiplicidade se lê no gráfico: raiz de multiplicidade ímpar faz o gráfico cruzar o eixo $x$; multiplicidade par faz o gráfico tocar o eixo e voltar, sem trocar de sinal. Assim, $P(x)=(x-1)^2(x+2)$ toca o eixo em $x=1$ e cruza em $x=-2$. Essa leitura conecta fatoração, estudo de sinal e esboço de gráfico numa só imagem.

O dispositivo também calcula valores numéricos com economia: o resto da divisão por $x-a$ é $P(a)$, obtido só com multiplicações e somas, sem potências. Para polinômios de grau alto e valores grandes de $a$, esse esquema, conhecido como método de Horner, reduz drasticamente o número de operações e os erros de conta.

Na fatoração completa sobre os reais, um polinômio se escreve como produto de fatores lineares, um para cada raiz real contada com multiplicidade, e fatores quadráticos sem raízes reais, quando existirem. Um polinômio de grau quatro pode, por exemplo, fatorar como dois quadráticos irredutíveis, sem nenhuma raiz real, ou como um linear, um quadrático e outro linear, conforme suas raízes.

Também convém saber o caminho de volta: dados os fatores, o polinômio se reconstrói expandindo, e os coeficientes guardam as somas e produtos das raízes, tema das relações de Girard. Fatoração e coeficientes são duas descrições do mesmo objeto, e transitar entre elas é a habilidade central do bloco final.

Também é possível dividir por um quadrático com uma adaptação do dispositivo usando dois parâmetros, mas, no nível da prova, o caminho seguro é a chave ou a comparação de coeficientes com resto $mx+n$. Saber reconhecer quando o atalho não se aplica evita forçar o dispositivo em divisores para os quais ele não foi feito.

Na busca de raízes, o dispositivo funciona como teste rápido de candidatas: resto diferente de zero descarta a candidata e, de quebra, o valor do resto é $P(a)$, que informa o sinal da função naquele ponto. Combinar testes com o estudo de sinal localiza raízes reais entre candidatas consecutivas.

Um uso avançado do dispositivo é testar multiplicidade em equações com parâmetro: impor resto zero em duas divisões sucessivas pelo mesmo binômio gera as condições que determinam o parâmetro e, às vezes, a própria raiz dupla. O procedimento é mecânico e dispensa derivadas, bastando registrar cada linha do dispositivo com atenção aos sinais.


[[interactive:int-2]]

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM, Briot-Ruffini aparece de forma indireta: a questão dá uma raiz conhecida e pede as outras, ou dá a fatoração parcial e pede um coeficiente. O caminho é dividir pelo fator correspondente e resolver o quociente, que costuma ser quadrático. Reconhecer que raiz conhecida significa redução de grau é o insight que a prova cobra.

As pegadinhas do dispositivo: usar $a$ com sinal trocado ao dividir por $x+a$; esquecer o coeficiente zero de grau ausente, deslocando toda a linha; ler o quociente com o grau errado, esquecendo que ele cai uma unidade; e aplicar o dispositivo a divisor $kx-a$ sem o ajuste de dividir o quociente por $k$.

Outra armadilha é concluir multiplicidade sem testar de novo: raiz dupla exige resto zero em duas divisões sucessivas pelo mesmo binômio. E, no gráfico, confundir toque com cruzamento troca o sinal do estudo inteiro, erro que se propaga para inequações polinomiais.

Por fim, a organização da conta importa: escrever os coeficientes em linha, marcar o $a$ à esquerda e registrar quociente e resto ao final de cada divisão sucessiva mantém o processo auditável. Em equações de grau quatro, essa disciplina é o que separa a resolução limpa da confusão de sinais.

Também vale combinar o dispositivo com Girard como conferência cruzada: após fatorar por divisões sucessivas, soma e produto das raízes encontradas devem reproduzir os coeficientes. Se não reproduzirem, o erro está numa das linhas do dispositivo, e a conferência indica em qual etapa revisar, em vez de refazer a questão inteira.


## 5. Exemplo Resolvido Passo a Passo

Fatote completamente $P(x)=x^4-2x^3-7x^2+20x-12$, sabendo que $1$ é raiz. Passo um: Briot-Ruffini com $a=1$ sobre os coeficientes $1,-2,-7,20,-12$: baixa $1$; $1-2=-1$; $-1-7=-8$; $-8+20=12$; $12-12=0$. O quociente é $x^3-x^2-8x+12$ e o resto zero confirma a raiz.

Passo dois: testando $1$ de novo no quociente, coeficientes $1,-1,-8,12$: baixa $1$; $1-1=0$; $0-8=-8$; $-8+12=4\ne0$, logo $1$ não é raiz dupla. Testando $2$: baixa $1$; $2-1=1$; $2-8=-6$; $-12+12=0$. O novo quociente é $x^2+x-6=(x+3)(x-2)$. Portanto $P(x)=(x-1)(x-2)^2(x+3)$, com raiz dupla $2$, e o gráfico toca o eixo em $x=2$ e cruza em $x=1$ e $x=-3$.

Como síntese do dispositivo, ele é ao mesmo tempo algoritmo de divisão, calculador de valor numérico e teste de raiz, três funções numa tabela de duas linhas. Essa economia explica sua presença em todas as resoluções de equações de grau maior: cada aplicação entrega resto, quociente e informação sobre multiplicidade, preparando a etapa seguinte sem retrabalho nem contas repetidas ao longo da resolução completa da questão.

Treinar o dispositivo em divisões curtas, até a cadeia multiplicar e somar ficar automática, libera atenção para a estratégia da questão, que é onde os pontos realmente se decidem na prova.

Automatizar o gesto não significa pular conferências: sinal de $a$, zeros nos graus ausentes e grau do quociente continuam sendo verificados em cada aplicação, mesmo nas divisões mais curtas e familiares.


[[interactive:int-3]]

## Pontos-chave

- Briot-Ruffini divide por $x-a$ só com coeficientes: multiplicar por $a$ e somar, em cadeia.
- O último número do dispositivo é o resto $P(a)$; os demais são os coeficientes do quociente.
- Dividir por $x+a$ usa $a$ negativo no dispositivo; esquecer o zero de grau ausente desloca tudo.
- Divisor $kx-a$: dividir por $x-a/k$ e depois dividir o quociente por $k$, com o mesmo resto.
- Multiplicidade é o número de divisões sucessivas com resto zero; par toca o eixo, ímpar cruza.

## Fontes

- IEZZI, Gelson et al. Fundamentos de Matemática Elementar. São Paulo: Atual.
- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
