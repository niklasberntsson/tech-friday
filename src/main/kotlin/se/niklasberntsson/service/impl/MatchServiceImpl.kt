package se.niklasberntsson.service.impl

import se.niklasberntsson.model.Match
import se.niklasberntsson.service.MatchService
import java.util.concurrent.ConcurrentHashMap

class MatchServiceImpl : MatchService {
    private val matches = ConcurrentHashMap<String, Match>()

    override fun getMatch(id: String): Match? {
        return matches[id]
    }

    override fun createMatch(match: Match): Match {
        matches[match.id] = match
        return match
    }

    override fun updateMatch(id: String, match: Match): Match? {
        return if (matches.containsKey(id)) {
            matches[id] = match
            match
        } else {
            null
        }
    }

    override fun deleteMatch(id: String): Boolean {
        return matches.remove(id) != null
    }
}
