package gbcorp.c133.nexorion.pro.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import gbcorp.c133.nexorion.pro.data.entity.NXORBookingEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface BookingDao {

    @Query("SELECT * FROM bookings")
    fun observeAll(): Flow<List<NXORBookingEntity>>

    @Query("SELECT * FROM bookings WHERE serviceId = :serviceId")
    fun observeByServiceId(serviceId: Int): Flow<NXORBookingEntity?>

    @Query("SELECT * FROM bookings WHERE serviceId = :serviceId")
    suspend fun getByServiceId(serviceId: Int): NXORBookingEntity?

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun save(bookingEntity: NXORBookingEntity)

    @Query("DELETE FROM bookings WHERE booking_number = :bookingNumber")
    suspend fun deleteByBookingNumber(bookingNumber: String)
}