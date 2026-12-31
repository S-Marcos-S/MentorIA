# 28.2 - Sistema Cartesiano e Ponto (Aprofundamento)

## 1. Intuição e Cenário Real

Dois pontos no mapa, uma pergunta: qual é a distância em linha reta entre eles? No sistema cartesiano, a resposta é um teorema de Pitágoras disfarçado: as diferenças das coordenadas são os catetos de um triângulo retângulo cuja hipotenusa é exatamente o segmento que une os pontos. Medir vira calcular, sem régua.

Com a distância vêm as outras ferramentas do ponto: o ponto médio de um segmento, que é a média das coordenadas; a divisão de um segmento em razão dada, que pondera essa média; e o baricentro de um triângulo, média dos três vértices. Todas nascem da mesma ideia: coordenadas se combinam por médias, e médias têm significado geométrico preciso.

![Plano cartesiano com dois pontos, o segmento entre eles e o ponto médio](images/sistema-cartesiano-ponto-aprofundamento.svg)

Nesta parte apresentamos essas quatro ferramentas e seus usos típicos: achar extremidade desconhecida a partir do ponto médio, verificar se um triângulo é isósceles ou retângulo pelas distâncias e localizar o centro de equilíbrio de uma placa triangular.

## 2. Fundamentos Básicos

A distância entre $A = (x_1, y_1)$ e $B = (x_2, y_2)$ é $d(A, B) = \sqrt{(x_2 - x_1)^2 + (y_2 - y_1)^2}$. A ordem dos pontos não importa, pois as diferenças aparecem ao quadrado. Entre $A = (1, 2)$ e $B = (4, 6)$: diferenças $3$ e $4$, distância $\sqrt{9 + 16} = 5$. Cuidado com o atalho errado de somar as diferenças: $3 + 4 = 7$ é o caminho pela esquina, não a linha reta.

O ponto médio de $AB$ é $M = \left(\frac{x_1 + x_2}{2}, \frac{y_1 + y_2}{2}\right)$, a média coordenada a coordenada. Ele é equidistante das extremidades e divide o segmento ao meio. A fórmula também funciona ao contrário: conhecidos $A$ e o ponto médio $M$, a outra extremidade é $B = (2M - A)$ coordenada a coordenada, o simétrico de $A$ em relação a $M$.

Dividir o segmento $AB$ na razão $m:n$, com o ponto $P$ a $m$ partes de $A$ e $n$ partes de $B$, dá a média ponderada $P = \frac{nA + mB}{m + n}$, coordenada a coordenada. Repare na troca dos pesos: o peso maior fica com a extremidade mais distante, porque $P$ está mais perto da outra. Para $m = n$, recupera-se o ponto médio, conferência de que a fórmula está coerente.

O baricentro de um triângulo de vértices $A$, $B$ e $C$ é $G = \left(\frac{x_A + x_B + x_C}{3}, \frac{y_A + y_B + y_C}{3}\right)$, a média dos três vértices. Geometricamente, é o encontro das medianas e o centro de equilíbrio de uma placa triangular homogênea; ele divide cada mediana na razão $2:1$, ficando a dois terços do caminho do vértice ao ponto médio do lado oposto.

## 3. Aprofundamento Técnico e Mecanismos

Distâncias classificam triângulos sem desenho: calculando os três lados, lados iguais indicam isósceles ou equilátero, e a relação de Pitágoras entre os quadrados dos lados decide se há ângulo reto. Para $A = (0, 0)$, $B = (3, 0)$ e $C = (0, 4)$, os lados medem $3$, $4$ e $5$, triângulo retângulo escaleno. Comparar quadrados dispensa extrair raízes: quem compara $d^2$ evita aproximações.

A condição de um ponto estar a distância fixa de outro descreve uma circunferência: os pontos $P = (x, y)$ com $d(P, C) = r$, onde $C = (a, b)$, satisfazem $(x - a)^2 + (y - b)^2 = r^2$. É a equação da circunferência nascendo da fórmula da distância, e o mesmo raciocínio com desigualdade descreve o disco. Lugar geométrico é isso: condição de distância virando equação.

Pontos médios encadeados geram resultados elegantes: o segmento que une os pontos médios de dois lados de um triângulo é paralelo ao terceiro lado e mede metade dele. Em coordenadas, a verificação é uma conta de médias, e o resultado sustenta construções como o paralelogramo de Varignon, formado pelos pontos médios dos lados de qualquer quadrilátero.

