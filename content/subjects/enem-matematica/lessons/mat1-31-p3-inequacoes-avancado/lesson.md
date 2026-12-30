# 31.3 - Inequações: Avançado e Pegadinhas do ENEM

## 1. Intuição e Cenário Real

Nas partes anteriores, a inequação já vinha escrita: bastava resolver e ler o intervalo. No ENEM, quase nunca é assim. O enunciado fala de orçamento que não pode ser ultrapassado, de nota mínima para aprovação, de pacotes fechados que precisam atender a uma demanda, de lucro que deve ser positivo e de capacidade que não pode ser excedida. A inequação está escondida dentro do texto, e a parte decisiva da questão é traduzi-la corretamente, sem trocar o sentido da desigualdade e sem esquecer que pessoas, pacotes, dias e unidades produzidas só existem em números inteiros.

Esta parte avançada junta essas duas camadas: modelagem e resposta inteira. O intervalo real obtido na resolução é apenas uma etapa intermediária. A resposta final costuma ser o maior inteiro que ainda cabe no orçamento, o menor inteiro que já atinge a meta, ou a quantidade de inteiros dentro de uma faixa permitida. É exatamente nessa passagem do intervalo para o inteiro que o ENEM concentra as pegadinhas: arredondar para o lado errado, incluir um extremo que a frase excluía, ou entregar o valor decimal quando a pergunta pedia unidades completas.

Guarde a pergunta que organiza toda a aula: o problema pede um limite, uma quantidade de possibilidades ou um valor mínimo ou máximo viável? Cada uma dessas perguntas usa o mesmo intervalo, mas lê o extremo de um jeito diferente. Quem identifica a pergunta antes de calcular já elimina metade dos distratores.

## 2. Fundamentos Básicos

A tradução começa pelo vocabulário das restrições. **No máximo**, **até**, **não ultrapassar** e **no limite de** indicam menor ou igual, com o extremo incluído. **No mínimo**, **pelo menos** e **a partir de** indicam maior ou igual, também com extremo incluído. Já **mais de**, **acima de** e **superior a** indicam maior estrito, sem incluir o valor de referência; e **menos de**, **abaixo de** e **inferior a** indicam menor estrito. A diferença entre **pelo menos** $250$ e **mais de** $250$ parece pequena, mas muda a resposta quando o valor exato é atingível: no primeiro caso $250$ serve, no segundo é preciso passar dele.

Com a frase traduzida, monta-se a expressão do problema. Custo total costuma ser custo fixo mais custo variável por unidade: $C(x) = F + vx$. Média é soma dividida pela quantidade de notas, e a exigência de aprovação vira uma inequação sobre a nota que falta. Lucro positivo é uma expressão quadrática maior que zero, resolvida pelo estudo do sinal da parábola. Demanda atendida por pacotes fechados é quantidade de pacotes vezes unidades por pacote, maior ou igual ao total necessário. Em todos os casos, defina a incógnita com sua unidade antes de escrever a inequação: $x$ é número de pacotes, de dias, de pessoas ou de unidades, e essa definição decide depois se a resposta pode ser decimal ou precisa ser inteira.

Resolvida a inequação, vem a leitura inteira. Se a solução é $x \leq 23{,}42$ e $x$ conta unidades, o maior valor viável é $23$, porque $24$ já viola a restrição: arredonda-se para baixo, nunca para o inteiro mais próximo. Se a solução é $x \geq 41{,}6$ e $x$ conta pacotes necessários para atender a uma demanda, o menor valor viável é $42$: arredonda-se para cima, porque $41$ pacotes deixam a demanda descoberta. A regra não é decorar para onde arredondar, e sim testar o inteiro vizinho na restrição original: o valor escolhido precisa satisfazer a frase do enunciado, e o vizinho do outro lado precisa falhar.

Quando a pergunta pede quantos valores inteiros satisfazem uma faixa, como em $10 < x \leq 23{,}15$, listam-se os inteiros do primeiro ao último, aqui de $11$ a $23$, e conta-se com a fórmula do último menos o primeiro mais um: $23 - 11 + 1 = 13$. Esquecer o mais um é o erro clássico de contagem inclusiva, e incluir o extremo aberto é o erro clássico de leitura. Os dois aparecem como alternativas vizinhas na prova.

## 3. Aprofundamento Técnico e Mecanismos

Os problemas contextualizados combinam restrições com frequência. Lucro positivo e teto de produção formam um sistema: a quadrática entrega um intervalo entre as raízes, o teto corta um dos lados, e a resposta é a interseção, com os inteiros contados só depois do corte. Orçamento mínimo e máximo ao mesmo tempo formam uma inequação simultânea, como $500 < 120 + 38x \leq 1000$, que se resolve operando nos três membros ou decompondo nas duas condições. Nota mínima com teto de nota forma outro sistema silencioso: a média exige $x > 8$, mas a nota não passa de $10$, e os inteiros viáveis são apenas $9$ e $10$.

![Reta real com os inteiros viáveis entre um extremo aberto e um limite decimal](images/inequacoes-contexto-inteiros.webp)

As relações centrais desta aula, já com a convenção adotada no texto, são:

$$C(x) = F + vx \leq \text{orçamento} \implies x \leq \frac{\text{orçamento} - F}{v}$$

$$x \leq a \text{ com } x \text{ inteiro} \implies x_{\text{máx}} = \text{maior inteiro} \leq a$$

$$x \geq b \text{ com } x \text{ inteiro} \implies x_{\text{mín}} = \text{menor inteiro} \geq b$$

