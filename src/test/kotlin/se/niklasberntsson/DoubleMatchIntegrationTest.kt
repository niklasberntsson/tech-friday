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
import kotlin.test.assertTrue

class DoubleMatchIntegrationTest {

    @Test
    fun `should create and update score for a double match`() = testApplication {
        application {
            module()
        }

        val client = createClient {
            install(ContentNegotiation) {
                json()
            }
        }

        // 1. Skapa en dubbelmatch (POST)
        val doubleMatch = Match(
            id = "double-1",
            team1 = Team("t1", listOf(Player("p1", "Niklas"), Player("p2", "Bengan"))),
            team2 = Team("t2", listOf(Player("p3", "Roger"), Player("p4", "Rafa"))),
            config = MatchConfig(maxSets = 3, timeBased = false, tieBreak = true, matchType = MatchType.DOUBLE),
            status = MatchStatus.PENDING,
            sets = emptyList()
        )

        val createResponse = client.post("/match") {
            contentType(ContentType.Application.Json)
            setBody(doubleMatch)
        }
        assertEquals(HttpStatusCode.Created, createResponse.status)

        // 2. Uppdatera poängen (PUT /match/{id}/score)
        val newSets = listOf(MatchSet("set-1", 6, 4), MatchSet("set-2", 3, 2))
        val scoreResponse = client.put("/match/double-1/score") {
            contentType(ContentType.Application.Json)
            setBody(newSets)
        }
        assertEquals(HttpStatusCode.OK, scoreResponse.status)
        val updatedMatch = scoreResponse.body<Match>()
        assertEquals(2, updatedMatch.sets.size)
        assertEquals(6, updatedMatch.sets[0].team1Score)

        // 3. Verifiera GET
        val getResponse = client.get("/match/double-1")
        val fetchedMatch = getResponse.body<Match>()
        assertEquals(MatchType.DOUBLE, fetchedMatch.config.matchType)
    }

    @Test
    fun `should fail to create double match with only one player per team`() = testApplication {
        application {
            module()
        }

        val client = createClient {
            install(ContentNegotiation) {
                json()
            }
        }

        val invalidDoubleMatch = Match(
            id = "invalid-double",
            team1 = Team("t1", listOf(Player("p1", "Niklas"))),
            team2 = Team("t2", listOf(Player("p2", "Bengan"))),
            config = MatchConfig(maxSets = 3, timeBased = false, tieBreak = true, matchType = MatchType.DOUBLE),
            status = MatchStatus.PENDING
        )

        val response = client.post("/match") {
            contentType(ContentType.Application.Json)
            setBody(invalidDoubleMatch)
        }
        assertEquals(HttpStatusCode.BadRequest, response.status)
        val errorBody = response.body<String>()
        assertTrue(errorBody.contains("DOUBLE match must have 2 players per team"))
    }
}
