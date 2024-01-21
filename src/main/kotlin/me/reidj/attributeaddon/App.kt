package me.reidj.attributeaddon

import me.reidj.attributeaddon.command.impl.ApplyAttributeCommand
import me.reidj.attributeaddon.command.impl.AttributeListCommand
import me.reidj.attributeaddon.command.impl.ConfigReloadCommand
import me.reidj.attributeaddon.listener.EntityDamageHandler
import me.reidj.attributeaddon.listener.PlayerConnectionHandler
import me.reidj.attributeaddon.listener.PlayerMoveHandler
import me.reidj.attributeaddon.listener.PlayerRegenerationHandler
import me.reidj.attributeaddon.manager.AttributesManager
import me.reidj.pluginhelper.PluginHelperAPI
import me.reidj.pluginhelper.config.MessageConfigurationManager
import me.reidj.pluginhelper.plugin
import org.bukkit.entity.Player
import org.bukkit.plugin.java.JavaPlugin
import java.util.*

lateinit var app: App

class App : JavaPlugin() {

    lateinit var attributesManager: AttributesManager

    val vanishedPlayers = hashSetOf<Player>()
    val stunnedPlayers = hashSetOf<UUID>()
    val playersProhibitedRegenerations = hashSetOf<UUID>()

    override fun onEnable() {
        app = this
        plugin = this

        createConfig()

        MessageConfigurationManager.message("messages")

        attributesManager = AttributesManager(this)

        listOf(
            AttributeListCommand(),
            ApplyAttributeCommand(),
            ConfigReloadCommand()
        ).forEach { it.registerCommand() }

        PluginHelperAPI.events(
            EntityDamageHandler(),
            PlayerConnectionHandler(),
            PlayerMoveHandler(),
            PlayerRegenerationHandler()
        )
    }

    private fun createConfig() {
        config.options().copyDefaults(true)
        saveDefaultConfig()
    }
}