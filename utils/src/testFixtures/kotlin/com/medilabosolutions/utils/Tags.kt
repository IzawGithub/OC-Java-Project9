package com.medilabosolutions.utils

import io.kotest.core.Tag

/** Store the different type of tests that can be [Tagged][Tag] using [KoTest](https://kotest.io) */
class Tags {
    object Constructor : Tag()

    object Deserialize : Tag()

    object Enum : Tag()

    object Equal : Tag()

    object Error : Tag()

    object Json : Tag()

    object Log : Tag()

    object Serialize : Tag()

    object ToString : Tag()

    object Property : Tag()

    object Success : Tag()
}
