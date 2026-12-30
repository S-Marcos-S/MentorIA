# 18.1 - Sistemas Lineares: Discussão (Fundamentos)

## 1. Intuição e Cenário Real

Imagine duas condições que precisam valer ao mesmo tempo: o preço de dois produtos soma um valor conhecido e a diferença entre eles é outra quantia. Cada condição é uma equação, e a resposta procurada é o par de valores que satisfaz as duas simultaneamente. Um **sistema linear** é exatamente isso: um conjunto de equações lineares, isto é, de primeiro grau nas incógnitas, que devem ser satisfeitas ao mesmo tempo. Resolver o sistema é encontrar todas as soluções comuns às equações.

Antes de resolver, porém, surge uma pergunta mais básica: quantas soluções existem? Pode haver exatamente uma, infinitas ou nenhuma. **Discutir** um sistema é responder a essa pergunta, classificando-o conforme o número de soluções. Essa classificação orienta todo o trabalho seguinte: se não há solução, não adianta insistir na conta; se há infinitas, a resposta será descrita com um parâmetro livre.

Nesta parte, fixamos os três casos possíveis, a leitura geométrica com retas e o critério do determinante principal, que decide o caso mais comum em uma única conta.

![Diagrama escuro com os três casos da discussão de um sistema linear: SPD com uma única solução, SPI com infinitas soluções e SI sem solução](images/sistemas-lineares-discussao.svg)

## 2. Fundamentos Básicos

Um sistema linear de duas equações e duas incógnitas tem a forma $a_1x+b_1y=c_1$ e $a_2x+b_2y=c_2$, em que os coeficientes e os **termos independentes** $c_1$ e $c_2$ são números conhecidos. Uma **solução** é um par ordenado $(x,y)$ que torna as duas igualdades verdadeiras ao mesmo tempo. Geometricamente, cada equação representa uma reta no plano, e uma solução do sistema é um ponto comum às duas retas.

Há apenas três configurações possíveis entre duas retas, e elas geram a classificação completa. Se as retas são **concorrentes**, cruzam-se em um único ponto: o sistema é **possível e determinado**, abreviado **SPD**, com exatamente uma solução. Se as retas são **coincidentes**, são a mesma reta e todos os seus pontos servem: o sistema é **possível e indeterminado**, **SPI**, com infinitas soluções. Se as retas são **paralelas distintas**, nunca se encontram: o sistema é **impossível**, **SI**, sem solução alguma.

Veja os três casos em exemplos mínimos. O sistema $x+y=5$ e $x-y=1$ é SPD, com solução única $(3,2)$. O sistema $x+y=5$ e $2x+2y=10$ é SPI, pois a segunda equação é o dobro da primeira e qualquer par com soma cinco funciona. Já $x+y=5$ e $x+y=7$ é SI, porque a mesma soma não pode valer cinco e sete ao mesmo tempo.

Vale insistir na diferença entre equação e sistema. Uma equação linear isolada, como $x+y=5$, tem infinitas soluções: qualquer par cuja soma seja cinco. É a segunda equação que restringe o conjunto, selecionando entre aqueles pares os que também satisfazem a nova condição. Pensar no sistema como interseção de conjuntos-solução ajuda a entender os três casos: a interseção de duas retas pode ser um ponto, a reta inteira ou o conjunto vazio, e não existe uma quarta possibilidade. Essa é a razão profunda de a classificação ter exatamente três casos, em qualquer sistema linear, de qualquer tamanho: ou a interseção é vazia, ou tem um único elemento, ou, tendo dois elementos distintos, contém a reta inteira por eles e portanto infinitos elementos.

## 3. Aprofundamento Técnico e Mecanismos

Para decidir o caso sem desenhar, usamos o **determinante principal** $D$, formado pelos coeficientes das incógnitas: $D=a_1b_2-a_2b_1$. Se $D\ne 0$, as retas não são paralelas e o sistema é SPD, com solução única dada pela **regra de Cramer**: $x=D_x/D$ e $y=D_y/D$, em que $D_x$ e $D_y$ são os **determinantes secundários**, obtidos trocando a coluna dos coeficientes de $x$, ou de $y$, pela coluna dos termos independentes.

Se $D=0$, as retas são paralelas ou coincidentes, e o determinante principal sozinho não decide entre SPI e SI. Nesse caso, comparamos as equações: se uma é múltiplo da outra inclusive no termo independente, são coincidentes e o sistema é SPI; se os coeficientes são proporcionais, mas os termos independentes quebram a proporção, são paralelas distintas e o sistema é SI. Equivalentemente, no caso $D=0$, se $D_x=D_y=0$ o sistema tende a ser SPI, e se algum secundário é diferente de zero, é SI, ressalva feita a sistemas degenerados com coeficientes nulos, que pedem inspeção direta.

A mesma lógica vale em três incógnitas: cada equação é um plano no espaço, $D$ é o determinante da matriz dos coeficientes e $D\ne 0$ garante SPD. Com $D=0$, é preciso escalonar para separar SPI de SI, tema da próxima parte.

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM e em vestibulares, a discussão aparece de duas formas: classificar um sistema dado ou determinar o valor de um parâmetro para que ele seja SPD, SPI ou SI. A primeira forma é direta: calcule $D$; se for diferente de zero, SPD; se for zero, compare as equações para decidir entre SPI e SI. A segunda forma, com parâmetro, é o coração da parte dois desta aula.

