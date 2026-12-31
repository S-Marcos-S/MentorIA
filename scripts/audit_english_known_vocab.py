#!/usr/bin/env python3
"""Regra do já visto (Marcos, 28/12/2026): nenhuma aula/nó de inglês usa
palavra que o aluno ainda não viu como card de vocabulário (acumulado das
aulas anteriores + vocabulário da própria aula; palavras do vídeo
pré-apresentadas no nó contam, assim como o glossário do material
sugerido de uma aula, apresentado no fim dela, e as transcrições dos
desafios de cena são checadas contra o acumulado). Exceções: nomes próprios, formas erradas
marcadas como erro e distratores morfológicos. Saída limpa = 0 problemas."""
import json, re, collections, sys
path=sys.argv[1] if len(sys.argv)>1 else 'content/english/course.json'
d=json.load(open(path))
NAMES={'ana','pedro','clara','lucas','sofia','carlos','brazil','jerry','newman','inigo','montoya','ethan','scotland','deacon','meryl','streep',"streep's",'tobacco','natalie','dormer','jared','craig'}  # proper names (natalie/dormer/jared/craig: declared names in L0 scene transcripts, 31/12/2026) (Brazil gets a card in A2 anyway; rest are names in scene transcripts)
PT={'a','e','o','do','no','me','as','em','se','da','de','ao','os','um','uma','com','para','por','que','não','na','nas','nos','das','dos','ao','à','é','são','tem','mais','muito','bem','já','só','também','quando','onde','como','quem','isso','isto','aquilo','este','esta','esse','essa','aquele','aquela','meu','minha','seu','sua','dele','dela','deles','delas','nosso','nossa','você','ele','ela','eles','elas','nós','eu','frase','palavra','palavras','verbo','pergunta','perguntas','resposta','exemplo','aula','nível','desafio','diga','fale','ouça','repita','complete','escolha','voz','alta','inglês','português','manhã','tarde','noite','dia','dias','semana','casa','família','pessoa','pessoas','coisa','coisas','lugar','tempo','hora','idade','aniversário','cor','cores','corpo','rotina','comida','bebida','número','números','sentimento','sentimentos','descrição','objeto','objetos','cômodo','cômodos','preposição','preposições','artigo','artigos','possessivo','possessivos','plural','plurais','irregulares','frequentes','adjetivo','adjetivos','substantivo','advérbio','advérbios','frequência','posição','presente','negativas','afirmativo','final','básico','uso','geral','antes','depois','sempre','nunca','também','muito','pouco','bem','mal','bom','boa','grande','pequeno','novo','velho','feliz','triste','cansado','fome','sede','quente','frio','fácil','difícil','bonito','chuva','olha','mais','menos','todos','todas','cada','outro','outra','mesmo','mesma','primeiro','segundo','terceiro','último','próximo','perto','longe','dentro','fora','cima','baixo','frente','atrás','lado','entre','sobre','sem','com','para','por','pelo','pela','ao','à','do','da','dos','das','no','na','nos','nas','em','de','a','o','e','é','são','foi','ser','estar','ter','fazer','dizer','falar','ouvir','ler','escrever','ver','saber','querer','gostar','amar','odiar','ajudar','abrir','fechar','sentar','levantar','ir','vir','comer','beber','estudar','trabalhar','morar','viver','comprar','pagar','limpar','lavar','dirigir','sair','chegar','acordar','dormir','brincar','assistir','andar','correr','cozinhar','descansar','ligar','esperar','ficar','viajar','conversar','perguntar','responder','apresentar','conhecer','encontrar','procurar','perder','trazer','levar','dar','pegar','colocar','tirar','começar','terminar','continuar','parar','virar','girar','esconder','contar','nomear','descrever','combinar','usar','trocar','inverter','omitir','acrescentar','esquecer','confundir','lembrar','guardar','decorar','praticar','montar','apontar','cumprimentar','despedir','agradecer','pedir','desculpa','favor','obrigado','obrigada','sim','não','olá','oi','tchau','adeus','bem-vindo','bem-vinda','prazer','conhecer','você','senhor','senhora','professor','professora','aluno','aluna','amigo','amiga','mãe','pai','irmão','irmã','bebê','homem','mulher','menino','menina','marido','esposa','filho','filha','criança','crianças','avó','avô','primo','prima','vizinho','vizinha','tio','tia','parceiro','parceira','pão','café','leite','arroz','maçã','banana','bolo','café','manhã','almoço','jantar','ovo','queijo','frango','peixe','fruta','açúcar','sal','chá','suco','salada','sopa','massa','carne','manteiga','lanche','água','comida','casa','quarto','porta','mesa','cadeira','cama','chave','bolsa','xícara','cozinha','sala','jardim','janela','chão','parede','escada','garagem','quintal','geladeira','computador','carro','bicicleta','roupa','roupas','camisa','vestido','sapato','sapatos','chapéu','livro','telefone','celular','escola','trabalho','cidade','rua','loja','parque','hospital','banheiro','praia','rio','montanha','aldeia','país','mundo','mapa','estrada','ponte','esquerda','direita','clima','sol','neve','vento','nuvem','árvore','flor','animal','cachorro','gato','pássaro','mar','céu','dinheiro','preço','quantidade','muitos','muito','mais','todos','algum','alguma','nenhum','nenhuma','outro','outra','mesmo','mesma','diferente','metade','cheio','vazio','jovem','alto','baixo','longo','curto','rápido','lento','quieto','sujo','barato','caro','livre','ocupado','pronto','certo','errado','forte','seguro','atrasado','vermelho','azul','verde','preto','branco','amarelo','marrom','rosa','laranja','cinza','cabeça','olho','olhos','orelha','nariz','boca','mão','mãos','braço','perna','pé','pés','corpo','cabelo','rosto','dente','dentes','costas','dedo','sorriso','óculos','barba','gentil','janeiro','fevereiro','março','abril','maio','junho','julho','agosto','setembro','outubro','novembro','dezembro','segunda','terça','quarta','quinta','sexta','sábado','domingo','hoje','amanhã','ontem','agora','depois','antes','sempre','geralmente','às','vezes','nunca','todo','toda','fim','mês','ano','data','calendário','estação','festa','sala','estar','dormir','frente','perto','canto','prateleira','caixa','escrivaninha','espelho','lâmpada','atrás','entre','frente','perto'}
# EN universe: every word ever presented + function/structure candidates
UNIVERSE=set()
for l in d['levels']:
 for les in l['lessons']:
  for w in les['words']:
   for t in re.findall(r"[a-z']+", w['en'].lower()): UNIVERSE.add(t)
  for v in (les.get('suggestedMaterial') or {}).get('videos',[]):
   for w in v.get('glossary',[]):
    for t in re.findall(r"[a-z']+", w['en'].lower()): UNIVERSE.add(t)
 for n in l['nodes']:
  if n['type']=='scene_challenge':
   for s in n['sceneChallenge'].get('scenes',[]):
    for t in re.findall(r"[a-z']+", (s.get('transcript') or '').lower()): UNIVERSE.add(t)
