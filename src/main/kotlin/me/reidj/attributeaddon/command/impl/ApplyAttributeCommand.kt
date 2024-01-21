package me.reidj.attributeaddon.command.impl

import me.reidj.attributeaddon.attribute.Attributes
import me.reidj.attributeaddon.command.ICommand
import me.reidj.hikari.HikariAPI
import me.reidj.hikari.command.CommandExecutor
import me.reidj.hikari.command.CommandManager
import net.minecraft.server.v1_6_R3.NBTTagCompound
import org.apache.commons.lang.math.NumberUtils
import org.bukkit.Material
import org.bukkit.craftbukkit.v1_6_R3.inventory.CraftItemStack
import org.bukkit.entity.Player

class ApplyAttributeCommand : ICommand {
    override fun registerCommand() {
        CommandManager.regCommand(object : CommandExecutor {
            override fun execute(player: Player, vararg args: String): String {
                if (checkOp(player)) return HikariAPI.error("Недостаточно прав!")
                if (args.isEmpty()) return HikariAPI.error("Укажите аргумент!")

                val arg = args[0]

                if (!NumberUtils.isNumber(arg))
                    return HikariAPI.error("Вы использовали недопустимый символ!")

                val index = arg.toInt()
                val itemInHand = player.itemInHand ?: return HikariAPI.error("")

                if (itemInHand.type == Material.AIR) return HikariAPI.error("Возьмите в руку предмет!")

                val craftItemStack = CraftItemStack.asNMSCopy(itemInHand).apply {
                    (tag ?: NBTTagCompound()).run {
                        setString("attributeaddon", Attributes.entries[index].toLowerCase())
                        setTag(this)
                    }
                }

                player.itemInHand = CraftItemStack.asCraftMirror(craftItemStack)

                return HikariAPI.fine("Успешно!")
            }
        }, "applyattribute", "aa")
    }
}