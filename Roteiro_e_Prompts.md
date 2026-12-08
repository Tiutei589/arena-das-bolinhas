# Arena das Bolinhas — Roteiro das próximas novidades

Ordem pensada para **prender o jogador**: primeiro o motivo para voltar todo dia, depois mais diversão na mesa e, por último, metas de longo prazo.
Cada item diz **o que é**, **por que ajuda** e **quais imagens gerar no Gemini**.

## Como gerar as imagens

1. Gere **uma folha por vez**, na ordem da lista.
2. Sprites em pixel art (personagens, chefes, objetos da arena): cole antes o **PROMPT BASE** do arquivo `Arena_RPG_Prompts_de_Assets.md`.
3. Ícones de botão e de carta (estilo cartoon, como as cartas de sinuca): use só o prompt do item, que já traz o estilo.
4. Se a folha sair torta, devolva para o Gemini com: *"copiando esse modelo, refaça com os quadros do mesmo tamanho e alinhados"*.
5. Me mande a imagem dizendo **qual item é** (por exemplo, "2A caçapas"). Eu recorto, ligo no jogo e testo.

---

## FASE 1 — Motivo para voltar todo dia

### 1. Desafio do Dia
**O que é:** uma partida curta (3 ondas e chefe) com uma **regra maluca sorteada no dia**, a mesma para todo mundo. Vencer dá prêmio grande e soma uma **sequência de dias**. A regra muda à meia-noite.
**Por que ajuda:** dá um motivo novo para abrir o jogo todo dia. Junto com as missões diárias, vira hábito.
**Regras sorteadas:** só a tacada causa dano · chão de gelo · inimigos gigantes · chuva de bombas · sem cura · tudo em dobro (inimigos e ouro).

**1A — Ícones das 6 regras + emblema** (estilo cartão):
```
Folha de 7 ícones de jogo mobile em estilo cartoon de brinquedo, contorno marrom-escuro grosso (#3a1608), cores saturadas, brilho branco no canto de cima à esquerda, sombreamento suave em 3 tons. Uma linha com 7 quadros de 128x128 pixels, todos do mesmo tamanho, alinhados numa grade, cada ícone centralizado sem encostar na borda. Fundo verde chapado #00FF00 sem degradê e sem sombra, sem texto, sem números, sem marca d'água. Sem moldura em volta dos ícones.
1) Emblema redondo de desafio: calendário com uma estrela dourada e fitas vermelhas.
2) Taco de sinuca dourado com um "proibido" vermelho riscando uma espada.
3) Floco de neve azul-gelo sobre um piso de gelo brilhante.
4) Lupa grande aumentando uma bolinha verde com cara brava.
5) Três bombas pretas com pavio aceso caindo do céu.
6) Coração vermelho rachado ao meio com um X cinza.
7) Pilha de moedas douradas com um "x2" em chamas laranja.
```

---

## FASE 2 — Mesa de sinuca 2.0

### 2. Caçapas
**O que é:** 4 buracos nos cantos da arena. Inimigo arremessado que cair numa caçapa **some na hora e vale ouro em dobro**. Um chefe que cair perde 10% da vida e volta pulando.
**Por que ajuda:** dá um objetivo para mirar a tacada. Encaçapar é o momento de "UAU" da sinuca.

**2A — Caçapas de cada área** (pixel art, com PROMPT BASE):
```
Sprite sheet de 5 caçapas de sinuca vistas de cima (top-down 3/4), cada uma no tema de uma área de brinquedo. Uma linha com 5 quadros de 64x64 pixels, todos do mesmo tamanho, centralizados, sem encostar na borda.
1) Sala de brinquedos: buraco redondo escuro com aro de madeira envernizada e redinha de sinuca marrom.
2) Caixa de areia: balde de praia vermelho enterrado na areia, com a boca para cima e escuro por dentro.
3) Rinque de gelo: buraco no gelo com água azul-escura e bordas rachadas e brancas.
4) Mar de massinha: cratera funda de massinha colorida (laranja, rosa e verde) com bordas enroladas.
5) Castelo sombrio / sótão: alçapão de madeira aberto com escuridão roxa e dobradiças de ferro.
```

### 3. Chefe da Sinuca: MESTRE BOLA 8
**O que é:** um chefe novo que **não leva dano das suas armas**. Ele só se machuca quando você **arremessa inimigos nele** (tacada, para-choque ou Bola 8). Ele também dá tacadas e manda os inimigos contra você.
**Por que ajuda:** obriga a usar a física, que é o diferencial do jogo. É uma luta que nenhum outro jogo do gênero tem.

**3A — Folha do chefe** (pixel art, com PROMPT BASE; gere uma linha por vez se o Gemini errar):
```
Chefe MESTRE BOLA 8: uma bola de sinuca número 8 gigante, preta e brilhante, com cartola, bigode branco enrolado, monóculo e um taco de sinuca dourado nas mãozinhas. Quadros de 128x128 pixels.
Linha 1: 4 quadros parado, rolando devagar de um lado para o outro.
Linha 2: 4 quadros dando uma tacada (puxa o taco para trás e golpeia para a frente).
Linha 3: 4 quadros de investida, rolando rápido com linhas de velocidade.
Linha 4: 4 quadros de FÚRIA: rachaduras brancas brilhando no corpo e o número 8 vermelho.
Linha 5: 6 quadros morrendo: racha e se quebra em várias bolas de sinuca coloridas.
```

---

## FASE 3 — Metas de longo prazo

### 4. Evolução dos heróis (nível 10 e nível 20)
**O que é:** no **nível 10** o herói ganha uma **arma evoluída**, mais forte e com outro visual. No **nível 20** ele ganha a **forma evoluída**: sprite novo, golpe final mais forte e aura própria.
**Por que ajuda:** é o que segura quem já liberou todos os heróis. Sempre existe uma próxima meta.

**4A — Formas evoluídas** (pixel art, com PROMPT BASE). Anexe a imagem do card do herói e mande **um herói por vez**:
```
Copiando esse personagem, faça a versão EVOLUÍDA dele: [DESCRIÇÃO DA EVOLUÇÃO]. Mesmo formato de bolinha, mesmo tamanho e mesmo estilo. Uma linha com 5 quadros de 96x96 pixels, alinhados pelo pé:
1) parado; 2) andando; 3) soltando o golpe especial; 4) pose do golpe final, épica, com energia; 5) levando dano.
```
Descrições para colocar no lugar de `[DESCRIÇÃO DA EVOLUÇÃO]`:
- **KAZE TEMPESTADE:** cachecol azul elétrico esvoaçando com raios, faixa da testa prateada e olhos brilhando em ciano.
- **TORA DE FOGO:** cabelo em chamas de verdade, faixa preta com bordado de tigre dourado e punhos envoltos em fogo.
- **RAIKA ESTELAR:** coroa de estrelas douradas flutuando, armadura branca com detalhes dourados e capa azul.
- **FAÍSCA SOBRECARGA:** cabelo arrepiado de eletricidade, óculos brilhando em azul e duas bobinas de cobre soltando faíscas nas costas.
- **BOING CAMPEÃO:** mola dourada dupla, cinturão de campeão de boxe e luvas douradas.
- **PIÃO METEORO:** listras de fogo no lugar das listras de tinta, ponta de diamante e rastro de chamas.
- **ÍMÃ SUPERNOVA:** corpo cromado espelhado com dois anéis de energia roxa girando em volta.
- **DADO DE OURO:** faces douradas com pontos de rubi vermelho e brilho de joia.
- **BOLHA ARCO-ÍRIS:** bolha iridescente com coroa de espuma, mais transparente, com reflexos coloridos.

**4B — Armas evoluídas** (pixel art, com PROMPT BASE):
```
Folha de 10 sprites de arma evoluída vistas de cima, brilhando mais que o normal. Uma linha com 10 quadros de 64x64 pixels, todos do mesmo tamanho, centralizados, sem encostar na borda.
1) Kunai dupla de prata com rastro azul elétrico.
2) Punho de fogo laranja em chamas.
3) Esfera de energia branca e dourada com anel de estrelas.
4) Bola de raio azul com faíscas saindo.
5) Luva de boxe dourada.
6) Piãozinho em chamas com ponta de diamante.
7) Parafuso cromado com aura roxa.
8) Dado dourado com pontos de rubi.
9) Bolha de arco-íris.
10) Brilho mágico neutro (estrela branca de 4 pontas) para efeitos.
```

