package gbcorp.c133.nexorion.pro.di

import androidx.room.Room
import gbcorp.c133.nexorion.pro.data.database.NXORDatabase
import org.koin.dsl.module

private const val DB_NAME = "nxor_db"

val databaseModule = module {
    single {
        Room.databaseBuilder(
            context = get(),
            klass = NXORDatabase::class.java,
        name = DB_NAME
        ).build()
    }

    single { get<NXORDatabase>().bookingDao()}

}