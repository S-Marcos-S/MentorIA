# 18.3 - Sistemas Lineares: Discussão (Avançado)

## 1. Intuição e Cenário Real

Nas partes anteriores, o parâmetro ocupava um único lugar e o determinante principal era uma expressão linear, com um só valor crítico. Nos problemas avançados, o parâmetro aparece em vários coeficientes ao mesmo tempo, o determinante vira uma expressão quadrática ou cúbica e há dois ou mais valores críticos, cada um com seu próprio desfecho. O roteiro não muda, mas a execução exige organização para não misturar os casos.

Também entram os sistemas **não quadrados**, com mais equações que incógnitas ou o contrário, nos quais não existe determinante principal. Neles, quem discute é o escalonamento e a comparação de postos, e conclusões novas aparecem: um sistema com mais incógnitas que equações, se for possível, é necessariamente indeterminado.

Nesta parte, tratamos desses cenários e das condições simultâneas, em que o enunciado impõe duas exigências ao mesmo tempo sobre o parâmetro.

Vale também registrar o comportamento da solução do caso SPD quando o parâmetro se aproxima de um valor crítico. Como a solução por Cramer é uma fração com denominador $D(k)$, ao aproximar $k$ da raiz o denominador tende a zero e, em geral, as coordenadas da solução crescem sem limite: o ponto de interseção foge para o infinito porque as retas, ou os planos, ficam quase paralelos. Esse fenômeno explica geometricamente por que, no valor crítico, ou não há interseção, caso SI, ou a interseção vira uma reta ou plano inteiro, caso SPI. A álgebra dos determinantes e a geometria contam a mesma história.

![Diagrama escuro da discussão avançada: parâmetro em vários lugares, dois valores críticos com casos próprios e o posto decidindo sistemas não quadrados](images/sistemas-lineares-discussao.svg)

## 2. Fundamentos Básicos

Quando o parâmetro aparece em vários lugares, o determinante principal $D(k)$ pode ser um polinômio de grau maior. A leitura continua igual: todo $k$ com $D(k)\ne 0$ dá SPD; cada raiz de $D(k)$ é um valor crítico a substituir no sistema original. O trabalho está em fatorar $D(k)$ corretamente e em não perder nenhuma raiz, inclusive raízes repetidas, que contam como um único valor crítico, mas costumam gerar sistemas bem degenerados.

Um exemplo típico é o sistema com $k$ na diagonal: $kx+y=1$ e $x+ky=1$, cujo determinante é $k^2-1$. Para $k=1$, as equações coincidem e o sistema é SPI; para $k=-1$, as equações se contradizem e o sistema é SI. O mesmo polinômio, duas raízes, dois casos opostos: é por isso que a substituição caso a caso é insubstituível.

Em três por três com $k$ na diagonal, $D(k)$ é cúbico e pode haver até três valores críticos. Fatorar usando propriedades de determinantes, como filas proporcionais para valores específicos, costuma ser mais rápido que expandir tudo por Sarrus.

Um refinamento importante é o uso das propriedades de determinantes para fatorar $D(k)$ sem expandir. Filas proporcionais para um valor específico de $k$ denunciam uma raiz; operações de Jacobi que criam zeros simplificam a matriz antes do cálculo; e o teorema de Binet pode separar fatores quando a matriz é produto de outras. Em sistemas com $k$ na diagonal, subtrair uma linha das demais costuma revelar os fatores $(k-a)$ de imediato, como aconteceu no exemplo resolvido. Essa economia algébrica não é luxo: cada expansão longa é uma oportunidade de erro de sinal que contamina todos os casos da discussão.

## 3. Aprofundamento Técnico e Mecanismos

Sem determinante, a discussão se apoia no **posto**. Se o sistema tem mais incógnitas que equações, $n>m$, o posto máximo é $m<n$; portanto, se o sistema for possível, será SPI, com grau de liberdade pelo menos $n-m$. É o que acontece com duas equações e três incógnitas compatíveis: a solução é uma reta no espaço, descrita por um parâmetro livre.

Se há mais equações que incógnitas, $m>n$, o sistema tende a ser SI, pois cada equação extra é uma exigência a mais; ele só é possível quando as equações excedentes são combinações das demais, caso em que o posto da ampliada não cresce. A comparação $p$ contra $p'$ decide tudo: postos diferentes, SI; postos iguais a $n$, SPD; postos iguais menores que $n$, SPI.

Condições simultâneas pedem interseção de conjuntos: por exemplo, valores de $k$ para os quais o sistema é SPI **e** a solução satisfaz uma relação adicional. Resolve-se cada condição separadamente e cruzam-se os resultados, sempre conferindo se o valor encontrado realmente pertence ao caso suposto, pois uma condição pode ter sido deduzida sob a hipótese de SPD.

Em sistemas maiores, com parâmetro, a estratégia profissional é escalonar simbolicamente mantendo o parâmetro e registrando cada hipótese de divisão, ou calcular $D(k)$ fatorado e só então substituir os críticos. A primeira via entrega também as soluções; a segunda é mais curta quando só a classificação é pedida. Escolher a via conforme o pedido do enunciado é parte da maturidade no tema, e as duas vias devem concordar nos valores críticos, o que serve de conferência mútua quando o tempo permite.

