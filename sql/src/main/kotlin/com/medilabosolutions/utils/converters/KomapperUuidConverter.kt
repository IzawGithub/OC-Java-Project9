package com.medilabosolutions.utils.converters

import org.komapper.core.spi.DataTypeConverter
import java.util.UUID
import kotlin.reflect.KType
import kotlin.reflect.typeOf
import kotlin.uuid.Uuid
import kotlin.uuid.toJavaUuid
import kotlin.uuid.toKotlinUuid

internal class KomapperUuidConverter : DataTypeConverter<Uuid, UUID> {
    override val exteriorType: KType = typeOf<Uuid>()
    override val interiorType: KType = typeOf<UUID>()

    override fun unwrap(exterior: Uuid) = exterior.toJavaUuid()

    override fun wrap(interior: UUID) = interior.toKotlinUuid()
}
