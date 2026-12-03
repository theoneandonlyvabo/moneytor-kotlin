package id.vano.moneytor.data

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [PlaceholderEntity::class],
    version = 1,
    exportSchema = true,
)
abstract class MoneytorDatabase : RoomDatabase() {
    abstract fun placeholderDao(): PlaceholderDao
}
