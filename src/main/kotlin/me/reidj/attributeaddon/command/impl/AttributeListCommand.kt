package me.reidj.attributeaddon.command.impl

import me.reidj.attributeaddon.app
import me.reidj.attributeaddon.command.ICommand
import me.reidj.hikari.HikariAPI
import me.reidj.hikari.command.CommandExecutor
import me.reidj.hikari.command.CommandManager.regCommand
import org.bukkit.entity.Player

class AttributeListCommand : ICommand {

    override fun registerCommand() {
        regCommand(object : CommandExecutor {
            override fun execute(player: Player, vararg args: String): String {
                if (checkOp(player)) return HikariAPI.error("Недостаточно прав!")

                val configurationSection = app.config.getConfigurationSection("attributes")

                configurationSection.getKeys(false).forEachIndexed { index, key ->
                    player.sendMessage(configurationSection.getString("$key.title") + " - aa " + index)
                }

                return ""
            }
        }, "attributelist", "aal", "al")
    }
}