# Termux + GitHub Actions

O Termux é usado para enviar a source. A compilação acontece no GitHub Actions, porque este projeto usa ferramentas Android nativas que não executam diretamente no ambiente ARM64 do Termux comum.

## 1. Preparar o Termux

```bash
pkg update -y
pkg install git -y
termux-setup-storage
```

Extraia a source e entre na pasta:

```bash
unzip CAMPINA_ROLEPLAY-source-atualizada-ID-191.96.78.19-25619.zip
cd campina_roleplay
```

## 2. Criar o repositório

No GitHub, crie um repositório vazio, sem README e sem `.gitignore`. Depois, no Termux:

```bash
chmod +x scripts/termux-publicar.sh
./scripts/termux-publicar.sh https://github.com/SEU_USUARIO/NOME_DO_REPOSITORIO.git
```

Quando o GitHub pedir autenticação, use um Personal Access Token no lugar da senha. Não coloque tokens dentro dos arquivos ou scripts.

## 3. Baixar o APK

Depois do `push`, abra o repositório no GitHub e entre em **Actions**. O workflow **Android APK** será executado automaticamente. Ao terminar, abra a execução, vá até **Artifacts** e baixe `campina-roleplay-debug`.

Também é possível iniciar manualmente em **Actions > Android APK > Run workflow**.

## Observação importante

O pacote contém o código Java decompilado em `referencias_importacao/java_decompilado`. O build atual usa as classes em `app/src/main/java` e bibliotecas nativas em `app/src/main/jniLibs`. Portanto, antes de distribuir o APK, confirme no código compilado que o endpoint `191.96.78.19:25619` está realmente sendo usado; alterar somente uma referência decompilada não muda automaticamente uma biblioteca `.so` já compilada.
