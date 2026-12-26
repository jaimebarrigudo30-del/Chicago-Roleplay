# Relatório técnico — crash nativo ARMv7/ARM64

## Status

O bugreport anexado forneceu evidência real de um crash ARMv7 em Samsung A13 / Android 14. A causa do `SIGBUS/BUS_ADRALN` foi localizada e corrigida no código. Também foram corrigidos dois caminhos comprovadamente vulneráveis a ponteiros nulos/use-after-free encontrados na auditoria dos callbacks nativos. Ainda há crashes `SIGSEGV` do APK v109/v111 cujo tombstone não identifica uma biblioteca simbolizável; portanto, não se declara ausência total de crashes antes do reteste no aparelho.

## Evidências disponíveis

- O bugreport `bugreport-a13ub-UP1A.231005.007-2026-12-19-05-23-49.zip` registra `ABI: arm`, Samsung A13 Android 14 e `SIGBUS`, `code 1 (BUS_ADRALN)` em `libGTASA.so`, offset `0x1974ec`, retornando por `libsamp.so`.
- A source chamava `g_libGTASA + 0x1974EC + 1` em `game/util.cpp::DrawTextureUV()`.
- Na `libGTASA.so` ARMv7 empacotada, `0x1974EC` é a entrada ARM da PLT de `CSprite2d::Draw`; o `+1` era incorreto e forçava o estado Thumb sobre uma entrada ARM, explicando o endereço desalinhado. A correção final não chama mais a PLT: usa a implementação Thumb local confirmada pelo ELF em `0x5C9611 + 1`.
- O mesmo bugreport contém `SIGSEGV` por ponteiro nulo (`fault addr 0x2f`) em execuções anteriores. Esse segundo padrão não tem stack nativo suficiente no arquivo para atribuir causalidade com segurança.
- O `pc 0x11056` desses `SIGSEGV` aparece em um segmento executável anônimo de `base.apk` (offset de mapeamento `0x2424000`/`0xa67000`), sem o sufixo `!lib...` e sem BuildId; ele não pode ser correlacionado de forma confiável com `libsamp.so` desta source.
- A auditoria ELF confirmou bibliotecas correspondentes às ABIs empacotadas para ARMv7 e ARM64.
- `CSkyBox::Process` e `CClouds::Render` não existem na source C++; pertencem à `libGTASA.so` pré-compilada. O tombstone fornecido não confirmou esses nomes; o offset confirmado foi a PLT de `CSprite2d::Draw`.
- Há muitos offsets fixos e hooks dependentes da versão exata da `libGTASA.so`. Essa continua sendo a hipótese técnica principal, juntamente com estado/asset incompatível, mas não está comprovada.
- Os `assert()` da source não foram removidos nem desativados com `NDEBUG`, para não mascarar pré-condições inválidas.

## Alterações desta etapa

1. `app/build.gradle`: mantém `abiFilters 'armeabi-v7a', 'arm64-v8a'`.
2. `app/src/main/cpp/samp/CMakeLists.txt`: perfil conservador somente para `armeabi-v7a`: `-O2`, `-fno-strict-aliasing`, `-fno-fast-math` e `-fno-omit-frame-pointer`. ARM64 permanece no perfil original.
3. `app/src/main/cpp/samp/game/util.cpp`: `DrawTextureUV()` passou a chamar a implementação Thumb local ARMv7 `0x5C9611 + 1`, evitando a PLT ARM `0x1974EC`; o ARM64 permanece inalterado.
4. O código final foi limpo dos logs de estágio temporários; os handlers nativos de `SIGSEGV`, `SIGABRT`, `SIGFPE` e `SIGBUS` existentes foram preservados.
5. Backups da configuração e dos fontes alterados:
   - `app/build.gradle.before-32bit-fix`
   - `app/build.gradle.after-abi-stage-logs`
   - `app/src/main/cpp/samp/main.cpp.before-32bit-fix`
   - `app/src/main/cpp/samp/main.cpp.after-stage-logs`
   - `app/src/main/cpp/samp/game/game.cpp.after-stage-logs`
   - `app/src/main/cpp/samp/CMakeLists.txt.before-armv7-clean-build`
   - `app/src/main/cpp/samp/game/util.cpp.before-sprite-pltf-fix`
   - `app/src/main/cpp/samp/game/game.cpp.before-null-audit-20261219`
   - `app/src/main/cpp/samp/game/hooks.cpp.before-null-audit-20261219`

6. Correções defensivas adicionais, sem remoção de sistemas:
   - `CGame::RemovePlayer()` agora copia o slot antes de `delete`, eliminando o acesso ao objeto já liberado.
   - `CEntity_Render_hook()` rejeita entidade/ponteiro original nulos e só consulta o pool de objetos quando o pool existe.
   - `CObject_Render_hook()` verifica o callback original e o pool antes de acessar objetos.
   - `AND_TouchEvent_hook()` não processa eventos enquanto o callback original ou `pGame` não estiverem inicializados; teclado e diálogo também são testados antes de chamar `visible()`.

