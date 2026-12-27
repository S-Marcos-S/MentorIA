# 8.2 - Privacidade na Internet: LGPD, Direitos do Titular e Vazamentos (Intermediário)

## 1. Intuição e Cenário Real

Uma loja pede CPF, data de nascimento, endereço e telefone para uma compra simples e, meses depois, os dados dos clientes aparecem à venda em um fórum. A loja diz que foi vítima de ataque, mas nunca explicou por que coletava tanto nem como protegia o banco de dados.

A LGPD muda essa conversa: quem coleta dados precisa de finalidade, base legal, segurança e transparência, e o titular tem direitos exigíveis. Nesta parte, o foco é o funcionamento prático da lei.

## 2. Fundamentos Básicos

Os conceitos a seguir organizam o tema e evitam as confusões mais comuns. Cada termo deve ser lido em relação aos demais, porque o ENEM costuma cobrar justamente a fronteira entre ideias próximas.

**Princípios da LGPD**: O tratamento de dados deve seguir princípios como finalidade, adequação, necessidade, livre acesso, qualidade dos dados, transparência, segurança, prevenção, não discriminação e responsabilização. Eles orientam qualquer coleta, mesmo quando há consentimento. Coletar dado sem finalidade clara já nasce contrário à lei. **Finalidade e necessidade**: Dados só devem ser coletados para propósitos legítimos, específicos e informados, limitados ao mínimo necessário para alcançá-los. Coletar por precaução, para talvez usar um dia, viola essa lógica. A pergunta certa antes de coletar é: para que, exatamente, este dado é indispensável?

**Bases legais do tratamento**: Além do consentimento, a LGPD prevê hipóteses como cumprimento de obrigação legal, execução de contrato, proteção da vida, tutela da saúde e legítimo interesse, cada uma com condições próprias. Sem base legal, o tratamento é irregular. Nem todo tratamento depende de consentimento, mas todo tratamento precisa de fundamento. **Controlador e operador**: Controlador é quem decide sobre o tratamento de dados; operador é quem trata dados em nome do controlador, como uma empresa de tecnologia contratada. Ambos têm responsabilidades previstas na LGPD. Terceirizar o sistema não terceiriza a responsabilidade pelos dados.

**Encarregado de dados**: É a pessoa indicada pelo controlador para atuar como canal de comunicação com titulares e com a ANPD, orientando práticas de proteção de dados. Sua identidade e contato devem ser divulgados. O titular precisa saber a quem recorrer dentro da organização. **Direitos do titular**: A LGPD garante confirmar a existência de tratamento, acessar dados, corrigir informações incompletas ou desatualizadas, pedir anonimização, bloqueio ou eliminação em hipóteses legais e obter informação sobre compartilhamentos. Também é possível revogar consentimento. Direito sobre dados se exerce com pedido à empresa e, se negado, à ANPD.

**Portabilidade e revisão de decisões**: O titular pode solicitar a portabilidade de seus dados a outro fornecedor, observados segredos comercial e industrial, e pedir revisão de decisões tomadas apenas por tratamento automatizado que afetem seus interesses. Isso alcança perfis e pontuações gerados por sistemas. Ser avaliado por uma máquina não elimina o direito de questionar o resultado. **Anonimização e pseudonimização**: Dado anonimizado perde a possibilidade de associação a uma pessoa por meios técnicos razoáveis e, em regra, sai do alcance da LGPD. Na pseudonimização, a identificação é substituída por códigos, mas pode ser revertida com informações adicionais. Trocar o nome por um código não basta se a pessoa continua identificável.

## 3. Aprofundamento Técnico e Mecanismos

Aprofundar significa perceber mecanismos, condições e limites. Não basta repetir uma definição: é preciso saber quando ela se aplica, que fatores a modificam e que consequências produz na vida real.

![Diagrama de lgpd na prática](images/lgpd-pratica.webp)

**Criptografia e segurança da informação**: Criptografia protege dados em trânsito e armazenados, tornando-os ilegíveis para quem não tem a chave. Controle de acesso, registro de operações e testes de segurança complementam a proteção exigida pela LGPD. Segurança é dever legal de quem trata dados, não diferencial de marketing. **Incidentes e vazamentos**: Quando ocorre incidente de segurança com risco ou dano relevante aos titulares, o controlador deve comunicar a ANPD e os titulares afetados em prazo razoável, informando dados envolvidos e medidas adotadas. Esconder vazamento agrava a responsabilidade. Transparência após o vazamento permite às pessoas se protegerem de golpes.

**Dados de crianças e adolescentes**: O tratamento de dados de crianças deve ocorrer no seu melhor interesse, em geral com consentimento específico de pelo menos um dos pais ou responsável, conforme o artigo 14 da LGPD. Jogos e aplicativos não devem condicionar participação ao fornecimento excessivo de dados. Criança não é consumidora comum: sua proteção é reforçada pela lei. **Dados de saúde**: Informações de saúde são dados sensíveis e seu tratamento tem hipóteses restritas, como tutela da saúde por profissionais e serviços da área. Compartilhar dados de pacientes para publicidade é, em regra, vedado. Prontuário e exame não são mercadoria para anunciantes.

