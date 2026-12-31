# Aula em Voz — 19.1 - Sistema Linear Homogêneo (Fundamentos)

- Matéria: Matemática
- Tema: Sistema Linear Homogêneo
- Formato: Aula em voz narrada (voz única)
- Duração estimada: 6 minutos

## Roteiro / transcrição

Sistema homogêneo é aquele em que todos os termos independentes são iguais a zero. À direita do sinal de igualdade, em todas as equações, só aparece o zero, sem exceção. Esse cuidado, repetido em cada questão, é o que transforma um tema aparentemente simples em ponto garantido na prova, sem depender de sorte ou de memória de última hora.

A consequência imediata é que a solução trivial, com zero em todas as incógnitas, sempre funciona. Substituindo zero em tudo, cada equação vira zero igual a zero, uma igualdade verdadeira. E vale registrar o raciocínio por escrito, mesmo em questão de múltipla escolha, porque a conferência posterior fica muito mais rápida e segura para quem resolve.

Portanto, sistema homogêneo sempre tem pelo menos uma solução e nunca é impossível. O caso SI simplesmente desaparece da discussão, o que já encurta metade do trabalho. Repare que nenhum passo aqui é decorado sem motivo: cada conclusão vem da solução trivial, do determinante ou do posto, sempre com justificativa curta e verificável.

Restam dois casos: se a solução trivial for a única, o sistema é SPD; se existirem outras soluções, são infinitas, e o sistema é SPI, possível e indeterminado. Quem treina esse roteiro em poucos exemplos bem escolhidos passa a reconhecer o caso do sistema quase de imediato, antes mesmo de terminar a primeira conta.

Qualquer solução com pelo menos uma incógnita diferente de zero é chamada de solução não trivial. Repare: basta uma incógnita diferente de zero, não precisam ser todas. E se surgir dúvida entre dois casos, volte à definição e teste uma solução concreta: a definição nunca mente, mesmo quando a intuição inicial aponta para o lado errado.

Para decidir entre os dois casos em sistema quadrado, calculamos o determinante principal, formado pelos coeficientes das incógnitas, exatamente como na discussão geral de sistemas. No fim, é essa combinação de definição clara, critério objetivo e conferência rápida que faz o sistema homogêneo render pontos com pouco esforço em qualquer prova.

Se o determinante é diferente de zero, o sistema é SPD e a única solução é a trivial. Nenhuma outra ênupla satisfaz todas as equações ao mesmo tempo, pode conferir.

Se o determinante é igual a zero, o sistema é SPI e admite infinitas soluções, incluindo soluções não triviais. E aqui o zero decide sozinho, sem comparação adicional.

Isso é diferente do sistema geral, em que determinante zero podia ser SPI ou SI. No homogêneo, como os termos independentes são nulos, a contradição do SI nunca aparece.

No exemplo dois por dois da aula, x mais y igual a zero e dois x menos y igual a zero deram determinante menos três, diferente de zero: só a solução trivial.

Já com a segunda equação sendo o dobro da primeira, o determinante zera e aparecem infinitas soluções, como um e menos um, três e menos três, sempre com soma zero.

No exemplo três por três, o determinante deu menos seis, diferente de zero, então a única solução é a terna zero, zero, zero, e não há solução não trivial para exibir.

A pegadinha mais comum é classificar um sistema homogêneo como impossível. Isso nunca acontece, porque a solução trivial está sempre lá, garantindo pelo menos uma solução.

Outra pegadinha é concluir SPD só porque a solução trivial existe. Ela sempre existe; a pergunta é se existem outras, e quem responde é o determinante principal.

Também não confunda homogêneo com coeficientes nulos. Homogêneo fala dos termos independentes: três x menos dois y igual a zero é equação homogênea, com coeficientes bem vivos.

Em prova, o homogêneo aparece pedindo o parâmetro para existir solução não trivial. Isso vira simplesmente a equação determinante igual a zero, resolvida na letra do parâmetro.

O roteiro é curto: confirme os termos independentes nulos, descarte o SI, calcule o determinante e conclua entre só a trivial ou infinitas soluções, conforme o zero.

E repare que a reta pela origem é a imagem perfeita do homogêneo em duas incógnitas: a origem está sempre lá, e a pergunta é se a reta inteira também está.

Em três incógnitas, cada equação homogênea é um plano pela origem, e os planos ou se cruzam só na origem, ou compartilham uma reta, ou coincidem num plano inteiro.

Essas três configurações correspondem aos graus de liberdade zero, um e dois, que a próxima parte formaliza com escalonamento, pivôs e incógnitas livres bem identificadas.

Guardar a imagem geométrica ajuda a conferir qualquer conta: se o resultado algébrico não combina com retas e planos pela origem, algo saiu errado no caminho.

Na próxima parte, quando o determinante zera, aprendemos a descrever todas as soluções com escalonamento e parâmetro livre, incluindo sistemas com mais incógnitas que equações.
