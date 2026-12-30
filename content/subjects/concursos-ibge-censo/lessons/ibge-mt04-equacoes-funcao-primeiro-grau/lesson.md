# 27 - Equações e função do 1º grau

Um recenseador recebe uma diária fixa mais um valor por estabelecimento visitado. Quantas visitas ele precisa fazer para receber determinado total? Um tanque de água perde um volume constante por dia: em quantos dias esvazia? Essas perguntas têm a mesma estrutura: uma parte fixa, uma parte que varia proporcionalmente e um total conhecido. A **equação do 1º grau** encontra o valor desconhecido; a **função do 1º grau** descreve como o total varia. São duas faces da mesma ferramenta, muito cobrada na prova do Recenseador.

![Diagrama da função do primeiro grau](images/ibge-mt04-equacoes-funcao-primeiro-grau-diagrama.svg)

## 1. Intuição e Cenário Real

Pense numa balança em equilíbrio: os dois pratos têm o mesmo peso. Se retirarmos o mesmo peso dos dois lados, ela continua equilibrada. Uma equação é essa balança: o sinal de igual separa dois lados com o mesmo valor, e tudo o que fazemos de um lado precisa ser feito do outro. Resolver uma equação é ir retirando pesos dos dois lados até sobrar, sozinha em um prato, a **incógnita**, o valor desconhecido que costumamos chamar de $x$.

Agora pense no pagamento do recenseador: 100 reais fixos por dia mais 2 reais por estabelecimento visitado. Com 0 visitas, recebe 100 reais; com 10 visitas, 120; com 50 visitas, 200. O valor recebido **depende** do número de visitas de forma regular: cada visita a mais acrescenta sempre os mesmos 2 reais. Essa regularidade é a função do 1º grau, e o seu gráfico é uma reta. A equação pergunta **quantas visitas para receber 200 reais**; a função descreve **quanto se recebe para qualquer número de visitas**.

## 2. Fundamentos Básicos

Uma **equação do 1º grau** com uma incógnita tem a forma $ax + b = c$, com $a$ diferente de zero. O expoente do $x$ é 1, daí o nome primeiro grau. Resolver é isolar o $x$ usando as operações inversas: o que soma de um lado subtrai do outro; o que multiplica de um lado divide do outro. Exemplo: $3x + 5 = 20$. Subtraindo 5 dos dois lados: $3x = 15$. Dividindo por 3: $x = 5$. Conferindo: $3 \times 5 + 5 = 20$. A conferência, substituindo o valor encontrado na equação original, é o teste final que nunca deve ser pulado.

Quando há $x$ dos dois lados, juntam-se os termos com $x$ de um lado e os números do outro: $5x - 3 = 2x + 9$ vira $5x - 2x = 9 + 3$, ou seja, $3x = 12$ e $x = 4$. Quando há parênteses, distribui-se primeiro: $2(x + 3) = 16$ vira $2x + 6 = 16$, depois $2x = 10$ e $x = 5$. Quando há frações, multiplica-se tudo pelo MMC dos denominadores: $\frac{x}{2} + \frac{x}{3} = 10$, multiplicando por 6, vira $3x + 2x = 60$, ou seja, $5x = 60$ e $x = 12$.

Traduzir o enunciado para a linguagem da equação é metade do trabalho. **O dobro de um número** é $2x$; **a metade** é $\frac{x}{2}$; **três a mais que um número** é $x + 3$; **a soma de um número com seu dobro** é $x + 2x = 3x$. Se a soma de um número com seu dobro é 36, então $3x = 36$ e o número é 12. Em problemas de idades, de preços e de quantidades de estabelecimentos, o procedimento é o mesmo: chamar o desconhecido de $x$, escrever os demais valores em função dele e montar a igualdade que o enunciado afirma.

## 3. Aprofundamento Técnico e Mecanismos

A **função do 1º grau**, ou **função afim**, tem a forma $f(x) = ax + b$, com $a$ diferente de zero. O coeficiente $a$ é a **taxa de variação**: quanto $f(x)$ muda quando $x$ aumenta de uma unidade. O coeficiente $b$ é o **valor inicial**, o valor da função quando $x = 0$. No pagamento do recenseador, $f(x) = 2x + 100$: a taxa é 2 reais por visita e o valor inicial é a diária fixa de 100 reais. Calcular $f(50)$ é substituir: $f(50) = 2 \times 50 + 100 = 200$ reais.

O **gráfico** da função afim é uma reta. Se $a$ é positivo, a reta é **crescente**: quanto maior o $x$, maior o $f(x)$. Se $a$ é negativo, a reta é **decrescente**, como no tanque que esvazia: $f(x) = 500 - 25x$ descreve um tanque de 500 litros perdendo 25 litros por dia. A **raiz** da função é o valor de $x$ que zera $f(x)$, o ponto em que a reta cruza o eixo horizontal. Para o tanque: $500 - 25x = 0$ dá $25x = 500$ e $x = 20$ dias para esvaziar. Achar a raiz é resolver a equação $ax + b = 0$, ou seja, $x = -\frac{b}{a}$.

