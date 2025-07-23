package com.medilabosolutions.utils

import org.springframework.core.convert.converter.Converter
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

@OptIn(ExperimentalUuidApi::class)
internal class SpringUuidConverter : Converter<String, Uuid> {
    override fun convert(source: String) = Uuid.parse(source)
}
