# 24 - Números naturais, inteiros e racionais; múltiplos, divisores, MDC e MMC

Contar estabelecimentos, conferir sacas de milho, dividir equipes em grupos iguais e descobrir de quantos em quantos dias duas rotas de visita voltam a coincidir: tudo isso é aritmética. Na prova de Matemática do Recenseador, os números aparecem em situações simples do campo e da coleta, e quem domina os **conjuntos numéricos**, as **operações com sinais** e as ideias de **múltiplo, divisor, MDC e MMC** resolve boa parte das questões sem montar contas longas. Esta aula organiza essa base do zero, com exemplos ligados ao Censo Agropecuário.

![Diagrama de múltiplos, divisores, MDC e MMC](images/ibge-mt01-numeros-mdc-mmc-diagrama.svg)

## 1. Intuição e Cenário Real

Imagine um setor censitário rural com 48 estabelecimentos de um lado do rio e 60 do outro. O supervisor quer montar equipes com o mesmo número de estabelecimentos por equipe, sem sobrar nenhum, usando o maior tamanho de equipe possível. A resposta não vem de tentativa e erro: vem do **máximo divisor comum (MDC)** de 48 e 60, que é 12, formando 4 equipes de um lado e 5 do outro, 9 equipes no total.

Agora imagine duas rotas de revisita: uma passa por uma comunidade a cada 12 dias e outra a cada 18 dias. Se hoje as duas coincidem, quando coincidem de novo? A resposta é o **mínimo múltiplo comum (MMC)** de 12 e 18, que é 36 dias. Perceba a diferença de espírito: o MDC **divide** quantidades em partes iguais; o MMC encontra o **encontro** de ciclos que se repetem. Guardar essa intuição vale mais do que decorar a fatoração, porque a prova cobra justamente reconhecer qual das duas ideias o enunciado pede.

## 2. Fundamentos Básicos

Os **números naturais** são os números de contagem: $\mathbb{N} = \{0, 1, 2, 3, 4, \ldots\}$. Servem para contar estabelecimentos, pessoas, cabeças de gado e sacas. Os **números inteiros** acrescentam os negativos: $\mathbb{Z} = \{\ldots, -3, -2, -1, 0, 1, 2, 3, \ldots\}$. Eles aparecem em saldo, variação e temperatura: se um estoque tinha 20 sacas e saíram 35, o saldo é $20 - 35 = -15$. Na reta numérica, números à direita são maiores; por isso $-2$ é maior que $-5$, pois está mais perto do zero pelo lado direito. O **oposto** de um número troca o sinal: o oposto de $-7$ é $7$. O **módulo** (valor absoluto) é a distância até o zero: $|-7| = 7$ e $|7| = 7$.

Os **números racionais** são os que podem ser escritos como fração de inteiros, com denominador diferente de zero: $\frac{3}{4}$, $-\frac{5}{2}$, $0{,}75$ e até os inteiros, pois $4 = \frac{4}{1}$. Na coleta, a área de um estabelecimento de 2,5 hectares é um racional; a fração $\frac{3}{4}$ de uma lavoura também. Toda fração vira decimal dividindo o numerador pelo denominador: $\frac{3}{4} = 0{,}75$. E todo decimal exato vira fração: $2{,}5 = \frac{25}{10} = \frac{5}{2}$.

Nas operações com inteiros, as regras de sinal são o ponto central. Na **soma e na subtração**, sinais iguais somam e conservam o sinal, como em $-8 - 5 = -13$; sinais diferentes subtraem e conservam o sinal do maior em módulo, como em $-8 + 5 = -3$. Subtrair um negativo vira soma: $10 - (-4) = 14$. Na **multiplicação e na divisão**, sinais iguais dão positivo e sinais diferentes dão negativo: $(-6) \times (-3) = 18$ e $(-6) \times 3 = -18$. Com frações, somar exige denominadores iguais: $\frac{1}{2} + \frac{1}{3} = \frac{3}{6} + \frac{2}{6} = \frac{5}{6}$, usando o MMC dos denominadores, que é 6. Multiplicar frações é direto: $\frac{2}{3} \times \frac{9}{4} = \frac{18}{12} = \frac{3}{2}$. Dividir é multiplicar pelo inverso: $\frac{3}{4} \div \frac{2}{5} = \frac{3}{4} \times \frac{5}{2} = \frac{15}{8}$.

