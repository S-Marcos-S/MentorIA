# 27 - Biotecnologia

## 1. Intuição e Cenário Real

Um teste que detecta o material genético de um vírus a partir de uma amostra mínima, uma bactéria que produz insulina humana, uma planta resistente a uma praga e um mosquito modificado para reduzir a própria população nascem da **biotecnologia**: o uso de organismos, células ou moléculas biológicas para desenvolver produtos, processos e conhecimento. Na forma clássica, ela aparece na fermentação e na seleção de plantas e animais. Na forma moderna, manipula diretamente o DNA: corta trechos específicos, copia genes milhões de vezes, transfere genes entre espécies e edita sequências escolhidas.

A lógica é a de uma caixa de ferramentas. As **enzimas de restrição** cortam o DNA em pontos reconhecíveis. O **DNA recombinante** reúne fragmentos de origens diferentes numa molécula, geralmente com um **plasmídeo** como veículo. A **reação em cadeia da polimerase**, o **PCR**, amplifica um trecho escolhido do DNA. A **transcriptase reversa** converte RNA em DNA, permitindo estudar vírus de RNA e produzir genes sem íntrons. No ENEM, o tema cobra a relação entre técnica, etapa e finalidade: o que cada ferramenta faz, em que ordem as etapas acontecem e quais benefícios, limites e questões éticas acompanham cada aplicação.

## 2. Fundamentos Básicos

O primeiro par de conceitos é **organismo geneticamente modificado**, o **OGM**, e **transgênico**. OGM é o termo amplo: qualquer organismo cujo material genético foi alterado por técnicas de engenharia genética, o que inclui inserir um gene, retirar um gene ou modificar uma sequência já existente. Transgênico é um caso particular de OGM: aquele que recebeu material genético proveniente de outra espécie. Portanto, todo transgênico é um OGM, mas nem todo OGM é transgênico. Uma planta da qual se retirou um gene indesejado, sem entrada de DNA de outra espécie, é um OGM não transgênico; uma bactéria que recebeu o gene humano da insulina é transgênica.

As **enzimas de restrição**, também chamadas **endonucleases de restrição**, são produzidas naturalmente por bactérias, onde funcionam como defesa contra vírus. Cada uma reconhece uma sequência curta e específica do DNA, geralmente um **palíndromo**, sequência que se lê da mesma forma nas duas fitas em sentidos opostos, e corta a molécula nesse ponto. Muitas fazem cortes desencontrados nas duas fitas, deixando bases desemparelhadas nas pontas: são as **extremidades adesivas**, ou coesivas, que se encaixam por complementaridade com extremidades produzidas pelo mesmo corte. É esse encaixe que permite juntar fragmentos de DNA de origens diferentes de forma dirigida.

O **plasmídeo** é uma pequena molécula circular de DNA presente no citoplasma de muitas bactérias, separada do cromossomo bacteriano. Por ser pequeno, fácil de isolar e capaz de se replicar dentro da bactéria, ele é o **vetor** clássico da engenharia genética: o veículo que carrega o gene de interesse para dentro da célula hospedeira. Quando o gene é inserido no plasmídeo e a bactéria passa a expressá-lo, forma-se um **DNA recombinante**, molécula montada em laboratório com trechos de origens distintas. Isso só funciona porque o **código genético é universal**: a bactéria lê o gene humano e produz a proteína humana correspondente.

[[interactive:int-1]]

![Diagrama das ferramentas da biotecnologia: enzimas de restrição cortando o DNA em palíndromos e gerando extremidades adesivas, plasmídeo circular como vetor do DNA recombinante, PCR amplificando um trecho de DNA em ciclos de aquecimento, hibridização dos primers e construção das novas fitas, e transcriptase reversa convertendo RNA em DNA](images/biotecnologia.svg)

## 3. Aprofundamento Técnico e Mecanismos

