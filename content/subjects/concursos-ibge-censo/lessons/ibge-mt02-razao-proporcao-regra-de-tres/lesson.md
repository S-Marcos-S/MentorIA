# 25 - Razão, proporção e regra de três

Quase toda conta do trabalho de campo é uma comparação: quantas sacas por hectare, quantos estabelecimentos por recenseador, quantos litros de combustível por quilômetro de estrada de terra. A **razão** é a linguagem dessas comparações, a **proporção** é a igualdade entre duas razões e a **regra de três** é o atalho para descobrir um valor desconhecido quando as grandezas variam de forma proporcional. Dominar esse trio é dominar a ferramenta mais usada da prova de Matemática do Recenseador.

![Diagrama de razão, proporção e regra de três](images/ibge-mt02-razao-proporcao-regra-de-tres-diagrama.svg)

## 1. Intuição e Cenário Real

Um estabelecimento colheu 180 sacas de milho em 6 hectares. Outro colheu 240 sacas em 10 hectares. Qual foi mais produtivo? Comparar só as sacas engana, porque as áreas são diferentes. A comparação justa é a **produtividade**: $180 \div 6 = 30$ sacas por hectare no primeiro e $240 \div 10 = 24$ sacas por hectare no segundo. O primeiro, mesmo colhendo menos no total, produziu mais por hectare. É exatamente esse tipo de leitura que o Censo Agropecuário faz ao divulgar resultados: totais sozinhos contam pouco; razões contam a história.

O mesmo raciocínio vale para o planejamento da coleta. Se 4 recenseadores visitam 120 estabelecimentos em um dia, quantos visitam 7 recenseadores no mesmo ritmo? Antes de qualquer conta, a intuição diz: mais gente, mais visitas, na mesma proporção. Cada recenseador faz $120 \div 4 = 30$ visitas, logo 7 fazem $7 \times 30 = 210$. A regra de três formaliza essa intuição e também resolve o caso contrário, em que mais gente significa menos tempo.

## 2. Fundamentos Básicos

**Razão** é a comparação entre duas grandezas por meio de uma divisão. A razão entre $a$ e $b$, com $b$ diferente de zero, escreve-se $\frac{a}{b}$ ou $a : b$ e lê-se **a para b**. Se uma área de 50 hectares tem 30 de milho, a razão entre a área de milho e a área total é $\frac{30}{50} = \frac{3}{5}$: de cada 5 hectares, 3 são de milho. A **ordem importa**: a razão entre a área total e a de milho é $\frac{50}{30} = \frac{5}{3}$, um valor diferente, com outro significado.

Muitas razões têm nome próprio. **Produtividade** é produção dividida pela área, em sacas por hectare. **Densidade demográfica** é habitantes divididos pela área, em habitantes por quilômetro quadrado. **Velocidade média** é distância dividida pelo tempo. **Escala** de um mapa é a razão entre a medida no desenho e a medida real. Em todos os casos, a unidade da razão carrega as duas grandezas: sacas por hectare não é o mesmo que hectares por saca.

**Proporção** é a igualdade entre duas razões: $\frac{a}{b} = \frac{c}{d}$. Dela decorre a **propriedade fundamental das proporções**: o produto dos extremos é igual ao produto dos meios, ou seja, $a \times d = b \times c$. É essa propriedade que permite encontrar um valor desconhecido: em $\frac{3}{5} = \frac{x}{50}$, temos $5x = 3 \times 50 = 150$, logo $x = 30$.

Duas grandezas são **diretamente proporcionais** quando variam na mesma razão: dobrar uma dobra a outra, como área plantada e quantidade de semente. São **inversamente proporcionais** quando uma dobra e a outra cai à metade: dobrar o número de trabalhadores, mantido o ritmo, reduz o tempo à metade. Na relação direta, a razão entre os valores é constante; na inversa, o **produto** é constante. Identificar o tipo de relação antes de montar a conta é o passo decisivo.

Na **divisão proporcional**, reparte-se um total seguindo uma razão. Para dividir 150 hectares entre duas culturas na razão $2 : 3$, somam-se as partes: $2 + 3 = 5$ partes, cada uma valendo $150 \div 5 = 30$ hectares. A primeira cultura fica com $2 \times 30 = 60$ hectares e a segunda com $3 \times 30 = 90$ hectares. Conferindo: $60 + 90 = 150$ e $60 : 90 = 2 : 3$.

## 3. Aprofundamento Técnico e Mecanismos

A **regra de três simples** resolve problemas com duas grandezas proporcionais, três valores conhecidos e um desconhecido. O procedimento é sempre o mesmo: organizar os valores em colunas por grandeza, decidir se a relação é direta ou inversa e só então calcular.

**Exemplo direto.** Para plantar 6 hectares de milho gastam-se 18 quilogramas de semente. Quantos quilogramas são necessários para 10 hectares, no mesmo espaçamento? Mais área, mais semente: relação direta. Montando a proporção $\frac{6}{10} = \frac{18}{x}$, obtemos $6x = 180$ e $x = 30$ quilogramas. Conferindo pela taxa unitária: $18 \div 6 = 3$ quilogramas por hectare, e $10 \times 3 = 30$.

