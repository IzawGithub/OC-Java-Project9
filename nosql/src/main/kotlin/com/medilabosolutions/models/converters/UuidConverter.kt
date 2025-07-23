package com.medilabosolutions.models.converters

import org.bson.BsonReader
import org.bson.BsonWriter
import org.bson.codecs.Codec
import org.bson.codecs.DecoderContext
import org.bson.codecs.EncoderContext
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

@OptIn(ExperimentalUuidApi::class)
class UuidConverter : Codec<Uuid> {
    override fun getEncoderClass() = Uuid::class.java

    override fun decode(
        reader: BsonReader,
        decoderContext: DecoderContext,
    ) = Uuid.parse(reader.readString())

    override fun encode(
        writer: BsonWriter,
        value: Uuid,
        encoderContext: EncoderContext,
    ) = writer.writeString(value.toString())
}
