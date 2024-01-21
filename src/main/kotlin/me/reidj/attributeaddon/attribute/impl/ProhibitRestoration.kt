package me.reidj.attributeaddon.attribute.impl

import me.reidj.attributeaddon.app
import me.reidj.attributeaddon.attribute.DamageAttributeResolver
import me.reidj.pluginhelper.scheduler.TaskScheduler
import org.bukkit.entity.Player
import org.bukkit.event.entity.EntityDamageByEntityEvent

class ProhibitRestoration : DamageAttributeResolver() {
    override fun getCoolDown() = app.attributesManager.prohibitRestorationCoolDown

    override fun onDamage(event: EntityDamageByEntityEvent): Pair<Player, Player>? {
        val pair = super.onDamage(event) ?: return null
        val entityId = pair.second.uniqueId

        app.playersProhibitedRegenerations.add(entityId)

        TaskScheduler.postpone(app.attributesManager.iceShieldDuration * 20L) {
            app.playersProhibitedRegenerations.remove(entityId)
        }

        return pair
    }
}