### 5. Recordes no menu
**O que é:** um quadro no menu com os **3 recordes pessoais**: maior TABELA, maior COMBO e onda mais alta no ABISMO. Quando você bate um recorde, aparece "NOVO RECORDE!" com confete.
**Por que ajuda:** é a vontade de "só mais uma para bater meu recorde". Custa pouco para fazer e prende muito.

**5A — Ícones dos recordes** (estilo cartão):
```
Folha de 3 ícones de jogo mobile em estilo cartoon de brinquedo, contorno marrom-escuro grosso (#3a1608), cores saturadas, brilho branco no canto de cima à esquerda. Uma linha com 3 quadros de 128x128 pixels, alinhados numa grade, cada ícone centralizado sem encostar na borda. Fundo verde chapado #00FF00 sem degradê e sem sombra, sem texto, sem números, sem marca d'água. Sem moldura em volta dos ícones.
1) Dois tacos de sinuca cruzados com uma estrela dourada no meio (maior tabela).
2) Chama laranja e amarela dentro de um troféu pequeno (maior combo).
3) Escada de madeira descendo num buraco roxo com brilhinhos (onda mais alta no abismo).
```

---

## ÁREA NOVA — TEMPLO MAIA (entra no mapa logo antes do Colosso semanal)

**A ideia:** um templo maia de brinquedo escondido na selva, a área mais difícil antes do Colosso. É aqui que você testa se está forte de verdade.

**O que muda em relação às outras áreas**
- **Hordas:** os inimigos chegam em grupos de **8 a 10 de uma vez** (nas outras áreas são 3 a 5), e a tela aguenta até 60 inimigos.
- **7 etapas:** ondas 1 e 2 · **onda 3 com o semi-chefe BRUXO** · ondas 4 e 5 · **chefe REI CH'O** · **chefe final ÍDOLO DE JADE**.
- **Para entrar:** é preciso vencer o Castelo Sombrio.

**Inimigos**
| Inimigo | O que faz |
|---|---|
| **Guerreirinho Maia** | pequeno e rápido; vem sempre em bando grande. É a "bucha" para tabelas. |
| **Zarabatana** | fica longe e sopra dardos envenenados (deixam você lento). |
| **Guardião de Jade** | de pedra e lento, mas **regenera vida sozinho**. Precisa ser derrubado rápido ou jogado na parede. |

**Semi-chefe — BRUXO JAGUAR (onda 3):** usa máscara de onça, some e reaparece, cria círculos de maldição no chão que deixam você lento e invoca guerreirinhos. Também cura os Guardiões de Jade por perto.

**Chefe 1 — REI CH'O** ("ch'o" quer dizer **rato** em maia): um rato gigante com cocar de penas e enfeites de jade. Corre em linha reta pela arena (dá para fazê-lo bater num para-choque), roe o chão abrindo buracos e chama ratinhos.

**Chefe 2 — ÍDOLO DE JADE:** uma cabeça de pedra gigante. A cada pedaço de vida que perde, **racha e se divide em 2 ídolos menores**, que se dividem de novo (1 → 2 → 4 → 8). Quanto menor, mais rápido. É o chefe da física: os pedaços pequenos voam longe com a tacada.

**Prêmio de fim de área — RELÍQUIAS MAIAS (conjunto lendário novo)**
Ao vencer o Templo, você ganha uma chance de cair 1 das 3 relíquias. A chance aumenta a cada vitória sem relíquia, então ninguém fica sem para sempre.
- **Máscara de Jade** (amuleto lendário)
- **Lança de Obsidiana** (arma lendária)
- **Peitoral de Penas de Quetzal** (armadura lendária)

Com as **3 peças equipadas** ativa a **BÊNÇÃO DE KUKULKAN**: cada TABELA cura 1 de vida, e o dash solta uma serpente de jade que atravessa os inimigos. Dá motivo para repetir o Templo várias vezes.

### Imagens do Templo Maia
Gere na ordem. Para os de pixel art, cole antes o **PROMPT BASE** do `Arena_RPG_Prompts_de_Assets.md`. Me mande cada imagem com o código (por exemplo, "6D").

**6A — Chão do templo** (sem PROMPT BASE):
```
Textura quadrada de chão vista exatamente de cima (sem perspectiva), 1024x1024 pixels, para o piso de uma arena de jogo mobile no estilo brinquedo colorido e cartoon. Piso de pedra de templo maia em blocos grandes cor de areia e cinza-esverdeado, com glifos maias entalhados em alguns blocos, pequenos detalhes em jade verde brilhante, algumas raízes e folhas da selva entrando pelas frestas, um grande círculo do calendário maia bem gasto no centro. Iluminação suave e uniforme, sem sombras fortes, sem personagens, sem texto, sem moldura.
```

**6B — Fundo da tela** (sem PROMPT BASE; aparece atrás da arena e dos botões):
```
Ilustração vertical 1080x1920 no estilo cartoon de brinquedo, cores saturadas: o alto de uma pirâmide maia escalonada no meio da selva, com cipós, folhas grandes, tochas acesas, estátuas de serpente emplumada nos degraus e neblina verde-clara entre as árvores. A metade de baixo da imagem é mais escura e simples (vão ficar botões por cima). Sem personagens, sem texto.
```

**6C — Ilha do mapa** (com PROMPT BASE; anexe a imagem de uma ilha atual, como `imagens/mapa/ilha_colosso.png`, e comece com "Copiando o estilo dessa ilha,"):
```
Copiando o estilo dessa ilha, faça uma ilha flutuante com uma pequena pirâmide maia escalonada de pedra cor de areia, com escadaria na frente, um templo no topo com detalhes em jade verde, árvores da selva e cipós pendurados na rocha embaixo. Mesmo tamanho e mesma vista da ilha de exemplo, um quadro só, fundo verde chapado #00FF00.
```

**6D — Guerreirinho Maia** (com PROMPT BASE):
```
Inimigo pequeno: guerreiro maia estilizado como bonequinho de brinquedo de madeira pintada, corpo redondo, cocar de penas verdes de quetzal, pintura de guerra azul, escudinho redondo de couro e um porrete de madeira, olhos grandes e bravos, virado para a direita. Uma linha com 4 quadros de 64x64 pixels mostrando ele correndo (pernas alternando, penas balançando).
```

**6E — Zarabatana** (com PROMPT BASE):
```
Inimigo: caçador maia estilizado como bonequinho de brinquedo de madeira pintada, corpo redondo, faixa de penas vermelhas na cabeça, máscara de jade cobrindo a boca, segurando uma zarabatana comprida de bambu, virado para a direita. Uma linha com 4 quadros de 64x64 pixels: 1 e 2 andando; 3 levando a zarabatana à boca; 4 soprando, com um dardo saindo.
```

**6F — Guardião de Jade** (com PROMPT BASE):
```
Inimigo: guardião de pedra maia redondo e pesado, feito de blocos de pedra cinza-esverdeada com rachaduras de jade verde brilhante, rosto de máscara maia entalhada com olhos verdes acesos, dois punhos de pedra, virado para a direita. Uma linha com 4 quadros de 80x80 pixels andando devagar; nos quadros 3 e 4 as rachaduras brilham mais forte (ele está se regenerando).
```

**6G — Bruxo Jaguar, semi-chefe** (com PROMPT BASE):
```
Semi-chefe: bruxo maia de corpo redondo com máscara de onça-pintada (jaguar) amarela com manchas pretas, manto de penas roxas e verdes, colar de dentes, cajado com uma pedra de jade brilhante na ponta, flutuando um pouco acima do chão, virado para a direita. Uma linha com 4 quadros de 112x112 pixels: 1 e 2 flutuando (o manto ondula); 3 erguendo o cajado com um círculo mágico verde; 4 sumindo numa fumaça roxa.
```

