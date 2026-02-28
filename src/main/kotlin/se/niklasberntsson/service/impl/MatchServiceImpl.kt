package se.niklasberntsson.service.impl

import se.niklasberntsson.model.Match
import se.niklasberntsson.model.MatchSet
import se.niklasberntsson.model.MatchType
import se.niklasberntsson.service.MatchService
import java.util.concurrent.ConcurrentHashMap

class MatchServiceImpl : MatchService {
    private val matches = ConcurrentHashMap<String, Match>()

    override fun getMatch(id: String): Match? {
        return matches[id]
    }

    override fun createMatch(match: Match): Match {
        validateMatch(match)
        matches[match.id] = match
        return match
    }

    override fun updateMatch(id: String, match: Match): Match? {
        return if (matches.containsKey(id)) {
            validateMatch(match)
            matches[id] = match
            match
        } else {
            null
        }
    }

    override fun deleteMatch(id: String): Boolean {
        return matches.remove(id) != null
    }

    override fun updateScore(id: String, sets: List<MatchSet>): Match? {
        val existingMatch = matches[id] ?: return null
        val updatedMatch = existingMatch.copy(sets = sets)
        matches[id] = updatedMatch
        return updatedMatch
    }

    private fun validateMatch(match: Match) {
        val expectedPlayers = when (match.config.matchType) {
            MatchType.SINGLE -> 1
            MatchType.DOUBLE -> 2
        }

        if (match.team1.players.size != expectedPlayers || match.team2.players.size != expectedPlayers) {
            throw IllegalArgumentException("${match.config.matchType} match must have $expectedPlayers players per team")
        }
    }
}
