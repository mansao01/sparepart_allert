package com.mansao.sparepartallert.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.mansao.sparepartallert.data.local.dao.SparepartDao
import com.mansao.sparepartallert.data.local.model.SparepartAllertData

@Database(
    entities = [SparepartAllertData::class],
    version = 2,
    exportSchema = false
)
abstract class RoomDatabase : RoomDatabase() {
    abstract fun dao(): SparepartDao
}