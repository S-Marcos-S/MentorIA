# 09 - Análise Combinatória, Probabilidade e Proporcionalidade

## 1. Intuição e Cenário Real

Imagine montar uma senha, escolher a escalação de um time, decidir quantas combinações de sabores uma pizzaria oferece ou estimar a chance de chover no fim de semana. Em todas essas situações, a pergunta central é a mesma: de quantas maneiras algo pode acontecer, e qual é a chance de um resultado específico ocorrer? A **análise combinatória** é a arte de contar possibilidades sem precisar listar uma por uma, enquanto a **probabilidade** transforma essa contagem em uma medida de chance, sempre entre zero e um. Já a **proporcionalidade** responde a outra pergunta do cotidiano: quando uma grandeza muda, como a outra reage? Se um carro consome combustível a uma taxa constante, dobrar a distância dobra o consumo; se mais operários trabalham numa obra, o prazo diminui. Esses três temas aparecem juntos no ENEM porque compartilham a mesma lógica: raciocinar sobre relações e possibilidades em situações reais, com contas curtas, mas interpretação cuidadosa do enunciado. Quem domina a pergunta certa antes de aplicar a fórmula resolve a maioria das questões com segurança.

## 2. Fundamentos Básicos

O ponto de partida da contagem é o **princípio fundamental da contagem**, também chamado de princípio multiplicativo: se uma decisão é tomada em etapas sucessivas, e a primeira etapa tem a possibilidades, a segunda tem b possibilidades, e assim por diante, o total de maneiras é o produto a × b × c. Se um restaurante oferece 3 entradas, 4 pratos principais e 2 sobremesas, há 3 × 4 × 2 = 24 refeições completas diferentes. Quando as alternativas são exclusivas, isto é, escolhe-se uma coisa ou outra, aplica-se o **princípio aditivo**: somam-se as possibilidades de cada caso. A palavra "e" costuma indicar multiplicação entre etapas; a palavra "ou", entre casos que não se sobrepõem, costuma indicar soma.

A ferramenta algébrica da contagem é o **fatorial**: n! = n × (n − 1) × (n − 2) × ... × 1, com a convenção 0! = 1. Assim, 5! = 120 e 4! = 24. O fatorial aparece sempre que ordenamos elementos distintos, porque a primeira posição pode ser ocupada de n maneiras, a segunda de n − 1, e assim sucessivamente.

Na **probabilidade clássica**, consideramos um **experimento aleatório**, cujo resultado não pode ser previsto com certeza, o **espaço amostral**, que reúne todos os resultados possíveis, e um **evento**, que é qualquer subconjunto do espaço amostral. Quando todos os resultados têm a mesma chance de ocorrer, dizemos que o espaço é **equiprovável**, e a probabilidade de um evento A é P(A) = n(A) / n(Ω), ou seja, casos favoráveis divididos pelos casos possíveis. No lançamento de um dado honesto, a probabilidade de sair número par é 3/6 = 1/2.

Na **proporcionalidade**, comparamos grandezas por meio de uma **razão**, que é a divisão entre dois valores, e de uma **proporção**, que é a igualdade entre duas razões. Duas grandezas são **diretamente proporcionais** quando crescem ou diminuem na mesma razão, mantendo constante a divisão entre elas. São **inversamente proporcionais** quando uma cresce e a outra diminui de modo que o produto entre elas permanece constante, como velocidade e tempo numa viagem de distância fixa.

## 3. Aprofundamento Técnico e Mecanismos

A decisão mais importante da combinatória é responder: a ordem dos elementos importa? Se todos os elementos disponíveis são usados e apenas a ordem muda, temos uma **permutação simples**: P(n) = n!. Cinco livros distintos numa prateleira podem ser ordenados de 5! = 120 maneiras. Quando há elementos repetidos, muitas ordenações ficam idênticas na aparência, e dividimos pelo fatorial de cada repetição: é a **permutação com repetição**, P = n! / (a! × b! × c!). Os anagramas da palavra BANANA, com três letras A e duas letras N, são 6! / (3! × 2!) = 60. Na **permutação circular**, os elementos se organizam em círculo, como pessoas em volta de uma mesa redonda, e rotações do conjunto inteiro não geram uma disposição nova; por isso, o total é (n − 1)!. Quatro pessoas numa mesa circular sentam-se de (4 − 1)! = 6 maneiras.

Quando escolhemos parte dos elementos e a ordem importa, usamos o **arranjo simples**: A(n, k) = n! / (n − k)!. É o caso do pódio: entre 8 atletas, os três primeiros lugares podem ser ocupados de 8 × 7 × 6 = 336 maneiras, porque trocar o campeão com o vice gera uma classificação diferente. Quando escolhemos parte dos elementos e a ordem não importa, usamos a **combinação simples**: C(n, k) = n! / (k! × (n − k)!). Formar uma comissão de 3 pessoas entre 10 é combinação, pois a comissão formada por Ana, Bruno e Carla é a mesma qualquer que seja a ordem de escolha: C(10, 3) = 120. Repare que a combinação é o arranjo dividido por k!, porque cada grupo de k elementos foi contado k! vezes, uma para cada ordem possível.

![Árvore de decisão: a ordem importa? Permutação, arranjo, combinação e probabilidade](images/arvore-de-decisao.webp)

