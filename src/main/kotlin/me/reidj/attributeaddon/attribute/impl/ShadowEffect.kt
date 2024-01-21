package me.reidj.attributeaddon.attribute.impl

import me.reidj.attributeaddon.app
import me.reidj.attributeaddon.attribute.DamageAttributeResolver
import me.reidj.pluginhelper.scheduler.TaskScheduler
import org.bukkit.Bukkit
import org.bukkit.entity.Player
import org.bukkit.event.entity.EntityDamageByEntityEvent

class ShadowEffect : DamageAttributeResolver() {
    override fun getCoolDown() = app.attributesManager.shadowEffectCoolDown

    override fun onDamage(event: EntityDamageByEntityEvent): Pair<Player, Player>? {
        val pair = super.onDamage(event) ?: return null
        val damager = pair.first

        Bukkit.getOnlinePlayers().forEach { it.hidePlayer(damager) }
        app.vanishedPlayers.add(damager)

        TaskScheduler.postpone(app.attributesManager.invisibilityDuration * 20L) {
            Bukkit.getOnlinePlayers().forEach { it.showPlayer(damager) }
            app.vanishedPlayers.remove(damager)
        }

        return pair
    }
}