Também é útil a leitura vetorial: o deslocamento de $A$ para $B$ é o vetor $(x_2 - x_1, y_2 - y_1)$, cujo comprimento é a distância. Somar deslocamentos corresponde a compor trajetos, e o ponto médio é $A$ mais metade do deslocamento. Essa linguagem prepara o estudo de vetores e torna as fórmulas de divisão transparentes: andar uma fração do caminho é somar essa fração do vetor.

A distância entre pontos também decide pertinência a regiões: um ponto está dentro do círculo de centro $C$ e raio $r$ quando $d(P, C) < r$, sobre a circunferência quando há igualdade e fora quando a distância passa do raio. Comparar o quadrado da distância com $r^2$ dispensa a raiz e é o teste padrão em questões de cobertura, como o alcance de uma antena ou de um aspersor sobre pontos de um terreno coordenado.

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM, distância entre pontos aparece em mapas com escala, malhas quadriculadas, trajetos de robôs e posicionamento por coordenadas. O ponto médio e o baricentro surgem como centro de uma praça, ponto de equilíbrio ou local de instalação equidistante de referências. A conta é curta; o trabalho é traduzir o contexto para coordenadas e lembrar da escala ao final.

As pegadinhas: somar as diferenças em vez de aplicar Pitágoras; esquecer de elevar ao quadrado ou de extrair a raiz; trocar os pesos na divisão em razão; e dividir por $2$ no baricentro, quando a média é de três vértices. Outra armadilha é a unidade: distância calculada em unidades do desenho precisa ser convertida pela escala do mapa para quilômetros reais.

Também é comum pedir a extremidade desconhecida dado o ponto médio, ou um vértice dado o baricentro e os outros dois. Nesses casos, a fórmula da média vira equação: somar as coordenadas conhecidas, igualar ao dobro ou triplo do centro e isolar a incógnita, coordenada a coordenada.

Pontos médios sucessivos aparecem em problemas de subdivisão e de média de posições: a média de vários pontos, coordenada a coordenada, é o centro de massa do conjunto com massas iguais. Para três pontos, é o baricentro do triângulo; para mais pontos, é o centroide do conjunto, usado em estatística espacial para resumir a localização média de ocorrências num mapa. A mesma média que divide um segmento ao meio resume nuvens inteiras de pontos.

Também é comum a pergunta inversa sobre distância: achar os pontos do eixo $x$ que distam uma quantidade dada de um ponto conhecido. Escrevendo o ponto genérico $(x, 0)$, a fórmula da distância gera uma equação quadrática em $x$, com zero, uma ou duas soluções conforme a distância pedida seja menor, igual ou maior que a distância do ponto ao eixo. É a interseção de uma circunferência com uma reta aparecendo antes mesmo de estudarmos as duas curvas.

## 5. Exemplo Resolvido Passo a Passo

Dados $A = (-1, 2)$ e $B = (5, 10)$, calcule a distância $AB$, o ponto médio e o ponto que divide $AB$ na razão $1:3$ a partir de $A$. Depois ache o baricentro do triângulo de vértices $A$, $B$ e $C = (2, 0)$.

Passo um: as diferenças são $5 - (-1) = 6$ e $10 - 2 = 8$, logo $d(A, B) = \sqrt{36 + 64} = 10$. O ponto médio é $\left(\frac{-1 + 5}{2}, \frac{2 + 10}{2}\right) = (2, 6)$. A divisão na razão $1:3$ a partir de $A$ usa pesos trocados: $P = \frac{3A + 1B}{4} = \left(\frac{-3 + 5}{4}, \frac{6 + 10}{4}\right) = (0{,}5, 4)$, mais perto de $A$, como esperado.

Passo dois: o baricentro é a média dos três vértices: $G = \left(\frac{-1 + 5 + 2}{3}, \frac{2 + 10 + 0}{3}\right) = (2, 4)$. Confira pela mediana: o ponto médio de $BC$ é $(3{,}5, 5)$ e $G$ está sobre o segmento de $A$ até ele, a dois terços do caminho, como manda a propriedade do baricentro.

## Pontos-chave

- $d(A, B) = \sqrt{(x_2 - x_1)^2 + (y_2 - y_1)^2}$: Pitágoras com as diferenças das coordenadas.
- Ponto médio é a média das coordenadas; extremidade desconhecida sai por $B = 2M - A$.
- Divisão na razão $m:n$ é média ponderada com pesos trocados: $P = \frac{nA + mB}{m + n}$.
- Baricentro é a média dos três vértices e divide cada mediana na razão $2:1$.
- Comparar quadrados de distâncias classifica triângulos sem extrair raízes.

## Fontes

- IEZZI, Gelson. Fundamentos de Matemática Elementar, volume 3: Trigonometria. São Paulo: Atual.
- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
