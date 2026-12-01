# Arena das Bolinhas: Crônicas — Prompts de assets para o Gemini

O jogo já funciona inteiro com arte gerada por código. Estes prompts servem para trocar essa arte por sprites desenhados, um por vez. Quando gerar uma folha, me mande a imagem: eu meço os quadros e ligo no jogo, como fazemos no World Fight.

## Como usar

1. Cole o **PROMPT BASE** e depois o prompt do asset, na mesma mensagem.
2. O Gemini não faz fundo transparente direito. Por isso todo prompt pede **fundo verde chapado #00FF00**. Para criaturas verdes (Slime, Rei Slime) o prompt pede **magenta #FF00FF**. Eu removo a cor no código, como no Green Devil.
3. Se a folha sair torta (quadros de tamanhos diferentes), mande a imagem de volta com "copiando esse modelo, refaça com os quadros do mesmo tamanho e alinhados".
4. Gere uma animação por vez quando a folha tiver muitos quadros. O Gemini erra menos assim.

## PROMPT BASE (cole antes de todos)

```
Sprite sheet em pixel art 16-bit estilo arcade dos anos 90 (SNES / Neo Geo), vista de cima levemente inclinada (top-down 3/4), contorno preto de 1 pixel em tudo, paleta limitada e saturada, luz vindo de cima à esquerda, sombreamento com 3 a 4 tons e pontilhado leve, todos os quadros do mesmo tamanho, alinhados numa grade, com o personagem centralizado e com o pé na mesma altura em todos os quadros, fundo verde chapado #00FF00 sem degradê e sem sombra no chão, sem texto, sem números, sem marca d'água.
```

---

## 1. Inimigos (bolinhas)

Todos são "bolinhas" com personalidade: corpo redondo, olhos grandes e expressivos, virados para a direita. Tamanho de quadro: **48x48 pixels**.

### Slime
```
Criatura slime verde gelatinosa e redonda, brilhante como bala de goma, dois olhinhos pretos curiosos, gota escorrendo do lado. Uma linha com 8 quadros: 4 quadros andando pulando (achata e estica), 1 quadro levando dano (olhos em X, corpo branco piscando), 3 quadros morrendo (derrete numa poça e some). Fundo magenta chapado #FF00FF.
```

### Morcego
```
Bolinha roxa com orelhas pontudas e asas de morcego membranosas, olhos vermelhos brilhantes, dois caninos brancos. Uma linha com 8 quadros: 4 quadros batendo as asas (asas em cima, no meio, embaixo, no meio), 1 quadro de dano, 3 quadros morrendo (cai girando e vira fumaça).
```

### Golem
```
Golem de pedra cinza, corpo redondo e pesado com rachaduras e musgo verde no topo, dois punhos de pedra flutuando dos lados, olhos laranja brilhando como brasa. Quadro de 64x64. Uma linha com 9 quadros: 4 quadros andando devagar (punhos balançando), 2 quadros de soco no chão, 1 de dano, 2 morrendo (desmorona em pedregulhos).
```

### Arqueiro
```
Bolinha com capuz verde de caçador, rosto na sombra com dois olhos amarelos brilhando, arco de madeira na mão direita. Uma linha com 8 quadros: 3 quadros andando, 2 quadros puxando a corda do arco, 1 quadro soltando a flecha, 1 de dano, 1 caído.
```

### Bombinha
```
Bomba preta redonda e brilhante com caveira branca pintada, pavio aceso soltando faíscas, olhinhos malvados. Uma linha com 8 quadros: 4 quadros correndo (faísca muda de cor), 2 quadros piscando em vermelho prestes a explodir, 2 quadros inchando antes de estourar.
```

### Geleia e Geleinha
```
Geleia rosa translúcida e redonda com um único olho grande no centro e bolhas dentro do corpo. Uma linha com 8 quadros: 4 andando (achata e estica), 1 de dano, 3 se dividindo em duas geleias menores. Na segunda linha, a Geleinha: versão pequena (metade do tamanho), 4 quadros andando.
```

### Chifrudo
```
Bolinha vermelha de touro com dois chifres brancos curvados, focinho claro com argola dourada, sobrancelhas bravas. Uma linha com 9 quadros: 3 andando, 2 se preparando para investir (raspa o chão, solta fumaça pelo nariz), 3 correndo em investida (inclinado para frente, poeira atrás), 1 tonto depois de bater na parede (estrelinhas).
```

### Fantasma
```
Fantasma azul-claro semitransparente, cabeça redonda e saia ondulada embaixo, olhos ocos escuros, boca em "o". Uma linha com 8 quadros: 4 flutuando (a saia ondula), 2 sumindo (fica transparente e vira névoa), 2 reaparecendo.
```