UNIVERSE |= {'am','is','are','the','a','an','it','his','her','our','their','them','us','these','those','has','do','does',"don't","doesn't",'not','hate','under','next','by','or','need','restaurant','english','fine','mom','oh','thirty','hundred','got','men','women','feet','teeth','children','years','later','great','wonderful','play','away','shut','fast','slow','down','up','turn','around','hide','seek','going','count','number','feelings','juice','living','bedroom','bathroom','isn\'t','aren\'t','was','were','will','can','could','should','would','there','here','this','that','what','when','where','who','how','why','which','whose','whom','me','him','mine','yours','ours','theirs','its','myself','yourself','very','much','many','more','most','less','few','little','some','any','no','every','each','all','both','either','neither','one','two','first','second','third','new','old','good','bad','big','small','happy','sad','tired','hungry','thirsty','hot','cold','easy','difficult','beautiful','nice','ready','right','wrong','free','busy','strong','safe','late','young','tall','short','long','quiet','dirty','cheap','expensive','kind','hard','clean','sure','sorry','please','thank','thanks','welcome','hello','hi','bye','goodbye','yes','ok','again','excuse','morning','afternoon','evening','night','today','tomorrow','yesterday','now','time','day','week','month','year','birthday','age','weekend','always','usually','sometimes','never','often','seldom','rarely','already','still','just','only','also','too','very','really','quite','rather','pretty','almost','nearly','exactly','probably','maybe','perhaps','certainly','definitely','actually','basically','literally','seriously','honestly','frankly','clearly','obviously','apparently','fortunately','unfortunately','hopefully','luckily','sadly','happily','quickly','slowly','carefully','easily','hard','well','badly','fast','early','late','soon','recently','finally','suddenly','immediately','eventually','gradually','constantly','frequently','occasionally','regularly','normally','generally','typically','usually','often','sometimes','rarely','never','always','already','yet','still','just','ever','once','twice','again','today','tomorrow','yesterday','tonight','now','then','here','there','everywhere','somewhere','anywhere','nowhere','home','away','back','out','in','on','at','to','from','with','without','for','of','about','over','under','between','through','during','before','after','since','until','while','because','although','though','if','unless','whether','so','such','as','than','that','which','who','whom','whose','what','whatever','whoever','whenever','wherever','however','moreover','furthermore','however','therefore','thus','hence','consequently','nevertheless','nonetheless','meanwhile','otherwise','instead','besides','anyway','anyhow','indeed','certainly','undoubtedly','presumably','apparently','seemingly','evidently','obviously','clearly','naturally','surprisingly','interestingly','importantly','significantly','notably','particularly','especially','specifically','generally','broadly','roughly','approximately','exactly','precisely','literally','virtually','practically','essentially','fundamentally','basically','primarily','mainly','mostly','largely','partly','partially','fully','completely','totally','entirely','absolutely','relatively','comparatively','fairly','rather','quite','pretty','very','extremely','incredibly','remarkably','unusually','exceptionally','particularly','especially','specifically','notably','significantly','importantly','interestingly','surprisingly','naturally','obviously','clearly','evidently','apparently','seemingly','presumably','undoubtedly','certainly','indeed','anyway','anyhow','besides','instead','otherwise','meanwhile','nonetheless','nevertheless','consequently','hence','thus','therefore','however','furthermore','moreover','however'}
FUNC={'i','you','he','she','we','they','it','my','your','his','her','our','their','this','that','these','those','am','is','are','be','a','an','the','do','does','not','in','on','at','to','of','for','with','from','and','but','or','by','as','if','so','than','then','there','here','what','when','where','who','how','why','which','all','any','some','no','very','too','also','just','only','even','still','already','yet','ever','never','always','often','sometimes','usually','now','today','tomorrow','yesterday','tonight','again','once','twice','up','down','out','off','over','under','again','further','then','once'}
def toks(s):
    s=re.sub(r'~~[^~]*~~',' ',s)  # wrong forms marked as error
    return [t.strip("'") for t in re.findall(r"[a-zà-ÿ']+", s.lower()) if t.strip("'")]
