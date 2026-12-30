# 11.1 - Círculos (Fundamentos)

## 1. Intuição e Cenário Real

Uma roda de bicicleta, uma pizza, uma moeda e a pista circular de atletismo têm algo em comum: todos os pontos da borda estão à mesma distância de um ponto central. É essa regularidade que torna o círculo a figura mais simétrica da geometria plana e, ao mesmo tempo, uma das mais cobradas em provas: quantos metros a roda percorre a cada volta, qual é a área da pizza, quanto custa cercar um jardim redondo. Por trás de cada uma dessas perguntas há apenas duas medidas fundamentais, o comprimento da borda e a área da região interna.

A primeira distinção, e a mais importante desta parte, é entre **circunferência** e **círculo**. A circunferência é a linha curva fechada, o contorno; o círculo é a região plana delimitada por ela, incluindo o interior. Da circunferência calculamos o comprimento, em metros ou centímetros; do círculo calculamos a área, em metros quadrados ou centímetros quadrados. Confundir os dois objetos é a origem de metade dos erros no tema, porque cada um tem a sua fórmula própria.

Nesta parte fixamos os elementos básicos, centro, raio, diâmetro, corda e arco, e as duas fórmulas centrais ligadas pelo número $\pi$: o comprimento $C = 2\pi r$ e a área $A = \pi r^2$. Também veremos por que o radiano é a unidade natural para medir arcos e como conferir rapidamente se um resultado faz sentido.

![Diagrama de uma circunferência com centro, raio, diâmetro e as fórmulas de comprimento e área](images/circulos-fundamentos.svg)

## 2. Fundamentos Básicos

Fixado um ponto $O$, chamado **centro**, e uma distância positiva $r$, chamada **raio**, a circunferência é o conjunto de todos os pontos do plano cuja distância até $O$ é exatamente $r$. O círculo é o conjunto dos pontos cuja distância até $O$ é menor ou igual a $r$. Um ponto está dentro do círculo quando sua distância ao centro é menor que $r$, sobre a circunferência quando é igual a $r$ e fora quando é maior que $r$. Essa leitura por distância decide, por exemplo, se um ponto pertence ou não à região de cobertura de uma antena de alcance circular.

O **diâmetro** é o segmento que liga dois pontos da circunferência passando pelo centro; seu comprimento é o dobro do raio, $d = 2r$, e ele é a maior corda possível. Uma **corda** é qualquer segmento com os dois extremos sobre a circunferência, e um **arco** é a porção da circunferência compreendida entre dois de seus pontos. Dados dois pontos, há sempre dois arcos entre eles, o menor e o maior, cuja soma é a circunferência inteira. O raio é, portanto, a medida que comanda tudo: conhecido ele, diâmetro, comprimento e área ficam determinados.

O número $\pi$ nasce de uma observação experimental que vale para qualquer tamanho: dividindo o comprimento de uma circunferência pelo seu diâmetro, obtemos sempre o mesmo valor, aproximadamente $3{,}14159$. Como $\pi$ é irracional, nas contas escolares usamos a aproximação indicada no enunciado, em geral $\pi \approx 3{,}14$, ou mantemos o símbolo $\pi$ na resposta quando a questão pede o valor exato. Da definição segue o comprimento: $C = \pi d = 2\pi r$. Uma roda de raio $0{,}35$ m, por exemplo, percorre $2\pi \cdot 0{,}35 \approx 2{,}20$ m a cada volta completa, sem deslizar.

A área do círculo é $A = \pi r^2$. Uma maneira de entender a fórmula é imaginar o círculo cortado em muitos setores finos, como fatias de pizza, e rearranjados alternadamente: a figura obtida aproxima um retângulo de altura $r$ e base igual à metade do comprimento, $\pi r$, cuja área é $\pi r \cdot r = \pi r^2$. Repare que o comprimento cresce linearmente com o raio, enquanto a área cresce com o quadrado do raio: dobrar o raio dobra o contorno, mas quadruplica a área. Essa diferença de ritmo é explorada em questões de escala, preço de pizza e ampliação de terrenos.

## 3. Aprofundamento Técnico e Mecanismos

Medir arcos pede uma unidade de ângulo. Além do grau, usamos o **radiano**: um ângulo de $1$ radiano é aquele cujo arco correspondente tem comprimento igual ao raio. Como a circunferência inteira mede $2\pi r$, uma volta completa corresponde a $2\pi$ radianos, meia volta a $\pi$ radianos e um quarto de volta a $\dfrac{\pi}{2}$ radianos. A conversão é uma proporção direta: $180^\circ$ correspondem a $\pi$ radianos. Assim, $60^\circ$ são $\dfrac{\pi}{3}$ radianos e $\dfrac{3\pi}{4}$ radianos são $135^\circ$.

