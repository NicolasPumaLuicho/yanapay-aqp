package com.example.yanapayaqp.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [FavoriteEntity::class, RouteStopEntity::class],
    version = 1,
    exportSchema = false
)
abstract class YanapayDatabase : RoomDatabase() {

    abstract fun yanapayDao(): YanapayDao

    companion object {
        @Volatile
        private var instance: YanapayDatabase? = null

        fun get(context: Context): YanapayDatabase =
            instance ?: synchronized(this) {
                instance ?: Room.databaseBuilder(
                    context.applicationContext,
                    YanapayDatabase::class.java,
                    "yanapay.db"
                ).build().also { instance = it }
            }
    }
}
