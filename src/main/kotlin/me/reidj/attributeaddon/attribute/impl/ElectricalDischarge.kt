package me.reidj.attributeaddon.attribute.impl

import me.reidj.attributeaddon.attribute.DamageAttributeResolver
import me.reidj.hikari.HikariAPI
import org.bukkit.entity.Player
import org.bukkit.event.entity.EntityDamageByEntityEvent

class ElectricalDischarge : DamageAttributeResolver() {

    override val configurationPath = super.configurationPath + "electrical_discharge."

    override fun getCoolDown() = HikariAPI.configLong("${configurationPath}coolDown")

    override fun onDamage(event: EntityDamageByEntityEvent): Pair<Player, Player>? {
        val pair = super.onDamage(event) ?: return null
        val radius = HikariAPI.configDouble("${configurationPath}radius")

        pair.first.getNearbyEntities(radius, radius, radius)
            .filterIsInstance<Player>()
            .forEach { it.damage(HikariAPI.configDouble("${configurationPath}damage")) }

        return pair
    }
}