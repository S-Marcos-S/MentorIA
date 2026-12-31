# 27.3 - Equações e Inequações Trigonométricas (Avançado)

## 1. Intuição e Cenário Real

Uma comporta de maré só pode operar quando a altura da água está acima de certo nível, e a pergunta deixa de ser em que instante a altura vale dois metros para ser durante quais intervalos ela fica acima de dois metros. É a passagem da equação para a inequação trigonométrica: em vez de pontos isolados, a resposta é um conjunto de intervalos que se repete a cada período.

O método é sempre o mesmo em três tempos: resolver a equação associada para achar as fronteiras, decidir de que lado das fronteiras a desigualdade vale, usando o ciclo ou o gráfico, e escrever os intervalos com o período correto, cuidando se as fronteiras entram ou não conforme o sinal seja estrito ou não.

![Gráfico de senoide acima de uma reta horizontal em um intervalo destacado](images/equacoes-inequacoes-trigonometricas-avancado.svg)

Nesta parte tratamos das inequações fundamentais de seno, cosseno e tangente, dos quadros de sinais para produtos e quocientes e das combinações com amplitude-fase. É o fechamento do tema e a ferramenta para perguntas de duração, permanência e faixa de operação em fenômenos periódicos.

## 2. Fundamentos Básicos

Para $\operatorname{sen} x > \frac{1}{2}$, as fronteiras são os arcos $\frac{\pi}{6}$ e $\frac{5\pi}{6}$, onde o seno vale $\frac{1}{2}$. Entre eles, no arco superior do ciclo, a ordenada passa de $\frac{1}{2}$; fora, fica abaixo. A solução numa volta é $\frac{\pi}{6} < x < \frac{5\pi}{6}$, e a geral soma voltas: $\frac{\pi}{6} + 2k\pi < x < \frac{5\pi}{6} + 2k\pi$. Se a desigualdade fosse $\ge$, as fronteiras entrariam no conjunto.

Para o cosseno, $\cos x > \frac{1}{2}$ tem fronteiras $\pm \frac{\pi}{3}$ e vale no arco em torno do zero, onde a abscissa é grande: $-\frac{\pi}{3} + 2k\pi < x < \frac{\pi}{3} + 2k\pi$. Escrever o intervalo centrado no zero, em vez de partir do arco $\frac{5\pi}{3}$, evita a armadilha de um intervalo que atravessa a origem da volta. A simetria do cosseno faz o conjunto ser simétrico em relação a zero.

Para a tangente, $\operatorname{tg} x \ge 1$ vale de $\frac{\pi}{4}$ até antes de $\frac{\pi}{2}$, onde a função deixa de existir, e se repete com período $\pi$: $\frac{\pi}{4} + k\pi \le x < \frac{\pi}{2} + k\pi$. O extremo direito é sempre aberto, não por causa do sinal da inequação, mas porque a tangente não está definida ali. Domínio manda no fechamento do intervalo.

A leitura gráfica confirma tudo: desenhe a senoide e a reta do nível; os trechos da curva acima da reta projetam os intervalos solução no eixo dos arcos. Para cosseno e tangente o raciocínio é idêntico, com a atenção de que a tangente tem assíntotas verticais que cortam os intervalos. Quem desenha, mesmo esquematicamente, raramente troca o lado da desigualdade.

## 3. Aprofundamento Técnico e Mecanismos

Produtos e quocientes pedem quadro de sinais: para $\operatorname{sen} x \cos x > 0$ em $[0, 2\pi)$, o sinal de cada fator muda nos seus zeros, $\operatorname{sen} x$ em $0$ e $\pi$, $\cos x$ em $\frac{\pi}{2}$ e $\frac{3\pi}{2}$. Montando os sinais por trecho, o produto é positivo no primeiro e no terceiro quadrantes: $\left(0, \frac{\pi}{2}\right) \cup \left(\pi, \frac{3\pi}{2}\right)$. Note que $\operatorname{sen} x \cos x = \frac{\operatorname{sen} 2x}{2}$, leitura alternativa que confirma o resultado.

Em quocientes, os zeros do denominador são excluídos mesmo quando a desigualdade é não estrita, pois a expressão não existe ali. Em $\frac{\operatorname{sen} x}{\cos x} \le 0$, por exemplo, os arcos $\frac{\pi}{2}$ e $\frac{3\pi}{2}$ ficam fora, embora o sinal mude ao atravessá-los. O quadro de sinais deve marcar três tipos de ponto: zero do numerador, que pode entrar se houver igualdade; zero do denominador, que nunca entra; e descontinuidade da tangente, tratada como denominador.

A forma amplitude-fase também resolve inequações: $\operatorname{sen} x + \cos x > 1$ vira $\sqrt{2} \operatorname{sen}\left(x + \frac{\pi}{4}\right) > 1$, ou $\operatorname{sen}\left(x + \frac{\pi}{4}\right) > \frac{\sqrt{2}}{2}$, cuja solução numa volta é $0 < x < \frac{\pi}{2}$. Antes de tudo, confira a viabilidade: se o nível pedido passa da amplitude, como em $\operatorname{sen} x + \cos x > 2$, o conjunto solução é vazio; se o nível está abaixo do mínimo, é a reta inteira.

