package se.niklasberntsson.service

import se.niklasberntsson.model.Match
import se.niklasberntsson.model.MatchSet

interface MatchService {
    fun getMatch(id: String): Match?
    fun createMatch(match: Match): Match
    fun updateMatch(id: String, match: Match): Match?
    fun deleteMatch(id: String): Boolean
    fun updateScore(id: String, sets: List<MatchSet>): Match?
}
