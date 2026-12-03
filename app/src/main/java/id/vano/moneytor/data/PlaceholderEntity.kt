package id.vano.moneytor.data

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Minimal M0 placeholder entity to verify Room + KSP schema export.
 * Will be replaced by real domain entities in M1.
 */
@Entity(tableName = "placeholder")
data class PlaceholderEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0L,
)
