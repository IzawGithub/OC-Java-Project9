package com.medilabosolutions.utils.converters

import com.medilabosolutions.models.PhoneNumber
import org.komapper.core.spi.DataTypeConverter
import kotlin.reflect.KType
import kotlin.reflect.typeOf

internal class KomapperPhoneNumberConverter : DataTypeConverter<PhoneNumber, String> {
    override val exteriorType: KType = typeOf<PhoneNumber>()
    override val interiorType: KType = typeOf<String>()

    override fun unwrap(exterior: PhoneNumber) = exterior.phoneNumber

    override fun wrap(interior: String) = PhoneNumber(interior)
}
