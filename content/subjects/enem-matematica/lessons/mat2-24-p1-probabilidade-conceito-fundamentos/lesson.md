# 24.1 - Probabilidade: Conceito (Fundamentos)

## 1. Intuição e Cenário Real

Antes de sair de casa, você consulta a previsão do tempo e lê: setenta por cento de chance de chuva. Ao comprar um bilhete de rifa com cem números, você sabe, sem fazer conta, que a chance de ganhar é pequena. Ao lançar um dado, ninguém aposta com confiança num número específico. A **probabilidade** é a linguagem matemática criada para medir esse tipo de incerteza: ela atribui a cada acontecimento possível um número entre zero e um, que expressa o quanto ele é provável.

A ideia central é simples e poderosa. Quando todos os resultados possíveis têm a mesma chance de ocorrer, a probabilidade de um acontecimento é a razão entre os resultados que nos interessam e o total de resultados possíveis. É a definição clássica associada a Laplace: casos favoráveis divididos pelos casos possíveis. Com ela, "chance" deixa de ser palpite e vira número comparável, somável e utilizável em decisões, de seguros a previsões do tempo, de exames médicos a jogos.

Nesta primeira parte, construímos o vocabulário da área: **experimento aleatório**, **espaço amostral**, **evento** e a definição de probabilidade para espaços **equiprováveis**, com os cuidados que o ENEM exige.

![Dado com seis faces, evento número par destacado com três resultados favoráveis entre seis possíveis, probabilidade de um meio](images/probabilidade-conceito-fundamentos.svg)

## 2. Fundamentos Básicos

Um **experimento aleatório** é um processo cujo resultado não pode ser previsto com certeza antes de realizado, embora os resultados possíveis sejam conhecidos. Lançar um dado, sortear uma carta, retirar uma bola de uma urna e medir o tempo de espera num semáforo são experimentos aleatórios. Já medir a área de um quadrado de lado conhecido não é: o resultado está determinado.

O **espaço amostral**, denotado por $\Omega$ ou por $S$, é o conjunto de todos os resultados possíveis do experimento. No lançamento de um dado, $\Omega = \{1, 2, 3, 4, 5, 6\}$. No lançamento de uma moeda, $\Omega = \{\text{cara}, \text{coroa}\}$. No sorteio de uma carta de um baralho comum, o espaço amostral tem cinquenta e dois elementos. Descrever corretamente o espaço amostral é o primeiro passo de qualquer problema de probabilidade, porque é ele que define o denominador da conta.

Um **evento** é qualquer subconjunto do espaço amostral, isto é, um conjunto de resultados que nos interessam. No dado, "sair número par" é o evento $\{2, 4, 6\}$; "sair número maior que quatro" é $\{5, 6\}$; "sair o número três" é o evento elementar $\{3\}$. O evento igual ao espaço amostral inteiro é o **evento certo**, que sempre ocorre; o conjunto vazio é o **evento impossível**, que nunca ocorre.

Um espaço amostral é **equiprovável** quando todos os seus resultados elementares têm a mesma probabilidade: dado honesto, moeda equilibrada, sorteio justo. Nesse caso, vale a definição clássica de Laplace:

$$P(A) = \frac{n(A)}{n(\Omega)} = \frac{\text{casos favoráveis}}{\text{casos possíveis}}.$$

A probabilidade de sair número par num dado honesto é $\dfrac{3}{6} = \dfrac{1}{2}$, ou cinquenta por cento. A de sair um número maior que quatro é $\dfrac{2}{6} = \dfrac{1}{3}$. A de sair cara numa moeda equilibrada é $\dfrac{1}{2}$.

## 3. Aprofundamento Técnico e Mecanismos

Toda probabilidade é um número entre zero e um: $0 \le P(A) \le 1$. O evento impossível tem probabilidade zero e o evento certo tem probabilidade um. Qualquer resposta fora desse intervalo, ou acima de cem por cento, está necessariamente errada, e essa é uma conferência gratuita em prova. A probabilidade pode ser expressa como fração, decimal ou porcentagem, e o ENEM alterna entre as três formas; saber converter sem erro é parte do conteúdo.

O **evento complementar** de $A$, denotado por $\bar{A}$ ou $A^c$, reúne os resultados que não estão em $A$. Como $A$ e seu complementar esgotam o espaço amostral sem se sobrepor, vale $P(\bar{A}) = 1 - P(A)$. Se a probabilidade de chover amanhã é de setenta por cento, a de não chover é de trinta por cento. Essa relação, aparentemente trivial, é a base da contagem complementar em probabilidade e será muito usada nas próximas partes.

Exemplos com urnas mostram o papel da composição do espaço amostral. Numa urna com quatro bolas vermelhas e seis azuis, todas iguais exceto pela cor, a probabilidade de retirar uma bola vermelha é $\dfrac{4}{10} = \dfrac{2}{5}$, quarenta por cento. Repare que aqui os resultados elementares equiprováveis são as dez bolas individuais, e não as duas cores: tratar "vermelha" e "azul" como igualmente prováveis daria um meio, resposta errada. A equiprobabilidade vale para os elementos do espaço amostral bem construído, e construir esse espaço com elementos simétricos é o cuidado central do método.

