# tennis-court-api

Kotlin Backend: Ett API byggt med Ktor >3.X.X som agerar gateway, hanterar autentisering (JWT). Ingen databas behövs för detta demo

## API Targets

- **Matches** The API should handle different kind of matches (Americano, Singles, Doubles, Series and more)

## Teknisk Stack

Vi använder en modern, typsäker stack för att säkerställa hög prestanda och utvecklarupplevelse:

- Java 22
- Språk: Kotlin 2.x
- Server: Ktor 3.X.X (Async & Coroutines-baserad)
- Serialisering: kotlinx-serialization (Ingen reflektion, snabbare runtime)
- Säkerhet: JWT via Auth0

## Projektstruktur

```
src/main/kotlin/se/niklasberntsson/
├── Application.kt              # Startpunkt (Main-metod)
├── plugins/                    # Ktor-konfiguration (Serialization, Security, HTTP)
├── routing/                    # Endpoints (Controller-lagret)
│   └── UserRouting.kt
├── service/
│   ├── UserService.kt          # INTERFACE
│   └── impl/
│       └── UserServiceImpl.kt  # IMPLEMENTATION
├── model/                      # Domänmodeller & DTOs
│   ├── User.kt                 # Exposed Table definition
│   └── UserDto.kt              # kotlinx-serialization klasser
└── util/
src/test/kotlin/se/niklasberntsson/ # Tester
├── service/
│   ├── UserServiceImplTest.kt          # INTERFACE
```

## Test

För att säkerställa hög kvalitet och enkel underhållbarhet följer vi dessa test-principer:

### Verktyg

- **JUnit 5**: Standard runner för alla tester.
- **MockK**: För typsäker mocking i Kotlin (bättre än Mockito för Kotlin-specifika features).
- **Ktor Test Application**: För att testa API-endpoints utan att starta en riktig server.

### Testtyper

1. **Unit Tests (Service-lagret)**:
   - Testar affärslogik isolerat.
   - Mocka externa beroenden (t.ex. andra tjänster eller repositories).
   - Filnamn: `UserServiceImplTest.kt`

2. **Integration Tests (Routing-lagret)**:
   - Använd `testApplication` från Ktor.
   - Validerar HTTP-statuskoder, headers och JSON-respons.
   - Mocka service-lagret för att testa routing-logiken isolerat.

### Best Practices

- **Beskrivande namn**: Använd backticks för att skriva läsbara testnamn:
  ```kotlin
  @Test
  fun `skall returnera 401 om JWT saknas`() { ... }
  ```
- **AAA-mönstret**: Dela upp testen i tydliga block: `Arrange` (Given), `Act` (When), `Assert` (Then).
- **Sociala tester**: Undvik att mocka interna hjälp-klasser; mocka bara gränssnittet mot externa system eller andra lager.
- **Data-driven testing**: Använd `@ParameterizedTest` för att testa flera indata-kombinationer i samma testfall.

### Exempel: Routing-test (Integration)

```kotlin
@Test
fun `test match details endpoint`() = testApplication {
    application { configureRouting() }
    val response = client.get("/matches/123")
    assertEquals(HttpStatusCode.OK, response.status)
}
```

### Exempel: Service-test (Unit)

```kotlin
class UserServiceTest {
    private val repository = mockk<UserRepository>()
    private val service = UserServiceImpl(repository)

    @Test
    fun `skall hämta användare om den finns`() {
        val user = User(id = 1, name = "Niklas")
        every { repository.findById(1) } returns user

        val result = service.getUser(1)

        assertEquals(user, result)
        verify(exactly = 1) { repository.findById(1) }
    }
}
```
