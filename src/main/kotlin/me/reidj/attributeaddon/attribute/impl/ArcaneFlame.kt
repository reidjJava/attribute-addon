package me.reidj.attributeaddon.attribute.impl

import me.reidj.attributeaddon.app
import me.reidj.attributeaddon.attribute.DamageAttributeResolver
import org.bukkit.entity.Player
import org.bukkit.event.entity.EntityDamageByEntityEvent

class ArcaneFlame : DamageAttributeResolver() {

    override fun getCoolDown() = app.attributesManager.arcaneFlameFireTicks

    override fun onDamage(event: EntityDamageByEntityEvent): Pair<Player, Player>? {
        val pair = super.onDamage(event) ?: return null

        pair.second.fireTicks = 3 * 20

        return pair
    }
}