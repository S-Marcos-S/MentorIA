# 07 - Endereço no padrão CNEFE e coordenadas geográficas

## 1. Intuição e Cenário Real

Numa cidade, encontrar uma casa é fácil: rua, número, bairro e CEP resolvem. No meio rural, a realidade é outra: estradas de terra sem nome oficial, sítios sem número, comunidades conhecidas apenas pelo nome local e distâncias medidas em porteiras e córregos. Ainda assim, cada estabelecimento recenseado precisa ter um endereço registrado de forma padronizada, para que possa ser localizado, conferido e comparado com levantamentos futuros.

É para isso que existe o **Cadastro Nacional de Endereços para Fins Estatísticos (CNEFE)**, a base de endereços georreferenciados do IBGE, criada em 2005 e atualizada continuamente a cada operação de coleta. O padrão CNEFE define como registrar o endereço de cada unidade visitada, inclusive quando não há endereço formal. Junto com ele, as **coordenadas geográficas** — latitude e longitude captadas pelo dispositivo de coleta — amarram cada endereço a um ponto exato do território.

![Diagrama dos componentes do endereço no padrão CNEFE](images/cnefe-coordenadas.svg)

## 2. Fundamentos Básicos

**Endereço** é a identificação de uma unidade construída dentro do município. A regra geral do padrão CNEFE é: **prefira o endereço formal**; na falta dele, use **referências localmente reconhecidas** que permitam individualizar a unidade. Nunca invente um endereço e nunca deixe a unidade sem identificação por falta de formalidade: no rural, a referência local bem registrada vale tanto quanto a rua numerada da cidade.

Os componentes do endereço são: **logradouro, localidade, CEP, número e modificador, complemento e ponto de referência**. O **logradouro** é a via pública reconhecida de acesso à unidade — pode ser estrada, rodovia, travessa, acesso e até um rio, no caso de comunidades ribeirinhas. Ele é registrado pelo **nome oficial, sem abreviações**; quando não há nome oficial, usa-se o **nome local**, aquele pelo qual a população conhece a via.

A **localidade** é o nome do lugar onde a unidade está: povoado, assentamento, comunidade quilombola, distrito ou bairro. Para registrá-la, **pergunte à população local** como o lugar é chamado e **evite termos genéricos**, que não individualizam nada. O **CEP**, Código de Endereçamento Postal dos Correios, tem **oito dígitos** e deve ser registrado quando existir. O **número e o modificador** individualizam a edificação dentro do logradouro; o **complemento** diferencia unidades situadas no mesmo número, como lote, casa, fundos ou sala.

O **ponto de referência** é o componente decisivo no meio rural: ele é **obrigatório quando o endereço não possui número ou complemento que permita sua localização**. É a descrição que permite a outra pessoa encontrar a unidade: a proximidade de uma escola, de uma igreja, de uma ponte, de um cruzamento conhecido. Sem número e sem referência, o endereço simplesmente não localiza — e um endereço que não localiza não cumpre sua função estatística.

## 3. Aprofundamento Técnico e Mecanismos

Há uma proibição absoluta no registro de endereços: **jamais identifique pessoas nos componentes do endereço**. Registrar o nome do morador ou do produtor como parte do logradouro, da localidade ou do ponto de referência **fere o sigilo estatístico**, pois transforma um cadastro de endereços em cadastro de pessoas. O CNEFE contém endereços, não informantes: a ligação entre endereço e respostas do questionário é protegida e não pode vazar pelo campo de endereço. Mesmo que na comunidade todos conheçam a casa pelo nome do dono, o registro deve usar referências do lugar, nunca da pessoa.

As **coordenadas geográficas** complementam o endereço textual com a posição exata da unidade. A **latitude** mede a posição norte-sul em relação à **linha do Equador**, variando de 0 a 90 graus para norte ou para sul. A **longitude** mede a posição leste-oeste em relação ao **meridiano de Greenwich**, variando de 0 a 180 graus para leste ou para oeste. Juntas, latitude e longitude identificam um único ponto na superfície da Terra, sem ambiguidade.

Na coleta, o **Dispositivo Móvel de Coleta (DMC)** capta as coordenadas do endereço visitado por meio do sistema de posicionamento por satélite. Esse **georreferenciamento** permite conferir se a entrevista foi feita no lugar certo, dentro do setor correto, e cruzar os dados coletados com mapas, imagens de satélite e outras bases territoriais. Desde o Censo Agropecuário de 2017, o uso de coordenadas do endereço e do local de abertura do questionário faz parte dos mecanismos de controle de cobertura e de qualidade da coleta.

