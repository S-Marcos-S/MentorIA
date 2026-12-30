# Podcast da Aula — 16.2 - Regra de Cramer (Aprofundamento)

- Matéria: Matemática
- Tema: Regra de Cramer
- Formato: Podcast 2 Apresentadores (Clara & Lucas)
- Duração estimada: 6 minutos

## Roteiro / transcrição

**Clara:** Em sistemas três por três, a Regra de Cramer pede quatro determinantes: o principal e um auxiliar para cada incógnita. É uma conta organizada e previsível, muito usada quando os coeficientes são simples.

**Lucas:** Cada determinante de ordem três pode sair por Sarrus ou por Laplace, escolhendo a fila com mais zeros quando houver. O trabalho se organiza calculando D primeiro e confirmando que é diferente de zero.

**Clara:** Se D é igual a zero, nenhum auxiliar precisa ser calculado para concluir que não há solução única. Essa ordem de trabalho evita conta desnecessária justamente nos casos de discussão de sistemas.

**Lucas:** No exemplo da aula, o determinante principal vale sete e os auxiliares valem sete, quatorze e vinte e um. As razões entregam xis igual a um, ípsilon igual a dois e zê igual a três.

**Clara:** Os auxiliares saíram múltiplos do determinante principal porque a solução é inteira. Em geral, cada auxiliar carrega a incógnita correspondente multiplicada por D, que é exatamente o conteúdo da regra.

**Lucas:** Quando D é igual a zero, há duas possibilidades: sistema impossível, sem solução, ou possível e indeterminado, com infinitas soluções. A regra oferece um critério parcial para separar esses casos.

**Clara:** Se D é zero e algum auxiliar é diferente de zero, o sistema é impossível, pois a razão exigiria dividir um número não nulo por zero. Esse é o critério que Cramer consegue decidir sozinho.

**Lucas:** Se D é zero e todos os auxiliares também são zero, a regra não decide: pode ser indeterminado ou impossível, e é preciso analisar por escalonamento para separar os dois casos.

**Clara:** Um exemplo indeterminado é a segunda equação sendo o dobro da primeira: as retas coincidem e há infinitas soluções. Já equações contraditórias com auxiliares nulos mostram o caso impossível escondido.

**Lucas:** Geometricamente, em duas incógnitas, D diferente de zero significa retas concorrentes, um único ponto de encontro. D igual a zero significa retas paralelas, distintas ou coincidentes conforme o caso.

**Clara:** Em três incógnitas, cada equação é um plano, e a solução única é o ponto comum aos três planos. Determinante zero indica alguma forma de paralelismo entre esses planos.

**Lucas:** A ligação com a matriz inversa explica a fórmula: a solução escrita com a adjunta dividida pelo determinante produz, em cada coordenada, exatamente a razão de Cramer correspondente.

**Clara:** A pegadinha clássica é concluir que D igual a zero implica sistema impossível. Não implica: pode ser indeterminado, com infinitas soluções, e a distinção exige auxiliares ou escalonamento.

**Lucas:** A pegadinha simétrica é achar que auxiliares nulos garantem infinitas soluções. O exemplo dos planos contraditórios mostra que isso é falso e que a análise precisa continuar.

**Clara:** Outra armadilha é calcular os quatro determinantes antes de olhar D. Se D é zero e a questão só pede a classificação, boa parte desse trabalho era completamente desnecessária.

**Lucas:** Com parâmetro, o determinante principal vira uma expressão no parâmetro, e os valores que o anulam são os casos especiais a discutir separadamente, um a um.

**Clara:** No exemplo discutido, o determinante principal era zero para qualquer valor do parâmetro. Com parâmetro diferente de seis, auxiliares não nulos indicaram sistema impossível, de retas paralelas distintas.

**Lucas:** Com parâmetro igual a seis, a segunda equação virou o dobro da primeira, as retas coincidiram e o sistema ficou indeterminado, com infinitas soluções descritas por um parâmetro livre.

**Clara:** O mapa de casos fica assim: D diferente de zero decide pela solução única; D zero com auxiliar não nulo decide pela impossibilidade; D zero com tudo nulo pede escalonamento.

**Lucas:** Guardar esse mapa evita as duas conclusões precipitadas mais comuns do tema e organiza qualquer questão de discussão de sistemas, com ou sem parâmetro envolvido.

**Clara:** Um atalho de conferência em ordem três é substituir a solução em uma equação e verificar a igualdade. Qualquer erro de sinal em Sarrus aparece nessa conta curta, antes da entrega da resposta final.

**Lucas:** E uma economia importante: colunas proporcionais na matriz dos coeficientes anulam o determinante principal de imediato, sem cálculo. Essa varredura estrutural decide muitos casos de discussão em poucos segundos E lembre que a classificação completa sempre pode ser conferida pelo escalonamento, que é o método geral por trás de toda essa discussão de casos Quem domina esse mapa resolve a discussão sem decorar casos isolados, apenas seguindo a ordem das perguntas certas.
