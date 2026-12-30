# Podcast da Aula — 18.2 - Sistemas Lineares: Discussão (Aprofundamento)

- Matéria: Matemática
- Tema: Sistemas Lineares: Discussão
- Formato: Podcast 2 Apresentadores (Clara & Lucas)
- Duração estimada: 6 minutos

## Roteiro / transcrição

**Clara:** Com parâmetro, o sistema muda conforme o valor da letra, e discutir é dizer, para cada valor, se ele é SPD, SPI ou SI. O roteiro é sempre o mesmo, sem adivinhação. Isso aparece muito em questão de múltipla escolha, em que as alternativas são valores do parâmetro e só um deles produz o caso pedido no enunciado, seja ele SPD, SPI ou SI.

**Lucas:** Primeiro calculamos o determinante principal em função do parâmetro. Para todo valor que não anula esse determinante, o sistema é SPD, com solução única, e isso resolve quase todos os valores de uma vez. Nesses casos, testar cada alternativa no sistema original costuma ser mais rápido que discutir em função do parâmetro, porque são apenas cinco valores concretos para verificar, um por um.

**Clara:** Os valores que anulam o determinante são os valores críticos. São os únicos candidatos a mudar a classificação, e cada um deles precisa ser estudado separadamente, com calma. Mas o teste precisa ser completo: não basta o determinante zerar para declarar SPI, é preciso confirmar a proporcionalidade inteira das equações naquele valor específico do parâmetro.

**Lucas:** Para estudar um valor crítico, substituímos esse valor no sistema original e classificamos o sistema numérico resultante, comparando as equações ou escalonando até o fim. Quem domina os dois sentidos, discutir em função do parâmetro e testar valores dados, escolhe o caminho mais curto conforme o formato da questão que apareceu na prova.

**Clara:** Nunca substituímos o valor crítico nas fórmulas de Cramer, porque elas dividem pelo determinante, que ali vale zero. A fórmula simplesmente deixa de valer exatamente nesse ponto. E o critério de escolha é simples: alternativas numéricas pedem teste direto; pergunta aberta sobre todos os valores pede o roteiro completo da discussão com parâmetro.

**Lucas:** Cada valor crítico dá ou SPI ou SI, nunca os dois. E se o determinante for quadrático, com duas raízes, uma raiz pode gerar SPI e a outra pode gerar SI. Com essa flexibilidade, a discussão deixa de ser um ritual fixo e vira uma ferramenta que se adapta ao enunciado, que é exatamente o que a prova quer medir.

**Clara:** No escalonamento, o desfecho aparece escrito: uma equação do tipo zero igual a zero indica equação redundante, incógnita livre e sistema SPI, com infinitas soluções.

**Lucas:** Já uma equação do tipo zero igual a um número diferente de zero é contradição pura: nenhum valor das incógnitas satisfaz aquilo, e o sistema é impossível, o SI.

**Clara:** O teorema de Rouché-Capelli resume tudo com postos: posto dos coeficientes diferente do posto da ampliada é SI; postos iguais ao número de incógnitas é SPD.

**Lucas:** Se os postos são iguais, mas menores que o número de incógnitas, o sistema é SPI, e a diferença é o grau de liberdade, o número de parâmetros livres da solução geral.

**Clara:** No exemplo da aula, x mais y igual a três e dois x mais k y igual a seis, o determinante é k menos dois. Logo, para k diferente de dois, o sistema é SPD.

**Lucas:** Por Cramer, a solução sai x igual a três e y igual a zero, mas repare: a simplificação só vale sob a hipótese de k diferente de dois, que é o caso SPD.

**Clara:** O valor crítico é k igual a dois. Substituindo no sistema original, a segunda equação vira o dobro da primeira, inclusive no termo independente, e o sistema é SPI.

**Lucas:** Conclusão do exemplo: k diferente de dois dá SPD, k igual a dois dá SPI, e SI nunca acontece, porque o único valor crítico gerou equações proporcionais por inteiro.

**Clara:** Uma pegadinha comum é o parâmetro estar só no termo independente. Aí o determinante pode nem depender dele, e se for sempre diferente de zero, é SPD para todo valor.

**Lucas:** Outra pegadinha é dividir por uma expressão com parâmetro durante o escalonamento sem registrar que ela é diferente de zero. Isso apaga justamente o caso crítico da análise.

**Clara:** E leia o enunciado: às vezes ele pede só o valor para o sistema ser impossível, e a resposta é um número só, não a discussão completa com todos os casos.

**Lucas:** E um cuidado de linguagem: dizer que o sistema admite solução é dizer que ele é possível, ou seja, SPD ou SPI. Quando o enunciado pergunta para quais valores o sistema admite solução, a resposta exclui apenas o caso SI, e não apenas o SPI, como muita gente responde por descuido.

**Clara:** Da mesma forma, admitir solução única é exatamente o caso SPD, e admitir infinitas soluções é exatamente o SPI. Traduzir o enunciado para as siglas antes de calcular evita responder a pergunta errada com a conta certa, um clássico das provas de vestibular.

**Lucas:** Se o parâmetro estiver no termo independente e o determinante for sempre diferente de zero, a discussão inteira se resume a uma frase: SPD para todo valor. Reconhecer esse atalho economiza o tempo que as outras questões vão pedir.

**Clara:** Com o roteiro dominado, o passo seguinte é enfrentar parâmetro em vários lugares e sistemas que nem quadrados são, tema da parte avançada desta aula.

**Lucas:** Com o roteiro de três movimentos, determinante, valores críticos e substituição, a discussão com parâmetro vira procedimento mecânico, seguro e rápido de executar na prova.
