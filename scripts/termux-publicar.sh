#!/data/data/com.termux/files/usr/bin/bash
set -euo pipefail

if [ "$#" -lt 1 ]; then
  echo "Uso: ./scripts/termux-publicar.sh https://github.com/USUARIO/REPOSITORIO.git"
  exit 1
fi

REPO_URL="$1"
BRANCH="${2:-main}"

command -v git >/dev/null || { echo "Instale o Git: pkg install git"; exit 1; }

git init
git add .
git commit -m "Configurar servidor 191.96.78.19:25619 e build Android" || true
git branch -M "$BRANCH"
git remote remove origin 2>/dev/null || true
git remote add origin "$REPO_URL"
git push -u origin "$BRANCH"

echo "Código enviado. Abra a aba Actions no GitHub para acompanhar a compilação."
