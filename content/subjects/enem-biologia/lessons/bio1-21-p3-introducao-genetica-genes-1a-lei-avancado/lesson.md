# 21.3 - Introdução à genética: Genes, 1ª Lei de Mendel e Probabilidade Genética: Avançado e Pegadinhas do ENEM

## 1. Intuição e Cenário Real

Um produtor de sementes colhe mil grãos de um cruzamento entre plantas heterozigotas e conta setecentos e quarenta amarelos e duzentos e sessenta verdes. Um aluno apressado diria que a proporção falhou, porque não deu exatamente setecentos e cinquenta para duzentos e cinquenta. Um geneticista diria o contrário: o resultado confirma a **primeira lei de Mendel**, porque desvios pequenos em torno do esperado são exatamente o que a estatística prevê.

Esta parte avançada trata do que separa quem decora a proporção **três para um** de quem entende o modelo. O ENEM, nas questões mais difíceis de genética, não pede apenas a conta direta. Ele apresenta dados experimentais com desvio, mistura probabilidade condicional com sexo e com vários filhos, esconde o genótipo dos pais atrás de informações parciais e cobra a leitura fina do enunciado: pelo menos um, nenhum, exatamente dois, sabendo que nasceu normal.

Dominar esse nível significa tratar cada questão como um problema de **eventos**: definir o que se quer, identificar se os eventos são independentes ou exclusivos, verificar se alguma informação já dada restringe o espaço de possibilidades e só então calcular. É essa disciplina, mais do que qualquer fórmula decorada, que resolve as questões avançadas de monoibridismo.

## 2. Fundamentos Básicos

O modelo mendeliano de um gene repousa sobre três suposições que convém explicitar. Primeira: o heterozigoto produz gametas dos dois tipos em proporções iguais, porque a **segregação** dos homólogos na meiose é equitativa. Segunda: a união dos gametas na fecundação é ao acaso, sem preferência por tipo. Terceira: todos os genótipos têm a mesma viabilidade, ou seja, nenhum deles morre antes de ser contado. Quando essas três condições valem, Aa × Aa produz um quarto AA, metade Aa e um quarto aa.

Cada suposição que falha deforma a proporção de um jeito característico, e reconhecer a deformação é uma habilidade avançada. Se um genótipo é letal, ele desaparece da contagem e a proporção entre os sobreviventes muda. Se há seleção de gametas ou distorção de segregação, um alelo aparece mais do que o outro na descendência. Se a amostra é pequena, o desvio é apenas ruído estatístico. A questão avançada costuma dar a proporção observada e pedir a explicação mais plausível.

Também é fundamento avançado distinguir **probabilidade a priori** de **probabilidade condicional**. A priori, um filho de Aa × Aa tem metade de chance de ser Aa. Mas se já se sabe que ele tem fenótipo dominante, a chance sobe para dois terços. E se já se sabe que ele é aa, a chance de ser Aa é zero. A informação nova não muda o cruzamento; muda o conjunto de casos que ainda são possíveis, e é sobre esse conjunto reduzido que a conta deve ser feita.

## 3. Aprofundamento Técnico e Mecanismos

O aprofundamento central desta parte é o cálculo com **vários filhos** e com expressões como pelo menos um e nenhum. A ferramenta é o **complemento**: a probabilidade de pelo menos um evento ocorrer é um menos a probabilidade de ele não ocorrer nenhuma vez. Para um casal Aa × Aa, a chance de um filho não ser afetado é três quartos. A chance de nenhum dos três filhos ser afetado é três quartos vezes três quartos vezes três quartos, igual a vinte e sete sessenta e quatro avos. Logo, a chance de pelo menos um filho afetado entre três é um menos isso, igual a **trinta e sete sessenta e quatro avos**.

Quando a questão pede exatamente um filho afetado entre três, entra a contagem das ordens possíveis. O filho afetado pode ser o primeiro, o segundo ou o terceiro: três arranjos. Cada arranjo específico tem probabilidade de um quarto vezes três quartos vezes três quartos. Somando os três arranjos, obtém-se **vinte e sete sessenta e quatro avos**. Esse raciocínio é a semente da distribuição binomial, e o ENEM o cobra na forma intuitiva, sem exigir a fórmula completa.

Outro mecanismo avançado é a **inferência de genótipo a partir de descendência numerosa**. Um animal de fenótipo dominante cruzado com parceiro recessivo que gera muitos filhos, todos dominantes, é provavelmente homozigoto dominante, mas nunca com certeza absoluta: se fosse heterozigoto, a chance de todos os filhos saírem dominantes seria metade elevado ao número de filhos, valor que diminui rápido, mas não chega a zero. Com dez filhos dominantes, essa chance é de um em mil e vinte e quatro. Em melhoramento genético, é assim que se avalia a pureza de um reprodutor: por probabilidade acumulada, não por prova definitiva.

Há ainda a interação entre probabilidade e **frequência na população**. Quando um dos genitores vem da população geral, sem histórico familiar, a chance de ele ser portador de uma doença recessiva rara não é metade nem dois terços: é a frequência de portadores naquela população, um dado que a questão precisa fornecer. O erro avançado clássico é aplicar dois terços fora do contexto em que ele vale, que é apenas o filho saudável de dois portadores confirmados.