A produção de uma proteína humana por bactérias mostra a sequência completa. Primeiro, o gene de interesse e o plasmídeo são cortados com a mesma enzima de restrição, de modo que as extremidades adesivas dos dois se encaixem por complementaridade. Em seguida, a enzima **DNA ligase** sela as emendas, firmando a ligação entre os fragmentos e formando o plasmídeo recombinante. Esse plasmídeo é então introduzido nas bactérias por **transformação**, processo pelo qual a célula incorpora DNA do meio. Nem toda bactéria incorpora o plasmídeo, por isso os plasmídeos de laboratório carregam um gene de resistência a antibiótico: cultivadas em meio com esse antibiótico, só sobrevivem as bactérias transformadas, que são então multiplicadas e passam a produzir a proteína em larga escala. Foi assim que a insulina humana passou a ser fabricada por bactérias recombinantes.

Há um obstáculo importante quando o gene vem de um eucarioto: os genes eucarióticos contêm **íntrons**, trechos que são removidos do RNA mensageiro no processo de **splicing**, e as bactérias não fazem splicing. Se o gene fosse transferido com íntrons, a bactéria produziria uma proteína errada. A solução usa a própria célula eucariótica: o gene é transcrito, o RNA passa pelo splicing e forma o RNA mensageiro maduro, sem íntrons; depois, a **transcriptase reversa** converte esse RNA maduro em DNA, gerando o **DNA complementar**, ou cDNA, que contém só a parte codificante e pode ser inserido no plasmídeo bacteriano.

O **PCR** resolve outro problema: obter muitas cópias de um trecho específico de DNA a partir de uma quantidade inicial mínima. Cada ciclo tem três etapas. No aquecimento, em torno de 95 °C, as ligações de hidrogênio se rompem e as duas fitas do DNA se separam. Na **hibridização**, ou anelamento, a temperatura cai para cerca de 65 °C e os **primers**, pequenos trechos de DNA que delimitam a região a ser copiada, ligam-se às sequências complementares. Na construção das novas fitas, em torno de 73 °C, a **DNA polimerase Taq**, enzima de bactérias termófilas que resiste ao aquecimento dos ciclos, sintetiza as fitas novas a partir dos primers. Como cada ciclo dobra o número de cópias do trecho, poucos ciclos geram milhões de moléculas, suficientes para detectar, comparar ou sequenciar o material.

Quando o alvo é um vírus de RNA, como o coronavírus, o PCR não pode começar direto, porque ele amplifica DNA. Entra então o **RT-PCR**: primeiro, a transcriptase reversa converte o RNA viral em DNA; só depois esse DNA é amplificado pelos ciclos do PCR. É essa combinação que permite detectar infecções a partir de amostras com pouquíssimo material genético viral. A mesma lógica de copiar e comparar trechos de DNA sustenta os testes de paternidade e a identificação forense, nos quais padrões de fragmentos são comparados entre indivíduos.

[[interactive:int-2]]

Uma aplicação ecológica da transgenia é o controle do mosquito *Aedes aegypti*, transmissor da dengue. Machos transgênicos liberados no ambiente competem com os machos normais pelas fêmeas; ao fecundá-las, geram descendentes que não chegam à fase adulta. Além da competição entre os machos, as larvas transgênicas competem com as larvas normais por recursos, e o conjunto reduz a população do mosquito ao longo das gerações. Outras frentes da biotecnologia moderna incluem a **clonagem**, produção de cópias geneticamente idênticas; as **células-tronco**, capazes de se diferenciar em vários tipos celulares; a **terapia gênica**, que introduz material genético funcional em células de um paciente; e a edição genômica com **CRISPR-Cas9**, em que um RNA guia direciona a enzima Cas9 para cortar o DNA num ponto escolhido. No Brasil, o uso de OGMs é regulado pela Lei de Biossegurança, e a CTNBio avalia a liberação comercial de cada organismo modificado.

## 4. Como o ENEM Cobra e Pegadinhas

A prova costuma trocar pares parecidos. OGM é o termo amplo e transgênico é o caso em que o gene veio de outra espécie: retirar um gene gera OGM, mas não transgênico. Enzima de restrição corta o DNA em sequências específicas; quem sela a emenda entre fragmentos é a DNA ligase; quem constrói fitas novas no PCR é a polimerase Taq. Plasmídeo é o vetor circular das bactérias; transformação é a incorporação do plasmídeo pela bactéria; e a seleção com antibiótico separa as bactérias transformadas das demais.

