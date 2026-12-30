# 17.3 - Método de Escalonamento (Avançado)

## 1. Intuição e Cenário Real

No nível avançado, o escalonamento vira linguagem geral da álgebra linear: posto, forma escalonada reduzida, sistemas homogêneos, discussão com parâmetro e até o cuidado numérico com pivôs pequenos. É também o método por trás de aplicações como fluxo em redes, balanceamento de reações químicas e ajuste de modelos, em que sistemas grandes e não quadrados são a regra, não a exceção.

Dominar essa leitura é o que permite resolver e discutir qualquer sistema que apareça, sem depender do formato. Nesta parte, consolidamos a forma reduzida, o posto e suas consequências, e as estratégias para parâmetro e para contas com frações.

![Diagrama escuro com posto, forma escalonada reduzida, sistema homogêneo e aplicações do escalonamento](images/mat2-17-escalonamento.svg)

## 2. Fundamentos Básicos

A **forma escalonada reduzida** é o destino final do Gauss-Jordan: cada pivô vale um e é o único elemento não nulo da sua coluna, com zeros acima e abaixo. Nessa forma, cada incógnita com pivô aparece isolada em uma equação, expressa diretamente em função das variáveis livres e do termo independente. A leitura da solução, ou da família de soluções, é imediata.

O **posto** de uma matriz é o número de pivôs da sua forma escalonada, e ele não depende da sequência de operações escolhida. Para o sistema $AX = B$, a classificação completa compara o posto da matriz dos coeficientes com o posto da matriz ampliada: se o posto da ampliada é maior, há contradição e o sistema é impossível; se os postos são iguais, há solução, única quando o posto iguala o número de incógnitas e infinita quando é menor. Esse é o conteúdo do teorema de Rouché-Capelli, que organiza toda a discussão de sistemas.

Em sistemas **homogêneos**, o termo independente é zero e a contradição nunca aparece: ou a solução trivial é única, quando o posto iguala o número de incógnitas, ou há infinitas soluções, com variáveis livres. No caso quadrado, isso reproduz o critério do determinante: solução não trivial exatamente quando o determinante é zero, ou seja, quando o posto é menor que a ordem.

Veja o homogêneo $x + y + z = 0$, $x - y = 0$, $2x + z = 0$. Escalonando, $L_2 \leftarrow L_2 - L_1$ dá $-2y - z = 0$ e $L_3 \leftarrow L_3 - 2L_1$ dá $-2y - z = 0$, a mesma equação; a diferença entre elas é a linha nula. Restam dois pivôs para três incógnitas: há variável livre e infinitas soluções. Com $z = t$, vem $y = -t/2$ e $x = y = -t/2$, ou seja, soluções proporcionais a $(1, 1, -2)$.

## 3. Aprofundamento Técnico e Mecanismos

Com **parâmetro**, a estratégia é escalonar evitando divisões pela expressão no parâmetro, usando multiplicações cruzadas quando necessário, e separar os casos em que um pivô se anula. Cada valor especial do parâmetro gera um sistema numérico a classificar à parte, e a resposta final é um mapa: para quais valores o sistema é determinado, indeterminado ou impossível.

Considere o sistema $x + y = 2$, $x + my = 2$. Subtraindo as equações, $(m - 1)y = 0$. Se $m \ne 1$, então $y = 0$ e $x = 2$, solução única. Se $m = 1$, as equações coincidem e há infinitas soluções com $x = 2 - y$. O pivô que se anula em $m = 1$ é exatamente o caso especial, e a discussão inteira saiu de uma única operação registrada.

No cálculo **numérico**, pivôs muito pequenos amplificam erros de arredondamento, e a prática computacional usa o **pivotamento parcial**: a cada passo, troca-se para a posição do pivô a linha com o maior coeficiente em módulo na coluna. À mão, o análogo é preferir pivôs unitários ou inteiros simples, mantendo as contas exatas e conferíveis.

As aplicações mostram a generalidade do método. No **fluxo em redes**, cada nó gera uma equação de conservação e o sistema costuma ter variável livre, correspondente à escolha de um fluxo de referência. No **balanceamento de reações**, os coeficientes estequiométricos são a solução inteira de um sistema homogêneo, obtida fixando a variável livre no menor valor que torna tudo inteiro. Em ambos os casos, Cramer não se aplicaria, e o escalonamento resolve e interpreta.

