package com.example.workmanagertest.ui.theme.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [PostEntity::class], version = 1)
abstract class AppDatabase (): RoomDatabase(){
    abstract fun postDao():PostDao

    companion object {
        private var INSTANCE: AppDatabase? = null
        fun getDatabase(context: Context) : AppDatabase {
            return INSTANCE?:synchronized(this){
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "postdatabase"
                ).build()

                INSTANCE = instance
                instance
            }
        }
    }
}
