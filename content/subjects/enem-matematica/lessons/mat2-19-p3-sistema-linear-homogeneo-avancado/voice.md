# Podcast da Aula — 19.3 - Sistema Linear Homogêneo (Avançado)

- Matéria: Matemática
- Tema: Sistema Linear Homogêneo
- Formato: Podcast 2 Apresentadores (Clara & Lucas)
- Duração estimada: 6 minutos

## Roteiro / transcrição

**Clara:** O sistema homogêneo explica a estrutura de qualquer sistema linear. Dado um sistema completo, o homogêneo associado tem a mesma matriz de coeficientes, com termos independentes zerados. Esse cuidado, repetido em cada questão, é o que transforma um tema aparentemente simples em ponto garantido na prova, sem depender de sorte ou de memória de última hora.

**Lucas:** Se uma ênupla é solução particular do completo e outra resolve o homogêneo associado, a soma das duas também resolve o sistema completo. A conta é somar as igualdades. E vale registrar o raciocínio por escrito, mesmo em questão de múltipla escolha, porque a conferência posterior fica muito mais rápida e segura para quem resolve.

**Clara:** Reciprocamente, a diferença entre duas soluções do completo resolve o homogêneo associado, porque os segundos membros se cancelam na subtração das igualdades. Repare que nenhum passo aqui é decorado sem motivo: cada conclusão vem da solução trivial, do determinante ou do posto, sempre com justificativa curta e verificável.

**Lucas:** Conclusão: fixada uma solução particular, todas as soluções do completo são a particular somada a cada solução do homogêneo, sem faltar nem sobrar nenhuma. Quem treina esse roteiro em poucos exemplos bem escolhidos passa a reconhecer o caso do sistema quase de imediato, antes mesmo de terminar a primeira conta.

**Clara:** Se o homogêneo associado só tem a trivial, o completo tem no máximo uma solução. Se tem grau de liberdade um, o completo possível tem soluções sobre uma reta deslocada. E se surgir dúvida entre dois casos, volte à definição e teste uma solução concreta: a definição nunca mente, mesmo quando a intuição inicial aponta para o lado errado.

**Lucas:** O teorema do posto-nulidade organiza as contagens: posto mais nulidade é igual ao número de incógnitas, sendo a nulidade o grau de liberdade do homogêneo associado. No fim, é essa combinação de definição clara, critério objetivo e conferência rápida que faz o sistema homogêneo render pontos com pouco esforço em qualquer prova.

**Clara:** Uma aplicação clássica é o balanceamento de equações químicas: cada elemento gera uma equação homogênea nos coeficientes, e a solução geral dá os coeficientes a menos de múltiplo.

**Lucas:** Depois ajustamos o múltiplo para obter os menores inteiros positivos, que é a forma final do balanceamento. Fração ou coeficiente negativo não serve como resposta final.

**Clara:** Outra aplicação é a condição sobre parâmetro: solução não trivial em sistema quadrado é determinante igual a zero; fora do quadrado, é posto menor que o número de incógnitas.

**Lucas:** E na pergunta inversa, dada uma solução não trivial conhecida, substituir a ênupla nas equações gera condições diretas sobre o parâmetro, mais simples que o determinante inteiro.

**Clara:** No exemplo da aula, o sistema completo tinha solução particular dois, dois, zero, encontrada tentando z igual a zero e resolvendo o restante do sistema.

**Lucas:** O homogêneo associado tinha solução geral t, t, menos dois t, com posto dois e nulidade um, somando três incógnitas, como manda o posto-nulidade.

**Clara:** Somando particular e homogênea, a solução geral do completo ficou dois mais t, dois mais t, menos dois t: uma reta que não passa pela origem.

**Lucas:** Geometricamente, é a reta do homogêneo deslocada pelo ponto da solução particular, paralela a ela, carregando todas as soluções do sistema completo de uma vez.

**Clara:** A pegadinha estrutural é somar duas soluções do completo esperando outra solução do completo. A soma resolve o sistema com o dobro do segundo membro, não o original.

**Lucas:** Outra pegadinha é concluir que o completo é SPI só porque o homogêneo tem não trivial. O completo ainda pode ser impossível por incompatibilidade dos termos independentes.

**Clara:** E uma solução particular errada desloca a reta inteira de soluções, contaminando toda a descrição, mesmo que o homogêneo associado esteja perfeito e bem resolvido.

**Lucas:** Essa equivalência entre só a trivial, determinante não nulo e matriz invertível é uma das pontes mais usadas da álgebra linear, e vale guardá-la como um bloco único.

**Clara:** Quando o determinante zera, a matriz perde a invertibilidade, o homogêneo ganha direções livres e o completo ou perde a solução ou ganha infinitas, conforme a compatibilidade.

**Lucas:** É a mesma história contada em três linguagens: determinante, posto e geometria de retas e planos, deslocados ou não pela solução particular do sistema completo.

**Clara:** Dominar a tradução entre essas linguagens é o que permite escolher, em cada questão, o caminho mais curto e conferir o resultado pelo caminho vizinho, sem insegurança.

**Lucas:** Com particular, homogênea e posto-nulidade dominados, o sistema homogêneo está completo, do critério do determinante à estrutura geral das soluções de qualquer sistema.
