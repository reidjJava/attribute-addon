package me.reidj.attributeaddon.listener

import me.reidj.attributeaddon.app
import org.bukkit.event.EventHandler
import org.bukkit.event.Listener
import org.bukkit.event.player.PlayerMoveEvent

class PlayerMoveHandler : Listener {

    @EventHandler
    fun PlayerMoveEvent.handle() {
        isCancelled = app.stunnedPlayers.contains(player.uniqueId)
    }
}