**6H — Rei Ch'o, chefe rato** (com PROMPT BASE):
```
Chefe gigante: rei rato maia, rato gordo e enorme de pelo cinza-marrom, dentes da frente grandes, cocar alto de penas de quetzal verdes e azuis, brincos e colar de jade, capa curta de pele de onça, cauda comprida com anéis dourados, virado para a direita. Uma linha com 4 quadros de 160x160 pixels: 1 e 2 andando nas quatro patas; 3 de pé guinchando com a boca aberta; 4 correndo em disparada com poeira atrás.
```

**6I — Ídolo de Jade, chefe que se divide** (com PROMPT BASE):
```
Chefe: cabeça de pedra gigante redonda no estilo maia/olmeca, pedra verde-jade com entalhes dourados, olhos que brilham em verde, boca entalhada brava, pequenas penas de pedra no topo, flutuando um pouco acima do chão. Uma linha com 4 quadros de 160x160 pixels: 1 e 2 parado (os olhos pulsam); 3 rachando com luz verde saindo das rachaduras; 4 quebrando ao meio com pedrinhas voando.
```

**6J — Relíquias maias** (com PROMPT BASE):
```
Folha de 3 ícones de item lendário de jogo, vistos de frente, com brilho laranja em volta. Uma linha com 3 quadros de 96x96 pixels.
1) Máscara de jade maia verde com olhos de concha branca e detalhes dourados.
2) Lança de obsidiana preta e brilhante, cabo de madeira com penas verdes amarradas.
3) Peitoral maia de penas de quetzal verdes e azuis com uma placa de jade no meio.
```

---

### 7A — Ilha do Colosso no mapa ✔ NO JOGO (fonte em `interface/mapa_novo/`)
Com PROMPT BASE. Anexe `interface/templo/is_templo.png` (a ilha mais bonita do mapa) como modelo de estilo. **Fundo ROSA #FF00FF**, não verde: a grama é verde e sumiria junto com o fundo.
```
Copiando o estilo e o nível de detalhe dessa ilha, faça uma ilha flutuante com o COLOSSO DE BLOCOS: uma torre grossa e imponente feita de blocos de montar de brinquedo empilhados (vermelho, azul e amarelo, com os pinos redondos em cima de cada bloco), em forma de gigante agachado, com dois blocos azuis de olhos brilhando em laranja perto do topo. Em volta da torre, blocos soltos espalhados na grama e um martelo de blocos gigante encostado nela. Grama verde viva com bordinha clara em cima da ilha, rocha cinza embaixo com raízes penduradas. A torre inteira, do topo até a ponta da rocha, cabe dentro do quadro com folga, sem encostar na borda. Mesma vista de cima em 3/4 da ilha de exemplo, um quadro só, fundo rosa chapado #FF00FF, sem sombra no fundo, sem texto.
```

## CONJUNTOS DOS CHEFES (8A a 8E) ✔ NO JOGO (ícones em `interface/conjuntos/`)
Cada chefe das áreas 1 a 5 solta peças do seu conjunto (arma, armadura, amuleto). As 3 juntas dão um bônus especial.
Para todos: cole o **PROMPT BASE**, anexe `interface/templo/rq_mascara.png` como modelo de estilo e mande **um conjunto por vez**. Me mande com o código (ex.: "8A").

**8A — Conjunto do REI MASSINHA** (Sala de Brinquedos)
```
Copiando o estilo desse ícone, faça uma folha de 3 ícones de item épico de jogo, vistos de frente, cada um dentro de um quadrado escuro com borda e brilho roxo em volta. Uma linha com 3 quadros de 96x96 pixels, separados por fundo rosa chapado #FF00FF.
1) Cetro de massinha de modelar verde e amarela, torcida em espiral, com uma bolinha de massinha vermelha na ponta.
2) Manto de rei feito de massinha verde gosmenta escorrendo, com gola de massinha amarela.
3) Coroa de massinha amarela meio amassada, com bolinhas coloridas de massinha no lugar das joias.
```

**8B — Conjunto do ESCORPIÃO RC** (Caixa de Areia)
```
Copiando o estilo desse ícone, faça uma folha de 3 ícones de item épico de jogo, vistos de frente, cada um dentro de um quadrado escuro com borda e brilho roxo em volta. Uma linha com 3 quadros de 96x96 pixels, separados por fundo rosa chapado #FF00FF.
1) Ferrão de escorpião de brinquedo de plástico laranja virado espada, com parafusos e uma luzinha vermelha na ponta.
2) Carapaça de escorpião de plástico laranja e preta virada armadura, com adesivos de corrida e uma antena.
3) Controle remoto de carrinho de brinquedo com antena comprida e dois joysticks, brilhando.
```

**8C — Conjunto do BONECO DE NEVE** (Rinque de Gelo)
```
Copiando o estilo desse ícone, faça uma folha de 3 ícones de item épico de jogo, vistos de frente, cada um dentro de um quadrado escuro com borda e brilho roxo em volta. Uma linha com 3 quadros de 96x96 pixels, separados por fundo rosa chapado #FF00FF.
1) Espada feita de um pingente de gelo azul-claro, com cabo de galho de árvore e uma cenoura laranja na ponta do cabo.
2) Cachecol listrado vermelho e branco de boneco de neve, coberto de neve e flocos.
3) Globo de neve de vidro com um mini boneco de neve dentro, neve caindo.
```

**8D — Conjunto da LÂMPADA DE LAVA** (Mar de Massinha)
```
Copiando o estilo desse ícone, faça uma folha de 3 ícones de item épico de jogo, vistos de frente, cada um dentro de um quadrado escuro com borda e brilho roxo em volta. Uma linha com 3 quadros de 96x96 pixels, separados por fundo rosa chapado #FF00FF.
1) Martelo com cabeça de vidro de lâmpada de lava, com bolhas de lava laranja flutuando dentro, cabo de metal prateado.
2) Armadura de peito de vidro com lava laranja e vermelha borbulhando por dentro, bordas de metal prateado.
3) Amuleto em forma de gota de lava laranja brilhante presa num cordão de metal.
```

**8E — Conjunto do URSÃO SOMBRIO** (Castelo Sombrio)
```
Copiando o estilo desse ícone, faça uma folha de 3 ícones de item épico de jogo, vistos de frente, cada um dentro de um quadrado escuro com borda e brilho roxo em volta. Uma linha com 3 quadros de 96x96 pixels, separados por fundo rosa chapado #FF00FF.
1) Garra de urso de pelúcia roxa-escura com unhas afiadas de metal, costuras aparecendo.
2) Armadura feita de pelúcia de urso preta e roxa, cheia de remendos e costuras brilhando em roxo.
3) Olho de botão preto grande de urso de pelúcia, preso numa linha roxa, com brilho roxo sinistro.
```

**Bônus de conjunto (3 peças):**
- Rei Massinha — GOSMA REAL: quem encosta em você fica lento.
- Escorpião RC — TURBO: +20% de velocidade e dash recarrega mais rápido.
- Boneco de Neve — FRIO ETERNO: seus golpes deixam os inimigos lentos e às vezes congelam.
- Lâmpada de Lava — CORAÇÃO DE MAGMA: o dash deixa um rastro de fogo.
- Ursão Sombrio — PESADELO: inimigos derrotados soltam uma sombra que explode.

## FORJA (9A a 9C) ✔ NO JOGO (arte em `interface/forja/`)
Sobe arma, armadura e amuleto de +1 a +10 gastando ouro e almas. Até +3 nunca falha; a partir do +7, se falhar, o item volta 1 nível.
Me mande cada imagem com o código.

**9A — Ícone da forja** (sem PROMPT BASE; vai no botão da mochila):
```
Ícone de jogo mobile no estilo cartoon de brinquedo, cores saturadas, contorno escuro grosso: uma bigorna de ferro com um martelo dourado batendo nela e faíscas laranjas voando. Visto de frente, centralizado, quadrado 256x256, fundo rosa chapado #FF00FF, sem texto, sem sombra no fundo.
```

**9B — Cena da forja** (sem PROMPT BASE; aparece no topo da tela da forja):
```
Ilustração horizontal 1024x400 no estilo cartoon de brinquedo, cores saturadas: uma oficina de ferreiro de brinquedo dentro de um quarto de criança. No centro uma bigorna de ferro grande sobre um toco de madeira, um martelo dourado apoiado nela, atrás uma fornalha de tijolos com fogo laranja forte e brasas, ferramentas de brinquedo penduradas na parede de madeira, faíscas no ar. Iluminação quente da fornalha. Sem personagens, sem texto, sem moldura.
```

