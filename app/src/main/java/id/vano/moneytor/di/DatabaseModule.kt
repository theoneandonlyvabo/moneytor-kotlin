package id.vano.moneytor.di

import android.content.Context
import androidx.room.Room
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import id.vano.moneytor.data.MoneytorDatabase
import id.vano.moneytor.data.PlaceholderDao
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    private const val DATABASE_NAME = "moneytor.db"

    @Provides
    @Singleton
    fun provideMoneytorDatabase(
        @ApplicationContext context: Context,
    ): MoneytorDatabase = Room.databaseBuilder(
        context,
        MoneytorDatabase::class.java,
        DATABASE_NAME,
    ).build()

    @Provides
    fun providePlaceholderDao(
        database: MoneytorDatabase,
    ): PlaceholderDao = database.placeholderDao()
}
