# 22.2 - Heredograma, Cruzamento Teste e Retrocruzamento: Aprofundamento e Aplicações

## 1. Intuição e Cenário Real

Um casal de primos de primeiro grau procura aconselhamento porque na família existe uma doença recessiva rara. A pergunta deles não é apenas qual é o risco, mas por que o fato de serem primos muda esse risco. A resposta está no heredograma: primos compartilham avós, e um alelo recessivo presente num avô pode descer pelos dois lados da família e se encontrar, em dose dupla, num filho do casal. É a **consanguinidade** aumentando a chance de homozigose recessiva.

Nesta parte de aprofundamento, o heredograma deixa de ser apenas leitura de padrão e vira instrumento de cálculo de risco para casais concretos da família. O procedimento combina três elementos: a probabilidade de cada pessoa ser portadora, deduzida de sua posição no heredograma; a frequência de portadores na população, quando o parceiro vem de fora da família; e as regras de probabilidade que combinam esses valores até o risco final para a criança.

Ao mesmo tempo, o **cruzamento-teste** e o **retrocruzamento** ganham sua dimensão aplicada no melhoramento genético. Testar reprodutores, recuperar o fundo genético de uma linhagem elite enquanto se introduz um gene de resistência: são operações desenhadas com a mesma lógica do heredograma, a de acompanhar alelos através das gerações com probabilidades conhecidas. Quem entende a família humana entende também o plantel e a lavoura.

## 2. Fundamentos Básicos

O cálculo de risco num heredograma segue um roteiro fixo. Primeiro, classifica-se o padrão de herança. Segundo, atribuem-se os genótipos certos e as probabilidades de portador para os indivíduos incertos. Terceiro, monta-se o cruzamento do casal em questão combinando as probabilidades dos dois parceiros. Quarto, aplica-se a probabilidade mendeliana do cruzamento resultante. Cada etapa usa o resultado da anterior, e pular etapas é a origem da maioria dos erros.

Os valores clássicos de probabilidade de portador precisam estar na ponta da língua. Filho saudável de dois portadores confirmados: **dois terços** de chance de ser portador. Filho de um afetado recessivo: portador obrigatório, probabilidade um. Pai ou mãe de afetado recessivo: portador obrigatório. Irmão saudável de afetado: dois terços. Pessoa sem histórico familiar: a frequência de portadores na população, fornecida pelo enunciado quando necessária.

A combinação de dois parceiros incertos usa a regra do e. Se a mulher tem dois terços de chance de ser portadora e o marido, vindo da população geral, tem um em cinquenta de chance de ser portador, a probabilidade de ambos serem portadores é dois terços vezes um cinquenta avos. Só então entra o um quarto mendeliano do cruzamento entre heterozigotos. O risco final é o produto das três parcelas, e esquecer qualquer uma delas infla ou reduz o resultado de forma grosseira.

A consanguinidade altera esse cálculo porque os parceiros não são independentes: eles compartilham ancestrais. Primos de primeiro grau compartilham, em média, um oitavo do material genético por descendência comum. Para doenças recessivas raras, esse compartilhamento eleva muito a chance de ambos carregarem o mesmo alelo raro herdado do ancestral comum, e é por isso que o risco para filhos de primos é maior do que para filhos de casais sem parentesco.

## 3. Aprofundamento Técnico e Mecanismos

O mecanismo técnico central é a **propagação de probabilidades** pelo heredograma. Cada relação de parentesco transmite alelos com probabilidades conhecidas: um heterozigoto transmite o alelo recessivo para metade dos filhos; um homozigoto dominante, para nenhum; um afetado recessivo, para todos. Percorrer o desenho multiplicando essas transmissões permite estimar a chance de um alelo raro ter descido até uma pessoa específica da família.

Considere uma mulher cujo irmão é afetado por doença recessiva e cujos pais são, portanto, portadores. Ela, saudável, tem dois terços de chance de ser portadora. Se ela tiver um filho com um homem da população geral cuja chance de portador é de um em trinta, o risco de filho afetado é dois terços vezes um trinta avos vezes um quarto, igual a **um cento e oitenta avos**. Repare na estrutura: probabilidade dela, probabilidade dele e probabilidade mendeliana, três fatores multiplicados em cadeia.

No melhoramento, o cruzamento-teste quantitativo segue lógica semelhante. Para declarar um reprodutor dominante como provavelmente puro, cruzam-se várias fêmeas recessivas e contam-se os filhotes. Se o reprodutor fosse heterozigoto, cada filhote teria metade de chance de ser recessivo; a probabilidade de nenhum recessivo em dez filhotes seria metade elevado a dez, cerca de um em mil. É esse número que dá confiança prática à seleção, e programas de melhoramento definem quantos filhotes de teste são exigidos conforme o risco aceitável.

