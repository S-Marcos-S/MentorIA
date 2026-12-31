# 22.2 - Arcos e Ciclo Trigonométrico (Aprofundamento)

## 1. Intuição e Cenário Real

Imagine um ponto girando no ciclo trigonométrico como a cabine de uma roda-gigante vista de frente: sua altura sobe e desce, sua posição horizontal vai e volta. Essas duas coordenadas, lidas a cada instante, são exatamente o seno e o cosseno do ângulo girado. É por isso que seno e cosseno descrevem marés, som, corrente alternada e qualquer fenômeno que oscila: eles são as sombras horizontal e vertical de um giro uniforme, projetadas nos eixos.

No triângulo retângulo, seno e cosseno eram razões positivas entre lados. No ciclo, eles viram **coordenadas com sinal**: no segundo quadrante, o cosseno é negativo porque o ponto está à esquerda da origem; no terceiro, seno e cosseno são ambos negativos. Entender o sinal como posição, e não como regra decorada, é o que permite calcular $\sen 210^{\circ}$ ou $\cos 300^{\circ}$ sem tabela e sem medo, apenas localizando o ponto e espelhando para o primeiro quadrante.

Nesta parte definimos seno, cosseno e tangente de qualquer arco no ciclo, mapeamos os sinais por quadrante, aprendemos a **redução ao primeiro quadrante** para os ângulos notáveis em qualquer posição, e registramos as simetrias e os períodos que organizam o comportamento dessas razões. É a ponte entre a geometria do ciclo e as funções trigonométricas que vêm a seguir no currículo.

![Diagrama do ciclo trigonométrico unitário com o ponto P de coordenadas cosseno e seno de θ](images/arcos-ciclo-trigonometrico-aprofundamento.svg)

## 2. Fundamentos Básicos

Para um arco $\theta$ com extremidade $P$ no ciclo trigonométrico, define-se $P=(\cos\theta,\sen\theta)$: o **cosseno** é a abscissa do ponto e o **seno** é a ordenada. Para ângulo agudo, isso coincide com as razões do triângulo retângulo de hipotenusa $1$ formado pelas projeções de $P$ nos eixos. Como $P$ está sobre a circunferência de raio $1$, vale $\cos^{2}\theta+\sen^{2}\theta=1$ para todo $\theta$, e seno e cosseno ficam sempre entre $-1$ e $1$, atingindo os extremos nos pontos dos eixos.

Os **sinais** seguem as coordenadas. No primeiro quadrante, seno e cosseno são positivos. No segundo, o ponto está acima e à esquerda: seno positivo, cosseno negativo. No terceiro, abaixo e à esquerda: ambos negativos. No quarto, abaixo e à direita: seno negativo, cosseno positivo. A tangente, definida por $\operatorname{tg}\theta=\dfrac{\sen\theta}{\cos\theta}$ quando $\cos\theta\neq 0$, é positiva onde seno e cosseno têm o mesmo sinal, primeiro e terceiro quadrantes, e negativa no segundo e no quarto.

A tangente também tem leitura geométrica: é a ordenada do ponto em que a reta $OP$ encontra a reta vertical $x=1$, tangente ao ciclo em $(1,0)$, o chamado eixo das tangentes. Quando $\theta=\dfrac{\pi}{2}$ ou $\theta=\dfrac{3\pi}{2}$, a reta $OP$ é vertical e paralela ao eixo das tangentes: não há encontro, e a tangente **não existe** nesses arcos. Perto deles, a tangente cresce sem limite em módulo, comportamento que o gráfico da função tangente mostrará com assíntotas verticais.

Os valores nos pontos dos eixos fecham o mapa básico: $\sen 0=0$ e $\cos 0=1$; $\sen\dfrac{\pi}{2}=1$ e $\cos\dfrac{\pi}{2}=0$; $\sen\pi=0$ e $\cos\pi=-1$; $\sen\dfrac{3\pi}{2}=-1$ e $\cos\dfrac{3\pi}{2}=0$. A tangente vale $0$ em $0$ e em $\pi$, e não existe em $\dfrac{\pi}{2}$ e $\dfrac{3\pi}{2}$. Esses oito valores, lidos direto das coordenadas, são a âncora de qualquer cálculo no ciclo.

## 3. Aprofundamento Técnico e Mecanismos

