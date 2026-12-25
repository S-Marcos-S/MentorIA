# 07 - Metabolismo Celular: Respiração Aeróbia, Fermentação e Bioenergética

O metabolismo celular compreende a totalidade das transformações químicas, energéticas e enzimáticas no interior dos seres vivos. Sem essas reações, a homeostase, o transporte ativo e a síntese celular seriam inviáveis. No ENEM e nos vestibulares, a bioenergética celular é um dos temas mais recorrentes da Biologia, conectando mecanismos moleculares a fenômenos ecológicos, industriais e fisiológicos.

![Metabolismo Energético: Equações Globais e Balanço de ATP](images/metabolismo_equacoes_formulas.png)

---

## O que é metabolismo celular: anabolismo vs catabolismo e a molécula de ATP

O conjunto de vias metabólicas divide-se em duas vertentes complementares:

1. **Anabolismo (vias de síntese ou endergônicas):** reações que unem moléculas simples para originar macromoléculas complexas (síntese de proteínas, glicogênio ou ácidos nucleicos). Esses processos exigem consumo de energia livre ($\Delta G > 0$).
2. **Catabolismo (vias degradativas ou exergônicas):** reações que degradam nutrientes energéticos (glicose, lipídios, aminoácidos) em compostos mais simples ($CO_2$, $H_2O$, lactato), liberando energia química ($\Delta G < 0$).

Para transferir essa energia com eficiência às vias anabólicas sem dispersá-la apenas como calor, a célula emprega o **Trifosfato de Adenosina (ATP)**, a "moeda energética" celular. O ATP é composto por adenina, ribose e três grupos fosfato em série. Suas duas ligações fosfoanidrido terminais acumulam grande repulsão eletrostática. Quando a enzima ATPase hidrolisa a ligação terminal, liberando ADP e fosfato inorgânico ($P_i$), cerca de $7,3\text{ kcal/mol}$ de energia livre tornam-se imediatamente disponíveis.

Os principais substratos oxidados para refazer o ATP são a **glicose** (combustível primário preferencial), os **ácidos graxos** (reserva de altíssimo rendimento na mitocôndria) e os **aminoácidos** (utilizados após desaminação em jejum prolongado).

---

## Glicólise: a etapa anaeróbica ancestral no citoplasma (saldo líquido de 2 ATP e 2 NADH)

A **glicólise** é a via central e mais primitiva do catabolismo de carboidratos. Ocorre no **citosol** (hialoplasma) de todas as células conhecidas e independe de oxigênio molecular ($O_2$), sendo estritamente **anaeróbia**.

Uma molécula de glicose (6C) é oxidada e cindida em duas de **piruvato** (3C) através de duas fases:
- **Investimento Energético:** Consumo de **2 ATP** para fosforilar e ativar os intermediários de glicose no citoplasma.
- **Rendimento Energético:** As trioses são oxidadas pelo aceptor **$NAD^+$**, formando **2 NADH**. Enzimas transferem grupos fosfato diretamente ao ADP em **fosforilações a nível de substrato**, gerando **4 ATP**.

### Balanço Líquido da Glicólise:
$$\text{Glicose} + 2\,NAD^+ + 2\,ADP + 2\,P_i \longrightarrow 2\,\text{Piruvato} + 2\,NADH + 2\,H^+ + 2\,\text{ATP}$$

- **Saldo líquido:** **+2 ATP** e **2 NADH**.
- **Destino do piruvato:** Havendo $O_2$ e mitocôndrias funcionais, o piruvato ingressa na respiração aeróbia. Sem $O_2$, é desviado para fermentação a fim de regenerar o $NAD^+$.

![Estágios do Metabolismo Celular e Comparação com a Fermentação](images/metabolismo_estagios_respiracao.webp)

---

## Ciclo de Krebs (Ciclo do Ácido Cítrico): matriz mitocondrial, descarboxilações e poder redutor

Na presença de oxigênio, o piruvato entra na mitocôndria atingindo a **matriz mitocondrial**.

### 1. Descarboxilação Oxidativa do Piruvato (Fase Preparatória)
Antes do ciclo, a piruvato desidrogenase descarboxila e oxida o piruvato (3C), liberando $CO_2$ e gerando NADH. O grupo acetil (2C) une-se à Coenzima A, formando **Acetil-CoA**. Por molécula de glicose, essa etapa rende **2 Acetil-CoA, 2 $CO_2$ e 2 NADH**.