### Xamã
```
Bolinha verde-azulada com máscara tribal de osso (listras vermelhas), cocar de penas vermelhas e amarelas, cajado de madeira com orbe verde brilhante. Uma linha com 8 quadros: 3 andando, 3 erguendo o cajado e soltando um anel de cura verde, 1 de dano, 1 caído.
```

### Cavaleiro
```
Bolinha com elmo de aço azulado cobrindo o corpo, viseira escura com dois olhos azuis brilhando, penacho vermelho no topo, rebites prateados. Escudo de energia azul em volta em quadros separados. Uma linha com 8 quadros: 4 andando (o penacho balança), 1 de dano, 1 com o escudo azul ativo, 2 com o escudo quebrando em cacos.
```

### Invocador
```
Bolinha de manto roxo escuro com capuz pontudo, rosto escondido com um único olho rosa brilhante, runas mágicas rosa flutuando em volta. Uma linha com 8 quadros: 4 flutuando (runas giram), 3 invocando (abre os braços, círculo mágico rosa no chão), 1 de dano.
```

### Versão elite (use em qualquer inimigo)
```
Copiando esse modelo, faça a versão ELITE do mesmo inimigo: 30% maior, contorno dourado em vez de preto, pequena coroa dourada, aura amarela suave em volta. Mesmos quadros e mesma ordem.
```

---

## 2. Chefes

Quadros de **128x128 pixels**. Gere cada linha separada se o Gemini errar.

### Rei Slime (Planície Verde)
```
Chefe Rei Slime: slime verde gigante e gorducho com coroa de ouro cravejada de rubi e safiras, olhos bravos, boca larga com dentes, gotas escorrendo. Quadros de 128x128. Linha 1: 4 quadros parado respirando (achata e estica). Linha 2: 4 quadros do pulo (agacha, sobe, no ar, cai esmagando o chão com onda de choque). Linha 3: 4 quadros cuspindo gosmas verdes. Linha 4: 4 quadros da versão FÚRIA (corpo avermelhado, veias, olhos brilhando). Linha 5: 6 quadros morrendo (incha, explode em gosma, a coroa cai). Fundo magenta chapado #FF00FF.
```

### Escorpião Rei (Deserto Escaldante)
```
Chefe Escorpião Rei de areia: corpo blindado cor de areia e laranja, duas pinças enormes, cauda segmentada arqueada sobre o corpo com ferrão roxo venenoso, três olhos vermelhos. Quadros de 128x128. Linha 1: 4 quadros andando (patas alternando). Linha 2: 4 quadros abrindo e fechando as pinças e disparando em leque. Linha 3: 4 quadros de investida (abaixado, poeira atrás). Linha 4: 4 quadros FÚRIA (carapaça rachada brilhando laranja). Linha 5: 6 quadros morrendo.
```

### Golem de Gelo (Caverna Gélida)
```
Chefe Golem de Gelo: gigante de rocha congelada azul com cristais de gelo pontudos nas costas e ombros, punhos enormes, olhos ciano brilhando, rachaduras com luz azul. Quadros de 128x128. Linha 1: 4 quadros parado (punhos balançam). Linha 2: 4 quadros socando o chão (espinhos de gelo saem do chão). Linha 3: 4 quadros girando e soltando estilhaços. Linha 4: 4 quadros FÚRIA (cristais vermelhos). Linha 5: 6 quadros desmoronando em blocos de gelo.
```

### Coração de Magma (Vulcão)
```
Chefe Coração de Magma: esfera de rocha vulcânica escura flutuando, rachaduras de lava laranja e amarela pulsando, núcleo derretido brilhando no centro, três pedras em brasa orbitando em volta. Quadros de 128x128. Linha 1: 4 quadros flutuando (as rachaduras pulsam). Linha 2: 4 quadros girando e soltando bolas de fogo em espiral. Linha 3: 4 quadros chamando meteoros (o núcleo fica branco). Linha 4: 4 quadros FÚRIA (vermelho intenso, chamas em volta). Linha 5: 6 quadros explodindo.
```

### Lorde Sombrio (Castelo Sombrio)
```
Chefe Lorde Sombrio: figura redonda de armadura negra com capa rasgada roxa, dois chifres curvos cinza-claros, rosto escuro com olhos vermelhos brilhando, gema roxa na testa, aura sombria. Quadros de 128x128. Linha 1: 4 quadros flutuando (a capa ondula). Linha 2: 4 quadros se teletransportando (vira fumaça roxa e reaparece). Linha 3: 4 quadros disparando raios cruzados rosa. Linha 4: 4 quadros FÚRIA (olhos e gema ficam brancos, aura vermelha). Linha 5: 6 quadros morrendo (a armadura cai vazia).
```

