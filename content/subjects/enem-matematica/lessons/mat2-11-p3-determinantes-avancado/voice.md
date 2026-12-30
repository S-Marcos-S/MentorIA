# Podcast da Aula — 11.3 - Determinantes: Definição e Cálculo (Avançado)

- Matéria: Matemática
- Tema: Determinantes: Definição e Cálculo
- Formato: Podcast 2 Apresentadores (Clara & Lucas)
- Duração estimada: 6 minutos

## Roteiro / transcrição

**Clara:** Um terreno triangular tem os vértices dados por coordenadas num mapa. Sem medir base nem altura, o determinante de uma matriz montada com essas coordenadas entrega a área do terreno.

**Lucas:** O determinante condensa uma matriz quadrada inteira num único número. Se esse número é zero, a figura achatou: os pontos estão alinhados, as linhas são dependentes e a matriz não tem inversa.

**Clara:** Na ordem dois, é o produto da diagonal principal menos o da secundária. Na ordem três, entra a regra de Sarrus: repetem-se as duas primeiras colunas, somam-se as diagonais de um sentido e subtraem-se as do outro.

**Lucas:** Mas Sarrus só vale para a ordem três. Numa matriz quatro por quatro, repetir colunas produz um número que não é o determinante. Para ordens maiores, o caminho é o teorema de Laplace.

**Clara:** Laplace desenvolve o determinante por uma fila qualquer: cada elemento multiplica o seu cofator, que é o determinante da matriz que sobra ao eliminar a linha e a coluna dele, com o sinal do tabuleiro alternado.

**Lucas:** Como a fila é livre, a estratégia é escolher a que tem mais zeros, porque cada zero elimina um cofator inteiro. E se não há zeros, a gente fabrica: somar a uma linha um múltiplo de outra não muda o determinante.

**Clara:** As propriedades são o verdadeiro atalho. A transposta tem o mesmo determinante. Trocar duas linhas de posição inverte o sinal. Linha igual ou proporcional a outra zera o determinante sem conta nenhuma.

**Lucas:** Multiplicar uma única linha por um número multiplica o determinante por esse número. Então multiplicar a matriz inteira de ordem três por dois multiplica o determinante por oito, não por dois. Esse expoente é a pegadinha favorita das bancas.

**Clara:** Numa matriz triangular, nem precisa desenvolver: o determinante é o produto dos elementos da diagonal principal. E o determinante do produto é o produto dos determinantes, mas o da soma não se distribui.

**Lucas:** Vamos ao exemplo. Vértices um, dois; quatro, seis; e sete, três. Montando a matriz com a coluna de uns e aplicando Sarrus, as diagonais principais somam trinta e dois e as secundárias, cinquenta e três.

**Clara:** O determinante é menos vinte e um. O sinal só indica a orientação dos pontos; a área é metade do módulo: dez vírgula cinco quilômetros quadrados.

**Lucas:** Esquecer o módulo entrega área negativa, e esquecer o meio entrega a área do paralelogramo. São os dois erros clássicos dessa questão.

**Clara:** E se o terceiro ponto deslizar até ficar alinhado com os outros dois? Aí o determinante zera, e essa condição vira uma equação para a coordenada desconhecida.

**Lucas:** No exemplo, com o terceiro ponto de ordenada três, o determinante fica sete menos quatro x. Igualando a zero, x vale sete quartos, que confere com a inclinação da reta pelos dois primeiros pontos.

**Clara:** Repare no padrão: antes de multiplicar qualquer coisa, olhe a ordem da matriz, procure zeros e filas proporcionais. Metade das contas de determinante morre nessa inspeção.

**Lucas:** E desconfie das alternativas: Sarrus em matriz quatro por quatro, determinante do dobro valendo o dobro, área negativa. Cada uma denuncia um erro específico.

**Clara:** Para fechar: Sarrus só na ordem três, Laplace na fila com mais zeros, propriedades antes da força bruta e determinante zero como sinal de alinhamento.

**Lucas:** Quem escolhe o método pela estrutura da matriz calcula menos e erra menos. O determinante premia quem olha antes de multiplicar.
