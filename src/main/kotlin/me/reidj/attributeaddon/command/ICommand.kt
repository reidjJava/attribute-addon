package me.reidj.attributeaddon.command

import org.bukkit.entity.Player

interface ICommand {

    fun registerCommand()

    fun checkOp(player: Player) = !player.isOp
}