Um **múltiplo** de um número é o resultado de multiplicá-lo por um natural: os múltiplos de 12 são $0, 12, 24, 36, 48, \ldots$, uma lista infinita. Um **divisor** de um número é quem o divide com resto zero: os divisores de 12 são $1, 2, 3, 4, 6$ e $12$, uma lista finita. Se 12 é múltiplo de 4, então 4 é divisor de 12: são duas leituras da mesma relação. Critérios rápidos de divisibilidade ajudam muito: um número é divisível por 2 se é par; por 3 se a soma dos algarismos é múltiplo de 3, como 471, pois $4 + 7 + 1 = 12$; por 5 se termina em 0 ou 5; por 10 se termina em 0.

## 3. Aprofundamento Técnico e Mecanismos

Um **número primo** tem exatamente dois divisores: 1 e ele mesmo. São primos 2, 3, 5, 7, 11, 13 e 17; note que 1 não é primo e que 2 é o único primo par. Todo número maior que 1 se escreve como produto de primos, a sua **fatoração**. Por exemplo, $360 = 2^3 \times 3^2 \times 5$, pois $8 \times 9 \times 5 = 360$. A fatoração é a ferramenta que torna MDC e MMC mecânicos e seguros.

O **MDC** de dois ou mais números é o maior divisor que todos têm em comum. Pela fatoração, tomam-se os primos comuns com o **menor** expoente. Como $48 = 2^4 \times 3$ e $60 = 2^2 \times 3 \times 5$, os primos comuns são 2 e 3, com menores expoentes $2^2$ e $3^1$; logo, $\text{MDC}(48, 60) = 4 \times 3 = 12$. O **MMC** é o menor múltiplo positivo comum a todos. Pela fatoração, tomam-se todos os primos que aparecem, com o **maior** expoente: $\text{MMC}(48, 60) = 2^4 \times 3 \times 5 = 240$. Para dois números vale a relação $\text{MDC}(a,b) \times \text{MMC}(a,b) = a \times b$; conferindo: $12 \times 240 = 2.880$ e $48 \times 60 = 2.880$.

Também dá para calcular pelo processo das divisões simultâneas: dividem-se os números pelos primos, um de cada vez. Para o MMC, multiplicam-se todos os primos usados; para o MDC, só os que dividiram todos os números ao mesmo tempo. Com 12 e 18: dividindo por 2, obtemos 6 e 9; por 2, obtemos 3 e 9; por 3, obtemos 1 e 3; por 3, obtemos 1 e 1. O MMC é $2 \times 2 \times 3 \times 3 = 36$. O MDC usa só as divisões que atingiram os dois números: a primeira por 2 e a terceira por 3, dando $2 \times 3 = 6$. Conferindo pela relação: $6 \times 36 = 216 = 12 \times 18$.

O MDC também simplifica frações: $\frac{48}{60}$ dividida em cima e embaixo pelo MDC 12 vira $\frac{4}{5}$, a forma irredutível. E quando um número divide o outro, as respostas são imediatas: $\text{MDC}(15, 45) = 15$ e $\text{MMC}(15, 45) = 45$. Números sem divisor comum maior que 1 são **primos entre si**, como 8 e 15: o MDC é 1 e o MMC é o produto, 120.

## 4. Como a Prova Cobra e Pegadinhas