A **redução ao primeiro quadrante** calcula seno, cosseno e tangente de ângulos notáveis fora do primeiro quadrante por espelhamento. No segundo quadrante, $\sen(180^{\circ}-\theta)=\sen\theta$ e $\cos(180^{\circ}-\theta)=-\cos\theta$: a altura é a mesma do ângulo suplementar, a abscissa troca de sinal. No terceiro, $\sen(180^{\circ}+\theta)=-\sen\theta$ e $\cos(180^{\circ}+\theta)=-\cos\theta$, o ponto diametralmente oposto. No quarto, $\sen(360^{\circ}-\theta)=-\sen\theta$ e $\cos(360^{\circ}-\theta)=\cos\theta$, o espelho em relação ao eixo horizontal. Em radianos, trocam-se $180^{\circ}$ por $\pi$ e $360^{\circ}$ por $2\pi$.

Com a redução, a tabela dos notáveis cobre o ciclo inteiro: $\sen 150^{\circ}=\sen 30^{\circ}=\dfrac{1}{2}$ e $\cos 150^{\circ}=-\cos 30^{\circ}=-\dfrac{\sqrt{3}}{2}$; $\sen 225^{\circ}=-\sen 45^{\circ}=-\dfrac{\sqrt{2}}{2}$ e $\operatorname{tg}225^{\circ}=1$; $\cos 300^{\circ}=\cos 60^{\circ}=\dfrac{1}{2}$ e $\sen 300^{\circ}=-\dfrac{\sqrt{3}}{2}$. O procedimento é sempre o mesmo: localizar o quadrante, achar o ângulo de referência no primeiro quadrante, aplicar o valor conhecido e corrigir o sinal pelo quadrante. Três passos, nenhum valor novo para decorar.

As **simetrias** do ciclo geram as identidades de arcos opostos e suplementares: $\sen(-\theta)=-\sen\theta$, porque o espelho horizontal troca o sinal da ordenada; $\cos(-\theta)=\cos\theta$, porque a abscissa se mantém; $\operatorname{tg}(-\theta)=-\operatorname{tg}\theta$. Seno é função ímpar, cosseno é função par, linguagem que as funções trigonométricas vão formalizar. Também valem $\sen(\pi-\theta)=\sen\theta$ e $\cos(\pi-\theta)=-\cos\theta$, já vistas na redução, e $\sen(\pi+\theta)=-\sen\theta$ com $\cos(\pi+\theta)=-\cos\theta$.

A **periodicidade** resume o comportamento: seno e cosseno repetem os valores a cada volta completa, $\sen(\theta+2\pi)=\sen\theta$ e $\cos(\theta+2\pi)=\cos\theta$, período $2\pi$. A tangente repete a cada meia-volta, $\operatorname{tg}(\theta+\pi)=\operatorname{tg}\theta$, período $\pi$, porque pontos diametralmente opostos estão sobre a mesma reta $OP$ e encontram o eixo das tangentes no mesmo lugar. É por isso que $\operatorname{tg}45^{\circ}=\operatorname{tg}225^{\circ}=1$, embora seno e cosseno tenham trocado de sinal entre os dois arcos.

Um mecanismo que amarra sinais, redução e periodicidade é a **leitura do ponto em movimento**: ao percorrer o ciclo no sentido positivo, o seno cresce de $0$ a $1$ no primeiro quadrante, decresce de $1$ a $0$ no segundo, continua decrescendo até $-1$ no terceiro e volta a crescer até $0$ no quarto, enquanto o cosseno faz o caminho complementar, de $1$ a $-1$ na metade superior e de $-1$ a $1$ na inferior. Quem enxerga esse movimento prevê, sem conta, que $\sen 100^{\circ}$ é um pouco menor que $1$ e positivo, que $\cos 100^{\circ}$ é pequeno e negativo, e que $\sen 200^{\circ}$ e $\cos 200^{\circ}$ são ambos negativos, com o seno mais próximo de zero que o cosseno. Estimativas desse tipo, feitas antes do cálculo exato, são a melhor defesa contra alternativas que trocam sinal, quadrante ou função: a alternativa certa precisa concordar com o movimento do ponto, e as erradas quase nunca concordam.

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM, esta camada aparece em valores de seno e cosseno de ângulos fora do primeiro quadrante, sinais, comparações entre valores trigonométricos e leitura de fenômenos periódicos, como altura de maré e posição de cabine de roda-gigante ao longo do tempo. A questão pode dar o ângulo em radianos, como $\dfrac{5\pi}{6}$, e esperar a conversão ou a localização direta no ciclo: $\dfrac{5\pi}{6}$ está no segundo quadrante, a $\dfrac{\pi}{6}$ do eixo vertical, e seu seno é $\dfrac{1}{2}$.