Com o ângulo em radianos, o comprimento de um arco de ângulo central $\theta$ é simplesmente $\ell = r\theta$. A fórmula é uma regra de três disfarçada: o arco é a fração $\dfrac{\theta}{2\pi}$ da circunferência inteira, logo $\ell = \dfrac{\theta}{2\pi} \cdot 2\pi r = r\theta$. Se o ângulo vier em graus, a fração é $\dfrac{\theta}{360^\circ}$ e $\ell = \dfrac{\theta}{360^\circ} \cdot 2\pi r$. Num relógio, a ponta do ponteiro dos minutos, com $12$ cm, percorre em $20$ minutos um terço da volta: $\ell = \dfrac{1}{3} \cdot 2\pi \cdot 12 = 8\pi \approx 25{,}1$ cm.

As duas fórmulas também funcionam no sentido inverso. Dado o comprimento, o raio é $r = \dfrac{C}{2\pi}$; dada a área, $r = \sqrt{\dfrac{A}{\pi}}$. Uma praça circular com área de $1\,256$ m², usando $\pi \approx 3{,}14$, tem $r^2 = \dfrac{1256}{3{,}14} = 400$, ou seja, $r = 20$ m, e seu contorno mede $2 \cdot 3{,}14 \cdot 20 = 125{,}6$ m. Encadear as fórmulas nesse sentido, extraindo o raio de uma medida para obter a outra, é um roteiro clássico de questão.

Vale guardar ordens de grandeza para conferir resultados: o comprimento é um pouco maior que seis raios, pois $2\pi \approx 6{,}28$, e a área é um pouco maior que três quadrados de lado $r$, pois $\pi \approx 3{,}14$. Se um círculo de raio $10$ cm resultar em área de $62{,}8$ cm², algo está errado, porque $62{,}8$ é o comprimento em centímetros; a área correta é $314$ cm². A unidade também denuncia o erro: comprimento em cm, área em cm².

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM, o círculo aparece em rodas e engrenagens que rolam, pistas e praças circulares, pizzas e preços por área, irrigação por pivô central, antenas e áreas de cobertura, e em figuras compostas com semicírculos. O enunciado costuma dar o diâmetro em vez do raio, ou pedir o número de voltas para percorrer certa distância, dividindo o percurso pelo comprimento da roda. Identificar qual medida é pedida, contorno ou superfície, é o primeiro passo de qualquer resolução.

A pegadinha mais frequente é usar o diâmetro no lugar do raio nas fórmulas, o que dobra o comprimento e quadruplica a área. A segunda é trocar as fórmulas, calculando $2\pi r$ quando se pede área. A terceira é esquecer a aproximação de $\pi$ indicada: se o enunciado manda usar $\pi = 3$, a resposta esperada muda, e usar $3{,}14$ pode levar a outra alternativa. A quarta é misturar unidades, com raio em centímetros e distância em metros, sem converter antes de dividir.

Outra armadilha é a escala: se o raio aumenta $50\%$, a área não aumenta $50\%$, e sim $125\%$, porque o fator $1{,}5$ é elevado ao quadrado, gerando $2{,}25$. Do mesmo modo, uma pizza de $40$ cm de diâmetro tem área bem maior que o dobro da de $20$ cm: tem o quádruplo. Questões de custo-benefício exploram exatamente essa intuição falha de proporcionalidade linear. Por fim, em problemas de voltas, confira se o resultado deve ser arredondado para cima, como no número de voltas completas ou de cercas necessárias.

## 5. Exemplo Resolvido Passo a Passo

Um pivô central de irrigação tem braço de $200$ m e gira em torno do centro, molhando um círculo completo. Quantos hectares são irrigados, e qual é o comprimento da cerca que contornaria a área, usando $\pi \approx 3{,}14$ e sabendo que $1$ hectare equivale a $10\,000$ m²?

Passo um: o braço do pivô é o raio, $r = 200$ m. A área irrigada é $A = \pi r^2 \approx 3{,}14 \cdot 200^2 = 3{,}14 \cdot 40\,000 = 125\,600$ m². Convertendo, $\dfrac{125\,600}{10\,000} = 12{,}56$ hectares.

Passo dois: a cerca acompanha a circunferência, cujo comprimento é $C = 2\pi r \approx 2 \cdot 3{,}14 \cdot 200 = 1\,256$ m. Repare no contraste: a área envolve o raio ao quadrado e sai em metros quadrados, depois convertida para hectares; o contorno é linear no raio e sai em metros. Se o braço dobrasse para $400$ m, a cerca dobraria, mas a área irrigada quadruplicaria, para cerca de $50$ hectares.

## Pontos-chave

- Circunferência é a linha; círculo é a região. Da primeira sai comprimento, do segundo, área.
- Raio $r$, diâmetro $d = 2r$; ponto dentro, sobre ou fora conforme sua distância ao centro comparada a $r$.
- Comprimento $C = 2\pi r$ e área $A = \pi r^2$, com $\pi \approx 3{,}14$ ou o valor indicado no enunciado.
- Dobrar o raio dobra o comprimento e quadruplica a área; em geral, a área escala com o quadrado do fator.
- Arco de ângulo $\theta$ em radianos mede $\ell = r\theta$; uma volta completa são $2\pi$ radianos.

## Fontes

- DOLCE, Osvaldo; POMPEO, José Nicolau. Fundamentos de Matemática Elementar, volume 9: Geometria Plana. São Paulo: Atual.
- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
