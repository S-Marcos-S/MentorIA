# 03 - Cálculos químicos

## 1. Intuição e Cenário Real

Uma receita de bolo pede duzentos gramas de açúcar, e não um número de moléculas de açúcar. Na cozinha, na farmácia e na indústria, a balança é o instrumento disponível: ela mede massa, em gramas ou quilogramas.

Imagine dois recipientes sobre uma bancada. Em um deles há dezoito gramas de água; no outro, quarenta e quatro gramas de gás carbônico. As massas são diferentes, mas os dois recipientes guardam exatamente o mesmo número de moléculas: cerca de seiscentos e dois sextilhões. Essa quantidade-padrão de partículas recebe o nome de mol, e é ela que organiza praticamente todos os cálculos desta aula.

O mesmo raciocínio aparece em situações bem concretas, como a dose de um suplemento, um botijão de gás vendido por massa e o percentual de nitrogênio de um fertilizante. Nesses casos, converter massa em número de partículas, ou o contrário, é a habilidade central — e é exatamente isso que o ENEM cobra, quase sempre dentro de um contexto do cotidiano, da saúde, da agricultura ou do meio ambiente.

## 2. Fundamentos Básicos

Para medir a massa de um único átomo, o grama é uma unidade grande demais. Por isso a química usa a **unidade de massa atômica**, de símbolo **u**, definida como um doze avos da massa de um átomo de carbono-12. Assim, um átomo de carbono-12 tem massa de doze u por definição, um átomo de oxigênio tem massa aproximada de dezesseis u e um átomo de hidrogênio, de um u. A **massa atômica** de um elemento é a média das massas de seus isótopos, em u. Já a **massa molecular** é a soma das massas atômicas de todos os átomos de uma molécula: a da água, $\mathrm{H_2O}$, vale $2 \times 1 + 16 = 18\ \mathrm{u}$.

O **mol** é a unidade de **quantidade de matéria** do Sistema Internacional. Um mol de qualquer espécie química contém exatamente $6{,}02214076 \times 10^{23}$ entidades elementares — átomos, moléculas, íons ou elétrons, conforme o que se está contando. Esse valor é a **constante de Avogadro**, $N_A$, e nas provas costuma ser aproximado para $6{,}02 \times 10^{23}\ \mathrm{mol^{-1}}$ ou simplesmente $6 \times 10^{23}\ \mathrm{mol^{-1}}$.

A **massa molar**, representada por $M$, é a massa de um mol de uma substância, expressa em gramas por mol. O ponto que torna tudo prático é que o valor numérico da massa molar, em gramas por mol, coincide com o valor da massa atômica ou molecular em u. Uma molécula de água tem massa de dezoito u; um mol de moléculas de água tem massa de dezoito gramas. Com a massa molar, a conversão entre massa e quantidade de matéria fica direta:

$$n = \frac{m}{M}$$

em que $n$ é a quantidade de matéria em mol, $m$ é a massa da amostra em gramas e $M$ é a massa molar em gramas por mol. Invertendo a relação, $m = n \times M$. E para passar da quantidade de matéria ao **número de partículas**, multiplica-se pela constante de Avogadro: $N = n \times N_A$.

[[interactive:int-1]]

## 3. Aprofundamento Técnico e Mecanismos

O primeiro cuidado técnico é com as **substâncias simples diatômicas**: hidrogênio $\mathrm{H_2}$, oxigênio $\mathrm{O_2}$, nitrogênio $\mathrm{N_2}$, cloro $\mathrm{Cl_2}$, flúor $\mathrm{F_2}$, bromo $\mathrm{Br_2}$ e iodo $\mathrm{I_2}$ existem na natureza como moléculas de dois átomos. Portanto, a massa molar dessas substâncias é o dobro da massa atômica do elemento. Um mol de átomos de oxigênio tem dezesseis gramas, mas um mol de gás oxigênio, $\mathrm{O_2}$, tem trinta e dois gramas. Um mol de átomos de cloro tem cerca de trinta e cinco gramas e meio, enquanto um mol de gás cloro, $\mathrm{Cl_2}$, tem cerca de setenta e um gramas.

O segundo cuidado é com o **volume molar**. Nas **condições normais de temperatura e pressão**, as CNTP — zero grau Celsius e uma atmosfera —, um mol de qualquer gás ideal ocupa aproximadamente vinte e dois vírgula quatro litros. Logo, para um gás nas CNTP, $V = n \times 22{,}4\ \mathrm{L}$. Mas atenção: esse valor vale só para gases e só nessas condições. Para líquidos e sólidos, o volume de um mol depende da substância e da sua densidade. Um mol de água líquida tem dezoito gramas e, com densidade próxima de um grama por mililitro, ocupa cerca de dezoito mililitros — e não vinte e dois vírgula quatro litros.

![Mapa de conversões entre massa, mol, número de partículas e volume de gás](images/mapa-conversoes.svg)

O diagrama resume a estratégia geral: o mol é o centro do mapa, e todas as conversões passam por ele. Da massa para o mol, divide-se pela massa molar; do mol para as partículas, multiplica-se pela constante de Avogadro; do mol para o volume de um gás nas CNTP, multiplica-se por vinte e dois vírgula quatro litros. No sentido contrário, cada operação se inverte. Não existe atalho direto entre massa e número de partículas: o caminho sempre passa pelo mol.

[[interactive:int-2]]

