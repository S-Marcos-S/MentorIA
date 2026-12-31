# 19.3 - Esferas (Avançado)

## 1. Intuição e Cenário Real

Derreter várias bolinhas de metal e fundir numa bola só, encher um tanque esférico até certo nível, medir a casca de uma bola oca, encaixar a maior esfera possível numa caixa ou num cone: os problemas avançados de esfera combinam conservação de volume, cortes e encaixes. A regra de ouro é separar o que se conserva do que não se conserva: ao fundir, o volume total fica, mas a área da superfície diminui.

Nesta parte entram o segmento esférico, fatia entre dois planos paralelos, a casca esférica entre duas esferas concêntricas e os sólidos compostos com esfera, como o tanque com extremidades hemisféricas. Também entram os equilíbrios de inscrição, maior cilindro ou cone dentro da esfera, já vistos pelos outros lados, agora lidos a partir da esfera que contém tudo e impõe a relação entre as medidas.

O fio condutor continua sendo a meridiana e a decomposição: segmento é calota menos calota, casca é esfera menos esfera, composto é soma e subtração de peças conhecidas. Quem decompõe com calma e marca o que se conserva resolve o nível avançado com as fórmulas das partes anteriores, sem nenhuma fórmula nova além da leitura inteligente das que já existem no repertório.

![Diagrama de esferas fundidas em uma esfera maior conservando o volume](images/esferas-avancado.svg)

## 2. Fundamentos Básicos

O **segmento esférico** é a parte da esfera entre dois planos paralelos de corte, como uma fatia do meio da laranja. Seu volume é a diferença entre as calotas correspondentes, ou a fórmula direta com a altura $h$ do segmento e os raios $r_1$ e $r_2$ das duas bases circulares: $V=\dfrac{\pi h}{6}(3r_1^{2}+3r_2^{2}+h^{2})$. Sua área curva é $A=2\pi R h$, a mesma forma da calota, proporcional só à altura da fatia.

A **casca esférica** é a região entre duas esferas concêntricas de raios $R$ e $r$: uma bola oca de espessura $R-r$. Seu volume é a diferença dos volumes, $V=\dfrac{4\pi}{3}(R^{3}-r^{3})$, e sua superfície total soma a casca externa e a interna, $4\pi R^{2}+4\pi r^{2}$, quando as duas contam. Para casca fina, o volume é aproximadamente área vezes espessura, aproximação que explica bolhas, balões e paredes de tanques.

Fundir esferas conserva o volume: se esferas de raios $r_1, r_2, \ldots$ viram uma só de raio $R$, então $R^{3}=r_1^{3}+r_2^{3}+\cdots$, pois o fator $\dfrac{4\pi}{3}$ cancela. Dividir uma esfera em $n$ iguais dá raio $R\sqrt[3]{n}$ para cada parte ao contrário: cada bolinha tem raio $\dfrac{R}{\sqrt[3]{n}}$. A área total, porém, muda: fundir diminui a superfície, dividir aumenta, e é por isso que gotas se juntam e pó fino reage tão depressa.

Sólidos compostos com esfera seguem a decomposição: tanque cilíndrico com duas extremidades hemisféricas tem volume do cilindro mais uma esfera completa; esfera com um furo cilíndrico, o anel de guardanapo, tem volume que depende só da altura do furo, resultado surpreendente de Arquimedes. A área exposta desconta os círculos de contato entre peças e soma as superfícies internas de furos e cascas quando elas existem no objeto descrito.

## 3. Aprofundamento Técnico e Mecanismos

O maior cilindro inscrito na esfera equilibra base e altura com $h=\dfrac{2R}{\sqrt{3}}$ e $r=R\sqrt{\dfrac{2}{3}}$; o maior cone inscrito tem $h=\dfrac{4R}{3}$. Lidos a partir da esfera, os dois ótimos são a mesma estrutura: volume proporcional a $r^{2}h$ com $r^{2}$ ligado a $h$ por Pitágoras na meridiana. Em prova, comparar opções concretas ou usar a condição de equilíbrio dada é o caminho sem cálculo diferencial.

Problemas inversos combinam área e volume da mesma esfera ou de esferas relacionadas: dada a razão entre áreas, a razão entre volumes é a potência três meios dela, pois área escala com o quadrado e volume com o cubo. Se uma esfera tem o dobro da área de outra, seu volume é $2\sqrt{2}$ vezes o da menor. Converter razões entre grandezas pelos expoentes certos é a técnica central das comparações avançadas entre esferas.