**Reconhecimento facial e biometria**: Dados biométricos, como rosto e impressão digital, são sensíveis e praticamente imutáveis: não se troca de rosto como se troca de senha. Seu uso em escolas, condomínios e espaços públicos exige finalidade clara, segurança e debate sobre vigilância. Vazar biometria é comprometer uma identidade que não pode ser substituída. **Rastreamento entre sites e aplicativos**: Identificadores publicitários, cookies de terceiros e kits de desenvolvimento em aplicativos permitem seguir a pessoa entre serviços e montar perfis de comportamento. Limitar rastreamento nas configurações e escolher serviços mais respeitosos reduz essa coleta. O perfil publicitário é construído mesmo quando a pessoa nunca preencheu formulário algum.

**Sanções e responsabilização**: A ANPD pode aplicar sanções administrativas, como advertência, multa e bloqueio ou eliminação de dados, conforme a gravidade da infração. Titulares também podem buscar reparação por danos materiais e morais. Descumprir a LGPD tem custo jurídico, financeiro e de reputação. **Privacidade desde a concepção**: Projetar produtos e serviços coletando o mínimo de dados, com configurações protetivas por padrão, é conhecido como privacidade desde a concepção e por padrão. É mais eficaz do que tentar corrigir coletas excessivas depois. O desenho do serviço decide, em grande parte, o nível de privacidade de todos.

## 4. Como o ENEM Cobra e Pegadinhas

Pegadinhas frequentes: afirmar que **consentimento** é a única base legal da LGPD, ignorando outras hipóteses como cumprimento de obrigação legal e legítimo interesse; dizer que dado **anonimizado** é o mesmo que dado apagado; supor que vazamento é problema **só de tecnologia**, sem deveres de comunicação e reparação; e tratar direitos do titular como **favor** da empresa. Também é erro acreditar que a LGPD impede qualquer uso de dados: ela regula o tratamento, não o proíbe em geral.

A estratégia de leitura é sempre a mesma: identifique o fenômeno descrito no texto-base, separe fato de opinião e desconfie de alternativas absolutas, que transformam relações complexas em causa única. Quando duas alternativas parecem certas, prefira a que respeita as condições do enunciado e não amplia a conclusão além do que o texto permite. O ENEM valoriza interpretação com repertório, não memorização isolada de slogans.

## 5. Exemplo Resolvido Passo a Passo

Um aplicativo de saúde coleta localização contínua dos usuários para vender perfis a anunciantes, sem informar claramente essa finalidade. A questão pergunta quais princípios da LGPD são violados. O passo a passo: a finalidade real difere da declarada, falta transparência, a coleta é excessiva para o serviço de saúde e dados sensíveis estão envolvidos. A alternativa correta aponta violação de finalidade, necessidade e transparência. As erradas dizem que basta o usuário ter aceitado termos genéricos ou que dados de localização não são pessoais.

Um desdobramento importante desta parte é perceber como os mecanismos se encadeiam. Finalidade e necessidade não produz efeitos sozinho: ele se combina com controlador e operador, é potencializado por direitos do titular e encontra limites em anonimização e pseudonimização, de modo que o resultado final depende do conjunto e do contexto em que cada pessoa está inserida. Da mesma forma, incidentes e vazamentos e dados de saúde mostram que ferramentas e regras podem proteger ou expor, incluir ou excluir, conforme o desenho das instituições e as escolhas de quem detém poder sobre o processo. É por isso que soluções simplistas costumam falhar: mexer em um único elemento, sem considerar rastreamento entre sites e aplicativos e privacidade desde a concepção, tende a deslocar o problema em vez de resolvê-lo. Os eixos de bases legais, direitos do titular e grupos protegidos ajudam a organizar essa leitura em camadas, do mecanismo imediato às condições estruturais. Nas questões do ENEM, esse raciocínio aparece quando o texto-base apresenta uma situação aparentemente simples e as alternativas oferecem explicações de causa única; a resposta mais consistente costuma ser a que reconhece a interação entre fatores, respeita as condições do enunciado e não promete efeitos automáticos onde a realidade é mediada por instituições, interesses e desigualdades concretas.

## Pontos-chave

- Coletar dado sem finalidade clara já nasce contrário à lei.
- O titular precisa saber a quem recorrer dentro da organização.
- Segurança é dever legal de quem trata dados, não diferencial de marketing.
- Vazar biometria é comprometer uma identidade que não pode ser substituída.
- O desenho do serviço decide, em grande parte, o nível de privacidade de todos.

## Fontes

- Brasil. Lei nº 13.709, de 14 de agosto de 2018. Lei Geral de Proteção de Dados Pessoais. Brasília: Presidência da República.
- Brasil. Lei nº 12.965, de 23 de abril de 2014. Marco Civil da Internet. Brasília: Presidência da República.
- Brasil. Emenda Constitucional nº 115, de 10 de fevereiro de 2022, sobre proteção de dados pessoais como direito fundamental. Brasília: Congresso Nacional.
- Autoridade Nacional de Proteção de Dados. Guias orientativos sobre a Lei Geral de Proteção de Dados. Brasília: ANPD.
- Zuboff, Shoshana. A era do capitalismo de vigilância. Rio de Janeiro: Intrínseca, 2020.
