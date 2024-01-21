package me.reidj.attributeaddon.command.impl

import me.reidj.attributeaddon.app
import me.reidj.attributeaddon.command.ICommand
import me.reidj.pluginhelper.PluginHelperAPI
import me.reidj.pluginhelper.command.CommandExecutor
import me.reidj.pluginhelper.command.CommandManager
import org.bukkit.entity.Player

class ConfigReloadCommand : ICommand {
    override fun registerCommand() {
        CommandManager.regCommand(object : CommandExecutor {
            override fun execute(player: Player, vararg args: String): String {
                if (checkOp(player)) return PluginHelperAPI.error("Недостаточно прав!")

                app.reloadConfig()

                return PluginHelperAPI.fine("Конфиг успешно перезагружен")
            }
        }, "addonattributereload", "aar")
    }
}