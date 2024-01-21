package me.reidj.attributeaddon

import me.reidj.attributeaddon.attribute.DamageAttributeResolver
import me.reidj.attributeaddon.listener.EntityDamageHandler
import me.reidj.pluginhelper.PluginHelperAPI
import me.reidj.pluginhelper.config.MessageConfigurationManager
import me.reidj.pluginhelper.plugin
import org.bukkit.plugin.java.JavaPlugin

lateinit var app: App

class App : JavaPlugin() {

    override fun onEnable() {
        app = this
        plugin = this

        createConfig()

        MessageConfigurationManager.message("messages")

        PluginHelperAPI.events(
            EntityDamageHandler()
        )
    }

    private fun createConfig() {
        config.options().copyDefaults(true)
        saveDefaultConfig()
    }
}