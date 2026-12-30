# Podcast da Aula — 19.2 - Sistema Linear Homogêneo (Aprofundamento)

- Matéria: Matemática
- Tema: Sistema Linear Homogêneo
- Formato: Podcast 2 Apresentadores (Clara & Lucas)
- Duração estimada: 6 minutos

## Roteiro / transcrição

**Clara:** Quando o determinante zera, existem infinitas soluções, e o trabalho passa a ser descrever todas elas de forma organizada, e não apenas exibir um exemplo solto qualquer. Esse cuidado, repetido em cada questão, é o que transforma um tema aparentemente simples em ponto garantido na prova, sem depender de sorte ou de memória de última hora.

**Lucas:** Essa descrição completa é a solução geral: uma expressão com parâmetros livres que gera cada solução do sistema quando os parâmetros assumem valores reais quaisquer, sem exceção. E vale registrar o raciocínio por escrito, mesmo em questão de múltipla escolha, porque a conferência posterior fica muito mais rápida e segura para quem resolve.

**Clara:** Por exemplo, dizer que as soluções de x mais y igual a zero são t e menos t descreve todas de uma vez, incluindo a trivial, que aparece quando t vale zero. Repare que nenhum passo aqui é decorado sem motivo: cada conclusão vem da solução trivial, do determinante ou do posto, sempre com justificativa curta e verificável.

**Lucas:** O procedimento é escalonar o sistema. Como os termos independentes são nulos e continuam nulos, trabalhamos só com a matriz dos coeficientes, sem coluna extra para acompanhar. Quem treina esse roteiro em poucos exemplos bem escolhidos passa a reconhecer o caso do sistema quase de imediato, antes mesmo de terminar a primeira conta.

**Clara:** Ao final do escalonamento, cada equação não nula tem uma incógnita principal, a do pivô, que será expressa em função das demais incógnitas do sistema homogêneo. E se surgir dúvida entre dois casos, volte à definição e teste uma solução concreta: a definição nunca mente, mesmo quando a intuição inicial aponta para o lado errado.

**Lucas:** As incógnitas sem pivô são as livres: elas recebem parâmetros, como t ou s, e as principais são escritas em função desses parâmetros, fechando a solução geral. No fim, é essa combinação de definição clara, critério objetivo e conferência rápida que faz o sistema homogêneo render pontos com pouco esforço em qualquer prova.

**Clara:** O número de parâmetros é o grau de liberdade, dado pelo número de incógnitas menos o posto. Grau zero é só a trivial; grau um é uma reta pela origem.

**Lucas:** No exemplo x mais y mais z igual a zero, com x menos y igual a zero, a solução geral saiu t, t, menos dois t: grau de liberdade um, como esperado.

**Clara:** Um teorema muito útil: todo sistema homogêneo com mais incógnitas que equações admite solução não trivial, porque sobra pelo menos uma incógnita livre após o escalonamento.

**Lucas:** Isso dispensa determinante em duas equações com três incógnitas: a solução não trivial está garantida, e o trabalho é só descrever a solução geral do sistema.

**Clara:** É o que acontece ao procurar um vetor perpendicular a dois vetores dados: as condições formam um sistema homogêneo dois por três, e a solução geral dá a direção.

**Lucas:** O recíproco não vale: mais equações que incógnitas não garante só a trivial, porque as equações podem ser redundantes e o posto pode ficar menor que o número de incógnitas.

**Clara:** No exemplo resolvido, a segunda equação era o dobro da primeira, o posto ficou um, e o grau de liberdade saiu dois: soluções formando um plano pela origem.

**Lucas:** A solução geral ficou t menos dois s, s, t, com dois parâmetros livres. A trivial corresponde a s e t iguais a zero, dentro da descrição, sem ser excluída.

**Clara:** A pegadinha clássica é exibir uma solução não trivial e parar, quando o enunciado pede todas as soluções. Exemplo não é descrição completa, e a banca sabe disso.

**Lucas:** Outra pegadinha é contar o grau de liberdade pelo número de equações, e não pelo posto. Equação redundante não reduz liberdade nenhuma, porque não traz informação nova.

**Clara:** E confira sempre a solução geral substituindo a expressão paramétrica nas equações originais: cada uma deve virar identidade em t, válida para todo valor do parâmetro.

**Lucas:** Cada parâmetro livre corresponde a uma direção básica do conjunto-solução, obtida fazendo esse parâmetro valer um e os demais valerem zero na solução geral.

**Clara:** Toda solução do homogêneo é combinação dessas direções básicas, com coeficientes iguais aos valores dos parâmetros, o que organiza a descrição e facilita qualquer conferência posterior.

**Lucas:** Se o grau de liberdade é dois, há duas direções básicas e o conjunto-solução é o plano gerado por elas, sempre passando pela origem, como manda a solução trivial.

**Clara:** Essa leitura por direções básicas prepara o terreno para a parte avançada, em que somamos uma solução particular a todas essas direções para descrever o sistema completo.

**Lucas:** Com escalonamento, incógnitas livres e grau de liberdade dominados, a próxima parte conecta o homogêneo ao sistema completo e às aplicações práticas do tema.