## Build

Comando efetivamente executado dentro do container:

```bash
./gradlew :app:assembleDebug --no-daemon --max-workers=1 -Dorg.gradle.jvmargs=-Xmx1024m
```

Resultado: `BUILD SUCCESSFUL`.

APK universal com chamada Thumb local ARMv7 e auditoria de ponteiros:

- `build_out/imperio-city-armv7-local-thumb-fix-debug.apk`
- SHA-256: `e291fe2cba30c5b5878363c5a4d1d62806d790a8b5d6182c16f492a8943a3aee`
- Hashes das `libsamp.so` extraídas: ARMv7 `a17be305153b7e202dfe515cb998fc1309debbc225328a325b5fbfda649353cb`; ARM64 `0703b413faf5dd38a1c4a662d16e70194ec0affc2aa818f6a93bade177d4f409`.

Validação ELF das bibliotecas empacotadas:

- ARMv7: ELF32 / Machine ARM / EABI5; BuildId `db898ad03e36c7be2a99b46d1e2a8d3dfc1dd6ab`.
- ARM64: ELF64 / Machine AArch64; BuildId `600afab2a7cb851ff98dfce15832da46030b09e7`.

Também permanece disponível o APK ARMv7-only anterior:

- `build_out/imperio-city-32bit-fix-debug.apk`
- SHA-256: `9c3cc76eac3d2d54b1d4c946cf029571a8949010a4cf8677081aae887a842407`

## Aviso de empacotamento

O Android Gradle Plugin reportou duas entradas de `libshadowhook.so` por ABI: uma produzida pelo CMake e outra fornecida pela dependência Maven. O AGP escolheu uma delas nesta build. Isso deve ser revisado após obter logcat/tombstone e antes de uma release, mas não foi removido nesta etapa para preservar a estrutura e o comportamento original.

## Próximo teste necessário

Em aparelho ARMv7 Android 10–14, instalar o APK universal, limpar apenas os dados/cache quando solicitado, reproduzir: abrir launcher → autenticar → tocar em Play → conectar ao servidor. Coletar imediatamente:

```bash
adb logcat -c
adb logcat -v threadtime > logcat-armv7.txt
adb shell am force-stop com.imperio.city.migracao
adb shell monkey -p com.imperio.city.migracao 1
```

Após o crash, extrair também:

```bash
adb logcat -d -v threadtime | grep -E 'FATAL|DEBUG|libGTASA|libsamp|SIGABRT|SIGSEGV|__assert2|CSkyBox|CClouds|Abort message|backtrace'
adb shell getprop ro.product.cpu.abilist
```

O arquivo `samp_log.txt` gerado pelo APK deve ser preservado. O primeiro teste deve confirmar se o `BUS_ADRALN` em `libGTASA.so + 0x1974ec` desapareceu. Se persistir o `SIGSEGV` em `fault addr 0x2f`, será necessário o novo tombstone com o APK corrigido para localizar o próximo ponteiro inválido.

## Build v113 — correção defensiva adicional

Durante a revisão do caminho que ocorre imediatamente após PLAY foram encontrados dois defeitos objetivos no código nativo:

- `CPed_UpdatePosition_hook()` retornava uma variável não inicializada quando o callback recebia um ped diferente do jogador local. Isso é comportamento indefinido e pode produzir resultados diferentes entre ARMv7 e ARM64. O retorno agora começa em zero e o callback original só é chamado quando o ponteiro e a função estão válidos.
- `MainMenuScreen__OnExit_hook()` acessava `pGame`, `pNetGame`, RakClient e `pJavaWrapper` sem validar o estado. O hook agora protege todos esses acessos, sem remover o multiplayer nem a saída normal do jogo.

Foi criado o backup desta etapa em `.backup-armv7-20261219-141548/`. A versão foi incrementada para `versionCode 113` e mantém os filtros `armeabi-v7a` e `arm64-v8a`.

### Artefatos v113

- APK universal: `build_out/imperio-city-armv7-defensive-v113-debug.apk`
- SHA-256 do APK: `4ae959e6606106f938f02f7cf157303642eb8d9a2748bc20fc0af629c0520a06`
- Biblioteca ARMv7: `build_out/v113-libs/libsamp-armeabi-v7a.so`
- SHA-256 ARMv7: `12785621093a09237fc58c29cfca9dd75f3fa2e0f00f48d7cb8c59853f18b047`
- BuildId ARMv7: `b00df0194a487cc838d258fbe6e247aa5df41b47`
- Biblioteca ARM64: `build_out/v113-libs/libsamp-arm64-v8a.so`
- SHA-256 ARM64: `8c7b6e01a1592c1c1c0137787eea16225930d1f2c41b3f771265bad08f00c04e`
- BuildId ARM64: `37d5256c6ee4cbadbc283fd1ecc85c29bd884384`