CONTRA={"who's":'who',"what's":'what',"it's":'it',"i'm":'i',"you're":'you',"she's":'she',"he's":'he',"we're":'we',"they're":'they',"don't":'do',"doesn't":'does',"can't":'can',"isn't":'is',"aren't":'are',"let's":'let',"that's":'that',"there's":'there',"i'd":'i',"you'll":'you',"we'll":'we',"i've":'i',"haven't":'have',"didn't":'did',"won't":'will'}
def variants(w):
    vs={w}
    if ' ' in w or w in FUNC or len(w)<3: return vs
    vs.add(w+'s'); vs.add(w+'es'); vs.add(w+'ing'); vs.add(w+'ed')
    vs.add(w+w[-1]+'ing'); vs.add(w+w[-1]+'ed')  # get->getting, stop->stopped
    vs.add(w+'er'); vs.add(w+'est')  # young->younger, old->older
    if w.endswith('e'): vs.add(w[:-1]+'ing'); vs.add(w+'d')
    if w.endswith('y'): vs.add(w[:-1]+'ies'); vs.add(w[:-1]+'ied')
    if w.endswith('e'): vs.add(w[:-1]+'ing')
    # possessive of known word
    vs.add(w+"'s"); vs.add(w+"s'")
    return vs
known=set(); problems=[]
PT_HOMO={'a','e','o','do','no','me','as','em','se','da','de','ao','os','um','uma','com','para','por','que','na','nas','nos','das','dos','à','é','come','look','some','use','real','soap','present','simple','principal','base'}  # + grammar terms named in PT fields (present/simple/principal/base) once L9 cards them
PT_FIELDS=('exp.title','exp.intro','exp.caution','feedback','mouthTip','usageNote','reviewChallenge','explanation','video.option','exam.option')
def check(text, avail, where):
    for t in toks(text or ''):
        if t in PT_HOMO and any(f in where for f in PT_FIELDS): continue
        nt=CONTRA.get(t,t)
        if nt in NAMES or t in NAMES: continue
        if nt not in UNIVERSE and t not in UNIVERSE: continue  # PT / other
        if nt in PT and nt not in FUNC and nt not in avail: continue
        if nt not in avail and t not in avail:
            problems.append((where,nt,text))
