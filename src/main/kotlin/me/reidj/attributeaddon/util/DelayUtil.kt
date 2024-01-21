package me.reidj.attributeaddon.util

import java.util.UUID
import java.util.concurrent.TimeUnit

object DelayUtil {

    private val attributesDelay = hashMapOf<UUID, Long>()

    fun hasCountDown(uuid: UUID): Boolean {
        val data = attributesDelay[uuid]
        return data != null && data > System.currentTimeMillis()
    }

    fun setCountDown(uuid: UUID, value: Long) {
        attributesDelay[uuid] = System.currentTimeMillis() + TimeUnit.SECONDS.toMillis(value)
    }

    fun getSecondsLeft(uuid: UUID) = TimeUnit.MILLISECONDS.toSeconds(attributesDelay[uuid]!! - System.currentTimeMillis())
}