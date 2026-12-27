# 14 - Logaritmo

## 1. Intuição e Cenário Real

Imagine uma cultura de bactérias que **dobra de tamanho a cada hora**. Se ela começa com mil bactérias, depois de uma hora são duas mil, depois de duas horas são quatro mil, depois de três horas são oito mil. A pergunta direta é fácil: dado o tempo, quantas bactérias existem? A pergunta inversa é mais interessante: quanto tempo leva para a cultura chegar a sessenta e quatro mil bactérias? Como 64 é 2 elevado à sexta potência, a resposta é seis horas. Encontrar esse **expoente desconhecido** é exatamente o trabalho do **logaritmo**.

O mesmo raciocínio aparece quando um investimento cresce a juros compostos e queremos saber em quanto tempo o capital dobra, quando um terremoto é medido na **escala Richter** e quando a acidez de uma solução é expressa pelo **pH**. Nessas situações, a grandeza varia de forma multiplicativa, em ordens de grandeza, e o logaritmo transforma essa variação em uma escala manejável.

Por isso, o logaritmo não é um símbolo decorativo: ele é a **operação inversa da exponenciação**. Quem domina essa inversão resolve equações exponenciais, interpreta gráficos de crescimento e lê escalas científicas sem decorar fórmulas isoladas.

## 2. Definição, Condições de Existência e Casos Especiais

Dados dois números reais positivos **a** e **b**, com **a diferente de 1**, o **logaritmo de b na base a** é o número real **x** tal que **a elevado a x é igual a b**. Em símbolos, logₐ b = x se, e somente se, aˣ = b. Nessa escrita, **a** é a **base**, **b** é o **logaritmando** e **x** é o próprio **logaritmo**, isto é, o expoente procurado.

As **condições de existência** são duas: a base deve ser **positiva e diferente de 1**, e o logaritmando deve ser **positivo**. A base não pode ser 1 porque 1 elevado a qualquer expoente continua sendo 1, o que não permitiria alcançar outros valores nem definir um expoente único. O logaritmando não pode ser zero nem negativo porque uma potência de base positiva é sempre positiva.

Alguns exemplos fixam a ideia. Como 2³ = 8, temos log₂ 8 = 3. Como 3² = 9, temos log₃ 9 = 2. Como 10⁻² = 0,01, temos log₁₀ 0,01 = −2. Já log₂ (1/16) = −4, porque 2⁻⁴ = 1/16.

Quando a base é omitida, ela vale **10**: escrever log 100 significa log₁₀ 100, e esses são os **logaritmos decimais**. Logaritmos de **base 2** são chamados de **binários**. Há ainda a base **e**, número irracional aproximadamente igual a 2,718, cujo logaritmo é chamado de **natural** e denotado por ln; assim, ln e = 1 e ln 1 = 0.

Quatro consequências da definição resolvem grande parte dos exercícios. Primeira: **logₐ 1 = 0**, porque a⁰ = 1. Segunda: **logₐ a = 1**, porque a¹ = a. Terceira: **logₐ aᵐ = m**, porque o expoente que reproduz aᵐ é o próprio m. Quarta: **a elevado a logₐ b é igual a b**, pois logₐ b é, por definição, o expoente que aplicado à base a produz b. Além disso, se dois logaritmos de mesma base são iguais, seus **logaritmandos são iguais**: de logₐ b = logₐ c conclui-se b = c, fato muito usado em equações. O **cologaritmo** de b na base a é o **oposto** do logaritmo de b na base a, ou seja, cologₐ b = −logₐ b = logₐ (1/b).

## 3. Propriedades Operatórias e Mudança de Base

