# Podcast da Aula — 18.1 - Sistemas Lineares: Discussão (Fundamentos)

- Matéria: Matemática
- Tema: Sistemas Lineares: Discussão
- Formato: Podcast 2 Apresentadores (Clara & Lucas)
- Duração estimada: 6 minutos

## Roteiro / transcrição

**Clara:** Discutir um sistema linear é responder a uma pergunta simples: quantas soluções ele tem? Pode ser exatamente uma, infinitas ou nenhuma, e cada caso recebe um nome próprio que a prova cobra o tempo todo.

**Lucas:** Quando há uma única solução, o sistema é possível e determinado, o SPD. Geometricamente, em duas incógnitas, são duas retas concorrentes, que se cruzam em um único ponto do plano.

**Clara:** Quando há infinitas soluções, é possível e indeterminado, o SPI. As duas equações representam a mesma reta, então qualquer ponto dela satisfaz as duas equações ao mesmo tempo, sem exceção.

**Lucas:** E quando não há solução nenhuma, o sistema é impossível, o SI. São retas paralelas distintas: mesma direção, mas nunca se encontram, como no sistema em que x mais y vale cinco e também sete.

**Clara:** Para decidir sem desenhar, calculamos o determinante principal, formado pelos coeficientes das incógnitas. Se ele é diferente de zero, o sistema é SPD e acabou a discussão.

**Lucas:** Com determinante diferente de zero, a regra de Cramer entrega a solução: x é D x sobre D, e y é D y sobre D, trocando a coluna dos coeficientes pela coluna dos termos independentes.

**Clara:** O cuidado aparece quando o determinante principal é zero. Aí o sistema pode ser SPI ou SI, e concluir SPI só pelo zero é a pegadinha mais comum desse assunto inteiro.

**Lucas:** Com D igual a zero, comparamos as equações por inteiro. Se uma é múltiplo da outra inclusive no termo independente, as retas são coincidentes e o sistema é SPI.

**Clara:** Se os coeficientes são proporcionais, mas o termo independente quebra a proporção, as retas são paralelas distintas e o sistema é impossível, sem nenhum par que sirva nas duas equações.

**Lucas:** No exemplo da aula, dois x mais três y igual a sete, com o dobro na segunda equação, deu determinante zero e sistema SPI, porque o catorze também era o dobro do sete.

**Clara:** Trocando o catorze por dez, os coeficientes continuam proporcionais, mas o termo independente não acompanha. O resultado vira SI, e nenhuma conta de resolução vai encontrar solução.

**Lucas:** Repare que solução de sistema precisa satisfazer todas as equações simultaneamente. Um par que funciona em uma equação só não é solução do sistema, por mais bonito que pareça.

**Clara:** A linguagem também ajuda: possível significa que existe pelo menos uma solução, e determinado significa que ela é única. Por isso SPD e SPI são possíveis, e só o SI é impossível.

**Lucas:** Em três incógnitas, cada equação vira um plano no espaço, mas a lógica é a mesma: determinante principal diferente de zero garante solução única, o caso SPD.

**Clara:** Com determinante zero em três incógnitas, quem decide entre SPI e SI é o escalonamento, que mostra se sobra uma equação do tipo zero igual a zero ou zero igual a um número.

**Lucas:** Na prova, a discussão aparece classificando um sistema dado ou pedindo o valor de um parâmetro para cada caso. A primeira forma se resolve com o roteiro desta aula, sem pressa.

**Clara:** O roteiro é curto: calcule D, se for diferente de zero é SPD, se for zero compare as equações completas para separar SPI de SI, sempre incluindo os termos independentes.

**Lucas:** E repare num detalhe que salva tempo: antes de qualquer conta, compare as equações a olho. Se uma é múltiplo evidente da outra, a classificação sai na hora, sem determinante. O determinante entra quando a proporcionalidade não é óbvia ou quando o sistema é três por três. Essa ordem, primeiro olhar, depois calcular, é a marca de quem resolve rápido sem errar.

**Clara:** Outro ponto: a solução trivial de conferir o par encontrado nas equações originais pega erros de sinal que a classificação sozinha não pega. Se o sistema é SPD e o par não confere, o erro está na resolução, não na discussão. Separar as duas etapas, classificar e resolver, organiza a revisão e mostra onde procurar o engano.

**Lucas:** Por fim, guarde as siglas com o significado completo: SPD, possível e determinado; SPI, possível e indeterminado; SI, sistema impossível. Quem lê a sigla por extenso raramente troca os casos, porque o próprio nome diz quantas soluções existem.

**Clara:** Na próxima parte, esse mesmo raciocínio ganha um parâmetro, e a classificação passa a depender do valor de uma letra. A base, porém, continua sendo exatamente estes três casos e o determinante principal.

**Lucas:** Dominar esses três casos evita o erro de tentar resolver um sistema que nem solução tem, e prepara o caminho para os sistemas com parâmetro da próxima parte.
