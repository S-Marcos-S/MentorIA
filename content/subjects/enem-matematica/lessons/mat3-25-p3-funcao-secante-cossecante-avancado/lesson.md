# 25.3 - Função Secante e Cossecante (Avançado)

## 1. Intuição e Cenário Real

Inequações com secante e cossecante escondem uma armadilha algébrica: inverter uma desigualdade não é como inverter uma igualdade. De $\sec x > 2$ não se conclui diretamente $\cos x < \dfrac{1}{2}$ sem antes separar os sinais, porque a secante também é negativa num ramo inteiro, e valores negativos são automaticamente menores que $2$. Quem inverte sem pensar no sinal perde um ramo inteiro da solução, ou ganha um ramo que não deveria estar lá.

Nesta parte final do sexteto, resolvemos inequações com secante e cossecante ramo a ramo, tratamos domínios e imagens de compostas como $\sec(\operatorname{sen} x)$, e fazemos a contagem fina de soluções em intervalos com assíntotas, fundos e topos de ramo nas extremidades.

O gesto unificador continua o mesmo das aulas anteriores: voltar ao gráfico e ao ciclo, separar os ramos pelo sinal, resolver dentro de cada ramo e só então generalizar com o período. A álgebra vem depois da geometria, nunca antes dela.

![Ramos em U da secante e da cossecante com regiões acima e abaixo de valores de corte](images/funcao-secante-cossecante-avancado.svg)

## 2. Fundamentos Básicos

Para resolver $\sec x > 2$ em $[0, 2\pi)$, separe os ramos pelo sinal. No ramo superior, onde a secante é positiva, $\sec x > 2$ equivale a $0 < \cos x < \dfrac{1}{2}$, pois inverter desigualdade entre positivos inverte o sentido: isso ocorre em $\left(\dfrac{\pi}{3}, \dfrac{\pi}{2}\right) \cup \left(\dfrac{3\pi}{2}, \dfrac{5\pi}{3}\right)$, perto das assíntotas. No ramo inferior, a secante é negativa, logo nunca passa de $2$. A solução é a união dos dois intervalos junto às assíntotas, e não um intervalo central.

Já $\sec x < 2$ tem solução bem maior: todo o ramo inferior, onde a secante é negativa, mais a parte do ramo superior em que $1 \leq \sec x < 2$, isto é, $\cos x > \dfrac{1}{2}$. Em $[0, 2\pi)$, a solução é $\left[0, \dfrac{\pi}{3}\right) \cup \left(\dfrac{\pi}{2}, \dfrac{3\pi}{2}\right) \cup \left(\dfrac{5\pi}{3}, 2\pi\right)$, excluídas as assíntotas. Comparar as duas inequações mostra como o sinal do ramo decide a forma da resposta.

O mesmo cuidado vale para a cossecante: $\operatorname{cossec} x \geq 2$ exige seno positivo e pequeno, $0 < \operatorname{sen} x \leq \dfrac{1}{2}$, ocorrendo em $\left(0, \dfrac{\pi}{6}\right] \cup \left[\dfrac{5\pi}{6}, \pi\right)$ na primeira volta. E $\operatorname{cossec} x \leq -2$ exige seno negativo e pequeno em módulo, $-\dfrac{1}{2} \leq \operatorname{sen} x < 0$, nos trechos correspondentes dos quadrantes III e IV. Em todos os casos, a condição sobre a recíproca vira uma condição dupla sobre a função original: sinal certo e módulo pequeno.

A regra prática é: para $|k| > 1$, a condição $|\sec x| > |k|$ equivale a $0 < |\cos x| < \dfrac{1}{|k|}$, perto das assíntotas; e a condição sobre um lado só, como $\sec x > k$ com $k$ positivo, acrescenta a exigência de sinal positivo. Desenhar os U e traçar a reta horizontal do valor de corte, sombreando o que fica acima ou abaixo, continua sendo o procedimento que não falha, porque o gráfico já separou os ramos pelo sinal.

## 3. Aprofundamento Técnico e Mecanismos

Domínios compostos seguem o alcance do argumento interno. Para $f(x) = \sec(\operatorname{sen} x)$, o argumento varia entre $-1$ e $1$, nunca alcançando $\dfrac{\pi}{2}$, aproximadamente $1{,}57$; logo, o domínio é todo o $\mathbb{R}$. A imagem: como a secante é par e crescente em $[0,1]$, e o argumento cobre $[-1,1]$, a imagem é $[1, \sec 1]$, um intervalo limitado, sem assíntota alguma. A composta de nome assustador é uma função comportada, definida e limitada em toda a reta.

Já $g(x) = \operatorname{cossec}(2 \cdot \cos x)$ tem argumento variando entre $-2$ e $2$, alcançando $0$, onde a cossecante tem assíntota; portanto, o domínio exclui os arcos com $\cos x = 0$, e a imagem é $(-\infty, -1] \cup [1, \infty)$ inteira, pois perto desses pontos a função dispara para os dois infinitos e os fundos e topos dos ramos são atingidos quando o argumento vale $\dfrac{\pi}{2}$ ou $-\dfrac{\pi}{2}$, valores dentro do alcance. Comparar os dois exemplos reforça: quem decide é o alcance do argumento interno.

