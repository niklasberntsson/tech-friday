package se.niklasberntsson

import io.ktor.client.call.*
import io.ktor.client.plugins.contentnegotiation.*
import io.ktor.client.request.*
import io.ktor.http.*
import io.ktor.serialization.kotlinx.json.*
import io.ktor.server.testing.*
import org.junit.jupiter.api.Test
import se.niklasberntsson.model.*
import kotlin.test.assertEquals

class MatchIntegrationTest {

    @Test
    fun `should perform full CRUD on a single match`() = testApplication {
        application {
            module()
        }
        
        val client = createClient {
            install(ContentNegotiation) {
                json()
            }
        }

        // 1. Skapa en match (POST)
        val newMatch = Match(
            id = "match-1",
            team1 = Team("t1", listOf(Player("p1", "Niklas"))),
            team2 = Team("t2", listOf(Player("p2", "Bengan"))),
            config = MatchConfig(maxSets = 3, timeBased = false, tieBreak = true),
            status = MatchStatus.PENDING,
            sets = listOf(MatchSet("set-1", 2, 1))
        )

        val createResponse = client.post("/match") {
            contentType(ContentType.Application.Json)
            setBody(newMatch)
        }
        assertEquals(HttpStatusCode.Created, createResponse.status)

        // 2. Hämta matchen (GET)
        val getResponse = client.get("/match/match-1")
        assertEquals(HttpStatusCode.OK, getResponse.status)
        val fetchedMatch = getResponse.body<Match>()
        assertEquals("match-1", fetchedMatch.id)
        assertEquals(2, fetchedMatch.sets[0].team1Score)

        // 3. Uppdatera matchen (PUT)
        val updatedMatch = fetchedMatch.copy(status = MatchStatus.IN_PROGRESS)
        val putResponse = client.put("/match/match-1") {
            contentType(ContentType.Application.Json)
            setBody(updatedMatch)
        }
        assertEquals(HttpStatusCode.OK, putResponse.status)
        assertEquals(MatchStatus.IN_PROGRESS, putResponse.body<Match>().status)

        // 4. Radera matchen (DELETE)
        val deleteResponse = client.delete("/match/match-1")
        assertEquals(HttpStatusCode.NoContent, deleteResponse.status)

        // 5. Verifiera att den är borta
        val finalGetResponse = client.get("/match/match-1")
        assertEquals(HttpStatusCode.NotFound, finalGetResponse.status)
    }
}
