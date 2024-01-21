package me.reidj.attributeaddon.attribute.impl

import me.reidj.attributeaddon.attribute.DamageAttributeResolver
import me.reidj.hikari.HikariAPI
import org.bukkit.entity.Player
import org.bukkit.event.entity.EntityDamageByEntityEvent

class ArcaneFlame : DamageAttributeResolver() {

    override val configurationPath = super.configurationPath + "arcane_flame."

    override fun getCoolDown() = HikariAPI.configLong("${configurationPath}coolDown")

    override fun onDamage(event: EntityDamageByEntityEvent): Pair<Player, Player>? {
        val pair = super.onDamage(event) ?: return null

        pair.second.fireTicks = HikariAPI.configInt("${configurationPath}fireTicks") * 20

        return pair
    }
}