No PCR, as temperaturas têm funções fixas: cerca de 95 °C para abrir as fitas, cerca de 65 °C para a hibridização dos primers e cerca de 73 °C para a construção das novas fitas pela Taq, que precisa ser termoestável para sobreviver aos ciclos de aquecimento. Os primers delimitam qual trecho será copiado, de modo que o PCR não copia o genoma inteiro ao acaso. Para vírus de RNA, a etapa prévia obrigatória é a transcrição reversa, que gera DNA a partir do RNA; sem ela, não há o que amplificar. E, para expressar um gene eucariótico em bactéria, é preciso remover os íntrons antes, usando o RNA mensageiro maduro e a transcriptase reversa para obter o cDNA. Nos mosquitos transgênicos, o efeito populacional combina descendentes que não atingem a fase adulta com competição entre machos e entre larvas; alternativas que eliminam um desses componentes estão incompletas.

[[interactive:int-3]]

## 5. Exemplo Resolvido Passo a Passo

Considere o problema de produzir insulina humana em bactérias. Primeiro, identifique o obstáculo: o gene humano da insulina contém íntrons, e a bactéria não faz splicing. Logo, o gene não pode ser transferido diretamente do DNA humano. Segundo, monte a solução para o gene: a partir do RNA mensageiro maduro, já sem íntrons, a transcriptase reversa produz o cDNA correspondente. Terceiro, monte o vetor: cDNA e plasmídeo são cortados pela mesma enzima de restrição, as extremidades adesivas se encaixam e a DNA ligase sela as emendas, formando o DNA recombinante. Quarto, introduza e selecione: o plasmídeo entra nas bactérias por transformação, e o cultivo em meio com antibiótico mantém apenas as transformadas, que se multiplicam e produzem insulina, possível porque o código genético é universal. A alternativa correta combina cDNA sem íntrons, corte com enzima de restrição, ligase, transformação e seleção; as erradas transferem o gene com íntrons, atribuem o corte à polimerase Taq ou dispensam a seleção das bactérias transformadas.

## Pontos-chave

- Biotecnologia usa organismos, células ou moléculas biológicas para gerar produtos e processos; na forma moderna, manipula diretamente o DNA.
- OGM é o termo amplo para material genético alterado por engenharia genética; transgênico é o OGM que recebeu gene de outra espécie.
- Enzimas de restrição, originárias de bactérias, cortam o DNA em sequências específicas, geralmente palíndromos, gerando extremidades adesivas.
- O plasmídeo é o vetor circular bacteriano; a DNA ligase sela as emendas do DNA recombinante e a transformação introduz o plasmídeo na bactéria.
- A seleção com antibiótico mantém só as bactérias transformadas, que se multiplicam e expressam o gene, graças à universalidade do código genético.
- Bactérias não fazem splicing: genes eucarióticos são transferidos como cDNA, obtido do RNA mensageiro maduro pela transcriptase reversa.
- No PCR, cerca de 95 °C abrem as fitas, cerca de 65 °C permitem a hibridização dos primers e cerca de 73 °C a polimerase Taq constrói as novas fitas.
- No RT-PCR, a transcriptase reversa converte antes o RNA viral em DNA, que depois é amplificado pelo PCR.
- Machos transgênicos de *Aedes aegypti* geram descendentes que não chegam à fase adulta, e a competição entre machos e entre larvas reduz a população.
- Clonagem, células-tronco, terapia gênica e CRISPR-Cas9 ampliam as aplicações, sob avaliação de biossegurança e debate ético.

## Fontes

- BRASIL. Ministério da Educação. **Base Nacional Comum Curricular**. Brasília: MEC, 2018.
- BRASIL. Instituto Nacional de Estudos e Pesquisas Educacionais Anísio Teixeira. **Matriz de Referência do ENEM: Ciências da Natureza e suas Tecnologias**. Brasília: INEP.
- BRASIL. **Lei nº 11.105, de 24 de março de 2005** (Lei de Biossegurança). Brasília: Presidência da República, 2005.
- AMABIS, José Mariano; MARTHO, Gilberto Rodrigues. **Fundamentos da Biologia Moderna**. São Paulo: Moderna.
- LOPES, Sônia; ROSSO, Sergio. **Bio**. São Paulo: Saraiva.
- ALBERTS, Bruce et al. **Biologia Molecular da Célula**. Porto Alegre: Artmed.
