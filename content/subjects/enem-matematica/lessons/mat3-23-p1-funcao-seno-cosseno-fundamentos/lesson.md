# 23.1 - Função Seno e Cosseno (Fundamentos)

## 1. Intuição e Cenário Real

Uma roda-gigante gira sem parar: a altura de uma cabine sobe, atinge o topo, desce até o ponto mais baixo e volta a subir, repetindo o mesmo movimento a cada volta. A maré faz o mesmo com o nível do mar, e o som faz o mesmo com a pressão do ar milhares de vezes por segundo. Fenômenos que se repetem em ciclos pedem funções que também se repetem, e as **funções seno e cosseno** são o modelo básico de toda essa repetição.

Até aqui, seno e cosseno eram razões num triângulo retângulo, válidas apenas para ângulos agudos. O salto desta aula é tratá-los como **funções de variável real**: a entrada é um número real $x$, interpretado como arco em radianos no ciclo trigonométrico, e a saída é a coordenada do ponto correspondente. Com isso, seno e cosseno passam a aceitar ângulos obtusos, negativos e maiores que uma volta, e ganham gráfico, domínio, imagem e período.

Nesta parte construímos as duas funções a partir do ciclo, lemos seus gráficos ponto a ponto, organizamos sinais por quadrante, paridade e valores notáveis, e fechamos com a relação fundamental que amarra as duas. É a base sobre a qual, nas próximas partes, montaremos amplitude, fase e modelagem de fenômenos reais.

![Gráficos das funções seno e cosseno, ondas defasadas de um quarto de período](images/funcao-seno-cosseno-fundamentos.svg)

## 2. Fundamentos Básicos

O **ciclo trigonométrico** é a circunferência de raio $1$ centrada na origem. Dado um número real $x$, percorremos sobre ela um arco de comprimento $|x|$, no sentido anti-horário se $x$ é positivo e no horário se é negativo, a partir do ponto $(1,0)$. Chegamos a um ponto $P$ cujas coordenadas definem as duas funções: $P = (\cos x, \operatorname{sen} x)$. Ou seja, o **cosseno é a abscissa** e o **seno é a ordenada** do ponto do ciclo, e essa única frase resolve sinais, valores e gráficos.

Como o ponto $P$ está sobre a circunferência de raio $1$, suas coordenadas nunca passam de $1$ em módulo. Logo, o domínio das duas funções é todo o conjunto dos reais, $D = \mathbb{R}$, e a imagem é o intervalo $[-1,1]$: vale $-1 \leq \operatorname{sen} x \leq 1$ e $-1 \leq \cos x \leq 1$ para todo $x$. Nenhum valor fora desse intervalo é atingido, fato que decide de imediato equações como $\operatorname{sen} x = 2$, que não têm solução.

Depois de uma volta completa, o ponto retorna ao mesmo lugar, e os valores se repetem. Por isso seno e cosseno são **funções periódicas** de período $2\pi$: $\operatorname{sen}(x + 2\pi) = \operatorname{sen} x$ e $\cos(x + 2\pi) = \cos x$ para todo $x$, e $2\pi$ é o menor deslocamento positivo com essa propriedade. Arcos que diferem por múltiplos inteiros de $2\pi$ são **côngruos** e têm o mesmo seno e o mesmo cosseno, o que permite reduzir qualquer arco grande à primeira volta.

O gráfico do seno, a **senóide**, parte da origem, sobe até o máximo $1$ em $x = \dfrac{\pi}{2}$, volta a zero em $x = \pi$, desce ao mínimo $-1$ em $x = \dfrac{3\pi}{2}$ e retorna a zero em $x = 2\pi$, repetindo a onda para os dois lados. O gráfico do cosseno, a **cossenóide**, tem exatamente a mesma forma, mas começa no máximo: vale $1$ em $x = 0$, zero em $\dfrac{\pi}{2}$, mínimo $-1$ em $\pi$, zero em $\dfrac{3\pi}{2}$ e volta a $1$ em $2\pi$. Os cinco pontos de quarto em quarto de período bastam para esboçar qualquer uma das ondas.