Na probabilidade, três relações resolvem quase tudo. O **evento complementar** é o "não acontecer": P(não A) = 1 − P(A), ferramenta ideal para perguntas com "pelo menos um", pois basta calcular a probabilidade de nenhum ocorrer e subtrair de um. A **união** de eventos, o "A ou B", obedece a P(A ∪ B) = P(A) + P(B) − P(A ∩ B), subtraindo a **interseção** para não contar duas vezes quem pertence aos dois eventos, como o rei de copas numa carta que seja rei ou copas. A **probabilidade condicional**, escrita P(A|B), mede a chance de A sabendo que B já ocorreu: P(A|B) = P(A ∩ B) / P(B). Nela, o espaço amostral encolhe: passamos a olhar apenas dentro do universo de B. Em retiradas sem reposição, a condicional aparece naturalmente, porque o total de elementos diminui a cada retirada.

Na proporcionalidade, a **regra de três simples** resolve problemas com duas grandezas e três valores conhecidos, dos quais se descobre o quarto. Se as grandezas são diretamente proporcionais, multiplicamos em cruz; se são inversamente proporcionais, igualamos os produtos, porque o produto é constante. Na **regra de três composta**, com três ou mais grandezas, o caminho seguro é comparar cada grandeza com aquela que contém a incógnita, decidindo uma a uma se a relação é direta ou inversa, ou então calcular a taxa unitária: quanto uma máquina produz por hora, quanto um operário rende por dia. A divisão em **partes proporcionais** reparte um total segundo pesos: somam-se os pesos, descobre-se o valor de cada parte e multiplica-se pelo peso de cada um.

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM raramente pede a fórmula pura; ele apresenta uma situação — senhas, comissões, sorteios, escalas de trabalho, receitas, consumo — e cobra a tradução do texto para a ferramenta certa. A primeira pegadinha é confundir arranjo com combinação: cargos diferentes, pódio, senha e fila indicam ordem importante; comissão, equipe, grupo e escolha de sabores indicam ordem irrelevante. A segunda é esquecer restrições: dígitos que não podem repetir, zero que não pode abrir um número, pessoas que precisam ficar juntas ou separadas. Nesses casos, trate o bloco como um único elemento ou conte o total e subtraia os casos proibidos. A terceira pegadinha é a reposição: retirar com reposição mantém o total constante; sem reposição, o denominador muda, e muitos candidatos erram ao repetir a fração inicial.

Na probabilidade, desconfie de espaços não equiprováveis: se os resultados não têm a mesma chance, a razão entre casos favoráveis e possíveis não vale diretamente, e é preciso ponderar pelos dados do enunciado, como áreas, porcentagens ou frequências em tabela. Em tabelas de dupla entrada, a condicional exige restringir o universo à linha ou coluna indicada, erro clássico de quem divide pelo total geral. Na proporcionalidade, a armadilha maior é supor proporcionalidade onde ela não existe: uma corrida de aplicativo com taxa fixa mais valor por quilômetro cresce com a distância, mas o dobro da distância não custa o dobro. Também é comum inverter a relação: mais trabalhadores significam menos dias, e montar a regra de três como se fosse direta produz uma resposta absurda, que uma checagem de bom senso denunciaria. Por fim, atenção às unidades: converter horas em minutos e quilômetros em metros antes de montar a proporção evita erros silenciosos.

## 5. Exemplo Resolvido Passo a Passo

Uma urna contém 4 bolas brancas e 6 bolas pretas, todas idênticas ao tato. Retiram-se duas bolas ao acaso, sem reposição. Qual é a probabilidade de sair pelo menos uma bola branca?

Primeiro passo: reconhecer o "pelo menos uma" como convite ao complementar. É mais fácil calcular a probabilidade de nenhuma bola branca sair, isto é, as duas serem pretas, e subtrair de um. Segundo passo: contar os casos. O total de pares possíveis é a combinação de 10 bolas tomadas 2 a 2, pois a ordem da retirada não cria um par novo: C(10, 2) = 45. Os pares sem nenhuma branca são os pares formados só com as 6 pretas: C(6, 2) = 15. Terceiro passo: montar a probabilidade complementar. A chance de nenhuma branca é 15/45 = 1/3; logo, a chance de pelo menos uma branca é 1 − 1/3 = 2/3, aproximadamente 66,7%. Quarto passo: conferir pelo caminho direto. Os pares com exatamente uma branca são 4 × 6 = 24, e os pares com duas brancas são C(4, 2) = 6, totalizando 30 pares favoráveis em 45, ou seja, 30/45 = 2/3. Os dois caminhos concordam, o que confirma o resultado e mostra a força de combinar contagem e probabilidade na mesma questão.

## Pontos-chave

- Antes de qualquer fórmula, pergunte se a ordem importa: importa e usa todos, permutação; importa e usa parte, arranjo; não importa, combinação; etapas sucessivas multiplicam pelo princípio fundamental da contagem.
- Permutação com repetição divide pelo fatorial de cada repetição, e a circular usa (n − 1)!, porque rotações do círculo não geram disposição nova.
- Probabilidade clássica é casos favoráveis sobre casos possíveis, válida em espaço equiprovável; complementar resolve o "pelo menos um", união subtrai a interseção e condicional restringe o universo ao evento já ocorrido.
- Grandezas diretamente proporcionais mantêm a divisão constante; inversamente proporcionais mantêm o produto constante, e essa decisão vem antes da regra de três.
- No ENEM, confira restrições, reposição, unidades e bom senso da resposta: a maioria dos erros nasce da interpretação, não da conta.

## Fontes

- BRASIL. Ministério da Educação. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: Instituto Nacional de Estudos e Pesquisas Educacionais Anísio Teixeira.
- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson; HAZZAN, Samuel. Fundamentos de Matemática Elementar, volume 5: Combinatória e Probabilidade. São Paulo: Atual.
- LIMA, Elon Lages; CARVALHO, Paulo Cezar Pinto; WAGNER, Eduardo; MORGADO, Augusto César. A Matemática do Ensino Médio, volume 2. Rio de Janeiro: SBM.
