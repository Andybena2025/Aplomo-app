#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")/.."
MYSQL=${MYSQL:-mysql}
# Primero conserva una copia privada si esta base contiene texto dañado.
necesita=$("$MYSQL" --default-character-set=utf8mb4 -u root -N rula_ergonomia -e "SELECT EXISTS(SELECT 1 FROM regla_sugerencia WHERE REGEXP_LIKE(texto_sugerido,'[ÃÂ]','c')) OR EXISTS(SELECT 1 FROM sugerencia WHERE REGEXP_LIKE(descripcion,'[ÃÂ]','c'))")
if [[ "$necesita" == 1 ]]; then
  (umask 077; mkdir -p config/respaldos
   mysqldump --default-character-set=utf8mb4 -u root --single-transaction --set-gtid-purged=OFF rula_ergonomia > "config/respaldos/antes_paso42_$(date +%Y%m%d_%H%M%S)_$RANDOM.sql") || exit 1
  "$MYSQL" --default-character-set=utf8mb4 -u root rula_ergonomia < docs/base_de_datos/reparar_texto_paso42.sql || exit 1
fi
