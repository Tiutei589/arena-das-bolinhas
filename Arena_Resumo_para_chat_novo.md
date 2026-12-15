# Arena das Bolinhas: Crônicas — resumo para continuar em chat novo
_Atualizado em 14/12/2026_

## Projeto
- **Jogo:** `Arena_das_Bolinhas_RPG.html` (tudo embutido, ~50 MB; o código é editado direto nele).
- **Repositório:** GitHub `Tiutei589/arena-das-bolinhas`. O APK é montado sozinho a cada envio e sai em Releases.
- **Celular:** pasta `/sdcard/arena das bolinhas`; atalhos `jogar` e `atualizar` no Termux. Celular cheio: o Claude edita e envia ao GitHub.
- **Save:** localStorage `arena_rpg_v3`.
- **App Android:** pacote `com.marcelochristian.arenabolinhas` (distribuição limitada, fora da Play Store).

## Como está
- Visual "Caixa de Brinquedos"; heróis são bolinhas próprias (sem anime).
- No início escolhe entre Kaze e Tora; bloqueados aparecem como sombra e "???".
- Dificuldades: só **Normal** (facilita e dificulta conforme o jogo) e **Impossível**.
- Mapa 2 libera ao vencer qualquer chefe semanal no Normal.
- Ateliê Vodu é local à parte. Abismo sem cura (só a lareira).
- Cemitério: chefe **Mão Colossal** (onda 5) e fantasminha aliado.
- Sem nada pago por enquanto.

## Feito nesta sessão (ainda NÃO enviado ao GitHub)
- Mão Colossal: não mostra mais a palma virada para cima, só dorso e nós dos dedos.
- Mão Colossal: braço do soco completado (virava listras no topo).
- **Sala de espera** pronta: fundo vazio + peças separadas (portal girando, baú = mochila, enfeites, herói no tapete). Abre pelo botão da tela de vitória; 1 min, pausa com a mochila aberta, no zero segue para a próxima fase.

## Falta
- Conferir a mão jogando.
- Subir a versão depois dos ajustes.
- Modo desafio opcional (vencer dá bônus, perder começa com menos vida).
- Mapa 3 de formas geométricas (só Impossível/difícil, ainda em conversa); relíquia do Vodu como chave.
- Reações entre elementos e aviso no tutorial; armas novas (ciclone, lâminas).
- Orbs de XP em níveis e outros pedidos de 14/12: conferir no jogo o que já entrou.

## Atualização 14/12 — mapa novo (ainda NÃO enviado ao GitHub)
- Mapa virou carrossel: uma ilha grande por tela, arrasto/setas, cartão fixo com JOGAR. Módulo "MAPA EM CARROSSEL" no fim do HTML.
- Arte nova pixel art 16 bits em 10 ilhas (áreas 1 a 9 e Frenesi). Laboratório, Colosso, Abismo, Mina e Vodu seguem com a arte antiga.
- Próximo combinado: portal dentro da arena no lugar da sala de espera (a trilha entre ondas foi recusada). Ideias: tutorial com mão apontando; evento próprio "Caixa Surpresa".
- "Melhor onda" e "baú da área" apareceram só na prévia; não existem no jogo.

- 14/12 (noite): sala de espera REMOVIDA a pedido (vale sobre o que está acima); resultado voltou a ter "PRÓXIMA ÁREA".


## Nico (herói novo, lendário, 400k)
- Ovo de pano com 3 espadas giratórias (passiva). Skill: ESPADAS ABERTAS (abrem p/ fora). ULT: ESTRELA DE 5 ESPADAS (pentagrama, dano nas arestas).
- Espadas ficam vermelhas conforme ele fica forte (nível + dano), com brilho, rastro e brasas.
- Carta MUTAÇÃO (só do Nico, até 5x): +12% dano, -6% vida máx; ele fica mais bizarro (3º olho, rachaduras roxas, olhos flutuantes, aura).
- Código: bloco 'NICO' logo após SPR.fada (HEROES.nico, nicoTick/nicoDraw, SKILL/ULT.nico). Evoluções de skill/ult em EVD.nico.
- Sprites: SPR.nico (idle, walk, dash, s1, s2, hit, knock) e SPR.nicosel (apresentação na escolha).
