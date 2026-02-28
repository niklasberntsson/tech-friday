#!/bin/bash

# Färger för output
GREEN='\033[0;32m'
NC='\033[0m' # No Color

echo "🧹 Raderar Kotlin- och Gradle-relaterade filer..."

# Radera källkod och byggfiler
rm -rf src
rm -rf build
rm -rf out
rm -rf .gradle

# Radera Gradle-konfiguration
rm -f build.gradle.kts
rm -f settings.gradle.kts
rm -f gradlew
rm -f gradlew.bat
rm -rf gradle/

# Radera IntelliJ-specifika Kotlin/Gradle-inställningar men behåll mappen om den behövs
# Vi raderar de specifika filerna för att tvinga en om-import i IDE:n
rm -f .idea/gradle.xml
rm -f .idea/kotlinc.xml
rm -f .idea/compiler.xml
rm -f .idea/misc.xml
rm -f .idea/vcs.xml
rm -f .idea/.name
rm -f .idea/modules.xml
rm -rf .idea/modules/
rm -rf .idea/libraries/

echo -e "${GREEN}✅ Rensning klar! Dokumentation och projektstruktur är intakt.${NC}"
echo "Du kan nu be Gemini CLI att skapa upp API:et igen."
