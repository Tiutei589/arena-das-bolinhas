# Arena das Bolinhas: resumo para chat novo
_Atualizado em 24/12/2026. Vale sobre qualquer resumo antigo._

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

**Botões no Dev:** marcar semanal vencido, +3 sementes, +50 espólios.

## Em aberto
- Arte das 4 cartas e dos espólios (hoje usa o retrato do chefe).
- Herói novo a partir do espírito do campeão; ideia: ser o prêmio do dia 21 do calendário.
- Sugeridos, não decididos: "!" em cima do herói também na luta da Lâmina; golpe próprio da fase final com pedaços de fita.
- Futuro: chefes que leem os movimentos do jogador.
