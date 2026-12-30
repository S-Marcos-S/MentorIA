# 21.1 - Princípio Fundamental da Contagem (Fundamentos)

## 1. Intuição e Cenário Real

Quantas roupas diferentes dá para montar com três camisetas e duas calças? Para cada camiseta, há duas calças possíveis, totalizando $3\cdot2=6$ combinações. Não foi preciso listar todas: bastou multiplicar o número de opções de cada escolha. Esse raciocínio simples é o **princípio fundamental da contagem**, também chamado de **princípio multiplicativo**, a base de toda a análise combinatória.

A ideia central é contar sem enumerar. Quando um processo é feito em etapas sucessivas, e o número de possibilidades de cada etapa não depende das escolhas anteriores, o total de resultados é o produto das possibilidades de todas as etapas. Com esse princípio, contamos senhas, placas, cardápios, rotas e ordenações sem escrever lista alguma.

Nesta parte, formalizamos o princípio multiplicativo, distinguimos quando multiplicar e quando somar, e usamos o diagrama de árvore para enxergar por que a multiplicação funciona.

Um exemplo que amarra a parte é o das rotas numa malha de ruas, em que cada caminho é uma sequência de movimentos para a direita e para cima. Contar esses caminhos já não é um produto simples de etapas independentes, porque o número de movimentos de cada tipo é fixo, e a contagem vira uma escolha de posições, uma combinação. Mesmo assim, a leitura em etapas continua útil para entender o problema e perceber por que a ordem dos movimentos importa, mas a quantidade de cada tipo não muda. É a fronteira natural entre o princípio multiplicativo puro e as combinações do próximo tópico.

![Diagrama escuro do princípio fundamental da contagem: etapas sucessivas, multiplicação das possibilidades e soma apenas entre casos excludentes](images/principio-fundamental-da-contagem.svg)

## 2. Fundamentos Básicos

O **princípio fundamental da contagem** afirma: se um processo é realizado em etapas sucessivas, com $n_1$ possibilidades na primeira etapa, $n_2$ na segunda, e assim por diante, e o número de possibilidades de cada etapa é o mesmo qualquer que tenha sido a escolha anterior, então o total de resultados é $n_1\cdot n_2\cdots n_k$. As etapas são as decisões do processo: escolher a camiseta, depois a calça, depois o calçado.

O **diagrama de árvore** visualiza o princípio: cada escolha da primeira etapa abre um ramo, e de cada ramo saem os ramos da segunda etapa. Contar as folhas da árvore é contar os resultados, e a estrutura repetida mostra por que o total é um produto: são $n_1$ grupos com $n_2$ folhas cada, ou seja, $n_1\cdot n_2$ folhas.

Diferente é o **princípio aditivo**: quando os casos são alternativas que se excluem, ligadas pela palavra ou, somamos. Escolher uma camiseta ou uma calça para presentear, com três camisetas e duas calças disponíveis, dá $3+2=5$ opções. Montar um conjunto com uma camiseta e uma calça, ligadas pela palavra e, dá $3\cdot2=6$. A distinção entre e multiplicando e ou somando é o primeiro filtro de qualquer problema de contagem.

Vale reforçar a diferença entre contar resultados e listar resultados. Listar funciona para conjuntos pequenos e serve como conferência, mas explode rapidamente: mil senhas de três dígitos não se listam à mão, e sessenta refeições de cardápio já cansam. O princípio multiplicativo substitui a lista pela estrutura: se cada etapa tem opções constantes, o total é o produto, qualquer que seja o tamanho do conjunto. Essa troca da enumeração pela estrutura é o salto conceitual da combinatória, e ele aparece aqui pela primeira vez de forma explícita e reutilizável.

## 3. Aprofundamento Técnico e Mecanismos

Aplicações imediatas são muitas. Um restaurante com quatro entradas, cinco pratos principais e três sobremesas oferece $4\cdot5\cdot3=60$ refeições completas diferentes, escolhendo um item de cada tipo. Uma senha de três dígitos, com algarismos de zero a nove podendo repetir, tem $10\cdot10\cdot10=1000$ possibilidades. Uma rota com duas estradas para ir de uma cidade a outra e três para continuar até uma terceira pode ser feita de $2\cdot3=6$ maneiras.

Repare na condição essencial: o número de possibilidades de cada etapa deve ser constante, independente das escolhas anteriores. Na senha com repetição permitida, cada posição sempre tem dez opções, qualquer que seja o dígito anterior. Quando a repetição é proibida, o número de opções diminui a cada etapa, mas continua sendo conhecido e igual para qualquer escolha anterior específica: nove opções restantes, depois oito, e o produto continua válido, tema da próxima parte.

Também é importante definir o que conta como resultado diferente. Trocar a ordem das etapas de escolha não muda o total, mas trocar a ordem dos elementos escolhidos pode ou não gerar resultado novo, conforme o problema. Essa definição, lida com atenção no enunciado, é o que separa a contagem correta da contagem que conta cada resultado duas vezes.

