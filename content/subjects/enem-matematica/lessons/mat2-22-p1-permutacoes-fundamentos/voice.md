# Podcast da Aula — 22.1 - Permutações (Fundamentos)

- Matéria: Matemática
- Tema: Permutações
- Formato: Podcast 2 Apresentadores (Clara & Lucas)
- Duração estimada: 6 minutos

## Roteiro / transcrição

**Clara:** Quatro amigos vão tirar uma foto em fila, trocando de lugar entre si. Quantas fotos diferentes eles conseguem fazer? A resposta é vinte e quatro, e a ferramenta que conta isso se chama permutação: ordenar todos os elementos de um conjunto, usando cada um uma única vez.

**Lucas:** E com cinco amigos já são cento e vinte fotos. Com dez pessoas numa fila, mais de três milhões e meio de ordens. A contagem cresce muito rápido, então listar na mão deixa de ser opção bem cedo.

**Clara:** A base de tudo é o princípio fundamental da contagem: se uma decisão acontece em etapas, multiplicamos as possibilidades de cada etapa. Para a primeira posição da foto, há quatro escolhas; para a segunda, três; depois duas, depois uma. Quatro vezes três vezes dois vezes um dá vinte e quatro.

**Lucas:** Esse produto decrescente tem nome próprio: fatorial. Quatro fatorial é vinte e quatro, cinco fatorial é cento e vinte, seis fatorial é setecentos e vinte, sete fatorial é cinco mil e quarenta. Vale decorar esses primeiros valores, porque eles aparecem o tempo todo.

**Clara:** E tem um detalhe que parece estranho: zero fatorial é igual a um, por definição. Não é zero. Essa convenção mantém as fórmulas da combinatória funcionando nos casos extremos, então guarde: zero fatorial vale um.

**Lucas:** A fórmula da permutação simples é direta: o número de maneiras de ordenar n elementos distintos é n fatorial. Mas ela só vale quando três condições estão satisfeitas: elementos distintos, todos usados e ordem importando.

**Clara:** O exemplo clássico é o anagrama, qualquer sequência formada com todas as letras de uma palavra, tenha significado ou não. A palavra livro tem cinco letras distintas, então admite cento e vinte anagramas. Escola tem seis letras distintas, setecentos e vinte anagramas.

**Lucas:** E quando há restrição de posição, a estratégia é fixar primeiro o que está determinado. Anagramas de livro começando com a letra ele: fixada a primeira letra, restam quatro para ordenar, quatro fatorial, vinte e quatro anagramas.

**Clara:** Se a restrição é começar com vogal, contamos as opções da primeira posição: duas vogais, i e o. Para cada uma, as outras quatro letras se ordenam de vinte e quatro maneiras. Dois vezes vinte e quatro, quarenta e oito anagramas começando com vogal.

**Lucas:** Outra situação frequente é a de elementos que devem ficar juntos. Numa fila de cinco pessoas, se Ana e Bruno querem ficar lado a lado, amarramos os dois num bloco único. Passamos a ordenar quatro unidades: o bloco e as outras três pessoas.

**Clara:** Quatro unidades se ordenam de vinte e quatro maneiras. Mas dentro do bloco, Ana e Bruno podem trocar de lugar, gerando duas ordens internas. O total é vinte e quatro vezes dois, quarenta e oito filas. Esquecer a permutação interna do bloco é um dos erros mais comuns.

**Lucas:** Também vale simplificar frações de fatoriais sem calcular números gigantes. Oito fatorial dividido por seis fatorial é só oito vezes sete, cinquenta e seis, porque a parte final cancela. Cancele primeiro, calcule depois.

**Clara:** No ENEM, a permutação vem disfarçada: ordem de apresentação de trabalhos, disposição de objetos numa vitrine, sequência de tarefas, formação de filas. O sinal é todos os elementos participando, com a ordem gerando resultados diferentes.

**Lucas:** As pegadinhas são previsíveis: aplicar n fatorial quando nem todos os elementos são usados, quando há elementos repetidos, esquecer a ordem interna do bloco e tratar zero fatorial como zero. Confira sempre as três condições antes de usar a fórmula.

**Clara:** Um exemplo completo para fechar: seis trabalhos de feira de ciências, com o trabalho A obrigatoriamente primeiro e os trabalhos B e C um logo após o outro. Fixado o A, restam cinco trabalhos, e B e C viram um bloco.

**Lucas:** As unidades a ordenar são o bloco e os trabalhos D, E e F: quatro unidades, vinte e quatro ordens. Dentro do bloco, B e C trocam de lugar: duas possibilidades. Total, quarenta e oito ordens de apresentação.

**Clara:** Sem nenhuma restrição, seriam seis fatorial, setecentas e vinte ordens. As duas condições reduziram bastante o total, e essa comparação de grandeza é uma ótima conferência de sanidade para qualquer resposta.

**Lucas:** Resumindo: permutação simples ordena todos os elementos distintos e vale n fatorial. Restrição de posição se resolve fixando o elemento determinado, e elementos juntos formam um bloco com permutação interna própria.

**Clara:** E a pergunta que decide o modelo continua sendo a mesma: todos os elementos entram na ordenação, são todos distintos e a ordem importa? Se as três respostas forem sim, é permutação simples, sem hesitar.