**9C — Martelada (efeito)** (com PROMPT BASE):
```
Sprite sheet de efeito de martelada numa bigorna, vista de frente: uma linha com 4 quadros de 128x128 pixels, todos do mesmo tamanho, centralizados. Quadro 1: martelo dourado erguido sobre a bigorna. Quadro 2: martelo descendo com rastro de movimento. Quadro 3: martelo batendo na bigorna com uma explosão de faíscas laranjas e amarelas. Quadro 4: faíscas se espalhando e brilho branco no ponto da batida. Fundo rosa chapado #FF00FF.
```

## APP E GITHUB (10A e 10B)

**10A — Ícone do aplicativo** (sem PROMPT BASE; aparece na tela do celular):
```
Ícone de aplicativo de jogo mobile, quadrado 1024x1024, estilo cartoon de brinquedo com cores muito saturadas e contorno escuro grosso, iluminação brilhante. No centro, bem grande, uma bolinha ninja azul-escura redonda e brilhante com faixa prateada na testa e fitas azuis esvoaçando, olhos determinados, dando uma investida para a frente com rastro de velocidade. Atrás dela, bolinhas de brinquedo coloridas (vermelha, amarela, verde) voando como bolas de sinuca rebatidas, faíscas e estrelinhas. Fundo de madeira laranja quente de baú de brinquedos com um brilho radial dourado atrás do personagem. Composição centralizada que funcione bem pequena, sem texto, sem letras, sem moldura, preenchendo o quadrado inteiro até as bordas.
```

**10B — Capa do jogo** (sem PROMPT BASE; vai no topo da página do GitHub):
```
Ilustração horizontal 1280x640, capa de jogo mobile no estilo cartoon de brinquedo, cores muito saturadas. Uma arena de mesa de sinuca de madeira com borda de borracha vermelha, vista de cima em 3/4, dentro de um quarto de criança com brinquedos. No centro, um time de heróis bolinhas redondas com rosto: uma bolinha ninja azul, uma bolinha lutadora laranja com faixa vermelha, uma bolinha de futebol, um ímã vermelho com olhos, um dado sorridente. Eles enfrentam inimigos de brinquedo (gelecas, soldados de blocos coloridos) e um gigante feito de blocos de montar ao fundo. Faíscas, bolinhas voando e rastros de movimento. Deixe o terço superior mais limpo para o título. Sem texto, sem letras.
```

## EQUIPAMENTOS COM EFEITO (11A a 11C) ✔ NO JOGO, falta só a arte
Agora arma, armadura e amuleto **incomuns ou melhores** podem vir com **1 efeito especial**. A chance aumenta com a raridade: 25% no incomum, 50% no raro, 80% no épico e 100% no lendário. O efeito fica mais forte quanto mais raro o item.
O nome mostra o efeito (ex.: *KATANA DE FOGO*, *MANTO SOMBRIO DA BOLHA*), e na mochila aparece uma **bolinha colorida** no canto do item. Enquanto a arte não chega, o item usa o ícone normal; quando você mandar, cada efeito ganha o seu.

| Arma (ao acertar) | Armadura (proteção) | Amuleto (ao derrotar) |
|---|---|---|
| **DE FOGO**: queima | **DE ESPINHOS**: quem te acerta leva dano | **DA EXPLOSÃO**: o inimigo explode |
| **DE GELO**: deixa lento | **DA SOMBRA**: chance de desviar | **DO CORAÇÃO**: chance de curar |
| **DO RAIO**: raio pula em 3 inimigos | **DA BOLHA**: bloqueia 1 golpe a cada X s | **DO COMBO**: mais dano com combo alto |
| **DE SANGUE**: dano vira vida | **DE PEDRA**: menos dano recebido | **DA AMPULHETA**: abate recarrega o dash |
| **DE CHUMBO**: chance de atordoar | **DO FÔLEGO**: cura sozinho com pouca vida | |
| **DO CARRASCO**: mais dano em quem tem pouca vida | | |

Use o **PROMPT BASE** antes de cada um. **Fundo ROSA #FF00FF** (tem item verde e o verde sumiria).

**11A — 6 armas com efeito:**
```
Folha de 6 ícones de arma de RPG em pixel art 16-bit, cada arma vista de lado na diagonal (cabo embaixo à esquerda, ponta em cima à direita), brilho na cor do efeito em volta. Uma linha com 6 quadros de 96x96 pixels, todos do mesmo tamanho, cada arma centralizada sem encostar na borda. Fundo rosa chapado #FF00FF.
1) Espada com a lâmina pegando fogo, chamas laranja e amarelas.
2) Espada de gelo azul-claro transparente com cristais e flocos de neve.
3) Lança dourada com raios amarelos elétricos saindo da ponta.
4) Adaga vermelho-escura com gotas vermelhas e brilho vermelho (vampiro).
5) Martelo de guerra pesado de chumbo cinza-escuro com estrelinhas de tontura em volta.
6) Machado de carrasco roxo-escuro com uma aura roxa e um pequeno crânio no cabo.
```

**11B — 5 armaduras com efeito:**
```
Folha de 5 ícones de armadura de RPG em pixel art 16-bit, peitoral visto de frente, brilho na cor do efeito em volta. Uma linha com 5 quadros de 96x96 pixels, todos do mesmo tamanho, cada armadura centralizada sem encostar na borda. Fundo rosa chapado #FF00FF.
1) Armadura verde de casca de cacto, coberta de espinhos pontudos.
2) Manto de sombra roxo-escuro meio transparente, com fumaça escura nas bordas.
3) Armadura azul-clara dentro de uma bolha de sabão brilhante com reflexo branco.
4) Armadura de pedra cinza feita de blocos de rocha com musgo nas frestas.
5) Colete verde-claro com uma folha brilhante no peito e partículas de cura verdes subindo.
```

**11C — 4 amuletos com efeito:**
```
Folha de 4 ícones de amuleto de RPG em pixel art 16-bit, pingente visto de frente com corrente curta em cima, brilho na cor do efeito em volta. Uma linha com 4 quadros de 96x96 pixels, todos do mesmo tamanho, cada amuleto centralizado sem encostar na borda. Fundo rosa chapado #FF00FF.
1) Pingente de bomba preta redonda com pavio aceso e faíscas laranja.
2) Pingente de coração vermelho de cristal brilhante.
3) Pingente dourado em forma de estrela com chamas amarelas de fúria.
4) Pingente de ampulheta azul-clara com areia brilhante caindo.
```

---

## ÁREA NOVA RECOMENDADA — FLIPERAMA NEON (área 7, depois do Templo Maia)

**A ideia:** o herói cai **dentro de uma máquina de fliperama de brinquedo**, toda em luz neon. É a área que mais combina com a física de sinuca: tudo quica.

**O que tem de novo na mesa**
- **Palhetas (flippers)** nos dois cantos de baixo: batem sozinhas de tempos em tempos e **arremessam** quem estiver em cima (inimigo ou você). Inimigo arremessado contra a parede toma dano grande.
- **Alvos de luz:** 3 alvos na borda. Acertar os 3 com inimigos arremessados acende o **JACKPOT**: chuva de moedas por 5 segundos.
- **Rampas de neon:** faixas no chão que aceleram quem passa por cima (dá para usar no dash).

**Inimigos**
| Inimigo | O que faz |
|---|---|
| **Bolinha de Aço** | pesada: quase não é empurrada, mas quando você consegue arremessar, derruba tudo no caminho. |
| **Robô de Corda** | anda reto até bater na parede e muda de direção; explode em molas ao morrer. |
| **Ficha Saltitante** | uma ficha de fliperama que pula em zigue-zague e rouba moedas do chão. |

**Semi-chefe — PALHAÇO DE MOLA (onda 3):** sai de uma caixa-surpresa, estica o pescoço de mola para dar cabeçadas de longe e solta confete que deixa a tela piscando.

**Chefe — MÁQUINA DE GARRA:** uma máquina de pegar bichinho gigante. A garra desce, **agarra um inimigo e joga em você** (ou te agarra, se você ficar parado). Fica vulnerável quando a garra bate no chão. Na metade da vida, liga o **modo multibola**: 3 bolas de aço rolando pela arena.

