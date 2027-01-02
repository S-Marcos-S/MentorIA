# 04.3 - Projeções Cartográficas - Avançado

## 1. Intuição e Cenário Real

Um mapa com grade de retas perpendiculares, outro com paralelos em arcos e meridianos convergindo para um ponto, outro ainda com círculos concêntricos em volta de um polo: três imagens, três famílias de projeções. Saber reconhecer cada uma pela rede de coordenadas é a habilidade que separa decorar nomes de ler mapas. Cilíndrica, cônica e azimutal não são apenas desenhos diferentes; são superfícies auxiliares distintas, com zonas de menor deformação e usos típicos próprios.

A frase central desta aula é a seguinte: **as projeções cilíndricas envolvem o globo num cilindro e geram grade de retas, servindo a mapas-múndi e à navegação; as cônicas apoiam um cone sobre médias latitudes e servem a países e regiões alongados no sentido leste-oeste; as azimutais tocam o globo num ponto com um plano e servem a regiões polares e a rotas a partir de um centro**. A rede desenhada no mapa denuncia a família, e a família indica onde a deformação é menor.

![Diagrama da aula](images/projecoes-cartograficas-04-p3-avancado.svg)

Antes de avançar, convém fixar o vocabulário. **Projeção cilíndrica** projeta o globo sobre um cilindro que depois é desenrolado. **Projeção cônica** projeta sobre um cone tangente ou secante a um paralelo, depois aberto. **Projeção azimutal**, plana ou zenital, projeta sobre um plano tangente ao globo num ponto. **Paralelo padrão** é o paralelo de contato do cone, onde a escala é exata. **Projeção transversa** é aquela em que o eixo da superfície auxiliar é perpendicular ao eixo terrestre, como na cilíndrica transversa de Mercator usada no sistema UTM. **Policônica** é a projeção de vários cones, usada oficialmente em mapas do Brasil pelo IBGE.

## 2. Fundamentos Básicos

Na cilíndrica normal, o cilindro envolve o globo tangente ao Equador. Ao desenrolá-lo, meridianos e paralelos viram retas perpendiculares entre si, e o mapa-múndi ganha forma retangular. A deformação é menor perto do Equador e cresce rumo aos polos, que nas cilíndricas conformes nem aparecem. Mercator e Peters pertencem a essa família, diferindo na propriedade preservada. A cilíndrica é a família clássica dos planisférios escolares e da navegação, justamente pela grade simples e pela visão completa do planeta numa folha retangular.

Na cônica normal, um cone é apoiado sobre o globo, tangente a um paralelo de médias latitudes, o paralelo padrão. Ao abrir o cone, os paralelos viram arcos de circunferência concêntricos e os meridianos, retas que convergem para o vértice do cone, na direção do polo. A deformação é menor perto do paralelo de contato e cresce ao afastar-se dele, para norte e para sul. Por isso a cônica serve bem a países e regiões de médias latitudes e grande extensão leste-oeste, como Estados Unidos, Rússia, China e a Europa, e não representa o planeta inteiro de forma satisfatória, pois o hemisfério oposto fica muito deformado.

Na azimutal, um plano toca o globo num único ponto, que vira o centro do mapa. Na posição polar, com o plano tangente a um polo, os paralelos viram círculos concêntricos e os meridianos, retas que irradiam do centro, como no emblema da ONU, que mostra a Terra vista do Polo Norte com os continentes ao redor. A deformação é mínima no centro e cresce em todas as direções rumo às bordas. Variantes azimutais preservam distâncias ou direções a partir do centro, o que as torna úteis para regiões polares, para rotas aéreas e para mostrar o mundo a partir de uma capital ou de um aeroporto.

[[interactive:int-1]]

## 3. Aprofundamento Técnico e Mecanismos

As famílias pela superfície cruzam-se com as propriedades preservadas. Existem cilíndricas conformes, como Mercator, e equivalentes, como Peters. Existem cônicas conformes, como a de Lambert, muito usada em cartas aeronáuticas e mapas de médias latitudes, e cônicas equivalentes, como a de Albers, comum em atlas para países extensos. Existem azimutais equidistantes, que mantêm distâncias a partir do centro, e azimutais equivalentes, que mantêm áreas. Dizer apenas cilíndrica, portanto, não basta: é preciso dizer também o que ela preserva, pois a mesma superfície admite compromissos diferentes.

A posição da superfície também pode variar. Na posição normal, o eixo coincide com o eixo da Terra. Na transversa, o cilindro é girado noventa graus e toca o globo ao longo de um meridiano; é a base da projeção transversa de Mercator e do sistema UTM, que divide o planeta em fusos de seis graus de longitude para mapear cada faixa com pouca deformação, padrão de cartas topográficas e de muitos levantamentos oficiais. Na posição oblíqua, o contato segue uma linha inclinada, útil para regiões alongadas em diagonal. O princípio é sempre o mesmo: aproximar a superfície auxiliar da região de interesse para concentrar ali a menor deformação.

