package se.niklasberntsson.routing

import io.ktor.server.application.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import se.niklasberntsson.service.HealthService
import kotlinx.serialization.Serializable

@Serializable
data class HealthResponse(val message: String)

fun Route.healthRouting(healthService: HealthService) {
    get("/health") {
        // Vi returnerar det specifika meddelandet i json enligt dokumentationen
        call.respond(HealthResponse(message = "Tennis API is alive and kicking..."))
    }
}
