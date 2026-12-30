# 22.3 - Permutações (Avançado)

## 1. Intuição e Cenário Real

Até aqui, cada problema de permutação tinha uma única restrição: letras repetidas, um casal junto, uma mesa redonda. As questões mais difíceis combinam várias restrições ao mesmo tempo. Quantos anagramas de uma palavra com letras repetidas começam com vogal e têm duas letras específicas juntas? De quantas maneiras três casais se sentam ao redor de uma mesa redonda de modo que cada casal fique junto, ou, ao contrário, de modo que nenhum casal fique junto? E quantas permutações não deixam nenhum elemento no lugar original, como num amigo secreto em que ninguém pode tirar o próprio nome?

Nesta parte avançada, juntamos as técnicas anteriores e acrescentamos três ideias novas: a **alternância** em círculo, a **inclusão-exclusão** para restrições simultâneas do tipo "nenhum junto" e as **permutações caóticas**, também chamadas de desarranjos. O fio condutor é o mesmo de sempre: transformar o problema numa contagem de unidades, posições ou casos, sem contar nada duas vezes nem deixar casos de fora.

![Mesa redonda com três casais alternados e diagrama de amigo secreto sem ninguém no lugar original](images/permutacoes-avancado.svg)

## 2. Fundamentos Básicos

Comecemos combinando repetição e vizinhança. Quantos anagramas da palavra BANANA têm as duas letras N juntas? Amarramos os dois Ns num bloco, como se fossem uma letra nova. Passamos a ordenar cinco unidades: o bloco NN, o B e os três As idênticos. Como há repetição dos As, o total é $\dfrac{5!}{3!} = 20$ anagramas. Repare que o bloco de letras iguais não tem permutação interna visível, pois trocar os dois Ns não muda a sequência. Se o bloco fosse formado por letras distintas, multiplicaríamos pela ordem interna.

E quantos anagramas de BANANA começam com vogal e terminam com consoante? Tratamos por casos, conforme a letra inicial. Começando com A e terminando com B, restam no meio as letras A, A, N, N, que se ordenam de $\dfrac{4!}{2!\,2!} = 6$ maneiras. Começando com A e terminando com N, restam A, A, B, N no meio: $\dfrac{4!}{2!} = 12$ maneiras. Somando os casos, são dezoito anagramas. A lição é que restrições nas duas extremidades pedem divisão em casos pela letra fixada, sempre recalculando as repetições do miolo.

A **alternância** aparece quando dois tipos de elementos devem se intercalar. Numa fila com quatro homens e quatro mulheres, alternando os sexos, há dois padrões possíveis: começar com homem ou começar com mulher. Em cada padrão, os homens se ordenam de $4!$ maneiras nas suas posições e as mulheres de $4!$ nas delas, totalizando $2 \cdot 4! \cdot 4! = 1152$ filas. Em círculo, a alternância exige quantidades iguais dos dois tipos; fixando uma pessoa como referência, as posições de cada tipo ficam determinadas e restam apenas as permutações internas de cada grupo.

## 3. Aprofundamento Técnico e Mecanismos

O salto de dificuldade está nas restrições do tipo "nenhum". Considere três casais sentados ao redor de uma mesa redonda, com a condição de que nenhum casal fique junto. A contagem complementar simples não basta, porque subtrair os casos em que um casal específico está junto subtrai duas vezes os casos em que dois casais estão juntos. A ferramenta é o **princípio da inclusão-exclusão**: somamos o total, subtraímos os casos com pelo menos um casal junto contados casal a casal, somamos de volta os casos com dois casais juntos, subtraímos os com os três juntos, alternando os sinais.

Vamos às contas. Total em círculo: $(6-1)! = 120$. Para um casal específico junto, formamos um bloco e restam cinco unidades em círculo: $(5-1)! \cdot 2! = 48$ disposições; como há três casais, subtraímos $3 \cdot 48 = 144$. Para dois casais específicos juntos, formamos dois blocos e restam quatro unidades: $(4-1)! \cdot 2! \cdot 2! = 24$ disposições; há três escolhas de quais dois casais, então somamos $3 \cdot 24 = 72$. Para os três casais juntos, são três blocos em círculo: $(3-1)! \cdot 2!^3 = 16$ disposições, que subtraímos. Resultado: $120 - 144 + 72 - 16 = 32$ disposições em que nenhum casal fica junto. O sinal alternado corrige exatamente as contagens repetidas em cada etapa.

A mesma ideia resolve o **amigo secreto**: de quantas maneiras $n$ pessoas podem tirar nomes de modo que ninguém tire o próprio? É a **permutação caótica** ou desarranjo, denotada por $D_n$. Por inclusão-exclusão, $D_n = n! \left(1 - \dfrac{1}{1!} + \dfrac{1}{2!} - \dfrac{1}{3!} + \cdots + \dfrac{(-1)^n}{n!}\right)$. Para quatro pessoas, $D_4 = 24 \cdot \left(1 - 1 + \dfrac{1}{2} - \dfrac{1}{6} + \dfrac{1}{24}\right) = 9$. Para cinco, $D_5 = 44$. Existe também a recorrência $D_n = (n-1)(D_{n-1} + D_{n-2})$, com $D_1 = 0$ e $D_2 = 1$, que gera a sequência $0, 1, 2, 9, 44, 265$. Um fato curioso: a fração de permutações caóticas tende a $1/e$, cerca de trinta e sete por cento, qualquer que seja o tamanho do grupo a partir de algumas pessoas. Num amigo secreto com vinte participantes, a chance de um sorteio válido sair de primeira é praticamente a mesma que com dez.

