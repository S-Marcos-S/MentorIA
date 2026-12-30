# 18.2 - Sistemas Lineares: Discussão (Aprofundamento)

## 1. Intuição e Cenário Real

Na parte anterior, o sistema tinha todos os números fixos e a discussão era uma classificação única. Agora entra o **parâmetro**: uma letra, geralmente $k$, $m$ ou $a$, que ocupa o lugar de um coeficiente ou de um termo independente. Para cada valor do parâmetro, o sistema é um sistema diferente, e a classificação pode mudar. **Discutir um sistema com parâmetro** é dizer, para cada valor possível da letra, se o sistema é SPD, SPI ou SI.

Esse é o formato clássico de vestibular: dado o sistema em função de $k$, determine os valores de $k$ para os quais ele admite solução única, infinitas soluções ou nenhuma. A boa notícia é que o roteiro é sempre o mesmo e dispensa adivinhação: o determinante principal vira uma expressão no parâmetro, e os valores que o anulam são os únicos candidatos a mudar o caso.

Nesta parte, montamos esse roteiro completo, incluindo o escalonamento como juiz dos valores críticos e a leitura pelo posto das matrizes.

Há ainda uma situação que confunde muita gente: o parâmetro pode aparecer de modo que um valor crítico torne uma equação inteira nula, do tipo $0x+0y=0$ ou $0x+0y=3$. No primeiro caso, a equação some e o sistema passa a ter uma equação a menos, o que geralmente gera SPI; no segundo, a contradição é imediata e o sistema é SI, sem precisar olhar as demais equações. Reconhecer equações degeneradas logo após a substituição do valor crítico economiza o escalonamento inteiro e evita conclusões apressadas a partir de determinantes secundários, que nesses casos podem ser todos nulos mesmo com o sistema impossível.

![Diagrama escuro do roteiro de discussão com parâmetro: determinante diferente de zero dá SPD, valores que anulam o determinante são estudados um a um por escalonamento](images/sistemas-lineares-discussao.svg)

## 2. Fundamentos Básicos

O primeiro passo é calcular o **determinante principal** $D$ em função do parâmetro. Para todos os valores que tornam $D\ne 0$, o sistema é **SPD**, com solução única obtida por Cramer ou escalonamento. Repare que isso já resolve a imensa maioria dos valores de uma só vez: se $D=k-2$, então todo $k\ne 2$ dá SPD, sem precisar testar valor por valor.

O segundo passo é isolar os **valores críticos**, aqueles que anulam $D$. Para cada um deles, substituímos o valor no sistema original e classificamos o sistema numérico resultante, comparando equações ou escalonando. Cada valor crítico dá **ou** SPI **ou** SI, nunca os dois, e valores críticos diferentes podem dar casos diferentes: um pode gerar SPI e outro, SI.

Um cuidado essencial: a substituição é feita no sistema original, e não nas fórmulas de Cramer, que envolvem divisão por $D$ e deixam de valer exatamente nos valores críticos. É esse estudo caso a caso que completa a discussão e que a prova mais valoriza.

Um aspecto que merece destaque é a diferença entre discutir e resolver. Discutir é classificar para cada valor do parâmetro; resolver é exibir as soluções. Muitos enunciados pedem só a discussão, e entregar as soluções de todos os casos é trabalho desnecessário, além de abrir espaço para erro algébrico. Por outro lado, quando o enunciado pede para discutir e resolver, a solução do caso SPD deve vir em função do parâmetro, com as hipóteses registradas, e a do caso SPI deve vir descrita com incógnita livre. Ler o verbo do enunciado antes de começar é parte do método.

## 3. Aprofundamento Técnico e Mecanismos

Em sistemas três por três, o escalonamento é a ferramenta que decide os valores críticos com segurança. Ao escalonar, três desfechos aparecem. Se cada incógnita ganha um pivô, há solução única. Se surge uma equação do tipo $0=0$, uma equação era combinação das outras, sobra incógnita livre e o sistema é SPI, com infinitas soluções descritas por parâmetro. Se surge $0=c$ com $c\ne 0$, há contradição e o sistema é SI.

Essa leitura se resume no **teorema de Rouché-Capelli**: comparando o **posto** da matriz dos coeficientes, $p$, com o posto da matriz ampliada, $p'$, e com o número de incógnitas $n$, temos: se $p\ne p'$, o sistema é SI; se $p=p'=n$, é SPD; se $p=p'<n$, é SPI. O posto é o número de linhas não nulas após o escalonamento, e a diferença $n-p$ é o **grau de liberdade**, o número de parâmetros livres da solução geral.

Na prática de prova, o escalonamento direto costuma bastar, mas o posto organiza o raciocínio e funciona também quando o sistema não é quadrado, situação em que não existe determinante principal.

Outra observação útil é que a discussão pode ser pedida ao contrário: dado o caso desejado, encontrar o parâmetro. Para forçar SPI, impõe-se $D=0$ e a proporcionalidade completa; para forçar SI, impõe-se $D=0$ com a proporção quebrada; para forçar SPD, impõe-se $D\ne 0$, o que geralmente dá uma condição de desigualdade, e não um valor único. Saber inverter o roteiro transforma questões de discussão em questões de equação, bem mais diretas.

