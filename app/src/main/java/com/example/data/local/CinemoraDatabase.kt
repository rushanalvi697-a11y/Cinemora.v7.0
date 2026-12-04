package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [
        WatchlistEntity::class,
        FavoriteEntity::class,
        WatchHistoryEntity::class,
        UserRatingEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class CinemoraDatabase : RoomDatabase() {
    abstract fun cinemoraDao(): CinemoraDao

    companion object {
        @Volatile
        private var INSTANCE: CinemoraDatabase? = null

        fun getInstance(context: Context): CinemoraDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    CinemoraDatabase::class.java,
                    "cinemora_local.db"
                )
                    .fallbackToDestructiveMigration(dropAllTables = true)
                    .build()
                    .also { INSTANCE = it }
            }
        }
    }
}
