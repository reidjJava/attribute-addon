package me.reidj.attributeaddon

import me.reidj.attributeaddon.attribute.DamageAttributeResolver
import me.reidj.attributeaddon.command.impl.ApplyAttributeCommand
import me.reidj.attributeaddon.command.impl.AttributeListCommand
import me.reidj.attributeaddon.listener.EntityDamageHandler
import me.reidj.attributeaddon.manager.AttributesManager
import me.reidj.pluginhelper.PluginHelperAPI
import me.reidj.pluginhelper.config.MessageConfigurationManager
import me.reidj.pluginhelper.plugin
import org.bukkit.plugin.java.JavaPlugin

lateinit var app: App

class App : JavaPlugin() {

    lateinit var attributesManager: AttributesManager

    override fun onEnable() {
        app = this
        plugin = this

        createConfig()

        MessageConfigurationManager.message("messages")

        attributesManager = AttributesManager(this)

        listOf(
            AttributeListCommand(),
            ApplyAttributeCommand()
        ).forEach { it.registerCommand() }

        PluginHelperAPI.events(
            EntityDamageHandler()
        )
    }

    private fun createConfig() {
        config.options().copyDefaults(true)
        saveDefaultConfig()
    }
}