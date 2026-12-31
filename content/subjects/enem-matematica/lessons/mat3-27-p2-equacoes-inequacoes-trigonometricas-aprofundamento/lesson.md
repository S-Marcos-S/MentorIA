# 27.2 - Equações e Inequações Trigonométricas (Aprofundamento)

## 1. Intuição e Cenário Real

Nem toda equação trigonométrica vem na forma fundamental. Expressões como $2 \operatorname{sen}^2 x - \operatorname{sen} x - 1 = 0$ misturam potência e função, e $\operatorname{sen} 2x = \operatorname{sen} x$ mistura arcos diferentes. A boa notícia é que quase todas se reduzem às fundamentais por um repertório curto de movimentos: substituição, fatoração, identidades de arco duplo e a forma amplitude-fase.

O princípio organizador é reduzir a uma única função de um único arco. Se aparecem seno e cosseno ao quadrado, a relação fundamental troca um pelo outro; se aparece arco duplo, a identidade o desdobra; se aparece soma de seno com cosseno do mesmo arco, a amplitude-fase a reúne numa senoide só. Depois da redução, o problema volta a ser o da parte anterior.

![Gráfico de senoide cortada por reta horizontal em vários pontos](images/equacoes-inequacoes-trigonometricas-aprofundamento.svg)

É também aqui que moram as soluções estranhas e as perdidas: elevar ao quadrado pode criar raízes falsas, cancelar um fator pode apagar raízes verdadeiras, e dividir por uma expressão que se anula exige discussão. Resolver bem é controlar o que cada manipulação faz com o conjunto solução.

## 2. Fundamentos Básicos

A substituição trata equações polinomiais numa função: em $2 \operatorname{sen}^2 x - \operatorname{sen} x - 1 = 0$, faça $t = \operatorname{sen} x$ e resolva $2t^2 - t - 1 = 0$, obtendo $t = 1$ ou $t = -\frac{1}{2}$. Cada valor vira uma equação fundamental, mas antes confira a imagem: valores de $t$ fora de $[-1, 1]$ são descartados, pois nenhum arco tem seno $2$, por exemplo. Esse filtro é parte da resolução, não um detalhe opcional.

A fatoração resolve produtos nulos e equações com fator comum: $\operatorname{sen} 2x = \operatorname{sen} x$ vira $2 \operatorname{sen} x \cos x - \operatorname{sen} x = 0$, ou seja, $\operatorname{sen} x (2 \cos x - 1) = 0$. Daí $\operatorname{sen} x = 0$ ou $\cos x = \frac{1}{2}$, duas fundamentais. Se tivéssemos cancelado $\operatorname{sen} x$ dos dois lados, perderíamos toda a família $\operatorname{sen} x = 0$: fatorar preserva, cancelar apaga.

Quando os dois lados têm a mesma função de arcos diferentes, use as famílias diretamente: $\operatorname{sen} 3x = \operatorname{sen} x$ gera $3x = x + 2k\pi$ ou $3x = \pi - x + 2k\pi$, famílias lineares em $x$. Analogamente, $\cos 2x = \cos x$ gera $2x = \pm x + 2k\pi$. Esse caminho dispensa identidades e costuma ser o mais rápido quando a equação já está na forma função igual a função.

A forma amplitude-fase resolve $A \operatorname{sen} x + B \cos x = C$: dividindo por $R = \sqrt{A^2 + B^2}$, o lado esquerdo vira o seno de um arco deslocado, e a equação só tem solução se $|C| \le R$. Por exemplo, $\operatorname{sen} x + \cos x = 1$ equivale a $\sqrt{2} \operatorname{sen}\left(x + \frac{\pi}{4}\right) = 1$, com soluções $x = 2k\pi$ ou $x = \frac{\pi}{2} + 2k\pi$ na primeira volta, conferíveis por substituição direta.

## 3. Aprofundamento Técnico e Mecanismos

Equações homogêneas em seno e cosseno, como $\operatorname{sen}^2 x - 3 \operatorname{sen} x \cos x + 2 \cos^2 x = 0$, se resolvem dividindo por $\cos^2 x$ e obtendo uma quadrática em $\operatorname{tg} x$, desde que se verifique separadamente o caso $\cos x = 0$. Aqui, se $\cos x = 0$, a equação exigiria $\operatorname{sen}^2 x = 0$, impossível; logo a divisão é segura e $\operatorname{tg}^2 x - 3 \operatorname{tg} x + 2 = 0$ fornece $\operatorname{tg} x = 1$ ou $\operatorname{tg} x = 2$.

Elevar ao quadrado é o movimento perigoso: de $\operatorname{sen} x + \cos x = 1$, quadrando, chega-se a $1 + \operatorname{sen} 2x = 1$, ou $\operatorname{sen} 2x = 0$, cujas soluções incluem arcos que satisfazem $\operatorname{sen} x + \cos x = -1$, estranhos à equação original. Quem eleva ao quadrado assume o compromisso de testar cada candidato na equação de partida. A amplitude-fase evita esse risco e costuma ser preferível.

Domínio também filtra soluções: equações com tangente, cotangente, secante ou frações excluem arcos onde denominadores se anulam. Em $\frac{\operatorname{sen} x}{\cos x} = 1$, os arcos $\frac{\pi}{2} + k\pi$ nem entram na discussão. E em equações com raiz quadrada, o radicando precisa ser não negativo e o lado da raiz, não negativo, condições que eliminam famílias inteiras.

