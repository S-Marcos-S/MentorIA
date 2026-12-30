# Podcast da Aula — 28.3 - Binômio de Newton (Avançado)

- Matéria: Matemática
- Tema: Binômio de Newton
- Formato: Podcast 2 Apresentadores (Clara & Lucas)
- Duração estimada: 6 minutos

## Roteiro / transcrição

**Clara:** Uma moeda honesta lançada dez vezes: qual é a probabilidade de exatamente três caras? Cada sequência tem probabilidade um sobre dois à décima, e há cento e vinte sequências com três caras. Resultado: cento e vinte sobre mil e vinte e quatro.

**Lucas:** Esse cálculo é o binômio de Newton em ação. Expandindo um meio mais um meio à décima, cada termo conta as sequências com certo número de caras. Neste nível, o binômio vira uma máquina de identidades.

**Clara:** A demonstração combinatória é curta e bonita: no produto de n fatores, o termo com b elevado a p surge quando escolhemos o b em p fatores, o que pode ser feito de n sobre p maneiras.

**Lucas:** Também há demonstração por indução. Supondo a fórmula para n e multiplicando por a mais b, o coeficiente de cada termo vira a soma de dois binomiais vizinhos, que pela relação de Stifel é o binomial da linha seguinte.

**Clara:** Repare: Stifel, que constrói o triângulo de Pascal, é exatamente o passo da indução. E um aviso de fronteira: a fórmula finita vale para expoente natural.

**Lucas:** Newton generalizou o binômio para expoentes fracionários e negativos, obtendo séries infinitas, válidas para x pequeno em módulo. É por isso que o nome dele está ligado ao assunto, embora o caso finito já fosse conhecido.

**Clara:** Derivando a identidade um mais x elevado a n e fazendo x igual a um, obtemos a soma de p vezes n sobre p igual a n vezes dois elevado a n menos um. É a soma ponderada dos binomiais.

**Lucas:** Há leitura combinatória: escolher um comitê qualquer e um presidente dentro dele pode ser feito escolhendo primeiro o presidente, n maneiras, e depois qualquer subconjunto das outras pessoas. As duas contagens coincidem.

**Clara:** A soma dos quadrados dos binomiais de uma linha é dois n sobre n. Para n igual a quatro: um mais dezesseis mais trinta e seis mais dezesseis mais um, setenta, que é oito sobre quatro.

**Lucas:** A prova conta escolher n pessoas entre dois n, divididas em dois grupos de n: tomamos p de um grupo e n menos p do outro, para algum p, e somamos sobre todos os valores de p.

**Clara:** Na probabilidade, repetir um experimento n vezes, com sucesso de probabilidade q, dá probabilidade de exatamente k sucessos igual a n sobre k, vezes q elevado a k, vezes um menos q elevado a n menos k. É a distribuição binomial.

**Lucas:** Para aproximações, com x pequeno, um mais x elevado a n é aproximadamente um mais n x. Um vírgula zero um à décima fica perto de um vírgula dez; o valor exato é um vírgula dez quarenta e seis, aproximadamente.

**Clara:** Mas cuidado: a aproximação piora quando n x cresce. Um vírgula zero dois à quinquagésima não é dois, embora a conta linear sugira isso; o valor exato é cerca de dois vírgula sessenta e nove.

**Lucas:** Questões avançadas escondem o binômio em probabilidade de exatamente k acertos, em divisibilidade ou em somas ponderadas. Reconhecer o padrão é a etapa decisiva da resolução.

**Clara:** Em divisibilidade, expandir um mais nove à décima mostra que dez à décima deixa resto um na divisão por nove, pois todos os outros termos têm fator nove. Em geral, só os primeiros termos importam para o resto.

**Lucas:** Outra armadilha é aplicar a fórmula finita a expoente fracionário ou negativo como se o desenvolvimento terminasse. Nesses casos é série infinita, e truncar sem critério gera erro.

**Clara:** E não confunda exatamente k sucessos com pelo menos k sucessos: o segundo caso exige somar vários termos, ou usar o complementar, que costuma ser bem mais curto.

**Lucas:** No exemplo final, prova de cinco questões com quatro alternativas, respondida ao acaso: exatamente dois acertos tem probabilidade dez vezes um quarto ao quadrado vezes três quartos ao cubo, cento e trinta e cinco sobre quinhentos e doze.

**Clara:** Já pelo menos um acerto é o complementar de errar todas: um menos três quartos à quinta, setecentos e oitenta e um sobre mil e vinte e quatro. O complementar evita somar cinco termos binomiais.

**Lucas:** Escolher a leitura certa do problema é tão importante quanto a fórmula. Com demonstração, identidades, probabilidade e aproximação, o binômio de Newton fecha como ferramenta completa, e não só como desenvolvimento.

**Clara:** A moral das identidades é que somar com pesos diferentes extrai informações diferentes da mesma expansão: sem peso, dois elevado a n; com sinal alternado, zero; com peso p, n vezes dois elevado a n menos um. Cada peso é uma pergunta combinatória distinta.

**Lucas:** Diante de uma soma com binomiais, pergunte o que cada termo conta. Se a pergunta combinatória ficar clara, a identidade praticamente se escreve sozinha, e conferir com um caso pequeno, como n igual a quatro, confirma antes de generalizar.