O mesmo cuidado aparece nas cartas e nos sorteios de pessoas. Num baralho de cinquenta e duas cartas, a probabilidade de sortear um ás é $\dfrac{4}{52} = \dfrac{1}{13}$, pois há quatro ases. A de sortear uma carta de copas é $\dfrac{13}{52} = \dfrac{1}{4}$. Num sorteio entre trinta alunos, dos quais doze são meninas, a probabilidade de sortear uma menina é $\dfrac{12}{30} = \dfrac{2}{5}$. Em todos os casos, o denominador é o total de elementos igualmente prováveis, e o numerador conta quantos deles satisfazem a condição.

Também é importante distinguir probabilidade de garantia. Dizer que a probabilidade de sair cara é um meio não garante que, em dez lançamentos, saiam exatamente cinco caras; garante apenas que, em muitos lançamentos, a proporção de caras tende a ficar perto de um meio. Essa leitura frequentista, aprofundada na parte avançada, evita a ilusão de que o acaso "compensa" resultados passados.

## 4. Como o ENEM Cobra e Pegadinhas

A probabilidade é um dos temas mais cobrados do ENEM, quase sempre em contextos de sorteio, rifa, urna, dado, carta, previsão do tempo e leitura de tabelas. Nesta parte conceitual, as questões pedem montar o espaço amostral correto e aplicar a razão entre favoráveis e possíveis, muitas vezes com o denominador escondido numa tabela ou num texto.

A pegadinha número um é o denominador errado: contar como possíveis apenas os elementos de um subgrupo, ou incluir no total elementos que não participam do sorteio. Leia o enunciado perguntando: quem está realmente no sorteio? A segunda pegadinha é tratar resultados não equiprováveis como se fossem: as somas de dois dados, por exemplo, não são igualmente prováveis, pois a soma sete tem muito mais maneiras de ocorrer que a soma dois. A terceira é confundir probabilidade com porcentagem de outra grandeza, como a fração de uma população que tem certa característica quando o sorteio é feito apenas dentro de um subgrupo.

Também aparecem respostas em formatos diferentes nas alternativas: fração simplificada, decimal e porcentagem do mesmo valor, além dos distratores clássicos, que são a razão invertida, possíveis sobre favoráveis, e o complementar, um menos a probabilidade pedida. Se a sua conta produzir um número maior que um, você certamente inverteu a fração. Simplifique a fração final e confira se ela está entre zero e um antes de procurar a alternativa.

Por fim, atenção à linguagem: "ao acaso", "aleatoriamente" e "sorteado" indicam equiprobabilidade entre os elementos do sorteio. Já expressões como "pelo menos um" e "no máximo" sinalizam eventos compostos, que trataremos com o complementar e com a união de eventos na próxima parte.

## 5. Exemplo Resolvido Passo a Passo

Numa caixa há vinte fichas numeradas de um a vinte. Uma ficha é sorteada ao acaso. Qual é a probabilidade de o número sorteado ser múltiplo de três ou maior que dezoito?

Passo um: descrever o espaço amostral. São vinte fichas igualmente prováveis, logo $n(\Omega) = 20$.

Passo dois: listar os resultados favoráveis. Os múltiplos de três entre um e vinte são $3, 6, 9, 12, 15, 18$, seis números. Os maiores que dezoito são $19$ e $20$, dois números. Como nenhum número aparece nas duas listas, o evento tem $6 + 2 = 8$ resultados favoráveis.

Passo três: aplicar a definição de Laplace: $P = \dfrac{8}{20} = \dfrac{2}{5}$, ou quarenta por cento.

Portanto, a probabilidade pedida é de dois quintos. Repare no cuidado do passo dois: antes de somar as listas, verificamos se havia elemento comum, pois um número contado duas vezes inflaria o numerador. Quando há interseção entre as condições, a soma direta precisa de correção, tema da próxima parte.

## Pontos-chave

- Experimento aleatório: resultado imprevisível, mas com resultados possíveis conhecidos.
- Espaço amostral $\Omega$: conjunto de todos os resultados possíveis; evento é qualquer subconjunto dele.
- Em espaço equiprovável, $P(A) = \dfrac{n(A)}{n(\Omega)}$, casos favoráveis sobre casos possíveis.
- Toda probabilidade satisfaz $0 \le P(A) \le 1$; evento certo tem probabilidade um e o impossível, zero.
- Complementar: $P(\bar{A}) = 1 - P(A)$.
- A equiprobabilidade vale para os elementos simétricos do espaço amostral, como bolas individuais, e não para grupos de tamanhos diferentes.

## Fontes

- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson; HAZZAN, Samuel. Fundamentos de Matemática Elementar: Combinatória e Probabilidade. São Paulo: Atual.
- MORGADO, Augusto César de Oliveira; CARVALHO, João Bosco Pitombeira de; CARVALHO, Paulo Cezar Pinto; FERNANDEZ, Pedro. Análise Combinatória e Probabilidade. Rio de Janeiro: SBM.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
