# Análise inicial da GM Imperio City

Fonte fornecida pelo usuário:
- Página MediaFire: https://www.mediafire.com/file/eurz9ughoycx7na/GAMEMODE+IMPÉRIO+CITYy.zip/file
- Arquivo direto obtido em 2026-11-20: MediaFire download1582, arquivo `GAMEMODE+IMP%C3%89RIO+CITYy.zip`
- ZIP salvo em `gamemode-imperio-city-real.zip`, 4.1 MB; extraído em `imperio-city/`.

Conteúdo relevante:
- `gamemodes/GM.pwn` (907414 bytes), `gamemodes/GM.amx`.
- Includes da GM em `gamemodes/*.inc`, especialmente `sistema.inc`, `compra_negocios.inc`, `banco_rio.inc`.
- Contas persistidas em `scriptfiles/Contas/` via DOF2.

Achados:
- Há suporte a contas, login, dinheiro e salvamento DOF2.
- Há sistema de negócios em `compra_negocios.inc`, mas isso é compra de lojas/negócios, não roupas.
- `GM.pwn` contém sistema de acessórios (`AceModeloIC`, `AceOssoIC`, vagas e salvar/carregar), inclusive persistência em contas e comandos relacionados a acessórios.
- A GM usa `SetPlayerSkin` para skins e inclui suporte SA-MP a `SetPlayerAttachedObject`.
- Não foi localizado sistema completo de loja de roupas com catálogo, preços, compra, preview, inventário de roupas e equipar roupas persistentes.
- O APK já suporta receber RPC `RPC_ScrSetPlayerSkin` e `RPC_ScrSetPlayerAttachedObject`; portanto a arquitetura correta é: GM validar compra/persistência e enviar skin/acessórios ao cliente.
- O APK não deve descontar dinheiro ou salvar compra localmente, pois isso não seria autoridade do servidor.

Próxima etapa necessária:
- Ler as seções específicas de `GM.pwn` sobre contas, acessórios, callbacks de dialog, comandos, posições/pickups e banco de dados.
- Definir se a loja será baseada em skins SA-MP ou em acessórios anexados. Roupas de torso/calça/tênis não são componentes nativos independentes em SA-MP 0.3.7; podem exigir skins customizadas, objetos anexados ou outro sistema no servidor.
- Implementar somente após confirmar os pontos/coordenadas da loja e catálogo/preços, preservando sistemas existentes.

## Catálogo Rio Rise confirmado no APK

A busca local no APK encontrou o catálogo visual em `app/src/main/assets/bcui/img/roupas/`, com os arquivos `skin_15.webp`, `skin_18.webp`, `skin_21.webp`, `skin_23.webp`, `skin_24.webp`, `skin_28.webp`, `skin_43.webp`, `skin_44.webp`, `skin_46.webp`, `skin_47.webp`, `skin_79.webp`, `skin_101.webp`, `skin_116.webp`, `skin_156.webp`, `skin_168.webp`, `skin_248.webp`, `skin_253.webp` e `skin_259.webp`. Todas têm 256x400 pixels.

Os nomes definidos no JS da interface são: 18 Gangster Brutal; 28 Afro-latino; 23 Musculoso Brasileiro; 24 Latino Perigoso; 253 Street Style; 248 Everyday Edge; 168 Daily Dude; 156 Street Style Savior; 15 Denim Daredevil; 116 Relaxed Rebel; 101 Jogger Jock; 79 Casual; 47 Urban Legend; 46 Sporty; 21 Hip-Hop Icon; 44 Minnesota Wild; 43 Sporty King; 259 Tattooed Rebel.

A loja da GM foi ajustada para usar exatamente esses 18 IDs, organizados em seis categorias de loja. O servidor continua sendo a autoridade: compra, desconto, chave DOF2 e skin equipada são processados na GM; o APK apenas renderiza a skin recebida por RPC.