A casca fina merece atenção quantitativa: uma bola oca de raio externo $10\ \text{cm}$ e espessura $0{,}1\ \text{cm}$ tem volume de material aproximado pela área vezes a espessura, $4\pi\cdot 100\cdot 0{,}1=40\pi\ \text{cm}^{3}$, perto do valor exato da diferença de cubos. A aproximação piora quando a espessura deixa de ser pequena diante do raio, e a questão pode cobrar o valor exato justamente para punir o uso cego da aproximação.

O nível de líquido em tanque esférico com segmento e calota se lê por alturas: abaixo do centro, calota menor; acima do centro, esfera menos calota do topo vazio. Escolher a decomposição com a calota menor das duas economiza conta e erro. Do mesmo modo, o volume entre dois níveis é um segmento esférico, diferença de duas calotas medidas a partir do fundo do tanque.

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM e nos vestibulares, o nível avançado aparece em fusão de bolinhas, bolas ocas, tanques com extremidades hemisféricas, gotas que se juntam e comparações entre planetas e bolas. O enunciado descreve o processo, fundir, dividir, esvaziar, pintar, e a primeira tarefa é decidir o que se conserva: volume na fusão, área na pintura com a mesma tinta, massa na divisão. Escolher a grandeza conservada errada invalida toda a conta seguinte.

As pegadinhas são: somar raios ao fundir esferas, quando se somam os cubos dos raios; supor que a área se conserva na fusão, quando ela diminui; usar o raio externo no volume útil de uma bola oca; e aplicar a aproximação de casca fina quando a espessura é grande. Cada armadilha troca a lei de conservação ou a medida certa por uma parecida, e só a decomposição marcada no desenho separa as duas leituras.

Outra armadilha é o segmento esférico confundido com a calota: segmento tem duas bases circulares e altura entre planos, calota tem uma base e o topo. A área curva dos dois, porém, tem a mesma forma, $2\pi R h$, com $h$ sendo a altura da fatia em cada caso. Quem confunde as alturas, usando a distância ao centro no lugar da altura da fatia, erra área e volume ao mesmo tempo e de forma consistente.

Vale o hábito de conferir fusões e divisões pelos expoentes: fundir oito bolinhas iguais dobra o raio da bola final, não multiplica por oito; dividir uma esfera em oito iguais gera bolinhas de raio metade, com área total dobrada. Se a sua resposta somou raios ou conservou área na fusão, o expoente três foi esquecido no caminho, e a conferência com o caso de oito bolinhas denuncia o erro na hora.

## 5. Exemplo Resolvido Passo a Passo

Oito esferas maciças iguais, de raio $2\ \text{cm}$, são fundidas numa única esfera. Calcule o raio da esfera final e compare a área total antes e depois. Primeiro passo: o volume se conserva e os cubos dos raios se somam, $R^{3}=8\cdot 2^{3}=8\cdot 8=64$, logo $R=4\ \text{cm}$. Fundir oito bolinhas apenas dobra o raio, porque o volume escala com o cubo da medida linear.

Segundo passo: a área de cada bolinha é $4\pi\cdot 4=16\pi\ \text{cm}^{2}$, e as oito somam $128\pi\ \text{cm}^{2}$. A esfera final tem área $4\pi\cdot 16=64\pi\ \text{cm}^{2}$, exatamente metade da área total inicial. O volume ficou, a superfície caiu pela metade: é por isso que gotas se juntam espontaneamente e que material em pó, com área enorme, reage muito mais depressa que o mesmo material em bloco.

O roteiro da fusão fica assim: igualar volumes, somar cubos de raios, extrair a raiz cúbica e só então comparar áreas, que não se conservam. Dividir é o caminho inverso, com o mesmo cuidado. Quem guarda a frase volume conserva, área não, e o expoente três mandando nos raios, resolve fusão, divisão, gota e bolinha com a mesma conta curta e segura.

## Pontos-chave

- Segmento esférico: fatia entre planos paralelos, volume por diferença de calotas e área curva $2\pi R h$.
- Casca esférica: $V=\dfrac{4\pi}{3}(R^{3}-r^{3})$; casca fina aproxima área vezes espessura.
- Fusão conserva volume: $R^{3}$ é a soma dos cubos dos raios; a área total diminui ao fundir.
- Oito bolinhas iguais fundidas dobram o raio; dividir em oito gera raio metade e área total dobrada.
- Razões entre esferas: área escala com o quadrado e volume com o cubo da razão dos raios.

## Fontes

- DOLCE, Osvaldo; POMPEO, José Nicolau. Fundamentos de Matemática Elementar, volume 10: Geometria Espacial. São Paulo: Atual.
- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson et al. Fundamentos de Matemática Elementar, volume 10: Geometria Espacial. São Paulo: Atual.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
