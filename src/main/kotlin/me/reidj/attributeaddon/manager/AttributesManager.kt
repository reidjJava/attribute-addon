package me.reidj.attributeaddon.manager

import me.reidj.attributeaddon.App

data class AttributesManager(val app: App) {
    val arcaneFlameFireTicks by configLong("attributes.arcane_flame.fireTicks")
    val chainsImmobilizationDuration by configInt("attributes.chains_immobility.durationImmobilization")
    val electricalDischargeRadius by configInt("attributes.electrical_discharge.radius")
    val electricalDischargeDamage by configDouble("attributes.electrical_discharge.damage")
    val luckyLightningWhirlwindDamage by configDouble("attributes.lightning_whirlwind.damageIfLucky")
    val unluckyLightningWhirlwindDamage by configDouble("attributes.lightning_whirlwind.damageIfUnlucky")
    val healingSpellPower by configDouble("attributes.moonlight_treatment.healingPower")

    val fireballDamage by configDouble("attributes.poison_strike.damage")
    val iceShieldDuration by configInt("attributes.prohibit_restoration.duration")
    val arrowStormArrowsAmount by configInt("attributes.rain_arrows.arrowsAmount")
    val invisibilityDuration by configInt("attributes.shadow_effect.durationInvisibility")
    val thunderStrikeRadius by configInt("attributes.thunder_wave.radius")
    val thunderStrikeKnockBackForce by configInt("attributes.thunder_wave.knockBackForce")

    private fun configInt(path: String) = lazy { app.config.getInt(path) }
    private fun configLong(path: String) = lazy { app.config.getLong(path) }
    private fun configDouble(path: String) = lazy { app.config.getDouble(path) }
}
