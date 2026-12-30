# 21.2 - Princípio Fundamental da Contagem (Aprofundamento)

## 1. Intuição e Cenário Real

Na parte anterior, cada etapa tinha sempre o mesmo número de opções, porque a repetição era permitida. Nos problemas mais interessantes, há **restrições**: dígitos não podem repetir, o primeiro algarismo não pode ser zero, a placa tem letras e números em posições fixas, a senha precisa de pelo menos um símbolo. O princípio multiplicativo continua valendo, mas o número de opções de cada etapa passa a exigir atenção.

A boa notícia é que a proibição de repetição não quebra o princípio: se os dígitos devem ser distintos, a primeira posição tem dez opções, a segunda tem nove restantes e a terceira tem oito, qualquer que tenha sido a escolha anterior. O número de opções muda de etapa para etapa, mas continua conhecido e independente de qual foi a escolha específica.

Nesta parte, tratamos de contagens sem repetição, posições especiais e a estratégia de começar pela etapa mais restrita, que organiza os problemas com várias condições simultâneas.

Um formato frequente é o dos números formados com algarismos de um conjunto dado, com condições de paridade, tamanho ou repetição. O procedimento é sempre montar o produto posição por posição, começando pela mais restrita, e separar em casos quando o zero interage com outra condição. Treinar esse formato com conjuntos pequenos, conferindo por listagem quando possível, constrói a intuição de quantos números esperar e torna o erro de fator visível antes da resposta final, porque o total obtido pode ser comparado com o total sem restrição correspondente.

![Diagrama escuro da contagem com restrições: opções diminuindo sem repetição, posição especial do primeiro algarismo e etapa mais restrita primeiro](images/principio-fundamental-da-contagem.svg)

## 2. Fundamentos Básicos

Sem repetição, o produto vira uma sequência decrescente de fatores, exatamente como no fatorial. Senhas de três dígitos distintos têm $10\cdot9\cdot8=720$ possibilidades. Números de três algarismos distintos, com o primeiro diferente de zero, pedem cuidado extra: a primeira posição tem nove opções, de $1$ a $9$; a segunda tem nove opções, pois o zero volta a ser permitido, mas um algarismo já foi usado; a terceira tem oito. Total: $9\cdot9\cdot8=648$ números.

A estratégia geral é **contar primeiro a etapa mais restrita**. Se uma posição tem exigência especial, como ser par, ser vogal ou não ser zero, comece por ela, para que as demais etapas tenham contagem simples e uniforme. Começar pela etapa livre e deixar a restrita para o fim costuma gerar casos separados desnecessários, porque o número de opções restantes da etapa restrita passa a depender do que foi escolhido antes.

Placas de veículos são o exemplo clássico de posições com tipos diferentes: três letras seguidas de quatro algarismos, por exemplo, geram $26^3\cdot10^4$ placas se a repetição for permitida, e o produto se ajusta fator a fator se alguma posição tiver restrição adicional.

Um refinamento importante é perceber que a ordem em que contamos as etapas não precisa ser a ordem natural do resultado. Podemos contar primeiro a posição mais restrita, mesmo que ela seja a última do número ou da senha, porque o produto final não depende da ordem dos fatores. Essa liberdade é o que permite a estratégia da etapa restrita primeiro: reordenamos a contagem para simplificar os fatores, sem alterar o conjunto de resultados contados. Quem entende isso para de brigar com restrições que aparecem no fim do enunciado.

## 3. Aprofundamento Técnico e Mecanismos

Restrições do tipo pelo menos um pedem a técnica do **complementar**: contar o total sem restrição e subtrair os casos proibidos. Senhas de três dígitos com pelo menos um dígito par: total $10^3=1000$, menos as senhas só com dígitos ímpares, $5^3=125$, resultando $875$. Contar diretamente, separando por quantidade de pares, daria muito mais trabalho e mais chance de erro.

Outra situação comum é a contagem com algarismos em ordem ou com soma fixada, em que o princípio multiplicativo puro não basta e é preciso listar casos ou usar combinações. Reconhecer quando o produto direto funciona e quando é preciso separar em casos é parte do amadurecimento no tema: o PFC resolve etapas independentes com opções constantes; dependências fortes entre posições pedem decomposição em casos excludentes, somados pelo princípio aditivo.

Também aparecem problemas de distribuição, como colocar objetos em caixas com escolhas independentes: cada objeto escolhe uma caixa, e o total é o número de caixas elevado ao número de objetos. A leitura correta de quem escolhe quem é o que monta o produto certo, sem inverter base e expoente.

