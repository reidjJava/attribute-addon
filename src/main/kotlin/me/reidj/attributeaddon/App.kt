package me.reidj.attributeaddon

import me.reidj.attributeaddon.command.impl.ApplyAttributeCommand
import me.reidj.attributeaddon.command.impl.AttributeListCommand
import me.reidj.attributeaddon.command.impl.ConfigReloadCommand
import me.reidj.attributeaddon.listener.EntityDamageHandler
import me.reidj.attributeaddon.listener.PlayerConnectionHandler
import me.reidj.attributeaddon.listener.PlayerMoveHandler
import me.reidj.attributeaddon.listener.PlayerRegenerationHandler
import me.reidj.hikari.HikariAPI
import me.reidj.hikari.config.MessageConfigurationManager
import me.reidj.hikari.plugin
import org.bukkit.Bukkit
import org.bukkit.entity.Player
import org.bukkit.plugin.java.JavaPlugin
import java.util.*
import java.util.logging.Level

lateinit var app: App

class App : JavaPlugin() {

    val vanishedPlayers = hashSetOf<Player>()
    val stunnedPlayers = hashSetOf<UUID>()
    val playersProhibitedRegenerations = hashSetOf<UUID>()

    override fun onEnable() {
        app = this
        plugin = this

        createConfig()

        MessageConfigurationManager.message("messages")

        listOf(
            AttributeListCommand(),
            ApplyAttributeCommand(),
            ConfigReloadCommand()
        ).forEach { it.registerCommand() }

        HikariAPI.events(
            EntityDamageHandler(),
            PlayerConnectionHandler(),
            PlayerMoveHandler(),
            PlayerRegenerationHandler()
        )

        Bukkit.getLogger().log(Level.INFO, """
            ###############################################################
            # AttributeAddone made by HikariLab,                          #
            #          - https://vk.com/hikarilab                         #
            #                                                             #
            # Bukkit version 1.6.4                                        #
            #                                                             #
            # Version 1.0.0                                               #
            ###############################################################
        """.trimIndent())
    }

    private fun createConfig() {
        config.options().copyDefaults(true)
        saveDefaultConfig()
    }
}