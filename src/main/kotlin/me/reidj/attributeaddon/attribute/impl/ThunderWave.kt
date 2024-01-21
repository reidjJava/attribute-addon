package me.reidj.attributeaddon.attribute.impl

import me.reidj.attributeaddon.attribute.DamageAttributeResolver
import me.reidj.hikari.HikariAPI
import org.bukkit.entity.Player
import org.bukkit.event.entity.EntityDamageByEntityEvent

class ThunderWave : DamageAttributeResolver() {

    override val configurationPath = super.configurationPath + "thunder_wave."

    override fun getCoolDown() = HikariAPI.configLong("${configurationPath}coolDown.")

    override fun onDamage(event: EntityDamageByEntityEvent): Pair<Player, Player>? {
        val pair = super.onDamage(event) ?: return null
        val damager = pair.second
        val radius = HikariAPI.configDouble("${configurationPath}radius")

        damager.getNearbyEntities(radius, radius, radius)
            .filterIsInstance<Player>()
            .forEach {
                val unitVector = it.location.toVector().subtract(damager.location.toVector().normalize())
                it.velocity = unitVector.multiply(HikariAPI.configInt("${configurationPath}knockBackForce"))
            }

        return pair
    }
}