O Brasil oferece um exemplo oficial importante. O mapeamento sistemático brasileiro adota a projeção policônica para mapas gerais do país, construída com vários cones tangentes a diferentes paralelos, o que reduz deformações num território de grande extensão norte-sul. Já as cartas topográficas detalhadas usam o sistema UTM. Perceber que um mesmo país é mapeado com projeções diferentes conforme a escala e a finalidade reforça a lição central do tema: não há projeção universal, há adequação entre método, região e uso.

Para reconhecer uma projeção numa imagem, o caminho é observar a rede antes dos continentes. Retas perpendiculares indicam cilíndrica normal. Paralelos em arcos com meridianos convergentes indicam cônica. Círculos concêntricos com meridianos irradiando de um centro indicam azimutal polar. Depois, verifica-se a deformação: áreas polares ampliadas sugerem conformidade cilíndrica; áreas proporcionais com formas alongadas sugerem equivalência; centro fiel com bordas muito deformadas sugere azimutal. Esse diagnóstico em duas etapas resolve a maioria das questões com imagem.

[[interactive:int-2]]

## 4. Como o ENEM Cobra e Pegadinhas

O ENEM cobra esse tema sobretudo com imagens: o emblema da ONU, um planisfério, um mapa centrado num polo ou numa capital, e pede a família da projeção, sua propriedade ou a razão de sua escolha. Também pode descrever uma finalidade, como mapear um país de médias latitudes ou traçar rotas a partir de um centro, e pedir a projeção adequada. A resposta combina reconhecimento da rede, zona de menor deformação e uso típico.

As armadilhas mais frequentes são quatro. Primeira: chamar de cilíndrica qualquer mapa-múndi, mesmo com paralelos em arcos ou círculos concêntricos. Segunda: confundir cônica com azimutal, esquecendo que na cônica os meridianos convergem para um vértice fora da área mapeada, enquanto na azimutal polar eles irradiam do polo central. Terceira: supor que a cônica serve bem ao planeta inteiro, quando ela é pensada para faixas de latitude. Quarta: esquecer que família e propriedade são classificações diferentes, tratando cilíndrica como sinônimo de conforme.

## 5. Exemplo Resolvido Passo a Passo

Considere três mapas descritos. O primeiro mostra o mundo em retângulo, grade de retas perpendiculares e Groenlândia muito ampliada. O segundo mostra um país de médias latitudes com paralelos em arcos e meridianos convergindo para o norte. O terceiro mostra círculos concêntricos em torno do Polo Norte, com continentes ao redor, como no emblema da ONU. Classifique cada um.

Passo um: retângulo, grade de retas e áreas polares ampliadas indicam cilíndrica conforme, do tipo Mercator. Passo dois: paralelos em arcos e meridianos convergentes indicam cônica, adequada a médias latitudes e extensão leste-oeste. Passo três: círculos concêntricos e meridianos irradiando do polo indicam azimutal polar, fiel no centro e deformada nas bordas. O método é observar a rede, localizar a zona de menor deformação e só então nomear a projeção.

[[interactive:int-3]]

Um modo de consolidar o reconhecimento é associar cada família a uma pergunta. Se a pergunta é mostrar o mundo inteiro numa folha retangular, a resposta tende a ser cilíndrica. Se é mapear um país de médias latitudes com menor deformação ao longo de sua faixa principal, a resposta tende a ser cônica. Se é mostrar uma região polar ou as rotas que partem de um ponto, a resposta tende a ser azimutal. A pergunta orienta a superfície, e a superfície orienta a rede que aparecerá desenhada.

Também é útil notar o que cada família não faz bem. A cilíndrica normal sofre nos polos. A cônica não abraça o planeta inteiro sem deformações extremas no hemisfério oposto. A azimutal concentra fidelidade no centro e cobra caro nas bordas. Reconhecer limites é parte do domínio do tema, porque as questões costumam oferecer justamente a família inadequada para a finalidade descrita, com aparência plausível para quem só decorou nomes.

## Pontos-chave

- **Cilíndrica**: cilindro desenrolado, grade de retas perpendiculares; mapas-múndi e navegação; deformação cresce rumo aos polos.
- **Cônica**: cone sobre médias latitudes, paralelos em arcos e meridianos convergentes; países alongados leste-oeste.
- **Azimutal**: plano tangente num ponto, círculos e raios na posição polar; polos, rotas e centro fiel.
- **Família não é propriedade**: há cilíndricas conformes e equivalentes, cônicas de Lambert e de Albers, azimutais equidistantes.
- **Transversa e UTM**: cilindro girado ao longo de um meridiano, fusos de seis graus para cartas detalhadas.
- **Brasil oficial**: policônica em mapas gerais do país; UTM em cartas topográficas.

## Fontes

- IBGE. Atlas Geográfico Escolar. Rio de Janeiro: IBGE.
- IBGE. Noções básicas de cartografia. Rio de Janeiro: IBGE, 1999.
- FITZ, Paulo Roberto. Cartografia básica. São Paulo: Oficina de Textos, 2008.
- MARTINELLI, Marcello. Mapas da geografia e cartografia temática. São Paulo: Contexto, 2003.
- SNYDER, John P. Map projections: a working manual. Washington: U.S. Geological Survey, 1987.
- INEP. Matriz de Referência do ENEM: Ciências Humanas e suas Tecnologias. Brasília: Ministério da Educação.
