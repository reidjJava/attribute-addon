package me.reidj.attributeaddon.attribute.impl

import me.reidj.attributeaddon.app
import me.reidj.attributeaddon.attribute.DamageAttributeResolver
import me.reidj.pluginhelper.scheduler.TaskScheduler
import org.bukkit.entity.Player
import org.bukkit.event.entity.EntityDamageByEntityEvent

class ChainsOfImmobility : DamageAttributeResolver() {
    override fun getCoolDown() = app.attributesManager.chainImmobilityCoolDown

    override fun onDamage(event: EntityDamageByEntityEvent): Pair<Player, Player>? {
        val pair = super.onDamage(event) ?: return null
        val entityId = pair.second.uniqueId

        app.stunnedPlayers.add(entityId)

        TaskScheduler.postpone(app.attributesManager.chainsImmobilizationDuration * 20L) {
            app.stunnedPlayers.remove(
                entityId
            )
        }

        return pair
    }
}