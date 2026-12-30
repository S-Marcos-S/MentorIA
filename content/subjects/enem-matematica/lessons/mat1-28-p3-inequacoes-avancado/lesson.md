# 28.3 - Inequações do Primeiro e Segundo Grau: Avançado e Pegadinhas do ENEM

## 1. Intuição e Cenário Real

Nas partes anteriores, cada inequação aparecia sozinha: uma condição, um conjunto-solução. Na vida real e no ENEM, porém, quase nunca há uma condição só. Um remédio precisa ficar acima da dose mínima e abaixo da dose tóxica. Um tanque deve manter o nível entre dois limites de segurança. Uma empresa quer lucro positivo sem ultrapassar a capacidade da fábrica. Um domínio de função exige, ao mesmo tempo, radicando não negativo e denominador diferente de zero. Em todos esses casos, o valor procurado precisa satisfazer **todas** as condições simultaneamente, e é exatamente isso que esta parte avançada organiza: sistemas de inequações, inequações simultâneas, as pegadinhas que o ENEM monta sobre extremos e sinais, e as aplicações em que duas ou mais restrições disputam o mesmo intervalo.

A ideia que governa tudo é uma só palavra: **interseção**. Resolver um sistema de inequações não é juntar respostas, é ficar apenas com a parte comum a todas elas. Quem troca interseção por união entrega um conjunto maior que o correto e cai no distrator mais bem colocado da questão. Guarde também a segunda ideia-mestra: cada extremo do intervalo final precisa ser auditado separadamente, porque bolinha aberta e bolinha fechada decidem questões inteiras quando a pergunta pede, por exemplo, quantos valores inteiros satisfazem o sistema.

## 2. Fundamentos Básicos

Um **sistema de inequações** é um conjunto de duas ou mais inequações na mesma incógnita, ligadas pela exigência de valerem ao mesmo tempo. Se $S_1$ é a solução da primeira e $S_2$ a da segunda, a solução do sistema é $S = S_1 \cap S_2$. O procedimento é sempre o mesmo: resolve-se cada inequação separadamente, representa-se cada solução numa reta real, uma abaixo da outra, e lê-se a região em que todas as representações se sobrepõem. Se não houver sobreposição, a solução é o conjunto vazio, e isso é uma resposta legítima, não um sinal de erro de conta.

A **inequação simultânea** é o mesmo sistema escrito de forma compacta, com a incógnita no meio: $a < f(x) \leq b$ significa, ao mesmo tempo, $f(x) > a$ e $f(x) \leq b$. Quando o termo do meio é uma expressão simples do primeiro grau, pode-se operar nos três membros de uma vez, somando, subtraindo, multiplicando ou dividindo todos eles pelo mesmo número. Por exemplo, de $-3 \leq 2x - 1 < 7$, somando $1$ aos três membros, obtém-se $-2 \leq 2x < 8$, e dividindo por $2$, chega-se a $-1 \leq x < 4$. A operação simultânea é rápida, mas exige disciplina: o que se faz num membro faz-se em todos, inclusive a inversão dos dois sinais quando se multiplica ou divide por número negativo.

Já quando o termo do meio é quadrático, como em $-8 \leq x^2 - 2x - 8 \leq 0$, operar nos três membros não isola o $x$, e o caminho correto é decompor: resolve-se $x^2 - 2x - 8 \geq -8$, ou seja, $x^2 - 2x \geq 0$, que dá $x \leq 0$ ou $x \geq 2$; resolve-se $x^2 - 2x - 8 \leq 0$, cujas raízes são $-2$ e $4$, dando $-2 \leq x \leq 4$; e intersecta-se, obtendo $[-2, 0] \cup [2, 4]$. Repare que a resposta final pode ser união de dois intervalos, mesmo vindo de uma interseção: a união aparece dentro da solução de uma das partes, e a interseção apenas recorta essa solução.

## 3. Aprofundamento Técnico e Mecanismos

O **sistema misto**, com uma inequação do primeiro grau e outra do segundo, é o formato mais cobrado. A inequação quadrática se resolve pelo estudo do sinal da parábola: raízes, concavidade e leitura do intervalo. A do primeiro grau fornece um corte simples na reta. A interseção costuma aparar um dos lados do intervalo quadrático, e o extremo que sobrevive pode mudar de natureza: se a quadrática incluía a raiz $2$ com bolinha fechada, mas a condição linear exige $x > 2$ com bolinha aberta, o extremo final $2$ fica de fora. Na interseção, **o extremo mais restritivo vence**: basta uma das condições excluir o ponto para ele sair da resposta.

As **inequações produto e quociente** entram como ferramenta do mesmo quadro de sinais. Em $(x - 1)(x + 3) < 0$, os fatores têm sinais opostos entre as raízes $-3$ e $1$, logo a solução é $-3 < x < 1$. No quociente $\frac{x - 2}{x + 1} \geq 0$, o quadro de sinais dá $x < -1$ ou $x \geq 2$, com um cuidado decisivo: o valor que anula o denominador, $x = -1$, jamais pertence à solução, nem mesmo quando a desigualdade é larga, porque a expressão nem sequer existe ali. Multiplicar os dois lados pelo denominador para "sumir com a fração" é proibido sem conhecer o sinal dele; o quadro de sinais existe justamente para evitar essa armadilha.

![Retas reais mostrando a interseção das soluções de um sistema de inequações](images/inequacoes-sistema.webp)

As relações centrais desta aula, já com a convenção de sinais adotada no texto, são:

