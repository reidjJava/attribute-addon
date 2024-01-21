package me.reidj.attributeaddon.attribute

import me.reidj.attributeaddon.util.DelayUtil
import me.reidj.hikari.config.MessageConfigurationManager
import me.reidj.hikari.util.NumericalFormHandler
import org.bukkit.entity.Player
import org.bukkit.entity.Projectile
import org.bukkit.event.entity.EntityDamageByEntityEvent

abstract class DamageAttributeResolver {

    open val configurationPath = "attributes."

    abstract fun getCoolDown(): Long

    open fun onDamage(event: EntityDamageByEntityEvent): Pair<Player, Player>? {
        val entity = event.entity

        if (entity !is Player) return null

        val damager = event.damager
        val playerDamager = if (damager is Projectile) damager.shooter as Player else damager as Player
        val playerDamagerId = playerDamager.uniqueId

        if (DelayUtil.hasCountDown(playerDamagerId)) {
            val seconds = DelayUtil.getSecondsLeft(playerDamagerId)
            playerDamager.sendMessage(
                MessageConfigurationManager.modify(
                    "until_next_use",
                    seconds
                ) + " " + NumericalFormHandler.plurals("секунда", "секунды", "секунд", seconds.toInt())
            )
            return null
        }

        DelayUtil.setCountDown(playerDamagerId, getCoolDown())

        return playerDamager to entity
    }
}