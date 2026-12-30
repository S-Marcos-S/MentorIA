# Podcast da Aula — 22.3 - Permutações (Avançado)

- Matéria: Matemática
- Tema: Permutações
- Formato: Podcast 2 Apresentadores (Clara & Lucas)
- Duração estimada: 6 minutos

## Roteiro / transcrição

**Clara:** Até aqui, cada problema tinha uma única restrição. As questões mais difíceis combinam várias ao mesmo tempo: anagramas com letras repetidas e vizinhança obrigatória, casais ao redor de uma mesa redonda, amigo secreto em que ninguém pode tirar o próprio nome.

**Lucas:** Começando pela combinação de repetição com vizinhança: quantos anagramas de banana têm as duas letras N juntas? Amarramos os dois Ns num bloco e passamos a ordenar cinco unidades: o bloco, o B e os três As idênticos.

**Clara:** Como há repetição dos As, o total é cinco fatorial dividido por três fatorial: vinte anagramas. Repare que o bloco de letras iguais não tem permutação interna visível, porque trocar os dois Ns não muda a sequência.

**Lucas:** E anagramas de banana começando com vogal e terminando com consoante? Tratamos por casos. Começando com A e terminando com B, o miolo tem A, A, N, N: seis maneiras. Começando com A e terminando com N, o miolo tem A, A, B, N: doze maneiras. Total, dezoito.

**Clara:** A lição é que restrições nas duas extremidades pedem divisão em casos, sempre recalculando as repetições do miolo em cada caso. É trabalhoso, mas é mecânico e seguro.

**Lucas:** Outra estrutura avançada é a alternância. Numa fila com quatro homens e quatro mulheres alternando os sexos, há dois padrões: começar com homem ou começar com mulher. Em cada padrão, cada grupo se ordena de vinte e quatro maneiras nas suas posições.

**Clara:** Total: dois vezes vinte e quatro vezes vinte e quatro, mil cento e cinquenta e duas filas. Em círculo, a alternância exige quantidades iguais dos dois tipos; fixada uma pessoa como referência, as posições de cada tipo ficam determinadas.

**Lucas:** O salto de dificuldade está nas restrições do tipo nenhum. Três casais ao redor de uma mesa redonda, com nenhum casal junto: o complementar simples não basta, porque subtrair os casos de um casal junto subtrai duas vezes os casos de dois casais juntos.

**Clara:** A ferramenta é a inclusão-exclusão, com sinais alternados. Total em círculo: cento e vinte. Subtraímos os casos com um casal específico junto: quarenta e oito por casal, três casais, cento e quarenta e quatro.

**Lucas:** Somamos de volta os casos com dois casais juntos: vinte e quatro por escolha, três escolhas, setenta e dois. Subtraímos os casos com os três casais juntos: dezesseis. Resultado: cento e vinte menos cento e quarenta e quatro mais setenta e dois menos dezesseis, trinta e duas disposições.

**Clara:** A mesma ideia resolve o amigo secreto: ninguém tira o próprio nome. É a permutação caótica, ou desarranjo. Para quatro pessoas, são nove sorteios válidos. Para cinco, quarenta e quatro. Para seis, duzentos e sessenta e cinco.

**Lucas:** E há um fato curioso: a fração de permutações caóticas tende a um sobre e, cerca de trinta e sete por cento, qualquer que seja o tamanho do grupo. Num amigo secreto com vinte pessoas, a chance de um sorteio válido sair de primeira é praticamente a mesma que com dez.

**Clara:** Cuidado também com elementos idênticos em círculo, como contas coloridas num colar. A fórmula n menos um fatorial pressupõe elementos distintos; com repetições e simetrias, a divisão por rotações nem sempre é exata. Reconhecer o limite da fórmula também é domínio do tema.

**Lucas:** A estratégia geral para restrições múltiplas é fixar o mais restrito primeiro: quem tem lugar marcado, quem precisa ficar na extremidade, quem não pode vizinhar com ninguém. Cada fixação reduz o problema a um modelo conhecido.

**Clara:** Um exemplo para fechar: quatro casais ao redor de uma mesa redonda, cada casal junto. Cada casal vira um bloco, e temos quatro blocos para dispor em círculo: três fatorial, seis maneiras.

**Lucas:** Dentro de cada bloco, as duas pessoas trocam de lado: duas possibilidades por casal, quatro casais, dezesseis combinações internas. Total: seis vezes dezesseis, noventa e seis disposições com todos os casais juntos.

**Clara:** Como conferência de grandeza, o total sem restrição é sete fatorial, cinco mil e quarenta disposições. As noventa e seis com todos os casais juntos são uma fração pequena, o que é perfeitamente plausível.

**Lucas:** E uma dica de prova valiosa: teste a fórmula num caso pequeno que você consegue listar. Se a questão fala de seis pessoas, reduza mentalmente para quatro e veja se o seu método reproduz o caso pequeno.

**Clara:** Resumindo o nível avançado: bloco com repetição não tem ordem interna visível, extremidades pedem casos, alternância pede padrão, nenhum junto pede inclusão-exclusão, e amigo secreto pede desarranjo. Com esses cinco reconhecimentos, a permutação está completa.