---

## 3. Cenários (chão da arena)

Use sem o PROMPT BASE. A arena é um quadrado visto de cima. A borda (trampolim) o jogo desenha sozinho.

```
Textura de chão de arena para jogo 2D em pixel art 16-bit, vista totalmente de cima, imagem quadrada 1024x1024, sem personagens, sem bordas, sem texto, iluminação uniforme, detalhes pequenos espalhados para não confundir com inimigos:
```
- **Planície Verde:** `grama em dois tons de verde em xadrez suave, tufos de grama, flores pequenas rosa, amarelas e brancas, pedrinhas cinza, um anel de trilha de terra batida em volta do centro.`
- **Deserto Escaldante:** `areia dourada com ondulações de vento, pequenos cactos, ossos e pedras rachadas, tons quentes.`
- **Caverna Gélida:** `piso de lajotas de gelo azul com rachaduras claras, manchas de neve, reflexos brilhantes diagonais, tons frios.`
- **Vulcão:** `rocha basáltica escura em lajotas, rachaduras finas com lava laranja brilhando, cinzas espalhadas.`
- **Castelo Sombrio:** `piso de tijolos de pedra roxo-acinzentado, tapete vermelho com bordas douradas atravessando o centro de cima a baixo, rachaduras e manchas escuras.`

---

## 4. Efeitos

Quadros de **64x64**, PROMPT BASE junto.

```
Folha de efeitos visuais em pixel art, cada linha um efeito, cores vivas com núcleo branco: Linha 1: explosão laranja em 8 quadros (clarão, bola de fogo, fumaça). Linha 2: raio elétrico amarelo em 4 quadros. Linha 3: bola de fogo voando em 4 quadros. Linha 4: meteoro em chamas caindo em 4 quadros. Linha 5: bumerangue dourado girando em 4 quadros. Linha 6: mina preta com luz vermelha piscando em 2 quadros. Linha 7: portal de invocação vermelho girando em 6 quadros. Linha 8: anel de cura verde expandindo em 6 quadros.
```

```
Folha de itens coletáveis em pixel art, quadros de 32x32: Linha 1: moeda de ouro girando em 4 quadros. Linha 2: cristais de XP em losango azul, verde e vermelho (1 quadro cada). Linha 3: coração vermelho de vida e ímã vermelho em U. Linha 4: baú de madeira fechado e aberto em 5 versões de raridade com o friso colorido (cinza, verde, azul, roxo, laranja).
```

---

## 5. Ícones

Quadros de **32x32**, PROMPT BASE junto, mas pedindo "ícones" em vez de sprite sheet.

```
Folha de ícones de jogo em pixel art, 32x32 cada, numa grade, fundo verde chapado: raio amarelo, bola de fogo, floco de neve, meteoro, bumerangue, mina, espada (dano), coração (vida), estrela (crítico), bota com asas (velocidade), ímã (coleta), cruz verde (regeneração), escudo (armadura), seta circular (giro), seta dupla (alcance), kunai (+1 arma), ampulheta (recarga), trevo de quatro folhas (sorte), punho com impacto (empurrão).
```

```
Folha de ícones de equipamento em pixel art, 32x32 cada: 5 armas (adaga, katana, machado de guerra, lança rúnica, lâmina de dragão), 5 armaduras (gibão de couro, cota de malha, placa de aço, manto sombrio, escamas de dragão), 5 amuletos (pingente, amuleto lunar, olho do abismo, medalhão solar, coração estelar). Fundo verde chapado.
```

```
Logo de jogo em pixel art: "ARENA DAS BOLINHAS" em letras grossas laranja com contorno preto e brilho, e "CRÔNICAS" menor embaixo, com uma bolinha de slime e uma espada cruzada atrás do texto. Fundo verde chapado.
```

---

## 6. Heróis do jogo

Os 4 heróis já estão no jogo com arte provisória feita por código. Gere em **folhas separadas por animação**, quadros de **96x96**, vista lateral (igual ao World Fight), com o PROMPT BASE trocando "top-down 3/4" por "vista lateral".

### KAZE (kunais giratórias)
```
Ninja jovem e ágil de cabelo preto espetado, cachecol vermelho longo esvoaçando, roupa azul-marinho com faixas brancas, kunais prateadas no cinto, expressão confiante.
```

### TORA (bastão)
```
Monge guerreiro forte de cabelo laranja preso, roupa de treino branca com faixa preta, bastão de madeira com pontas de metal vermelho, aura dourada.
```