## 4. Como o ENEM Cobra e Pegadinhas

As pegadinhas da discussão com parâmetro são previsíveis. A primeira é parar no $D=0$ e declarar SPI sem substituir o valor crítico no sistema: o caso pode ser SI. A segunda é esquecer um valor crítico quando $D$ é uma expressão quadrática, com duas raízes: cada raiz precisa ser estudada separadamente. A terceira é dividir por uma expressão com o parâmetro durante o escalonamento sem registrar a hipótese de que ela é diferente de zero, perdendo justamente o caso crítico.

Também é comum o parâmetro aparecer no termo independente. Nesse caso, $D$ pode nem depender dele: se $D\ne 0$ sempre, o sistema é SPD para todo valor do parâmetro, e a discussão termina no primeiro passo. Se $D=0$ sempre, a classificação depende de comparar os termos independentes em função do parâmetro.

Por fim, leia o enunciado com atenção: às vezes a pergunta pede apenas o valor para o sistema ser impossível, ou para admitir solução, e a resposta é um único número, não a discussão completa. Entregar só o que foi pedido economiza tempo e evita erro de transcrição.

Também vale entender por que os valores críticos são os únicos pontos de mudança. Enquanto $D(k)$ não se anula, a matriz dos coeficientes é invertível e a solução é única e varia continuamente com $k$. A classificação só pode mudar onde a invertibilidade se perde, isto é, nas raízes de $D(k)$. Essa é a justificativa conceitual do roteiro: fora das raízes, nada de novo acontece; nas raízes, cada caso é examinado individualmente. Quem entende isso não se surpreende com o procedimento e sabe adaptá-lo quando o parâmetro aparece em lugares incomuns.

## 5. Exemplo Resolvido Passo a Passo

Discuta, em função de $k$, o sistema $x+y=3$ e $2x+ky=6$.

Passo um: o determinante principal é $D=1\cdot k-2\cdot 1=k-2$. Para todo $k\ne 2$, $D\ne 0$ e o sistema é SPD, com solução única. Por Cramer, $D_x=3k-6$ e $D_y=6-6=0$, logo $x=(3k-6)/(k-2)=3$ e $y=0$, o que confere na primeira equação.

Passo dois: o valor crítico é $k=2$. Substituindo no sistema original, obtemos $x+y=3$ e $2x+2y=6$, em que a segunda equação é o dobro da primeira, inclusive no termo independente. As retas são coincidentes e o sistema é SPI, com infinitas soluções da forma $(t,3-t)$.

Passo três: conclua a discussão completa. Se $k\ne 2$, SPD com solução $(3,0)$; se $k=2$, SPI; nunca SI, porque o único valor crítico gerou equações proporcionais por inteiro. Note que a fórmula de Cramer para $x$ simplificou para $3$ apenas sob a hipótese $k\ne 2$, exatamente o cuidado que a discussão exige.

## 6. Estratégia e Síntese

O roteiro da discussão com parâmetro tem três movimentos: calcule $D$ em função do parâmetro e declare SPD para todos os valores que não o anulam; isole os valores críticos que anulam $D$; substitua cada um no sistema original e decida entre SPI e SI por comparação de equações ou escalonamento, lendo $0=0$ como SPI e $0=c\ne 0$ como SI.

Com esse roteiro, sistemas dois por dois e três por três, com parâmetro no coeficiente ou no termo independente, viram um procedimento mecânico e seguro. Na próxima parte, atacamos os casos avançados: parâmetro em vários lugares, determinante quadrático com dois valores críticos de naturezas distintas e sistemas não quadrados discutidos pelo posto.

Na prática de prova, organize a resposta em uma tabela mental de casos: valores de $k$, classificação e, se pedido, solução. Essa organização evita o erro mais comum na redação final, que é trocar o caso de um valor crítico pelo de outro. Com dois valores críticos, a tabela tem três linhas: fora das raízes, SPD; na primeira raiz, o caso encontrado; na segunda raiz, o outro caso. Escrever essa tabela antes de redigir a resposta final custa segundos e elimina a troca de casos.

## Pontos-chave

- Discutir com parâmetro é classificar o sistema para cada valor da letra: SPD, SPI ou SI.
- Calcule $D$ em função do parâmetro: todo valor com $D\ne 0$ dá SPD de uma só vez.
- Os valores críticos, que anulam $D$, são substituídos um a um no sistema original, nunca nas fórmulas de Cramer.
- No escalonamento, $0=0$ indica SPI com incógnita livre e $0=c\ne 0$ indica SI.
- Rouché-Capelli: $p\ne p'$ é SI; $p=p'=n$ é SPD; $p=p'<n$ é SPI, com grau de liberdade $n-p$.

## Fontes

- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson; HAZZAN, Samuel. Fundamentos de Matemática Elementar: Sequências, Matrizes, Determinantes e Sistemas. São Paulo: Atual.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