Os sinais leem-se no ciclo: o seno é positivo nos quadrantes I e II, a metade de cima, e negativo nos quadrantes III e IV; o cosseno é positivo nos quadrantes I e IV, a metade da direita, e negativo nos quadrantes II e III. Quanto à paridade, o seno é **função ímpar**, $\operatorname{sen}(-x) = -\operatorname{sen} x$, com gráfico simétrico em relação à origem, e o cosseno é **função par**, $\cos(-x) = \cos x$, com gráfico simétrico em relação ao eixo vertical. Trocar o sinal do arco espelha o ponto no eixo horizontal: a ordenada troca de sinal, a abscissa não.

## 3. Aprofundamento Técnico e Mecanismos

A relação entre as duas ondas é um deslocamento: o cosseno está adiantado de um quarto de período em relação ao seno, o que se escreve $\cos x = \operatorname{sen}\left(x + \dfrac{\pi}{2}\right)$ e, no sentido inverso, $\operatorname{sen} x = \cos\left(x - \dfrac{\pi}{2}\right)$. Geometricamente, girar o ponto de um quarto de volta troca as coordenadas com um sinal, e é daí que nascem as relações de arcos complementares: $\operatorname{sen}\left(\dfrac{\pi}{2} - x\right) = \cos x$ e $\cos\left(\dfrac{\pi}{2} - x\right) = \operatorname{sen} x$.

Os **valores notáveis** devem estar na ponta da língua. Em $0$, $\dfrac{\pi}{6}$, $\dfrac{\pi}{4}$, $\dfrac{\pi}{3}$ e $\dfrac{\pi}{2}$, o seno vale $0$, $\dfrac{1}{2}$, $\dfrac{\sqrt{2}}{2}$, $\dfrac{\sqrt{3}}{2}$ e $1$, enquanto o cosseno vale $1$, $\dfrac{\sqrt{3}}{2}$, $\dfrac{\sqrt{2}}{2}$, $\dfrac{1}{2}$ e $0$, na ordem inversa. Nos demais quadrantes, os módulos se repetem com os sinais do quadrante: por exemplo, $\operatorname{sen}\dfrac{5\pi}{6} = \dfrac{1}{2}$ e $\cos\dfrac{5\pi}{6} = -\dfrac{\sqrt{3}}{2}$, pois o arco de $150$ graus é o suplementar de $30$ graus.

A **relação fundamental da trigonometria**, $\operatorname{sen}^{2} x + \cos^{2} x = 1$, é o teorema de Pitágoras aplicado ao ponto do ciclo: as coordenadas ao quadrado somam o raio ao quadrado. Dela sai o valor de uma função a partir da outra, a menos do sinal, que o quadrante decide. Se $\operatorname{sen} x = \dfrac{3}{5}$ com $x$ no quadrante II, então $\cos^{2} x = 1 - \dfrac{9}{25} = \dfrac{16}{25}$ e $\cos x = -\dfrac{4}{5}$, negativo porque no quadrante II a abscissa é negativa. Esquecer de escolher o sinal pelo quadrante é o erro clássico desse tipo de conta.

Reduzir arcos é a técnica que amarra tudo: para calcular seno ou cosseno de um arco qualquer, primeiro retire as voltas completas, dividindo por $2\pi$, e depois localize o arco restante no ciclo, usando simetrias para voltar ao primeiro quadrante. Assim, $\operatorname{sen}\dfrac{25\pi}{6}$ reduz-se retirando duas voltas, $4\pi = \dfrac{24\pi}{6}$, restando $\operatorname{sen}\dfrac{\pi}{6} = \dfrac{1}{2}$. Para arcos negativos, use a paridade antes de reduzir: $\cos\left(-\dfrac{7\pi}{3}\right) = \cos\dfrac{7\pi}{3} = \cos\dfrac{\pi}{3} = \dfrac{1}{2}$.

## 4. Como o ENEM Cobra e Pegadinhas

No ENEM, seno e cosseno como funções aparecem em gráficos de fenômenos periódicos, em rodas-gigantes, marés, temperatura ao longo do dia e em questões de ciclo trigonométrico com sinais e redução de arcos. Nesta parte, o essencial é reconhecer a onda, saber onde estão máximo, mínimo e zeros, e não confundir o ponto de partida das duas funções: o seno nasce do zero subindo, o cosseno nasce do máximo descendo.