O retrocruzamento aplicado tem outra finalidade: a **introgressão** de um gene. Cruza-se uma linhagem elite, produtiva mas suscetível a uma doença, com uma linhagem doadora resistente. Depois, os descendentes resistentes são retrocruzados repetidamente com a linhagem elite, selecionando a cada geração os portadores do gene de resistência. A cada retrocruzamento, a fração média do genoma da linhagem elite aumenta: metade na primeira geração híbrida, três quartos após um retrocruzamento, sete oitavos após dois, aproximando-se da linhagem original com o gene novo incorporado.

Esse processo mostra o retrocruzamento como ferramenta de desenho genético, e não apenas como conceito de prova. O mesmo raciocínio vale para recuperar características de uma raça animal, mantendo um alelo introduzido. Em todos os casos, a matemática é a da segregação mendeliana aplicada geração após geração, exatamente como no cálculo de risco de uma família humana.

![Diagrama de cálculo de risco em heredograma e consanguinidade](images/heredograma_risco_consanguinidade.webp)

## 4. Como o ENEM Cobra e Pegadinhas

Nas questões de aprofundamento, o ENEM costuma dar o heredograma com um casal destacado e pedir o risco para o filho deles, fornecendo às vezes a frequência de portadores na população. A pegadinha principal é usar a probabilidade errada para cada parceiro: aplicar dois terços a quem é portador obrigatório, ou metade a quem deveria ser dois terços, ou ignorar a frequência populacional do parceiro de fora da família.

A segunda pegadinha é esquecer um dos fatores da cadeia. O risco final multiplica a chance de a mãe ser portadora, a chance de o pai ser portador e o um quarto do cruzamento. Alternativas erradas frequentemente correspondem ao produto de apenas dois desses fatores, premiando quem monta a conta completa e punindo quem para no meio.

A terceira pegadinha envolve a consanguinidade descrita sem a palavra consanguinidade: o enunciado diz que o casal é formado por primos, ou que os pais são parentes, e espera que o candidato reconheça o aumento do risco para doenças recessivas. A explicação correta menciona o ancestral comum e a maior chance de homozigose, e não qualquer ideia de degeneração genética genérica.

A quarta pegadinha é confundir a finalidade do retrocruzamento aplicado. Retrocruzar repetidamente com a linhagem elite serve para recuperar o fundo genético dela mantendo o gene introduzido; não serve para aumentar a fração do genoma doador nem para eliminar o gene selecionado, que é justamente preservado pela seleção a cada geração. Ler a direção do processo decide a alternativa.

## 5. Exemplo Resolvido Passo a Passo

Considere o problema a seguir. Uma mulher saudável tem um irmão afetado por uma doença autossômica recessiva. Ela se casa com um homem saudável, sem parentesco e sem histórico familiar, numa população em que uma em cada quarenta pessoas é portadora do alelo da doença. Qual é a probabilidade de o primeiro filho do casal nascer afetado?

Primeiro passo: classificar e localizar a mulher no heredograma. O irmão afetado prova que os pais dela são portadores. Ela, saudável, tem dois terços de chance de ser portadora e um terço de ser homozigota normal. Segundo passo: avaliar o marido. Sem histórico familiar, vale a frequência populacional dada: um em quarenta de chance de ser portador.

Terceiro passo: combinar os fatores. Para o filho ser afetado, é preciso que a mãe seja portadora, que o pai seja portador e que a criança receba o alelo recessivo dos dois, evento de um quarto no cruzamento entre heterozigotos. Multiplicando: dois terços vezes um quarenta avos vezes um quarto, igual a dois dividido por quatrocentos e oitenta, ou seja, **um duzentos e quarenta avos**, cerca de zero vírgula quatro por cento.

Quarto passo: interpretar. O risco é baixo porque depende de o marido, vindo da população geral, também ser portador de um alelo raro. Se o marido fosse primo dela, com ancestral comum na família onde o alelo circula, a probabilidade dele ser portador seria muito maior que um em quarenta, e o risco final subiria proporcionalmente. É essa comparação que o aconselhamento genético apresenta ao casal, com números, e não com impressões.

## Pontos-chave

- Risco em heredograma é produto em cadeia: chance da mãe, chance do pai e um quarto mendeliano.
- Filho saudável de portadores: **dois terços** de chance de portador; filho de afetado recessivo: portador obrigatório.
- Parceiro de fora da família entra com a **frequência populacional** de portadores.
- **Consanguinidade** eleva o risco recessivo pelo ancestral comum compartilhado.
- Retrocruzamentos repetidos recuperam o fundo genético elite mantendo o gene introduzido por seleção.

## Fontes

- GRIFFITHS, Anthony J. F. et al. Introdução à Genética. Rio de Janeiro: Guanabara Koogan.
- SNUSTAD, D. Peter; SIMMONS, Michael J. Fundamentos de Genética. Rio de Janeiro: Guanabara Koogan.
- REECE, Jane B. et al. Biologia de Campbell. Porto Alegre: Artmed.
- MENDEL, Gregor. Versuche über Pflanzen-Hybriden. Verhandlungen des naturforschenden Vereines in Brünn, 1866.
- Khan Academy. Probabilidades em genética. Disponível em: https://pt.khanacademy.org/science/ap-biology/heredity/mendelian-genetics-ap/a/probabilities-in-genetics
