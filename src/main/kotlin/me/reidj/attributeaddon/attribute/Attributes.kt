package me.reidj.attributeaddon.attribute

import me.reidj.attributeaddon.attribute.impl.*

enum class Attributes(val damageAttributeResolver: DamageAttributeResolver) {
    ELECTRICAL_DISCHARGE(ElectricalDischarge()),
    THUNDER_WAVE(ThunderWave()),
    SHADOW_EFFECT(ShadowEffect()),
    MOONLIGHT_TREATMENT(MoonlightTreatment()),
    ARCANE_FLAME(ArcaneFlame()),
    CHAINS_IMMOBILITY(ChainsOfImmobility()),
    LIGHTNING_WHIRLWIND(LightningWhirlwind()),
    POISON_STRIKE(PoisonStrike()),
    RAIN_ARROWS(RainArrows()),
    PROHIBIT_RESTORATION(ProhibitRestoration()),
    LIFE_STRIKE(LifeStrike()),
    ;

    fun toLowerCase() = name.lowercase()
}