Restam as três fórmulas que descrevem a composição de uma substância. A **fórmula centesimal**, ou percentual, indica a porcentagem em massa de cada elemento. Na água, os dois hidrogênios somam dois gramas em dezoito gramas por mol, ou seja, cerca de onze vírgula um por cento da massa; o oxigênio responde pelos outros oitenta e oito vírgula nove por cento. A **fórmula mínima**, ou empírica, indica a menor proporção inteira entre os átomos: a glicose, $\mathrm{C_6H_{12}O_6}$, tem fórmula mínima $\mathrm{CH_2O}$, obtida dividindo todos os índices por seis. E a **fórmula molecular** indica o número exato de átomos de cada elemento na molécula. Para obtê-la a partir da fórmula mínima, usa-se a massa molar: a fórmula mínima $\mathrm{CH_2O}$ tem massa de trinta gramas por mol; se a massa molar da substância é cento e oitenta gramas por mol, o fator é seis, e a fórmula molecular é $\mathrm{C_6H_{12}O_6}$.

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM raramente pede a definição de mol isolada. O padrão é embutir a conversão em um contexto: a dose de um medicamento, a emissão de gás carbônico de um veículo, o teor de um nutriente em um alimento, a quantidade de fertilizante aplicada em uma lavoura. A questão fornece as massas molares ou os dados necessários e espera que o estudante monte o caminho massa, mol e partículas — ou o caminho inverso — sem se perder nas unidades.

As pegadinhas mais recorrentes são bem conhecidas. A primeira é a substância diatômica: usar dezesseis gramas por mol para o gás oxigênio em vez de trinta e dois, ou trinta e cinco e meio para o gás cloro em vez de setenta e um. A segunda é aplicar os vinte e dois vírgula quatro litros a líquidos e sólidos, ou a gases fora das CNTP sem que a questão autorize. A terceira é confundir massa molecular com massa molar: dezoito u é a massa de uma molécula de água; dezoito gramas por mol é a massa de um mol delas — mesmo número, grandezas completamente diferentes. A quarta é contar átomos quando a questão pede moléculas, ou o contrário: um mol de moléculas de água contém dois mols de átomos de hidrogênio e um mol de átomos de oxigênio, totalizando três mols de átomos. A quinta é tratar a fórmula centesimal como proporção de átomos, quando ela é proporção de massa. E a sexta é esquecer de converter unidades antes de calcular: miligramas para gramas, mililitros para litros, toneladas para quilogramas. Em questões de fórmula mínima a partir de porcentagens, o roteiro é sempre o mesmo: supor cem gramas de substância, transformar cada porcentagem em massa, dividir pela massa atômica de cada elemento para obter a proporção em mol e simplificar até os menores inteiros.

## 5. Exemplo Resolvido Passo a Passo

Considere um cilindro que contém oitenta e oito gramas de gás carbônico, $\mathrm{CO_2}$, nas CNTP. Queremos saber quantos mols há no cilindro, quantas moléculas isso representa e qual volume o gás ocupa. Dados: carbono igual a doze gramas por mol, oxigênio igual a dezesseis gramas por mol, constante de Avogadro igual a $6{,}02 \times 10^{23}\ \mathrm{mol^{-1}}$ e volume molar nas CNTP igual a vinte e dois vírgula quatro litros por mol.

Primeiro passo: calcular a massa molar do gás carbônico somando as massas de todos os átomos da fórmula. $M = 12 + 2 \times 16 = 44\ \mathrm{g/mol}$. Segundo passo: converter a massa em quantidade de matéria dividindo pela massa molar. $n = 88 / 44 = 2\ \mathrm{mol}$. Terceiro passo: converter a quantidade de matéria em número de moléculas multiplicando pela constante de Avogadro. $N = 2 \times 6{,}02 \times 10^{23} = 1{,}204 \times 10^{24}$ moléculas. Quarto passo: como se trata de um gás nas CNTP, o volume é a quantidade de matéria multiplicada pelo volume molar. $V = 2 \times 22{,}4 = 44{,}8\ \mathrm{L}$.

Confira a coerência do resultado: oitenta e oito gramas são exatamente o dobro da massa molar, então dois mols é o esperado; o número de moléculas é o dobro da constante de Avogadro; e o volume é o dobro de vinte e dois vírgula quatro litros. Se a pergunta fosse sobre átomos de oxigênio, haveria um passo a mais: cada molécula de gás carbônico tem dois átomos de oxigênio, logo dois mols de moléculas contêm quatro mols de átomos de oxigênio.

[[interactive:int-3]]

## Pontos-chave

- Um mol contém $6{,}02 \times 10^{23}$ partículas; é uma unidade de contagem, e é preciso dizer mol de quê — átomos, moléculas ou íons.
- A massa molar, em gramas por mol, tem o mesmo valor numérico da massa atômica ou molecular em u; a conversão central é $n = m / M$.
- Substâncias simples diatômicas como $\mathrm{O_2}$ e $\mathrm{Cl_2}$ têm massa molar igual ao dobro da massa atômica do elemento.
- Nas CNTP, um mol de qualquer gás ideal ocupa vinte e dois vírgula quatro litros; líquidos e sólidos não seguem esse valor — um mol de água líquida ocupa cerca de dezoito mililitros.
- Fórmula centesimal é porcentagem em massa, fórmula mínima é a menor proporção inteira de átomos e fórmula molecular sai da mínima multiplicada pelo fator dado pela massa molar.

## Fontes

- IUPAC — International Union of Pure and Applied Chemistry, definições de mol, constante de Avogadro e massa atômica.
- Bureau International des Poids et Mesures, Sistema Internacional de Unidades (SI), definição atual do mol.
- Brasil, Ministério da Educação, Base Nacional Comum Curricular (BNCC), Ciências da Natureza e suas Tecnologias.
- Atkins, P.; Jones, L. Princípios de Química: Questionando a Vida Moderna e o Meio Ambiente. Bookman.
- Brown, T. L. e colaboradores. Química: A Ciência Central. Pearson.