**Prêmio de fim de área — CONJUNTO NEON** (3 peças): com as 3 equipadas, toda tabela solta um raio de neon.

### Imagens do Fliperama Neon
Mesmas regras do Templo Maia. Para os de pixel art, cole antes o **PROMPT BASE**. Me mande cada imagem com o código (ex.: "12D").

**12A — Chão do fliperama** (sem PROMPT BASE):
```
Textura quadrada de chão vista exatamente de cima (sem perspectiva), 1024x1024 pixels, para o piso de uma arena de jogo mobile no estilo brinquedo colorido e cartoon. O tampo de uma máquina de fliperama: fundo azul-escuro brilhante com desenhos de estrelas, setas e círculos em linhas de neon rosa, azul-ciano e amarelo, alguns círculos de luz apagados espalhados, uma grande estrela de neon no centro. Iluminação uniforme, sem palhetas, sem bolas, sem personagens, sem texto, sem moldura.
```

**12B — Fundo da tela** (sem PROMPT BASE):
```
Ilustração vertical 1080x1920 no estilo cartoon de brinquedo, cores saturadas: o interior de um fliperama de brinquedo à noite, com máquinas de fliperama e de pegar bichinho iluminadas em neon rosa, azul e amarelo, fios de luzinhas no teto, fichas douradas espalhadas no chão. A metade de baixo da imagem é mais escura e simples (vão ficar botões por cima). Sem personagens, sem texto, sem logos de marcas.
```

**12C — Ilha do mapa** (com PROMPT BASE; anexe `interface/templo/is_templo.png` e comece com "Copiando o estilo dessa ilha,"):
```
Copiando o estilo dessa ilha, faça uma ilha flutuante com uma pequena máquina de fliperama de brinquedo em cima, com luzes neon rosa e azul acesas, uma ficha dourada gigante encostada nela e luzinhas coloridas penduradas na rocha embaixo. Mesmo tamanho e mesma vista da ilha de exemplo, um quadro só, fundo rosa chapado #FF00FF.
```

**12D — Palheta e alvos** (com PROMPT BASE):
```
Folha de objetos de fliperama vistos de cima. Uma linha com 4 quadros de 96x96 pixels: 1) palheta de fliperama vermelha com borda branca, em repouso, apontando para a direita; 2) a mesma palheta levantada (batendo); 3) alvo redondo de luz apagado (cinza com borda de metal); 4) o mesmo alvo aceso em amarelo brilhante. Fundo verde chapado #00FF00.
```