Outro formato é o das senhas com exigência de composição, como pelo menos uma letra e um dígito, em que o complementar precisa subtrair dois tipos de casos proibidos e somar de volta a interseção, se houver. É a inclusão-exclusão trabalhando junto com o complementar, e a organização em casos excludentes é o que mantém a conta sob controle. Escrever os casos em palavras, antes dos números, evita tanto esquecer um tipo proibido quanto subtrair o mesmo caso duas vezes no fechamento da contagem.

## 4. Como o ENEM Cobra e Pegadinhas

As pegadinhas desta etapa são de restrição mal aplicada. Primeira: proibir repetição só em parte das posições, ou aplicar a proibição onde o enunciado permite repetir, alterando todos os fatores. Segunda: esquecer que o zero não pode abrir um número, contando dez opções para a primeira posição de um número de três algarismos. Terceira: começar pela etapa livre e gerar casos desnecessários, com contagem dependente e erro provável.

Quarta: em pelo menos um, contar diretamente e esquecer casos, em vez de usar o complementar. Quinta: inverter base e expoente em distribuição, calculando objetos elevado a caixas quando o correto é caixas elevado a objetos, pois cada objeto faz a escolha. Sexta: tratar posições de tipos diferentes, como letras e algarismos da placa, com o mesmo número de opções.

O antídoto é montar o produto etapa por etapa, escrevendo ao lado de cada fator o motivo daquele número de opções. Se um fator não tem justificativa clara a partir do enunciado, provavelmente está errado.

Também merece atenção a contagem de números com algarismos em condições de paridade, múltiplo ou ordem crescente. Nesses casos, a última posição costuma ser a restrita, no caso da paridade, ou a estrutura inteira pede separação em casos, como nos números com algarismos em ordem estritamente crescente, que correspondem a escolher um conjunto de algarismos e ordená-lo de uma única maneira. Reconhecer quando a ordem dos algarismos já está forçada pela condição evita multiplicar por permutações que não existem no problema.

## 5. Exemplo Resolvido Passo a Passo

Quantos números de quatro algarismos distintos existem? E quantos deles são pares?

Passo um: para o total, conte as posições da esquerda para a direita. O primeiro algarismo não pode ser zero: nove opções. O segundo pode ser zero, mas não repete o primeiro: nove opções. O terceiro: oito opções restantes. O quarto: sete. Total: $9\cdot9\cdot8\cdot7=4536$ números.

Passo dois: para serem pares, o último algarismo deve ser par, e essa é a etapa mais restrita, então contamos por casos. Se o último algarismo é zero, há uma opção para ele, nove para o primeiro, oito para o segundo e sete para o terceiro: $9\cdot8\cdot7=504$ números. Se o último é par diferente de zero, há quatro opções para ele, oito para o primeiro, que não pode ser zero nem repetir o último, oito para o segundo e sete para o terceiro: $4\cdot8\cdot8\cdot7=1792$ números.

Passo três: some os casos excludentes pelo princípio aditivo: $504+1792=2296$ números pares de quatro algarismos distintos. A separação em casos foi necessária porque o zero, sendo par, interage com a restrição do primeiro algarismo.

## 6. Estratégia e Síntese

A estratégia com restrições é: identifique a etapa mais restrita e conte-a primeiro, ajuste os fatores das demais conforme o que já foi usado, separe em casos quando uma restrição interage com outra, como o zero par na última posição, e use o complementar para exigências do tipo pelo menos um.

Com esse repertório, senhas, placas, números com algarismos distintos e distribuições viram produtos organizados e conferíveis. Na próxima parte, avançamos para contagens com casos simultâneos mais complexos, elementos juntos ou separados, e a ponte para arranjos, permutações e combinações.

Por fim, senhas e placas reais misturam tipos de caracteres com regras próprias, como letras em posições fixas e algarismos sem repetição parcial. O procedimento continua o mesmo: uma etapa por posição, opções contadas conforme o tipo e as restrições daquela posição, produto final conferido fator a fator. A leitura atenta do enunciado, posição por posição, é o que separa a contagem correta da contagem quase correta, que costuma errar um único fator do produto.

## Pontos-chave

- Sem repetição, as opções diminuem a cada etapa: $10\cdot9\cdot8$ para três dígitos distintos.
- Conte primeiro a etapa mais restrita para manter as demais contagens simples e uniformes.
- O primeiro algarismo de um número não pode ser zero: nove opções, e o zero volta nas demais posições.
- Pelo menos um se resolve pelo complementar: total sem restrição menos os casos proibidos.
- Casos que interagem, como zero par na última posição, pedem separação e soma pelo princípio aditivo.

## Fontes

- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson; HAZZAN, Samuel. Fundamentos de Matemática Elementar: Combinatória e Probabilidade. São Paulo: Atual.
- MORGADO, Augusto César et al. Análise Combinatória e Probabilidade. Rio de Janeiro: SBM.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
