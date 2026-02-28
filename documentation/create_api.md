# Create API

**Projektnamn** se.niklasberntsson.tennis-api

Skapa ett Kotlin API med Ktor, se `../Gemini.md`

Projektet ska kunna köras

## Endpoint

### Health

- [GET]/health med response

```json
{
  "message": "Tennis API is alive and kicking..."
}
```

- healthService
- healthServiceImpl # Endast returnera 'Tech Friday - Tennis API'
- Skapa test för healthServiceImpl

## Glöm inte följande

## Felsökning (om projektet inte startar) 🛠️

### "Module not specified" i IntelliJ

Om Run-konfigurationen saknar moduler beror det oftast på att Gradle-synken har pausats.

1. Öppna **Gradle-fliken** till höger.
2. Klicka på **Reload All Gradle Projects** (snurrpilarna).
3. Kontrollera att `build.gradle.kts` inte har några kompileringsfel.

### SDK saknas

Om projektet inte hittar Java:

1. Gå till `File > Project Structure > Project`.
2. Säkerställ att **SDK** är satt till version 17 eller högre.