## 4. Como o ENEM Cobra e Pegadinhas

As pegadinhas avançadas são de método. Primeira: fatorar $D(k)$ e esquecer uma raiz, declarando SPD num valor que é crítico. Segunda: supor que raízes diferentes dão o mesmo caso, quando o exemplo da diagonal mostra o contrário. Terceira: aplicar Cramer ou simplificar frações com o parâmetro sem registrar as hipóteses, o que pode criar soluções falsas exatamente nos valores críticos.

Quarta: em sistema não quadrado, procurar determinante que não existe, em vez de escalonar e comparar postos. Quinta: concluir SPI só porque há mais incógnitas que equações, esquecendo de verificar a compatibilidade: mais incógnitas garante indeterminação **se** houver solução, mas o sistema ainda pode ser SI por contradição entre as equações.

Por fim, cuidado com parâmetros em lugares que se cancelam: às vezes $D(k)$ é constante, mesmo com $k$ em vários coeficientes, e a discussão termina em SPD para todo $k$. Calcular $D(k)$ antes de especular evita trabalho inútil.

Outro refinamento é pensar no grau de liberdade como dimensão do conjunto-solução. Grau zero é um ponto, grau um é uma reta, grau dois é um plano. Quando o valor crítico é raiz dupla e o grau de liberdade salta para dois, o conjunto-solução engorda de uma vez, e isso tem leitura geométrica clara: os três planos, que antes se cruzavam num ponto, passam a coincidir. Visualizar esse salto ajuda a conferir se o grau de liberdade encontrado faz sentido, em vez de aceitar o número que o escalonamento entregou sem crítica.

## 5. Exemplo Resolvido Passo a Passo

Discuta, em função de $k$, o sistema $x+y+z=1$, $x+ky+z=1$ e $x+y+kz=1$.

Passo um: calcule o determinante principal. Subtraindo a primeira linha das demais, operação de Jacobi que não altera o determinante, obtemos linhas $(0,k-1,0)$ e $(0,0,k-1)$, e o determinante fica $D=(k-1)^2$. Para todo $k\ne 1$, $D\ne 0$ e o sistema é SPD. Resolvendo, das diferenças entre equações vem $(k-1)y=0$ e $(k-1)z=0$, logo $y=z=0$ e $x=1$: solução única $(1,0,0)$.

Passo dois: o único valor crítico é $k=1$, raiz dupla de $D$. Substituindo no sistema original, as três equações viram $x+y+z=1$, a mesma equação repetida. O posto é $1$, menor que o número de incógnitas, e o sistema é SPI, com grau de liberdade dois: soluções da forma $(1-s-t,s,t)$.

Passo três: conclua. Se $k\ne 1$, SPD com solução $(1,0,0)$; se $k=1$, SPI; SI nunca ocorre. A raiz dupla contou como um único valor crítico, mas gerou um sistema fortemente degenerado, com duas incógnitas livres.

## 6. Estratégia e Síntese

A discussão avançada é o mesmo roteiro com mais cuidado algébrico: monte $D(k)$, fatore sem perder raízes, declare SPD fora dos valores críticos e substitua cada crítico no sistema original, decidindo por comparação ou escalonamento. Sem sistema quadrado, troque o determinante pela comparação de postos, lembrando que mais incógnitas que equações só garante SPI depois de confirmada a compatibilidade.

Dominado esse procedimento, qualquer discussão de vestibular, com parâmetro em vários lugares ou condições simultâneas, vira uma sequência de passos verificáveis. É também a base para o próximo tópico, o sistema homogêneo, em que a discussão se simplifica porque a solução trivial sempre existe e o SI desaparece do mapa.

Por fim, em condições simultâneas, a conferência final é obrigatória: o valor de $k$ encontrado deve ser substituído no sistema original e todas as exigências do enunciado devem ser verificadas uma a uma. Condições deduzidas sob hipótese, como supor SPD para usar Cramer, podem produzir candidatos que não pertencem ao caso suposto, e só a verificação os elimina. Esse fechamento, substituir e conferir, é o que separa uma discussão completa de uma discussão quase completa.

## Pontos-chave

- Com parâmetro em vários lugares, $D(k)$ pode ser quadrático ou cúbico: fatore e estude cada raiz separadamente.
- Raízes diferentes de $D(k)$ podem dar casos opostos, um SPI e outro SI; a substituição caso a caso é insubstituível.
- Raiz repetida é um único valor crítico, mas costuma gerar sistema degenerado, com grau de liberdade maior.
- Sem sistema quadrado, quem discute é o posto: $p\ne p'$ é SI, $p=p'=n$ é SPD, $p=p'<n$ é SPI.
- Mais incógnitas que equações só garante SPI se o sistema for compatível; contradição ainda pode gerar SI.

## Fontes

- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson; HAZZAN, Samuel. Fundamentos de Matemática Elementar: Sequências, Matrizes, Determinantes e Sistemas. São Paulo: Atual.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