A banca costuma esconder o MDC em frases como **maior tamanho possível**, **partes iguais sem sobra** e **maior número de grupos iguais**. O MMC se esconde em **voltam a coincidir**, **ao mesmo tempo novamente** e **de quantos em quantos dias**. Trocar um pelo outro é o erro mais comum: se o problema pede dividir em partes iguais, a resposta nunca é maior que os números dados; se pede encontro de ciclos, a resposta é múltiplo dos dois períodos.

Outras pegadinhas frequentes: achar que $-9$ é maior que $-4$ porque 9 é maior que 4; somar frações somando numeradores e denominadores, o que daria $\frac{1}{2} + \frac{1}{3} = \frac{2}{5}$, errado; esquecer que o zero é múltiplo de qualquer número, mas não é divisor de nenhum; e confundir múltiplos com divisores, respondendo uma lista finita quando pedem múltiplos. Em problemas de encontro, some o MMC à data inicial com cuidado: se coincidem hoje e o MMC é 36 dias, a próxima coincidência é daqui a 36 dias, e não no dia 36 do mês.

## 5. Exemplo Resolvido Passo a Passo

Um armazém de uma cooperativa tem 72 sacas de milho e 96 sacas de feijão. Quer-se montar pacotes com o mesmo número de sacas, misturando os dois produtos em pacotes separados por tipo, usando todas as sacas e com o maior número de sacas por pacote. Quantas sacas vão em cada pacote e quantos pacotes serão montados?

**Passo 1: reconhecer a ideia.** Dividir quantidades em partes iguais, sem sobra, com o maior tamanho possível é problema de MDC.

**Passo 2: fatorar.** $72 = 2^3 \times 3^2$, pois $8 \times 9 = 72$. E $96 = 2^5 \times 3$, pois $32 \times 3 = 96$.

**Passo 3: MDC pelos menores expoentes comuns.** Primos comuns: 2 e 3. Menores expoentes: $2^3 = 8$ e $3^1 = 3$. Logo, $\text{MDC}(72, 96) = 8 \times 3 = 24$ sacas por pacote.

**Passo 4: contar os pacotes.** Milho: $72 \div 24 = 3$ pacotes. Feijão: $96 \div 24 = 4$ pacotes. Total: $3 + 4 = 7$ pacotes.

**Passo 5: conferir.** $3 \times 24 = 72$ e $4 \times 24 = 96$; nenhuma saca sobra e nenhum pacote maior serviria, pois 24 é o maior divisor comum. Resposta: **24 sacas por pacote, 7 pacotes no total**.

## Pontos-chave

- Naturais contam, inteiros incluem negativos e racionais são frações e decimais exatos; na reta, quem está à direita é maior, mesmo entre negativos.
- Múltiplos são infinitos e divisores são finitos; se um número é múltiplo de outro, o segundo é divisor do primeiro.
- MDC divide em partes iguais sem sobra, com o maior tamanho possível; MMC encontra o próximo encontro de ciclos.
- Pela fatoração: MDC usa primos comuns com menor expoente; MMC usa todos os primos com maior expoente.
- Para dois números, $\text{MDC} \times \text{MMC}$ é igual ao produto dos dois números, ótima conferência rápida.

## Fontes

- BRASIL. Ministério da Educação. **Base Nacional Comum Curricular (BNCC)** — Matemática, Ensino Fundamental: números, múltiplos, divisores, MMC e MDC.
- FUNDAÇÃO CESGRANRIO. **Edital nº 03/2026**, Anexo III — conteúdo programático de Matemática do Recenseador.
- IBGE/ENCE. **Conhecimentos básicos para o Censo Agropecuário, Florestal e Aquícola** — apostila oficial de apoio ao Recenseador.
- IEZZI, Gelson; DOLCE, Osvaldo; DEGENSZAJN, David; PÉRIGO, Roberto; ALMEIDA, Nilze de. **Matemática: Ciência e Aplicações**. São Paulo: Saraiva.
- IMPA. **Portal da OBMEP** — videoaulas e material de aritmética, divisibilidade, MMC e MDC.