As pegadinhas clássicas são três. Primeira: concluir SPI só porque $D=0$, esquecendo que SI também tem $D=0$. Segunda: olhar a proporcionalidade só dos coeficientes e ignorar os termos independentes, que são justamente quem separa retas coincidentes de paralelas distintas. Terceira: chamar de solução um par que satisfaz uma equação, mas não a outra; solução de sistema precisa satisfazer todas ao mesmo tempo.

Também vale o cuidado com a linguagem: **possível** significa que existe pelo menos uma solução, e **determinado** significa que ela é única. Por isso SPD e SPI são ambos possíveis, e o SI é o único impossível. Guardar essa leitura dos nomes evita trocar SPI com SI na hora da prova.

Um teste rápido de sanidade acompanha qualquer classificação: exiba uma solução ou prove que ela não existe. Se você afirma que o sistema é SPD, apresente o par e confira nas duas equações. Se afirma SPI, apresente dois pares diferentes que funcionem, o que já prova que há infinitos. Se afirma SI, mostre a contradição, por exemplo subtraindo as equações até obter uma igualdade falsa do tipo $0=2$. Esse hábito de verificar transforma a classificação, que poderia ser um chute entre três siglas, em uma afirmação demonstrada, e é exatamente o tipo de conferência que evita perder a questão por trocar SPI com SI.

## 5. Exemplo Resolvido Passo a Passo

Classifique o sistema formado por $2x+3y=7$ e $4x+6y=14$ e, depois, o sistema $2x+3y=7$ e $4x+6y=10$.

Passo um: calcule o determinante principal, o mesmo nos dois sistemas, pois os coeficientes são iguais: $D=2\cdot 6-4\cdot 3=12-12=0$. Como $D=0$, nenhum dos dois é SPD; restam SPI ou SI, e a decisão está nos termos independentes.

Passo dois: no primeiro sistema, a segunda equação é exatamente o dobro da primeira, inclusive no termo independente, pois $14=2\cdot 7$. As retas são coincidentes, há infinitas soluções e o sistema é SPI: qualquer par $(x,y)$ com $2x+3y=7$, por exemplo $(2,1)$, $(-1,3)$ ou $(5,-1)$, satisfaz as duas equações.

Passo três: no segundo sistema, os coeficientes dobraram, mas o termo independente não acompanhou, pois $10\ne 14$. As retas são paralelas distintas, nenhum par satisfaz as duas equações e o sistema é SI. A lição do exemplo é que, com $D=0$, quem decide é a comparação completa das equações, e não apenas os coeficientes.

## 6. Estratégia e Síntese

A estratégia de discussão cabe em uma sequência curta. Primeiro, monte a matriz dos coeficientes e calcule $D$. Se $D\ne 0$, o sistema é SPD e a regra de Cramer, ou o escalonamento, entrega a solução única. Se $D=0$, pare e compare as equações por inteiro: proporção mantida também nos termos independentes indica SPI, com infinitas soluções descritas por um parâmetro; proporção quebrada indica SI, sem solução.

Essa leitura prepara o terreno para os sistemas com parâmetro, em que o valor do parâmetro muda a classificação, e para o escalonamento, que decide qualquer sistema, quadrado ou não. Quem domina os três casos e o papel de $D$ já resolve a maioria das questões de classificação e reconhece, em segundos, quando uma conta de resolução é inútil porque o sistema nem solução tem.

Em questões de contexto, a classificação tem leitura prática imediata. SPD significa que os dados determinam univocamente as quantidades procuradas, como preços ou medidas. SPI significa que falta informação: os dados são redundantes e infinitas respostas são compatíveis, sendo necessário um dado a mais para fechar a questão. SI significa dados contraditórios: nenhuma resposta satisfaz tudo, e algo no enunciado ou na modelagem está inconsistente. Reconhecer essa leitura ajuda a montar o sistema corretamente a partir do texto, porque o caso esperado orienta a conferência das equações montadas.

## Pontos-chave

- Discutir um sistema é classificá-lo pelo número de soluções: SPD tem uma única, SPI tem infinitas e SI não tem nenhuma.
- Geometricamente, em duas incógnitas, SPD são retas concorrentes, SPI são retas coincidentes e SI são retas paralelas distintas.
- Se o determinante principal $D\ne 0$, o sistema é SPD e a regra de Cramer dá $x=D_x/D$ e $y=D_y/D$.
- Se $D=0$, o caso é SPI ou SI: decide a proporcionalidade completa das equações, incluindo os termos independentes.
- Solução de sistema satisfaz todas as equações ao mesmo tempo; possível quer dizer que existe solução, determinado, que ela é única.

## Fontes

- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson; HAZZAN, Samuel. Fundamentos de Matemática Elementar: Sequências, Matrizes, Determinantes e Sistemas. São Paulo: Atual.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
