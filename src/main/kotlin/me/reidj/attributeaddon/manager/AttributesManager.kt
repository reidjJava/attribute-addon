package me.reidj.attributeaddon.manager

import me.reidj.attributeaddon.App

data class AttributesManager(val app: App) {
    val arcaneFlameCoolDown by configLong("attributes.arcane_flame.coolDown")
    val thunderWaveCoolDown by configLong("attributes.thunder_wave.coolDown")
    val shadowEffectCoolDown by configLong("attributes.shadow_effect.coolDown")
    val electricalDischargeCoolDown by configLong("attributes.electrical_discharge.coolDown")
    val chainImmobilityCoolDown by configLong("attributes.chains_immobility.coolDown")
    val lightningWhirlwindCoolDown by configLong("attributes.lightning_whirlwind.coolDown")
    val poisonStrikeCoolDown by configLong("attributes.poison_strike.coolDown")
    val rainArrowsCoolDown by configLong("attributes.rain_arrows.coolDown")
    val prohibitRestorationCoolDown by configLong("attributes.prohibit_restoration.coolDown")
    val lifeStrikeCoolDown by configLong("attributes.life_strike.coolDown")
    val moonLightTreatmentCoolDown by configLong("attributes.moonlight_treatment.coolDown")

    val arcaneFlameFireTicks by configInt("attributes.arcane_flame.fireTicks")
    val chainsImmobilizationDuration by configInt("attributes.chains_immobility.durationImmobilization")
    val electricalDischargeRadius by configDouble("attributes.electrical_discharge.radius")
    val electricalDischargeDamage by configDouble("attributes.electrical_discharge.damage")
    val luckyLightningWhirlwindDamage by configDouble("attributes.lightning_whirlwind.damageIfLucky")
    val unluckyLightningWhirlwindDamage by configDouble("attributes.lightning_whirlwind.damageIfUnlucky")
    val healingSpellPower by configDouble("attributes.moonlight_treatment.healingPower")

    val fireballDamage by configDouble("attributes.poison_strike.damage")
    val iceShieldDuration by configInt("attributes.prohibit_restoration.duration")
    val arrowStormArrowsAmount by configInt("attributes.rain_arrows.arrowsAmount")
    val invisibilityDuration by configInt("attributes.shadow_effect.durationInvisibility")
    val thunderStrikeRadius by configDouble("attributes.thunder_wave.radius")
    val thunderStrikeKnockBackForce by configInt("attributes.thunder_wave.knockBackForce")

    private fun configInt(path: String) = lazy { app.config.getInt(path) }
    private fun configLong(path: String) = lazy { app.config.getLong(path) }
    private fun configDouble(path: String) = lazy { app.config.getDouble(path) }
}