Por fim, o desvio estatístico merece respeito quantitativo. Em mil descendentes de Aa × Aa, espera-se cerca de duzentos e cinquenta recessivos, mas valores como duzentos e trinta ou duzentos e setenta são perfeitamente compatíveis com o modelo. Já uma proporção próxima de um para um, numa amostra grande, não é desvio: é sinal de que o cruzamento não era Aa × Aa, e sim Aa × aa, ou de que outra hipótese genética está em jogo.

![Diagrama de probabilidade avançada no monoibridismo mendeliano](images/mendel_avancado_probabilidade.webp)

## 4. Como o ENEM Cobra e Pegadinhas

Nas questões avançadas, o ENEM combina pelo menos duas camadas: condicional com sexo, vários filhos com pelo menos um, ou dedução de genótipo com cálculo. A primeira pegadinha é a expressão **pelo menos um**, que quase nunca se calcula somando caso a caso; o caminho seguro é o complemento, um menos nenhum. Quem soma as chances de um, de dois e de três filhos afetados sem cuidado costuma contar casos repetidos e passar de cem por cento.

A segunda pegadinha é o **exatamente**, que exige considerar as ordens de nascimento. Exatamente um filho afetado entre três não é um quarto, nem um quarto ao cubo: são três arranjos, cada um com sua probabilidade. A terceira pegadinha é aplicar a probabilidade condicional quando ela não foi pedida, ou esquecê-la quando o enunciado diz sabendo que nasceu saudável. A frase sabendo que é o sinal de que o espaço amostral encolheu.

A quarta pegadinha é a certeza indevida na inferência de genótipo. Muitos filhos dominantes tornam o homozigoto dominante provável, mas a alternativa que afirma certeza absoluta está errada em genética de cruzamentos finitos. A quinta pegadinha é trocar a ordem dos eventos independentes: menino e afetado é um oitavo para o casal de portadores, mas afetado entre os meninos continua sendo um quarto, porque condicionar ao sexo não muda o gene autossômico. Ler se a pergunta é conjunta ou condicional decide a conta.

Também aparece a pegadinha da proporção observada em amostra pequena. Quatro filhotes, três dominantes e um recessivo, não provam o modelo, assim como quatro dominantes não o refutam. A prova gosta de alternativas que tratam amostras minúsculas como demonstração definitiva, e a resposta correta reconhece o papel do acaso.

## 5. Exemplo Resolvido Passo a Passo

Considere o problema a seguir. Um casal, ambos heterozigotos para uma doença autossômica recessiva, planeja ter três filhos. Qual é a probabilidade de pelo menos um deles nascer afetado pela doença?

Primeiro passo: identificar o cruzamento e a probabilidade básica. O cruzamento é Aa × Aa, e cada filho tem um quarto de chance de ser aa, afetado, e três quartos de chance de não ser afetado. Segundo passo: reconhecer a expressão pelo menos um e escolher o caminho do complemento. Em vez de somar os casos de um, dois e três afetados, calcula-se a probabilidade de nenhum filho ser afetado e subtrai-se de um.

Terceiro passo: calcular nenhum afetado. Os nascimentos são independentes, logo multiplica-se três quartos por três quartos por três quartos, obtendo vinte e sete sessenta e quatro avos. Quarto passo: aplicar o complemento. Um menos vinte e sete sessenta e quatro avos é igual a **trinta e sete sessenta e quatro avos**, aproximadamente cinquenta e oito por cento.

Quinto passo: conferir a plausibilidade. Com um filho, a chance de afetado é vinte e cinco por cento; com três filhos, a chance de pelo menos um afetado sobe para cerca de cinquenta e oito por cento, sem chegar perto de cem. O resultado faz sentido e ilustra por que famílias maiores de portadores enfrentam risco acumulado relevante, ainda que cada gestação individual mantenha o mesmo um quarto. Se a pergunta fosse exatamente um afetado entre os três, a resposta seria outra, vinte e sete sessenta e quatro avos, calculada pelos três arranjos possíveis.

## Pontos-chave

- O modelo Aa × Aa supõe segregação equitativa, fecundação ao acaso e viabilidade igual dos genótipos.
- **Pelo menos um** se calcula pelo complemento: um menos a probabilidade de nenhum.
- **Exatamente um** entre vários filhos exige contar os arranjos de ordem de nascimento.
- Descendência numerosa sem recessivos torna o homozigoto dominante provável, nunca certo.
- Desvio pequeno em amostra grande confirma o modelo; proporção muito diferente pede outra hipótese.

## Fontes

- MENDEL, Gregor. Versuche über Pflanzen-Hybriden. Verhandlungen des naturforschenden Vereines in Brünn, 1866.
- GRIFFITHS, Anthony J. F. et al. Introdução à Genética. Rio de Janeiro: Guanabara Koogan.
- SNUSTAD, D. Peter; SIMMONS, Michael J. Fundamentos de Genética. Rio de Janeiro: Guanabara Koogan.
- Khan Academy. Probabilidades em genética. Disponível em: https://pt.khanacademy.org/science/ap-biology/heredity/mendelian-genetics-ap/a/probabilities-in-genetics
- REECE, Jane B. et al. Biologia de Campbell. Porto Alegre: Artmed.
