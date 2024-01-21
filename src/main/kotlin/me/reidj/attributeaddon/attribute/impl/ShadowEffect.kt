package me.reidj.attributeaddon.attribute.impl

import me.reidj.attributeaddon.app
import me.reidj.attributeaddon.attribute.DamageAttributeResolver
import me.reidj.hikari.HikariAPI
import me.reidj.hikari.scheduler.TaskScheduler
import org.bukkit.Bukkit
import org.bukkit.entity.Player
import org.bukkit.event.entity.EntityDamageByEntityEvent

class ShadowEffect : DamageAttributeResolver() {

    override val configurationPath = super.configurationPath + "shadow_effect."

    override fun getCoolDown() = HikariAPI.configLong("${configurationPath}coolDown")

    override fun onDamage(event: EntityDamageByEntityEvent): Pair<Player, Player>? {
        val pair = super.onDamage(event) ?: return null
        val damager = pair.first

        Bukkit.getOnlinePlayers().forEach { it.hidePlayer(damager) }
        app.vanishedPlayers.add(damager)

        TaskScheduler.postpone(HikariAPI.configLong("${configurationPath}durationInvisibility") * 20L) {
            Bukkit.getOnlinePlayers().forEach { it.showPlayer(damager) }
            app.vanishedPlayers.remove(damager)
        }

        return pair
    }
}