A contagem fina mistura fundos, topos e assíntotas. Quantas soluções tem $\sec x = 1$ em $[0, 4\pi]$? Os fundos dos ramos superiores ocorrem em $0$, $2\pi$ e $4\pi$: três soluções, incluindo as extremidades. E $\sec x = -1$ no mesmo intervalo ocorre em $\pi$ e $3\pi$: duas soluções. Já $\operatorname{cossec} x = 1$ em $[0, 4\pi]$ ocorre em $\dfrac{\pi}{2}$ e $\dfrac{5\pi}{2}$: duas soluções, uma por período, sem extremidade envolvida.

Também aparecem equações que combinam as identidades com substituição: $\sec^{2} x - 3 \cdot \sec x + 2 = 0$ vira, com $t = \sec x$, a equação $t^{2} - 3t + 2 = 0$, de raízes $t = 1$ e $t = 2$, ambas fora da faixa proibida, gerando as famílias $\cos x = 1$ e $\cos x = \dfrac{1}{2}$. Se uma raiz caísse entre $-1$ e $1$, ela seria descartada antes de voltar ao arco, do mesmo modo que raízes estranhas são descartadas em equações algébricas com restrição de domínio.

Um último refinamento é comparar secante e cossecante no mesmo intervalo: em $\left(0, \dfrac{\pi}{2}\right)$, a secante cresce de $1$ a $+\infty$ enquanto a cossecante decresce de $+\infty$ a $1$, cruzando-se em $\dfrac{\pi}{4}$, onde ambas valem $\sqrt{2}$. Antes do cruzamento, a cossecante é maior; depois, a secante é maior. Inequações entre as duas recíprocas leem-se por esse cruzamento, do mesmo modo que as inequações entre tangente e cotangente, sempre ramo a ramo e com atenção às assíntotas das bordas, que nunca entram na solução.

## 4. Como o ENEM Cobra e Pegadinhas

No nível avançado, caem inequações com secante e cossecante, domínios de compostas, contagens em intervalos fechados e equações quadráticas na secante ou na cossecante. O fio condutor é a faixa proibida e a separação dos ramos pelo sinal: quem domina esses dois fatos resolve a família inteira; quem inverte desigualdade no automático perde ramos inteiros.

As pegadinhas: inverter $\sec x > 2$ para $\cos x < \dfrac{1}{2}$ sem excluir o ramo negativo, ganhando intervalos errados; esquecer que a solução encosta nas assíntotas, que ficam de fora; aceitar raiz entre $-1$ e $1$ para a secante numa equação quadrática; e declarar assíntota numa composta cujo argumento interno nem alcança o ponto proibido.

Outra armadilha é a extremidade do intervalo na contagem: fundo de ramo na extremidade conta como solução, assíntota na extremidade não conta, e topo de ramo conta quando a equação pede o valor do topo. Conferir o que cada extremidade é, antes de contar, evita o erro de mais ou menos um que persegue todas as contagens trigonométricas.

## 5. Exemplo Resolvido Passo a Passo

Resolva a inequação $\operatorname{cossec} x \geq 2$ no intervalo $[0, 2\pi)$ e determine o domínio e a imagem de $f(x) = \sec(\operatorname{sen} x)$.

Passo um: $\operatorname{cossec} x \geq 2$ exige, primeiro, cossecante positiva, logo seno positivo, quadrantes I e II; e, invertendo entre positivos, $\operatorname{sen} x \leq \dfrac{1}{2}$. Juntando as condições, $0 < \operatorname{sen} x \leq \dfrac{1}{2}$, o que em $[0, 2\pi)$ ocorre em $\left(0, \dfrac{\pi}{6}\right] \cup \left[\dfrac{5\pi}{6}, \pi\right)$. As extremidades $0$ e $\pi$ ficam de fora, pois ali a cossecante nem existe; já $\dfrac{\pi}{6}$ e $\dfrac{5\pi}{6}$ entram, pois neles a cossecante vale exatamente $2$.

Passo dois: em $f(x) = \sec(\operatorname{sen} x)$, o argumento varia entre $-1$ e $1$ e nunca alcança $\dfrac{\pi}{2}$, aproximadamente $1{,}57$, nem $-\dfrac{\pi}{2}$; logo, o domínio é todo o $\mathbb{R}$. Como a secante é par e crescente em $[0,1]$, a imagem é $[1, \sec 1]$. A função é limitada e sem assíntotas, apesar de a secante, sozinha, disparar para o infinito: o argumento interno simplesmente nunca chega perto do ponto proibido.

## Pontos-chave

- Inverter inequação com secante ou cossecante exige separar os ramos pelo sinal antes de inverter.
- $\sec x > k$, com $k$ positivo, ocorre perto das assíntotas, no ramo positivo, com $0 < \cos x < \dfrac{1}{k}$.
- Em compostas, o alcance do argumento interno decide domínio e imagem; sem alcançar a assíntota, não há exclusão.
- Raízes entre $-1$ e $1$ para secante ou cossecante são descartadas: estão na faixa proibida.
- Na contagem, fundo e topo de ramo nas extremidades contam; assíntota na extremidade não conta.

## Fontes

- DOLCE, Osvaldo; POMPEO, José Nicolau. Fundamentos de Matemática Elementar, volume 3: Trigonometria. São Paulo: Atual.
- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson. Fundamentos de Matemática Elementar, volume 3: Trigonometria. São Paulo: Atual.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
