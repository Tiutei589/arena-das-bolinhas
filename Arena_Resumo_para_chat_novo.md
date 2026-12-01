# Arena das Bolinhas: Crônicas — resumo para continuar em chat novo

**Arquivo do jogo:** `Arena_das_Bolinhas_RPG.html` (tudo embutido, ~3 MB). No celular: pasta `/sdcard/arena das bolinhas`, abre com o atalho `jogar` no Termux (servidor `python -m http.server 8080`).
**Save:** localStorage `arena_rpg_v3`.

## O que o jogo tem
- **Visual "Caixa de Brinquedos"** feito com as imagens do Marcelo: fundo de madeira, logo, painel, botões de borracha, joystick, botões redondos, moldura de arena com molas, chão de madeira, fonte Baloo 2.
- **8 heróis-bolinha:** Kaze, Tora, Raika, Faísca (comprados com ouro) e 4 raros, que se liberam jogando:
  - **Boing** (molas ao quicar na borda; Super Pulo; Fliperama) → vencer a área 3.
  - **Pião** (embalo: até 2x de dano andando; Tornado; Furacão) → onda 15 do Abismo.
  - **Ímã** (puxa itens, deixa inimigos lentos; Puxão; Chuva de Parafusos) → $5000 juntados no total.
  - **Dado** (no 6 o dano triplica; Rolar com 6 efeitos; Jackpot) → 7 dias seguidos de missões.
  - Falta gerar: **Bolha** (lendária).
- **Inimigos e chefes de brinquedo:** massinha, morcego de pelúcia, soldadinho, bexiga-bomba, bola de gude, touro de corda, lençol, boneca de pano, cavaleiro de lata, caixa-surpresa, robô de corda. Chefes: Rei Massinha, Escorpião de controle remoto, Boneco de Neve, Lâmpada de Lava, Ursão Sombrio e **Guardião do Abismo**.
- **Abismo = Sótão Esquecido:** escuro, com chão, moldura e fundo próprios. Os inimigos ficam sombrios e o Guardião aparece a cada 3 chefes.
- **Missões diárias** (3 por dia, bônus e sequência) e **conquistas** (bronze, prata e ouro) num quadro de cortiça.
- **Loja** (só visual, com ouro do jogo): 10 chapéus e skins de cor (Dourada, Neon, Rubi, Noite), mais a **Kaze Sombra** (ninja roxa).
- **Tutorial** de 8 passos na 1ª partida, que dá para refazer em Opções.
- **Equipamentos** com arte própria por nível (T1–T5): armas, armaduras e amuletos.

## Decisões do dono e do dev
- Sem pagar por enquanto, e nada de pay-to-win.
- Rivais bots no futuro, apresentados como **Rivais**, sem fingir que são pessoas.
- Online fica para depois.

## Falta
- Herói **Bolha**.
- Chãos das áreas 2, 3 e 4 (caixa de areia, gelo, massinha).
- Caixa-surpresa sem o texto "BOOM!".
- Folhas "parado" dos heróis raros (opcional).
- Músicas (prompts Suno já enviados).
- Rivais bots.
- Calendário de 7 dias.

## Código (para o Claude)
Fontes em `build/v3/`: `00-base`, `01-art`, `02-data`, `03-run`, `04-render`, `06-missions`, `07-tutorial`, `08-toys` (raros, abismo, loja), `05-ui`, mais `style.css` e `body.html`. Montagem com `node build.js`; as imagens de `build/ui/out/` são embutidas como `__U_nome__` e `UIJ`. O recorte das folhas verdes fica em `build/ui/ex3.py` + `mkall.py`. Testes: `/tmp/t3/run.py` (36 casos, Chrome headless).
