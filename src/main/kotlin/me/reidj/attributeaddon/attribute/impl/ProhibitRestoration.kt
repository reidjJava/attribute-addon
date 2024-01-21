package me.reidj.attributeaddon.attribute.impl

import me.reidj.attributeaddon.app
import me.reidj.attributeaddon.attribute.DamageAttributeResolver
import me.reidj.hikari.HikariAPI
import me.reidj.hikari.scheduler.TaskScheduler
import org.bukkit.entity.Player
import org.bukkit.event.entity.EntityDamageByEntityEvent

class ProhibitRestoration : DamageAttributeResolver() {

    override val configurationPath = super.configurationPath + "prohibit_restoration."

    override fun getCoolDown() = HikariAPI.configLong("${configurationPath}coolDown")

    override fun onDamage(event: EntityDamageByEntityEvent): Pair<Player, Player>? {
        val pair = super.onDamage(event) ?: return null
        val entityId = pair.second.uniqueId

        app.playersProhibitedRegenerations.add(entityId)

        TaskScheduler.postpone(HikariAPI.configLong("${configurationPath}duration") * 20L) {
            app.playersProhibitedRegenerations.remove(entityId)
        }

        return pair
    }
}