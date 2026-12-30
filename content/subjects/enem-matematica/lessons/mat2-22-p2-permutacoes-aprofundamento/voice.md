# Podcast da Aula — 22.2 - Permutações (Aprofundamento)

- Matéria: Matemática
- Tema: Permutações
- Formato: Podcast 2 Apresentadores (Clara & Lucas)
- Duração estimada: 6 minutos

## Roteiro / transcrição

**Clara:** A palavra banana tem seis letras. Se aplicarmos a fórmula da permutação simples, obtemos seis fatorial, setecentos e vinte anagramas. Mas esse número está errado: as três letras A são idênticas, e trocar dois As de lugar não cria uma palavra nova.

**Lucas:** A contagem correta é sessenta. Entre setecentos e vinte e sessenta há um fator doze de exagero, exatamente o efeito das repetições. É para corrigir isso que existe a permutação com repetição.

**Clara:** A ideia é a seguinte: se as cópias fossem rotuladas como distintas, haveria n fatorial ordenações. Mas cada sequência visível foi contada várias vezes, porque as cópias iguais trocam entre si sem mudar nada. Então dividimos pelo fatorial de cada quantidade repetida.

**Lucas:** Em banana, são seis letras, com A repetido três vezes e N repetido duas. Seis fatorial dividido por três fatorial vezes dois fatorial: setecentos e vinte dividido por doze, sessenta anagramas. Em arara, cinco fatorial dividido por três fatorial vezes dois fatorial dá dez.

**Clara:** O mesmo vale fora das palavras: três bandeiras vermelhas idênticas e duas azuis idênticas num mastro geram dez sinais distintos. A pergunta-chave é sempre: trocar cópias iguais muda o resultado visível? Se não muda, divida pelos fatoriais das repetições.

**Lucas:** Com restrição de posição, fixamos a letra exigida e recalculamos as repetições restantes. Anagramas de banana começando com B: fixado o B, restam cinco letras, com três As e dois Ns, o que dá dez anagramas.

**Clara:** Começando com A, são trinta anagramas. Somando os casos pela letra inicial, dez mais trinta mais vinte, voltamos aos sessenta do total. Essa soma de casos é uma conferência excelente para qualquer contagem com restrição.

**Lucas:** Agora as restrições de vizinhança. Quando certos elementos devem ficar juntos, usamos o método do bloco: amarramos os elementos, permutamos as unidades e multiplicamos pela ordem interna do bloco.

**Clara:** Numa fila de seis pessoas, um casal junto vira um bloco: cinco unidades, cento e vinte ordens, vezes duas ordens internas, duzentas e quarenta filas. E as filas em que o casal não fica junto são o total menos essas: setecentos e vinte menos duzentos e quarenta, quatrocentas e oitenta.

**Lucas:** Essa é a contagem complementar: quando o proibido é mais fácil de contar que o permitido, conte o proibido e subtraia do total. Ela resolve quase todo problema de não ficar junto com um único grupo.

**Clara:** Quando vários elementos precisam ficar separados, entra o método das lacunas. Três meninos e duas meninas em fila, sem que as meninas fiquem juntas: ordenamos os meninos de seis maneiras, criando quatro lacunas, antes, entre e depois deles.

**Lucas:** Escolhemos duas lacunas distintas para as meninas e as ordenamos: quatro vezes três, doze maneiras. Total, seis vezes doze, setenta e duas filas. E atenção: cada lacuna recebe no máximo uma menina, senão elas ficariam juntas.

**Clara:** A terceira frente é a permutação circular: pessoas ao redor de uma mesa redonda, sem lugares numerados. Girar a mesa inteira não muda quem está ao lado de quem, então rotações da mesma disposição contam uma única vez.

**Lucas:** Para contar, fixamos uma pessoa como referência e permutamos as outras ao redor dela. Cinco pessoas na mesa redonda: quatro fatorial, vinte e quatro maneiras. Seis pessoas: cinco fatorial, cento e vinte maneiras.

**Clara:** Mas se houver lugar marcado, como a cadeira de frente para a porta ou uma cabeceira, as rotações passam a ser disposições diferentes, e voltamos à permutação simples, n fatorial. Esse detalhe do enunciado muda a resposta inteira.

**Lucas:** Restrição também aparece no círculo. Cinco pessoas na mesa, um casal junto: o casal vira bloco, restam quatro unidades em círculo, seis disposições, vezes duas ordens internas, doze. E sem o casal junto, vinte e quatro menos doze, também doze.

**Clara:** Um exemplo completo: seis pessoas, entre elas Ana e Bruno, ao redor de uma mesa redonda, sem que os dois fiquem lado a lado. O total circular é cento e vinte disposições.

**Lucas:** Com os dois juntos, formamos um bloco: cinco unidades em círculo, vinte e quatro disposições, vezes duas ordens internas, quarenta e oito. Pelo complementar, cento e vinte menos quarenta e oito: setenta e duas maneiras sem o casal lado a lado.

**Clara:** Resumindo: repetição pede divisão pelos fatoriais das quantidades repetidas, juntos pede bloco, separados pede complementar ou lacunas, e mesa redonda pede n menos um fatorial. Quatro modelos, quatro reconhecimentos pelo enunciado.