$$S_{\text{sistema}} = S_1 \cap S_2 \cap S_3$$

$$a < f(x) \leq b \iff f(x) > a \ \text{e} \ f(x) \leq b$$

$$\frac{f(x)}{g(x)} \geq 0 \implies g(x) \neq 0$$

Nas **aplicações**, o sistema aparece disfarçado de texto. Lucro positivo é uma inequação quadrática; capacidade máxima, estoque mínimo, dose segura e horário de funcionamento são cortes lineares; domínio de função junta radicando maior ou igual a zero com denominador diferente de zero. A tradução é a etapa que o ENEM realmente avalia: cada frase do enunciado vira uma condição, e a resposta é a interseção de todas. Quando a pergunta pede a quantidade de valores inteiros, de unidades produzidas ou de dias possíveis, conte os inteiros dentro do intervalo final já intersectado, conferindo um a um os extremos, porque é neles que a contagem costuma errar por um.

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM raramente escreve a palavra sistema. Ele escreve "ao mesmo tempo", "simultaneamente", "entre", "no mínimo e no máximo", "sem ultrapassar" e "pelo menos", e espera que você monte as condições. A estratégia é sublinhar cada restrição do enunciado, traduzi-la para uma inequação, resolver separadamente e só então intersectar na reta real desenhada no rascunho. Desenhar as retas uma sob a outra, alinhando os extremos, transforma a interseção em leitura visual e quase elimina o erro de extremo.

Uma pegadinha frequente afirma que a solução do sistema é a união das soluções parciais. Isso está errado: sistema exige todas as condições ao mesmo tempo, portanto a operação é interseção; união corresponderia a satisfazer pelo menos uma condição, que é outro problema.

Uma pegadinha frequente afirma que, ao multiplicar uma inequação simultânea por número negativo, basta inverter um dos sinais. Isso está errado: os dois sinais se invertem, e a ordem dos membros se espelha; de $-6 < -2x \leq 4$, dividindo por $-2$, obtém-se $3 > x \geq -2$, isto é, $-2 \leq x < 3$.

Uma pegadinha frequente afirma que, numa inequação quociente com sinal de maior ou igual, a raiz do denominador entra na solução. Isso está errado: onde o denominador se anula a expressão não existe, e ponto inexistente nunca é solução, qualquer que seja o sinal da desigualdade.

Uma pegadinha frequente afirma que sistema sem sobreposição indica erro de cálculo. Isso está errado: condições contraditórias, como $x > 5$ e $x \leq 3$, têm solução vazia, e reconhecer o vazio é parte da resposta.

Outra armadilha é o extremo herdado: o aluno resolve cada parte corretamente, intersecta os intervalos, mas copia a bolinha da inequação errada. Audite cada extremo perguntando se ele satisfaz **todas** as condições originais, substituindo o valor nas inequações de partida. Esse teste de dez segundos, feito nos dois extremos, é o hábito que separa a resposta certa do distrator vizinho.

## 5. Exemplo Resolvido Passo a Passo

Uma fábrica tem lucro, em milhares de reais, dado por $L(x) = -x^2 + 10x - 16$, em que $x$ é a produção em centenas de unidades. Por contrato, a produção não pode passar de $600$ unidades. Para quais produções o lucro é positivo respeitando o contrato?

Passo um: traduzir as condições. Lucro positivo é $-x^2 + 10x - 16 > 0$. O contrato impõe $x \leq 6$, pois $600$ unidades são $6$ centenas. Também faz sentido físico exigir $x > 0$, embora aqui ela não altere o resultado.

Passo dois: resolver a quadrática. As raízes de $-x^2 + 10x - 16 = 0$ são $2$ e $8$, e a concavidade é para baixo, logo a expressão é positiva entre as raízes: $2 < x < 8$.

Passo três: intersectar com o contrato. A parte comum de $2 < x < 8$ com $x \leq 6$ é $2 < x \leq 6$. Auditando os extremos: em $x = 2$ o lucro é zero, não positivo, então $2$ fica de fora; em $x = 6$ o lucro vale $-36 + 60 - 16 = 8$, positivo, e o contrato permite o limite, então $6$ entra. Em unidades, a produção deve ser maior que $200$ e no máximo $600$ unidades. Se a pergunta fosse quantas produções inteiras de centenas geram lucro dentro do contrato, seriam $x = 3, 4, 5, 6$: quatro possibilidades, e repare que o extremo fechado entrou na contagem enquanto o aberto ficou fora.

Síntese para revisão ativa: sistema é interseção, nunca união. Simultânea se decompõe ou se opera nos três membros com os dois sinais invertidos ao multiplicar por negativo. O extremo mais restritivo vence, e denominador nunca se anula. Releia essa síntese tentando explicar cada frase em voz alta, com um exemplo próprio; onde a explicação travar, volte ao conceito correspondente, porque é ali que a questão vai explorar a lacuna.

## Pontos-chave

- Sistema de inequações se resolve por interseção das soluções parciais.
- Inequação simultânea reúne duas condições: decomponha ou opere nos três membros.
- Multiplicar por negativo inverte os dois sinais da simultânea.
- Na interseção, o extremo mais restritivo vence: bolinha aberta manda.
- Raiz do denominador nunca pertence à solução do quociente.
- Sem sobreposição, a solução é o conjunto vazio.

## Fontes

- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson; MURAKAMI, Carlos. Fundamentos de Matemática Elementar. São Paulo: Atual.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
