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
