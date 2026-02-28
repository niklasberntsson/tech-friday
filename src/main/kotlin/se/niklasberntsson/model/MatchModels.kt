package se.niklasberntsson.model

import kotlinx.serialization.Serializable
import java.time.Instant

@Serializable
data class Player(
    val id: String,
    val name: String
)

@Serializable
data class Team(
    val id: String,
    val players: List<Player>
)

@Serializable
data class MatchSet(
    val id: String,
    val team1Score: Int,
    val team2Score: Int
)

@Serializable
enum class MatchStatus {
    PENDING, IN_PROGRESS, FINISHED
}

@Serializable
enum class MatchType {
    SINGLE, DOUBLE
}

@Serializable
data class MatchConfig(
    val maxSets: Int,
    val timeBased: Boolean,
    val tieBreak: Boolean,
    val matchType: MatchType = MatchType.SINGLE
)

@Serializable
data class Match(
    val id: String,
    val team1: Team,
    val team2: Team,
    val config: MatchConfig,
    val status: MatchStatus,
    val startTime: String? = null,
    val endTime: String? = null,
    val sets: List<MatchSet> = emptyList(),
    val isPublic: Boolean = true
)
