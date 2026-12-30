# Podcast da Aula — 12.3 - Determinante: Teorema de Laplace (Avançado)

- Matéria: Matemática
- Tema: Determinante: Teorema de Laplace
- Formato: Podcast 2 Apresentadores (Clara & Lucas)
- Duração estimada: 6 minutos

## Roteiro / transcrição

**Clara:** Um sistema com quatro incógnitas vira uma matriz quadrada de ordem quatro. O determinante resume essa matriz num único número: se ele é diferente de zero, o sistema tem solução única.

**Lucas:** E se é zero, há dependência entre as linhas, e a solução única desaparece. O problema é calcular: a regra de Sarrus só funciona na ordem três.

**Clara:** Para ordens maiores, entra o teorema de Laplace. Ele quebra o determinante grande em determinantes menores, usando os cofatores de uma linha ou de uma coluna.

**Lucas:** O menor complementar de um elemento é o determinante que sobra ao eliminar a linha e a coluna dele. O cofator é esse menor com o sinal da posição.

**Clara:** Sinal positivo quando a soma dos índices é par, negativo quando é ímpar. É um tabuleiro que começa com mais no canto superior esquerdo e alterna a cada passo.

**Lucas:** E Laplace diz: some cada elemento de uma fila completa multiplicado pelo seu cofator. Qualquer fila serve, e o resultado é o mesmo.

**Clara:** Essa liberdade é a estratégia. Escolha a fila com mais zeros, porque cada zero anula o termo inteiro, e o cofator dele nem precisa ser calculado.

**Lucas:** Se não há zeros, crie zeros: somar a uma linha um múltiplo de outra não altera o determinante. Só cuidado ao trocar linhas, que muda o sinal.

**Clara:** E reconheça estruturas prontas. Matriz triangular: determinante é o produto da diagonal principal. Fila nula ou filas proporcionais: determinante zero, sem conta.

**Lucas:** Nas propriedades, a pegadinha clássica é o escalar. Multiplicar a matriz inteira por k multiplica o determinante por k elevado à ordem, não só por k.

**Clara:** Já o determinante do produto é o produto dos determinantes, e transpor a matriz não muda nada. Mas determinante da soma não é soma de determinantes.

**Lucas:** Vamos ao exemplo. Matriz de ordem quatro com linhas dois, zero, três, um; um, um, zero, dois; zero, dois, um, zero; e três, zero, dois, um.

**Clara:** A segunda coluna tem dois zeros: zero, um, dois, zero. Expandindo por ela, só sobrevivem os termos do um e do dois. Sinais: mais na posição dois, dois, e menos na três, dois.

**Lucas:** O primeiro cofator vale menos um, e o termo dá menos um. O segundo menor vale nove, mas o sinal da posição inverte: cofator menos nove, termo dois vezes menos nove, menos dezoito.

**Clara:** Somando: menos um menos dezoito, determinante igual a menos dezenove. Se esquecesse o sinal do segundo cofator, daria dezessete positivo.

**Lucas:** E expandir pela primeira linha geraria três determinantes de ordem três, em vez de dois. A escolha da fila decidiu a questão antes da aritmética.

**Clara:** Para fechar: conte os zeros, escolha a fila, aplique o sinal de cada posição e crie zeros quando precisar.

**Lucas:** E nunca tente Sarrus em ordem quatro. Quem inspeciona a estrutura antes de calcular já eliminou metade das alternativas.
