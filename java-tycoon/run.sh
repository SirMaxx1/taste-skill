#!/bin/sh
# Baut und startet Code Tycoon. Braucht ein JDK ab Version 17.
set -e
cd "$(dirname "$0")"
if ! command -v javac >/dev/null 2>&1; then
    echo "Kein JDK gefunden. Installiere ein JDK ab Version 17, z. B. von https://adoptium.net"
    exit 1
fi
mkdir -p out
javac -encoding UTF-8 -d out src/tycoon/*.java
exec java -cp out tycoon.Main