As propriedades operatórias existem porque o logaritmo é um expoente, e expoentes têm regras próprias. Para base válida a e logaritmandos positivos u e v, valem três propriedades centrais. O **logaritmo do produto** é a **soma** dos logaritmos: logₐ (u × v) = logₐ u + logₐ v. O **logaritmo do quociente** é a **diferença** dos logaritmos: logₐ (u/v) = logₐ u − logₐ v. O **logaritmo da potência** é o **produto do expoente pelo logaritmo da base da potência**: logₐ (uᵐ) = m × logₐ u. Como raiz é potência de expoente fracionário, a mesma regra dá logₐ (raiz quadrada de u) = (1/2) × logₐ u.

Um exemplo clássico usa os valores aproximados log 2 ≈ 0,301 e log 3 ≈ 0,477. Com eles, log 6 = log (2 × 3) = 0,301 + 0,477 = 0,778. Também log 12 = log (2² × 3) = 2 × 0,301 + 0,477 = 1,079. E log 5 pode ser obtido sem tabela nova: como 5 = 10/2, log 5 = log 10 − log 2 = 1 − 0,301 = 0,699.

É igualmente importante saber o que **não** é propriedade. Não existe regra para logₐ (u + v): o logaritmo de uma soma não se separa em soma de logaritmos. Também não vale logₐ (u × v) = logₐ u × logₐ v, nem logₐ (uᵐ) = (logₐ u)ᵐ.

A **mudança de base** permite reescrever um logaritmo em outra base qualquer: logₐ b = log꜀ b / log꜀ a, para c positivo e diferente de 1. Por exemplo, log₂ 10 = log 10 / log 2 ≈ 1 / 0,301 ≈ 3,32, o que faz sentido, pois 2³ = 8 e 2 elevado a 3,32 fica perto de 10. Um caso particular elegante é a reciprocidade: logₐ b × log_b a = 1, porque cada fator é o inverso do outro pela fórmula da mudança de base.

## 4. Função Logarítmica e seu Gráfico

A **função logarítmica** de base a é definida por **f(x) = logₐ x**, com a positivo e diferente de 1. Seu **domínio** é o conjunto dos reais **maiores que zero**, e sua **imagem** é o conjunto de **todos os números reais**. Ela é a **inversa da função exponencial** de mesma base: enquanto a exponencial transforma expoente em potência, a logarítmica transforma potência de volta em expoente.

![Gráfico da função logarítmica de base 2 e de base um meio](images/grafico-funcao-logaritmica.webp)

O comportamento depende da base. Se **a é maior que 1**, a função é **crescente**: valores maiores de x produzem logaritmos maiores, como em log₂ 2 = 1, log₂ 4 = 2 e log₂ 8 = 3. Se **a está entre 0 e 1**, a função é **decrescente**: por exemplo, log de 2 na base 1/2 vale −1, e log de 4 na base 1/2 vale −2. Nos dois casos, o gráfico passa pelo ponto **(1, 0)**, porque logₐ 1 = 0, e pelo ponto **(a, 1)**, porque logₐ a = 1. A reta x = 0, o eixo vertical, é uma **assíntota**: quando x se aproxima de zero pela direita, o logaritmo de base maior que 1 mergulha para valores muito negativos, sem nunca tocar o eixo.

Essa leitura gráfica resolve desigualdades. Para base maior que 1, logₐ x maior que logₐ y equivale a x maior que y, mantida a condição de x e y positivos. Para base entre 0 e 1, a desigualdade se inverte: logₐ x maior que logₐ y equivale a x menor que y. Em equações, o procedimento seguro é sempre o mesmo: primeiro registrar as condições de existência, depois igualar logaritmandos ou converter para a forma exponencial, e por fim conferir se as soluções respeitam o domínio.

## 5. Aplicações: pH, Richter e Juros Compostos

Na Química, o **pH** de uma solução é definido por **pH = −log [H⁺]**, em que [H⁺] é a concentração de íons hidrogênio em mol por litro e o logaritmo é decimal. Se a concentração é 10⁻⁴ mol/L, o pH é 4. Se a concentração é 2 × 10⁻⁴ mol/L, o pH é −log (2 × 10⁻⁴) = −(log 2 − 4) = 4 − 0,301 ≈ 3,70. Repare no efeito da escala: multiplicar a concentração por 10 diminui o pH em exatamente 1 unidade. Assim, uma solução de pH 3 é **dez vezes** mais ácida que uma de pH 4, e cem vezes mais ácida que uma de pH 5.

