package me.reidj.attributeaddon.listener

import me.reidj.attributeaddon.app
import org.bukkit.entity.Player
import org.bukkit.event.EventHandler
import org.bukkit.event.Listener
import org.bukkit.event.entity.EntityRegainHealthEvent

class PlayerRegenerationHandler : Listener {

    @EventHandler
    fun EntityRegainHealthEvent.handle() {
        if (entity !is Player) return

        isCancelled = app.playersProhibitedRegenerations.contains(entity.uniqueId)
    }
}