### RAIKA (esferas de energia)
```
Guerreira de armadura branca e azul com ombreiras douradas, cabelo azul-gelo longo, luvas brancas, duas esferas de energia azul flutuando perto das mãos, olhar orgulhoso.
```

### FAÍSCA (drones de plasma)
```
Inventora baixinha de óculos de proteção na testa, macacão laranja com remendos, mochila-jato fumegando, três pequenos drones de plasma azul em volta dela.
```

### Animações de cada herói (uma folha por linha)
```
Copiando esse personagem, faça um sprite sheet de:
- PARADO: 6 quadros respirando
- ANDANDO: 6 quadros
- SKILL: 4 quadros soltando o golpe especial
- ULT: 6 quadros do golpe final (pose épica com energia)
- DANO: 2 quadros recuando de dor
- DERROTA: 3 quadros caindo
- VITÓRIA: 2 quadros comemorando
```

### PIÃO (raro, refazer a folha)

A primeira folha saiu com defeito: os quadros de andar não combinam (ordem das listras invertida e rosto diferente), cada quadro tem um tamanho, as linhas de vento ficam cortadas na borda e sobrou verde na ponta. Este prompt refaz a folha inteira de uma vez, com quadros de **80x80**. Use o PROMPT BASE como está, sem trocar a vista. Anexe junto a imagem `sprites/referencia/piao_referencia.png` (o único quadro bom da folha antiga) e comece o prompt com "Copiando o visual dessa imagem,".

```
Bolinha-pião de madeira (herói raro PIÃO): corpo de pião de brinquedo em madeira marrom-clara com veios, três listras pintadas na ordem de cima para baixo VERMELHO, AMARELO, AZUL (sempre nessa ordem em todos os quadros), ponta de metal prateada embaixo, rosto alegre com olhos em espiral e sorriso aberto, topo arredondado. Quadros de 80x80 pixels, o pião sempre do mesmo tamanho, centralizado, com a ponta tocando a mesma linha em todos os quadros. Uma linha com 8 quadros:
1) parado de pé, sorrindo;
2 a 5) girando: o MESMO desenho do quadro 1, só as listras e o rosto deslocados um pouco para o lado a cada quadro, como se o corpo rodasse, com 2 linhas curtas de vento brancas em volta que cabem inteiras dentro do quadro;
6) Tornado: girando rápido, inclinado, com um redemoinho amarelo em volta (inteiro dentro do quadro);
7) Furacão: girando no máximo, borrado, redemoinho grande amarelo e branco (inteiro dentro do quadro);
8) levando dano: inclinado para trás, olhos em X, corpo piscando branco.
Nada encostando na borda do quadro.
```

No jogo: o quadro 1 vira PARADO, os quadros 2 a 5 viram ANDANDO, o 6 vai para a habilidade (Tornado), o 7 para o golpe final (Furacão) e o 8 para DANO.

---

## Resumo para continuar num chat novo

**Arquivo:** `Arena_das_Bolinhas_RPG.html` (tudo num arquivo só; heróis originais Kaze, Tora, Raika e Faísca com arte provisória por código). O save fica no navegador (chave `arena_rpg_v3`) e puxa ouro e heróis da versão 2.

**Telas:** menu com roleta de heróis, mapa (5 áreas + Abismo Infinito), mochila de equipamentos, Altar das Almas (talentos) e opções.

**Partida:** 5 ondas + chefe por área. Os inimigos surgem em grupos por portais. As cartas de nível dão técnicas (Raio, Fogo, Gelo, Meteoro, Bumerangue, Minas, até 4 por partida, nível 1 a 5) e passivas com raridade (comum, raro, épico). Cada herói tem armas girando, SKILL, ULT e DASH. Elites (Veloz, Vampírico, Explosivo, Gigante, Blindado) e chefes soltam baús com equipamento (comum a lendário). Inimigos jogados contra a parede-trampolim tomam dano.

**Progresso:** nível do herói (até 30), equipamentos (arma, armadura, amuleto, com atributos aleatórios) e talentos pagos com almas.

**Visual e som:** arte em pixel gerada por código (inimigos, chefes, ícones, chão de cada área), luz dinâmica nas áreas escuras, partículas, tremor de tela, pausa curta no impacto, números de dano e música chiptune por área.

**Onde mexer nos números:** `HEROES`, `ET` (inimigos), `BOSS`, `STAGES`, `TECH`, `PASS`, `AFF` e `TAL`, todos no começo do código. A dificuldade por área fica em `hpMul()` e `dmgMul()`.

**Próximos passos possíveis:** trocar a arte procedural pelos sprites destes prompts, começando pelos heróis; conquistas e missões diárias.