Contar duração é a aplicação típica: se $\operatorname{sen} x > \frac{1}{2}$ vale num intervalo de comprimento $\frac{5\pi}{6} - \frac{\pi}{6} = \frac{2\pi}{3}$ por volta de $2\pi$, a fração do período acima do nível é um terço. Em fenômenos com período de doze horas, isso significa quatro horas por ciclo acima do nível. Converter comprimento de intervalo em tempo, usando a regra de três com o período, é o passo final das questões contextualizadas.

Inequações com módulo seguem a mesma lógica de desdobramento: $|\operatorname{sen} x| > \frac{1}{2}$ significa $\operatorname{sen} x > \frac{1}{2}$ ou $\operatorname{sen} x < -\frac{1}{2}$, dois arcos por volta, o superior e o inferior. No gráfico, são os trechos da senoide fora da faixa horizontal entre $-\frac{1}{2}$ e $\frac{1}{2}$. Já $|\operatorname{sen} x| < \frac{1}{2}$ é a faixa interna, união de intervalos em torno dos zeros da função.

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM, inequações trigonométricas aparecem como perguntas de permanência: por quanto tempo a maré fica acima de certo nível, em que meses a temperatura média passa de um valor, durante que fração do ciclo a corrente supera um limiar. A modelagem entrega a senoide, e a resolução é a inequação fundamental com leitura de duração.

As pegadinhas: trocar o lado do intervalo, incluindo o arco errado do ciclo; fechar fronteira em desigualdade estrita ou abrir em não estrita; esquecer que a tangente exclui seus pontos de indefinição; e escrever o intervalo do cosseno atravessando a origem de forma confusa. Outra armadilha é responder com o intervalo de uma volta quando a pergunta pede a fração do período ou a duração em horas.

Também é comum a inequação vir com argumento múltiplo ou deslocado, como $\cos 2x > 0$ em $[0, 2\pi)$, que tem dois intervalos solução porque o argumento dá duas voltas. Resolver para o argumento e depois dividir os extremos, mantendo o cuidado com os períodos, é o procedimento seguro.

Questões contextualizadas costumam pedir o primeiro instante em que um nível é atingido ou superado, e não o conjunto completo. Nesse caso, resolve-se a inequação numa volta, identifica-se o extremo esquerdo do primeiro intervalo solução e converte-se o arco em tempo pela proporção com o período. Entregar o intervalo inteiro quando pediram o primeiro instante, ou o instante sem a conversão de unidade, são os dois desvios mais comuns nesse formato.

Inequações simultâneas, como $\operatorname{sen} x > 0$ e $\cos x > 0$ ao mesmo tempo, pedem a interseção dos conjuntos solução: o primeiro quadrante, $\left(0, \frac{\pi}{2}\right)$ numa volta. Resolver cada inequação separadamente e intersectar os intervalos, desenhando-os sobre o ciclo ou sobre a reta dos arcos, é o procedimento que evita misturar condições. Sistemas de inequações trigonométricas são, no fundo, sistemas de regiões do ciclo.

## 5. Exemplo Resolvido Passo a Passo

Resolva $\operatorname{sen} x \ge \frac{\sqrt{3}}{2}$ em $[0, 2\pi)$ e $\operatorname{tg} x < 1$ em $\left(-\frac{\pi}{2}, \frac{\pi}{2}\right)$.

Passo um: as fronteiras são os arcos de seno $\frac{\sqrt{3}}{2}$, isto é, $\frac{\pi}{3}$ e $\frac{2\pi}{3}$. Entre eles o seno é maior, atingindo $1$ em $\frac{\pi}{2}$; como a desigualdade é não estrita, as fronteiras entram: $\frac{\pi}{3} \le x \le \frac{2\pi}{3}$. O comprimento do intervalo é $\frac{\pi}{3}$, um sexto da volta completa.

Passo dois: no intervalo dado, a tangente é crescente e vale $1$ em $\frac{\pi}{4}$. Logo $\operatorname{tg} x < 1$ corresponde a $-\frac{\pi}{2} < x < \frac{\pi}{4}$, com o extremo esquerdo aberto porque a tangente não existe em $-\frac{\pi}{2}$ e o direito aberto pela desigualdade estrita. A monotonicidade da tangente em cada ramo é o que torna a leitura imediata.

## Pontos-chave

- Fronteiras vêm da equação associada; o ciclo ou o gráfico decide de que lado a desigualdade vale.
- $\operatorname{sen} x > \frac{1}{2}$ vale no arco superior, entre $\frac{\pi}{6}$ e $\frac{5\pi}{6}$, repetindo a cada $2\pi$.
- $\cos x > \frac{1}{2}$ vale no arco em torno do zero, entre $-\frac{\pi}{3}$ e $\frac{\pi}{3}$, repetindo a cada $2\pi$.
- Na tangente, os pontos de indefinição são sempre excluídos, qualquer que seja o sinal da inequação.
- Produtos e quocientes pedem quadro de sinais; zeros do denominador nunca entram na solução.

## Fontes

- IEZZI, Gelson. Fundamentos de Matemática Elementar, volume 3: Trigonometria. São Paulo: Atual.
- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
