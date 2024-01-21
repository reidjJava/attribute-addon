package me.reidj.attributeaddon.command.impl

import me.reidj.attributeaddon.app
import me.reidj.attributeaddon.command.ICommand
import me.reidj.pluginhelper.PluginHelperAPI
import me.reidj.pluginhelper.command.CommandExecutor
import me.reidj.pluginhelper.command.CommandManager.regCommand
import org.bukkit.entity.Player

class AttributeListCommand : ICommand {

    override fun registerCommand() {
        regCommand(object : CommandExecutor {
            override fun execute(player: Player, vararg args: String): String {
                if (checkOp(player)) return PluginHelperAPI.error("Недостаточно прав!")

                val configurationSection = app.config.getConfigurationSection("attributes")

                configurationSection.getKeys(false).forEachIndexed { index, _ ->
                    player.sendMessage(configurationSection.getString(".title") + " - aa " + index)
                }

                return PluginHelperAPI.fine("Успешно!")
            }
        }, "attributelist", "aal", "al")
    }
}