### 2. O Ciclo de Krebs
Na matriz mitocondrial, o Acetil-CoA (2C) condensa-se com o **oxalacetato** (4C), gerando **citrato** (6C). Em reações cíclicas consecutivas, o citrato é oxidado e descarboxilado, regenerando o oxalacetato inicial.

Por molécula de glicose oxidada (duas voltas do ciclo), são gerados:
- **4 moléculas de $CO_2$** eliminadas na respiração;
- **6 NADH + 6 $H^+$** (elétrons de alto teor energético);
- **2 $FADH_2$** (transportador reduzido adicional);
- **2 ATP** (sintetizados por fosforilação a nível de substrato).

Apesar de o $O_2$ não atuar diretamente nessas enzimas, o ciclo é estritamente **aeróbio** por depender da reoxidação do NADH e $FADH_2$ na cadeia respiratória.

---

## Cadeia Respiratória e Fosforilação Oxidativa: cristas mitocondriais, gradiente de prótons H+, ATP sintase e o papel vital do O2 como aceptor final de elétrons

A **cadeia respiratória** e a **fosforilação oxidativa** ocorrem nas **cristas mitocondriais** e produzem a maior parte do ATP celular.

### 1. Transporte de Elétrons e Gradiente de Prótons
Os carreadores NADH e $FADH_2$ doam elétrons aos complexos transmembrana (I a IV) e móveis (ubiquinona e citocromo *c*):
- O fluxo exergônico de elétrons impulsiona o **bombeamento de prótons ($H^+$)** da matriz para o espaço intermembranas.
- Esse acúmulo contínuo estabelece uma diferença de concentração e potencial elétrico: a **força próton-motriz**.

### 2. ATP Sintase e Síntese de ATP
Pela teoria quimiosmótica de Mitchell, os prótons só retornam à matriz pelo rotor da enzima **ATP Sintase**. O influxo rotacional induz a união de ADP e fosfato inorgânico, sintetizando grandes quantidades de ATP.

### 3. O Oxigênio ($O_2$) como Aceptor Final
No Complexo IV (citocromo *c* oxidase), os elétrons finais unem-se ao **oxigênio molecular ($O_2$)** e prótons, formando água:
$$\frac{1}{2}\,O_2 + 2\,H^+ + 2\,e^- \longrightarrow H_2O$$

Essa formação de água evita a estagnação da cadeia respiratória e sequestra íons $H^+$, prevenindo a **acidose celular**. O rendimento aeróbio total alcança de **30 a 32 ATP** por glicose.

---

## Fermentação lática: bactérias, iogurtes e fadiga muscular em hipóxia

Sem oxigênio molecular, a cadeia respiratória paralisa. Para evitar o esgotamento do $NAD^+$ e o colapso da glicólise, as células realizam a **fermentação**: decomposição anaeróbia incompleta no citosol que reoxida o NADH usando uma **molécula orgânica como aceptor final de elétrons**.

Na **fermentação lática**:
1. A glicólise citosólica gera 2 piruvatos, 2 ATP e 2 NADH.
2. A lactato desidrogenase transfere elétrons do NADH diretamente ao piruvato (3C).
3. O piruvato converte-se em **lactato** (3C) sem perda de $CO_2$, regenerando $NAD^+$ com saldo líquido de **2 ATP**.

### Aplicações e Fisiologia:
- **Laticínios:** Bactérias láticas (*Lactobacillus*) fermentam lactose em ácido lático, coagulando a caseína para produzir iogurtes e queijos.
- **Músculo Esquelético:** Em exercícios intensos e rápidos, a demanda de oxigênio supera o aporte vascular (hipóxia). As fibras musculares geram ATP via fermentação lática. O acúmulo de $H^+$ associado ao lactato acidifica o meio sarcoplasmático, favorecendo a **fadiga muscular**. O lactato é enviado ao fígado para ser reconvertido em glicose (Ciclo de Cori).

---

## Fermentação alcoólica: leveduras (Saccharomyces cerevisiae), produção de pães, cervejas e biocombustíveis (bioetanol)

