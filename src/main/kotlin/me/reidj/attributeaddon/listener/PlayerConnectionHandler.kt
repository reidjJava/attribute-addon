package me.reidj.attributeaddon.listener

import me.reidj.attributeaddon.app
import org.bukkit.Bukkit
import org.bukkit.event.EventHandler
import org.bukkit.event.Listener
import org.bukkit.event.player.PlayerJoinEvent
import org.bukkit.event.player.PlayerQuitEvent

class PlayerConnectionHandler : Listener {

    @EventHandler
    fun PlayerJoinEvent.handle() {
        app.vanishedPlayers.forEach { player.hidePlayer(it) }
    }

    @EventHandler
    fun PlayerQuitEvent.handle() {
        Bukkit.getOnlinePlayers().forEach { it.showPlayer(player) }
        app.vanishedPlayers.remove(player)
    }
}