Outra combinação frequente é a de elementos idênticos em círculo, como contas coloridas num colar. Aqui é preciso cautela: a fórmula $(n-1)!$ pressupõe elementos distintos, e com repetições a divisão por rotações nem sempre é exata, porque algumas disposições têm simetria própria. Em prova de ensino médio, esse caso costuma aparecer apenas com elementos distintos ou com estrutura simples, como alternância de duas cores em quantidades iguais. Reconhecer o limite da fórmula também faz parte do domínio do tema.

Por fim, problemas de permutação com restrições múltiplas podem ser atacados pela estratégia de **fixar o mais restrito primeiro**: quem tem lugar marcado, quem precisa ficar na extremidade, quem não pode vizinhar com ninguém. Cada fixação reduz o problema a um modelo conhecido. Quando dois caminhos de contagem são possíveis, como inclusão-exclusão e contagem direta por casos, conferir um pelo outro é a melhor proteção contra erro.

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM, o nível avançado de permutações aparece em questões contextualizadas com duas restrições combinadas: ordem de apresentações com um grupo que se apresenta junto e outro que não pode abrir o evento, disposição de produtos numa prateleira circular, anagramas com letras repetidas e condição nas extremidades. Vestibulares tradicionais e concursos cobram também inclusão-exclusão e desarranjos de forma mais direta.

A pegadinha central é a contagem dupla disfarçada. Ao subtrair casos indesejados, verifique se um mesmo caso foi subtraído mais de uma vez; se foi, a inclusão-exclusão é obrigatória. Outra armadilha é aplicar o método do bloco a letras iguais multiplicando por permutação interna que não existe visualmente, ou esquecer a ordem interna quando as letras do bloco são distintas. Em círculo com casais, o erro típico é tratar a mesa como fila, usando $n!$ em vez de $(n-1)!$, e depois ainda esquecer que o bloco reduz o número de unidades antes de aplicar a fórmula circular.

Na alternância, confira se as quantidades permitem o padrão: em fila, os dois tipos podem diferir de no máximo um; em círculo, precisam ser iguais. E nos desarranjos, não confunda "ninguém no lugar original" com "todos trocados de lugar dois a dois": para quatro elementos, os desarranjos são nove, enquanto as trocas em pares são apenas três.

Uma estratégia de prova valiosa é testar a fórmula num caso pequeno que você consegue listar. Se a questão fala de seis pessoas e casais, reduza mentalmente para quatro pessoas e dois casais, enumere ou calcule pelos dois métodos e veja se a sua fórmula reproduz o caso pequeno. Esse teste de sanidade captura quase todos os erros de modelo antes que eles custem a questão.

## 5. Exemplo Resolvido Passo a Passo

Quatro casais vão se sentar ao redor de uma mesa redonda. De quantas maneiras eles podem se sentar de modo que cada casal fique junto?

Passo um: transformar cada casal num bloco. Temos quatro blocos para dispor em círculo, o que pode ser feito de $(4-1)! = 3! = 6$ maneiras.

Passo dois: contar a ordem interna de cada bloco. Em cada casal, as duas pessoas podem trocar de lado, gerando $2!$ possibilidades por casal. Como são quatro casais independentes, multiplicamos $2!^4 = 16$.

Passo três: combinar as etapas pelo princípio fundamental da contagem: $6 \cdot 16 = 96$ disposições.

Portanto, há noventa e seis maneiras de sentar os quatro casais ao redor da mesa com cada casal junto. Como conferência de grandeza, o total sem restrição é $(8-1)! = 5040$ disposições, e as noventa e seis com todos os casais juntos são uma fração pequena, o que é plausível. Se a pergunta fosse o contrário, nenhum casal junto, o caminho seria a inclusão-exclusão com quatro casais, alternando sinais até o termo em que os quatro blocos estão formados, exatamente como fizemos com três casais na seção anterior.

## Pontos-chave

- Repetição com vizinhança: bloco de letras iguais não tem ordem interna visível; bloco de letras distintas multiplica pela permutação interna.
- Restrições nas duas extremidades pedem divisão em casos, recalculando as repetições do miolo em cada caso.
- Alternância em fila admite diferença de no máximo um entre os tipos; em círculo, exige quantidades iguais.
- "Nenhum junto" com vários grupos pede inclusão-exclusão, alternando sinais para corrigir contagens repetidas.
- Permutação caótica $D_n$ conta os desarranjos, como o amigo secreto sem ninguém tirar o próprio nome: $D_4 = 9$ e $D_5 = 44$.
- Teste a fórmula num caso pequeno listável antes de confiar nela no caso grande.

## Fontes

- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson; HAZZAN, Samuel. Fundamentos de Matemática Elementar: Combinatória e Probabilidade. São Paulo: Atual.
- MORGADO, Augusto César de Oliveira; CARVALHO, João Bosco Pitombeira de; CARVALHO, Paulo Cezar Pinto; FERNANDEZ, Pedro. Análise Combinatória e Probabilidade. Rio de Janeiro: SBM.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