A compilação `./gradlew :app:assembleDebug --max-workers=1` terminou com `BUILD SUCCESSFUL`, e o APK foi verificado como contendo ELF32 ARM para ARMv7 e ELF64 AArch64 para ARM64. Não houve teste físico automatizado no Samsung A13 nesta sessão; portanto, esta versão é uma correção fundamentada e pronta para reteste, não uma declaração de crash eliminado.

## Auditoria completa — v116

Foram corrigidos nesta rodada:

- `armhook/patch.h`: símbolos ausentes não executam mais `exit(0)`. Hooks e chamadas inválidas são ignorados com log `[HOOK-SKIP]`, evitando fechamento silencioso por incompatibilidade de símbolo.
- `CMakeLists.txt`: removidos `-w` e o `-O3` global que sobrescrevia o perfil conservador; ARMv7 e ARM64 usam `-O2`, sem fast-math, sem strict-aliasing e com frame pointer.
- `LoadTextureFromTxd()`: textura inicializada com `nullptr` antes dos caminhos condicionais.
- `Record::SetMicroVolume()` e `SpeakerList::Render()`: variáveis locais inicializadas antes do primeiro uso.
- `CColModel`: autoatribuição segura, cópia aloca `CCollisionData` quando necessário, e `operator new/delete` não terminam sem retorno.
- `CActorPool::GetAt()` e `CVehiclePool::FindIDFromGtaPtr()`: todos os caminhos retornam ponteiro nulo ou ID inválido definido.
- `opengl.cpp`: placeholder `%f` do shader passou a receber expoente explícito `8.0f`.

Os warnings restantes são majoritariamente código legado/vendor, convenções antigas e atributos não suportados; a compilação não apresentou erro crítico de variável não inicializada ou retorno incompleto nos caminhos corrigidos. A duplicação de `libshadowhook.so` continua reportada pelo AGP e requer validação de runtime antes de ser removida, pois a source usa a configuração CMake da dependência.

### Artefatos v116

- APK universal: `build_out/imperio-city-armv7-full-audit-v116-debug.apk`
- Biblioteca ARMv7: `build_out/v116-libs/libsamp-armeabi-v7a.so`
- Biblioteca ARM64: `build_out/v116-libs/libsamp-arm64-v8a.so`
- Código e backups: `build_out/codigo-auditoria-completa-v116.zip`

O Gradle terminou novamente com `BUILD SUCCESSFUL` nas duas ABIs. Sem ADB/tombstone atual, não é tecnicamente possível afirmar que todos os crashes foram eliminados; a validação final precisa reproduzir PLAY em ARMv7 e ARM64 e verificar se o log contém `[HOOK-SKIP]`, SIGBUS, SIGSEGV, SIGABRT ou falha Java.

## Correção do fluxo de seleção/spawn — v117

O crash relatado ao escolher o local de nascimento foi tratado no caminho de confirmação do spawn. O problema objetivo encontrado era que `RequestClass()` lia um `PLAYER_SPAWN_INFO` diretamente do RPC sem conferir se o payload estava completo ou se a leitura havia sido bem-sucedida; em seguida, `Spawn()` usava `pGame`, `m_pPlayerPed`, o ped interno, o cliente RakNet e todos os valores de posição, rotação, skin, armas e munição sem validação. Também havia callbacks de classe que podiam desreferenciar o jogador local, o ped ou a configuração de spawns durante a transição.

Nesta etapa foram aplicadas as seguintes proteções, preservando o protocolo multiplayer e a interface:

- `netrpc.cpp`: validação de ponteiros/RPC, tamanho mínimo do payload, leitura completa do bitstream, skin `0..311`, coordenadas e rotação finitas dentro do mundo, armas e munição antes de aceitar o spawn.
- `localplayer.cpp`: validação duplicada antes de executar `Spawn()`, proteção de `pGame`, `pNetGame`, RakClient, ped e ped interno; seleção de classe e envio de spawn agora rejeitam estado incompleto sem chamar código nativo.
- `netgame.cpp`: callbacks `Prev`, `Spawn` e `Next` só encaminham a ação quando existe jogador local.
- Backup criado antes da edição: `.backup-spawn-20261219-171605/`.

### Artefatos v117

- APK universal: `build_out/imperio-city-armv7-spawn-fix-v117-debug.apk`.
- Biblioteca ARMv7: `build_out/v117-libs/libsamp-armeabi-v7a.so`.
- Biblioteca ARM64: `build_out/v117-libs/libsamp-arm64-v8a.so`.
- Código alterado e backup: `build_out/codigo-spawn-fix-v117.zip`.

