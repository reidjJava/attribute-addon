package me.reidj.attributeaddon.attribute

import me.reidj.attributeaddon.attribute.impl.ArcaneFlame

enum class Attributes(val damageAttributeResolver: DamageAttributeResolver) {
    ARCANE_FLAME(ArcaneFlame()),
    ;

    fun toLowerCase() = name.lowercase()
}