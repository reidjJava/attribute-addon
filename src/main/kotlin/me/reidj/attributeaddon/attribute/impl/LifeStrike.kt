package me.reidj.attributeaddon.attribute.impl

import me.reidj.attributeaddon.app
import me.reidj.attributeaddon.attribute.DamageAttributeResolver
import org.bukkit.entity.Player
import org.bukkit.event.entity.EntityDamageByEntityEvent
import java.lang.invoke.MethodHandles

class LifeStrike : DamageAttributeResolver() {
    override fun getCoolDown() = app.attributesManager.lifeStrikeCoolDown

    override fun onDamage(event: EntityDamageByEntityEvent): Pair<Player, Player>? {
        val pair = super.onDamage(event) ?: return null
        val entity = pair.second
        var entityHealth =
            MethodHandles.lookup().unreflect(EntityDamageByEntityEvent::class.java.getMethod("getHealth"))
                .invoke(entity) as Double
        val damage  =
            MethodHandles.lookup().unreflect(EntityDamageByEntityEvent::class.java.getMethod("getDamage"))
                .invoke(event) as Double
        val entityMaxHealth  =
            MethodHandles.lookup().unreflect(EntityDamageByEntityEvent::class.java.getMethod("getMaxHealth"))
                .invoke(entity) as Double

        entityHealth -= calculatePercentageDamage(entityMaxHealth, damage)

        entity.setHealth(entityHealth)

        return pair
    }

    private fun calculatePercentageDamage(maxEnemyHealth: Double, percentage: Double): Double {
        return (percentage / 100.0) * maxEnemyHealth
    }
}