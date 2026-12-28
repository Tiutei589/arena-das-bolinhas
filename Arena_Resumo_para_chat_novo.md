# Arena das Bolinhas: resumo para chat novo
_Atualizado em 27/12/2026. Vale sobre qualquer resumo antigo._

## REGRAS (para economizar tokens)
1. Leia só este arquivo primeiro. Não releia conversas antigas nem os outros MDs sem precisar.
2. **Nunca abra o HTML inteiro** (38 MB, imagens embutidas). Use `grep -n "marcador"` e corte as linhas: `sed -n 'A,Bp' arquivo | cut -c1-900`.
3. Edite por troca de trecho exato (script Python com `assert count==1`), nunca reescrevendo o arquivo.
4. Teste no Chrome sem tela antes de entregar: chamar `update(1/60)` em laço e `draw()` para fotos. Remover `#boot`, zerar `RUN.pending` e `RUN.intro`.
5. Responder em português, curto. Enviar ao `main` só com o sim do Marcelo (cada envio gera APK e versão nova).
6. Ao fim de uma etapa grande, atualizar este MD em vez de criar outro.

## Projeto
- Jogo: `Arena_das_Bolinhas_RPG.html` (tudo embutido). Repositório `Tiutei589/arena-das-bolinhas`.
- Envio ao `main` monta o APK sozinho; o texto do commit vira as "Novidades" no jogo. Versão = build - 105 (dividido em 0.x).
- Save: localStorage `arena_rpg_v3`, objeto `save`, grava com `persist()`.
- Estilo: pixel art 16-bit, "Caixa de Brinquedos". Heróis são bolinhas, sem pés e sem anime. Sem mecânica nova de raio. Marcelo gera as artes por prompt (fundo chapado #FF00FF ou #00FF00).
- Dificuldades: NORMAL (`save.dif` 1) e DIFÍCIL (3).
- Semanais em rodízio de 4 semanas: Gnomo (`g`), Colosso (`c`), Rei Caído (`r`), Lâmina (`e`). No Dev, `save.wbForce` troca.

## Onde fica no código (buscar com grep)
| Assunto | Marcador |
|---|---|
| Lâmina do Campeão | `BOSS SEMANAL 4` · IA `function esAI` · por quadro `function esTick` · desenho `function esDraw` |
| Fita vermelha | `function esGrab`, `function esExec` |
| Fôlego e exaustão | `function esSta`, `esBreak`, `esTired`, `esStaBar` |
| Duelo | `function esDuelGo`, `esDuel`, `esTap` |
| Cena de derrota | `const ESD=`, `function esEnd` (artes `es_die`, `es_soul`) |
| Batalha automática | `BATALHA AUTOMÁTICA DOS SEMANAIS` · `waChance`, `waGo`, `waHtml` |
| Semente do Abismo | `SEM_H`, `function semCai` |
| Espólios e cartas | `ESPÓLIOS E CARTA DO CHEFE` · `CTS`, `spGive`, `spHtml` |
| Esquiva e parry | `SISTEMA DE DESVIO` |
| Prêmio do semanal | `wbEnd` |

## Feito em 24/12 (enviado ao `main`)
**Lâmina do Campeão**
- 12% mais rápida em tudo (`ES_V=1.12`).
- Fita vermelha: agarra e dá 8 a 10 cortes + corte em X (uns 50% da vida no Normal, 75% no Difícil). Dash evita, ULT solta. Só nas fases 1 e 2.
- Mergulho mais rápido, tempo sorteado, aviso de uns 0,35 s (andar não basta). Finta abaixo de 60% de vida.
- Fôlego (barra amarela): acerto gasta 0,9%, dash perfeito 10%, parry 18%. Zerou: exausta uns 5 s, dano +60%; volta com onda e 3 golpes (4 na fúria).
- Duelo: parry na investida; tocar rápido (uns 5 por segundo). Ganhar tira 40% do fôlego.
- Fúria aos 20%: velocidade 1,55x, dano +12%, emenda golpes.
- Derrota: trinca, joia estoura, parte ao meio; o espírito do campeão sai, se curva e vira luz.

**Batalha automática (4 semanais)**
- Libera ao vencer o chefe na mão, até a semana virar. 3 por dia no total; semente dá +1.
- Chance = 5% + 55% / (1 + (exigida/força)^1,6) + 2% por vitória na mão (máx. 10%), entre 5% e 65%.
- Sorteio de 1 a 100; os 15% de baixo da chance = vitória perfeita.

**Semente do Abismo**
- Média de 0,5 por hora: 1 min 0,8% · 10 min 8% · 1 h 39% (9% de duas ou mais).

**Espólios e cartas**
- 100 espólios do chefe = carta dele, buff permanente para todos os heróis; as cartas somam.
- Na mão: até 10 por semana pelo melhor dano + 35 na vitória. Automático: 4-8 vitória, 12-15 perfeita, 1 derrota. Carta pronta: espólio vira $15.
- Lâmina: a cada 10 s, 5 cortes no inimigo mais perto, +5% dano. Rei: +15% ouro, +6% dano. Gnomo: -6% recarga, +5% velocidade. Colosso: +10% vida, +8 armadura.

**Vulto (herói novo, lendário, o espírito do campeão)**
- Código: bloco `VULTO · O ESPÍRITO DO CAMPEÃO`; `vuTick`, `vuHero`, `vuDraw`, `vuRib`, `vuWorld`, `vuDie`, `vuCard`. Atlas `vulto`, `vultog` (dourado), `vultof` (fantasma). Folhas originais em `interface/vulto/`.
- Libera só com espólios da Lâmina: 100 da carta + 100 dele (`save.ct.h`). No Dev dá para liberar direto.
- Corte em arco sozinho; a cada 3, giro completo. Skill: fita puxa 6 inimigos e corta. ULT: Corte do Mundo + 5 s dourado. Ao morrer: fantasma automático por 7 s; derrotar 8 inimigos (golpe em chefe conta 0,7) devolve 35% da vida, senão é morte certa (1x por partida, não no Abismo). A Fênix comprada é gasta antes.
- Cartas só dele: Lâmina Gêmea, Vontade de Ferro. Dano medido: 183 por s (Nico 100, Bolha 341).
- Dourado, fantasma, morte e ícones saíram das artes que já existiam; não precisa das folhas 5 a 10.

**Vaqueiro (herói novo, ÉPICO, engraçado)**
- Código: bloco `VAQUEIRO (lendário`; `vqTick`, `vqHero`, `vqDraw`, `vqTroca`, `vqDash`, `vqBoiada`, `vqCows`, `vqUI` (botão da espada), `vqCard`. Folhas em `interface/vaqueiro/`.
- Libera no dia 21 do calendário (`save.cal.hero21`).
- Montado na espada, chicote sozinho (ponta dói mais). Botão da espada (tecla 1): ela luta sozinha por uns 8 s, cai roncando, ele assobia e monta. Skill: atravessa o mapa, chapéu volta voando. ULT: grito e boiada no mapa todo, 35% de chance de vaca dourada com moedas, vaca atrasada no fim.
- Cartas só dele: Chicote Comprido, Café Forte.
- Chicote com arte (`vqWhip`, folhas `vq_whip` e `vq_wbody`, tabelas `VQW`/`VQB`): a corda nasce na ponta do cabo que ele morde (`p.qTip`) e estala no alcance exato (0,15 s). A pé, usa a corda com cabo.
- Tela de escolha (`vqCard`): sempre em cima da espada; bravo, cara feia, sorriso do último quadro do IRAAA.

**Conde (herói novo, LENDÁRIO, o vampiro, 25/12)**
- Código: bloco `CONDE · O VAMPIRO`; `cdTick`, `cdHero`, `cdDraw`, `cdGround` (poças e rastro), `cdBite`/`cdBiteHit` (arma), `cdMark`/`cdMarks` (marca), `cdFill` (barra), `cdHeal` (teto de 50%), `cdSede` (passiva), `cdHud`/`cdBar` (HUD), `cdBatTick` (Revoada). ULT: `cdPick`, `cdGo`, `cdRastro`, `cdUltTick`, `cdPuxa`, `cdBoom`. Efeitos com arte: `cdFxAdd`. Folhas originais em `interface/conde/` (1 a 13).
- Libera ao vencer o Cemitério (Normal ou Difícil).
- Mordida: o corpo se joga no alvo e fecha a boca nele (a cada 0,5 s; a 3ª é a Mordidona).
- Marca: toda mordida marca (até 8; chefe nunca perde a dele). O Banquete só pula em marcado; sem marca, a ULT não sai nem gasta. **Chefe marcado leva todos os saltos.**
- Barra de sangue (`p.cFr`, no lugar do antigo frasco): enche mordendo e com a cura que sobra (uns 7 s na horda, 26 s em 1 inimigo). Cheia: Banquete com +3 saltos, +50% de dano e a bocona `cd_jaw` no fim; a barra zera.
- Enxame (`cdSwarm`, `cdSwTick`, `cdSwDraw`, lista `RUN.cW`): com a barra cheia a SKILL muda (botão vira ENXAME x3 por `cdBtn`). Uns 10 morcegos juntos caçam por 7 a 8 s; cada uso gasta 1/3 da barra (`p.cE` = cargas), que só volta a encher vazia. Sem custo de vida. A ULT forte exige a barra inteira: 3 enxames ou 1 ULT forte; com 1 ou 2 cargas a ULT sai normal e não gasta.
- Banquete: 8 saltos, cada um dói mais, no fim arrasta os marcados e puxa o sangue. Invencível durante. Tocar de novo puxa antes. Em chefe, NV 1: 1.211 normal, 2.672 com a barra cheia.
- SEDE / FÚRIA (constantes em `CDC`, conta em `cdRaw`, `cdSede`, `cdDm`, `cdW`): só abaixo de 50% da vida. Dano = (arma + 3% da vida que falta) × (1 + SEDE) × (dano das peças vale até 30% a mais). SEDE: +15% em 50%, +60% em 25%, +80% em 1%. Também velocidade até +25%, mordida até 15% mais rápida e 30% mais longe, chance de crítico até x1,35.
- Proteção de sangue (`cdGuard`): golpe que mataria gasta 1/3 da barra e ele fica vivo (com no máximo 25% da vida). Recarga 2,5 s (8 s no Abismo). Começa a partida com 1/3 da barra.
- A mordida cura, mas só até 30% da vida, para não tirar ele da fúria. Essa cura não enche a barra.
- Medidas (26/12, nível 20, dano/s em 1 alvo): sem peças 180 cheio, 353 em 25% e 411 em 10% da vida; lendárias 381, 1.382 e 1.460 (Bolha lendária: 937). Se parecer apelão, baixar `CDC.eq` e `CDC.hp`.
- Suga, regeneração, VAMPIRO e CORAÇÃO de equipamento só curam até 50%; a sobra enche a barra. Coração do chão, carta de cura e Fênix não têm teto. No Abismo não cura, só enche a barra.
- Equipamentos (tabela `CDG`, texto na mochila por `cdItem`): VAMPIRO +3% de SEDE por ponto; SANGRAMENTO mordida +5% por acúmulo; crítico enche a barra; CARRASCO executa com 25% no Banquete.
- Revoada: 6 morcegos, 3 mordidas cada. Acima de 50% custa 15% da vida (Pacto), nunca abaixo de 49%. Não marca.
- Treino dele: `CDT` (6 passos, usa o motor do TUTORIAL com `tutStart(CDT)`); roda na 1ª partida em ilha com ele (`save.cdTut`) e de novo por Opções > ? > Conde.
- Cartas só dele: Última Gota, Canino Afiado.
- As rachaduras acesas das mordidas (quadros 60-71 e 80-87) foram pintadas em cima das folhas dele.
- Marcelo não quis refazer a arma em combo de 3 golpes.
- Falta a arte 14 (morcegos do Enxame todos brancos): prompt já enviado, trocar quando ele mandar.
- Ficou para depois: espirro com o Rei Agulha e morcego grátis na esquiva perfeita.

**Telas e avisos**
- Textos de item: 1 frase curta por efeito, sem explicar detalhe. Números em `itemStats` (2 colunas, com ▲/▼ do lado comparando com o equipado); efeitos em `itemLines` (cada um começa com `<br>`). Linha do Conde (`cdItem`) só quando o EFEITO da peça muda com ele.
- Girar a tela: cortina `CORTINA DA TROCA DE TELA` (`TROCA`, fim do arquivo) cobre, congela a partida e só abre com a tela parada.
- Ímã na cabeça (`magHd`) só com o item ÍMÃ. Heróis bloqueados: sombra inteira em `sombraCard`.
- Semanais: em vez de COMO VENCER, `DICAS` bobas sem spoiler (3 sorteadas; não contar golpes do chefe).

**Tablet (26/12)**
- Bloco `TABLET (26/12)` no `<head>`: lado menor >= 600 pontos troca a largura do `meta viewport` e o navegador amplia tudo por igual (classe `tab` no `html`, `TAB.k` = ampliação). Celular e computador não mudam. Não usar `screen.width` em tela nova: usar `innerWidth`.
- `devicePixelRatio` no tablet já inclui a ampliação, com teto de 1080 linhas de desenho.

**Modo Dev só no aparelho do Marcelo (26/12)**
- `devOk()`: chave `arena_dev` no localStorage, fora do save. Liberar: Opções, 7 toques na versão, código. No jogo só fica o SHA-256 (`DEVH`); **nunca escrever o código no repositório, que é público**. Para trocar: SHA-256 de `arena-dev:` + código em maiúsculas.
- Nos testes: `localStorage.setItem('arena_dev',DEVH)`.

**Eventos surpresa (26/12)**
- Lista `EVT` (sorteio na onda, 35%, e nos minutos ímpares por `minutoTick`): bolinha dourada, baú e febre de ouro. A chuva de moedas foi retirada a pedido do Marcelo.

**VULKAR, dragão de fogo colossal (27/12, segundo mapa do Abismo)**
- Bloco `VULKAR, O DRAGÃO DE FOGO COLOSSAL`: constantes `VKC` (vida, teto, chave, prêmio), `VKB` (limites da arena), `VKZ` (zoom da câmera). Estado em `RUN.vk`; `RUN.si='vulkar'`. Ataques em `VKA` (garra, arranha, sopro, asas, ovos, voo), `vkTick`, `vkBody`, `vkArm`, `vkChao`. Folhas originais em `interface/vulkar/`.
- As garras são 2 inimigos-chefe (`vkgarra`) que só apanham presas (+50%). `killEnemy` não mata garra nem dragão com vida.
- O corpo todo é alvo: partes em `VKP` (cabeça, pescoço, ombros, asas) + garras no chão; o dano vai para o dragão. Tiro que atravessa e golpe em área contam 1 vez (`vkTiros` e a trava em `dmgEnemy`).
- Chegada `vkSobe(t,rapido)` (folha `vk_up`, 4 quadros 480: só garras, corpo subindo, lava acendendo, rugido): ele SAI DE TRÁS DO PENHASCO. Estado em `R.sobe`, desenho em `vkSobeDraw`, e `vkPlanta` bate as garras grandes na frente no fim. Entrada 5,3 s; volta do voo 0,95 s (`rapido`). Asas vêm da `vk_wing`. O quadro 3 da arte original veio cinza e não é usado. Na entrada `e.air=1` (herói não mira no vazio) e não há faixas pretas de cinema.
- Decolagem no passo 1 de `VKA.voo` (`vk_sm`), queda `vkQueda` (`vk_qd`: grita, tomba, cai, vira pedra, se desfaz em blocos no código). Enquanto `R.spr` existe, a folha substitui as peças. As asas cortadas da folha 18 foram trocadas pelas da folha 3. As artes 19 e 20 não são mais necessárias.
- Voo aos 75%, 50% e 25%; volta cansado 4 s (teto de dano maior). Fases em 66% e 33%. Lareira a partir do 2º voo.
- Chave: cai do dragão de gelo e do esqueleto, 12% + 8% por falha (média de 4 dragões, no máximo 12). Abre o portão PARA SEMPRE (`save.vk.open`). Portão em ESPECIAIS, `vkAbre`.
- Prêmio cheio 1x por dia: $8000, 4 almas, 2 épicos+, 1 Escama (3 na 1ª vitória); depois $1500. A ESCAMA DE VULKAR (`save.mat.f`) ainda NÃO tem uso: decidir com o Marcelo.
- Medido com robô que desvia (NV 22-25, épicos): vence em 2 a 3,5 min levando 3 a 10 golpes. NV 15 com raros perde.
- Dev: botão VULKAR: DAR A CHAVE.
- Quem usa `startRun` por cima da área 0 (como aqui) precisa ligar `save.cdTut` junto, senão o treino do Conde abre no meio.

**Semanal de estreia (27/12)**
- Bloco `SEMANAL DE ESTREIA`: com o Mapa 2 fechado e no NORMAL (`estOn`), os 4 chefes vêm fracos (`EST`): vida 12000 (Colosso, Rei), 8000 (Gnomo), 7500 (Lâmina); golpes de 32% a 50%; sem cura; varredura do Gnomo tira metade da vida em vez de matar.
- Prêmio: $1500, 3 almas, 1 épico e marcos. Sem lendária, espólio nem batalha automática naquela semana (`W.est`, `estW`). Vencer abre o Mapa 2.
- Não avisar na tela que o chefe fica mais forte depois (decisão do Marcelo).
- Medido com robô (NV 12, itens raros, 3 cartas): 1 a 2 min. O robô venceu quase sempre Colosso e Rei, mas não Gnomo e Lâmina.
- Rei Caído normal: teto de dano .0058 para .0083 (mínimo de uns 2 min). Linha do retrato `rk_port` apagada.

**Ataque manual da arma (27/12, só o Kaze)**
- Bloco `ATAQUE MANUAL`; `atkMan`, `atkTick`, `atkDraw`, `atkHit`; ajustes em `ATKC`, heróis em `ATKH`. `save.atkM`: 1 manual, vazio/0 automático (padrão). Liga na pausa ou em Opções. No teclado: L.
- Só a arma muda; as cartas seguem automáticas. Segurar ou tocar em ATACAR (`#bAtk`), mira sozinho no mais perto. Botões em grade com a classe `man` em `#btns`.
- Kunai manual (`b.m`): maior, rastro de vento, atravessa 1, empurra mais. Depois de esquiva perfeita ou parry: +2 kunais douradas que atravessam 4.
- Medido: +45% de dano em 1 alvo parado contra o automático. Falta testar contra chefe e no Difícil.
- Teste botão com toque real (`tap`), não chamando a função: `onclick=pause` guardava a pausa antiga e a opção não aparecia (corrigido em 27/12). Pausa deitada esconde os controles (classe `pz` no `#game`).
- Próximos sugeridos: Tora, Raika e Faísca. Scratch e Glutão ficariam no automático.

**Correções (25/12)**
- Gnomo travava invencível em 50%: a Íris (Mapa 3) gastava o `e.trT` dele. O `trT` da Íris agora só vale para `e.t==='iris'`; não reaproveitar `trT` em chefe novo.
- ZERAR: desliga o `persist` e apaga também a cópia `arena_rpg_v3_bak`.
- Testado: ilha 1 inteira, save ao reabrir e os 4 semanais até a vitória.

**Tutorial novo (24/12, 6 passos)**
- Código: bloco `TUTORIAL (primeira partida)`: `TSTEP`, `tutDummy` (slime da tacada), `tutWall`, `tutDraw` (setas), `tutGems`, `tutBar`, `tutEnd`. Painéis em `TVD`.
- Entrada: escolha com estilo (`ST_LINHA`), 1 painel (`bemvindo`), mapa só com aviso curto. Os textos longos (`entrada`, `ilhas`) ficam só em Opções > ?.
- Treino: 1 andar, 2 arma, 3 dash joga o slime na parede, 4 skill, 5 ult (com nome do herói), 6 gemas e carta de verdade. Nenhum passo passa por tempo.
- Treino não conta na partida (25/12): `tutEnd` zera relógio, KO, ouro, moeda no chão, combo, tabelas e dano, terminando ou pulando.
- Faixa `#tutBox` fica entre a arena e os botões (deitado: no alto). Depois da 1ª partida: painel `pos1`; a dica do herói vem no próximo JOGAR.
- Desenho das ilhas é `drawWorld`; `mundo()` é só do Ateliê Vodu.

**Bug do gigante na tela (corrigido em 24/12)**
- `time` volta a 0 em cada partida. O que guarda `time` fora de `RUN`/`p` precisa zerar no `clearWorld`. A animação de morte (`GH`, `drawGhosts`) não zerava: inimigo da partida anterior aparecia centenas de vezes maior, encolhendo e piscando escuro.

**Decidido:** as cartas dos chefes ficam como estão (retrato do chefe).

**Botões no Dev:** marcar semanal vencido, +3 sementes, +50 espólios.

## Em aberto
- Vaqueiro: opcional, letreiro IRAAAAA! (prompt 10) no lugar do texto do grito.
- Sugeridos, não decididos: "!" em cima do herói também na luta da Lâmina; golpe próprio da fase final com pedaços de fita.
- Futuro: chefes que leem os movimentos do jogador.

## Chão em alta (28/12/2026)
- `floorDraw(k)` desenha o chão das fases: imagem com 1400+ pixels é preparada no tamanho exato da tela (até 2048, cache `FLH`); menor que isso, ou no modo leve, usa `floorLayer` como antes. Basta trocar a imagem em `UIJ` por uma de 2048 que o jogo já aproveita.
- Pronto: Abismo (`floor_abyss`, original em `interface/abismo/13I_chao_novo.jpg`). Ainda borrados: castelo, templo, cemitério, laboratório e núcleo (420); Colosso, neon e maçã (512 a 567).
