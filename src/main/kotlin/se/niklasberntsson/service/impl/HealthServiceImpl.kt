package se.niklasberntsson.service.impl

import se.niklasberntsson.service.HealthService

class HealthServiceImpl : HealthService {
    override fun getHealthStatus(): String {
        return "Tech Friday - Tennis API"
    }
}
