package me.reidj.attributeaddon.attribute.impl

import me.reidj.attributeaddon.attribute.DamageAttributeResolver
import me.reidj.hikari.HikariAPI
import org.bukkit.entity.Player
import org.bukkit.event.entity.EntityDamageByEntityEvent
import org.bukkit.potion.PotionEffect
import org.bukkit.potion.PotionEffectType

class PoisonStrike : DamageAttributeResolver() {

    private val poison = PotionEffect(PotionEffectType.POISON, 5 * 20, 0)


    override val configurationPath = super.configurationPath + "poison_strike."

    override fun getCoolDown() = HikariAPI.configLong("${configurationPath}coolDown")

    override fun onDamage(event: EntityDamageByEntityEvent): Pair<Player, Player>? {
        val pair = super.onDamage(event) ?: return null
        val entity = pair.second

        entity.damage(HikariAPI.configDouble("${configurationPath}damage"))
        entity.addPotionEffect(poison)

        return pair
    }
}