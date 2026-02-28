package se.niklasberntsson.service.impl

import org.junit.jupiter.api.Test
import kotlin.test.assertEquals

class HealthServiceImplTest {
    private val healthService = HealthServiceImpl()

    @Test
    fun `should return Tech Friday - Tennis API message`() {
        val expected = "Tech Friday - Tennis API"
        val actual = healthService.getHealthStatus()
        assertEquals(expected, actual)
    }
}