**Exemplo inverso.** Seis trabalhadores colhem uma lavoura em 10 dias. Em quantos dias 15 trabalhadores, no mesmo ritmo, fariam a mesma colheita? Mais trabalhadores, menos dias: relação inversa, e o produto se conserva. O trabalho total é $6 \times 10 = 60$ dias de um trabalhador; com 15 trabalhadores, são $60 \div 15 = 4$ dias. Quem multiplica cruzado como se fosse direta encontra 25 dias, um absurdo, pois mais gente não pode demorar mais. Esse **teste de sanidade** ao final de cada conta evita o erro mais comum da regra de três.

A **regra de três composta** envolve três ou mais grandezas. A forma mais segura de resolvê-la é a **taxa por unidade**: reduza tudo a quanto uma unidade produz em uma unidade de tempo. Exemplo: 3 equipes visitam 450 estabelecimentos em 5 dias. Quantos estabelecimentos 5 equipes visitam em 6 dias, no mesmo ritmo? A taxa é $450 \div (3 \times 5) = 450 \div 15 = 30$ estabelecimentos por equipe por dia. Com 5 equipes em 6 dias: $5 \times 6 \times 30 = 900$ estabelecimentos. Conferindo por razões: as equipes sobem na razão $\frac{5}{3}$ e os dias na razão $\frac{6}{5}$; o total sobe na razão $\frac{5}{3} \times \frac{6}{5} = 2$, e $450 \times 2 = 900$.

Nem toda relação é proporcional, e a prova explora isso. A idade de uma pessoa e a sua altura não são proporcionais; o preço de uma corrida com bandeirada fixa também não, porque há uma parcela que não varia. Antes de aplicar a regra de três, pergunte: se uma grandeza dobrar, a outra dobra ou cai à metade, exatamente? Se a resposta for não, a regra de três não se aplica diretamente.

## 4. Como a Prova Cobra e Pegadinhas

As pegadinhas clássicas são quatro. Primeira: **inverter a ordem da razão**, respondendo hectares por saca quando pedem sacas por hectare. Segunda: **tratar relação inversa como direta**, multiplicando cruzado e obtendo um resultado absurdo sem perceber. Terceira: **misturar unidades**, como comparar 2 quilômetros com 500 metros sem converter antes; razões só fazem sentido com unidades compatíveis. Quarta: na divisão proporcional, **dividir o total pela razão errada**, esquecendo de somar as partes antes de achar o valor de cada parte.

Também é comum a questão dar a taxa pronta disfarçada: **a cada 4 hectares, 1 recenseador** significa razão de 4 para 1. E atenção às palavras **por** e **a cada**: elas quase sempre indicam uma razão, e o que vem depois do **por** é o denominador. Sacas por hectare: sacas divididas por hectares.

## 5. Exemplo Resolvido Passo a Passo

Uma equipe de coleta usa 5 recenseadores e conclui um setor de 400 estabelecimentos em 8 dias, trabalhando no mesmo ritmo. O supervisor quer concluir um setor idêntico em 5 dias. Quantos recenseadores serão necessários?

**Passo 1: identificar a relação.** Para o mesmo trabalho, mais recenseadores significam menos dias: relação **inversa** entre recenseadores e dias.

**Passo 2: conservar o produto.** O trabalho total é $5 \times 8 = 40$ dias de um recenseador. Chamando de $x$ o número de recenseadores para 5 dias: $x \times 5 = 40$.

**Passo 3: resolver.** $x = 40 \div 5 = 8$ recenseadores.

**Passo 4: teste de sanidade.** O prazo caiu de 8 para 5 dias, então a equipe precisa crescer: de 5 para 8 recenseadores, o que faz sentido. Se a conta fosse tratada como direta, o resultado seria menor que 5, o que seria absurdo, pois menos gente não termina mais rápido.

**Passo 5: conferir pela taxa.** Cada recenseador visita $400 \div 40 = 10$ estabelecimentos por dia. Com 8 recenseadores em 5 dias: $8 \times 5 \times 10 = 400$ estabelecimentos. Resposta: **8 recenseadores**.

## Pontos-chave

- Razão compara grandezas por divisão, e a ordem importa: sacas por hectare é diferente de hectares por saca.
- Proporção é a igualdade entre duas razões; nela, o produto dos extremos é igual ao produto dos meios.
- Relação direta: crescem juntas e multiplica-se cruzado. Relação inversa: uma sobe e a outra desce, e o produto se conserva.
- Na divisão proporcional, some as partes da razão para achar o valor de cada parte.
- Termine sempre com o teste de sanidade: o resultado cresceu ou diminuiu no sentido esperado?

## Fontes

- BRASIL. Ministério da Educação. **Base Nacional Comum Curricular (BNCC)** — Matemática, Ensino Fundamental: razão, proporção e regra de três.
- FUNDAÇÃO CESGRANRIO. **Edital nº 03/2026**, Anexo III — conteúdo programático de Matemática do Recenseador.
- IBGE/ENCE. **Conhecimentos básicos para o Censo Agropecuário, Florestal e Aquícola** — apostila oficial de apoio ao Recenseador.
- DANTE, Luiz Roberto. **Matemática: Contexto e Aplicações**. São Paulo: Ática.
- IMPA. **Portal da OBMEP** — videoaulas de razões, proporções e regra de três simples e composta.