Na Geofísica, a **magnitude** de um terremoto na escala Richter é calculada por um logaritmo decimal da amplitude registrada, comparada a uma amplitude de referência. Como a escala é logarítmica, um aumento de **1 unidade** na magnitude corresponde a amplitude **10 vezes maior**. Um terremoto de magnitude 7,5, comparado a um de magnitude 6,0, tem amplitude 10 elevado a 1,5, ou seja, aproximadamente **31,6 vezes** maior.

Nos **juros compostos**, o montante após t períodos é M = C × (1 + i)ᵗ, com capital C e taxa i por período. Para descobrir o tempo necessário para dobrar o capital a 10 por cento ao ano, resolvemos (1,10)ᵗ = 2. Aplicando logaritmo decimal dos dois lados, t × log 1,10 = log 2, logo t = log 2 / log 1,10 ≈ 0,301 / 0,0414 ≈ 7,27 anos. Ou seja, o capital dobra entre o sétimo e o oitavo ano, o que se confirma calculando 1,10⁷ ≈ 1,95 e 1,10⁸ ≈ 2,14. O mesmo método estima o tempo de duplicação de populações, o decaimento de substâncias radioativas e o crescimento de seguidores em redes sociais: sempre que a incógnita está no expoente, o logaritmo é a ferramenta que a traz para o chão.

## Pontos-chave

- **Definição**: logₐ b = x se, e somente se, aˣ = b; o logaritmo é o expoente procurado.
- **Existência**: base positiva e diferente de 1; logaritmando positivo.
- **Bases especiais**: base omitida vale 10 (decimal), base 2 é binário e base e é o logaritmo natural.
- **Casos imediatos**: logₐ 1 = 0, logₐ a = 1, logₐ aᵐ = m e a elevado a logₐ b é igual a b.
- **Propriedades**: produto vira soma, quociente vira diferença e potência vira multiplicação pelo expoente; não há regra para logaritmo de soma.
- **Mudança de base**: logₐ b = log꜀ b / log꜀ a, com o denominador sendo o logaritmo da base antiga na base nova.
- **Função**: f(x) = logₐ x tem domínio nos reais positivos, imagem em todos os reais, passa por (1, 0) e é crescente se a é maior que 1 e decrescente se a está entre 0 e 1.
- **Aplicações**: pH, escala Richter e juros compostos usam o logaritmo para transformar variação multiplicativa em escala aditiva e para isolar o tempo no expoente.

## Fontes

- BRASIL. Ministério da Educação. **Base Nacional Comum Curricular (BNCC)**. Brasília: MEC, 2018. Competência específica 3 e habilidade EM13MAT305, sobre funções exponencial e logarítmica e suas aplicações.
- INSTITUTO NACIONAL DE ESTUDOS E PESQUISAS EDUCACIONAIS ANÍSIO TEIXEIRA (INEP). **Matriz de Referência do ENEM: Matemática e suas Tecnologias**. Brasília: INEP. Habilidades H21 e H22, relativas a grandezas, escalas logarítmicas e modelagem.
- IEZZI, Gelson; DOLCE, Osvaldo; DEGENSZAJN, David; PÉRIGO, Roberto; ALMEIDA, Nilze de. **Matemática: Ciência e Aplicações**. 9. ed. São Paulo: Saraiva, 2016. Capítulo sobre função logarítmica, propriedades operatórias e mudança de base.
- DANTE, Luiz Roberto. **Matemática: Contexto e Aplicações**. 3. ed. São Paulo: Ática, 2016. Volume 1, capítulo de logaritmos e aplicações em pH, Richter e juros compostos.