Endereço bem registrado e coordenada bem captada trabalham juntos: o endereço textual permite ao ser humano encontrar a unidade; a coordenada permite ao sistema verificar, mapear e analisar. Um erro em qualquer um dos dois compromete a conferência posterior e pode gerar retrabalho, revisita ou, no limite, a perda da informação coletada. Por isso, ao registrar cada endereço, o recenseador confere os componentes um a um: logradouro sem abreviação, localidade pelo nome local, CEP com oito dígitos, número e complemento quando existirem, ponto de referência quando não houver número — e nenhum nome de pessoa em lugar nenhum.

Vale lembrar, ainda, que o endereço é atualizado em campo junto com a lista prévia: endereços confirmados são mantidos, novos estabelecimentos encontrados são incluídos com seu endereço no padrão CNEFE e endereços não encontrados são excluídos conforme o procedimento. Assim, o CNEFE sai de cada operação de coleta mais completo e mais fiel ao território real, servindo de base para as pesquisas seguintes do IBGE, como as pesquisas domiciliares por amostragem que dependem de uma lista confiável de endereços para sortear seus domicílios.

## 4. Como a Prova Cobra e Pegadinhas

A prova cobra os componentes do endereço e as regras de preenchimento. Memorize a lista: **logradouro, localidade, CEP, número e modificador, complemento e ponto de referência**. Guarde as regras: endereço formal primeiro, referência local na falta dele; logradouro pelo nome oficial sem abreviações, ou pelo nome local; localidade perguntando à população e evitando termos genéricos; CEP com oito dígitos; ponto de referência **obrigatório** sem número ou complemento localizador; e a proibição de identificar pessoas no endereço, por sigilo estatístico.

Nas coordenadas, a pegadinha clássica troca latitude e longitude: latitude é norte-sul a partir do Equador, de 0 a 90 graus; longitude é leste-oeste a partir de Greenwich, de 0 a 180 graus. Outra inversão comum afirma que o ponto de referência é sempre obrigatório ou sempre opcional: ele é obrigatório **quando falta número ou complemento que localize** a unidade. E desconfie de alternativas que recomendem registrar o nome do morador no rural por ser mais fácil de encontrar: é proibido, sempre.

## 5. Exemplo Resolvido Passo a Passo

Situação: numa estrada de terra sem nome oficial, conhecida localmente como Estrada do Córrego Fundo, você encontra um sítio sem número, na localidade chamada pelos moradores de Comunidade Boa Esperança. A casa fica a cerca de 300 metros depois da ponte de madeira, do lado esquerdo de quem segue sentido ao povoado.

Passo 1: registre o **logradouro** pelo nome local, Estrada do Córrego Fundo, sem abreviações, já que não há nome oficial. Passo 2: registre a **localidade** como Comunidade Boa Esperança, nome obtido com a população local, sem termo genérico. Passo 3: como não há número nem complemento que localize a unidade, o **ponto de referência é obrigatório**: registre a proximidade da ponte de madeira, a distância aproximada e o lado da estrada. Passo 4: **não** registre o nome do produtor em nenhum componente, mesmo que todos conheçam o sítio pelo nome dele, pois isso fere o sigilo estatístico. Passo 5: confira no DMC a captação das **coordenadas** do endereço, latitude e longitude, que amarram o registro ao ponto exato do território e permitem a conferência de cobertura do setor.

Em resumo, endereço e coordenada são as duas metades da localização estatística: um fala a língua das pessoas, com nomes de vias, lugares e referências conhecidas; a outra fala a língua dos sistemas, com números precisos de latitude e longitude. O recenseador cuidadoso entrega as duas metades completas e consistentes entre si, sem abreviações indevidas, sem termos genéricos e sem qualquer identificação de pessoas.

## Pontos-chave

- CNEFE é o cadastro nacional de endereços georreferenciados do IBGE; endereço formal primeiro, referência local reconhecida na falta dele.
- Componentes: logradouro, localidade, CEP de oito dígitos, número e modificador, complemento e ponto de referência.
- Logradouro pelo nome oficial sem abreviações, ou pelo nome local; localidade pelo nome que a população usa, sem termos genéricos.
- Ponto de referência é obrigatório quando não há número ou complemento que localize a unidade.
- Nunca identifique pessoas no endereço: isso fere o sigilo estatístico. Latitude é norte-sul do Equador; longitude, leste-oeste de Greenwich.

## Fontes

- IBGE/ENCE. Apostila oficial: Conhecimentos básicos para o Censo Agropecuário, Florestal e Aquícola (material de estudo do 12º Censo).
- IBGE. Cadastro Nacional de Endereços para Fins Estatísticos (CNEFE): o que é, metodologia e metadados.
- Fundação Cesgranrio. Edital nº 03/2026, Processo Seletivo Simplificado para Recenseador do 12º Censo Agropecuário, Florestal e Aquícola, Anexo III — conteúdo programático.
