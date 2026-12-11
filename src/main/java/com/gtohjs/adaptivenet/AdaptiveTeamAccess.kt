
package com.gtohjs.adaptivenet

import com.hepdd.gtmthings.utils.TeamUtil
import java.util.UUID

internal object AdaptiveTeamAccess {
    @JvmStatic
    fun teamOf(player: UUID): UUID = TeamUtil.getTeamUUID(player) ?: player

    @JvmStatic
    fun sameTeam(first: UUID, second: UUID): Boolean = first == second || teamOf(first) == teamOf(second)
}
