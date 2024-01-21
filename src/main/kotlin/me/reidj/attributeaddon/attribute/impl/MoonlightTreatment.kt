package me.reidj.attributeaddon.attribute.impl

import me.reidj.attributeaddon.app
import me.reidj.attributeaddon.attribute.DamageAttributeResolver
import org.bukkit.entity.Player
import org.bukkit.event.entity.EntityDamageByEntityEvent
import java.lang.invoke.MethodHandles

class MoonlightTreatment : DamageAttributeResolver() {
    override fun getCoolDown() = app.attributesManager.moonLightTreatmentCoolDown

    override fun onDamage(event: EntityDamageByEntityEvent): Pair<Player, Player>? {
        val pair = super.onDamage(event) ?: return null
        val damager = pair.first
        val damagerHealth =
            MethodHandles.lookup().unreflect(EntityDamageByEntityEvent::class.java.getMethod("getHealth"))
                .invoke(damager) as Double
        val damagerMaxHealth  =
            MethodHandles.lookup().unreflect(EntityDamageByEntityEvent::class.java.getMethod("getMaxHealth"))
                .invoke(damager) as Double

        damager.setHealth(Math.min(damagerMaxHealth, damagerHealth + app.attributesManager.healingSpellPower))

        return pair
    }
}