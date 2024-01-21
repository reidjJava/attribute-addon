package me.reidj.attributeaddon.attribute.impl

import me.reidj.attributeaddon.attribute.DamageAttributeResolver
import me.reidj.hikari.HikariAPI
import org.bukkit.entity.Player
import org.bukkit.event.entity.EntityDamageByEntityEvent

class LightningWhirlwind : DamageAttributeResolver() {

    override val configurationPath = super.configurationPath + "lightning_whirlwind."

    override fun getCoolDown() = HikariAPI.configLong("${configurationPath}coolDown")

    override fun onDamage(event: EntityDamageByEntityEvent): Pair<Player, Player>? {
        val pair = super.onDamage(event) ?: return null

        pair.second.damage(
            if (Math.random() < 0.01) HikariAPI.configDouble("${configurationPath}damageIfLucky")
            else HikariAPI.configDouble("${configurationPath}damageIfUnlucky")
        )

        return pair
    }
}