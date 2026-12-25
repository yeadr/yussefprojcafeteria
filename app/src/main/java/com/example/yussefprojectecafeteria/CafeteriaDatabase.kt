package com.example.yussefprojectecafeteria

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [Comanda::class], version = 1, exportSchema = false)
abstract class CafeteriaDatabase : RoomDatabase() {

    abstract fun comandaDao(): ComandaDao

    companion object {
        @Volatile
        private var instancia: CafeteriaDatabase? = null

        fun obtener(context: Context): CafeteriaDatabase =
            instancia ?: synchronized(this) {
                instancia ?: Room.databaseBuilder(
                    context.applicationContext,
                    CafeteriaDatabase::class.java,
                    "cafeteria.db"
                ).build().also { instancia = it }
            }
    }
}