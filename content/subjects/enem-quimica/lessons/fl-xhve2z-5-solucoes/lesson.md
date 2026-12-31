# 12 - Soluções

## 1. Intuição e Cenário Real

Um soro fisiológico, um suco em pó dissolvido em água, o ar que respiramos e a água do mar têm algo em comum: são **soluções**, misturas homogêneas em que uma ou mais substâncias estão dispersas em outra sem formar fases visíveis separadas. Quando você dissolve açúcar no café, o açúcar desaparece da vista, mas continua ali: ele apenas se espalhou entre as moléculas do líquido. Entender soluções é entender quanto de uma substância existe em quanto de mistura, e é exatamente essa relação que o ENEM cobra em contextos de saúde, meio ambiente, indústria e laboratório.

A pergunta central do tema é sempre a mesma: qual é a **concentração**? Um rótulo que diz 0,9% de cloreto de sódio, um exame que informa glicose em miligramas por decilitro e um relatório que aponta chumbo em partes por milhão estão falando a mesma língua, só mudam as unidades. Quem domina a conversão entre essas linguagens resolve a maioria das questões sem decorar fórmulas isoladas, porque todas elas nascem de uma única ideia: quantidade de **soluto** dividida pela quantidade de **solução**.

## 2. Fundamentos Básicos

Numa solução, o **soluto** é a substância dissolvida, geralmente em menor quantidade, e o **solvente** é o meio que dissolve, geralmente em maior quantidade. Na água do mar, os sais são solutos e a água é o solvente. No ar, o oxigênio é um soluto gasoso e o nitrogênio funciona como solvente. A **solução** é o conjunto final, e sua massa é a soma das massas de soluto e solvente, embora o volume final nem sempre seja a soma exata dos volumes misturados.

A **concentração comum**, representada por $C$, relaciona a massa do soluto ao volume da solução: $C = \frac{m_1}{V}$, em gramas por litro. A **concentração em quantidade de matéria**, a antiga molaridade, representada por $\mathcal{M}$, relaciona o número de mols do soluto ao volume: $\mathcal{M} = \frac{n_1}{V} = \frac{m_1}{M_1 \cdot V}$, em mols por litro. O **título**, representado por $\tau$, compara massas: $\tau = \frac{m_1}{m}$, e multiplicado por 100 vira a porcentagem em massa. A **fração molar** compara mols: $x_1 = \frac{n_1}{n_1 + n_2}$. E a **normalidade**, representada por $N$, relaciona o número de equivalentes-grama ao volume: $N = \frac{eg}{V}$, relação que aparece em titulações e em textos mais antigos de laboratório.

[[interactive:int-1]]

## 3. Aprofundamento Técnico e Mecanismos

![Mapa das concentrações: soluto mais solvente formam a solução, e as concentrações comum, molar, título, fração molar, normalidade e ppm medem quanto soluto há em quanto de solução](images/mapa-concentracoes.svg)

A **solubilidade** é a quantidade máxima de soluto que um solvente consegue dissolver a uma temperatura dada. Abaixo desse limite, a solução é **insaturada**; exatamente no limite, **saturada**; acima dele, forma-se **precipitado**, o excesso que não se dissolve e se deposita, também chamado de corpo de fundo. As **curvas de solubilidade** mostram como esse limite varia com a temperatura: para a maioria dos sólidos, aquecer aumenta a solubilidade; para gases dissolvidos em líquido, aquecer diminui, e é por isso que refrigerante morno perde o gás mais rápido.

A **diluição** é o acréscimo de solvente sem alterar a quantidade de soluto. Como os mols de soluto se conservam, vale $\mathcal{M}_1 V_1 = \mathcal{M}_2 V_2$, e o mesmo raciocínio vale para a concentração comum. Retirar uma **alíquota**, uma porção da solução, não muda a concentração: muda apenas a quantidade de soluto presente naquela porção. Já na **mistura de soluções** de mesmo soluto, somam-se os mols e os volumes: $\mathcal{M}_f = \frac{\mathcal{M}_1 V_1 + \mathcal{M}_2 V_2}{V_1 + V_2}$. Em misturas com reação química, primeiro se consome o reagente limitante e só depois se calcula a concentração do que restou.

Para concentrações muito pequenas, usam-se **ppm** e **ppb**, partes por milhão e por bilhão. Em soluções aquosas diluídas, 1 ppm corresponde aproximadamente a 1 mg de soluto por litro de solução, porque 1 litro de água tem massa próxima de 1 quilograma. É a unidade típica de poluentes, metais pesados e qualidade da água. Também é importante separar concentração de quantidade: dobrar o volume de uma solução retirando o dobro de alíquota dobra a quantidade de soluto, mas a concentração continua exatamente a mesma.

