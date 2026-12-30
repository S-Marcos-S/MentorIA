# Podcast da Aula — 23.3 - Arranjos e Combinações (Avançado)

- Matéria: Matemática
- Tema: Arranjos e Combinações
- Formato: Podcast 2 Apresentadores (Clara & Lucas)
- Duração estimada: 6 minutos

## Roteiro / transcrição

**Clara:** Comprar três sorvetes numa loja com cinco sabores, podendo repetir sabor, é uma escolha em que a ordem não importa, mas a repetição é permitida. Nem arranjo simples nem combinação simples respondem, porque ambos proíbem repetição.

**Lucas:** O modelo novo é a combinação completa, resolvida pelo método das estrelas e barras. Representamos cada pedido por três estrelas, os sorvetes, e quatro barras separando os cinco sabores. Cada pedido corresponde a uma única sequência de símbolos.

**Clara:** Contar as sequências é escolher as posições das três estrelas entre as sete posições totais: trinta e cinco pedidos diferentes. A fórmula geral da combinação completa de n tipos tomados p a p é a combinação de n mais p menos um, tomados p a p.

**Lucas:** A mesma contagem resolve equações em inteiros não negativos. As soluções de x mais y mais z igual a dez são a distribuição de dez unidades idênticas em três variáveis: sessenta e seis soluções.

**Clara:** Se cada variável deve ser pelo menos um, entregamos uma unidade a cada uma primeiro e distribuímos as sete restantes livremente: trinta e seis soluções. Entregar o mínimo primeiro é a técnica para cotas inferiores em distribuições.

**Lucas:** Os números das combinações se organizam no triângulo de Pascal: um; um, um; um, dois, um; um, três, três, um; um, quatro, seis, quatro, um. Cada número interno é a soma dos dois números acima dele.

**Clara:** Essa regra é a relação de Stifel, e a interpretação é a que já usamos: fixado um elemento, os subconjuntos ou o contêm, ou não o contêm. Somamos os dois casos e obtemos o total.

**Lucas:** A soma de cada linha do triângulo é uma potência de dois: a linha n soma dois elevado a n. Faz sentido, porque cada um dos n elementos pode estar dentro ou fora de um subconjunto. O total de subconjuntos de um conjunto com n elementos é dois elevado a n.

**Clara:** O triângulo de Pascal é também a tabela dos coeficientes do binômio de Newton. No desenvolvimento de x mais dois, elevado a cinco, o coeficiente de x ao cubo é dez vezes quatro, quarenta, porque escolhemos em quais dois dos cinco fatores entra o termo dois.

**Lucas:** Essa leitura por escolha explica por que os coeficientes são combinações: expandir o produto é decidir, fator a fator, qual parcela entra. Combinatória e álgebra são a mesma contagem vista de dois ângulos.

**Clara:** Problemas avançados misturam os modelos em etapas: escolher um grupo por combinação, ordenar parte dele por arranjo, distribuir itens idênticos por estrelas e barras. A disciplina é decompor, identificar o modelo de cada etapa e multiplicar.

**Lucas:** Exemplo de mistura: distribuir cinco balas idênticas entre três crianças e depois escolher uma delas para um prêmio extra. As distribuições são vinte e uma, a escolha da criança tem três opções: sessenta e três resultados no total.

**Clara:** Outro exemplo: senha com três letras distintas e dois dígitos distintos, em posições fixas. Letras: quinze mil e seiscentas sequências. Dígitos: noventa. Multiplicando, mais de um milhão e quatrocentas mil senhas. Reconhecer a estrutura em etapas é metade da solução.

**Lucas:** O mapa completo de decisão tem duas perguntas. Primeira: a ordem importa? Segunda: pode repetir? Ordem importa sem repetição é arranjo simples. Ordem importa com repetição é n elevado a p.

**Clara:** Ordem não importa sem repetição é combinação simples. Ordem não importa com repetição é combinação completa. E quando todos os elementos são usados e ordenados, estamos na permutação. Duas perguntas escolhem o modelo inteiro.

**Lucas:** As pegadinhas do nível: confundir combinação completa com n elevado a p, esquecer de ajustar as cotas nas equações e, no binômio, esquecer de elevar o segundo termo à potência correspondente ao escolher o coeficiente.

**Clara:** Um exemplo completo: distribuir oito livros idênticos entre quatro alunos, cada um recebendo pelo menos um. Entregamos um livro a cada aluno e restam quatro para distribuir livremente.

**Lucas:** Quatro estrelas e três barras, sete símbolos, escolhemos as posições das barras: trinta e cinco maneiras. Sem a exigência de mínimo, seriam cento e sessenta e cinco distribuições, então o resultado com restrição é uma parte razoável do total.

**Clara:** E a conferência com números pequenos continua valendo: distribuir duas balas idênticas entre duas crianças tem três resultados, e a fórmula reproduz exatamente três. Se o caso pequeno não fecha, o modelo está errado.

**Lucas:** Resumindo o nível avançado: repetição sem ordem pede estrelas e barras, Pascal organiza as combinações com a relação de Stifel, e o binômio de Newton é combinatória disfarçada de álgebra. O mapa dos modelos está completo.
