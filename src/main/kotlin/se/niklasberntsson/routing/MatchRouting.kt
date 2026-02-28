package se.niklasberntsson.routing

import io.ktor.http.*
import io.ktor.server.application.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import se.niklasberntsson.model.Match
import se.niklasberntsson.model.MatchSet
import se.niklasberntsson.service.MatchService

fun Route.matchRouting(matchService: MatchService) {
    route("/match") {
        get("/{id}") {
            val id = call.parameters["id"] ?: return@get call.respond(HttpStatusCode.BadRequest)
            val match = matchService.getMatch(id)
            if (match == null) {
                call.respond(HttpStatusCode.NotFound)
            } else {
                call.respond(match)
            }
        }

        post {
            try {
                val match = call.receive<Match>()
                val createdMatch = matchService.createMatch(match)
                call.respond(HttpStatusCode.Created, createdMatch)
            } catch (e: IllegalArgumentException) {
                call.respond(HttpStatusCode.BadRequest, e.message ?: "Invalid request")
            }
        }

        put("/{id}") {
            try {
                val id = call.parameters["id"] ?: return@put call.respond(HttpStatusCode.BadRequest)
                val match = call.receive<Match>()
                val updatedMatch = matchService.updateMatch(id, match)
                if (updatedMatch == null) {
                    call.respond(HttpStatusCode.NotFound)
                } else {
                    call.respond(updatedMatch)
                }
            } catch (e: IllegalArgumentException) {
                call.respond(HttpStatusCode.BadRequest, e.message ?: "Invalid request")
            }
        }

        put("/{id}/score") {
            val id = call.parameters["id"] ?: return@put call.respond(HttpStatusCode.BadRequest)
            val sets = call.receive<List<MatchSet>>()
            val updatedMatch = matchService.updateScore(id, sets)
            if (updatedMatch == null) {
                call.respond(HttpStatusCode.NotFound)
            } else {
                call.respond(updatedMatch)
            }
        }

        delete("/{id}") {
            val id = call.parameters["id"] ?: return@delete call.respond(HttpStatusCode.BadRequest)
            if (matchService.deleteMatch(id)) {
                call.respond(HttpStatusCode.NoContent)
            } else {
                call.respond(HttpStatusCode.NotFound)
            }
        }
    }
}
