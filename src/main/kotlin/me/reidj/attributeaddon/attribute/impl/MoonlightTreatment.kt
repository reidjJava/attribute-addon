package me.reidj.attributeaddon.attribute.impl

import me.reidj.attributeaddon.attribute.DamageAttributeResolver
import me.reidj.hikari.HikariAPI
import org.bukkit.entity.Player
import org.bukkit.event.entity.EntityDamageByEntityEvent
import java.lang.invoke.MethodHandles
import kotlin.math.min

class MoonlightTreatment : DamageAttributeResolver() {

    override val configurationPath = super.configurationPath + "moonlight_treatment."

    override fun getCoolDown() = HikariAPI.configLong("${configurationPath}coolDown")

    override fun onDamage(event: EntityDamageByEntityEvent): Pair<Player, Player>? {
        val pair = super.onDamage(event) ?: return null
        val damager = pair.first
        val damagerHealth =
            MethodHandles.lookup().unreflect(EntityDamageByEntityEvent::class.java.getMethod("getHealth"))
                .invoke(damager) as Double
        val damagerMaxHealth =
            MethodHandles.lookup().unreflect(EntityDamageByEntityEvent::class.java.getMethod("getMaxHealth"))
                .invoke(damager) as Double

        damager.setHealth(
            min(
                damagerMaxHealth,
                damagerHealth + HikariAPI.configDouble("${configurationPath}healingPower")
            )
        )

        return pair
    }
}