for l in d['levels']:
  lessons={les['id']:les for les in l['lessons']}
  for n in l['nodes']:
    if n['type']=='lesson':
        les=lessons[n['id']]
        own=set()
        for w in les['words']:
            for t in toks(w['en']): own|=variants(t)
        avail=known|own
        for w in les['words']:
            check(w.get('example'),avail,f"{les['id']} example[{w['en']}]")
            check(w.get('mouthTip'),avail,f"{les['id']} mouthTip[{w['en']}]")
            check(w.get('usageNote'),avail,f"{les['id']} usageNote[{w['en']}]")
        es=les.get('explanationSection') or {}
        for f in ['title','intro','caution']: check(es.get(f),avail,f"{les['id']} exp.{f}")
        for r in es.get('rows',[]): check(r.get('en'),avail,f"{les['id']} exp.row")
        if es.get('example'): check(es['example'].get('en'),avail,f"{les['id']} exp.example")
        for p in les.get('practice',[]):
            check(p.get('sentence'),avail,f"{les['id']} practice")
            for o in p.get('options',[]):
                # wrong morphological distractors exempt if stem known
                check(o,avail,f"{les['id']} practice.option")
            check(p.get('feedbackCorrect'),avail,f"{les['id']} feedback")
            check(p.get('feedbackWrong'),avail,f"{les['id']} feedback")
        dlg=les.get('dialogue') or {}
        for ln in dlg.get('lines',[]): check(ln.get('en'),avail,f"{les['id']} dialogue")
        check(les.get('reviewChallenge'),avail,f"{les['id']} reviewChallenge")
        check(les.get('explanation'),avail,f"{les['id']} explanation")
        known|=own
        # glossary of the suggested material is presented at the end of
        # this lesson, so it counts as seen from here on
        for v in (les.get('suggestedMaterial') or {}).get('videos',[]):
            for w in v.get('glossary',[]):
                for t in toks(w['en']): known|=variants(t)
    elif n['type']=='video':
        v=n['video']; avail=set(known)
        for w in v.get('words',[]):
            for t in toks(w['en']): avail|=variants(t)
        for o in v.get('options',[]): check(o,avail,f"{n['id']} video.option")
        known=avail  # video words are presented in the node
    elif n['type']=='scene_challenge':
        for s in n['sceneChallenge'].get('scenes',[]):
            check(s.get('transcript'),known,f"{n['id']} scene.transcript")
    elif n['type']=='dictation':
        check(n['dictation'].get('transcript'),known,f"{n['id']} dictation")
    elif n['type']=='podcast':
        check(' '.join(w['word'] for w in n['podcast'].get('transcript',[])),known,f"{n['id']} podcast")
    elif n['type']=='exam':
        for q in n['exam'].get('questions',[]):
            for o in q.get('options',[]): check(o,known,f"{n['id']} exam.option")
            check(q.get('expected'),known,f"{n['id']} exam.expected")
# dedupe wrong-form distractors: token that is known stem + wrong suffix
filtered=[]
for where,t,text in problems:
    stem=None
    for suf in ['ss','es','s','ing','ed','ies','ied','er','est','ly']:
        if t.endswith(suf) and len(t)>len(suf)+2: stem=t[:-len(suf)]
    if 'option' in where and stem and any(stem==k or stem+'e'==k or stem+'y'==k for k in known):
        continue
    filtered.append((where,t,text))
from collections import Counter
uniq=sorted(set((w.split()[0],t) for w,t,x in filtered))
print('TOTAL problems (occurrences):',len(filtered),' unique lesson+token:',len(uniq))
by=Counter(w.split()[0] for w,t,x in filtered)
for k in sorted(by): print(k,by[k])
print()
seen=set()
for w,t,x in filtered:
    key=(w,t)
    if key in seen: continue
    seen.add(key); print(w,'|',t,'|',x)
