package se.niklasberntsson

import io.ktor.serialization.kotlinx.json.*
import io.ktor.server.application.*
import io.ktor.server.engine.*
import io.ktor.server.netty.*
import io.ktor.server.plugins.contentnegotiation.*
import io.ktor.server.routing.*
import se.niklasberntsson.routing.healthRouting
import se.niklasberntsson.routing.matchRouting
import se.niklasberntsson.service.impl.HealthServiceImpl
import se.niklasberntsson.service.impl.MatchServiceImpl

fun main() {
    embeddedServer(Netty, port = 8080, host = "0.0.0.0", module = Application::module)
        .start(wait = true)
}

fun Application.module() {
    install(ContentNegotiation) {
        json()
    }
    
    val healthService = HealthServiceImpl()
    val matchService = MatchServiceImpl()
    
    routing {
        healthRouting(healthService)
        matchRouting(matchService)
    }
}
