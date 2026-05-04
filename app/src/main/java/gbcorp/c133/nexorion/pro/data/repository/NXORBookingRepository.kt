package gbcorp.c133.nexorion.pro.data.repository

import gbcorp.c133.nexorion.pro.data.dao.BookingDao
import gbcorp.c133.nexorion.pro.data.entity.NXORBookingEntity
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext

class NXORBookingRepository(
    private val bookingDao: BookingDao,
    private val coroutineDispatcher: CoroutineDispatcher,
) {
    fun observeAll(): Flow<List<NXORBookingEntity>> {
        return bookingDao.observeAll()
    }

    suspend fun save(bookingEntity: NXORBookingEntity) {
        return withContext(coroutineDispatcher) {
            bookingDao.save(bookingEntity)
        }
    }

    suspend fun deleteByBookingNumber(bookingNumber: String) {
        withContext(coroutineDispatcher) {
            bookingDao.deleteByBookingNumber(bookingNumber)
        }
    }
}