# Podcast da Aula — 23.1 - Arranjos e Combinações (Fundamentos)

- Matéria: Matemática
- Tema: Arranjos e Combinações
- Formato: Podcast 2 Apresentadores (Clara & Lucas)
- Duração estimada: 6 minutos

## Roteiro / transcrição

**Clara:** Dez atletas disputam uma final. Quantos pódios diferentes podem se formar, com ouro, prata e bronze? Agora imagine os mesmos dez atletas escolhendo três representantes para uma foto oficial, sem cargos nem ordem entre eles. Quantos grupos de três podem ser formados?

**Lucas:** As duas perguntas parecem gêmeas, mas as respostas são bem diferentes: setecentos e vinte pódios contra cento e vinte grupos. A diferença está numa única pergunta: a ordem importa?

**Clara:** No pódio, trocar o campeão com o vice muda o resultado, então a ordem importa: é um arranjo. No grupo de representantes, trocar a ordem dos nomes não muda o grupo: é uma combinação. Essa distinção é o coração da análise combinatória.

**Lucas:** O arranjo simples de n elementos tomados p a p conta as sequências ordenadas de p elementos distintos. Posição por posição: n escolhas, depois n menos um, e assim por diante, num produto de p fatores decrescentes.

**Clara:** Para o pódio com dez atletas: dez vezes nove vezes oito, setecentos e vinte. A fórmula é n fatorial dividido por n menos p fatorial. E repare: a permutação é o caso particular em que usamos todos os elementos.

**Lucas:** A combinação simples conta os subconjuntos de p elementos, sem ordem. Cada grupo de p elementos pode ser ordenado de p fatorial maneiras, gerando p fatorial arranjos. Então o número de grupos é o total de arranjos dividido por p fatorial.

**Clara:** Para os representantes: setecentos e vinte dividido por seis, cento e vinte grupos. A fórmula da combinação é n fatorial dividido por p fatorial vezes n menos p fatorial. O arranjo escolhe e ordena; a combinação apenas escolhe.

**Lucas:** Na dúvida entre os modelos, faça o teste da troca: pegue dois elementos do agrupamento e troque suas posições. Se o resultado for considerado diferente pelo enunciado, é arranjo. Se for o mesmo resultado, é combinação.

**Clara:** Os contextos seguem padrões estáveis. Arranjo aparece em pódios, senhas sem repetição e cargos distintos, como presidente, vice e secretário. Combinação aparece em comissões, equipes, grupos e apertos de mão.

**Lucas:** Mas o contexto pode enganar: uma comissão com presidente, relator e secretário definidos é arranjo, porque os cargos distinguem as posições. Já um pódio em que só importa quem são os três medalhistas, sem distinguir as medalhas, seria combinação.

**Clara:** O cálculo eficiente pede simplificação antes de multiplicar. Na combinação de doze tomados quatro a quatro, cancele os fatores comuns e o resultado, quatrocentos e noventa e cinco, sai sem números grandes. Escrever os fatores é mais seguro que expandir fatoriais.

**Lucas:** Duas propriedades merecem destaque. A simetria: escolher p elementos entre n é o mesmo que escolher os n menos p que ficam de fora. Assim, a combinação de dez tomados oito a oito é igual à de dez tomados dois a dois: quarenta e cinco.

**Clara:** E os casos extremos: escolher nenhum ou escolher todos tem exatamente uma maneira, e escolher um único elemento tem n maneiras. A simetria também é estratégia de prova: se p for maior que a metade de n, troque p por n menos p antes de calcular.

**Lucas:** Problemas mistos combinam escolha e ordenação em etapas. Equipe de três jogadores entre dez, com um capitão designado: escolhemos o grupo, cento e vinte maneiras, e depois o capitão entre os três. Total, trezentas e sessenta equipes com capitão.

**Clara:** Contando por outro caminho: capitão primeiro, dez opções, depois os outros dois entre os nove restantes, trinta e seis maneiras. Dez vezes trinta e seis, os mesmos trezentos e sessenta. Dois caminhos concordando é uma conferência poderosa.

**Lucas:** Atenção também ao que esses modelos não cobrem: repetição permitida. Uma senha de três dígitos com algarismos repetidos não é arranjo simples, e sim dez elevado a três, mil possibilidades, pelo princípio multiplicativo.

**Clara:** No ENEM, os distratores costumam ser exatamente os resultados dos modelos trocados: para o pódio de dez atletas, as alternativas incluiriam cento e vinte ao lado de setecentos e vinte. Se a sua resposta parece óbvia demais, refaça o teste da troca.

**Lucas:** Um exemplo completo: turma de doze alunos, comissão de quatro, com presidente e secretário designados entre os membros. Primeiro a comissão: quatrocentas e noventa e cinco. Depois os cargos: quatro opções para presidente, três para secretário, doze distribuições.

**Clara:** Total: quatrocentos e noventa e cinco vezes doze, cinco mil novecentas e quarenta maneiras. E o resumo da aula é uma pergunta só: a ordem importa? A resposta escolhe entre arranjo e combinação.
