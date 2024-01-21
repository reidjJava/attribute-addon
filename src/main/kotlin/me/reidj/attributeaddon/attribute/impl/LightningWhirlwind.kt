package me.reidj.attributeaddon.attribute.impl

import me.reidj.attributeaddon.app
import me.reidj.attributeaddon.attribute.DamageAttributeResolver
import org.bukkit.entity.Player
import org.bukkit.event.entity.EntityDamageByEntityEvent

class LightningWhirlwind : DamageAttributeResolver() {
    override fun getCoolDown() = app.attributesManager.lightningWhirlwindCoolDown

    override fun onDamage(event: EntityDamageByEntityEvent): Pair<Player, Player>? {
        val pair = super.onDamage(event) ?: return null

        pair.second.damage(
            if (Math.random() < 0.01) app.attributesManager.luckyLightningWhirlwindDamage
            else app.attributesManager.unluckyLightningWhirlwindDamage
        )

        return pair
    }
}