Vale um exemplo de aplicação completa: balancear a reação $a\,\mathrm{H_2} + b\,\mathrm{O_2} \rightarrow c\,\mathrm{H_2O}$ gera, para o hidrogênio, $2a = 2c$ e, para o oxigênio, $2b = c$, um sistema homogêneo com três incógnitas e dois pivôs. A variável livre pode ser $c = t$, donde $a = t$ e $b = t/2$; o menor valor que torna tudo inteiro é $t = 2$, gerando $a = 2$, $b = 1$ e $c = 2$, o balanceamento conhecido. O exemplo mostra o ciclo completo do método avançado: modelar como sistema homogêneo, escalonar, ler o posto e as variáveis livres e só então escolher o parâmetro conforme o critério do problema, aqui a integralidade dos coeficientes.

## 4. Como o ENEM Cobra e Pegadinhas

Em nível avançado, as pegadinhas são de leitura e de caso especial. A primeira é afirmar que posto menor que o número de equações implica infinitas soluções, sem verificar contradição: o posto da ampliada pode ser maior e o sistema, impossível. A comparação correta é entre os dois postos e o número de incógnitas.

A segunda é tratar variável livre como incógnita que vale zero: ela assume qualquer valor, e fixá-la em zero entrega apenas uma solução particular, não o conjunto solução. A terceira é, no homogêneo, esquecer que a solução trivial sempre existe e classificar o sistema como impossível.

Com parâmetro, o erro clássico continua sendo dividir pelo pivô com parâmetro sem separar o caso nulo, perdendo exatamente os valores que a questão quer discutir. E, em contas longas, o erro silencioso é uma operação aplicada a parte da linha: o registro das operações e a conferência final são a proteção.

Por fim, cuidado com a forma reduzida mal lida: incógnita com pivô se expressa em função das livres, e não o contrário. Trocar os papéis gera uma parametrização que não satisfaz as equações, o que a conferência com um valor do parâmetro denuncia na hora.

## 5. Exemplo Resolvido Passo a Passo

Discuta, conforme $m$, o sistema $x + y + z = 1$, $x + my + z = 1$, $x + y + mz = 1$.

Passo um: subtrair a primeira equação das demais. $L_2 \leftarrow L_2 - L_1$ dá $(m - 1)y = 0$ e $L_3 \leftarrow L_3 - L_1$ dá $(m - 1)z = 0$, sem nenhuma divisão pelo parâmetro.

Passo dois: separar os casos. Se $m \ne 1$, então $y = 0$ e $z = 0$, e da primeira equação $x = 1$: sistema possível e determinado, com solução única $(1, 0, 0)$, para todo $m$ diferente de um.

Passo três: se $m = 1$, as três equações coincidem em $x + y + z = 1$: sistema possível e indeterminado, com duas variáveis livres e soluções da forma $(1 - s - t, s, t)$. Nunca há caso impossível, pois as equações são compatíveis para todo $m$. A discussão está completa, obtida com duas operações e a separação do caso especial.

## 6. Síntese e Estratégia de Prova

O escalonamento avançado se resume a ler postos, separar casos de parâmetro sem dividir por expressões que podem se anular e parametrizar corretamente as variáveis livres. Com a forma reduzida, a solução é lida diretamente; com o teorema dos postos, a classificação é decidida antes de resolver. É o método que fecha o bloco de sistemas lineares e sustenta tudo o que vem depois em álgebra linear.

## Pontos-chave

- Na forma escalonada reduzida, cada pivô vale um e é o único não nulo da coluna; a solução é lida diretamente.
- O posto é o número de pivôs; comparar posto dos coeficientes, posto da ampliada e número de incógnitas classifica o sistema.
- Posto da ampliada maior que o dos coeficientes indica sistema impossível; postos iguais indicam solução, única ou infinita.
- Sistema homogêneo nunca é impossível: ou a trivial é única, ou há variáveis livres e infinitas soluções.
- Com parâmetro, evite dividir pelo pivô com parâmetro e separe os valores que o anulam como casos especiais.
- Variável livre assume qualquer valor; fixá-la em zero entrega só uma solução particular, não o conjunto solução.

## Fontes

- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson; HAZZAN, Samuel. Fundamentos de Matemática Elementar: Sequências, Matrizes, Determinantes e Sistemas. São Paulo: Atual.
- BOLDRINI, José Luiz; COSTA, Sueli I. Rodrigues; FIGUEIREDO, Vera Lúcia; WETZLER, Henry G. Álgebra Linear. São Paulo: Harbra.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