Pegadinhas: esquecer o sinal ao reduzir ao primeiro quadrante, entregando $\cos 150^{\circ}$ positivo; trocar seno e cosseno na leitura das coordenadas, pois o cosseno é a abscissa e o seno é a ordenada; afirmar que a tangente de $\dfrac{\pi}{2}$ é zero, quando ela não existe; e supor que seno maior significa ângulo maior fora do primeiro quadrante, ignorando que o seno cresce até $\dfrac{\pi}{2}$ e depois decresce. Comparação de senos exige localizar os pontos, não só os ângulos.

Outra armadilha é reduzir para o ângulo errado: o ângulo de referência de $210^{\circ}$ é $30^{\circ}$, medido a partir do eixo horizontal, e não $60^{\circ}$ a partir do vertical, embora as duas leituras existam e se complementem. Misturar as referências troca seno e cosseno no resultado. O desenho do ponto no ciclo, com suas projeções, resolve a dúvida em segundos e é o antídoto padrão contra todas essas trocas.

## 5. Exemplo Resolvido Passo a Passo

Calcule $\sen 240^{\circ}$, $\cos 240^{\circ}$ e $\operatorname{tg}240^{\circ}$. Passo um: localizar o arco. $240^{\circ}$ está entre $180^{\circ}$ e $270^{\circ}$, no terceiro quadrante, onde seno e cosseno são negativos e a tangente é positiva. Passo dois: achar o ângulo de referência no primeiro quadrante: $240^{\circ}-180^{\circ}=60^{\circ}$. Os módulos são os valores de $60^{\circ}$: $\sen 60^{\circ}=\dfrac{\sqrt{3}}{2}$, $\cos 60^{\circ}=\dfrac{1}{2}$ e $\operatorname{tg}60^{\circ}=\sqrt{3}$.

Passo três: aplicar os sinais do terceiro quadrante. $\sen 240^{\circ}=-\dfrac{\sqrt{3}}{2}$, $\cos 240^{\circ}=-\dfrac{1}{2}$ e $\operatorname{tg}240^{\circ}=\dfrac{\sen 240^{\circ}}{\cos 240^{\circ}}=\sqrt{3}$, positiva como previsto. Em radianos, o mesmo arco é $\dfrac{4\pi}{3}$, e as fórmulas de redução $\sen(\pi+\theta)=-\sen\theta$ e $\cos(\pi+\theta)=-\cos\theta$ com $\theta=\dfrac{\pi}{3}$ entregam os mesmos valores sem passar pelos graus.

Conferência: o ponto $P=\left(-\dfrac{1}{2},-\dfrac{\sqrt{3}}{2}\right)$ satisfaz $\cos^{2}\theta+\sen^{2}\theta=\dfrac{1}{4}+\dfrac{3}{4}=1$, como todo ponto do ciclo deve satisfazer, e está no terceiro quadrante, à esquerda e abaixo da origem. Essa verificação em duas linhas, relação fundamental mais quadrante, pega praticamente qualquer erro de sinal ou de troca entre seno e cosseno antes da entrega.

## Pontos-chave

- $P=(\cos\theta,\sen\theta)$: cosseno é a abscissa, seno é a ordenada do ponto no ciclo.
- Sinais: seno positivo no $1^{\circ}$ e $2^{\circ}$ quadrantes; cosseno positivo no $1^{\circ}$ e $4^{\circ}$; tangente positiva no $1^{\circ}$ e $3^{\circ}$.
- $\operatorname{tg}\theta=\dfrac{\sen\theta}{\cos\theta}$, inexistente em $\dfrac{\pi}{2}$ e $\dfrac{3\pi}{2}$.
- Redução ao $1^{\circ}$ quadrante: valor do ângulo de referência com o sinal do quadrante.
- $\sen(-\theta)=-\sen\theta$ e $\cos(-\theta)=\cos\theta$: seno ímpar, cosseno par.
- Períodos: seno e cosseno, $2\pi$; tangente, $\pi$, por pontos diametralmente opostos.

## Fontes

- IEZZI, Gelson. Fundamentos de Matemática Elementar, volume 3: Trigonometria. São Paulo: Atual.
- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