Três mecanismos merecem atenção especial. O primeiro é a inversão do sinal ao dividir por número negativo, que aparece em problemas de esvaziamento, desconto e saldo decrescente: de $-45t \geq -720$ segue $t \leq 16$, e não $t \geq 16$. O segundo é a unidade da incógnita: se $x$ está em centenas de unidades, um teto de $600$ unidades vira $x \leq 6$, e misturar as escalas desloca a resposta por um fator de cem. O terceiro é o domínio físico silencioso: quantidade produzida, tempo e nota têm limites naturais, como $x \geq 0$ ou nota no máximo $10$, que funcionam como condições extras do sistema mesmo sem serem escritas como inequações no enunciado.

Nos problemas de comparação de planos, a pergunta é para quais valores um plano fica mais barato que o outro, e a inequação é estrita quando o empate não conta como vantagem. Se o plano A custa $40 + 0{,}5m$ e o plano B custa $90$ fixos, A é mais barato quando $40 + 0{,}5m < 90$, ou seja, $m < 100$; o maior número inteiro de minutos com vantagem é $99$, e responder $100$ é cair na pegadinha do empate, pois em $100$ minutos os dois planos custam o mesmo.

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM cobra inequações contextualizadas em três formatos principais: o valor extremo viável, a quantidade de valores possíveis e a faixa de valores que satisfaz duas condições. Nos três, as alternativas são montadas a partir dos erros previsíveis: o decimal sem arredondar, o arredondamento para o lado errado, o extremo aberto incluído, o extremo fechado excluído e a contagem sem o mais um. Reconhecer esse desenho ajuda a auditar a própria resposta: se a sua alternativa é vizinha de outra por exatamente um inteiro, a questão está testando o extremo, e vale reler a frase original palavra por palavra.

Uma pegadinha frequente afirma que, ao encontrar $x \leq 23{,}42$, a resposta é $24$ porque é o inteiro mais próximo. Isso está errado: proximidade não importa, viabilidade importa; $24$ unidades estouram o orçamento, e o maior inteiro viável é $23$.

Uma pegadinha frequente afirma que **mais de** $250$ unidades e **pelo menos** $250$ unidades pedem a mesma quantidade de pacotes. Isso está errado: se os pacotes entregam exatamente $250$, a primeira exigência falha e é preciso um pacote a mais; a segunda já está atendida.

Uma pegadinha frequente afirma que, numa faixa de inteiros, basta subtrair o primeiro do último para contar as possibilidades. Isso está errado: de $11$ a $23$ inclusive há $23 - 11 + 1 = 13$ valores, porque os dois extremos da lista contam.

Outra armadilha é resolver a inequação certa para a pergunta errada: encontrar o intervalo e entregá-lo quando a pergunta pedia a quantidade de inteiros, ou entregar o limite decimal quando a pergunta pedia o máximo de unidades completas. Antes de marcar, releia o comando final da questão e confira se a sua resposta tem a mesma natureza do que foi pedido: um valor, uma quantidade ou uma faixa.

## 5. Exemplo Resolvido Passo a Passo

Uma escola vai encomendar camisetas para um evento. Cada camiseta custa $38$ reais, há uma taxa fixa de entrega de $120$ reais, e o orçamento aprovado exige gastar mais de $500$ reais, para aproveitar um benefício do fornecedor, e no máximo $1000$ reais. Quantas quantidades inteiras de camisetas atendem às duas condições?

Passo um: traduzir. Sendo $x$ o número de camisetas, o gasto é $120 + 38x$, e as condições formam a simultânea $500 < 120 + 38x \leq 1000$. Repare nos extremos: **mais de** $500$ é estrito, **no máximo** $1000$ inclui o limite.

Passo dois: resolver. Subtraindo $120$ dos três membros, obtém-se $380 < 38x \leq 880$. Dividindo por $38$, que é positivo e não inverte sinais, chega-se a $10 < x \leq 23{,}15$, aproximadamente.

Passo três: ler os inteiros. O menor inteiro maior que $10$ é $11$, e o maior inteiro menor ou igual a $23{,}15$ é $23$. Auditando os vizinhos: com $10$ camisetas o gasto é $120 + 380 = 500$, que não é mais de $500$, logo $10$ fica fora; com $23$ camisetas o gasto é $120 + 874 = 994$, dentro do orçamento; com $24$ seria $1032$, acima do teto. As quantidades viáveis vão de $11$ a $23$, totalizando $23 - 11 + 1 = 13$ possibilidades.

Síntese para revisão ativa: traduza cada frase respeitando extremo aberto e fechado, resolva a inequação ou o sistema, e só então passe para os inteiros testando os vizinhos na condição original. Arredondar é decidir viabilidade, não proximidade. Releia essa síntese explicando cada frase em voz alta com um exemplo próprio; onde a explicação travar, volte ao conceito correspondente, porque é ali que a questão vai explorar a lacuna.

## Pontos-chave

- No máximo e pelo menos incluem o extremo; mais de e menos de excluem.
- Defina a incógnita com unidade antes de montar a inequação.
- Maior inteiro viável arredonda para baixo; menor inteiro viável, para cima.
- Conte inteiros de uma faixa com último menos primeiro mais um.
- Dividir por negativo inverte o sinal, também em problemas de contexto.
- Teste os inteiros vizinhos na frase original antes de marcar a resposta.

## Fontes

- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson; MURAKAMI, Carlos. Fundamentos de Matemática Elementar. São Paulo: Atual.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