Também é instrutivo comparar contagens com e sem repetição lado a lado. Senhas de três dígitos têm mil possibilidades com repetição e setecentas e vinte sem repetição; a diferença, duzentas e oitenta, são as senhas com algum dígito repetido. Essa comparação mostra o peso de cada restrição e ajuda a julgar plausibilidade: restringir nunca aumenta o total, e uma resposta maior que o total sem restrição está certamente errada, qualquer que seja o caminho usado para chegar até ela durante a resolução da questão.

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM, o princípio fundamental da contagem aparece em problemas de senhas, placas, cardápios, combinações de roupas, rotas e códigos, geralmente com uma restrição simples que ajusta o número de opções de alguma etapa. A resolução é montar o produto das etapas com cuidado, lendo cada restrição antes de escrever o fator correspondente.

As pegadinhas clássicas são três. Primeira: somar quando deveria multiplicar, ou o contrário, confundindo o e das etapas sucessivas com o ou dos casos alternativos. Segunda: esquecer uma etapa do processo, como a escolha da sobremesa no cardápio, subcontando o total. Terceira: contar opções proibidas pelo enunciado, como dígitos repetidos numa senha que exige dígitos distintos, supercontando o total.

Também é comum errar o número de opções de uma etapa com restrição de posição, como o primeiro algarismo de um número, que não pode ser zero. Nesses casos, a etapa restrita deve ser contada primeiro, ou com o ajuste explícito, para o produto refletir exatamente as possibilidades permitidas.

Outro cuidado é identificar corretamente as etapas. Etapa é cada decisão que compõe o resultado, nem mais, nem menos. Num código com letra e dois algarismos, são três etapas; num conjunto de roupa com camiseta, calça e calçado, também três. Inventar uma etapa que o problema não tem infla o produto, e omitir uma etapa real subconta o total. Antes de multiplicar, vale escrever as etapas em palavras, na ordem em que o resultado é montado, e só depois atribuir o número de opções a cada uma delas.

## 5. Exemplo Resolvido Passo a Passo

Um código é formado por uma letra, entre as $26$ do alfabeto, seguida de dois algarismos, de $0$ a $9$, podendo repetir. Quantos códigos diferentes existem? E se a letra for vogal?

Passo um: identifique as etapas. São três escolhas sucessivas: a letra, o primeiro algarismo e o segundo algarismo. Como a repetição de algarismos é permitida, cada etapa de algarismo tem sempre dez opções, independente das escolhas anteriores.

Passo dois: aplique o princípio multiplicativo. O total é $26\cdot10\cdot10=2600$ códigos diferentes. Repare que não listamos código algum: o produto das possibilidades de cada etapa já entrega a contagem completa.

Passo três: com a letra restrita às cinco vogais, a primeira etapa passa a ter cinco opções, e o total vira $5\cdot10\cdot10=500$ códigos. A restrição alterou apenas o fator da etapa correspondente, mantendo a estrutura do produto. É assim que restrições simples são incorporadas: ajustando o número de opções da etapa afetada.

## 6. Estratégia e Síntese

A estratégia do princípio fundamental da contagem é decompor o processo em etapas, contar as opções de cada uma já com as restrições aplicadas e multiplicar. Antes disso, decida se o problema é de multiplicação, com etapas ligadas pelo e, ou de soma, com casos alternativos ligados pelo ou, e defina com precisão o que conta como resultado diferente.

Com esse roteiro, cardápios, códigos, rotas e combinações de roupas viram produtos curtos e seguros. Na próxima parte, tratamos das restrições que mudam o número de opções ao longo das etapas, como proibição de repetição, algarismos em posições especiais e senhas e placas com regras próprias.

Por fim, o princípio multiplicativo é a base silenciosa de fórmulas que virão depois. Permutações, arranjos e combinações são produtos de etapas com restrições específicas, e a probabilidade em espaços equiprováveis é uma razão entre duas contagens feitas por esse princípio. Quem domina a leitura em etapas agora vai reconhecer a mesma estrutura em todos esses assuntos, em vez de decorar cada fórmula como se fosse um fato isolado e sem relação com os demais.

## Pontos-chave

- Princípio multiplicativo: etapas sucessivas com opções constantes têm total igual ao produto das opções.
- Etapas ligadas pelo e multiplicam; casos alternativos ligados pelo ou somam.
- O diagrama de árvore mostra o produto: grupos iguais de folhas em cada etapa.
- Restrições ajustam o fator da etapa afetada, mantendo a estrutura do produto.
- Defina o que conta como resultado diferente antes de montar a contagem.

## Fontes

- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson; HAZZAN, Samuel. Fundamentos de Matemática Elementar: Combinatória e Probabilidade. São Paulo: Atual.
- MORGADO, Augusto César et al. Análise Combinatória e Probabilidade. Rio de Janeiro: SBM.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