A **fermentação alcoólica** é efetuada por fungos unicelulares (leveduras como *Saccharomyces cerevisiae*) em anaerobiose:
1. A glicólise converte a glicose em dois piruvatos, gerando 2 ATP e 2 NADH.
2. A piruvato descarboxilase remove um carbono, liberando gás carbônico (**$CO_2$**) e gerando acetaldeído (2C).
3. A enzima **álcool desidrogenase** reduz o acetaldeído com elétrons do NADH, originando **etanol** e reciclando $NAD^+$.

Equação:
$$C_6H_{12}O_6 \longrightarrow 2\,\text{Etanol} + 2\,CO_2 + 2\,\text{ATP}$$

### Aplicações Práticas:
- **Panificação:** O **$CO_2$** aprisionado no glúten faz a massa crescer e ficar esponjosa. O etanol evapora durante o forneamento.
- **Bebidas e Biocombustíveis:** O **etanol** é acumulado em vinhos e cervejas vedados, e extraído em usinas de cana-de-açúcar como bioetanol combustível automotivo renovável.

---

## Fermentação acética e outros processos oxidativos industriais

A "fermentação acética" realizada por bactérias (*Acetobacter*) é, na realidade, uma **oxidação aeróbia incompleta**. Tais bactérias utilizam $O_2$ para oxidar o etanol em **ácido acético** ($CH_3COOH$) e água, base da fabricação do vinagre e razão pela qual o vinho azeda em contato com o ar.

Processos correlatos cobrados em exames:
- **Respiração Anaeróbia:** Bactérias com cadeia respiratória de membrana utilizam **compostos inorgânicos** (nitrato, sulfato) como aceptor final de elétrons no lugar do $O_2$.
- **Quimiossíntese:** Bactérias autótrofas (*Nitrosomonas*, *Nitrobacter*) oxidam compostos **inorgânicos** (amônia, nitrito) para obter energia química e produzir matéria orgânica sem luz solar.

---

## Pegadinhas clássicas do ENEM

1. **Origem do oxigênio na respiração:** O $O_2$ inalado **NÃO** forma $CO_2$! Ele é reduzido a **$H_2O$** no final das cristas mitocondriais. O $CO_2$ liberado provém das descarboxilações do piruvato e do ciclo de Krebs.
2. **Venenos Respiratórios (Cianeto e Monóxido de Carbono):** O cianeto ($CN^-$) e o monóxido de carbono ($CO$) bloqueiam a enzima citocromo *c* oxidase (Complexo IV), parando o transporte de elétrons e a síntese de ATP, colapsando órgãos nobres rapidamente.
3. **Desacopladores e Termogênese:** A termogenina (UCP-1) dissipa o gradiente de prótons na forma exclusiva de **calor**, sem gerar ATP, aquecendo recém-nascidos e animais hibernantes. Compostos exógenos desacopladores (DNP) induzem hipertermia letal.
4. **Fermentação vs Respiração Anaeróbia:** A fermentação não usa cadeia respiratória e tem aceptor final orgânico no citosol; a respiração anaeróbia usa cadeia respiratória com aceptor final inorgânico (não $O_2$).
5. **Rendimento Relativo:** A fermentação aproveita apenas $\sim 2\%$ da energia da glicose (+2 ATP). A respiração aeróbia completa gera oxidação total a $CO_2$ e $H_2O$, rendendo cerca de 30 a 32 ATP.

---

## Pontos-chave

- **ATP:** Moeda energética que conecta vias catabólicas exergônicas a vias anabólicas endergônicas.
- **Glicólise:** Ocorre no citosol; anaeróbia; rende **2 ATP líquidos e 2 NADH**.
- **Ciclo de Krebs:** Ocorre na matriz mitocondrial; gera **4 $CO_2$, 6 NADH, 2 $FADH_2$ e 2 ATP** por glicose.
- **Cadeia Respiratória:** Ocorre nas cristas mitocondriais; cria força próton-motriz que move a ATP Sintase ($\sim 26\text{--}28$ ATP).
- **Aceptor Final $O_2$:** Reduz-se a **$H_2O$**, prevenindo acidose celular.
- **Fermentação Lática:** Reduz piruvato a **lactato** sem $CO_2$; empregada em laticínios e associada à fadiga muscular passageira.
- **Fermentação Alcoólica:** Leveduras produzem **etanol e $CO_2$**, base de pães, bebidas e bioetanol.
- **Inibidores e Desacopladores:** Cianeto inibe a citocromo oxidase; desacopladores (termogenina) dissipam prótons como calor.