Dados dois pontos, recupera-se a função. Se um serviço custa 130 reais para 10 hectares e 190 reais para 20 hectares, a taxa é $a = \frac{190 - 130}{20 - 10} = \frac{60}{10} = 6$ reais por hectare. Usando o primeiro ponto: $130 = 6 \times 10 + b$, logo $b = 70$ reais de taxa fixa. A função é $f(x) = 6x + 70$, e para 30 hectares o custo é $6 \times 30 + 70 = 250$ reais. Esse caminho, taxa pela diferença e depois o valor inicial, resolve a maioria das questões que apresentam tabela ou gráfico de uma relação linear.

Comparar duas funções também é frequente: qual plano compensa mais? Um plano cobra 50 reais fixos mais 3 por unidade; outro cobra 20 fixos mais 5 por unidade. Igualando: $50 + 3x = 20 + 5x$ dá $30 = 2x$ e $x = 15$ unidades. Abaixo de 15 unidades, compensa o segundo plano, de menor fixo; acima de 15, compensa o primeiro, de menor taxa. O ponto de igualdade é onde as retas se cruzam.

## 4. Como a Prova Cobra e Pegadinhas

Os erros mais comuns são de sinal ao passar termos de lado: em $3x + 5 = 20$, o 5 passa subtraindo, e não somando. Outro erro é distribuir errado o parêntese: $2(x + 3)$ é $2x + 6$, e não $2x + 3$. Nas funções, confunde-se o papel dos coeficientes: $a$ é a taxa, que multiplica o $x$; $b$ é o valor inicial, que fica sozinho. Em $f(x) = 500 - 25x$, a taxa é $-25$ e o valor inicial é 500, mesmo com a ordem trocada na escrita.

Também é comum a questão pedir o valor de $x$ para um dado $f(x)$, e o candidato substituir no lugar errado. Se $f(x) = 2x + 100$ e o total recebido foi 200 reais, monta-se a equação $2x + 100 = 200$ e resolve-se $x = 50$ visitas. E atenção ao contexto: número de estabelecimentos, de pessoas e de dias não pode ser negativo nem fracionário quando se conta unidades inteiras; se a conta der isso, provavelmente a montagem está errada.

## 5. Exemplo Resolvido Passo a Passo

Um recenseador recebe 100 reais fixos por dia de trabalho mais 2 reais por estabelecimento visitado. Em um dia, ele recebeu 176 reais. Quantos estabelecimentos ele visitou? E quanto receberia se visitasse 50 estabelecimentos?

**Passo 1: montar a função.** Chamando de $x$ o número de visitas, o total recebido é $f(x) = 2x + 100$, com taxa de 2 reais por visita e valor inicial de 100 reais.

**Passo 2: montar a equação.** Para o total de 176 reais: $2x + 100 = 176$.

**Passo 3: isolar o $x$.** Subtraindo 100 dos dois lados: $2x = 76$. Dividindo por 2: $x = 38$ estabelecimentos visitados.

**Passo 4: conferir.** $2 \times 38 + 100 = 76 + 100 = 176$ reais, como informado.

**Passo 5: calcular para 50 visitas.** $f(50) = 2 \times 50 + 100 = 200$ reais. Resposta: **38 estabelecimentos** no dia em questão e **200 reais** se visitar 50 estabelecimentos.

## Pontos-chave

- Equação do 1º grau tem a forma $ax + b = c$; resolve-se isolando o $x$ com as operações inversas e conferindo por substituição.
- O que soma de um lado subtrai do outro; o que multiplica de um lado divide do outro; parênteses se distribuem primeiro.
- Função afim: $f(x) = ax + b$, com $a$ sendo a taxa de variação e $b$ o valor inicial; o gráfico é uma reta.
- A raiz da função é o $x$ que zera $f(x)$: $x = -\frac{b}{a}$.
- Com dois pontos, a taxa é a diferença dos valores dividida pela diferença dos $x$; depois acha-se o valor inicial.

## Fontes

- BRASIL. Ministério da Educação. **Base Nacional Comum Curricular (BNCC)** — Matemática, Ensino Fundamental: equações e função afim.
- FUNDAÇÃO CESGRANRIO. **Edital nº 03/2026**, Anexo III — conteúdo programático de Matemática do Recenseador.
- IBGE/ENCE. **Conhecimentos básicos para o Censo Agropecuário, Florestal e Aquícola** — apostila oficial de apoio ao Recenseador.
- DANTE, Luiz Roberto. **Matemática: Contexto e Aplicações**. São Paulo: Ática.
- IEZZI, Gelson; MURAKAMI, Carlos. **Fundamentos de Matemática Elementar**, volume 1. São Paulo: Atual.
