package me.reidj.attributeaddon.attribute.impl

import me.reidj.attributeaddon.app
import me.reidj.attributeaddon.attribute.DamageAttributeResolver
import org.bukkit.entity.Player
import org.bukkit.event.entity.EntityDamageByEntityEvent
import org.bukkit.potion.PotionEffect
import org.bukkit.potion.PotionEffectType

class PoisonStrike : DamageAttributeResolver() {

    private val poison = PotionEffect(PotionEffectType.POISON, 5 * 20, 0)

    override fun getCoolDown() = app.attributesManager.poisonStrikeCoolDown

    override fun onDamage(event: EntityDamageByEntityEvent): Pair<Player, Player>? {
        val pair = super.onDamage(event) ?: return null
        val entity = pair.second

        entity.damage(app.attributesManager.fireballDamage)
        entity.addPotionEffect(poison)

        return pair
    }
}