**12E — Bolinha de Aço** (com PROMPT BASE; troque o fundo verde por ROSA #FF00FF, por causa do reflexo):
```
Inimigo: bola de aço de fliperama prateada e espelhada, com olhinhos bravos e sobrancelhas grossas, reflexo de luz neon rosa e azul na superfície. Uma linha com 4 quadros de 64x64 pixels rolando para a direita (o reflexo gira).
```

**12F — Robô de Corda** (com PROMPT BASE):
```
Inimigo: robozinho de lata de brinquedo antigo, corpo quadrado vermelho com rebites, antena com bolinha, chave de corda girando nas costas, olhos redondos amarelos, virado para a direita. Uma linha com 4 quadros de 64x64 pixels andando (pernas duras alternando, chave de corda girando).
```

**12G — Ficha Saltitante** (com PROMPT BASE):
```
Inimigo: ficha de fliperama dourada redonda com uma estrela gravada no meio, olhinhos espertos e perninhas de mola, virada para a direita. Uma linha com 4 quadros de 64x64 pixels pulando (1 agachada na mola, 2 subindo, 3 no alto girando, 4 caindo).
```

**12H — Palhaço de Mola, semi-chefe** (com PROMPT BASE):
```
Semi-chefe: caixa-surpresa de brinquedo listrada de roxo e amarelo com um palhaço de cabeça redonda saindo numa mola, nariz vermelho, cabelo azul, sorriso travesso (fofo, não assustador). Uma linha com 4 quadros de 112x112 pixels: 1) só a caixa fechada tremendo; 2) palhaço saltando da caixa; 3) pescoço de mola esticado para a direita dando cabeçada; 4) jogando confete colorido.
```

**12I — Máquina de Garra, chefe** (com PROMPT BASE):
```
Chefe gigante: máquina de pegar bichinho de brinquedo com cara, caixa de vidro rosa e azul com luzes neon, dois olhos de tela digital no painel, cheia de bichinhos de pelúcia dentro, e uma garra de metal dourada pendurada em cima. Uma linha com 4 quadros de 160x160 pixels: 1 e 2 parada (luzes piscando); 3 a garra descendo aberta; 4 a garra fechada batendo no chão com poeira.
```

**12J — Conjunto Neon** (com PROMPT BASE; fundo ROSA #FF00FF):
```
Folha de 3 ícones de item épico de jogo, vistos de frente, com brilho roxo em volta. Uma linha com 3 quadros de 96x96 pixels, todos com tubos de luz neon rosa e azul: 1) espada de tubo de neon; 2) jaqueta de fliperama com luzes neon; 3) amuleto em forma de ficha de fliperama dourada com neon.
```

## Ordem sugerida
0. **Templo Maia** ✔ NO JOGO. Falta REFAZER, **com fundo verde chapado #00FF00 e sem cenário atrás**: **6F** Guardião, **6G** Bruxo, **6H** Rei Ch'o e **6I** Ídolo (por enquanto usam desenhos provisórios). Também refazer o **3A** Mestre Bola 8 com fundo verde (o branco não recorta bem).
1. ~~**1A** Desafio do Dia~~ ✔ FEITO
2. **5A** Recordes (rápido e prende)
3. **2A** Caçapas
4. **3A** Mestre Bola 8
5. **4B** Armas evoluídas
6. **4A** Formas evoluídas (um herói por vez)

## Já feito
- Pião refeito, física de sinuca, mesa com para-choques e pinos, 6 cartas de sinuca.
- Tora com PUNHOS, Faísca com CHOQUE e chapéus encaixados na cabeça.
- Arma própria para Raika, Boing, Pião, Ímã, Dado e Bolha, mais a aura dos épicos e da lendária.
- Cores de raridade em todo o jogo (comum, incomum, raro, épico, lendário, mítico, deus e demônio).
- **Desafio do Dia** (1A): botão no menu, 6 regras, prêmio diário e sequência de dias.
- **Templo Maia** (6A–6E, 6J) e **Recordes no menu** (5A).
- **Caçapas** (item 2): 6 buracos na mesa, ouro em dobro ao encaçapar e missão nova. Por enquanto o desenho é feito em código; quando você gerar o **2A**, eu troco pela arte.
- **Evolução dos heróis:** arma evoluída no NV 10 para os 9 heróis (4B) e forma evoluída no NV 20 para **Tora de Fogo** e **Kaze Tempestade** (4A). Para os outros ganharem a forma do NV 20, falta gerar o 4A de cada um.

---

## ABISMO GELADO (13A a 13N) ✔ NO JOGO (fontes em `interface/abismo/`, 13K dispensada) — modo de fim de jogo
O Abismo vira um lugar próprio: **o porão congelado dos brinquedos esquecidos**. A dificuldade fica entre o Difícil e o Impossível, não aparece escrita, mas se sente logo na primeira onda e piora a cada onda.
- **Chefes exclusivos:** o DRAGÃO DE GELO e o DRAGÃO-ESQUELETO DE BRINQUEDO (um a cada 6 ondas, alternando).
- **ANEL (espaço novo, o 4º):** só existe no Abismo. É fabricado com materiais raros: Pedras do Abismo (ondas fundas), Escamas de Gelo (Dragão de Gelo) e Ossos de Plástico (Dragão-Esqueleto). Não substitui nada: com ele você vai além do que já tem.
- **Cartas do Abismo:** raríssimas, aparecem só dentro da partida no Abismo, na escolha de melhoria. Cada uma muda o jeito de jogar.

Me mande cada imagem com o código (ex.: "13A"). Para os de pixel art, cole antes o **PROMPT BASE**.

**13A — Dragão de Gelo, movimento** (com PROMPT BASE):
```
Chefe gigante: dragão de gelo de brinquedo, corpo de cristal de gelo azul-claro e branco translúcido, chifres e espinhos de pingente de gelo, asas grandes de gelo fino como vitral, olhos azul-ciano brilhantes, flocos de neve caindo do corpo, cara brava mas no estilo fofo de brinquedo. Virado para a direita. Uma linha com 4 quadros de 192x192 pixels: 1 e 2 parado batendo as asas (asas em cima, asas embaixo); 3 e 4 andando (pata da frente esquerda, pata da frente direita).
```

**13B — Dragão de Gelo, ataques** (com PROMPT BASE; anexe a 13A e comece com "Copiando esse dragão,"):
```
Copiando esse dragão, mesmo tamanho e mesma posição. Uma linha com 4 quadros de 192x192 pixels: 1) enchendo o peito, boca fechada, brilho azul na garganta; 2) boca bem aberta soltando um sopro de gelo azul e branco para a direita; 3) asas abertas para cima prestes a bater no chão; 4) asas batendo no chão com cristais de gelo saindo em volta.
```

**13C — Dragão-Esqueleto de Brinquedo, movimento** (com PROMPT BASE):
```
Chefe gigante: dragão-esqueleto de brinquedo feito de ossos de plástico branco-amarelado com parafusos e juntas de encaixe aparentes, como um kit de montar, crânio grande com dentes de plástico, olhos de fogo roxo brilhante, asas de osso com retalhos de pano roxo rasgado, cauda de vértebras. Nada de cor verde no personagem. Virado para a direita. Uma linha com 4 quadros de 192x192 pixels: 1 e 2 parado batendo as asas (asas em cima, asas embaixo); 3 e 4 andando (pata da frente esquerda, pata da frente direita).
```

**13D — Dragão-Esqueleto de Brinquedo, ataques** (com PROMPT BASE; anexe a 13C e comece com "Copiando esse dragão,"):
```
Copiando esse dragão, mesmo tamanho e mesma posição. Uma linha com 4 quadros de 192x192 pixels: 1) crânio abrindo a boca com fogo roxo acumulando dentro; 2) soltando uma rajada de fogo roxo para a direita; 3) desmontando: ossos se soltando e voando para os lados; 4) se remontando com os ossos voltando ao lugar e brilho roxo nas juntas.
```

**13E — Efeitos dos dragões** (com PROMPT BASE):
```
Folha de efeitos de jogo. Uma linha com 4 quadros de 64x64 pixels: 1) estilhaço de gelo azul pontudo voando para a direita; 2) bola de sopro de gelo branca e azul com flocos de neve; 3) osso de plástico branco girando; 4) bola de fogo roxo com rastro.
```

**13F — Soldadinho-Esqueleto, inimigo** (com PROMPT BASE):
```
Inimigo: soldadinho de brinquedo esqueleto de plástico branco, com capacete de lata enferrujado, escudo redondo de tampa de pote e espadinha de plástico, olhos roxos brilhantes, virado para a direita. Uma linha com 4 quadros de 64x64 pixels andando.
```

**13G — Morcego de Gelo, inimigo** (com PROMPT BASE):
```
Inimigo: morcego de brinquedo feito de cristal de gelo azul-claro, asas finas de gelo, olhinhos brancos brilhantes e presinhas, flocos de neve em volta, virado para a direita. Uma linha com 4 quadros de 64x64 pixels voando (asas em cima, no meio, embaixo, no meio).
```

**13H — Golem de Brinquedos Congelados, inimigo grande** (com PROMPT BASE):
```
Inimigo grande: monstro feito de brinquedos velhos congelados num bloco de gelo (ursinho, carrinho, blocos de montar e um pião presos dentro do gelo), braços grossos de gelo, olhos azuis brilhantes, virado para a direita. Uma linha com 4 quadros de 112x112 pixels: 1 e 2 andando pesado; 3 braço levantado; 4 socando o chão com gelo espirrando.
```

**13I — Chão do Abismo** (sem PROMPT BASE):
```
Textura quadrada de chão vista exatamente de cima (sem perspectiva), 1024x1024 pixels, para o piso de uma arena de jogo mobile no estilo brinquedo cartoon com pixel art. O chão de um porão escuro e congelado: tábuas de madeira velha cobertas por gelo azulado e geada, rachaduras com brilho roxo fraco, pecinhas de brinquedo quebradas e ossinhos de plástico presos no gelo, neve acumulada nos cantos. Escuro, azul e roxo, iluminação uniforme, sem personagens, sem texto, sem moldura.
```

**13J — Fundo da tela do Abismo** (sem PROMPT BASE):
```
Ilustração vertical 1080x1920 no estilo cartoon de brinquedo, cores escuras e frias: um porão gigante e congelado cheio de brinquedos esquecidos, uma escada de madeira descendo para a escuridão, estalactites de gelo no teto, olhos roxos brilhando lá no fundo e a silhueta de um grande dragão de gelo dormindo ao longe. A metade de baixo da imagem é mais escura e simples (vão ficar botões por cima). Sem personagens em primeiro plano, sem texto.
```

**13K — Ilha do Abismo no mapa** (com PROMPT BASE; anexe `interface/templo/is_templo.png` e comece com "Copiando o estilo dessa ilha,"):
```
Copiando o estilo dessa ilha, faça uma ilha flutuante escura e congelada com um buraco fundo no meio que brilha roxo lá dentro, estalactites de gelo penduradas embaixo da rocha, ossos de brinquedo espalhados e a cauda de um dragão de gelo saindo do buraco. Mesmo tamanho e mesma vista da ilha de exemplo, um quadro só, fundo rosa chapado #FF00FF.
```

**13L — Os 4 Anéis do Abismo** (com PROMPT BASE; anexe `interface/templo/rq_mascara.png`; fundo ROSA):
```
Copiando o estilo desse ícone, faça uma folha de 4 ícones de anel lendário de jogo, vistos de frente, cada um dentro de um quadrado escuro com borda dourada e brilho laranja em volta. Uma linha com 4 quadros de 96x96 pixels, separados por fundo rosa chapado #FF00FF.
1) ANEL DE GELO ETERNO: anel de prata com um cristal de gelo azul em forma de floco de neve, soltando névoa fria.
2) ANEL DE OSSO: anel feito de uma vértebra de plástico branco com uma pedra roxa brilhante no meio.
3) ANEL DO VAZIO: anel preto de metal com um buraco negro roxo girando no lugar da pedra.
4) ANEL DO DRAGÃO: anel dourado em forma de dragão mordendo a própria cauda, metade de gelo azul e metade de osso, olhos de rubi.
```

**13M — Materiais do Abismo** (com PROMPT BASE; anexe `interface/templo/rq_mascara.png`; fundo ROSA):
```
Copiando o estilo desse ícone, faça uma folha de 3 ícones de material de jogo, vistos de frente, sem quadrado em volta, só o objeto com brilho suave. Uma linha com 3 quadros de 96x96 pixels, separados por fundo rosa chapado #FF00FF.
1) PEDRA DO ABISMO: pedra preta lapidada com veios de cristal roxo brilhante e geada nas pontas.
2) ESCAMA DE GELO: escama grande de dragão feita de cristal de gelo azul-claro, brilhando.
3) OSSO DE PLÁSTICO: osso de brinquedo branco-amarelado com um parafuso e brilho roxo nas pontas.
```

**13N — Cartas do Abismo** (sem PROMPT BASE; anexe `interface/cartas/cd_taco.png` e comece com "Copiando o estilo dessa carta,"):
```
Copiando o estilo dessa carta, faça uma folha com 4 cartas do mesmo tamanho e mesmo formato, lado a lado numa linha, com moldura roxa escura e cristais de gelo nos cantos (cartas raríssimas), sem texto, fundo rosa chapado #FF00FF entre elas.
1) NEVASCA ETERNA: um floco de neve gigante azul congelando bolinhas inimigas.
2) EXÉRCITO DE OSSOS: esqueletos de brinquedo levantando do chão com olhos roxos.
3) BURACO NEGRO: um redemoinho roxo e preto puxando bolinhas para dentro.
4) CORAÇÃO DE DRAGÃO: um coração de cristal metade gelo azul, metade fogo roxo, pulsando.
```

---

## 14A — Céu do mapa no modo IMPOSSÍVEL (noite pesada) ✔ NO JOGO (`interface/mapa_novo/isky_imp.png`)
Com PROMPT BASE não; anexe `interface/mapa_novo/isky_dia.png` (o céu de dia atual) e comece com "Copiando o estilo e o enquadramento desse céu,".
```
Copiando o estilo e o enquadramento desse céu, faça a versão de NOITE PESADA, mesma pixel art, mesmo tamanho vertical (384x688, ou o dobro 768x1376 mantendo a mesma proporção). No lugar do sol, uma lua cheia vermelho-sangue no alto, com brilho vermelho fraco em volta. Céu quase preto no topo indo para roxo-escuro e vinho no meio e azul-petróleo bem escuro embaixo. Nuvens pesadas cinza-chumbo e roxas, com a borda iluminada de vermelho pela lua. Poucas estrelas apagadas. As ilhotas pequenas flutuando ao longe viram silhuetas pretas com brilho roxo fraco. Clima sombrio e ameaçador, mas ainda no estilo brinquedo do jogo. Sem personagens, sem texto, sem moldura.
```

---

## HERÓIS NOVOS (15A a 15G)
Para todos: cole o **PROMPT BASE**, anexe `sprites/borrilho_sprites.png` como modelo e comece com "Copiando o formato dessa folha,". Um herói por vez, mande com o código.
- **15A QUAC** (patinho de borracha, épico $45 mil): jato de gotas na direção do movimento; cartas mudam as gotas (perseguem, dividem, gigantes, atravessam, bumerangue). Habilidade Banho de Espuma (leque), golpe final Enchente.
- **15B DEDAL** (cavaleiro de costura, épico $45 mil): agulha corpo a corpo, dash que atravessa, acertos enchem a LINHA que cura. Habilidade Fio Puxado, golpe final Grande Costura.
- **15C AMENDOIM**: sem equipamentos, evolui a CASCA com almas; quanto menos vida, mais dano (até 3x). Habilidade Descascar (-20% vida, 6 s de fúria), golpe final Paçoca.
- **15D/15E GASPAR**: máscara de gás, solta pum (nuvens tóxicas) andando; quando a máscara cai, se transforma.
- **15F IOIÔ** (opcional): laça inimigos e arremessa nos outros.
- **15G**: armas que giram (agulha, gota, ioiô, nuvem de pum).

Os textos completos de cada folha estão na conversa de 01/12 (mesmo formato: 8 quadros de 80x80 numa linha; Gaspar em fundo ROSA #FF00FF).

### REGRA DOS HERÓIS (pedido do Marcelo, 01/12)
Todo herói tem o **mínimo de corpo** e lembra uma **forma simples: bola, quadrado ou triângulo** (o jogo é ARENA DAS BOLINHAS). Sem corpo de gente, sem braços e pernas compridos; no máximo mãozinhas ou pezinhos soltos e pequenos.
- 15A QUAC e 15B DEDAL ✔ NO JOGO (fontes em `interface/herois/`).
- 15C, 15D, 15E, 15F e 15G foram refeitos com essa regra (textos na conversa de 01/12; mesmo formato de 8 quadros de 80x80).

---

## MAPA 2 · ÁREA 8 — A MAÇÃ (16A a 16K) ✔ NO JOGO (fontes em `interface/maca/`)
O herói cai **dentro de uma maçã gigante de brinquedo**. Os inimigos são frutas que atacam, e várias **explodem** ao morrer. No meio da área aparecem **dois chefes juntos**: o **BANANUDO** e a **MAÇÃ BRAVA**. O chefão final é o **ABACATE**, com **duas vidas**: quando a primeira acaba, a casca racha e sai o **CAROÇO** furioso. Ele joga **meleca corrosiva** (poças verdes que queimam).

Como gerar:
- Uma imagem por vez, na ordem da lista.
- Onde diz **PROMPT BASE**, cole antes o PROMPT BASE de `Arena_RPG_Prompts_de_Assets.md`.
- Onde diz **fundo ROSA**, o texto já pede fundo rosa #FF00FF no lugar do verde (frutas verdes somem no fundo verde).
- Me mande cada imagem com o código (ex.: "16G").

**16A — Chão da arena** (sem PROMPT BASE)
```
Textura quadrada de chão vista exatamente de cima, sem perspectiva, 1024x1024 pixels, para o piso de uma arena de jogo mobile no estilo brinquedo cartoon. O miolo de uma maçã gigante: polpa branco-creme com textura úmida, algumas sementes marrons espalhadas, gotinhas de suco brilhando e um pouco de casca vermelha aparecendo só nos quatro cantos. Iluminação uniforme, sem personagens, sem texto, sem moldura.
```

**16B — Fundo da tela** (sem PROMPT BASE)
```
Ilustração vertical 1080x1920 no estilo cartoon de brinquedo, com cores saturadas. O interior de uma maçã gigante mordida: paredes de polpa creme e casca vermelha, sementes enormes penduradas no teto e, pelo buraco da mordida, uma fruteira de cozinha lá fora com frutas bravas espiando para dentro. A metade de baixo da imagem é mais escura e mais simples, porque vão ficar botões por cima. Sem personagens em primeiro plano, sem texto.
```

**16C — Ilha do mapa** (com PROMPT BASE; anexe `interface/templo/is_templo.png`)
```
Copiando o estilo dessa ilha, faça uma ilha flutuante com uma maçã vermelha gigante mordida em cima, uma portinha de madeira dentro da mordida, um cabinho com uma folha verde no topo e frutinhas pequenas espalhadas na grama em volta. Mesmo tamanho e mesma vista da ilha de exemplo, um quadro só, fundo rosa chapado #FF00FF.
```

**16D — Morango kamikaze, inimigo** (com PROMPT BASE)
```
Inimigo: morango vermelho de brinquedo com carinha brava, sementinhas amarelas e um pavio aceso saindo da folhinha verde do topo, virado para a direita. Uma linha com 4 quadros de 64x64 pixels correndo (quicando, com faíscas no pavio).
```

**16E — Cacho de uva, inimigo** (com PROMPT BASE)
```
Inimigo: cacho de uvas roxas de brinquedo, cada uva com uma carinha travessa, cabinho marrom no topo, virado para a direita. Uma linha com 4 quadros de 64x64 pixels quicando (achata ao cair, estica ao subir).
```

**16F — Limão azedo, inimigo** (com PROMPT BASE; fundo ROSA)
```
Inimigo: limão verde de brinquedo com cara muito azeda (olhos espremidos e boquinha torta), virado para a direita. Fundo rosa chapado #FF00FF. Uma linha com 4 quadros de 64x64 pixels: 1 a 3 andando, 4 cuspindo um jato de suco amarelo-esverdeado para a direita.
```

**16G — BANANUDO, chefe** (com PROMPT BASE)
```
Chefe gigante: banana amarela de brinquedo musculosa e convencida, de óculos escuros e sorriso confiante, virada para a direita. Uma linha com 4 quadros de 160x160 pixels: 1 e 2 parado flexionando os braços; 3 girando como um bumerangue; 4 escorregando numa casca de banana.
```

**16H — MAÇÃ BRAVA, chefe** (com PROMPT BASE)
```
Chefe gigante: maçã vermelha de brinquedo com uma mordida, cara furiosa e uma minhoca de chapeuzinho saindo pelo buraco, virada para a direita. Uma linha com 4 quadros de 160x160 pixels: 1 e 2 parada quicando; 3 rolando como uma bola de boliche; 4 cuspindo sementes para a direita.
```

**16I — ABACATE, chefão final, 1ª vida** (com PROMPT BASE; fundo ROSA)
```
Chefão gigante: abacate de brinquedo com casca verde-escura e rugosa, cara de vilão com sobrancelhas grossas e sorriso malvado, bracinhos curtos, virado para a direita. Fundo rosa chapado #FF00FF. Uma linha com 4 quadros de 192x192 pixels: 1 e 2 parado, balançando de leve; 3 jogando uma bola de meleca verde de guacamole para a direita; 4 a casca rachando, com luz saindo pelas rachaduras.
```

**16J — CAROÇO, chefão final, 2ª vida** (com PROMPT BASE; fundo ROSA)
```
Chefão: o caroço do abacate, uma bola marrom e lisa com olhos vermelhos furiosos e pedaços de polpa verde grudados, virado para a direita. Fundo rosa chapado #FF00FF. Uma linha com 4 quadros de 160x160 pixels: 1 e 2 quicando bravo; 3 girando rápido com rastro; 4 batendo no chão com meleca verde espirrando em volta.
```

**16K — Efeitos** (com PROMPT BASE; fundo ROSA)
```
Folha de efeitos de jogo vistos de cima. Fundo rosa chapado #FF00FF. Uma linha com 4 quadros de 64x64 pixels: 1) poça de meleca verde corrosiva borbulhando; 2) casca de banana caída no chão; 3) semente de maçã marrom voando; 4) gota de suco de limão amarelo-esverdeada.
```

**16L — Conjunto da MAÇÃ** ✔ NO JOGO (com PROMPT BASE; anexe `interface/templo/rq_mascara.png`; fundo ROSA)
```
Copiando o estilo desse ícone, faça uma folha de 3 ícones de item épico de jogo, vistos de frente, cada um dentro de um quadrado escuro com borda e brilho roxo em volta. Uma linha com 3 quadros de 96x96 pixels, separados por fundo rosa chapado #FF00FF.
1) ESPADA DE CASCA DE BANANA: uma espada curva feita de casca de banana amarela, com o cabo marrom do talo da banana e uma gota de meleca verde na ponta.
2) CASCA DE ABACATE: uma armadura peitoral feita da casca verde-escura e rugosa de um abacate, com o miolo verde-claro por dentro e o caroço marrom como escudo no centro.
3) SEMENTE DOURADA: uma semente de maçã dourada e brilhante pendurada num cordão vermelho, com uma folhinha verde.
```

---

## VOLTAR SEMPRE (17A a 17C) — imagens das novidades de 02/12
O jogo já funciona sem estas imagens: hoje usa desenhos simples e emojis no lugar. Quando a imagem chegar, ela substitui o desenho.

**17A — Bolinha Dourada (evento surpresa)** (com PROMPT BASE; fundo ROSA)
```
Uma bolinha dourada de brinquedo, brilhante e lisa, com carinha feliz e marota, olhinhos fechados de rir, pequenas faíscas brancas em volta, vista de cima em leve ângulo. Fundo rosa chapado #FF00FF. Uma linha com 4 quadros de 96x96 pixels: 1 e 2 quicando de leve; 3 piscando um olho; 4 com o brilho mais forte.
```

**17B — Cartas MALDITAS** (estilo das cartas de sinuca; anexe `interface/cartas/` de uma carta de sinuca como modelo; fundo ROSA)
```
Copiando o estilo desse ícone de carta, faça uma folha de 6 ícones de carta MALDITA de jogo, estilo cartoon, cada um dentro de um quadrado arredondado vinho-escuro com borda vermelha brilhante e uma caveirinha de brinquedo pequena no canto. Uma linha com 6 quadros de 128x128 pixels, separados por fundo rosa chapado #FF00FF.
1) CANHÃO DE VIDRO: um canhãozinho de brinquedo feito de vidro, rachado, disparando uma bola.
2) PRESSA LOUCA: um tênis de brinquedo com asas e raios, soltando fumaça.
3) SANGUE QUENTE: um termômetro de brinquedo estourando de tão quente, com chamas.
4) GANÂNCIA: um cofrinho de porquinho transbordando moedas, com olhos de cifrão.
5) BRAÇO PESADO: um martelo de brinquedo gigante e pesado, afundando o chão.
6) ARMA GIGANTE: uma espada de brinquedo enorme, maior que o quadro, presa com fita adesiva.
```

**17C — Ícones das SINERGIAS** (opcional; mesmo estilo das cartas de sinuca, borda AZUL-CIANO brilhante; fundo ROSA)
```
Copiando o estilo desse ícone de carta, faça uma folha de 10 ícones de carta especial de COMBINAÇÃO, estilo cartoon, cada um dentro de um quadrado arredondado azul-escuro com borda ciano brilhante e um raio pequeno no canto. Duas linhas de 5 quadros de 128x128 pixels, separados por fundo rosa chapado #FF00FF.
1) TACADA ELÁSTICA: um taco de sinuca feito de elástico esticado. 2) BARRIL DE PÓLVORA: um barril de brinquedo com pavio aceso. 3) MESTRE DA SINUCA: uma bola 8 com cartola. 4) GOLPE CERTEIRO: um alvo com dardo no centro. 5) CORAÇÃO DE BORRACHA: um coração de borracha quicando.
6) MODO TURBO: uma bolinha com turbina de foguete. 7) BOLSO FURADO: um bolso de calça com moedas caindo. 8) TANQUE DE BRINQUEDO: um tanquezinho de lata. 9) LIQUIDIFICADOR: um liquidificador de brinquedo girando. 10) VARAL GIGANTE: um varal comprido com meias penduradas.
```

---

## MÚSICAS DE FUNDO (18A a 18H) — gerar no Gemini (Criar música) · 18A–18D ✔ NO JOGO (pasta `musica/`)
Dicas: peça **só instrumental**, use o modo que gera a faixa mais longa, baixe em **MP3** e me mande dizendo o código (ex.: "18B grama"). Eu corto para emendar em loop.
Estilo comum (cole no começo de todas): *"Música instrumental para jogo de celular, sem voz e sem letra. Clima de brinquedos ganhando vida num quarto de criança. Feita para tocar em loop, sem final marcante."*

- **18A — Menu:** `Calma e aconchegante, 90 BPM, caixinha de música, xilofone de brinquedo, ukulele e um baixo macio. Sensação de abrir a caixa de brinquedos.`
- **18B — Sala de Brinquedos (área 1):** `Alegre e saltitante, 125 BPM, xilofone, palmas, piano de brinquedo e bateria leve. Ação divertida, não agressiva.`
- **18C — Caixa de Areia / Templo:** `Aventura no deserto, 115 BPM, marimba, flauta de madeira, bongôs e tambores pequenos.`
- **18D — Gelo:** `Brilhante e fria, 100 BPM, celesta, sininhos, sintetizador suave e baixo pulsante.`
- **18E — Vulcão / Lava:** `Tensa e rápida, 140 BPM, guitarra de brinquedo distorcida, tambores fortes, órgão de brinquedo.`
- **18F — Fliperama Neon:** `Synthwave de fliperama dos anos 80, 130 BPM, sintetizadores brilhantes, bateria eletrônica, sons de bip.`
- **18G — Chefe:** `Épica e urgente, 155 BPM, orquestra de brinquedos, tambores pesados, metais curtos e coral sem palavras.`
- **18H — Abismo Gelado:** `Sombria e misteriosa, 95 BPM, caixinha de música desafinada, vento, sinos graves e baixo profundo.`

## EFEITOS SONOROS GRÁTIS (licença CC0, pode usar sem dar crédito)
- Kenney **Interface Sounds** (100 cliques e confirmações para os menus): https://kenney.nl/assets/interface-sounds
- Kenney **Impact Sounds** (batidas de plástico, madeira e metal para os golpes): https://kenney.nl/assets/impact-sounds
- Kenney **UI Audio** (botões e chaves): https://kenney.nl/assets/ui-audio

## CARTAS DA BOLHA (19A)
Anexe `interface/cartas/cd_taco.png` como modelo.

```
Copiando o estilo desse ícone de carta, faça uma folha de 6 ícones de carta de jogo, estilo cartoon de brinquedo, contorno marrom-escuro grosso (#3a1608), cada um dentro de um quadrado arredondado azul-claro com borda branca brilhante e duas bolhinhas de sabão no canto. Uma linha com 6 quadros de 128x128 pixels, todos do mesmo tamanho, cada desenho centralizado sem encostar na borda, separados por fundo rosa chapado #FF00FF. Sem texto, sem números, sem marca d'água. Na ordem: 1) bolha de sabão quicando numa parede, com setas de movimento em zigue-zague; 2) espuma grossa e pegajosa estourando e grudando em volta; 3) bolha com raios elétricos amarelos em volta; 4) bolha verde de ácido pingando numa poça; 5) sabonete rosa soltando muitas bolhas; 6) bolha com um laço de presente e um pequeno escudo azul dentro.
```
