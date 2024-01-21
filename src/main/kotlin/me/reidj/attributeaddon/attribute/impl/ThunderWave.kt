package me.reidj.attributeaddon.attribute.impl

import me.reidj.attributeaddon.app
import me.reidj.attributeaddon.attribute.DamageAttributeResolver
import org.bukkit.entity.Player
import org.bukkit.event.entity.EntityDamageByEntityEvent

class ThunderWave : DamageAttributeResolver() {
    override fun getCoolDown() = app.attributesManager.thunderWaveCoolDown

    override fun onDamage(event: EntityDamageByEntityEvent): Pair<Player, Player>? {
        val pair = super.onDamage(event) ?: return null
        val damager = pair.second
        val radius = app.attributesManager.thunderStrikeRadius

        damager.getNearbyEntities(radius, radius, radius)
            .filterIsInstance<Player>()
            .forEach {
                val unitVector = it.location.toVector().subtract(damager.location.toVector().normalize())
                it.velocity = unitVector.multiply(app.attributesManager.thunderStrikeKnockBackForce)
            }

        return pair
    }
}