Hashes SHA-256 verificados:

- APK: `b501a2984ecbd3723f0e0f68f87da15f8ab27a39c5e8a2a6d6dba896c55a24e9`.
- ARMv7: `0f8e13fcd3462da1484ed140bcd72555da12d403e755f40fa59212321acab736`; BuildId `570508d8b7e99b64e73881478ec5da872153ecea`.
- ARM64: `f0d2d57abbcdb38bc2e0b9da3e5d7ec7960676da6e0aa7b0e3fd191396c807de`; BuildId `84706fc1c3ec5831abbbdb190b2ff5c93e50283b`.
- Código/backup: `32c33eebd4c984168eb0d68e9073ad6e9e53749d050f81030740ca8f1346d790`.

A compilação Docker terminou com `BUILD SUCCESSFUL`/código 0. A inspeção ELF confirmou `ELF32 ARM/EABI5` para `armeabi-v7a` e `ELF64 AArch64` para `arm64-v8a`. Esta correção ainda requer teste físico no aparelho e logcat reproduzindo a seleção de nascimento; portanto, não é declarada como eliminação comprovada de todos os crashes sem esse teste.

## Regressão e correção de alinhamento — v118

O teste informado pelo usuário revelou uma regressão da v117: o aplicativo passou a fechar antes de mostrar a tela de escolha. A causa mais provável foi identificada na própria proteção adicionada: `PLAYER_SPAWN_INFO` é uma estrutura `#pragma pack(1)`, e a validação acessava diretamente floats e inteiros potencialmente desalinhados. Em ARMv7, isso pode produzir `SIGBUS` durante o caminho de seleção.

Na v118, as validações de `netrpc.cpp` e `localplayer.cpp` foram mantidas, mas todos os campos da estrutura compactada são copiados com `memcpy` para variáveis alinhadas antes de qualquer comparação matemática. A v117 deve ser descartada; a v118 é a primeira versão construída com essa correção.

### Artefatos v118

- APK universal: `build_out/imperio-city-armv7-spawn-alignment-v118-debug.apk`.
- Biblioteca ARMv7: `build_out/v118-libs/libsamp-armeabi-v7a.so` — SHA-256 `51370d97b814798d04781da9b78f0d0888d4293e2cbdb7f245c3824afc33f362`; BuildId `467410ff71b90f744c5d7ff9698929c8e6d04298`.
- Biblioteca ARM64: `build_out/v118-libs/libsamp-arm64-v8a.so` — SHA-256 `46e8d76e723347d690e508407b3bf6e3269d7ce8c31a3928f35cbc7415af66ec`; BuildId `d53c9465f17c4dbd6b70ea9cb542025d681120f4`.
- APK SHA-256: `e72b0daa422d5e5c76ce3dfab54046a9909b1e2274233f3cb4211277c5a5549a`.

A v118 compilou com `BUILD SUCCESSFUL` usando memória reduzida e foi confirmada como ELF32 ARM e ELF64 AArch64. Ainda é obrigatório testar no aparelho; não se declara ausência total de crash sem reproduzir a entrada e a tela de seleção com logcat.

## Reversão da regressão de seleção e proteção mínima — v119

O usuário confirmou que a v116 entrava normalmente e mostrava as opções de nascimento, enquanto v117/v118 voltavam à tela branca antes dessa etapa. Por isso, as alterações específicas de validação agressiva de `PLAYER_SPAWN_INFO`, callbacks de seleção e leituras de payload foram removidas, retornando `netrpc.cpp`, `localplayer.cpp` e `netgame.cpp` ao baseline anterior à regressão.

A v119 mantém somente proteções de baixo risco e independentes do layout compactado:

- `netgame.h`: getters dos pools retornam `nullptr` quando `m_pPools` ainda não existe, evitando dereferência durante transições/destruição.
- `netrpc.cpp`: `RequestClass()` e `RequestSpawn()` rejeitam RPC sem entrada, sem `pNetGame`, sem pool ou sem jogador local.
- `localplayer.cpp`: `Spawn()` não continua se `pGame`, `pNetGame`, RakClient, jogador local ou ped interno ainda não estiverem inicializados.
- `app/build.gradle`: `versionCode 119`, `versionName "migracao_agrupada_119"` para permitir instalação por cima quando o Android aceitar a assinatura instalada.

A compilação Docker da v119 terminou com `BUILD SUCCESSFUL` nas ABIs `armeabi-v7a` e `arm64-v8a`. A versão não foi testada fisicamente nesta sessão; portanto, a entrega é uma build fundamentada para reteste, não uma declaração de eliminação definitiva dos crashes.
