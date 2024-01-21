package me.reidj.attributeaddon.command.impl

import me.reidj.attributeaddon.attribute.Attributes
import me.reidj.attributeaddon.command.ICommand
import me.reidj.pluginhelper.PluginHelperAPI
import me.reidj.pluginhelper.command.CommandExecutor
import me.reidj.pluginhelper.command.CommandManager
import net.minecraft.server.v1_6_R3.NBTTagCompound
import org.apache.commons.lang.math.NumberUtils
import org.bukkit.Material
import org.bukkit.craftbukkit.v1_6_R3.inventory.CraftItemStack
import org.bukkit.entity.Player

class ApplyAttributeCommand : ICommand {
    override fun registerCommand() {
        CommandManager.regCommand(object : CommandExecutor {
            override fun execute(player: Player, vararg args: String): String {
                if (checkOp(player)) return PluginHelperAPI.error("Недостаточно прав!")
                if (args.isEmpty()) return PluginHelperAPI.error("Укажите аргумент!")

                val arg = args[0]

                if (!NumberUtils.isNumber(arg))
                    return PluginHelperAPI.error("Вы использовали недопустимый символ!")

                val index = arg.toInt()
                val itemInHand = player.itemInHand

                if (itemInHand == null || itemInHand.type == Material.AIR)
                    return PluginHelperAPI.error("Возьмите в руку предмет!")

                val craftItemStack = CraftItemStack.asNMSCopy(itemInHand).apply {
                    (tag ?: NBTTagCompound()).run {
                        setString("attributeaddon", Attributes.entries[index].name.lowercase())
                        setTag(this)
                    }
                }

                player.itemInHand = CraftItemStack.asBukkitCopy(craftItemStack)

                return PluginHelperAPI.fine("Успешно!")
            }
        }, "attributelist", "aal", "al")
    }
}