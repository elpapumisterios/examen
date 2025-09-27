package com.calyrsoft.ucbp1.features.movie.data.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.calyrsoft.ucbp1.features.movie.data.database.entity.MovieEntity

@Database(
    entities = [MovieEntity::class],
    version = 1,
    exportSchema = false
)
abstract class MovieDatabase : RoomDatabase() {
    abstract fun movieDao(): MovieDao
}
