# Aula em Voz — 16.1 - Regra de Cramer (Fundamentos)

- Matéria: Matemática
- Tema: Regra de Cramer
- Formato: Aula em voz narrada (voz única)
- Duração estimada: 6 minutos

## Roteiro / transcrição

Resolver sistema por substituição funciona, mas com três incógnitas a conta fica longa e cheia de frações intermediárias. A Regra de Cramer oferece um caminho direto: cada incógnita é a razão entre dois determinantes.

O preço dessa elegância é uma condição: o sistema precisa ser quadrado, com o mesmo número de equações e de incógnitas, e o determinante principal precisa ser diferente de zero para as razões existirem.

A matriz dos coeficientes reúne os coeficientes das incógnitas, sempre na mesma ordem, e a coluna dos termos independentes reúne os números do lado direito das igualdades. O determinante dos coeficientes é o determinante principal, chamado de D.

Para cada incógnita, montamos um determinante auxiliar trocando a coluna dela pela coluna dos termos independentes, mantendo as outras colunas intactas. Assim surgem D xis e D ípsilon no sistema de duas incógnitas.

A regra afirma que, se D é diferente de zero, a solução é única e cada incógnita é o seu determinante auxiliar dividido por D. O denominador é o mesmo para todas, e é por isso que a condição é indispensável.

Sistema quadrado com D diferente de zero é chamado de sistema de Cramer e é possível e determinado. A ligação com a matriz inversa é direta: D diferente de zero significa matriz dos coeficientes invertível.

No exemplo dois xis mais ípsilon igual a cinco e xis mais três ípsilon igual a dez, o determinante principal vale cinco. Trocando a coluna do xis, o auxiliar também vale cinco, e xis resulta igual a um.

Trocando a coluna do ípsilon, o auxiliar vale quinze, e ípsilon resulta igual a três. A conferência nas equações originais confirma: dois mais três é cinco, e um mais nove é dez.

Repare no que não foi trocado: em cada auxiliar, a outra coluna permaneceu intacta. Trocar a coluna errada, ou trocar uma linha em vez de coluna, é o erro que mais aparece quando a regra é aplicada de memória.

Outro cuidado é a ordem das incógnitas: se uma equação vem escrita com ípsilon antes de xis, os coeficientes continuam ocupando as mesmas colunas. Organizar o sistema antes de montar a matriz evita a troca silenciosa.

Quando D é igual a zero, a regra não se aplica e não há solução única: o sistema pode ser impossível ou possível e indeterminado. Decidir entre esses casos pede outra análise, que vem no aprofundamento.

No ENEM, sistemas aparecem em contextos de compras, misturas e tarifas, e Cramer é um dos caminhos, ao lado da adição e da substituição. Em concursos, pedem também os valores dos determinantes auxiliares.

A pegadinha número um é trocar a coluna errada no auxiliar. A número dois é montar a matriz com as incógnitas em ordens diferentes nas equações, misturando as colunas sem perceber.

Também aparece o sistema que não é quadrado, com mais equações do que incógnitas ou o contrário. Nesse caso Cramer não se aplica, e o caminho correto é o escalonamento.

No exemplo resolvido, o determinante principal vale menos cinco e os auxiliares valem menos quatorze e menos nove. As razões dão xis igual a dois vírgula oito e ípsilon igual a um vírgula oito.

Os sinais negativos se cancelaram nas divisões, e a conferência nas equações originais confirmou a solução. Essa conferência de segundos denuncia qualquer erro de sinal nos determinantes calculados.

O roteiro é curto: organizar o sistema, montar a matriz, calcular D e confirmar que é diferente de zero, montar os auxiliares trocando a coluna certa e dividir.

A regra brilha em sistemas dois por dois e quando só uma incógnita é pedida, pois dispensa calcular as demais. Reconhecer quando ela vale é parte do conteúdo, não um detalhe burocrático.

E a condição D diferente de zero deve ser lida como solução única garantida, a mesma informação da invertibilidade da matriz dos coeficientes que estudamos na aula anterior.

Resumindo: Cramer troca colunas, calcula determinantes e divide. Com D diferente de zero, cada razão entrega uma incógnita, sem isolar variáveis nem substituir expressões no caminho.

Um exemplo de leitura rápida: xis mais ípsilon igual a três e xis menos ípsilon igual a um têm determinante principal menos dois e auxiliares menos quatro e menos dois, donde xis igual a dois e ípsilon igual a um.

Nenhum passo isolou variável alguma: foram três determinantes de ordem dois e duas divisões. Essa previsibilidade é o atrativo da regra, desde que as matrizes sejam montadas com calma, coluna por coluna.
