package me.reidj.attributeaddon.listener

import me.reidj.attributeaddon.attribute.Attributes
import net.minecraft.server.v1_6_R3.NBTTagCompound
import org.bukkit.Material
import org.bukkit.craftbukkit.v1_6_R3.inventory.CraftItemStack
import org.bukkit.entity.Player
import org.bukkit.entity.Projectile
import org.bukkit.event.EventHandler
import org.bukkit.event.Listener
import org.bukkit.event.entity.EntityDamageByEntityEvent

class EntityDamageHandler : Listener {

    @EventHandler
    fun EntityDamageByEntityEvent.handle() {
        val playerDamager =
            when (damager) {
                is Projectile -> {
                    val shooter = (damager as Projectile).shooter
                    if (shooter is Player) shooter else null
                }
                is Player -> damager as Player
                else -> null ?: return
            } ?: return

        val itemInHand = playerDamager.itemInHand ?: return

        if (itemInHand.type === Material.AIR) return

        val nbtTagCompound = CraftItemStack.asNMSCopy(itemInHand).tag ?: return

        if (!nbtTagCompound.hasKey("attributeaddon")) return

        val attributeName = nbtTagCompound.getString("attributeaddon")
        val attribute = enumValues<Attributes>().find { it.toLowerCase() == attributeName }

        attribute?.damageAttributeResolver?.onDamage(this)
    }
}