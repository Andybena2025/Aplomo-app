#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")/.."
base=${1:-rula_ergonomia}
case "$base" in rula_ergonomia|rula_ergonomia_pruebas) ;; *) exit 2 ;; esac
cliente=${MYSQL:-mysql}
existe=$("$cliente" --default-character-set=utf8mb4 -u root -N "$base" -e "SELECT COUNT(*) FROM information_schema.columns WHERE table_schema=DATABASE() AND table_name='evaluacion' AND column_name='notas_preguntas'")
if [[ "$existe" == 0 ]]; then
  umask 077
  mkdir -p config/respaldos
  mysqldump --default-character-set=utf8mb4 --single-transaction --set-gtid-purged=OFF -u root "$base" > "config/respaldos/antes_paso43_${base}_$(date +%Y%m%d_%H%M%S)_$RANDOM.sql"
  "$cliente" --default-character-set=utf8mb4 -u root "$base" < docs/base_de_datos/migracion_paso43.sql
fi
