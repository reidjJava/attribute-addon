package me.reidj.attributeaddon.attribute.impl

import me.reidj.attributeaddon.app
import me.reidj.attributeaddon.attribute.DamageAttributeResolver
import org.bukkit.entity.Player
import org.bukkit.event.entity.EntityDamageByEntityEvent

class ElectricalDischarge : DamageAttributeResolver() {
    override fun getCoolDown() = app.attributesManager.electricalDischargeCoolDown

    override fun onDamage(event: EntityDamageByEntityEvent): Pair<Player, Player>? {
        val pair = super.onDamage(event) ?: return null
        val radius = app.attributesManager.electricalDischargeRadius

        pair.first.getNearbyEntities(radius, radius, radius)
            .filterIsInstance<Player>()
            .forEach { it.damage(app.attributesManager.electricalDischargeDamage) }

        return pair
    }
}