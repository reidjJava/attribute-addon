package me.reidj.attributeaddon.command.impl

import me.reidj.attributeaddon.app
import me.reidj.attributeaddon.command.ICommand
import me.reidj.hikari.HikariAPI
import me.reidj.hikari.command.CommandExecutor
import me.reidj.hikari.command.CommandManager.regCommand
import org.bukkit.entity.Player

class ConfigReloadCommand : ICommand {
    override fun registerCommand() {
        regCommand(object : CommandExecutor {
            override fun execute(player: Player, vararg args: String): String {
                if (checkOp(player)) return HikariAPI.error("Недостаточно прав!")

                app.reloadConfig()

                return HikariAPI.fine("Конфиг успешно перезагружен")
            }
        }, "addonattributereload", "aar")
    }
}