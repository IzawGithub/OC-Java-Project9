package com.medilabosolutions.utils.converters

import com.github.michaelbull.result.getOrThrow
import com.medilabosolutions.utils.Argon2
import org.komapper.core.spi.DataTypeConverter
import kotlin.reflect.KType
import kotlin.reflect.typeOf

internal class KomapperArgon2Converter : DataTypeConverter<Argon2, String> {
    override val exteriorType: KType = typeOf<Argon2>()
    override val interiorType: KType = typeOf<String>()

    override fun unwrap(exterior: Argon2) = exterior.argon2

    override fun wrap(interior: String) = Argon2.tryFromHashed(interior).getOrThrow()
}
