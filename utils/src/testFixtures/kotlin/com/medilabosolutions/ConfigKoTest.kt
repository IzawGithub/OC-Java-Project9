package com.medilabosolutions

import com.diffplug.selfie.junit5.SelfieExtension
import io.kotest.core.config.AbstractProjectConfig

class ConfigKoTest : AbstractProjectConfig() {
    override fun extensions() = listOf(SelfieExtension(this))
}
