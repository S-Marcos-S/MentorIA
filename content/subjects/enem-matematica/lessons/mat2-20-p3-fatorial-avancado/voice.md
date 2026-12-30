# Podcast da Aula — 20.3 - Fatorial (Avançado)

- Matéria: Matemática
- Tema: Fatorial
- Formato: Podcast 2 Apresentadores (Clara & Lucas)
- Duração estimada: 6 minutos

## Roteiro / transcrição

**Clara:** Agora o fatorial vira objeto de estudo: quantos zeros tem cem fatorial no final, por quais números ele é divisível e quão rápido ele cresce comparado a potências e exponenciais. Esse cuidado, repetido em cada questão, transforma um símbolo aparentemente simples em ponto garantido na prova, sem depender de calculadora nem de memória de última hora.

**Lucas:** Todas essas perguntas se resolvem olhando a estrutura de fatores do produto, sem multiplicar nada. Contar quantas vezes um primo aparece no produto é a ideia central desta parte. E vale registrar o raciocínio por escrito, mesmo em questão de múltipla escolha, porque a conferência posterior fica muito mais rápida e segura para quem resolve.

**Clara:** Um zero no final vem de um fator dez, que é dois vezes cinco. Em n fatorial, fatores dois são abundantes, e os fatores cinco são o gargalo da contagem de zeros. Repare que nenhum passo aqui é decorado sem motivo: cada conclusão vem da definição, da recorrência ou da contagem de fatores, sempre com justificativa curta e verificável.

**Lucas:** Portanto, o número de zeros finais é a quantidade de fatores cinco no produto, contados com multiplicidade: múltiplos de cinco dão um, múltiplos de vinte e cinco dão um a mais. Quem treina esse roteiro em poucos exemplos bem escolhidos passa a reconhecer o caminho da simplificação quase de imediato, antes mesmo de terminar a primeira conta.

**Clara:** A fórmula de Legendre generaliza essa contagem para qualquer primo: somamos os quocientes inteiros de n pelo primo, pelo quadrado do primo, pelo cubo, até o quociente zerar. E se surgir dúvida no meio do caminho, volte à definição e abra o fatorial por extenso num caso pequeno: a definição nunca mente, mesmo sob pressão de prova.

**Lucas:** Para cem fatorial, são vinte fatores cinco dos múltiplos de cinco, mais quatro dos múltiplos de vinte e cinco: total de vinte e quatro zeros no final do número. No fim, é essa combinação de definição clara, cancelamento rápido e conferência estrutural que faz o fatorial render pontos com pouco esforço em qualquer prova de contagem.

**Clara:** E vinte e cinco fatorial tem seis zeros, não cinco, porque o próprio vinte e cinco traz dois fatores cinco de uma vez. Esquecer esse extra é a pegadinha clássica do tema.

**Lucas:** A mesma contagem decide divisibilidade: n fatorial é divisível por qualquer produto cujos fatores primos caibam nos expoentes disponíveis dentro do produto de um até n.

**Clara:** E divisor pode passar de n: quarenta e dois divide sete fatorial, porque seis vezes sete está dentro do produto, mesmo quarenta e dois sendo maior que sete.

**Lucas:** O crescimento do fatorial supera qualquer exponencial de base fixa, porque os fatores do produto também crescem. Para n grande, n fatorial é muito maior que dois elevado a n.

**Clara:** Ao mesmo tempo, n fatorial é menor que n elevado a n, porque cada fator do produto é no máximo n, e vários deles são estritamente menores que n no caminho.

**Lucas:** Para estimar o tamanho sem calcular, a aproximação de Stirling diz que n fatorial é aproximadamente raiz de dois pi n vezes n sobre e, elevado a n, para n grande.

**Clara:** É uma aproximação assintótica, excelente para ordem de grandeza, mas não é igualdade exata. Em n pequeno, o erro relativo ainda aparece e pode custar a alternativa correta.

**Lucas:** Outra identidade elegante é a soma telescópica: k vezes k fatorial é igual a k mais um fatorial menos k fatorial, e a soma se cancela em cadeia, termo a termo.

**Clara:** Somando de um até n, sobra apenas n mais um fatorial menos um. Dez parcelas monstruosas viram uma única subtração, sem calcular fatorial nenhum individualmente no caminho.

**Lucas:** No exemplo da aula, cinquenta fatorial tem doze zeros finais: dez fatores cinco dos múltiplos de cinco, mais dois extras dos múltiplos de vinte e cinco até cinquenta.

**Clara:** E a soma até dez vezes dez fatorial deu onze fatorial menos um, igual a trinta e nove milhões, novecentos e dezesseis mil, setecentos e noventa e nove, por cancelamento.

**Lucas:** E repare que contar algarismos de um fatorial grande também usa estrutura: soma-se o logaritmo decimal de cada fator, em vez de multiplicar o produto inteiro até o fim.

**Clara:** É o mesmo espírito de Legendre e de Stirling: trocar o valor gigante por uma contagem ou estimativa inteligente, que responde à pergunta sem enfrentar o número monstruoso.

**Lucas:** Em prova, quase nunca se pede o valor de um fatorial grande; pede-se zeros finais, divisibilidade, comparação ou ordem de grandeza, tudo pela estrutura de fatores.

**Clara:** Quem internaliza essa troca de olhar, do valor para a estrutura, resolve os problemas avançados de fatorial com contas curtas e muita segurança no resultado final.

**Lucas:** Com zeros finais, divisibilidade, crescimento e soma telescópica dominados, o fatorial está completo e pronto para sustentar o princípio fundamental da contagem, o próximo tópico.
