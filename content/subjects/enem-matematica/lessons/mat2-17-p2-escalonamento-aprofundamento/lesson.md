# 17.2 - Método de Escalonamento (Aprofundamento)

## 1. Intuição e Cenário Real

Escalonar não serve apenas para encontrar a solução: a forma escalonada revela a **classificação** do sistema. Linhas do tipo zero igual a zero e zero igual a número diferente de zero contam, respectivamente, redundância e contradição, e o número de pivôs em relação ao número de incógnitas decide entre solução única, infinitas soluções e nenhuma solução.

Nesta parte, aprendemos a ler essa informação, a descrever o conjunto solução quando há variável livre e a tratar pivôs nulos com troca de linhas. É o aprofundamento que transforma o escalonamento em instrumento completo de discussão de sistemas, inclusive dos não quadrados, onde Cramer nem sequer se aplica.

![Diagrama escuro com a leitura da forma escalonada: linha nula, contradição, variável livre e classificação do sistema](images/mat2-17-escalonamento.svg)

## 2. Fundamentos Básicos

Depois de escalonar, três leituras são possíveis. Se aparece uma linha da forma $0x + 0y + 0z = c$, com $c \ne 0$, o sistema é **impossível**: nenhuma escolha das incógnitas satisfaz uma igualdade falsa, e o processo para aí. Se não há contradição e o número de pivôs é igual ao número de incógnitas, o sistema é **possível e determinado**, com solução única obtida por substituição regressiva.

Se não há contradição, mas o número de pivôs é menor que o número de incógnitas, o sistema é **possível e indeterminado**: há infinitas soluções, e as incógnitas sem pivô são **variáveis livres**, que podem assumir qualquer valor, com as demais expressas em função delas. Linhas do tipo $0 = 0$ são equações redundantes, que não acrescentam informação e podem ser descartadas.

Veja o sistema $x + y + z = 6$, $2x + 2y + 2z = 12$, $x - y = 0$. Fazendo $L_2 \leftarrow L_2 - 2L_1$, a segunda linha vira $0 = 0$, redundante. Com $L_3 \leftarrow L_3 - L_1$, obtemos $-2y - z = -6$. Restam dois pivôs para três incógnitas, sem contradição: sistema indeterminado, com uma variável livre. Tomando $z = t$, da segunda equação escalonada vem $y = (6 - t)/2$ e, da primeira, $x = 6 - y - z$, descrevendo todas as soluções em função do parâmetro $t$.

A descrição com parâmetro é a resposta completa no caso indeterminado: não basta dizer que há infinitas soluções, é preciso exibir a forma de todas elas, ou pelo menos de uma família que as gere. Em questões objetivas, costuma-se pedir uma solução particular ou o valor de uma expressão que é constante em todas as soluções.

## 3. Aprofundamento Técnico e Mecanismos

O **pivô nulo** é o obstáculo prático do método: se o coeficiente esperado como pivô é zero, trocamos a linha por outra abaixo que tenha coeficiente não nulo naquela coluna. Se todas as linhas restantes têm zero na coluna, aquela incógnita não terá pivô e será variável livre, e o processo segue para a próxima coluna. Trocar linhas nunca altera o conjunto solução.

O número de pivôs da forma escalonada é chamado de **posto** da matriz dos coeficientes. A classificação se resume a comparar posto, número de incógnitas e presença de contradição: posto igual ao número de incógnitas e sem contradição é solução única; posto menor, sem contradição, é infinitas soluções, com o número de variáveis livres igual à diferença; contradição é sistema impossível, qualquer que seja o posto.

Em sistemas **não quadrados**, o escalonamento continua valendo sem mudança alguma. Com mais equações do que incógnitas, o comum é sobrar contradição ou redundância; com menos equações do que incógnitas, se não houver contradição, haverá variáveis livres e infinitas soluções. É essa generalidade que faz do escalonamento o método padrão, e de Cramer um atalho para o caso quadrado com determinante não nulo.

A forma **escalonada reduzida**, obtida continuando o processo para zerar também acima dos pivôs e tornar cada pivô igual a um, é a base do Gauss-Jordan. Nela, a solução, ou a descrição com variáveis livres, é lida diretamente das linhas, sem substituição regressiva. Para sistemas pequenos, os dois caminhos custam parecido; a forma reduzida brilha na leitura da classificação e no cálculo da inversa.