A escolha da unidade depende do que se quer comunicar. Em farmácia e indústria de alimentos, a porcentagem em massa e a concentração em gramas por litro são práticas porque dispensam a massa molar. Em laboratório de análise e em reações químicas, a concentração em quantidade de matéria é preferida porque a estequiometria trabalha com mols: saber quantos mols há em cada litro permite prever quanto de outro reagente será consumido. Já o monitoramento ambiental usa ppm e ppb porque os poluentes estão presentes em quantidades minúsculas, invisíveis a qualquer balança comum, mas biologicamente relevantes. Converter entre essas unidades exige apenas duas pontes: a massa molar, que liga gramas a mols, e a densidade da solução, que liga massa a volume. Com essas duas pontes, qualquer concentração pode ser reescrita em qualquer outra, e a questão que parecia exigir uma fórmula decorada vira uma simples troca de linguagem.

[[interactive:int-2]]

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM raramente pede a fórmula seca; ele esconde a concentração num rótulo, num exame clínico, numa estação de tratamento de água ou numa receita de laboratório. A primeira pegadinha é a **unidade**: mililitros precisam virar litros antes de entrar na fórmula, e miligramas precisam virar gramas. A segunda é confundir massa de soluto com massa de solução no título, ou volume de solvente com volume de solução na concentração. A terceira é tratar alíquota como diluição: retirar parte da solução não altera a concentração do que ficou nem do que saiu.

Outra armadilha clássica envolve **íons**: ao dissolver um sal como o cloreto de cálcio, cada unidade de fórmula libera um íon cálcio e dois íons cloreto, de modo que a concentração de cloreto é o dobro da concentração do sal. Questões de saturação também aparecem com gráfico: o ponto acima da curva indica precipitado, o ponto sobre a curva indica saturação e o ponto abaixo indica insaturação, sempre lendo a temperatura indicada. Por fim, desconfie de alternativas que somam concentrações na mistura em vez de ponderar pelos volumes: a concentração final fica sempre entre as concentrações iniciais, mais perto da solução de maior volume.

## 5. Exemplo Resolvido Passo a Passo

Um frasco contém 100 mL de solução aquosa de hidróxido de sódio a 0,20 mol/L. Retira-se uma alíquota de 25 mL e acrescenta-se água até o volume final de 250 mL. Qual é a nova concentração?

Passo um: a alíquota retirada tem a mesma concentração do frasco, 0,20 mol/L, porque retirar parte da solução não muda a concentração. Passo dois: a quantidade de soluto nessa alíquota é $n = \mathcal{M} \cdot V = 0{,}20 \cdot 0{,}025 = 0{,}0050$ mol. Passo três: ao diluir até 250 mL, os mols se conservam e o volume aumenta dez vezes em relação à alíquota, logo a concentração cai dez vezes: $\mathcal{M}_2 = \frac{0{,}0050}{0{,}250} = 0{,}020$ mol/L. Pela fórmula da diluição, o mesmo resultado: $\mathcal{M}_1 V_1 = \mathcal{M}_2 V_2$ leva a $0{,}20 \cdot 25 = \mathcal{M}_2 \cdot 250$, portanto $\mathcal{M}_2 = 0{,}020$ mol/L.

Repare nos distratores prováveis: 0,20 mol/L seria a resposta de quem ignora a diluição; 0,050 mol/L viria de usar 100 mL como volume inicial em vez da alíquota de 25 mL; 2,0 mol/L inverteria a razão dos volumes. O caminho seguro é sempre o mesmo: identifique quantos mols de soluto você tem, identifique o volume final da solução e divida um pelo outro.

[[interactive:int-3]]

## Pontos-chave

- Solução é mistura homogênea de **soluto** dissolvido em **solvente**; concentração é sempre quantidade de soluto por quantidade de solução.
- Concentração comum $C = \frac{m_1}{V}$, molaridade $\mathcal{M} = \frac{n_1}{V}$, título $\tau = \frac{m_1}{m}$, fração molar $x_1 = \frac{n_1}{n_1+n_2}$ e normalidade $N = \frac{eg}{V}$ são a mesma ideia em unidades diferentes.
- Na **diluição**, os mols de soluto se conservam: $\mathcal{M}_1 V_1 = \mathcal{M}_2 V_2$. Retirar alíquota não muda a concentração.
- **Saturada** está no limite de solubilidade, **insaturada** abaixo dele e o excesso acima forma **precipitado**; gases ficam menos solúveis quando a temperatura sobe.
- Em água diluída, 1 ppm equivale a cerca de 1 mg/L; na mistura, a concentração final é média ponderada pelos volumes.

## Fontes

- BRASIL. Base Nacional Comum Curricular, Ensino Médio, Ciências da Natureza e suas Tecnologias: transformações químicas e quantificação de matéria.
- INEP. Matriz de Referência do ENEM, área de Ciências da Natureza e suas Tecnologias: relações quantitativas em soluções.
- ATKINS, Peter; JONES, Loretta. Princípios de Química: Questionando a Vida Moderna e o Meio Ambiente. Bookman.
- KOTZ, John C.; TREICHEL, Paul M. Química Geral e Reações Químicas. Cengage Learning.
- BROWN, Theodore L. et al. Química: A Ciência Central. Pearson.
