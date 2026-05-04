package gbcorp.c133.nexorion.pro.data.database

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import gbcorp.c133.nexorion.pro.data.dao.BookingDao
import gbcorp.c133.nexorion.pro.data.database.converter.Converters
import gbcorp.c133.nexorion.pro.data.entity.NXORBookingEntity

@Database(
    entities = [NXORBookingEntity::class],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class NXORDatabase : RoomDatabase() {

    abstract fun bookingDao(): BookingDao
}

