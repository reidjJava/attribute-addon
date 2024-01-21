package me.reidj.attributeaddon.attribute.impl

import me.reidj.attributeaddon.app
import me.reidj.attributeaddon.attribute.DamageAttributeResolver
import me.reidj.hikari.HikariAPI
import me.reidj.hikari.scheduler.TaskScheduler
import org.bukkit.entity.Player
import org.bukkit.event.entity.EntityDamageByEntityEvent

class ChainsOfImmobility : DamageAttributeResolver() {

    override val configurationPath = super.configurationPath + "chains_immobility."

    override fun getCoolDown() = HikariAPI.configLong("${configurationPath}coolDown")

    override fun onDamage(event: EntityDamageByEntityEvent): Pair<Player, Player>? {
        val pair = super.onDamage(event) ?: return null
        val entityId = pair.second.uniqueId

        app.stunnedPlayers.add(entityId)

        TaskScheduler.postpone(HikariAPI.configInt("${configurationPath}durationImmobilization") * 20L) {
            app.stunnedPlayers.remove(
                entityId
            )
        }

        return pair
    }
}