Por fim, a contagem de soluções num intervalo combina todas as famílias obtidas, removendo repetições quando duas famílias se sobrepõem. Em $[0, 2\pi)$, $\operatorname{sen} x (2 \cos x - 1) = 0$ gera $0$ e $\pi$ da primeira família e $\frac{\pi}{3}$ e $\frac{5\pi}{3}$ da segunda: quatro soluções distintas. Listar família por família e só então unir é o procedimento que evita tanto a falta quanto a contagem dupla.

Equações com módulo, como $|\operatorname{sen} x| = \frac{1}{2}$, se desdobram em duas fundamentais, $\operatorname{sen} x = \frac{1}{2}$ ou $\operatorname{sen} x = -\frac{1}{2}$, gerando quatro soluções por volta. O mesmo vale para $|\cos x| = c$ e para equações em que o módulo aparece após uma substituição. Desdobrar o módulo antes de aplicar as famílias, e não depois, mantém a contagem organizada e evita perder os arcos dos quadrantes em que a função é negativa.

## 4. Como o ENEM Cobra e Pegadinhas

Nas provas, as equações redutíveis aparecem como o passo final de um modelo: a altura de um ponto da roda-gigante igualada a um valor, a corrente que se anula, a soma de duas ondas que se cancela. A estrutura algébrica costuma ser uma quadrática em seno ou cosseno, ou um produto nulo disfarçado, e o intervalo dado é um período do fenômeno.

As pegadinhas centrais são as de manipulação: cancelar fator que pode ser zero, aceitar raiz de substituição fora da imagem, elevar ao quadrado sem testar candidatos e dividir por $\cos x$ sem discutir o caso $\cos x = 0$. Cada uma altera o conjunto solução silenciosamente, e as alternativas da questão são construídas exatamente com esses conjuntos errados.

Outra armadilha é parar na substituição: achar $t = \frac{1}{2}$ não é a resposta; é preciso voltar para $\operatorname{sen} x = \frac{1}{2}$, escrever as famílias e selecionar os arcos do intervalo. A questão pede arcos ou instantes, não o valor intermediário da função.

Um formato exigente é a equação que mistura identidade e intervalo curto, pedindo a soma das soluções em $[0, 2\pi)$ em vez da lista. A estratégia é obter todas as famílias, selecionar os representantes e somar com atenção a repetições entre famílias, que contariam duas vezes o mesmo arco. Somar as soluções é também uma conferência: somas simétricas em torno de $\pi$ costumam fechar em múltiplos simples de $\pi$, e um resultado muito irregular denuncia arco faltante ou repetido.

Vale ainda o cuidado com equações em que os dois lados têm funções diferentes ligadas por complementaridade, como $\operatorname{sen} x = \cos x$. Convertendo o cosseno em seno do complementar ou dividindo por $\cos x$, após verificar que ele não se anula nas soluções, chega-se a $\operatorname{tg} x = 1$, com soluções $x = \frac{\pi}{4} + k\pi$. Reconhecer que seno e cosseno se igualam nos arcos das bissetrizes dos quadrantes ímpares é a leitura geométrica que confirma a álgebra.

## 5. Exemplo Resolvido Passo a Passo

Resolva $2 \cos^2 x - \cos x - 1 = 0$ em $[0, 2\pi)$ e a equação $\operatorname{sen} x + \cos x = \sqrt{2}$ em $[0, 2\pi)$.

Passo um: com $t = \cos x$, a equação vira $2t^2 - t - 1 = 0$, de raízes $t = 1$ e $t = -\frac{1}{2}$, ambas na imagem do cosseno. De $\cos x = 1$ vem $x = 0$; de $\cos x = -\frac{1}{2}$ vêm $x = \frac{2\pi}{3}$ e $x = \frac{4\pi}{3}$. Ao todo, três soluções na volta: $0$, $\frac{2\pi}{3}$ e $\frac{4\pi}{3}$.

Passo dois: $\operatorname{sen} x + \cos x$ tem amplitude $\sqrt{2}$, e a equação pede exatamente o valor máximo. Isso ocorre num único arco por volta, quando seno e cosseno valem $\frac{\sqrt{2}}{2}$ cada um: $x = \frac{\pi}{4}$. A leitura pela amplitude dispensa álgebra: pedir o máximo de uma senoide é pedir o arco do pico.

## Pontos-chave

- Substituição $t = \operatorname{sen} x$ ou $\cos x$ transforma a equação em polinômio; descarte raízes fora de $[-1, 1]$.
- Fatore em vez de cancelar: $\operatorname{sen} x (2 \cos x - 1) = 0$ preserva todas as famílias.
- Função igual a função, como $\operatorname{sen} 3x = \operatorname{sen} x$, se resolve pelas famílias de simetria.
- $A \operatorname{sen} x + B \cos x = C$ só tem solução se $|C| \le \sqrt{A^2 + B^2}$.
- Elevar ao quadrado e dividir por expressões exigem teste de candidatos e discussão de casos.

## Fontes

- IEZZI, Gelson. Fundamentos de Matemática Elementar, volume 3: Trigonometria. São Paulo: Atual.
- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
