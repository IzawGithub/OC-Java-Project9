package com.medilabosolutions.models.converters

import com.github.michaelbull.result.getOrThrow
import com.medilabosolutions.utils.Argon2
import org.bson.BsonReader
import org.bson.BsonWriter
import org.bson.codecs.Codec
import org.bson.codecs.DecoderContext
import org.bson.codecs.EncoderContext

class Argon2Converter : Codec<Argon2> {
    override fun getEncoderClass() = Argon2::class.java

    override fun decode(
        reader: BsonReader,
        decoderContext: DecoderContext,
    ) = Argon2.tryFromHashed(reader.readString()).getOrThrow()

    override fun encode(
        writer: BsonWriter,
        value: Argon2,
        encoderContext: EncoderContext,
    ) = writer.writeString(value.argon2)
}