As pegadinhas mais frequentes são três. Primeira: tratar período como $360$ quando o eixo está em radianos, ou como $2\pi$ quando o problema mede o tempo em horas; período é sempre o comprimento de um ciclo completo na unidade do eixo horizontal. Segunda: afirmar que seno e cosseno atingem valores maiores que $1$ em módulo, aceitando soluções impossíveis para equações. Terceira: trocar os sinais dos quadrantes, em especial o cosseno no quadrante II e o seno no quadrante IV.

Outra armadilha é a leitura de gráfico com escala: o máximo da onda pode estar marcado como $3$ no eixo vertical por causa de uma amplitude aplicada, e o aluno conclui que o seno vale $3$. O seno puro nunca passa de $1$; se o gráfico passa, há um coeficiente multiplicando, assunto da próxima parte. Do mesmo modo, zeros espaçados de $\pi$ em $\pi$ no seno não significam período $\pi$: o período é a distância entre dois pontos correspondentes do ciclo, como dois máximos vizinhos, e vale $2\pi$.

## 5. Exemplo Resolvido Passo a Passo

Calcule $\operatorname{sen}\dfrac{13\pi}{6}$, $\cos\left(-\dfrac{5\pi}{4}\right)$ e determine o sinal de $\operatorname{sen} 200^{\circ}$ e de $\cos 200^{\circ}$, justificando cada passo pelo ciclo trigonométrico.

Passo um: $\dfrac{13\pi}{6}$ passa de uma volta por $\dfrac{\pi}{6}$, pois $2\pi = \dfrac{12\pi}{6}$. Retirando a volta, $\operatorname{sen}\dfrac{13\pi}{6} = \operatorname{sen}\dfrac{\pi}{6} = \dfrac{1}{2}$. Passo dois: pela paridade do cosseno, $\cos\left(-\dfrac{5\pi}{4}\right) = \cos\dfrac{5\pi}{4}$. O arco $\dfrac{5\pi}{4}$ está no quadrante III, é $\pi + \dfrac{\pi}{4}$, e seu cosseno é o oposto do cosseno de $\dfrac{\pi}{4}$: $\cos\dfrac{5\pi}{4} = -\dfrac{\sqrt{2}}{2}$.

Passo três: $200$ graus está no quadrante III, entre $180$ e $270$ graus, onde o ponto do ciclo tem abscissa e ordenada negativas. Logo, $\operatorname{sen} 200^{\circ}$ é negativo e $\cos 200^{\circ}$ também é negativo. O roteiro foi sempre o mesmo: retirar voltas, localizar o quadrante, usar simetria e sinal. Quem domina esse roteiro calcula qualquer arco notável sem decorar tabela estendida.

## Pontos-chave

- No ciclo de raio $1$, o ponto do arco $x$ é $(\cos x, \operatorname{sen} x)$: cosseno é abscissa, seno é ordenada.
- Domínio de seno e cosseno é $\mathbb{R}$; imagem é $[-1,1]$; período das duas é $2\pi$.
- A senóide parte de zero e sobe; a cossenóide parte do máximo $1$ e desce; são a mesma onda defasada de $\dfrac{\pi}{2}$.
- Seno é ímpar e positivo nos quadrantes I e II; cosseno é par e positivo nos quadrantes I e IV.
- Vale $\operatorname{sen}^{2} x + \cos^{2} x = 1$, e o sinal ao extrair a raiz é decidido pelo quadrante.

## Fontes

- DOLCE, Osvaldo; POMPEO, José Nicolau. Fundamentos de Matemática Elementar, volume 3: Trigonometria. São Paulo: Atual.
- DANTE, Luiz Roberto. Matemática: Contexto e Aplicações. São Paulo: Ática.
- IEZZI, Gelson. Fundamentos de Matemática Elementar, volume 3: Trigonometria. São Paulo: Atual.
- INEP. Matriz de Referência do ENEM: Matemática e suas Tecnologias. Brasília: INEP.
- BRASIL. Base Nacional Comum Curricular (BNCC). Brasília: MEC, 2018.
