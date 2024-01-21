package me.reidj.attributeaddon.attribute.impl

import me.reidj.attributeaddon.attribute.DamageAttributeResolver
import me.reidj.hikari.HikariAPI
import me.reidj.hikari.scheduler.TaskScheduler
import org.bukkit.entity.Player
import org.bukkit.event.entity.EntityDamageByEntityEvent

class RainArrows : DamageAttributeResolver() {

    override val configurationPath = super.configurationPath + "rain_arrows."

    override fun getCoolDown() = HikariAPI.configLong("${configurationPath}coolDown")

    override fun onDamage(event: EntityDamageByEntityEvent): Pair<Player, Player>? {
        val pair = super.onDamage(event) ?: return null
        val entity = pair.second

        TaskScheduler.postpone(10) {
            for (i in 0 until HikariAPI.configInt("${configurationPath}arrowsAmount")) {
                val headLocation = entity.eyeLocation

                headLocation.add(0.0, 4.0, 0.0)

                val offsetX = (Math.random() - 0.5) * 2
                val offsetY = (Math.random() - 0.5) * 2
                val offsetZ = (Math.random() - 0.5) * 2

                val spawnLocation = headLocation.clone().add(offsetX, offsetY, offsetZ)

                entity.world.spawnArrow(spawnLocation, entity.location.direction, 0.0f, 1F)
            }
        }

        return pair
    }
}