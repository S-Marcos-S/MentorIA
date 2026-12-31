# Aula em Voz — 18.3 - Sistemas Lineares: Discussão (Avançado)

- Matéria: Matemática
- Tema: Sistemas Lineares: Discussão
- Formato: Aula em voz narrada (voz única)
- Duração estimada: 6 minutos

## Roteiro / transcrição

Nos problemas avançados, o parâmetro aparece em vários coeficientes ao mesmo tempo, e o determinante principal vira uma expressão quadrática ou até cúbica, com mais de um valor crítico. Essa leitura geométrica também ajuda a não estranhar soluções com coordenadas enormes quando o parâmetro está perto do valor crítico, mas ainda não é igual a ele.

O roteiro não muda: todo valor que não anula o determinante dá SPD, e cada raiz do determinante é um valor crítico que precisa ser substituído no sistema original. Perto do crítico, as retas estão quase paralelas, e o ponto de cruzamento fica muito longe da origem, o que a fração de Cramer mostra com o denominador pequeno.

O exemplo clássico tem k na diagonal: k x mais y igual a um, e x mais k y igual a um. O determinante é k ao quadrado menos um, com raízes um e menos um. No valor crítico exato, esse ponto ou desaparece, no caso impossível, ou se espalha pela reta inteira, no caso indeterminado, fechando a história geométrica da discussão.

Para k igual a um, as equações coincidem e o sistema é SPI. Para k igual a menos um, as equações se contradizem e o sistema é SI. Mesmo polinômio, casos opostos. É um bom exemplo de como determinante, escalonamento e geometria são três linguagens para o mesmo fato, e dominar as três dá segurança para conferir qualquer resultado.

É por isso que ninguém pode supor que raízes diferentes dão o mesmo caso. A substituição caso a caso é insubstituível, e é exatamente o que a banca quer verificar. Na prova, basta uma das linguagens, a mais rápida para o enunciado dado, mas saber traduzir entre elas é o que permite perceber quando um resultado está errado.

Quando a raiz é repetida, ela conta como um único valor crítico, mas costuma gerar um sistema bem degenerado, com mais de uma incógnita livre na solução geral. Com isso, encerramos a discussão de sistemas lineares e abrimos caminho para o caso especial em que todos os termos independentes são nulos: o sistema homogêneo.

Também existem sistemas não quadrados, com mais equações que incógnitas ou o contrário. Neles não há determinante principal, e quem discute é o escalonamento com os postos.

Se há mais incógnitas que equações e o sistema é compatível, ele é necessariamente SPI, com grau de liberdade pelo menos igual à diferença entre incógnitas e equações.

Mas cuidado: mais incógnitas não garante solução. Se as equações se contradizem, o sistema continua sendo SI, mesmo sobrando incógnita para todo lado.

Se há mais equações que incógnitas, o sistema tende a ser impossível, e só escapa quando as equações extras são combinações das demais, sem aumentar o posto da ampliada.

A comparação de postos decide tudo: postos diferentes é SI, postos iguais ao número de incógnitas é SPD, e postos iguais menores que isso é SPI.

Condições simultâneas pedem interseção de conjuntos: resolve cada condição separadamente e cruza os resultados, conferindo se o valor pertence mesmo ao caso suposto.

No exemplo da aula, com k em dois lugares de um sistema três por três, o determinante saiu k menos um ao quadrado, usando Jacobi para simplificar antes de calcular.

Para k diferente de um, sistema SPD com solução um, zero, zero. Para k igual a um, as três equações viram a mesma, e o sistema é SPI com dois graus de liberdade.

Repare que usar propriedades de determinantes para fatorar é muito mais rápido que expandir tudo por Sarrus, principalmente quando o parâmetro está na diagonal da matriz.

Outra pegadinha: às vezes o parâmetro se cancela e o determinante é constante. Aí a discussão termina em SPD para todo valor, sem nenhum caso crítico para estudar.

E simplificar frações com o parâmetro sem registrar hipóteses pode criar soluções falsas exatamente nos valores críticos, que são os valores que a questão está testando.

E atenção a um caso-limite: se $D(k)$ for identicamente nulo, o sistema nunca é SPD, e a discussão inteira se resume a separar, para cada $k$, entre SPI e SI, comparando postos ou escalonando com o parâmetro presente.

Nesse cenário, o escalonamento precisa ser feito com cuidado redobrado, porque dividir por expressões com $k$ pode apagar justamente os valores que mudam o caso, como já vimos nas pegadinhas.

Também vale registrar as hipóteses ao lado de cada passo da conta. Numa discussão longa, saber sob qual hipótese cada igualdade foi obtida é o que permite montar a tabela final de casos sem contradição.

Fechando o tópico: determinante fatorado, raízes estudadas uma a uma e postos comparados quando não há determinante. Com isso, a discussão de sistemas está completa e pronta para o sistema homogêneo.

Com fatoração cuidadosa, substituição caso a caso e leitura de postos, qualquer discussão avançada vira uma sequência de passos verificáveis, sem chute e sem caso perdido.
