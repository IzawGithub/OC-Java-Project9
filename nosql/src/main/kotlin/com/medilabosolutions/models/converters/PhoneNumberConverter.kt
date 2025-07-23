package com.medilabosolutions.models.converters

import com.github.michaelbull.result.getOrThrow
import com.medilabosolutions.models.PhoneNumber
import org.bson.BsonReader
import org.bson.BsonWriter
import org.bson.codecs.Codec
import org.bson.codecs.DecoderContext
import org.bson.codecs.EncoderContext

class PhoneNumberConverter : Codec<PhoneNumber> {
    override fun getEncoderClass() = PhoneNumber::class.java

    override fun decode(
        reader: BsonReader,
        decoderContext: DecoderContext,
    ) = PhoneNumber.tryNew(reader.readString()).getOrThrow()

    override fun encode(
        writer: BsonWriter,
        value: PhoneNumber,
        encoderContext: EncoderContext,
    ) = writer.writeString(value.toString())
}
