package ca.qc.chc.andriond.part07roommvvm.data.local.converter


import androidx.room.TypeConverter
import java.util.UUID

class UUIDConverter {

    @TypeConverter
    fun fromUUID(id: UUID): String = id.toString()

    @TypeConverter
    fun toUUID(id: String): UUID = UUID.fromString(id)
}