Um exemplo de leitura rápida: se a forma escalonada de um sistema com três incógnitas tem pivôs nas colunas do $x$ e do $z$, sem contradição, então $y$ é a variável livre e as soluções formam uma família a um parâmetro, descrita expressando $x$ e $z$ em função de $y$. Geometricamente, em três incógnitas, cada equação é um plano e a família de soluções é a reta de interseção dos planos, parametrizada pela variável livre. Essa leitura geométrica ajuda a conferir a álgebra: solução única é um ponto, uma variável livre é uma reta, duas variáveis livres são um plano, e contradição é ausência de ponto comum. Classificar, parametrizar e visualizar são três faces da mesma forma escalonada.

## 4. Como o ENEM Cobra e Pegadinhas

As questões de aprofundamento pedem a classificação do sistema, o número de variáveis livres, uma solução particular ou a discussão com parâmetro. O roteiro é escalonar até a forma de escada e ler: contradição, número de pivôs e incógnitas sem pivô. Quem tenta classificar antes de escalonar costuma chutar a partir do número de equações, o que não decide nada sozinho.

A pegadinha clássica é concluir que mais equações do que incógnitas implica sistema impossível: as equações extras podem ser redundantes e o sistema pode ter solução única. A simétrica é concluir que menos equações implica infinitas soluções: pode haver contradição entre elas. Só a forma escalonada decide.

Outra armadilha é descartar a linha $0 = 0$ e concluir solução única sem contar os pivôs: a redundância reduz o número de equações efetivas e pode gerar variável livre. E, no caso indeterminado, entregar uma única solução como se fosse a resposta completa, quando o pedido era a descrição geral, também perde a questão.

Com parâmetro, o escalonamento deve ser conduzido sem dividir por expressões no parâmetro sem separar o caso nulo. Os valores que anulam um pivô são exatamente os casos especiais da discussão, e tratá-los à parte é o coração dessas questões.

## 5. Exemplo Resolvido Passo a Passo

Classifique e resolva o sistema $x + y + z = 3$, $x + 2y + 3z = 6$, $2x + 3y + 4z = 9$.

Passo um: zerar o $x$ abaixo da primeira linha. $L_2 \leftarrow L_2 - L_1$ dá $y + 2z = 3$. $L_3 \leftarrow L_3 - 2L_1$ dá $y + 2z = 3$, a mesma equação.

Passo dois: zerar o $y$ na terceira linha. $L_3 \leftarrow L_3 - L_2$ dá $0 = 0$, linha redundante. Não há contradição e restam dois pivôs para três incógnitas: sistema possível e indeterminado, com uma variável livre.

Passo três: descrever as soluções. Tomando $z = t$, da segunda equação vem $y = 3 - 2t$ e, da primeira, $x = 3 - y - z = 3 - (3 - 2t) - t = t$. As soluções são $(t, 3 - 2t, t)$, para $t$ real qualquer. Conferindo com $t = 1$: $(1, 1, 1)$ satisfaz $1 + 1 + 1 = 3$, $1 + 2 + 3 = 6$ e $2 + 3 + 4 = 9$.

## 6. Síntese e Estratégia de Prova

A leitura da forma escalonada é o coração do aprofundamento: contradição decide pela impossibilidade, pivôs contados contra incógnitas decidem entre solução única e infinitas, e variáveis livres parametrizam o conjunto solução. Com esse mapa, qualquer sistema, quadrado ou não, com ou sem parâmetro, é classificado pelo mesmo procedimento, sem depender de determinantes.

## Pontos-chave

- Linha $0 = c$, com $c \ne 0$, na forma escalonada indica sistema impossível.
- Sem contradição, pivôs em número igual ao de incógnitas indicam solução única; pivôs a menos indicam infinitas soluções.
- Incógnitas sem pivô são variáveis livres; as demais se expressam em função delas, com parâmetro.
- Linha $0 = 0$ é equação redundante e pode ser descartada, mas reduz o número de equações efetivas.
- Pivô nulo se resolve trocando linhas; se a coluna inteira restante é nula, a incógnita é livre.
- O número de pivôs é o posto da matriz; variáveis livres são a diferença entre incógnitas e posto, sem contradição.

## Fontes

- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson; HAZZAN, Samuel. Fundamentos de Matemática Elementar: Sequências, Matrizes, Determinantes e Sistemas. São Paulo: Atual.
- BOLDRINI, José Luiz; COSTA, Sueli I. Rodrigues; FIGUEIREDO, Vera Lúcia; WETZLER, Henry G. Álgebra Linear. São Paulo: Harbra.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
